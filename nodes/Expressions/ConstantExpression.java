package main.ast.nodes.Expressions;

import main.visitor.IVisitor;

public class ConstantExpression extends Expression{
    public ConstantExpression(String identifierName) {
        this.identifierName = identifierName;
    }
    String identifierName;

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
