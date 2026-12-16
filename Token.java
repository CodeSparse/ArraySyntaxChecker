public class Token {
    public final TokenType type;
    public final String text;
    public final int line;

    public Token(TokenType type, String text, int line) {
        this.type = type;
        this.text = text;
        this.line = line;
    }

    @Override
    public String toString() {
        return type + "(" + text + ")";
    }
}

enum TokenType {
    TYPE, VAR, NUM,
    LBRACKET, RBRACKET, LBRACE, RBRACE,
    COMMA, ASSIGN, SEMI,
    EOF
}