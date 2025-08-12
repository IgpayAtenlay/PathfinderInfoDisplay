package calculations;

public class DCs {
    public static String replace(String input, int level) {
        // (4DC15)(CF:20, F:5, S:5, CS:20)
        if (!input.contains("DC")) {
            return input;
        }
        int DCindex = input.indexOf("DC");
        int parenthesisCounter = 0;
        int modStart = -1;
        int modEnd = -1;
        int resultEnd = -1;
        for (int i = DCindex; i >= 0; i--) {
            if (input.charAt(i) == '(') {
                parenthesisCounter++;
            } else if (input.charAt(i) == ')') {
                parenthesisCounter--;
            }
            if (parenthesisCounter == 1) {
                modStart = i;
                break;
            }
        }
        parenthesisCounter = 0;
        for (int i = DCindex + 2; i < input.length(); i++) {
            if (input.charAt(i) == '(') {
                parenthesisCounter++;
            } else if (input.charAt(i) == ')') {
                parenthesisCounter--;
            }
            if (parenthesisCounter == -1) {
                modEnd = i;
                break;
            }
        }
        parenthesisCounter = 0;
        for (int i = modEnd + 2; i < input.length(); i++) {
            if (input.charAt(i) == '(') {
                parenthesisCounter++;
            } else if (input.charAt(i) == ')') {
                parenthesisCounter--;
            }
            if (parenthesisCounter == -1) {
                resultEnd = i;
                break;
            }
        }

        String allResultsString = input.substring(modEnd + 2, resultEnd);
        String[] resultStringsUnordered = allResultsString.split(",");
        String[] resultStringsOrdered = new String[4];
        for (String resultString : resultStringsUnordered) {
            resultString = resultString.trim();
            int index = -1;

            if (resultString.startsWith("CF:")) {
                index = 0;
            } else if (resultString.startsWith("F:")) {
                index = 1;
            } else if (resultString.startsWith("S:")) {
                index = 2;
            } else if (resultString.startsWith("CS:")) {
                index = 3;
            }

            if (index == -1 || resultStringsOrdered[index] != null) {
                return input;
            } else {
                resultStringsOrdered[index] = resultString.substring(resultString.indexOf(":") + 1);
            }
        }
        for (int i = 0; i < resultStringsOrdered.length; i++) {
            if (resultStringsOrdered[i] == null) {
                resultStringsOrdered[i] = "0";
            }
        }

        String modString = input.substring(modStart + 1, DCindex);
        String DCString = input.substring(DCindex + 2, modEnd);

        try {
            int mod = (int) CompositeCalculation.expressionToAverage(modString, level);
            int DC = (int) CompositeCalculation.expressionToAverage(DCString, level);

            double[] resultChance = resultChance(DC - mod);

//            System.out.println(Arrays.toString(resultChance));

            StringBuilder finalString = new StringBuilder("(");
            for (int i = 0; i < 4; i++) {
                finalString.append("(").append(resultStringsOrdered[i]).append("*").append(resultChance[i]).append(")");
                finalString.append("+");
            }
            finalString.deleteCharAt(finalString.length() - 1);
            finalString.append(")");

//            System.out.println(finalString);

            return finalString.toString();
        } catch (Exception e) {
            return input;
        }
    }

    public static double[] resultChance(int effectiveDC) {
        double[] resultChance = new double[4];

        // critFails
        if (effectiveDC <= 1) {
            resultChance[0] = 0;
        } else if (effectiveDC <= 10) {
            resultChance[0] = 0.05;
        } else if (effectiveDC >= 30) {
            resultChance[0] = 0.95;
        } else {
            resultChance[0] = (effectiveDC - 10) * 0.05;
        }

        // fails
        if (effectiveDC <= -9 || effectiveDC == 2) {
            resultChance[1] = 0;
        } else if (effectiveDC <= 1 || effectiveDC >= 30) {
            resultChance[1] = 0.05;
        } else if (effectiveDC <= 11) {
            resultChance[1] = (effectiveDC - 2) * 0.05;
        } else if (effectiveDC <= 20) {
            resultChance[1] = 0.45;
        } else {
            resultChance[1] = (29 - effectiveDC) * 0.05;
        }

        // succeeds
        if (effectiveDC >= 30) {
            resultChance[2] = 0;
        } else if (effectiveDC <= -9 || effectiveDC >= 21) {
            resultChance[2] = 0.05;
        } else if (effectiveDC <= 2) {
            resultChance[2] = (effectiveDC + 8) * 0.05;
        } else if (effectiveDC <= 10) {
            resultChance[2] = 0.5;
        } else {
            resultChance[2] = (20 - effectiveDC) * 0.05;
        }

        // crit succeeds
        if (effectiveDC <= -9) {
            resultChance[3] = 0.95;
        } else if (effectiveDC <= 10) {
            resultChance[3] = (11 - effectiveDC) * 0.05;
        } else if (effectiveDC <= 20) {
            resultChance[3] = 0.05;
        } else {
            resultChance[3] = 0;
        }

        return resultChance;
    }
}
