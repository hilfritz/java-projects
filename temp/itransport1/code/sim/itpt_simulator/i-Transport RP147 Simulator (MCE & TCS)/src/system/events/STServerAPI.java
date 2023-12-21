package system.events;

import org.omg.CORBA.IntHolder;
import org.omg.CORBA.StringHolder;

import itransportITPMS.ActionPlanDataHolder;
import itransportITPMS.AuthenticationFailedException;
import itransportITPMS.EquipStatusDataSeqHolder;
import itransportITPMS.IncidentDataHolder;
import itransportITPMS.IncidentDataSeqHolder;
import itransportITPMS.InvalidSessionIdException;
import itransportITPMS.LabelData;
import itransportITPMS.PlantReadingDataSeqHolder;
import itransportITPMS.PredefPlanData;
import itransportITPMS.PredefPlanDataSeqHolder;
import itransportITPMS.RemoteCtrlDataSeqHolder;
import itransportITPMS.TrafficMeasureDataSeqHolder;
import itransportITPMS.VMSMsgData;
import itransportITPMS.VMSMsgDataSeqHolder;
import itransportITPMS.itransport_ITPMS_InterfacePOA;
import itransportITPMS.longSeqHolder;
import org.apache.log4j.Logger;
import system.properties.App_Properties;
import system.properties.Global_Vars;

public class STServerAPI extends itransport_ITPMS_InterfacePOA{
    
    /* Log Constant for System Application */
    public final static Logger writeLog = Logger.getLogger("SystemApplicationLog");

    @Override
    public int ITPT_ST_AP_Request(int arg0, int arg1, ActionPlanDataHolder arg2)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_Alert_Ack(int arg0, String arg1)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_Ctrl_Mode(int arg0, short arg1)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_Equip_Status_Poll(int arg0, String arg1,
                    EquipStatusDataSeqHolder arg2) throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_IR(int arg0, IncidentDataHolder arg1)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_IR_Finished(int arg0, int arg1)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_IR_GetList(int arg0, IncidentDataSeqHolder arg1)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_IR_Label_Update(int arg0, short arg1, LabelData[] arg2)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_Login(String arg0, String arg1)
                    throws AuthenticationFailedException {
        try{
            Global_Vars.IT_ST_CLIENT_SESSION_ID = App_Properties.generateSessionID();
            String getUsername = (App_Properties.getDBValue("ExtUserID".toUpperCase(),
                    App_Properties.getProjectIndex("ST")).trim());

            String getPassword = (App_Properties.getDBValue("ExtPassword".toUpperCase(),
                    App_Properties.getProjectIndex("ST")).trim());

            if (!((getUsername.equals(arg0)) && (getPassword.equals(arg1)))){
                Console.writeLogInfo("Authenticating ITPMS i-Transport Fail!");
                throw new itransportEA.AuthenticationFailedException();
            }
            
            Console.writeLogInfo("Authenticating ITPMS i-Transport Success!");
            
            return Integer.parseInt(String.valueOf(Global_Vars.IT_ST_CLIENT_SESSION_ID));
            
        }catch(Exception ex){
            writeLog.error("Authenticating ITPMS i-Transport Fail!");
            throw new itransportITPMS.AuthenticationFailedException();
        }
    }

    @Override
    public int ITPT_ST_Logout(int arg0) throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_PP_Delete(int arg0, int arg1)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_PP_GetList(int arg0, PredefPlanDataSeqHolder arg1)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_PP_Insert(int arg0, PredefPlanData arg1, IntHolder arg2)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_PP_Update(int arg0, PredefPlanData arg1)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_PastPlantReading_Get(int arg0, long arg1, long arg2,
                    String arg3, PlantReadingDataSeqHolder arg4)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_PastStatusChange_Get(int arg0, long arg1, long arg2,
                    String arg3, EquipStatusDataSeqHolder arg4)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_PastTrafficMeasure_Get(int arg0, long arg1, long arg2,
                    TrafficMeasureDataSeqHolder arg3) throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_Ping(int arg0) throws InvalidSessionIdException {
        if (arg0 == Integer.parseInt(String.valueOf(Global_Vars.IT_ST_CLIENT_SESSION_ID))){
            return 0;
        }

        throw new InvalidSessionIdException();
    }

    @Override
    public int ITPT_ST_Reading_Alarm_Ack(int arg0, String arg1, String arg2,
                    String arg3) throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_RemoteControl(int arg0, String arg1, String[] arg2,
                    RemoteCtrlDataSeqHolder arg3, longSeqHolder arg4)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_SystemSettings_Get(int arg0, String arg1,
                    StringHolder arg2) throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_SystemSettings_Set(int arg0, String arg1, String arg2)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_Tagging(int arg0, String arg1, String arg2)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_Tech_Alarm_Ack(int arg0, String arg1, String arg2,
                    String arg3) throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_VMSCate_Delete(int arg0, short arg1)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_VMSCate_Insert(int arg0, short arg1, String arg2)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_VMSCate_Update(int arg0, short arg1, String arg2)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_VMSLibrary_Get(int arg0, short arg1, String arg2,
                    String arg3, VMSMsgDataSeqHolder arg4)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_VMSLibrary_GetUpdate(int arg0, VMSMsgDataSeqHolder arg1)
                    throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }

    @Override
    public int ITPT_ST_VMSLibrary_Update(int arg0, short arg1, String arg2,
                    String arg3, VMSMsgData[] arg4) throws InvalidSessionIdException {
            // TODO Auto-generated method stub
            return 0;
    }
}
