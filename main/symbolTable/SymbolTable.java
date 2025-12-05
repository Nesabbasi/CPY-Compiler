package main.symbolTable;


import main.symbolTable.exceptions.ItemAlreadyExistsException;
import main.symbolTable.exceptions.ItemNotFoundException;
import main.symbolTable.item.BuiltInFunction;
import main.symbolTable.item.SymbolTableItem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;


public class SymbolTable {

    public static SymbolTable top;
    public static SymbolTable root;
    private static Stack<SymbolTable> stack = new Stack<>();

    public static void push(SymbolTable symbolTable) {
        if (top != null)
            stack.push(top);
        top = symbolTable;
    }

    public static void pop() {
        top = stack.pop();
    }

    public SymbolTable pre;
    public Map<String, SymbolTableItem> items;

    public SymbolTable() {
        this(null);
        built_in.add("printf");
        built_in.add("scanf");
        built_in.add("malloc");
        built_in.add("free");
    }

    public SymbolTable(SymbolTable pre) {
        this.pre = pre;
        this.items = new HashMap<>();
        built_in.add("printf");
        built_in.add("scanf");
        built_in.add("malloc");
        built_in.add("free");
    }

    public static Stack<SymbolTable> getStack() {
        return stack;
    }
    ArrayList<String> built_in = new ArrayList<String>(10);
    public void put(SymbolTableItem item) throws ItemAlreadyExistsException {
        if (items.containsKey(item.getKey()))
            throw new ItemAlreadyExistsException();
        items.put(item.getKey(), item);
    }
    private boolean checkBuiltIn(String name){
       return (built_in.contains(name));

    }
    public SymbolTableItem getItem(String key) throws ItemNotFoundException, BuiltInFunction {
        SymbolTable currentSymbolTable = this;
        if (key.startsWith("Function Definition_")){
            String[] parts = key.substring("function definition_".length()).split("_");
            if(checkBuiltIn(parts[0])){
               throw new BuiltInFunction();
            }
        }

        while(currentSymbolTable != null) {
            SymbolTableItem symbolTableItem = currentSymbolTable.items.get(key);
            if( symbolTableItem != null )
                return symbolTableItem;
            currentSymbolTable = currentSymbolTable.pre;
        }
        throw new ItemNotFoundException();
    }

    public int getItemsSize() {
        return this.items.size();
    }
}
