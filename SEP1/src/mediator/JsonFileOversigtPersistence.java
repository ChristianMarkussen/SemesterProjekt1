package mediator;

import com.google.gson.*;
import model.*;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

public class JsonFileOversigtPersistence implements OversigtPersistence
{
    private final String fileName;
    private final Gson parser;

    public JsonFileOversigtPersistence(String fileName)
    {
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
            .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
            .setPrettyPrinting()
            .create();
    }

    @Override public void save(Oversigt oversigt) throws PersistenceException
    {
        try
        {
            // Først til tekst, så en fejl her ikke tømmer filen
            String json = parser.toJson(oversigt);
            Files.writeString(Path.of(fileName), json);
        }
        catch (IOException | JsonParseException e)
        {
            throw new PersistenceException("Could not save oversigt: " + e.getMessage(), e);
        }
    }

    @Override public Oversigt load() throws PersistenceException
    {
        try
        {
            String json = Files.readString(Path.of(fileName));
            return parser.fromJson(json, Oversigt.class);
        }
        catch (IOException | JsonParseException e)
        {
            throw new PersistenceException("Could not load oversigt: " + e.getMessage(), e);
        }
    }

    // Gemmer datoer som tekst, f.eks. "2026-12-04"
    private static class LocalDateAdapter
        implements JsonSerializer<LocalDate>, JsonDeserializer<LocalDate>
    {
        @Override public JsonElement serialize(LocalDate date, Type type, JsonSerializationContext ctx)
        {
            return new JsonPrimitive(date.toString());
        }

        @Override public LocalDate deserialize(JsonElement json, Type type, JsonDeserializationContext ctx)
        {
            return LocalDate.parse(json.getAsString());
        }
    }
}