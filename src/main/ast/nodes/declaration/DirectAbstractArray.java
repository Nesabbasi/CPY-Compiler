package main.ast.nodes.declaration;

import main.ast.nodes.Expressions.Expression;
import main.visitor.IVisitor;

public class DirectAbstractArray extends DirectAbstractDeclarator {
    private Expression expression;

    public Expression getExpression() {
        return expression;
    }

    public DirectAbstractArray() {
    }

    public DirectAbstractArray(Expression expression) {
        this.expression = expression;
    }
    @Override
    public void setExpression(Expression size) {
        this.expression = size;
    }

    public Expression getSize() {
        return expression;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
