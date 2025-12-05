package main.ast.nodes.Statements;

import main.visitor.IVisitor;

public class ReturnStatement extends  JumpStatement{
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
