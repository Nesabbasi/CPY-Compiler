package main.ast.nodes.declaration;

import main.ast.nodes.Expressions.ConstantExpression;
import main.ast.nodes.Expressions.operators.AssignmentOperator;
import main.ast.nodes.Node;
import main.visitor.IVisitor;

public class InitDeclarator extends Node {
    public void setInitializer(Initializer initializer) {
        this.initializer = initializer;
    }

    public Initializer getInitializer() {
        return initializer;
    }

    public Declarator getDeclarator() {
        return declarator;
    }

    private Initializer initializer;

    public InitDeclarator() {
       // this.initializers = new ArrayList<>();
    }

    public AssignmentOperator getAssignmentOperator() {
        return assignmentOperator;
    }

    public void setAssignmentOperator(AssignmentOperator assignmentOperator) {
        this.assignmentOperator = assignmentOperator;
    }

    AssignmentOperator assignmentOperator;
    public void setDeclarator(Declarator declarator) {
        this.declarator = declarator;
    }

    Declarator declarator;
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

}
