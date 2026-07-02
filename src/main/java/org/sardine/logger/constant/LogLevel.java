package org.sardine.logger.constant;

public enum LogLevel {

    TRACE(0, "TRACE"),
    DEBUG(1, "DEBUG"),
    INFO(2, "INFO"),
    WARN(3, "WARN"),
    ERROR(4, "ERROR"),
    FETAL(5, "FETAL");

    private final int val;
    private final String prefix;

    private LogLevel(int val, String prefix){
        this.val = val;
        this.prefix = prefix;
    }
    public int getVal(){
        return  this.val;
    }
    public String getPrefix(){
        return this.prefix;
    }

}
