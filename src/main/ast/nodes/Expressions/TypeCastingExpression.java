package main.ast.nodes.Expressions;
import main.ast.nodes.declaration.TypeName;
import main.visitor.IVisitor;

public  class TypeCastingExpression extends Expression{
    public TypeCastingExpression() {

    }
    private TypeName typeName;
    private CastExpression castExpression;

    public CastExpression getCastExpression() {
        return castExpression;
    }

    public void setCastExpression(CastExpression castExpression) {
        this.castExpression = castExpression;
    }

    public TypeName getTypeName() {
        return typeName;
    }

    public void setTypeName(TypeName typeName) {
        this.typeName = typeName;
    }

    public TypeCastingExpression(CastExpression castExpression, TypeName typeName) {
        this.castExpression = castExpression;
        this.typeName = typeName;
    }


    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
