public class Main {
	public static void main(String args[]) {
		String prgm1[] = {
				"int", "name", "[", "20", "]", ";",
				"name", "=", "[", "20", ",", "2", ",", "23", "]", ";",
				"name", "[", "20", "]", "=", "230", ";"
		};

		String prgm2[] = {
				"string", "name", "[", "20", "]", ";",
				"name", "=", "[", "20", ",", "2", ",", "23", "]", ";",
				"name", "[", "20", "]", "=", "230", ";"
		};

		Parser parse1 = new Parser(prgm1);
		Parser parse2 = new Parser(prgm2);
		parse1.program();
		System.out.println("Next Parse");
		parse2.program();
	}

}
