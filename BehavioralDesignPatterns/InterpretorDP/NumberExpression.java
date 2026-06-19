package BehavioralDesignPatterns.InterpretorDP;

public class NumberExpression extends AbstractExpression {
    private int number;

    NumberExpression(int number) {
        this.number = number;
    }

    @Override
    public int evaluate(Context context) {
        return this.number;
    }
}
