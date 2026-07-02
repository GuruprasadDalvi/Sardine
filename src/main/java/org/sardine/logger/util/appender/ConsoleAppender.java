package org.sardine.logger.util.appender;

import java.io.OutputStream;
import java.io.PrintStream;

public class ConsoleAppender implements IAppender{
    PrintStream printStream;

    public ConsoleAppender(){
        this.printStream = new PrintStream(System.out);
    }

    @Override
    public void append(Object data) {
        printStream.println(data.toString());
    }
}
