import main.ast.nodes.Program;
import main.ast.nodes.declaration.FunctionDefinition;
import main.grammar.SimpleLangLexer;
import main.grammar.SimpleLangParser;
import main.symbolTable.SymbolTable;
import main.visitor.*;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class SimpleLang {
    public static void main(String[] args) throws IOException {
        CharStream reader = CharStreams.fromFileName(args[0]);
        SimpleLangLexer simpleLangLexer = new SimpleLangLexer(reader);
        CommonTokenStream tokens = new CommonTokenStream(simpleLangLexer);
        SimpleLangParser flParser = new SimpleLangParser(tokens);
        Program program = flParser.program().programRet;
        OpVisitor my_visitor2 = new OpVisitor();
        my_visitor2.visit(program);
        TestVisitor my_visitor = new TestVisitor();
        my_visitor.visit(program);

        ReturnVisitor returnVisitor=new ReturnVisitor();
        returnVisitor.visit(program);

       NameAnalyzer my_name_analyzer = new NameAnalyzer();
       my_name_analyzer.visit(program);
       HashMap<FunctionDefinition, List<DependencyNode>> temp=my_name_analyzer.getFunctionDefinitionDependencyNodeHashMap();
        for(String m:my_name_analyzer.getMessages()){
            System.out.println(m);
        }
        if(my_name_analyzer.getMessages().size()==0){
            UnusedDecVisitor unusedDecVisitor =new UnusedDecVisitor();
            unusedDecVisitor.visit(program);
            my_name_analyzer.visit(program);
            temp=my_name_analyzer.getFunctionDefinitionDependencyNodeHashMap();


            MainAccessVisitor mainAccessVisitor=new MainAccessVisitor(temp);
            mainAccessVisitor.visit(program);
            UnusedParamVisitor unusedParamVisitor=new UnusedParamVisitor();
            unusedParamVisitor.setFunctionDefinitionListHashMap(temp);
            unusedParamVisitor.visit(program);
            my_name_analyzer.visit(program);
            temp=my_name_analyzer.getFunctionDefinitionDependencyNodeHashMap();
            mainAccessVisitor=new MainAccessVisitor(temp);
            mainAccessVisitor.visit(program);

            PrintVisitor printVisitor = new PrintVisitor();
            printVisitor.visit(program);
            for(String m:printVisitor.getMessages()){
                System.out.println(m);
            }
        }


        if(my_name_analyzer.getMessages().size()==0){

        }

        SymbolTable.root.hashCode();
        System.out.println();
    }
}