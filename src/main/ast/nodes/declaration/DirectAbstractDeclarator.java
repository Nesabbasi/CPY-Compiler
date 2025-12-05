package main.ast.nodes.declaration;

import main.ast.nodes.Expressions.Expression;
import main.ast.nodes.List.ParameterList;
import main.ast.nodes.Node;
import main.ast.nodes.Specifiers.DeclarationSpecifiers;
import main.visitor.IVisitor;

public abstract class DirectAbstractDeclarator extends Node {
    public void setParameterList(ParameterList p){}
    public void setExpression(Expression size){}

}


