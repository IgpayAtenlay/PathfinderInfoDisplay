package variables;

import constants.Attributes;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.Arrays;

public class AttributeValues {
    private static final int[] startingValue = new int[] {0,0,0,0,0,0};
    private static final boolean[] isIncreased = new boolean[] {false, false, false, false, false, false};
    private static Attributes apexAttribute = Attributes.STRENGTH;

    public static int getStartingValue(constants.Attributes attribute) {
        return startingValue[attribute.ordinal()];
    }
    public static void setStartingValue(constants.Attributes attribute, int startingValue) {
        AttributeValues.startingValue[attribute.ordinal()] = startingValue;
    }

    public static boolean isIncreased(constants.Attributes attribute) {
        return isIncreased[attribute.ordinal()];
    }
    public static void setIncrease(constants.Attributes attribute, boolean increase) {
        AttributeValues.isIncreased[attribute.ordinal()] = increase;
    }

    public static Attributes getApexAttribute() {
        return apexAttribute;
    }
    public static void setApexAttribute(Attributes apexAttribute) {
        if (apexAttribute != null) {
            AttributeValues.apexAttribute = apexAttribute;
        }
    }

    public static int getCurrentValue(constants.Attributes attribute, int level) {
        int startingValue = getStartingValue(attribute);
        boolean isIncreased = isIncreased(attribute);
        if (!isIncreased) {
            return startingValue;
        } else {
            int group = level / 5;
            if (group + startingValue < 4) {
                return apexAttribute == attribute && level >= 17 ? 4 : group + startingValue;
            } else {
                return (group + startingValue) / 2 + 2 + (apexAttribute == attribute && level >= 17 ? 1 : 0);
            }
        }
    }

    public static void save(JSONObject json) {
        JSONObject attributeValues = new JSONObject();
        attributeValues.put("startingValue", startingValue);
        attributeValues.put("isIncreased", isIncreased);
        attributeValues.put("apexAttribute", apexAttribute);
        json.put("AttributeValues", attributeValues);
    }
    public static void load(JSONObject json) {
        try {
            JSONObject attributes = json.getJSONObject("AttributeValues");
            try {
                JSONArray startingValueJson = attributes.getJSONArray("startingValue");
                for (int i = 0; i < 6; i++) {
                    startingValue[i] = startingValueJson.getInt(i);
                }
            } catch (Exception e) {
                Arrays.fill(startingValue, 0);
            }

            try {
                JSONArray isIncreasedJson = attributes.getJSONArray("isIncreased");
                for (int i = 0; i < 6; i++) {
                    isIncreased[i] = isIncreasedJson.getBoolean(i);
                }
            } catch (Exception e) {
                Arrays.fill(isIncreased, false);
            }

            try {
                apexAttribute = attributes.getEnum(Attributes.class, "apexAttribute");
            } catch (Exception e) {
                apexAttribute = Attributes.STRENGTH;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
