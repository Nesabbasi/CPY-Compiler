package main.visitor;

import main.ast.nodes.Expressions.*;
import main.ast.nodes.IdentifierNode;
import main.ast.nodes.Statements.ReturnStatement;
import main.ast.nodes.TypeErrors.ArgumentTypeMismatch;
import main.ast.nodes.TypeErrors.ExpressionTypeMismatch;
import main.ast.nodes.TypeSpecifiers.*;
import main.ast.nodes.declaration.*;
import main.symbolTable.SymbolTable;
import main.symbolTable.exceptions.ItemNotFoundException;
import main.symbolTable.item.BuiltInFunction;
import main.symbolTable.item.DeclarationSymbolTableItem;
import main.symbolTable.item.FunctionDefinitionSymbolTableItem;
import main.symbolTable.item.SymbolTableItem;
import main.ast.nodes.Specifiers.DeclarationSpecifier;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class TypeEval extends Visitor<DeclarationSpecifier> {
    public DeclarationSpecifier getCurrentReturnType() {
        return currentReturnType;
    }

    public void setCurrentReturnType(DeclarationSpecifier currentReturnType) {
        this.currentReturnType = currentReturnType;
    }

    private DeclarationSpecifier currentReturnType;
    private static final Map<Class<? extends DeclarationSpecifier>, Integer> TYPE_RANKS = Map.of(
            CharType.class, 1,
            ShortType.class, 1,              // Same rank as CharType
            SignedType.class, 2,            // Signed int
            IntType.class, 2,
            UnsignedType.class, 3,          // Unsigned int
            LongType.class, 4,
            FloatType.class, 5,
            DoubleType.class, 6
    );
    private DeclarationSpecifier promote(DeclarationSpecifier left, DeclarationSpecifier right,int line) {
        Integer leftRank = TYPE_RANKS.get(left.getClass());
        Integer rightRank = TYPE_RANKS.get(right.getClass());

        if (leftRank == null || rightRank == null) {
            throw new ExpressionTypeMismatch("Line:"+line +" -> "+"type mismatch in expression");
        }

        Class<? extends DeclarationSpecifier> promotedClass = null;
        int maxRank = Math.max(leftRank, rightRank);

        for (Map.Entry<Class<? extends DeclarationSpecifier>, Integer> entry : TYPE_RANKS.entrySet()) {
            if (entry.getValue() == maxRank) {
                promotedClass = entry.getKey();
                break;
            }
        }

        try {
            return promotedClass.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Failed to instantiate promoted type", e);
        }
    }

    private SymbolTable symbolTable;

    public void setSymbolTable(SymbolTable symbolTable) {
        this.symbolTable = symbolTable;
    }

    public SymbolTable getSymbolTable() {
        return symbolTable;
    }

    @Override
    public DeclarationSpecifier visit(IdentifierExpression node) {
        IdentifierNode identifierNode = node.getIdentifierNode();
        String name = identifierNode.getName();

        if ("true".equals(name) || "false".equals(name)) {
            return new BoolType();
        }

        String key = DeclarationSymbolTableItem.START_KEY + name;

        try {
            SymbolTableItem item = symbolTable.getItem(key);
            if (item instanceof DeclarationSymbolTableItem) {
                return ((DeclarationSymbolTableItem) item).getType();
            }
        } catch (ItemNotFoundException | BuiltInFunction e) {
        }

        return new ProblemedType();
    }


    @Override
    public DeclarationSpecifier visit(BinaryExpression node) {
        DeclarationSpecifier left = node.getLeftOperand() != null ? node.getLeftOperand().accept(this) : new ProblemedType();
        DeclarationSpecifier right = node.getRightOperand() != null ? node.getRightOperand().accept(this) : new ProblemedType();

        if (left instanceof ProblemedType || right instanceof ProblemedType) {
            throw new ExpressionTypeMismatch("Line:"+node.getLine() +" -> "+"type mismatch in expression");
        }
        else{
            return promote(left, right,node.getLine());
        }
    }

    @Override
    public DeclarationSpecifier visit(UnaryExpression node) {
        DeclarationSpecifier declarationSpecifier=new ProblemedType();
        if(node.getExpression() != null){
             declarationSpecifier=node.getExpression().accept(this);
            if(! (declarationSpecifier instanceof IntType ||
                    declarationSpecifier instanceof ShortType
                    ||   declarationSpecifier instanceof UnsignedType
                    ||  declarationSpecifier instanceof SignedType
                    ||  declarationSpecifier instanceof LongType
                    ||   declarationSpecifier instanceof CharType )){
                throw new ExpressionTypeMismatch("Line:"+node.getLine()+" -> " +"type mismatch in expression");
            }
        }
     if(node.getIdentifierNode() != null){
         IdentifierNode identifierNode = node.getIdentifierNode();
         String key = DeclarationSymbolTableItem.START_KEY + identifierNode.getName();

         try {
             SymbolTableItem item = symbolTable.getItem(key);
             if (item instanceof DeclarationSymbolTableItem) {
                 declarationSpecifier= ((DeclarationSymbolTableItem) item).getType(); // Assuming getTypeSpecifier returns the type of the identifier
             }
         } catch (ItemNotFoundException | BuiltInFunction e) {
         }
         if(! (declarationSpecifier instanceof IntType ||
                 declarationSpecifier instanceof ShortType
                 ||   declarationSpecifier instanceof UnsignedType
                 ||  declarationSpecifier instanceof SignedType
                 ||  declarationSpecifier instanceof LongType
                 ||   declarationSpecifier instanceof CharType )){
             throw new ExpressionTypeMismatch("Line:"+node.getLine()+" -> " +"type mismatch in expression");
         }
     }
     if(node.getLeftOperand()!=null){
         declarationSpecifier=node.getLeftOperand().accept(this);
         if(! (declarationSpecifier instanceof IntType ||
                 declarationSpecifier instanceof ShortType
                 ||   declarationSpecifier instanceof UnsignedType
                 ||  declarationSpecifier instanceof SignedType
                 ||  declarationSpecifier instanceof LongType
                 ||   declarationSpecifier instanceof CharType )){
             throw new ExpressionTypeMismatch("Line:"+node.getLine()+" -> " +"type mismatch in expression");
         }
     }
        return declarationSpecifier;
    }
    private boolean isAssignable(DeclarationSpecifier actual, DeclarationSpecifier expected) {
        if (actual instanceof BoolType || expected instanceof BoolType) {
            return actual.getClass().equals(expected.getClass());
        }

        Integer actualRank = TYPE_RANKS.get(actual.getClass());
        Integer expectedRank = TYPE_RANKS.get(expected.getClass());

        if (actualRank == null || expectedRank == null) {
            return actual.equals(expected);
        }

        return actualRank <= expectedRank;
    }
    private boolean isAssignableInit(DeclarationSpecifier from, DeclarationSpecifier to) {
        // Special case: allow char to string
        if (to instanceof StringType && from instanceof CharType) {
            return true;
        }

        // Direct match
        if (from.getClass().equals(to.getClass())) {
            return true;
        }

        // Allow promotion if 'from' can be cast to 'to'
        Integer fromRank = TYPE_RANKS.get(from.getClass());
        Integer toRank = TYPE_RANKS.get(to.getClass());

        if (fromRank != null && toRank != null) {
            return fromRank <= toRank;
        }

        return false;
    }

    @Override
    public DeclarationSpecifier visit(ArgumentExpression node) {
        List<DeclarationSpecifier> argumentTypes = new ArrayList<>();

        // Collect actual argument types
        if (node.getArgumentExpressionList() != null) {
            List<Expression> arguments = node.getArgumentExpressionList().getExpressionList();
            for (Expression arg : arguments) {
                argumentTypes.add(arg.accept(this));
            }

        }

        // Build symbol table key for the function
        IdentifierNode identifierNode = node.getExpression().getIdentifierNode();
        String key = FunctionDefinitionSymbolTableItem.START_KEY + node.getName() + "_" + node.getNumArguments();

        try {
            SymbolTableItem item = symbolTable.getItem(key);
            if (item instanceof FunctionDefinitionSymbolTableItem) {
                FunctionDefinitionSymbolTableItem funcItem = (FunctionDefinitionSymbolTableItem) item;

                List<DeclarationSpecifier> expectedArgumentTypes = funcItem.getArgumentTypes();

                // Check if size and types match
                if (expectedArgumentTypes.size() != argumentTypes.size()) {
                    throw new ArgumentTypeMismatch("Argument count mismatch for function: " + identifierNode.getName());
                }

                for (int i = 0; i < expectedArgumentTypes.size(); i++) {
                    DeclarationSpecifier expected = expectedArgumentTypes.get(i);
                    DeclarationSpecifier actual = argumentTypes.get(i);

                    if (!isAssignable(actual, expected)) {
                        throw new ArgumentTypeMismatch("Line:" + node.getLine() + " -> argument type mismatch");
                    }
                }

                // If all types match, return the function's return type
                return funcItem.getReturnType();
            }

        } catch (ItemNotFoundException e) {

            throw new RuntimeException("Function not found: " + key, e);
        }
        catch ( BuiltInFunction e) {
        }
        return new ProblemedType(); // default fallback if something unexpected happens
    }

    @Override
    public DeclarationSpecifier visit(AssignmentExpression node) {
            DeclarationSpecifier left = node.getLeftOperand().accept(this);
            DeclarationSpecifier right = node.getRightOperand().accept(this);
        if (!isAssignable(right, left)) {
            throw new ArgumentTypeMismatch("Line:" + node.getLine() + " -> argument type mismatch");
        }
        return  new ProblemedType();
    }

    @Override
    public DeclarationSpecifier visit(PostFixExpression node) {

        DeclarationSpecifier declarationSpecifier=node.getLeftOperand().accept(this);;
        if(! (declarationSpecifier instanceof IntType ||
                declarationSpecifier instanceof ShortType
                ||   declarationSpecifier instanceof UnsignedType
                ||  declarationSpecifier instanceof SignedType
                ||  declarationSpecifier instanceof LongType
                ||   declarationSpecifier instanceof CharType )){
            throw new ExpressionTypeMismatch("Line:"+node.getLine()+" -> " +"type mismatch in expression");
        }
        return declarationSpecifier;// Evaluate the operand and return its type
    }

    @Override
    public DeclarationSpecifier visit(ArrayIndexedExpression node) {
        DeclarationSpecifier out = node.getOutExpression() != null ? node.getOutExpression().accept(this) : new ProblemedType();
        return out;
    }
    public DeclarationSpecifier visit(ConstantExpression node) {
        String value = node.getIdentifierName();

        if ("true".equals(value) || "false".equals(value)) {
            return new BoolType();
        } else if (value.matches("[-+]?[0-9]+")) {
            try {
                long numericValue = Long.parseLong(value);
                if (numericValue >= -32768 && numericValue <= 32767) {
                    return new ShortType();
                } else if (numericValue >= -2147483648L && numericValue <= 2147483647L) {
                    return new IntType();
                } else {
                    return new LongType();
                }
            } catch (NumberFormatException e) {
                return new ProblemedType(); // Too big even for long
            }
        } else if (value.matches("[-+]?[0-9]*\\.[0-9]+")) {
            return new FloatType();
        } else if (value.matches("^'[^']'$")) {
            return new CharType();
        } else if (value.matches("^\".*\"$")) {
            return new StringType();
        } else {
            return new ProblemedType(); // Unknown constant
        }
    }

    @Override
    public DeclarationSpecifier visit(TypeCastingExpression node) {
        DeclarationSpecifier type = node.getTypeName() != null ? node.getTypeName().accept(this) : new ProblemedType();
        DeclarationSpecifier castExpr = node.getCastExpression() != null ? node.getCastExpression().accept(this) : new ProblemedType();
        return type;
    }

    @Override
    public DeclarationSpecifier visit(InitializerExpression initializerExpression) {
           return initializerExpression.getExpression().accept(this);
    }

    @Override
    public DeclarationSpecifier visit(Declarator node) {
        if (node.getDirectDeclarator() != null) {
            return node.getDirectDeclarator().accept(this);
        }
        return new ProblemedType();
    }

    @Override
    public DeclarationSpecifier visit(DeclaratorDeclarator node) {
        if (node.getDeclarator() != null) {
            return node.getDeclarator().accept(this);
        }
        return new ProblemedType();
    }

    @Override
    public DeclarationSpecifier visit(ExpressionDeclarator node) {
        if (node.getDirectDeclarator() != null) {
            return node.getDirectDeclarator().accept(this);
        }
        return new ProblemedType();
    }

    @Override
    public DeclarationSpecifier visit(IdentifierDeclarator node) {
        IdentifierNode identifierNode = node.getIdentifierNode();
        String key = DeclarationSymbolTableItem.START_KEY + identifierNode.getName();

        try {
            SymbolTableItem item = symbolTable.getItem(key);
            if (item instanceof DeclarationSymbolTableItem) {
                return ((DeclarationSymbolTableItem) item).getType();
            }
        } catch (ItemNotFoundException | BuiltInFunction e) {
            // Handle missing symbol gracefully
        }

        return new ProblemedType();
    }

    @Override
    public DeclarationSpecifier visit(ParaIdDeclarator node) {
        if (node.getDirectDeclarator() != null) {
            return node.getDirectDeclarator().accept(this);
        }
        return new ProblemedType(); // Optionally handle other branches
    }

    @Override
    public DeclarationSpecifier visit(TypeInExpression node) {
        DeclarationSpecifier initializer = node.getInitializerList() != null ? node.getInitializerList().accept(this) : new ProblemedType();
        DeclarationSpecifier typeName = node.getTypeName() != null ? node.getTypeName().accept(this) : new ProblemedType();

        return typeName;
    }

    @Override
    public DeclarationSpecifier visit(SimpleExpression node) {
        return node.getExpression().accept(this); // Recursively visit the inner expression
    }
    @Override
    public DeclarationSpecifier visit(StringExpression node) {
        return new StringType(); // Recursively visit the inner expression
    }

    @Override
    public DeclarationSpecifier visit(IfExpressionExpression node) {

        DeclarationSpecifier condType = node.getCondition().accept(this);
        DeclarationSpecifier yesType = node.getYes().accept(this);
        DeclarationSpecifier noType = node.getNo().accept(this);

        // 1. Condition must be bool
        if (!(condType instanceof BoolType)) {
            throw new ExpressionTypeMismatch("Line " + node.getLine() + " -> type mismatch in expression");
        }

        // 2. Check if yesType can be promoted to noType or vice versa
        if (isAssignable(yesType, noType)) {
            return noType;
        } else if (isAssignable(noType, yesType)) {
            return yesType;
        } else {
            throw new ExpressionTypeMismatch("Line:" + node.getLine() + " -> type mismatch in expression");
        }
    }
    @Override
    public DeclarationSpecifier visit(InitDeclarator initDeclarator) {
        DeclarationSpecifier decType=new ProblemedType();
        DeclarationSpecifier inType=new ProblemedType();
        if (initDeclarator.getDeclarator() != null){
            decType =  initDeclarator.getDeclarator().accept(this);
        }

        if (initDeclarator.getInitializer() != null) {
            if(initDeclarator.getInitializer() instanceof InitializerExpression initializerExpression){
                inType =  initializerExpression.accept(this);

        }
    }
        if (!isAssignable(inType, decType)) {
            throw new ExpressionTypeMismatch("Line:" + initDeclarator.getLine() + " -> type mismatch in expression");
        }

        return new ProblemedType();
}

    @Override
    public DeclarationSpecifier visit(ReturnStatement returnStatement) {
        DeclarationSpecifier returnType=new VoidType_();
        if (returnStatement.getExpression() != null)
           returnType=returnStatement.getExpression().accept(this);
        if(!isAssignable(returnType,currentReturnType)){
            throw new ExpressionTypeMismatch("Line:" + returnStatement.getLine() + " -> return type mismatch ");

        }
        else{
            return new ProblemedType();
        }
    }
}
