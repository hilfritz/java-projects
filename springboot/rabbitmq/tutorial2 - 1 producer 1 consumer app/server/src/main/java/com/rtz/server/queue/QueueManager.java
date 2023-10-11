package com.rtz.server.queue;

import java.util.List;

public interface QueueManager {
    public void init();
    public void initListeners();
    public void run();

    List<QueueListener> getConsumers();

    public void getProducers();



}
