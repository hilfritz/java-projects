package com.fritz.vert;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class TextFileHandler {

    private File file;

    public TextFileHandler(String filePath) {
        this.file = new File(filePath);
    }

    public void createFileIfNotExists() throws IOException {
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    public void appendToFile(String textToAppend){
        try {
            if (!file.exists()) {
                throw new IOException("File does not exist. Please create the file first.");
            }

            try (FileWriter writer = new FileWriter(file, true)) {
                writer.write(textToAppend);
                writer.write(System.lineSeparator()); // Add a newline after each append
            }
        }catch (Exception e){
            e.printStackTrace();
        }

    }

    public void deleteFile() {
        if (file.exists()) {
            file.delete();
        }
    }
}
