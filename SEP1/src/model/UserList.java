package model;

import java.util.ArrayList;

public class UserList extends NamedList{

    private ArrayList<MSA> msas;

    public UserList(String name)
    {
        super(name);
        this.msas = new ArrayList<MSA>();
    }

    public void addMSA(MSA msa)
    {
        msas.add(msa);

    }

    public void removeMSA(MSA msa)
    {

        msas.remove(msa);

    }

    public int getSize()
    {
        return msas.size();
    }

    @Override public ArrayList<MSA> getMSAs()
    {
        return msas;
    }

}
