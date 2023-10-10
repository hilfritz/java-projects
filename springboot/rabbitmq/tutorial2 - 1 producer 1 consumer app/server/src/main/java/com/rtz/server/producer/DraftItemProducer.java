package com.rtz.server.producer;

import com.rtz.server.config.BrokerProperties;
import com.rtz.server.mq.RabbitMq;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DraftItemProducer {
    private final Logger LOG = LoggerFactory.getLogger(DraftItemProducer.class);

    //@Autowired
    private RabbitMq rabbitMq;

    private BrokerProperties brokerProperties;




    public void run(){
        try {

            String message = "SERVER -> confirmed ... ";
            LOG.info("Sending Confirmation.");
            LOG.info(brokerProperties.toString());
            Thread.sleep(5000);
            rabbitMq.getChannel().basicPublish(brokerProperties.getExchangeName(), brokerProperties.getQueueItemDraft(), null, message.getBytes());
        }catch (Exception e){
            LOG.error("",e);
        }
    }
}
