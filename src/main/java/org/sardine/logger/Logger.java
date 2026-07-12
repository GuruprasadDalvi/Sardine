package org.sardine.logger;

import org.sardine.logger.constant.LogLevel;
import org.sardine.logger.util.appender.ConsoleAppender;
import org.sardine.logger.util.appender.IAppender;

import org.sardine.logger.model.LogRecord;
import org.sardine.logger.util.formatter.DefaultFormatter;
import org.sardine.logger.util.formatter.IFormatter;

public class Logger {

    private final LogLevel logLevel;

    private final IAppender appender;

    private final IFormatter formatter;


    public Logger (LogLevel logLevel){
        this.logLevel = logLevel;
        this.appender = new ConsoleAppender();
        this.formatter = new DefaultFormatter();
    }

    public Logger (LogLevel logLevel, IAppender appender){
        this.logLevel = logLevel;
        this.appender = appender;
        this.formatter = new DefaultFormatter();
    }

    public Logger (LogLevel logLevel, IAppender appender, IFormatter formatter){
        this.logLevel = logLevel;
        this.appender = appender;
        this.formatter = formatter;
    }

    public void info(String str){
        if(this.logLevel.getVal()<=LogLevel.INFO.getVal())
            appender.append(formatter.format(new LogRecord(LogLevel.INFO,str)));
    }

    public void debug(String str){
        if(this.logLevel.getVal()<=LogLevel.DEBUG.getVal())
            appender.append(formatter.format(new LogRecord(LogLevel.DEBUG,str)));
    }
    public void warn(String str){
        if(this.logLevel.getVal()<=LogLevel.WARN.getVal())
            appender.append(formatter.format(new LogRecord(LogLevel.WARN,str)));
    }
    public void trace(String str){
        if(this.logLevel.getVal()<=LogLevel.TRACE.getVal())
            appender.append(formatter.format(new LogRecord(LogLevel.TRACE,str)));
    }
    public void error(String str){
        if(this.logLevel.getVal()<=LogLevel.ERROR.getVal())
            appender.append(formatter.format(new LogRecord(LogLevel.ERROR,str)));
    }

    public void fatal(String str){
        if(this.logLevel.getVal()<=LogLevel.FATAL.getVal())
            appender.append(formatter.format(new LogRecord(LogLevel.FATAL,str)));
    }



}
