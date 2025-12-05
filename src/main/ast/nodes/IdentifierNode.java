package main.ast.nodes;

import main.visitor.IVisitor;

public class IdentifierNode extends Node{

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    String name;

    public IdentifierNode(String name) {
        this.name = name;
    }
    public IdentifierNode(String name,int line) {
        this.name = name;
        this.setLine(line);
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
