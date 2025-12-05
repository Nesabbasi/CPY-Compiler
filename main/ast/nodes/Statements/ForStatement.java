package main.ast.nodes.Statements;

import main.ast.nodes.BlockItem;
import main.ast.nodes.Expressions.CommaExpression;
import main.ast.nodes.Expressions.Expression;
import main.ast.nodes.ForThings.ForCondition;
import main.symbolTable.SymbolTable;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class ForStatement extends  IterationStatement{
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
    @Override
    public void setExpression(Expression expression) {

    }

    public ForCondition getForCondition() {
        return forCondition;
    }

    public Statement getStatement() {
        return statement;
    }

    public List<BlockItem> getBlockItemList() {
        return blockItemList;
    }

    public void setBlockItemList(List<BlockItem> blockItemList) {
        this.blockItemList = blockItemList;
    }

    List<BlockItem> blockItemList=new ArrayList<>();
    public void AddBlockItem(BlockItem statement){blockItemList.add(statement);}
    @Override
    public void setForCondition(ForCondition forCondition) {
        this.forCondition = forCondition;
    }

    private ForCondition forCondition;

    @Override
    public void setStatement(Statement statement) {
        this.statement = statement;
    }

    private Statement statement;
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
