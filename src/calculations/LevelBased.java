package calculations;

public class LevelBased {
    public static String replace(String origional, int level) {
        // Example: (lv1^4:1^1)
        // Example: (lv10:5d8)
        // Example: lv+4
        String result = origional;
        int open = -1;
        int close;
        int counter = -1;
        for (int i = 0; i < result.length(); i++) {
            if (result.charAt(i) == '(') {
                if (counter < 0) {
                    open = i;
                    counter = 1;
                } else {
                    counter++;
                }
            } else if (result.charAt(i) == ')') {
                counter--;
            }
            if (counter == 0) {
                int previousLength = result.length();
                close = i;
                if (result.startsWith("(lv", open)) {
                    String infoString = result.substring(open + 3, close);
                    String[] strings = infoString.split("[:^]");
                    try {
                        int startingLevel = Integer.parseInt(strings[0]);
                        if (level >= startingLevel) {
                            if (strings.length == 4) {
                                int[] nums = new int[2];
                                for (int j = 0; j < nums.length; j++) {
                                    nums[j] = Integer.parseInt(strings[j]);
                                }
                                int timesAdded = (level - nums[0]) / nums[1];
                                String answer = "(" + strings[2] + "+" + strings[3] + "*" + timesAdded + ")";
                                result = result.replace(result.substring(open, close + 1), answer);
                            } else if (strings.length == 2) {
                                result = result.replace(result.substring(open, close + 1), "(" + strings[1] + ")");
//                                System.out.println(result);
                            }
                        } else {
                            result = result.replace(result.substring(open, close + 1), "(0)");
                        }
                    } catch (Exception ignored) {
                    }
                }

                i -= previousLength - result.length();
                counter = -1;
            }
        }

        result = result.replace("lv", "(" + level + ")");
        return result;
    }
    public static String[] replace(String origional) {
        String[] result = new String[20];
        for (int i = 1; i <= 20; i++) {
            result[i - 1] = replace(origional, i);
        }
        return result;
    }
}
