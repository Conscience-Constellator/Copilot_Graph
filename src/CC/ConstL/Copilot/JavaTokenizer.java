package CC.ConstL.Copilot;

import java.util.*;
import java.util.regex.*;

public class JavaTokenizer {
	public enum Type {
		WHITESPACE, COMMENT, STRING, CHAR,
		IDENTIFIER, NUMBER, OPERATOR, SEPARATOR,
		UNKNOWN
	}

	public static class Token {
		public final Type    type;
		public final String  text;
		public Token(Type type, String text) {
			this.type = type;
			this.text = text;
		}
		@Override
		public String toString() {
			return String.format("%-10s → %s", type,
								  text.replace("\n","\\n")
									  .replace("\r","\\r")
									  .replace("\t","\\t"));
		}
	}

	// Groups: 1=WS, 2=line–comment, 3=block–comment,
	// 4=string, 5=char, 6=identifier, 7=number,
	// 8=operator, 9=separator
	private static final Pattern PATTERN = Pattern.compile(""
//		"(\\s+)"                        + "|" +
//		"(//.*?$)"                      + "|" +
//		"(/\\*[\\s\\S]*?\\*/)"          + "|" +
//		"(\"(?:\\\\.|[^\"\\\\]
//
//)*\")"    + "|" +
//		"('(?:\\\\.|[^'\\\\]
//
//)')"        + "|" +
//		"([A-Za-z_$][A-Za-z0-9_$]*)"    + "|" +
//		"(\\d+\\.\\d+|\\d+)"            + "|" +
//		"(==|!=|<=|>=|&&|\\|\\||[+\\-*/%<>=!])" + "|" +
//		"([(){}\
//
//\[\\]
//
//,.;])"
	  , Pattern.MULTILINE);

	public static List<Token> tokenize(String src) {
		List<Token> tokens = new ArrayList<>();
		Matcher m = PATTERN.matcher(src);
		while (m.find()) {
			if(m.group(1)!=null){tokens.add(new Token(Type.WHITESPACE,m.group(1)));}
			else if(m.group(2)!=null){tokens.add(new Token(Type.COMMENT,m.group(2)));}
			else if(m.group(3)!=null){tokens.add(new Token(Type.COMMENT,m.group(3)));}
			else if(m.group(4)!=null){tokens.add(new Token(Type.STRING,m.group(4)));}
			else if(m.group(5)!=null){tokens.add(new Token(Type.CHAR,m.group(5)));}
			else if(m.group(6)!=null){tokens.add(new Token(Type.IDENTIFIER,m.group(6)));}
			else if(m.group(7)!=null){tokens.add(new Token(Type.NUMBER,m.group(7)));}
			else if(m.group(8)!=null){tokens.add(new Token(Type.OPERATOR,m.group(8)));}
			else if(m.group(9)!=null){tokens.add(new Token(Type.SEPARATOR,m.group(9)));}
			else{tokens.add(new Token(Type.UNKNOWN,m.group()));}
		}
		return tokens;
	}

	// Quick smoke‐test
	public static void main(String[] args) {
		String code = ""
			+ "public class A {\n"
			+ "    int x = 42; // answer\n"
			+ "    String s = \"foo\\nbar\";\n"
			+ "}\n";

		for (Token t : tokenize(code)) {
			System.out.println(t);
		}
	}
}
