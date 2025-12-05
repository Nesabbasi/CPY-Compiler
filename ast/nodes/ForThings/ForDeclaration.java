package main.ast.nodes.ForThings;

import main.ast.nodes.Node;
import main.ast.nodes.Specifiers.DeclarationSpecifier;
import main.ast.nodes.Specifiers.DeclarationSpecifiers;
import main.ast.nodes.declaration.InitDeclaratorList;
import main.visitor.IVisitor;

public class ForDeclaration extends Node {
private DeclarationSpecifiers declarationSpecifier;

    public ForDeclaration(DeclarationSpecifiers declarationSpecifier) {
        this.declarationSpecifier = declarationSpecifier;
    }

    public DeclarationSpecifiers getDeclarationSpecifier() {
        return declarationSpecifier;
    }

    public void setDeclarationSpecifier(DeclarationSpecifiers declarationSpecifier) {
        this.declarationSpecifier = declarationSpecifier;
    }

    public InitDeclaratorList getInitDeclaratorList() {
        return initDeclaratorList;
    }

    public void setInitDeclaratorList(InitDeclaratorList initDeclaratorList) {
        this.initDeclaratorList = initDeclaratorList;
    }

    private InitDeclaratorList initDeclaratorList;
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

}
