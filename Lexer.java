import java.util.ArrayList;
import java.util.List;

public class Lexer {
    public List<Token> tokenize(String text) {
        List<Token> tokens = new ArrayList<>();
        int pos = 0;
        int line = 1;

        while (pos < text.length()) {
            char c = text.charAt(pos);

            if (c == '\n') {
                line++;
                pos++;
            } 
            
            else if (c == ' ' || c == '\t' || c == '\r') {
                pos++;
            } 

            else if (Character.isLetter(c) || c == '_') {
                int start = pos;
                while (pos < text.length()
                        && (Character.isLetterOrDigit(text.charAt(pos)) || text.charAt(pos) == '_')) {
                    pos++;
                }
                String word = text.substring(start, pos);
                if (word.equals("int") || word.equals("float") || word.equals("string")) {
                    tokens.add(new Token(TokenType.TYPE, word, line));
                } else {
                    tokens.add(new Token(TokenType.VAR, word, line));
                }
            } 

            else if (Character.isDigit(c)) {
                int start = pos;
                while (pos < text.length() && Character.isDigit(text.charAt(pos))) {
                    pos++;
                }
                tokens.add(new Token(TokenType.NUM, text.substring(start, pos), line));
            } 

            else {
                TokenType t = singleCharType(c);
                if (t == null) {
                    throw new RuntimeException("Unexpected character '" + c + "' on line " + line);
                }
                tokens.add(new Token(t, String.valueOf(c), line));
                pos++;
            }
        }

        tokens.add(new Token(TokenType.EOF, "", line));
        return tokens;
    }

    private TokenType singleCharType(char c) {
        switch (c) {
            case '[': return TokenType.LBRACKET;
            case ']': return TokenType.RBRACKET;
            case '{': return TokenType.LBRACE;
            case '}': return TokenType.RBRACE;
            case ',': return TokenType.COMMA;
            case '=': return TokenType.ASSIGN;
            case ';': return TokenType.SEMI;
            default:  return null;
        }
    }
}