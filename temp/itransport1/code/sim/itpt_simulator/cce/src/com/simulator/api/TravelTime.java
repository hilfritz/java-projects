/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * DESCRIPTION: Travel time structure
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
import java.util.Random;
import org.apache.log4j.Logger;
import org.omg.CORBA.portable.IDLEntity;
import system.properties.GlobalVariable;
import system.properties.StaticVariables;

/**
 *
 * @author qtp_alm
 */
public class TravelTime {
        
    private static final Logger log = 
        Logger.getLogger(EquipStatus.class.getName());
    
    public TravelTime(){
        log.info("Initializing the travel time Info structure...");
    }
    
    
    /**
     * Get TravelTime
     * @param isPast
     * @param timeStamp
     * @param measureType
     * @return TravelTimeData[]
     * @throws java.sql.SQLException
     */
    public IDLEntity[] TRAVELTIME_INFO(boolean isPast, long timeStamp, 
            String measureType) throws SQLException{
 
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
        
        PreparedStatement pStmt = StaticVariables.DB_CONN.
                                prepareStatement(StaticVariables.TRAVEL_TIME);

        try{
            ResultSet getResult = pStmt.executeQuery();

            while (getResult.next()) {

                CORBA_LIST.add(EA_TravelTime_INFO(
                        getResult.getString("ODID"),
                        String.valueOf(StaticVariables.RAND.nextInt(1+5)),
                        measureType,String.valueOf(
                            StaticVariables.RAND.nextInt(5+50)),timeStamp));

            }
            pStmt.close();
            log.info("Initializing the EA travel time structure... Created!");
            return EA_TravelTime_INFO(CORBA_LIST);
        }catch(SQLException e){
            pStmt.close();
            log.error("SQLException on TRAVELTIME_INFO! "+e.getStackTrace());
            return null;
        }
        
    }
    
    /**
     * KPE travel time
     * @return TravelTimeData[]
     * @throws SQLException 
     */
    public IDLEntity[] KPE_TRAVELTIME_INFO() throws SQLException{
 
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
        
        PreparedStatement pStmt = StaticVariables.DB_CONN.prepareStatement(
                                        StaticVariables.KPE_TRAVEL_TIME);

        ResultSet getResult = pStmt.executeQuery();

        while (getResult.next()) {
            CORBA_LIST.add(KPE_TravelTime_INFO(getResult.getString("ORIGIN"),
                        getResult.getString("DESTINATION"),
                        String.valueOf(StaticVariables.RAND.nextInt(1+20))));

        }
        pStmt.close();
        log.info("Initializing the KPE travel time structure... Created!");
        return KPE_TravelTime_INFO(CORBA_LIST);
        
    }
    
    /**
     * Creates TravelTime
     * @param ODID
     * @param confidenceLevel
     * @param measureType
     * @param travelTime
     * @return TravelTimeData
     */
    private itransportEA.TravelTimeData EA_TravelTime_INFO(String ODID, 
            String confidenceLevel, String measureType, String travelTime,
            long timeStamp){ 
        itransportEA.TravelTimeData arg0 = new itransportEA.TravelTimeData();
        arg0.ODID = Integer.parseInt(ODID);
        arg0.confidenceLevel = Byte.parseByte(confidenceLevel);
        arg0.measureType = Short.parseShort(measureType);
        arg0.travelTime = Byte.parseByte(travelTime);
        arg0.timeStamp = timeStamp == 0 ? (new Date().getTime()) : timeStamp;
        return arg0;
    }
    
    /**
     * Create array travel time
     * @param arg0
     * @return TravelTimeData[]
     */
    private itransportEA.TravelTimeData[] EA_TravelTime_INFO(
            List<IDLEntity> arg0){
        return ((itransportEA.TravelTimeData[])arg0.toArray(
                                (new itransportEA.TravelTimeData[0])));
    }
    
    
    /**
     * Creates TravelTime
     * @param ODID
     * @param confidenceLevel
     * @param measureType
     * @param travelTime
     * @return TravelTimeData
     */
    private ITransportKPE.TravelTimeData KPE_TravelTime_INFO(String origin, 
            String destination, String travelTime){ 
        ITransportKPE.TravelTimeData arg0 = new ITransportKPE.TravelTimeData();
        arg0.origin = origin;
        arg0.destination = destination;
        arg0.travelTime = Short.parseShort(travelTime);
        return arg0;
    }
    
    /**
     * Create array travel time
     * @param arg0
     * @return TravelTimeData[]
     */
    private ITransportKPE.TravelTimeData[] KPE_TravelTime_INFO(
            List<IDLEntity> arg0){
        return ((ITransportKPE.TravelTimeData[])arg0.toArray(
                                (new ITransportKPE.TravelTimeData[0])));
    }
}
