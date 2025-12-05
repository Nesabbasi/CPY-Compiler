package main.ast.nodes.declaration;

import main.ast.nodes.Node;
import main.ast.nodes.Specifiers.DeclarationSpecifier;
import main.ast.nodes.Specifiers.DeclarationSpecifiers;
import main.visitor.IVisitor;

public class ParameterDeclaration extends Node {
    public DeclarationSpecifiers getDeclarationSpecifiers() {
        return declarationSpecifiers;
    }

    public void setDeclarationSpecifiers(DeclarationSpecifiers declarationSpecifiers) {
        this.declarationSpecifiers = declarationSpecifiers;
    }
    public String getName(){
        int lastIndex=0;
        if(!declarationSpecifiers.getDeclarationSpecifier_().isEmpty()){
            lastIndex=declarationSpecifiers.getDeclarationSpecifier_().size()-1;
        }
        return  declarationSpecifiers.getDeclarationSpecifier_().get(lastIndex).getIdentifierNode().getName();
    }

    public AbstractDeclarator getAbstractDeclarator() {
        return abstractDeclarator;
    }

    public Declarator getDeclarator() {
        return declarator;
    }

    DeclarationSpecifiers declarationSpecifiers;

    public void setDeclarator(Declarator declarator) {
        this.declarator = declarator;
    }

    Declarator declarator;

    public void setAbstractDeclarator(AbstractDeclarator abstractDeclarator) {
        this.abstractDeclarator = abstractDeclarator;
    }

    AbstractDeclarator abstractDeclarator;

    public ParameterDeclaration(DeclarationSpecifiers declarationSpecifiers) {
        this.declarationSpecifiers = declarationSpecifiers;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
