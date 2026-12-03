package mediator;

import com.google.gson.*;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

public class PolymorphicAdapter<T> implements JsonSerializer<T>, JsonDeserializer<T>
{
  private final Map<String, Class<? extends T>> subclasses = new HashMap<>();

  public PolymorphicAdapter<T> register(Class<? extends T> subclass)
  {
    subclasses.put(subclass.getSimpleName(), subclass);
    return this;
  }

  @Override public JsonElement serialize(T src, Type type, JsonSerializationContext ctx)
  {
    JsonObject json = ctx.serialize(src, src.getClass()).getAsJsonObject();
    json.addProperty("type", src.getClass().getSimpleName());
    return json;
  }

  @Override public T deserialize(JsonElement json, Type type, JsonDeserializationContext ctx)
      throws JsonParseException
  {
    String name = json.getAsJsonObject().get("type").getAsString();
    Class<? extends T> subclass = subclasses.get(name);
    if (subclass == null)
    {
      throw new JsonParseException("Ukendt type: " + name);
    }
    return ctx.deserialize(json, subclass);
  }
}
