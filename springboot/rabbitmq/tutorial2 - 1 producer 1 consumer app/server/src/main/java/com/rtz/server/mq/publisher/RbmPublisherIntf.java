package com.rtz.server.mq.publisher;


import com.rabbitmq.client.Channel;

public interface RbmPublisherIntf {
    void publish(String exchange, String routingKey, String message);

    void setChannel(Channel channel);
    String getKey();
    void setKey(String key);
}