package main.symbolTable.item;

import main.ast.nodes.declaration.FunctionDefinition;

public class FunctionDefinitionSymbolTableItem extends SymbolTableItem {
    public static final String START_KEY = "Function Definition_";
    @Override
    public FunctionDefinition getFuncDec() {
        return funcDec;
    }

    public void setFuncDec(FunctionDefinition funcDec) {
        this.funcDec = funcDec;
    }

    private FunctionDefinition funcDec;

    public FunctionDefinitionSymbolTableItem(FunctionDefinition funcDec) {
        this.funcDec = funcDec;
    }
   // public getName(){return this.funcDec.}
    @Override
    public String getKey() {
        return START_KEY + this.funcDec.getFunctionName()+"_"+(this.funcDec.getArgumentNum());
    }
}
