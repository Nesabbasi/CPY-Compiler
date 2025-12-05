package main.symbolTable.item;

import main.ast.nodes.Expressions.ArgumentExpression;
import main.ast.nodes.IdentifierNode;
import main.ast.nodes.Specifiers.DeclarationSpecifiers;

public class ArgumentExpressionTableItem extends SymbolTableItem {
    public static final String START_KEY = "functionCall_";
    private ArgumentExpression argumentExpression;

    public ArgumentExpressionTableItem(ArgumentExpression argumentExpression) {
        this.argumentExpression = argumentExpression;
    }

    @Override
    public String getKey() {
        return START_KEY+argumentExpression.getName();
    }
}
