package ANTLR.kl;

class LexicalError {
    String lexeme;
    String type;
    int line;
    int column;

    public LexicalError(String lexeme, String type, int line, int column) {
        this.lexeme = lexeme;
        this.type = type;
        this.line = line;
        this.column = column;
    }

    @Override
    public String toString() {
        return lexeme + " -> " + type +
               " (line " + line + ", col " + column + ")";
    }
}
