package main.symbolTable.item;

import main.ast.nodes.declaration.FunctionDefinition;

public abstract class SymbolTableItem {
    public abstract String getKey();

    public boolean isUsed() {
        return used;
    }

    public void setUsed(boolean used) {
        this.used = used;
    }

    public Integer getCount() {
        return 0;
    }

    public void setCount(Integer count) {
       // this.count = count;
    }


    private boolean used=false;

    public  FunctionDefinition getFuncDec(){return  new FunctionDefinition();}
}
