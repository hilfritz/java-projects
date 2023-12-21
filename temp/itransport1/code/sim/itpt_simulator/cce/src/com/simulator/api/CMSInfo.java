/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * DESCRIPTION: PGS Car park structure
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
public class CMSInfo {

    private static final Logger log = 
        Logger.getLogger(EquipStatus.class.getName());
    
    public CMSInfo(){
        log.info("Initializing the PGS CMS Info structure...");
    }
    
    /**
     * Get PGS Carpark Data
     * @param isPast
     * @param timeStamp
     * @return CMSInfoData[]
     * @throws java.sql.SQLException
     */
    public IDLEntity[] CMS_INFO(boolean isPast, long timeStamp) 
            throws SQLException{
 
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
        
        PreparedStatement pStmt = StaticVariables.DB_CONN.
                                        prepareStatement(
                                                StaticVariables.CMS_INFO);

        try{
            ResultSet getResult = pStmt.executeQuery();

            while (getResult.next()) {
                CORBA_LIST.add(EA_CMS_INFO(
                        StaticVariables.RAND.nextInt(50 + 100),
                        StaticVariables.RAND.nextInt(0 + 100),
                        getResult.getString("CMS_ID"),
                        timeStamp));    
            }
            pStmt.close();
            log.info("Initializing the PGS CMS Info structure... Created!");
            return EA_CMS_INFO(CORBA_LIST);
        }catch(SQLException e){
            pStmt.close();
            log.error("SQLException on CMS_INFO! "+e.getStackTrace());
            return null;
        }
    }
    
    /**
     * Creates CMS Info
     * @param avaiLots
     * @param capacity
     * @param cmsID
     * @return CMSInfoData
     */
    private itransportEA.CMSInfoData EA_CMS_INFO(int avaiLots, 
            int capacity, String cmsID, long detTime){ 
        itransportEA.CMSInfoData arg0 = new itransportEA.CMSInfoData();
        arg0.avaiLots = avaiLots;
        arg0.capacity = capacity;
        arg0.cmsID = cmsID;
        arg0.detTime = detTime == 0 ? (new Date().getTime()) : detTime;
        return arg0;
    }   
    
    /**
     * Create array cms info
     * @param arg0
     * @return CMSInfoData[]
     */
    private itransportEA.CMSInfoData[] EA_CMS_INFO(List<IDLEntity> arg0){
        return ((itransportEA.CMSInfoData[])arg0.toArray(
                                (new itransportEA.CMSInfoData[0])));
    }
    
}
