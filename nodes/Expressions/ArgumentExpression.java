package main.ast.nodes.Expressions;

import main.ast.nodes.Expressions.operators.AssignmentOperator;
import main.ast.nodes.List.ArgumentExpressionList;
import main.visitor.IVisitor;

public class ArgumentExpression extends Expression{
 private Expression expression;
 private ArgumentExpressionList argumentExpressionList;

    public ArgumentExpression(ArgumentExpressionList argumentExpressionList, Expression expression) {
        this.argumentExpressionList = argumentExpressionList;
        this.expression = expression;
    }
    public int getNumArguments(){if (argumentExpressionList == null) return 0;
    return argumentExpressionList.getNumArguments();}
    public ArgumentExpression(Expression expression) {
        this.expression = expression;
    }
    public String getName(){return expression.getIdentifierNode().getName();}
    public ArgumentExpressionList getArgumentExpressionList() {
        return argumentExpressionList;
    }
   @Override
    public void setArgumentExpressionList(ArgumentExpressionList argumentExpressionList) {
        this.argumentExpressionList = argumentExpressionList;
    }

    public Expression getExpression() {
        return expression;
    }

    public void setExpression(Expression expression) {
        this.expression = expression;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
