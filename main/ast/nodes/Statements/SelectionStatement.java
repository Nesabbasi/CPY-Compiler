package main.ast.nodes.Statements;

import main.ast.nodes.BlockItem;
import main.ast.nodes.Expressions.Expression;
import main.symbolTable.SymbolTable;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class SelectionStatement extends Statement {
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
    public enum SelectionVariable{
        IF,
        ELSE,
        ELSE_IF,
    }

    public List<BlockItem> getBlockItemList() {
        return blockItemList;
    }

    public void setBlockItemList(List<BlockItem> blockItemList) {
        this.blockItemList = blockItemList;
    }

    List<BlockItem> blockItemList=new ArrayList<>();
    public void AddBlockItem(BlockItem statement){blockItemList.add(statement);}
    public boolean isElse() {
        return isElse;
    }

    public Statement getElseStatement() {
        return elseStatement;
    }

    public Expression getIfExpression() {
        return ifExpression;
    }

    public Statement getIfStatement() {
        return ifStatement;
    }

    public SelectionVariable getSelectionVariable() {
        return selectionVariable;
    }

    public void setSelectionVariable(SelectionVariable selectionVariable) {
        this.selectionVariable = selectionVariable;
    }

    public void setElse(boolean anElse) {
        isElse = anElse;
    }

    private boolean isElse = false;

    public SelectionStatement() {}

    public SelectionStatement(Integer selectionVariable) {
        if (selectionVariable == 0) {
            this.selectionVariable = SelectionVariable.IF;
        }
        else if (selectionVariable == 1) {
            this.selectionVariable = SelectionVariable.ELSE;
        }
        else {
            this.selectionVariable = SelectionVariable.ELSE_IF;
        }
    }

    public void setIfExpression(Expression ifExpression) {
        this.ifExpression = ifExpression;
    }

    Expression ifExpression;

    public void setIfStatement(Statement ifStatement) {
        this.ifStatement = ifStatement;
    }

    Statement ifStatement;
    SelectionVariable selectionVariable;
    public void setElseStatement(Statement elseStatement) {
        this.elseStatement = elseStatement;
    }

    Statement elseStatement;
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

