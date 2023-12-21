/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * DESCRIPTION: Incident tow type 
 * DEVELOPER:   Harvy Torres
 * CREATED:	24 August 2012
 * 
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           9/4/2013        Initialize for enhanced structure
 *
 ***************************************************************************/

package com.simulator.api;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import org.apache.log4j.Logger;
import org.omg.CORBA.portable.IDLEntity;
import system.properties.StaticVariables;

/**
 *
 * @author qtp_alm
 */
public class Partner {

    private static final Logger log = 
        Logger.getLogger(EquipStatus.class.getName());
    
    private final String IR_ID;
    
    /**
     * Partner initialization
     * @param ir_id
     * @throws SQLException
     */
    public Partner(String ir_id) throws SQLException{
        log.info("Initializing partner structure...");
        this.IR_ID = ir_id;
    }
    
    /**
     * Partner array structure
     * @param sys
     * @return PartnerData[]
     * @throws SQLException 
     */
    public IDLEntity[] Partner(String sys) throws SQLException{
         
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
        
        PreparedStatement pStmt = StaticVariables.DB_CONN.
                                    prepareStatement(StaticVariables.PARTNER);

        pStmt.setString(1, IR_ID);
        
        try{
            ResultSet getResult = pStmt.executeQuery();

            while (getResult.next()) {

                if(sys.equals("EA")){
                    CORBA_LIST.add(EA_PARTNER(
                            getResult.getString("ARRI_DATE") == null ? 
                                    "0" : getResult.getString("ARRI_DATE"),
                            getResult.getString("DEPART_DATE") == null ? 
                                    "0" : getResult.getString("DEPART_DATE"),
                            getResult.getString("NOTIFY_DATE") == null ? 
                                    "0" : getResult.getString("NOTIFY_DATE"),
                            getResult.getString("OFFICER_NAME") == null ? 
                                    "" : getResult.getString("OFFICER_NAME"),
                            getResult.getString("TYPE") == null ? 
                                    "6" : getResult.getString("TYPE"),
                            getResult.getString("VEH_NUM") == null ? 
                                    "" : getResult.getString("VEH_NUM")));
                }else if(sys.equals("ST")){
                    CORBA_LIST.add(ST_PARTNER(
                            getResult.getString("ARRI_DATE") == null ? 
                                    "0" : getResult.getString("ARRI_DATE"),
                            getResult.getString("DEPART_DATE") == null ? 
                                    "0" : getResult.getString("DEPART_DATE"),
                            getResult.getString("NOTIFY_DATE") == null ? 
                                    "0" : getResult.getString("NOTIFY_DATE"),
                            getResult.getString("OFFICER_NAME") == null ? 
                                    "" : getResult.getString("OFFICER_NAME"),
                            getResult.getString("TYPE") == null ? 
                                    "6" : getResult.getString("TYPE"),
                            getResult.getString("VEH_NUM") == null ? 
                                    "" : getResult.getString("VEH_NUM")));
                }

            }
            pStmt.close();
            log.info("Initializing partner structure... Created!");
            if(sys.equals("EA")){
                return EA_PARTNER(CORBA_LIST);
            }else if(sys.equals("ST")){
                return ST_PARTNER(CORBA_LIST);
            }else{
                return null;
            }
            
        }catch(SQLException e){
            pStmt.close();
            log.error("SQLException on Partner! "+e.getStackTrace());
            return null;
        }
    }
    
    /**
     * Create Partner
     * @param arrivalDateTime
     * @param departDateTime
     * @param notifyDateTime
     * @param officerName
     * @param partnerType
     * @param vehicleNo
     * @return PartnerData
     */
    private itransportEA.PartnerData EA_PARTNER(String arrivalDateTime, 
            String departDateTime, String notifyDateTime, String officerName,
            String partnerType, String vehicleNo){ 
        itransportEA.PartnerData arg0 = new itransportEA.PartnerData();
        arg0.arrivalDateTime = Long.parseLong(arrivalDateTime);
        arg0.departDateTime = Long.parseLong(departDateTime);
        arg0.notifyDateTime = Long.parseLong(notifyDateTime);
        arg0.officerName = officerName;
        arg0.partnerType = Byte.parseByte(partnerType);
        arg0.vehicleNo = vehicleNo;
        return arg0;
    }
    
    /**
     * Create Partner
     * @param arrivalDateTime
     * @param departDateTime
     * @param notifyDateTime
     * @param officerName
     * @param partnerType
     * @param vehicleNo
     * @return PartnerData
     */
    private itransportITPMS.PartnerData ST_PARTNER(String arrivalDateTime, 
            String departDateTime, String notifyDateTime, String officerName,
            String partnerType, String vehicleNo){ 
        itransportITPMS.PartnerData arg0 = new itransportITPMS.PartnerData();
        arg0.arrivalDateTime = Long.parseLong(arrivalDateTime);
        arg0.departDateTime = Long.parseLong(departDateTime);
        arg0.notifyDateTime = Long.parseLong(notifyDateTime);
        arg0.officerName = officerName;
        arg0.partnerType = Byte.parseByte(partnerType);
        arg0.vehicleNo = vehicleNo;
        return arg0;
    }
    
    /**
     * Create array partner
     * @param arg0
     * @return PartnerData[]
     */
    private itransportEA.PartnerData[] EA_PARTNER(
            List<IDLEntity> arg0){
        return ((itransportEA.PartnerData[])arg0.toArray(
                                (new itransportEA.PartnerData[0])));
    }
    
    /**
     * Create array partner
     * @param arg0
     * @return PartnerData[]
     */
    private itransportITPMS.PartnerData[] ST_PARTNER(
            List<IDLEntity> arg0){
        return ((itransportITPMS.PartnerData[])arg0.toArray(
                                (new itransportITPMS.PartnerData[0])));
    }
    
}
