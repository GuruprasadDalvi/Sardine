package org.sardine.logger.util.appender;

import org.sardine.logger.model.LogRecord;

public interface IAppender {
    public void append(String data, LogRecord record);
}
