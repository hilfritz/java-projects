package com.hilfritz.log;

import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.text.SimpleDateFormat;
import java.util.Date;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class AppStartupTimestampUtil implements ApplicationRunner {

    @Value("${timestamp.file}") //corresponds to the application.properties
    private String timestampFile;

    private String timestamp;

    @PostConstruct
    public void init() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        timestamp = sdf.format(new Date());
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        saveTimestampToFile();
    }

    private void saveTimestampToFile() {
        //try (FileWriter writer = new FileWriter(timestampFile)) {
        //    writer.write("Startup Timestamp: " + timestamp);
        //} catch (IOException e) {
        //    e.printStackTrace();
        //}
        String contentToAppend = "Startup Timestamp: " + timestamp;

        try (RandomAccessFile file = new RandomAccessFile(timestampFile, "rw")) {
            file.seek(file.length()); // Move the file pointer to the end of the file
            file.writeBytes(contentToAppend + System.lineSeparator()); // Append the content with a new line
            //System.out.println("Content appended to the file.");

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}