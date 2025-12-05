package main.visitor;

import main.ast.nodes.Expressions.*;
import main.ast.nodes.ForThings.ForCondition;
import main.ast.nodes.ForThings.ForDeclaration;
import main.ast.nodes.ForThings.ForExpression;
import main.ast.nodes.IdentifierNode;
import main.ast.nodes.List.IdentifierList;
import main.ast.nodes.List.*;
import main.ast.nodes.Program;
import main.ast.nodes.TranslationUnit;
import main.ast.nodes.TypeSpecifiers.*;
import main.ast.nodes.declaration.*;
import main.ast.nodes.Specifiers.*;
import main.ast.nodes.Statements.*;

import java.util.List;

public interface IVisitor<T> {

    T visit(Program program);
    T visit(TranslationUnit translationUnit);
    T visit(ExternalDeclaration externalDeclaration);
    T visit(FunctionDefinition functionDefinition);
    T visit(DeclarationList declarationList);
     T visit(DummyExternalDeclarationList dummyExternalDeclarationList_);
     T visit(Declaration Declaration_);
    T visit(DeclarationSpecifiers  DeclarationSpecifiers_);
    T visit(Declarator      Declarator_);

    T visit(DummyDeclarationSpecifier   DummyDeclarationSpecifier_);

    T visit(InitDeclaratorList InitDeclaratorList_);

    T visit(InitDeclarator InitDeclarator_);
    T visit(Pointer  Pointer_);
   // T visit(DirectDeclarator DirectDeclarator_);
    T visit(InitializerExpression   initializerExpression);
    T visit(CompoundStatement       CompoundStatement_);
    T visit(ExpressionStatement expressionStatement);

    T visit(SelectionStatement selectionStatement);

  //  T visit(IterationStatement iterationStatement);


    T visit(ParameterList parameterList);
    T visit(ParameterDeclaration   parameterDeclaration);
    T visit(IdentifierList identifierList);
    T visit(InitializerList initializerList);
    T visit(Designation   designation);
    T visit(VoidType_ voidType);

    T visit(CharType charType);

    T visit(ShortType shortType);

    T visit(IntType intType);

    T visit(LongType longType);

    T visit(FloatType floatType);

    T visit(DoubleType doubleType);

    T visit(SignedType signedType);

    T visit(UnsignedType unsignedType);

    T visit(BoolType boolType);

    T visit(IdentifierType identifier);
    T visit(TypeSpecifier    typeSpecifier);
   // T visit(Expression expression);
    T visit(ContinueStatement continueStatement);
    T visit(ReturnStatement returnStatement);
    T visit(BreakStatement breakStatement);

    T visit(ForExpression forExpression);
   T visit(ForDeclaration forDeclaration);
 T visit(ForCondition forCondition);
    T visit(DoWhileStatement doWhileStatement);
    T visit(WhileStatement whileStatement);
    T visit(ForStatement forStatement);
    //  T visit(JumpStatement jumpStatement);
    T visit(BinaryExpression binaryExpression);
    T visit(PostFixExpression postFixExpression);
    T visit(IfExpressionExpression ifExpressionExpression);
    T visit(IdentifierExpression identifierExpression);
    T visit(IdentifierExpression identifierExpression, List<DeclarationSpecifier> list);
    T visit(ConstantExpression constantExpression);
    T visit(SpecifierQualifierList specifierQualifierList);
    T visit(TypeName typeName);
    //T visit(AbstractDeclarator abstractDeclarator);
    T visit(AssignmentExpression assignmentExpression);
    T visit(CastExpressionTypeName castExpressionTypeName);
    T visit(CastExpressionDigit castExpressionDigit);
    T visit(UnaryExpression unaryExpression);
    T visit(SimpleExpression simpleExpression);
    T visit(SimpleExpression simpleExpression, List<DeclarationSpecifier> list);
    T visit(ArrayIndexedExpression arrayIndexedExpression);
    T visit(StringExpression stringExpression);
    T visit(TypeInExpression typeInExpression);
    T visit(CommaExpression commaExpression);
    T visit(ArgumentExpressionList argumentExpressionList);
    T visit(TypeCastingExpression typeCastingExpression);
    T visit(ArgumentExpression argumentExpression);
    T visit(IdentifierNode identifierNode);
    T visit(DesignatorExpression designatorExpression);
    T visit(DesignatorIdentifier designatorIdentifier);
    T visit(InitializerInitializerList initializerInitializerList);
    T visit(IdentifierDeclarator identifierDeclarator);
    T visit(DeclaratorDeclarator declaratorDeclarator);
    T visit(ExpressionDeclarator expressionDeclarator);
    T visit(ParaIdDeclarator paraIdDeclarator);
    T visit(DirectAbstractArray directAbstractArray);
    T visit(DirectAbstractFunction directAbstractFunction);
    T visit(NestedDirectAbstractArray nestedDirectAbstractArray);
    T visit(NestedDirectAbstractFunction nestedDirectAbstractFunction);
    T visit(ProblemedType problemedType);
    T visit(StringType stringType);
    //public class ProblemedType

}
