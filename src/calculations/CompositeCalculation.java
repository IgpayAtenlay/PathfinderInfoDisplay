package calculations;

import util.Formatting;

public class CompositeCalculation {
    public static String[] inputToOutput(String input) {
        String[] outputs = new String[20];
        for (int level = 1; level <= 20; level++) {
            try {
                String postDC = DCs.replace(input, level);
                double num = expressionToAverage(postDC, level);
                outputs[level - 1] = Formatting.doubleToString(num);
            } catch (Exception e) {
                outputs[level - 1] = "";
            }
        }

        return outputs;
    }
    public static double expressionToAverage(String expression, int level) {
        // replacements
        expression = expression.replace(" ", "");
        expression = AttributesAndSkills.replace(expression, level);
        expression = LevelBased.replace(expression, level);
        String[] strings = expression.split("(?=[^0-9.-])|(?<=[^0-9.-])");

        // create calculation trees
        CalculationTree tree = new CalculationTree();
        for (String string : strings) {
            try {
                tree.put(string);
            } catch (Exception e) {
                tree.setBadTree();
            }
        }

        try {
            return tree.average();
        } catch (Exception e) {
            throw new RuntimeException("Bad Formatting Error");
        }
    }
}
