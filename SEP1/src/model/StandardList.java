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
       return msaList.getMSAs();
   }

   public StandardListType getType()
   {
       return type;
   }









}
