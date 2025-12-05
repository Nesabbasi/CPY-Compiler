package main.ast.nodes.Expressions;

import main.visitor.IVisitor;

public class PostFixExpression extends Expression{
    public PostFixExpression(Expression leftOperand, String operand) {
        this.leftOperand = leftOperand;
        this.operand = operand;
      //  this.rightOperand = rightOperand;
    }

//    public void setRightOperand(Expression rightOperand) {
//        this.rightOperand = rightOperand;
//    }
    String operand;
//

    public Expression getLeftOperand() {
        return leftOperand;
    }

    public String getOperand() {
        return operand;
    }

    public void setOperand(String operand) {
        this.operand = operand;
    }
//   private Expression rightOperand;

    public void setLeftOperand(Expression leftOperand) {
        this.leftOperand = leftOperand;
    }

    private Expression leftOperand;
        @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
