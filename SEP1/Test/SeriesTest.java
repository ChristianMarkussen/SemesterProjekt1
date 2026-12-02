import model.ProductionStudio;
import model.Series;
import model.WatchStatus;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SeriesTest
{
  @Test void getType1()
  {
    ProductionStudio yes = new ProductionStudio("Toey Animation");

    Series type = new Series("One piece", 3, "Finde One Piece", null, 1997,
        true, WatchStatus.hasWatched, true, yes);

    assertEquals("model.Series", type.getType());
  }

  @Test void equalsTest()
  {
    ProductionStudio studio = new ProductionStudio("Toey Animation");

    Series type = new Series("One piece", 3, "Finde One Piece", "okay", 1997,
        true, WatchStatus.hasWatched, true, studio);

    Series type2 = new Series("One piece", 3, "Finde One Piece", "okay", 1997,
        true, WatchStatus.hasWatched, true, studio);

    assertTrue(type.equals(type2));
  }
}