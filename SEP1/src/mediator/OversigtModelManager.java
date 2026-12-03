package mediator;

import java.util.ArrayList;

import model.MSA;
import model.NamedList;
import model.Oversigt;
import parser.ParserException;
import parser.XmlJsonParser;

public class OversigtModelManager {
    private Oversigt oversigt;
    private final String filePath = "data.json";

    public OversigtModelManager(){
        oversigt = loadFromJson();
    }

    public void addMSA(MSA msa){
        oversigt.addMSA(msa);
        saveToJson();
    }

    public void removeMSA(MSA msa){
        oversigt.removeMSA(msa);
        saveToJson();
    }

    public ArrayList<MSA> getAllMSAs(){
        return oversigt.getMsaList().getMSAs();
    }

    public ArrayList<NamedList> getLists(){
        return oversigt.getList();
    }

    public void saveToJson(){


    }

    public Oversigt loadFromJsonJson(){

    }
}
