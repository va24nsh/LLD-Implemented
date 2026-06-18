package BehavioralDesignPatterns.ChainOfResponsibilityDP;

public class InfoLogger extends Logger {
    @Override
    protected boolean canHandle(int level) {
        return LogLevel.INFO == level;
    }
    @Override
    protected void writeLog(String message) {
        System.out.println("[INFO]: " + message);
    }
}
