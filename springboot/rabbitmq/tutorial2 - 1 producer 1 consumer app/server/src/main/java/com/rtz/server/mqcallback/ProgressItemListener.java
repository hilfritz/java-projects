package com.rtz.server.mqcallback;

import com.rabbitmq.client.DeliverCallback;
import com.rabbitmq.client.Delivery;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.IOException;
@Component
public class ProgressItemListener implements DeliverCallback {
    private final Logger LOG = LoggerFactory.getLogger(ProgressItemListener.class);
    @Override
    public void handle(String s, Delivery delivery) throws IOException {
        String message = new String(delivery.getBody(), "UTF-8");
        LOG.info("Receive message: "+message);
    }
}
