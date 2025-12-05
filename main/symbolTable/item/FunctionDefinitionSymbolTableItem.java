package main.symbolTable.item;

import main.ast.nodes.Specifiers.DeclarationSpecifier;
import main.ast.nodes.declaration.FunctionDefinition;

import java.util.List;

public class FunctionDefinitionSymbolTableItem extends SymbolTableItem {
    public static final String START_KEY = "Function Definition_";
    @Override
    public FunctionDefinition getFuncDec() {
        return funcDec;
    }
    public DeclarationSpecifier getReturnType(){return funcDec.getReturnType();}
    public void setFuncDec(FunctionDefinition funcDec) {
        this.funcDec = funcDec;
    }
    public List <DeclarationSpecifier>getArgumentTypes(){return funcDec.getParameterDeclarationSpecifiers(); }
    private FunctionDefinition funcDec;

    public FunctionDefinitionSymbolTableItem(FunctionDefinition funcDec) {
        this.funcDec = funcDec;
    }
    @Override
    public String getKey() {
        return START_KEY + this.funcDec.getFunctionName()+"_"+(this.funcDec.getArgumentNum());
    }
}
