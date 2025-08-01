public class App {
    public static void main(String[] args) throws Exception {
        String json = "{ \"name\": \"Sourabh\", \"age\": 28, \"active\": true, \"address\": { \"city\": \"Bengaluru\", \"metadata\": {\"postal code\": \"560102\"} } }";
        JsonObject root = JsonParser.parse(json);

        System.out.println("Name: " + root.get("name").stringValue);
        System.out.println("Age: " + root.get("age").intValue);
        System.out.println("Active: " + root.get("active").boolValue);

        JsonObject address = root.get("address").objectValue;
        System.out.println("City: " + address.get("city").stringValue);
    }
}
