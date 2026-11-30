import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class MSAList {
  private ArrayList<MSA> msas;

  public MSAList(){
    this.msas = new ArrayList<>();
  }

  public void addMSA(MSA msa){
    if(msa == null){
      throw new IllegalArgumentException("MSA cant be null");
    }
    msas.add(msa);
  }

  public void removeMSA(MSA msa){
    if(msa == null){
      throw new IllegalArgumentException("Cant remove null msa");
    }

    for(int i = 0; i < msas.size(); i++){
      if(msas.get(i).equals(msa)){
        msas.remove(i);
        break;
      }
    }
  }


  public ArrayList<MSA> sortByNewestReleaseYear(){
    ArrayList<MSA> newestReleaseYear = new ArrayList<>(msas);
    newestReleaseYear.sort(Comparator.comparingInt(MSA::getReleaseYear).reversed());
    return newestReleaseYear;
  }

  public ArrayList<MSA> sortByOldestReleaseYear(){
    ArrayList<MSA> oldestReleaseYear = new ArrayList<>(msas);
    oldestReleaseYear.sort(Comparator.comparingInt(MSA::getReleaseYear));
    return oldestReleaseYear;
  }

  public ArrayList<MSA> sortByNewestAdded(){
    ArrayList<MSA> newestAdded = new ArrayList<>(msas);
    newestAdded.sort(Comparator.comparing(MSA::getDateAdded).reversed());
    return newestAdded;
  }

  public ArrayList<MSA> sortByOldestAdded(){
    ArrayList<MSA> oldestAdded = new ArrayList<>(msas);
    oldestAdded.sort(Comparator.comparing(MSA::getDateAdded));
    return oldestAdded;
  }

  public ArrayList<MSA> HighestRating(){
    ArrayList<MSA> highestRating = new ArrayList<>(msas);
    highestRating.sort(Comparator.comparingInt(MSA::getRating));
    return highestRating;
  }

  public ArrayList<MSA> LowestRating(){
    ArrayList<MSA> lowestRating = new ArrayList<>(msas);
    lowestRating.sort(Comparator.comparingInt(MSA::getRating).reversed());
    return lowestRating;
  }

  public ArrayList<MSA> getMSAByTitle(String title){
    ArrayList<MSA> msaTitle = new ArrayList<>();
    for(int i = 0; i < msas.size(); i++){
      if(msas.get(i).getTitle().contains(title)){
        msaTitle.add(msas.get(i));
      }
    }
    return msaTitle;
  }

  public ArrayList<MSA> getMSAFavorites(String title){
    ArrayList<MSA> msaFavorite = new ArrayList<>();
    for(int i = 0; i < msas.size(); i++){
      if(msas.get(i).isFavorite()){
        msaFavorite.add(msas.get(i));
      }
    }
    return msaFavorite;
  }

  public ArrayList<MSA> getMSABYGenre(Genre genre){
    ArrayList<MSA> msaGenre = new ArrayList<>();
    for(int i = 0; i < msas.size(); i++){
      if(msas.get(i).getGenres().contains(genre)){
        msaGenre.add(msas.get(i));
      }
    }
    return msaGenre;
  }

  public ArrayList<MSA> getMSAByWatched(){
    ArrayList<MSA> msaWatched = new ArrayList<>();
    for(int i = 0; i < msas.size(); i++){
      if(msas.get(i).getWatchStatus().equals(WatchStatus.hasWatched)){
        msaWatched.add(msas.get(i));
      }
    }
    return msaWatched;
  }

  public ArrayList<MSA> getMSAByWantToWatch(){
    ArrayList<MSA> msaWantToWatch = new ArrayList<>();
    for(MSA msa : msas){
      if(msa.getWatchStatus().equals(WatchStatus.wantToWatch)){
        msaWantToWatch.add(msa);
      }
    }
    return msaWantToWatch;
  }

  public MSA getMSA(int index){
    if(index > msas.size() || index < 0 ){
      throw new IllegalArgumentException("Index cant be outside boundry 0-"+msas.size()+", Provided: "+index);
    }
    return msas.get(index);
  }

  public int getSize(){
    return msas.size();
  }

  public ArrayList<MSA> getMSAByMovies(){
    ArrayList<MSA> msaMovies = new ArrayList<>();
    for(MSA msa : msas){
      if(msa instanceof Movie){
        msaMovies.add(msa);
      }
    }
    return msaMovies;
  }

  public ArrayList<MSA> getMSABySeries(){
    ArrayList<MSA> msaSeries = new ArrayList<>();
    for(MSA msa : msas){
      if(msa instanceof Series){
        msaSeries.add(msa);
      }
    }
    return msaSeries;
  }

  public ArrayList<MSA> getMSAByAnime(){
    ArrayList<MSA> msaAnime = new ArrayList<>();
    for(MSA msa : msas){
      if(msa instanceof Anime){
        msaAnime.add(msa);
      }
    }
    return msaAnime;
  }



}

