/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * DESCRIPTION: Incident partner type 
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
public class Towing {
            
    private static final Logger log = 
        Logger.getLogger(EquipStatus.class.getName());
    
    private final String IR_ID;
    
    /**
     * Towing initialization
     * @param ir_id
     * @throws SQLException 
     */
    public Towing(String ir_id) throws SQLException{
        log.info("Initializing towing structure...");
        this.IR_ID = ir_id;
    }
    
    /**
     * Towing array structure
     * @param sys
     * @return Array Towing
     * @throws SQLException 
     */
    public IDLEntity[] Towing(String sys) throws SQLException{
         
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
        
        PreparedStatement pStmt = StaticVariables.DB_CONN.
                                    prepareStatement(StaticVariables.TOWING);

        try{
            pStmt.setString(1, IR_ID);

            ResultSet getResult = pStmt.executeQuery();

            while (getResult.next()) {

                if (sys.equals("EA")){
                    CORBA_LIST.add(EA_TOWING(
                            getResult.getString("ARRI_DATE") == null ? 
                                    "0" : getResult.getString("ARRI_DATE"),
                            getResult.getString("DEPART_DATE") == null ? 
                                    "0" : getResult.getString("DEPART_DATE"),
                            getResult.getString("NOTIFY_DATE") == null ? 
                                    "0" : getResult.getString("NOTIFY_DATE"),
                            getResult.getString("OFFICER_NAME") == null ? 
                                    "" : getResult.getString("OFFICER_NAME"),
                            getResult.getString("CAR_PARK_NO") == null ? 
                                    "" : getResult.getString("CAR_PARK_NO"),
                            getResult.getString("TC_REPORT_NO") == null ? 
                                    "" : getResult.getString("TC_REPORT_NO"),
                            getResult.getString("TOWED_VEH_CAT") == null ? 
                                    "4" : getResult.getString("TOWED_VEH_CAT"),
                            getResult.getString("TOWED_VEH_NO") == null ? 
                                    "" : getResult.getString("TOWED_VEH_NO"),
                            getResult.getString("TOWING_COMPANY") == null ? 
                                    "" : getResult.getString("TOWING_COMPANY"),
                            getResult.getString("TOWING_TYPE") == null ? 
                                    "4" : getResult.getString("TOWING_TYPE"),
                            getResult.getString("TOWING_VEH_CAT") == null ? 
                                    "4" : getResult.getString("TOWING_VEH_CAT"),
                            getResult.getString("TOWING_VEH_NO") == null ? 
                                    "" : getResult.getString("TOWING_VEH_NO")));
                    
                }else if(sys.equals("ST")){
                    CORBA_LIST.add(ST_TOWING(
                            getResult.getString("ARRI_DATE") == null ? 
                                    "0" : getResult.getString("ARRI_DATE"),
                            getResult.getString("DEPART_DATE") == null ? 
                                    "0" : getResult.getString("DEPART_DATE"),
                            getResult.getString("NOTIFY_DATE") == null ? 
                                    "0" : getResult.getString("NOTIFY_DATE"),
                            getResult.getString("OFFICER_NAME") == null ? 
                                    "" : getResult.getString("OFFICER_NAME"),
                            getResult.getString("CAR_PARK_NO") == null ? 
                                    "" : getResult.getString("CAR_PARK_NO"),
                            getResult.getString("TC_REPORT_NO") == null ? 
                                    "" : getResult.getString("TC_REPORT_NO"),
                            getResult.getString("TOWED_VEH_CAT") == null ? 
                                    "4" : getResult.getString("TOWED_VEH_CAT"),
                            getResult.getString("TOWED_VEH_NO") == null ? 
                                    "" : getResult.getString("TOWED_VEH_NO"),
                            getResult.getString("TOWING_COMPANY") == null ? 
                                    "" : getResult.getString("TOWING_COMPANY"),
                            getResult.getString("TOWING_TYPE") == null ? 
                                    "4" : getResult.getString("TOWING_TYPE"),
                            getResult.getString("TOWING_VEH_CAT") == null ? 
                                    "4" : getResult.getString("TOWING_VEH_CAT"),
                            getResult.getString("TOWING_VEH_NO") == null ? 
                                    "" : getResult.getString("TOWING_VEH_NO")));
                }
            }
            pStmt.close();
            log.info("Initializing towing structure... Created!");
            if(sys.equals("EA")){
                return EA_TOWING(CORBA_LIST);
            }else if(sys.equals("ST")){
                return ST_TOWING(CORBA_LIST);
            }
            
            return null;
        }catch(SQLException e){
            pStmt.close();
            log.error("SQLException on Towing! "+e.getStackTrace());
            return null;
        }
    }
    
    /**
     * Create Towing
     * @param arrivalDateTime
     * @param departDateTime
     * @param notifyDateTime
     * @param officerName
     * @param partnerType
     * @param vehicleNo
     * @return TowingData
     */
    private itransportEA.TowingData EA_TOWING(String arrivalDateTime, 
            String departDateTime, String notifyDateTime, String officerName,
            String carParkNo, String reportNo, String towedVehicleCat,
            String towedVehicleNo, String towingCompany, String towingType,
            String towingVehicleCat, String towingVehicleNo){ 
        itransportEA.TowingData arg0 = new itransportEA.TowingData();
        arg0.arrivalDateTime = Long.parseLong(arrivalDateTime);
        arg0.departDateTime = Long.parseLong(departDateTime);
        arg0.notifyDateTime = Long.parseLong(notifyDateTime);
        arg0.officerName = officerName;
        arg0.carParkNo = carParkNo;
        arg0.reportNo = reportNo;
        arg0.towedVehicleCat = Byte.parseByte(towedVehicleCat);
        arg0.towedVehicleNo = towedVehicleNo;
        arg0.towingCompany = towingCompany;
        arg0.towingType = Byte.parseByte(towingType);
        arg0.towingVehicleCat = Byte.parseByte(towingVehicleCat);
        arg0.towingVehicleNo = towingVehicleNo;
        return arg0;
    }
    
    /**
     * Create array towing
     * @param arg0
     * @return TowingData[]
     */
    private itransportEA.TowingData[] EA_TOWING(
            List<IDLEntity> arg0){
        itransportEA.TowingData[] arg =
                ((itransportEA.TowingData[])arg0.toArray(
                                (new itransportEA.TowingData[0])));
        return arg;
    }
    
    /**
     * Create Towing
     * @param arrivalDateTime
     * @param departDateTime
     * @param notifyDateTime
     * @param officerName
     * @param partnerType
     * @param vehicleNo
     * @return TowingData
     */
    private itransportITPMS.TowingData ST_TOWING(String arrivalDateTime, 
            String departDateTime, String notifyDateTime, String officerName,
            String carParkNo, String reportNo, String towedVehicleCat,
            String towedVehicleNo, String towingCompany, String towingType,
            String towingVehicleCat, String towingVehicleNo){ 
        itransportITPMS.TowingData arg0 = new itransportITPMS.TowingData();
        arg0.arrivalDateTime = Long.parseLong(arrivalDateTime);
        arg0.departDateTime = Long.parseLong(departDateTime);
        arg0.notifyDateTime = Long.parseLong(notifyDateTime);
        arg0.officerName = officerName;
        arg0.carParkNo = carParkNo;
        arg0.reportNo = reportNo;
        arg0.towedVehicleCat = Byte.parseByte(towedVehicleCat);
        arg0.towedVehicleNo = towedVehicleNo;
        arg0.towingCompany = towingCompany;
        arg0.towingType = Byte.parseByte(towingType);
        arg0.towingVehicleCat = Byte.parseByte(towingVehicleCat);
        arg0.towingVehicleNo = towingVehicleNo;
        return arg0;
    }
    
    /**
     * Create array towing
     * @param arg0
     * @return TowingData[]
     */
    private itransportITPMS.TowingData[] ST_TOWING(
            List<IDLEntity> arg0){
        return ((itransportITPMS.TowingData[])arg0.toArray(
                                (new itransportITPMS.TowingData[0])));
    }
}
