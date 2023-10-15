package com.rtz.server.mq.consumer;

import com.rabbitmq.client.Channel;

public interface RbmConsumerIntf{
    public void init(String exchangeName, String queueName, String key, MessageListenerIntf messageListenerIntf) ;
    public void init(String exchangeName, String queueName, String key) ;
    public void init(String exchangeName, String queueName, String key, boolean forceNoConsume, MessageListenerIntf messageListenerIntf) ;
    public void consumeMessages();
    public boolean isConsumed();

    void setChannel(Channel channel);
    Channel getChannel();
    String getKey();
    public boolean isDurable();
    public void setDurable(boolean durable);
    public boolean isExclusive();
    public void setExclusive(boolean exclusive) ;
    public boolean isAutoDelete() ;
    public void setAutoDelete(boolean autoDelete) ;
    public MessageListenerIntf getMessageListenerIntf() ;
    public void setMessageListenerIntf(MessageListenerIntf messageListenerIntf);
    public boolean isForceNoConsume();
    public void setForceNoConsume(boolean forceNoConsume) ;
    public String getQueueName();
}