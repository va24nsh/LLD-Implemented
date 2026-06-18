package BehavioralDesignPatterns.NullObjectDP;

public class RealEmployee implements Employee {
    String name;
    int age;
    
    RealEmployee(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public void getEmployee() {
        System.out.println("Name: " + this.name + " of age - " + this.age);
    }

    @Override
    public boolean isNull() {
        return false;
    }
}
