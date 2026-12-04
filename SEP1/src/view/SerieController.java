package view;

import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Region;
import model.*;

import java.time.LocalDate;
import java.util.ArrayList;

public abstract class SerieController
{
    @FXML protected Label headerLabel;
    @FXML protected TextField titleField;
    @FXML protected Spinner<Integer> releaseYearSpinner;
    @FXML protected Spinner<Integer> ratingSpinner;
    @FXML protected TextField productionStudioField;
    @FXML protected DatePicker dateAddedPicker;
    @FXML protected CheckBox favoriteCheckBox;
    @FXML protected CheckBox pinnedCheckBox;
    @FXML protected ToggleGroup watchStatus;
    @FXML protected RadioButton hasWatchedRadiobutton;
    @FXML protected RadioButton wantToWatchRadiobutton;
    @FXML protected TextArea descriptionArea;
    @FXML protected TextArea commentArea;
    @FXML protected TableView<Season> seasonTable;
    @FXML protected TableColumn<Season, Integer> seasonNumberColumn, episodesColumn, avgRuntimeColumn;
    @FXML protected Spinner<Integer> newEpisodesSpinner;
    @FXML protected Spinner<Integer> newAvgRuntimeSpinner;
    @FXML protected ListView<Genre> genreListView;
    @FXML protected ListView<Actor> actorListView;
    @FXML protected TextField actorNameField;
    @FXML protected ComboBox<ActorType> actorTypeComboBox;
    @FXML protected ListView<Director> directorListView;
    @FXML protected TextField directorNameField;

    protected ObservableList<Season> seasons = FXCollections.observableArrayList();
    protected ObservableList<Actor> actors = FXCollections.observableArrayList();
    protected ObservableList<Director> directors = FXCollections.observableArrayList();

    private Region root;
    private ViewHandler viewHandler;
    private oversigtModel model;
    private Serie serieBeingEdited;

    // Kaldes automatisk af FXMLLoader (før init, så brug ikke model her)
    @FXML protected void initialize()
    {
        releaseYearSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
            1900, LocalDate.now().getYear(), LocalDate.now().getYear(), 1));
        ratingSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 10, 5, 1));
        newEpisodesSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 2500, 12));
        newAvgRuntimeSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 51420, 20));

        genreListView.setItems(FXCollections.observableArrayList(Genre.values()));
        genreListView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        actorTypeComboBox.setItems(FXCollections.observableArrayList(ActorType.values()));

        seasonNumberColumn.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getSeasonNumber()));
        episodesColumn.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getEpisodes()));
        avgRuntimeColumn.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getAvgRunTime()));

        seasonTable.setItems(seasons);
        actorListView.setItems(actors);
        directorListView.setItems(directors);
    }

    public void init(ViewHandler viewHandler, oversigtModel model, Region root)
    {
        this.viewHandler = viewHandler;
        this.model = model;
        this.root = root;
        reset();
    }

    // Kaldes hver gang vinduet åbnes: udfyld med den valgte serie, eller ryd felterne
    public void reset()
    {
        MSA selected = viewHandler.getViewState().getSelectedMSA();
        serieBeingEdited = (selected instanceof Serie) ? (Serie) selected : null;

        if (serieBeingEdited != null)
        {
            fillFieldsFrom(serieBeingEdited);
        }
        else
        {
            clearFields();
        }
    }

    public Region getRoot()
    {
        return root;
    }

    // Underklasserne bestemmer, om der oprettes en serie eller en anime
    protected abstract Serie createNewSerie(String title, int rating, String description,
        String comment, int releaseYear, boolean favorite, WatchStatus watchStatus,
        boolean isPinned, ProductionStudio productionStudio);

    private void clearFields()
    {
        titleField.clear();
        descriptionArea.clear();
        commentArea.clear();
        productionStudioField.clear();
        actorNameField.clear();
        directorNameField.clear();
        favoriteCheckBox.setSelected(false);
        pinnedCheckBox.setSelected(false);
        watchStatus.selectToggle(null);
        seasons.clear();
        actors.clear();
        directors.clear();
        genreListView.getSelectionModel().clearSelection();

        releaseYearSpinner.getValueFactory().setValue(LocalDate.now().getYear());
        ratingSpinner.getValueFactory().setValue(5);
        newEpisodesSpinner.getValueFactory().setValue(12);
        newAvgRuntimeSpinner.getValueFactory().setValue(20);
        dateAddedPicker.setValue(LocalDate.now());
    }

    protected void fillFieldsFrom(Serie s)
    {
        titleField.setText(s.getTitle());
        ratingSpinner.getValueFactory().setValue((int) s.getRating());
        releaseYearSpinner.getValueFactory().setValue(s.getReleaseYear());
        descriptionArea.setText(s.getDescription());
        commentArea.setText(s.getComment());
        favoriteCheckBox.setSelected(s.isFavorite());
        pinnedCheckBox.setSelected(s.isPinned());
        dateAddedPicker.setValue(s.getDateAdded());

        ProductionStudio studio = s.productionStudio();
        productionStudioField.setText(studio == null ? "" : studio.getName());

        switch (s.getWatchStatus())
        {
            case wantToWatch -> wantToWatchRadiobutton.setSelected(true);
            case hasWatched -> hasWatchedRadiobutton.setSelected(true);
            default -> watchStatus.selectToggle(null);
        }

        seasons.setAll(s.getSeasons());
        actors.setAll(s.getActors());
        directors.setAll(s.getDirectors());

        genreListView.getSelectionModel().clearSelection();
        for (Genre g : s.getGenres())
        {
            genreListView.getSelectionModel().select(g);
        }
    }

    private void showError(String message)
    {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setHeaderText(message);
        alert.showAndWait();
    }

    // ---------- Sæsoner ----------
    @FXML protected void handleAddSeason()
    {
        Season season = new Season(seasons.size() + 1,
            newAvgRuntimeSpinner.getValue(), newEpisodesSpinner.getValue());
        seasons.add(season);
    }

    @FXML protected void handleRemoveSeason()
    {
        Season selected = seasonTable.getSelectionModel().getSelectedItem();
        if (selected == null)
        {
            return;
        }
        seasons.remove(selected);
        for (int i = 0; i < seasons.size(); i++)
        {
            seasons.get(i).setSeasonNumber(i + 1);
        }
        seasonTable.refresh();
    }

    // ---------- Skuespillere ----------
    @FXML protected void handleAddActor()
    {
        String name = actorNameField.getText().trim();
        ActorType type = actorTypeComboBox.getValue();
        if (name.isEmpty() || type == null)
        {
            showError("Skriv et navn og vælg en type");
            return;
        }
        // ANTAGELSE: Actor har en konstruktør (navn, type)
        actors.add(new Actor(name, type));
        actorNameField.clear();
    }

    @FXML protected void handleRemoveActor()
    {
        Actor selected = actorListView.getSelectionModel().getSelectedItem();
        if (selected != null)
        {
            actors.remove(selected);
        }
    }

    // ---------- Instruktører ----------
    @FXML protected void handleAddDirector()
    {
        String name = directorNameField.getText().trim();
        if (name.isEmpty())
        {
            showError("Skriv et navn");
            return;
        }
        // ANTAGELSE: Director har en konstruktør (navn)
        directors.add(new Director(name));
        directorNameField.clear();
    }

    @FXML protected void handleRemoveDirector()
    {
        Director selected = directorListView.getSelectionModel().getSelectedItem();
        if (selected != null)
        {
            directors.remove(selected);
        }
    }

    // ---------- Annullér og gem ----------
    @FXML protected void handleCancel()
    {
        viewHandler.openView("main");
    }

    @FXML protected void handleSave()
    {
        String title = titleField.getText().trim();
        if (title.isEmpty())
        {
            showError("Titel må ikke være tom");
            return;
        }

        int rating = ratingSpinner.getValue();
        String description = descriptionArea.getText();
        String comment = commentArea.getText();
        int releaseYear = releaseYearSpinner.getValue();
        boolean favorite = favoriteCheckBox.isSelected();
        boolean isPinned = pinnedCheckBox.isSelected();

        WatchStatus status = wantToWatchRadiobutton.isSelected() ? WatchStatus.wantToWatch
            : hasWatchedRadiobutton.isSelected() ? WatchStatus.hasWatched
            : WatchStatus.noStatus;

        String studioName = productionStudioField.getText().trim();
        ProductionStudio productionStudio = studioName.isEmpty() ? null : new ProductionStudio(studioName);

        Serie serie = (serieBeingEdited == null)
            ? createNewSerie(title, rating, description, comment, releaseYear,
            favorite, status, isPinned, productionStudio)
            : serieBeingEdited;

        serie.setTitle(title);
        serie.setRating(rating);
        serie.setDescription(description);
        serie.setComment(comment);
        serie.setReleaseYear(releaseYear);
        serie.setFavorite(favorite);
        serie.setPinned(isPinned);
        serie.setProductionStudio(productionStudio);
        // ANTAGELSE: Serie har setWatchStatus
        serie.setWatchStatus(status);

        for (Season s : new ArrayList<>(serie.getSeasons())) serie.removeSeason(s);
        for (Season s : seasons) serie.addSeason(s);

        for (Genre g : new ArrayList<>(serie.getGenres())) serie.removeGenre(g);
        for (Genre g : genreListView.getSelectionModel().getSelectedItems()) serie.addGenre(g);

        for (Actor a : new ArrayList<>(serie.getActors())) serie.removeActor(a);
        for (Actor a : actors) serie.addActor(a);

        for (Director d : new ArrayList<>(serie.getDirectors())) serie.removeDirector(d);
        for (Director d : directors) serie.addDirector(d);

        if (serieBeingEdited == null)
        {
            model.addMSA(serie);
        }
        else
        {
            model.saveToJson();
        }

        viewHandler.openView("main");
    }
}