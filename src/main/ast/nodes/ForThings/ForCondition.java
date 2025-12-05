package main.ast.nodes.ForThings;

import main.ast.nodes.Expressions.Expression;
import main.ast.nodes.Node;
import main.visitor.IVisitor;

public class ForCondition extends Node {
    private Expression firstExpression;

    public void setThirdExpression(ForExpression thirdExpression) {
        this.thirdExpression = thirdExpression;
    }

    public Expression getFirstExpression() {
        return firstExpression;
    }

    public ForDeclaration getForDeclaration() {
        return ForDeclaration;
    }

    public ForExpression getSecExpression() {
        return secExpression;
    }

    public ForExpression getThirdExpression() {
        return thirdExpression;
    }

    public void setSecExpression(ForExpression secExpression) {
        this.secExpression = secExpression;
    }

    public void setForDeclaration(ForDeclaration forDeclaration) {
        ForDeclaration = forDeclaration;
    }

    public void setFirstExpression(Expression firstExpression) {
        this.firstExpression = firstExpression;
    }

    private ForExpression secExpression;
    private ForExpression thirdExpression;
    private ForDeclaration ForDeclaration;

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

}
