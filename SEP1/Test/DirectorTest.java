import model.Director;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DirectorTest
{
  @Test void constructorSetsName(){
    Director d = new Director("Christopher Nolan");
    assertEquals("Christopher Nolan", d.getName());
  }

  @Test void constructorNullNameThrows(){
    assertThrows(IllegalArgumentException.class, () -> new Director(null));
  }

  @Test void constructorEmptyNameThrows(){
    assertThrows(IllegalArgumentException.class, () -> new Director(""));
  }

  @Test void constructorBlankNameThrows(){
    assertThrows(IllegalArgumentException.class, () -> new Director("   "));
  }

  @Test void setNameChangesName(){
    Director d = new Director("Nolan");
    d.setName("Spielberg");
    assertEquals("Spielberg", d.getName());
  }

  @Test void setNameNullThrows(){
    Director d = new Director("Nolan");
    assertThrows(IllegalArgumentException.class, () -> d.setName(null));
  }

  @Test void setNameEmptyThrows(){
    Director d = new Director("Nolan");
    assertThrows(IllegalArgumentException.class, () -> d.setName(""));
  }

  @Test void setNameBlankThrows(){
    Director d = new Director("Nolan");
    assertThrows(IllegalArgumentException.class, () -> d.setName("  "));
  }

  @Test void failedSetNameKeepsOldName(){
    Director d = new Director("Nolan");
    assertThrows(IllegalArgumentException.class, () -> d.setName(""));
    assertEquals("Nolan", d.getName());
  }


  @Test void toStringContainsName(){
    Director d = new Director("Nolan");
    assertEquals("Name: Nolan", d.toString());
  }

  @Test void equalsSameName(){
    assertEquals(new Director("Nolan"), new Director("Nolan"));
  }

  @Test void notEqualsDifferentName(){
    assertNotEquals(new Director("Nolan"), new Director("Spielberg"));
  }

  @Test void equalsIsCaseSensitive(){
    assertNotEquals(new Director("Nolan"), new Director("nolan"));
  }

  @Test void equalsItself(){
    Director d = new Director("Nolan");
    assertEquals(d, d);
  }

  @Test void notEqualsNull(){
    assertNotEquals(null, new Director("Nolan"));
  }

  @Test void notEqualsOtherType(){
    assertNotEquals(new Director("Nolan"), "Nolan");
  }

  @Test void equalsIsSymmetric(){
    Director a = new Director("Nolan");
    Director b = new Director("Nolan");
    assertTrue(a.equals(b));
    assertTrue(b.equals(a));
  }

  @Test void equalsAfterSetName(){
    Director a = new Director("Nolan");
    Director b = new Director("Spielberg");
    b.setName("Nolan");
    assertEquals(a, b);
  }

}