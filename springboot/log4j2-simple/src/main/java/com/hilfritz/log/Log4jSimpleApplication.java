package com.hilfritz.log;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@SpringBootApplication
public class Log4jSimpleApplication {
	private static final Logger logger = LogManager.getLogger(Log4jSimpleApplication.class);


	public static void main(String[] args) {
		logger.info("STARTING UP....");
		SpringApplication.run(Log4jSimpleApplication.class, args);

		// Your application code here
		logger.debug("This is a debug message");
		logger.info("This is an info message");
		logger.error("This is an error message");
		logger.warn("This is an error message");
		logger.info(getBigFileSizeContents());
	}

	public static String getBigFileSizeContents(){
		//OPEN THE FILE
		Path path = getPathofBigFileSize();
		String fileContent="";
		try {

			byte[] content = Files.readAllBytes(path);
			fileContent = new String(content);
			//System.out.println(fileContent);
		} catch (IOException e) {
			logger.error("Error reading file: " + e.getMessage());
		}
		return fileContent;
	}
	public static Path getPathofBigFileSize(){
		Path currentPath = Paths.get(System.getProperty("user.dir"));
		logger.info("Current working directory: " + currentPath.toString());
		String hugeFilePath = "config/testfile.txt";
		Path resolvedHugeFilePath = currentPath.resolve(hugeFilePath);
		logger.info("resolvedPath: "+resolvedHugeFilePath);
		return resolvedHugeFilePath;
	}

}
