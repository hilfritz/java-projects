package com.rtz.server.queue;

import com.rtz.server.mq.listener.RabbitMQConsumer;
import com.rtz.server.mq.listener.RabbitMQConsumerImpl;
import com.rtz.server.mq.publisher.RabbitMqPublisher;

import java.util.List;

public interface QueueManager {
    public void init();
    public void initListeners();
    public void run();

    public List<RabbitMQConsumer> getConsumers();

    public List<RabbitMqPublisher> getPublishers();



}
