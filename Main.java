import java.util.List;

public class Main {
	public static void main(String args[]) {
		String prgm1 = "int name[20]; " +
				"name = [20, 2, 23]; " +
				"name[20] = 230;";
		String prgm2 = "string name[20]; " +
				"name = [20, 2, 23]; " +
				"name[20] = 230;";

		Lexer l = new Lexer();
		List<Token> toke1 = l.tokenize(prgm1);
		for (Token t : toke1) {
			System.out.println(t);
		}

		List<Token> toke2 = l.tokenize(prgm2);
		for (Token t : toke1) {
			System.out.println(t);
		}

		Parser parse1 = new Parser(toke1);
		Parser parse2 = new Parser(toke2);
		parse1.program();
		System.out.println("Next Parse");
		parse2.program();
	}

}
