public class Parser {
/*Parser*/
	private final String tokens [];
	private int pos = 0;

	public Parser(String [] tokens) {
		this.tokens = tokens;
	}

	private String current(){
		if (pos >= tokens.length){
			return null;
		}else{
			return tokens[pos];
		}
	}

	private String advance(){
		return tokens[pos++];
	}

	private void expect(String expected){
		if (!current().equals(expected)){
			error(
				"Expected '" + expected + "'"
			);
		}
		advance();
	}

	private void error(String message) throws RuntimeException{
		// Contains the token in which the error occurred
		String token = current();

		throw new RuntimeException(
			"Syntax error near '" + token + "': " + message
		);
	}

	// helper function
	//public String readline(String input){
	//}

	// Grammar Rules
	private void program(){}
	private void arrayDecl(){}
	private void arrayAssign(){}
	private void arrayAccess(){}
	private void type(){}
	private void numList(){}
}
