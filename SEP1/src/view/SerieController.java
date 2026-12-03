package view;

import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import mediator.OversigtModelManager;
import model.*;

import javax.swing.plaf.synth.Region;
import java.time.LocalDate;
import java.util.ArrayList;

public abstract class SerieController {
    @FXML protected Label headerLabel;
    @FXML protected TextField titleField;
    @FXML protected Spinner<Integer> releaseYearSpinner;
    @FXML protected Spinner<Integer> ratingSpinner;
    @FXML protected TextField productionStudioField;
    @FXML protected DatePicker dateAddedPicker; //HVORFOR HAR VI DENNE I FXML... har bare indsat tho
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

    protected OversigtModelManager modelManager;
    protected Serie serieBeingEdited;
    protected ObservableList<Season> seasons = FXCollections.observableArrayList();
    protected ObservableList<Actor> actors = FXCollections.observableArrayList();
    protected ObservableList<Director> directors = FXCollections.observableArrayList();

    protected Region root;
    protected ViewHandler viewHandler;

    @FXML protected void initialize(){
        releaseYearSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1900, LocalDate.now().getYear(), LocalDate.now().getYear(), 1)); //min, max, start, step
        ratingSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 10, 5, 1));
        newEpisodesSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 500, 12));
        newAvgRuntimeSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 51420, 20));

        genreListView.setItems(FXCollections.observableArrayList(Genre.values()));
        actorListView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        actorTypeComboBox.setItems(FXCollections.observableArrayList(ActorType.values()));

        seasonNumberColumn.setCellValueFactory(c ->new SimpleObjectProperty<>(c.getValue().getSeasonNumber()));
        episodesColumn.setCellValueFactory(c ->new SimpleObjectProperty<>(c.getValue().getEpisodes()));
        avgRuntimeColumn.setCellValueFactory(c ->new SimpleObjectProperty<>(c.getValue().getAvgRunTime()));

        seasonTable.setItems(seasons); //mangler implementering af state (seasons)
        actorListView.setItems(actors);
        directorListView.setItems(directors);
    }

    public void init(ViewHandler viewHandler, OversigtModelManager modelManager, Region root){
        this.viewHandler = viewHandler;
        this.modelManager = modelManager;
        this.root = root;
        reset();
    }

    public void setup(OversigtModelManager modelManager, Serie toEdit){
        this.modelManager = modelManager;
        this.serieBeingEdited = toEdit;
        if(toEdit != null){
            fillFieldsFrom(toEdit);
        }
    }

    protected abstract Serie createNewSerie(String title, int rating, String description, String comment, int releaseYear, boolean favorite, WatchStatus watchStatus, boolean isPinned, ProductionStudio productionStudio);


    protected void fillFieldsFrom(Serie s){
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

        switch (s.getWatchStatus()) {
            case wantToWatch -> wantToWatchRadiobutton.setSelected(true);
            case hasWatched  -> hasWatchedRadiobutton.setSelected(true);
            default          -> watchStatus.selectToggle(null);
        }

        seasons.setAll(s.getSeasons());
        actors.setAll(s.getActors());
        directors.setAll(s.getDirectors());

        genreListView.getSelectionModel().clearSelection();
        for (Genre g : s.getGenres()) {
            genreListView.getSelectionModel().select(g);
        }
    }

    @FXML protected void handleAddSeason(){
        String title = titleField.getText().trim();
        if(title.isEmpty()){return;} //show alert
        int rating = ratingSpinner.getValue();
        String description = descriptionArea.getText();
        String comment = commentArea.getText();
        int releaseYear = releaseYearSpinner.getValue();
        boolean favorite = favoriteCheckBox.isSelected();
        WatchStatus watchStatus = wantToWatchRadiobutton.isSelected() ? WatchStatus.wantToWatch : hasWatchedRadiobutton.isSelected() ? WatchStatus.hasWatched : WatchStatus.noStatus;

        Boolean isPinned = pinnedCheckBox.isSelected();
        String studioName = productionStudioField.getText().trim();
        ProductionStudio productionStudio = studioName.isEmpty() ? null : new ProductionStudio(studioName);

        Serie serie = (serieBeingEdited == null) ? createNewSerie(title, rating, description, comment, releaseYear, favorite, watchStatus, isPinned, productionStudio) : serieBeingEdited;

        serie.setTitle(title);
        serie.setRating(rating);
        serie.setDescription(description);
        serie.setComment(comment);
        serie.setReleaseYear(releaseYear);
        serie.setFavorite(favorite);
        serie.setPinned(isPinned);
        serie.setProductionStudio(productionStudio);

        for (Season s : new ArrayList<>(serie.getSeasons())) serie.removeSeason(s);
        for (Season s : seasons) serie.addSeason(s);

        for (Genre g : new ArrayList<>(serie.getGenres())) serie.removeGenre(g);
        for (Genre g : genreListView.getSelectionModel().getSelectedItems()) serie.addGenre(g);

        for (Actor a : new ArrayList<>(serie.getActors())) serie.removeActor(a);
        for (Actor a : actors) serie.addActor(a);

        for (Director d : new ArrayList<>(serie.getDirectors())) serie.removeDirector(d);
        for (Director d : directors) serie.addDirector(d);

        if (serieBeingEdited == null) modelManager.addMSA(serie);
        else modelManager.saveToJson();

        viewHandler.closeView();
    }

    @FXML protected void handleRemoveSeason(){
        Season season = new Season(seasons.size()+1, newAvgRuntimeSpinner.getValue(), newEpisodesSpinner.getValue());
        season.setEpisodes(newEpisodesSpinner.getValue());
        season.setAvgRunTime(newAvgRuntimeSpinner.getValue());
        seasons.add(season);
    }


    @FXML protected void handleAddActor(){
        Season selected = seasonTable.getSelectionModel().getSelectedItem();
        if(selected == null) return;
        seasons.remove(selected);
        for (int i = 0; i < seasons.size(); i++){
            seasons.get(i).setSeasonNumber(i+1);
        }
        seasonTable.refresh();
    }

    @FXML protected void handleRemoveActor(){
        //skriv kode her
    }

    @FXML protected void handleAddDirector(){
        //skriv kode her
    }

    @FXML protected void handleRemoveDirector(){
        //skriv kode her
    }

    @FXML protected void handleCancel(){
        //skriv kode her
    }

    @FXML protected void handleSave(){

    }

    public void reset(){
        if (serieBeingEdited != null) {
            fillFieldsFrom(serieBeingEdited);
        } else {
            titleField.clear();
            descriptionArea.clear();
            commentArea.clear();
            productionStudioField.clear();
            favoriteCheckBox.setSelected(false);
            pinnedCheckBox.setSelected(false);
            watchStatus.selectToggle(null);
            seasons.clear();
            actors.clear();
            directors.clear();
            genreListView.getSelectionModel().clearSelection();
            dateAddedPicker.setValue(null);
        }
    }

    protected Region getRoot(){
        return root;
    }


}
