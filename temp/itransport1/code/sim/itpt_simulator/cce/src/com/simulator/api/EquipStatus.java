/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * DESCRIPTION: Equipment status structure
 * DEVELOPER:   Harvy Torres
 * CREATED:	14 April 2014
 * 
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           4/14/2014       Initialization to synchronize the structure
 *                                  message
 *
 ***************************************************************************/

package com.simulator.api;

import com.simulator.connections.st.CorbaEquipStruct;
import itransportITPMS.AVMSMsgPageDataHelper;
import itransportITPMS.EVMSMsgPageDataHelper;
import itransportITPMS.TMDMsgPageDataHelper;
import itransportITPMS.stAVMS_CurrDimLvlHelper;
import itransportITPMS.stEVMS_CurrDimLvlHelper;
import itransportITPMS.stLUS_CurrDimLvlHelper;
import itransportITPMS.stRBBI_CurrMsgHelper;
import itransportITPMS.stRBIW_CurrMsgHelper;
import itransportITPMS.stTMD_CurrDimLvlHelper;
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
 * @author htorres
 */
public class EquipStatus {
    
    private static final Logger log = 
        Logger.getLogger(EquipStatus.class.getName());
    
    public EquipStatus(){
        log.info("Initializing the equipment status structure...");
    }
    
    
    /**
     * Get EA Equipment Status
     * @param system
     * @param subSystem
     * @param isEquip
     * @return Equipment Status
     * @throws java.sql.SQLException
     */
    public IDLEntity[] EQUIP_STATUS(String system, String subSystem, 
            boolean isEquip) throws SQLException{
 
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
        
         PreparedStatement pStmt = null;
        
        if (isEquip){
            pStmt = StaticVariables.DB_CONN.prepareStatement(
                                            StaticVariables.EQUIP_STATUS_EQUIP);            
        }else{
            pStmt = StaticVariables.DB_CONN.prepareStatement(
                                            StaticVariables.EQUIP_STATUS);
        }
        
        if(system.equals("ST")){
            pStmt = StaticVariables.DB_CONN.prepareStatement(
                                        StaticVariables.EQUIP_STATUS_EQUIP_CODE);
        }
        
        try{
            pStmt.setString(1, system);
            pStmt.setString(2, subSystem);

            ResultSet getResult = pStmt.executeQuery();

            while (getResult.next()) {

                if(system.equals("EA")){
                    CORBA_LIST.add(EA_EQUIP_STATUS(
                            getResult.getString("EQUIP_TYPE"),
                            getResult.getString("EQUIP_ID"),
                            getResult.getString("STATUS_CODE"),
                            getResult.getString("STATUS_VALUE")));
                }else if(system.equals("ST")){
                    CORBA_LIST.add(ST_EQUIP_STATUS(
                            getResult.getString("EQUIP_TYPE"),
                            getResult.getString("EQUIP_ID"),
                            getResult.getString("TAG")));
                }
            }
            pStmt.close();
            log.info("Initializing the equipment status structure... Created!");
            if(system.equals("EA")){
                return EA_EQUIP_STATUS(CORBA_LIST);
            }else if(system.equals("ST")){
                return ST_EQUIP_STATUS(CORBA_LIST);
            }
            return null;
        }catch(SQLException e){
            pStmt.close();
            log.error("SQLException on EQUIP_STATUS! "+e.getStackTrace());
            return null;
        }
    }
    
    public IDLEntity[] EA_EQUIP_STATUS_POLL() throws SQLException{
 
        String[] subSystem = {"EA","PGS","RCS"};
        
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();

        PreparedStatement pStmt = StaticVariables.DB_CONN.prepareStatement(
                StaticVariables.EQUIP_STATUS);
        
        try{
            for(String sub:subSystem){
                pStmt.setString(1, "EA");
                pStmt.setString(2, sub);

                ResultSet getResult = pStmt.executeQuery();

                while (getResult.next()) {

                    CORBA_LIST.add(EA_EQUIP_STATUS(
                            getResult.getString("EQUIP_TYPE"),
                            getResult.getString("EQUIP_ID"),
                            getResult.getString("STATUS_CODE"),
                            getResult.getString("STATUS_VALUE")));

                }    
            }
            pStmt.close();
            log.info("Initializing the equipment status structure... Created!");
            return EA_EQUIP_STATUS(CORBA_LIST);
        }catch(SQLException e){
            pStmt.close();
            log.error("SQLException on EA_EQUIP_STATUS_POLL! "+e.getStackTrace());
            return null;
        }
    }
    
    /**
     * Creates equipment status corba structure
     * @param equipType
     * @param equipId
     * @param statusCode
     * @param statusValue
     * @return EquipStatusData
     */
    public itransportEA.EquipStatusData EA_EQUIP_STATUS(String equipType, 
            String equipId, String statusCode, String statusValue){ 
        itransportEA.EquipStatusData arg0 = 
                                        new itransportEA.EquipStatusData();
        arg0.equipType = equipType;
        arg0.detTime = (new Date().getTime());
        arg0.equipID = equipId;
        arg0.statusCode = statusCode;
        arg0.statusValue = Integer.parseInt(statusValue);
        return arg0;
    }
    
    /**
     * Create array equipment status
     * @param arg0
     * @return EquipStatusData[]
     */
    private itransportEA.EquipStatusData[] EA_EQUIP_STATUS(
            List<IDLEntity> arg0){
        return ((itransportEA.EquipStatusData[])arg0.toArray(
                                (new itransportEA.EquipStatusData[0])));
    }
    
        
    /**
     * Creates equipment status corba structure
     * @param equipType
     * @param equipId
     * @param statusCode
     * @return EquipStatusData
     * @throws java.sql.SQLException
     */
    public itransportITPMS.EquipStatusData ST_EQUIP_STATUS(String equipType, 
            String equipId, String statusCode) 
            throws SQLException{ 
        
        Any argAny = ORB.init().create_any();
        
        if (equipType.equals("JFNG") && statusCode.equals("MODE-EXEC-STATUS")){
            argAny.insert_string("100");
            
        }else if (equipType.equals("JFNG") && 
                statusCode.equals("CURRENT-MODE")){
            argAny.insert_string("100");
            
        }else if (equipType.equals("JFNG") && 
                statusCode.equals("SUGGESTED-MODE")){
            argAny.insert_string("100");
            
        }else if (equipType.equals("AVMS") && 
                statusCode.equals("GET_DISP_MSG")){
            AVMSMsgPageDataHelper.insert(argAny, 
                    CorbaEquipStruct.insert_avms_msg_page_data(
                            "T", "Please|Drive|Safely", false, (short)0));
            
        }else if (equipType.equals("AVMS") && 
                statusCode.equals("GET_DIM_LVL")){
            stAVMS_CurrDimLvlHelper.insert(argAny, 
                    CorbaEquipStruct.insert_avms_curr_dimlvl((short)0,(byte)0));
            
        }else if (equipType.equals("EVMS") && 
                statusCode.equals("GET_DISP_MSG")){
            EVMSMsgPageDataHelper.insert(argAny, 
                    CorbaEquipStruct.insert_evms_msg_page_data(
                            "T", "Please|Drive|Safely", false, (short)0));
            
        }else if (equipType.equals("EVMS") && 
                statusCode.equals("GET_DIM_LVL")){
            stEVMS_CurrDimLvlHelper.insert(argAny, 
                    CorbaEquipStruct.insert_evms_curr_dimlvl((short)0,(byte)0));
            
        }else if (equipType.equals("TMD") && 
                statusCode.equals("GET_DISP_MSG")){
            TMDMsgPageDataHelper.insert(argAny, 
                    CorbaEquipStruct.insert_tmd_msg_page_data(
                            "T", "Please|Drive|Safely", false, (short)0));
            
        }else if (equipType.equals("TMD") && 
                statusCode.equals("GET_DIM_LVL")){
            stTMD_CurrDimLvlHelper.insert(argAny, 
                    CorbaEquipStruct.insert_tmd_curr_dimlvl((short)0,(byte)0));
            
        }else if (equipType.equals("LUS") && 
                statusCode.equals("DISP_ASP")){
            argAny.insert_short((short)0);
            
        }else if (equipType.equals("LUS") && 
                statusCode.equals("GET_DIM_LVL")){
            stLUS_CurrDimLvlHelper.insert(argAny,
                    CorbaEquipStruct.insert_lus_curr_dimlvl((short)0,(byte)0));
            
        }else if (equipType.equals("RBBI") && 
                statusCode.equals("MSG_LIST")){
            stRBBI_CurrMsgHelper.insert(argAny, 
                    CorbaEquipStruct.insert_rbbi_curr_msg((short)200, 
                            (short)2));
            
        }else if (equipType.equals("RBIW") && 
                statusCode.equals("MSG_LIST")){
            stRBIW_CurrMsgHelper.insert(argAny, 
                    CorbaEquipStruct.insert_rbiw_curr_msg((short)100, 
                            (short)1));
            
        }else{
            argAny.insert_string("0");
        }
        
        itransportITPMS.EquipStatusData arg0 = 
                                        new itransportITPMS.EquipStatusData();
        arg0.equipType = equipType;
        arg0.detTime = (new Date().getTime());
        arg0.equipID = equipId;
        arg0.statusCode = statusCode;
        arg0.statusValue = argAny;
        
        return arg0;
    }
    
    /**
     * Creates equipment status corba structure
     * @param equipType
     * @param equipId
     * @param statusCode
     * @param argAny
     * @return EquipStatusData
     * @throws java.sql.SQLException
     */
    public itransportITPMS.EquipStatusData ST_EQUIP_STATUS(String equipType, 
            String equipId, String statusCode, Any argAny) 
            throws SQLException{ 
        
        itransportITPMS.EquipStatusData arg0 = 
                                        new itransportITPMS.EquipStatusData();
        arg0.equipType = equipType;
        arg0.detTime = (new Date().getTime());
        arg0.equipID = equipId;
        arg0.statusCode = statusCode;
        arg0.statusValue = argAny;
        
        return arg0;
    }
    
    /**
     * Create array equipment status
     * @param arg0
     * @return EquipStatusData[]
     */
    public itransportITPMS.EquipStatusData[] ST_EQUIP_STATUS(
            List<IDLEntity> arg0){
        return ((itransportITPMS.EquipStatusData[])arg0.toArray(
                                (new itransportITPMS.EquipStatusData[0])));
    }
    
}
