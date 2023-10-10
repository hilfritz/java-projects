package com.rtz.portal;


import com.rtz.portal.config.BrokerProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.Channel;

import java.util.Date;
import java.util.concurrent.CountDownLatch;


@SpringBootApplication
public class PortalApplication implements CommandLineRunner {
	private final Logger log = LoggerFactory.getLogger(PortalApplication.class);
	@Autowired
	BrokerProperties brokerConfig;

	public PortalApplication() {
	}

	public static void main(String[] args) {
		SpringApplication.run(PortalApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		ConnectionFactory factory = new ConnectionFactory();
		log.info("host: "+brokerConfig.getHost());
		log.info("ex: "+brokerConfig.getExchangeName());
		log.info("key: "+brokerConfig.getKeyItemDraft());
		//log.info("key: "+brokerConfig.getExchangeName());
		factory.setHost(brokerConfig.getHost());

		try (Connection connection = factory.newConnection()) {
			try (Channel channel = connection.createChannel()) {
				// Your client code here
				String message = "Hello, RabbitMQ! "+DateUtil.dateToString(new Date());
				channel.basicPublish(brokerConfig.getExchangeName(), brokerConfig.getKeyItemDraft(), null, message.getBytes());


			}catch (Exception e){
				log.error("error 22");
				log.error("",e);
			}
		}catch (Exception e){
			log.error("",e);
			log.error("error 1");
		}
		//waiting();
	}

	public void waiting() throws InterruptedException {
		CountDownLatch latch = new CountDownLatch(1);
		Runtime.getRuntime().addShutdownHook(new Thread(() -> {
			log.info ("Shutting down...");
			latch.countDown();
		}));
		latch.await();
	}
}
