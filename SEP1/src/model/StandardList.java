package model;

import java.util.ArrayList;

public class StandardList extends NamedList
{
   private MSAList msaList;
   private StandardListType type;

   public StandardList(StandardListType type, MSAList msaList)
   {
       super(type.getDisplayName());
       this.type = type;
       this.msaList = msaList;
   }

   public ArrayList<MSA> getMSAs()
   {
     return switch (getType())
     {
       case StandardListType.Movie -> msaList.getMSAByMovies();
       case StandardListType.Series -> msaList.getMSABySeries();
       case StandardListType.Anime -> msaList.getMSAByAnime();
       case StandardListType.Want_to_Watch -> msaList.getMSAByWantToWatch();
       case StandardListType.Has_seen -> msaList.getMSAByWatched();
       case StandardListType.Favorite -> msaList.getMSAFavorites();
       case StandardListType.All -> msaList.getMSAs();
     };
   }

   public StandardListType getType()
   {
       return type;
   }
}
