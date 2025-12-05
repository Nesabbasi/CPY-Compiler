package main.ast.nodes.TypeErrors;

public class ReturnTypeMismatch extends RuntimeException {
    public ReturnTypeMismatch(String message) {
        super(message);
    }
}
