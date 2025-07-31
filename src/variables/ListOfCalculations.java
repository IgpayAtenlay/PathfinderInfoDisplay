package variables;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class ListOfCalculations {
    private static ArrayList<String> labels = new ArrayList<>();
    private static ArrayList<String> calculations = new ArrayList<>();

    public static String[] getLabels() {
        return labels.toArray(new String[0]);
    }
    public static String[] getCalculations() {
        return calculations.toArray(new String[0]);
    }
    public static void addCalculation(String label, String calculation) {
        labels.add(label);
        calculations.add(calculation);
    }
    public static void removeCalculation(int index) {
        labels.remove(index);
        calculations.remove(index);
    }
    public static void updateLabel(int index, String label) {
        labels.set(index, label);
    }
    public static void updateCalculation(int index, String calculation) {
        calculations.set(index, calculation);
    }

    public static void save(JSONObject json) {
        JSONObject listOfCalculations = new JSONObject();
        listOfCalculations.put("labels", labels);
        listOfCalculations.put("calculations", calculations);
        json.put("ListOfCalculations", listOfCalculations);
    }
    public static void load(JSONObject json) {
        try {
            JSONObject listOfCalculations = json.getJSONObject("ListOfCalculations");
            labels = new ArrayList<>();
            try {
                JSONArray startingValueJson = listOfCalculations.getJSONArray("labels");
                for (int i = 0; i < startingValueJson.length(); i++) {
                    labels.add(startingValueJson.getString(i));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            calculations = new ArrayList<>();
            try {
                JSONArray calculationsJson = listOfCalculations.getJSONArray("calculations");
                for (int i = 0; i < calculationsJson.length(); i++) {
                    calculations.add(calculationsJson.getString(i));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
