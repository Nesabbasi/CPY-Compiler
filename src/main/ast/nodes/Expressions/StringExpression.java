package main.ast.nodes.Expressions;

import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class StringExpression extends Expression{


    public List<String> getExpressions() {
        return expressions;
    }

    public void setExpressions(List<String> expressions) {
        this.expressions = expressions;
    }

    List<String> expressions;

    public StringExpression() {
        expressions=new ArrayList<>();
    }
    @Override
   public void addExpression(String s){expressions.add(s);}
        @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
