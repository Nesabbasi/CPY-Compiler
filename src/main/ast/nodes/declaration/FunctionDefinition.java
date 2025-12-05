package main.ast.nodes.declaration;

import main.ast.nodes.BlockItem;
import main.ast.nodes.Specifiers.DeclarationSpecifier;
import main.ast.nodes.Specifiers.DeclarationSpecifiers;
import main.ast.nodes.Statements.CompoundStatement;
import main.ast.nodes.Statements.Statement;
import main.symbolTable.SymbolTable;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class FunctionDefinition extends ExternalDeclaration {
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
    public DeclarationSpecifier getReturnType(){return declarationSpecifiers.getDeclarationSpecifier_().get(0);}
    public void setFinalCompoundStatement(CompoundStatement finalCompoundStatement) {
        this.finalCompoundStatement = finalCompoundStatement;
    }
    public List<DeclarationSpecifier> getParameterDeclarationSpecifiers() {
        List<DeclarationSpecifier> result = new ArrayList<>();

        if (declarator_ == null || declarator_.getDirectDeclarator() == null)
            return result;

        ParaIdDeclarator paraIdDeclarator = (ParaIdDeclarator) declarator_.getDirectDeclarator();
        if (paraIdDeclarator.getParameterList() == null)
            return result;

        for (ParameterDeclaration paramDecl : paraIdDeclarator.getParameterList().getParameterDeclarations()) {
            if (paramDecl.getDeclarationSpecifiers() != null) {
                result.add(paramDecl.getDeclarationSpecifiers().getDeclarationSpecifier_().get(0));
            }
        }
        return result;
    }

    public SymbolTable getSymbol_table() {
        return symbol_table;
    }

    public void setSymbol_table(SymbolTable symbol_table) {
        this.symbol_table = symbol_table;
    }
    public int getArgumentNum(){
       ParaIdDeclarator parameters= (ParaIdDeclarator)this.declarator_.getDirectDeclarator();
       if (parameters.getParameterList()==null){
           return 0;
       }
       return parameters.getParameterList().getParameterDeclarations().size();

    }
    private SymbolTable symbol_table;
    public void setBlockItemList(List<BlockItem> blockItemList) {
        this.blockItemList = blockItemList;
    }
    public String getFunctionName(){return this.getDeclarator_().getDirectDeclarator().getDirectDeclarator().getIdentifierNode().getName();}

    public List<BlockItem> getBlockItemList() {
        return blockItemList;
    }

    List<BlockItem> blockItemList=new ArrayList<>();

    public void AddBlockItem(BlockItem statement){blockItemList.add(statement);}

    public DeclarationSpecifiers getDeclarationSpecifiers() {
        return declarationSpecifiers;
    }

    public void setDeclarationSpecifiers(DeclarationSpecifiers declarationSpecifiers) {
        this.declarationSpecifiers = declarationSpecifiers;
    }

    private DeclarationSpecifiers declarationSpecifiers;

    public void setDeclarationList(DeclarationList declarationList) {
        this.declarationList = declarationList;
    }

    private DeclarationList declarationList;

    public void setDeclarator(Declarator declarator_) {
        this.declarator_ = declarator_;
    }

    public CompoundStatement getCompoundStatement_() {
        return compoundStatement_;
    }

    public void setCompoundStatement_(CompoundStatement compoundStatement_) {
        this.compoundStatement_ = compoundStatement_;
    }

    public DeclarationList getDeclarationList() {
        return declarationList;
    }

    public Declarator getDeclarator_() {
        return declarator_;
    }

    public void setDeclarator_(Declarator declarator_) {
        this.declarator_ = declarator_;
    }

    private Declarator declarator_;

    public void setCompoundStatement(CompoundStatement compoundStatement_) {
        this.compoundStatement_ = compoundStatement_;
    }

    private CompoundStatement compoundStatement_;
    public FunctionDefinition() {
        declarator_=new Declarator();
        compoundStatement_=new CompoundStatement();
    }
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
