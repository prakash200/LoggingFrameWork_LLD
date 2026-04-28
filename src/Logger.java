import Entities.LogMessage;
import Enums.LogLevel;
import Strategy.Appender;

import java.util.ArrayList;
import java.util.List;

public class Logger {
    private static Logger loggerInstance;
    private final List<Appender> appenders;
    private LogLevel level;

    private Logger(){
        this.appenders = new ArrayList<>();
    }


    public static Logger getInstance(){
        if (loggerInstance == null){
            loggerInstance = new Logger();
        }

        return loggerInstance;
    }

    public void log(LogLevel currentLogLevel, String message){
        if (currentLogLevel.isGreaterThan(level)){
            LogMessage logMessage = new LogMessage(message, currentLogLevel);
            for (Appender appender: appenders){
                appender.append(logMessage);
            }
        }
    }

    public void debug(String message){
        log(LogLevel.DEBUG, message);
    }

    public void info(String message){
        log(LogLevel.INFO, message);
    }

    public void warning(String message){
        log(LogLevel.WARNING, message);
    }
    public void critical(String message){
        log(LogLevel.CRITICAL, message);
    }
    public void fatal(String message){
        log(LogLevel.FATAL, message);
    }

    public void setLevel(LogLevel level) {
        this.level = level;
    }

    public void addAppender(Appender appender){
        appenders.add(appender);
    }



}
