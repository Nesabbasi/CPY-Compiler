package main.ast.nodes.List;

import main.ast.nodes.Node;
import main.ast.nodes.declaration.ParameterDeclaration;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class ParameterList extends Node {
    List <ParameterDeclaration> parameterDeclarations= new ArrayList<>();
   public void addParameterDeclaration(ParameterDeclaration pd){parameterDeclarations.add(pd);}

    public List<ParameterDeclaration> getParameterDeclarations() {
        return parameterDeclarations;
    }

    public void setParameterDeclarations(List<ParameterDeclaration> parameterDeclarations) {
        this.parameterDeclarations = parameterDeclarations;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
