/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package system.events;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import org.apache.log4j.Logger;
import system.database.dbInstance;
import system.database.getKPEDBInfo;

/**
 *
 * @author harvy
 */
public class DissemThread {
    
    /* Log Constant for System Application */
    public final static Logger writeLog = Logger.getLogger("SystemApplicationLog");
    
    public static void init_dissem_mce_thread()
    {
        new Thread(new Runnable() {
          @Override
        public void run() {
            while(true){
                try {
                    for(String getIrId:getKPEDBInfo.getAllItptIr("MCE")){
                        try{
                            Object[] getObjMsg = dbInstance.getDBMySQLDissemQuery(getIrId);
                            getKPEDBInfo.updateIrData(String.valueOf(getObjMsg[0]),getIrId);
                            Console.writeLogInfo("KPE/MCE UPDATING DISSEM DB MESSAGE FOR IR "+getIrId);
                        }catch(Exception ex){
                        }
                    }

                } catch (Exception e) {
                    try {
                        Thread.sleep(10000);
                    } catch (InterruptedException ex) {
                        java.util.logging.Logger.getLogger(DissemThread.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            }
        }
      }).start();
    }
    
    public static void init_dissem_kpe_thread()
    {
        new Thread(new Runnable() {
          @Override
        public void run() {
            while(true){
                try {
                    for(String getIrId:getKPEDBInfo.getAllItptIr("KPE")){
                        try{
                            Object[] getObjMsg = dbInstance.getDBMySQLDissemQuery(getIrId);
                            getKPEDBInfo.updateIrData(String.valueOf(getObjMsg[0]),getIrId);
                            Console.writeLogInfo("KPE/MCE UPDATING DISSEM DB MESSAGE FOR IR "+getIrId);
                        }catch(Exception ex){
                        }
                    }

                } catch (Exception e) {
                    try {
                        Thread.sleep(10000);
                    } catch (InterruptedException ex) {
                        java.util.logging.Logger.getLogger(DissemThread.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            }
        }
      }).start();
    }
    
    
    /**
     * Sets the sleep mode
     */
    public static void set_sleep_mode(long sleepTime){
      try {
        Thread.sleep(sleepTime);
      } catch (InterruptedException e) {
      }
    }
}
