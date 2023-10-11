package com.rtz.server.queue;

import com.rabbitmq.client.DeliverCallback;

public class QueueConsumers {
    String queue;
    String key;
    DeliverCallback callback;

    public QueueConsumers(String queue, String key, DeliverCallback callback) {
        this.queue = queue;
        this.key = key;
        this.callback = callback;
    }

    public String getQueue() {
        return queue;
    }

    public void setQueue(String queue) {
        this.queue = queue;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public DeliverCallback getCallback() {
        return callback;
    }

    public void setCallback(DeliverCallback callback) {
        this.callback = callback;
    }
}
