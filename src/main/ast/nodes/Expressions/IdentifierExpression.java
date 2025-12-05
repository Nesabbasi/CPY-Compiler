package main.ast.nodes.Expressions;

import main.ast.nodes.IdentifierNode;
import main.visitor.IVisitor;

public class IdentifierExpression extends Expression{
    public IdentifierExpression( String identifierName) {
        //this.leftOperand = leftOperand;
        this.identifierNode=new IdentifierNode(identifierName);
        //this.rightOperand = rightOperand;
    }

    public IdentifierNode getIdentifierNode() {
        return identifierNode;
    }

    public void setIdentifierNode(IdentifierNode identifierNode) {
        this.identifierNode = identifierNode;
    }

    //    public void setRightOperand(Expression rightOperand) {
//        this.rightOperand = rightOperand;
//    }
    IdentifierNode identifierNode;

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
}
