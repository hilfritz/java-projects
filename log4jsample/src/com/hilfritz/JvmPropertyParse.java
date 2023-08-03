package com.hilfritz;
import java.io.File;
import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;

public class JvmPropertyParse {
    private static final Logger logger = Logger.getLogger(String.valueOf(JvmPropertyParse.class));
    public JvmPropertyParse(){
        // Accessing a JVM property named "config"
        String configProperty = System.getProperty("app_config");
        logger.info("constructor:");
        // Check if the property is set or not
        if (configProperty != null) {
            logger.info("init: app_config="+configProperty);
        } else {
            logger.info("init: app_config not set");
        }
    }

}