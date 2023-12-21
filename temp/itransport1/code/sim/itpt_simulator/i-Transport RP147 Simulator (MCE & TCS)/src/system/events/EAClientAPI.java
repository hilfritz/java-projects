/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package system.events;

import itransportEA.EquipStatusData;
import itransportEA.VMSMsgData;
import java.io.*;
import java.util.Calendar;
import org.apache.log4j.Logger;
import system.database.getEADBInfo;
import system.properties.App_Properties;
import system.properties.Global_Vars;

public class EAClientAPI {

    /* Log Constant for System Application */
    public final static Logger writeLog = Logger.getLogger("SystemApplicationLog");

    public static int send_Traffic_Alert()
    {
      try
      {
        int result = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_Traffic_Alert(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)), 
                                          getEADBInfo.querySingleTrafficAlertData(false));
      
        Console.writeLogInfo("EA CLNT: Sending Traffic Alert Data... Completed! "+result);

        return result;
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: EA CLNT: Sending Traffic Alert Data... Failed!");
      }
      return Global_Vars.FAILURE;
    }

    public static int send_TrafficAlert_Pending()
    {
      try
      {
        int result = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_TrafficAlert_Pending(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)), 
                                          getEADBInfo.queryTrafficAlertData(true));

        Console.writeLogInfo("EA CLNT: Sending Traffic Alert Pending Data... Completed! "+result);

        return result;
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: Sending Traffic Alert Pending Data... Failed!");
      }
      return Global_Vars.FAILURE;
    }


    public static int send_Equip_Status_InitialAll()
    {
      try
      {
        Console.writeLogInfo("EA CLNT: Sending Equippment Status Initial All Data...");

        int resultEA = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_Equip_Status_InitialAll(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)), "EA", 
                                                  getEADBInfo.queryEquipStatusData("EA",""));

        int resultPGS = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_Equip_Status_InitialAll(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)), "PGS", 
                                  getEADBInfo.queryEquipStatusData("PGS",""));

        int resultRCS = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_Equip_Status_InitialAll(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)), "RCS", 
                                  getEADBInfo.queryEquipStatusData("RCS",""));

        int result = resultEA & resultPGS & resultRCS;
        
        Console.writeLogInfo("EA CLNT: Sending Equippment Status Initial All Data... Completed! "+result);

        return result;
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: Sending Equippment Status Initial All Data... Failed!");
      }
      return Global_Vars.FAILURE;
    }

    public static int send_Tech_Alarm(String equipCategory)
    {
      try
      {
        Console.writeLogInfo("EA CLNT: Sending Tech Alarm Data...");

        int result = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_Tech_Alarm(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)), 
                                          getEADBInfo.queryTechAlarm(false,equipCategory));

        Console.writeLogInfo("EA CLNT: Sending Tech Alarm Data... Completed! "+result);

        return result;
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: Sending Tech Alarm Data... Failed!");
      }
      return Global_Vars.FAILURE;
    }

    public static int send_Tech_Alarm_Pending()
    {
      try
      {
        Console.writeLogInfo("EA CLNT: Sending Tech Alarm Pending Data...");

        int resultEA = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_TechAlarm_Pending(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)), "EA",
                                          getEADBInfo.queryTechAlarm(true,"EA"));

        int resultRCS = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_TechAlarm_Pending(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)), "RCS",
                                          getEADBInfo.queryTechAlarm(true,"RCS"));
        
        int resultPGS = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_TechAlarm_Pending(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)), "PGS",
                                          getEADBInfo.queryTechAlarm(true,"PGS"));
        
        int result = resultEA & resultPGS & resultRCS;
        
        Console.writeLogInfo("EA CLNT: Sending Tech Alarm Pending Data... Completed! "+result);

        return result;
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: Sending Tech Alarm Pending Data... Failed!");
      }
      return Global_Vars.FAILURE;
    }


    public static int send_Traffic_Measure()
    {
      try
      {
        Console.writeLogInfo("EA CLNT: Sending Traffic Measure Pending Data...");

        int result = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_Traffic_Measure(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)),
                                          getEADBInfo.queryTrafficMeasureData(false));

        Console.writeLogInfo("EA CLNT: Sending Traffic Measure Pending Data... Completed! "+result);

        return result;
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: Sending Traffic Measure Pending Data... Failed!");
      }
      return Global_Vars.FAILURE;
    }


    public static int send_PastTrafficMeasure_Set()
    {
      try
      {
        Console.writeLogInfo("EA CLNT: Sending Past Traffic Measure Set Data...");

        int result = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_PastTrafficMeasure_Set(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)),
                                          getEADBInfo.queryTrafficMeasureData(true));

        Console.writeLogInfo("EA CLNT: Sending Past Traffic Measure Set Data... Completed! "+result);

        return result;
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: Sending Past Traffic Measure Set Data... Failed!");
      }
      return Global_Vars.FAILURE;
    }

    public static int send_PastTrafficMeasure_Start()
    {
      try
      {
        Console.writeLogInfo("EA CLNT: Sending Past Traffic Measure Start Data...");

        int result = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_PastTrafficMeasure_Start(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)),
                                          getEADBInfo.queryTrafficMeasureData(true).length);

        Console.writeLogInfo("EA CLNT: Sending Past Traffic Measure Start Data... Completed! "+result);

        return result;
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: Sending Past Traffic Measure Start Data... Failed!");
      }
      return Global_Vars.FAILURE;
    }

    public static int send_PastTrafficMeasure_End()
    {
      try
      {
        Console.writeLogInfo("EA CLNT: Sending Past Traffic Measure End Data...");

        int result = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_PastTrafficMeasure_End(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)));

        Console.writeLogInfo("EA CLNT: Sending Past Traffic Measure End Data... Completed! "+result);

        return result;
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: Sending Past Traffic Measure End Data... Failed!");
      }
      return Global_Vars.FAILURE;
    }

    public static int send_AlertSnapshot()
    {
      try
      {
        Console.writeLogInfo("EA CLNT: Sending Alert Snapshot...");

        itransportEA.AlertSnapshotData snapShotData = new itransportEA.AlertSnapshotData();
        snapShotData.alertID = Global_Vars.ALERT_ID;
        snapShotData.snapshotFile = getBytesFromFile(Global_Vars.ALERT_SNAPSHOT_FILE);

        int result = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_AlertSnapshot(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)), 
                Global_Vars.ALERT_ID, snapShotData);

        Console.writeLogInfo("EA CLNT: Sending Alert Snapshot... Completed!");

        return result;
      } 
      catch (Exception ex) 
      {
        isError(ex, "EA CLNT: Sending Alert Snapshot... Failed!");
      }
      return Global_Vars.FAILURE;
    }

    public static byte[] getBytesFromFile(File file)
      throws IOException
    {
      InputStream is = new FileInputStream(file);

      long length = file.length();

      byte[] bytes = new byte[(int)length];

      int offset = 0;

      int numRead = offset;

      while ((offset < bytes.length) && 
        ((numRead = is.read(bytes, offset, bytes.length - offset)) >= 0)) {
        offset += numRead;
      }

      if (offset < bytes.length) {
        throw new IOException("Could not completely read file " + file.getName());
      }

      is.close();
      return bytes;
    }

      
    public static int send_PGSPastCarparkData_Set()
    {
      try
      {
        Console.writeLogInfo("EA CLNT: Sending PGS Past Car Park Set Data...");

        int result = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_PGSPastCarparkData_Set(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)), 
                                                          getEADBInfo.queryCMSInfoData(true,""));

        Console.writeLogInfo("EA CLNT: Sending PGS Past Car Park Set Data... Completed! "+result);

        return result;
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: Sending PGS Past Car Park Set Data... Failed!");
      }
      return Global_Vars.FAILURE;
    }

    public static int send_PGSPastCarparkData_End()
    {
      try
      {
        Console.writeLogInfo("EA CLNT: Sending PGS Past Car Park End Data...");

        int result = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_PGSPastCarparkData_End(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)));

        Console.writeLogInfo("EA CLNT: Sending PGS Past Car Park End Data... Completed! "+result);

        return result;
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: Sending PGS Past Car Park End Data... Failed!");
      }
      return Global_Vars.FAILURE;
    }

    public static int send_PGSPastCarparkData_Start()
    {
      try
      {
        Console.writeLogInfo("EA CLNT: Sending PGS Past Car Park Start Data...");

        int result = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_PGSPastCarparkData_Start(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)), 
                                          getEADBInfo.queryCMSInfoData(true,"").length);

        Console.writeLogInfo("EA CLNT: Sending PGS Past Car Park Start Data... Completed! "+result);

        return result;
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: Sending PGS Past Car Park Start Data... Failed!");
      }
      return Global_Vars.FAILURE;
    }

    public static int send_PGSCarparkData_Set()
    {
      try
      {
        Console.writeLogInfo("EA CLNT: Sending PGS Car Park Set Data...");

        int result = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_PGSPastCarparkData_Set(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)), 
                                            getEADBInfo.queryCMSInfoData(false,""));

        Console.writeLogInfo("EA CLNT: Sending PGS Car Park Set Data... Completed! "+result);

        return result;
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: Sending PGS Car Park Set Data... Failed!");
      }
      return Global_Vars.FAILURE;
    }

    public static int send_Travel_Time_Update()
    {
      try
      {
        Console.writeLogInfo("EA CLNT: Sending Travel Time Data...");

        int result = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_TravelTime_Update(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)), 
                                                  getEADBInfo.queryTravelTimeData(false));

        Console.writeLogInfo("EA CLNT: Sending Travel Time Data... Completed! "+result);

        return result;
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: Sending Travel Time Data... Failed!");
      }
      return Global_Vars.FAILURE;
    }

    public static int send_AdjustedSpeed_Set()
    {
      try
      {
        Console.writeLogInfo("EA CLNT: Sending Adjusted Speed Data...");

        int result = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_AdjustedSpeed_Set(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)), 
                                                  getEADBInfo.queryAdjustedSpeedData(false));

        Console.writeLogInfo("EA CLNT: Sending Adjusted Speed Data... Completed! "+result);

        return result;
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: Sending Adjusted Speed Data... Failed!");
      }
      return Global_Vars.FAILURE;
    }

    public static int send_LOS_Set()
    {
      try
      {
        Console.writeLogInfo("EA CLNT: Sending LOS Set Data...");

        int result = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_LOS_Set(Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)), 
                                                  getEADBInfo.queryLOSData(false));

        Console.writeLogInfo("EA CLNT: Sending LOS Set Data... Completed! "+result);

        return result;
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: Sending LOS Set Data... Failed!");
      }
      return Global_Vars.FAILURE;
    }

    public static int send_End_Of_InitialSending()
    {
      try
      {
        Console.writeLogInfo("EA CLNT: Sending End Of Initial Sending...");

        int result = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_End_Of_InitialSending(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)));

        Console.writeLogInfo("EA CLNT: Sending End Of Initial Sending... Completed! "+result);

        return result;
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: Sending End Of Initial Sending... Failed!");
      }
      return Global_Vars.FAILURE;
    }



    public static int send_RemoteCtrl_Resp(String execID, String cmdID, int execStatus)
    {
      try
      {
        int result = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_RemoteCtrl_Resp(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)), execID, cmdID, execStatus);

        Console.writeLogInfo("EA CLNT: Remote Control Response Execution ID:" + execID + ", Command ID:" + cmdID + " Success!");

        return result;
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: Remote Control Response Failed!");
      }
      return Global_Vars.FAILURE;
    }

    public static int send_VMSMessage_InitialAll()
    {
      try
      {
        Console.writeLogInfo("EA CLNT: Sending VMS Message Initial All Data...");

        int resultEA = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_VMSMessage_InitialAll(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)), "EA", 
                                                          getEADBInfo.queryVMSMsg("EA"));

        int resultPGS = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_VMSMessage_InitialAll(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)), "PGS", 
                                                          getEADBInfo.queryVMSMsg("PGS"));

        int result = resultEA & resultPGS;

        Console.writeLogInfo("EA CLNT: Sending VMS Message Initial All Data... Completed! "+result);

        return result;                                                                                                                                                
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: Sending VMS Message Initial All Data... Failed!");
      }
      return Global_Vars.FAILURE;
    }

    public static int send_VMSMessage_Update(String equipmentType, String equipmentID, VMSMsgData vmsMsgData)
    {
      try
      {
        Console.writeLogInfo("EA CLNT: Sending VMS Message Update Data...");

        //IDLImplementation.DisplayDataInformation(vmsMsgData);

        int result = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_VMSMessage_Update(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)), equipmentType, equipmentID, vmsMsgData);

        if (result == 0){
            Console.writeLogInfo("EA CLNT: Sending EA VMS Message Update Data... Completed! "+result);
        }else{
            Console.writeLogInfo("EA CLNT: Sending EA VMS Message Update Data... Failed! "+result);
        }
        
        return result;
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: Sending EA VMS Message Update Data... Failed!");
      }
      return -1;
    }
//
    public static int send_Equip_Status(EquipStatusData[] struct)
    {
      try
      {

        int result = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_Equip_Status(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)), struct);

        Console.writeLogInfo("EA CLNT: Sending EA Equipment Status Data... Completed! "+result);

        return result;
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: Sending Equipment EA Status Data... Failed!");
      }
      return Global_Vars.FAILURE;
    }

    public static int send_LogOut()
    {
      try
      {
        Console.writeLogInfo("EA CLNT: Sending Logout...");

        int result = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_Logout(
                Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)));

        Console.writeLogInfo("EA CLNT: Sending Equipment Logout... Completed! "+result);

        return result;
      }
      catch (Exception ex)
      {
        isError(ex, "EA CLNT: Sending Equipment Logout... Failed!");
      }
      return Global_Vars.FAILURE;
    }


    public static void instancePing()
    {
      try
      {
        Global_Vars.EA_IT_PING = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_Ping(Integer.parseInt(String.valueOf(Global_Vars.EA_IT_CLIENT_SESSION_ID)));
      }
      catch (Exception ex)
      {
        InitClientSession();
      }
      
    }
    
    public static void getPingResult(){
        if (Global_Vars.EA_IT_PING == 0){
            Console.writeLogInfo("EA CLNT: EA Ping Success!");
        }else{
            Console.writeLogInfo("EA CLNT: EA Ping Fail!");
        }
    }

    public static void isError(Exception ex, String errMsg)
    {
      writeLog.error(errMsg + " " + ex.getMessage());
    }

    public static void InitClientORB(){
        Global_Vars.OBJ_EA_INTERFACE = null;
    }
    
    public static void InitClientSession(){
        Global_Vars.EA_IT_CLIENT_SESSION_ID = 0;
    }
    
    /**
     * This function will try to authenticate from EA to I-Transport 
     */
    public static void AuthenticateEA()
    {
      try
      {
        long time = Calendar.getInstance().getTimeInMillis();
        
        long time_2 = time + 600000L;
                
        Global_Vars.EA_IT_CLIENT_SESSION_ID = Global_Vars.OBJ_EA_INTERFACE.EA_ITPT_Login(
                (App_Properties.getDBValue("ITPTUserID".toUpperCase(),
                App_Properties.getProjectIndex("EA")).trim()),
                (App_Properties.getDBValue("ITPTPassword".toUpperCase(),
                App_Properties.getProjectIndex("EA")).trim()), time, time_2);

        Console.writeLogInfo("EA CLNT: Authenticating EA to ITransport Success!");
                
      } catch (Exception ex) {
          
        isError(ex, "EA CLNT: Authenticating EA to ITransport Failed!");
        
      }
    }
    
}
