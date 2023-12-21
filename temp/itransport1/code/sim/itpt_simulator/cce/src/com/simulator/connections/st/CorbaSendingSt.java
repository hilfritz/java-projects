/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011
 *
 * DESCRIPTION: This class contains the threading for EA
 * DEVELOPER:   Harvy Torres
 * CREATED:     24 August 2012
 *
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization for the RP147 simulator
 * HLT           20/09/2013      Code refactoring for all modules
 * HLT           20/05/2014      ID#0001: Updated the THREAD_RUN_ST to remove 
 *                                CorbaClient null and add sleep time
 * HLT           9/10/2014       389: Restart the corba call  
 * 
 ***************************************************************************/

package com.simulator.connections.st;

import com.simulator.api.EquipStatus;
import itransportITPMS.EquipStatusData;
import itransportITPMS.RemoteCtrlDataSeqHolder;
import itransportITPMS.cvAVMS_LoadGraphic;
import itransportITPMS.cvAVMS_LoadGraphicHelper;
import itransportITPMS.cvAVMS_SetDimLvl;
import itransportITPMS.cvAVMS_SetDimLvlHelper;
import itransportITPMS.cvEVMS_SetDimLvl;
import itransportITPMS.cvEVMS_SetDimLvlHelper;
import itransportITPMS.cvLUS_SetDimLvl;
import itransportITPMS.cvLUS_SetDimLvlHelper;
//import itransportITPMS.cvTSS_SetDimLvl;
//import itransportITPMS.cvTSS_SetDimLvlHelper;
import itransportITPMS.stAVMS_CurrDimLvl;
import itransportITPMS.stAVMS_CurrDimLvlHelper;
import itransportITPMS.stEVMS_CurrDimLvl;
import itransportITPMS.stEVMS_CurrDimLvlHelper;
import itransportITPMS.stLUS_CurrDimLvl;
import itransportITPMS.stLUS_CurrDimLvlHelper;
//import itransportITPMS.stTSS_CurrDimLvl;
//import itransportITPMS.stTSS_CurrDimLvlHelper;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import org.apache.log4j.Logger;
import org.omg.CORBA.Any;
import org.omg.CORBA.ORB;
import system.properties.GlobalVariable;

/**
 *
 * @author qtp_alm
 */
public class CorbaSendingSt {
    
    private static final Logger log = 
        Logger.getLogger(EquipStatus.class.getName());
    
    public CorbaSendingSt(){
        log.info("Initializing the Corba Sending structure...");
    }
    
    public void THREAD_REMOTE_CONTROL(final String execID, final RemoteCtrlDataSeqHolder rcdsh){
        new Thread(new Runnable() {
            @Override
            public void run() {
                try{
                    CorbaClient client = new CorbaClient();

                    
                    Any anyValue = ORB.init().create_any();
                    EquipStatusData eqt1 = new EquipStatusData();

                    for(int rmLen=0;rmLen<rcdsh.value.length;rmLen++){
                        log.info("Remote Ctrl cmdCode="+rcdsh.value[rmLen].cmdCode);
                        log.info("Remote Ctrl equipID="+rcdsh.value[rmLen].equipID);
                        log.info("Remote Ctrl equipType="+rcdsh.value[rmLen].equipType);
                        log.info("Remote Ctrl equipValue="+rcdsh.value[rmLen].cmdValue);

                        client._INTF.ST_ITPT_RemoteCtrl_Resp((int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(), 
                                execID, rmLen, 0);

                        if(rcdsh.value[rmLen].cmdCode.contains("DOWN_GRP_MSG")){
                            cvAVMS_LoadGraphic obj0 = cvAVMS_LoadGraphicHelper.extract(rcdsh.value[rmLen].cmdValue);
                            log.info("Remote Ctrl slotID="+obj0.slotID+" bitmap="+obj0.bitmap);

                        }else if(rcdsh.value[rmLen].cmdCode.contains("DISP_TXT_MSG") && 
                                rcdsh.value[rmLen].equipID.contains("AVMS")){
                            eqt1.equipType = rcdsh.value[rmLen].equipType;
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = "GET_DISP_MSG";
                            eqt1.statusValue = rcdsh.value[rmLen].cmdValue; 

                        }else if(rcdsh.value[rmLen].cmdCode.contains("DISP_AH_MSG") && 
                                rcdsh.value[rmLen].equipID.contains("AVMS")){
                            eqt1.equipType = rcdsh.value[rmLen].equipType;
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = "GET_DISP_MSG";
                            eqt1.statusValue = rcdsh.value[rmLen].cmdValue; 

                        }else if(rcdsh.value[rmLen].cmdCode.contains("SET_DIM_LVL") && 
                                rcdsh.value[rmLen].equipID.contains("AVMS")){
                            eqt1.equipType = rcdsh.value[rmLen].equipType;
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = "GET_DIM_LVL";
                            
                            cvAVMS_SetDimLvl getDimLvl = cvAVMS_SetDimLvlHelper.extract(rcdsh.value[rmLen].cmdValue);
                            stAVMS_CurrDimLvl setCurrDimLvl = new stAVMS_CurrDimLvl();
                            
                            setCurrDimLvl.dimLevel = getDimLvl.dimLevel;
                            setCurrDimLvl.dimMode = getDimLvl.dimMode;
                            
                            stAVMS_CurrDimLvlHelper.insert(anyValue, setCurrDimLvl);
                            
                            eqt1.statusValue = anyValue;   

                        }else if(rcdsh.value[rmLen].cmdCode.contains("DISP_TXT_MSG") && 
                                rcdsh.value[rmLen].equipID.contains("EVMS")){
                            eqt1.equipType = rcdsh.value[rmLen].equipType;
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = "GET_DISP_MSG";
                            eqt1.statusValue = rcdsh.value[rmLen].cmdValue;

                        }else if(rcdsh.value[rmLen].cmdCode.contains("DISP_AH_MSG") && 
                                rcdsh.value[rmLen].equipID.contains("EVMS")){
                            eqt1.equipType = rcdsh.value[rmLen].equipType;
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = "GET_DISP_MSG";
                            eqt1.statusValue = rcdsh.value[rmLen].cmdValue; 

                        }else if(rcdsh.value[rmLen].cmdCode.contains("SET_DIM_LVL") && 
                                rcdsh.value[rmLen].equipID.contains("EVMS")){
                            eqt1.equipType = rcdsh.value[rmLen].equipType;
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = "GET_DIM_LVL";
                            
                            cvEVMS_SetDimLvl getDimLvl = cvEVMS_SetDimLvlHelper.extract(rcdsh.value[rmLen].cmdValue);
                            stEVMS_CurrDimLvl setCurrDimLvl = new stEVMS_CurrDimLvl();
                            
                            setCurrDimLvl.dimLevel = getDimLvl.dimLevel;
                            setCurrDimLvl.dimMode = getDimLvl.dimMode;
                            
                            stEVMS_CurrDimLvlHelper.insert(anyValue, setCurrDimLvl);
                            
                            eqt1.statusValue = anyValue;    

                        }else if(rcdsh.value[rmLen].cmdCode.contains("DISP_ASP") && 
                                rcdsh.value[rmLen].equipID.contains("LUS")){
                            eqt1.equipType = rcdsh.value[rmLen].equipType;
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = "DISP_ASP";
                            eqt1.statusValue = rcdsh.value[rmLen].cmdValue;  

                        }else if(rcdsh.value[rmLen].cmdCode.contains("SET_DIM_LVL") && 
                                rcdsh.value[rmLen].equipID.contains("LUS")){
                            eqt1.equipType = rcdsh.value[rmLen].equipType;
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = "GET_DIM_LVL";
                            
                            cvLUS_SetDimLvl getDimLvl = cvLUS_SetDimLvlHelper.extract(rcdsh.value[rmLen].cmdValue);
                            stLUS_CurrDimLvl setCurrDimLvl = new stLUS_CurrDimLvl();
                            
                            setCurrDimLvl.dimLevel = getDimLvl.dimLevel;
                            setCurrDimLvl.dimMode = getDimLvl.dimMode;
                            
                            stLUS_CurrDimLvlHelper.insert(anyValue, setCurrDimLvl);
                            
                            eqt1.statusValue = anyValue;    
                        }else if(rcdsh.value[rmLen].cmdCode.contains("DISP_ASP") && 
                                rcdsh.value[rmLen].equipID.contains("TS")){
                            eqt1.equipType = rcdsh.value[rmLen].equipType;
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = "DISP_ASP";
                            eqt1.statusValue = rcdsh.value[rmLen].cmdValue;  

                        }else if(rcdsh.value[rmLen].cmdCode.contains("SET_DIM_LVL") && 
                                rcdsh.value[rmLen].equipID.contains("TS")){
                            eqt1.equipType = rcdsh.value[rmLen].equipType;
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = "GET_DIM_LVL";
                            
//                            cvTSS_SetDimLvl getDimLvl = cvTSS_SetDimLvlHelper.extract(rcdsh.value[rmLen].cmdValue);
//                            stTSS_CurrDimLvl setCurrDimLvl = new stTSS_CurrDimLvl();
                            
//                            setCurrDimLvl.dimLevel = getDimLvl.dimLevel;
//                            setCurrDimLvl.dimMode = getDimLvl.dimMode;
                            
//                            stTSS_CurrDimLvlHelper.insert(anyValue, setCurrDimLvl);
                            
                            eqt1.statusValue = anyValue;     

                        }else if(rcdsh.value[rmLen].cmdCode.contains("SET_DIS_ALM") && 
                                rcdsh.value[rmLen].equipID.contains("IASC")){
                            eqt1.equipType = rcdsh.value[rmLen].equipType;
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = "GET_DIS_ALM";
                            eqt1.statusValue = rcdsh.value[rmLen].cmdValue;  
                            
                        }else if(rcdsh.value[rmLen].equipID.contains("ACM")){
                            eqt1.equipType = rcdsh.value[rmLen].equipType;
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = "PEU-STATE";
                            eqt1.statusValue = rcdsh.value[rmLen].cmdValue;  

                        }else if(rcdsh.value[rmLen].equipID.contains("BEA") || 
                                rcdsh.value[rmLen].equipID.contains("CAL") || 
                                rcdsh.value[rmLen].equipID.contains("TLC") || 
                                rcdsh.value[rmLen].equipID.contains("DSV")){
                            eqt1.equipType = rcdsh.value[rmLen].equipType;
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = "STATE";
                            if(rcdsh.value[rmLen].equipID.contains("BEA") || 
                                rcdsh.value[rmLen].equipID.contains("CAL")){
                                if ("10".equals(rcdsh.value[rmLen].cmdValue.extract_string())){
                                    anyValue.insert_string("0");
                                }else{
                                    anyValue.insert_string("1");
                                }
                                eqt1.statusValue = anyValue; 
                            }else{
                                eqt1.statusValue = rcdsh.value[rmLen].cmdValue; 
                            }
                             

                        }else if(rcdsh.value[rmLen].equipID.contains("DDR") || 
                                rcdsh.value[rmLen].equipID.contains("DOR") || 
                                rcdsh.value[rmLen].equipID.contains("ITDR") || 
                                rcdsh.value[rmLen].equipID.contains("ELDR") || 
                                rcdsh.value[rmLen].equipID.contains("FEDR") || 
                                (rcdsh.value[rmLen].equipID.contains("EDR") && rcdsh.value[rmLen].cmdCode.contains("DISABLE-DOOR-ALARM"))){
                            eqt1.equipType = rcdsh.value[rmLen].equipType;
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = "DOOR-ALARM-STATUS";
                            if ("10".equals(rcdsh.value[rmLen].cmdValue.extract_string())){
                                anyValue.insert_string("0");
                            }else{
                                anyValue.insert_string("1");
                            }
                            eqt1.statusValue = anyValue; 

                        }else if(rcdsh.value[rmLen].equipID.contains("WWCP")){
                            eqt1.equipType = rcdsh.value[rmLen].equipType;
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = "MAN-CONTROL-STATUS";
                            if ("10".equals(rcdsh.value[rmLen].cmdValue.extract_string())){
                                anyValue.insert_string("0");
                            }else{
                                anyValue.insert_string("1");
                            }
                            eqt1.statusValue = anyValue;   

                        }else if(rcdsh.value[rmLen].equipID.contains("EDR")){
                            eqt1.equipType = rcdsh.value[rmLen].equipType;
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = "LOCK-STATUS";
                            anyValue.insert_string("0");
                            eqt1.statusValue = anyValue; 
                            
                        }else if(rcdsh.value[rmLen].equipID.contains("DRTM")){
                            eqt1.equipType = rcdsh.value[rmLen].equipType;
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = "DOOR-ALARM-TIME-STATUS";
                            eqt1.statusValue = rcdsh.value[rmLen].cmdValue;  
                            
                        }else if(rcdsh.value[rmLen].equipID.contains("ERBG")){
                            eqt1.equipType = "ERB";
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = "ARM-POSITION";
                            eqt1.statusValue = rcdsh.value[rmLen].cmdValue;  
                            
                        }else if(rcdsh.value[rmLen].equipID.contains("FAF")){
                            eqt1.equipType = rcdsh.value[rmLen].equipType;
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = "FAN-CONTROL";
                            if ("01".equals(rcdsh.value[rmLen].cmdValue.extract_string())){
                                anyValue.insert_string("0");
                            }else{
                                anyValue.insert_string("1");
                            }
                            eqt1.statusValue = anyValue;   
                            
                        }else if(rcdsh.value[rmLen].equipID.contains("STE")){
                            eqt1.equipType = rcdsh.value[rmLen].equipType;
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = "STATE-TOP";
                            if ("10".equals(rcdsh.value[rmLen].cmdValue.extract_string())){
                                anyValue.insert_string("0");
                            }else{
                                anyValue.insert_string("1");
                            }
                            eqt1.statusValue = anyValue;  

                            client._INTF.ST_ITPT_Equip_Status((int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(), eqt1.equipType, eqt1);
                            
                            eqt1.equipType = rcdsh.value[rmLen].equipType;
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = "STATE-BOTTOM";
                            if ("10".equals(rcdsh.value[rmLen].cmdValue.extract_string())){
                                anyValue.insert_string("0");
                            }else{
                                anyValue.insert_string("1");
                            }
                            eqt1.statusValue = anyValue;   

                        }else{
                            eqt1.equipType = rcdsh.value[rmLen].equipType;
                            eqt1.detTime = (new Date().getTime());
                            eqt1.equipID = rcdsh.value[rmLen].equipID;
                            eqt1.statusCode = rcdsh.value[rmLen].cmdCode;
                            eqt1.statusValue = rcdsh.value[rmLen].cmdValue; 
                        }
                        
                        client._INTF.ST_ITPT_Equip_Status((int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(), eqt1.equipType, eqt1);
                                
                                //ST_ITPT_Equip_Status(eqt1.equipType, strings, rcdsh);
                        
                    }  
                }catch(Exception e){
                    e.printStackTrace();

                }
            }
        }).start();      
    }
    
    /**
     * Starts 1 minute thread sending
     */
    public void THREAD_1_MIN(){
        new Thread(new Runnable() {
            @Override
            public void run() {
                while(GlobalVariable.APP_SESSION.isTHREAD_1_MIN()){
                    try{
                        TimeUnit.MINUTES.sleep(1);
                        
                        CorbaClient client = new CorbaClient();

                        try{
                            client.ST_ITPT_Traffic_Measure("1");

                        }catch(Exception e){
                            log.debug("Error Sending Traffic Measure");
                        }

                    }catch(InterruptedException e){
                        log.error("InterruptedException: "+e.getStackTrace());
                        //GlobalVariable.APP_SESSION.setTHREAD_1_MIN(false);
                        break;
                    }
                }
            }
        }).start();
    }
    
    /**
     * Starts 5 minutes thread sending
     */
    public void THREAD_5_MIN(){
        new Thread(new Runnable() {
            @Override
            public void run() {
                while(GlobalVariable.APP_SESSION.isTHREAD_5_MIN()){
                    try{
                        TimeUnit.MINUTES.sleep(5);

                        CorbaClient client = new CorbaClient();
                        
                        try{
                            
                            client.ST_ITPT_Traffic_Measure_5min();

                        }catch(Exception e){
                            e.printStackTrace();
                            log.debug("Error Sending Traffic Alert");
                        }
                                  
                                  
                    }catch(InterruptedException e){
                        log.error("InterruptedException: "+e.getStackTrace());
                        GlobalVariable.APP_SESSION.setTHREAD_5_MIN(false);
                        break;
                    }
                }
            }
        }).start();
    }
    
    /**
     * Updated the exception to restart the interface
     */
    public void THREAD_RUN_ST(){
        new Thread(new Runnable() {
            @Override
            public void run() {
                while(true){
                    try{
                        if(!GlobalVariable.APP_SESSION.isST_SESSION()){
                            GlobalVariable.APP_SESSION.setST_SESSION(true);
                            if(CorbaClient._INTF == null){
                                Corba.startEngine();
                            }
                        }
                        TimeUnit.MINUTES.sleep(1);
                    }catch(InterruptedException e){
                        GlobalVariable.APP_SESSION.setST_SESSION(false);
                        log.error("InterruptedException: "+e.getStackTrace());
                    } catch (Exception e) {
                        GlobalVariable.APP_SESSION.setST_SESSION(false);
                        log.error("Exception: "+e.getStackTrace());
                    } 
                    // ID#0001
                    try {
                        TimeUnit.MINUTES.sleep(1);
                    } catch (InterruptedException ex) {
                        java.util.logging.Logger.getLogger(
                                CorbaSendingSt.class.getName()).log(
                                        Level.SEVERE, null, ex);
                    }
                }
            }
        }).start();
    }
    
}
