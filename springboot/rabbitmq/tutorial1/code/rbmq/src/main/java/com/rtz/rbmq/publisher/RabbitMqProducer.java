package com.rtz.rbmq.publisher;

import com.rtz.rbmq.ProcessMeasurement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RabbitMqProducer {

    private static final Logger LOGGER = LoggerFactory.getLogger(RabbitMqProducer.class);

    @Value("${rabbitmq.exchange.name}")
    private String exchange;
    @Value("${rabbitmq.routing.key}")
    private String routingKey;

    private RabbitTemplate rabbitTemplate;
    //@Autowired
    public RabbitMqProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
        LOGGER.info("init:exchange:"+exchange);
        LOGGER.info("init:routingKey:"+routingKey);
    }

    public void sendMessage(String message){
        long start = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder().append("ok");
        //for (int x=0; x<1000;x++){
        //    sb.append("helloworldhithere");
        //}
        try {
            rabbitTemplate.convertAndSend(exchange, routingKey, message);
            LOGGER.info(String.format("Message sent -> %s, %s",message, ProcessMeasurement.processTook(start)));
        }catch (Exception e){
            e.printStackTrace();
            LOGGER.error(String.format("Message sending Failed -> %s, %s",message, ProcessMeasurement.processTook(start)));
        }
        //rabbitTemplate.convertAndSend(exchange,routingKey, sb.toString());

        //mmessage is sent to 'exchange'
        //sent to a specific address using routing_key
    }
}
