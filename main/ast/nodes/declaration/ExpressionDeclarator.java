package main.ast.nodes.declaration;

import main.ast.nodes.Expressions.Expression;
import main.visitor.IVisitor;

public class ExpressionDeclarator extends DirectDeclarator {

    public DirectDeclarator getDirectDeclarator() {
        return directDeclarator;
    }

    public void setDirectDeclarator(DirectDeclarator directDeclarator) {
        this.directDeclarator = directDeclarator;
    }

    public Expression getExpression() {
        return expression;
    }

    private DirectDeclarator directDeclarator;

    public ExpressionDeclarator(DirectDeclarator directDeclarator) {
        this.directDeclarator = directDeclarator;
    }
    @Override
    public void setExpression(Expression expression) {
        this.expression = expression;
    }

    private Expression expression;

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
