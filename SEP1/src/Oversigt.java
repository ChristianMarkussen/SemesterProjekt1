import java.util.ArrayList;

public class Oversigt
{
    private ArrayList<NamedList> namedLists;
    private MSAList msaList;

    public Oversigt()
    {
        this.namedLists = new ArrayList<NamedList>();
        if(msaList == null)
        {
            throw new IllegalArgumentException("THROW THAT SHII");
        }
        this.msaList = msaList;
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
