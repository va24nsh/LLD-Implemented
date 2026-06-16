package BehavioralDesignPatterns.ObserverDP.PushModel;

public class ConcreteObserver1 implements Observer {
    public void update(String newUpdate) {
        System.out.println("Update on observer 1: " + newUpdate); // Code is not repeated it is different from Observer 2
    }
}
