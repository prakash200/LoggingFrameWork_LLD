package Strategy;

import Entities.LogMessage;

public class ConsoleAppender implements Appender{
    @Override
    public void append(LogMessage logMessage) {
        System.out.println(logMessage.format());
    }
}
