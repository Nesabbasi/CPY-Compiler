package main.ast.nodes.declaration;

import main.ast.nodes.BlockItem;
import main.visitor.IVisitor;

public abstract class ExternalDeclaration extends BlockItem {
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

}
