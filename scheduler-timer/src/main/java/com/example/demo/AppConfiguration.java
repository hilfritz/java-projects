package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.event.EventListener;

@Configuration
@PropertySource("classpath:application.properties")
public class AppConfiguration {
    private static final Logger logger = LoggerFactory.getLogger(AppConfiguration.class);

    @EventListener(ApplicationReadyEvent.class)
    public void initConfigAfterStartup() {
        logger.info("Application is up, init configuration - start");
        //do initialization here
        logger.info("Application is up, init configuration - end");
    }
}
