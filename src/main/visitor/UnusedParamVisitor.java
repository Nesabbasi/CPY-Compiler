package main.visitor;

import main.ast.nodes.BlockItem;
import main.ast.nodes.Expressions.*;
import main.ast.nodes.ForThings.ForCondition;
import main.ast.nodes.ForThings.ForDeclaration;
import main.ast.nodes.ForThings.ForExpression;
import main.ast.nodes.IdentifierNode;
import main.ast.nodes.List.*;
import main.ast.nodes.Program;
import main.ast.nodes.Specifiers.*;
import main.ast.nodes.Statements.*;
import main.ast.nodes.TranslationUnit;
import main.ast.nodes.TypeSpecifiers.*;
import main.ast.nodes.declaration.*;
import main.symbolTable.SymbolTable;
import main.symbolTable.item.DeclarationSymbolTableItem;
import main.symbolTable.item.SymbolTableItem;
import org.antlr.v4.runtime.misc.Pair;

import java.util.*;

///////

public class UnusedParamVisitor extends Visitor<Void>{
    private FunctionDefinition currentFunctionDefinition;
    private Stack<Pair<BlockItem, Integer>> nodeStack = new Stack<>();
    private BlockItem currentBlockItem;
    private Declaration currentDeclaration;
    private ParameterList currentParameterList;
   private Program currentProgram;
    public HashMap<FunctionDefinition, List<DependencyNode>> getFunctionDefinitionListHashMap() {
        return functionDefinitionListHashMap;
    }

    public void setFunctionDefinitionListHashMap(HashMap<FunctionDefinition, List<DependencyNode>> functionDefinitionListHashMap) {
        this.functionDefinitionListHashMap = functionDefinitionListHashMap;
    }

    HashMap<FunctionDefinition, List<DependencyNode>> functionDefinitionListHashMap;
    @Override
    public Void visit(Program program) {
        currentProgram=program;
        if (program.getTranslationUnit() != null)
            program.getTranslationUnit().accept(this);
        return null;
    }

    @Override
    public Void visit(TranslationUnit translationUnit) {
        for (ExternalDeclaration exDec : translationUnit.getExternalDeclarations()) {
            if (exDec != null)
                exDec.accept(this);
        }
        return null;
    }

    @Override
    public Void visit(IdentifierNode identifierNode) {
        // Assume this means the variable is being *used*
        return null;
    }

    @Override
    public Void visit(BreakStatement breakStatement) {
        return null;
    }

    @Override
    public Void visit(ContinueStatement continueStatement) {
        return null;
    }

    @Override
    public Void visit(ReturnStatement returnStatement) {
        if (returnStatement.getExpression() != null)
            returnStatement.getExpression().accept(this);
        return null;
    }

    @Override
    public Void visit(CompoundStatement compoundStatement) {
        while (true) {
            List<BlockItem> toRemove = new ArrayList<>();
            for (BlockItem blockItem : compoundStatement.getBlockItems()) {
                if (blockItem instanceof Declaration || blockItem instanceof ExpressionStatement) {
                    SymbolTable symbolTable = currentFunctionDefinition.getSymbol_table();
                    for (Map.Entry<String, SymbolTableItem> entry : symbolTable.items.entrySet()) {
                        SymbolTableItem item = entry.getValue();
                        if (item instanceof DeclarationSymbolTableItem declarationSymbolTableItem) {
                            if (
                                    declarationSymbolTableItem.getCount() == 0 &&
                                            declarationSymbolTableItem.getDeclaration() == blockItem) {
                                toRemove.add(blockItem);
                                break;
                            }
                        }
                    }
                    if(currentBlockItem!=null){
                        symbolTable = currentBlockItem.getSymbolTable();
                        for (Map.Entry<String, SymbolTableItem> entry : symbolTable.items.entrySet()) {
                            SymbolTableItem item = entry.getValue();
                            if (item instanceof DeclarationSymbolTableItem declarationSymbolTableItem) {
                                if (
                                        declarationSymbolTableItem.getCount() == 0 &&
                                                declarationSymbolTableItem.getDeclaration() == blockItem) {
                                    toRemove.add(blockItem);
                                    break;
                                }
                            }
                        }
                    }
                }
                else{
                    currentBlockItem=blockItem;
                    blockItem.accept(this);
                }
            }

            if (!(toRemove.isEmpty())) {
                List <BlockItem> blockItemList= compoundStatement.getBlockItems();
                blockItemList.removeAll(toRemove);
                compoundStatement.setBlockItems(blockItemList);
                NameAnalyzer my_name_analyzer = new NameAnalyzer();
                my_name_analyzer.visit(currentProgram);
            }
            else {
                break;
            }
        }
        return null;
    }

    private void addToScope(BlockItem blockItem) {
        if(nodeStack.empty()){
            this.currentFunctionDefinition.AddBlockItem(blockItem);
        }
        else{
            int tabCount = blockItem.getTabCounter();
            BlockItem top=nodeStack.peek().a;
            while(!nodeStack.isEmpty() && nodeStack.peek().a.getTabCounter() >= tabCount)
            {
                nodeStack.pop();
            }
            if(nodeStack.empty()){
                this.currentFunctionDefinition.AddBlockItem(blockItem);
            }
            else{
                nodeStack.peek().a.AddBlockItem(blockItem);
            }
        }
    }

    @Override
    public Void visit(ExpressionStatement expressionStatement) {
        if (expressionStatement.getExpression() != null)
            expressionStatement.getExpression().accept(this);
        return null;
    }

    @Override
    public Void visit(SelectionStatement selectionStatement) {

        if (selectionStatement.getFinalCompoundStatement2()!= null)
      selectionStatement.getFinalCompoundStatement2().accept(this);
        return null;
    }

    @Override
    public Void visit(DoWhileStatement doWhileStatement) {
        if (doWhileStatement.getStatement() != null)
            doWhileStatement.getStatement().accept(this);
        if (doWhileStatement.getExpression() != null)
            doWhileStatement.getExpression().accept(this);

        return null;
    }

    @Override
    public Void visit(WhileStatement whileStatement) {
        if (whileStatement.getFinalCompoundStatement2()!= null)
            whileStatement.getFinalCompoundStatement2().accept(this);
        return null;

    }

    @Override
    public Void visit(ForStatement forStatement) {
        if (forStatement.getFinalCompoundStatement2()!= null)
            forStatement.getFinalCompoundStatement2().accept(this);

        return null;
    }

    @Override
    public Void visit(Declaration declaration) {
        currentDeclaration=declaration;
        if (declaration.getDeclarationSpecifiers_() != null)
            declaration.getDeclarationSpecifiers_().accept(this);
        if (declaration.getInitDeclaratorList() != null)
            declaration.getInitDeclaratorList().accept(this);

        return null;
    }

    @Override
    public Void visit(DeclarationList declarationList) {
        for (Declaration decl : declarationList.getDeclarations()) {
            if (decl != null)
                decl.accept(this);
        }
        return null;
    }

    @Override
    public Void visit(Declarator declarator) {
        if (declarator.getPointers() != null) {
            for (Pointer ptr : declarator.getPointers()) {
                if (ptr != null)
                    ptr.accept(this);
            }
        }
        if (declarator.getDirectDeclarator() != null)
            declarator.getDirectDeclarator().accept(this);
        return null;
    }

    @Override
    public Void visit(DeclaratorDeclarator declaratorDeclarator) {
        if (declaratorDeclarator.getDeclarator() != null)
            declaratorDeclarator.getDeclarator().accept(this);
        return null;
    }

    @Override
    public Void visit(ExpressionDeclarator expressionDeclarator) {
        if (expressionDeclarator.getDirectDeclarator() != null)
            expressionDeclarator.getDirectDeclarator().accept(this);
        if (expressionDeclarator.getExpression() != null)
            expressionDeclarator.getExpression().accept(this);
        return null;
    }

    @Override
    public Void visit(InitDeclarator initDeclarator) {
        if (initDeclarator.getDeclarator() != null)
            initDeclarator.getDeclarator().accept(this);
        if (initDeclarator.getInitializer() != null)
            initDeclarator.getInitializer().accept(this);
        return null;
    }

    @Override
    public Void visit(InitDeclaratorList initDeclaratorList) {
        for (InitDeclarator id : initDeclaratorList.getInitDeclarators()) {
            if (id != null)
                id.accept(this);
        }
        return null;
    }
    private int countRelevantBlockItems(List <BlockItem> blockItemList) {
        int count = 0;

        for (BlockItem blockItem : blockItemList) {
            if (blockItem instanceof SelectionStatement) {
                SelectionStatement sel = (SelectionStatement) blockItem;
                if (!sel.isElse() && "IF".equals(sel.getSelectionVariable().toString())) {
                    count++;
                }
            } else {
                count++;
            }
        }
        return count;
    }

    private void printBlockItemTree(BlockItem blockItem) {
        if (blockItem == null) return;
        if (blockItem instanceof ForStatement  ) {
            var blk = (ForStatement) blockItem;
            for (BlockItem child : blk.getBlockItemList()) {
                printBlockItemTree(child);
            }
        }
        else if (
                blockItem instanceof SelectionStatement ) {
            var blk = (SelectionStatement) blockItem;
            if(blk.getIfExpression() instanceof ConstantExpression){
            }
            for (BlockItem child : blk.getBlockItemList()) {
                printBlockItemTree(child);
            }
        }
        else if (blockItem instanceof WhileStatement
                 ) {
            var blk = (WhileStatement) blockItem;
            if(blk.getExpression() instanceof ConstantExpression){
            }


            for (BlockItem child : blk.getBlockItemList()) {
                printBlockItemTree(child);
                printBlockItemTree(child);
            }
        }
        else if(blockItem instanceof Declaration){
            var iniDecLi=((Declaration) blockItem).getInitDeclaratorList();
            if(iniDecLi !=null){
                var expr=iniDecLi.getInitDeclaratorSingle().getInitializer();
                if(expr instanceof InitializerExpression){
                    var expr2=((InitializerExpression) expr).getExpression();
                    expr2.accept(this);
                }
            }
        }
    }

    @Override
    public Void visit(FunctionDefinition functionDefinition) {
        this.currentFunctionDefinition = functionDefinition;
        if (functionDefinition.getDeclarationSpecifiers() != null) {
            functionDefinition.getDeclarationSpecifiers().accept(this);
        }
        if (functionDefinition.getDeclarator_() != null)
            functionDefinition.getDeclarator_().accept(this);
        if (functionDefinition.getDeclarationList() != null)
            functionDefinition.getDeclarationList().accept(this);
        if (functionDefinition.getFinalCompoundStatement2() != null)
            functionDefinition.getFinalCompoundStatement2().accept(this);
        SymbolTable symbolTable=functionDefinition.getSymbol_table();
        return null;
    }

    @Override
    public Void visit(InitializerExpression initializerExpression) {
        if (initializerExpression.getExpression() != null)
            initializerExpression.getExpression().accept(this);
        return null;
    }

    @Override
    public Void visit(InitializerInitializerList initializerInitializerList) {
        if (initializerInitializerList.getInitializerList() != null)
            initializerInitializerList.getInitializerList().accept(this);
        return null;
    }

    @Override
    public Void visit(IdentifierDeclarator identifierDeclarator) {
        if (identifierDeclarator.getIdentifierNode() != null)
            identifierDeclarator.getIdentifierNode().accept(this);
        return null;
    }

    @Override
    public Void visit(DirectAbstractArray directAbstractArray) {
        if (directAbstractArray.getSize() != null)
            directAbstractArray.getSize().accept(this);
        return null;
    }

    @Override
    public Void visit(DirectAbstractFunction directAbstractFunction) {
        if (directAbstractFunction.getAbstractDeclarator() != null)
            directAbstractFunction.getAbstractDeclarator().accept(this);
        if (directAbstractFunction.getParameterList() != null)
            directAbstractFunction.getParameterList().accept(this);
        return null;
    }

    @Override
    public Void visit(NestedDirectAbstractArray nestedDirectAbstractArray) {
        if (nestedDirectAbstractArray.getInner() != null)
            nestedDirectAbstractArray.getInner().accept(this);
        if (nestedDirectAbstractArray.getExpression() != null)
            nestedDirectAbstractArray.getExpression().accept(this);
        return null;
    }

    @Override
    public Void visit(NestedDirectAbstractFunction nestedDirectAbstractFunction) {
        if (nestedDirectAbstractFunction.getInner() != null)
            nestedDirectAbstractFunction.getInner().accept(this);
        if (nestedDirectAbstractFunction.getParameterList() != null)
            nestedDirectAbstractFunction.getParameterList().accept(this);
        return null;
    }

    @Override
    public Void visit(ParaIdDeclarator paraIdDeclarator) {
        if (paraIdDeclarator.getDirectDeclarator() != null)
            paraIdDeclarator.getDirectDeclarator().accept(this);
        if (paraIdDeclarator.getIdentifierList() != null)
            paraIdDeclarator.getIdentifierList().accept(this);
        if (paraIdDeclarator.getParameterList() != null)
            paraIdDeclarator.getParameterList().accept(this);
        return null;
    }

    @Override
    public Void visit(ParameterDeclaration parameterDeclaration) {



//
//        if (parameterDeclaration.getDeclarationSpecifiers() != null)
//            parameterDeclaration.getDeclarationSpecifiers().accept(this);
//        if (parameterDeclaration.getDeclarator() != null)
//            parameterDeclaration.getDeclarator().accept(this);
//        if (parameterDeclaration.getAbstractDeclarator() != null)
//            parameterDeclaration.getAbstractDeclarator().accept(this);
        return null;
    }

    @Override
    public Void visit(Pointer pointer) {
        return null; // No nested nodes inside pointer
    }

    @Override
    public Void visit(TypeName typeName) {
        if (typeName.getSpecifierQualifierList() != null)
            typeName.getSpecifierQualifierList().accept(this);
        if (typeName.getAbstractDeclarator() != null)
            typeName.getAbstractDeclarator().accept(this);
        return null;
    }

    @Override
    public Void visit(DummyExternalDeclarationList dummyExternalDeclarationList) {
        return null; // No internal data
    }

    @Override
    public Void visit(ArgumentExpression node) {
//        if (node.getArgumentExpressionList() != null)
//            node.getArgumentExpressionList().accept(this);
//        if (node.getExpression() != null)
//            node.getExpression().accept(this);

        return null;
    }

    @Override
    public Void visit(ArrayIndexedExpression node) {
//        if (node.getOutExpression() != null)
//            node.getOutExpression().accept(this);
//        if (node.getInExpression() != null)
//            node.getInExpression().accept(this);
        return null;
    }

    @Override
    public Void visit(AssignmentExpression node) {
//        if (node.getLeftOperand() != null)
//            node.getLeftOperand().accept(this);
//        if (node.getRightOperand() != null)
//            node.getRightOperand().accept(this);
        return null;
    }

    @Override
    public Void visit(BinaryExpression node) {
        if (node.getLeftOperand() != null)
            node.getLeftOperand().accept(this);
        if (node.getRightOperand() != null)
            node.getRightOperand().accept(this);
        return null;
    }

    @Override
    public Void visit(CastExpressionDigit node) {
        // Leaf node (e.g., a literal), nothing to visit
        return null;
    }

    @Override
    public Void visit(CastExpressionTypeName node) {
//        if (node.getTypeName() != null)
//            node.getTypeName().accept(this);
//        if (node.getCastExpression() != null)
//            node.getCastExpression().accept(this);
        return null;
    }

    @Override
    public Void visit(CommaExpression node) {
//        if (node.getFirstExpression() != null)
//            node.getFirstExpression().accept(this);
//        for (Expression expr : node.getExpressionList()) {
//            if (expr != null) expr.accept(this);
//        }
        return null;
    }

    @Override
    public Void visit(ConstantExpression node) {

        return null; // Leaf node
    }

    @Override
    public Void visit(IdentifierExpression node) {
//        if (node.getIdentifierNode() != null)
//            node.getIdentifierNode().accept(this);
        return null;
    }

    @Override
    public Void visit(IfExpressionExpression node) {
//        if (node.getCondition() != null)
//            node.getCondition().accept(this);
//        if (node.getYes() != null)
//            node.getYes().accept(this);
//        if (node.getNo() != null)
//            node.getNo().accept(this);
        return null;
    }

    @Override
    public Void visit(PostFixExpression node) {

//        if (node.getLeftOperand() != null)
//            node.getLeftOperand().accept(this);
        return null;
    }

    @Override
    public Void visit(SimpleExpression node) {
//        if (node.getExpression() != null)
//            node.getExpression().accept(this);
        return null;
    }

    @Override
    public Void visit(StringExpression node) {
        return null; // Strings stored as list of string values
    }

    @Override
    public Void visit(TypeCastingExpression node) {
//        if (node.getTypeName() != null)
//            node.getTypeName().accept(this);
//        if (node.getCastExpression() != null)
//            node.getCastExpression().accept(this);
        return null;
    }

    @Override
    public Void visit(TypeInExpression node) {
//        if (node.getInitializerList() != null)
//            node.getInitializerList().accept(this);
//        if (node.getTypeName() != null)
//            node.getTypeName().accept(this);
        return null;
    }

    @Override
    public Void visit(UnaryExpression node) {
//        if (node.getLeftOperand() != null)
//            node.getLeftOperand().accept(this);
        return null;
    }

    @Override
    public Void visit(ForCondition node) {
        if (node.getFirstExpression() != null)
            node.getFirstExpression().accept(this);
        if (node.getForDeclaration() != null)
            node.getForDeclaration().accept(this);
        if (node.getSecExpression() != null)
            node.getSecExpression().accept(this);
        if (node.getThirdExpression() != null)
            node.getThirdExpression().accept(this);
        return null;
    }

    @Override
    public Void visit(ForDeclaration node) {
        if (node.getDeclarationSpecifier() != null)
            node.getDeclarationSpecifier().accept(this);
        if (node.getInitDeclaratorList() != null)
            node.getInitDeclaratorList().accept(this);
        return null;
    }

    @Override
    public Void visit(ForExpression node) {
        for (Expression expr : node.getExpressions()) {
            if (expr != null)
                expr.accept(this);
        }
        return null;
    }

    @Override
    public Void visit(ArgumentExpressionList node) {

        for (Expression expr : node.getExpressionList()) {
            if (expr != null)
                expr.accept(this);
        }
        return null;
    }

    @Override
    public Void visit(Designation node) {
        for (Designator designator : node.getDesignators()) {
            if (designator != null)
                designator.accept(this);
        }
        return null;
    }

    @Override
    public Void visit(DesignatorExpression node) {
//        if (node.getExpression() != null)
//            node.getExpression().accept(this);
        return null;
    }

    @Override
    public Void visit(DesignatorIdentifier node) {
        if (node.getIdentifierNode() != null)
            node.getIdentifierNode().accept(this);
        return null;
    }

    @Override
    public Void visit(IdentifierList node) {
        for (IdentifierNode identifierNode : node.getIdentifierNodes()) {
            if (identifierNode != null)
                identifierNode.accept(this);
        }
        return null;
    }

    @Override
    public Void visit(InitializerList node) {
        for (var pair : node.getPairs()) {
            if (pair.a != null)
                pair.a.accept(this);
            if (pair.b != null)
                pair.b.accept(this);
        }

        return null;
    }

    @Override
    public Void visit(ParameterList node) {
        currentParameterList=node;
        List<Pair<ParameterDeclaration,Integer>> toRemove = new ArrayList<>();
        Integer k=0;
        for (var param : node.getParameterDeclarations()) {
            SymbolTable symbolTable = currentFunctionDefinition.getSymbol_table();

            for (Map.Entry<String, SymbolTableItem> entry : symbolTable.items.entrySet()) {
                SymbolTableItem item = entry.getValue();

                if (item instanceof DeclarationSymbolTableItem declarationSymbolTableItem) {
                    if (
                            declarationSymbolTableItem.getCount()==0 &&
                            declarationSymbolTableItem.getParameterDeclarationList() == param) {

                        toRemove.add(new Pair<>(param,k)); // Mark for removal
                        break; // Optional: no need to check other items once matched
                    }
                }
            }
            k++;
        }

// Now remove the unused parameters

         List <ParameterDeclaration>toRemoveParameter=toRemove.stream()
                 .map(pair -> pair.a)
                 .toList();
        List<Integer> toRemoveIndices = toRemove.stream()
                .map(pair -> pair.b)
                .toList();


        List<ParameterDeclaration> parameterDeclarationList = currentParameterList.getParameterDeclarations();
        parameterDeclarationList.removeAll(toRemoveParameter);
        currentParameterList.setParameterDeclarations(parameterDeclarationList);


            for (Map.Entry<FunctionDefinition, List<DependencyNode>> entry : functionDefinitionListHashMap.entrySet())
            {
                List<DependencyNode> dependencyNodeList=entry.getValue();

                for (DependencyNode dependencyNode:dependencyNodeList){

                        List<Expression> expressionList=new ArrayList<>();
                        ArgumentExpression argumentExpression=dependencyNode.getArgumentExpression();
                        var a=argumentExpression.getName();
                        var b=currentFunctionDefinition.getFunctionName();
                        if(Objects.equals(argumentExpression.getName(), currentFunctionDefinition.getFunctionName())){
                            ArgumentExpressionList argumentExpressionList= argumentExpression.getArgumentExpressionList();

                            for (int toRemove_:toRemoveIndices){
                                expressionList.add(argumentExpressionList.getExpressionList().get(toRemove_));
                            }


                            if(!expressionList.isEmpty()){
                                List <Expression> optimizedExpressions=argumentExpressionList.getExpressionList();
                                optimizedExpressions.removeAll(expressionList);
                                argumentExpressionList.setExpressionList(optimizedExpressions);
                                NameAnalyzer my_name_analyzer = new NameAnalyzer();
                                my_name_analyzer.visit(currentProgram);

                            }




                    }





                }
            }




        return null;
    }

    @Override
    public Void visit(DeclarationSpecifiers node) {
        for (DeclarationSpecifier ds : node.getDeclarationSpecifier_()) {
            if (ds != null)
                ds.accept(this);
        }
        return null;
    }

    @Override
    public Void visit(DummyDeclarationSpecifier node) {
        return null; // No substructure to visit
    }

    @Override
    public Void visit(SpecifierQualifierList node) {
        if (node.getTypeSpecifier() != null)
            node.getTypeSpecifier().accept(this);
        if (node.getSpecifierQualifierList() != null)
            node.getSpecifierQualifierList().accept(this);
        return null;
    }

    @Override
    public Void visit(TypeSpecifier node) {
        return null; // Leaf node (like int, float, etc.)
    }

    @Override
    public Void visit(BoolType node) {
        return null;
    }

    @Override
    public Void visit(CharType node) {
        return null;
    }

    @Override
    public Void visit(DoubleType node) {
        return null;
    }

    @Override
    public Void visit(FloatType node) {
        return null;
    }

    @Override
    public Void visit(IdentifierType node) {
        return null;
    }

    @Override
    public Void visit(IntType node) {
        return null;
    }

    @Override
    public Void visit(LongType node) {
        return null;
    }

    @Override
    public Void visit(ShortType node) {
        return null;
    }

    @Override
    public Void visit(SignedType node) {
        return null;
    }

    @Override
    public Void visit(UnsignedType node) {
        return null;
    }

    @Override
    public Void visit(VoidType_ node) {
        return null;
    }


}
