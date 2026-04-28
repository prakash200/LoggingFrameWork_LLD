package Enums;

public enum LogLevel {

    DEBUG(1), INFO(2), WARNING(3), CRITICAL(4), FATAL(5) ;

    private final int level;

    LogLevel(int level) {
        this.level = level;
    }

    public boolean isGreaterThan(LogLevel level){
        return this.level>= level.level;
    }



    }
