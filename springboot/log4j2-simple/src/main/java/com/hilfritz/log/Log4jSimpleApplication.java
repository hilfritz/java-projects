package com.hilfritz.log;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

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
	}

}
