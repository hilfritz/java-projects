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

		LastRunChecker lastRunChecker = new LastRunChecker(15, "yyyy-MM-dd HH:mm:ss", "C:\\temp\\Database Scripts\\temp\\lrc.txt");
		while(true) {
			Thread.sleep(1000);
			//LastRunChecker lastRunChecker = LastRunChecker.getInstanceSec(10);

			Date now = new Date();
			Date lastRunDate = lastRunChecker.getLastRunDate();
			//log("[LAST-RUN-DATE] " + lastRunChecker.convertDateToString(lastRunDate) +" "+"[NOW] " + lastRunChecker.convertDateToString(now));
			//log("[NOW] " + lastRunChecker.convertDateToString(now));
			if (lastRunChecker.isPastDelay(now, lastRunDate)) {
				log("LAST-RUN-DATE=" + lastRunChecker.convertDateToString(lastRunDate) +" "+" NOW=" + lastRunChecker.convertDateToString(now)+" => DONE" );
				//log("[IF][ELSE] WAIT IS DONE");
				lastRunChecker.updateLastUpdateTimestamp(now);
			} else {
				log("LAST-RUN-DATE=" + lastRunChecker.convertDateToString(lastRunDate) +" "+" NOW=" + lastRunChecker.convertDateToString(now)+" => WAITING DELAY");
			}
		}

	}

	void log(String str){
		System.out.println(str);
	}
}
