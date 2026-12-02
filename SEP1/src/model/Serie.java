package model;

import java.util.ArrayList;

public abstract class Serie extends MSA
{
  private ArrayList<Season> seasons;
  private static final int DEFAULT_NUMBER_OF_SEASONS = 1;

  public Serie(String title)
  {
    super(title);
    seasons = new ArrayList<>();
    addSeason(new Season(DEFAULT_NUMBER_OF_SEASONS, 20, 1));
  }

  public Serie(String title, int rating, String description, String comment, int releaseYear, boolean favorite, WatchStatus watchStatus, boolean isPinned, ProductionStudio productionStudio){
    super(title, rating, description, comment, releaseYear, favorite, watchStatus, isPinned, productionStudio);
    seasons = new ArrayList<>();
    addSeason(new Season(DEFAULT_NUMBER_OF_SEASONS, 20, 1));
  }


  public Season getSeason(int index)
  {
    return seasons.get(index);
  }

  public void addSeason(Season season)
  {
    seasons.add(season);
  }

  public void removeSeason(Season season)
  {
    seasons.remove(season);
  }

  public ArrayList<Season> getSeasons()
  {
    return seasons;
  }

  public abstract String getType();

  @Override public boolean equals(Object obj)
  {
    if (obj == null || getClass() != obj.getClass())
    {
      return false;
    }
    Serie other = (Serie) obj;
    return seasons.equals(other.seasons) && super.equals(obj);
  }
}
