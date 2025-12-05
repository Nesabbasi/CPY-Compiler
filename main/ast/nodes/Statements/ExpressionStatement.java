package main.ast.nodes.Statements;

import main.ast.nodes.Expressions.Expression;
import main.visitor.IVisitor;

public class ExpressionStatement extends Statement {
    public void setExpression(Expression expression) {
        this.expression = expression;
    }

    Expression expression;
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    public Expression getExpression() {
        return expression;
    }
}
