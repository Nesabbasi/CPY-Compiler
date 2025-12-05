package main.ast.nodes.declaration;

import main.ast.nodes.Expressions.Expression;
import main.ast.nodes.List.IdentifierList;
import main.ast.nodes.List.ParameterList;
import main.visitor.IVisitor;

public class ParaIdDeclarator extends DirectDeclarator {
    public ParaIdDeclarator() {
    }

    @Override
    public void setParameterList(ParameterList parameterList) {
        this.parameterList = parameterList;
    }

    public ParameterList getParameterList() {
        return parameterList;
    }

    public IdentifierList getIdentifierList() {
        return identifierList;
    }
    @Override
    public DirectDeclarator getDirectDeclarator() {
        return directDeclarator;
    }

    public void setDirectDeclarator(DirectDeclarator directDeclarator) {
        this.directDeclarator = directDeclarator;
    }

    private ParameterList parameterList;
    @Override
    public void setIdentifierList(IdentifierList identifierList) {
        this.identifierList = identifierList;
    }

    private IdentifierList identifierList;
    private DirectDeclarator directDeclarator;

    public ParaIdDeclarator(DirectDeclarator directDeclarator) {
        this.directDeclarator = directDeclarator;
    }


    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
