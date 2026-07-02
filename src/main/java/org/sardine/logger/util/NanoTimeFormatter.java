package org.sardine.logger.util;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class NanoTimeFormatter {

    private static final long ANCHOR_NANO = System.nanoTime();
    private static final Instant ANCHOR_INSTANT = Instant.now();

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter
            .ofPattern("yyyy-MM-dd HH:mm:ss.SSS")
            .withZone(ZoneId.systemDefault());

    public static String format(long logNanoTime) {
        long elapsedNs = logNanoTime - ANCHOR_NANO;
        Instant logInstant = ANCHOR_INSTANT.plusNanos(elapsedNs);
        return FORMATTER.format(logInstant);
    }
}