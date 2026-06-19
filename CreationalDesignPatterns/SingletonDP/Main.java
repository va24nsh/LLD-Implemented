package CreationalDesignPatterns.SingletonDP;

public class Main {
    public static void main(String[] args) {
        DatabaseConnection connection1 = DatabaseConnection.getInstance();
        DatabaseConnection connection2 = DatabaseConnection.getInstance();
        DatabaseConnection connection3 = DatabaseConnection.getInstance();
        DatabaseConnection connection4 = DatabaseConnection.getInstance();
        DatabaseConnection connection5 = DatabaseConnection.getInstance();
    }
}
