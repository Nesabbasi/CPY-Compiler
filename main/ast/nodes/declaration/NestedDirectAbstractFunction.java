package main.ast.nodes.declaration;

import main.ast.nodes.List.ParameterList;
import main.visitor.IVisitor;

public class NestedDirectAbstractFunction extends DirectAbstractDeclarator {
    private DirectAbstractDeclarator inner;

    @Override
    public void setParameterList(ParameterList parameterList) {
        this.parameterList = parameterList;
    }

    public void setInner(DirectAbstractDeclarator inner) {
        this.inner = inner;
    }

    private ParameterList parameterList;

    public NestedDirectAbstractFunction(DirectAbstractDeclarator inner, ParameterList parameterList) {
        this.inner = inner;
        this.parameterList = parameterList;
    }

    public DirectAbstractDeclarator getInner() {
        return inner;
    }

    public ParameterList getParameterList() {
        return parameterList;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
