package view;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.Region;
import model.Model;

public class MainController
{

  @FXML private TextField searchField;
  @FXML private ComboBox<String> genreFilterComboBox;
  @FXML private ComboBox<String> sortComboBox;

  @FXML private ListView<String> namedListView;
  @FXML private TextField newListNameField;
  @FXML private Button removeListButton;

  @FXML private Label currentListLabel;
  @FXML private TableView<MsaTableData> msaTable;
  @FXML private TableColumn<MsaTableData, Boolean> pinnedColumn;
  @FXML private TableColumn<MsaTableData, String> titleColumn;
  @FXML private TableColumn<MsaTableData, String> typeColumn;
  @FXML private TableColumn<MsaTableData, Number> releaseYearColumn;
  @FXML private TableColumn<MsaTableData, Number> ratingColumn;
  @FXML private TableColumn<MsaTableData, String> genresColumn;
  @FXML private TableColumn<MsaTableData, String> dateAddedColumn;
  @FXML private Button removeFromListButton;

  @FXML private Label statusLabel;
  @FXML private Label countLabel;

  private ViewHandler viewHandler;
  private Model model;
  private Region root;

  public MainController(){}

  public void init(ViewHandler viewHandler, Model model, Region root){
    this.viewHandler = viewHandler;
    this.model = model;
    this.root = root;
  }
}
