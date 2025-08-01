public class JsonParser {

    public static JsonObject parse(String json) {
        json = json.trim();
        if (json.startsWith("{") && json.endsWith("}")) {
            json = json.substring(1, json.length() - 1);
            return parseObject(json);
        }
        return null;
    }

    private static JsonObject parseObject(String body) {
        JsonObject obj = new JsonObject();
        int i = 0;
        while (i < body.length()) {
            i = skipSpaces(body, i);
            String key = readString(body, i);
            i += key.length() + 2; // Skip key and quotes

            i = skipSpaces(body, i);
            if (body.charAt(i) == ':') i++;
            i = skipSpaces(body, i);

            JsonValue value = readValue(body, i);
            obj.put(trimQuotes(key), value);

            i = valueEndIndex(body, i); // Skip to comma or end
            i = skipSpaces(body, i);
            if (i < body.length() && body.charAt(i) == ',') i++;
        }
        return obj;
    }

    private static JsonValue readValue(String s, int start) {
        char c = s.charAt(start);
        JsonValue v = new JsonValue();

        if (c == '\"') { // string
            String str = readString(s, start);
            v.stringValue = str;
            v.type = "string";
        } else if (c == '{') { // object
            int end = findMatching(s, start, '{', '}');
            String sub = s.substring(start + 1, end);
            v.objectValue = parseObject(sub);
            v.type = "object";
        } else if (c == 't' || c == 'f') { // boolean
            String bool = s.startsWith("true", start) ? "true" : "false";
            v.boolValue = bool.equals("true");
            v.type = "bool";
        } else { // number
            int end = findValueEnd(s, start);
            String num = s.substring(start, end);
            v.intValue = Integer.parseInt(num);
            v.type = "int";
        }
        return v;
    }

    private static String readString(String s, int start) {
        int begin = s.indexOf('"', start);
        int end = s.indexOf('"', begin + 1);
        return s.substring(begin + 1, end);
    }

    private static int findMatching(String s, int start, char open, char close) {
        int count = 0;
        for (int i = start; i < s.length(); i++) {
            if (s.charAt(i) == open) count++;
            if (s.charAt(i) == close) count--;
            if (count == 0) return i;
        }
        return -1;
    }

    private static int findValueEnd(String s, int start) {
        int i = start;
        while (i < s.length() && s.charAt(i) != ',' && s.charAt(i) != '}') i++;
        return i;
    }

    private static int valueEndIndex(String s, int start) {
        char c = s.charAt(start);
        if (c == '\"') {
            int end = s.indexOf('"', start + 1);
            return end + 1;
        } else if (c == '{') {
            return findMatching(s, start, '{', '}') + 1;
        } else {
            return findValueEnd(s, start);
        }
    }

    private static int skipSpaces(String s, int i) {
        while (i < s.length() && (s.charAt(i) == ' ' || s.charAt(i) == '\n' || s.charAt(i) == '\t')) i++;
        return i;
    }

    private static String trimQuotes(String s) {
        if (s.startsWith("\"")) s = s.substring(1);
        if (s.endsWith("\"")) s = s.substring(0, s.length() - 1);
        return s;
    }
}
