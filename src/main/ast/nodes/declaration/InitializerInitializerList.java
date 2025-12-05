package main.ast.nodes.declaration;

import main.ast.nodes.Expressions.Expression;
import main.ast.nodes.List.InitializerList;
import main.visitor.IVisitor;

public class InitializerInitializerList extends Initializer {
    public InitializerList getInitializerList() {
        return initializerList;
    }

    public void setInitializerList(InitializerList initializerList) {
        this.initializerList = initializerList;
    }

    private InitializerList initializerList;

    public InitializerInitializerList(InitializerList initializerList) {
        this.initializerList = initializerList;
    }


    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
