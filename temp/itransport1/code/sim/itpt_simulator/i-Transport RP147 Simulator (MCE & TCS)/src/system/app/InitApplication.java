
package system.app;

import org.apache.log4j.Logger;
import system.database.dbInstance;
import system.properties.App_Properties;


public class InitApplication {

    /* Log Constant for System Application */
    public final static Logger writeLog = Logger.getLogger("SystemApplicationLog");

    public static void initApplicationConfig(String[] args) throws Exception{

        writeLog.info("Initializing Application Arguments...");
        //App_Properties.loadMainArgument(Global_Vars.getArgs);
        App_Properties.loadMainArgument(args);
        writeLog.info("Initializing Application Arguments...Success!");

        writeLog.info("Loading Application Properties...");
        App_Properties.loadProperties();
        writeLog.info("Loading Application Properties...Success!");

        writeLog.info("Initializing Application Logging...");
        App_Properties.initLog();
        writeLog.info("Initializing Application Logging...Success!");

        writeLog.info("Initializing Oracle Database Instance...");
        dbInstance.initJDBC();
        writeLog.info("Initializing Oracle Database Instance...Success!");
        
        writeLog.info("Initializing MySQL Database Instance...");
        dbInstance.initMySQL();
        writeLog.info("Initializing MySQL Database Instance...Success!");
        
    }
    
}
