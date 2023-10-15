package com.rtz.server.mq.publisher;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Service
@Scope("prototype") //Make sure whenever This class is injected, a new instance is created
public class RbmPublisherImpl extends RmbPublisherAbs {
    private final Logger logger = LoggerFactory.getLogger(RbmPublisherImpl.class);


    @Override
    public void publish(String exchange, String routingKey, String message) {
        try {
            //logger.info(String.format("publish: exchange=%s, routingKey=%s, message=%s", exchange, routingKey, message));
            channel.basicPublish(exchange, routingKey, null, message.getBytes());
        } catch (Exception e) {
            // Handle exceptions
            logger.error("",e);
        }
    }


}