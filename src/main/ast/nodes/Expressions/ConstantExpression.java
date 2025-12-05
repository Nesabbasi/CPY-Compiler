package main.ast.nodes.Expressions;

import main.visitor.IVisitor;

public class ConstantExpression extends Expression{
    public ConstantExpression(String identifierName) {
        //this.leftOperand = leftOperand;
        this.identifierName = identifierName;
        //this.rightOperand = rightOperand;
    }

//    public void setRightOperand(Expression rightOperand) {
//        this.rightOperand = rightOperand;
//    }
    String identifierName;

//   private Expression rightOperand;
//
//    public void setLeftOperand(Expression leftOperand) {
//        this.leftOperand = leftOperand;
//    }
//
//    private Expression leftOperand;
        @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    public String getIdentifierName() {
        return identifierName;
    }

    public void setIdentifierName(String identifierName) {
        this.identifierName = identifierName;
    }
}
