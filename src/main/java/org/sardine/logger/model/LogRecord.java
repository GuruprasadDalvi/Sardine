package org.sardine.logger.model;


import org.sardine.logger.constant.LogLevel;
import org.sardine.logger.util.NanoTimeFormatter;

public class LogRecord{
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