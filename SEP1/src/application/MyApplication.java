package application;

import javafx.application.Application;
import javafx.stage.Stage;
import model.*;
import mediator.*;
import view.*;

public class MyApplication extends Application
{

  public static void main(String[] args)
  {
    launch(args);
  }

  @Override public void start(Stage primaryStage)
  {
    oversigtModel model = new OversigtModelManager();
    ViewHandler viewHandler = new ViewHandler(model);
    viewHandler.start(primaryStage);
  }
}
