package main.ast.nodes.Specifiers;
import java.util.ArrayList;
import java.util.List;
import main.visitor.IVisitor;

public  abstract class TypeSpecifier extends DeclarationSpecifier{
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
