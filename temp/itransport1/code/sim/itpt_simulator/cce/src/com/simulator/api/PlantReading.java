/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * DESCRIPTION: Level of service structure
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
import org.omg.CORBA.Any;
import org.omg.CORBA.ORB;
import org.omg.CORBA.portable.IDLEntity;
import system.properties.StaticVariables;

/**
 *
 * @author qtp_alm
 */
public class PlantReading {
        
    private static final Logger log = 
        Logger.getLogger(EquipStatus.class.getName());
    
    public PlantReading(){
        log.info("Initializing the PlantReading structure...");
    }
    
    /**
     * Get PlantReading
     * @param sub
     * @return CMS Info
     * @throws java.sql.SQLException
     */
    public IDLEntity[] PLANT_READING_INFO(String sub) throws SQLException{
 
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
        
        PreparedStatement pStmt = StaticVariables.DB_CONN.prepareStatement(
                StaticVariables.PLANT_READING);

        pStmt.setString(1,sub);
        
        try{
            ResultSet getResult = pStmt.executeQuery();

            while (getResult.next()) {

                    PreparedStatement pNxtStmt = 
                            StaticVariables.DB_CONN.prepareStatement(
                                    StaticVariables.PLANT_READING_CODE); 
                    
                    pNxtStmt.setString(1, getResult.getString("EQUIP_TYPE"));
                    
                    ResultSet otherResult = pNxtStmt.executeQuery();
                    
                    while (otherResult.next()) {
                        Any argAny = ORB.init().create_any();
                        argAny.insert_float(
                                (float) (0 + 
                                        (Math.random() * ((1 + 6500.9) - 0))));
                        
                        CORBA_LIST.add(ST_PLANT_READING_INFO(
                                getResult.getString("EQUIP_ID"),
                                getResult.getString("EQUIP_TYPE"),
                                otherResult.getString("TAG"),argAny));
                    }
                    
                    pNxtStmt.close();

            }
            pStmt.close();
            log.info("Initializing the PlantReading structure... Created!");
            return ST_PLANT_READING_INFO(CORBA_LIST);
        }catch(SQLException e){
            pStmt.close();
            log.error("SQLException on PLANT_READING_INFO! "+e.getStackTrace());
            return null;
        }
    }
    
    /**
     * Creates PlantReading
     * @param equipID
     * @param laneID
     * @param laneType
     * @param levelCode
     * @return PlantReadingData
     */
    public itransportITPMS.PlantReadingData ST_PLANT_READING_INFO(
            String equipId, String equipType, String readingCode, Any argAny){ 

        itransportITPMS.PlantReadingData arg0 = 
                new itransportITPMS.PlantReadingData();
        arg0.equipID = equipId;
        arg0.detTime = (new Date().getTime());
        arg0.equipType = equipType;
        arg0.readingCode = readingCode;
        arg0.readingValue = argAny;
        return arg0;
    }
    
    /**
     * Create array los info
     * @param arg0
     * @return PlantReadingData[]
     */
    public itransportITPMS.PlantReadingData[] ST_PLANT_READING_INFO(
            List<IDLEntity> arg0){
        return ((itransportITPMS.PlantReadingData[])arg0.toArray(
                                (new itransportITPMS.PlantReadingData[0])));
    }
    
}
