package itransport.oim.intf.simints.corba.servant;

import itransport.oim.intf.simints.schedule.ea.EA_End_Of_InitialSending_Task;
import itransport.utils.run.Sched;
import itransportEA.AuthenticationFailedException;
import itransportEA.CMSInfoDataHolder;
import itransportEA.EquipStatusDataSeqHolder;
import itransportEA.FusedLinkSpeedData;
import itransportEA.GLIDEArmVolumeData;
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
import itransportEA.TravelTimeData;
import itransportEA.TravelTimeDataSeqHolder;
import itransportEA.VMSMsgData;
import itransportEA.VMSMsgDataHolder;
import itransportEA.VMSMsgDataSeqHolder;
import itransportEA.itransport_EA_InterfacePOA;

import java.util.Random;

import org.apache.log4j.Logger;
import org.omg.CORBA.IntHolder;
import org.omg.CORBA.StringHolder;

public class CorbaServantEA extends itransport_EA_InterfacePOA {
    
    private final Random random = new Random();
    private final Logger log = Logger.getLogger(this.getClass());
    
    @Override
    public int ITPT_EA_VMSDisplayAll_Poll(int sessionID, String systemID, VMSMsgDataSeqHolder msgList)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_Shutdown_Signal(int sessionID, long shutdowndateTime, short status)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_DefaultVMSMessage(int sessionID, String equipmentID, VMSMsgData msg)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_PastTrafficAlert_Get(int sessionID, long startTime, long endTime,
            TrafficAlertDataSeqHolder alertList) throws InvalidSessionIdException {
        alertList.value = new TrafficAlertData[0];
        return 0;
    }
    
    @Override
    public int ITPT_EA_PastTechAlarm_Get(int sessionID, String systemID, long startTime, long endTime,
            TechAlarmDataSeqHolder alarmList) throws InvalidSessionIdException {
        alarmList.value = new TechAlarmData[0];
        return 0;
    }
    
    @Override
    public int ITPT_EA_GLIDEArm_Volume_Set(int sessionID, GLIDEArmVolumeData[] glideArmVolumeDataList)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_CycleTime_Set(int sessionID, SMStruct[] smStructList) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_PhaseTime_Changes(int sessionID, SitePhaseStatusStruct[] sitePhaseStatusStructList)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_SitePlan_Change(int sessionID, SitePlanStatusStruct[] sitePlanStatusStructList)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_SitePlan_Set(int sessionID, SplitPlanStruct[] splitPlanStructList)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_TravelTime_Update(int sessionID, TravelTimeData[] ttList) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_IR_SetList(int sessionID, IncidentData[] irList) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_FusedLinkSpeed_Set(int sessionID, FusedLinkSpeedData[] fusedLinkSpeedDataList)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_AlertSnapshot_Get(int sessionID, String alertID) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_PGSPastCarparkData_Get(int sessionID, long startTime, long endTime)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_PGSCarparkData_Get(int sessionID, String carparkID, CMSInfoDataHolder carparkInfo)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_SystemSettings_Get(int sessionID, String configParamName, StringHolder configParamValue)
            throws InvalidSessionIdException {
        log.info("ITPT_EA_SystemSettings_Get(" + sessionID + "," + configParamName + ")");
        if ("NOT_A_VALID_PARAMETER".equals(configParamName)) {
            configParamValue.value = "";
            return -1;
        }
        configParamValue.value = "" + random.nextInt();
        return 0;
    }
    
    @Override
    public int ITPT_EA_SystemSettings_Set(int sessionID, String configParamName, String configParamValue)
            throws InvalidSessionIdException {
        log.info("ITPT_EA_SystemSettings_Get(" + sessionID + "," + configParamName + "," + configParamValue + ")");
        if ("NOT_A_VALID_PARAMETER".equals(configParamName)) {
            return -1;
        }
        return 0;
    }
    
    @Override
    public int ITPT_EA_PastTravelTime_Get(int sessionID, long startTime, long endTime, TravelTimeDataSeqHolder ttList)
            throws InvalidSessionIdException {
        ttList.value = new TravelTimeData[0];
        return 0;
    }
    
    @Override
    public int ITPT_EA_TravelTime_Get(int sessionID, TravelTimeDataSeqHolder ttList) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_PastTrafficMeasure_Get(int sessionID, long startTime, long endTime)
            throws InvalidSessionIdException {
        Sched.getInstance().schedule(new EA_End_Of_InitialSending_Task(), 50000);
        return 0;
    }
    
    @Override
    public int ITPT_EA_IR_Label_Update(int sessionID, short labelCategory, LabelData[] labelDataList)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_Tech_Alarm_Ack(int sessionID, String systemID, String alarmID) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_Traffic_Alert_Ack(int sessionID, String alertID, short status) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_Tagging(int sessionID, String equipmentID, short mode) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_VMSLibrary_GetUpdate(int sessionID, String equipType, long startTime, long endTime,
            VMSMsgDataSeqHolder msgList) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_VMSMessage_Get(int sessionID, String equipType, String equipmentID, VMSMsgDataHolder msg)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_VMSLibrary_Set(int sessionID, short categoryID, String equipType, String corridorCode,
            VMSMsgData[] msgList) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_VMSLibrary_Get(int sessionID, short categoryID, String equipType, String corridorCode,
            VMSMsgDataSeqHolder msgList) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_VMSCate_Delete(int sessionID, short categoryID) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_VMSCate_Update(int sessionID, short categoryID, String categoryName)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_VMSCate_Insert(int sessionID, short categoryID, String categoryName)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_PP_GetList(int sessionID, PredefPlanDataSeqHolder ppList) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_PP_Delete(int sessionID, int eaPlanID) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_PP_Update(int sessionID, PredefPlanData pp) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_PP_Insert(int sessionID, PredefPlanData pp, IntHolder eaPlanID) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_RemoteControl(int sessionID, String systemID, String execID, String cmdID,
            RemoteCtrlData ctrlDetail) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_Equip_StatusAll_Poll(int sessionID, String systemID, EquipStatusDataSeqHolder statusList)
            throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_Equip_Status_Poll(int sessionID, String systemID, String equipmentID,
            EquipStatusDataSeqHolder statusList) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_IR_GetList(int sessionID, IncidentDataSeqHolder irList) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_IR_Finished(int sessionID, int eaIncidentID) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_IR(int sessionID, IncidentDataHolder incidentRecord) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_Ctrl_Mode(int sessionID, short mode) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_Ping(int sessionID) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_Logout(int sessionID) throws InvalidSessionIdException {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public int ITPT_EA_Login(String userName, String password) throws AuthenticationFailedException {
        // TODO Auto-generated method stub
        return 434;
    }
    
}
