package main.ast.nodes.Expressions;

import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class CommaExpression extends Expression{


    //Expression expression;

    public void setFirstExpression(Expression firstExpression) {
        this.firstExpression = firstExpression;
    }
    List <Expression> expressionList;
  @Override
    public List<Expression> getExpressionList() {
        return expressionList;
    }

    public void setExpressionList(List<Expression> expressionList) {
        this.expressionList = expressionList;
    }

    public Expression getFirstExpression() {
        return firstExpression;
    }

    //@Override
    //@Override
    public void addExpression(Expression e) {
        expressionList.add(e);
    }

    private Expression firstExpression;

    public CommaExpression(Expression expression) {
        expressionList=new ArrayList<>();
        this.firstExpression = expression;
    }

        @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
