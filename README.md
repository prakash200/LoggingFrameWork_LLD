# Logging Framework (Java)

Small Java repository demonstrating a **configurable, extensible logging framework** with log-level filtering and pluggable output destinations (console/file today; easy to add DB or others).

This is a small, extensible **logging framework** implemented in Java.

It supports:

* **Multiple log levels** (currently: `DEBUG`, `INFO`, `WARNING`, `CRITICAL`, `FATAL`)
* Logging messages with **timestamp + log level + message**
* Writing logs to multiple **destinations** (via pluggable *appenders*):
  * Console
  * File
  * (Database appender can be added by implementing the same interface)
* Configuring a **minimum log level** so that only messages at-or-above that level are logged
* Easy extension for new output destinations and (with a small change) new log levels in the future

---

## Project structure

Key classes:

* `src/Logger.java` – Singleton logger facade. Holds configured log level and list of appenders.
* `src/Entities/LogMessage.java` – Immutable log event containing timestamp, level, and message.
* `src/Enums/LogLevel.java` – Enum representing log levels and their ordering.
* `src/Strategy/Appender.java` – Strategy interface for output destinations.
* `src/Strategy/ConsoleAppender.java` – Writes formatted logs to stdout.
* `src/Strategy/FileAppender.java` – Appends formatted logs to a file.
* `src/LoggingFrameWorkDemo.java` – Example usage.

---

## Log format

Formatting is done in `Entities/LogMessage.format()`:

```text
yyyy-MM-dd HH:mm:ss [LEVEL] message
```

Example:

```text
2026-04-28 21:23:41 [INFO] Info message
```

---

## Supported log levels

Current levels are defined in `src/Enums/LogLevel.java`:

```java
DEBUG(1), INFO(2), WARNING(3), CRITICAL(4), FATAL(5);
```

The framework uses a **threshold** rule:

> If the message level is greater than or equal to the configured logger level, it will be logged.

This logic is implemented by:

* `LogLevel.isGreaterThan(LogLevel configuredLevel)`
* `Logger.log(...)` which checks the threshold before dispatching to appenders

---

## Basic usage

See `src/LoggingFrameWorkDemo.java`.

```java
import Enums.LogLevel;
import Strategy.ConsoleAppender;
import Strategy.FileAppender;

public class LoggingFrameWorkDemo {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();

        // Configure minimum level (threshold)
        logger.setLevel(LogLevel.INFO);

        // Configure destinations (appenders)
        logger.addAppender(new ConsoleAppender());
        logger.addAppender(new FileAppender("sample_file.txt"));

        // Log messages
        logger.debug("Debug message (won't be logged when level is INFO)");
        logger.info("Info message");
        logger.critical("Critical message");
    }
}
```

### What gets logged?

If you set:

```java
logger.setLevel(LogLevel.INFO);
```

Then the following are logged:

* `INFO`, `WARNING`, `CRITICAL`, `FATAL`

And the following are **not** logged:

* `DEBUG`

---

## Output destinations (appenders)

All outputs implement:

```java
package Strategy;

import Entities.LogMessage;

public interface Appender {
    void append(LogMessage message);
}
```

The `Logger` can have **multiple appenders**, and it will dispatch each eligible `LogMessage` to all configured appenders.

### ConsoleAppender

`ConsoleAppender` prints to standard output:

```java
logger.addAppender(new ConsoleAppender());
```

### FileAppender

`FileAppender` appends logs to a file path:

```java
logger.addAppender(new FileAppender("sample_file.txt"));
```

---

## Extending the framework

### 1) Add a new destination (e.g., DatabaseAppender)

To add a new output destination, create a new class implementing `Strategy.Appender`.

Example skeleton:

```java
package Strategy;

import Entities.LogMessage;

public class DatabaseAppender implements Appender {
    // Add DB connection / DAO / client here

    @Override
    public void append(LogMessage message) {
        // Persist message.getDateTime(), message.getLevel(), message.getMessage()
        // or message.format(), depending on your schema/design.
    }
}
```

Then register it:

```java
logger.addAppender(new DatabaseAppender());
```

### 2) Add a new log level

Right now log levels are an `enum` (`Enums.LogLevel`).

To add a new level:

1. Add it to `LogLevel` with a numeric priority.
2. (Optional) Add a convenience method in `Logger` similar to `debug/info/warning/...`.

Example:

```java
// In LogLevel enum
TRACE(0), DEBUG(1), INFO(2), WARNING(3), CRITICAL(4), FATAL(5);
```

> Note: If you want *runtime-pluggable* levels (without changing the enum), you can refactor `LogLevel` into a class or interface and keep a registry. This project keeps it simple with an enum, but the appender-based output design is already fully extensible.

---

## How to run

From the project root:

```bash
# Compile
javac -d out $(find src -name "*.java")

# Run demo
java -cp out LoggingFrameWorkDemo
```

Logs should appear:

* In the console
* In `sample_file.txt` (when `FileAppender` is enabled)
