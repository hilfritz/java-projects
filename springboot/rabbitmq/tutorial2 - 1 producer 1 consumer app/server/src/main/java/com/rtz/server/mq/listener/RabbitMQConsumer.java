package com.rtz.server.mq.listener;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.DeliverCallback;

public interface RabbitMQConsumer {


    public void init(String exchangeName, String queueName, String key, MessageListener messageListener) ;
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
}