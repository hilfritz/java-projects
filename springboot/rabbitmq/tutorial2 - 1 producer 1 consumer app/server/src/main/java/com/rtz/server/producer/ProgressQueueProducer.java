package com.rtz.server.producer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class ProgressQueueProducer implements Runnable{
    private final Logger LOG = LoggerFactory.getLogger(ProgressQueueProducer.class);

    @Override
    public void run(){
        try {
            String message = "SERVER -> confirmed ... ";
            LOG.info("Sending Confirmation.");
        }catch (Exception e){
            LOG.error("",e);
        }
    }
}
