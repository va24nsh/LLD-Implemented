package BehavioralDesignPatterns.ObserverDP.PushModel;

public interface Observable {
    public void add(Observer ob);
    public void remove(Observer ob);
    public void notifyObservers(String newUpdate);
}
