import model.Season;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SeasonTest
{
  @Test void getNumberSeason()
  {
  Season season = new Season(2,800,15);
  assertEquals(2, season.getSeasonNumber());
  }
  @Test void getAvgRunTime()
  {
    Season runTime = new Season(2, 800, 15);
    assertEquals(800, runTime.getAvgRunTime());
  }
  @Test void getEpisodes()
  {
    Season episodes = new Season(2, 800, 15);
    assertEquals(15, episodes.getEpisodes());
  }
  @Test void setSeasonNumber()
  {
    Season setSeason = new Season(2, 800, 15);
    setSeason.setSeasonNumber(3);
    assertEquals(3, setSeason.getSeasonNumber());
  }
  @Test void setAvgRunTime()
  {
    Season setRunTime = new Season(2, 800, 15);
    setRunTime.setAvgRunTime(300);
    assertEquals(300, setRunTime.getAvgRunTime());
  }
  @Test void setEpisodes()
  {
    Season setEpisode = new Season(2, 800, 15);
    setEpisode.setAvgRunTime(25);
    assertEquals(25, setEpisode.getAvgRunTime());
  }

  @Test void throwSeasonNumber()
  {
    assertThrows(IllegalArgumentException.class, ()-> new Season(-2,800,15));
  }
  @Test void throwAvgRunTime()
  {
    assertThrows(IllegalArgumentException.class, ()-> new Season(2,-800,15));
  }
  @Test void throwEpisodes()
  {
    assertThrows(IllegalArgumentException.class, ()-> new Season(2,800,-15));
  }

  @Test void equalsTest()
  {
    Season test1 = new Season(2, 800, 15);
    Season test2 = new Season(2,800,15);
    assertTrue(test1.equals(test2));
  }
}