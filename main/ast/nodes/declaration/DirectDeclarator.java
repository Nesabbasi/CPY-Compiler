package main.ast.nodes.declaration;

import main.ast.nodes.Expressions.Expression;
import main.ast.nodes.IdentifierNode;
import main.ast.nodes.List.IdentifierList;
import main.ast.nodes.List.ParameterList;
import main.visitor.IVisitor;
import main.ast.nodes.Node;
public abstract class DirectDeclarator extends Node{
    public  void setExpression(Expression expression){}
    public void setParameterList(ParameterList parameterList) {}
    public void setIdentifierList(IdentifierList identifierList) {}
    public DirectDeclarator getDirectDeclarator(){ return new ParaIdDeclarator(); }
    public IdentifierNode getIdentifierNode() {
        return identifierNode;
    }
    IdentifierNode identifierNode;

}
