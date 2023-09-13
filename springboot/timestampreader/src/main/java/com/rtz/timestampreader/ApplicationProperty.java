package com.rtz.timestampreader;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ApplicationProperty {
    @Value("${input_timestamp}")
    private long inputTimestamp;

    public long getInputTimestamp(){
        return inputTimestamp;
    }

    public void doSomething() {
        // You can use the 'input_timestamp' property from the custom file here
        System.out.println("input_timestamp: " + inputTimestamp);
    }
}
