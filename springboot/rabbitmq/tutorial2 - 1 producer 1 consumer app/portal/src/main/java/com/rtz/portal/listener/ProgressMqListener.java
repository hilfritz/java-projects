package com.rtz.portal.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class ProgressMqListener {
    private final Logger log = LoggerFactory.getLogger(ProgressMqListener.class);
    @RabbitListener(queues = {"${broker.queue.name.item.inprogress}"})
    public void listen(String msg){
        log.info("Progress queue Received: "+msg);
    }
}
