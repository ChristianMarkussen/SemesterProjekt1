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
    assertEquals(60, liste.getMSA(0).getR);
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


  //TESTER: sortByOldestReleaseYear() & sortByNewestAdded()
  @Test void sortByNewestOldestAdded()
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

    ArrayList<MSA> sortedNew = liste.sortByNewestAdded();
    ArrayList<MSA> sortedOld = liste.sortByOldestAdded();

    assertEquals("Interstellar", sortedNew.get(0).getTitle());
    assertEquals("Spider Man 4", sortedNew.get(1).getTitle());
    assertEquals("Cars", sortedNew.get(2).getTitle());
    assertEquals("Home Alone", sortedNew.get(3).getTitle());
    assertEquals("Odessey", sortedNew.get(4).getTitle());

    assertEquals("Interstellar", sortedOld.get(4).getTitle());
    assertEquals("Spider Man 4", sortedOld.get(3).getTitle());
    assertEquals("Cars", sortedOld.get(2).getTitle());
    assertEquals("Home Alone", sortedOld.get(1).getTitle());
    assertEquals("Odessey", sortedOld.get(0).getTitle());
  }

  //TESTER: sortByHighestRating() & sortByLowestRating()
  @Test void sortByHighestLowestRating()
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

    ArrayList<MSA> sortedHigh = liste.sortByHighestRating();
    ArrayList<MSA> sortedLow = liste.sortByLowestRating();

    assertEquals(10, sortedHigh.get(0).getRating());
    assertEquals(9, sortedHigh.get(1).getRating());
    assertEquals(8, sortedHigh.get(2).getRating());
    assertEquals(7, sortedHigh.get(3).getRating());
    assertEquals(5, sortedHigh.get(4).getRating());

    assertEquals(10, sortedLow.get(4).getRating());
    assertEquals(9, sortedLow.get(3).getRating());
    assertEquals(8, sortedLow.get(2).getRating());
    assertEquals(7, sortedLow.get(1).getRating());
    assertEquals(5, sortedLow.get(0).getRating());
  }

  //TESTER: getMSAByTitle(string)
  @Test void getMSAByTitle()
  {
    MSAList liste = new MSAList();
    MSA cars = new Movie(60, "Cars", 9, "Lightning macqueen", "", 2005, true, WatchStatus.wantToWatch, false,
        LocalDate.of(2025, 11, 26), new ProductionStudio("Wit Studio"));
    MSA cars2 = new Movie(179, "Cars 2", 10, "Space film", "", 2018, true, WatchStatus.hasWatched, true,
        LocalDate.now(), new ProductionStudio("Christoffer Nolan"));
    MSA spiderMan4 = new Movie(120, "Spider Man 4", 8, "Spider Man 4", "", 2025, false, WatchStatus.wantToWatch, false,
        LocalDate.of(2026, 8, 7), new ProductionStudio("Christoffer Nolan"));
    MSA odessey = new Movie(230, "Odessey", 5, "Warriors", "", 2026, false, WatchStatus.wantToWatch, true,
        LocalDate.of(1998, 12, 11), new ProductionStudio("Christoffer Nolan"));
    MSA homeAlone = new Movie(100, "Home Alone", 7, "Space film", "", 1990, false, WatchStatus.hasWatched, false,
        LocalDate.of(1999, 7, 7), new ProductionStudio("Christoffer Nolan"));

    liste.addMSA(cars);
    liste.addMSA(cars2);
    liste.addMSA(spiderMan4);
    liste.addMSA(odessey);
    liste.addMSA(homeAlone);

    ArrayList<MSA> titleList = liste.getMSAByTitle("Cars");

    assertEquals(9, titleList.get(0).getRating());
    assertEquals(10, titleList.get(1).getRating());
  }

  //TESTER: getMSAFavorites()
  @Test void getMSAFavorites()
  {
    MSAList liste = new MSAList();
    MSA cars = new Movie(60, "Cars", 9, "Lightning macqueen", "", 2005, true, WatchStatus.wantToWatch, false,
        LocalDate.of(2025, 11, 26), new ProductionStudio("Wit Studio"));
    MSA cars2 = new Movie(179, "Cars 2", 10, "Space film", "", 2018, true, WatchStatus.hasWatched, true,
        LocalDate.now(), new ProductionStudio("Christoffer Nolan"));
    MSA spiderMan4 = new Movie(120, "Spider Man 4", 8, "Spider Man 4", "", 2025, false, WatchStatus.wantToWatch, false,
        LocalDate.of(2026, 8, 7), new ProductionStudio("Christoffer Nolan"));
    MSA odessey = new Movie(230, "Odessey", 5, "Warriors", "", 2026, true, WatchStatus.wantToWatch, true,
        LocalDate.of(1998, 12, 11), new ProductionStudio("Christoffer Nolan"));
    MSA homeAlone = new Movie(100, "Home Alone", 7, "Space film", "", 1990, false, WatchStatus.hasWatched, false,
        LocalDate.of(1999, 7, 7), new ProductionStudio("Christoffer Nolan"));

    liste.addMSA(cars);
    liste.addMSA(cars2);
    liste.addMSA(spiderMan4);
    liste.addMSA(odessey);
    liste.addMSA(homeAlone);

    ArrayList<MSA> listFavorites = liste.getMSAFavorites();

    assertEquals(3, listFavorites.size());
    assertEquals("Cars", listFavorites.get(0).getTitle());
    assertEquals("Cars 2", listFavorites.get(1).getTitle());
    assertEquals("Odessey", listFavorites.get(2).getTitle());
  }

  //TESTER: getMSAByGenre()
  @Test void getMSAByGenre()
  {
    MSAList liste = new MSAList();
    MSA cars = new Movie(60, "Cars", 9, "Lightning macqueen", "", 2005, true, WatchStatus.wantToWatch, false,
        LocalDate.of(2025, 11, 26), new ProductionStudio("Wit Studio"));
    MSA cars2 = new Movie(179, "Cars 2", 10, "Space film", "", 2018, true, WatchStatus.hasWatched, true,
        LocalDate.now(), new ProductionStudio("Christoffer Nolan"));
    MSA spiderMan4 = new Movie(120, "Spider Man 4", 8, "Spider Man 4", "", 2025, false, WatchStatus.wantToWatch, false,
        LocalDate.of(2026, 8, 7), new ProductionStudio("Christoffer Nolan"));
    MSA odessey = new Movie(230, "Odessey", 5, "Warriors", "", 2026, true, WatchStatus.wantToWatch, true,
        LocalDate.of(1998, 12, 11), new ProductionStudio("Christoffer Nolan"));
    MSA homeAlone = new Movie(100, "Home Alone", 7, "Space film", "", 1990, false, WatchStatus.hasWatched, false,
        LocalDate.of(1999, 7, 7), new ProductionStudio("Christoffer Nolan"));

    spiderMan4.addGenre(Genre.Action);
    odessey.addGenre(Genre.Action);
    odessey.addGenre(Genre.Thriller);

    liste.addMSA(cars);
    liste.addMSA(cars2);
    liste.addMSA(spiderMan4);
    liste.addMSA(odessey);
    liste.addMSA(homeAlone);

    ArrayList<MSA> listGenreAction = liste.getMSABYGenre(Genre.Action);
    ArrayList<MSA> listGenreThriller = liste.getMSABYGenre(Genre.Thriller);
    ArrayList<MSA> listGenreRomance = liste.getMSABYGenre(Genre.Romance);

    assertEquals(2, listGenreAction.size());
    assertEquals(1, listGenreThriller.size());
    assertEquals(0, listGenreRomance.size());
  }

  //TESTER: getMSAByWatched() & getMSAByWantToWatch()
  @Test void getMSAByWatched()
  {
    MSAList liste = new MSAList();
    MSA cars = new Movie(60, "Cars", 9, "Lightning macqueen", "", 2005, true, WatchStatus.wantToWatch, false,
        LocalDate.of(2025, 11, 26), new ProductionStudio("Wit Studio"));
    MSA cars2 = new Movie(179, "Cars 2", 10, "Space film", "", 2018, true, WatchStatus.hasWatched, true,
        LocalDate.now(), new ProductionStudio("Christoffer Nolan"));
    MSA spiderMan4 = new Movie(120, "Spider Man 4", 8, "Spider Man 4", "", 2025, false, WatchStatus.wantToWatch, false,
        LocalDate.of(2026, 8, 7), new ProductionStudio("Christoffer Nolan"));
    MSA odessey = new Movie(230, "Odessey", 5, "Warriors", "", 2026, true, WatchStatus.wantToWatch, true,
        LocalDate.of(1998, 12, 11), new ProductionStudio("Christoffer Nolan"));
    MSA homeAlone = new Movie(100, "Home Alone", 7, "Space film", "", 1990, false, WatchStatus.hasWatched, false,
        LocalDate.of(1999, 7, 7), new ProductionStudio("Christoffer Nolan"));

    liste.addMSA(cars);
    liste.addMSA(cars2);
    liste.addMSA(spiderMan4);
    liste.addMSA(odessey);
    liste.addMSA(homeAlone);

    ArrayList<MSA> listWatched = liste.getMSAByWatched();
    ArrayList<MSA> listWantToWatch = liste.getMSAByWantToWatch();

    assertEquals(2, listWatched.size());
    assertEquals(3, listWantToWatch.size());
  }

  //TESTER:
  @Test void getMSAs()
  {
    MSAList liste = new MSAList();
    MSA cars = new Movie(60, "Cars", 9, "Lightning macqueen", "", 2005, true, WatchStatus.wantToWatch, false,
        LocalDate.of(2025, 11, 26), new ProductionStudio("Wit Studio"));
    MSA cars2 = new Movie(179, "Cars 2", 10, "Space film", "", 2018, true, WatchStatus.hasWatched, true,
        LocalDate.now(), new ProductionStudio("Christoffer Nolan"));
    MSA spiderMan4 = new Movie(120, "Spider Man 4", 8, "Spider Man 4", "", 2025, false, WatchStatus.wantToWatch, false,
        LocalDate.of(2026, 8, 7), new ProductionStudio("Christoffer Nolan"));
    MSA odessey = new Movie(230, "Odessey", 5, "Warriors", "", 2026, true, WatchStatus.wantToWatch, true,
        LocalDate.of(1998, 12, 11), new ProductionStudio("Christoffer Nolan"));
    MSA homeAlone = new Movie(100, "Home Alone", 7, "Space film", "", 1990, false, WatchStatus.hasWatched, false,
        LocalDate.of(1999, 7, 7), new ProductionStudio("Christoffer Nolan"));

    liste.addMSA(cars);
    liste.addMSA(cars2);
    liste.addMSA(spiderMan4);
    liste.addMSA(odessey);
    liste.addMSA(homeAlone);

    ArrayList<MSA> listMSAs = liste.getMSAs();

    assertEquals(5, listMSAs.size());
    assertTrue(liste.getMSA(0).equals(listMSAs.get(0)));
    assertTrue(liste.getMSA(1).equals(listMSAs.get(1)));
    assertTrue(liste.getMSA(2).equals(listMSAs.get(2)));
    assertTrue(liste.getMSA(3).equals(listMSAs.get(3)));
    assertTrue(liste.getMSA(4).equals(listMSAs.get(4)));
  }

  @Test void getMSAByMovies()
  {
    MSAList liste = new MSAList();
    MSA cars = new Movie(60, "Cars", 9, "Lightning macqueen", "", 2005, true, WatchStatus.wantToWatch, false,
        LocalDate.of(2025, 11, 26), new ProductionStudio("Wit Studio"));
    MSA cars2 = new Movie(179, "Cars 2", 10, "Space film", "", 2018, true, WatchStatus.hasWatched, true,
        LocalDate.now(), new ProductionStudio("Christoffer Nolan"));
    MSA spiderMan4 = new Movie(120, "Spider Man 4", 8, "Spider Man 4", "", 2025, false, WatchStatus.wantToWatch, false,
        LocalDate.of(2026, 8, 7), new ProductionStudio("Christoffer Nolan"));
    MSA odessey = new Movie(230, "Odessey", 5, "Warriors", "", 2026, true, WatchStatus.wantToWatch, true,
        LocalDate.of(1998, 12, 11), new ProductionStudio("Christoffer Nolan"));
    MSA homeAlone = new Movie(100, "Home Alone", 7, "Space film", "", 1990, false, WatchStatus.hasWatched, false,
        LocalDate.of(1999, 7, 7), new ProductionStudio("Christoffer Nolan"));

    liste.addMSA(cars);
    liste.addMSA(cars2);
    liste.addMSA(spiderMan4);
    liste.addMSA(odessey);
    liste.addMSA(homeAlone);

    ArrayList<MSA> listMSAs = liste.getMSAs();

    assertEquals(5, listMSAs.size());
    assertTrue(liste.getMSA(0).equals(listMSAs.get(0)));
    assertTrue(liste.getMSA(1).equals(listMSAs.get(1)));
    assertTrue(liste.getMSA(2).equals(listMSAs.get(2)));
    assertTrue(liste.getMSA(3).equals(listMSAs.get(3)));
    assertTrue(liste.getMSA(4).equals(listMSAs.get(4)));
  }

}