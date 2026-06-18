package BehavioralDesignPatterns.ChainOfResponsibilityDP;

public class Main {
    public static void main(String[] args) {
        Logger info = new InfoLogger();
        Logger debug = new DebugLogger();
        Logger error = new ErrorLogger();

        info.setNextLogger(debug);
        debug.setNextLogger(error);

        info.logMessage(LogLevel.INFO, "This is just an information");
        info.logMessage(LogLevel.DEBUG, "This is to be debugged");
        info.logMessage(LogLevel.ERROR, "This is an error");
    }
}
