import model.Anime;
import model.ProductionStudio;
import model.WatchStatus;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AnimeTest
{

  @Test void getType1()
  {
    ProductionStudio studio = new ProductionStudio("Toey Animation");

    Anime type = new Anime("One piece", 3, "Finde One Piece", "okay", 1997, true,
        WatchStatus.hasWatched, true, studio);

    assertEquals("model.Anime", type.getType());
  }
  @Test void equalsTest()
  {
    ProductionStudio yes = new ProductionStudio("Toey Animation");

    Anime type = new Anime("One piece", 3, "Finde One Piece", "Okay", 1997, true,
        WatchStatus.hasWatched, true, yes);

    Anime type2 = new Anime("One piece", 3, "Finde One Piece", "Okay", 1997, true,
        WatchStatus.hasWatched, true, yes);

    assertTrue(type.equals(type2));
  }
}