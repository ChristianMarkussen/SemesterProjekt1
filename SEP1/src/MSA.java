import java.time.LocalDate;
import java.util.ArrayList;

public class MSA
{
  private String title;
  private double rating;
  private String description;
  private String comment;
  private int releaseYear;
  private boolean favorite;
  private boolean hasWatched;
  private boolean wantToWatch;
  private boolean isPinned;
  private LocalDate dateAdded;

  private ArrayList<Director> director;
  private ProductionStudio productionStudio;
  private ArrayList<Genre> genres;
  private ArrayList<Actor> actors;

  public MSA(String title, double rating, String description, String comment, int releaseYear, boolean favorite, boolean hasWatched, boolean wantToWatch, boolean isPinned, LocalDate dateAdded, ProductionStudio productionStudio){

  }
}
