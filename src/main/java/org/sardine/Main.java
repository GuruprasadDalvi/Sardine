package org.sardine;

import org.sardine.logger.Logger;
import org.sardine.logger.constant.LogLevel;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        long start = System.nanoTime();
        Logger logger = new Logger(LogLevel.INFO);

        logger.debug("This is debug");
        logger.info("This is info");
        logger.warn("This is warn");
        logger.trace("This is trace");
        logger.error("This is error");
        logger.fatal("This is fatal");

        long end = System.nanoTime();
        System.out.println("Total Time "+(end-start)/1000000+"ms");
    }
}