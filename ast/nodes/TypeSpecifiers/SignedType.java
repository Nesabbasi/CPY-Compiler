package main.ast.nodes.TypeSpecifiers;

import main.ast.nodes.Specifiers.TypeSpecifier;
import main.visitor.IVisitor;

public class SignedType extends TypeSpecifier {

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
