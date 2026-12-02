package model;

public class Actor
{
  private String name;
  private ActorType actorType;

  public Actor(String name, ActorType actorType)
  {
    setName(name);
    setActorType(actorType);
  }

  public String getName()
  {
    return name;
  }

  public ActorType getActorType()
  {
    return actorType;
  }

  public void setName(String name)
  {
    if (name == null || name.isBlank())
    {
      throw new IllegalArgumentException("Name cant be null");
    }
    this.name = name;
  }

  public void setActorType(ActorType actorType)
  {
    if (actorType == null)
    {
      throw new IllegalArgumentException("model.ActorType cant be null");
    }
    this.actorType = actorType;
  }

  @Override public String toString()
  {
    return getName() + ", " + getActorType();
  }

  @Override public boolean equals(Object obj)
  {
    if (obj == null || getClass() != obj.getClass())
    {
      return false;
    }
    Actor other = (Actor) obj;
    return name.equals(other.name) && actorType.equals(other.actorType);
  }
}
