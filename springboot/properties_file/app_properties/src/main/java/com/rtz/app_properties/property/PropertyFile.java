package com.rtz.app_properties.property;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
@Component
public class PropertyFile {
    @Value("${input_timestamp}")
    private long inputTimestamp;
    @Value("${version}")
    private String version;

    //@Value("${app.name}") //SHOWS AN EXCEPTION WHEN app.name PROPERTY IS NOT DECLARED IN PROPERTY FILES
    @Value("${app.name:TEST}")  //ADDS A DEFAULT VALUE IF app.name IS NOT DECLARED IN PROPERTY FILES
    private String appName;

    public String getAppName(){
        return appName;
    }
    public String getVersion(){
        return version;
    }
    public long getInputTimestamp(){
        return inputTimestamp;
    }



    public void doSomething() {
        // You can use the 'input_timestamp' property from the custom file here
        System.out.println("input_timestamp: " + inputTimestamp);
    }
}
