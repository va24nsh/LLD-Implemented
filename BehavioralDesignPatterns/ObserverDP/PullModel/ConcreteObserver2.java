package BehavioralDesignPatterns.ObserverDP.PullModel;

public class ConcreteObserver2 implements Observer {
    private Observable obl;

    ConcreteObserver2(Observable obl) {
        this.obl = obl;
    }

    public void update() {
        String data = obl.getData();
        System.out.println("Update on Observer 2: " + data); // Code is not repeated it is different from Observer 1
    }
}
