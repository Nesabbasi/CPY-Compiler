grammar SimpleLang;

@header{
    import main.ast.nodes.*;
    import main.ast.nodes.declaration.*;
    import main.ast.nodes.Specifiers.*;
    import main.ast.nodes.Statements.*;
    import main.ast.nodes.List.*;
    import main.ast.nodes.TypeSpecifiers.*;
    import main.ast.nodes.Expressions.*;
    import main.ast.nodes.Expressions.operators.AssignmentOperator;
    import main.ast.nodes.Expressions.operators.UnaryOperator;
    import main.ast.nodes.ForThings.*;


}

program returns [Program programRet]
    : { $programRet = new Program(); }
   ((Newline)*tu=translationUnit{$programRet.setTranslationUnit($tu.translationUnitRet);})? EOF ;

translationUnit returns [TranslationUnit translationUnitRet]
    :  { $translationUnitRet =new TranslationUnit() ; }
    (ed=externalDeclaration{ $translationUnitRet.AddExternalDeclaration($ed.externalDeclarationRet);})+ ;

externalDeclaration returns  [ExternalDeclaration externalDeclarationRet]
    :
     fd=functionDefinition{$externalDeclarationRet=$fd.functionDefinitionRet;}
      | d=declaration{$externalDeclarationRet=$d.declarationRet;}
      ;

functionDefinition returns [FunctionDefinition functionDefinitionRet]
     :  { $functionDefinitionRet =new FunctionDefinition() ; }
     (ds=declarationSpecifiers{$functionDefinitionRet.setDeclarationSpecifiers($ds.declarationSpecifiersRet);})?
      (d=declarator{$functionDefinitionRet.setDeclarator($d.declaratorRet);})
      (dl=declarationList{$functionDefinitionRet.setDeclarationList($dl.declarationListRet);})?
      (c=compoundStatement{$functionDefinitionRet.setCompoundStatement($c.compoundStatementRet);})
      End (Newline)*
      ;

declarationList returns [DeclarationList declarationListRet]

    :
     (d=declaration{$declarationListRet.AddDeclaration($d.declarationRet);})+ ;

expression returns [Expression  expressionRet]
  :
  id=Identifier { $expressionRet=new IdentifierExpression($id.text) ;
      $expressionRet.setLine($id.line);}
  | c=Constant
  { $expressionRet=new ConstantExpression ($c.text) ;$expressionRet.setLine($c.line);    }
  | (s=StringLiteral
  { $expressionRet=new StringExpression() ; $expressionRet.addExpression($s.text); $expressionRet.setLine($s.line);   })+
  | l=LeftParen (e=expression) RightParen
  { $expressionRet=new SimpleExpression($e.expressionRet) ;  $expressionRet.setLine($l.line); }
  | l=LeftParen tn=typeName RightParen
  LeftBrace il=initializerList Comma? RightBrace
  { $expressionRet=new TypeInExpression($il.initializerListRet,$tn.typeNameRet) ;
   $expressionRet.setLine($l.line);}
  | outE=expression l=LeftBracket inE=expression RightBracket
  { $expressionRet=new ArrayIndexedExpression($inE.expressionRet,$outE.expressionRet) ;
    $expressionRet.setLine($l.line);}
  | e=expression{$expressionRet=new ArgumentExpression($e.expressionRet) ;}
  l=LeftParen (ael=argumentExpressionList{$expressionRet.setArgumentExpressionList($ael.argumentExpressionListRet);})?
   RightParen
   {


     $expressionRet.setLine($l.line);}
  | leftOperand=expression (operator=(PlusPlus|MinusMinus))
   { $expressionRet=new PostFixExpression($leftOperand.expressionRet,$operator.text) ;
    $expressionRet.setLine($operator.line);
   }
  //| expression MinusMinus// { $expressionRet=new Expression() ; }
  |
  {$expressionRet=new UnaryExpression();}
   (uo1=(PlusPlus  | MinusMinus | Sizeof)
  {$expressionRet.addPostfixOperator(UnaryOperator.fromString($uo1.text));
    $expressionRet.setLine($uo1.line);}
  )*
    (
         id=Identifier
         {$expressionRet.setIdentifierNode(new IdentifierNode($id.text));
         $expressionRet.setLine($id.line);
         }
       | c=Constant
       {$expressionRet.setConstant($c.text);}
       | (sl=StringLiteral{$expressionRet.addStringLiteral($sl.text);
       $expressionRet.setLine($sl.line);})+
       | l=LeftParen e=expression RightParen
       {$expressionRet.setExpression($e.expressionRet);
         $expressionRet.setLine($l.line);}
         //{$expressionRet=new UnaryExpression($e.expressionRet);}
       | l=LeftParen t=typeName RightParen LeftBrace il=initializerList Comma? RightBrace
       {      ($expressionRet).setTypeName($t.typeNameRet);
                ($expressionRet).setInitializerList($il.initializerListRet);
                 $expressionRet.setLine($l.line);
                }
     //  {$expressionRet=new UnaryExpression($t.typeNameRet,$il.initializerListRet);}

       | (uo=unaryOperator)
        (ce=castExpression)
        {
              ($expressionRet).setOperand($uo.unaryOperatorRet);
                ($expressionRet).setLeftOperand($ce.castExpressionRet);
        }
        // { $expressionRet=new UnaryExpression($ce.castExpressionRet,$uo.unaryOperatorRet);}
       | s2=Sizeof LeftParen t=typeName RightParen
       {
       $expressionRet.setTypeName($t.typeNameRet);
       $expressionRet.setOperand(UnaryOperator.fromString($s2.text));
        $expressionRet.setLine($s2.line);
       }
       //{$expressionRet=new UnaryExpression($t.typeNameRet);}
    )


  | l=LeftParen tn=typeName RightParen ce=castExpression
   { $expressionRet=new CastExpressionTypeName($ce.castExpressionRet,$tn.typeNameRet);
     $expressionRet.setLine($l.line);}

  |
   leftOperand=expression
  (operator=(Star | Div | Mod|Plus | Minus| LeftShift | RightShift|Less |
   Greater | LessEqual | GreaterEqual|Equal | NotEqual|And|Xor|Or| AndAnd|OrOr))
  rightOperand=expression
  {$expressionRet=new BinaryExpression($leftOperand.expressionRet,$operator.text,$rightOperand.expressionRet);
  $expressionRet.setLine($operator.line);
   }
  | condition=expression q=Question yes=expression Colon no=expression
   { $expressionRet=new IfExpressionExpression($condition.expressionRet,$yes.expressionRet,$no.expressionRet) ;
   $expressionRet.setLine($q.line); }
  | leftOperand=expression
   ao=assignmentOperator
   rightOperand=expression
    { $expressionRet=new AssignmentExpression($leftOperand.expressionRet,$ao.assignmentOperatorRet,$rightOperand.expressionRet) ; }
//  | e1=expression{$expressionRet= new CommaExpression($e1.expressionRet);}
//   (c=Comma e2=expression{$expressionRet.addExpression($e2.expressionRet);
//   $expressionRet.setLine($c.line);})+ //{ $expressionRet=new Expression() ; }
   ;



argumentExpressionList returns [ArgumentExpressionList argumentExpressionListRet]
  : e1=expression{$argumentExpressionListRet= new ArgumentExpressionList($e1.expressionRet);
  } (Comma (e2=expression{$argumentExpressionListRet.addExpression($e2.expressionRet);}))* ;

unaryOperator returns [UnaryOperator unaryOperatorRet]
  : UO=(And | Star | Plus | Minus | Tilde | Not)
   {$unaryOperatorRet= UnaryOperator.fromString($UO.text);};

castExpression returns [CastExpression castExpressionRet]
  : LeftParen (tn=typeName)
   RightParen (ce=castExpression)
  {$castExpressionRet=new CastExpressionTypeName($ce.castExpressionRet,$tn.typeNameRet);}|
  (e=expression){$castExpressionRet=$e.expressionRet;}
   | d=DigitSequence{$castExpressionRet=new CastExpressionDigit($d.text);} ;

assignmentOperator returns [AssignmentOperator assignmentOperatorRet]
  : ao=(Assign | StarAssign | DivAssign | ModAssign | PlusAssign
   | MinusAssign | LeftShiftAssign | RightShiftAssign | AndAssign | XorAssign | OrAssign)
       {
           $assignmentOperatorRet = AssignmentOperator.fromString($ao.text);
           $assignmentOperatorRet.setLine($ao.line);
       };

declaration returns [Declaration declarationRet]
    : {$declarationRet = new Declaration();}
    (d=declarationSpecifiers{$declarationRet.setDeclarationSpecifiers($d.declarationSpecifiersRet);})
    (idl=initDeclaratorList{$declarationRet .setInitDeclaratorList($idl.initDeclaratorListRet);})?
    (s=Newline{$declarationRet.setLine($s.line);} Newline*) ;

declarationSpecifiers returns [DeclarationSpecifiers declarationSpecifiersRet]
    : {$declarationSpecifiersRet = new DeclarationSpecifiers();}
    (ds=declarationSpecifier{$declarationSpecifiersRet.AddDeclarationSpecifier($ds.declarationSpecifierRet);})+ ;

declarationSpecifier returns [DeclarationSpecifier  declarationSpecifierRet]
    : (t=Typedef{$declarationSpecifierRet=new DummyDeclarationSpecifier(true,false);$declarationSpecifierRet.setLine($t.line);} )
    | (ts=typeSpecifier{$declarationSpecifierRet=$ts.typeSpecifierRet;})
    | (c=Const{$declarationSpecifierRet=new DummyDeclarationSpecifier(false,true);$declarationSpecifierRet.setLine($c.line);}) ;

initDeclaratorList returns [InitDeclaratorList initDeclaratorListRet]
    : {$initDeclaratorListRet=new InitDeclaratorList(); }
    (id=initDeclarator{$initDeclaratorListRet.setInitDeclaratorSingle($id.initDeclaratorRet);})
    ((c=Comma{$initDeclaratorListRet.setLine($c.line);
    $initDeclaratorListRet.setCommaAvailable(true);})
    (id=initDeclarator{$initDeclaratorListRet.AddInitDeclarator($id.initDeclaratorRet);}))* ;

initDeclarator returns [InitDeclarator initDeclaratorRet]
    : {$initDeclaratorRet=new InitDeclarator();}
   (d=declarator{$initDeclaratorRet.setDeclarator($d.declaratorRet);})
   (a=Assign{$initDeclaratorRet.setAssignmentOperator(AssignmentOperator.fromString($a.text) );}
   (i=initializer{$initDeclaratorRet.setInitializer($i.initializerRet);
  }))? ;

typeSpecifier returns [TypeSpecifier typeSpecifierRet]
    : (v=Void {   $typeSpecifierRet = new VoidType_(); $typeSpecifierRet.setLine($v.line); })
    | (c=Char { $typeSpecifierRet = new CharType(); $typeSpecifierRet.setLine($c.line); })
    | (s=Short { $typeSpecifierRet = new ShortType(); $typeSpecifierRet.setLine($s.line); })
    | (i=Int {    $typeSpecifierRet = new IntType(); $typeSpecifierRet.setLine($i.line); })
    | (l=Long { $typeSpecifierRet = new LongType(); $typeSpecifierRet.setLine($l.line); })
    | (f=Float { $typeSpecifierRet = new FloatType(); $typeSpecifierRet.setLine($f.line); })
    | (d=Double { $typeSpecifierRet = new DoubleType(); $typeSpecifierRet.setLine($d.line); })
    | (si=Signed { $typeSpecifierRet = new SignedType(); $typeSpecifierRet.setLine($si.line); })
    | (u=Unsigned { $typeSpecifierRet = new UnsignedType(); $typeSpecifierRet.setLine($u.line); })
    | (b=Bool {  $typeSpecifierRet.setLine($b.line); })
    | (id=Identifier { $typeSpecifierRet = new IdentifierType($id.text); $typeSpecifierRet.setLine($id.line); });


specifierQualifierList returns [SpecifierQualifierList specifierQualifierListRet]

    : {$specifierQualifierListRet=new SpecifierQualifierList(); }
    (ts=typeSpecifier{$specifierQualifierListRet.setTypeSpecifier($ts.typeSpecifierRet);}
    | (c=Const{$specifierQualifierListRet.setLine($c.line);}))
    (sql=specifierQualifierList{$specifierQualifierListRet.setSpecifierQualifierList($sql.specifierQualifierListRet);})? ;

declarator returns [Declarator declaratorRet]
    : {$declaratorRet = new Declarator(); }
    (p=pointer{$declaratorRet.AddPointer($p.pointerRet);})?
    (dd=directDeclarator{$declaratorRet.setDirectDeclarator($dd.directDeclaratorRet);}) ;

directDeclarator returns [DirectDeclarator directDeclaratorRet]
    //:{$directDeclaratorRet=new DirectDeclarator();}
    :
     (id=Identifier{$directDeclaratorRet=new IdentifierDeclarator(new IdentifierNode($id.text),$id.line);
                    $directDeclaratorRet.setLine($id.line);  })
    | LeftParen (d=declarator{$directDeclaratorRet=new DeclaratorDeclarator($d.declaratorRet);}) RightParen
    | dd=directDeclarator{$directDeclaratorRet=new ExpressionDeclarator($dd.directDeclaratorRet);}
    LeftBracket (e=expression{$directDeclaratorRet.setExpression($e.expressionRet);})? RightBracket
    | dd=directDeclarator{$directDeclaratorRet=new ParaIdDeclarator($dd.directDeclaratorRet);} LeftParen
      (pl=parameterList{$directDeclaratorRet.setParameterList($pl.parameterListRet);}
      | (il=identifierList{$directDeclaratorRet.setIdentifierList($il.identifierListRet);})?) RightParen ;

pointer returns [Pointer pointerRet]
    : {$pointerRet= new Pointer();}
    ((Star{$pointerRet.setTempCount();}) ((Const{$pointerRet.addCount();})+)?)+ ;

parameterList returns [ParameterList parameterListRet]
    :{$parameterListRet=new ParameterList();}
    (pd=parameterDeclaration{$parameterListRet.addParameterDeclaration($pd.parameterDeclarationRet);} )
    (Comma (pd1=parameterDeclaration{$parameterListRet.addParameterDeclaration($pd1.parameterDeclarationRet);}))* ;

parameterDeclaration returns [ParameterDeclaration parameterDeclarationRet]
    : (ds=declarationSpecifiers{$parameterDeclarationRet= new ParameterDeclaration($ds.declarationSpecifiersRet);})
    ((d=declarator{$parameterDeclarationRet.setDeclarator($d.declaratorRet);})
    | (ad=abstractDeclarator{$parameterDeclarationRet.setAbstractDeclarator($ad.abstractDeclaratorRet);})?) ;

identifierList returns [IdentifierList identifierListRet]
    :{$identifierListRet=new IdentifierList();}
    (id=Identifier{$identifierListRet.AddIdentifierNode(new  IdentifierNode($id.text));})
     (Comma (id2=Identifier{$identifierListRet.AddIdentifierNode(new  IdentifierNode($id2.text));}))* ;

typeName returns [TypeName typeNameRet]
    :
     (sql=specifierQualifierList{$typeNameRet=new TypeName($sql.specifierQualifierListRet);}  )
      (ad=abstractDeclarator{$typeNameRet.setAbstractDeclarator($ad.abstractDeclaratorRet);})?
      ;

abstractDeclarator returns [AbstractDeclarator abstractDeclaratorRet]
    : (p=pointer{$abstractDeclaratorRet=$p.pointerRet;}) |
    pointer? directAbstractDeclarator ;

directAbstractDeclarator returns [DirectAbstractDeclarator directAbstractDeclaratorRet]
    : LeftBracket (e=expression{
                          $directAbstractDeclaratorRet=new DirectAbstractArray($e.expressionRet);

                      })? RightBracket
    |  LeftParen (
              a=abstractDeclarator{
                  $directAbstractDeclaratorRet=new DirectAbstractFunction($a.abstractDeclaratorRet);

              }
              | (p=parameterList)?{

                  $directAbstractDeclaratorRet.setParameterList($p.parameterListRet);
              }) RightParen
    | d=directAbstractDeclarator
    {  $directAbstractDeclaratorRet=new NestedDirectAbstractArray($d.directAbstractDeclaratorRet);}
     LeftBracket
     (e=expression{
             $directAbstractDeclaratorRet.setExpression($e.expressionRet);

         })? RightBracket

    |  d=directAbstractDeclarator
    { $directAbstractDeclaratorRet=new NestedDirectAbstractArray($d.directAbstractDeclaratorRet);}
     LeftParen (p=parameterList?{

          $directAbstractDeclaratorRet.setParameterList($p.parameterListRet);
          }) RightParen  ;

initializer returns [Initializer   initializerRet]
    :
    (e=expression{$initializerRet= new InitializerExpression($e.expressionRet);
    }) |
    LeftBrace (il=initializerList{$initializerRet= new InitializerInitializerList($il.initializerListRet);})
    Comma? RightBrace ;

initializerList returns [InitializerList initializerListRet]
    :{$initializerListRet=new InitializerList();}
     (d=designation{$initializerListRet.setDesignation($d.designationRet);})?
     (i=initializer{$initializerListRet.setInitializer($i.initializerRet);})
      (Comma (d2=designation{$initializerListRet.setTempDesignation($d2.designationRet);})?
      (i2=initializer{$initializerListRet.AddDesignationAndInitializer($i2.initializerRet);}))* ;

designation returns [Designation designationRet]
    :{$designationRet=new Designation();}
    (d=designator{$designationRet.AddDesignator($d.designatorRet);})+ Assign ;

designator returns [Designator designatorRet]
    : LeftBracket (e=expression{$designatorRet=new DesignatorExpression($e.expressionRet);}) RightBracket
     | Dot (id=Identifier{$designatorRet=new DesignatorIdentifier(new IdentifierNode($id.text));}) ;

statement returns [Statement statementRet]
    :
//    (cs=compoundStatement         { $statementRet = $cs.compoundStatementRet; })|
    (es=expressionStatement       { $statementRet = $es.expressionStatementRet; })
    | (ss=selectionStatement        { $statementRet = $ss.selectionStatementRet; })
    | (is=iterationStatement        { $statementRet = $is.iterationStatementRet; })
    | (js=jumpStatement             { $statementRet = $js.jumpStatementRet; }) ;

compoundStatement returns [CompoundStatement compoundStatementRet]
    : {$compoundStatementRet=new CompoundStatement();}
    (lb=Colon{$compoundStatementRet.setLine($lb.line);} (Newline)+)
     ((t = Tab{$compoundStatementRet.setTabHolder($t.text);}
     bi=blockItem{$bi.blockItemRet.setTabCounter($compoundStatementRet.getTabHolder());
     $compoundStatementRet.AddBlockItem($bi.blockItemRet);})+)? ;

blockItem returns [BlockItem blockItemRet]
    : (s=statement{$blockItemRet=$s.statementRet;})
    | (d=declaration{$blockItemRet=$d.declarationRet;}) ;


expressionStatement returns [ExpressionStatement expressionStatementRet]
    : {$expressionStatementRet= new ExpressionStatement();}
    (e=expression{$expressionStatementRet.setExpression($e.expressionRet);})?
     (s=Newline{$expressionStatementRet.setLine($s.line);}Newline*) ;

selectionStatement returns [SelectionStatement selectionStatementRet]
    : //{ }
    { $selectionStatementRet = new SelectionStatement(); }
 (Else { $selectionStatementRet.setElse(true); } )? (i=If
{
if($selectionStatementRet.isElse()) $selectionStatementRet = new SelectionStatement(2);
else $selectionStatementRet = new SelectionStatement(0);
$selectionStatementRet.setLine($i.line);
})
  LeftParen (e=expression{$selectionStatementRet.setIfExpression($e.expressionRet);})
 RightParen Colon Newline
 | { $selectionStatementRet = new SelectionStatement(1); }
    (i=Else{$selectionStatementRet.setLine($i.line);})
      Colon Newline
 ;


 // (s1=statement{$selectionStatementRet.setIfStatement($s1.statementRet);})
// (Else statement)?+
// ((e2=Else{$selectionStatementRet.setLine($e2.line);}) Colon/*(s2=statement{$selectionStatementRet.setElseStatement($s2.statementRet);})*/)? ;
//selectionStatement
//    : If LeftParen expression RightParen statement (Else statement)? ;
iterationStatement returns [IterationStatement iterationStatementRet]
   :
    w=While
     LeftParen (e1=expression{
    $iterationStatementRet=new WhileStatement();
    $iterationStatementRet.setExpression($e1.expressionRet);
    $iterationStatementRet.setLine($w.line);
    })
     RightParen Colon (Newline)+//(s1=statement{$iterationStatementRet.setStatement($s1.statementRet);})
    | d=Do (s=statement{
      $iterationStatementRet=new DoWhileStatement();
    $iterationStatementRet.setStatement($s.statementRet);
     $iterationStatementRet.setLine($d.line);
    }) While
     LeftParen (e=expression{$iterationStatementRet.setExpression($e.expressionRet);}) RightParen
      (s3=Semi{$iterationStatementRet.setLine($s3.line);})
    | f1=For LeftParen (f=forCondition{
     $iterationStatementRet=new ForStatement();
    $iterationStatementRet.setForCondition($f.forConditionRet);
    $iterationStatementRet.setLine($f1.line);
    })
    RightParen Colon (Newline)+;//(s=statement{$iterationStatementRet.setStatement($s.statementRet);}) ;

forCondition returns [ForCondition forConditionRet]
    : {$forConditionRet=new ForCondition();}
    ((fd=forDeclaration{$forConditionRet.setForDeclaration($fd.forDeclarationRet);})
    | (e=expression{$forConditionRet.setFirstExpression($e.expressionRet);})?)
     Semi (fe1=forExpression{$forConditionRet.setSecExpression($fe1.forExpressionRet);})?
     Semi (fe2=forExpression{$forConditionRet.setThirdExpression($fe2.forExpressionRet);})? ;

forDeclaration returns [ForDeclaration forDeclarationRet]
    :
    ( ds=declarationSpecifiers{$forDeclarationRet=new ForDeclaration($ds.declarationSpecifiersRet); })
    (idl=initDeclaratorList{$forDeclarationRet.setInitDeclaratorList($idl.initDeclaratorListRet);})? ;

forExpression returns  [ForExpression forExpressionRet]
    : {$forExpressionRet=new ForExpression();}
   ( e1=expression{$forExpressionRet.addExpression($e1.expressionRet);})
    (Comma (e2=expression{$forExpressionRet.addExpression($e2.expressionRet);}))* ;


jumpStatement returns [JumpStatement jumpStatementRet]
    :
     ( (c=Continue{$jumpStatementRet=new ContinueStatement();})
     | (b=Break{$jumpStatementRet=new BreakStatement();} )
     | (r=Return{$jumpStatementRet=new ReturnStatement();})
      (e=expression{$jumpStatementRet.setExpression($e.expressionRet);})? )
       (s=Newline{$jumpStatementRet.setLine($s.line);})(Newline)* ;



Break                 : 'break'                 ;
Char                  : 'char'                  ;
Const                 : 'const'                 ;
Continue              : 'continue'              ;
Do                    : 'do'                    ;
Double                : 'double'                ;
Else                  : 'else'                  ;
Float                 : 'float'                 ;
For                   : 'for'                   ;
If                    : 'if'                    ;
Int                   : 'int'                   ;
Long                  : 'long'                  ;
Return                : 'return'                ;
Short                 : 'short'                 ;
Signed                : 'signed'                ;
Sizeof                : 'sizeof'                ;
Switch                : 'switch'                ;
Typedef               : 'typedef'               ;
Unsigned              : 'unsigned'              ;
Void                  : 'void'                  ;
While                 : 'while'                 ;
Bool                  : 'bool'                  ;
LeftParen             : '('                     ;
RightParen            : ')'                     ;
LeftBracket           : '['                     ;
RightBracket          : ']'                     ;
LeftBrace             : '{'                     ;
RightBrace            : '}'                     ;
Less                  : '<'                     ;
LessEqual             : '<='                    ;
Greater               : '>'                     ;
GreaterEqual          : '>='                    ;
LeftShift             : '<<'                    ;
RightShift            : '>>'                    ;
Plus                  : '+'                     ;
PlusPlus              : '++'                    ;
Minus                 : '-'                     ;
MinusMinus            : '--'                    ;
Star                  : '*'                     ;
Div                   : '/'                     ;
Mod                   : '%'                     ;
And                   : '&'                     ;
Or                    : '|'                     ;
AndAnd                : '&&'                    ;
OrOr                  : '||'                    ;
Xor                   : '^'                     ;
Not                   : '!'                     ;
Tilde                 : '~'                     ;
Question              : '?'                     ;
Colon                 : ':'                     ;
Semi                  : ';'                     ;
Comma                 : ','                     ;
Assign                : '='                     ;
StarAssign            : '*='                    ;
DivAssign             : '/='                    ;
ModAssign             : '%='                    ;
PlusAssign            : '+='                    ;
MinusAssign           : '-='                    ;
LeftShiftAssign       : '<<='                   ;
RightShiftAssign      : '>>='                   ;
AndAssign             : '&='                    ;
XorAssign             : '^='                    ;
OrAssign              : '|='                    ;
Equal                 : '=='                    ;
NotEqual              : '!='                    ;
Arrow                 : '->'                    ;
Dot                   : '.'                     ;
End                   : 'end'                   ;

Identifier
    : IdentifierNondigit (IdentifierNondigit | Digit)* ;

fragment IdentifierNondigit
    : Nondigit | UniversalCharacterName ;

fragment Nondigit
    : [a-zA-Z_] ;

fragment Digit
    : [0-9] ;

fragment UniversalCharacterName
    : '\\u' HexQuad | '\\U' HexQuad HexQuad ;

fragment HexQuad
    : HexadecimalDigit HexadecimalDigit HexadecimalDigit HexadecimalDigit ;

Constant
    : IntegerConstant | FloatingConstant | CharacterConstant ;

fragment IntegerConstant
    : DecimalConstant IntegerSuffix?
    | OctalConstant IntegerSuffix?
    | HexadecimalConstant IntegerSuffix?
    | BinaryConstant ;

fragment BinaryConstant
    : '0' [bB] [0-1]+ ;

fragment DecimalConstant
    : NonzeroDigit Digit* ;

fragment OctalConstant
    : '0' OctalDigit* ;

fragment HexadecimalConstant
    : HexadecimalPrefix HexadecimalDigit+ ;

fragment HexadecimalPrefix
    : '0' [xX] ;

fragment NonzeroDigit
    : [1-9] ;

fragment OctalDigit
    : [0-7] ;

fragment HexadecimalDigit
    : [0-9a-fA-F] ;

fragment IntegerSuffix
    : UnsignedSuffix LongSuffix? | UnsignedSuffix LongLongSuffix | LongSuffix UnsignedSuffix? | LongLongSuffix UnsignedSuffix? ;

fragment UnsignedSuffix
    : [uU] ;

fragment LongSuffix
    : [lL] ;

fragment LongLongSuffix
    : 'll' | 'LL' ;

fragment FloatingConstant
    : DecimalFloatingConstant | HexadecimalFloatingConstant ;

fragment DecimalFloatingConstant
    : FractionalConstant ExponentPart? FloatingSuffix? | DigitSequence ExponentPart FloatingSuffix? ;

fragment HexadecimalFloatingConstant
    : HexadecimalPrefix (HexadecimalFractionalConstant | HexadecimalDigitSequence) BinaryExponentPart FloatingSuffix? ;

fragment FractionalConstant
    : DigitSequence? Dot DigitSequence | DigitSequence Dot ;

fragment ExponentPart
    : [eE] Sign? DigitSequence ;

fragment Sign
    : [+-] ;

DigitSequence
    : Digit+ ;

fragment HexadecimalFractionalConstant
    : HexadecimalDigitSequence? Dot HexadecimalDigitSequence | HexadecimalDigitSequence Dot ;

fragment BinaryExponentPart
    : [pP] Sign? DigitSequence ;

fragment HexadecimalDigitSequence
    : HexadecimalDigit+ ;

fragment FloatingSuffix
    : [flFL] ;

fragment CharacterConstant
    : '\'' CCharSequence '\'' | 'L\'' CCharSequence '\''| 'u\'' CCharSequence '\'' | 'U\'' CCharSequence '\''
    ;

fragment CCharSequence
    : CChar+ ;

fragment CChar
    : ~['\\\r\n] | EscapeSequence ;

fragment EscapeSequence
    : SimpleEscapeSequence | OctalEscapeSequence | HexadecimalEscapeSequence | UniversalCharacterName ;

fragment SimpleEscapeSequence
    : '\\' ['"?abfnrtv\\] ;

fragment OctalEscapeSequence
    : '\\' OctalDigit OctalDigit? OctalDigit? ;

fragment HexadecimalEscapeSequence
    : '\\x' HexadecimalDigit+ ;

StringLiteral
    : EncodingPrefix? '"' SCharSequence? '"' ;

fragment EncodingPrefix
    : 'u8' | 'u' | 'U' | 'L' ;

fragment SCharSequence
    : SChar+ ;

fragment SChar
    : ~["\\\r\n] | EscapeSequence | '\\\n' | '\\\r\n' ;

//MultiLineMacro
//    : '#' (~[\n]*? '\\' '\r'? '\n')+ ~ [\n]+ -> channel(HIDDEN) ;

Directive
    : '#' ~[\n]* -> channel(HIDDEN) ;


//PATTERN_TOKEN
//	: ([\t] | '    ')
//	;

Tab
	: '    '+
	;


Whitespace
    : [ \t]+ -> channel(HIDDEN) ;


Newline
    : ('\r' '\n'? | '\n');

BlockComment
    : '/*' .*? '*/' -> channel(HIDDEN) ;

LineComment
    : '//' ~[\r\n]* -> channel(HIDDEN) ;

//WS
//	: [ \t\r\n]+ -> skip
//	;
