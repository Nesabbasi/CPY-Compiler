package main.visitor;

import main.ast.nodes.Expressions.ArgumentExpression;
import main.ast.nodes.declaration.FunctionDefinition;

public class DependencyNode {
    public ArgumentExpression getArgumentExpression() {
        return argumentExpression;
    }

    public FunctionDefinition getFunctionDefinition() {
        return functionDefinition;
    }

    public void setArgumentExpression(ArgumentExpression argumentExpression) {
        this.argumentExpression = argumentExpression;
    }

    private ArgumentExpression argumentExpression;
    private FunctionDefinition functionDefinition;

    public DependencyNode(ArgumentExpression argumentExpression, FunctionDefinition functionDefinition) {
        this.argumentExpression = argumentExpression;
        this.functionDefinition = functionDefinition;
    }
}
