package main.ast.nodes;

import main.ast.nodes.declaration.ExternalDeclaration;
import main.symbolTable.SymbolTable;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class Program extends Node{
    //private List<TranslationUnit> translationUnits;
    public Program() {

    }

    public SymbolTable getSymbolTable() {
        return symbolTable;
    }

    public void setSymbolTable(SymbolTable symbolTable) {
        this.symbolTable = symbolTable;
    }

    private SymbolTable symbolTable;
    //public void addTranslationUnit(TranslationUnit tu){translationUnits.add(tu);}

    public TranslationUnit getTranslationUnit() {
        return translationUnit;
    }

    public void setTranslationUnit(TranslationUnit translationUnit) {
        this.translationUnit = translationUnit;
    }

    private TranslationUnit translationUnit;

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

}
