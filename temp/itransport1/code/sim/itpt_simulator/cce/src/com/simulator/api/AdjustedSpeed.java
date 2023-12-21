/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * DESCRIPTION: Adjusted Speed structure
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

/**
 *
 * @author qtp_alm
 */
public class AdjustedSpeed {
        
    private static final Logger log = 
        Logger.getLogger(EquipStatus.class.getName());
    
    public AdjustedSpeed(){
        log.debug("Initializing the adjusted speed structure...");
    }
    
    /**
     * Get Adjusted Speed
     * @return Adjusted Speed
     * @throws java.sql.SQLException
     */
    public IDLEntity[] ADJUSTEDSPEED_INFO() 
            throws SQLException{
 
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
        
        PreparedStatement arg0 = StaticVariables.DB_CONN.prepareStatement(
                StaticVariables.ADJUSTED_SPEED);
        
        try{
            ResultSet getResult = arg0.executeQuery();

            while (getResult.next()) {

                CORBA_LIST.add(EA_ADJUSTEDSPEED(
                        getResult.getString("EQUIPID"),
                        getResult.getString("ADJUSTEDSPEED"),
                        getResult.getString("MEASURETYPE")));

            }
            arg0.close();
            log.debug("Initializing the adjusted speed structure... Created!");
            return EA_ADJUSTEDSPEED(CORBA_LIST);
        }catch(SQLException e){
            arg0.close();
            log.error("SQLException on ADJUSTEDSPEED_INFO! "+e.getStackTrace());
            return null;
        }
    }
    
    /**
     * Creates ADJUSTEDSPEED
     * @param equipId
     * @param adjustedSpeed
     * @param measureType
     * @return ADJUSTEDSPEEDData
     */
    public itransportEA.AdjustedSpeedData EA_ADJUSTEDSPEED(String equipId, 
            String adjustedSpeed, String measureType){ 
        itransportEA.AdjustedSpeedData arg0 = new itransportEA.AdjustedSpeedData();
        arg0.equipID = equipId;
        arg0.adjustedSpeed = Float.parseFloat(adjustedSpeed);
        arg0.measureType = Short.parseShort(measureType);
        arg0.timestamp = (new Date().getTime());
        return arg0;
    }
    
    /**
     * Create array of Corba IDL Entity
     * @param arg0
     * @return TrafficMeasureData[]
     */
    public static itransportEA.AdjustedSpeedData[] EA_ADJUSTEDSPEED(
            List<IDLEntity> arg0){
        return ((itransportEA.AdjustedSpeedData[])arg0.toArray((
                new itransportEA.AdjustedSpeedData[0])));
    }
    
}
