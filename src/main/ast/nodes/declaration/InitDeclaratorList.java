package main.ast.nodes.declaration;

import main.ast.nodes.Node;
import main.visitor.IVisitor;

import java.security.PublicKey;
import java.util.ArrayList;
import java.util.List;

public class InitDeclaratorList extends Node {
  private List<InitDeclarator> InitDeclarators;

    public void setInitDeclaratorSingle(InitDeclarator initDeclaratorSingle_) {
        InitDeclaratorSingle = initDeclaratorSingle_;
    }

    public void setCommaAvailable(boolean commaAvailable) {
        this.commaAvailable = commaAvailable;
    }

    public boolean isCommaAvailable() {
        return commaAvailable;
    }

    private boolean commaAvailable=false;
    public List<InitDeclarator> getInitDeclarators() {
        return InitDeclarators;
    }

    public void setInitDeclarators(List<InitDeclarator> initDeclarator_) {
        InitDeclarators = initDeclarator_;
    }

    public InitDeclarator getInitDeclaratorSingle() {
        return InitDeclaratorSingle;
    }

    private InitDeclarator InitDeclaratorSingle;
    public InitDeclaratorList() {
        InitDeclarators=new ArrayList<>();
    }
    public void AddInitDeclarator(InitDeclarator ID){InitDeclarators.add(ID);}

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
