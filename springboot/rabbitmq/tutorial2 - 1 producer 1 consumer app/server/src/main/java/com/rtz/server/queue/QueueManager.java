package com.rtz.server.queue;

import com.rtz.server.mq.listener.RabbitMqConsumer;
import com.rtz.server.mq.publisher.RabbitMqPublisher;

import java.util.List;

public interface QueueManager {
    public void init();
    public void initListeners();
    public void run();

    public List<RabbitMqConsumer> getConsumers();

    public List<RabbitMqPublisher> getPublishers();



}
