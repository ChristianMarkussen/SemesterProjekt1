import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class MSATest
{
  @Test void MSATEST(){
    ProductionStudio pro = new ProductionStudio("pro");
    MSA cars = new Movie(100,"cars",9,"","",2005,false,WatchStatus.hasWatched,false,pro);
    assertEquals("1h, 40min",((Movie) cars).runtimeString());
    Actor RDJ = new Actor("RDJ",ActorType.Actor);
    cars.addActor(RDJ);
    assertEquals();
  }
}