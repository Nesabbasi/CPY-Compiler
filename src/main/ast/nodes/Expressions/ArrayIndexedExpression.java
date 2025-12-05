package main.ast.nodes.Expressions;

import main.visitor.IVisitor;

public class ArrayIndexedExpression extends Expression{


   private Expression outExpression;
    private Expression InExpression;

//    //public BracedExpression(Expression expression) {
//        this.expression = expression;
//    }

    public ArrayIndexedExpression(Expression inExpression, Expression outExpression) {
        InExpression = inExpression;
        this.outExpression = outExpression;
    }

    public Expression getInExpression() {
        return InExpression;
    }

    public void setInExpression(Expression inExpression) {
        InExpression = inExpression;
    }

    public Expression getOutExpression() {
        return outExpression;
    }

    public void setOutExpression(Expression outExpression) {
        this.outExpression = outExpression;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
