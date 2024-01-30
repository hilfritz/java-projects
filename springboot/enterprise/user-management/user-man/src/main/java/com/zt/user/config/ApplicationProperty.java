package com.zt.user.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationProperty {

    @Value("${app.name}")
    private String appName;

    @Value("${app.mode}")
    private String appMode;

    @Value("${app.port}")
    private int appPort;

    // Getters

    public String getAppName() {
        return appName;
    }

    public String getAppMode() {
        return appMode;
    }

    public int getAppPort() {
        return appPort;
    }

    @Override
    public String toString() {
        return "ApplicationProperty{" +
                "appName='" + appName + '\'' +
                ", appMode='" + appMode + '\'' +
                ", appPort=" + appPort +
                '}';
    }
}
