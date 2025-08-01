package calculations;

import java.util.Objects;

public enum Operation {
    DICE("d", 1),
    ADD("+", 3),
    MULT("*", 2),
    DIVIDE("/", 2)
    ;
    private final String string;
    private final int priority;
    Operation(String string, int priority) {
        this.string = string;
        this.priority = priority;
    }
    @Override
    public String toString() {
        return string;
    }
    public static Operation getOperation(String string) {
        for (Operation operation : Operation.values()) {
            if (Objects.equals(string, operation.string)) {
                return operation;
            }
        }
        return null;
    }
    public boolean hasPrio(Operation operation) {
        return this.priority <= operation.priority;
    }
}
