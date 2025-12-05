package main.ast.nodes.declaration;

import main.visitor.IVisitor;

public class DummyExternalDeclarationList extends ExternalDeclaration{
    public DummyExternalDeclarationList() {
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
