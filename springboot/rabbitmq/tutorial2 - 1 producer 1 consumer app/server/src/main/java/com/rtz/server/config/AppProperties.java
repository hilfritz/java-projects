package com.rtz.server.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
@Getter
@Configuration
@PropertySource("file:${config.file}")
public class AppProperties {
    @Value("${app.name}")
    private String appName;
    @Value("${app.version}")
    private String appVersion;
    @Value("${app.queue.deleteall}")
    private boolean deleteAllQueue;
    public AppProperties() {    }

    @Override
    public String toString() {
        return "AppConfig{" +
                "appName=" + appName +
                ", appVersion=" + appVersion +
                '}';
    }
}