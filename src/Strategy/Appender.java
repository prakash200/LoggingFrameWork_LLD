package Strategy;

import Entities.LogMessage;

public interface Appender {

    void append(LogMessage message);
}
