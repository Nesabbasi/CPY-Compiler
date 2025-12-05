package main.ast.nodes.declaration;

import main.ast.nodes.Expressions.Expression;
import main.ast.nodes.List.IdentifierList;
import main.ast.nodes.List.ParameterList;
import main.ast.nodes.Node;

public abstract class PointerAbstractDeclarator extends AbstractDeclarator{
    public  void setExpression(Expression expression){}
    public void setParameterList(ParameterList parameterList) {}
    public void setIdentifierList(IdentifierList identifierList) {}

}
