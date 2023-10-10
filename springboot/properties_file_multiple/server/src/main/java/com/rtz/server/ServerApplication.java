package com.rtz.server;

import com.rtz.server.config.AppConfig;
import com.rtz.server.config.BrokerConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ServerApplication implements CommandLineRunner {
	private final Logger log = LoggerFactory.getLogger(ServerApplication.class);
	@Autowired
	BrokerConfig brokerConfig;
	@Autowired
	AppConfig appConfig;

	public ServerApplication() {
	}

	public ServerApplication(BrokerConfig brokerConfig) {
		this.brokerConfig = brokerConfig;
	}
	public ServerApplication(AppConfig appConfig) {
		this.appConfig = appConfig;
	}

	public static void main(String[] args) {
		SpringApplication.run(ServerApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		log.info("[init] property: START ");
		log.info(appConfig.toString());
		log.info(brokerConfig.toString());

		log.info("[init] property: END ");
	}
}
