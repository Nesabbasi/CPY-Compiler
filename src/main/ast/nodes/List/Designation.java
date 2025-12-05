package main.ast.nodes.List;
import main.ast.nodes.Node;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class Designation extends Node{
    List<Designator> designators;

    public Designation() {
        designators=new ArrayList<>();
    }

    public void AddDesignator(Designator d){designators.add(d);}

    public List<Designator> getDesignators() {
        return designators;
    }

    public void setDesignators(List<Designator> designators) {
        this.designators = designators;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
