package BehavioralDesignPatterns.ObserverDP.PullModel;

public interface Observable {
    public void add(Observer ob);

    public void remove(Observer ob);

    public String getData();

    public void notifyObservers();
}
