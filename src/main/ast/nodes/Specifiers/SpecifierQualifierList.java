package main.ast.nodes.Specifiers;

import main.ast.nodes.Node;
import main.visitor.IVisitor;

public  class SpecifierQualifierList extends Node {
    public void setTypeSpecifier(TypeSpecifier typeSpecifier) {
        this.typeSpecifier = typeSpecifier;
    }

    public SpecifierQualifierList getSpecifierQualifierList() {
        return specifierQualifierList;
    }

    public TypeSpecifier getTypeSpecifier() {
        return typeSpecifier;
    }

    public void setSpecifierQualifierList(SpecifierQualifierList specifierQualifierList) {
        this.specifierQualifierList = specifierQualifierList;
    }

    SpecifierQualifierList specifierQualifierList;
    TypeSpecifier typeSpecifier;
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    //public abstract void AddDeclarationSpecifier(DeclarationSpecifier ds);
}
