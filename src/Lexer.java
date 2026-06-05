import java.util.*;

public class Lexer {
    private final String source;
    private final List<Token> tokens = new ArrayList<>();
    private int current = 0;
    private int line = 1;
    private int column = 1;

    // Palabras reservadas
    private static final Map<String, TokenType> keywords = new HashMap<>();
    static {
        keywords.put("if", TokenType.IF);
        keywords.put("else", TokenType.ELSE);
        keywords.put("while", TokenType.WHILE);
        keywords.put("for", TokenType.FOR);
        keywords.put("return", TokenType.RETURN);
        keywords.put("int", TokenType.INT);
        keywords.put("float", TokenType.FLOAT);
        keywords.put("true", TokenType.BOOLEAN_LITERAL);
        keywords.put("false", TokenType.BOOLEAN_LITERAL);
    }

    public Lexer(String source) {
        this.source = source;
    }

    public List<Token> tokenize() {
        while (current < source.length()) {
            char c = source.charAt(current);
            switch (c) {
                case ' ', '\t': // espacios y tabs
                    skipWhitespace();
                    break;
                case '\n': // nueva línea
                    line++;
                    column = 1;
                    current++;
                    break;
                case ';': addToken(TokenType.SEMICOLON, ";"); break;
                case ',': addToken(TokenType.COMMA, ","); break;
                case '(': addToken(TokenType.LPAREN, "("); break;
                case ')': addToken(TokenType.RPAREN, ")"); break;
                case '{': addToken(TokenType.LBRACE, "{"); break;
                case '}': addToken(TokenType.RBRACE, "}"); break;
                case '[': addToken(TokenType.LBRACKET, "["); break;
                case ']': addToken(TokenType.RBRACKET, "]"); break;
                case '+': addToken(TokenType.PLUS, "+"); break;
                case '-': addToken(TokenType.MINUS, "-"); break;
                case '*': addToken(TokenType.MULTIPLY, "*"); break;
                case '/': addToken(TokenType.DIVIDE, "/"); break;
                case '=':
                    if (peek() == '=') {
                        current++;
                        column++;
                        addToken(TokenType.EQUALS, "==");
                    } else {
                        addToken(TokenType.ASSIGN, "=");
                    }
                    break;
                case '!':
                    if (peek() == '=') {
                        current++;
                        column++;
                        addToken(TokenType.NOT_EQUALS, "!=");
                    } else {
                        addToken(TokenType.UNKNOWN, "!");
                    }
                    break;
                case '<':
                    if (peek() == '=') {
                        current++;
                        column++;
                        addToken(TokenType.LESS_EQUAL, "<=");
                    } else {
                        addToken(TokenType.LESS_THAN, "<");
                    }
                    break;
                case '>':
                    if (peek() == '=') {
                        current++;
                        column++;
                        addToken(TokenType.GREATER_EQUAL, ">=");
                    } else {
                        addToken(TokenType.GREATER_THAN, ">");
                    }
                    break;
                case '"':
                    readString();
                    break;
                default:
                    if (Character.isDigit(c)) {
                        readNumber();
                    } else if (Character.isLetter(c)) {
                        readIdentifierOrKeyword();
                    } else {
                        addToken(TokenType.UNKNOWN, String.valueOf(c));
                        current++;
                        column++;
                    }
                    break;
            }
        }
        tokens.add(new Token(TokenType.EOF, "", line, column));
        return tokens;
    }

    private void addToken(TokenType type, String lexeme) {
        tokens.add(new Token(type, lexeme, line, column));
        current++;
        column++;
    }

    private char peek() {
        if (current + 1 >= source.length()) return '\0';
        return source.charAt(current + 1);
    }

    private void skipWhitespace() {
        while (current < source.length() &&
                (source.charAt(current) == ' ' || source.charAt(current) == '\t')) {
            current++;
            column++;
        }
    }

    private void readNumber() {
        int startCol = column;
        StringBuilder num = new StringBuilder();
        boolean isFloat = false;

        while (current < source.length() && Character.isDigit(source.charAt(current))) {
            num.append(source.charAt(current));
            current++;
            column++;
        }

        if (current < source.length() && source.charAt(current) == '.') {
            isFloat = true;
            num.append('.');
            current++;
            column++;
            while (current < source.length() && Character.isDigit(source.charAt(current))) {
                num.append(source.charAt(current));
                current++;
                column++;
            }
        }

        TokenType type = isFloat ? TokenType.FLOAT_LITERAL : TokenType.INT_LITERAL;
        tokens.add(new Token(type, num.toString(), line, startCol));
    }

    private void readString() {
        int startCol = column;
        StringBuilder str = new StringBuilder();
        current++; // skip opening "
        column++;

        while (current < source.length() && source.charAt(current) != '"') {
            str.append(source.charAt(current));
            current++;
            column++;
        }

        if (current >= source.length()) {
            System.err.println("Error: String no cerrado en línea " + line + ", columna " + startCol);
            return;
        }

        current++; // skip closing "
        column++;
        tokens.add(new Token(TokenType.STRING_LITERAL, str.toString(), line, startCol));
    }

    private void readIdentifierOrKeyword() {
        int startCol = column;
        StringBuilder ident = new StringBuilder();

        while (current < source.length() &&
                (Character.isLetterOrDigit(source.charAt(current)) || source.charAt(current) == '_')) {
            ident.append(source.charAt(current));
            current++;
            column++;
        }

        String lexeme = ident.toString();
        TokenType type = keywords.getOrDefault(lexeme, TokenType.IDENTIFIER);
        tokens.add(new Token(type, lexeme, line, startCol));
    }
}