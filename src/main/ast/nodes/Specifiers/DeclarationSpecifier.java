package main.ast.nodes.Specifiers;

import main.ast.nodes.IdentifierNode;
import main.ast.nodes.Node;
import main.ast.nodes.TypeSpecifiers.IdentifierType;

public abstract class DeclarationSpecifier extends Node {
    public IdentifierNode getIdentifierNode(){return new IdentifierNode("dummy");}

    //@Override
//    public int getLine() {
//        return 10;
//    }
    //public abstract void AddDeclarationSpecifier(DeclarationSpecifier ds);
}
