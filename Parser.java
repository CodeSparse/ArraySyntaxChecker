import java.util.List;

public class Parser {
	/* Parser */
	private final List<Token> tokens;
	private int pos = 0;

	public Parser(List<Token> tokens) {
		this.tokens = tokens;
	}

	// Helper function
	private Token current() {
		return tokens.get(pos);
	}

	private Token advance() {
		return tokens.get(pos++);
	}

	private void expect(TokenType expected) {
		if (current().type != expected) {
			error("Expected '" + expected + "'");
		}
		advance();
	}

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

	private void error(String message) throws RuntimeException {
		throw new RuntimeException("Syntax error on line '" + current().line + " near '" + current().text
				+ "': " + message);
	}

	// Grammar Rules
	public void program() {
		arrayDecl();
		arrayAssign();
		arrayAccess();

		if (current().type != TokenType.EOF) {
			error("Unexpected token after program");
		}
	}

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

	private void numList() {
		expect(TokenType.NUM);
		while (current().type == TokenType.COMMA) {
			advance();
			expect(TokenType.NUM);
		}
	}

	// Helper function
	private boolean isIdentifier(String id) {
		return id != null && id.matches("[a-zA-Z_][a-zA-Z0-9_]*");
	}
}
