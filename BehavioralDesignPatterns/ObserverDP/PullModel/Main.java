package BehavioralDesignPatterns.ObserverDP.PullModel;

public class Main {
    public static void main(String[] args) {

        // Create the observable 1
        Observable obl1 = new ConcreteObservable1();
        // Create the observable 2
        Observable obl2 = new ConcreteObservable2();

        // Create the observers - 
        // 1 observers both observables
        // 2 observers only 1st observable
        Observer ob1 = new ConcreteObserver1(obl1);
        Observer ob2 = new ConcreteObserver2(obl1);
        Observer ob3 = new ConcreteObserver1(obl2);

        // Add the observers 1 and 2 in the observers list of observable
        obl1.add(ob1);
        obl1.add(ob2);
        obl2.add(ob3);

        System.out.println("Sending updates through observable 1...");
        obl1.notifyObservers();
        obl1.notifyObservers();

        System.out.println("Sending updates through observable 2...");
        obl2.notifyObservers();
    }
}
