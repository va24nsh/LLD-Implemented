package BehavioralDesignPatterns.ObserverDP.PushModel;

public class ConcreteObserver2 implements Observer {
    public void update(String newUpdate) {
        System.out.println("Update on Observer 2: " + newUpdate); // Code is not repeated it is different from Observer 1
    }
}
