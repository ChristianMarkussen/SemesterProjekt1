package view;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.*;

public abstract class SerieController {
    @FXML protected Label headerLabel;
    @FXML protected TextField titleField;
    @FXML protected Spinner<Integer> releaseYearSpinner;
    @FXML protected Spinner<Double> ratingSpinner;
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
