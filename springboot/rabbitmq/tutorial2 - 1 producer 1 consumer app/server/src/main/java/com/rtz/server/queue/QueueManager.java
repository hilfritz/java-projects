package com.rtz.server.queue;

import com.rtz.server.mq.consumer.RbmConsumerIntf;
import com.rtz.server.mq.publisher.RbmPublisherIntf;

import java.util.List;

public interface QueueManager {
    public void init();
    void initListeners();
    public void run();

    public List<RbmConsumerIntf> getConsumers();

    public List<RbmPublisherIntf> getPublishers();



}
