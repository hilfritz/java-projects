package com.rtz.server.util;

import java.util.concurrent.atomic.AtomicInteger;

public class MyCounter {
    public static final AtomicInteger COUNT = new AtomicInteger(0);

    public static AtomicInteger getCounter() {
        return COUNT;
    }
}
