package mediator;

import com.google.gson.GsonBuilder;
import model.*;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class JsonFileOversigtPersistence implements OversigtPersistence{
    private String fileName;
    private Gson parser;

    public JsonFileOversigtPersistence(String fileName){
        this.fileName = fileName;
        parser = new GsonBuilder()
            .registerTypeAdapter(NamedList.class,
                new PolymorphicAdapter<NamedList>()
                    .register(StandardList.class)
                    .register(UserList.class))
            .registerTypeAdapter(MSA.class,
                new PolymorphicAdapter<MSA>()
                    .register(Movie.class)
                    .register(Series.class)
                    .register(Anime.class))
            .setPrettyPrinting()
            .create();
    }

    @Override public void save(Oversigt oversigt) throws PersistenceException{
        try(FileWriter writer = new FileWriter(fileName)){
            parser.toJson(oversigt, writer);
        }
        catch (IOException e){
            throw new PersistenceException("Could not save oversigt", e);
        }
    }

    @Override public Oversigt load() throws PersistenceException{
        try(FileReader reader = new FileReader(fileName))
        {
            return parser.fromJson(reader, Oversigt.class);
        }
        catch (IOException | JsonParseException e){
            throw new PersistenceException("Could not load oversigt", e);
        }
    }

}
