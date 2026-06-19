package BehavioralDesignPatterns.VisitorDP;

public interface IRoom {
    public void accept(IVisitor visitor);
    public String getName();

}
