import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class MSAListTest
{

  @Test void getMSATest()
  {
    MSAList liste = new MSAList();
    MSA cars = new Movie(60, "Cars", 9, "Lightning macqueen", "", 2005, true, WatchStatus.wantToWatch, false,
        LocalDate.now(), new ProductionStudio("Wit Studio"));
    liste.addMSA(cars);
    assertEquals(cars, liste.getMSA(0));
  }

}