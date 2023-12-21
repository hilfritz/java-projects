package system.modules;

import java.io.*;
import itransportEA.*;
import system.common.*;

import java.util.Calendar;
import org.omg.CosNaming.*;
import system.sequencers.*;

import org.apache.log4j.Logger;
import system.properties.Configuration;

public class ClientImpl
{

  /* Initialize log for this package */
  static Logger logger = Logger.getLogger(ClientImpl.class);
	
  public static boolean isClientAuthenticated_ = false;

  /* Initialize the EA_itransport Interface */
  public static EA_itransport_Interface _intf = null;

  public synchronized static int send_Traffic_Alert(int sessionID)
  {
    try
    {
      logger.info("Sending Traffic Alert Data...");
      
      int result = _intf.EA_ITPT_Traffic_Alert(sessionID, 
    		  			IDLImplementation.GetTrafficAlertData());

      logger.info("Sending Traffic Alert Data... Completed! "+result);
      
      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "Sending Traffic Alert Data... Failed!");
    }
    return Globals.FAILURE;
  }

  public synchronized static int Send_TrafficAlert_Pending(int sessionID)
  {
    try
    {
      logger.info("Sending Traffic Alert Pending Data...");
      
      int result = _intf.EA_ITPT_TrafficAlert_Pending(sessionID, 
    		  			IDLImplementation.GetAllTrafficAlertData());

      logger.info("Sending Traffic Alert Pending Data... Completed! "+result);
      
      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "Sending Traffic Alert Pending Data... Failed!");
    }
    return Globals.FAILURE;
  }
  
  public synchronized static int send_Ping(int sessionID)
  {
    try
    {
      logger.info("Sending Ping to Session ID "+sessionID+"...");

      int result = _intf.EA_ITPT_Ping(sessionID);

      logger.info("Sending Ping to Session ID "+sessionID+"... Completed! "+result);
      
      return result;
    }
    catch (Exception ex)
    {
      logger.info("Sending Ping to Session ID "+sessionID+"... Failed!");
      
      Globals.SERVER_SESSION_ID = 0;
      
      Globals.CLIENT_INIT = false;
      
      isClientAuthenticated_ = false;
      
      return Globals.FAILURE;
    }
  }

  

  public synchronized static int send_Equip_Status_InitialAll(int sessionID)
  {
    try
    {
      logger.info("Sending Equippment Status Initial All Data...");
      
      int resultEA = _intf.EA_ITPT_Equip_Status_InitialAll(sessionID, "EA", 
    		  				IDLImplementation.GetAllEquipStatusData("EA"));

      int resultPGS = _intf.EA_ITPT_Equip_Status_InitialAll(sessionID, "PGS", 
				IDLImplementation.GetAllEquipStatusData("PGS"));
      
      int resultRCS = _intf.EA_ITPT_Equip_Status_InitialAll(sessionID, "RCS", 
				IDLImplementation.GetAllEquipStatusData("RCS"));
      
      int result = resultEA & resultPGS & resultRCS;
      
      logger.info("Sending Equippment Status Initial All Data... Completed! "+result);
      
      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "Sending Equippment Status Initial All Data... Failed!");
    }
    return Globals.FAILURE;
  }

  public synchronized static int send_Tech_Alarm(int sessionID)
  {
    try
    {
      logger.info("Sending Tech Alarm Data...");
      
      int result = _intf.EA_ITPT_Tech_Alarm(sessionID, 
    		  			IDLImplementation.GetAllTechAlarmData());

      logger.info("Sending Tech Alarm Data... Completed! "+result);
      
      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "Sending Tech Alarm Data... Failed!");
    }
    return Globals.FAILURE;
  }

  public synchronized static int send_Tech_Alarm_Pending(int sessionID)
  {
    try
    {
      logger.info("Sending Tech Alarm Pending Data...");
      
      int result = _intf.EA_ITPT_TechAlarm_Pending(sessionID, "EA",
    		  			IDLImplementation.GetAllTechAlarmData());

      logger.info("Sending Tech Alarm Pending Data... Completed! "+result);
      
      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "Sending Tech Alarm Pending Data... Failed!");
    }
    return Globals.FAILURE;
  }
  

  public synchronized static int send_Traffic_Measure(int sessionID)
  {
    try
    {
      logger.info("Sending Traffic Measure Pending Data...");
      
      int result = _intf.EA_ITPT_Traffic_Measure(sessionID,
    		  			IDLImplementation.GetAllTrafficMeasureData());

      logger.info("Sending Traffic Measure Pending Data... Completed! "+result);
      
      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "Sending Traffic Measure Pending Data... Failed!");
    }
    return Globals.FAILURE;
  }

  
  public synchronized static int send_PastTrafficMeasure_Set(int sessionID)
  {
    try
    {
      logger.info("Sending Past Traffic Measure Set Data...");
      
      int result = _intf.EA_ITPT_PastTrafficMeasure_Set(sessionID,
    		  			IDLImplementation.GetAllTrafficMeasureData());

      logger.info("Sending Past Traffic Measure Set Data... Completed! "+result);
      
      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "Sending Past Traffic Measure Set Data... Failed!");
    }
    return Globals.FAILURE;
  }

  public synchronized static int send_PastTrafficMeasure_Start(int sessionID)
  {
    try
    {
      logger.info("Sending Past Traffic Measure Start Data...");
      
      int result = _intf.EA_ITPT_PastTrafficMeasure_Start(sessionID,
    		  			IDLImplementation.GetAllTrafficMeasureData().length);

      logger.info("Sending Past Traffic Measure Start Data... Completed! "+result);
      
      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "Sending Past Traffic Measure Start Data... Failed!");
    }
    return Globals.FAILURE;
  }

  public synchronized static int send_PastTrafficMeasure_End(int sessionID)
  {
    try
    {
      logger.info("Sending Past Traffic Measure End Data...");
      
      int result = _intf.EA_ITPT_PastTrafficMeasure_End(sessionID);

      logger.info("Sending Past Traffic Measure End Data... Completed! "+result);
      
      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "Sending Past Traffic Measure End Data... Failed!");
    }
    return Globals.FAILURE;
  }

  public synchronized static int send_AlertSnapshot(int sessionID)
  {
    try
    {
      logger.info("Sending Alert Snapshot...");

      AlertSnapshotData snapShotData = new AlertSnapshotData();
      snapShotData.alertID = Globals.ALERT_ID;
      snapShotData.snapshotFile = getBytesFromFile(new File(Configuration.getValue("AlertIDFile")));

      IDLImplementation.DisplayDataInformation(snapShotData);
      
      int result = _intf.EA_ITPT_AlertSnapshot(sessionID, Globals.ALERT_ID, snapShotData);

      logger.info("Sending Alert Snapshot... Completed!");
      
      return result;
    } 
    catch (Exception ex) 
    {
      isError(ex, "Sending Alert Snapshot... Failed!");
    }
    return Globals.FAILURE;
  }

  public synchronized static int send_PGSPastCarparkData_Set(int sessionID)
  {
    try
    {
      logger.info("Sending PGS Past Car Park Set Data...");
      
      int result = _intf.EA_ITPT_PGSPastCarparkData_Set(sessionID, 
    		  					IDLImplementation.GetAllCMSInfoData());

      logger.info("Sending PGS Past Car Park Set Data... Completed! "+result);
      
      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "Sending PGS Past Car Park Set Data... Failed!");
    }
    return Globals.FAILURE;
  }

  public synchronized static int send_PGSPastCarparkData_End(int sessionID)
  {
    try
    {
      logger.info("Sending PGS Past Car Park End Data...");
      
      int result = _intf.EA_ITPT_PGSPastCarparkData_End(sessionID);

      logger.info("Sending PGS Past Car Park End Data... Completed! "+result);
      
      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "Sending PGS Past Car Park End Data... Failed!");
    }
    return Globals.FAILURE;
  }

  public synchronized static int send_PGSPastCarparkData_Start(int sessionID)
  {
    try
    {
      logger.info("Sending PGS Past Car Park Start Data...");
      
      int result = _intf.EA_ITPT_PGSPastCarparkData_Start(sessionID, 
    		  			IDLImplementation.GetAllCMSInfoData().length);

      logger.info("Sending PGS Past Car Park Start Data... Completed! "+result);
      
      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "Sending PGS Past Car Park Start Data... Failed!");
    }
    return Globals.FAILURE;
  }

  public synchronized static int send_PGSCarparkData_Set(int sessionID)
  {
    try
    {
      logger.info("Sending PGS Car Park Set Data...");
      
      int result = _intf.EA_ITPT_PGSPastCarparkData_Set(sessionID, 
    		  				IDLImplementation.GetAllCMSInfoData());

      logger.info("Sending PGS Car Park Set Data... Completed! "+result);
      
      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "Sending PGS Car Park Set Data... Failed!");
    }
    return Globals.FAILURE;
  }

  public synchronized static int send_Travel_Time_Update(int sessionID)
  {
    try
    {
      logger.info("Sending Travel Time Data...");
      
      int result = _intf.EA_ITPT_TravelTime_Update(sessionID, 
    		  				IDLImplementation.GetAllTravelTimeData());

      logger.info("Sending Travel Time Data... Completed! "+result);
      
      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "Sending Travel Time Data... Failed!");
    }
    return Globals.FAILURE;
  }
  
  public synchronized static int send_AdjustedSpeed_Set(int sessionID)
  {
    try
    {
      logger.info("Sending Adjusted Speed Data...");
      
      int result = _intf.EA_ITPT_AdjustedSpeed_Set(sessionID, 
    		  				IDLImplementation.GetAllAdjustedSpeedData());

      logger.info("Sending Adjusted Speed Data... Completed! "+result);
      
      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "Sending Adjusted Speed Data... Failed!");
    }
    return Globals.FAILURE;
  }

  public synchronized static int send_LOS_Set(int sessionID)
  {
    try
    {
      logger.info("Sending LOS Set Data...");
      
      int result = _intf.EA_ITPT_LOS_Set(sessionID, 
    		  				IDLImplementation.GetAllLOSData());

      logger.info("Sending LOS Set Data... Completed! "+result);
      
      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "Sending LOS Set Data... Failed!");
    }
    return Globals.FAILURE;
  }

  public synchronized static int send_End_Of_InitialSending(int sessionID)
  {
    try
    {
      logger.info("Sending End Of Initial Sending...");

      int result = _intf.EA_ITPT_End_Of_InitialSending(sessionID);

      logger.info("Sending End Of Initial Sending... Completed! "+result);
      
      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "Sending End Of Initial Sending... Failed!");
    }
    return Globals.FAILURE;
  }


  
  public synchronized static int send_RemoteCtrl_Resp(int sessionID, String execID, String cmdID, int execStatus)
  {
    try
    {
      logger.info("RemoteCtrl_Resp()...");

      logger.info("Execution ID:" + execID + ", Command ID:" + cmdID);

      int result = _intf.EA_ITPT_RemoteCtrl_Resp(sessionID, execID, cmdID, execStatus);

      logger.info("RemoteCtrl_Resp()... Completed! (" + result + ")");

      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "RemoteCtrl_Resp()... Failed!");
    }
    return Globals.FAILURE;
  }
  
  public synchronized static int send_VMSMessage_InitialAll(int sessionID)
  {
    try
    {
      logger.info("Sending VMS Message Initial All Data...");
      
      int resultEA = _intf.EA_ITPT_VMSMessage_InitialAll(sessionID, "EA", 
    		  					IDLImplementation.GetAllVMSMsgData("EA"));

      int resultPGS = _intf.EA_ITPT_VMSMessage_InitialAll(sessionID, "PGS", 
								IDLImplementation.GetAllVMSMsgData("PGS"));

      int result = resultEA & resultPGS;
      
      logger.info("Sending VMS Message Initial All Data... Completed! "+result);
      
      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "Sending VMS Message Initial All Data... Failed!");
    }
    return Globals.FAILURE;
  }

  public synchronized static int send_VMSMessage_Update(int sessionID, String euipmentType, String equipmentID, VMSMsgData vmsMsgData)
  {
    try
    {
      logger.info("Sending VMS Message Update Data...");

      IDLImplementation.DisplayDataInformation(vmsMsgData);
      
      int result = _intf.EA_ITPT_VMSMessage_Update(sessionID, euipmentType, equipmentID, vmsMsgData);
      
      logger.info("Sending VMS Message Update Data... Completed! "+result);
      
      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "Sending VMS Message Update Data... Failed!");
    }
    return Globals.FAILURE;
  }
  
  public synchronized static int send_Equip_Status(int sessionID, EquipStatusData[] struct)
  {
    try
    {

      logger.info("Sending Equipment Status Data...");
      
      int result = _intf.EA_ITPT_Equip_Status(sessionID, struct);

      logger.info("Sending Equipment Status Data... Completed! "+result);
      
      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "Sending Equipment Status Data... Failed!");
    }
    return Globals.FAILURE;
  }
  
  public synchronized static int send_LogOut(int sessionID)
  {
    try
    {
      logger.info("Sending Logout...");

      int result = _intf.EA_ITPT_Logout(sessionID);

      logger.info("Sending Equipment Logout... Completed! "+result);

      return result;
    }
    catch (Exception ex)
    {
      isError(ex, "Sending Equipment Logout... Failed!");
    }
    return Globals.FAILURE;
  }

  public synchronized static void isError(Exception ex, String errMsg)
  {
    String xMessage = ex.getMessage();

    logger.debug(errMsg + " " + xMessage);

    ex.printStackTrace();

    if ((xMessage.contains("OBJECT_NOT_EXIST")) || 
    		(xMessage.contains("InvalidSessionIDException")))
      isClientAuthenticated_ = false;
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

  /**
   * @title  init
   * @desc   Initialize the Client
   * @return boolean
   * @throws FileNotFoundException
   * @throws IOException
   */
  public static synchronized boolean init()throws FileNotFoundException, IOException
  {
    try
    {
      NamingContextExt contextName = CorbaConfiguration.getNamingContext();

      NameComponent[] nameComp = contextName.to_name(Configuration.getValue("ITPTContextName").trim());

	  org.omg.CORBA.Object obj = contextName.resolve(nameComp);

	  _intf = EA_itransport_InterfaceHelper.narrow(obj);
	  
	  logger.info("Initializing Client Corba... Completed!");
      
      return true;
      
    } catch (Exception ex) {
      logger.debug("Initializing Client Corba... Failed!");
      return false;
    }
  }

  /**
   * @title  isAuthenticated
   * @desc   Checks if the Authentication from EA Sim to ITPT 
   * 		 is successful
   * @return
   */
  public static synchronized boolean isAuthenticated()
  {
    try
    {
      long time = Calendar.getInstance().getTimeInMillis();
      long time_2 = time + 600000L;
      Globals.CLIENT_SESSION_ID = _intf.EA_ITPT_Login(Configuration.getValue("EAtoITPTUserID").trim(),
    		  Configuration.getValue("EAtoITPTPassword").trim(), time, time_2);

      logger.info("Authenticating EA to ITransport... Completed! " +
      							"Session ID" + Globals.CLIENT_SESSION_ID);

      return true;
    } catch (Exception ex) {
      isError(ex, "Authenticating EA to ITransport... Failed!");
      return false;
    }
  }
}