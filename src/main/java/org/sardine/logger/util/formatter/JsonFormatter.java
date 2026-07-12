package org.sardine.logger.util.formatter;

import org.sardine.logger.model.LogRecord;
import org.sardine.logger.util.NanoTimeFormatter;

public class JsonFormatter implements IFormatter{

    @Override
    public String format(LogRecord record) {
        return String.format("{\"timestamp\":\"%s\",\"level\":\"%s\",\"message\":\"%s\",\"thread\":\"%s\"}",
                NanoTimeFormatter.format(record.getLogTime()),
                record.getLogLevel().getPrefix(),
                record.getMessage(),
                record.getThreadName());
    }
}
