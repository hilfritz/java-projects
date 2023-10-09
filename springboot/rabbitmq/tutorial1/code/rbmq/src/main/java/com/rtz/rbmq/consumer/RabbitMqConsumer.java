package com.rtz.rbmq.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class RabbitMqConsumer {
    private static final Logger LOG = LoggerFactory.getLogger(RabbitMqConsumer.class);

    /**
     * consume subsribes to messages in queue 'rabbitmq.queue.name' in application.properties file.
     * Consume method listens to queue specified in application.properties file 'rabbitmq.queue.name'
     * Whenever there is new message on the queue, this method will receive
     * @param message
     */
    @RabbitListener(queues = {"${rabbitmq.queue.name}"})
    public void consume(String message){
        LOG.info(String.format("Message received: %s",message));

    }
}
