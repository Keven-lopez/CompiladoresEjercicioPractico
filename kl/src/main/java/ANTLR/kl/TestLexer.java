package ANTLR.kl;

import org.antlr.v4.runtime.*;
import java.util.*;


public class TestLexer {
	  public static void main(String[] args) throws Exception {
		  List<LexicalError> errorTable = new ArrayList<>();
		  String input = "if { pe2pe + 25 125125312 asdfg adsfg fgadsf gashkjghaksjdkajbsjigas ?";
	 
	        CharStream cs = CharStreams.fromString(input);
	        MyLexer lexer = new MyLexer(cs);
	        CommonTokenStream tokens = new CommonTokenStream(lexer);
	        tokens.fill();
	 
	        for (Token t : tokens.getTokens()) {

	            if (t.getType() == Token.EOF) continue;

	            int type = t.getType();
	            String text = t.getText();
	            String typeName = MyLexer.VOCABULARY.getSymbolicName(type);

	            boolean isError = false;

	            if (type == MyLexer.ERROR_TOKEN) {
	                errorTable.add(new LexicalError(
	                    text,
	                    "Invalid symbol",
	                    t.getLine(),
	                    t.getCharPositionInLine()
	                ));
	                isError = true;
	            }

	            if (type == MyLexer.ID && text.length() == 5) {
	                char[] chars = text.toCharArray();
	                Arrays.sort(chars);

	                if (new String(chars).equals("adfgs")) {
	                    typeName = "STRING";
	                }
	            }

	            if (type == MyLexer.ID && !typeName.equals("STRING")) {
	                if (text.length() > 10) {
	                    errorTable.add(new LexicalError(
	                        text,
	                        "Identifier too long (max 10)",
	                        t.getLine(),
	                        t.getCharPositionInLine()
	                    ));
	                    isError = true;
	                }
	            }

	            else if (type == MyLexer.NUMBER) {
	                try {
	                    int value = Integer.parseInt(text);

	                    if (value < 0 || value > 100) {
	                        errorTable.add(new LexicalError(
	                            text,
	                            "Number out of range (0–100)",
	                            t.getLine(),
	                            t.getCharPositionInLine()
	                        ));
	                        isError = true;
	                    }

	                } catch (NumberFormatException e) {
	                    errorTable.add(new LexicalError(
	                        text,
	                        "Invalid number format",
	                        t.getLine(),
	                        t.getCharPositionInLine()
	                    ));
	                    isError = true;
	                }
	            }

	            if (type == MyLexer.STRING || typeName.equals("STRING")) {

	                String clean = text.replace("\"", "");

	                if (clean.length() != 5) {
	                    errorTable.add(new LexicalError(
	                        text,
	                        "Must be exactly 5 characters (permutation of 'asdfg')",
	                        t.getLine(),
	                        t.getCharPositionInLine()
	                    ));
	                    isError = true;
	                } else {
	                    char[] chars = clean.toCharArray();
	                    Arrays.sort(chars);

	                    if (!new String(chars).equals("adfgs")) {
	                        errorTable.add(new LexicalError(
	                            text,
	                            "Invalid permutation of 'asdfg'",
	                            t.getLine(),
	                            t.getCharPositionInLine()
	                        ));
	                        isError = true;
	                    }
	                }
	            }

	            if (!isError) {
	                System.out.println("Token: " +
	                    String.format("%-20s", typeName) +
	                    " -> '" + text + "'");
	            }
	        }

	        System.out.println("\n--- ERROR TABLE ---");

	        for (LexicalError e : errorTable) {
	            System.out.println(e);
	        }
	   }
}