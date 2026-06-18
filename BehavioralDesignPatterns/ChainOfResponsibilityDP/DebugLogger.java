package BehavioralDesignPatterns.ChainOfResponsibilityDP;

public class DebugLogger extends Logger {
    @Override
    protected boolean canHandle(int level) {
        return LogLevel.DEBUG == level;
    }

    @Override
    protected void writeLog(String message) {
        System.out.println("[DEBUG]: " + message);
    }
}
