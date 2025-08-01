package calculations;

import util.Formatting;

public class CompleteCalculation {
    public static CalculationTree[] parse(String origionalString) {
        CalculationTree[] trees = new CalculationTree[20];
        for (int level = 1; level <= 20; level++) {
            // 5 + 6 + CHA
            // (lv1^1:4^4)

            String levelString = origionalString;
//            System.out.println("start level " + level);

            // replacements
            levelString = levelString.replace(" ", "");
            levelString = AttributesAndSkills.replace(levelString, level);
            levelString = LevelBased.replace(levelString, level);
            String[] strings = levelString.split("(?=[^0-9.-])|(?<=[^0-9.-])");

            // create calculation trees
            CalculationTree tree = new CalculationTree();
            for (String string : strings) {
                try {
                    tree.add(string);
                } catch (Exception e) {
                    tree.setBadTree();
                }
            }
            trees[level - 1] = tree;
        }
        return trees;
    }
    public static String[] average(String origionalString) {
        CalculationTree[] trees = parse(origionalString);
        String[] strings = new String[trees.length];
        for (int i = 0; i < trees.length; i++) {
            boolean badTree = trees[i].isBadTree();
            double num = 0;
            try {
                num = trees[i].average();
            } catch (Exception e) {
                badTree = true;
            }
            if (badTree) {
                strings[i] = "";
            } else {
                strings[i] = Formatting.doubleToString(num);
            }
        }
        return strings;
    }
}
