package calculationsOld;

import util.Formatting;

public class Dice {
    public static String average(String origional) {
        // Example: 2d8

        // split
        String[] strings = origional.split("(?=[^0-9d.-])|(?<=[^0-9d.-])");

        // proccess strings
        for (int i = 0; i < strings.length; i++) {
            strings[i] = strings[i].trim();
            if (strings[i].contains("d")) {
                String[] dice = strings[i].split("d");
                try {
                    int numOfDice = Integer.parseInt(dice[0]);
                    int dieSize = Integer.parseInt(dice[1]);
                    strings[i] = Formatting.doubleToString(numOfDice * ((double) dieSize / 2 + 0.5));
                } catch (Exception ignored) {
                }
            }
        }

        StringBuilder result = new StringBuilder();
        for (String string : strings) {
            result.append(string);
        }
        return result.toString();
    }
}
