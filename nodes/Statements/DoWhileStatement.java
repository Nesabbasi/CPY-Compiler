package main.ast.nodes.Statements;

import main.ast.nodes.Expressions.Expression;
import main.ast.nodes.ForThings.ForCondition;
import main.visitor.IVisitor;

public class DoWhileStatement extends  IterationStatement{

    @Override
    public void setExpression(Expression expression) {
        this.expression = expression;
    }

    public Expression getExpression() {
        return expression;
    }

    public Statement getStatement() {
        return statement;
    }

    @Override
    public void setForCondition(ForCondition forCondition) {

    }

    @Override
    public void setStatement(Statement statement) {
        this.statement = statement;
    }

    private Statement statement;

    private Expression expression;
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
