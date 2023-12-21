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
import org.omg.CORBA.portable.IDLEntity;
import system.properties.StaticVariables;

/**
 *
 * @author qtp_alm
 */
public class LOS {
        
    private static final Logger log = 
        Logger.getLogger(EquipStatus.class.getName());
    
    public LOS(){
        log.info("Initializing the LOS structure...");
    }
    
    
    /**
     * Get LOS
     * @return CMS Info
     * @throws java.sql.SQLException
     */
    public IDLEntity[] LOS_INFO() throws SQLException{
 
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
        
        PreparedStatement pStmt = StaticVariables.DB_CONN.prepareStatement(
                StaticVariables.LOS_INFO);

        try{
            ResultSet getResult = pStmt.executeQuery();

            while (getResult.next()) {

                CORBA_LIST.add(EA_LOS_INFO(getResult.getString("EQUIPID"),
                        getResult.getString("LANEID"),
                        getResult.getString("LANTYPE"),
                        getResult.getString("LEVELCODE")));

            }
            pStmt.close();
            log.info("Initializing the LOS structure... Created!");
            return EA_LOS_INFO(CORBA_LIST);
        }catch(SQLException e){
            pStmt.close();
            log.error("SQLException on LOS_INFO! "+e.getStackTrace());
            return null;
        }
    }
    
    /**
     * Creates LOS
     * @param equipID
     * @param laneID
     * @param laneType
     * @param levelCode
     * @return LOSData
     */
    private itransportEA.LOSData EA_LOS_INFO(String equipId, 
            String laneId, String laneType, String levelCode){ 
        itransportEA.LOSData arg0 = new itransportEA.LOSData();
        arg0.equipID = equipId;
        arg0.laneID = Byte.parseByte(laneId);
        arg0.laneType = Byte.parseByte(laneType);
        arg0.levelCode =  Byte.parseByte(levelCode);
        arg0.detTime = (new Date().getTime());
        return arg0;
    }
    
    /**
     * Create array los info
     * @param arg0
     * @return LOSData[]
     */
    private itransportEA.LOSData[] EA_LOS_INFO(
            List<IDLEntity> arg0){
        return ((itransportEA.LOSData[])arg0.toArray(
                                (new itransportEA.LOSData[0])));
    }
    
}
