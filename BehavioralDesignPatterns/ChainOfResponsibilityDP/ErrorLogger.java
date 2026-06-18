package BehavioralDesignPatterns.ChainOfResponsibilityDP;

public class ErrorLogger extends Logger {
    @Override
    protected boolean canHandle(int level) {
        return LogLevel.ERROR == level;
    }

    @Override
    protected void writeLog(String message) {
        System.out.println("[ERROR]: " + message);
    }
}
