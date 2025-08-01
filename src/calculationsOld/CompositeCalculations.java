package calculationsOld;

import calculations.AttributesAndSkills;
import calculations.LevelBased;

import java.util.Objects;

public class CompositeCalculations {
    public static String[] average(String origionalDamageString) {
        String[] damageStrings = new String[20];
        for (int level = 1; level <= 20; level++) {
            String newString = origionalDamageString;

            // do replacements that need to be first
            newString = LevelBased.replace(newString, level);
            newString = AttributesAndSkills.replace(newString, level);

            // do replacements that are not in order
            String origionalString;
            do {
                origionalString = newString;
                newString = Dice.average(newString);
                newString = BasicMath.adding(newString);
            } while (!Objects.equals(newString, origionalString));

            damageStrings[level - 1] = newString;
        }

        return damageStrings;
    }
}
