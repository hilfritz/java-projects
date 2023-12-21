/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * DESCRIPTION: Traffic alert structure
 * DEVELOPER:   Harvy Torres
 * CREATED:	14 April 2014
 * 
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           4/14/2014       Initialization to synchronize the structure
 *                                  message
 *
 ***************************************************************************/

package com.simulator.api;

import itransportEA.AlertSnapshotData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import org.apache.log4j.Logger;
import org.omg.CORBA.portable.IDLEntity;
import system.properties.StaticVariables;

/**
 *
 * @author htorres
 */
public class TrafficAlert {
    
    private static final Logger log = 
        Logger.getLogger(TrafficAlert.class.getName());
    
    /**
     * Initializing traffic alert
     */
    public TrafficAlert(){
        log.info("Initializing the technical alarm structure...");
    }
    
    /**
     * Get EA Traffic Alert
     * @param system
     * @param isPast
     * @param timeStamp
     * @return Traffic Alert
     * @throws java.sql.SQLException
     */
    public IDLEntity[] TRAFFIC_ALERT(String system, boolean isPast, 
            long timeStamp) throws SQLException{
 
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
        
        PreparedStatement pStmt = StaticVariables.DB_CONN.
                                prepareStatement(StaticVariables.TRAFF_ALERT);
        try{
            pStmt.setString(1, system);
//            pStmt.setInt(2, StaticVariables.RAND.nextInt(1+5));

            ResultSet getResult = pStmt.executeQuery();

            while (getResult.next()) {

                if(system.equals("EA")){
                    CORBA_LIST.add(EA_TRAFFIC_ALERT(
                            getResult.getString("ALERT_ID"),
                            getResult.getString("EQUIP_ID"),
                            getResult.getString("INCIDENT_TYPE"),
                            getResult.getString("LANE_ID"),
                            timeStamp)); 

                }else if(system.equals("ST")){
                    CORBA_LIST.add(ST_TRAFFIC_ALERT(
                             getResult.getString("ALERT_ID"),
                             getResult.getString("EQUIP_ID"),
                             getResult.getString("INCIDENT_TYPE"),
                             getResult.getString("LANE_ID")));
                }
            }

            pStmt.close();
            log.info("Initializing the technical alarm structure... Created!");
            if(system.equals("EA")){
                return EA_ALL_TRAFFIC_ALERT(CORBA_LIST);
            }else if(system.equals("ST")){
                return ST_ALL_TRAFFIC_ALERT(CORBA_LIST);
            }
            return null;
        }catch(SQLException e){
            pStmt.close();
            log.error("SQLException on CMS_INFO! "+e.getStackTrace());
            return null;
        }
        
    }
    
    /**
     * Create EA Traffic Alert Corba Structure
     * @param alertId
     * @param equipId
     * @param incidentType
     * @param laneId
     * @param timeStamp
     * @return TrafficAlertData
     */
    public itransportEA.TrafficAlertData EA_TRAFFIC_ALERT(String alertId, 
            String equipId, String incidentType, String laneId, long timeStamp){ 
        itransportEA.TrafficAlertData arg0 = 
                                        new itransportEA.TrafficAlertData();
        arg0.alertID = alertId;
        arg0.detTime = timeStamp;
        arg0.equipID = equipId;
        arg0.incidentType = incidentType;
        arg0.laneAffected = Short.parseShort(laneId);
        return arg0;
    }
    
    /**
     * Create ST Traffic Alert Corba Structure
     * @param alertId
     * @param equipId
     * @param incidentType
     * @param laneId
     * @param timeStamp
     * @return TrafficAlertData
     */
    public itransportITPMS.TrafficAlertData ST_TRAFFIC_ALERT(String alertId, 
            String equipId, String incidentType, String laneId){ 
        itransportITPMS.TrafficAlertData arg0 = 
                                        new itransportITPMS.TrafficAlertData();
        arg0.alertID = alertId;
        arg0.detTime = (new Date().getTime());
        arg0.equipID = equipId;
        arg0.incidentType = incidentType;
        arg0.laneAffected = Short.parseShort(laneId);
        return arg0;
    }
    
    /**
     * Create Array EA Traffic Alert Corba Structure
     * @param arg0
     * @return TrafficAlertData[]
     */
    private itransportEA.TrafficAlertData[] EA_ALL_TRAFFIC_ALERT(
            List<IDLEntity> arg0){
        return ((itransportEA.TrafficAlertData[])arg0.toArray(
                                (new itransportEA.TrafficAlertData[0])));
    }
        
    /**
     * Create Array ST Traffic Alert Corba Structure
     * @param arg0
     * @return TrafficAlertData[]
     */
    private itransportITPMS.TrafficAlertData[] ST_ALL_TRAFFIC_ALERT(
            List<IDLEntity> arg0){
        return ((itransportITPMS.TrafficAlertData[])arg0.toArray(
                                (new itransportITPMS.TrafficAlertData[0])));
    }
    
    public AlertSnapshotData EA_ALERT_SNAPSHOT(String arg0, byte[] arg1) {
        try{
            AlertSnapshotData struct = new AlertSnapshotData();
            struct.alertID = arg0;
            struct.snapshotFile = arg1;
            return struct;
        }catch(Exception e){
            log.info("Error at "+this.getClass().getName()+" "+e.getStackTrace());
            throw new UnsupportedOperationException("Not supported yet.");
        }

    }
}
