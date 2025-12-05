package main.ast.nodes.declaration;

import main.ast.nodes.Node;
import main.ast.nodes.Specifiers.SpecifierQualifierList;
import main.visitor.IVisitor;

public class TypeName extends Node {
    public TypeName() {
    }

    public TypeName(AbstractDeclarator abstractDeclarator, SpecifierQualifierList specifierQualifierList) {
        this.abstractDeclarator = abstractDeclarator;
        this.specifierQualifierList = specifierQualifierList;
    }

    public TypeName(SpecifierQualifierList specifierQualifierList) {
        this.specifierQualifierList = specifierQualifierList;
    }

    public void setSpecifierQualifierList(SpecifierQualifierList specifierQualifierList) {
        this.specifierQualifierList = specifierQualifierList;
    }



    AbstractDeclarator abstractDeclarator;

    public SpecifierQualifierList getSpecifierQualifierList() {
        return specifierQualifierList;
    }

    public AbstractDeclarator getAbstractDeclarator() {
        return abstractDeclarator;
    }

    SpecifierQualifierList specifierQualifierList;
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    public void setAbstractDeclarator(AbstractDeclarator abstractDeclarator) {
        this.abstractDeclarator = abstractDeclarator;
    }
}
