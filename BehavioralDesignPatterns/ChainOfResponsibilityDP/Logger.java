package BehavioralDesignPatterns.ChainOfResponsibilityDP;

public abstract class Logger {
    Logger nextLogger;

    public void setNextLogger(Logger nextLogger) {
        this.nextLogger = nextLogger;
    }

    public void logMessage(int level, String message) {
        if(canHandle(level)) {
            writeLog(message);
        } else {
            if(nextLogger != null) {
                nextLogger.logMessage(level, message);
            }
        }
    }

    protected abstract boolean canHandle(int level);
    protected abstract void writeLog(String message);
}
