public class LiteralExpression implements Expression{
    private final String value;

    public LiteralExpression(String value){
        this.value=value;
    }

    @Override
    public String interpret() {
        return value;
    }
}
