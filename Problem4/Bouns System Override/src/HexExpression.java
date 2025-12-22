public class HexExpression implements Expression{
    private final Expression expression;

    public HexExpression(Expression expression) {
        this.expression = expression;
    }

    @Override
    public String interpret() {
        String hex = expression.interpret();
        StringBuilder sb = new StringBuilder();

        for (int i=0; i<hex.length(); i+=2){
            sb.append((char) Integer.parseInt(hex.substring(i,i+2),16));
        }
        return sb.toString();
    }
}
