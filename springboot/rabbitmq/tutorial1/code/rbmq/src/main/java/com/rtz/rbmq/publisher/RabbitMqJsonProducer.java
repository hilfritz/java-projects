package com.rtz.rbmq.publisher;

import com.rtz.rbmq.dto.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * 《CUSTOM JSON#1》
 */
@Service
public class RabbitMqJsonProducer {
    private final Logger log = LoggerFactory.getLogger(RabbitMqJsonProducer.class);
    @Value("${rabbitmq.exchange.name}")
    private String exchange;
    @Value("${rabbitmq.routing.json.key}")
    private String routingKey;

    private RabbitTemplate rabbitTemplate;

    /**
     * 《CUSTOM JSON#1》
     * 《RabbitTemplate》 is injected via autowire automatically. See RabbitMqConnfig.java#jsonAmqpTemplate()
     *
     * @param rabbitTemplate
     */
    RabbitMqJsonProducer(RabbitTemplate rabbitTemplate){
        this.rabbitTemplate = rabbitTemplate;
        log.info("init:exchange:"+exchange);
        log.info("init:routingKey:"+routingKey);
    }

    /**
     * 《CUSTOM JSON#1》
     * 《JSON CONVERTER》 is injected via autowire automatically. See RabbitMqConnfig.java#jsonConverter()
     *          - converts User object to json
     *          - rabbitTemplate.convertAndsend() uses the jsonConverter from RabbitMqConnfig.java#jsonConverter()
     * @param user
     */
    public void sendMessage(User user){
        try {
            rabbitTemplate.convertAndSend(exchange, routingKey, user);
            log.info(String.format("Json message sent-> %s", user.toString()));
        }catch (Exception e){
            e.printStackTrace();
            log.info(String.format("Json message sending failed-> %s", user.toString()));
        }
    }

}
