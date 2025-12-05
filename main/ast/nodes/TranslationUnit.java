package main.ast.nodes;

import main.visitor.IVisitor;
import main.ast.nodes.declaration.ExternalDeclaration;

import java.util.ArrayList;
import java.util.List;

public class TranslationUnit extends  Node  {
    private List<ExternalDeclaration> ExternalDeclarations;

    public List<ExternalDeclaration> getExternalDeclarations() {
        return ExternalDeclarations;
    }

    public void setExternalDeclarations(List<ExternalDeclaration> externalDeclarations) {
        ExternalDeclarations = externalDeclarations;
    }

    public  void AddExternalDeclaration(ExternalDeclaration exDec){ExternalDeclarations.add(exDec);}

    public TranslationUnit() {
        ExternalDeclarations=new ArrayList<ExternalDeclaration>();
    }
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
