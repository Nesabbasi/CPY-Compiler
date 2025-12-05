package main.ast.nodes.List;
import main.ast.nodes.IdentifierNode;
import main.ast.nodes.Node;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class IdentifierList extends Node{
    List <IdentifierNode> identifierNodes;

    public List<IdentifierNode> getIdentifierNodes() {
        return identifierNodes;
    }

    public void setIdentifierNodes(List<IdentifierNode> identifierNodes) {
        this.identifierNodes = identifierNodes;
    }

    public IdentifierList() {
        identifierNodes=new ArrayList<>();
    }
    public void AddIdentifierNode(IdentifierNode in){identifierNodes.add(in);}

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
