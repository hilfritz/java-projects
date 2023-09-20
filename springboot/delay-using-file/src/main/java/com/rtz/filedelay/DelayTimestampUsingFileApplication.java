package com.rtz.filedelay;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Date;

@SpringBootApplication
public class DelayTimestampUsingFileApplication implements CommandLineRunner {

	//LastRunChecker lastRunChecker = new LastRunChecker(480);
	public static void main(String[] args) {
		SpringApplication.run(DelayTimestampUsingFileApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		LastRunChecker lastRunChecker = LastRunChecker.getInstanceSec(10);
		//LastRunChecker lastRunChecker = LastRunChecker.getInstanceMilli(1400);
		Date now = new Date();
		Date lastRunDate = lastRunChecker.getLastRunDate();
		log("[LAST RUN DATE] "+lastRunChecker.convertDateToString(lastRunDate));
		log("[NOW] "+lastRunChecker.convertDateToString(now));
		if (lastRunChecker.isPastDelay(now, lastRunDate)){
			log("[IF][ELSE] WAIT IS DONE");
			lastRunChecker.updateLastUpdateTimestamp(now);
		}else{
			log("[IF] IN PROGRESS");
		}

	}

	void log(String str){
		System.out.println(str);
	}
}
