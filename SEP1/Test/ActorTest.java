import model.Actor;
import model.ActorType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ActorTest
{
  @Test void getName()
  {
    Actor name = new Actor("Tom Cruise", ActorType.Actor);
    assertEquals("Tom Cruise", name.getName());
  }

  @Test void getActorType()
  {
    Actor actorType = new Actor("Tom Cruise", ActorType.Actor);
    assertEquals(ActorType.Actor, actorType.getActorType());
  }

  @Test void setName()
  {
    Actor name = new Actor("Tom Cruise", ActorType.Actor);
    name.setName("Bob Builder");
    assertEquals("Bob Builder", name.getName());
  }

  @Test void setActorType()
  {
    Actor actorType = new Actor("Tom Cruise", ActorType.Actor);
    actorType.setActorType(ActorType.voiceActor);
    assertEquals(ActorType.voiceActor, actorType.getActorType());
  }
  @Test void toStringTest()
  {
    Actor NameActor = new Actor("Tom Cruise", ActorType.Actor);
    assertEquals("Tom Cruise" + ", " + ActorType.Actor, NameActor.toString());
  }
  @Test void equalsTest()
  {
    Actor test1 = new Actor("Tom Cruise", ActorType.Actor);
    Actor test2 = new Actor("Tom Cruise", ActorType.Actor);
    assertTrue(test1.equals(test2));
  }
}