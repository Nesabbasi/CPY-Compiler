package main.ast.nodes.ForThings;

import main.ast.nodes.Expressions.Expression;
import main.ast.nodes.Node;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class ForExpression extends Node {
    List <Expression> expressions;

    public ForExpression() {
        this.expressions = new ArrayList<>();
    }
    public void addExpression(Expression e){expressions.add(e);}

    public List<Expression> getExpressions() {
        return expressions;
    }

    public void setExpressions(List<Expression> expressions) {
        this.expressions = expressions;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

}
