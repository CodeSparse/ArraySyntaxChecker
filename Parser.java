import java.util.List;

public class Parser {
	// Parser Class
	// Insures the inputted tokenized code (represented as a List<Token>) is
	// syntactically correct
	// This is more of a throwaway class meant to be used once and discarded per
	// tokenized program

	// Important Variables
	private final List<Token> tokens;
	private int pos = 0;

	// Parser Constructor
	// INFO: Takes in a List<Token> which will be checked
	public Parser(List<Token> tokens) {
		this.tokens = tokens;
	}

	// INFO: Returns what is at the current position of the pointer
	private Token current() {
		return tokens.get(pos);
	}

	// INFO: Advance the pointer
	private Token advance() {
		return tokens.get(pos++);
	}

	// INFO: Check if current is expected type of token
	private void expect(TokenType expected) {
		if (current().type != expected) {
			error("Expected '" + expected + "'");
		}
		advance();
	}

	// INFO: Check if current text was expected or not
	// WARNING: Unused so probably dont use
	private void expectText(TokenType type, String text) {
		if (current().type != type || !current().text.equals(text)) {
			error("Expected '" + text + "'");
		}
		advance();
	}

	// private void expectNumber() {
	// if (!current().matches("\\d+")) {
	// error("Expected a number");
	// }
	// advance();
	// }

	// INFO: Prints out a relevant error message for the user
	private void error(String message) throws RuntimeException {
		throw new RuntimeException("Syntax error on line '" + current().line + " near '" + current().text
				+ "': " + message);
	}

	// Grammar Rules

	// Program
	// INFO: This check if the program is valid by throwing an error for any syntax
	// error, otherwise nothing will happen
	// as the code ran correctly (theoretically)
	//
	// NOTE: May be changed to return a boolean value unsure
	public void program() {
		arrayDecl();
		arrayAssign();
		arrayAccess();

		if (current().type != TokenType.EOF) {
			error("Unexpected token after program");
		}
	}

	// Array Declaration
	private void arrayDecl() {
		type();

		// if (!isIdentifier(current())) {
		// error("Expected an array name");
		// }
		//
		// advance();

		expect(TokenType.VAR);
		expect(TokenType.LBRACKET);
		expect(TokenType.NUM);
		expect(TokenType.RBRACKET);
		expect(TokenType.SEMI);
		// expect("[");
		// expectNumber();
		// expect("]");
		// expect(";");
	}

	// Array Assignment
	private void arrayAssign() {
		// if (!isIdentifier(current())) {
		// error("Expected a array name");
		// }
		// advance();

		// expect("=");
		// expect("[");
		expect(TokenType.VAR);
		expect(TokenType.ASSIGN);
		expect(TokenType.LBRACKET);
		numList();
		expect(TokenType.RBRACKET);
		expect(TokenType.SEMI);
		// expect("]");
		// expect(";");
	}

	// Array Access
	private void arrayAccess() {
		// if (!isIdentifier(current())) {
		// error("Expected a array name");
		// }
		// advance();

		// expect("[");
		// expectNumber();
		// expect("]");
		// expect("=");
		// expectNumber();
		// expect(";");

		expect(TokenType.VAR);
		expect(TokenType.LBRACKET);
		expect(TokenType.NUM);
		expect(TokenType.RBRACKET);

		expect(TokenType.ASSIGN);
		expect(TokenType.NUM);
		expect(TokenType.SEMI);
	}

	// Type
	// INFO: Returns whether the current Token is a TYPE (int, float, string)
	private void type() {
		// switch (current()) {
		// case "int", "float", "string" -> advance();
		// default -> error("Expected type 'int', 'float', or 'string'");
		// }

		if (current().type != TokenType.TYPE) {
			error("Expected a type such as int, float, or string");
		}
		advance();
	}

	// Number List
	// INFO: Used for multiple dilineated numbers listed, check for seperateed
	// commas or whether there is just one number
	private void numList() {
		expect(TokenType.NUM);
		while (current().type == TokenType.COMMA) {
			advance();
			expect(TokenType.NUM);
		}
	}

	// Helper function
	// WARNING: Unsued so probably don't use
	private boolean isIdentifier(String id) {
		return id != null && id.matches("[a-zA-Z_][a-zA-Z0-9_]*");
	}
}
