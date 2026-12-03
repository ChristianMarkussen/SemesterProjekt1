package view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.stage.Stage;
import model.oversigtModel;

public class ViewHandler
{
  private Scene currentScene;
  private Stage primaryStage;
  private oversigtModel model;
  private final ViewState state = new ViewState();

  public ViewState getViewState()
  {
    return state;
  }

  // Gemmer controllerne, så hver FXML kun loades én gang
  private MainController mainViewController;
  private AnimeController animeController;
  private SeriesController seriesController;
  private MovieController movieController;

  public ViewHandler(oversigtModel model)
  {
    this.model = model;
    this.currentScene = new Scene(new Region());
  }

  // Åbner det første vindue
  public void start(Stage primaryStage)
  {
    this.primaryStage = primaryStage;
    openView("main");
  }

  // Skifter mellem vinduer
  public void openView(String id)
  {
    Region root = null;
    switch (id)
    {
      case "main":
        root = loadMainView("MainView.fxml");
        break;
      case "anime":
        root = loadAnimeView("AnimeView.fxml");
        break;
      case "series":
        root = loadSeriesView("SeriesView.fxml");
        break;
      case "movie":
        root = loadMovieView("MovieView.fxml");
        break;
    }

    if (root == null)
    {
      System.out.println("Kunne ikke åbne view: " + id);
      return;
    }

    currentScene.setRoot(root);

    String title = "";
    if (root.getUserData() != null)
    {
      title = root.getUserData().toString();
    }
    primaryStage.setTitle(title);
    primaryStage.setScene(currentScene);
    primaryStage.setWidth(root.getPrefWidth());
    primaryStage.setHeight(root.getPrefHeight());
    primaryStage.show();
  }

  public void closeView()
  {
    primaryStage.close();
  }

  // Loader FXML første gang, og kalder reset() de følgende gange
  private Region loadMainView(String fxmlFile)
  {
    if (mainViewController == null)
    {
      try
      {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource(fxmlFile));
        Region root = loader.load();
        mainViewController = loader.getController();
        mainViewController.init(this, model, root);
      }
      catch (Exception e)
      {
        e.printStackTrace();
        return null;
      }
    }
    else
    {
      mainViewController.reset();
    }
    return mainViewController.getRoot();
  }

  private Region loadAnimeView(String fxmlFile)
  {
    if (animeController == null)
    {
      try
      {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource(fxmlFile));
        Region root = loader.load();
        animeController = loader.getController();
        animeController.init(this, model, root);
      }
      catch (Exception e)
      {
        e.printStackTrace();
        return null;
      }
    }
    else
    {
      animeController.reset();
    }
    return animeController.getRoot();
  }

  private Region loadSeriesView(String fxmlFile)
  {
    if (seriesController == null)
    {
      try
      {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource(fxmlFile));
        Region root = loader.load();
        seriesController = loader.getController();
        seriesController.init(this, model, root);
      }
      catch (Exception e)
      {
        e.printStackTrace();
        return null;
      }
    }
    else
    {
      seriesController.reset();
    }
    return seriesController.getRoot();
  }

  private Region loadMovieView(String fxmlFile)
  {
    if (movieController == null)
    {
      try
      {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource(fxmlFile));
        Region root = loader.load();
        movieController = loader.getController();
        movieController.init(this, model, root);
      }
      catch (Exception e)
      {
        e.printStackTrace();
        return null;
      }
    }
    else
    {
      movieController.reset();
    }
    return movieController.getRoot();
  }
}