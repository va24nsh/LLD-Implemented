package BehavioralDesignPatterns.InterpretorDP;

public class MultiplyExpression extends AbstractExpression {
    AbstractExpression left, right;

    MultiplyExpression(AbstractExpression left, AbstractExpression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int evaluate(Context context) {
        return left.evaluate(context) * right.evaluate(context);
    }
}
