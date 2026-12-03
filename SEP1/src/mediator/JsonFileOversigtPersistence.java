package mediator;

import model.Oversigt;
import parser.ParserException;
import parser.XmlJsonParser;

public class JsonFileOversigtPersistence implements OversigtPersistence{
    private String fileName;
    private XmlJsonParter parser;

    public JsonFileOversigtPersistence(String fileName){
        this.fileName = fileName;
        parser = new XmlJsonParser();
    }

    @Override public void save(Oversigt oversigt) throws PersistenceException{

    }

}
