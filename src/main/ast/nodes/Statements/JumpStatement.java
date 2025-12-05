package main.ast.nodes.Statements;

import main.ast.nodes.Expressions.Expression;
import main.visitor.IVisitor;

public abstract class JumpStatement extends Statement {
    public void setExpression(Expression expression) {
        this.expression = expression;
    }

    public Expression getExpression() {
        return expression;
    }

    Expression expression;
//    @Override
//    public <T> T accept(IVisitor<T> visitor) {
//        return visitor.visit(this);
//    }
}

