package main.ast.nodes.Specifiers;

import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class DummyDeclarationSpecifier extends DeclarationSpecifier{
    public DummyDeclarationSpecifier() {
       // DeclarationSpecifier_=new ArrayList<>();
    }

    public boolean isTypedef() {
        return typedef;
    }

    public void setTypedef(boolean typedef) {
        this.typedef = typedef;
    }

    public boolean isConst_() {
        return const_;
    }

    public void setConst_(boolean const_) {
        this.const_ = const_;
    }

    private boolean typedef=false;
    private boolean const_=false;

    public DummyDeclarationSpecifier(boolean typedef, boolean const_) {
        this.typedef = typedef;
        this.const_ = const_;
    }

    //private List<DeclarationSpecifier> DeclarationSpecifier_;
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
