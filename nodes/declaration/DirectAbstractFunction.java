package main.ast.nodes.declaration;

import main.ast.nodes.List.ParameterList;
import main.visitor.IVisitor;

public class DirectAbstractFunction extends DirectAbstractDeclarator {
    private AbstractDeclarator abstractDeclarator;
    private ParameterList parameterList;

    public DirectAbstractFunction(AbstractDeclarator abstractDeclarator) {
        this.abstractDeclarator = abstractDeclarator;
    }

    public void setAbstractDeclarator(AbstractDeclarator abstractDeclarator) {
        this.abstractDeclarator = abstractDeclarator;
    }

    public AbstractDeclarator getAbstractDeclarator() {
        return abstractDeclarator;
    }
   @Override
    public void setParameterList(ParameterList parameterList) {
        this.parameterList = parameterList;
    }

    public ParameterList getParameterList() {
        return parameterList;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
