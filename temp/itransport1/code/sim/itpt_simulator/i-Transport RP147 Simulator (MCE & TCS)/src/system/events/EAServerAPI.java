
package system.events;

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
import itransportEA.TechAlarmDataSeqHolder;
import itransportEA.TrafficAlertDataSeqHolder;
import itransportEA.TravelTimeData;
import itransportEA.TravelTimeDataSeqHolder;
import itransportEA.VMSMsgData;
import itransportEA.VMSMsgDataHolder;
import itransportEA.VMSMsgDataSeqHolder;
import itransportEA.itransport_EA_InterfacePOA;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.log4j.Logger;
import org.omg.CORBA.IntHolder;
import org.omg.CORBA.StringHolder;
import system.database.dbInstance;
import system.database.getEADBInfo;
import system.database.processIntfData;
import system.properties.App_Properties;
import system.properties.Global_Vars;

public class EAServerAPI extends itransport_EA_InterfacePOA{
    
    /* Log Constant for System Application */
    public final static Logger writeLog = Logger.getLogger("SystemApplicationLog");

    public static String convertMilliseconds(Long javaTimeMilliseconds){
	SimpleDateFormat javaToRealTimeFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
	Date resultdate = new Date(javaTimeMilliseconds);
	return javaToRealTimeFormat.format(resultdate);
    }
      
    @Override
    public int ITPT_EA_AlertSnapshot_Get(int arg0, String arg1)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return Global_Vars.SUCCESS;
    }

    @Override
    public int ITPT_EA_Ctrl_Mode(int arg0, short arg1)
                    throws InvalidSessionIdException {
            Global_Vars.CTRL_MODE = Integer.parseInt(String.valueOf(arg1));
            Console.writeLogInfo("EA SRV: Control Mode Set "+Global_Vars.CTRL_MODE);
            return Global_Vars.SUCCESS;
    }

    @Override
    public int ITPT_EA_CycleTime_Set(int arg0, SMStruct[] arg1)
                    throws InvalidSessionIdException {
        /**
         * The data sent by this function is not needed so we just print it out
         */
        try{
             String getInfo = dbInstance.getDBOracleStandardQuery("EA_CONFIG_DISPLAY", "SHOW", "EASTRUCT", "SMSTRUCT").toString();
             
             if(getInfo.equals("1")){
                 for(SMStruct eachSMStruct: arg1){
                     processIntfData.processDisplayInfo(eachSMStruct);
                 }
                 
             }
             
             Console.writeLogInfo("EA SRV: Cycle Time Set Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_CycleTime_Set Failed!");
            return Global_Vars.FAILURE;
        }

    }

    @Override
    public int ITPT_EA_DefaultVMSMessage(int arg0, String arg1, VMSMsgData arg2)
                    throws InvalidSessionIdException {

        try{
             String getInfo = dbInstance.getDBOracleStandardQuery("EA_CONFIG_DISPLAY", "SHOW", "EASTRUCT", "DEFVMS").toString();
             
             if(getInfo.equals("1")){
                 processIntfData.processDisplayInfo(arg2);
                 
             }
             
            Console.writeLogInfo("EA SRV: Default VMS Message Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_DefaultVMSMessage Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_Equip_StatusAll_Poll(int arg0, String arg1,
                    EquipStatusDataSeqHolder arg2) throws InvalidSessionIdException {

        try{
            arg2.value = getEADBInfo.queryEquipStatusData(arg1,"");
            Console.writeLogInfo("EA SRV: Equipment Status All Poll Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_Equip_StatusAll_Poll Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_Equip_Status_Poll(int arg0, String arg1, String arg2,
                    EquipStatusDataSeqHolder arg3) throws InvalidSessionIdException {

        try{
            arg3.value = getEADBInfo.queryEquipStatusData(arg1,arg2);
            Console.writeLogInfo("EA SRV: Equipment Status Poll Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_Equip_Status_Poll Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_FusedLinkSpeed_Set(int arg0, FusedLinkSpeedData[] arg1)
                    throws InvalidSessionIdException {
        /**
         * The data sent by this function is not needed so we just print it out
         */
        try{
             String getInfo = dbInstance.getDBOracleStandardQuery("EA_CONFIG_DISPLAY", "SHOW", "EASTRUCT", "FUSEDLINK").toString();
             
             if(getInfo.equals("1")){
                 for(FusedLinkSpeedData eachFusedLink: arg1){
                     processIntfData.processDisplayInfo(eachFusedLink);
                 }
             }
             
             Console.writeLogInfo("EA SRV: Fused Link Speed Set Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_FusedLinkSpeed_Set Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_GLIDEArm_Volume_Set(int arg0, GLIDEArmVolumeData[] arg1)
                    throws InvalidSessionIdException {
        /**
         * The data sent by this function is not needed so we just print it out
         */
        try{
             String getInfo = dbInstance.getDBOracleStandardQuery("EA_CONFIG_DISPLAY", "SHOW", "EASTRUCT", "GLIDEARMVOL").toString();
             
             if(getInfo.equals("1")){
                 for(GLIDEArmVolumeData eachGlideArmVolume: arg1){
                     processIntfData.processDisplayInfo(eachGlideArmVolume);
                 }
                 
             }
             
             Console.writeLogInfo("EA SRV: Glide Arm Volume Set Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_GLIDEArm_Volume_Set Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_IR(int arg0, IncidentDataHolder arg1)
                    throws InvalidSessionIdException {
        arg1.value.eaIncidentID = arg1.value.incidentID + 10;
        
        try{
            dbInstance.InsertOracleData(getEADBInfo.insertIR(arg1.value));

            for(int x=0; x<arg1.value.partner.length; x++){
                dbInstance.InsertOracleData(getEADBInfo.insertIRPartner(arg1.value, arg1.value.partner[x]));
            }

            for(int x=0; x<arg1.value.towing.length; x++){
                dbInstance.InsertOracleData(getEADBInfo.insertIRTowing(arg1.value, arg1.value.towing[x]));
            }
        }catch(Exception ex){
            isError(ex, "ITPT_EA_IR Failed!");
            return Global_Vars.FAILURE;
        }
        
        Console.writeLogInfo("EA SRV: IR Success!");
        
        return Global_Vars.SUCCESS;
    }

    @Override
    public int ITPT_EA_IR_Finished(int arg0, int arg1)
                    throws InvalidSessionIdException {
        /**
         * The data sent by this function is not needed so we just print it out
         */
        try{
             Console.writeLogInfo("EA SRV: IR Finished Success! "+arg1);
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_IR_Finished Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_IR_GetList(int arg0, IncidentDataSeqHolder arg1)
                    throws InvalidSessionIdException {
        try{
            arg1.value = getEADBInfo.queryAllIncidentData();
            Console.writeLogInfo("EA SRV: Get All IR Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_IR_GetList Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_IR_Label_Update(int arg0, short arg1, LabelData[] arg2)
                    throws InvalidSessionIdException {
        try{
             String getInfo = dbInstance.getDBOracleStandardQuery("EA_CONFIG_DISPLAY", "SHOW", "EASTRUCT", "LABELDATA").toString();
             
             if(getInfo.equals("1")){
                 for(LabelData eachLabel: arg2){
                     processIntfData.processDisplayInfo(eachLabel);
                 }
                 
             }
             
            getEADBInfo.updateLabels(arg2, arg1);
            Console.writeLogInfo("EA SRV: Update Label Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_IR_Label_Update Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_IR_SetList(int arg0, IncidentData[] arg1)
                    throws InvalidSessionIdException {
        try{
             String getInfo = dbInstance.getDBOracleStandardQuery("EA_CONFIG_DISPLAY", "SHOW", "EASTRUCT", "IRSETLIST").toString();
             
             if(getInfo.equals("1")){
                 for(IncidentData eachLabel: arg1){
                     processIntfData.processDisplayInfo(eachLabel);
                 }
             }
             
            Console.writeLogInfo("EA SRV: IR Set List Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_IR_SetList Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_Login(String arg0, String arg1)
                    throws AuthenticationFailedException {
        try{
            Global_Vars.IT_EA_CLIENT_SESSION_ID = App_Properties.generateSessionID();
            String getUsername = (App_Properties.getDBValue("ExtUserID".toUpperCase(),
                    App_Properties.getProjectIndex("EA")).trim());

            String getPassword = (App_Properties.getDBValue("ExtPassword".toUpperCase(),
                    App_Properties.getProjectIndex("EA")).trim());

            if (!((getUsername.equals(arg0)) && (getPassword.equals(arg1)))){
                Console.writeLogInfo("Authenticating EA i-Transport Fail!");
                throw new AuthenticationFailedException();
            }
            
            Console.writeLogInfo("EA SRV: Authenticating EA i-Transport Success!");
            
            return Integer.parseInt(String.valueOf(Global_Vars.IT_EA_CLIENT_SESSION_ID));
            
        }catch(Exception ex){
            writeLog.error("EA SRV: Authenticating EA i-Transport Fail!");
            throw new AuthenticationFailedException();
        }
    }

    @Override
    public int ITPT_EA_Logout(int arg0) throws InvalidSessionIdException {
        Console.writeLogInfo("EA SRV: Requesting Session Logout Success!");
        return Global_Vars.SUCCESS;
    }

    @Override
    public int ITPT_EA_PGSCarparkData_Get(int arg0, String arg1,
                    CMSInfoDataHolder arg2) throws InvalidSessionIdException {
        try{
            arg2.value = getEADBInfo.queryCMSInfoData(false,"")[0];
            Console.writeLogInfo("EA SRV: PGS Car Park Data Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_PGSCarparkData_Get Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_PGSPastCarparkData_Get(int arg0, long arg1, long arg2)
                    throws InvalidSessionIdException {
        /**
         * The start and end time is not used
         */
        try{
            EAClientAPI.send_PGSPastCarparkData_Start();
            EAClientAPI.send_PGSPastCarparkData_Set();
            EAClientAPI.send_PGSPastCarparkData_End();
            Console.writeLogInfo("EA SRV: PGS Past Car Park Data Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_PGSPastCarparkData_Get Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_PP_Delete(int arg0, int arg1)
                    throws InvalidSessionIdException {
        try{
            dbInstance.InsertOracleData("DELETE FROM EA_PP_DATA WHERE PPID="+String.valueOf(arg1));
            Console.writeLogInfo("EA SRV: PP ID "+arg1+" Deleted Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_PP_Delete Failed!");
            return Global_Vars.FAILURE;
        }

    }

    @Override
    public int ITPT_EA_PP_GetList(int arg0, PredefPlanDataSeqHolder arg1)
                    throws InvalidSessionIdException {
        try{
            arg1.value = getEADBInfo.queryPredefPlanData();
            Console.writeLogInfo("EA SRV: Get All Predefined Plan Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_PP_GetList Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_PP_Insert(int arg0, PredefPlanData arg1, IntHolder arg2)
                    throws InvalidSessionIdException {
        try{
            arg2.value = arg1.externalID+100;
            dbInstance.InsertOracleData(getEADBInfo.insertPredefinedPlan(arg1, String.valueOf(arg2.value)));
            dbInstance.InsertOracleData(getEADBInfo.insertPredefCmdPlan(arg1));
            dbInstance.InsertOracleData(getEADBInfo.insertPredefRemote(arg1));
            Console.writeLogInfo("EA SRV: Insert Predefined Plan Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_PP_Insert Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_PP_Update(int arg0, PredefPlanData arg1)
                    throws InvalidSessionIdException {
        try{
             String getInfo = dbInstance.getDBOracleStandardQuery("EA_CONFIG_DISPLAY", "SHOW", "EASTRUCT", "UPPLAN").toString();
             
             if(getInfo.equals("1")){
                 processIntfData.processDisplayInfo(arg1);
                 
             }
             
            Console.writeLogInfo("EA SRV: IR Set List Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_PP_Update Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_PastTechAlarm_Get(int arg0, String arg1, long arg2,
                    long arg3, TechAlarmDataSeqHolder arg4)
                    throws InvalidSessionIdException {
        try{
            arg4.value = getEADBInfo.queryTechAlarm(true, arg1);
            Console.writeLogInfo("EA SRV: Get Past Technical Alarm Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_PastTechAlarm_Get Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_PastTrafficAlert_Get(int arg0, long arg1, long arg2,
                    TrafficAlertDataSeqHolder arg3) throws InvalidSessionIdException {
        try{
            arg3.value = getEADBInfo.queryTrafficAlertData(true);
            Console.writeLogInfo("EA SRV: Get Past Traffic Alert Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_PastTrafficAlert_Get Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_PastTrafficMeasure_Get(int arg0, long arg1, long arg2)
                    throws InvalidSessionIdException {
        try{
            EAClientAPI.send_PastTrafficMeasure_Start();
            EAClientAPI.send_PastTrafficMeasure_Set();
            EAClientAPI.send_PastTrafficMeasure_End();
            Console.writeLogInfo("EA SRV: Get Past Traffic Measure Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_PastTrafficMeasure_Get Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_PastTravelTime_Get(int arg0, long arg1, long arg2,
                    TravelTimeDataSeqHolder arg3) throws InvalidSessionIdException {
        try{
            arg3.value = getEADBInfo.queryTravelTimeData(true);
            Console.writeLogInfo("EA SRV: Get Past Travel Time Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_PastTravelTime_Get Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_PhaseTime_Changes(int arg0, SitePhaseStatusStruct[] arg1)
                    throws InvalidSessionIdException {
        try{
             String getInfo = dbInstance.getDBOracleStandardQuery("EA_CONFIG_DISPLAY", "SHOW", "EASTRUCT", "PHASETIME").toString();
             
             if(getInfo.equals("1")){
                 for(SitePhaseStatusStruct eachLabel: arg1){
                     processIntfData.processDisplayInfo(eachLabel);
                 }
             }
             
            Console.writeLogInfo("EA SRV: Phase Time Change Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_PhaseTime_Changes Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_Ping(int arg0) throws InvalidSessionIdException {
        if (arg0 == Integer.parseInt(String.valueOf(Global_Vars.IT_EA_CLIENT_SESSION_ID))){
            return Global_Vars.SUCCESS;
        }

        throw new InvalidSessionIdException();
    }

    @Override
    public int ITPT_EA_RemoteControl(int arg0, String arg1, String arg2,
                    String arg3, RemoteCtrlData arg4) throws InvalidSessionIdException {
        try{
            Console.writeLogInfo(arg4.equipID);
            if (arg4.cmdCode.contains("SET_DIM_LVL")){
                    EAModThreads.set_Equipment_Status_Update(arg4, arg2, arg3);
                    Console.writeLogInfo("Initializing Remote Control Response for Dim Level... Completed");
                    Console.writeLogInfo("Receiving ITPT_EA_RemoteControl... Completed!");
                    return Global_Vars.SUCCESS;
            }
            
            EAModThreads.set_VMS_Msg_Update(arg4, arg2, arg3);
            Console.writeLogInfo("Receiving ITPT_EA_RemoteControl... Completed!");
            Console.writeLogInfo("Receiving ITPT_EA_RemoteControl with System ID="+arg1+", Execution ID="+arg2+", Command ID="+arg3+" Completed!");

	}catch(Exception ex){
            isError(ex, "ITPT_EA_RemoteControl Failed!");
            return Global_Vars.FAILURE;
	}
        
        return Global_Vars.SUCCESS;
    }

    @Override
    public int ITPT_EA_Shutdown_Signal(int arg0, long arg1, short arg2)
                    throws InvalidSessionIdException {
        Console.writeLogInfo("EA SRV: Requesting Shutdown Success!");
        return Global_Vars.SUCCESS;
    }

    @Override
    public int ITPT_EA_SitePlan_Change(int arg0, SitePlanStatusStruct[] arg1)
                    throws InvalidSessionIdException {
        try{
             String getInfo = dbInstance.getDBOracleStandardQuery("EA_CONFIG_DISPLAY", "SHOW", "EASTRUCT", "SITEPLAN").toString();
             
             if(getInfo.equals("1")){
                 for(SitePlanStatusStruct eachLabel: arg1){
                     processIntfData.processDisplayInfo(eachLabel);
                 }
             }
             
            Console.writeLogInfo("EA SRV: Site Plan Change Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_SitePlan_Change Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override 
    public int ITPT_EA_SitePlan_Set(int arg0, SplitPlanStruct[] arg1)
                    throws InvalidSessionIdException {
        try{
             String getInfo = dbInstance.getDBOracleStandardQuery("EA_CONFIG_DISPLAY", "SHOW", "EASTRUCT", "SPLITPLAN").toString();
             
             if(getInfo.equals("1")){
                 for(SplitPlanStruct eachLabel: arg1){
                     processIntfData.processDisplayInfo(eachLabel);
                 }
             }
             
            Console.writeLogInfo("EA SRV: Split Plan Change Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_SitePlan_Set Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_SystemSettings_Get(int arg0, String arg1,
                    StringHolder arg2) throws InvalidSessionIdException {
        try{
            arg2.value = Global_Vars.CONFIG_PARAM_VALUE;
            Console.writeLogInfo("EA SRV: System Settings Get Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_SystemSettings_Get Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override 
    public int ITPT_EA_SystemSettings_Set(int arg0, String arg1, String arg2)
                    throws InvalidSessionIdException {
        try{
            Global_Vars.CONFIG_PARAM_NAME = arg1;
            Global_Vars.CONFIG_PARAM_VALUE = arg2;
            Console.writeLogInfo("EA SRV: System Settings Set Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_SystemSettings_Set Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_Tagging(int arg0, String arg1, short arg2)
                    throws InvalidSessionIdException {
        try{
            Console.writeLogInfo("EA SRV: Equipment Tagging Equip ID "+arg1+" Set To "+arg2+" Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_Tagging Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_Tech_Alarm_Ack(int arg0, String arg1, String arg2)
                    throws InvalidSessionIdException {
        try{
            Console.writeLogInfo("EA SRV: Technical Alarm Ack for Alarm ID "+arg2+" Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_Tech_Alarm_Ack Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_Traffic_Alert_Ack(int arg0, String arg1, short arg2)
                    throws InvalidSessionIdException {
        try{
            Console.writeLogInfo("EA SRV: Traffic Alert Ack for Alert ID "+arg2+" Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_Traffic_Alert_Ack Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_TravelTime_Get(int arg0, TravelTimeDataSeqHolder arg1)
                    throws InvalidSessionIdException {
        try{
            arg1.value = getEADBInfo.queryTravelTimeData(false);
            Console.writeLogInfo("EA SRV: Get Travel Time Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_TravelTime_Get Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_TravelTime_Update(int arg0, TravelTimeData[] arg1)
                    throws InvalidSessionIdException {
        try{
             String getInfo = dbInstance.getDBOracleStandardQuery("EA_CONFIG_DISPLAY", "SHOW", "EASTRUCT", "TRAVELTME").toString();
             
             if(getInfo.equals("1")){
                 for(TravelTimeData eachLabel: arg1){
                     processIntfData.processDisplayInfo(eachLabel);
                 }
             }
             
            Console.writeLogInfo("EA SRV: Travel Time Update Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_TravelTime_Update Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_VMSCate_Delete(int arg0, short arg1)
                    throws InvalidSessionIdException {
        try{
            Console.writeLogInfo("EA SRV: VMS Category Delete for Category ID "+arg1+" Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_VMSCate_Delete Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_VMSCate_Insert(int arg0, short arg1, String arg2)
                    throws InvalidSessionIdException {
        try{
            Console.writeLogInfo("EA SRV: VMS Category Insert for Category ID "+arg1+" Category Name "+arg2+" Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_VMSCate_Insert Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_VMSCate_Update(int arg0, short arg1, String arg2)
                    throws InvalidSessionIdException {
        try{
            Console.writeLogInfo("EA SRV: VMS Category Insert for Category ID "+arg1+" Category Name "+arg2+" Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_VMSCate_Update Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_VMSDisplayAll_Poll(int arg0, String arg1,
                    VMSMsgDataSeqHolder arg2) throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return Global_Vars.SUCCESS;
    }

    @Override
    public int ITPT_EA_VMSLibrary_Get(int arg0, short arg1, String arg2,
                    String arg3, VMSMsgDataSeqHolder arg4)
                    throws InvalidSessionIdException {
        try{
            arg4.value = getEADBInfo.queryVMSMsg(String.valueOf(arg1), arg2);
            Console.writeLogInfo("EA SRV: VMS Library Get Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_VMSLibrary_Get Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_VMSLibrary_GetUpdate(int arg0, String arg1, long arg2,
                    long arg3, VMSMsgDataSeqHolder arg4)
                    throws InvalidSessionIdException {
        try{
            arg4.value = getEADBInfo.queryVMSMsgEquipType(arg1);
            Console.writeLogInfo("EA SRV: VMS Library Get Update Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            ex.printStackTrace();
            isError(ex, "ITPT_EA_VMSLibrary_GetUpdate Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_VMSLibrary_Set(int arg0, short arg1, String arg2,
                    String arg3, VMSMsgData[] arg4) throws InvalidSessionIdException {
        try{
            dbInstance.InsertOracleData(getEADBInfo.insertVMSMessage(arg4));
            for(VMSMsgData eachVMS:arg4){
                if(eachVMS.equipType.contains("RVMS") || eachVMS.equipType.contains("CVMS")){
                    dbInstance.InsertOracleData(getEADBInfo.insertEAMsgPage(eachVMS));
                }else{
                    dbInstance.InsertOracleData(getEADBInfo.insertPGSMsgPage(eachVMS));
                }
            }
            
            Console.writeLogInfo("EA SRV: Insert VMS Library Set Success!");
            return Global_Vars.SUCCESS;
        }catch(Exception ex){
            isError(ex, "ITPT_EA_VMSLibrary_Set Failed!");
            return Global_Vars.FAILURE;
        }
    }

    @Override
    public int ITPT_EA_VMSMessage_Get(int arg0, String arg1, String arg2,
                    VMSMsgDataHolder arg3) throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return Global_Vars.SUCCESS;
    }

    public static void isError(Exception ex, String errMsg)
    {
      writeLog.error(errMsg + " " + ex.getMessage());
    }

}
