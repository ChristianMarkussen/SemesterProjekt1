package view;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.StringProperty;

public class MsaTableData
{
  private final BooleanProperty pinned;
  private final StringProperty title;
  private final StringProperty type;
  private final IntegerProperty releaseYear;
  private final IntegerProperty rating;
  private final StringProperty genres;
  private final StringProperty dateAdded;

  public MsaTableData(boolean pinned, String title, String type,
      int releaseYear, int rating, String genres, String dateAdded)
  {
    this.pinned = new SimpleBooleanProperty(pinned);
    this.title = new SimpleStringProperty(title);
    this.type = new SimpleStringProperty(type);
    this.releaseYear = new SimpleIntegerProperty(releaseYear);
    this.rating = new SimpleIntegerProperty(rating);
    this.genres = new SimpleStringProperty(genres);
    this.dateAdded = new SimpleStringProperty(dateAdded);
  }

  public BooleanProperty getPinnedProperty() { return pinned; }
  public StringProperty getTitleProperty() { return title; }
  public StringProperty getTypeProperty() { return type; }
  public IntegerProperty getReleaseYearProperty() { return releaseYear; }
  public IntegerProperty getRatingProperty() { return rating; }
  public StringProperty getGenresProperty() { return genres; }
  public StringProperty getDateAddedProperty() { return dateAdded; }
}