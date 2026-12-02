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
     switch (getType()) {
       case StandardListType.Movie:
         return msaList.getMSAByMovies();
         break;
       case StandardListType.Series:
         return msaList.getMSABySeries();
         break;
       case StandardListType.Anime:
         return msaList.getMSAByAnime();
         break;
       case StandardListType.Want_to_Watch:
         return msaList.getMSAByWantToWatch();
         break;
       case StandardListType.Want_to_Watch:
         return msaList.getMSAByWatched();
         break;
       case StandardListType.Favorite:
         return msaList.getMSAFavorites();
         break;
     }
   }

   public StandardListType getType()
   {
       return type;
   }









}
