package system.modules;

import java.io.*;

import itransportEA.*;

import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.omg.CORBA.*;
import java.util.Random;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPathExpressionException;

import system.properties.*;
import system.sequencers.*;

import org.omg.CosNaming.*;
import system.common.Globals;
import org.apache.log4j.Logger;
import org.omg.PortableServer.POA;
import org.xml.sax.SAXException;

import system.common.CorbaConfiguration;

public class ServerImpl extends itransport_EA_InterfacePOA
{
  public static ClientImpl Impl_Client_Method_ = new ClientImpl();

  XMLWriteImplementation write_xml = new XMLWriteImplementation();
  
  /* Initialize log for this package */
  static Logger logger = Logger.getLogger(ServerImpl.class);
  
  /**
   * 
   * @return returns true if and only if the process is successful
   * @throws Exception
   */
  public synchronized static boolean init()throws Exception
  {
	/* Sets for the created POA */
	POA my_poa = CorbaConfiguration.getMyPOA(Configuration.getValue("EAContextName").trim());

    ServerImpl servant = new ServerImpl();

    byte[] ap_id = my_poa.activate_object(servant);

    itransport_EA_Interface ap = itransport_EA_InterfaceHelper.narrow(my_poa.id_to_reference(ap_id));

    NamingContextExt rootContext = CorbaConfiguration.getNamingContext();

    NameComponent[] ns_name = rootContext.to_name(Configuration.getValue("EAContextName").trim());

    CorbaConfiguration.bindObject(rootContext, ns_name, ap);

    my_poa.the_POAManager().activate();

    logger.info("Initializing Server... Completed!");

    CorbaConfiguration.orbRun();

    return true;
  }

  /**
   * @title 
   * @return
   */
  private int genSessionID()
  {
    return (int)(System.currentTimeMillis() % 1000000L);
  }

  public static String convertMilliseconds(Long javaTimeMilliseconds){
	SimpleDateFormat javaToRealTimeFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
	Date resultdate = new Date(javaTimeMilliseconds);
	return javaToRealTimeFormat.format(resultdate);
  }
  
  
  /**
   * 
   */
  public int ITPT_EA_AlertSnapshot_Get(int arg0, String arg1)
    throws InvalidSessionIdException
  {
	  try{
	    logger.info("Receiving ITPT_EA_AlertSnapshot_Get... Alert ID="+arg1);
	    Globals.ALERT_ID = arg1;
	    int result = ClientImpl.send_AlertSnapshot(Globals.CLIENT_SESSION_ID);
	    logger.info("Receiving ITPT_EA_AlertSnapshot_Get... Completed! "+result);
	    return Globals.SUCCESS;
	  }catch(Exception ex){
		logger.info("Receiving ITPT_EA_AlertSnapshot_Get... Failed!");
		return Globals.FAILURE;
	  }
  }

  /**
   * 
   */
  public int ITPT_EA_Ctrl_Mode(int arg0, short arg1)
    throws InvalidSessionIdException
  {
	  try{
	    logger.info("Receiving ITPT_EA_Ctrl_Mode... Mode="+arg1);
	    if ((arg1 == 1) || (arg1 == 0)) {
		  logger.info("Receiving ITPT_EA_Ctrl_Mode... Completed!");
	      return Globals.SUCCESS;
	    }
	    return -2;
	  }catch(Exception ex){
	    logger.info("Receiving ITPT_EA_Ctrl_Mode... Failed!");
  	    return Globals.FAILURE;
	  }
  }

  public int ITPT_EA_CycleTime_Set(int arg0, SMStruct[] arg1)
    throws InvalidSessionIdException
  {
	  try{
	    logger.info("Receiving ITPT_EA_CycleTime_Set...");
	    IDLImplementation.DisplayAllDataInformation(arg1);
	    logger.info("Receiving ITPT_EA_CycleTime_Set... Completed");
	    return Globals.SUCCESS;
	  }catch(Exception ex){
		logger.info("Receiving ITPT_EA_CycleTime_Set... Failed!");
		return Globals.FAILURE;
	  }
	  
  }

  public int ITPT_EA_DefaultVMSMessage(int arg0, String arg1, VMSMsgData arg2)
    throws InvalidSessionIdException
  {
	  try{
	    logger.info("Receiving ITPT_EA_DefaultVMSMessage... System ID="+arg1);
	    IDLImplementation.DisplayDataInformation(arg2);
	    logger.info("Receiving ITPT_EA_DefaultVMSMessage... Completed!");
	    return Globals.SUCCESS;
    }catch(Exception ex){
	    logger.info("Receiving ITPT_EA_DefaultVMSMessage... Failed!");
    	return Globals.FAILURE;
    }
  }

  /**
   * 
   */
  public int ITPT_EA_Equip_StatusAll_Poll(int arg0, String arg1, EquipStatusDataSeqHolder arg2)
    throws InvalidSessionIdException
  {
    logger.info("Receiving ITPT_EA_Equip_StatusAll_Poll..."+arg1);
    try{
      arg2.value = IDLImplementation.GetAllEquipStatusData(arg1);
      logger.info("Receiving ITPT_EA_Equip_StatusAll_Poll... Completed!");
      return Globals.SUCCESS;
    }
    catch (Exception ex)
    {
      logger.info("Receiving ITPT_EA_Equip_StatusAll_Poll... Failed!");
      return Globals.FAILURE;
    }
  }

  public int ITPT_EA_Equip_Status_Poll(int arg0, String arg1, String arg2, EquipStatusDataSeqHolder arg3)
    throws InvalidSessionIdException
  {
    logger.info("Receiving ITPT_EA_Equip_Status_Poll... System ID:" + arg1 + ", Equipment ID:" + arg2);
    try
    {
      arg3.value = IDLImplementation.GetAllEquipStatusData(arg1);
      logger.info("Receiving ITPT_EA_Equip_Status_Poll... Completed!");
      return Globals.SUCCESS;
    }
    catch (Exception ex)
    {
      logger.info("Receiving ITPT_EA_Equip_Status_Poll... Failed");
      return Globals.FAILURE;
    }
  }

  /**
   * 
   */
  public int ITPT_EA_FusedLinkSpeed_Set(int arg0, FusedLinkSpeedData[] arg1)
    throws InvalidSessionIdException
  {
    logger.info("Receiving ITPT_EA_FusedLinkSpeed_Set...");

    try{
    	IDLImplementation.DisplayAllDataInformation(arg1);
	    logger.info("Receiving ITPT_EA_FusedLinkSpeed_Set... Completed!");
		try{
			for (int a=0; a<Integer.parseInt(XMLImplementation.QueryConfiguration("SleepTime").trim()); a++){
				Thread.sleep(1000);
			}
		}catch(Exception ex){
			
		}
	    return Globals.SUCCESS;
    }catch(Exception ex){
    	logger.info("Receiving ITPT_EA_FusedLinkSpeed_Set... Failed!");
    	return Globals.FAILURE;
    }
  }

  public int ITPT_EA_GLIDEArm_Volume_Set(int arg0, GLIDEArmVolumeData[] arg1)
    throws InvalidSessionIdException
  {
	  try{
	    logger.info("Receiving ITPT_EA_GLIDEArm_Volume_Set..");
    	IDLImplementation.DisplayAllDataInformation(arg1);
	    logger.info("Receiving ITPT_EA_GLIDEArm_Volume_Set.. Completed!");
	    return Globals.SUCCESS;
	  }catch(Exception ex){
		  logger.info("Receiving ITPT_EA_GLIDEArm_Volume_Set.. Failed!");
		  return Globals.FAILURE;
	  }
  }

  public int ITPT_EA_IR(int arg0, IncidentDataHolder arg1)
    throws InvalidSessionIdException
  {
    logger.info("Receiving ITPT_EA_IR...");
    try
    {
      arg1.value.eaIncidentID = arg1.value.incidentID + 10;
      
	  if (Globals.ENABLE_DATABASE_CONNECTION == true){
		DBConnection.InsertData(DBStatements.insertIRData(arg1.value));
		
		for(int x=0; x<arg1.value.partner.length; x++){
			DBConnection.InsertData(DBStatements.insertIRPartner(arg1.value, arg1.value.partner[x]));
		}
		
		for(int x=0; x<arg1.value.towing.length; x++){
			DBConnection.InsertData(DBStatements.insertIRTowing(arg1.value, arg1.value.towing[x]));
		}
		
	  }
      
      logger.info("Receiving ITPT_EA_IR... Completed!");
      //IDLImplementation.DisplayDataInformation(arg1.value);
      return Globals.SUCCESS;
    }
    catch (Exception ex)
    {
      logger.debug("Receiving ITPT_EA_IR... Failed!", ex);
      return Globals.FAILURE;
    }
  }

  public int ITPT_EA_IR_Finished(int arg0, int arg1)
    throws InvalidSessionIdException
  {
	try{
		logger.info("Receiving ITPT_EA_IR_Finished... Completed! Incident Record = "+arg1);
	    return Globals.SUCCESS;
	}catch(Exception ex){
		logger.info("Receiving ITPT_EA_IR_Finished... Failed!");
		return Globals.FAILURE;
	}
  }

  public int ITPT_EA_IR_GetList(int arg0, IncidentDataSeqHolder arg1)
    throws InvalidSessionIdException
  {
    try
    {
      logger.info("Receiving ITPT_EA_IR_GetList...");
      arg1.value = IDLImplementation.GetAllIncidentData();
      logger.info("Receiving ITPT_EA_IR_GetList... Completed!");
      return Globals.SUCCESS;
    }
    catch (Exception ex)
    {
      logger.info("Receiving ITPT_EA_IR_GetList... Failed!");
      return Globals.SUCCESS;
    }
  }

  public int ITPT_EA_IR_Label_Update(int arg0, short arg1, LabelData[] arg2)
    throws InvalidSessionIdException
  {
	  try{
	    logger.info("Receiving ITPT_EA_IR_Label_Update...");
	    IDLImplementation.DisplayAllDataInformation(arg2);
	    logger.info("Receiving ITPT_EA_IR_Label_Update... Completed!");
	    return Globals.SUCCESS;
	  }catch(Exception ex){
		  logger.info("Receiving ITPT_EA_IR_Label_Update... Failed!");		  
		  return Globals.FAILURE;
	  }
    
  }

  public int ITPT_EA_IR_SetList(int arg0, IncidentData[] arg1)
    throws InvalidSessionIdException
  {
	try{
	    logger.info("Receiving ITPT_EA_IR_SetList...");
	    IDLImplementation.DisplayAllDataInformation(arg1);
	    logger.info("Receiving ITPT_EA_IR_SetList... Completed!");
	    return Globals.SUCCESS;
	}catch(Exception ex){
		logger.info("Receiving ITPT_EA_IR_SetList... Failed!");		  
		return Globals.FAILURE;
	}
  }

  public int ITPT_EA_Login(String arg0, String arg1)
    throws AuthenticationFailedException
  {
    logger.info("Receiving ITPT_EA_Login...");
    int _sessionID = genSessionID();
    String username = Configuration.getValue("ITPTtoEAUserID");
    String password = Configuration.getValue("ITPTtoEAPassword");

    logger.info("Received username = " + arg0 + " password = " + arg1);

    if ((username.equals(arg0)) && (password.equals(arg1)))
    {
      Globals.SERVER_SESSION_ID = _sessionID;

      try{
	      if (XMLImplementation.QueryConfiguration("EnableLogin").trim().contains("true")){
	          logger.info("Receiving ITPT_EA_Login... Completed! Session ID"+_sessionID);
	    	  return _sessionID;
	      }   
      }catch(Exception ex){
    	  logger.debug("Receiving ITPT_EA_Login... Failed!");
      }
      
    }

    logger.info("Receiving ITPT_EA_Login... Failed!");

    throw new AuthenticationFailedException();
    
  }

  public int ITPT_EA_Logout(int arg0)
    throws InvalidSessionIdException
  {
    logger.info("Receiving ITPT_EA_Logout...");
    Globals.SERVER_SESSION_ID = -1;
    Globals.CLIENT_INIT = false;
    logger.info("Receiving ITPT_EA_Logout... Completed!");
    return Globals.SUCCESS;
  }

  public int ITPT_EA_PGSCarparkData_Get(int arg0, String arg1, CMSInfoDataHolder arg2)
    throws InvalidSessionIdException
  {
    logger.info("Receiving ITPT_EA_PGSCarparkData_Get...");
    try
    {
      CMSInfoData[] cmsInfoData = IDLImplementation.GetAllCMSInfoData();
      arg2.value = cmsInfoData[0];

      logger.info("Receiving ITPT_EA_PGSCarparkData_Get... Completed!");
      return Globals.SUCCESS;
    }
    catch (Exception ex)
    {
      logger.info("Receiving ITPT_EA_PGSCarparkData_Get... Failed!");
    }
    return Globals.FAILURE;
  }

  public int ITPT_EA_PGSPastCarparkData_Get(int arg0, long arg1, long arg2)
    throws InvalidSessionIdException
  {
    logger.info("Receiving ITPT_EA_PGSPastCarparkData_Get...");
    logger.info("Session ID:" + strparseString(arg0) + " Start Time:" + convertMilliseconds(arg1) + " End Time:" + convertMilliseconds(arg2));
    logger.info("Receiving ITPT_EA_PGSPastCarparkData_Get... Completed!");

    Globals.ENABLE_PGSPASTCARPARK_DATA = true;

    return Globals.SUCCESS;
  }

  public int ITPT_EA_PP_Delete(int arg0, int arg1)
    throws InvalidSessionIdException
  {
    logger.info("Receiving ITPT_EA_PP_Delete... EA Plan ID:" + strparseString(arg1));
    logger.info("Receiving ITPT_EA_PP_Delete... Completed!");
    Globals.PPID = Globals.RESET;
    return Globals.SUCCESS;
  }

  public int ITPT_EA_PP_GetList(int arg0, PredefPlanDataSeqHolder arg1)
    throws InvalidSessionIdException
  {
    logger.info("Receiving ITPT_EA_PP_GetList...");
    try
    {
      arg1.value = IDLImplementation.GetAllPredefPlanData();
      logger.info("Receiving ITPT_EA_PP_GetList... Completed!");
      return Globals.SUCCESS;
    }
    catch (Exception ex)
    {
      logger.info("Receiving ITPT_EA_PP_GetList... Failed!");
    }
    return Globals.FAILURE;
  }

  public int ITPT_EA_PP_Insert(int arg0, PredefPlanData arg1, IntHolder arg2)
    throws InvalidSessionIdException
  {
    logger.info("Receiving ITPT_EA_PP_Insert...");
    logger.info("Session ID:" + strparseString(arg0));
    try {
		IDLImplementation.DisplayDataInformation(arg1);
	} catch (Exception e) {
		e.printStackTrace();
	}
    logger.info("Inserted new PP ID " + arg1.ppID);
    Globals.PPID = arg1.ppID;
    arg2.value = arg1.ppID;
    logger.info("Receiving ITPT_EA_PP_Insert... Completed!");
    return Globals.SUCCESS;
  }

  public int ITPT_EA_PP_Update(int arg0, PredefPlanData arg1)
    throws InvalidSessionIdException
  {
    logger.info("Receiving ITPT_EA_PP_Update...");
    try {
		IDLImplementation.DisplayDataInformation(arg1);
	} catch (Exception e) {
		e.printStackTrace();
	}
    Globals.PPID = arg1.ppID;
    logger.info("Receiving ITPT_EA_PP_Update... Completed!");
    return Globals.SUCCESS;
  }

  public int ITPT_EA_PastTechAlarm_Get(int arg0, String arg1, long arg2, long arg3, TechAlarmDataSeqHolder arg4)
    throws InvalidSessionIdException
  {
    try
    {
      logger.info("Receiving ITPT_EA_PastTechAlarm_Get...");
      logger.info("Start Time:" + strparseString(arg2)+", End Time:" + strparseString(arg3));
      arg4.value = IDLImplementation.GetAllTechAlarmData();

      logger.info("Receiving ITPT_EA_PastTechAlarm_Get... Completed!");
      
      return Globals.SUCCESS;
    }
    catch (Exception ex)
    {
      logger.info("Receiving ITPT_EA_PastTechAlarm_Get... Failed!");
    }
    return Globals.FAILURE;
  }

  public int ITPT_EA_PastTrafficAlert_Get(int arg0, long arg1, long arg2, TrafficAlertDataSeqHolder arg3)
    throws InvalidSessionIdException
  {
    try
    {
      logger.info("Receiving ITPT_EA_PastTrafficAlert_Get...");
      logger.info("Start Time:" + convertMilliseconds(arg1)+", End Time:" + convertMilliseconds(arg2));
      arg3.value = IDLImplementation.GetAllTrafficAlertData();
      logger.info("Receiving ITPT_EA_PastTrafficAlert_Get... Completed!");
      return Globals.SUCCESS;
    }
    catch (Exception ex)
    {
      logger.info("Receiving ITPT_EA_PastTrafficAlert_Get... Failed!");
    }
    return Globals.FAILURE;
  }

  public int ITPT_EA_PastTrafficMeasure_Get(int arg0, long arg1, long arg2)
    throws InvalidSessionIdException
  {
    try
    {
      logger.info("Receiving ITPT_EA_PastTrafficMeasure_Get...");
      logger.info("Start Time:" + convertMilliseconds(arg1)+", End Time:" + convertMilliseconds(arg2));
	  ClientImpl.send_PastTrafficMeasure_Start(Globals.CLIENT_SESSION_ID);
	  ClientImpl.send_PastTrafficMeasure_Set(Globals.CLIENT_SESSION_ID);
	  ClientImpl.send_PastTrafficMeasure_End(Globals.CLIENT_SESSION_ID);
      logger.info("Receiving ITPT_EA_PastTrafficMeasure_Get... Completed!");
      return Globals.SUCCESS;
    }
    catch (Exception ex)
    {
      logger.info("Receiving ITPT_EA_PastTrafficMeasure_Get... Failed!");
    }
    return Globals.FAILURE;
  }

  public int ITPT_EA_PastTravelTime_Get(int arg0, long arg1, long arg2, TravelTimeDataSeqHolder arg3) throws InvalidSessionIdException
  {
    try
    {
      logger.info("Receiving ITPT_EA_PastTravelTime_Get...");
      logger.info("Start Time:" + convertMilliseconds(arg1)+", End Time:" + convertMilliseconds(arg2));
      /*
      	Function commented as to check how Itransport would responsd to long time processing of EA
      	arg3.value = IDLImplementation.GetAllTravelTimeData();
      */
      
      java.util.List<TravelTimeData> lstTravelTime = new java.util.LinkedList<TravelTimeData>();

      DBConnection.con.setAutoCommit(false);
      
      Statement stmt = DBConnection.con.createStatement();
      ResultSet result = 
          stmt.executeQuery(DBStatements.queryHistTravelTime());
    
	  while (result.next()){
	      TravelTimeData chkTravelTime = new TravelTimeData();
	      chkTravelTime.ODID = Integer.parseInt(result.getString(1));
	      chkTravelTime.travelTime = Byte.parseByte(result.getString(2));
	      chkTravelTime.confidenceLevel = Byte.parseByte(result.getString(5));
	      chkTravelTime.measureType = Short.parseShort(result.getString(4));
	      chkTravelTime.timeStamp = (new Date().getTime());
	      lstTravelTime.add(chkTravelTime);	
	  }
  	
      arg3.value = ((itransportEA.TravelTimeData[])
    		  lstTravelTime.toArray(
  					(new itransportEA.TravelTimeData[0])));

      logger.info("Receiving ITPT_EA_PastTravelTime_Get... Completed!");
      
      return Globals.SUCCESS;
    }
    catch (Exception ex)
    {
      logger.info("Receiving ITPT_EA_PastTravelTime_Get... Failed!");
    }
    return Globals.FAILURE;
  }

  public int ITPT_EA_PhaseTime_Changes(int arg0, SitePhaseStatusStruct[] arg1) throws InvalidSessionIdException
  {
    logger.info("Receiving ITPT_EA_PhaseTime_Changes...");
    try {
		IDLImplementation.DisplayAllDataInformation(arg1);
	} catch (Exception e) {
		e.printStackTrace();
	};
    logger.info("Receiving ITPT_EA_PhaseTime_Changes... Completed!");
    return Globals.SUCCESS;
  }

  public int ITPT_EA_Ping(int arg0)
    throws InvalidSessionIdException
  {
    if (arg0 != -1){
		logger.info("Receiving ITPT_EA_Ping...");
	    logger.info("Ping Session ID:" + strparseString(arg0));
	    logger.info("Receiving ITPT_EA_Ping... Completed");
	    
	    try{
		    if (XMLImplementation.QueryConfiguration("EnablePing").trim().contains("true")){
		    	return Globals.SUCCESS;
		    }
	    }catch(Exception ex){
	    	logger.debug("Receiving ITPT_EA_Ping... Failed");
	    }
    }
    
    throw new InvalidSessionIdException();
  }

  public int ITPT_EA_RemoteControl(int arg0, String arg1, String arg2, String arg3, RemoteCtrlData arg4) throws InvalidSessionIdException
  {
	logger.info("Receiving ITPT_EA_RemoteControl...");
	try{
		logger.info("System ID="+arg1+", Execution ID="+arg2+", Command ID="+arg3);
		
		if (Globals.ENABLE_DATABASE_CONNECTION == true){
			DBConnection.InsertData(DBStatements.insertRemoteControlData(arg2, arg3, arg4));
		}
		
		if (arg4.cmdCode.contains("SET_DIM_LVL")){
			Globals.REMOTE_EXEC_ID_DIMLVL = arg2;
			Globals.REMOTE_COMM_ID_DIMLVL = arg3;
			Globals.REMOTE_DATA_DIMLVL = arg4;
			logger.info("Initializing Remote Control Response for Dim Level...");
			ApplicationThreadMethods.RespondDimLevel();
			logger.info("Initializing Remote Control Response for Dim Level... Completed");
			  
			logger.info("Receiving ITPT_EA_RemoteControl... Completed!");
			
			return Globals.SUCCESS;
		}
		
		Globals.REMOTE_EXEC_ID_VMSMSG = arg2;
		Globals.REMOTE_COMM_ID_VMSMSG = arg3;
		Globals.REMOTE_DATA_VMSMSG = arg4;
		logger.info("Initializing Remote Control Response for VMS Message...");
		ApplicationThreadMethods.RespondVMSMsg();
		logger.info("Initializing Remote Control Response for VMS Message... Completed");
		  
		logger.info("Receiving ITPT_EA_RemoteControl... Completed!");
		
		if (XMLImplementation.QueryConfiguration("EnableSleepTime").trim().contains("true")){
			for (int a=0; a<Integer.parseInt(XMLImplementation.QueryConfiguration("SleepTime").trim()); a++){
				Thread.sleep(1000);
			}
		}
		
		return Globals.SUCCESS;
	
	}catch(Exception ex){
		logger.debug("Receiving ITPT_EA_RemoteControl... Failed!",ex);
	}
	return Globals.FAILURE;

  }

  public int ITPT_EA_Shutdown_Signal(int arg0, long arg1, short arg2)
    throws InvalidSessionIdException
  {
    logger.info("Receiving ITPT_EA_Shutdown_Signal...");
    logger.info("Shutdown Date:" + strparseString(arg1)+", Status:" + strparseString(arg2));
    logger.info("Receiving ITPT_EA_Shutdown_Signal... Completed!");
    System.exit(0);
    return Globals.SUCCESS;
  }

  public int ITPT_EA_SitePlan_Change(int arg0, SitePlanStatusStruct[] arg1) throws InvalidSessionIdException
  {
    logger.info("Receiving ITPT_EA_SitePlan_Change...");
    try {
		IDLImplementation.DisplayAllDataInformation(arg1);
	    logger.info("Receiving ITPT_EA_SitePlan_Change... Completed!");
	    return Globals.SUCCESS;
	} catch (Exception ex) {
		logger.debug("Receiving ITPT_EA_SitePlan_Change... Failed!", ex);
	}
    return Globals.FAILURE;
  }

  public int ITPT_EA_SitePlan_Set(int arg0, SplitPlanStruct[] arg1) throws InvalidSessionIdException
  {
    logger.info("Receiving ITPT_EA_SitePlan_Set...");
    try {
		IDLImplementation.DisplayAllDataInformation(arg1);
	    logger.info("Receiving ITPT_EA_SitePlan_Set... Completed!");
	    return Globals.SUCCESS;
	} catch (Exception ex) {
		logger.debug("Receiving ITPT_EA_SitePlan_Set... Failed!", ex);
	}
    return Globals.FAILURE;
  }

  public int ITPT_EA_SystemSettings_Get(int arg0, String arg1, StringHolder arg2)
    throws InvalidSessionIdException
  {
    logger.info("Receiving ITPT_EA_SystemSettings_Get...");
    logger.info("Configure Param Name:" + arg1);
    logger.info("Setting Configuration Parameter Value = 600");
    arg2.value = "600";
    logger.info("Receiving ITPT_EA_SystemSettings_Get... Completed!");
	try{
		for (int a=0; a<Integer.parseInt(XMLImplementation.QueryConfiguration("SleepTime").trim()); a++){
			Thread.sleep(1000);
		}
	}catch(Exception ex){
		
	}
    return Globals.SUCCESS;
  }

  public int ITPT_EA_SystemSettings_Set(int arg0, String arg1, String arg2)
    throws InvalidSessionIdException
  {
    logger.info("Receiving ITPT_EA_SystemSettings_Set...");
    logger.info("Configure Param Name:" + arg1 + ", Configure Param Value:" + arg2);
    logger.info("Receiving ITPT_EA_SystemSettings_Set... Completed!");
    return Globals.SUCCESS;
  }

  public int ITPT_EA_Tagging(int arg0, String arg1, short arg2)
    throws InvalidSessionIdException
  {
    logger.info("Receiving ITPT_EA_Tagging...");
    logger.info("Equipment ID:" + arg1);

    if (arg2 == 1) {
      logger.info("Mode: Remote Control - " + strparseString(arg2));
    }
    else if (arg2 == 3) {
      logger.info("Mode: Local Control - " + strparseString(arg2));
    }
    else {
      logger.info("Mode:UNKNOWN");
    }

    logger.info("Receiving ITPT_EA_Tagging... Completed!");

    return Globals.SUCCESS;
  }

  public int ITPT_EA_Tech_Alarm_Ack(int arg0, String arg1, String arg2)
    throws InvalidSessionIdException
  {
    logger.info("Receiving ITPT_EA_Tech_Alarm_Ack...");
    logger.info("System ID:"+arg1+", Alarm ID:" + arg2);
    logger.info("Receiving ITPT_EA_Tech_Alarm_Ack... Completed!");
    return Globals.SUCCESS;
  }

  public int ITPT_EA_Traffic_Alert_Ack(int arg0, String arg1, short arg2)
    throws InvalidSessionIdException
  {
    logger.info("Receiving ITPT_EA_Traffic_Alert_Ack... Alert ID"+arg1);
    logger.info("Receiving ITPT_EA_Traffic_Alert_Ack... Completed!");
    return Globals.SUCCESS;
  }

  public int ITPT_EA_TravelTime_Get(int arg0, TravelTimeDataSeqHolder arg1)
    throws InvalidSessionIdException
  {
    logger.info("Receiving ITPT_EA_TravelTime_Get...");
    try
    {
      arg1.value = IDLImplementation.GetAllTravelTimeData();
      logger.info("Receiving ITPT_EA_TravelTime_Get... Completed!");
      return Globals.SUCCESS;
    }
    catch (Exception ex)
    {
      logger.info("Receiving ITPT_EA_TravelTime_Get... Failed!");
    }
    return Globals.FAILURE;
  }

  public int ITPT_EA_TravelTime_Update(int arg0, TravelTimeData[] arg1)
    throws InvalidSessionIdException
  {
    try{
        logger.info("Receiving ITPT_EA_TravelTime_Update...");
        IDLImplementation.DisplayAllDataInformation(arg1);
        logger.info("Receiving ITPT_EA_TravelTime_Update... Completed!");
        return Globals.SUCCESS; 	
      }catch(Exception ex){
        logger.info("Receiving ITPT_EA_TravelTime_Update... Failed!");
      }
      return Globals.FAILURE;
  }

  public int ITPT_EA_VMSCate_Delete(int arg0, short arg1)
    throws InvalidSessionIdException
  {
    try{
        logger.info("Receiving ITPT_EA_VMSCate_Delete...");
        logger.info("Category ID:" + strparseString(arg1));
        logger.info("Receiving ITPT_EA_VMSCate_Delete... Completed!");
        return Globals.SUCCESS; 	
      }catch(Exception ex){
        logger.info("Receiving ITPT_EA_VMSCate_Delete... Failed!");
      }
      return Globals.FAILURE;
  }

  public int ITPT_EA_VMSCate_Insert(int arg0, short arg1, String arg2)
    throws InvalidSessionIdException
  {
    try{
        logger.info("Receiving ITPT_EA_VMSCate_Insert...");
        logger.info("Session ID:" + strparseString(arg0)+", Category ID:" + strparseString(arg1)+", Category Name:" + arg2);
        logger.info("Receiving ITPT_EA_VMSCate_Insert... Completed!");
        return Globals.SUCCESS; 	
      }catch(Exception ex){
        logger.info("Receiving ITPT_EA_VMSCate_Insert... Failed!");
      }
      return Globals.FAILURE;
  }

  public int ITPT_EA_VMSCate_Update(int arg0, short arg1, String arg2)
    throws InvalidSessionIdException
  {
    try{
  	  logger.info("Receiving ITPT_EA_VMSCate_Update...");
      logger.info("Category ID:" + strparseString(arg1)+", Category Name:" + arg2);
      logger.info("Receiving ITPT_EA_VMSCate_Update... Completed!");
      return Globals.SUCCESS; 	
    }catch(Exception ex){
      logger.info("Receiving ITPT_EA_VMSCate_Update... Failed!");
    }
    return Globals.FAILURE;
  }

  public int ITPT_EA_VMSLibrary_Get(int arg0, short arg1, String arg2, String arg3, VMSMsgDataSeqHolder arg4)
    throws InvalidSessionIdException
  {
	logger.info("Receiving ITPT_EA_VMSLibrary_Get...");
	logger.info("Category ID:"+arg1+", EquipType:"+arg2+", Corridor Code:"+arg3);
	try{
		arg4.value = IDLImplementation.GetAllVMSMsgData("EA");
		logger.info("Receiving ITPT_EA_VMSLibrary_Get... Completed!");
		return Globals.SUCCESS;
	}catch(Exception ex){
		logger.info("Receiving ITPT_EA_VMSLibrary_Get... Failed!");
	}
	return Globals.FAILURE;
  }

  public int ITPT_EA_VMSLibrary_GetUpdate(int arg0, String arg1, long arg2, long arg3, VMSMsgDataSeqHolder arg4)
    throws InvalidSessionIdException
  {
	logger.info("Receiving ITPT_EA_VMSLibrary_GetUpdate...");
	try{
		arg4.value = IDLImplementation.GetAllVMSMsgData("EA");
		//arg4.value = IDLImplementation.GetAllVMSMsgData("PGS");
		logger.info("Receiving ITPT_EA_VMSLibrary_GetUpdate... Completed!");
		return Globals.SUCCESS;
	}catch(Exception ex){
		logger.info("Receiving ITPT_EA_VMSLibrary_GetUpdate... Failed!");
	}
	return Globals.FAILURE;
  }

  public int ITPT_EA_VMSLibrary_Set(int arg0, short arg1, String arg2, String arg3, VMSMsgData[] arg4)
    throws InvalidSessionIdException
  {
	  try{
	    logger.info("Receiving ITPT_EA_VMSLibrary_Set...");
	    logger.info("Category ID:"+strparseString(arg1)+", Equipment Type:"+arg2+", Corridor Code:"+arg3);
	    IDLImplementation.DisplayAllDataInformation(arg4);
	    logger.info("Receiving ITPT_EA_VMSLibrary_Set... Completed!");
	    return Globals.SUCCESS;
	  }catch (Exception ex){
	    logger.info("Receiving ITPT_EA_VMSLibrary_Set... Failed!");
	  }
	  return Globals.FAILURE;
  }

  public int ITPT_EA_VMSMessage_Get(int arg0, String arg1, String arg2, VMSMsgDataHolder arg3)
    throws InvalidSessionIdException
  {
	logger.info("Receiving ITPT_EA_VMSMessage_Get...");
	try{
		Any anyRemotePage = ORB.init().create_any();
		Random random = new Random();
		EAMsgPageData eaMsgPageData = new EAMsgPageData();
		try {
			eaMsgPageData = IDLImplementation.GetAllEAMsgPageData();
		} catch (Exception e) {
			e.printStackTrace();
		}
		EAMsgPageDataHelper.insert(anyRemotePage, eaMsgPageData);
		
		Globals.VMS_MSG_DATA.categoryID = Short.parseShort(String.valueOf(random.nextInt((11))));
		Globals.VMS_MSG_DATA.corridorCode = String.valueOf(random.nextInt(((( 56 - 50 ) + 1 ) ) + 50));
		Globals.VMS_MSG_DATA.equipType = arg1;
		Globals.VMS_MSG_DATA.inhibition = Byte.parseByte(String.valueOf(random.nextInt(1)));
		Globals.VMS_MSG_DATA.equipID = arg2;
		Globals.VMS_MSG_DATA.lastUpdateTime = (new Date().getTime());
		Globals.VMS_MSG_DATA.page = anyRemotePage;
		logger.info("Receiving ITPT_EA_VMSMessage_Get... Completed!");
		return Globals.SUCCESS;
	}catch(Exception ex){
		logger.info("Receiving ITPT_EA_VMSMessage_Get... Failed!");
	}
	return Globals.FAILURE;
  }

  public int ITPT_EA_VMSDisplayAll_Poll(int sessionID, String systemID, VMSMsgDataSeqHolder msgList) throws InvalidSessionIdException {
	logger.info("Receiving ITPT_EA_VMSDisplayAll_Poll...");
	try{
		msgList.value = IDLImplementation.GetAllVMSMsgData(systemID);
		logger.info("Receiving ITPT_EA_VMSDisplayAll_Poll... Completed!");
		return Globals.SUCCESS;
	}catch(Exception ex){
		logger.info("Receiving ITPT_EA_VMSDisplayAll_Poll... Failed!");
	}
	return Globals.FAILURE;
  }

  public String strparseString(short arg) {
    return String.valueOf(arg);
  }

  public String strparseString(long arg) {
    return String.valueOf(arg);
  }

  public String strparseString(int arg) {
    return String.valueOf(arg);
  }

  public String strparseString(byte arg) {
    return String.valueOf(arg);
  }

  public String strparseString(boolean arg) {
    return String.valueOf(arg);
  }

  public String strparseString(float arg) {
    return String.valueOf(arg);
  }

  public static byte[] getBytesFromFile(File file) throws IOException {
    InputStream is = new FileInputStream(file);

    long length = file.length();

    byte[] bytes = new byte[(int)length];

    int offset = 0;
    int numRead = 0;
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
}