package main.ast.nodes.TypeErrors;

public class ArgumentTypeMismatch extends RuntimeException {
    public ArgumentTypeMismatch(String message) {
        super(message);
    }
}
