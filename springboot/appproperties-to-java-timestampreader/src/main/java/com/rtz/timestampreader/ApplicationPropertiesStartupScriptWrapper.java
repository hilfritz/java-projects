package com.rtz.timestampreader;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("file:${spring.config.location}")
public class ApplicationPropertiesStartupScriptWrapper {
}
