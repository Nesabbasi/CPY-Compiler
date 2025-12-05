package main.ast.nodes.List;
import main.ast.nodes.Expressions.CommaExpression;
import main.ast.nodes.Expressions.Expression;
import main.ast.nodes.Node;
import main.ast.nodes.declaration.Initializer;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class ArgumentExpressionList extends Node{
    public ArgumentExpressionList(Expression firstExpression) {
        this.expressionList = new ArrayList<>();
        expressionList.add(firstExpression);
    }
    public int getNumArguments(){return expressionList.size();}

    List <Expression> expressionList;


    public List<Expression> getExpressionList() {
        return expressionList;
    }

    public void setExpressionList(List<Expression> expressionList) {
        this.expressionList = expressionList;
    }


    //@Override
    //@Override
    public void addExpression(Expression e) {
        expressionList.add(e);
    }



    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
