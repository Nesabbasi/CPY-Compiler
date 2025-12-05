package main.symbolTable.item;

import main.ast.nodes.declaration.FunctionDefinition;

public abstract class SymbolTableItem {
    public abstract String getKey();

    public boolean isInjected() {
        return injected;
    }

    public void setInjected(boolean injected) {
        this.injected = injected;
    }

    private boolean injected;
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

    public boolean isInitialized() {
        return initialized;
    }

    public void setInitialized(boolean initialized) {
        this.initialized = initialized;
    }

    private boolean initialized=false;
    private boolean used=false;

    public  FunctionDefinition getFuncDec(){return  new FunctionDefinition();}
}
