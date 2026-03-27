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

	            // ❌ 1. Invalid symbols
	            if (type == MyLexer.ERROR_TOKEN) {
	                errorTable.add(new LexicalError(
	                    text,
	                    "Invalid symbol",
	                    t.getLine(),
	                    t.getCharPositionInLine()
	                ));
	                isError = true;
	            }

	            // ❌ 2. Identifier too long
	            else if (type == MyLexer.ID) {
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

	            // ❌ 3. Number out of range
	            else if (type == MyLexer.NUMBER) {
	                int value = Integer.parseInt(text);
	                if (value > 100) {
	                    errorTable.add(new LexicalError(
	                        text,
	                        "Number out of range (0–100)",
	                        t.getLine(),
	                        t.getCharPositionInLine()
	                    ));
	                    isError = true;
	                }
	            }

	            // ❌ 4. String must contain "asdfg"
	            else if (type == MyLexer.STRING) {
	                if (!text.contains("asdfg")) {
	                    errorTable.add(new LexicalError(
	                        text,
	                        "String must contain 'asdfg'",
	                        t.getLine(),
	                        t.getCharPositionInLine()
	                    ));
	                    isError = true;
	                }
	            }

	            // ❌ 5. Validate ASDFG permutations (optional but correct)
	            else if (type == MyLexer.ASDFG_KW) {
	                char[] chars = text.toCharArray();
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

	            // ✅ Print only valid tokens
	            if (!isError) {
	                System.out.println("Token: " +
	                    String.format("%-20s", typeName) +
	                    " -> '" + text + "'");
	            }
	        }

	        // 📊 Print error table
	        System.out.println("\n--- ERROR TABLE ---");

	        for (LexicalError e : errorTable) {
	            System.out.println(e);
	        }
	   }
}