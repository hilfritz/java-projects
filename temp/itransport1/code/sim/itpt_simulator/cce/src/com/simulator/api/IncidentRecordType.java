/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * DESCRIPTION: Incident record type 
 * DEVELOPER:   Harvy Torres
 * CREATED:	24 August 2012
 * 
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           9/4/2013        Initialize for enhanced structure
 *
 ***************************************************************************/

package com.simulator.api;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import org.apache.log4j.Logger;
import org.omg.CORBA.portable.IDLEntity;
import system.properties.GlobalVariable;

/**
 *
 * @author qtp_alm
 */
public class IncidentRecordType {
    
    public static String ACC_TYPE;
    public static String ACC_TYPE_OTH;
    public static String ROAD_STATE;
    public static String FATAL_NO;
    public static String SERIOUS_NO;
    public static String SLIGHT_NO;
    public static String TIME_OF_REMOVAL;
    public static String DAMAGE;
    public static String DANGER_TYPE;
    public static String DANGER_TYPE_OTH;
    public static String WK_PERMIT_NO;
    public static String CONTRACT_COMPANY;
    public static String SITE_SUPER_NAME;
    public static String SITE_SUPER_NO;
    public static String RD_WK_TYPE;
    public static String RD_WK_TYPE_DESC;
    public static String VALUABLE;
    public static String CL_BY_TP;
    public static String CL_TP_OFFICER;
    public static String OTH;
    public static String BREAKDOWN_TYPE;
    public static String BREAKDOWN_TYPE_OTH;
    public static String OBSTACLE_TYPE;
    public static String OBSTACLE_TYPE_OTH;
    public static String TRAFFIC_STATE;
    public static String WEATHER_EVENT;
    public static String WEATHER_DETAIL;
    public static String OPINION;
    public static String VISIBILITY;

    private static final String PARTNER_QUERY = 
                    GlobalVariable.APP_PROPS.getValue("PARTNER");
    
    private static final String TOWING_QUERY = 
                    GlobalVariable.APP_PROPS.getValue("TOWING");
    
    private static final Logger log =
                Logger.getLogger(IncidentRecordType.class.getName());

    /**
     * Init without parameters
     */
    public IncidentRecordType(){
        log.info("Initializing Incident Record Type");
    }
    
    /**
     * Gets the IR Type information
     * @param acc_type
     * @param acc_type_oth
     * @param road_state
     * @param fatal_no
     * @param serious_no
     * @param slight_no
     * @param time_of_removal
     * @param damage
     * @param danger_type
     * @param danger_type_oth
     * @param wk_permit_no
     * @param contract_company
     * @param site_super_name
     * @param site_super_no
     * @param rd_wk_type
     * @param rd_wk_type_desc
     * @param valuable
     * @param cl_by_tp
     * @param cl_tp_officer
     * @param oth
     * @param breakdown_type
     * @param breakdown_type_oth
     * @param obstacle_type
     * @param obstacle_type_oth
     * @param traffic_state
     * @param weather_event
     * @param weather_detail
     * @param opinion
     * @param visibility 
     */
    public IncidentRecordType(String acc_type,String acc_type_oth,
            String road_state,String fatal_no,String serious_no,
            String slight_no,String time_of_removal,String damage,
            String danger_type,String danger_type_oth,String wk_permit_no,
            String contract_company,String site_super_name,String site_super_no,
            String rd_wk_type,String rd_wk_type_desc,String valuable,
            String cl_by_tp,String cl_tp_officer,String oth,
            String breakdown_type,String breakdown_type_oth,
            String obstacle_type,String obstacle_type_oth,String traffic_state,
            String weather_event,String weather_detail,String opinion,
            String visibility){
        
        IncidentRecordType.ACC_TYPE = acc_type;
        IncidentRecordType.ACC_TYPE_OTH = acc_type_oth;
        IncidentRecordType.ROAD_STATE = road_state;
        IncidentRecordType.FATAL_NO = fatal_no;
        IncidentRecordType.SERIOUS_NO = serious_no;
        IncidentRecordType.SLIGHT_NO = slight_no;
        IncidentRecordType.TIME_OF_REMOVAL = time_of_removal;
        IncidentRecordType.DAMAGE = damage;
        IncidentRecordType.DANGER_TYPE = danger_type;
        IncidentRecordType.DANGER_TYPE_OTH = danger_type_oth;
        IncidentRecordType.WK_PERMIT_NO = wk_permit_no;
        IncidentRecordType.CONTRACT_COMPANY = contract_company;
        IncidentRecordType.SITE_SUPER_NAME = site_super_name;
        IncidentRecordType.SITE_SUPER_NO = site_super_no;
        IncidentRecordType.RD_WK_TYPE = rd_wk_type;
        IncidentRecordType.RD_WK_TYPE_DESC = rd_wk_type_desc;
        IncidentRecordType.VALUABLE = valuable;
        IncidentRecordType.CL_BY_TP = cl_by_tp;
        IncidentRecordType.CL_TP_OFFICER = cl_tp_officer;
        IncidentRecordType.OTH = oth;
        IncidentRecordType.BREAKDOWN_TYPE = breakdown_type;
        IncidentRecordType.BREAKDOWN_TYPE_OTH = breakdown_type_oth;
        IncidentRecordType.OBSTACLE_TYPE = obstacle_type;
        IncidentRecordType.OBSTACLE_TYPE_OTH = obstacle_type_oth;
        IncidentRecordType.TRAFFIC_STATE = traffic_state;
        IncidentRecordType.WEATHER_EVENT = weather_event;
        IncidentRecordType.WEATHER_DETAIL = weather_detail;
        IncidentRecordType.OPINION = opinion;
        IncidentRecordType.VISIBILITY = visibility;
        
    }
    
    public itransportEA.IncidentData GET_EA_RECORD_TYPE(
            itransportEA.IncidentData ir) throws SQLException{
        
        Connection dbConn = GlobalVariable.ORA_CONN;
        
        String selectIrStatement = "SELECT A.ACC_TYPE,A.ACC_TYPE_OTH,"
                + "A.ROAD_STATE,A.FATAL_NO,A.SERIOUS_NO,A.SLIGHT_NO,"
                + "A.TIME_OF_REMOVAL,A.DAMAGE,A.DANGER_TYPE,A.DANGER_TYPE_OTH,"
                + "B.WK_PERMIT_NO,B.CONTRACT_COMPANY,B.SITE_SUPER_NAME,"
                + "B.SITE_SUPER_NO,B.RD_WK_TYPE,B.RD_WK_TYPE_DESC,C.VALUABLE,"
                + "C.CL_BY_TP,C.CL_TP_OFFICER,C.OTH,D.BREAKDOWN_TYPE,"
                + "D.BREAKDOWN_TYPE_OTH,E.OBSTACLE_TYPE,E.OBSTACLE_TYPE_OTH,"
                + "F.TRAFFIC_STATE,G.WEATHER_EVENT,G.WEATHER_DETAIL,G.OPINION,"
                + "G.VISIBILITY "
                 + "FROM IR_DATA_ACC A, IR_DATA_RDWK B, IR_DATA_UNATTEND_VEH C, "
                + "IR_DATA_BREAKDOWN D, IR_DATA_OBSTACLE E, IR_DATA_SLOWTRAF F, "
                + "IR_DATA_WEATHER G WHERE A.IR_ID=B.IR_ID AND B.IR_ID=C.IR_ID "
                + "AND C.IR_ID=D.IR_ID AND D.IR_ID=E.IR_ID AND E.IR_ID=F.IR_ID "
                + "AND F.IR_ID=G.IR_ID AND A.IR_ID=?";
        
        PreparedStatement preparedStatement = 
                                    dbConn.prepareStatement(selectIrStatement);
        
        preparedStatement.setString(1, String.valueOf(ir.incidentID));
        
        ResultSet getResult = preparedStatement.executeQuery();

        while (getResult.next()) {
            
            ir.accidentType = Byte.parseByte(getResult.getString("ACC_TYPE"));
            ir.accidentTypeOther = getResult.getString("ACC_TYPE_OTH");
            ir.roadState = Byte.parseByte(getResult.getString("ROAD_STATE"));
            ir.fatalNo = Short.parseShort(getResult.getString("FATAL_NO"));
            ir.seriousNo = Short.parseShort(getResult.getString("SERIOUS_NO"));
            ir.slightNo = Short.parseShort(getResult.getString("SLIGHT_NO"));
            ir.timeOfRemoval = Long.parseLong(getResult.getString("TIME_OF_REMOVAL"));
            ir.damage = getResult.getString("DAMAGE");
            ir.dangerType = Byte.parseByte(getResult.getString("DANGER_TYPE"));
            ir.dangerTypeOther = getResult.getString("DANGER_TYPE_OTH");
            ir.workPermitNo = getResult.getString("WK_PERMIT_NO");
            ir.contractCompany = getResult.getString("CONTRACT_COMPANY");
            ir.supervisorName = getResult.getString("SITE_SUPER_NAME");
            ir.supervisorContactNo = getResult.getString("SITE_SUPER_NO");
            ir.roadWorkType = Byte.parseByte(getResult.getString("RD_WK_TYPE"));
            ir.roadWorkTypeOther = getResult.getString("RD_WK_TYPE_DESC");
            ir.valuable = getResult.getString("VALUABLE");
            ir.clearByTP = Boolean.parseBoolean(getResult.getString("CL_BY_TP"));
            ir.clearTPOfficer = getResult.getString("CL_TP_OFFICER");
            ir.unattendedVehicleOther = getResult.getString("OTH");
            ir.breakDownType = Byte.parseByte(getResult.getString("BREAKDOWN_TYPE"));
            ir.breakDownTypeOther = getResult.getString("BREAKDOWN_TYPE_OTH");
            ir.obstacleType = Short.parseShort(getResult.getString("OBSTACLE_TYPE"));
            ir.obstacleTypeOther = getResult.getString("OBSTACLE_TYPE_OTH");
            ir.trafficState = Byte.parseByte(getResult.getString("TRAFFIC_STATE"));
            ir.weatherEvent = Byte.parseByte(getResult.getString("WEATHER_EVENT"));
            ir.weatherDetail = Byte.parseByte(getResult.getString("WEATHER_DETAIL"));
            ir.opinion = Byte.parseByte(getResult.getString("OPINION"));
            ir.visibility = Byte.parseByte(getResult.getString("VISIBILITY"));
        }

        preparedStatement.close();
        return ir;
        
    }
    
    public itransportITPMS.IncidentData GET_ST_RECORD_TYPE(
            itransportITPMS.IncidentData ir) throws SQLException{
        
        Connection dbConn = GlobalVariable.ORA_CONN;
        
        String selectIrStatement = "SELECT A.ACC_TYPE,A.ACC_TYPE_OTH,"
                + "A.ROAD_STATE,A.FATAL_NO,A.SERIOUS_NO,A.SLIGHT_NO,"
                + "A.TIME_OF_REMOVAL,A.DAMAGE,A.DANGER_TYPE,A.DANGER_TYPE_OTH,"
                + "B.WK_PERMIT_NO,B.CONTRACT_COMPANY,B.SITE_SUPER_NAME,"
                + "B.SITE_SUPER_NO,B.RD_WK_TYPE,B.RD_WK_TYPE_DESC,C.VALUABLE,"
                + "C.CL_BY_TP,C.CL_TP_OFFICER,C.OTH,D.BREAKDOWN_TYPE,"
                + "D.BREAKDOWN_TYPE_OTH,E.OBSTACLE_TYPE,E.OBSTACLE_TYPE_OTH,"
                + "F.TRAFFIC_STATE,G.WEATHER_EVENT,G.WEATHER_DETAIL,G.OPINION,"
                + "G.VISIBILITY "
                 + "FROM IR_DATA_ACC A, IR_DATA_RDWK B, IR_DATA_UNATTEND_VEH C, "
                + "IR_DATA_BREAKDOWN D, IR_DATA_OBSTACLE E, IR_DATA_SLOWTRAF F, "
                + "IR_DATA_WEATHER G WHERE A.IR_ID=B.IR_ID AND B.IR_ID=C.IR_ID "
                + "AND C.IR_ID=D.IR_ID AND D.IR_ID=E.IR_ID AND E.IR_ID=F.IR_ID "
                + "AND F.IR_ID=G.IR_ID AND A.IR_ID=?";
        
        PreparedStatement preparedStatement = 
                                    dbConn.prepareStatement(selectIrStatement);
        
        preparedStatement.setString(1, String.valueOf(ir.incidentID));
        
        ResultSet getResult = preparedStatement.executeQuery();

        while (getResult.next()) {
            
            ir.accidentType = Byte.parseByte(getResult.getString("ACC_TYPE"));
            ir.accidentTypeOther = getResult.getString("ACC_TYPE_OTH");
            ir.roadState = Byte.parseByte(getResult.getString("ROAD_STATE"));
            ir.fatalNo = Short.parseShort(getResult.getString("FATAL_NO"));
            ir.seriousNo = Short.parseShort(getResult.getString("SERIOUS_NO"));
            ir.slightNo = Short.parseShort(getResult.getString("SLIGHT_NO"));
            ir.timeOfRemoval = Long.parseLong(getResult.getString("TIME_OF_REMOVAL"));
            ir.damage = getResult.getString("DAMAGE");
            ir.dangerType = Byte.parseByte(getResult.getString("DANGER_TYPE"));
            ir.dangerTypeOther = getResult.getString("DANGER_TYPE_OTH");
            ir.workPermitNo = getResult.getString("WK_PERMIT_NO");
            ir.contractCompany = getResult.getString("CONTRACT_COMPANY");
            ir.supervisorName = getResult.getString("SITE_SUPER_NAME");
            ir.supervisorContactNo = getResult.getString("SITE_SUPER_NO");
            ir.roadWorkType = Byte.parseByte(getResult.getString("RD_WK_TYPE"));
            ir.roadWorkTypeOther = getResult.getString("RD_WK_TYPE_DESC");
            ir.valuable = getResult.getString("VALUABLE");
            ir.clearByTP = Boolean.parseBoolean(getResult.getString("CL_BY_TP"));
            ir.clearTPOfficer = getResult.getString("CL_TP_OFFICER");
            ir.unattendedVehicleOther = getResult.getString("OTH");
            ir.breakDownType = Byte.parseByte(getResult.getString("BREAKDOWN_TYPE"));
            ir.breakDownTypeOther = getResult.getString("BREAKDOWN_TYPE_OTH");
            ir.obstacleType = Short.parseShort(getResult.getString("OBSTACLE_TYPE"));
            ir.obstacleTypeOther = getResult.getString("OBSTACLE_TYPE_OTH");
            ir.trafficState = Byte.parseByte(getResult.getString("TRAFFIC_STATE"));
            ir.weatherEvent = Byte.parseByte(getResult.getString("WEATHER_EVENT"));
            ir.weatherDetail = Byte.parseByte(getResult.getString("WEATHER_DETAIL"));
            ir.opinion = Byte.parseByte(getResult.getString("OPINION"));
            ir.visibility = Byte.parseByte(getResult.getString("VISIBILITY"));
        }

        preparedStatement.close();
        return ir;
        
    }
    
}
