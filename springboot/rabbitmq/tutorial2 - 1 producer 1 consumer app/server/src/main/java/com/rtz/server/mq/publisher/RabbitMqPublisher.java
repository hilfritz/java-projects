package com.rtz.server.mq.publisher;


import com.rabbitmq.client.Channel;

public interface RabbitMqPublisher {
    void setChannel(Channel channel);
    void publish(String exchange, String routingKey, String message);
}