public class RepExpression implements Expression{
    private final int times;
    private final Expression expression;

    public RepExpression(int times, Expression expression) {
        this.times = times;
        this.expression = expression;
    }

    @Override
    public String interpret() {
        return expression.interpret().repeat(times);
    }
}
