package util;

public class Formatting {
    public static String firstLetterUpper(String string) {
        String end = string.substring(1);
        return string.substring(0, 1).toUpperCase() + end.toLowerCase();
    }
    public static String camelCase(String string) {
        String[] words = string.split(" ");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            result.append(firstLetterUpper(word));
        }
        result.replace(0, 1, result.substring(0, 1).toLowerCase());
        return result.toString();
    }
    public static String doubleToString(Double num) {
        if (num == Math.round(num)) {
            return Integer.toString((int) Math.round(num));
        } else {
            return Double.toString(num);
        }
    }
}
