package com.rtz.server.mq.listener;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.DeliverCallback;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Service
@Scope("prototype") //Make sure whenever This class is injected, a new instance is created
public class RabbitMqConsumerImpl implements RabbitMqConsumer{
    private Channel channel;

    String exchangeName;
    String queueName;
    String key;
    private MessageListener messageListener = null;
    boolean forceNoConsume = false;

    RabbitMqConsumerImpl(){

    }

    public void init(String exchangeName, String queueName, String key, MessageListener messageListener) {
        this.exchangeName = exchangeName;
        this.queueName = queueName;
        this.key = key;
        this.messageListener = messageListener;
    }

    @Override
    public void init(String exchangeName, String queueName, String key) {
        this.exchangeName = exchangeName;
        this.queueName = queueName;
        this.key = key;
    }

    public void init(String exchangeName, String queueName, String key, boolean forceNoConsume, MessageListener messageListener) {
        this.exchangeName = exchangeName;
        this.queueName = queueName;
        this.key = key;
        this.messageListener = messageListener;
        this.forceNoConsume = forceNoConsume;
    }

    public void consumeMessages() {
        try {
            channel.queueDeclare(queueName, true, false, false, null);
            DeliverCallback deliverCallback = (consumerTag, delivery) -> {
                String message = new String(delivery.getBody(), "UTF-8");
                messageListener.processMessage(message); // Call the message processing logic
            };
            channel.queueBind(queueName,exchangeName, key);
            if (isConsumed()){
                channel.basicConsume(queueName, true, deliverCallback, consumerTag -> {
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Channel getChannel() {
        return channel;
    }

    public void setChannel(Channel channel) {
        this.channel = channel;
    }

    public MessageListener getMessageListener() {
        return messageListener;
    }

    public void setMessageListener(MessageListener messageListener) {
        this.messageListener = messageListener;
    }

    public String getExchangeName() {
        return exchangeName;
    }

    public void setExchangeName(String exchangeName) {
        this.exchangeName = exchangeName;
    }

    public String getQueueName() {
        return queueName;
    }

    public void setQueueName(String queueName) {
        this.queueName = queueName;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    @Override
    public boolean setForceNoConsume(boolean x) {
        this.forceNoConsume = x;
        return this.forceNoConsume;
    }

    @Override
    public boolean forceNoConsume() {
        return this.forceNoConsume;
    }

    @Override
    public boolean isConsumed() {
        if (forceNoConsume){
            return false;
        }
        if (messageListener==null){
            return false;
        }
        return true;
    }


}