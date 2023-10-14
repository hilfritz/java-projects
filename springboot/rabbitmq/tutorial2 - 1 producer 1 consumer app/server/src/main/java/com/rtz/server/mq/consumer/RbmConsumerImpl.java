package com.rtz.server.mq.consumer;

import com.rabbitmq.client.DeliverCallback;
import com.rtz.server.mq.RbmConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Service
@Scope("prototype") //Make sure whenever This class is injected, a new instance is created
public class RbmConsumerImpl extends RbmConsumerAbs{
    private final Logger logger = LoggerFactory.getLogger(RbmConsumerImpl.class);

    RbmConsumerImpl(){
    }

    public void consumeMessages() {
        logger.info("consumeMessages: start");
        try {
            channel.queueDeclare(queueName, durable, exclusive, autoDelete, null);
            logger.info("consumeMessages: queue declared:"+queueName);
            DeliverCallback deliverCallback = (consumerTag, delivery) -> {
                String message = new String(delivery.getBody(), RbmConstants.APP_CHARSET);
                messageListenerIntf.processMessage(message); // Call the message processing logic
            };
            channel.queueBind(queueName,exchangeName, key);
            //channel.queueBind(queueName,exchangeName, "");
            logger.info("consumeMessages: queue bind queue:"+queueName+" exchange:"+ exchangeName+" key:"+key);
            if (isConsumed()){
                channel.basicConsume(queueName, true, deliverCallback, consumerTag -> {});
                logger.info("consumeMessages: consumer added to quueue:"+queueName);
            }else{
                logger.info("consumeMessages: no consumer added to quueue:"+queueName);
            }
        } catch (Exception e) {
            logger.error("", e);
        }
        logger.info("consumeMessages: end");
    }
}