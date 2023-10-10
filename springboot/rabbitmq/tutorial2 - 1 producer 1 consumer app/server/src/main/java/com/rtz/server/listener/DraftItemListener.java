package com.rtz.server.listener;

import com.rabbitmq.client.DeliverCallback;
import com.rabbitmq.client.Delivery;
import com.rtz.server.producer.DraftItemProducer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class DraftItemListener implements DeliverCallback {
    private final Logger LOG = LoggerFactory.getLogger(DraftItemListener.class);

    private DraftItemProducer dip;
    @Autowired
    DraftItemListener(DraftItemProducer dip){
        this.dip = dip;
    }
    DraftItemListener(){

    }
    @Override
    public void handle(String s, Delivery delivery) throws IOException {
        String message = new String(delivery.getBody(), "UTF-8");
        LOG.info("Receive message: "+message);

        //DraftItemProducer dip = new DraftItemProducer();
        //dip.run();
        /*try {
            dip.run();
        } catch (Exception e) {
            LOG.error("",e);
        }*/
    }
}
