package Strategy;

import Entities.LogMessage;

import java.io.FileWriter;
import java.io.IOException;

public class FileAppender implements Appender{

    private final String filePath;

    public FileAppender(String filePath){
        this.filePath = filePath;
    }

    @Override
    public void append(LogMessage message) {
        try(FileWriter writer = new FileWriter(filePath, true)){
            writer.write(message.format()+"\n");
        } catch (Exception e) {
            System.out.println("Error while writing logs to file "+ e.getMessage());
        }



    }

    public String getFilePath() {
        return filePath;
    }
}
