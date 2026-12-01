import java.time.LocalDate;

public class Movie extends MSA
{
  private int runtime;

  public Movie(String title){
    super(title);
  }

  public Movie(int runtime, String title, int rating, String description, String comment, int releaseYear, boolean favorite, WatchStatus watchStatus, boolean isPinned, ProductionStudio productionStudio){
    super(title, rating, description, comment, releaseYear, favorite, watchStatus, isPinned, productionStudio);
    setRuntime(runtime);
  }
  public int getRuntime(){
    return runtime;
  }
  public void setRuntime(int runtime){
    if (runtime < 0){
      throw new IllegalArgumentException("Runtime cannot be negative");
    }
    this.runtime = runtime;
  }
  @Override public boolean equals(Object obj){
    if (obj == null || getClass() != obj.getClass()){
      return false;
    }
    Movie other = (Movie) obj;
    return super.equals(obj) && runtime == other.runtime;
  }
  public String runtimeString(){
    int hours = runtime / 60;
    int minutes = runtime % 60;
    return hours + "h, "+minutes +"min";
  }
}
