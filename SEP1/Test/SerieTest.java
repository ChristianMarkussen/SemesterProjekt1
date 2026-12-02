import model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SerieTest
{
  @Test void getSeason()
  {
    Anime anime1 = new Anime("One Piece");
    assertEquals(1, anime1.getSeasons().size());
  }
  @Test void addSeason()
  {
    Anime anime1 = new Anime("One Piece");
    anime1.addSeason(new Season(1,800,100));
    assertEquals(2, anime1.getSeasons().size());
  }
  @Test void removeSeason()
  {
    Anime anime1 = new Anime("One Piece");
    anime1.removeSeason(new Season(1,800,100));
    assertEquals(1, anime1.getSeasons().size());
  }
  @Test void getSeasons()
  {
    Anime anime1 = new Anime("One Piece");
    anime1.getSeasons();
    assertEquals(1, anime1.getSeasons().size());
  }
  @Test void getType_Anime()
  {
    Anime anime1 = new Anime("One piece");
    assertEquals("model.Anime", anime1.getType());
  }
  @Test void getType_Series()
  {
    Series anime1 = new Series("One piece");
    assertEquals("model.Series", anime1.getType());
  }
  @Test void equalsAnime()
  {
    ProductionStudio yes = new ProductionStudio("Toey Animation");

    Anime type = new Anime("One piece", 3, "Finde One Piece", "Okay", 1997, true,
        WatchStatus.hasWatched, true, yes);

    Anime type2 = new Anime("One piece", 3, "Finde One Piece", "Okay", 1997, true,
        WatchStatus.hasWatched, true, yes);

    assertTrue(type.equals(type2));
  }
  @Test void equalsSerie()
  {
    ProductionStudio studio = new ProductionStudio("Toey Animation");

    Series type = new Series("One piece", 3, "Finde One Piece", "okay", 1997,
        true, WatchStatus.hasWatched, true, studio);

    Series type2 = new Series("One piece", 3, "Finde One Piece", "okay", 1997,
        true, WatchStatus.hasWatched, true, studio);

    assertTrue(type.equals(type2));
  }
}