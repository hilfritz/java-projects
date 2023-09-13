package com.rtz.timestampreader;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class TimestampreaderApplication implements CommandLineRunner {
	LogDate date = new LogDate();
	ApplicationProperty applicationProperty;
	public TimestampreaderApplication(){

	}

	@Autowired
	public TimestampreaderApplication(ApplicationProperty myComponent) {
		this.applicationProperty = myComponent;
	}

	public static void main(String[] args) {
		SpringApplication.run(TimestampreaderApplication.class, args);
	}


	@Override
	public void run(String... args) throws Exception {
		String inputTimestampStr = applicationProperty.getInputTimestamp()+"";
		System.out.println("[property-file] input_timestamp:"+inputTimestampStr);
		if (inputTimestampStr!=null){
			try {
				//Long l = Long.getLong(inputTimestampStr);
				String dateStr = date.getTimeStamp(applicationProperty.getInputTimestamp());
				System.out.println("[INFO] input_timestamp :"+inputTimestampStr);
				System.out.println("[INFO] READABLE input_timestamp  :"+dateStr);
			}catch (Exception e){
				System.out.println("[ERROR] input_timestamp property file value error");
				e.printStackTrace();
			}

		}else{
			System.out.println("[ERROR] input_timestamp property file error");
		}
	}
}
