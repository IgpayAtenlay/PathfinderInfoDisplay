package save;

import org.json.JSONObject;
import variables.AttributeValues;
import variables.ListOfCalculations;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Save {
    public static void save() {
        JSONObject json = new JSONObject();
        AttributeValues.save(json);
        ListOfCalculations.save(json);

        try (FileWriter file = new FileWriter("data.json")) {
            file.write(json.toString(4));
            System.out.println("Successfully wrote JSON to file.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static void load() {
        try {
            String content = Files.readString(Paths.get("data.json"));
            JSONObject json = new JSONObject(content);

            AttributeValues.load(json);
            ListOfCalculations.load(json);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
