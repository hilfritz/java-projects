package com.rtz.server.mq.consumer;

import com.rabbitmq.client.Channel;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class RbmConsumerAbs implements RbmConsumerIntf{
    protected Channel channel;
    protected String exchangeName;
    protected String queueName;
    protected String key;
    protected boolean durable = false;
    protected boolean exclusive = false;
    protected boolean autoDelete = false;
    protected MessageListenerIntf messageListenerIntf = null;
    boolean forceNoConsume = false;
    public void init(String exchangeName, String queueName, String key, MessageListenerIntf messageListenerIntf) {
        this.exchangeName = exchangeName;
        this.queueName = queueName;
        this.key = key;
        this.messageListenerIntf = messageListenerIntf;
    }
    public void init(String exchangeName, String queueName, String key) {
        this.exchangeName = exchangeName;
        this.queueName = queueName;
        this.key = key;
    }

    public void init(String exchangeName, String queueName, String key, boolean forceNoConsume, MessageListenerIntf messageListenerIntf) {
        this.exchangeName = exchangeName;
        this.queueName = queueName;
        this.key = key;
        this.messageListenerIntf = messageListenerIntf;
        this.forceNoConsume = forceNoConsume;
    }


    public boolean isConsumed() {
        if (forceNoConsume){
            return false;
        }
        return messageListenerIntf != null;
    }


}
