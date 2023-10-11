package com.rtz.portal.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class WaitingMqListener {
    private final Logger log = LoggerFactory.getLogger(WaitingMqListener.class);
    @RabbitListener(queues = {"${broker.queue.name.item.waiting}"})
    public void listen(String msg){
        log.info("Waiting queue Received: "+msg);
    }
}
