package BehavioralDesignPatterns.ObserverDP.PullModel;

public class ConcreteObserver1 implements Observer {
    private Observable obl;

    ConcreteObserver1(Observable obl) {
        this.obl = obl;
    }

    public void update() {
        String data = obl.getData();
        System.out.println("Update on observer 1: " + data); // Code is not repeated it is different from Observer 2
    }
}
