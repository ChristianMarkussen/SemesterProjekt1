public class Series extends Serie
{
  private static final String type = "Series";

  public Series(String title)
  {
    super(title);
  }

  public Series(String title, ){
    super(title, )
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
    Series other = (Series) obj;
    return super.equals(obj);
  }
}
