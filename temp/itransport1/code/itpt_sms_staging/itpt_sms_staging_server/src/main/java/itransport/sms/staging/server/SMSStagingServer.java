package itransport.sms.staging.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SMSStagingServer 
{
    public static void main( String[] args )
    {
        SpringApplication.run(SMSStagingServer.class, args);
    }
}
