package com.rtz.rbmq.consumer;

import com.rtz.rbmq.dto.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;


/**
 * 《CUSTOM JSON#1》
 */
@Service
public class RabbitMqJsonConsumer {
    private static final Logger LOG = LoggerFactory.getLogger(RabbitMqJsonConsumer.class);

    @RabbitListener(queues = {"${rabbitmq.queue.json.name}"})
    public void consume(User user){
        LOG.info(String.format("Json Message Received: %s", user.toString()));
    }

//    @RabbitListener(queues = {"${rabbitmq.queue.name}"})
//    public void consume(String message){
//        LOG.info("Message received: "+message);
//
//    }

}
