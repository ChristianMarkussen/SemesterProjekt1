package application;

import javafx.application.Application;
import javafx.stage.Stage;
import mediator.OversigtModelManager;
import view.ViewHandler;

public class Main extends Application
{
  @Override
  public void start(Stage stage)
  {
    OversigtModelManager model = new OversigtModelManager();
    ViewHandler viewHandler = new ViewHandler(model);
    viewHandler.start(stage);
  }

  public static void main(String[] args)
  {
    launch(args);
  }
}