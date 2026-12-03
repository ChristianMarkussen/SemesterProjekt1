package view;

import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.*;

import java.time.LocalDate;

public abstract class SerieController {
    @FXML protected Label headerLabel;
    @FXML protected TextField titleField;
    @FXML protected Spinner<Integer> releaseYearSpinner;
    @FXML protected Spinner<Integer> ratingSpinner;
    @FXML protected TextField productionStudioField;
    @FXML protected DatePicker dateAddedPicker; //HVORFOR HAR VI DENNE I FXML... har bare indsat tho
    @FXML protected CheckBox favoriteCheckBox;
    @FXML protected CheckBox hasWatchedCheckBox;
    @FXML protected CheckBox wantToWatchCheckBox;
    @FXML protected CheckBox pinnedCheckBox;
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

    @FXML protected void handleAddSeason(){
        //skriv kode her
    }

    @FXML protected void handleRemoveSeason(){
        //skriv kode her
    }

    @FXML protected void handleAddActor(){
        //skriv kode her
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
        //skriv kode her
    }


}
