import java.util.ArrayList;
import java.util.List;
import java.util.function.*;
public class ParserContext {
    private final String input;
    private int index = 0;

    public ParserContext(String input) {
        this.input = input;
    }

    public Expression parse(){
        if (Character.isUpperCase(peek())){
            return parseFunction();
        }
        return new LiteralExpression(parseLiteral());
    }
    private Expression parseFunction(){
        String name = parseWhile(Character::isUpperCase);
        consume('(');
        switch (name) {
            case "HEX": {
                Expression arg = parse();
                consume(')');
                return new HexExpression(arg);
            }
            case "REV": {
                Expression arg = parse();
                consume(')');
                return new RevExpression(arg);
            }
            case "REP": {
                int times = Integer.parseInt(parseWhile(Character::isDigit));
                consume(',');
                Expression arg = parse();
                consume(')');
                return new RepExpression(times, arg);
            }
            case "CAT": {
                List<Expression> parts = new ArrayList<>();
                while (peek() != ')') {
                    parts.add(parse());
                    if (peek() == ',') consume(',');
                }
                consume(')');
                return new CatExpression(parts);
            }
            default:
                throw new RuntimeException("Unknown function: " + name);
        }
    }
    private String parseLiteral(){
        return parseWhile(c->c != ',' && c != ')');
    }
    private String parseWhile(Predicate<Character> cond){
        StringBuilder sb = new StringBuilder();
        while (index < input.length() && cond.test(input.charAt(index))){
            sb.append(input.charAt(index++));
        }
        return sb.toString();
    }
    private char peek(){
        return input.charAt(index);
    }
    private void consume(char c){
        if (input.charAt(index) !=c){
            throw new RuntimeException("Expected '"+c+"'");

        }
        index++;
    }
}
