import java.util.List;

public class CatExpression implements Expression{
    private final List<Expression> expressions;

    public CatExpression(List<Expression> expressions) {
        this.expressions = expressions;
    }


    @Override
    public String interpret() {
        StringBuilder sb = new StringBuilder();
        for (Expression e: expressions){
            sb.append(e.interpret());
        }
        return sb.toString();
    }
}
