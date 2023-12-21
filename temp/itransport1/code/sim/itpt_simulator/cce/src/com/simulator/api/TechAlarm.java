/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * DESCRIPTION: Technical alarm structure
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


public class TechAlarm {
       
    private static final Logger log = 
        Logger.getLogger(TechAlarm.class.getName());
    
    /**
     * Initializing technical alarm
     */
    public TechAlarm(){
        log.info("Initializing the technical alarm structure...");
    }
    
    /**
     * Get Tech Alarm
     * @param system
     * @param setStatus
     * @param subSystem
     * @param timeStamp
     * @return Technical Alarm
     * @throws java.sql.SQLException 
     */
    public IDLEntity[] TECH_ALARM(String system, short setStatus, 
            String subSystem, long timeStamp) 
            throws SQLException{

        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
        
        PreparedStatement pStmt = StaticVariables.DB_CONN.
                prepareStatement(StaticVariables.TECH_ALARM);

        pStmt.setString(1, system);
        pStmt.setString(2, subSystem);
        
        try{
            ResultSet getResult = pStmt.executeQuery();

            while (getResult.next()) {

                if(system.equals("EA")){
                    CORBA_LIST.add(EA_TECHNICAL_ALARM(
                                getResult.getString("ALARM_CODE"),
                                getResult.getString("ALARM_ID"),
                                getResult.getString("EQUIP_ID"),
                                getResult.getString("FAILURE_CLASS"),
                                setStatus, timeStamp));

                }else if(system.equals("ST")){
                    CORBA_LIST.add(ST_TECHNICAL_ALARM(
                                getResult.getString("ALARM_CODE"),
                                getResult.getString("EQUIP_ID"),
                                getResult.getString("FAILURE_CLASS"),
                                Short.parseShort(getResult.getString("STATUS"))));
                }
            }

            pStmt.close();
            log.info("Initializing the technical alarm structure... Created!");
            if(system.equals("EA")){
                return EA_TECHNICAL_ALARM(CORBA_LIST);
            }else if(system.equals("ST")){
                return ST_TECHNICAL_ALARM(CORBA_LIST);
            }
            return null;
        }catch(SQLException e){
            pStmt.close();
            log.error("SQLException on TECH_ALARM! "+e.getStackTrace());
            return null;
        }
    }
    
    /**
     * Create technical alarm
     * @param alarmCode
     * @param alarmId
     * @param equipId
     * @param failureClass
     * @param setStatus
     * @param timeStamp
     * @return TechAlarmData
     */
    public itransportEA.TechAlarmData EA_TECHNICAL_ALARM(String alarmCode, 
            String alarmId, String equipId, String failureClass,
            short setStatus, long timeStamp){ 
        itransportEA.TechAlarmData arg0 = 
                                        new itransportEA.TechAlarmData();
        arg0.alarmCode = Integer.parseInt(alarmCode);
        arg0.alarmID = alarmId;
        arg0.detTime = timeStamp == 0 ? (new Date().getTime()) : timeStamp;
        arg0.equipID = equipId;
        arg0.failureClass = failureClass;
        arg0.status = setStatus;
        return arg0;
    }
        
    /**
     * ITPMS technical alarm
     * @param alarmCode
     * @param equipId
     * @param failureClass
     * @param setStatus
     * @return TechAlarmData
     */
    public itransportITPMS.TechAlarmData ST_TECHNICAL_ALARM(String alarmCode, 
            String equipId, String failureClass,short setStatus){ 
        itransportITPMS.TechAlarmData arg0 = 
                                        new itransportITPMS.TechAlarmData();
        arg0.alarmCode = alarmCode;
        arg0.detTime = (new Date().getTime());
        arg0.equipID = equipId;
        arg0.failureClass = failureClass;
        arg0.status = setStatus;
        return arg0;
    }

    /**
     * Create array of Corba IDL Entity
     * @param arg0
     * @return TrafficMeasureData[]
     */
    public static itransportEA.TechAlarmData[] EA_TECHNICAL_ALARM(
            List<IDLEntity> arg0){
        return ((itransportEA.TechAlarmData[])arg0.toArray((
                new itransportEA.TechAlarmData[0])));
    }
    
    /**
     * Create array of Corba IDL Entity
     * @param arg0
     * @return TrafficMeasureData[]
     */
    public static itransportITPMS.TechAlarmData[] ST_TECHNICAL_ALARM(
            List<IDLEntity> arg0){
        return ((itransportITPMS.TechAlarmData[])arg0.toArray(
                (new itransportITPMS.TechAlarmData[0])));
    }

}
