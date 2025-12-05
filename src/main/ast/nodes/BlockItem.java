package main.ast.nodes;

import main.ast.nodes.Statements.CompoundStatement;
import main.ast.nodes.Statements.Statement;
import main.ast.nodes.declaration.ExternalDeclaration;
import main.symbolTable.SymbolTable;
import main.symbolTable.item.SymbolTableItem;

import java.util.ArrayList;
import java.util.List;

public abstract class BlockItem extends Node {
//    public List<BlockItem> getBlockItemList() {
//        return finalCompoundStatement.getBlockItems();
//    }
    public SymbolTable getSymbolTable(){return new SymbolTable();}

    List<BlockItem> blockItemList=new ArrayList<>();
//    private CompoundStatement finalCompoundStatement=new CompoundStatement();
//    public void add_temp(BlockItem statement){finalCompoundStatement.AddBlockItem(statement);}
    public void AddBlockItem(BlockItem statement){blockItemList.add(statement);}
    public Integer getTabCounter() {
        return tabCounter;
    }

    public void setTabCounter(String string) {
        if (string == null) {
            this.tabCounter = 0;
            return;
        }
        this.tabCounter = string.length() / 4;
    }

    private Integer tabCounter;
}
