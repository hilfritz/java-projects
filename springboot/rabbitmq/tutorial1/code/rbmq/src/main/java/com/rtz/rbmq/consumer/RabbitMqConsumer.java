package com.rtz.rbmq.consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
@Service
public class RabbitMqConsumer {
    private static final Logger LOG = LoggerFactory.getLogger(RabbitMqConsumer.class);
    @RabbitListener(queues = {"${rabbitmq.queue.name}"})
    public void consume(String message){
        LOG.info("Message received: "+message);
    }
}