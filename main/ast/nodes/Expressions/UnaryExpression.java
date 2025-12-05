package main.ast.nodes.Expressions;

import main.ast.nodes.Expressions.operators.UnaryOperator;
import main.ast.nodes.IdentifierNode;
import main.ast.nodes.List.InitializerList;
import main.ast.nodes.declaration.TypeName;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class UnaryExpression extends Expression {

    private UnaryOperator operand;
    private CastExpression leftOperand;

    private String constant;
    private List<UnaryOperator> postfixOperators = new ArrayList<>();
    private List<String> stringLiterals = new ArrayList<>();

    public UnaryExpression() {}

    public UnaryExpression(CastExpression leftOperand, UnaryOperator operand) {
        this.leftOperand = leftOperand;
        this.operand = operand;
    }

    public UnaryExpression(TypeName typeName) {
        setTypeName(typeName);
    }

    public UnaryExpression(Expression expression) {
        setExpression(expression);
    }

    public UnaryExpression(TypeName typeName, InitializerList initializerList) {
        setTypeName(typeName);
        setInitializerList(initializerList);
    }

    @Override
    public void addPostfixOperator(UnaryOperator operator) {
        this.postfixOperators.add(operator);
    }

    @Override
    public void setPostfixOperators(List<UnaryOperator> postfixOperators) {
        this.postfixOperators = postfixOperators;
    }

    @Override
    public List<UnaryOperator> getPostfixOperators() {
        return this.postfixOperators;
    }

    @Override
    public void addStringLiteral(String s) {
        this.stringLiterals.add(s);
    }

    @Override
    public void setStringLiterals(List<String> stringLiterals) {
        this.stringLiterals = stringLiterals;
    }

    @Override
    public List<String> getStringLiterals() {
        return this.stringLiterals;
    }

    @Override
    public void setConstant(String constant) {
        this.constant = constant;
    }

    @Override
    public String getConstant() {
        return this.constant;
    }

    @Override
    public void setIdentifierNode(IdentifierNode identifierNode) {
        super.setIdentifierNode(identifierNode);
    }

    @Override
    public IdentifierNode getIdentifierNode() {
        return super.getIdentifierNode();
    }

    @Override
    public void setTypeName(TypeName typeName) {
        super.setTypeName(typeName);
    }

    @Override
    public TypeName getTypeName() {
        return super.getTypeName();
    }

    @Override
    public void setInitializerList(InitializerList initializerList) {
        super.setInitializerList(initializerList);
    }

    @Override
    public InitializerList getInitializerList() {
        return super.getInitializerList();
    }

    @Override
    public void setExpression(Expression expression) {
        super.setExpression(expression);
    }

    @Override
    public Expression getExpression() {
        return super.getExpression();
    }

    public CastExpression getLeftOperand() {
        return leftOperand;
    }

    public void setLeftOperand(CastExpression leftOperand) {
        this.leftOperand = leftOperand;
    }

    public UnaryOperator getOperand() {
        return operand;
    }
    @Override
    public void setOperand(UnaryOperator operand) {
        this.operand = operand;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void addExpression(String s) {
        // Optional: Implement if needed
    }
}
