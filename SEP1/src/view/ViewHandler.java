package view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.stage.Stage;
import model.*;
import mediator.*;

public class ViewHandler
{
  private Scene currentScene;
  private Stage primaryStage;
  private oversigtModel model;

  // Gemmer controlleren, så FXML kun loades én gang
  private MainController mainViewController;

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

  // Loader FXML første gang, og kalder reset() de følgende gang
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
    if (AnimeController == null)
    {
      try
      {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource(fxmlFile));
        Region root = loader.load();
        AnimeController = loader.getController();
        AnimeController.init(this, model, root);
      }
      catch (Exception e)
      {
        e.printStackTrace();
      }
    }
    else
    {
      AnimeController.reset();
    }
    return AnimeController.getRoot();
  }
  private Region loadSeriesView(String fxmlFile)
  {
    if (SerieController == null)
    {
      try
      {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource(fxmlFile));
        Region root = loader.load();
        view.SerieController = loader.getController();
        SerieController.init(this, model, root);
      }
      catch (Exception e)
      {
        e.printStackTrace();
      }
    }
    else
    {
      SerieController.reset();
    }
    return SerieController.getRoot();
  }
  private Region loadMovieView(String fxmlFile)
  {
    if (MovieController == null)
    {
      try
      {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource(fxmlFile));
        Region root = loader.load();
        view.MovieController = loader.getController();
        MovieController.init(this, model, root);
      }
      catch (Exception e)
      {
        e.printStackTrace();
      }
    }
    else
    {
      MovieController.reset();
    }
    return MovieController.getRoot();
  }

}