package org.sardine.logger.util.appender;

import org.sardine.logger.constant.LogLevel;
import org.sardine.logger.model.LogRecord;

import java.io.PrintStream;

public class ConsoleColorAppender implements IAppender {

    private final PrintStream printStream;

    public static final String RESET  = "\u001B[0m";
    public static final String GREY   = "\u001B[37m";
    public static final String BLUE   = "\u001B[34m";
    public static final String GREEN  = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String RED    = "\u001B[31m";
    public static final String PURPLE = "\u001B[35m";

    public ConsoleColorAppender() {
        this.printStream = new PrintStream(System.out);
    }

    @Override
    public void append(String data, LogRecord record) {
        String color = switch (record.getLogLevel()) {
            case TRACE -> GREY;
            case DEBUG -> BLUE;
            case INFO  -> GREEN;
            case WARN  -> YELLOW;
            case ERROR -> RED;
            case FATAL -> PURPLE;
        };
        printStream.println(color + data + RESET);
    }
}
