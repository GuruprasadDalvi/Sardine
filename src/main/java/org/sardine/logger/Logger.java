package org.sardine.logger;

import org.sardine.logger.constant.LogLevel;
import org.sardine.logger.util.appender.ConsoleAppender;
import org.sardine.logger.util.appender.IAppender;

import org.sardine.logger.model.LogRecord;

public class Logger {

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

    public void fatal(String str){
        if(this.logLevel.getVal()<=LogLevel.FATAL.getVal())
            appender.append(new LogRecord(LogLevel.FATAL,str));
    }



}
