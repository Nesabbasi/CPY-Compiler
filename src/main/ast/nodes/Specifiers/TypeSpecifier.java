package main.ast.nodes.Specifiers;
import java.util.ArrayList;
import java.util.List;
import main.visitor.IVisitor;

public  abstract class TypeSpecifier extends DeclarationSpecifier{
//    @Override
//    public int getLine() {
//        return 10;
//    }
//    public TypeSpecifier() {
//        DeclarationSpecifier_=new ArrayList<>();
//    }
//   private List<DeclarationSpecifier> DeclarationSpecifier_;
//    @Override
//    public  void AddDeclarationSpecifier(DeclarationSpecifier ds){
//        DeclarationSpecifier_.add(ds);
//
//    }
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
