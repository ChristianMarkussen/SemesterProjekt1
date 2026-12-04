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
  @FXML protected RadioButton hasWatchedRadiobutton;
  @FXML protected RadioButton wantToWatchRadiobutton;
  @FXML protected CheckBox pinnedCheckBox;
  @FXML protected TextArea descriptionArea;
  @FXML protected TextArea commentArea;
  @FXML protected ListView<Genre> genreListView;
  @FXML protected ListView<Actor> actorListView;
  @FXML protected TextField actorNameField;
  @FXML protected ComboBox<ActorType> actorTypeComboBox;
  @FXML protected ListView<Director> directorListView;
  @FXML protected TextField directorNameField;

  @FXML protected void handleCancel()
  {
    viewHandler.openView("main");
  }

  @FXML protected void handleAddActor()
  {
    String name = actorNameField.getText().trim();
    ActorType type = actorTypeComboBox.getValue();
    if (type == null || name.isBlank())
    {
      return;
    }
    Actor actor = new Actor(name, type);
    if (!actors.contains(actor))
    {
      actors.add(actor);
    }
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

  @FXML protected void handleAddDirector()
  {
    String name = directorNameField.getText().trim();
    if (name.isBlank())
    {
      return;
    }
    Director director = new Director(name);
    if (!directors.contains(director))
    {
      directors.add(director);
    }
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

  @FXML protected void handleSave()
  {
    String title = titleField.getText().trim();
    String description = descriptionArea.getText();
    String comment = commentArea.getText();

    if (title.isBlank())
    {
      showError("Titlen må ikke være tom");
      return;
    }
    if (description != null && description.length() > 250)
    {
      showError("Beskrivelsen må højst være 250 tegn.");
      return;
    }
    if (comment != null && comment.length() > 100)
    {
      showError("Kommentaren må højst være 100 tegn.");
      return;
    }
    MSA msa = state.getSelectedMSA();
    boolean isNew = (msa == null);
    if (isNew)
    {
      msa = createNew(title);
    }
    try
    {
      msa.setTitle(title);
      msa.setReleaseYear(releaseYearSpinner.getValue());
      msa.setRating(ratingSpinner.getValue());
      msa.setDescription(description);
      msa.setComment(comment);
      msa.setFavorite(favoriteCheckBox.isSelected());
      msa.setPinned(pinnedCheckBox.isSelected());
      if (hasWatchedRadiobutton.isSelected())
      {
        msa.setWatchStatus(WatchStatus.hasWatched);
      }
      else if (wantToWatchRadiobutton.isSelected())
      {
        msa.setWatchStatus(WatchStatus.wantToWatch);
      }
      else
      {
        msa.setWatchStatus(WatchStatus.noStatus);
      }
      String studio = productionStudioField.getText().trim();
      if (studio.isBlank())
      {
        msa.setProductionStudio(null);
      }
      else
      {
        msa.setProductionStudio(new ProductionStudio(studio));
      }
      for (Genre genre : msa.getGenres())
      {
        msa.removeGenre(genre);
      }
      for (Genre genre : genreListView.getSelectionModel().getSelectedItems())
      {
        msa.addGenre(genre);
      }
      for (Actor actor : msa.getActors())
      {
        msa.removeActor(actor);
      }
      for (Actor actor : actors)
      {
        msa.addActor(actor);
      }
      for (Director director : msa.getDirectors())
      {
        msa.removeDirector(director);
      }
      for (Director director : directors)
      {
        msa.addDirector(director);
      }
      saveTypeSpecific(msa);
      if (isNew)
      {
        model.addMSA(msa);
      }
      viewHandler.openView("main");
    }
    catch (IllegalArgumentException e)
    {
      showError(e.getMessage());
    }
  }

  private void showError(String message)
  {
    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle("Fejl");
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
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
    hasWatchedRadiobutton.setToggleGroup(watchStatusGroup);
    wantToWatchRadiobutton.setToggleGroup(watchStatusGroup);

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
      hasWatchedRadiobutton.setSelected(false);
      wantToWatchRadiobutton.setSelected(false);
      pinnedCheckBox.setSelected(false);
      commentArea.clear();
      genreListView.getSelectionModel().clearSelection();
      actors.clear();
      actorNameField.clear();
      actorTypeComboBox.getSelectionModel().selectFirst();
      directors.clear();
      directorNameField.clear();
      clearTypeSpecific();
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
      hasWatchedRadiobutton.setSelected(
          msa.getWatchStatus() == WatchStatus.hasWatched);
      wantToWatchRadiobutton.setSelected(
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
      fillTypeSpecific(msa);
    }
  }

  public Region getRoot()
  {
    return root;
  }

  protected ViewHandler getViewHandler()
  {
    return viewHandler;
  }

  protected oversigtModel getModel()
  {
    return model;
  }

  protected ViewState getState()
  {
    return state;
  }

  protected abstract MSA createNew(String title);
  protected abstract void clearTypeSpecific();
  protected abstract void fillTypeSpecific(MSA msa);
  protected abstract void saveTypeSpecific(MSA msa);
}
