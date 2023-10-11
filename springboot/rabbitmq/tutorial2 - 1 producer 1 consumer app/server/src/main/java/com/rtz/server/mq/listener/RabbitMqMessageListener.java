package com.rtz.server.mq.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class RabbitMqMessageListener implements MessageListener {
    private final Logger logger = LoggerFactory.getLogger(RabbitMqMessageListener.class);
    @Override
    public void processMessage(String message) {
        // Your message processing logic here
        logger.info("Received message: " + message);
    }
}
