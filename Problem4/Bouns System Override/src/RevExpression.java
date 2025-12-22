public class RevExpression implements Expression{
    private final Expression expression;

    public RevExpression(Expression expression) {
        this.expression = expression;
    }

    @Override
    public String interpret() {
        return new StringBuilder(expression.interpret()).reverse().toString();
    }
}
