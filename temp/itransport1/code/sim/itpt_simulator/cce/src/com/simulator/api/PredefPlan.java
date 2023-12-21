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

import itransportITPMS.PPCmdData;
import itransportITPMS.RemoteCtrlData;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import org.apache.log4j.Logger;
import org.omg.CORBA.portable.IDLEntity;
import system.properties.GlobalVariable;

/**
 *
 * @author qtp_alm
 */
public class PredefPlan {
        
    private String ppDesc;
    private int ppID;
    private short ppType;
    private int externalID;
    private short inhibition;
    private short fireMode;
    private short deactivation;
    private PPCmdData[] cmdList;
            
    private static PreparedStatement PredefPlan_INFO_STMT = null;
    
    private static final String PredefPlan_INFO_QUERY = 
                        GlobalVariable.APP_PROPS.getValue("PredefPlanINFO");
    
    private static final Logger log = 
        Logger.getLogger(EquipStatus.class.getName());
    
    public PredefPlan(){
        log.info("Initializing the PredefPlan structure...");
    }
    
    public PredefPlan(int ppID){
        log.info("Initializing the PredefPlan structure...");
        this.ppID = ppID;
    }
    
    public PredefPlan(int ppID, String ppDesc, short ppType, int externalID, short inhibition,
            short fireMode, short deactivation, PPCmdData[] cmdList){
        log.info("Initializing the PredefPlan structure...");
        this.ppID = ppID;
        this.ppDesc = ppDesc;
        this.ppType = ppType;
        this.externalID = externalID;
        this.inhibition = inhibition;
        this.fireMode = fireMode;
        this.deactivation = deactivation;
        this.cmdList = cmdList;
        
    }
    
    
    /**
     * Inserts record to database
     */
    public void INSERT_PP_RECORD() throws SQLException{
        Connection dbConn = GlobalVariable.ORA_CONN;
        
        String insertStatement = "INSERT INTO PREDEF_PLAN (PP_ID," +
                    "PP,PP_TYPE,EXTERNAL_ID,INHIBITION,FIRE_MODE," +
                    "DEACTIVATION) "
                + "VALUES (?,?,?,?,?,?,?)";
        
        PreparedStatement preparedStatement = 
                                    dbConn.prepareStatement(insertStatement);
        
        preparedStatement.setInt(1,ppID);
        preparedStatement.setString(2,ppDesc);
        preparedStatement.setInt(3,ppType);
        preparedStatement.setInt(4,externalID);
        preparedStatement.setInt(5,inhibition);
        preparedStatement.setInt(6,fireMode);
        preparedStatement.setInt(7,deactivation);
        
        preparedStatement.executeUpdate();
        
        insertStatement = "INSERT INTO PREDEF_PLAN_DETAIL (PP_ID," +
                    "CMD_NO,SYS_ID,CTRL_TYPE,EQUIP_SITE_ID,CMD_PARA," +
                    "CONFIRM, ACK) "
                + "VALUES (?,?,?,?,?,?,?,?)";
        
        preparedStatement.close();
        
        PreparedStatement preparedStatements = dbConn.prepareStatement(insertStatement);
         
        for(PPCmdData eachData:cmdList){
            preparedStatements.setInt(1,ppID);
            preparedStatements.setInt(2,eachData.cmdID);
            preparedStatements.setString(3,eachData.sysID);
            preparedStatements.setString(4,eachData.ctrl.cmdCode);
            preparedStatements.setString(5,eachData.ctrl.equipID);
            preparedStatements.setString(6,eachData.ctrl.cmdValue.extract_string());
            preparedStatements.setInt(7,0);
            preparedStatements.setInt(8,0);
            preparedStatements.executeUpdate();
        }
        
        preparedStatements.close();
        log.debug("Insert Predef Plan Completed!");
    }
    
    /**
     * Updates record to database
     */
    public void UPDATE_PP_RECORD() throws SQLException{
        Connection dbConn = GlobalVariable.ORA_CONN;
        
        String deleteStatement = "DELETE FROM PREDEF_PLAN WHERE PP_ID LIKE ?";
        String deleteDetailStatement = "DELETE FROM PREDEF_PLAN_DETAIL WHERE PP_ID LIKE ?";
        
        String insertStatement = "INSERT INTO PREDEF_PLAN (PP_ID," +
                    "PP,PP_TYPE,EXTERNAL_ID,INHIBITION,FIRE_MODE," +
                    "DEACTIVATION) "
                + "VALUES (?,?,?,?,?,?,?)";
        
        PreparedStatement preparedStatement = 
                                    dbConn.prepareStatement(deleteStatement);
        preparedStatement.setInt(1,ppID);
        preparedStatement.executeUpdate();
        
        preparedStatement = dbConn.prepareStatement(deleteDetailStatement);
        preparedStatement.setInt(1,ppID);
        preparedStatement.executeUpdate();
        
        preparedStatement = dbConn.prepareStatement(insertStatement);
        
        preparedStatement.setInt(1,ppID);
        preparedStatement.setString(2,ppDesc);
        preparedStatement.setInt(3,ppType);
        preparedStatement.setInt(4,externalID);
        preparedStatement.setInt(5,inhibition);
        preparedStatement.setInt(6,fireMode);
        preparedStatement.setInt(7,deactivation);
        
        preparedStatement.executeUpdate();
        
        insertStatement = "INSERT INTO PREDEF_PLAN_DETAIL (PP_ID," +
                    "CMD_NO,SYS_ID,CTRL_TYPE,EQUIP_SITE_ID,CMD_PARA," +
                    "CONFIRM, ACK) "
                + "VALUES (?,?,?,?,?,?,?,?)";
        
        preparedStatement = dbConn.prepareStatement(insertStatement);
         
        for(PPCmdData eachData:cmdList){
            preparedStatement.setInt(1,ppID);
            preparedStatement.setInt(2,eachData.cmdID);
            preparedStatement.setString(3,eachData.sysID);
            preparedStatement.setString(4,eachData.ctrl.cmdCode);
            preparedStatement.setString(5,eachData.ctrl.equipID);
            preparedStatement.setString(6,eachData.ctrl.cmdValue.extract_string());
            preparedStatement.setInt(7,0);
            preparedStatement.setInt(8,0);
            preparedStatement.executeUpdate();
        }
        
        preparedStatement.close();
        log.debug("Update Predef Plan Completed!");

    }
    
    
    /**
     * Updates record to database
     */
    public void DELETE_PP_RECORD() throws SQLException{
        Connection dbConn = GlobalVariable.ORA_CONN;
        
        String deleteStatement = "DELETE FROM PREDEF_PLAN WHERE PP_ID LIKE ?";
        String deleteDetailStatement = "DELETE FROM PREDEF_PLAN_DETAIL WHERE PP_ID LIKE ?";
        
        PreparedStatement preparedStatement = 
                                    dbConn.prepareStatement(deleteStatement);
        preparedStatement.setInt(1,ppID);
        preparedStatement.executeUpdate();
        
        preparedStatement = dbConn.prepareStatement(deleteDetailStatement);
        preparedStatement.setInt(1,ppID);
        preparedStatement.executeUpdate();
        log.debug("Delete Predef Plan Completed!");
        
    }
    
    /**
     * Get PredefPlan
     * @return CMS Info
     * @throws java.sql.SQLException
     */
    public IDLEntity[] PredefPlan_INFO() throws SQLException{
 
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
        
        PredefPlan_INFO_STMT = GlobalVariable.ORA_CONN.
                                        prepareStatement(PredefPlan_INFO_QUERY);

        ResultSet getResult = PredefPlan_INFO_STMT.executeQuery();

        while (getResult.next()) {



        }

        PredefPlan_INFO_STMT.close();
        
        return EA_PREDEF_PLAN_INFO(CORBA_LIST);
        
    }
    
    /**
     * Creates PredefPlan
     * @param equipID
     * @param laneID
     * @param laneType
     * @param levelCode
     * @return PredefPlanData
     */
    private itransportEA.PredefPlanData EA_PREDEF_PLAN_INFO(String equipId, 
            String laneId, String laneType, String levelCode){ 
        itransportEA.PredefPlanData arg0 = new itransportEA.PredefPlanData();
        
        return arg0;
    }
    
    
    private itransportEA.PPCmdData EA_PP_CMD_PLAN_INFO(String equipId, 
            String laneId, String laneType, String levelCode){ 
        itransportEA.PPCmdData arg0 = new itransportEA.PPCmdData();
        
        return arg0;
    }
    
    
    private itransportEA.RemoteCtrlData EA_REMOTE_CTRL_INFO(String equipId, 
            String laneId, String laneType, String levelCode){ 
        
        itransportEA.RemoteCtrlData arg0 = new itransportEA.RemoteCtrlData();
        
        
        return arg0;
    }
    
    /**
     * Equipment Status
     * @param equipId
     * @param equipType
     * @param statusCode
     * @param statusValue
     * @return EquipStatusData
     */
    private itransportEA.EquipStatusData EA_EQUIP_STATUS_INFO(String equipId, 
            String equipType, String statusCode, String statusValue){ 
        
        itransportEA.EquipStatusData arg0 = new itransportEA.EquipStatusData();
        arg0.detTime = (new Date().getTime());
        arg0.equipID = equipId;
        arg0.equipType = equipType;
        arg0.statusCode = statusCode;
        arg0.statusValue = Integer.parseInt(statusValue);
        
        return arg0;
    }
    
    /**
     * Create array los info
     * @param arg0
     * @return PredefPlanData[]
     */
    private itransportEA.PredefPlanData[] EA_PREDEF_PLAN_INFO(
            List<IDLEntity> arg0){
        itransportEA.PredefPlanData[] arg =
                ((itransportEA.PredefPlanData[])arg0.toArray(
                                (new itransportEA.PredefPlanData[0])));
        return arg;
    }
    
    /**
     * Predef plan commands
     * @param arg0
     * @return 
     */
    private itransportEA.PPCmdData[] EA_PP_CMD_PLAN_INFO(
            List<IDLEntity> arg0){
        itransportEA.PPCmdData[] arg =
                ((itransportEA.PPCmdData[])arg0.toArray(
                                (new itransportEA.PPCmdData[0])));
        return arg;
    }
    
}
