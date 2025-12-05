package main.ast.nodes.List;
import main.ast.nodes.Expressions.Expression;
import main.ast.nodes.IdentifierNode;
import main.visitor.IVisitor;

public class DesignatorIdentifier extends Designator{
   private IdentifierNode identifierNode;

    public DesignatorIdentifier(IdentifierNode identifierNode) {
        this.identifierNode = identifierNode;
    }


    public IdentifierNode getIdentifierNode() {
        return identifierNode;
    }

    public void setIdentifierNode(IdentifierNode identifierNode) {
        this.identifierNode = identifierNode;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }


}
