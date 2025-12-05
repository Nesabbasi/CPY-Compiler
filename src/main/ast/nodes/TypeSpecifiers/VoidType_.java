package main.ast.nodes.TypeSpecifiers;

import main.ast.nodes.Specifiers.TypeSpecifier;
import main.visitor.IVisitor;

public class VoidType_ extends TypeSpecifier {
//   @Override
//   public int getLine() {
//       return s
//   }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
