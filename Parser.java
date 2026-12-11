public class Parser {
	/* Parser */
	private final String tokens[];
	private int pos = 0;

	public Parser(String[] tokens) {
		this.tokens = tokens;
	}

	// Helper function
	private String current() {
		if (pos >= tokens.length) {
			return null;
		} else {
			return tokens[pos];
		}
	}

	private String advance() {
		return tokens[pos++];
	}

	private void expect(String expected) {
		if (current() == null || !current().equals(expected)) {
			error("Expected '" + expected + "'");
		}
		advance();
	}

	private void expectNumber() {
		if (!current().matches("\\d+")) {
			error("Expected a number");
		}
		advance();
	}

	private void error(String message) throws RuntimeException {
		throw new RuntimeException("Syntax error near '" + current() + "': " + message);
	}

	// Grammar Rules
	public void program() {
		arrayDecl();
		arrayAssign();
		arrayAccess();

		if (current() != null) {
			error("Unexpected token after program");
		}
	}

	private void arrayDecl() {
		type();

		if (!isIdentifier(current())) {
			error("Expected an array name");
		}
		advance();

		expect("[");
		expectNumber();
		expect("]");
		expect(";");
	}

	private void arrayAssign() {
		if (!isIdentifier(current())) {
			error("Expected a array name");
		}
		advance();

		expect("=");
		expect("[");
		numList();
		expect("]");
		expect(";");
	}

	private void arrayAccess() {
		if (!isIdentifier(current())) {
			error("Expected a array name");
		}
		advance();

		expect("[");
		expectNumber();
		expect("]");
		expect("=");
		expectNumber();
		expect(";");
	}

	private void type() {
		switch (current()) {
			case "int", "float", "string" -> advance();
			default -> error("Expected type 'int', 'float', or 'string'");
		}
	}

	private void numList() {
		expectNumber();
		while (current() != null && current().equals(",")) {
			advance();
			expectNumber();
			System.out.println("pass");
		}
	}

	// Helper function
	private boolean isIdentifier(String id) {
		return id != null && id.matches("[a-zA-Z_][a-zA-Z0-9_]*");
	}
}
