package main.ast.nodes.Specifiers;

import main.ast.nodes.Node;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class DeclarationSpecifiers extends Node {

    public DeclarationSpecifiers() {
        DeclarationSpecifier_=new ArrayList<>();
    }

    public List<DeclarationSpecifier> getDeclarationSpecifier_() {
        return DeclarationSpecifier_;
    }

    public void setDeclarationSpecifier_(List<DeclarationSpecifier> declarationSpecifier_) {
        DeclarationSpecifier_ = declarationSpecifier_;
    }

    private List<DeclarationSpecifier> DeclarationSpecifier_;

    public  void AddDeclarationSpecifier(DeclarationSpecifier ds){
        DeclarationSpecifier_.add(ds);

    }
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
