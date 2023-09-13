package com.rtz.timestampreader;

import org.springframework.context.annotation.PropertySource;

@PropertySource(value = "file:${spring.config.location}", ignoreResourceNotFound = true)

public class Config {
}
