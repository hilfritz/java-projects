package com.rtz.server.mq.publisher;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;
import com.rabbitmq.client.*;

@Service
@Scope("prototype") //Make sure whenever This class is injected, a new instance is created
public class RabbitMqPublisherImpl implements RabbitMqPublisher {
    private final Logger logger = LoggerFactory.getLogger(RabbitMqPublisherImpl.class);
    private Channel channel;

    @Override
    public void setChannel(Channel channel) {
        this.channel = channel;
    }

    @Override
    public void publish(String exchange, String routingKey, String message) {
        try {
            channel.basicPublish(exchange, routingKey, null, message.getBytes());
        } catch (Exception e) {
            // Handle exceptions
            logger.error("",e);
        }
    }
}