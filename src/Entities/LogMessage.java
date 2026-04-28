package Entities;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import Enums.LogLevel;

public class LogMessage {

    private final String message;
    private final LocalDateTime dateTime;
    private final LogLevel level;

    public LogMessage(String message, LogLevel level){
        this.message = message;
        this.dateTime = LocalDateTime.now();
        this.level = level;
    }

    public String format(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return dateTime.format(formatter) + " [" + level.name() + "] " + message;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public LogLevel getLevel() {
        return level;
    }
}
