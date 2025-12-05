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
import org.antlr.v4.runtime.misc.Pair;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class PrintVisitor extends Visitor<Void>{
    private FunctionDefinition currentFunctionDefinition;
    private Stack<Pair<BlockItem, Integer>> nodeStack = new Stack<>();

    public List<String> getMessages() {
        return messages;
    }

    public void setMessages(List<String> messages) {
        this.messages = messages;
    }

    List <String> messages=new ArrayList<>();
    private BlockItem currentBlockItem;
    @Override
    public Void visit(Program program) {
     //   System.out.println("Visiting Program");
        if (program.getTranslationUnit() != null)
            program.getTranslationUnit().accept(this);
        return null;
    }

    @Override
    public Void visit(TranslationUnit translationUnit) {
       // System.out.println("New Scope: TranslationUnit");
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
//        nodeStack.push(new Pair<>(this.currentFunctionDefinition, 0));
        for (BlockItem blockItem:compoundStatement.getBlockItems()) {


//            if(blockItem instanceof ForStatement ||blockItem instanceof WhileStatement||blockItem instanceof  SelectionStatement)
//            {
//                addToScope(blockItem);
//                nodeStack.push(new Pair<>(blockItem, blockItem.getTabCounter()));
//            }
//            else{
//                addToScope(blockItem);
//            }
            blockItem.accept(this);
            //if(currentNode instanceof  )

         //   nodeStack.peek().a.AddStatement();

            //blockItem.accept(this);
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
               // top=nodeStack.peek().a;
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

        if (selectionStatement.getIfExpression() != null)
            selectionStatement.getIfExpression().accept(this);
        messages.add("Line "+selectionStatement.getLine()+": Stmt selection = "+countRelevantBlockItems(selectionStatement.getFinalCompoundStatement2().getBlockItems()));
        //System.out.println("Line "+selectionStatement.getLine()+": Stmt selection = "+countRelevantBlockItems(selectionStatement.getFinalCompoundStatement2().getBlockItems()));
        selectionStatement.getFinalCompoundStatement2().accept(this);
//        for(BlockItem blk:selectionStatement.getBlockItemList()){
//            blk.accept(this);
//        }
//        if (selectionStatement.getIfStatement() != null)
//            selectionStatement.getIfStatement().accept(this);
//        if (selectionStatement.getElseStatement() != null)
//            selectionStatement.getElseStatement().accept(this);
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
        if (whileStatement.getExpression() != null)
            whileStatement.getExpression().accept(this);
//        if (whileStatement.getStatement() != null)
//            whileStatement.getStatement().accept(this);
        messages.add("Line "+whileStatement.getLine()+": Stmt while = "+countRelevantBlockItems(whileStatement.getFinalCompoundStatement2().getBlockItems()));
       // System.out.println("Line "+whileStatement.getLine()+": Stmt while = "+countRelevantBlockItems(whileStatement.getFinalCompoundStatement2().getBlockItems()));
        whileStatement.getFinalCompoundStatement2().accept(this);
        return null;
    }

    @Override
    public Void visit(ForStatement forStatement) {
        if (forStatement.getForCondition() != null)
            forStatement.getForCondition().accept(this);
//        if (forStatement.getStatement() != null)
//            forStatement.getStatement().accept(this);
        messages.add("Line "+forStatement.getLine()+": Stmt for = "+countRelevantBlockItems(forStatement.getFinalCompoundStatement2().getBlockItems()));
        //System.out.println("Line "+forStatement.getLine()+": Stmt for = "+countRelevantBlockItems(forStatement.getFinalCompoundStatement2().getBlockItems()));
        forStatement.getFinalCompoundStatement2().accept(this);
//        for(BlockItem blk :forStatement.getBlockItemList()){
//            if(blk !=null){
//                blk.accept(this);
//            }
//        }


       // System.out.println("for "+forStatement.getBlockItemList().size());
        return null;
    }

    @Override
    public Void visit(Declaration declaration) {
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
//        if(initDeclaratorList.isCommaAvailable()){
//            System.out.println("Line "+ initDeclaratorList.getLine()+": Expr ,");
//            return null;
//        }

        for (InitDeclarator id : initDeclaratorList.getInitDeclarators()) {
            if (id != null)
                id.accept(this);
        }
      //  initDeclaratorList.getInitDeclaratorSingle().accept(this);
        return null;
    }
    private int countRelevantBlockItems(java.util.List <BlockItem> blockItemList) {
        int count = 0;

        for (BlockItem blockItem : blockItemList) {

            if (blockItem instanceof SelectionStatement) {
                SelectionStatement sel = (SelectionStatement) blockItem;

                if (!sel.isElse() && "IF".equals(sel.getSelectionVariable().toString())) {
                    count++; // count only IFs
                }
            }
            else if(blockItem instanceof ExpressionStatement && ((ExpressionStatement) blockItem).getExpression()==null){
                continue;
            }
            else {
                count++; // count everything else
            }
        }

        return count;
    }


    @Override
    public Void visit(FunctionDefinition functionDefinition) {
        this.currentFunctionDefinition = functionDefinition;
       // System.out.println("Line "+"Stmt function "+ functionDefinition.getDeclarator_().getDirectDeclarator().getDirectDeclarator().getIdentifierNode().getName());
        if (functionDefinition.getDeclarationSpecifiers() != null) {

            functionDefinition.getDeclarationSpecifiers().accept(this);

        }
        if (functionDefinition.getDeclarator_() != null)
            functionDefinition.getDeclarator_().accept(this);
        if (functionDefinition.getDeclarationList() != null)
            functionDefinition.getDeclarationList().accept(this);
//        if (functionDefinition.getCompoundStatement_() != null)
//            functionDefinition.getCompoundStatement_().accept(this);
        messages.add("Line "+functionDefinition.getDeclarationSpecifiers().getDeclarationSpecifier_().get(0).getLine()+": "+ "Stmt function "+ functionDefinition.getDeclarator_().getDirectDeclarator().getDirectDeclarator().getIdentifierNode().getName()+" = "+countRelevantBlockItems(functionDefinition.getFinalCompoundStatement2().getBlockItems())+" "+functionDefinition.getArgumentNum());
        //System.out.println("Line "+functionDefinition.getDeclarationSpecifiers().getDeclarationSpecifier_().get(0).getLine()+": "+ "Stmt function "+ functionDefinition.getDeclarator_().getDirectDeclarator().getDirectDeclarator().getIdentifierNode().getName()+" = "+countRelevantBlockItems(functionDefinition.getFinalCompoundStatement2().getBlockItems()));
        functionDefinition.getFinalCompoundStatement2().accept(this);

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
        if (parameterDeclaration.getDeclarationSpecifiers() != null)
            parameterDeclaration.getDeclarationSpecifiers().accept(this);
        if (parameterDeclaration.getDeclarator() != null)
            parameterDeclaration.getDeclarator().accept(this);
        if (parameterDeclaration.getAbstractDeclarator() != null)
            parameterDeclaration.getAbstractDeclarator().accept(this);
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
        node.getExpression().accept(this);
//        if (node.getArgumentExpressionList() != null)
//            node.getArgumentExpressionList().accept(this);
//        if (node.getExpression() != null)
//            node.getExpression().accept(this);
        return null;
    }

    @Override
    public Void visit(ArrayIndexedExpression node) {
        if (node.getOutExpression() != null)
            node.getOutExpression().accept(this);
//        if (node.getInExpression() != null)
//            node.getInExpression().accept(this);
        return null;
    }

    @Override
    public Void visit(AssignmentExpression node) {
       // System.out.println("Line "+node.getOperand().getLine()+": Expr "+ node.getOperand().getSymbol() );
//        if (node.getLeftOperand() != null)
//            node.getLeftOperand().accept(this);
//        if (node.getRightOperand() != null)
//            node.getRightOperand().accept(this);
        return null;
    }


    

    @Override
    public Void visit(BinaryExpression node) {
      //  System.out.println("Line "+node.getLine()+": Expr "+ node.getOperand().getSymbol() );
//        if (node.getLeftOperand() != null)
//            node.getLeftOperand().accept(this);
//        if (node.getRightOperand() != null)
//            node.getRightOperand().accept(this);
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
       // System.out.println("Line "+ node.getLine()+": Expr ,");
//        if (node.getFirstExpression() != null)
//            node.getFirstExpression().accept(this);
//        for (Expression expr : node.getExpressionList()) {
//            if (expr != null) expr.accept(this);
//        }
        return null;
    }

    @Override
    public Void visit(ConstantExpression node) {
      //  System.out.println("Line "+node.getLine()+": Expr "+ node.getIdentifierName() );
       // System.out.println();

        return null; // Leaf node
    }

    @Override
    public Void visit(IdentifierExpression node) {
     //   System.out.println("Line "+node.getLine()+": Expr "+ node.getIdentifierNode().getName());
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
       // System.out.println("Line "+node.getLine()+": Expr "+ node.getOperand() );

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
        for (var param : node.getParameterDeclarations()) {
            if (param != null)
                param.accept(this);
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
