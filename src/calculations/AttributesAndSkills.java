package calculations;

import constants.Attributes;
import variables.AttributeValues;

public class AttributesAndSkills {
    public static String replace(String origional, int level) {
        // Example: 5 + CHA
        String result = origional;
        result = result.replace("STR", Integer.toString(AttributeValues.getCurrentValue(Attributes.STRENGTH, level)));
        result = result.replace("DEX", Integer.toString(AttributeValues.getCurrentValue(Attributes.DEXTERITY, level)));
        result = result.replace("CON", Integer.toString(AttributeValues.getCurrentValue(Attributes.CONSTITUTION, level)));
        result = result.replace("INT", Integer.toString(AttributeValues.getCurrentValue(Attributes.INTELLIGENCE, level)));
        result = result.replace("WIS", Integer.toString(AttributeValues.getCurrentValue(Attributes.WISDOM, level)));
        result = result.replace("CHA", Integer.toString(AttributeValues.getCurrentValue(Attributes.CHARISMA, level)));

        result = result.replace("PROF", Integer.toString((level >= 15 ? 8 : level >= 7 ? 6 : level >= 3 ? 4 : 2) + level));

        result = result.replace("T", Integer.toString(2 + level));
        result = result.replace("E", Integer.toString(4 + level));
        result = result.replace("M", Integer.toString(6 + level));
        result = result.replace("L", Integer.toString(8 + level));

        return result;
    }
}
