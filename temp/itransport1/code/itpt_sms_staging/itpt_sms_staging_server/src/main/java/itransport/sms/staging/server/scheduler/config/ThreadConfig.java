package itransport.sms.staging.server.scheduler.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

@Configuration
public class ThreadConfig {
	private final int DEFAULT_POOL_SIZE = 10;
	private final int MAX_POOL_SIZE = 15;
	
	@Bean
	public TaskExecutor threadPoolTaskExecutor() {

		ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();

		executor.setCorePoolSize(DEFAULT_POOL_SIZE);
		executor.setMaxPoolSize(MAX_POOL_SIZE);
		executor.setThreadNamePrefix("task-thread-");
		//executor.setKeepAliveSeconds(3);
		executor.initialize();

		return executor;
	}
}
