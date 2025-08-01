public class JsonObject {
    public String[] keys = new String[50];
    public JsonValue[] values = new JsonValue[50];
    public int size = 0;

    public void put(String key, JsonValue value) {
        keys[size] = key;
        values[size] = value;
        size++;
    }

    public JsonValue get(String key) {
        for (int i = 0; i < size; i++) {
            if (keys[i].equals(key)) return values[i];
        }
        return null;
    }
}
