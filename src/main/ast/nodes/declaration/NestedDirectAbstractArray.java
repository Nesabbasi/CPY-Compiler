package main.ast.nodes.declaration;

import main.ast.nodes.Expressions.Expression;
import main.visitor.IVisitor;

public class NestedDirectAbstractArray extends DirectAbstractDeclarator {
    private DirectAbstractDeclarator inner;
    @Override
    public void setExpression(Expression expression) {
        this.expression = expression;
    }

    public void setInner(DirectAbstractDeclarator inner) {
        this.inner = inner;
    }

    private Expression expression;

    public NestedDirectAbstractArray(DirectAbstractDeclarator inner, Expression expression) {
        this.inner = inner;
        this.expression = expression;
    }

    public NestedDirectAbstractArray(DirectAbstractDeclarator inner) {
        this.inner = inner;
    }

    public DirectAbstractDeclarator getInner() {
        return inner;
    }

    public Expression getExpression() {
        return expression;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
