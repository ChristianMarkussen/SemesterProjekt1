package mediator;

import com.google.gson.*;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

public class PolymorphicAdapter<T> implements JsonSerializer<T>, JsonDeserializer<T>
{
  private static final String TYPE_FIELD = "classType";

  private final Map<String, Class<? extends T>> subclasses = new HashMap<>();

  public PolymorphicAdapter<T> register(Class<? extends T> subclass)
  {
    subclasses.put(subclass.getSimpleName(), subclass);
    return this;
  }

  @Override public JsonElement serialize(T src, Type type, JsonSerializationContext ctx)
  {
    JsonObject json = ctx.serialize(src, src.getClass()).getAsJsonObject();
    json.addProperty(TYPE_FIELD, src.getClass().getSimpleName());
    return json;
  }

  @Override public T deserialize(JsonElement json, Type type, JsonDeserializationContext ctx)
      throws JsonParseException
  {
    JsonObject object = json.getAsJsonObject();
    if (!object.has(TYPE_FIELD))
    {
      throw new JsonParseException("Feltet \"" + TYPE_FIELD + "\" mangler i JSON");
    }
    String name = object.get(TYPE_FIELD).getAsString();
    Class<? extends T> subclass = subclasses.get(name);
    if (subclass == null)
    {
      throw new JsonParseException("Ukendt type: " + name);
    }
    return ctx.deserialize(json, subclass);
  }
}