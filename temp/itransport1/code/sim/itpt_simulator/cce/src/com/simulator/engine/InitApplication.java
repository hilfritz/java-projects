
package com.simulator.engine;

//import com.mercury.qualitycenter.otaclient.ClassFactory;
//import com.mercury.qualitycenter.otaclient.ITDConnection;
import com.simulator.api.CorbaSessions;
import com.simulator.base.DatabaseImplement;
import com.simulator.connections.ea.CorbaSendingEa;
import com.simulator.connections.emas.EmasServerApi;
import com.simulator.connections.kpe.CorbaSendingKpe;
import com.simulator.connections.socket.ObjectSerializationServer;
import com.simulator.connections.st.CorbaSendingSt;
import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;
import system.properties.GlobalVariable;
import system.properties.SystemProperties;


public class InitApplication {

    /* Log Constant for System Application */
    private static final Logger log = 
            Logger.getLogger(InitApplication.class.getName());
    
    public static void initApplicationConfig(String[] args) throws Exception{

        log.info("Initializing Application Arguments...");
        
        GlobalVariable.APP_PROPS = new SystemProperties(args);
        
        GlobalVariable.APP_SESSION = new CorbaSessions();
        
        log.info("Initializing Application Arguments...Success!");

        log.info("Initializing Application Logging...");
        
        GlobalVariable.APP_PROPS.initLog();
        
        log.info("Initializing Application Logging...Success!");

        log.info("Initializing Database Instance...");
        
        DatabaseImplement dbImplement = new DatabaseImplement();
        
        dbImplement.initDatabase();
        
        GlobalVariable.ORA_CONN = dbImplement.getOracleConnection();
        
        GlobalVariable.MYSQL_CONN = dbImplement.getMySqlConnection();
        
        log.info("Initializing Database Instance...Success!");

        log.info("Initializing System Thread...");

        DatabaseImplement arg0 = new DatabaseImplement();
        String _q = "SELECT ENABLEDVAL FROM STARTUP_CONFIG WHERE ENABLEDSYSTEM='EA'";
        
        int getVal = Integer.parseInt(arg0.getData(_q, DatabaseImplement.DBType.ORACLE)[0]);
        
        if (getVal==1){
            TimeUnit.SECONDS.sleep(30);

            CorbaSendingEa initEA = new CorbaSendingEa();

            initEA.THREAD_RUN_EA();
        }

        _q = "SELECT ENABLEDVAL FROM STARTUP_CONFIG WHERE ENABLEDSYSTEM='KPE'";
        
        getVal = Integer.parseInt(arg0.getData(_q, DatabaseImplement.DBType.ORACLE)[0]);
        
        if (getVal==1){
            TimeUnit.SECONDS.sleep(30);

            CorbaSendingKpe initKPE = new CorbaSendingKpe();

            initKPE.THREAD_RUN_KPE();
        }
        
        _q = "SELECT ENABLEDVAL FROM STARTUP_CONFIG WHERE ENABLEDSYSTEM='ST'";
        
        getVal = Integer.parseInt(arg0.getData(_q, DatabaseImplement.DBType.ORACLE)[0]);
        
        if (getVal==1){
            TimeUnit.SECONDS.sleep(30);

            CorbaSendingSt initSt = new CorbaSendingSt();

            initSt.THREAD_RUN_ST();
        }
        
        log.info("Initializing System Thread...Success!");
        
        _q = "SELECT ENABLEDVAL FROM STARTUP_CONFIG WHERE ENABLEDSYSTEM='EMAS'";
        
        getVal = Integer.parseInt(arg0.getData(_q, DatabaseImplement.DBType.ORACLE)[0]);
        
        if (getVal==1){
            TimeUnit.SECONDS.sleep(30);

            ObjectSerializationServer.ThreadSocketServer();

            TimeUnit.SECONDS.sleep(30);

            EmasServerApi.initEmasServer();
        }

    }

}
