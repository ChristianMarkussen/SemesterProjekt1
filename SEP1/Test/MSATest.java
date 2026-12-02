import model.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class MSATest
{
  @Test void MSARuntimeActorTest(){
    ProductionStudio pro = new ProductionStudio("pro");
    MSA cars = new Movie(100,"cars",9,"","",2005,false,WatchStatus.hasWatched,false,pro);
    assertEquals("1h, 40min",((Movie) cars).runtimeString());
    Actor RDJ = new Actor("RDJ",ActorType.Actor);
    cars.addActor(RDJ);
    assertEquals("RDJ",cars.getActors().getFirst().getName());
  }

  @Test void MSAActorTest(){
    ProductionStudio pro = new ProductionStudio("pro");
    MSA cars = new Movie(100,"cars",9,"","",2005,false,WatchStatus.hasWatched,false,pro);

    Actor RDJ = new Actor("RDJ",ActorType.Actor);
    Actor Tom = new Actor("Tom",ActorType.Actor);
    Actor Victor = new Actor("Victor",ActorType.Actor);

    ArrayList<Actor> skuespillere = new ArrayList<>();
    skuespillere.add(RDJ);
    skuespillere.add(Tom);
    skuespillere.add(Victor);

    cars.addActors(skuespillere);

    cars.removeActor(Tom);

    assertEquals("Victor",cars.getActors().get(1).getName());
  }


  @Test void MSADirectorTest(){
    ProductionStudio pro = new ProductionStudio("pro");
    MSA cars = new Movie(100,"cars",9,"","",2005,false,WatchStatus.hasWatched,false,pro);

    Director Christopher_Nolan = new Director("RDJ");
    Director idk = new Director("idk");

    ArrayList<Director> Directors = new ArrayList<>();
    Directors.add(Christopher_Nolan);
    Directors.add(idk);

    cars.addDirectors(Directors);

    assertEquals("idk",cars.getDirectors().get(1).getName());
  }

  @Test void MSA(){
    MSA cars = new Movie(100,"Cars",10,"","",2005,true, WatchStatus.noStatus,true,new ProductionStudio("pro"));
    MSA cars2 = new Movie("cars 2");
    cars.setDateAdded(LocalDate.of(2005,12,12));

    cars2.setReleaseYear(2010);
    cars2.setRating(10);
    cars2.setDescription("Very good movie");

    assertTrue(cars.isPinned());
    assertThrows(IllegalArgumentException.class,() -> ((Movie) cars).setRuntime(-10));
    assertThrows(IllegalArgumentException.class,() -> cars.setRating(0));
    assertThrows(IllegalArgumentException.class, () -> cars.setComment("Elefanter er store, kloge dyr med lange snabler. De lever i flokke, passer på ungerne og husker alt! "));
    assertThrows(IllegalArgumentException.class, () -> cars.setReleaseYear(-1));
    assertTrue(cars.isFavorite());
    assertTrue(cars.getDateAdded().isBefore(cars2.getDateAdded()));

    assertEquals("Very good movie",cars2.getDescription());
    assertEquals(10,cars2.getRating());
    assertEquals(2010,cars2.getReleaseYear());
    assertEquals(LocalDate.now(),cars2.getDateAdded());
    assertEquals("Cars",cars.getTitle());

    assertThrows(IllegalArgumentException.class, () -> cars.setTitle(""));
  }
  @Test void ratingBoundaries(){
    MSA m = new Movie("test");
    m.setRating(1);
    assertEquals(1, m.getRating());
    m.setRating(10);

    assertEquals(10, m.getRating());

    assertThrows(IllegalArgumentException.class, () -> m.setRating(0));
    assertThrows(IllegalArgumentException.class, () -> m.setRating(11));
  }

  @Test void duplicateActorThrows(){
    MSA cars = new Movie("test");
    Actor RDJ = new Actor("RDJ", ActorType.Actor);
    cars.addActor(RDJ);
    assertThrows(IllegalArgumentException.class, () -> cars.addActor(RDJ));
  }
  @Test void getActorsReturnsCopy(){
    MSA cars = new Movie("Cars");
    cars.addActor(new Actor("RDJ", ActorType.Actor));
    cars.getActors().clear();
    assertEquals(1, cars.getActors().size());
  }
  @Test void equalsWithNullFields(){
    assertEquals(new Movie("a"), new Movie("a"));
  }
}