package main.ast.nodes.Expressions;

import main.ast.nodes.IdentifierNode;
import main.visitor.IVisitor;

public class IdentifierExpression extends Expression{
    public IdentifierExpression( String identifierName) {
        this.identifierNode=new IdentifierNode(identifierName);
    }
    public IdentifierExpression( String identifierName,int line) {
        this.identifierNode=new IdentifierNode(identifierName,line);
    }
    public IdentifierNode getIdentifierNode() {
        return identifierNode;
    }

    public void setIdentifierNode(IdentifierNode identifierNode) {
        this.identifierNode = identifierNode;
    }

    IdentifierNode identifierNode;

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
