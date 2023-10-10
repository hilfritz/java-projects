package com.rtz.portal.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class MyRabbitMqListener {
    private final Logger log = LoggerFactory.getLogger(MyRabbitMqListener.class);
    @RabbitListener(queues = {"${broker.queue.name.item.draft}"})
    public void listen(String msg){
        log.info("Received: "+msg);
    }
}
