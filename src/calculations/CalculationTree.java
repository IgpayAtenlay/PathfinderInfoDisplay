package calculations;

import util.Formatting;

public class CalculationTree {
    private Node root;
    private boolean badTree;

    public CalculationTree() {
        this.badTree = false;
    }
    private class Node {
        private Node childOne;
        private Node childTwo;
        private double value;
        private final Operation operation;
        private final boolean isParenthesis;
        private final boolean isNumber;
        private boolean openParenthesis;
        public Node(double value) {
            this.value = value;
            this.isNumber = true;
            this.childOne = null;
            this.childTwo = null;
            this.operation = null;
            this.isParenthesis = false;
            this.openParenthesis = false;
        }
        public Node(Node childOne, Operation operation, Node childTwo) {
            this.isNumber = false;
            this.childOne = childOne;
            this.operation = operation;
            this.childTwo = childTwo;
            this.isParenthesis = false;
            this.openParenthesis = false;
        }
        public Node() {
            this.isNumber = false;
            this.childOne = null;
            this.childTwo = null;
            this.operation = null;
            this.isParenthesis = true;
            this.openParenthesis = false;
        }
        @Override
        public String toString() {
            String string = "";
            if (operation != null) {
                string = "(";
            }
            if (childOne != null) {
//                string = string + "c1:";
                string = string + childOne;
            }
            if (isNumber) {
                string = string + Formatting.doubleToString(value);
            }
            if (operation != null) {
                string = string + operation;
            }
            if (childTwo != null) {
//                string = string + "c2:";
                string = string + childTwo;
            }
            if (operation != null) {
                string = string + ")";
            }
            return string;
        }
        public double average() throws RuntimeException {
            if (isParenthesis) {
                return childTwo.average();
            } else if (isNumber) {
                return value;
            } else {
                if (childOne == null || childTwo == null || operation == null) {
                    throw new RuntimeException("Bad Formatting Error");
                }
                return switch (operation) {
                    case DICE -> childOne.average() * (childTwo.average() / 2 + 0.5);
                    case ADD -> childOne.average() + childTwo.average();
                    case MULT -> childOne.average() * childTwo.average();
                    case DIVIDE -> Math.floor(childOne.average() / childTwo.average());
                };
            }
        }
    }
    public void put(String string) throws RuntimeException {
//        System.out.println(this);
        if (string.equals("(")) {
            // open parenthesis
            if (root == null) {
                root = new Node();
            } else if (root.isNumber) {
                root = new Node(root, Operation.MULT, new Node());
                root.openParenthesis = true;
            } else {
                Node temp = root;
                Node lastSplittingOperation = null;
                while (temp.childTwo != null) {
                    if (temp.operation != null && Operation.MULT.hasPrio(temp.operation)) {
                        lastSplittingOperation = temp;
                    }
                    temp.openParenthesis = true;
                    temp = temp.childTwo;
                    // 1+(2)
                    // 1+2(3)
                    // 1/2(3)
                    // 1d2(3)
                }
                if (temp.isNumber) {
                    // 1+2(3+4)
                    if (lastSplittingOperation == null) {
                        root = new Node(root, Operation.MULT, new Node());
                        root.openParenthesis = true;
                    } else {
                        lastSplittingOperation.childTwo = new Node(lastSplittingOperation.childTwo, Operation.MULT, new Node());
                        lastSplittingOperation.childTwo.openParenthesis = true;
                    }
                } else {
                    temp.openParenthesis = true;
                    temp.childTwo = new Node();
                }
            }
        } else if (string.equals(")")) {
            // close parenthesis
            if (root != null) {
                Node temp = root;
                Node childOfRecentOpenParenthesis = root;
                while (temp.childTwo != null && temp.openParenthesis) {
                    if (temp.isParenthesis) {
                        childOfRecentOpenParenthesis = temp.childTwo;
                    }
                    temp = temp.childTwo;
                }
                temp = childOfRecentOpenParenthesis;
                while (temp != null) {
                    temp.openParenthesis = false;
                    temp = temp.childTwo;
                }
            }
        } else {
            try {
                double value = Double.parseDouble(string);
                // adding number
                if (root == null) {
                    root = new Node(value);
                } else {
                    // add number in location other than root
                    Node temp = root;
                    while (temp.childTwo != null) {
                        temp = temp.childTwo;
                    }
                    temp.childTwo = new Node(value);
                }
            } catch (Exception e) {
                Operation operation = Operation.getOperation(string);
                if (operation != null) {
                    // adding operation
                    if (root != null) {
                        if (root.operation == null) {
                            root = new Node(root, operation, null);
                        } else if (root.operation.hasPrio(operation) && !root.openParenthesis) {
                            // 4*6+5
                            // 4*6d(8+5)
                            // 4*6d8+5
                            root = new Node(root, operation, null);
                        } else {
                            Node temp = root;
                            while (temp.childTwo != null && (temp.childTwo.openParenthesis || (temp.childTwo.operation != null && !temp.childTwo.operation.hasPrio(operation)))) {
                                temp = temp.childTwo;
                            }
                            temp.childTwo = new Node(temp.childTwo, operation, null);
                        }
                    }
                } else {
                    throw new RuntimeException("Bad Formatting Error");
                }
            }
        }
    }
    public String toString() {
        if (root != null) {
            return root.toString();
        } else {
            return "EMPTY";
        }
    }
    public double average() throws RuntimeException {
        if (badTree) {
            throw new RuntimeException("Bad Formatting Error");
        }
        return root == null ? 0 : root.average();
    }

    public boolean isBadTree() {
        return badTree;
    }
    public void setBadTree() {
        this.badTree = true;
    }
}
