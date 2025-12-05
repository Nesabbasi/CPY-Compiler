package main.ast.nodes.Expressions;

import main.visitor.IVisitor;
import   main.ast.nodes.Expressions.operators.*;
public class BinaryExpression extends Expression{
    public BinaryExpression(Expression leftOperand, String operand, Expression rightOperand) {
        this.leftOperand = leftOperand;
        this.operand = BinaryOperator.fromString(operand);
        this.rightOperand = rightOperand;
    }

    public void setRightOperand(Expression rightOperand) {
        this.rightOperand = rightOperand;
    }
    BinaryOperator operand;

    public Expression getRightOperand() {
        return rightOperand;
    }

    public BinaryOperator getOperand() {
        return operand;
    }

    public void setOperand(BinaryOperator operand) {
        this.operand = operand;
    }

    public Expression getLeftOperand() {
        return leftOperand;
    }

    private Expression rightOperand;

    public void setLeftOperand(Expression leftOperand) {
        this.leftOperand = leftOperand;
    }

    private Expression leftOperand;
        @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
