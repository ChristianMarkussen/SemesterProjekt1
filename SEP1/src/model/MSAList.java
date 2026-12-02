package model;

import java.util.ArrayList;
import java.util.Comparator;

public class MSAList {
  private ArrayList<MSA> msas;

  public MSAList(){
    this.msas = new ArrayList<>();
  }

  public void addMSA(MSA msa){
    if(msa == null){
      throw new IllegalArgumentException("model.MSA cant be null");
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
    //Comparator.comparing(type) er den type den compare mellem fx her er det int
    //(model.MSA::getReleaseYear) herinde kalder man metoden fra model.MSA som den henter værdier med og compare dem i listen newestReleaseYear
    //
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

  public ArrayList<MSA> sortByHighestRating(){
    ArrayList<MSA> highestRating = new ArrayList<>(msas);
    highestRating.sort(Comparator.comparingInt(MSA::getRating).reversed());
    return highestRating;
  }

  public ArrayList<MSA> sortByLowestRating(){
    ArrayList<MSA> lowestRating = new ArrayList<>(msas);
    lowestRating.sort(Comparator.comparingInt(MSA::getRating));
    return lowestRating;
  }

  public ArrayList<MSA> getMSAByTitle(String title){
    ArrayList<MSA> msaTitle = new ArrayList<>();
    for(MSA msa : msas){
      if(msa.getTitle().contains(title)){
        msaTitle.add(msa);
      }
    }
    return msaTitle;
  }

  public ArrayList<MSA> getMSAFavorites(){
    ArrayList<MSA> msaFavorite = new ArrayList<>();
    for(MSA msa : msas){
      if(msa.isFavorite()){
        msaFavorite.add(msa);
      }
    }
    return msaFavorite;
  }

  public ArrayList<MSA> getMSABYGenre(Genre genre){
    ArrayList<MSA> msaGenre = new ArrayList<>();
    for(MSA msa : msas){
      if(msa.getGenres().contains(genre)){
        msaGenre.add(msa);
      }
    }
    return msaGenre;
  }

  public ArrayList<MSA> getMSAByWatched(){
    ArrayList<MSA> msaWatched = new ArrayList<>();
    for(MSA msa : msas){
      if(msa.getWatchStatus() == WatchStatus.hasWatched){
        msaWatched.add(msa);
      }
    }
    return msaWatched;
  }

  public ArrayList<MSA> getMSAByWantToWatch(){
    ArrayList<MSA> msaWantToWatch = new ArrayList<>();
    for(MSA msa : msas){
      if(msa.getWatchStatus() == WatchStatus.wantToWatch){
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

  public ArrayList<MSA> getMSAs(){
    ArrayList<MSA> sortedList = new ArrayList<>(msas);
    sortedList.sort(Comparator.comparing(MSA::isPinned).reversed());
    return sortedList;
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

