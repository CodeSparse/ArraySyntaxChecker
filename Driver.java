import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Test driver for the supplied Lexer and Parser classes.
 *
 * The supplied parser uses program() as its public entry point. It currently
 * expects square brackets around an initialization list, so the implementation
 * tests use: arr = [1, 2, 3];
 */
public class Driver {
    private static class TestCase {
        private final String name;
        private final String program;
        private final boolean expectedValid;

        private TestCase(String name, String program, boolean expectedValid) {
            this.name = name;
            this.program = program;
            this.expectedValid = expectedValid;
        }
    }

    public static void main(String[] args) {
        runLexerTests();
        runParserTests();
    }

    private static void runLexerTests() {
        System.out.println("LEXER TESTS");
        System.out.println("===========");

        int passed = 0;
        passed += lexerTokenTest("keywords, variable, number, punctuation",
                "int arr[5];", Arrays.asList(
                        new ExpectedToken(TokenType.TYPE, "int", 1),
                        new ExpectedToken(TokenType.VAR, "arr", 1),
                        new ExpectedToken(TokenType.LBRACKET, "[", 1),
                        new ExpectedToken(TokenType.NUM, "5", 1),
                        new ExpectedToken(TokenType.RBRACKET, "]", 1),
                        new ExpectedToken(TokenType.SEMI, ";", 1),
                        new ExpectedToken(TokenType.EOF, "", 1)));

        passed += lexerTokenTest("all supported punctuation",
                "[ ] { } , = ;", Arrays.asList(
                        new ExpectedToken(TokenType.LBRACKET, "[", 1),
                        new ExpectedToken(TokenType.RBRACKET, "]", 1),
                        new ExpectedToken(TokenType.LBRACE, "{", 1),
                        new ExpectedToken(TokenType.RBRACE, "}", 1),
                        new ExpectedToken(TokenType.COMMA, ",", 1),
                        new ExpectedToken(TokenType.ASSIGN, "=", 1),
                        new ExpectedToken(TokenType.SEMI, ";", 1),
                        new ExpectedToken(TokenType.EOF, "", 1)));

        passed += lexerTokenTest("types, underscore identifier, multi-digit number",
                "float _data_2[123];", Arrays.asList(
                        new ExpectedToken(TokenType.TYPE, "float", 1),
                        new ExpectedToken(TokenType.VAR, "_data_2", 1),
                        new ExpectedToken(TokenType.LBRACKET, "[", 1),
                        new ExpectedToken(TokenType.NUM, "123", 1),
                        new ExpectedToken(TokenType.RBRACKET, "]", 1),
                        new ExpectedToken(TokenType.SEMI, ";", 1),
                        new ExpectedToken(TokenType.EOF, "", 1)));

        passed += lexerLineNumberTest();
        passed += lexerRejectsInvalidCharacterTest();
        System.out.println("Lexer result: " + passed + "/5 tests passed.\n");
    }

    private static int lexerTokenTest(String name, String source,
            List<ExpectedToken> expected) {
        try {
            List<Token> actual = new Lexer().tokenize(source);
            boolean correct = actual.size() == expected.size();

            if (correct) {
                for (int i = 0; i < expected.size(); i++) {
                    ExpectedToken wanted = expected.get(i);
                    Token found = actual.get(i);
                    if (found.type != wanted.type
                            || !found.text.equals(wanted.text)
                            || found.line != wanted.line) {
                        correct = false;
                        break;
                    }
                }
            }

            printResult(name, correct);
            return correct ? 1 : 0;
        } catch (RuntimeException exception) {
            printResult(name, false);
            return 0;
        }
    }

    private static int lexerLineNumberTest() {
        try {
            List<Token> tokens = new Lexer().tokenize("int a[1];\nfloat b[2];");
            boolean correct = tokens.get(6).line == 2;
            printResult("line numbers are tracked", correct);
            return correct ? 1 : 0;
        } catch (RuntimeException exception) {
            printResult("line numbers are tracked", false);
            return 0;
        }
    }

    private static int lexerRejectsInvalidCharacterTest() {
        try {
            new Lexer().tokenize("int arr[5]$;");
            printResult("invalid characters are rejected", false);
            return 0;
        } catch (RuntimeException exception) {
            boolean correct = exception.getMessage().contains("Unexpected character '$'");
            printResult("invalid characters are rejected", correct);
            return correct ? 1 : 0;
        }
    }

    private static void runParserTests() {
        System.out.println("PARSER TESTS");
        System.out.println("============");

        List<TestCase> tests = new ArrayList<>();
        tests.add(new TestCase("valid integer array",
                "int arr[5]; arr = {1, 2, 3, 4, 5}; arr[2] = 10;", true));
        tests.add(new TestCase("valid float array",
                "float data[3]; data = {1, 2}; data[1] = 8;", true));
        tests.add(new TestCase("valid string array syntax",
                "string values[2]; values = {4}; values[0] = 6;", true));
        tests.add(new TestCase("valid one-number list",
                "int nums[1]; nums = {7}; nums[0] = 9;", true));
        tests.add(new TestCase("valid multi-digit numbers",
                "int numbers[10]; numbers = {10, 20, 30}; numbers[9] = 100;", true));
        tests.add(new TestCase("invalid: missing declaration semicolon",
                "int arr[5] arr = [1]; arr[0] = 2;", false));
        tests.add(new TestCase("invalid: missing closing declaration bracket",
                "int arr[5; arr = [1]; arr[0] = 2;", false));
        tests.add(new TestCase("invalid: empty number list",
                "int arr[5]; arr = []; arr[0] = 2;", false));
        tests.add(new TestCase("invalid: trailing comma",
                "int arr[5]; arr = [1, 2,]; arr[0] = 2;", false));
        tests.add(new TestCase("invalid: wrong statement order",
                "int arr[5]; arr[0] = 2; arr = [1, 2];", false));
        tests.add(new TestCase("invalid: missing access value",
                "int arr[5]; arr = [1, 2]; arr[0] = ;", false));
        tests.add(new TestCase("invalid: extra statement",
                "int arr[5]; arr = [1]; arr[0] = 2; arr[1] = 3;", false));
        tests.add(new TestCase("specification syntax currently rejected",
                "int arr[5]; arr = {1, 2, 3}; arr[2] = 10;", true));

        int passed = 0;
        for (TestCase test : tests) {
            boolean actualValid = parses(test.program);
            boolean correct = actualValid == test.expectedValid;
            printResult(test.name, correct);
            if (correct) {
                passed++;
            }
        }

        System.out.println("Parser result: " + passed + "/" + tests.size()
                + " tests passed.");
    }

    private static boolean parses(String source) {
        try {
            List<Token> tokens = new Lexer().tokenize(source);
            new Parser(tokens).program();
            return true;
        } catch (RuntimeException exception) {
            return false;
        }
    }

    private static void printResult(String name, boolean passed) {
        System.out.printf("%-55s %s%n", name, passed ? "PASS" : "FAIL");
    }

    private static class ExpectedToken {
        private final TokenType type;
        private final String text;
        private final int line;

        private ExpectedToken(TokenType type, String text, int line) {
            this.type = type;
            this.text = text;
            this.line = line;
        }
    }
}

