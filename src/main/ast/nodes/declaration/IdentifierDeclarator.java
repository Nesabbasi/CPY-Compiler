package main.ast.nodes.declaration;

import main.ast.nodes.IdentifierNode;
import main.ast.nodes.Node;
import main.visitor.IVisitor;

import java.util.List;

public class IdentifierDeclarator extends DirectDeclarator {
    @Override
    public IdentifierNode getIdentifierNode() {
        return identifierNode;
    }

    public void setIdentifierNode(IdentifierNode identifierNode,int lineNum) {
        this.identifierNode = identifierNode;
        identifierNode.setLine(lineNum);
    }

    IdentifierNode identifierNode;

    public IdentifierDeclarator(IdentifierNode identifierNode,int lineNum) {
        this.identifierNode = identifierNode;
        identifierNode.setLine(lineNum);
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
