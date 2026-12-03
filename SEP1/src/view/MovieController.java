package view;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.*;
import java.time.Year;
import java.time.LocalDate;

public class MovieController
{
    @FXML private Label headerLabel;

    @FXML private TextField titleField;
    @FXML private Spinner<Integer> releaseYearSpinner;
    @FXML private Spinner<Integer> ratingSpinner;
    @FXML private TextField productionStudioField;
    @FXML private DatePicker dateAddedPicker;

    @FXML private CheckBox favoriteCheckBox;
    @FXML private RadioButton hasWatchedCheckBox;
    @FXML private RadioButton wantToWatchCheckBox;
    @FXML private CheckBox pinnedCheckBox;

    @FXML private TextArea descriptionArea;
    @FXML private TextArea commentArea;

    @FXML private Spinner<Integer> runtimeSpinner;

    @FXML private ListView<Genre> genreListView;

    @FXML private ListView<Actor> actorListView;
    @FXML private TextField actorNameField;
    @FXML private ComboBox<ActorType> actorTypeComboBox;

    @FXML private ListView<Director> directorListView;
    @FXML private TextField directorNameField;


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

        hasWatchedCheckBox.setOnAction(event ->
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
        });
    }



    @FXML
    private void handleAddActor()
    {
        String name = actorNameField.getText();
        ActorType actorType = actorTypeComboBox.getValue();

        Actor actor = new Actor(name, actorType);
        actorListView.getItems().add(actor);
        actorNameField.clear();
    }

    @FXML
    private void handleRemoveActor()
    {

    }

    @FXML
    private void handleAddDirector()
    {

    }

    @FXML
    private void handleRemoveDirector()
    {

    }

    @FXML
    private void handleCancel()
    {

    }

    @FXML
    private void handleSave()
    {

    }

}