package calculationsOld;

import util.Formatting;
import util.Testing;

public class BasicMath {
    public static String adding(String origional) {
        // (5 + 4)*2
        String result = origional.replace(" ", "");
        int startPointer = 0;
        while(startPointer < result.length()) {
            int expressionStart = startPointer;
            int expressionEnd = -1;
            int operationIndex = -1;
            boolean expressionFailed = false;

            outerloop:
            for (int i = startPointer; i < result.length(); i++) {
                switch (result.charAt(i)) {
                    case '(' -> {
                        expressionStart = i;
                        operationIndex = i;
                    }
                    case ')' -> {
                        if (operationIndex < 0) {
                            expressionStart = i + 1;
                            operationIndex = -1;
                        } else if (result.charAt(operationIndex) == '(') {
                            expressionEnd = i;
                            break outerloop;
                        } else {
                            expressionEnd = i - 1;
                            break outerloop;
                        }
                    }
                    case '*', '/' -> {
                        if (operationIndex == -1) {
                            operationIndex = i;
                        } else if (operationIndex == -2) {
                            expressionStart = i + 1;
                            operationIndex = -1;
                        } else {
                            switch (result.charAt(operationIndex)) {
                                case '*', '/' -> {
                                    expressionEnd = i - 1;
                                    break outerloop;
                                }
                                case '+', '(' -> {
                                    expressionStart = operationIndex + 1;
                                    operationIndex = i;
                                }
                            }
                        }
                    }
                    case '+' -> {
                        if (operationIndex == -1) {
                            operationIndex = i;
                        } else if (operationIndex == -2) {
                            expressionStart = i + 1;
                            operationIndex = -1;
                        } else if (result.charAt(operationIndex) == '(') {
                            expressionStart = operationIndex + 1;
                            operationIndex = i;
                        } else {
                            expressionEnd = i - 1;
                            break outerloop;
                        }
                    }
                    default -> {
                        if (!(Testing.isNumber(result.charAt(i)))) {
                            expressionStart = i + 1;
                            operationIndex = -2;
                        }
                    }
                }
//                System.out.println(i);
//                System.out.println(expressionStart + " " + expressionEnd + " " + operationIndex);
            }
//            System.out.println(expressionStart + " " + expressionEnd + " " + operationIndex);

            if (operationIndex >= 0) {
                if (expressionEnd == -1) {
                    expressionEnd = result.length() - 1;
                }
                try {
                    // do math
                    char operation = result.charAt(operationIndex);
                    switch (operation) {
                        case '+', '*', '/' -> {
                            double firstNum = Double.parseDouble(result.substring(expressionStart, operationIndex));
                            double secondNum = Double.parseDouble(result.substring(operationIndex + 1, expressionEnd + 1));
                            double value = switch (operation) {
                                case '+' -> firstNum + secondNum;
                                case '*' -> firstNum * secondNum;
                                case '/' -> Math.floor(firstNum / secondNum);
                                default -> 0;
                            };
                            result = result.replace(
                                    result.substring(expressionStart, expressionEnd + 1),
                                    Formatting.doubleToString(value)
                            );
                        }
                        case '(' -> result = result.replace(
                                result.substring(expressionStart, expressionEnd + 1),
                                result.substring(expressionStart + 1, expressionEnd)
                        );
                        default -> expressionFailed = true;
                    }
                } catch (Exception ignored) {
                    expressionFailed = true;
                }
            } else {
                expressionFailed = true;
            }

            if (expressionFailed) {
                startPointer = Math.max(expressionStart, expressionEnd) + 1;
            }
        }

        return result;
    }
}
