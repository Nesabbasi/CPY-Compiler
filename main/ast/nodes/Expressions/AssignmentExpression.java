package main.ast.nodes.Expressions;

import main.ast.nodes.Expressions.operators.AssignmentOperator;
import main.ast.nodes.Expressions.operators.BinaryOperator;
import main.visitor.IVisitor;

public class AssignmentExpression extends Expression{
    public AssignmentExpression(Expression leftOperand, AssignmentOperator operand, Expression rightOperand) {
        this.leftOperand = leftOperand;
        this.operand = operand;
        this.rightOperand = rightOperand;
    }

    public void setRightOperand(Expression rightOperand) {
        this.rightOperand = rightOperand;
    }
    AssignmentOperator operand;

    public Expression getLeftOperand() {
        return leftOperand;
    }

    public AssignmentOperator getOperand() {
        return operand;
    }

    public void setOperand(AssignmentOperator operand) {
        this.operand = operand;
    }

    public Expression getRightOperand() {
        return rightOperand;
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
