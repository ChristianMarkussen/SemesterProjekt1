package model;

public enum ActorType
{
  Actor("Skuespiller"),
  voiceActor("Stemme skuespiller");

  private String displayName;

  ActorType(String displayName)
  {
    this.displayName = displayName;
  }

  public String getDisplayName()
  {
    return displayName;
  }
  @Override public String toString()
  {
    return displayName;
  }
}
