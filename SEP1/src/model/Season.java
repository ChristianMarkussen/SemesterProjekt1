package model;

public class Season
{
  private int seasonNumber;
  private int avgRunTime;
  private int episodes;

  public Season(int seasonNumber, int avgRunTime, int episodes)
  {
    setSeasonNumber(seasonNumber);
    setAvgRunTime(avgRunTime);
    setEpisodes(episodes);
  }

  public int getSeasonNumber()
  {
    return seasonNumber;
  }

  public int getAvgRunTime()
  {
    return avgRunTime;
  }

  public int getEpisodes()
  {
    return episodes;
  }

  public void setSeasonNumber(int seasonNumber)
  {
    if (seasonNumber <= 0)
    {
      throw new IllegalArgumentException("seasons cant be 0");
    }
    this.seasonNumber = seasonNumber;
  }

  public void setAvgRunTime(int avgRunTime)
  {
    if (avgRunTime <= 0)
    {
      throw new IllegalArgumentException("average run time cant be 0");
    }
    this.avgRunTime = avgRunTime;
  }

  public void setEpisodes(int episodes)
  {
    if (episodes <= 0)
    {
      throw new IllegalArgumentException("episodes cant be 0");
    }
    this.episodes = episodes;
  }

  @Override public boolean equals(Object obj)
  {
    if (obj == null || getClass() != obj.getClass())
    {
      return false;
    }
    Season other = (Season) obj;
    return seasonNumber == other.seasonNumber && avgRunTime == other.avgRunTime
        && episodes == other.episodes;
  }
}
