package main.visitor;

import main.ast.nodes.ForThings.*;
import main.ast.nodes.IdentifierNode;
import main.ast.nodes.List.*;
import main.ast.nodes.Program;
import main.ast.nodes.declaration.DeclarationList;
import main.ast.nodes.declaration.*;
import main.ast.nodes.TranslationUnit;
import main.ast.nodes.declaration.FunctionDefinition;
import main.ast.nodes.Specifiers.*;
import main.ast.nodes.Statements.*;
import main.ast.nodes.TypeSpecifiers.*;
import main.ast.nodes.Expressions.*;

import java.util.List;

public abstract class Visitor<T> implements IVisitor<T> {
    @Override
    public T visit(Program program) {
        return null;
    }
    @Override
    public T visit(TranslationUnit translationUnit) {
        return null;
    }
    @Override
    public T visit(ExternalDeclaration externalDeclaration) {
        return null;
    }

    @Override
    public T visit(FunctionDefinition functionDefinition) {
        return null;
    }

    @Override
    public T visit(DeclarationList declarationList) {
        return null;
    }

    @Override
    public T visit(DummyExternalDeclarationList dummyExternalDeclarationList_) {
        return null;
    }

    @Override
    public T visit(Declaration Declaration_) {
        return null;
    }

    @Override
    public T visit(DeclarationSpecifiers DeclarationSpecifiers_) {
        return null;
    }

    @Override
    public T visit(Declarator      Declarator_) {
        return null;
    };

    @Override
    public  T visit(InitDeclaratorList InitDeclaratorList_){return null;}

    @Override
    public  T visit(InitDeclarator InitDeclarator_){return null;}


    @Override
    public T visit(CompoundStatement  CompoundStatement_) {
        return null;
    };

    @Override
    public T visit(DummyDeclarationSpecifier   DummyDeclarationSpecifier_) {
        return null;
    };


    @Override
    public T visit(Pointer  Pointer_) {
        return null;
    }

//    @Override
//    public T visit(DirectDeclarator DirectDeclarator_) {
//        return null;
//    }

    @Override
    public T visit(InitializerExpression   initializerExpression){return null;}



    @Override
    public T visit(ExpressionStatement expressionStatement) {
        return null;
    }

    @Override
    public T visit(SelectionStatement selectionStatement) {
        return null;
    }

//    @Override
//    public T visit(IterationStatement iterationStatement) {
//        return null;
//    }

//    @Override
//    public T visit(JumpStatement jumpStatement) {
//        return null;
//    }
    @Override
    public T visit(ParameterList parameterList){
        return null;
    }
    @Override
    public T visit(ParameterDeclaration   parameterDeclaration){
        return null;
    }

    @Override
    public T visit(IdentifierList   identifierList){
        return null;
    }
    @Override
    public T visit(InitializerList   initializerList){
        return null;
    }

    @Override
    public T visit(Designation   designation){
        return null;
    }

    @Override
    public T visit(TypeSpecifier    typeSpecifier) {
        return null;
    }


    @Override
    public T visit(VoidType_ voidType) {
        return null;
    }

    @Override
    public T visit(CharType charType) {
        return null;
    }

    @Override
    public T visit(ShortType shortType) {
        return null;
    }

    @Override
    public T visit(IntType intType) {
        return null;
    }

    @Override
    public T visit(LongType longType) {
        return null;
    }

    @Override
    public T visit(FloatType floatType) {
        return null;
    }

    @Override
    public T visit(DoubleType doubleType) {
        return null;
    }

    @Override
    public T visit(SignedType signedType) {
        return null;
    }

    @Override
    public T visit(UnsignedType unsignedType) {
        return null;
    }

    @Override
    public T visit(BoolType boolType) {
        return null;
    }

    @Override
    public T visit(IdentifierType identifier) {
        return null;
    }
//    @Override
//    public T visit(Expression expression){
//        return null;
//    }
    @Override
    public T visit(ContinueStatement continueStatement){return null;}

    @Override
    public T visit(ReturnStatement returnStatement){return null;}
    @Override
    public T visit(BreakStatement breakStatement){return null;}
    @Override
    public T visit(ForExpression forExpression){return null;}
    @Override
    public T visit(ForDeclaration forDeclaration){return null;}
    @Override
    public T visit(ForCondition forCondition){return null;}
    @Override

    public T visit(DoWhileStatement doWhileStatement){return null;}
    @Override
    public T visit(WhileStatement whileStatement){return null;}
    @Override
    public T visit(ForStatement forStatement){return null;}

    public T visit(BinaryExpression binaryExpression){return null;}
    @Override
    public T visit(PostFixExpression postFixExpression){return null;}
    @Override
    public T visit(IfExpressionExpression ifExpressionExpression){return null;}
    @Override
    public T visit(IdentifierExpression identifierExpression){return null;}
    @Override
    public T visit(ConstantExpression constantExpression){return null;}
    @Override
    public T visit(SpecifierQualifierList specifierQualifierList){return null;}
    @Override
    public T visit(TypeName typeName){return null;}
//    @Override
//    public T visit(AbstractDeclarator abstractDeclarator){return null;}

    @Override
    public T visit(AssignmentExpression assignmentExpression){return null;}

    @Override
    public T visit(CastExpressionTypeName castExpressionTypeName){return null;}
    @Override
    public T visit(CastExpressionDigit castExpressionDigit){return null;}

    @Override
    public T visit(UnaryExpression unaryExpression){return null;}

    @Override
    public T visit(SimpleExpression simpleExpression){return null;}

    @Override
    public T visit(ArrayIndexedExpression arrayIndexedExpression){return null;}

    @Override
    public T visit(StringExpression stringExpression){return null;}

    @Override
    public T visit(TypeInExpression typeInExpression){return null;}

    @Override
    public T visit(CommaExpression commaExpression){return null;}

    @Override
    public T visit(ArgumentExpressionList argumentExpressionList){return null;}

    @Override
    public T visit(TypeCastingExpression typeCastingExpression){return null;}

    @Override
    public T visit(ArgumentExpression argumentExpression){return null;}

    @Override
    public T visit(IdentifierNode identifierNode){return null; }

    @Override
    public T visit(DesignatorExpression designatorExpression){return null;}

    @Override
    public T visit(DesignatorIdentifier designatorIdentifier){return null;}
    @Override
    public T visit(InitializerInitializerList initializerInitializerList){return null;}
    @Override
   public T visit(IdentifierExpression identifierExpression, List<DeclarationSpecifier> list){return null;}
    @Override
    public T visit(SimpleExpression simpleExpression, List<DeclarationSpecifier> list){return null;};
    @Override
    public T visit(IdentifierDeclarator identifierDeclarator){return null;}

    @Override
    public T visit(DeclaratorDeclarator declaratorDeclarator){return null;}

    @Override
    public T visit(ExpressionDeclarator expressionDeclarator){return null;}

    @Override
    public T visit(ParaIdDeclarator paraIdDeclarator){return null;}

    @Override
    public T visit(DirectAbstractArray directAbstractArray){return null;}

    @Override
    public T visit(DirectAbstractFunction directAbstractFunction){return null;}

    @Override
    public T visit(NestedDirectAbstractArray nestedDirectAbstractArray){return null;}

    @Override
    public T visit(NestedDirectAbstractFunction nestedDirectAbstractFunction){return null;}
    @Override
    public T visit(ProblemedType problemedType){return null;};

    @Override
    public T visit(StringType stringType){return null;};



}