package view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Region;
import model.*;

import java.time.LocalDate;
import java.time.Year;

public abstract class MSADetailController
{
  @FXML protected Label headerLabel;
  @FXML protected TextField titleField;
  @FXML protected Spinner<Integer> releaseYearSpinner;
  @FXML protected Spinner<Integer> ratingSpinner;
  @FXML protected TextField productionStudioField;
  @FXML protected DatePicker dateAddedPicker;
  @FXML protected CheckBox favoriteCheckBox;
  @FXML protected RadioButton hasWatchedCheckBox;
  @FXML protected RadioButton wantToWatchCheckBox;
  @FXML protected CheckBox pinnedCheckBox;
  @FXML protected TextArea descriptionArea;
  @FXML protected TextArea commentArea;
  @FXML protected ListView<Genre> genreListView;
  @FXML protected ListView<Actor> actorListView;
  @FXML protected TextField actorNameField;
  @FXML protected ComboBox<ActorType> actorTypeComboBox;
  @FXML protected ListView<Director> directorListView;
  @FXML protected TextField directorNameField;

  @FXML protected void handleSave()
  {
  }

  @FXML protected void handleCancel()
  {
  }

  @FXML protected void handleAddActor()
  {
  }

  @FXML protected void handleRemoveActor()
  {
  }

  @FXML protected void handleAddDirector()
  {
  }

  @FXML protected void handleRemoveDirector()
  {
  }

  private ViewHandler viewHandler;
  private Region root;
  private oversigtModel model;
  private ViewState state;

  private final ObservableList<Actor> actors = FXCollections.observableArrayList();
  private final ObservableList<Director> directors = FXCollections.observableArrayList();

  public void init(ViewHandler viewHandler, oversigtModel model, Region root,
      ViewState state)
  {
    this.viewHandler = viewHandler;
    this.model = model;
    this.root = root;
    this.state = state;

    int thisYear = Year.now().getValue();
    releaseYearSpinner.setValueFactory(
        new SpinnerValueFactory.IntegerSpinnerValueFactory(1888, thisYear,
            thisYear));
    ratingSpinner.setValueFactory(
        new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 10, 5));

    genreListView.setItems(FXCollections.observableArrayList(Genre.values()));
    genreListView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

    actorTypeComboBox.setItems(
        FXCollections.observableArrayList(ActorType.values()));

    actorListView.setItems(actors);
    directorListView.setItems(directors);

    ToggleGroup watchStatusGroup = new ToggleGroup();
    hasWatchedCheckBox.setToggleGroup(watchStatusGroup);
    wantToWatchCheckBox.setToggleGroup(watchStatusGroup);

    reset();
  }

  public void reset()
  {
    MSA msa = state.getSelectedMSA();
    if (msa == null)
    {
      headerLabel.setText("Ny titel");
      titleField.clear();
      descriptionArea.clear();
      favoriteCheckBox.setSelected(false);
      productionStudioField.clear();
      releaseYearSpinner.getValueFactory().setValue(Year.now().getValue());
      ratingSpinner.getValueFactory().setValue(5);
      dateAddedPicker.setValue(LocalDate.now());
      hasWatchedCheckBox.setSelected(false);
      wantToWatchCheckBox.setSelected(false);
      pinnedCheckBox.setSelected(false);
      commentArea.clear();
      genreListView.getSelectionModel().clearSelection();
      actors.clear();
      actorNameField.clear();
      actorTypeComboBox.getSelectionModel().selectFirst();
      directors.clear();
      directorNameField.clear();
    }
    else
    {
      headerLabel.setText(msa.getTitle());
      titleField.setText(msa.getTitle());
      descriptionArea.setText(msa.getDescription());
      favoriteCheckBox.setSelected(msa.isFavorite());

      if (msa.productionStudio() != null)
      {
        productionStudioField.setText(msa.productionStudio().getName());
      }
      else
      {
        productionStudioField.clear();
      }

      if (msa.getReleaseYear() > 0)
      {
        releaseYearSpinner.getValueFactory().setValue(msa.getReleaseYear());
      }
      if (msa.getRating() > 0)
      {
        ratingSpinner.getValueFactory().setValue(msa.getRating());
      }

      dateAddedPicker.setValue(msa.getDateAdded());
      hasWatchedCheckBox.setSelected(
          msa.getWatchStatus() == WatchStatus.hasWatched);
      wantToWatchCheckBox.setSelected(
          msa.getWatchStatus() == WatchStatus.wantToWatch);
      pinnedCheckBox.setSelected(msa.isPinned());
      commentArea.setText(msa.getComment());

      genreListView.getSelectionModel().clearSelection();
      for (Genre genre : msa.getGenres())
      {
        genreListView.getSelectionModel().select(genre);
      }

      actors.setAll(msa.getActors());
      actorNameField.clear();
      actorTypeComboBox.getSelectionModel().selectFirst();
      directors.setAll(msa.getDirectors());
      directorNameField.clear();
    }
  }
}
