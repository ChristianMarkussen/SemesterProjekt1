package mediator;

import com.google.gson.*;
import model.*;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;

public class JsonFileOversigtPersistence implements OversigtPersistence
{
    private final String fileName;
    private final Gson parser;

    public JsonFileOversigtPersistence(String fileName)
    {
        this.fileName = fileName;
        parser = new GsonBuilder()
            .registerTypeAdapter(Oversigt.class, new OversigtAdapter())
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

    // Gemmer hver titel én gang, og brugerlister som positioner i titel-listen
    private static class OversigtAdapter
        implements JsonSerializer<Oversigt>, JsonDeserializer<Oversigt>
    {
        @Override public JsonElement serialize(Oversigt oversigt, Type type,
            JsonSerializationContext ctx)
        {
            ArrayList<MSA> msas = oversigt.getMsaList().getMSAs();

            JsonArray msaArray = new JsonArray();
            for (MSA msa : msas)
            {
                msaArray.add(ctx.serialize(msa, MSA.class));
            }

            JsonArray listArray = new JsonArray();
            for (NamedList list : oversigt.getList())
            {
                if (list instanceof UserList)
                {
                    JsonObject listObject = new JsonObject();
                    listObject.addProperty("name", list.getName());

                    JsonArray indexes = new JsonArray();
                    for (MSA msa : list.getMSAs())
                    {
                        int index = indexOfSame(msas, msa);
                        if (index >= 0)
                        {
                            indexes.add(index);
                        }
                    }
                    listObject.add("msaIndexes", indexes);
                    listArray.add(listObject);
                }
            }

            JsonObject result = new JsonObject();
            result.add("msas", msaArray);
            result.add("userLists", listArray);
            return result;
        }

        @Override public Oversigt deserialize(JsonElement json, Type type,
            JsonDeserializationContext ctx) throws JsonParseException
        {
            JsonObject root = json.getAsJsonObject();

            // new Oversigt() opretter standardlisterne og kobler dem til msaList
            Oversigt oversigt = new Oversigt();
            ArrayList<MSA> loaded = new ArrayList<>();

            if (root.has("msas"))
            {
                for (JsonElement element : root.getAsJsonArray("msas"))
                {
                    MSA msa = ctx.deserialize(element, MSA.class);
                    loaded.add(msa);
                    oversigt.addMSA(msa);
                }
            }

            if (root.has("userLists"))
            {
                for (JsonElement element : root.getAsJsonArray("userLists"))
                {
                    JsonObject listObject = element.getAsJsonObject();
                    UserList userList = new UserList(listObject.get("name").getAsString());

                    for (JsonElement indexElement : listObject.getAsJsonArray("msaIndexes"))
                    {
                        int index = indexElement.getAsInt();
                        if (index >= 0 && index < loaded.size())
                        {
                            userList.addMSA(loaded.get(index));
                        }
                    }
                    oversigt.addList(userList);
                }
            }
            return oversigt;
        }

        // Finder positionen for præcis det samme objekt (ikke bare et der ligner)
        private static int indexOfSame(ArrayList<MSA> list, MSA msa)
        {
            for (int i = 0; i < list.size(); i++)
            {
                if (list.get(i) == msa)
                {
                    return i;
                }
            }
            return -1;
        }
    }

    // Gemmer datoer som tekst, f.eks. "2026-12-04"
    private static class LocalDateAdapter
        implements JsonSerializer<LocalDate>, JsonDeserializer<LocalDate>
    {
        @Override public JsonElement serialize(LocalDate date, Type type,
            JsonSerializationContext ctx)
        {
            return new JsonPrimitive(date.toString());
        }

        @Override public LocalDate deserialize(JsonElement json, Type type,
            JsonDeserializationContext ctx)
        {
            return LocalDate.parse(json.getAsString());
        }
    }
}