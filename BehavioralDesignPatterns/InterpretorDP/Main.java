package BehavioralDesignPatterns.InterpretorDP;

public class Main {
    public static void main(String[] args) {
        Context context = new Context();

        AbstractExpression number1 = new NumberExpression(2);
        AbstractExpression number2 = new NumberExpression(6);

        AbstractExpression multiply = new MultiplyExpression(number1, number2);

        System.out.println(multiply.evaluate(context));

    }
}
