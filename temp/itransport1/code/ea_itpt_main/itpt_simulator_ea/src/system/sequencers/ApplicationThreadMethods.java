package system.sequencers;

import itransportEA.DimLvl;
import itransportEA.DimLvlHelper;
import itransportEA.EquipStatusData;
import itransportEA.VMSMsgData;

import java.io.*;
import java.util.Date;
import java.util.List;
import java.util.Random;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPathExpressionException;

import org.apache.log4j.Logger;
import org.omg.CORBA.Any;
import org.omg.CORBA.ORB;
import org.xml.sax.SAXException;

import system.common.*;
import system.modules.*;
import system.properties.DBConnection;
import system.properties.DisplayMessages;

public class ApplicationThreadMethods
{

  private static boolean initSendMenuMessage = false;

  private static ApplicationCallThreads sysThread = new ApplicationCallThreads();

  /* Starts new session of the thread */
  private static ApplicationCallThreads sysThreads = new ApplicationCallThreads();

  /* Initialize log for this package */
  static Logger logger = Logger.getLogger(ApplicationThreadMethods.class);
  
  /**
   * @title   mInitOrb
   * @desc    Method to initialize the ORB from Visibroker
   * @history 
   * 3/01/2011  HT	Initialize the ORB for the connectivity
   * 3/3/2011   HT	Added Instance of the server and client
   * 				initialization
   */
  public void mInitOrb()
  {
	while(!Globals.ORB_INIT){
	    try
	    {
	      Globals.ORB_INIT = CorbaConfiguration.initOrbStruct();
	      Thread.sleep(1000L);
	      break;
	    } catch (Exception ex) {
	      logger.debug("CORBA Initialization... Failed!", ex);
	      System.exit(0);
	    }
	}
    
	/* Starts the Client Thread */
    if (Globals.IS_ENABLE_SERVER)
    	sysThreads.initServer();
    
    /* Starts the Server Thread */
    if (Globals.IS_ENABLE_CLIENT) {
    	sysThreads.initClient();
    }

    /* Calls the Database Connection Thread */
    sysThreads.initDatabaseConnection();

  }
  
  /**
   * @title  mInitServer
   * @desc   Initialize the Server Method
   * @throws Exception
   */
  public void mInitServer(){
    while (true){
    	try{
	    	if (Globals.ORB_INIT == true && Globals.SERVER_INIT == false) {
	    		Globals.SERVER_INIT = ServerImpl.init();
	    	}
    	} catch (Exception ex){
    		Globals.SERVER_INIT = Globals.DISABLE_CONNECTION;
    		logger.debug("Initializing Corba Server... Failed!", ex);
    	}
    }
  }
  
  /**
   * @title  mInitDatabase
   * @desc   Initialize the Database Method
   * @throws Exception
   */
  public void mInitDatabase(){
    while (true){
    	try{
	    	if (Globals.ENABLE_DATABASE_CONNECTION == false) {
	    		DBConnection.initJDBC();
	    	}
    		Thread.sleep(5000L);
    	} catch (Exception ex){
    		Globals.ENABLE_DATABASE_CONNECTION = false;
    		logger.debug("Initializing Database Connection... Failed!", ex);
    	}
    }
  }
  
  
  /**
   * @title  mInitClient
   * @desc   Initialize the Client Method
   * @throws Exception
   */
  public void mInitClient(){
    while (true){

    	try{
	    	/* Initialize the Client Properties */
	    	if (Globals.CLIENT_INIT == false) {
	    		logger.info("Waiting for EA Interface to Start...");
	    		
	    		Globals.CLIENT_INIT = ClientImpl.init();
	    		Thread.sleep(3000L);
	    		Globals.CLIENT_AUTHENTICATED = ClientImpl.isAuthenticated();
	    		Thread.sleep(3000L);
	    	}else if (Globals.CLIENT_INIT == true){
	    		if(Globals.CLIENT_AUTHENTICATED == true){
		            if (Globals.INCREMENT_STATE == 0){
		            	Globals.INCREMENT_STATE = 1;
		            } else if (Globals.INCREMENT_STATE == 1){
		            	
			            /* EA Initialized Data Sending */
			            mInitiateData();
			            
			            /* Starts the EA Manual Testing */
			            sysThread.initTest(Globals.CLIENT_AUTHENTICATED);
			            
			            /* Starts checking the Remote Control Response */
			            sysThread.initRemoteResponse(Globals.CLIENT_AUTHENTICATED);
			            
			            /* Initialize the Timer */
			            sysThread.initTmrSet(Globals.CLIENT_AUTHENTICATED);
			            
			            break;
		            }
		            
		            /* Initialize Shutdown if Shutdown is called */
		            initShutdown();
	    		}
	    	}
    	} catch(Exception ex){
    		//logger.exception("Initializing Client Error", ex);
    		
            if (ex.getMessage().contains("InvalidSessionIDException")){
            	Globals.CLIENT_AUTHENTICATED = false;
            }
    	}
    }
  }
  
  /**
   * @throws IOException 
 * @throws SAXException 
 * @throws ParserConfigurationException 
 * @throws XPathExpressionException 
 * @title  mInitiateData
   * @desc   Sends all the Initial Data from EA Simulator
   */
  private static void mInitiateData() throws XPathExpressionException, ParserConfigurationException, SAXException, IOException{
      if (XMLImplementation.QueryConfiguration("DisplayInitializeData").trim().contains("true")) 
          SendProperties.mInitiateAllData();
  }
  
  /**
   * @title  mInitTest
   * @desc   Initialize the data on menu for testing
   */
  public void mInitTest(boolean clientsAuthentication){
      try
      {
    	mProcTest(clientsAuthentication); 
      } catch (Exception ex) {
      	logger.debug("Initialize Testing Menu Failed!", ex);
      }
  }
    
  /**
   * @title mInitTmrSet
   * @desc  Initialize the Timer Settings
   * @param clientsAuthentication
   */
  public void mInitTmrSet(boolean clientsAuthentication)
  {
	int counter = 1;
    while (clientsAuthentication)
      try {
        Thread.sleep(1000L);
        counter = chkTmrCntr(counter);
      }
      catch (Exception ex) {
        //logger.exception("[Method] Init Timer Failed!",ex);
      }
  }
  
  private static int chkTmrCntr(int counter) throws XPathExpressionException, ParserConfigurationException, SAXException, IOException{
	  if (counter == 300){
		  if (counter == Globals.TIMER_FIVE_MIN && XMLImplementation.QueryConfiguration("EnableFiveMinute").trim().contains("true")){
			  SendProperties.sendConsistentMethod();
		  }
		  rstTmrCntr();
		  return 1;
	  }
	  if ((counter/Globals.TIMER_ONE) == 60){
	        /* Checks for the One and Five Minute Timer lapse */
	        if (XMLImplementation.QueryConfiguration("EnableOneMinute").trim().contains("true")){
	        	SendProperties.sendConsistentMethod();
	        	Globals.TIMER_ONE += 1;
	        }
	  }
      if ((counter/(Globals.TIMER_TWO)) == 30){
		  ClientImpl.send_Ping(Globals.CLIENT_SESSION_ID);
		  Globals.TIMER_TWO += 1;
	  }
      if ((counter/(Globals.TIMER_THREE)) == 10){
    	  if (XMLImplementation.QueryConfiguration("EnableTenSeconds").trim().contains("true")){
    		  SendProperties.sendPGSMethod();
    		  Globals.TIMER_THREE += 1;
    	  }
	  }
      counter++;
	  return counter; 
  }
  
  private static void rstTmrCntr(){
	  Globals.TIMER_ONE = Globals.RESET;
	  Globals.TIMER_TWO = Globals.TIMER_ONE;
	  Globals.TIMER_THREE = Globals.TIMER_ONE;
  }

  public static void RespondDimLevel(){
	DimLvl dimStruct = null;
	    
	ClientImpl.send_RemoteCtrl_Resp(Globals.CLIENT_SESSION_ID, Globals.REMOTE_EXEC_ID_DIMLVL, 
			Globals.REMOTE_COMM_ID_DIMLVL, Globals.SUCCESS);
	
	dimStruct = DimLvlHelper.extract(Globals.REMOTE_DATA_DIMLVL.cmdvalue);
	
	EquipStatusData equipDimLevel = new EquipStatusData();
	
	equipDimLevel.detTime = (new Date().getTime());
	equipDimLevel.equipID = Globals.REMOTE_DATA_DIMLVL.equipID;
	equipDimLevel.equipType = Globals.REMOTE_DATA_DIMLVL.equipType;
	
	if (Globals.REMOTE_DATA_DIMLVL.equipID.trim().contains("RVMS")||Globals.REMOTE_DATA_DIMLVL.equipID.trim().contains("CVMS")){
		equipDimLevel.statusCode = "dimLevel";
	}else if (Globals.REMOTE_DATA_DIMLVL.equipID.trim().contains("VMS1")||Globals.REMOTE_DATA_DIMLVL.equipID.trim().contains("VMS2")){
		equipDimLevel.statusCode = "brightLevel";
	}
	
	equipDimLevel.statusValue = dimStruct.dimLevel;
	
	EquipStatusData equipDimMode = new EquipStatusData();
	
	equipDimMode.detTime = (new Date().getTime());
	equipDimMode.equipID = Globals.REMOTE_DATA_DIMLVL.equipID;
	equipDimMode.equipType = Globals.REMOTE_DATA_DIMLVL.equipType;
	equipDimMode.statusCode = "dimMode";
	equipDimMode.statusValue = dimStruct.dimMode;
	  
	List<EquipStatusData> lstEquipmentStatus = new java.util.LinkedList<EquipStatusData>();
	
	lstEquipmentStatus.add(equipDimLevel);
	lstEquipmentStatus.add(equipDimMode);
	
	EquipStatusData[] getEquipStatusRecords = ((itransportEA.EquipStatusData[])
												lstEquipmentStatus.toArray(
												(new itransportEA.EquipStatusData[0])));
	
	ClientImpl.send_Equip_Status(Globals.CLIENT_SESSION_ID, getEquipStatusRecords);
			
  }
  
  public static void RespondVMSMsg(){

	ClientImpl.send_RemoteCtrl_Resp(Globals.CLIENT_SESSION_ID, Globals.REMOTE_EXEC_ID_VMSMSG, 
				Globals.REMOTE_COMM_ID_VMSMSG, Globals.SUCCESS);
		
	Any anyRemotePage = ORB.init().create_any();
	Random random = new Random();
	anyRemotePage = Globals.REMOTE_DATA_VMSMSG.cmdvalue;
	VMSMsgData vmsMsgData = new VMSMsgData();
		
  	if (Globals.REMOTE_DATA_VMSMSG.equipID.trim().contains("RVMS")||Globals.REMOTE_DATA_VMSMSG.equipID.trim().contains("CVMS")){

  		vmsMsgData.categoryID = Short.parseShort(String.valueOf(random.nextInt((11))));
  		vmsMsgData.corridorCode = String.valueOf(random.nextInt(((( 56 - 50 ) + 1 ) ) + 50));
  		vmsMsgData.equipType = Globals.REMOTE_DATA_VMSMSG.equipType;
  		vmsMsgData.inhibition = Byte.parseByte(String.valueOf(random.nextInt(1)));
  		vmsMsgData.equipID = Globals.REMOTE_DATA_VMSMSG.equipID;
  		vmsMsgData.lastUpdateTime = (new Date().getTime());
  		vmsMsgData.page = anyRemotePage;
  		
  	}else if (Globals.REMOTE_DATA_VMSMSG.equipID.trim().contains("VMS1")||Globals.REMOTE_DATA_VMSMSG.equipID.trim().contains("VMS2")){

  		vmsMsgData.categoryID = Short.parseShort(String.valueOf(random.nextInt((11))));
  		vmsMsgData.corridorCode = String.valueOf(random.nextInt(((( 56 - 50 ) + 1 ) ) + 50));
  		vmsMsgData.equipType = Globals.REMOTE_DATA_VMSMSG.equipType;
  		vmsMsgData.inhibition = Byte.parseByte(String.valueOf(random.nextInt(1)));
  		vmsMsgData.equipID = Globals.REMOTE_DATA_VMSMSG.equipID;
  		vmsMsgData.lastUpdateTime = (new Date().getTime());
  		vmsMsgData.page = anyRemotePage;
  		
  	}
  	
  	ClientImpl.send_VMSMessage_Update(Globals.CLIENT_SESSION_ID, Globals.REMOTE_DATA_VMSMSG.equipType.trim(),
  														Globals.REMOTE_DATA_VMSMSG.equipID.trim(), vmsMsgData);
  }
  
  public void checkRemoteControlResponse(boolean clientsAuthenticaion){
    while (true)
    {
	  if(clientsAuthenticaion){
		  try{
		      //Thread.sleep(3000);
//			  if (Globals.ENABLE_REMOTE_RESPONSE_DIMLVL == true){
//				  Globals.ENABLE_REMOTE_RESPONSE_DIMLVL = false;
//				  logger.info("Initializing Remote Control Response for Dim Level...");
//				  RespondDimLevel();
//				  logger.info("Initializing Remote Control Response for Dim Level... Completed");
//			  }
//			  if (Globals.ENABLE_REMOTE_RESPONSE_VMSMSG == true){
//				  Globals.ENABLE_REMOTE_RESPONSE_VMSMSG = false;
//				  logger.info("Initializing Remote Control Response for VMS Message...");
//				  RespondVMSMsg();
//				  logger.info("Initializing Remote Control Response for VMS Message... Completed");
//			  }
			  
			  if(Globals.ENABLE_PGSPASTCARPARK_DATA == true){
			     ClientImpl.send_PGSPastCarparkData_Start(Globals.CLIENT_SESSION_ID);
			     ClientImpl.send_PGSPastCarparkData_Set(Globals.CLIENT_SESSION_ID);
			     ClientImpl.send_PGSPastCarparkData_End(Globals.CLIENT_SESSION_ID);
			     Globals.ENABLE_PGSPASTCARPARK_DATA = false;
			  }
			  
		  }catch(Exception ex){
			  logger.debug("Checking Remote Control Response... Failed!", ex);
		  }
	  }
    }
  }
  
  /**
   * 
   * @param clientsAuthenticaion
   */
  private static void mProcTest(boolean clientsAuthenticaion)
  {
    while (true)
    {
      if (clientsAuthenticaion & (!initSendMenuMessage)) {
        System.out.println("--------Please select following option-----");
        System.out.println("Enter T for Testing  and Q for Running Mode");
      }

      if (clientsAuthenticaion){
    	  
	      try {
	        InputStreamReader reader = new InputStreamReader(System.in);
	        BufferedReader in = new BufferedReader(reader);
	
	        String input = in.readLine();
	        do
	        {
	          DisplayMessages.showMenuItems();
	
	          input = in.readLine();
	
	          if ((input.equals("X")) || (input.equals("x"))) {
	            break;
	          }
	          try
	          {
	            int choice = Integer.parseInt(input);
	            SendProperties.checkConstantSelection(choice);
	          }
	          catch (Exception ex)
	          {
	            System.out.println("Invalid selection, please select again");
	          }
	          if (input.equals("Q")) break; 
	        }while (!input.equals("q"));
	      }
	      catch (IOException e)
	      {
	        e.printStackTrace();
	      }
	      logger.info("Exit Testing Mode");
      }
    }
  }

  /**
   * 
   * @param shutdownStatusValue
   */
  protected static void initShutdown()
  {
    if (Globals.ENABLE_SHUTDOWN) {
      logger.info("Shutdown in Progress...");
      System.exit(0);
    }
  }


}