package system.modules;

import java.io.IOException;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPathExpressionException;

import org.apache.log4j.Logger;
import org.xml.sax.SAXException;

import system.properties.*;
import system.sequencers.XMLImplementation;
import system.common.Globals;

public class SendProperties
{

  /* Initialize log for this package */
  static Logger logger = Logger.getLogger(SendProperties.class);
	
  public static void checkConstantSelection(int selectedConstant)
  {
    switch (selectedConstant) { 
    case 0:
    	DisplayMessages.appProperties(); break;
    case 1:
    	ClientImpl.send_Traffic_Measure(Globals.CLIENT_SESSION_ID);
    	break;
    case 2:
    	ClientImpl.send_PastTrafficMeasure_Set(Globals.CLIENT_SESSION_ID);
    	break;
    case 3:
    	ClientImpl.send_PastTrafficMeasure_Start(Globals.CLIENT_SESSION_ID);
    	break;
    case 4:
    	ClientImpl.send_PastTrafficMeasure_End(Globals.CLIENT_SESSION_ID);
    	break;
    case 5:
    	ClientImpl.send_Traffic_Alert(Globals.CLIENT_SESSION_ID);
    	break;
    case 6:
    	ClientImpl.Send_TrafficAlert_Pending(Globals.CLIENT_SESSION_ID);
    	break;
    case 7:
      	ClientImpl.send_Equip_Status(Globals.CLIENT_SESSION_ID, Globals.EQUIP_STATUS_DATA);
      	break;
    case 8:
    	ClientImpl.send_Equip_Status_InitialAll(Globals.CLIENT_SESSION_ID);
    	break;
    case 9:
    	ClientImpl.send_AlertSnapshot(Globals.CLIENT_SESSION_ID);
    	break;
    case 10:
    	ClientImpl.send_PGSPastCarparkData_Set(Globals.CLIENT_SESSION_ID);
    	break;
    case 11:
    	ClientImpl.send_PGSPastCarparkData_Start(Globals.CLIENT_SESSION_ID);
    	break;
    case 12:
    	ClientImpl.send_PGSPastCarparkData_End(Globals.CLIENT_SESSION_ID);
    	break;
    case 13:
    	ClientImpl.send_PGSCarparkData_Set(Globals.CLIENT_SESSION_ID);
    	break;
    case 14:
    	ClientImpl.send_AdjustedSpeed_Set(Globals.CLIENT_SESSION_ID);
    	break;
    case 15:
    	ClientImpl.send_LOS_Set(Globals.CLIENT_SESSION_ID);
    	break;
    case 16:
    	ClientImpl.send_RemoteCtrl_Resp(Globals.CLIENT_SESSION_ID, 
      		  Globals.EXECUTION_ID, Globals.COMMAND_ID, Globals.EXECUTION_RESULTS);break;
    case 17:
    	ClientImpl.send_VMSMessage_InitialAll(Globals.CLIENT_SESSION_ID);
    	break;
    case 18:
    	logger.info("VMS Message Update Function Removed!");
    	break;
    case 19:
    	ClientImpl.send_Tech_Alarm(Globals.CLIENT_SESSION_ID);
    	ClientImpl.send_Equip_Status_InitialAll(Globals.CLIENT_SESSION_ID);
    	break;
    case 20:
    	ClientImpl.send_Tech_Alarm_Pending(Globals.CLIENT_SESSION_ID);
    	ClientImpl.send_Equip_Status_InitialAll(Globals.CLIENT_SESSION_ID);
    	break;
    case 21:
    	ClientImpl.send_End_Of_InitialSending(Globals.CLIENT_SESSION_ID);
    	break;
    case 22:
    	ClientImpl.send_Ping(Globals.CLIENT_SESSION_ID);
    	break;
    case 23:
    	ClientImpl.send_Travel_Time_Update(Globals.CLIENT_SESSION_ID);
    	break;
    case 24:
    	ClientImpl.send_LogOut(Globals.CLIENT_SESSION_ID);
    	break;
    case 99:
    	Configuration.loadProperties();
    	break;
    }
  }

  public static void sendConsistentMethod() throws XPathExpressionException, ParserConfigurationException, SAXException, IOException
  {
	if (XMLImplementation.QueryConfiguration("EnableTrafficMeasure").trim().contains("true"))
		ClientImpl.send_Traffic_Measure(Globals.CLIENT_SESSION_ID);
	
	
	if (XMLImplementation.QueryConfiguration("EnableAdjustedSpeed").trim().contains("true"))
		ClientImpl.send_AdjustedSpeed_Set(Globals.CLIENT_SESSION_ID);
	
	
	if (XMLImplementation.QueryConfiguration("EnableLOSSet").trim().contains("true"))
		ClientImpl.send_LOS_Set(Globals.CLIENT_SESSION_ID);
	
	
	if (XMLImplementation.QueryConfiguration("EnableTravelTime").trim().contains("true"))
		ClientImpl.send_Travel_Time_Update(Globals.CLIENT_SESSION_ID);
	
	
	if (XMLImplementation.QueryConfiguration("EnablePGSCarparkData").trim().contains("true"))
		ClientImpl.send_PGSCarparkData_Set(Globals.CLIENT_SESSION_ID);
	
  }

  public static void mInitiateAllData() throws XPathExpressionException, ParserConfigurationException, SAXException, IOException
  {
	if (XMLImplementation.QueryConfiguration("EnableTrafficAlert").trim().contains("true"))
		ClientImpl.Send_TrafficAlert_Pending(Globals.CLIENT_SESSION_ID);
	
	if (XMLImplementation.QueryConfiguration("EnableTechnicalAlarm").trim().contains("true"))
		ClientImpl.send_Tech_Alarm_Pending(Globals.CLIENT_SESSION_ID);
	
	
	if (XMLImplementation.QueryConfiguration("EnableEquipmentStatus").trim().contains("true"))
		ClientImpl.send_Equip_Status_InitialAll(Globals.CLIENT_SESSION_ID);
	
	
	if (XMLImplementation.QueryConfiguration("EnableVMSMessage").trim().contains("true"))
		ClientImpl.send_VMSMessage_InitialAll(Globals.CLIENT_SESSION_ID);
	
	
	if (XMLImplementation.QueryConfiguration("EnableEndOfInitialSending").trim().contains("true"))
		ClientImpl.send_End_Of_InitialSending(Globals.CLIENT_SESSION_ID);
	
  }

  public static void sendPGSMethod()
  {
    ClientImpl.send_PGSCarparkData_Set(Globals.CLIENT_SESSION_ID);
  }
}