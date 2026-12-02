package model;

import java.time.LocalDate;
import java.time.Year;
import java.util.ArrayList;
import java.util.Objects;

public abstract class MSA
{
  private String title;
  private int rating;
  private String description;
  private String comment;
  private int releaseYear;
  private boolean favorite;
  private boolean isPinned;
  private LocalDate dateAdded;

  private ProductionStudio productionStudio;
  private ArrayList<Director> directors;
  private ArrayList<Genre> genres;
  private ArrayList<Actor> actors;
  private WatchStatus watchStatus;

  private static final int DESCRIPTION_MAX_LENGTH = 250;
  private static final int COMMENT_MAX_LENGTH = 100;

  public MSA(String title){
    setTitle(title);
    setWatchStatus(WatchStatus.noStatus);
    this.directors = new ArrayList<>();
    this.actors = new ArrayList<>();
    this.genres = new ArrayList<>();
    this.dateAdded = LocalDate.now();
  }

  public MSA(String title, int rating, String description, String comment, int releaseYear, boolean favorite, WatchStatus watchStatus, boolean isPinned, ProductionStudio productionStudio){
    setTitle(title);
    setRating(rating);
    setDescription(description);
    setComment(comment);
    setReleaseYear(releaseYear);
    setFavorite(favorite);
    setWatchStatus(watchStatus);
    setPinned(isPinned);
    setProductionStudio(productionStudio);

    this.dateAdded = LocalDate.now();

    
    this.directors = new ArrayList<>();
    this.actors = new ArrayList<>();
    this.genres = new ArrayList<>();
  }

  public void setTitle(String title){
    if (title == null || title.isBlank()){
      throw new IllegalArgumentException("Has to have a title");
    }
    this.title = title;
  }

  public void setRating(int rating){
    if (rating < 1 || rating > 10){
      throw new IllegalArgumentException("Rating out of bounds");
    }
    this.rating = rating;
  }

  public void setDescription(String description){
    if (description != null && description.length() > DESCRIPTION_MAX_LENGTH){
      throw new IllegalArgumentException("Description too long");
    }
    this.description = description;
  }

  public void setComment(String comment){
    if (comment != null && comment.length() > COMMENT_MAX_LENGTH){
      throw new IllegalArgumentException("Comment too long");
    }
    this.comment = comment;
  }

  public void setReleaseYear(int releaseYear){
    if (releaseYear < 0 || releaseYear > Year.now().getValue()){
      throw new IllegalArgumentException("Year cannot be negative or in the future");
    }
    this.releaseYear = releaseYear;
  }

  public void setFavorite(boolean favorite){
    this.favorite = favorite;
  }

  public void setWatchStatus(WatchStatus watchStatus){
    if (watchStatus == null){
      throw new IllegalArgumentException("Watch status cannot be null");
    }
    this.watchStatus = watchStatus;
  }

  public void setPinned(boolean isPinned){
    this.isPinned = isPinned;
  }

  public String getTitle(){
    return title;
  }

  public int getRating(){
    return rating;
  }

  public String getDescription(){
    return description;
  }

  public String getComment(){
    return comment;
  }

  public int getReleaseYear(){
    return releaseYear;
  }

  public boolean isFavorite(){
    return favorite;
  }

  public WatchStatus getWatchStatus() {
    return watchStatus;
  }

  public boolean isPinned(){
    return isPinned;
  }

  public void addActor(Actor actor){
    if (actor == null){
      throw new IllegalArgumentException("model.Actor cannot be null");
    }
    if (actors.contains(actor)){
      throw new IllegalArgumentException("model.Actor is already in the list");
    }
    actors.add(actor);
  }

  public void addActors(ArrayList<Actor> actors){
    if (actors == null){
      throw new IllegalArgumentException("Actors cannot be null");
    }
    for (Actor actor : actors){
      addActor(actor);
    }
  }
  public void removeActor(Actor actor){
    actors.remove(actor);
  }
  public ArrayList<Actor> getActors(){
    return new ArrayList<>(actors);
  }

  public void addDirector(Director director){
    if (director == null){
      throw new IllegalArgumentException("model.Director cannot be null");
    }
    if (directors.contains(director)){
      throw new IllegalArgumentException("model.Director is already in the list");
    }
    directors.add(director);
  }

  public void addDirectors(ArrayList<Director> directors){
    if (directors == null){
      throw new IllegalArgumentException("model.Director cannot be null");
    }
    for (Director director : directors){
      addDirector(director);
    }
  }
  public void removeDirector(Director director){
    directors.remove(director);
  }
  public ArrayList<Director> getDirectors(){
    return new ArrayList<>(directors);
  }
  public void setProductionStudio(ProductionStudio productionStudio){
    this.productionStudio = productionStudio;
  }
  public ProductionStudio productionStudio(){
    return productionStudio;
  }
  public void addGenre(Genre genre){
    genres.add(genre);
  }
  public void removeGenre(Genre genre){
    genres.remove(genre);
  }
  public ArrayList<Genre> getGenres(){
    return new ArrayList<>(genres);
  }

  public LocalDate getDateAdded(){
    return dateAdded;
  }
  public void setDateAdded(LocalDate date){
    this.dateAdded = date;
  }
  public boolean isAddedBefore(LocalDate date){
    if (date == null){
      throw new IllegalArgumentException("Date cannot be null");
    }
    return dateAdded.isBefore(date);
  }
  @Override public boolean equals(Object obj){
    if (obj == null || getClass() != obj.getClass()){
      return false;
    }
    MSA other = (MSA)obj;
    return Objects.equals(title, other.title)
        && rating == other.rating
        && Objects.equals(description, other.description)
        && Objects.equals(comment, other.comment)
        && releaseYear == other.releaseYear
        && favorite == other.favorite
        && watchStatus == other.watchStatus
        && isPinned == other.isPinned
        && Objects.equals(dateAdded, other.dateAdded)
        && actors.equals(other.actors)
        && directors.equals(other.directors)
        && genres.equals(other.genres)
        && Objects.equals(productionStudio, other.productionStudio);}
}