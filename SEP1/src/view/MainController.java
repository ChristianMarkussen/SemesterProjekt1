package view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Region;
import model.oversigtModel;

import java.util.Comparator;
import java.util.Optional;

public class MainController
{

  @FXML private TextField searchField;
  @FXML private ComboBox<String> genreFilterComboBox;
  @FXML private ComboBox<String> sortComboBox;

  @FXML private ListView<String> namedListView;
  @FXML private TextField newListNameField;
  @FXML private Button removeListButton;

  @FXML private Label currentListLabel;
  @FXML private TableView<MsaTableData> msaTable;
  @FXML private TableColumn<MsaTableData, Boolean> pinnedColumn;
  @FXML private TableColumn<MsaTableData, String> titleColumn;
  @FXML private TableColumn<MsaTableData, String> typeColumn;
  @FXML private TableColumn<MsaTableData, Number> releaseYearColumn;
  @FXML private TableColumn<MsaTableData, Number> ratingColumn;
  @FXML private TableColumn<MsaTableData, String> genresColumn;
  @FXML private TableColumn<MsaTableData, String> dateAddedColumn;
  @FXML private Button removeFromListButton;

  @FXML private Label statusLabel;
  @FXML private Label countLabel;

  private ViewHandler viewHandler;
  private oversigtModel model;
  private Region root;

  private final ObservableList<MsaTableData> allRows = FXCollections.observableArrayList();
  private FilteredList<MsaTableData> filteredRows;
  private SortedList<MsaTableData> sortedRows;

  private static final String ALL_GENRES = "Alle genrer";

  public MainController(){}

  public void init(ViewHandler viewHandler, oversigtModel model, Region root){
    this.viewHandler = viewHandler;
    this.model = model;
    this.root = root;

    setupTable();
    setupComboBoxes();
    setupListView();

    reset();
  }
  public void reset(){
    searchField.setText("");
    newListNameField.setText("");
    genreFilterComboBox.setValue(null);
    sortComboBox.setValue(null);

    loadLists();
    if (namedListView.getSelectionModel().getSelectedItems() == null && !namedListView.getItems().isEmpty()){
      namedListView.getSelectionModel().selectFirst();
    }
    loadRows();
    applyFilterAndSort();
    setStatus("Klar");
  }
  public Region getRoot(){
    return root;
  }
  private void setupTable()
  {
    pinnedColumn.setCellValueFactory(d -> d.getValue().getPinnedProperty());
    pinnedColumn.setCellFactory(col -> new TableCell<MsaTableData, Boolean>(){
      @Override protected void updateItem(Boolean pinned, boolean empty){
        super.updateItem(pinned, empty);
        setText((!empty && pinned != null && pinned) ? "📌" : "");
      }
    });
    titleColumn.setCellValueFactory(d -> d.getValue().getTitleProperty());
    typeColumn.setCellValueFactory(d -> d.getValue().getTypeProperty());
    releaseYearColumn.setCellValueFactory(d -> d.getValue().getReleaseYearProperty());
    ratingColumn.setCellValueFactory(d -> d.getValue().getRatingProperty());
    genresColumn.setCellValueFactory(d -> d.getValue().getGenresProperty());
    dateAddedColumn.setCellValueFactory(d -> d.getValue().getDateAddedProperty());

    // allRows -> filtrering -> sortering -> tabel
    filteredRows = new FilteredList<>(allRows, row -> true);
    sortedRows = new SortedList<>(filteredRows);
    msaTable.setItems(sortedRows);
  }
  private void setupComboBoxes()
  {
    sortComboBox.getItems().addAll(
        "Titel (A-Å)", "Titel (Å-A)",
        "År (nyeste først)", "År (ældste først)",
        "Rating (højeste først)", "Tilføjet (nyeste først)");
  }
  private void setupListView()
  {
    // Når man vælger en anden liste: opdatér overskrift, knapper og tabel
    namedListView.getSelectionModel().selectedItemProperty().addListener(
        (obs, oldVal, newVal) ->
        {
          currentListLabel.setText(newVal == null ? "" : newVal);
          updateButtonStates();
          loadRows();
          applyFilterAndSort();
        });
  }

  private void loadLists(){

  }
  private void loadRows(){
    updateGenreChoices();
    updateCount();
  }
  private void updateGenreChoices(){
    String previous = genreFilterComboBox.getValue();
    genreFilterComboBox.getItems().clear();
    genreFilterComboBox.getItems().add(ALL_GENRES);

    for (MsaTableData row : allRows)
    {
      for (String genre : row.getGenresProperty().get().split(","))
      {
        String g = genre.trim();
        if (!g.isEmpty() && !genreFilterComboBox.getItems().contains(g))
        {
          genreFilterComboBox.getItems().add(g);
        }
      }
    }
    if (previous != null && genreFilterComboBox.getItems().contains(previous)){
      genreFilterComboBox.setValue(previous);
    }
  }
  private void applyFilterAndSort(){
    String search = searchField.getText() == null
        ? "" : searchField.getText().trim().toLowerCase();
    String genre = genreFilterComboBox.getValue();
    boolean filterGenre = genre != null && !genre.equals(ALL_GENRES);

    filteredRows.setPredicate(row -> {
      boolean matchesTitle = row.getTitleProperty().get().toLowerCase().contains(search);
      boolean matchesGenre = !filterGenre || row.getGenresProperty().get().toLowerCase().contains(genre.toLowerCase());
      return matchesTitle && matchesGenre;
    });
    sortedRows.setComparator(buildComparator());
    updateCount();
  }
  private Comparator<MsaTableData> buildComparator()
  {
    Comparator<MsaTableData> pinnedFirst = Comparator.comparing(
        (MsaTableData row) -> !row.getPinnedProperty().get());

    String choice = sortComboBox.getValue();
    if (choice == null)
    {
      return pinnedFirst;
    }

    Comparator<MsaTableData> byChoice;
    switch(choice)
    {
      case "Titel (A-Å)":
        byChoice = Comparator.comparing(
            (MsaTableData r) -> r.getTitleProperty().get().toLowerCase());
        break;
      case "Titel (Å-A)":
        byChoice = Comparator.comparing(
            (MsaTableData r) -> r.getTitleProperty().get().toLowerCase()).reversed();
        break;
      case "År (nyeste først)":
        byChoice = Comparator.comparingInt(
            (MsaTableData r) -> r.getReleaseYearProperty().get()).reversed();
        break;
      case "År (ældste først)":
        byChoice = Comparator.comparingInt(
            (MsaTableData r) -> r.getReleaseYearProperty().get());
        break;
      case "Rating (højeste først)":
        byChoice = Comparator.comparingInt(
            (MsaTableData r) -> r.getRatingProperty().get()).reversed();
        break;
      case "Tilføjet (nyeste først)":
        // Virker korrekt hvis datoen er skrevet som ÅÅÅÅ-MM-DD
        byChoice = Comparator.comparing(
            (MsaTableData r) -> r.getDateAddedProperty().get()).reversed();
        break;
      default:
        return pinnedFirst;
    }
    return pinnedFirst.thenComparing(byChoice);
  }
  private void setStatus(String text)
  {
    statusLabel.setText(text);
  }

  private void updateCount()
  {
    countLabel.setText(filteredRows.size() + " titler");
  }
  private boolean isStandartList(String listName)
  {
    return false;
  }

  private void updateButtonStates(){
    String selected = namedListView.getSelectionModel().getSelectedItem();
    boolean standard = selected == null || isStandardList(selected);
    removeListButton.setDisable(standard);
    removeFromListButton.setDisable(standard);
  }
  private boolean confirm(String message)
  {
    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
    alert.setTitle("Bekræftelse");
    alert.setHeaderText(message);
    Optional<ButtonType> result = alert.showAndWait();
    return result.isPresent() && result.get() == ButtonType.OK;
  }
  private MsaTableData getSelectedRow(){
    MsaTableData selected = msaTable.getSelectionModel().getSelectedItem();
    if (selected == null)
    {
      setStatus("Vælg en titel i tabellen først");
    }
    return selected;
  }
  @FXML private void handleSearch()
  {
    applyFilterAndSort();
  }

  @FXML private void handleGenreFilter()
  {
    applyFilterAndSort();
  }

  @FXML private void handleSort()
  {
    applyFilterAndSort();
  }
  @FXML private void handleResetFilters()
  {
    searchField.setText("");
    genreFilterComboBox.setValue(null);
    sortComboBox.setValue(null);
    applyFilterAndSort();
    setStatus("Filtre nulstillet");
  }
@FXML private void handleAddList(){
  String name = newListNameField.getText();
  try
  {
    if (name == null || name.trim().isEmpty())
    {
      throw new IllegalArgumentException("Listenavn må ikke være tomt");
    }
    model.addList(name.trim());
    newListNameField.setText("");
    loadLists();
    setStatus("Listen \"" + name.trim() + "\" er oprettet");
  }
  catch (Exception e)
  {
    setStatus(e.getMessage());
  }
}
  @FXML private void handleRemoveList()
  {
    String selected = namedListView.getSelectionModel().getSelectedItem();
    if (selected == null)
    {
      setStatus("Vælg en liste først");
      return;
    }
    if (isStandardList(selected))
    {
      setStatus("Standardlister kan ikke slettes");
      return;
    }
    if (confirm("Slet listen \"" + selected + "\"?"))
    {
      try
      {
        model.removeList(selected);
        loadLists();
        namedListView.getSelectionModel().selectFirst();
        setStatus("Listen er slettet");
      }
      catch (Exception e)
      {
        setStatus(e.getMessage());
      }
    }
  }
  @FXML private void handleNewMovie()
  {
    viewHandler.openView("movie");
    setStatus("Ny film: vinduet er ikke lavet endnu");
  }

  @FXML private void handleNewSeries()
  {
    viewHandler.openView("series");
    setStatus("Ny serie: vinduet er ikke lavet endnu");
  }

  @FXML private void handleNewAnime()
  {
    viewHandler.openView("anime");
    setStatus("Ny anime: vinduet er ikke lavet endnu");
  }
  @FXML private void handleOpenSelected()
  {
    MsaTableData selected = getSelectedRow();
    if (selected == null)
    {
      return;
    }
    // TODO: gem det valgte i ViewState og kald viewHandler.openView("details");
    setStatus("Åbn \"" + selected.getTitleProperty().get() + "\": vinduet er ikke lavet endnu");
  }
  @FXML private void handleAddToUserList()
  {
    MsaTableData selected = getSelectedRow();
    if (selected == null)
    {
      return;
    }
    ObservableList<String> userLists = FXCollections.observableArrayList();
    for (String name : namedListView.getItems())
    {
      if (!isStandardList(name))
      {
        userLists.add(name);
      }
    }
    if (userLists.isEmpty())
    {
      setStatus("Du har ingen egne lister endnu. Opret en først");
      return;
    }
    ChoiceDialog<String> dialog = new ChoiceDialog<>(userLists.get(0), userLists);
    dialog.setTitle("Tilføj til liste");
    dialog.setHeaderText("Tilføj \"" + selected.getTitleProperty().get() + "\" til:");
    Optional<String> result = dialog.showAndWait();

    if (result.isPresent())
    {
      try
      {
        // TODO(model): model.addToList(result.get(), <den valgte titel>);
        setStatus("Tilføjet til \"" + result.get() + "\"");
      }
      catch (Exception e)
      {
        setStatus(e.getMessage());
      }
    }
  }
  @FXML private void handleRemoveFromUserList()
  {
    MsaTableData selected = getSelectedRow();
    String listName = namedListView.getSelectionModel().getSelectedItem();
    if (selected == null || listName == null)
    {
      return;
    }
    try
    {
      // TODO(model): model.removeFromList(listName, <den valgte titel>);
      loadRows();
      applyFilterAndSort();
      setStatus("Fjernet fra \"" + listName + "\"");
    }
    catch (Exception e)
    {
      setStatus(e.getMessage());
    }
  }
  @FXML private void handleDeleteMSA()
  {
    MsaTableData selected = getSelectedRow();
    if (selected == null)
    {
      return;
    }
    if (confirm("Slet \"" + selected.getTitleProperty().get() + "\" permanent?"))
    {
      try
      {
        // TODO(model): model.deleteMSA(<den valgte titel>);
        loadRows();
        applyFilterAndSort();
        setStatus("Titlen er slettet");
      }
      catch (Exception e)
      {
        setStatus(e.getMessage());
      }
    }
  }
  private boolean isStandardList(String listName)
  {
    return model.isStandardList(listName);
  }
}
