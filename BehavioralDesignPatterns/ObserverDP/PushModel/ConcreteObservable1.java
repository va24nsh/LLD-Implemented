package BehavioralDesignPatterns.ObserverDP.PushModel;

import java.util.ArrayList;
import java.util.List;

public class ConcreteObservable1 implements Observable {
    private List<Observer> observers;

    ConcreteObservable1() {
        observers = new ArrayList<>();
    }
    
    public void add(Observer ob) {
        System.out.println("Adding an observer to observable 1");
        observers.add(ob);
    }

    public void remove(Observer ob) {
        if (observers.remove(ob)) {
            System.out.println("Removing an observer to observable 1");
        }
    }

    public void notifyObservers(String newUpdate) {
        // Future : Iterate over a list snapshot to prevent runtime unexpected behavior
        for(Observer ob: observers) {
            ob.update(newUpdate);
        }
    }
    
}
