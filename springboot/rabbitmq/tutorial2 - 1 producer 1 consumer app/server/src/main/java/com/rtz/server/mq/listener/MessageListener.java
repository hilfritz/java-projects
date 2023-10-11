package com.rtz.server.mq.listener;
@FunctionalInterface
public interface MessageListener {
    void processMessage(String message);
}
