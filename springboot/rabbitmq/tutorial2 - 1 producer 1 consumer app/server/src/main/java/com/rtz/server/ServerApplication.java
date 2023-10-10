package com.rtz.server;

import com.rtz.server.config.AppProperties;
import com.rtz.server.config.BrokerProperties;
import com.rtz.server.mq.RabbitMq;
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
	BrokerProperties brokerProperties;
	@Autowired
	AppProperties appProperties;

	@Autowired
	RabbitMq rabbitMq;

	public ServerApplication() {
	}

	public static void main(String[] args) {
		SpringApplication.run(ServerApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		log.info("[init] property: START ");
		log.info(appProperties.toString());
		log.info(brokerProperties.toString());
		rabbitMq.init();
		log.info("[init] property: END ");
	}
}
