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
import main.symbolTable.exceptions.ItemAlreadyExistsException;
import main.symbolTable.exceptions.ItemNotFoundException;
import main.symbolTable.item.*;
import org.antlr.v4.runtime.misc.Pair;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


/*
*   Main Changes:
*       1.create a SymbolTable class to act as our symbol table
*       2.create some symbolTableItems as the different nodes which are going to be stored in the SymbolTable
*       3.create a new visitor as our NameAnalyzer
*       4.add a symbolTable field in program, main, and func_dec AST nodes to store the corresponding symbol table
* */


public class NameAnalyzer extends Visitor<Void>{
    private FunctionDefinition currentFunctionDefinition;
    private Declaration currentDeclaration;
    private ParameterDeclaration currentParamaterDeclation;

    public List<String> getMessages() {
        return messages;
    }

    public HashMap<FunctionDefinition, List<DependencyNode>> getFunctionDefinitionDependencyNodeHashMap() {
        return functionDefinitionDependencyNodeHashMap;
    }

    public void setFunctionDefinitionDependencyNodeHashMap(HashMap<FunctionDefinition, List<DependencyNode>> functionDefinitionDependencyNodeHashMap) {
        this.functionDefinitionDependencyNodeHashMap = functionDefinitionDependencyNodeHashMap;
    }

    private HashMap<FunctionDefinition,List<DependencyNode>> functionDefinitionDependencyNodeHashMap= new HashMap<>();

    public void setMessages(List<String> messages) {
        this.messages = messages;
    }

    private List<String> messages=new ArrayList<>();
    private DeclarationSpecifiers currentDeclarationSpecifier;
    @Override
    public Void visit(Program program) {
        SymbolTable.top = new SymbolTable();
        SymbolTable.root = SymbolTable.top;
        program.setSymbolTable(SymbolTable.top);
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
    public Void visit(IdentifierExpression node) {
      //  System.out.println("Line "+node.getLine()+": Expr "+ node.getIdentifierNode().getName());
        var identifier_node=node.getIdentifierNode();
        try {
            SymbolTableItem symbolTableItem=SymbolTable.top.getItem(DeclarationSymbolTableItem.START_KEY+identifier_node.getName());
            symbolTableItem.setCount(symbolTableItem.getCount()+1);
        //    System.out.println();
        } catch (ItemNotFoundException e) {
           // System.out.println("Line: " + node.getLine()+"-> "+ identifier_node.getName() + " not declared");
            messages.add("Line:" + node.getLine()+"-> "+ identifier_node.getName() + " not declared");
           // System.out.println("Variable \"" + identifier_node.getName() + "\" not declared in line : " + node.getLine());
        } catch (BuiltInFunction e) {

        }
        if (node.getIdentifierNode() != null)
            node.getIdentifierNode().accept(this);
        return null;
    }

    @Override
    public Void visit(FunctionDefinition functionDefinition) {
        //  this.currentFunctionDefinition = functionDefinition;
        // System.out.println("Line "+"Stmt function "+ functionDefinition.getDeclarator_().getDirectDeclarator().getDirectDeclarator().getIdentifierNode().getName());
        FunctionDefinitionSymbolTableItem functionDefinitionSymbolTableItem = new FunctionDefinitionSymbolTableItem(functionDefinition);
        try {
            SymbolTable.top.put(functionDefinitionSymbolTableItem);
        } catch (ItemAlreadyExistsException e) {
            System.out.println("Redefinition of function \"" + functionDefinition.getFunctionName() +"\" in line " + functionDefinition.getDeclarationSpecifiers().getDeclarationSpecifier_().get(0).getLine());
        }
        currentFunctionDefinition=functionDefinition;
        functionDefinitionDependencyNodeHashMap.put(functionDefinition, new ArrayList<>());
        SymbolTable functionDefinitionSymbolTable=new SymbolTable(SymbolTable.root);
        functionDefinition.setSymbol_table(functionDefinitionSymbolTable);
        SymbolTable.push(functionDefinitionSymbolTable);
       // System.out.println("Line " + functionDefinition.getDeclarationSpecifiers().getDeclarationSpecifier_().get(0).getLine() + ": " + "Stmt function " + functionDefinition.getDeclarator_().getDirectDeclarator().getDirectDeclarator().getIdentifierNode().getName() + " = " + countRelevantBlockItems(functionDefinition.getBlockItemList()));





     if(functionDefinition.getDeclarator_().getDirectDeclarator()!=null){
         functionDefinition.getDeclarator_().getDirectDeclarator().accept(this);
     }
     if(functionDefinition.getFinalCompoundStatement2().getBlockItems()!=null){
         for (BlockItem blk : functionDefinition.getFinalCompoundStatement2().getBlockItems()) {
             blk.accept(this);
         }
     }

        SymbolTable.pop();

        return null;
    }
    @Override
    public Void visit(IdentifierType node) {


                DeclarationSymbolTableItem declarationSymbolTableItem=new DeclarationSymbolTableItem(node.getIdentifierNode(), this.currentDeclarationSpecifier);

                declarationSymbolTableItem.setParameterDeclarationList(currentParamaterDeclation);
                //declarationSymbolTableItem.setParameterDeclaration(true);
                declarationSymbolTableItem.setDeclaration(currentDeclaration);
               // System.out.println(node.getIdentifierNode().getName());

                try{
                    SymbolTable.top.put(declarationSymbolTableItem);
                    //   System.out.println();
                }
                catch (ItemAlreadyExistsException e) {
                    System.out.println("Redeclaration of variable \"" + node.getIdentifierNode().getName() +"\" in line " +node.getIdentifierNode().getLine());}


        return null;
    }

    public Void visit(DeclarationSpecifiers node) {
        this.currentDeclarationSpecifier=node;
        for (DeclarationSpecifier ds : node.getDeclarationSpecifier_()) {
//
            if (ds != null)
                ds.accept(this);
        }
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
    public Void visit(SelectionStatement selectionStatement) {
        SymbolTable selectionStatementSymbolTable=new SymbolTable(SymbolTable.top);
       selectionStatement.setSymbolTable(selectionStatementSymbolTable);
        SymbolTable.push(selectionStatementSymbolTable);

        if (selectionStatement.getIfExpression() != null)
            selectionStatement.getIfExpression().accept(this);

       // System.out.println("Line "+selectionStatement.getLine()+": Stmt selection = "+countRelevantBlockItems(selectionStatement.getBlockItemList()));
        for(BlockItem blk:selectionStatement.getFinalCompoundStatement2().getBlockItems()){
            blk.accept(this);
        }

        SymbolTable.pop();
        return null;
    }
    @Override
    public Void visit(ForStatement forStatement) {
        SymbolTable forStatementSymbolTable=new SymbolTable(SymbolTable.top);
        forStatement.setSymbolTable(forStatementSymbolTable);
        SymbolTable.push(forStatementSymbolTable);

        if (forStatement.getForCondition() != null)
            forStatement.getForCondition().accept(this);

     //   System.out.println("Line "+forStatement.getLine()+": Stmt for = "+countRelevantBlockItems(forStatement.getBlockItemList()));
        for(BlockItem blk :forStatement.getFinalCompoundStatement2().getBlockItems()){
            if(blk !=null){
                blk.accept(this);
            }
        }
        SymbolTable.pop();


        return null;
    }
    @Override
    public Void visit(Declaration declaration) {
        currentDeclarationSpecifier = declaration.getDeclarationSpecifiers_();
        currentDeclaration=declaration;

        if (declaration.getInitDeclaratorList() != null)
            declaration.getInitDeclaratorList().accept(this);

        if (declaration.getInitDeclaratorList() == null && declaration.getDeclarationSpecifiers_() != null)
            declaration.getDeclarationSpecifiers_().accept(this);
        currentDeclaration=null;

        return null;
    }
    @Override
    public Void visit(WhileStatement whileStatement) {
        SymbolTable whileStatementSymbolTable=new SymbolTable(SymbolTable.top);
        whileStatement.setSymbolTable(whileStatementSymbolTable);
        SymbolTable.push(whileStatementSymbolTable);
        if (whileStatement.getExpression() != null)
            whileStatement.getExpression().accept(this);
        if (whileStatement.getStatement() != null)
            whileStatement.getStatement().accept(this);
        for(BlockItem blk:whileStatement.getFinalCompoundStatement2().getBlockItems()){
            blk.accept(this);
        }
        SymbolTable.pop();
        return null;
    }
    @Override
    public Void visit(IdentifierDeclarator identifierDeclarator) {
        IdentifierNode identifierNode=identifierDeclarator.getIdentifierNode();
        DeclarationSymbolTableItem declarationSymbolTableItem=new DeclarationSymbolTableItem(currentDeclaration,identifierNode, this.currentDeclarationSpecifier);
        try{
            SymbolTable.top.put(declarationSymbolTableItem);
        }
        catch (ItemAlreadyExistsException e) {
            System.out.println("Redeclaration of variable \"" +identifierNode.getName() +"\" in line " + identifierDeclarator.getLine());}
        if (identifierDeclarator.getIdentifierNode() != null)
            identifierDeclarator.getIdentifierNode().accept(this);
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
    public Void visit(InitDeclarator initDeclarator) {

//        DirectDeclarator directDeclarator=initDeclarator.getDeclarator().getDirectDeclarator();
//        IdentifierNode identifierNode=directDeclarator.getIdentifierNode();
//        while(identifierNode==null){
//            directDeclarator=directDeclarator.getDirectDeclarator();
//            identifierNode=directDeclarator.getIdentifierNode();
//
//        }
//        DeclarationSymbolTableItem declarationSymbolTableItem=new DeclarationSymbolTableItem(identifierNode, this.currentDeclarationSpecifier);
//        try{
//            SymbolTable.top.put(declarationSymbolTableItem);
//        }
//        catch (ItemAlreadyExistsException e) {
//            System.out.println("Redeclaration of variable \"" + initDeclarator.getDeclarator().getDirectDeclarator().getIdentifierNode().getName() +"\" in line " + initDeclarator.getLine());}

        if (initDeclarator.getDeclarator() != null)
            initDeclarator.getDeclarator().accept(this);
        if (initDeclarator.getInitializer() != null)
            initDeclarator.getInitializer().accept(this);
        return null;
    }
    @Override
    public Void visit(ExpressionStatement expressionStatement) {
        if (expressionStatement.getExpression() != null)
            expressionStatement.getExpression().accept(this);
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
    public Void visit(CommaExpression node) {
      //  System.out.println("Line "+ node.getLine()+": Expr ,");
//        if (node.getFirstExpression() != null)
//            node.getFirstExpression().accept(this);
//        for (Expression expr : node.getExpressionList()) {
//            if (expr != null) expr.accept(this);
//        }
        return null;
    }
    @Override
    public Void visit(TypeInExpression node) {
        if (node.getInitializerList() != null)
            node.getInitializerList().accept(this);
        if (node.getTypeName() != null)
            node.getTypeName().accept(this);
        return null;
    }
    @Override
    public Void visit(UnaryExpression node) {
        if (node.getLeftOperand() != null)
            node.getLeftOperand().accept(this);
        return null;
    }

    @Override
    public Void visit(TypeCastingExpression node) {
        if (node.getTypeName() != null)
            node.getTypeName().accept(this);
        if (node.getCastExpression() != null)
            node.getCastExpression().accept(this);
        return null;
    }
    @Override
    public Void visit(StringExpression node) {
        return null; // Strings stored as list of string values
    }

    @Override
    public Void visit(SimpleExpression node) {
        if (node.getExpression() != null)
            node.getExpression().accept(this);
        return null;
    }

    @Override
    public Void visit(PostFixExpression node) {
       // System.out.println("Line "+node.getLine()+": Expr "+ node.getOperand() );

        if (node.getLeftOperand() != null)
            node.getLeftOperand().accept(this);
        return null;
    }

    @Override
    public Void visit(IfExpressionExpression node) {
        if (node.getCondition() != null)
            node.getCondition().accept(this);
        if (node.getYes() != null)
            node.getYes().accept(this);
        if (node.getNo() != null)
            node.getNo().accept(this);
        return null;
    }

    @Override
    public Void visit(ConstantExpression node) {
       // System.out.println("Line "+node.getLine()+": Expr "+ node.getIdentifierName() );
        // System.out.println();

        return null; // Leaf node
    }

    @Override
    public Void visit(CastExpressionDigit node) {
        // Leaf node (e.g., a literal), nothing to visit
        return null;
    }
    @Override
    public Void visit(CastExpressionTypeName node) {
        if (node.getTypeName() != null)
            node.getTypeName().accept(this);
        if (node.getCastExpression() != null)
            node.getCastExpression().accept(this);
        return null;
    }

    @Override
    public Void visit(ArrayIndexedExpression node) {
        if (node.getOutExpression() != null)
            node.getOutExpression().accept(this);
        if (node.getInExpression() != null)
            node.getInExpression().accept(this);
        return null;
    }
    @Override
    public Void visit(BinaryExpression node) {
        //System.out.println("Line "+node.getLine()+": Expr "+ node.getOperand().getSymbol() );
        if (node.getLeftOperand() != null)
            node.getLeftOperand().accept(this);
        if (node.getRightOperand() != null)
            node.getRightOperand().accept(this);
        return null;
    }
    @Override
    public Void visit(AssignmentExpression node) {
       // System.out.println("Line "+node.getOperand().getLine()+": Expr "+ node.getOperand().getSymbol() );
        if (node.getLeftOperand() != null)
            node.getLeftOperand().accept(this);
        if (node.getRightOperand() != null)
            node.getRightOperand().accept(this);
        return null;
    }
    @Override
    public Void visit(ArgumentExpression node) {

//        ArgumentExpressionTableItem argumentExpressionTableItem= new ArgumentExpressionTableItem(node);
//        try {
//            SymbolTable.top.put(argumentExpressionTableItem);
//        } catch (ItemAlreadyExistsException e) {
//           // System.out.println("Redefinition of function \"" + functionDefinition.getFunctionName() +"\" in line " + functionDefinition.getDeclarationSpecifiers().getDeclarationSpecifier_().get(0).getLine());
//        }
      //  if(node.getExpression())
        int num_of_arguements=node.getNumArguments();

        //System.out.println(num_of_arguements);
        try{
           // System.out.println(FunctionDefinitionSymbolTableItem.START_KEY+node.getName()+"_"+node.getNumArguments());
            SymbolTableItem symbolTableItem =SymbolTable.top.getItem(FunctionDefinitionSymbolTableItem.START_KEY+node.getName()+"_"+node.getNumArguments());
           List <DependencyNode> dependencyNodeList=functionDefinitionDependencyNodeHashMap.get(currentFunctionDefinition);
           dependencyNodeList.add(new DependencyNode(node,symbolTableItem.getFuncDec()));
           functionDefinitionDependencyNodeHashMap.put(currentFunctionDefinition,dependencyNodeList);
        }
      //  SymbolTable.top.getItem(DeclarationSymbolTableItem.START_KEY+node.getName()+"_"+node.getNumArguments());
      catch (ItemNotFoundException e) {
             // System.out.println("function \"" + node.getName() + "\" not declared in line : " + node.getLine());
          messages.add("Line:" + node.getLine()+"-> "+ node.getName() + " not declared");
          //System.out.println("Line: " + node.getLine()+"-> "+ node.getName() + " not declared");
           }
        catch (BuiltInFunction b){

        }

        if (node.getArgumentExpressionList() != null)
            node.getArgumentExpressionList().accept(this);
//        if (node.getExpression() != null)
//            node.getExpression().accept(this);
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
    public Void visit(InitDeclaratorList initDeclaratorList) {


        for (InitDeclarator id : initDeclaratorList.getInitDeclarators()) {
            if (id != null)
                id.accept(this);
        }
        initDeclaratorList.getInitDeclaratorSingle().accept(this);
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
    public Void visit(ParameterDeclaration parameterDeclaration) {
        currentParamaterDeclation=parameterDeclaration;
        if (parameterDeclaration.getDeclarationSpecifiers() != null)
            parameterDeclaration.getDeclarationSpecifiers().accept(this);
        if (parameterDeclaration.getDeclarator() != null)
            parameterDeclaration.getDeclarator().accept(this);
        if (parameterDeclaration.getAbstractDeclarator() != null)
            parameterDeclaration.getAbstractDeclarator().accept(this);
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
        for (BlockItem blockItem: compoundStatement.getBlockItems()) {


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






    @Override
    public Void visit(DoWhileStatement doWhileStatement) {
        if (doWhileStatement.getStatement() != null)
            doWhileStatement.getStatement().accept(this);
        if (doWhileStatement.getExpression() != null)
            doWhileStatement.getExpression().accept(this);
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
