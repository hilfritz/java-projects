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
package com.simulator.connections.ea;

import com.simulator.api.CMSInfo;
import com.simulator.api.EquipStatus;
import com.simulator.api.TechAlarm;
import com.simulator.api.TrafficAlert;
import com.simulator.api.TrafficMeasure;
import com.simulator.api.TravelTime;
import com.simulator.api.VmsMessage;
import static com.simulator.connections.ea.CorbaClient._INTF;
import com.simulator.api.IncidentRecord;
import itransportEA.AuthenticationFailedException;
import itransportEA.CMSInfoData;
import itransportEA.CMSInfoDataHolder;
import itransportEA.EquipStatusData;
import itransportEA.EquipStatusDataSeqHolder;
import itransportEA.FusedLinkSpeedData;
import itransportEA.GLIDEDetVolumeData;
import itransportEA.IncidentData;
import itransportEA.IncidentDataHolder;
import itransportEA.IncidentDataSeqHolder;
import itransportEA.InvalidSessionIdException;
import itransportEA.LabelData;
import itransportEA.PredefPlanData;
import itransportEA.PredefPlanDataSeqHolder;
import itransportEA.RemoteCtrlData;
import itransportEA.SMStruct;
import itransportEA.SitePhaseStatusStruct;
import itransportEA.SitePlanStatusStruct;
import itransportEA.SplitPlanStruct;
import itransportEA.TechAlarmData;
import itransportEA.TechAlarmDataSeqHolder;
import itransportEA.TrafficAlertData;
import itransportEA.TrafficAlertDataSeqHolder;
import itransportEA.TrafficMeasureData;
import itransportEA.TravelTimeData;
import itransportEA.TravelTimeDataSeqHolder;
import itransportEA.VMSMsgData;
import itransportEA.VMSMsgDataHolder;
import itransportEA.VMSMsgDataSeqHolder;
import itransportEA.itransport_EA_InterfacePOA;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;
import org.apache.log4j.Logger;
import org.omg.CORBA.IntHolder;
import org.omg.CORBA.StringHolder;
import system.properties.GlobalVariable;
import static system.properties.GlobalVariable.RANDOM;


/**
 * @author Harvy Torres
 *
 */
public class CorbaServer extends itransport_EA_InterfacePOA{

    private static final Logger log = 
            Logger.getLogger(CorbaServer.class.getName());

    /**
     * Gets all VMS Display Poll
     * @param i
     * @param string
     * @param v
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_VMSDisplayAll_Poll(int i, String string, 
            VMSMsgDataSeqHolder v) throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        VmsMessage vms = new VmsMessage();
        
        try{
            if(string.equals("EA")){
                v.value = vms.EA_VMS_MSG();
            }else if(string.equals("PGS")){
                v.value = vms.PGS_VMS_MSG();
            }
            log.info("ITPT_EA_VMSDisplayAll_Poll Completed! "+v.value.length);
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        }
        
        return 1;
    }

    /**
     * Shutdown server
     * @param i
     * @param l
     * @param s
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_Shutdown_Signal(int i, long l, short s) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        _INTF.EA_ITPT_Logout(
                (int) GlobalVariable.APP_SESSION.getEA_CLIENT_ID());
        
        log.info("ITPT_EA_Shutdown_Signal Completed! ");
        
        Corba.terminateEngine();
        
        return 0;
    }

    /**
     * Default message for equipment
     * @param i
     * @param string
     * @param vmsmd
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_DefaultVMSMessage(int i, String string, VMSMsgData vmsmd) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.info("ITPT_EA_DefaultVMSMessage Completed! ");
        log.debug("Default message set for equipment "+string+" = "+vmsmd);
        return 0;
    }

    /**
     * Past traffic alert
     * @param i
     * @param l
     * @param l1
     * @param tadsh
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_PastTrafficAlert_Get(int i, long l, long l1, 
            TrafficAlertDataSeqHolder tadsh) throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        TrafficAlert alert = new TrafficAlert();
        
        try{
            tadsh.value = (TrafficAlertData[]) alert.TRAFFIC_ALERT("EA",true,l);
            log.info("ITPT_EA_PastTrafficAlert_Get Completed! "+tadsh.value.length);
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        }
        
        return 1;
    }

    /**
     * Past technical alarm
     * @param i
     * @param string
     * @param l
     * @param l1
     * @param tadsh
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_PastTechAlarm_Get(int i, String string, long l, 
            long l1, TechAlarmDataSeqHolder tadsh) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        TechAlarm alarm = new TechAlarm();
        
        try{
            tadsh.value = (TechAlarmData[]) 
                    alarm.TECH_ALARM("EA",(short)1, string, l);
            log.info("ITPT_EA_PastTechAlarm_Get Completed! "+tadsh.value.length);
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        }
        
        return 1;
        
    }

    /**
     * Glide detector volume
     * @param i
     * @param gldvds
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_GLIDEDet_Volume_Set(int i, GLIDEDetVolumeData[] gldvds) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.info("ITPT_EA_GLIDEDet_Volume_Set Completed! "+gldvds.length);
        for(GLIDEDetVolumeData arg0:gldvds){
            log.debug(arg0);
        }
        return 0;
    }

    /**
     * Cycle time set
     * @param i
     * @param smss
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_CycleTime_Set(int i, SMStruct[] smss) throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.info("ITPT_EA_CycleTime_Set Completed! "+smss.length);
        for(SMStruct arg0:smss){
            log.debug(arg0);
        }
        return 0;
    }

    /**
     * Phase Time Changes
     * @param i
     * @param spsss
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_PhaseTime_Changes(int i, SitePhaseStatusStruct[] spsss) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.info("ITPT_EA_PhaseTime_Changes Completed! "+spsss.length);
        for(SitePhaseStatusStruct arg0:spsss){
            log.debug(arg0);
        }
        return 0;
    }

    /**
     * Site plan change
     * @param i
     * @param spsss
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_SitePlan_Change(int i, SitePlanStatusStruct[] spsss) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.info("ITPT_EA_SitePlan_Change Completed! "+spsss.length);
        for(SitePlanStatusStruct arg0:spsss){
            log.debug(arg0);
        }
        return 0;
    }

    /**
     * Site plan set
     * @param i
     * @param spss
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_SitePlan_Set(int i, SplitPlanStruct[] spss) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.info("ITPT_EA_SitePlan_Set Completed! "+spss.length);
        for(SplitPlanStruct arg0:spss){
            log.debug(arg0);
        }
        return 0;
    }

    /**
     * Sets the travel time update
     * @param i
     * @param ttds
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_TravelTime_Update(int i, TravelTimeData[] ttds) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();

        log.info("ITPT_EA_TravelTime_Update Completed! "+ttds.length);
        for(TravelTimeData travelTime:ttds){
            log.debug(travelTime);
        }
        return 0;
        
    }

    /**
     * Set list for IR
     * @param i
     * @param ids
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_IR_SetList(int i, IncidentData[] ids) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();

        for(IncidentData idh:ids){
            IncidentRecord ir = new IncidentRecord(
                String.valueOf(idh.incidentID),
                String.valueOf(idh.eaIncidentID),"-1","0","0",
                String.valueOf(idh.incidentType),
                String.valueOf(idh.startDateTime),
                String.valueOf(idh.roadName),
                String.valueOf(idh.upPoint),
                String.valueOf(idh.dnPoint),"0","0","0","0","0","0","0",
                String.valueOf(idh.locationType),
                String.valueOf(idh.locationCode),
                String.valueOf(idh.state),
                String.valueOf(idh.laneBlockage),
                String.valueOf(idh.cameraID),
                String.valueOf(idh.source),
                String.valueOf(idh.sourceOther),
                String.valueOf(idh.comments),
                String.valueOf(idh.endDateTime),
                String.valueOf(idh.direction),
                String.valueOf(idh.cause),
                String.valueOf(idh.locationDetail),
                "0","0","0","0","0","0","0",
                String.valueOf(idh.congStatus),
                String.valueOf(idh.congStartDateTime),
                String.valueOf(idh.congEndDateTime),
                String.valueOf(idh.congEndPointKm),
                "0","0","0","0","0","0","0",
                "0","0","0","0");
            try{
                ir.INSERT_IR_RECORD();
                log.info("ITPT_EA_IR_SetList Completed! "+ids.length);
                return 0;
            }catch(SQLException e){
                log.error("SQLException: "+e.getStackTrace());
            }
        }
        return 1;
    }

    /**
     * Sets the fuse link speed
     * @param i
     * @param flsds
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_FusedLinkSpeed_Set(int i, FusedLinkSpeedData[] flsds) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();

        log.info("ITPT_EA_FusedLinkSpeed_Set Completed! "+flsds.length);
        for(FusedLinkSpeedData speed:flsds){
            log.debug(speed);
        }
        return 0;
    }

    /**
     * Alert snapshot get
     * @param i
     * @param string
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_AlertSnapshot_Get(int i, String string) 
            throws InvalidSessionIdException {
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();

        TrafficAlert alert = new TrafficAlert();
        
        try{
            _INTF.EA_ITPT_AlertSnapshot(
                    (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), 
                    string, alert.EA_ALERT_SNAPSHOT(string, 
                            ITPT_EA_Snapshot_Bytes_Get(new File(
                    GlobalVariable.APP_PROPS.getValue("EA_ALERT_SNAPSHOT")))));
            log.info("ITPT_EA_AlertSnapshot_Get Completed! ");
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        } catch (IOException e) {
            log.error("IOException: "+e.getStackTrace());
        }
        
        return 1;
    }

    /**
     * Gets past car park data
     * @param i
     * @param l
     * @param l1
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_PGSPastCarparkData_Get(int i, long l, long l1) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        CMSInfo cms = new CMSInfo();
        
        try{
            log.info("ITPT_EA_PGSPastCarparkData_Get Completed! ");
            return _INTF.EA_ITPT_PGSCarparkData_Set(
                    (int)GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), 
                    (CMSInfoData[]) cms.CMS_INFO(true,l));
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }
        
        return 1;
    }

    /**
     * Gets PGS car park data
     * @param i
     * @param string
     * @param cmsidh
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_PGSCarparkData_Get(int i, String string, 
            CMSInfoDataHolder cmsidh) throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        CMSInfo cms = new CMSInfo();
        
        try{
            CMSInfoData[] getCarPark = (CMSInfoData[]) cms.CMS_INFO(false,0);
            getCarPark[0].cmsID = string;
            cmsidh.value = getCarPark[0];
            log.info("ITPT_EA_PGSCarparkData_Get Completed! ");
            log.debug(cmsidh.value);
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } 
        
        return 1;
    }

    /**
     * Gets the System Settings
     * @param i
     * @param string
     * @param sh
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_SystemSettings_Get(int i, String string, StringHolder sh) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        try{
            sh.value = GlobalVariable.APP_SESSION.get_SYSTEM_SETTINGS(string);
            log.info("ITPT_EA_SystemSettings_Get Completed! ");
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
            return 1;
        }
    }

    /**
     * Sets the System Settings
     * @param i
     * @param string
     * @param string1
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_SystemSettings_Set(int i, String string, String string1) 
            throws InvalidSessionIdException {
                
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        try {
            GlobalVariable.APP_SESSION.set_SYSTEM_SETTINGS(string, string1);
            log.info("ITPT_EA_SystemSettings_Set Completed! ");
            return 0;
        } catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
            return 1;
        }
    }

    /**
     * Gets the past travel time
     * @param i
     * @param l
     * @param l1
     * @param ttdsh
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_PastTravelTime_Get(int i, long l, long l1, 
        TravelTimeDataSeqHolder ttdsh) throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        TravelTime travelTime = new TravelTime();
        
        try{
            ttdsh.value =(TravelTimeData[]) travelTime.TRAVELTIME_INFO(true,l,"1");
            log.info("ITPT_EA_PastTravelTime_Get Completed! "+ttdsh.value.length);
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        }
        
        return 1;
    }

    /**
     * Gets the travel time
     * @param i
     * @param ttdsh
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_TravelTime_Get(int i, TravelTimeDataSeqHolder ttdsh) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        TravelTime travelTime = new TravelTime();
        
        try{
            ttdsh.value =(TravelTimeData[]) travelTime.TRAVELTIME_INFO(false,0,
                    "1");
            log.info("ITPT_EA_PastTravelTime_Get Completed! "+ttdsh.value.length);
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        }
        
        return 1;
    }

    /**
     * Receives request to get past traffic measure
     * @param i
     * @param l
     * @param l1
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_PastTrafficMeasure_Get(int i, long l, long l1) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        int flagStart = 0, flagSet = 0, flagEnd = 0;
        
        log.info("Server request for ITPT_EA_PastTrafficMeasure_Get");
        
        TrafficMeasure measure = new TrafficMeasure();
        
        try{
            flagStart = CorbaClient._INTF.EA_ITPT_PastTrafficMeasure_Start(
                    (int) GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), 
                    measure.TRAFFIC_MEASURE("EA", l, true,"1").length);

            flagSet = CorbaClient._INTF.EA_ITPT_PastTrafficMeasure_Set(
                    (int) GlobalVariable.APP_SESSION.getEA_CLIENT_ID(), 
                    (TrafficMeasureData[]) measure.TRAFFIC_MEASURE("EA", l, true,"1"));

            flagEnd = CorbaClient._INTF.EA_ITPT_PastTrafficMeasure_End(
                    (int) GlobalVariable.APP_SESSION.getEA_CLIENT_ID());
            
            log.info("ITPT_EA_PastTrafficMeasure_Get Completed! ");
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setEA_SESSION(false);
            log.error("InvalidSessionIdException: "+e.getStackTrace());
        }

        log.debug(measure);
        
        return (flagStart | flagSet | flagEnd);
    }

    /**
     * Label Update
     * @param i
     * @param s
     * @param lds
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_IR_Label_Update(int i, short s, LabelData[] lds) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        try{
            for(LabelData label:lds){
                GlobalVariable.APP_SESSION.set_LABEL_UPDATE(label.labeID,
                        label.labelDesc, label.displaySeq, s);
            }
            log.info("ITPT_EA_IR_Label_Update Completed! "+lds.length);
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
            return 1;
        }
        
    }

    /**
     * Acknowledges Technical Alarm
     * @param i
     * @param string
     * @param string1
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_Tech_Alarm_Ack(int i, String string, String string1) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.info("ITPT_EA_Tech_Alarm_Ack Completed! "+string+" - "+string1);
        return 0;
    }

    /**
     * Acknowledges Traffic Alert
     * @param i
     * @param string
     * @param s
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_Traffic_Alert_Ack(int i, String string, short s) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.info("ITPT_EA_Traffic_Alert_Ack Completed! "+string+" - "+s);
        return 0;
    }

    /**
     * Tags the equipment
     * @param i
     * @param string
     * @param s
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_Tagging(int i, String string, short s) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        try {
            GlobalVariable.APP_SESSION.set_EQUIP_TAGGING(string, s);
            log.info("ITPT_EA_Tagging Completed! "+string+" - "+s);
            return 0;
        } catch (SQLException e) {
            log.error("SQLException: "+e.getStackTrace());
            return 1;
        }
    }

    /**
     * Get update for the VMS Library
     * @param i
     * @param string
     * @param l
     * @param l1
     * @param v
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_VMSLibrary_GetUpdate(int i, String string, long l, 
            long l1, VMSMsgDataSeqHolder v) throws InvalidSessionIdException {
                
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        VmsMessage vms = new VmsMessage();
        
        try {
            if(string.equals("VMS1")||string.equals("VMS2")){
                v.value = vms.PGS_VMS_MSG(string, String.valueOf(l), 
                    String.valueOf(l1));
            }else{
                v.value = vms.EA_VMS_MSG(string, String.valueOf(l), 
                    String.valueOf(l1));
            }
            
            log.info("ITPT_EA_VMSLibrary_GetUpdate Completed! "+v.value.length);
            return 0;
        } catch (SQLException e) {
            log.error("SQLException: "+e.getStackTrace());
            return 1;
        }
    }

    /**
     * VMS message get
     * @param i
     * @param string
     * @param string1
     * @param vmsmdh
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_VMSMessage_Get(int i, String string, String string1, 
            VMSMsgDataHolder vmsmdh) throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        VmsMessage vms = new VmsMessage();
        
        try {
            if(string.equals("VMS1")||string.equals("VMS2")){
                vmsmdh.value = vms.PGS_VMS_MSG(string, string1,"")[0];
            }else{
                vmsmdh.value = vms.EA_VMS_MSG(string, string1,"")[0];
            }
            
            log.info("ITPT_EA_VMSMessage_Get Completed! ");
            return 0;
        } catch (SQLException e) {
            log.error("SQLException: "+e.getStackTrace());
            return 1;
        }
    }

    /**
     * VMS Library Set
     * @param i
     * @param s
     * @param string
     * @param string1
     * @param vmsmds
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_VMSLibrary_Set(int i, short s, String string, 
            String string1, VMSMsgData[] vmsmds) 
            throws InvalidSessionIdException {
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.info("ITPT_EA_VMSLibrary_Set Completed! "+vmsmds.length);
        log.debug("Category ID:"+s+", Equip Type:"+string+", Corridor:"+string1);
        log.debug(vmsmds);
        return 0;
    }

    /**
     * VMS Library Get
     * @param i
     * @param s
     * @param string
     * @param string1
     * @param v
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_VMSLibrary_Get(int i, short s, String string, 
            String string1, VMSMsgDataSeqHolder v) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        VmsMessage vms = new VmsMessage();
        
        try {
            if(string.equals("VMS1")||string.equals("VMS2")){
                v.value = vms.PGS_VMS_MSG(String.valueOf(s), string, 
                    string1);
            }else{
                v.value = vms.EA_VMS_MSG(String.valueOf(s), string, 
                    string1);
            }
            
            log.info("ITPT_EA_VMSLibrary_GetUpdate Completed! "+v.value.length);
            return 0;
        } catch (SQLException e) {
            log.error("SQLException: "+e.getStackTrace());
            return 1;
        }
    }

    /**
     * Deletes VMS Category 
     * @param i
     * @param s
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_VMSCate_Delete(int i, short s) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        try{
            GlobalVariable.APP_SESSION.set_VMS_CAT_DELETE(s);
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } 
        return 1;
    }

    /**
     * Update VMS Category 
     * @param i
     * @param s
     * @param string
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_VMSCate_Update(int i, short s, String string) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        try{
            GlobalVariable.APP_SESSION.set_VMS_CAT_UPDATE(s, string);
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } 
        return 1;
    }

    /**
     * Inserts VMS Category 
     * @param i
     * @param s
     * @param string
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_VMSCate_Insert(int i, short s, String string) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        try{
            GlobalVariable.APP_SESSION.set_VMS_CAT_INSERT(s, string);
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } 
        return 1;
    }

    @Override
    public int ITPT_EA_PP_GetList(int i, PredefPlanDataSeqHolder ppdsh) throws InvalidSessionIdException {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public int ITPT_EA_PP_Delete(int i, int i1) throws InvalidSessionIdException {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public int ITPT_EA_PP_Update(int i, PredefPlanData ppd) throws InvalidSessionIdException {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public int ITPT_EA_PP_Insert(int i, PredefPlanData ppd, IntHolder ih) throws InvalidSessionIdException {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    /**
     * Remote Control
     * @param i
     * @param string
     * @param string1
     * @param string2
     * @param rcd
     * @return
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_RemoteControl(int i, String string, String string1,
            String string2, RemoteCtrlData rcd) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        CorbaClient _intf = new CorbaClient();
        
        try{
            if (rcd.cmdCode.contains("SET_DIM_LVL")) {
                _intf.EA_ITPT_REMOTE_DIM_LVL(string1, string2, rcd);
                return 0;
            }

            _intf.EA_ITPT_REMOTE_VMS_MSG(string1, string2, rcd);
            return 0;
        }catch(Exception e){
            log.error("SQLException: "+e.getStackTrace());
            return 1;
        }
    }

    /**
     * Polling of all Equipment Status Poll
     * @param i
     * @param string
     * @param esdsh
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_Equip_StatusAll_Poll(int i, String string, 
            EquipStatusDataSeqHolder esdsh) throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        EquipStatus status = new EquipStatus();
        
        try{
            esdsh.value = (EquipStatusData[]) status.EA_EQUIP_STATUS_POLL();
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        } 
        return 1;
    }

    /**
     * Polling of individual equipment status
     * @param i
     * @param string
     * @param string1
     * @param esdsh
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_Equip_Status_Poll(int i, String string, 
            String string1, EquipStatusDataSeqHolder esdsh) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        EquipStatus status = new EquipStatus();
        
        try{
            esdsh.value = 
                    (EquipStatusData[]) status.EQUIP_STATUS(string,string1,true);
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        }
        return 1;
    }

    /**
     * Get IR List
     * @param i
     * @param idsh
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_IR_GetList(int i, IncidentDataSeqHolder idsh) 
            throws InvalidSessionIdException {
                
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        IncidentRecord ir = new IncidentRecord();
        
        try{
            idsh.value = (IncidentData[]) ir.EA_IR();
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
    public int ITPT_EA_IR_Finished(int i, int i1) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.debug("Finish IR: "+i1);
        
        return 0;
    }
    
    /**
     * EA IR
     * @param i
     * @param idh
     * @return
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_IR(int i, IncidentDataHolder idh) throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();

        idh.value.eaIncidentID =  idh.value.incidentID + RANDOM.nextInt(0 + 1200);
        
        IncidentRecord ir = new IncidentRecord(
                String.valueOf(idh.value.incidentID),
                String.valueOf(idh.value.eaIncidentID),"-1","0","0",
                String.valueOf(idh.value.incidentType),
                String.valueOf(idh.value.startDateTime),
                String.valueOf(idh.value.roadName),
                String.valueOf(idh.value.upPoint),
                String.valueOf(idh.value.dnPoint),"0","0","0","0","0","0","0",
                String.valueOf(idh.value.locationType),
                String.valueOf(idh.value.locationCode),
                String.valueOf(idh.value.state),
                String.valueOf(idh.value.laneBlockage),
                String.valueOf(idh.value.cameraID),
                String.valueOf(idh.value.source),
                String.valueOf(idh.value.sourceOther),
                String.valueOf(idh.value.comments),
                String.valueOf(idh.value.endDateTime),
                String.valueOf(idh.value.direction),
                String.valueOf(idh.value.cause),
                String.valueOf(idh.value.locationDetail),
                "0","0","0","0","0","0","0",
                String.valueOf(idh.value.congStatus),
                String.valueOf(idh.value.congStartDateTime),
                String.valueOf(idh.value.congEndDateTime),
                String.valueOf(idh.value.congEndPointKm),
                "0","0","0","0","0","0","0",
                "0","0","0","0");
        
        try{
            ir.INSERT_IR_RECORD();
            return 0;
        }catch(SQLException e){
            log.error("SQLException: "+e.getStackTrace());
        }
        return 1;  
    }

    /**
     * Sets the i-transport control mode
     * @param i
     * @param s
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_Ctrl_Mode(int i, short s) 
            throws InvalidSessionIdException {
        
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        GlobalVariable.APP_SESSION.setITPT_EA_MODE(s);
        
        log.debug("Receive Ctrl Mode "+s);
        return 0;
    }

    /**
     * Sets the Ping
     * @param i
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_Ping(int i) throws InvalidSessionIdException {
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        log.debug("Receive Ping!");
        return 0;
    }

    /**
     * Sets the Logout
     * @param i
     * @return Status
     * @throws InvalidSessionIdException 
     */
    @Override
    public int ITPT_EA_Logout(int i) throws InvalidSessionIdException {
        if (ITPT_EA_Check_Session(i)==false) 
            throw new InvalidSessionIdException();
        
        GlobalVariable.APP_SESSION.setEA_SERVER_ID(0);
        
        log.info("ITPT_EA_Logout Completed!");
        
        return 0;
    }

    /**
     * Sets the login
     * @param string
     * @param string1
     * @return Status
     * @throws AuthenticationFailedException 
     */
    @Override
    public int ITPT_EA_Login(String string, String string1) 
            throws AuthenticationFailedException {
        if(!((GlobalVariable.APP_PROPS.getValue("EA_INTUSERID").equals(string)) 
                &&
                (GlobalVariable.APP_PROPS.getValue("EA_INTPASSWORD").
                        equals(string1)))){
            throw new AuthenticationFailedException();
        }
        
        GlobalVariable.APP_SESSION.setEA_SERVER_ID(
                GlobalVariable.APP_PROPS.createSessionId());
        
        log.info("ITPT_EA_Login Completed!");
        
        return (int)GlobalVariable.APP_SESSION.getEA_SERVER_ID();
    }
    
    /**
     * Checks server session id
     * @param i
     * @return 
     */
    private boolean ITPT_EA_Check_Session(int i){
        return (i == GlobalVariable.APP_SESSION.getEA_SERVER_ID());
    }

    /**
     * Get Snapshot Bytes
     * @param file
     * @return
     * @throws IOException 
     */
    public static byte[] ITPT_EA_Snapshot_Bytes_Get(File file) throws IOException
    {
      InputStream is = new FileInputStream(file);

      long length = file.length();

      byte[] bytes = new byte[(int)length];

      int offset = 0;

      int numRead = offset;

      while ((offset < bytes.length) && ((numRead = is.read(bytes, offset, bytes.length - offset)) >= 0))
      {
        offset += numRead;
      }

      if (offset < bytes.length) {
        throw new IOException("Could not completely read file " + file.getName());
      }

      is.close();

      return bytes;
    }
    
}
