package main.ast.nodes.declaration;

import main.visitor.IVisitor;
import main.ast.nodes.Node;

import java.util.ArrayList;
import java.util.List;

public class DeclarationList extends Node{
    private List<Declaration> Declarations;

    public void setDeclaration(Declaration declaration) {
        this.declaration = declaration;
    }

    public Declaration getDeclaration() {
        return declaration;
    }

    public List<Declaration> getDeclarations() {
        return Declarations;
    }

    public void setDeclarations(List<Declaration> declarations) {
        Declarations = declarations;
    }

    private Declaration declaration;
    public DeclarationList() {
        Declarations=new ArrayList<>();
    }
   public void AddDeclaration(Declaration d){Declarations.add(d);}
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
