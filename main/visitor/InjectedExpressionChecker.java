package main.visitor;

import main.ast.nodes.Expressions.*;
import main.ast.nodes.IdentifierNode;
import main.symbolTable.SymbolTable;
import main.symbolTable.exceptions.ItemNotFoundException;
import main.symbolTable.item.BuiltInFunction;
import main.symbolTable.item.DeclarationSymbolTableItem;
import main.symbolTable.item.SymbolTableItem;

public class InjectedExpressionChecker extends Visitor<Boolean> {

    private SymbolTable symbolTable;

    public void setSymbolTable(SymbolTable symbolTable) {
        this.symbolTable = symbolTable;
    }

    public SymbolTable getSymbolTable() {
        return symbolTable;
    }

    @Override
    public Boolean visit(IdentifierExpression node) {
        IdentifierNode identifierNode = node.getIdentifierNode();
        String key = DeclarationSymbolTableItem.START_KEY + identifierNode.getName();

        try {
            SymbolTableItem item = symbolTable.getItem(key);
            return item.isInjected();
        } catch (ItemNotFoundException | BuiltInFunction e) {
            return false;
        }
    }
    @Override
    public Boolean visit(ArgumentExpression node) {
     return true;
    }
    @Override
    public Boolean visit(BinaryExpression node) {
        boolean left = node.getLeftOperand() != null && node.getLeftOperand().accept(this);
        boolean right = node.getRightOperand() != null && node.getRightOperand().accept(this);
        return left || right;
    }

    @Override
    public Boolean visit(UnaryExpression node) {
        return node.getLeftOperand() != null && node.getLeftOperand().accept(this);
    }

    @Override
    public Boolean visit(AssignmentExpression node) {
        boolean left = node.getLeftOperand() != null && node.getLeftOperand().accept(this);
        boolean right = node.getRightOperand() != null && node.getRightOperand().accept(this);
        return left || right;
    }

    @Override
    public Boolean visit(PostFixExpression node) {
        return node.getLeftOperand() != null && node.getLeftOperand().accept(this);
    }

    @Override
    public Boolean visit(ArrayIndexedExpression node) {
        boolean out = node.getOutExpression() != null && node.getOutExpression().accept(this);
        boolean in = node.getInExpression() != null && node.getInExpression().accept(this);
        return out || in;
    }

    @Override
    public Boolean visit(ConstantExpression node) {
        return false;
    }

    @Override
    public Boolean visit(TypeCastingExpression node) {
        boolean t = node.getTypeName() != null && node.getTypeName().accept(this);
        boolean c = node.getCastExpression() != null && node.getCastExpression().accept(this);
        return t || c;
    }

    @Override
    public Boolean visit(TypeInExpression node) {
        boolean i = node.getInitializerList() != null && node.getInitializerList().accept(this);
        boolean t = node.getTypeName() != null && node.getTypeName().accept(this);
        return i || t;
    }

    @Override
    public Boolean visit(SimpleExpression node) {
        return node.getExpression() != null && node.getExpression().accept(this);
    }

    @Override
    public Boolean visit(IfExpressionExpression node) {
        boolean cond = node.getCondition() != null && node.getCondition().accept(this);
        boolean yes = node.getYes() != null && node.getYes().accept(this);
        boolean no = node.getNo() != null && node.getNo().accept(this);
        return cond || yes || no;
    }


}
