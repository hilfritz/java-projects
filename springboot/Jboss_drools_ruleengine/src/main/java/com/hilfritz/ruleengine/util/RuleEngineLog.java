package com.hilfritz.ruleengine.util;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class RuleEngineLog {
    public static final String TAG_RULE = "[RULE_ENGINE]";
    private static final Logger LOGGER = LogManager.getLogger(RuleEngineLog.class);
    public static void log(String str){
        LOGGER.info(TAG_RULE+"-"+str);
    }

    public static void debug(String str){
        LOGGER.debug(TAG_RULE+"-"+str);
    }
    public static void error(String str){
        LOGGER.error(TAG_RULE+"-"+str);
    }
    public static void info(String str){
        LOGGER.info(TAG_RULE+"-"+str);
    }

    public static void warn(String str){
        LOGGER.warn(TAG_RULE+"-"+str);
    }


}
