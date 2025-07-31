package util;

public class Testing {
    public static boolean isNumber(char c) {
        return Character.isDigit(c) || c == '.' || c == '-';
    }
}
