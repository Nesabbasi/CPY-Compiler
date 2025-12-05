package main.ast.nodes.declaration;
import main.ast.nodes.Specifiers.*;
import main.ast.nodes.TypeSpecifiers.IdentifierType;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class Declaration extends ExternalDeclaration{
    public Declaration() {
    }
    public DeclarationSpecifier getType(){return declarationSpecifiers_.getDeclarationSpecifier_().get(0);}
    public void setInitDeclaratorList(InitDeclaratorList initDeclaratorList) {
        this.initDeclaratorList = initDeclaratorList;
    }
    public void setDeclarationSpecifiers(DeclarationSpecifiers dS) {
        this.declarationSpecifiers_ = dS;
    }

    public DeclarationSpecifiers getDeclarationSpecifiers_() {
        return declarationSpecifiers_;
    }

    public void setDeclarationSpecifiers_(DeclarationSpecifiers declarationSpecifiers_) {
        this.declarationSpecifiers_ = declarationSpecifiers_;
    }
    public String getName(){
        var declarationSpecifierList=this.declarationSpecifiers_.getDeclarationSpecifier_();
        String variable_name="";
        for(var declarationSpecifier :declarationSpecifierList){
            if(declarationSpecifier instanceof IdentifierType){
                variable_name=((IdentifierType) declarationSpecifier).getIdentifierNode().getName();
            }
        }

        return variable_name;
    }
    public InitDeclaratorList getInitDeclaratorList() {
        return initDeclaratorList;
    }

    private DeclarationSpecifiers declarationSpecifiers_;
   private InitDeclaratorList initDeclaratorList;

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}


