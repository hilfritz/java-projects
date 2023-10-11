package com.rtz.portal.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

//@Component
public class DraftMqListener {
    private final Logger log = LoggerFactory.getLogger(DraftMqListener.class);
    //@RabbitListener(queues = {"${broker.queue.name.item.draft}"})
    public void listen(String msg){
        log.info("Draft queue Received: "+msg);
    }
}
