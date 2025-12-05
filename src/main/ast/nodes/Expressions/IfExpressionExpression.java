package main.ast.nodes.Expressions;

import main.visitor.IVisitor;

public class IfExpressionExpression extends Expression{
    public IfExpressionExpression(Expression condition, Expression yes, Expression no) {
        this.condition = condition;
        this.no = no;
        this.yes = yes;
    }

    private Expression no;

    public Expression getYes() {
        return yes;
    }

    public void setYes(Expression yes) {
        this.yes = yes;
    }

    public Expression getNo() {
        return no;
    }

    public void setNo(Expression no) {
        this.no = no;
    }

    public Expression getCondition() {
        return condition;
    }

    public void setCondition(Expression condition) {
        this.condition = condition;
    }

    private Expression yes;

   

    private Expression condition;
        @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
