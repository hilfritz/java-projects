package com.rtz.server.mq.listener;

import com.rabbitmq.client.Channel;

public interface RabbitMqConsumer {


    public void init(String exchangeName, String queueName, String key, MessageListener messageListener) ;
    public void init(String exchangeName, String queueName, String key) ;
    public void init(String exchangeName, String queueName, String key, boolean forceNoConsume, MessageListener messageListener) ;
    public void consumeMessages();

    public Channel getChannel();

    public void setChannel(Channel channel);
    public MessageListener getMessageListener() ;

    public void setMessageListener(MessageListener messageListener);

    public String getExchangeName();

    public void setExchangeName(String exchangeName) ;

    public String getQueueName() ;

    public void setQueueName(String queueName) ;

    public String getKey() ;

    public void setKey(String key) ;

    public boolean setForceNoConsume(boolean x);

    public boolean forceNoConsume();
    public boolean isConsumed();
}