import model.ProductionStudio;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductionStudioTest
{

  @Test void constructorSetsName(){
    ProductionStudio p = new ProductionStudio("Pixar");
    assertEquals("Pixar", p.getName());
  }

  @Test void constructorNullNameThrows(){
    assertThrows(IllegalArgumentException.class, () -> new ProductionStudio(null));
  }

  @Test void constructorEmptyNameThrows(){
    assertThrows(IllegalArgumentException.class, () -> new ProductionStudio(""));
  }

  @Test void constructorBlankNameThrows(){
    assertThrows(IllegalArgumentException.class, () -> new ProductionStudio("   "));
  }

  @Test void setNameChangesName(){
    ProductionStudio p = new ProductionStudio("Pixar");
    p.setName("Disney");
    assertEquals("Disney", p.getName());
  }

  @Test void setNameNullThrows(){
    ProductionStudio p = new ProductionStudio("Pixar");
    assertThrows(IllegalArgumentException.class, () -> p.setName(null));
  }

  @Test void setNameEmptyThrows(){
    ProductionStudio p = new ProductionStudio("Pixar");
    assertThrows(IllegalArgumentException.class, () -> p.setName(""));
  }

  @Test void setNameBlankThrows(){
    ProductionStudio p = new ProductionStudio("Pixar");
    assertThrows(IllegalArgumentException.class, () -> p.setName("  "));
  }

  @Test void failedSetNameKeepsOldName(){
    ProductionStudio p = new ProductionStudio("Pixar");
    assertThrows(IllegalArgumentException.class, () -> p.setName(""));
    assertEquals("Pixar", p.getName());
  }

  @Test void toStringContainsName(){
    ProductionStudio p = new ProductionStudio("Pixar");
    assertEquals("Name: Pixar", p.toString());
  }

  @Test void equalsSameName(){
    assertEquals(new ProductionStudio("Pixar"), new ProductionStudio("Pixar"));
  }

  @Test void notEqualsDifferentName(){
    assertNotEquals(new ProductionStudio("Pixar"), new ProductionStudio("Disney"));
  }

  @Test void equalsIsCaseSensitive(){
    assertNotEquals(new ProductionStudio("Pixar"), new ProductionStudio("pixar"));
  }

  @Test void equalsItself(){
    ProductionStudio p = new ProductionStudio("Pixar");
    assertEquals(p, p);
  }

  @Test void notEqualsNull(){
    assertFalse(new ProductionStudio("Pixar").equals(null));
  }

  @Test void notEqualsOtherType(){
    assertNotEquals(new ProductionStudio("Pixar"), "Pixar");
  }

  @Test void equalsIsSymmetric(){
    ProductionStudio a = new ProductionStudio("Pixar");
    ProductionStudio b = new ProductionStudio("Pixar");
    assertTrue(a.equals(b));
    assertTrue(b.equals(a));
  }

  @Test void equalsAfterSetName(){
    ProductionStudio a = new ProductionStudio("Pixar");
    ProductionStudio b = new ProductionStudio("Disney");
    b.setName("Pixar");
    assertEquals(a, b);
  }
}