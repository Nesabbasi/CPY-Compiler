package main.ast.nodes.Statements;

import main.ast.nodes.BlockItem;
import main.ast.nodes.Expressions.Expression;
import main.ast.nodes.ForThings.ForCondition;
import main.symbolTable.SymbolTable;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class WhileStatement extends  IterationStatement{
    private CompoundStatement finalCompoundStatement;

    public CompoundStatement getFinalCompoundStatement() {
        CompoundStatement compoundStatement = new CompoundStatement();
        compoundStatement.setBlockItems(blockItemList);
        finalCompoundStatement = compoundStatement;
        return finalCompoundStatement;
    }

    public CompoundStatement getFinalCompoundStatement2() {
        return finalCompoundStatement;
    }

    public void setFinalCompoundStatement(CompoundStatement finalCompoundStatement) {
        this.finalCompoundStatement = finalCompoundStatement;
    }
    @Override
    public SymbolTable getSymbolTable() {
        return symbolTable;
    }

    public void setSymbolTable(SymbolTable symbolTable) {
        this.symbolTable = symbolTable;
    }

    SymbolTable symbolTable;
    public List<BlockItem> getBlockItemList() {
        return blockItemList;
    }

    public void setBlockItemList(List<BlockItem> blockItemList) {
        this.blockItemList = blockItemList;
    }

    List<BlockItem> blockItemList=new ArrayList<>();
    public void AddBlockItem(BlockItem statement){blockItemList.add(statement);}
    @Override
    public void setExpression(Expression expression) {
        this.expression = expression;
    }

    @Override
    public void setForCondition(ForCondition forCondition) {
    }

    @Override
    public void setStatement(Statement statement) {
        this.statement = statement;
    }

    public Statement getStatement() {
        return statement;
    }

    public Expression getExpression() {
        return expression;
    }

    private Statement statement;

    private Expression expression;

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
