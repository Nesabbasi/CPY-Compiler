package main.ast.nodes.declaration;

import main.ast.nodes.IdentifierNode;
import main.visitor.IVisitor;

public class DeclaratorDeclarator extends DirectDeclarator {
    public DeclaratorDeclarator(Declarator declarator) {
        this.declarator = declarator;
    }

    public Declarator getDeclarator() {
        return declarator;
    }

    public void setDeclarator(Declarator declarator) {
        this.declarator = declarator;
    }

    private Declarator declarator;

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
