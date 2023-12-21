/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * DESCRIPTION: Incident record for different system
 * DEVELOPER:   Harvy Torres
 * CREATED:	24 August 2012
 * 
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           9/4/2013        Initialize for enhanced structure
 *
 ***************************************************************************/

package com.simulator.api;

import itransportEA.PartnerData;
import itransportEA.TowingData;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import org.apache.log4j.Logger;
import org.omg.CORBA.portable.IDLEntity;
import system.properties.GlobalVariable;

/**
 *
 * @author qtp_alm
 */
public class IncidentRecord {
    
    public static String IR_ID;
    public static String ELS_ID1;
    public static String ELS_ID2;
    public static String TEM_AP_STATUS;
    public static String ZONE_ID;
    public static String TYPE;
    public static String START_TIME;
    public static String ROAD_NAME;
    public static String UP_POINT;
    public static String DN_POINT;
    public static String UP_LINK_ID;
    public static String DN_LINK_ID;
    public static String DIST_TO_LINK_UPNODE;
    public static String START_X_COOR;
    public static String START_Y_COOR;
    public static String END_X_COOR;
    public static String END_Y_COOR;
    public static String LOC_TYPE;
    public static String LOC_CODE;
    public static String VERI_STATE;
    public static String LANE_BLOCKAGE;
    public static String CAM_ID;
    public static String SOURCE;
    public static String SOURCE_OTH;
    public static String COMMENTS;
    public static String END_TIME;
    public static String DIR;
    public static String CAUSE;
    public static String LOC_DETAIL;
    public static String UP_NODE_ID;
    public static String DN_NODE_ID;
    public static String UP_NODE_DESC;
    public static String DN_NODE_DESC;
    public static String UP_NODE_SITE_ID;
    public static String DN_NODE_SITE_ID;
    public static String DIST_TO_UPNODE;
    public static String CONGT_STATUS;
    public static String CONGT_START_TIME;
    public static String CONGT_END_TIME;
    public static String Q_END_POINT;
    public static String Q_END_X_COOR;
    public static String Q_END_Y_COOR;
    public static String TUNNEL_X;
    public static String TUNNEL_Y;
    public static String FAX_COMMENTS;
    public static String DISPATCH_VRS_TIME;
    public static String DISPATCH_LTM_TIME;
    public static String DISPLAY_IR_ID;
    public static String NB_OF_VEH;
    public static String IMPORTANT;
    public static String MAX_Q_LENGTH;

    private final String GET_IR_STMT = 
            GlobalVariable.APP_PROPS.getValue("INSERT_IR");
    
    private static final Logger log =
                    Logger.getLogger(IncidentRecord.class.getName());

    /**
     * Init without parameters
     */
    public IncidentRecord(){
        log.info("Initializing Incident Record");
    }
    
    /**
     * Initialize the Incident Reocrds
     * @param ir_id
     * @param els_id1
     * @param els_id2
     * @param tem_ap_status
     * @param zone_id
     * @param type
     * @param start_time
     * @param road_name
     * @param up_point
     * @param dn_point
     * @param up_link_id
     * @param dn_link_id
     * @param dist_to_link_upnode
     * @param start_x_coor
     * @param start_y_coor
     * @param end_x_coor
     * @param end_y_coor
     * @param loc_type
     * @param loc_code
     * @param veri_state
     * @param lane_blockage
     * @param cam_id
     * @param source
     * @param source_oth
     * @param comments
     * @param end_time
     * @param dir
     * @param cause
     * @param loc_detail
     * @param up_node_id
     * @param dn_node_id
     * @param up_node_desc
     * @param dn_node_desc
     * @param up_node_site_id
     * @param dn_node_site_id
     * @param dist_to_upnode
     * @param congt_status
     * @param congt_start_time
     * @param congt_end_time
     * @param q_end_point
     * @param q_end_x_coor
     * @param q_end_y_coor
     * @param tunnel_x
     * @param tunnel_y
     * @param fax_comments
     * @param dispatch_vrs_time
     * @param dispatch_ltm_time
     * @param display_ir_id
     * @param nb_of_veh
     * @param important
     * @param max_q_length 
     */
    public IncidentRecord(String ir_id,String els_id1,String els_id2,
            String tem_ap_status,String zone_id,String type,String start_time,
            String road_name,String up_point,String dn_point,String up_link_id,
            String dn_link_id,String dist_to_link_upnode,String start_x_coor,
            String start_y_coor,String end_x_coor,String end_y_coor,
            String loc_type,String loc_code,String veri_state,
            String lane_blockage,String cam_id,String source,String source_oth,
            String comments,String end_time,String dir,String cause,
            String loc_detail,String up_node_id,String dn_node_id,
            String up_node_desc,String dn_node_desc,String up_node_site_id,
            String dn_node_site_id,String dist_to_upnode,String congt_status,
            String congt_start_time,String congt_end_time,String q_end_point,
            String q_end_x_coor,String q_end_y_coor,String tunnel_x,
            String tunnel_y,String fax_comments,String dispatch_vrs_time,
            String dispatch_ltm_time,String display_ir_id,String nb_of_veh,
            String important,String max_q_length){
        
        IncidentRecord.IR_ID = ir_id;
        IncidentRecord.ELS_ID1 = els_id1;
        IncidentRecord.ELS_ID2 = els_id2;
        IncidentRecord.TEM_AP_STATUS = tem_ap_status;
        IncidentRecord.ZONE_ID = zone_id;
        IncidentRecord.TYPE = type;
        IncidentRecord.START_TIME = start_time;
        IncidentRecord.ROAD_NAME = road_name;
        IncidentRecord.UP_POINT = up_point;
        IncidentRecord.DN_POINT = dn_point;
        IncidentRecord.UP_LINK_ID = up_link_id;
        IncidentRecord.DN_LINK_ID = dn_link_id;
        IncidentRecord.DIST_TO_LINK_UPNODE = dist_to_link_upnode;
        IncidentRecord.START_X_COOR = start_x_coor;
        IncidentRecord.START_Y_COOR = start_y_coor;
        IncidentRecord.END_X_COOR = end_x_coor;
        IncidentRecord.END_Y_COOR = end_y_coor;
        IncidentRecord.LOC_TYPE = loc_type;
        IncidentRecord.LOC_CODE = loc_code;
        IncidentRecord.VERI_STATE = veri_state;
        IncidentRecord.LANE_BLOCKAGE = lane_blockage;
        IncidentRecord.CAM_ID = cam_id;
        IncidentRecord.SOURCE = source;
        IncidentRecord.SOURCE_OTH = source_oth;
        IncidentRecord.COMMENTS = comments;
        IncidentRecord.END_TIME = end_time;
        IncidentRecord.DIR = dir;
        IncidentRecord.CAUSE = cause;
        IncidentRecord.LOC_DETAIL = loc_detail;
        IncidentRecord.UP_NODE_ID = up_node_id;
        IncidentRecord.DN_NODE_ID = dn_node_id;
        IncidentRecord.UP_NODE_DESC = up_node_desc;
        IncidentRecord.DN_NODE_DESC = dn_node_desc;
        IncidentRecord.UP_NODE_SITE_ID = up_node_site_id;
        IncidentRecord.DN_NODE_SITE_ID = dn_node_site_id;
        IncidentRecord.DIST_TO_UPNODE = dist_to_upnode;
        IncidentRecord.CONGT_STATUS = congt_status;
        IncidentRecord.CONGT_START_TIME = congt_start_time;
        IncidentRecord.CONGT_END_TIME = congt_end_time;
        IncidentRecord.Q_END_POINT = q_end_point;
        IncidentRecord.Q_END_X_COOR = q_end_x_coor;
        IncidentRecord.Q_END_Y_COOR = q_end_y_coor;
        IncidentRecord.TUNNEL_X = tunnel_x;
        IncidentRecord.TUNNEL_Y = tunnel_y;
        IncidentRecord.FAX_COMMENTS = fax_comments;
        IncidentRecord.DISPATCH_VRS_TIME = dispatch_vrs_time;
        IncidentRecord.DISPATCH_LTM_TIME = dispatch_ltm_time;
        IncidentRecord.DISPLAY_IR_ID = display_ir_id;
        IncidentRecord.NB_OF_VEH = nb_of_veh;
        IncidentRecord.IMPORTANT = important;
        IncidentRecord.MAX_Q_LENGTH = max_q_length;
        
    }
    
    /**
     * Inserts record to database
     */
    public void INSERT_IR_RECORD() throws SQLException{
        Connection dbConn = GlobalVariable.ORA_CONN;
        
        String insertStatement = "INSERT INTO IR_DATA (IR_ID,ELS_ID1,ELS_ID2,"
                + "TEM_AP_STATUS,ZONE_ID,TYPE,START_TIME,ROAD_NAME,UP_POINT,"
                + "DN_POINT,UP_LINK_ID,DN_LINK_ID,DIST_TO_LINK_UPNODE,"
                + "START_X_COOR,START_Y_COOR,END_X_COOR,END_Y_COOR,LOC_TYPE,"
                + "LOC_CODE,VERI_STATE,LANE_BLOCKAGE,CAM_ID,SOURCE,SOURCE_OTH,"
                + "COMMENTS,END_TIME,DIR,CAUSE,LOC_DETAIL,UP_NODE_ID,DN_NODE_ID,"
                + "UP_NODE_DESC,DN_NODE_DESC,UP_NODE_SITE_ID,DN_NODE_SITE_ID,"
                + "DIST_TO_UPNODE,CONGT_STATUS,CONGT_START_TIME,CONGT_END_TIME,"
                + "Q_END_POINT,Q_END_X_COOR,Q_END_Y_COOR,TUNNEL_X,TUNNEL_Y,"
                + "FAX_COMMENTS,DISPATCH_VRS_TIME,DISPATCH_LTM_TIME,"
                + "DISPLAY_IR_ID,NB_OF_VEH,IMPORTANT,MAX_Q_LENGTH) "
                + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,"
                + "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        
        PreparedStatement preparedStatement = 
                                    dbConn.prepareStatement(insertStatement);
        
        preparedStatement.setString(1,IR_ID);
        preparedStatement.setString(2,ELS_ID1);
        preparedStatement.setString(3,ELS_ID2);
        preparedStatement.setString(4,TEM_AP_STATUS);
        preparedStatement.setString(5,ZONE_ID);
        preparedStatement.setString(6,TYPE);
        preparedStatement.setString(7,START_TIME);
        preparedStatement.setString(8,ROAD_NAME);
        preparedStatement.setString(9,UP_POINT);
        preparedStatement.setString(10,DN_POINT);
        preparedStatement.setString(11,UP_LINK_ID);
        preparedStatement.setString(12,DN_LINK_ID);
        preparedStatement.setString(13,DIST_TO_LINK_UPNODE);
        preparedStatement.setString(14,START_X_COOR);
        preparedStatement.setString(15,START_Y_COOR);
        preparedStatement.setString(16,END_X_COOR);
        preparedStatement.setString(17,END_Y_COOR);
        preparedStatement.setString(18,LOC_TYPE);
        preparedStatement.setString(19,LOC_CODE);
        preparedStatement.setString(20,VERI_STATE);
        preparedStatement.setString(21,LANE_BLOCKAGE);
        preparedStatement.setString(22,CAM_ID);
        preparedStatement.setString(23,SOURCE);
        preparedStatement.setString(24,SOURCE_OTH);
        preparedStatement.setString(25,COMMENTS);
        preparedStatement.setString(26,END_TIME);
        preparedStatement.setString(27,DIR);
        preparedStatement.setString(28,CAUSE);
        preparedStatement.setString(29,LOC_DETAIL);
        preparedStatement.setString(30,UP_NODE_ID);
        preparedStatement.setString(31,DN_NODE_ID);
        preparedStatement.setString(32,UP_NODE_DESC);
        preparedStatement.setString(33,DN_NODE_DESC);
        preparedStatement.setString(34,UP_NODE_SITE_ID);
        preparedStatement.setString(35,DN_NODE_SITE_ID);
        preparedStatement.setString(36,DIST_TO_UPNODE);
        preparedStatement.setString(37,CONGT_STATUS);
        preparedStatement.setString(38,CONGT_START_TIME);
        preparedStatement.setString(39,CONGT_END_TIME);
        preparedStatement.setString(40,Q_END_POINT);
        preparedStatement.setString(41,Q_END_X_COOR);
        preparedStatement.setString(42,Q_END_Y_COOR);
        preparedStatement.setString(43,TUNNEL_X);
        preparedStatement.setString(44,TUNNEL_Y);
        preparedStatement.setString(45,FAX_COMMENTS);
        preparedStatement.setString(46,DISPATCH_VRS_TIME);
        preparedStatement.setString(47,DISPATCH_LTM_TIME);
        preparedStatement.setString(48,DISPLAY_IR_ID);
        preparedStatement.setString(49,NB_OF_VEH);
        preparedStatement.setString(50,IMPORTANT);
        preparedStatement.setString(51,MAX_Q_LENGTH);
        
        preparedStatement.executeUpdate();
        preparedStatement.close();
        log.debug("Insert Incident Record Completed!");

    }
    
    /**
     * Get EA Incident Record
     * @return IncidentData
     * @throws SQLException 
     */
    public IDLEntity[] EA_IR() throws SQLException{
        
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
        
        itransportEA.IncidentData ir = new itransportEA.IncidentData();
        
        Connection dbConn = GlobalVariable.ORA_CONN;
        
        PreparedStatement preparedStatement = 
                                    dbConn.prepareStatement(GET_IR_STMT);
        
        try{
            preparedStatement.setString(1, "3");

            ResultSet getResult = preparedStatement.executeQuery();

            while (getResult.next()) {

                ir.incidentID = Integer.parseInt(getResult.getString(IR_ID));
                ir.eaIncidentID = Integer.parseInt(getResult.getString(ELS_ID1));
                ir.incidentType = Byte.parseByte(getResult.getString(TYPE));
                ir.state = Byte.parseByte(getResult.getString(VERI_STATE));
                ir.startDateTime = Long.parseLong(getResult.getString(START_TIME));
                ir.endDateTime = Long.parseLong(getResult.getString(END_TIME));
                ir.congStatus = 
                        Boolean.parseBoolean(getResult.getString(CONGT_STATUS));
                ir.roadName = getResult.getString(ROAD_NAME);
                ir.direction = Byte.parseByte(getResult.getString(DIR));
                ir.upPoint = Float.parseFloat(getResult.getString(UP_POINT));
                ir.dnPoint = Float.parseFloat(getResult.getString(DN_POINT));
                ir.upNode = Integer.parseInt(getResult.getString(UP_NODE_ID));
                ir.dnNode = Integer.parseInt(getResult.getString(DN_NODE_ID));
                ir.laneBlockage = getResult.getString(LANE_BLOCKAGE);
                ir.cameraID = getResult.getString(CAM_ID);
                ir.cause = Integer.parseInt(getResult.getString(CAUSE));
                ir.source = Byte.parseByte(getResult.getString(SOURCE));
                ir.sourceOther = getResult.getString(SOURCE_OTH);
                ir.locationType = Byte.parseByte(getResult.getString(LOC_TYPE));
                ir.locationCode = Byte.parseByte(getResult.getString(LOC_CODE));
                ir.locationDetail = getResult.getString(LOC_DETAIL);
                ir.congStartDateTime = 
                        Long.parseLong(getResult.getString(CONGT_START_TIME));
                ir.congEndDateTime = 
                        Long.parseLong(getResult.getString(CONGT_END_TIME));
                ir.congEndPointKm = 
                        Float.parseFloat(getResult.getString(Q_END_POINT));
                ir.comments = getResult.getString(COMMENTS);

                IncidentRecordType ir_type = new IncidentRecordType();
                ir = ir_type.GET_EA_RECORD_TYPE(ir);

                Partner partner = new Partner(String.valueOf(ir.incidentID));
                ir.partner = (PartnerData[]) partner.Partner("EA");

                Towing tow = new Towing(String.valueOf(ir.incidentID));
                ir.towing = (TowingData[]) tow.Towing("EA");

                CORBA_LIST.add(ir);
            }

            preparedStatement.close();

            return EA_IR(CORBA_LIST);
        }catch(SQLException e){
            preparedStatement.close();
            log.error("SQLException on EA_IR! "+e.getStackTrace());
            return null;
        }
    }
        
    /**
     * Get KPE Incident Record
     * @return IncidentData
     * @throws SQLException 
     */
    public IDLEntity[] KPE_IR() throws SQLException{
        
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
        
        itransportEA.IncidentData ir = new itransportEA.IncidentData();
        
        Connection dbConn = GlobalVariable.ORA_CONN;
        
        PreparedStatement preparedStatement = 
                                    dbConn.prepareStatement(GET_IR_STMT);
        
        try{
            preparedStatement.setString(1, "3");

            ResultSet getResult = preparedStatement.executeQuery();

            while (getResult.next()) {

                ir.incidentID = Integer.parseInt(getResult.getString(IR_ID));
                ir.eaIncidentID = Integer.parseInt(getResult.getString(ELS_ID1));
                ir.incidentType = Byte.parseByte(getResult.getString(TYPE));
                ir.state = Byte.parseByte(getResult.getString(VERI_STATE));
                ir.startDateTime = Long.parseLong(getResult.getString(START_TIME));
                ir.endDateTime = Long.parseLong(getResult.getString(END_TIME));
                ir.congStatus = 
                        Boolean.parseBoolean(getResult.getString(CONGT_STATUS));
                ir.roadName = getResult.getString(ROAD_NAME);
                ir.direction = Byte.parseByte(getResult.getString(DIR));
                ir.upPoint = Float.parseFloat(getResult.getString(UP_POINT));
                ir.dnPoint = Float.parseFloat(getResult.getString(DN_POINT));
                ir.upNode = Integer.parseInt(getResult.getString(UP_NODE_ID));
                ir.dnNode = Integer.parseInt(getResult.getString(DN_NODE_ID));
                ir.laneBlockage = getResult.getString(LANE_BLOCKAGE);
                ir.cameraID = getResult.getString(CAM_ID);
                ir.cause = Integer.parseInt(getResult.getString(CAUSE));
                ir.source = Byte.parseByte(getResult.getString(SOURCE));
                ir.sourceOther = getResult.getString(SOURCE_OTH);
                ir.locationType = Byte.parseByte(getResult.getString(LOC_TYPE));
                ir.locationCode = Byte.parseByte(getResult.getString(LOC_CODE));
                ir.locationDetail = getResult.getString(LOC_DETAIL);
                ir.congStartDateTime = 
                        Long.parseLong(getResult.getString(CONGT_START_TIME));
                ir.congEndDateTime = 
                        Long.parseLong(getResult.getString(CONGT_END_TIME));
                ir.congEndPointKm = 
                        Float.parseFloat(getResult.getString(Q_END_POINT));
                ir.comments = getResult.getString(COMMENTS);

                IncidentRecordType ir_type = new IncidentRecordType();
                ir = ir_type.GET_EA_RECORD_TYPE(ir);

                Partner partner = new Partner(String.valueOf(ir.incidentID));
                ir.partner = (PartnerData[]) partner.Partner("EA");

                Towing tow = new Towing(String.valueOf(ir.incidentID));
                ir.towing = (TowingData[]) tow.Towing("EA");

                CORBA_LIST.add(ir);
            }
            preparedStatement.close();
            return EA_IR(CORBA_LIST);
        }catch(SQLException e){
            preparedStatement.close();
            log.error("SQLException on KPE_IR! "+e.getStackTrace());
            return null;
        }
    }
    
    /**
     * Create array partner
     * @param arg0
     * @return PartnerData[]
     */
    private itransportEA.IncidentData[] EA_IR(List<IDLEntity> arg0){
        itransportEA.IncidentData[] arg =
                ((itransportEA.IncidentData[])arg0.toArray(
                                (new itransportEA.IncidentData[0])));
        return arg;
    }
    
    /**
     * Get ST Incident Record
     * @return IncidentData
     * @throws SQLException 
     */
    public IDLEntity[] ST_IR() throws SQLException{
        
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
        
        itransportITPMS.IncidentData ir = new itransportITPMS.IncidentData();
        
        Connection dbConn = GlobalVariable.ORA_CONN;
        
        PreparedStatement preparedStatement = 
                                    dbConn.prepareStatement(GET_IR_STMT);
        
        try{
            preparedStatement.setString(1, "3");

            ResultSet getResult = preparedStatement.executeQuery();

            while (getResult.next()) {

                ir.incidentID = Integer.parseInt(getResult.getString(IR_ID));
                ir.stIncidentID = Integer.parseInt(getResult.getString(ELS_ID1));
                ir.incidentType = Byte.parseByte(getResult.getString(TYPE));
                ir.state = Byte.parseByte(getResult.getString(VERI_STATE));
                ir.startDateTime = Long.parseLong(getResult.getString(START_TIME));
                ir.endDateTime = Long.parseLong(getResult.getString(END_TIME));
                ir.congStatus = 
                        Boolean.parseBoolean(getResult.getString(CONGT_STATUS));
                ir.roadName = getResult.getString(ROAD_NAME);
                ir.direction = Byte.parseByte(getResult.getString(DIR));
                ir.upPoint = Float.parseFloat(getResult.getString(UP_POINT));
                ir.dnPoint = Float.parseFloat(getResult.getString(DN_POINT));
                ir.laneBlockage = getResult.getString(LANE_BLOCKAGE);
                ir.cameraID = getResult.getString(CAM_ID);
                ir.cause = Integer.parseInt(getResult.getString(CAUSE));
                ir.source = Byte.parseByte(getResult.getString(SOURCE));
                ir.sourceOther = getResult.getString(SOURCE_OTH);
                ir.locationType = Byte.parseByte(getResult.getString(LOC_TYPE));
                ir.locationCode = Byte.parseByte(getResult.getString(LOC_CODE));
                ir.locationDetail = getResult.getString(LOC_DETAIL);
                ir.congStartDateTime = 
                        Long.parseLong(getResult.getString(CONGT_START_TIME));
                ir.congEndDateTime = 
                        Long.parseLong(getResult.getString(CONGT_END_TIME));
                ir.congEndPointKm = 
                        Float.parseFloat(getResult.getString(Q_END_POINT));
                ir.comments = getResult.getString(COMMENTS);

                IncidentRecordType ir_type = new IncidentRecordType();
                ir = ir_type.GET_ST_RECORD_TYPE(ir);

                Partner partner = new Partner(String.valueOf(ir.incidentID));
                ir.partner = (itransportITPMS.PartnerData[]) partner.Partner("ST");

                Towing tow = new Towing(String.valueOf(ir.incidentID));
                ir.towing = (itransportITPMS.TowingData[]) tow.Towing("ST");

                CORBA_LIST.add(ir);
            }

            preparedStatement.close();

            return EA_IR(CORBA_LIST);
        }catch(SQLException e){
            preparedStatement.close();
            log.error("SQLException on EA_IR! "+e.getStackTrace());
            return null;
        }
    }
    
    /**
     * Create array partner
     * @param arg0
     * @return PartnerData[]
     */
    private itransportITPMS.IncidentData[] ST_IR(List<IDLEntity> arg0){
        itransportITPMS.IncidentData[] arg =
                ((itransportITPMS.IncidentData[])arg0.toArray(
                                (new itransportITPMS.IncidentData[0])));
        return arg;
    }
}
