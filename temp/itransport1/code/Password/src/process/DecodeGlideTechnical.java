package process;

import java.io.FileReader;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.autoconfigure.jms.activemq.ActiveMQAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import com.opencsv.CSVReader;

@SpringBootApplication(exclude = ActiveMQAutoConfiguration.class)
@ComponentScan({ "process" })
@EnableJpaRepositories("process")
@EntityScan("process")
public class DecodeGlideTechnical {

	public static void main(String[] args) {
		SpringApplication.run(DecodeGlideTechnical.class, args);
		DecodeGlideTechnical technical = new DecodeGlideTechnical();
		//technical.run();
	}

	

	public static Timestamp now() {
		return new Timestamp(System.currentTimeMillis());
	}


}
