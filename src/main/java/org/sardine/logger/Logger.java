package org.sardine.logger;

import org.sardine.logger.constant.LogLevel;
import org.sardine.logger.util.NanoTimeFormatter;
import org.sardine.logger.util.appender.ConsoleAppender;
import org.sardine.logger.util.appender.IAppender;

import java.io.PrintStream;
import java.util.logging.LogRecord;

public class Logger {


    private final String INFO_PREFIX = "INFO:    ";
    private final String DBUG_PREFIX = "DBUG:    ";
    private final String WARN_PREFIX = "WARN:    ";
    private final String TRACE_PREFIX = "TRACE:    ";
    private final String ERROR_PREFIX = "ERROR:    ";

    private LogLevel logLevel;

    private IAppender appender;


    public Logger (LogLevel logLevel){
        this.logLevel = logLevel;
        this.appender = new ConsoleAppender();
    }

    public Logger (LogLevel logLevel, IAppender appender){
        this.logLevel = logLevel;
        this.appender = appender;
    }

    public void info(String str){
        if(this.logLevel.getVal()<=LogLevel.INFO.getVal())
            appender.append(new LogRecord(LogLevel.INFO,str));
    }

    public void debug(String str){
        if(this.logLevel.getVal()<=LogLevel.DEBUG.getVal())
            appender.append(new LogRecord(LogLevel.DEBUG,str));
    }
    public void warn(String str){
        if(this.logLevel.getVal()<=LogLevel.WARN.getVal())
            appender.append(new LogRecord(LogLevel.WARN,str));
    }
    public void trace(String str){
        if(this.logLevel.getVal()<=LogLevel.TRACE.getVal())
            appender.append(new LogRecord(LogLevel.TRACE,str));
    }
    public void error(String str){
        if(this.logLevel.getVal()<=LogLevel.ERROR.getVal())
            appender.append(new LogRecord(LogLevel.ERROR,str));
    }


    class LogRecord{
        private int lineNumber;
        private String threadName;
        private LogLevel logLevel;
        private String message;
        private String className;
        private long logTime;

        public LogRecord(LogLevel logLevel, String message){
            this.logLevel = logLevel;
            this.logTime = System.nanoTime();
            this.message = message;
        }

        @Override
        public String toString(){
            return String.format("[%s] %-6s %s",NanoTimeFormatter.format(this.logTime), this.logLevel.getPrefix(), this.message);
        }

    }

}
