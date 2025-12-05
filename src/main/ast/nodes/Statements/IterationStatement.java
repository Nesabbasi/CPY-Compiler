package main.ast.nodes.Statements;

import main.ast.nodes.Expressions.Expression;
import main.ast.nodes.ForThings.ForCondition;
import main.visitor.IVisitor;

public abstract class IterationStatement extends Statement {
    public abstract void setExpression(Expression expression);
    public abstract void setForCondition(ForCondition forCondition);
    public abstract void setStatement(Statement statement);

//    private Statement statement;

//    private Expression expression;
}

