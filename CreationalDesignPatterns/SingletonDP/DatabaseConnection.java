package CreationalDesignPatterns.SingletonDP;

public class DatabaseConnection {
    private static DatabaseConnection connection;

    DatabaseConnection() {}

    public static DatabaseConnection getInstance() {
        if(connection == null) {
            System.out.println("Creating new instance.");
            connection = new DatabaseConnection();
        }
        return connection;
    }
}
