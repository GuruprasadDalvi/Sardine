package org.sardine.logger.util.formatter;

import org.sardine.logger.model.LogRecord;

public interface IFormatter {
    String format(LogRecord record);
}
