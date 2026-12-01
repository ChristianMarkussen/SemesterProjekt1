public class Anime extends Serie
{
  private static final String type = "Anime";

  public Anime(){
    super()
  }

  public Anime(String title)
  {
    super(title);
  }

  @Override public String getType()
  {
    return type;
  }

  @Override public boolean equals(Object obj)
  {
    if (obj == null || getClass() != obj.getClass())
    {
      return false;
    }
    Anime other =(Anime) obj;
    return super.equals(obj);
  }
}
