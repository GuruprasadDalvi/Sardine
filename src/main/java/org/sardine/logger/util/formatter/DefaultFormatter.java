package org.sardine.logger.util.formatter;

import org.sardine.logger.model.LogRecord;

public class DefaultFormatter implements IFormatter{
    @Override
    public String format(LogRecord record) {
        return record.toString();
    }
}
