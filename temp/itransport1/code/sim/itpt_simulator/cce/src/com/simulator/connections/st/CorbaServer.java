/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011
 *
 * DESCRIPTION: This contains the code for the server side
 * DEVELOPER:   Harvy Torres
 * CREATED:     24 August 2012
 *
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization for the RP147 simulator
 * HLT           20/09/2013      Code refactoring for all modules
 *
 ***************************************************************************/

package com.simulator.connections.st;

import com.simulator.api.EquipStatus;
import com.simulator.api.IncidentRecord;
import com.simulator.api.PlantReading;
import com.simulator.api.PredefPlan;
import com.simulator.api.TrafficMeasure;
import com.simulator.api.VmsLibrary;
import itransportITPMS.ActionPlanDataHolder;
import itransportITPMS.AuthenticationFailedException;
import itransportITPMS.EquipStatusData;
import itransportITPMS.EquipStatusDataSeqHolder;
import itransportITPMS.IncidentData;
import itransportITPMS.IncidentDataHolder;
import itransportITPMS.IncidentDataSeqHolder;
import itransportITPMS.InvalidSessionIdException;
import itransportITPMS.LabelData;
import itransportITPMS.PlantReadingData;
import itransportITPMS.PlantReadingDataSeqHolder;
import itransportITPMS.PredefPlanData;
import itransportITPMS.PredefPlanDataSeqHolder;
import itransportITPMS.RemoteCtrlDataSeqHolder;
import itransportITPMS.TrafficMeasureDataSeqHolder;
import itransportITPMS.VMSMsgData;
import itransportITPMS.VMSMsgDataSeqHolder;
import itransportITPMS.itransport_ITPMS_InterfacePOA;
import itransportITPMS.longSeqHolder;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import org.apache.log4j.Logger;
import org.omg.CORBA.IntHolder;
import org.omg.CORBA.StringHolder;
import org.omg.CORBA.portable.IDLEntity;
import system.properties.GlobalVariable;
import static system.properties.GlobalVariable.RANDOM;

/**
 *
 * @author htorres
 */
public class CorbaServer extends itransport_ITPMS_InterfacePOA{
    
    private static final Logger log = 
            Logger.getLogger(CorbaServer.class.getName());

    /**
     * System settings get
     * @param i
     * @param string
     * @param sh
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_SystemSettings_Get(int i, String string, StringHolder sh) 
            throws InvalidSessionIdException {
                
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        try{
            sh.value = GlobalVariable.APP_SESSION.get_SYSTEM_SETTINGS(string);
            log.info("ITPT_ST_SystemSettings_Get Completed! ");
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
            return 1;
        }
    }

    /**
     * System setting set
     * @param i
     * @param string
     * @param string1
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_SystemSettings_Set(int i, String string, String string1) 
            throws InvalidSessionIdException {
                        
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        try {
            GlobalVariable.APP_SESSION.set_SYSTEM_SETTINGS(string, string1);
            log.info("ITPT_ST_SystemSettings_Set Completed! ");
            return 0;
        } catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
            return 1;
        }
    }

    /**
     * Past status change
     * @param i
     * @param l
     * @param l1
     * @param string
     * @param esdsh
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_PastStatusChange_Get(int i, long l, long l1, 
            String string, EquipStatusDataSeqHolder esdsh) 
            throws InvalidSessionIdException {
        
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.info("Server request for ITPT_ST_PastStatusChange_Get");
        
        EquipStatus status = new EquipStatus();
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
        
        try{
            for(EquipStatusData equip:(EquipStatusData[]) 
                    status.EQUIP_STATUS("ST","FCT",false)){
                equip.detTime = l;
                CORBA_LIST.add(equip);
            }
            for(EquipStatusData equip:(EquipStatusData[]) 
                    status.EQUIP_STATUS("ST","WVT",false)){
                equip.detTime = l;
                CORBA_LIST.add(equip);
            }
            esdsh.value = status.ST_EQUIP_STATUS(CORBA_LIST);
            log.info("Server request for ITPT_ST_PastStatusChange_Get Completed!");
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * Gets past plant reading
     * @param i
     * @param l
     * @param l1
     * @param string
     * @param prdsh
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_PastPlantReading_Get(int i, long l, long l1, 
            String string, PlantReadingDataSeqHolder prdsh) 
            throws InvalidSessionIdException {
        
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.info("Server request for ITPT_ST_PastPlantReading_Get");
        
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
        PlantReading reading = new PlantReading();
        
        try{
            for(PlantReadingData rd:(PlantReadingData[]) 
                reading.PLANT_READING_INFO(string.equals("0") ? "FCT" : "WVT")){
                rd.detTime = l;
                CORBA_LIST.add(rd);
            }
            prdsh.value = reading.ST_PLANT_READING_INFO(CORBA_LIST);
            log.info("Server request for ITPT_ST_PastPlantReading_Get Completed!");
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        }

        return 1;
    }

    /**
     * Past traffic measure get
     * @param i
     * @param l
     * @param l1
     * @param tmdsh
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_PastTrafficMeasure_Get(int i, long l, long l1, 
            TrafficMeasureDataSeqHolder tmdsh) throws InvalidSessionIdException {
                
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.info("Server request for ITPT_ST_PastTrafficMeasure_Get");
        
        TrafficMeasure measure = new TrafficMeasure();
        try{
            tmdsh.value = (itransportITPMS.TrafficMeasureData[]) 
                    measure.TRAFFIC_MEASURE("ST", l, true,"1");
            log.info("ITPT_ST_PastTrafficMeasure_Get Completed! "+
                    tmdsh.value.length);
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        }

        return 1;
    }

    /**
     * IR Label update
     * @param i
     * @param s
     * @param lds
     * @return
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_IR_Label_Update(int i, short s, LabelData[] lds) 
            throws InvalidSessionIdException {
                        
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        try{
            for(LabelData label:lds){
                GlobalVariable.APP_SESSION.set_LABEL_UPDATE(label.labeID,
                        label.labelDesc, label.displaySeq, s);
            }
            log.info("ITPT_ST_IR_Label_Update Completed! "+lds.length);
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
            return 1;
        }
    }

    /**
     * Acknowledge reading alarm
     * @param i
     * @param string
     * @param string1
     * @param string2
     * @return
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_Reading_Alarm_Ack(int i, String string, String string1, 
            String string2) throws InvalidSessionIdException {
                        
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.info("ITPT_ST_Reading_Alarm_Ack Completed! "+string+" - "+string1
                +" - "+string2);
        return 0;
    }

    /**
     * Acknowledge alarm
     * @param i
     * @param string
     * @param string1
     * @param string2
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_Tech_Alarm_Ack(int i, String string, String string1, 
            String string2) throws InvalidSessionIdException {
                        
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.info("ITPT_ST_Tech_Alarm_Ack Completed! "+string+" - "+string1
                +" - "+string2);
        return 0;
    }

    /**
     * Acknowledge traffic alert
     * @param i
     * @param string
     * @return
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_Alert_Ack(int i, String string) 
            throws InvalidSessionIdException {
                
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.info("ITPT_ST_Alert_Ack Completed! "+string);
        return 0;
    }

    /**
     * Equipment tagging
     * @param i
     * @param string
     * @param string1
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_Tagging(int i, String string, String string1) 
            throws InvalidSessionIdException {
                
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.info("ITPT_ST_Tagging Completed! "+string+" - "+string1);
        return 0;
    }

    /**
     * VMS library get update
     * @param i
     * @param v
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_VMSLibrary_GetUpdate(int i, VMSMsgDataSeqHolder v) 
            throws InvalidSessionIdException {
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        VmsLibrary vms = new VmsLibrary();
        
        try{
            String type[] = {"AVMS","EVMS","TMD"};
            v.value = (VMSMsgData[]) vms.VMS_MSG(type);
            log.info("Server request for ITPT_ST_VMSLibrary_Get Completed!");
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } 
        return 1;
    }

    /**
     * VMS library get
     * @param i
     * @param s
     * @param string
     * @param string1
     * @param v
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_VMSLibrary_Get(int i, short s, String string, 
            String string1, VMSMsgDataSeqHolder v) 
            throws InvalidSessionIdException {
                
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        VmsLibrary vms = new VmsLibrary();
        
        try{
            v.value = (VMSMsgData[]) vms.VMS_MSG(s,string,string1);
            log.info("Server request for ITPT_ST_VMSLibrary_Get Completed!");
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } 
        return 1;
    }

    /**
     * Update VMS library
     * @param i
     * @param s
     * @param string
     * @param string1
     * @param vmsmds
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_VMSLibrary_Update(int i, short s, String string, 
            String string1, VMSMsgData[] vmsmds) 
            throws InvalidSessionIdException {
                        
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        VmsLibrary vms = new VmsLibrary();
        
        try{
            vms.VMS_MSG(vmsmds);
            log.info("Server request for ITPT_ST_VMSLibrary_Update Completed!");
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } 
        return 1;
    }

    /**
     * VMS category delete
     * @param i
     * @param s
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_VMSCate_Delete(int i, short s) 
            throws InvalidSessionIdException {
        
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        try{
            GlobalVariable.APP_SESSION.set_VMS_CAT_DELETE(s);
            log.info("Server request for ITPT_ST_VMSCate_Delete Completed!");
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } 
        return 1;
    }

    /**
     * VMS category update
     * @param i
     * @param s
     * @param string
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_VMSCate_Update(int i, short s, String string) 
            throws InvalidSessionIdException {
                
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        try{
            GlobalVariable.APP_SESSION.set_VMS_CAT_UPDATE(s, string);
            log.info("Server request for ITPT_ST_VMSCate_Update Completed!");
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } 
        return 1;
    }

    /**
     * VMS category insert
     * @param i
     * @param s
     * @param string
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_VMSCate_Insert(int i, short s, String string) 
            throws InvalidSessionIdException {
        
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        try{
            GlobalVariable.APP_SESSION.set_VMS_CAT_INSERT(s, string);
            log.info("Server request for ITPT_ST_VMSCate_Insert Completed!");
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } 
        return 1;
    }

    @Override
    public int ITPT_ST_PP_GetList(int i, PredefPlanDataSeqHolder ppdsh) throws InvalidSessionIdException {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public int ITPT_ST_PP_Delete(int i, int i1) throws InvalidSessionIdException {
                
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        try{
            PredefPlan ppPlan = new PredefPlan(i1);
            ppPlan.DELETE_PP_RECORD();
            
            return 0;
        }catch(Exception e){
            log.error("SQLException: "+e.getStackTrace());
        } 
        return 1;
    }

    @Override
    public int ITPT_ST_PP_Update(int i, PredefPlanData ppd) throws InvalidSessionIdException {
                
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        try{
            PredefPlan ppPlan = new PredefPlan(ppd.ppID,ppd.ppDesc,ppd.ppType,
                    ppd.externalID,ppd.inhibition,ppd.fireMode,ppd.deactivation, ppd.cmdList);
            ppPlan.UPDATE_PP_RECORD();
            
            return 0;
        }catch(Exception e){
            log.error("SQLException: "+e.getStackTrace());
        } 
        return 1;
    }

    @Override
    public int ITPT_ST_PP_Insert(int i, PredefPlanData ppd, IntHolder ih) throws InvalidSessionIdException {
        
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        try{
            ih.value = ppd.ppID + ppd.ppID;
            
            PredefPlan ppPlan = new PredefPlan(ppd.ppID,ppd.ppDesc,ppd.ppType,
                    ih.value,ppd.inhibition,ppd.fireMode,ppd.deactivation, ppd.cmdList);
            
            ppPlan.INSERT_PP_RECORD();
            
            return 0;
        }catch(Exception e){
            e.printStackTrace();
            log.error("SQLException: "+e.getStackTrace());
        } 
        return 1;
        
    }

    /**
     * Remote control
     * @param i
     * @param string
     * @param strings
     * @param rcdsh
     * @param sh
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_RemoteControl(int i, String string, 
            String[] strings, RemoteCtrlDataSeqHolder rcdsh, 
            longSeqHolder sh) throws InvalidSessionIdException {
                        
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.info("Server request for ITPT_ST_RemoteControl "+string);
        
        try{
            
            log.info("Returning control value "+strings.length);
            
            int[] shV = new int[strings.length];
            
            for(int x=0; x<strings.length; x++){
                shV[x] = 0;
            }
            
            sh.value = shV;
            
            log.info("Initializing CorbaSending");
            
            CorbaSendingSt sendClassRemote = new CorbaSendingSt();
            
            log.info("Activating Thread Remote Control");
            
            sendClassRemote.THREAD_REMOTE_CONTROL(string, rcdsh);
            
            log.info("Server request for ITPT_ST_RemoteControl Completed!");
            
            return 0;
        }catch(Exception e){
            e.printStackTrace();
            log.error("SQLException: "+e.getStackTrace());
            return 1;
        }
    }

    /**
     * Equipment status poll
     * @param i
     * @param string
     * @param esdsh
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_Equip_Status_Poll(int i, String string, 
            EquipStatusDataSeqHolder esdsh) throws InvalidSessionIdException {
        
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.info("Server request for ITPT_ST_Equip_Status_Poll");
        
        EquipStatus status = new EquipStatus();
        
        try{
            esdsh.value = (EquipStatusData[]) 
                    status.EQUIP_STATUS("ST",
                            (string.equals("0") ? "FCT" : 
                                    (string.equals("1") ? "WVT" : "SGT")),false);
            log.info("Server request for ITPT_ST_Equip_Status_Poll Completed!");
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * IR get list
     * @param i
     * @param idsh
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_IR_GetList(int i, IncidentDataSeqHolder idsh) 
            throws InvalidSessionIdException {
                        
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        IncidentRecord ir = new IncidentRecord();
        
        try{
            idsh.value = (IncidentData[]) ir.ST_IR();
            log.info("Server request for ITPT_ST_IR_GetList Completed!");
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        }
        return 1;
    }
    
    /**
     * Finished IR
     * @param i
     * @param i1
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_IR_Finished(int i, int i1) 
            throws InvalidSessionIdException {
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.info("Server request for ITPT_ST_IR_Finished IR: "+i1+" Completed!");
        return 0;
    }

    @Override
    public int ITPT_ST_AP_Request(int i, int i1, ActionPlanDataHolder apdh) throws InvalidSessionIdException {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    /**
     * ST IR
     * @param i
     * @param idh
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_IR(int i, IncidentDataHolder idh) 
            throws InvalidSessionIdException {
        
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();

        
        try{
            
            idh.value.stIncidentID =  idh.value.incidentID + RANDOM.nextInt(1 + 1200);

//            IncidentRecord ir = new IncidentRecord(
//                String.valueOf(idh.value.incidentID),
//                String.valueOf(idh.value.stIncidentID),"-1","0","0",
//                String.valueOf(idh.value.incidentType),
//                String.valueOf(idh.value.startDateTime),
//                String.valueOf(idh.value.roadName),
//                String.valueOf(idh.value.upPoint),
//                String.valueOf(idh.value.dnPoint),"0","0","0","0","0","0","0",
//                String.valueOf(idh.value.locationType),
//                String.valueOf(idh.value.locationCode),
//                String.valueOf(idh.value.state),
//                String.valueOf(idh.value.laneBlockage),
//                String.valueOf(idh.value.cameraID),
//                String.valueOf(idh.value.source),
//                String.valueOf(idh.value.sourceOther),
//                String.valueOf(idh.value.comments),
//                String.valueOf(idh.value.endDateTime),
//                String.valueOf(idh.value.direction),
//                String.valueOf(idh.value.cause),
//                String.valueOf(idh.value.locationDetail),
//                "0","0","0","0","0","0","0",
//                String.valueOf(idh.value.congStatus),
//                String.valueOf(idh.value.congStartDateTime),
//                String.valueOf(idh.value.congEndDateTime),
//                String.valueOf(idh.value.congEndPointKm),
//                "0","0","0","0","0","0","0",
//                "0","0","0","0");
//            ir.INSERT_IR_RECORD();
            log.info("Server request for ITPT_ST_IR Completed!");
            return 0;
        }catch(Exception e){
            log.error("SQLException: "+e.getStackTrace());
        } 
        return 1;  
    }

    /**
     * 
     * @param i
     * @param s
     * @return
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_Ctrl_Mode(int i, short s) 
            throws InvalidSessionIdException {
        
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        GlobalVariable.APP_SESSION.setITPT_ST_MODE(s);

        log.info("Server request for ITPT_ST_Ctrl_Mode "+s+" Completed!");
        return 0;
    }

    /**
     * Ping itpt
     * @param i
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_Ping(int i) throws InvalidSessionIdException {
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.debug("Receive Ping!");
        return 0;
    }

    /**
     * logout itpt
     * @param i
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_ST_Logout(int i) throws InvalidSessionIdException {
        if (ITPT_ST_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        GlobalVariable.APP_SESSION.setST_SERVER_ID(0);
        
        log.info("ITPT_ST_Logout Completed!");
        
        return 0;
    }

    /**
     * login itpt
     * @param string
     * @param string1
     * @return Status
     * @throws AuthenticationFailedException 
     */
    @Override
    public int ITPT_ST_Login(String string, String string1) 
            throws AuthenticationFailedException {
        if(!((GlobalVariable.APP_PROPS.getValue("ST_INTUSERID").equals(string)) 
                &&
                (GlobalVariable.APP_PROPS.getValue("ST_INTPASSWORD").
                        equals(string1)))){
            throw new AuthenticationFailedException();
        }
        
        GlobalVariable.APP_SESSION.setST_SERVER_ID(
                GlobalVariable.APP_PROPS.createSessionId());
        
        log.info("ITPT_ST_Login Completed!");
        
        return (int)GlobalVariable.APP_SESSION.getST_SERVER_ID();
    }
    
    /**
     * Checks server session id
     * @param i
     * @return 
     */
    private boolean ITPT_ST_Check_Session(int i){
        return (i == GlobalVariable.APP_SESSION.getST_SERVER_ID());
    }
    
}
