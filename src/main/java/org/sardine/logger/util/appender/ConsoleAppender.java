package org.sardine.logger.util.appender;

import org.sardine.logger.model.LogRecord;

import java.io.PrintStream;

public class ConsoleAppender implements IAppender{
    PrintStream printStream;

    public ConsoleAppender(){
        this.printStream = new PrintStream(System.out);
    }

    @Override
    public void append(String data, LogRecord record) {
        printStream.println(data);
    }
}
