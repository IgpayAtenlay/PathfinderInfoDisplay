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

        return result;
    }
}
