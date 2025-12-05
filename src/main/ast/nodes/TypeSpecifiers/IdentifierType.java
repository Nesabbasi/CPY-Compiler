package main.ast.nodes.TypeSpecifiers;

import main.ast.nodes.IdentifierNode;
import main.ast.nodes.Specifiers.TypeSpecifier;
import main.visitor.IVisitor;

public class IdentifierType extends TypeSpecifier {
    @Override
    public IdentifierNode getIdentifierNode() {
        return identifierNode;
    }

    public void setIdentifierNode(IdentifierNode identifierNode) {
        this.identifierNode = identifierNode;
    }
    public void changeName(String name){
        this.identifierNode=new IdentifierNode(name);
    }

    private IdentifierNode identifierNode;
    public IdentifierType(String name) {
        identifierNode=new IdentifierNode(name);

    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
