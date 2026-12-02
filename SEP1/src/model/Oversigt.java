package model;

import java.util.ArrayList;

public class Oversigt
{
    private ArrayList<NamedList> namedLists;
    private MSAList msaList;

    public Oversigt()
    {
        this.namedLists = new ArrayList<NamedList>();
        this.msaList = new MSAList();

        for (StandardListType type : StandardListType.values())
        {
            StandardList standardList = new StandardList(type, msaList);
            namedLists.add(standardList);
        }

    }

    public void addList(NamedList name)
    {
        namedLists.add(name);
    }

    public void removeList(NamedList list)
    {
        namedLists.remove(list);
    }

    public int getSize()
    {
        return namedLists.size();
    }

    public ArrayList<NamedList> getList()
    {
        return namedLists;
    }

    public MSAList getMsaList()
    {
        return msaList;
    }

    public void addMSA(MSA msa)
    {
        msaList.addMSA(msa);
    }

    public void removeMSA(MSA msa)
    {
        msaList.removeMSA(msa);
    }



}
