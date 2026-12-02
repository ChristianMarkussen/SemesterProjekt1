package model;

public class Series extends Serie
{
  private static final String type = "model.Series";

  public Series(String title)
  {
    super(title);
  }

  public Series(String title, int rating, String description, String comment, int releaseYear, boolean favorite, WatchStatus watchStatus, boolean isPinned, ProductionStudio productionStudio){
    super(title, rating, description, comment, releaseYear, favorite, watchStatus, isPinned, productionStudio);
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
    Series other = (Series) obj;
    return super.equals(obj);
  }
}
