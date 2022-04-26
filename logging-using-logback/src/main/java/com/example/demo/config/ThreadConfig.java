package com.example.demo.config;

import com.example.demo.Constant;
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
		executor.setThreadNamePrefix(Constant.THREAD_TASK_NAME_PREFIX);
		//executor.setKeepAliveSeconds(3);

		executor.initialize();

		return executor;
	}

}
