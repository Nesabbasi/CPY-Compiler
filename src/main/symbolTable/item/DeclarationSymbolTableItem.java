package main.symbolTable.item;

import main.ast.nodes.IdentifierNode;
import main.ast.nodes.Specifiers.DeclarationSpecifier;
import main.ast.nodes.Specifiers.DeclarationSpecifiers;
import main.ast.nodes.TypeSpecifiers.IdentifierType;
import main.ast.nodes.declaration.Declaration;
import main.ast.nodes.declaration.FunctionDefinition;
import main.ast.nodes.declaration.InitDeclarator;
import main.ast.nodes.declaration.ParameterDeclaration;

import java.util.ArrayList;
import java.util.List;

public class DeclarationSymbolTableItem extends SymbolTableItem {
    public static final String START_KEY = "Declaration_";
    private Declaration declaration;

    public DeclarationSymbolTableItem(ParameterDeclaration parameterDeclarationList, boolean parameterDeclaration, IdentifierNode identifierNode, DeclarationSpecifiers declarationSpecifiers) {
        this.parameterDeclarationList = parameterDeclarationList;
        this.parameterDeclaration = parameterDeclaration;
        this.identifierNode = identifierNode;
        this.declarationSpecifiers = declarationSpecifiers;
    }
    @Override
    public Integer getCount() {
        return count;
    }
    @Override
    public void setCount(Integer count) {
        this.count = count;
    }

    private Integer count=0;
    public DeclarationSymbolTableItem(Declaration declaration, IdentifierNode identifierNode, DeclarationSpecifiers declarationSpecifiers) {
        this.declaration = declaration;
        this.identifierNode = identifierNode;
        this.declarationSpecifiers = declarationSpecifiers;
    }

    public ParameterDeclaration getParameterDeclarationList() {
        return parameterDeclarationList;
    }

    public void setParameterDeclarationList(ParameterDeclaration parameterDeclarationList) {
        this.parameterDeclarationList = parameterDeclarationList;
    }

    public Declaration getDeclaration() {
        return declaration;
    }

    public void setDeclaration(Declaration declaration) {
        this.declaration = declaration;
    }

    private ParameterDeclaration parameterDeclarationList;
    public boolean isParameterDeclaration() {
        return parameterDeclaration;
    }

    public void setParameterDeclaration(boolean parameterDeclaration) {
        this.parameterDeclaration = parameterDeclaration;
    }

    private  boolean parameterDeclaration=false;
    public IdentifierNode getIdentifierNode() {
        return identifierNode;
    }

    public void setIdentifierNode(IdentifierNode identifierNode) {
        this.identifierNode = identifierNode;
    }

    private IdentifierNode identifierNode;

    public void setDeclarationSpecifiers(DeclarationSpecifiers declarationSpecifiers) {
        this.declarationSpecifiers = declarationSpecifiers;
    }


    public DeclarationSymbolTableItem(IdentifierNode identifierNode, DeclarationSpecifiers currentDeclarationSpecifier) {
        this.identifierNode = identifierNode;
        this.declarationSpecifiers=currentDeclarationSpecifier;
    }

    private DeclarationSpecifiers declarationSpecifiers;

//
//    public FunctionDefinition getFuncDec() {
//        return funcDec;
//    }
//
//    public void setFuncDec(FunctionDefinition funcDec) {
//        this.funcDec = funcDec;
//    }
//
//    private FunctionDefinition funcDec;
//
//    public DeclarationSymbolTableItem(FunctionDefinition funcDec) {
//        this.funcDec = funcDec;
//    }

    @Override
    public String getKey() {
//        var declarationSpecifiers=declaration.getDeclarationSpecifiers_();
//        var declarationSpecifierList=declarationSpecifiers.getDeclarationSpecifier_();
//        String variable_name="";
//        for(var declarationSpecifier :declarationSpecifierList){
//            if(declarationSpecifier instanceof  IdentifierType){
//                variable_name=((IdentifierType) declarationSpecifier).getIdentifierNode().getName();
//            }
//        }

            return START_KEY + identifierNode.getName();


    }
}
