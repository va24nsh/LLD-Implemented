package BehavioralDesignPatterns.NullObjectDP;

public class NullEmployee implements Employee {
    @Override
    public boolean isNull() {
        return true;
    }

    @Override
    public void getEmployee() {
        System.out.println("Invalid operation accessing object null");
    }
}
