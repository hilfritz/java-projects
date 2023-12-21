/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.simulator.api;

import com.simulator.connections.st.CorbaEquipStruct;
import itransportITPMS.AVMSMsgPageData;
import itransportITPMS.AVMSMsgPageDataHelper;
import itransportITPMS.EVMSMsgPageData;
import itransportITPMS.EVMSMsgPageDataHelper;
import itransportITPMS.TMDMsgPageData;
import itransportITPMS.TMDMsgPageDataHelper;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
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
public class VmsLibrary {
            
    private static final Logger log = 
        Logger.getLogger(VmsMessage.class.getName());
    
    public VmsLibrary(){
        log.info("Initializing the vms library structure...");
    }
    
    /**
     * VMS Message
     * @param allType
     * @return VMSMsgData[]
     * @throws SQLException 
     */
    public IDLEntity[] VMS_MSG(String[] allType) throws SQLException {
        
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
                        
        PreparedStatement arg0 = StaticVariables.DB_CONN.prepareStatement(
                                            StaticVariables.ST_AVMS_LIBRARY);
        
        try{
            for(String equipType:allType){

                if (equipType.equals("AVMS")){
                    arg0 = StaticVariables.DB_CONN.prepareStatement(
                                            StaticVariables.ST_AVMS_LIBRARY);
                }else if (equipType.equals("EVMS")){
                    arg0 = StaticVariables.DB_CONN.prepareStatement(
                                            StaticVariables.ST_EVMS_LIBRARY);
                }else if (equipType.equals("TMD")){
                    arg0 = StaticVariables.DB_CONN.prepareStatement(
                                            StaticVariables.ST_TMD_LIBRARY);
                }

                ResultSet getResult = arg0.executeQuery();

                while (getResult.next()) {

                    Any argAny = ORB.init().create_any();

                    String pg_fl = getResult.getString("PAGE_FLAG");
                    String pg_msg = getResult.getString("PAGE_MSG");
                    String fl_md = getResult.getString("FLASH_MODE");

                    if (equipType.equals("AVMS")){
                        if((pg_fl.split("/").length > 1) && 
                                (pg_msg.split("/").length > 1) && 
                                (fl_md.split("/").length > 1)){

                            for(int x=0; x<pg_fl.split("/").length;x++){
                                AVMSMsgPageDataHelper.insert(argAny, 
                                    CorbaEquipStruct.insert_avms_msg_page_data(
                                            pg_fl.split("/")[x],
                                            pg_msg.split("/")[x],
                                            Boolean.parseBoolean(
                                                    fl_md.split("/")[x]), 
                                            (short)0));

                                CORBA_LIST.add(VMS_MSG(
                                        getResult.getString("CATEGORY_LABEL"),
                                        equipType,
                                        getResult.getString("EXPRESSWAY_CODE"),
                                        getResult.getString("INHIBITION"),argAny));
                            }

                        }else{
                            AVMSMsgPageDataHelper.insert(argAny, 
                                CorbaEquipStruct.insert_avms_msg_page_data(
                                        pg_fl,pg_msg,Boolean.parseBoolean(fl_md), 
                                        (short)0));

                            CORBA_LIST.add(VMS_MSG(
                                    getResult.getString("CATEGORY_LABEL"),equipType,
                                    getResult.getString("EXPRESSWAY_CODE"),
                                    getResult.getString("INHIBITION"),argAny));
                        }

                    }else if (equipType.equals("EVMS")){
                        if((pg_fl.split("/").length > 1) && 
                                (pg_msg.split("/").length > 1) && 
                                (fl_md.split("/").length > 1)){

                            for(int x=0; x<pg_fl.split("/").length;x++){
                                EVMSMsgPageDataHelper.insert(argAny, 
                                    CorbaEquipStruct.insert_evms_msg_page_data(
                                            pg_fl.split("/")[x],
                                            pg_msg.split("/")[x],
                                            Boolean.parseBoolean(
                                                    fl_md.split("/")[x]), 
                                            (short)0));

                                CORBA_LIST.add(VMS_MSG(
                                        getResult.getString("CATEGORY_LABEL"),
                                        equipType,
                                        getResult.getString("EXPRESSWAY_CODE"),
                                        getResult.getString("INHIBITION"),argAny));
                            }

                        }else{
                            EVMSMsgPageDataHelper.insert(argAny, 
                                CorbaEquipStruct.insert_evms_msg_page_data(
                                        pg_fl,pg_msg,Boolean.parseBoolean(fl_md), 
                                        (short)0));

                            CORBA_LIST.add(VMS_MSG(
                                    getResult.getString("CATEGORY_LABEL"),equipType,
                                    getResult.getString("EXPRESSWAY_CODE"),
                                    getResult.getString("INHIBITION"),argAny));
                        }

                    }else if (equipType.equals("TMD")){
                        if((pg_fl.split("/").length > 1) && 
                                (pg_msg.split("/").length > 1) && 
                                (fl_md.split("/").length > 1)){

                            for(int x=0; x<pg_fl.split("/").length;x++){
                                TMDMsgPageDataHelper.insert(argAny, 
                                    CorbaEquipStruct.insert_tmd_msg_page_data(
                                            pg_fl.split("/")[x],
                                            pg_msg.split("/")[x],
                                            Boolean.parseBoolean(
                                                    fl_md.split("/")[x]), 
                                            (short)0));

                                CORBA_LIST.add(VMS_MSG(
                                        getResult.getString("CATEGORY_LABEL"),
                                        equipType,
                                        getResult.getString("EXPRESSWAY_CODE"),
                                        getResult.getString("INHIBITION"),argAny));
                            }

                        }else{
                            TMDMsgPageDataHelper.insert(argAny, 
                                CorbaEquipStruct.insert_tmd_msg_page_data(
                                        pg_fl,pg_msg,Boolean.parseBoolean(fl_md), 
                                        (short)0));

                            CORBA_LIST.add(VMS_MSG(
                                    getResult.getString("CATEGORY_LABEL"),equipType,
                                    getResult.getString("EXPRESSWAY_CODE"),
                                    getResult.getString("INHIBITION"),argAny));
                        }

                    }

                }
                arg0.close();
            }
            log.debug("Initializing the vms message structure... Created!");
            return VMS_MSG(CORBA_LIST);
        }catch(SQLException e){
            arg0.close();
            log.error("SQLException on VMS_MSG! "+e.getStackTrace());
            return null;
        }
    }
    
    /**
     * 
     * @param categoryId
     * @param equipType
     * @param ewayCode
     * @return
     * @throws SQLException 
     */
    public IDLEntity[] VMS_MSG(short categoryId, String equipType,
            String ewayCode) throws SQLException {
        
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
                        
        PreparedStatement arg0 = StaticVariables.DB_CONN.prepareStatement(
                                        StaticVariables.ST_AVMS_CAT_LIBRARY);
        
        try{

            if (equipType.equals("AVMS")){
                arg0 = StaticVariables.DB_CONN.prepareStatement(
                                        StaticVariables.ST_AVMS_CAT_LIBRARY);
            }else if (equipType.equals("EVMS")){
                arg0 = StaticVariables.DB_CONN.prepareStatement(
                                        StaticVariables.ST_EVMS_CAT_LIBRARY);
            }else if (equipType.equals("TMD")){
                arg0 = StaticVariables.DB_CONN.prepareStatement(
                                        StaticVariables.ST_TMD_CAT_LIBRARY);
            }
            
            arg0.setShort(1, categoryId);
            arg0.setString(2,ewayCode);

            ResultSet getResult = arg0.executeQuery();

            while (getResult.next()) {

                Any argAny = ORB.init().create_any();

                String pg_fl = getResult.getString("PAGE_FLAG");
                String pg_msg = getResult.getString("PAGE_MSG");
                String fl_md = getResult.getString("FLASH_MODE");

                if (equipType.equals("AVMS")){
                    if((pg_fl.split("/").length > 1) && 
                            (pg_msg.split("/").length > 1) && 
                            (fl_md.split("/").length > 1)){

                        for(int x=0; x<pg_fl.split("/").length;x++){
                            AVMSMsgPageDataHelper.insert(argAny, 
                                CorbaEquipStruct.insert_avms_msg_page_data(
                                        pg_fl.split("/")[x],
                                        pg_msg.split("/")[x],
                                        Boolean.parseBoolean(
                                                fl_md.split("/")[x]), 
                                        (short)0));

                            CORBA_LIST.add(VMS_MSG(
                                    getResult.getString("CATEGORY_LABEL"),
                                    equipType,
                                    getResult.getString("EXPRESSWAY_CODE"),
                                    getResult.getString("INHIBITION"),argAny));
                        }

                    }else{
                        AVMSMsgPageDataHelper.insert(argAny, 
                            CorbaEquipStruct.insert_avms_msg_page_data(
                                    pg_fl,pg_msg,Boolean.parseBoolean(fl_md), 
                                    (short)0));

                        CORBA_LIST.add(VMS_MSG(
                                getResult.getString("CATEGORY_LABEL"),equipType,
                                getResult.getString("EXPRESSWAY_CODE"),
                                getResult.getString("INHIBITION"),argAny));
                    }

                }else if (equipType.equals("EVMS")){
                    if((pg_fl.split("/").length > 1) && 
                            (pg_msg.split("/").length > 1) && 
                            (fl_md.split("/").length > 1)){

                        for(int x=0; x<pg_fl.split("/").length;x++){
                            EVMSMsgPageDataHelper.insert(argAny, 
                                CorbaEquipStruct.insert_evms_msg_page_data(
                                        pg_fl.split("/")[x],
                                        pg_msg.split("/")[x],
                                        Boolean.parseBoolean(
                                                fl_md.split("/")[x]), 
                                        (short)0));

                            CORBA_LIST.add(VMS_MSG(
                                    getResult.getString("CATEGORY_LABEL"),
                                    equipType,
                                    getResult.getString("EXPRESSWAY_CODE"),
                                    getResult.getString("INHIBITION"),argAny));
                        }

                    }else{
                        EVMSMsgPageDataHelper.insert(argAny, 
                            CorbaEquipStruct.insert_evms_msg_page_data(
                                    pg_fl,pg_msg,Boolean.parseBoolean(fl_md), 
                                    (short)0));

                        CORBA_LIST.add(VMS_MSG(
                                getResult.getString("CATEGORY_LABEL"),equipType,
                                getResult.getString("EXPRESSWAY_CODE"),
                                getResult.getString("INHIBITION"),argAny));
                    }

                }else if (equipType.equals("TMD")){
                    if((pg_fl.split("/").length > 1) && 
                            (pg_msg.split("/").length > 1) && 
                            (fl_md.split("/").length > 1)){

                        for(int x=0; x<pg_fl.split("/").length;x++){
                            TMDMsgPageDataHelper.insert(argAny, 
                                CorbaEquipStruct.insert_tmd_msg_page_data(
                                        pg_fl.split("/")[x],
                                        pg_msg.split("/")[x],
                                        Boolean.parseBoolean(
                                                fl_md.split("/")[x]), 
                                        (short)0));

                            CORBA_LIST.add(VMS_MSG(
                                    getResult.getString("CATEGORY_LABEL"),
                                    equipType,
                                    getResult.getString("EXPRESSWAY_CODE"),
                                    getResult.getString("INHIBITION"),argAny));
                        }

                    }else{
                        TMDMsgPageDataHelper.insert(argAny, 
                            CorbaEquipStruct.insert_tmd_msg_page_data(
                                    pg_fl,pg_msg,Boolean.parseBoolean(fl_md), 
                                    (short)0));

                        CORBA_LIST.add(VMS_MSG(
                                getResult.getString("CATEGORY_LABEL"),equipType,
                                getResult.getString("EXPRESSWAY_CODE"),
                                getResult.getString("INHIBITION"),argAny));
                    }

                }

            }
            arg0.close();
            log.debug("Initializing the vms message structure... Created!");
            return VMS_MSG(CORBA_LIST);
        }catch(SQLException e){
            arg0.close();
            log.error("SQLException on VMS_MSG! "+e.getStackTrace());
            return null;
        }
    }
    
    /**
     * Updates VMS Library
     * @param vms
     * @throws SQLException 
     */
    public void VMS_MSG(itransportITPMS.VMSMsgData[] vms) throws SQLException {
        
        short seq = 0;
        
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();

        PreparedStatement arg = StaticVariables.DB_CONN.prepareStatement(
                                        StaticVariables.GET_SEQ_AVMS_LIBRARY);
        try{

            if (vms[0].equipType.equals("AVMS")){
                arg = StaticVariables.DB_CONN.prepareStatement(
                                        StaticVariables.GET_SEQ_AVMS_LIBRARY);
            }else if (vms[0].equipType.equals("EVMS")){
                arg = StaticVariables.DB_CONN.prepareStatement(
                                        StaticVariables.GET_SEQ_AVMS_LIBRARY);
            }else if (vms[0].equipType.equals("TMD")){
                arg = StaticVariables.DB_CONN.prepareStatement(
                                        StaticVariables.GET_SEQ_AVMS_LIBRARY);
            }

            ResultSet getSeq = arg.executeQuery();

            while (getSeq.next()) {
                seq = getSeq.getShort("CATEGORY_LABEL");
            }
            seq++;
            arg.close();
        }catch(SQLException e){
            arg.close();
            log.error("SQLException on VMS_MSG! "+e.getStackTrace());
        }

        PreparedStatement arg0 = StaticVariables.DB_CONN.prepareStatement(
                                      StaticVariables.ST_AVMS_LIBRARY);  
        
        try{

            if (vms[0].equipType.equals("AVMS")){

                for(itransportITPMS.VMSMsgData v:vms){
                    AVMSMsgPageData arg1 = 
                            AVMSMsgPageDataHelper.extract(v.pages);
                    
                    PreparedStatement updateStatement = 
                        StaticVariables.DB_CONN.prepareStatement(
                                        StaticVariables.INSERT_AVMS_LIBRARY);
                    
                    updateStatement.setInt(1,seq);        
                    updateStatement.setString(2,v.expresswayCode);
                    updateStatement.setShort(3,Short.parseShort(v.categoryID));
                    updateStatement.setInt(4,(v.inhibition == false ? 0:1));
                    updateStatement.setString(5,arg1.msgType);
                    updateStatement.setString(6,arg1.msg);
                    updateStatement.setString(7,String.valueOf(
                            arg1.flashing == false ? 0:1));
                    updateStatement.executeUpdate();
                    updateStatement.close();
                    seq++;
                } 
                
            }else if (vms[0].equipType.equals("EVMS")){

                for(itransportITPMS.VMSMsgData v:vms){
                    EVMSMsgPageData arg1 = 
                            EVMSMsgPageDataHelper.extract(v.pages);
                    
                    PreparedStatement updateStatement = 
                        StaticVariables.DB_CONN.prepareStatement(
                                        StaticVariables.INSERT_EVMS_LIBRARY);
                    
                    updateStatement.setInt(1,seq);        
                    updateStatement.setString(2,v.expresswayCode);
                    updateStatement.setShort(3,Short.parseShort(v.categoryID));
                    updateStatement.setInt(4,(v.inhibition == false ? 0:1));
                    updateStatement.setString(5,arg1.msgType);
                    updateStatement.setString(6,arg1.msg);
                    updateStatement.setString(7,String.valueOf(
                            arg1.flashing == false ? 0:1));
                    updateStatement.executeUpdate();
                    updateStatement.close();
                    seq++;
                } 
                                
            }else if (vms[0].equipType.equals("TMD")){

                for(itransportITPMS.VMSMsgData v:vms){
                    TMDMsgPageData arg1 = 
                            TMDMsgPageDataHelper.extract(v.pages);
                    
                    PreparedStatement updateStatement = 
                        StaticVariables.DB_CONN.prepareStatement(
                                        StaticVariables.INSERT_TMD_LIBRARY);
                    
                    updateStatement.setInt(1,seq);        
                    updateStatement.setString(2,v.expresswayCode);
                    updateStatement.setShort(3,Short.parseShort(v.categoryID));
                    updateStatement.setInt(4,(v.inhibition == false ? 0:1));
                    updateStatement.setString(5,arg1.msgType);
                    updateStatement.setString(6,arg1.msg);
                    updateStatement.setString(7,String.valueOf(
                            arg1.flashing == false ? 0:1));
                    updateStatement.executeUpdate();
                    updateStatement.close();
                    seq++;
                } 
                
            }
            log.debug("Initializing the vms message structure... Created!");
        }catch(SQLException e){
            arg0.close();
            log.error("SQLException on VMS_MSG! "+e.getStackTrace());
        }
    }
    
    /**
     * VMS Message structure
     * @param categoryID
     * @param equipType
     * @param expresswayCode
     * @param inhibition
     * @param anyArg
     * @return VMSMsgData
     */
    public itransportITPMS.VMSMsgData VMS_MSG(String categoryID, 
            String equipType, String expresswayCode, String inhibition,
            Any anyArg){
        itransportITPMS.VMSMsgData arg0 = new itransportITPMS.VMSMsgData();
        arg0.categoryID = categoryID;
        arg0.equipType = equipType;
        arg0.expresswayCode = expresswayCode;
        arg0.inhibition = !inhibition.equals("0");
        arg0.pages = anyArg;
        return arg0;
    }
    
    /**
     * Create array vms msg
     * @param arg0
     * @return VMSMsgData[]
     */
    private itransportITPMS.VMSMsgData[] VMS_MSG(List<IDLEntity> arg0){
        return ((itransportITPMS.VMSMsgData[])arg0.toArray(
                                (new itransportITPMS.VMSMsgData[0])));
    }
}
