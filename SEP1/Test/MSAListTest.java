import org.junit.jupiter.api.Test;

import java.lang.reflect.Array;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class MSAListTest
{

  //TESTER: Konstruktør, addMSA, getMSA(index),
  @Test void getMSATest()
  {
    MSAList liste = new MSAList();
    MSA cars = new Movie(60, "Cars", 9, "Lightning macqueen", "", 2005, true, WatchStatus.wantToWatch, false,
        LocalDate.now(), new ProductionStudio("Wit Studio"));
    liste.addMSA(cars);
    assertEquals(cars, liste.getMSA(0));
  }

  //TESTER: removeMSA(msa), getSize
  @Test void removeMSA()
  {
    MSAList liste = new MSAList();
    MSA cars = new Movie(60, "Cars", 9, "Lightning macqueen", "", 2005, true, WatchStatus.wantToWatch, false,
        LocalDate.now(), new ProductionStudio("Wit Studio"));
    MSA interstellar = new Movie(179, "Interstellar", 10, "Space film", "", 2018, true, WatchStatus.hasWatched, true,
        LocalDate.now(), new ProductionStudio("Christoffer Nolan"));
    liste.addMSA(interstellar);
    liste.removeMSA(interstellar);
    assertEquals(0, liste.getSize());
  }

  //TESTER: sortByNewestReleaseYear()
  @Test void sortByNewestReleaseYear()
  {
    MSAList liste = new MSAList();
    MSA cars = new Movie(60, "Cars", 9, "Lightning macqueen", "", 2005, true, WatchStatus.wantToWatch, false,
        LocalDate.now(), new ProductionStudio("Wit Studio"));
    MSA interstellar = new Movie(179, "Interstellar", 10, "Space film", "", 2018, true, WatchStatus.hasWatched, true,
        LocalDate.now(), new ProductionStudio("Christoffer Nolan"));
    MSA spiderMan4 = new Movie(120, "Interstellar", 8, "Spider Man 4", "", 2025, false, WatchStatus.wantToWatch, false,
        LocalDate.now(), new ProductionStudio("Christoffer Nolan"));
    MSA odessey = new Movie(230, "Odessey", 5, "Warriors", "", 2026, false, WatchStatus.wantToWatch, true,
        LocalDate.now(), new ProductionStudio("Christoffer Nolan"));
    MSA homeAlone = new Movie(100, "Interstellar", 7, "Space film", "", 1990, false, WatchStatus.hasWatched, false,
        LocalDate.now(), new ProductionStudio("Christoffer Nolan"));
    liste.addMSA(cars);
    liste.addMSA(interstellar);
    liste.addMSA(spiderMan4);
    liste.addMSA(odessey);
    liste.addMSA(homeAlone);

    assertEquals(2026, liste.sortByNewestReleaseYear().get(0).getReleaseYear());
    assertEquals(2025, liste.sortByNewestReleaseYear().get(1).getReleaseYear());
    assertEquals(2018, liste.sortByNewestReleaseYear().get(2).getReleaseYear());
    assertEquals(2005, liste.sortByNewestReleaseYear().get(3).getReleaseYear());
    assertEquals(1990, liste.sortByNewestReleaseYear().get(4).getReleaseYear());
  }

  //TESTER: sortByOldestReleaseYear()
  @Test void sortByOldestReleaseYear()
  {
    MSAList liste = new MSAList();
    MSA cars = new Movie(60, "Cars", 9, "Lightning macqueen", "", 2005, true, WatchStatus.wantToWatch, false,
        LocalDate.now(), new ProductionStudio("Wit Studio"));
    MSA interstellar = new Movie(179, "Interstellar", 10, "Space film", "", 2018, true, WatchStatus.hasWatched, true,
        LocalDate.now(), new ProductionStudio("Christoffer Nolan"));
    MSA spiderMan4 = new Movie(120, "Interstellar", 8, "Spider Man 4", "", 2025, false, WatchStatus.wantToWatch, false,
        LocalDate.now(), new ProductionStudio("Christoffer Nolan"));
    MSA odessey = new Movie(230, "Odessey", 5, "Warriors", "", 2026, false, WatchStatus.wantToWatch, true,
        LocalDate.now(), new ProductionStudio("Christoffer Nolan"));
    MSA homeAlone = new Movie(100, "Interstellar", 7, "Space film", "", 1990, false, WatchStatus.hasWatched, false,
        LocalDate.now(), new ProductionStudio("Christoffer Nolan"));
    liste.addMSA(cars);
    liste.addMSA(interstellar);
    liste.addMSA(spiderMan4);
    liste.addMSA(odessey);
    liste.addMSA(homeAlone);

    assertEquals(1990, liste.sortByOldestReleaseYear().get(0).getReleaseYear());
    assertEquals(2005, liste.sortByOldestReleaseYear().get(1).getReleaseYear());
    assertEquals(2018, liste.sortByOldestReleaseYear().get(2).getReleaseYear());
    assertEquals(2025, liste.sortByOldestReleaseYear().get(3).getReleaseYear());
    assertEquals(2026, liste.sortByOldestReleaseYear().get(4).getReleaseYear());
  }


  //TESTER: sortByOldestReleaseYear()
  @Test void sortByNewestAdded()
  {
    MSAList liste = new MSAList();
    MSA cars = new Movie(60, "Cars", 9, "Lightning macqueen", "", 2005, true, WatchStatus.wantToWatch, false,
        LocalDate.of(2025, 11, 26), new ProductionStudio("Wit Studio"));
    MSA interstellar = new Movie(179, "Interstellar", 10, "Space film", "", 2018, true, WatchStatus.hasWatched, true,
        LocalDate.now(), new ProductionStudio("Christoffer Nolan"));
    MSA spiderMan4 = new Movie(120, "Spider Man 4", 8, "Spider Man 4", "", 2025, false, WatchStatus.wantToWatch, false,
        LocalDate.of(2026, 8, 7), new ProductionStudio("Christoffer Nolan"));
    MSA odessey = new Movie(230, "Odessey", 5, "Warriors", "", 2026, false, WatchStatus.wantToWatch, true,
        LocalDate.of(1998, 12, 11), new ProductionStudio("Christoffer Nolan"));
    MSA homeAlone = new Movie(100, "Home Alone", 7, "Space film", "", 1990, false, WatchStatus.hasWatched, false,
        LocalDate.of(1999, 7, 7), new ProductionStudio("Christoffer Nolan"));

    liste.addMSA(cars);
    liste.addMSA(interstellar);
    liste.addMSA(spiderMan4);
    liste.addMSA(odessey);
    liste.addMSA(homeAlone);

    ArrayList<MSA> sorted = liste.sortByNewestAdded();

    assertEquals("Interstellar", sorted.get(0).getTitle());
    assertEquals("Spider Man 4", sorted.get(1).getTitle());
    assertEquals("Cars", sorted.get(2).getTitle());
    assertEquals("Home Alone", sorted.get(3).getTitle());
    assertEquals("Odessey", sorted.get(4).getTitle());
  }

}