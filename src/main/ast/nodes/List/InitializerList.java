package main.ast.nodes.List;
import main.ast.nodes.Node;
import main.ast.nodes.declaration.Initializer;
import main.visitor.IVisitor;
import org.antlr.v4.runtime.misc.Pair;

import java.util.ArrayList;
import java.util.List;

public class InitializerList extends Node{
    private List<Pair<Designation, Initializer>> pairs = new ArrayList<>();

    public void setTempDesignation(Designation tempDesignation) {
        this.tempDesignation = tempDesignation;
    }
    public void AddDesignationAndInitializer( Initializer i) {
        pairs.add(new Pair<>(tempDesignation, i));
        tempDesignation=null;

    }

    public Designation getDesignation() {
        return designation;
    }

    public Initializer getInitializer() {
        return initializer;
    }

    public List<Pair<Designation, Initializer>> getPairs() {
        return pairs;
    }

    public void setPairs(List<Pair<Designation, Initializer>> pairs) {
        this.pairs = pairs;
    }

    public Designation getTempDesignation() {
        return tempDesignation;
    }

    public Initializer getTempInitializer() {
        return tempInitializer;
    }

    public void setTempInitializer(Initializer tempInitializer) {
        this.tempInitializer = tempInitializer;
    }

    private Designation tempDesignation = null;
    private Initializer tempInitializer = null;
    public void setInitializer(Initializer initializer) {
        this.initializer = initializer;
    }

    private Initializer initializer;

    public void setDesignation(Designation designation) {
        this.designation = designation;
    }

    private Designation designation;


    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
