# CPY Compiler

A small C-inspired language implemented in Java using ANTLR.  
The compiler performs parsing, AST construction, name analysis, type checking, vulnerability detection, and simple optimizations.

## Requirements

- **Java 18** (must be used as the project SDK)
- **IntelliJ IDEA**
- **ANTLR 4.13.1** (lexer/parser already generated in the project)

## How to Run (IntelliJ)

1. Open the project in IntelliJ.
2. Set the project SDK to **Java 18**:  
   `File > Project Structure > Project`
3. Create a run configuration:
   - Go to `Run > Edit Configurations`
   - Add a new **Application** configuration
   - **Main class:** `SimpleLang`
   - **Program arguments:** path to a `.cpy` file
4. Run the configuration.
