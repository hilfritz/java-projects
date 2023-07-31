package com.hilfritz;
import org.apache.log4j.Logger;
import java.io.File;
import java.util.concurrent.TimeUnit;
import com.hilfritz.JvmPropertyParse;

public class Main {
    private static final Logger logger = Logger.getLogger(String.valueOf(Main.class));

    public static void main(String[] args) {
        logger.info("\\n\\n\\n");
        logger.info(">>>>>>START UP<<<<<<");
        int counter = 0;
        JvmPropertyParse jvmPropertyParser = new JvmPropertyParse();
        while (true){
            //to change logging status see data/log4j2.xml Loggers > Root > level
            logger.debug("This is debug: ["+counter+"]");
            logger.info("This is info: ["+counter+"]");
            logger.error("This is error: ["+counter+"]");
            logger.warn("This is warning: ["+counter+"]");
            try {

                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException e) {
                logger.error(e);
                e.printStackTrace();
            }
            counter++;
        }
    }
    private static void initProperties() {
        String constantconfiguration = "";
        String configurationFile = System
                .getProperty(constantconfiguration);
        if (configurationFile == null) {
            logger.error("Configuration file is not specified. Please assign via JVM properties: -D"
                    + constantconfiguration);
            throw new IllegalArgumentException("Missing Configuration ["
                    + constantconfiguration + "]");
        }
        if (!(new File(configurationFile)).exists()) {
            logger.error("Given Configuration file does not exist. -D"
                    + constantconfiguration + "["
                    + configurationFile + "]");
            throw new IllegalArgumentException(
                    "Configuration File does not exist! [" + configurationFile
                            + "]");
        }

        //Configs.loadProperties(configurationFile);

    }
}
