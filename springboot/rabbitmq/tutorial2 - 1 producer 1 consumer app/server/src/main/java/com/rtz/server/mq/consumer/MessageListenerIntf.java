package com.rtz.server.mq.consumer;
//@FunctionalInterface
public interface MessageListenerIntf {
    void processMessage(String message);
}
