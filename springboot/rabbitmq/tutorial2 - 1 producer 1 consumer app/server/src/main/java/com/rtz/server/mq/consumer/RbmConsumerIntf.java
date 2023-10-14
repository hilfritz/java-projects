package com.rtz.server.mq.consumer;

import com.rabbitmq.client.Channel;

public interface RbmConsumerIntf {
    public void init(String exchangeName, String queueName, String key, MessageListenerIntf messageListenerIntf) ;
    public void init(String exchangeName, String queueName, String key) ;
    public void init(String exchangeName, String queueName, String key, boolean forceNoConsume, MessageListenerIntf messageListenerIntf) ;
    public void consumeMessages();
    public boolean isConsumed();

    void setChannel(Channel channel);
}