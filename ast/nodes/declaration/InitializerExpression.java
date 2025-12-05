package main.ast.nodes.declaration;

import main.ast.nodes.Expressions.Expression;
import main.visitor.IVisitor;

public class InitializerExpression extends Initializer {
    public Expression getExpression() {
        return expression;
    }

    public void setExpression(Expression expression) {
        this.expression = expression;
    }

    private  Expression expression;

    public InitializerExpression(Expression expression) {
        this.expression = expression;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
