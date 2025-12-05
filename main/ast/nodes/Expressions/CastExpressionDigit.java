package main.ast.nodes.Expressions;
import main.ast.nodes.declaration.TypeName;
import main.visitor.IVisitor;

public  class CastExpressionDigit extends CastExpression{
    public CastExpressionDigit() {

    }

    public String getNum() {
        return num;
    }

    public void setNum(String num) {
        this.num = num;
    }

    String num;

    public CastExpressionDigit(String num) {
        this.num = num;
    }


    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
