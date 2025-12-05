package main.ast.nodes.Expressions;

import main.ast.nodes.List.InitializerList;
import main.ast.nodes.declaration.TypeName;
import main.visitor.IVisitor;

public class TypeInExpression extends Expression{

TypeName typeName;

    public InitializerList getInitializerList() {
        return initializerList;
    }

    public void setInitializerList(InitializerList initializerList) {
        this.initializerList = initializerList;
    }

    public TypeName getTypeName() {
        return typeName;
    }

    public void setTypeName(TypeName typeName) {
        this.typeName = typeName;
    }

    InitializerList initializerList;
    //Expression expression;



    public TypeInExpression(InitializerList initializerList, TypeName typeName) {
        this.initializerList = initializerList;
        this.typeName = typeName;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
