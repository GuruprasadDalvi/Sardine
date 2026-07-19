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

    public Logger(LogLevel logLevel) {
        this.logLevel = logLevel;
        this.appender = new ConsoleAppender();
        this.formatter = new DefaultFormatter();
    }

    public Logger(LogLevel logLevel, IAppender appender) {
        this.logLevel = logLevel;
        this.appender = appender;
        this.formatter = new DefaultFormatter();
    }

    public Logger(LogLevel logLevel, IAppender appender, IFormatter formatter) {
        this.logLevel = logLevel;
        this.appender = appender;
        this.formatter = formatter;
    }


    public void log(LogLevel level, String message) {
        if (this.logLevel.getVal() <= level.getVal()) {
            LogRecord record = new LogRecord(level, message);
            appender.append(formatter.format(record), record);
        }
    }


    public void trace(String message) { log(LogLevel.TRACE, message); }
    public void debug(String message) { log(LogLevel.DEBUG, message); }
    public void info(String message)  { log(LogLevel.INFO,  message); }
    public void warn(String message)  { log(LogLevel.WARN,  message); }
    public void error(String message) { log(LogLevel.ERROR, message); }
    public void fatal(String message) { log(LogLevel.FATAL, message); }
}
