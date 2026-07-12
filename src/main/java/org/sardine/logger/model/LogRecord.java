package org.sardine.logger.model;


import org.sardine.logger.constant.LogLevel;
import org.sardine.logger.util.NanoTimeFormatter;

public class LogRecord{
    public LogLevel getLogLevel() {
        return logLevel;
    }

    public void setLogLevel(LogLevel logLevel) {
        this.logLevel = logLevel;
    }

    public String getThreadName() {
        return threadName;
    }

    public void setThreadName(String threadName) {
        this.threadName = threadName;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public long getLogTime() {
        return logTime;
    }

    public void setLogTime(long logTime) {
        this.logTime = logTime;
    }

    private String threadName;
    private LogLevel logLevel;
    private String message;
    private long logTime;

    public LogRecord(LogLevel logLevel, String message){
        this.logLevel = logLevel;
        this.logTime = System.nanoTime();
        this.message = message;
        this.threadName = Thread.currentThread().getName();
    }

    @Override
    public String toString(){
        return String.format("[%s] %s %-6s %s",threadName , NanoTimeFormatter.format(this.logTime), this.logLevel.getPrefix(), this.message);
    }

}