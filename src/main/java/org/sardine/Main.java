package org.sardine;

import org.sardine.logger.Logger;
import org.sardine.logger.constant.LogLevel;
import org.sardine.logger.util.appender.ConsoleAppender;
import org.sardine.logger.util.appender.ConsoleColorAppender;
import org.sardine.logger.util.appender.FileAppender;
import org.sardine.logger.util.formatter.DefaultFormatter;
import org.sardine.logger.util.formatter.JsonFormatter;

import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        long start = System.nanoTime();
        ConsoleColorAppender appender = new ConsoleColorAppender();
        JsonFormatter formatter = new JsonFormatter();
        Logger logger = new Logger(LogLevel.INFO, appender, formatter);

        logger.debug("This is debug");
        logger.info("This is info");
        logger.warn("This is warn");
        logger.trace("This is trace");
        logger.error("This is error");
        logger.fatal("This is fatal");

        long end = System.nanoTime();
        //appender.close();
        System.out.println("Total Time "+(end-start)/1000000+"ms");
    }
}