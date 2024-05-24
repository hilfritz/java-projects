package com.rtz.datetimeconverter;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.concurrent.TimeUnit;

@SpringBootApplication
public class DatetimeConverterApplication {
	private static int count = 0;
	private static final Logger logger = LogManager.getLogger(DatetimeConverterApplication.class);
	public static void main(String[] args) {
		logger.fatal("START:");
		Thread counterThread = new Thread(startCounter());
		counterThread.start();


		SpringApplication.run(DatetimeConverterApplication.class, args);
		logger.fatal("END:");
	}

	public static Runnable startCounter(){
		logger.info("startCounter: START:");
		return new Runnable() {
			@Override
			public void run() {
				while (true) {
					logger.info("Count: " + count);
					count++;
					try {
						TimeUnit.SECONDS.sleep(1);
					} catch (InterruptedException e) {
						e.printStackTrace();
						logger.error(e);
					}
				}
			}
		};
	}

}
