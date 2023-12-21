/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * DESCRIPTION: Reading alarm structure
 * DEVELOPER:   Harvy Torres
 * CREATED:	14 April 2014
 * 
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           4/14/2014       Initialization to synchronize the structure
 *                                  message
 *
 ***************************************************************************/

package com.simulator.api;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import org.apache.log4j.Logger;
import org.omg.CORBA.portable.IDLEntity;
import system.properties.StaticVariables;


public class ReadingAlarm {
       
    private static final Logger log = 
        Logger.getLogger(ReadingAlarm.class.getName());
    
    public ReadingAlarm(){
        log.info("Initializing the reading alarm structure...");
    }
    
    /**
     * Get ITPMS Tech Alarm
     * @param system
     * @param setStatus
     * @return Reading Alarm
     * @throws java.sql.SQLException 
     */
    public IDLEntity[] READ_ALARM(String system, short setStatus) 
            throws SQLException{

        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
            
        PreparedStatement pStmt = StaticVariables.DB_CONN.prepareStatement(
                StaticVariables.READING_ALARM);

        try{
            pStmt.setString(1, system);

            ResultSet getResult = pStmt.executeQuery();

            while (getResult.next()) {

                if(system.equals("ST")){
                    CORBA_LIST.add(ST_READING_ALARM(
                                        getResult.getString("ALARM_CODE"),
                                        getResult.getString("EQUIP_ID"),
                                        getResult.getString("FAILURE_CLASS"),
                                        Short.parseShort(getResult.getString("STATUS"))));
                }

            }

            pStmt.close();

            log.info("Initializing the reading alarm structure... Created!");
            if(system.equals("ST")){
                return ST_READING_ALARM(CORBA_LIST);
            }
        }catch(SQLException e){
            pStmt.close();
            e.printStackTrace();
            log.error("SQLException on READ_ALARM! "+e.getStackTrace());
            return null;
        }
        return null;
    }

            
    /**
     * ITPMS reading alarm
     * @param alarmCode
     * @param equipId
     * @param failureClass
     * @param setStatus
     * @return ReadingAlarmData
     */
    public itransportITPMS.ReadingAlarmData ST_READING_ALARM(String alarmCode, 
            String equipId, String failureClass,short setStatus){ 
        itransportITPMS.ReadingAlarmData arg0 = 
                                        new itransportITPMS.ReadingAlarmData();
        arg0.alarmCode = alarmCode;
        arg0.detTime = (new Date().getTime());
        arg0.equipID = equipId;
        arg0.failureClass = failureClass;
        arg0.status = setStatus;
        return arg0;
    }
    
    /**
     * ITPMS array of reading alarm
     * @param arg0
     * @return ReadingAlarmData[]
     */
    private itransportITPMS.ReadingAlarmData[] ST_READING_ALARM(
            List<IDLEntity> arg0){
        return ((itransportITPMS.ReadingAlarmData[])arg0.toArray(
                                (new itransportITPMS.ReadingAlarmData[0])));
    }
    
}
