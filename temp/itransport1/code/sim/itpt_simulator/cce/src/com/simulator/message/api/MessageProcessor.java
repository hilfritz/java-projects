/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011
 *
 * DESCRIPTION: This class contains the processing of the message structure 
 *              for the simulator client.
 * 
 * DEVELOPER:   Harvy Torres
 * CREATED:     24 August 2014
 *
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization 
 * 
 ***************************************************************************/

package com.simulator.message.api;

import com.simulator.api.EquipStatus;
import com.simulator.api.PlantReading;
import com.simulator.api.ReadingAlarm;
import com.simulator.api.TechAlarm;
import com.simulator.api.TrafficAlert;
import com.simulator.api.TrafficMeasure;
import com.simulator.connections.st.CorbaClient;
import com.simulator.connections.st.CorbaEquipStruct;
import itransportITPMS.AVMSMsgPageData;
import itransportITPMS.AVMSMsgPageDataSeqHelper;
import itransportITPMS.EVMSMsgPageData;
import itransportITPMS.EVMSMsgPageDataSeqHelper;
import itransportITPMS.InvalidSessionIdException;
import itransportITPMS.stAVMS_CurrDimLvlHelper;
import itransportITPMS.stEVMS_CurrDimLvlHelper;
import itransportITPMS.stLUS_CurrDimLvlHelper;
import itransportITPMS.stRBBI_CurrMsgSeqHelper;
//import itransportITPMS.stRBIS_CurrMsgSeqHelper;
import itransportITPMS.stRBIW_CurrMsgHelper;
import itransportITPMS.stRBIW_CurrMsgSeqHelper;
//import itransportITPMS.stTSS_CurrDimLvlHelper;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import org.apache.log4j.Logger;
import org.omg.CORBA.Any;
import org.omg.CORBA.ORB;
import org.omg.CORBA.portable.IDLEntity;
import system.properties.GlobalVariable;

/**
 *
 * @author tharvylo
 */
public class MessageProcessor {
    
    private final String _intf;
    private final String _cmd;
    private final String _value;
    private static final Logger log = 
           Logger.getLogger(Message.class.getName());
     
    public MessageProcessor(String intf, String cmd, String value) {
        this._intf = intf;
        this._cmd = cmd;
        this._value = value;
    }

    public void processMessage() throws InvalidSessionIdException{
        
        if ("ST".equals(_intf)){
            processStIntfCmdMessage(this._value.split(";"));
        }else if ("EMAS".equals(_intf)){
            processStIntfCmdMessage(this._value.split(";"));
        }else if ("EA".equals(_intf)){
            processStIntfCmdMessage(this._value.split(";"));
        }else if ("KPE".equals(_intf)){
            processStIntfCmdMessage(this._value.split(";"));
        }       

    }
    
    private void processStIntfCmdMessage(String[] getValueMessage) throws InvalidSessionIdException{
        
        String[] getArrValue = getValueMessage;
        
        if ("ST_ITPT_Ping".equals(_cmd)){
            CorbaClient._INTF.ST_ITPT_Ping((int)GlobalVariable.APP_SESSION.getST_CLIENT_ID());
            
            log.info("Sending ST_ITPT_Ping from Client!");
            
        }else if ("ST_ITPT_Traffic_Measure".equals(_cmd)){
            
            TrafficMeasure getMeasureData = new TrafficMeasure();
            
            List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
            
            itransportITPMS.TrafficMeasureData getData = 
                    getMeasureData.ST_TRAFFIC_MEASURE(getArrValue[0], getArrValue[1], getArrValue[2],
                    getArrValue[3], getArrValue[4], getArrValue[5], getArrValue[6], getArrValue[7], 
                    getArrValue[8], getArrValue[9], getArrValue[10]);
            
            CORBA_LIST.add(getData);
            
            itransportITPMS.TrafficMeasureData[] getArray = 
                    (itransportITPMS.TrafficMeasureData[])CORBA_LIST.toArray((
                new itransportITPMS.TrafficMeasureData[0]));
                    
            CorbaClient._INTF.ST_ITPT_Traffic_Measure(
                    (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(), getArray);
            
            log.info("Sending ST_ITPT_Traffic_Measure from Client!");
            
        }else if ("ST_ITPT_Traffic_Alert".equals(_cmd)){
            
            TrafficAlert getAlertData = new TrafficAlert();
            
            CorbaClient._INTF.ST_ITPT_Traffic_Alert(
                    (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(), 
                    getAlertData.ST_TRAFFIC_ALERT(getArrValue[0], getArrValue[1], 
                            getArrValue[2], getArrValue[3]));
            
            log.info("Sending ST_ITPT_Traffic_Alert from Client!");
            
        }else if ("ST_ITPT_Equip_Status".equals(_cmd)){
            
            Any anyValue = ORB.init().create_any();
            
            EquipStatus getStatus = new EquipStatus();
            
            if ("String".contains(getArrValue[0])){
                anyValue.insert_string(getArrValue[4]);
            }else if ("Long".contains(getArrValue[0])){
                anyValue.insert_long(Integer.parseInt(getArrValue[4]));
            }else if ("Short".contains(getArrValue[0])){
                anyValue.insert_short(Short.parseShort(getArrValue[4]));
            }else if ("Float".contains(getArrValue[0])){
                anyValue.insert_float(Float.parseFloat(getArrValue[4]));
            }else if ("Other".contains(getArrValue[0])){
                
                if ("GET_DISP_MSG".contains(getArrValue[3])){
                    
                    List<IDLEntity> arr_list = new LinkedList<IDLEntity>();
                    
                    if("AVMS".contains(getArrValue[1])){
                        
                        if(getArrValue[4].split("/").length > 1){
                            
                            for(int x=0; x<getArrValue[4].split("/").length; x++){
                                AVMSMsgPageData arg0 = CorbaEquipStruct.insert_avms_msg_page_data(
                                    getArrValue[4].split("/")[x], getArrValue[5].split("/")[x], 
                                    Boolean.parseBoolean(getArrValue[6].split("/")[x]), 
                                    Short.parseShort(getArrValue[7].split("/")[x]));
                                
                                arr_list.add(arg0);
                            }
                            
                        }else{
                            
                            AVMSMsgPageData arg0 = CorbaEquipStruct.insert_avms_msg_page_data(
                                    getArrValue[4], getArrValue[5], 
                                    Boolean.parseBoolean(getArrValue[6]), 
                                    Short.parseShort(getArrValue[7]));
                                
                                arr_list.add(arg0);
                            
                        }
                        
                        itransportITPMS.AVMSMsgPageData[] argArr =
                            ((itransportITPMS.AVMSMsgPageData[])arr_list.toArray(
                                            (new itransportITPMS.AVMSMsgPageData[0])));

                        AVMSMsgPageDataSeqHelper.insert(anyValue, argArr);
                        
                    }else if("EVMS".contains(getArrValue[1])){
                        if(getArrValue[4].split("/").length > 1){
                            
                            for(int x=0; x<getArrValue[4].split("/").length; x++){
                                EVMSMsgPageData arg0 = CorbaEquipStruct.insert_evms_msg_page_data(
                                    getArrValue[4].split("/")[x], getArrValue[5].split("/")[x], 
                                    Boolean.parseBoolean(getArrValue[6].split("/")[x]), 
                                    Short.parseShort(getArrValue[7].split("/")[x]));
                                
                                arr_list.add(arg0);
                            }
                            
                        }else{
                            
                            EVMSMsgPageData arg0 = CorbaEquipStruct.insert_evms_msg_page_data(
                                    getArrValue[4], getArrValue[5], 
                                    Boolean.parseBoolean(getArrValue[6]), 
                                    Short.parseShort(getArrValue[7]));
                                
                                arr_list.add(arg0);
                            
                        }
                        
                        itransportITPMS.EVMSMsgPageData[] argArr =
                            ((itransportITPMS.EVMSMsgPageData[])arr_list.toArray(
                                            (new itransportITPMS.EVMSMsgPageData[0])));

                        EVMSMsgPageDataSeqHelper.insert(anyValue, argArr);
                    }
                    
                }else if ("GET_DIM_LVL".contains(getArrValue[3])){
                    if("TS".contains(getArrValue[1])){
//                        stTSS_CurrDimLvlHelper.insert(anyValue, 
//                            CorbaEquipStruct.insert_tss_curr_dimlvl(
//                            Short.parseShort(getArrValue[4]), 
//                            Byte.parseByte(getArrValue[5])));
                        
                    }else if("LUS".contains(getArrValue[1])){
                        stLUS_CurrDimLvlHelper.insert(anyValue, 
                            CorbaEquipStruct.insert_lus_curr_dimlvl(
                            Short.parseShort(getArrValue[4]), 
                            Byte.parseByte(getArrValue[5])));
                    
                    }else if("AVMS".contains(getArrValue[1])){
                        stAVMS_CurrDimLvlHelper.insert(anyValue, 
                            CorbaEquipStruct.insert_avms_curr_dimlvl(
                            Short.parseShort(getArrValue[4]), 
                            Byte.parseByte(getArrValue[5])));
                        
                    }else if("EVMS".contains(getArrValue[1])){
                        stEVMS_CurrDimLvlHelper.insert(anyValue, 
                            CorbaEquipStruct.insert_evms_curr_dimlvl(
                            Short.parseShort(getArrValue[4]), 
                            Byte.parseByte(getArrValue[5])));
                    }
                    
                }else if ("DISP_ASP".contains(getArrValue[3])){
                    anyValue.insert_short(Short.parseShort(getArrValue[4]));
                    
                }else if ("MSG_LIST".contains(getArrValue[3])){
                    List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
                    
                    if (getArrValue[2].contains("_03")){
//                        
//                        CORBA_LIST.add(CorbaEquipStruct.insert_rbis_curr_msg(
//                            Short.parseShort(getArrValue[4]), 
//                            Short.parseShort(getArrValue[5])));
//                    
//                        itransportITPMS.stRBIS_CurrMsg[] getArray = 
//                        (itransportITPMS.stRBIS_CurrMsg[])CORBA_LIST.toArray((
//                            new itransportITPMS.stRBIS_CurrMsg[0]));
//
//                        stRBIS_CurrMsgSeqHelper.insert(anyValue, getArray);
                        
                    }else if (getArrValue[2].contains("_01")){
                        
                        CORBA_LIST.add(CorbaEquipStruct.insert_rbiw_curr_msg(
                            Short.parseShort(getArrValue[4]), 
                            Short.parseShort(getArrValue[5])));
                    
                        itransportITPMS.stRBIW_CurrMsg[] getArray = 
                        (itransportITPMS.stRBIW_CurrMsg[])CORBA_LIST.toArray((
                            new itransportITPMS.stRBIW_CurrMsg[0]));

                        stRBIW_CurrMsgSeqHelper.insert(anyValue, getArray);
                        
                    }else if (getArrValue[2].contains("_02")){
                        
                        CORBA_LIST.add(CorbaEquipStruct.insert_rbbi_curr_msg(
                            Short.parseShort(getArrValue[4]), 
                            Short.parseShort(getArrValue[5])));
                    
                        itransportITPMS.stRBBI_CurrMsg[] getArray = 
                        (itransportITPMS.stRBBI_CurrMsg[])CORBA_LIST.toArray((
                            new itransportITPMS.stRBBI_CurrMsg[0]));

                        stRBBI_CurrMsgSeqHelper.insert(anyValue, getArray);
                        
                    }
                    
                    
                }else if ("GET_HOOK_STAT".contains(getArrValue[3])){
                    anyValue.insert_short(Short.parseShort(getArrValue[4]));
                    
                }else if ("GET_DIS_ALM".contains(getArrValue[3])){
                    anyValue.insert_short(Short.parseShort(getArrValue[4]));
                    
                }
            }
            
            itransportITPMS.EquipStatusData arg0 = 
                                       new itransportITPMS.EquipStatusData();
            arg0.equipType = getArrValue[1];
            arg0.detTime = (new Date().getTime());
            arg0.equipID = getArrValue[2];
            arg0.statusCode = getArrValue[3];
            arg0.statusValue = anyValue;
            
            CorbaClient._INTF.ST_ITPT_Equip_Status(
                    (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(), getArrValue[1], arg0);
            
            log.info("Sending ST_ITPT_Equip_Status from Client!");
            
        }else if ("ST_ITPT_Tech_Alarm".equals(_cmd)){
            
            TechAlarm getAlarmData = new TechAlarm();
            
            CorbaClient._INTF.ST_ITPT_Tech_Alarm(
                    (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(), 
                    getAlarmData.ST_TECHNICAL_ALARM(getArrValue[0], getArrValue[1], 
                            getArrValue[2], Short.parseShort(getArrValue[3])));
            
            log.info("Sending ST_ITPT_Tech_Alarm from Client!");
            
        }else if ("ST_ITPT_Reading_Alarm".equals(_cmd)){
            
            ReadingAlarm getAlarmData = new ReadingAlarm();
            
            CorbaClient._INTF.ST_ITPT_Reading_Alarm(
                    (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(), 
                    getAlarmData.ST_READING_ALARM(getArrValue[0], getArrValue[1], 
                            getArrValue[2], Short.parseShort(getArrValue[3])));
            
            log.info("Sending ST_ITPT_Reading_Alarm from Client!");
            
        }else if ("ST_ITPT_TunnelStatus_Update".equals(_cmd)){
            
            CorbaClient._INTF.ST_ITPT_TunnelStatus_Update(
                    (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(), getArrValue[0], 
                    Integer.parseInt(getArrValue[1]));
            
            log.info("Sending ST_ITPT_TunnelStatus_Update from Client!");
            
        }else if ("ST_ITPT_TechAlarm_Pending".equals(_cmd)){
            
        }else if ("ST_ITPT_Plant_Reading".equals(_cmd)){
            
            Any anyValue = ORB.init().create_any();
            
            PlantReading getPlantReading = new PlantReading();
            
            anyValue.insert_float(Float.parseFloat(getArrValue[3]));
            
            CorbaClient._INTF.ST_ITPT_Plant_Reading(
                    (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(), 
                    getPlantReading.ST_PLANT_READING_INFO(getArrValue[0], getArrValue[1], 
                            getArrValue[2], anyValue));
            
            log.info("Sending ST_ITPT_Plant_Reading from Client!");
            
        }else if ("ST_ITPT_ReadingAlarm_Pending".equals(_cmd)){
            
        }else if ("ST_ITPT_TrafficAlert_Pending".equals(_cmd)){
            
        }else if ("ST_ITPT_Traffic_Measure_5min".equals(_cmd)){
            
            TrafficMeasure getMeasureData = new TrafficMeasure();
            
            List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
            
            itransportITPMS.TrafficMeasureData getData = 
                    getMeasureData.ST_TRAFFIC_MEASURE(getArrValue[0], getArrValue[1], getArrValue[2],
                    getArrValue[3], getArrValue[4], getArrValue[5], getArrValue[6], getArrValue[7], 
                    getArrValue[8], getArrValue[9], getArrValue[10]);
            
            CORBA_LIST.add(getData);
            
            itransportITPMS.TrafficMeasureData[] getArray = 
                    (itransportITPMS.TrafficMeasureData[])CORBA_LIST.toArray((
                new itransportITPMS.TrafficMeasureData[0]));
                    
            CorbaClient._INTF.ST_ITPT_Traffic_Measure_5min(
                    (int)GlobalVariable.APP_SESSION.getST_CLIENT_ID(), getArray);
            
            log.info("Sending ST_ITPT_Traffic_Measure_5min from Client!");
            
        }
        
    }
    
}
