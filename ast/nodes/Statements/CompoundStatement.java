package main.ast.nodes.Statements;

import main.ast.nodes.BlockItem;
import main.visitor.IVisitor;
import org.antlr.v4.runtime.misc.Pair;

import java.util.ArrayList;

import java.util.List;


public class CompoundStatement extends Statement {
    public boolean isHasReturn() {
        return hasReturn;
    }

    public void setHasReturn(boolean hasReturn) {
        this.hasReturn = hasReturn;
    }

    boolean hasReturn;
    public CompoundStatement() {
    }

    public CompoundStatement(List<BlockItem> optimizedReturn) {
        BlockItems = optimizedReturn;
    }

    public List<Pair<BlockItem, Integer>> getBlockItemsList() {
        return blockItemsList;
    }

    public void setBlockItemsList(List<Pair<BlockItem, Integer>> blockItemsList) {
        this.blockItemsList = blockItemsList;
    }

    public List<BlockItem> getBlockItems() {
        return BlockItems;
    }

    public void setBlockItems(List<BlockItem> blockItems) {
        BlockItems = blockItems;
    }

    private List<Pair<BlockItem, Integer>> blockItemsList = new ArrayList<>();
    public void addBlockItemWithLine(BlockItem blockItem, int indents) {
        blockItemsList.add(new Pair<BlockItem, Integer>(blockItem, indents));
    }
    private List<BlockItem> BlockItems = new ArrayList<>();
    public void AddBlockItem(BlockItem blockItem){BlockItems.add(blockItem);}
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    public String getTabHolder() {
        return TabHolder;
    }

    public void setTabHolder(String tabHolder) {
        TabHolder = tabHolder;
    }

    private String TabHolder;
}
