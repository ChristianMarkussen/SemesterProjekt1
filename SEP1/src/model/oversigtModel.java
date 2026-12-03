package model;

import java.util.ArrayList;

public interface oversigtModel
{
  /*Title*/
  void addMSA(MSA msa);
  void removeMSA(MSA msa);
  ArrayList<MSA> getAllMSAs();
  int getNumberOfMSAs();

  /*Lister*/
  ArrayList<NamedList> getAllList();
  ArrayList<NamedList> getUserList();
  void addUserList(String name);
  void removeUserList(UserList list);
  void addMSAToUserList(MSA msa, UserList list);
  void removeMSAFromUserList(MSA msa, UserList list);

  /*Søgning og filtering*/
  ArrayList<MSA> getMSAsByTitle(String title);
  ArrayList<MSA> getMSAsByGenre(Genre genre);
  ArrayList<MSA> getMSAsByWatchStatus(WatchStatus status);
  ArrayList<MSA> getFavorites();
  ArrayList<MSA> getMovies();
  ArrayList<MSA> getSeries();
  ArrayList<MSA> getAnime();

  /* Sortering */
  ArrayList<MSA> sortByNewestReleaseYear();
  ArrayList<MSA> sortByOldestReleaseYear();
  ArrayList<MSA> sortByNewestAdded();
  ArrayList<MSA> sortByOldestAdded();
  ArrayList<MSA> sortByHighestRating();
  ArrayList<MSA> sortByLowestRating();

  void saveToJson();
}
