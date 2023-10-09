package com.rtz.chatgptcodeparser;

import org.apache.commons.io.FileUtils;
//import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.util.StringUtils;

@Service
public class FileProcessorService {
    //private static final LOGGER LOG = LoggerFactory.getLogger(FileProcessorService.class);
    //private static final List<String> excludedStrings = Arrays.asList("//", "/*", "*/", "*");
    List<String> excludedStrings = new ArrayList<>();
    private static final String OUTPUT = "codes_for_chatgpt.txt";
    private static final File outFile = new File(OUTPUT);

    @Value("${excludedstrings}")
    String excludedStringsStr;
    @Value("${folder.path}")
    private String folderPath;

    private List<String> getExcludedStrings() {
        if (!StringUtils.isEmpty(excludedStringsStr)) {
            return Arrays.asList(excludedStringsStr.split(","));
        }
        return new ArrayList<>();
    }

    public void processFolder() {
        info("start");
        excludedStrings.clear();
        excludedStrings.addAll(getExcludedStrings());
        info("start excluded lines: "+excludedStrings.toString());
        long start = System.currentTimeMillis();
        try {
            if (outFile.exists()) {
                FileUtils.delete(outFile);
            }
            if (!outFile.exists()){
                info("start: file reset - deleted");
            }
            if (outFile.createNewFile()){
                if (outFile.exists())
                    info("start: file reset successful");
            }
            File folderToProcess = new File(folderPath);
            if (!folderToProcess.exists()) {
                error("ERROR - Folder does not exist: " + folderPath);
                return;
            }
            info("start 2");
            if (!folderToProcess.isDirectory()) {
                error("ERROR - File is provided, expecting Folder : " + folderPath);
                return;
            }
            info("start 3");
            processFolder(folderToProcess);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        long end = System.currentTimeMillis();
        long executionTimeMillis = end - start;

        // Calculate minutes and seconds
        long minutes = (executionTimeMillis / 1000) / 60;
        long seconds = (executionTimeMillis / 1000) % 60;
        // Display the execution time
        info("Execution Time: " + minutes + " minutes and " + seconds + " seconds");
        info("Check file -> "+outFile.getAbsolutePath());
    }

    private void processFolder(File folder) {
        if (folder.isDirectory()) {
            for (File file : folder.listFiles()) {
                if (file.isDirectory()) {
                    processFolder(file); // Recursively process subfolders
                } else if (file.getName().endsWith(".java")) {
                    processJavaFile(file);
                } else if (file.getName().equals("pom.xml")) {
                    processPomFile(file);
                }
            }
        }else{
            //error("not directory");
        }
    }

    private void processJavaFile(File javaFile) {
        try {
            List<String> lines = Files.readAllLines(javaFile.toPath(), StandardCharsets.UTF_8);
            List<String> cleanedLines = new ArrayList<>();
            boolean previousLineEmpty = false;

            for (String line : lines) {
                // Check if the line is empty or contains only spaces
                boolean lineIsSpaces = line.trim().isEmpty();

                // Check if the line contains any excluded string
                boolean lineContainsExcluded = excludedStrings.stream().anyMatch(line::contains);

                // Skip processing if the line is empty and the previous line was also empty
                if (lineIsSpaces && previousLineEmpty) {
                    continue;
                }

                // Add the line to the cleaned content if it should not be excluded
                if (!lineContainsExcluded && !lineIsSpaces) {
                    cleanedLines.add(line);
                }

                // Remember if the current line is empty
                previousLineEmpty = lineIsSpaces;
            }

            String cleanedContent = String.join(System.lineSeparator(), cleanedLines);

            // Create a copy of the original Java file
            File cleanedJavaFile = new File(javaFile.getParentFile(), "cleaned_" + javaFile.getName());

            // Write the cleaned content to the copy
            FileUtils.writeStringToFile(cleanedJavaFile, cleanedContent, StandardCharsets.UTF_8);

            // Append the cleaned content to sources.txt
            FileUtils.writeStringToFile(outFile, cleanedContent, StandardCharsets.UTF_8, true);
            cleanedJavaFile.delete();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void processPomFile(File pomFile) {
        try {
            List<String> lines = Files.readAllLines(pomFile.toPath(), StandardCharsets.UTF_8);
            List<String> cleanedLines = new ArrayList<>();
            boolean previousLineEmpty = false;

            for (String line : lines) {
                // Check if the line is empty or contains only spaces
                boolean lineIsSpaces = line.trim().isEmpty();

                // Check if the line contains any excluded string
                boolean lineContainsExcluded = excludedStrings.stream().anyMatch(line::contains);

                // Skip processing if the line is empty and the previous line was also empty
                if (lineIsSpaces && previousLineEmpty) {
                    continue;
                }

                // Add the line to the cleaned content if it should not be excluded
                if (!lineContainsExcluded && !lineIsSpaces) {
                    cleanedLines.add(line);
                }

                // Remember if the current line is empty
                previousLineEmpty = lineIsSpaces;
            }

            String cleanedContent = String.join(System.lineSeparator(), cleanedLines);

            // Create a copy of the original pom.xml file
            File cleanedPomFile = new File(pomFile.getParentFile(), "cleaned_pom.xml");

            // Write the cleaned content to the copy
            FileUtils.writeStringToFile(cleanedPomFile, cleanedContent, StandardCharsets.UTF_8);

            // Append the cleaned content to sources.txt
            FileUtils.writeStringToFile(outFile, cleanedContent, StandardCharsets.UTF_8, true);
            cleanedPomFile.delete();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void info(String str){
        System.out.println("[INFO] "+str);
    }

    public void error(String str){
        System.out.println("[ERROR] "+str);
    }
}
