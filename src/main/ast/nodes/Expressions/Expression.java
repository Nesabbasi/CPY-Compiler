package main.ast.nodes.Expressions;

import main.ast.nodes.Expressions.operators.UnaryOperator;
import main.ast.nodes.IdentifierNode;
import main.ast.nodes.List.ArgumentExpressionList;
import main.ast.nodes.List.InitializerList;
import main.ast.nodes.declaration.TypeName;

import java.util.ArrayList;
import java.util.List;

public abstract class Expression extends CastExpression {

    private List<UnaryOperator> postfixOperators = new ArrayList<>();
    private List<String> stringLiterals = new ArrayList<>();
    private String constant;
    private IdentifierNode identifierNode;
    private TypeName typeName;
    private InitializerList initializerList;
    private Expression expression;
    public void setArgumentExpressionList(ArgumentExpressionList argumentExpressionList){}
    public Expression() {}
    List <Expression> expressionList=new ArrayList<>();
    public List<Expression> getExpressionList() {
        return expressionList;
    }
    public void addExpression(String s) {}
    public void addExpression(Expression e) {}

    public void addPostfixOperator(UnaryOperator operator) {
        this.postfixOperators.add(operator);
    }

    public List<UnaryOperator> getPostfixOperators() {
        return postfixOperators;
    }

    public void setPostfixOperators(List<UnaryOperator> postfixOperators) {
        this.postfixOperators = postfixOperators;
    }

    public List<String> getStringLiterals() {
        return stringLiterals;
    }

    public void setStringLiterals(List<String> stringLiterals) {
        this.stringLiterals = stringLiterals;
    }

    public void addStringLiteral(String s) {
        this.stringLiterals.add(s);
    }
    public void setLeftOperand(CastExpression leftOperand) {

    }
    public String getConstant() {
        return constant;
    }

    public void setConstant(String constant) {
        this.constant = constant;
    }

    public IdentifierNode getIdentifierNode() {
        return identifierNode;
    }

    public void setIdentifierNode(IdentifierNode identifierNode) {
        this.identifierNode = identifierNode;
    }

    public TypeName getTypeName() {
        return typeName;
    }

    public void setTypeName(TypeName typeName) {
        this.typeName = typeName;
    }

    public InitializerList getInitializerList() {
        return initializerList;
    }
    public void setOperand(UnaryOperator operand){}
    public void setInitializerList(InitializerList initializerList) {
        this.initializerList = initializerList;
    }

    public Expression getExpression() {
        return expression;
    }

    public void setExpression(Expression expression) {
        this.expression = expression;
    }
}
