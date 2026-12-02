package model;

import java.util.ArrayList;

public abstract class NamedList
{

    private String name;


    public NamedList(String name)
    {

        this.name = name;
    }

    public String getName()
    {

        return name;
    }

    public abstract ArrayList<MSA> getMSAs();
}
