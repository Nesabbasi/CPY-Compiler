package main.ast.nodes.List;
import main.ast.nodes.Expressions.Expression;
import main.ast.nodes.Node;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class DesignatorExpression extends Designator{
    Expression expression;

    public DesignatorExpression(Expression expression) {
        this.expression = expression;
    }

    public Expression getExpression() {
        return expression;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    public void setExpression(Expression expression) {
        this.expression = expression;
    }
}
