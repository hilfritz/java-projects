package com.rtz.server;

import com.rabbitmq.client.BuiltinExchangeType;
import com.rtz.server.config.AppProperties;
import com.rtz.server.config.BrokerProperties;
import com.rtz.server.mq.RabbitMq;
import com.rtz.server.queue.QueManagerImpl;
import com.rtz.server.queue.QueueManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@SpringBootApplication
public class ServerApplication implements CommandLineRunner {
	private final Logger log = LoggerFactory.getLogger(ServerApplication.class);
	@Autowired
	private ApplicationContext applicationContext;
	@Autowired
	BrokerProperties brokerProperties;
	@Autowired
	AppProperties appProperties;
	@Autowired
	RabbitMq rabbitMq;
	@Autowired
	QueueManager queueManager;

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
		log.info("[init] property: END ");

		queueManager.init();
		String host = brokerProperties.getHost();
		String exchange = brokerProperties.getExchangeName();

		rabbitMq.setHost(host);
		rabbitMq.setExchange(exchange);
		rabbitMq.setConsumerList(queueManager.getConsumers());
		rabbitMq.setPublisherList(queueManager.getPublishers());
		rabbitMq.setExchangeType(BuiltinExchangeType.DIRECT);
		if (appProperties.isDeleteAllQueue()){
			rabbitMq.deleteAll();
			log.info("SHUTDOWN ...");
			shutDownApplication();
		}else {

			Runnable rabbitMqTask = () -> rabbitMq.run();
			Runnable queueManagerTask = () -> queueManager.run();
			ScheduledExecutorService schedulerService = Executors.newScheduledThreadPool(1);

			ExecutorService executorService = Executors.newFixedThreadPool(1);
			executorService.execute(rabbitMqTask);

			schedulerService.scheduleAtFixedRate(queueManagerTask, QueManagerImpl.QUEUE_MANAGER_RUN_FREQUENCY, QueManagerImpl.QUEUE_MANAGER_RUN_FREQUENCY, TimeUnit.MILLISECONDS);
			shutdownThreadPoolUponExit(schedulerService);
			shutdownThreadPoolUponExit(executorService);
			//rabbitMq.deleteAll();
		}
	}

	public void shutdownThreadPoolUponExit(ExecutorService executorService){
		Runtime.getRuntime().addShutdownHook(new Thread(() -> {
			executorService.shutdown();
			try {
				if (!executorService.awaitTermination(10, TimeUnit.SECONDS)) {
					// Handle tasks that didn't complete within the timeout
				}
			} catch (InterruptedException e) {
				// Handle the interruption
			}
		}));
	}
	public void shutDownApplication() {
		int exitCode = SpringApplication.exit(applicationContext);
		System.exit(exitCode);
	}
}
