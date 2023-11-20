package com.kafka.producerexample;

public class MLog {
    public static final void logd(String msg){
        System.out.println(String.format("DEBUG: %s", msg));
    }

    public static final void logi(String msg){
        System.out.println(String.format("INFO: %s", msg));
    }
    public static final void logw(String msg){
        System.out.println(String.format("WARN: %s", msg));
    }
    public static final void loge(String msg){
        System.out.println(String.format("ERROR: %s", msg));
    }
}
