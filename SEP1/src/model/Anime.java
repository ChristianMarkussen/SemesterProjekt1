package model;

public class Anime extends Serie
{
  private static final String type = "model.Anime";

  public Anime(String title, int rating, String description, String comment, int releaseYear, boolean favorite, WatchStatus watchStatus, boolean isPinned, ProductionStudio productionStudio ){
    super(title,rating, description, comment, releaseYear, favorite, watchStatus, isPinned, productionStudio);
  }

  public Anime(String title)
  {
    super(title);
  }

  @Override public String getType()
  {
    return type;
  }

  @Override public boolean equals(Object obj)
  {
    if (obj == null || getClass() != obj.getClass())
    {
      return false;
    }
    Anime other =(Anime) obj;
    return super.equals(obj);
  }
}
