import Enums.LogLevel;
import Strategy.ConsoleAppender;
import Strategy.FileAppender;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class LoggingFrameWorkDemo {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("\nLogging Framework\n");

        Logger logger = Logger.getInstance();
        logger.setLevel(LogLevel.INFO);
        logger.addAppender(new ConsoleAppender());
        logger.addAppender(new FileAppender("sample_file.txt"));

        logger.debug("Debug message");
        logger.info("Info message");
        logger.critical("Critical message");



    }
}