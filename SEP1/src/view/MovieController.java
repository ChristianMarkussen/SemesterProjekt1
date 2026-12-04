package view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Region;
import model.*;
import java.time.Year;
import java.time.LocalDate;
import java.util.ArrayList;

import static model.WatchStatus.hasWatched;

public class MovieController
{
    @FXML private Label headerLabel;

    @FXML private TextField titleField;
    @FXML private Spinner<Integer> releaseYearSpinner;
    @FXML private Spinner<Integer> ratingSpinner;
    @FXML private TextField productionStudioField;
    @FXML private DatePicker dateAddedPicker;

    @FXML private CheckBox favoriteCheckBox;
    @FXML private RadioButton hasWatchedRadiobutton;
    @FXML private RadioButton wantToWatchRadiobutton;
    @FXML private CheckBox pinnedCheckBox;

    @FXML private TextArea descriptionArea;
    @FXML private TextArea commentArea;

    @FXML private Spinner<Integer> runtimeSpinner;

    @FXML private ListView<Genre> genreListView;

    @FXML private ListView<Actor> actorListView;
    @FXML private TextField actorNameField;
    @FXML private ComboBox<ActorType> actorTypeComboBox;

    @FXML protected ToggleGroup watchStatus;

    @FXML private ListView<Director> directorListView;
    @FXML private TextField directorNameField;

    protected ObservableList<Season> seasons = FXCollections.observableArrayList();
    protected ObservableList<Actor> actors = FXCollections.observableArrayList();
    protected ObservableList<Director> directors = FXCollections.observableArrayList();

    private Region root;
    private ViewHandler viewHandler;
    private oversigtModel model;
    private Movie movieBeingEdited;

    public void init(ViewHandler viewHandler, oversigtModel model, Region root)
    {
        this.viewHandler = viewHandler;
        this.model = model;
        this.root = root;
        reset();
    }

    public void reset()
    {
        MSA selected = viewHandler.getViewState().getSelectedMSA();
        movieBeingEdited = (selected instanceof Movie) ? (Movie) selected : null;

        if (movieBeingEdited != null)
        {
            fillFieldsFrom(movieBeingEdited);
        }
        else
        {
            clearFields();
        }
    }

    protected void fillFieldsFrom(Movie m)
    {
        titleField.setText(m.getTitle());
        ratingSpinner.getValueFactory().setValue((int) m.getRating());
        releaseYearSpinner.getValueFactory().setValue(m.getReleaseYear());
        descriptionArea.setText(m.getDescription());
        commentArea.setText(m.getComment());
        favoriteCheckBox.setSelected(m.isFavorite());
        pinnedCheckBox.setSelected(m.isPinned());
        dateAddedPicker.setValue(m.getDateAdded());

        ProductionStudio studio = m.productionStudio();
        productionStudioField.setText(studio == null ? "" : studio.getName());

        switch (m.getWatchStatus()) {
            case wantToWatch -> wantToWatchRadiobutton.setSelected(true);
            case hasWatched -> hasWatchedRadiobutton.setSelected(true);
            default -> watchStatus.selectToggle(null);
        }

        actors.setAll(m.getActors());
        directors.setAll(m.getDirectors());

        genreListView.getSelectionModel().clearSelection();
        for (Genre g : m.getGenres())
        {
            genreListView.getSelectionModel().select(g);
        }
    }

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
        actors.clear();
        directors.clear();
        genreListView.getSelectionModel().clearSelection();

        releaseYearSpinner.getValueFactory().setValue(LocalDate.now().getYear());
        ratingSpinner.getValueFactory().setValue(5);
        dateAddedPicker.setValue(LocalDate.now());
    }

    public Region getRoot(){
        return root;
    }

    @FXML
    private void initialize()
    {
        ratingSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1,10,1));
        releaseYearSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, Year.now().getValue(),Year.now().getValue()));
        runtimeSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, Integer.MAX_VALUE, 90));

        dateAddedPicker.setValue(LocalDate.now());

        genreListView.getItems().addAll(Genre.values());

        actorTypeComboBox.getItems().addAll(ActorType.values());

        genreListView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

        actorTypeComboBox.getItems().addAll(ActorType.values());

        /*hasWatchedCheckBox.setOnAction(event ->
        {
            if (hasWatchedCheckBox.isSelected())
            {
                wantToWatchCheckBox.setSelected(false);
            }
        });

        wantToWatchCheckBox.setOnAction(event ->
        {
            if (wantToWatchCheckBox.isSelected())
            {
                hasWatchedCheckBox.setSelected(false);
            }
        });*/
    }

    private void showError(String message)
    {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setHeaderText(message);
        alert.showAndWait();
    }

    @FXML
    private void handleAddActor()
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

    @FXML
    private void handleRemoveActor()
    {
        Actor selected = actorListView.getSelectionModel().getSelectedItem();
        if (selected != null)
        {
            actors.remove(selected);
        }
    }

    @FXML
    private void handleAddDirector()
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

    @FXML
    private void handleRemoveDirector()
    {
        Director selected = directorListView.getSelectionModel().getSelectedItem();
        if (selected != null)
        {
            directors.remove(selected);
        }
    }

    @FXML
    private void handleCancel()
    {
        viewHandler.openView("main");
    }

    @FXML
    private void handleSave()
    {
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
            int runtime = runtimeSpinner.getValue();

            Movie movie = (movieBeingEdited == null)
                ? createNewMovie(runtime, title, rating, description, comment, releaseYear,
                favorite, status, isPinned, productionStudio)
                : movieBeingEdited;

            movie.setTitle(title);
            movie.setRating(rating);
            movie.setDescription(description);
            movie.setComment(comment);
            movie.setReleaseYear(releaseYear);
            movie.setFavorite(favorite);
            movie.setPinned(isPinned);
            movie.setProductionStudio(productionStudio);
            movie.setWatchStatus(status);

            for (Genre g : new ArrayList<>(movie.getGenres())) movie.removeGenre(g);
            for (Genre g : genreListView.getSelectionModel().getSelectedItems()) movie.addGenre(g);

            for (Actor a : new ArrayList<>(movie.getActors())) movie.removeActor(a);
            for (Actor a : actors) movie.addActor(a);

            for (Director d : new ArrayList<>(movie.getDirectors())) movie.removeDirector(d);
            for (Director d : directors) movie.addDirector(d);

            if (movieBeingEdited == null)
            {
                model.addMSA(movie);
            }
            else
            {
                model.saveToJson();
            }

            viewHandler.openView("main");
        }
    }
    public Movie createNewMovie(int runtime ,String title, int rating, String description,
        String comment, int releaseYear, boolean favorite, WatchStatus watchStatus,
        boolean isPinned, ProductionStudio productionStudio){
        return new Movie(runtime, title, rating, description, comment, releaseYear, favorite, watchStatus, isPinned, productionStudio);
    }
}