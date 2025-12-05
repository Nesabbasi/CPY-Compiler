package main.ast.nodes.declaration;

import main.ast.nodes.Node;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class Declarator extends Node {
    public List<Pointer> getPointers() {
        return pointers;
    }

    public void setPointers(List<Pointer> pointers) {
        this.pointers = pointers;
    }

    public DirectDeclarator getDirectDeclarator() {
        return directDeclarator;
    }

    private List <Pointer> pointers= new ArrayList<>();

    public void setDirectDeclarator(DirectDeclarator directDeclarator_) {
        this.directDeclarator= directDeclarator_;
    }

   private DirectDeclarator directDeclarator;
    public void AddPointer(Pointer p_){pointers.add(p_);}
    public Declarator() {
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
