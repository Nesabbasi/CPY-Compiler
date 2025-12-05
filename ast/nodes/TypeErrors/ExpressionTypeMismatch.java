package main.ast.nodes.TypeErrors;

public class ExpressionTypeMismatch extends RuntimeException {
    public ExpressionTypeMismatch(String message) {
        super(message);
    }
}
