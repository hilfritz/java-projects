package com.rtz.app_properties.property;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

/**
 * Class refers to the 'spring.config.location' defined in startup script
 */
@Configuration
@PropertySource("file:${spring.config.location}")
public class StartupPropertyArgumentWrapper {
}
