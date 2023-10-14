package com.rtz.server.mq.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class MessageListenerImpl implements MessageListenerIntf {
    private final Logger logger = LoggerFactory.getLogger(MessageListenerImpl.class);
    @Override
    public void processMessage(String message) {
        // Your message processing logic here
        logger.info("Received message: " + message);
    }
}
