/***************************************************************************
 * MODULE NAME: APP_SEQUENCER
 * 
 * DESCRIPTION: This module will serve as the sequencer for the whole 
 * 				application. 
 * 
 * AUTHOR:      Harvy Louise Torres
 * 
 * CREATED:		4 July 2011
 * 
 ***************************************************************************/
package system.events;

import java.sql.*;
import java.util.*;
import java.util.Date;

import system.data.Data_Arrays;
import system.database.DB_Properties;
import system.globals.*;
import system.gui.Buttons;
import itransportITPMS.*;
import org.omg.CosNaming.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

import org.omg.PortableServer.POA;
import org.omg.CORBA.UserException;

import system.processes.Threads;

import org.omg.CORBA.portable.IDLEntity;
import system.properties.App_Properties;
import system.properties.Corba_Properties;

public class Sequencer extends Data_Arrays{

	
	/***
	 * Initially the application will call this Sequencer as it will
	 * load the Application Properties, Log4J Configuration and 
	 * Database Configuration
	 */
	public static void seq_system_initialize_application(String[] arg) throws Exception{
		
		// Set the configuration for the Application Properties
		App_Properties.setSimProp(arg);
		
		// Initialize the Application Properties
		App_Properties.loadProperties();
		
		// Set the configuration for the Log4J
		App_Properties.setLog4JProp();
		
		// Initialize the Log4J
		App_Properties.initLog();
		
		// Initialize the Database Connection
		DB_Properties.initJDBC();
		
	}
	
	/***
	 * Request for the CORBA ORB Structure
	 */
	public static synchronized void seq_system_corba_orb_connection() throws Exception{
		
		// Request for the ORB Structure
		Corba_Properties.initOrbStruct();
		
		if (Corba_Properties.initOrbStruct()){
			
	    	/* Initialize the Client Session */
			Threads.init_client_thread();
			
			Globals.BTN_ORB.setText("Disable Simulator");
		
		}
		
		/* Enable the Test and Show Data Structure Button */
		Buttons.enable_test_buttons(true);
		
	}
	
	
	/***
	 *	Initialize the CORBA Client Objects 
	 */
	public static synchronized void seq_system_corba_client_connection() throws Exception{
		
		NamingContextExt contextName = Corba_Properties.getNamingContext();
		
		NameComponent[] nameComp = contextName.to_name(App_Properties.getValue("ITPTContextName").trim());
		
		org.omg.CORBA.Object obj = contextName.resolve(nameComp);
		
		Globals.OBJ_INTERFACE = ITPMS_itransport_InterfaceHelper.narrow(obj);
  
	}
	
	
	/***
	 * Initialize the CORBA Server Connection
	 */
	public static void seq_system_corba_server_connection() throws UserException{
		
		/* Sets for the created POA */
		POA my_poa = Corba_Properties.getMyPOA(App_Properties.getValue("ITPMSContextName").trim());
		
		ITPMS_Server servant = new ITPMS_Server();
		
	    byte[] ap_id = my_poa.activate_object(servant);

	    itransport_ITPMS_Interface ap = itransport_ITPMS_InterfaceHelper.narrow(my_poa.id_to_reference(ap_id));

	    NamingContextExt rootContext = Corba_Properties.getNamingContext();

	    NameComponent[] ns_name = rootContext.to_name(App_Properties.getValue("ITPMSContextName").trim());

	    Corba_Properties.bindObject(rootContext, ns_name, ap);

	    seq_append_log("Bind context", false);
	    
	    my_poa.the_POAManager().activate();

	    seq_log_success_result("Server Thread Running");
    	
	    Corba_Properties.orbRun();
	    
	    Corba_Properties.clearPOA();
	    
	    seq_log_success_result("Server Thread Terminated");
	}

	
	/***
	 * Pass the information to ITPT for the Session Information.
	 * Start DateTime is when the System is down and End DateTime 
	 * is when the System started to run
	 */
	public static int seq_st_itpt_system_authentication() 
			throws AuthenticationFailedException, InvalidSessionIdException{
		
		long argStart = Calendar.getInstance().getTimeInMillis();
		
		long argEnd = argStart + 600000L;
		
		Globals.STRING_MAP_FIELDS.put("CLIENT_USER_ID",App_Properties.getValue("ITPMStoITPTUserID"));
		
		Globals.STRING_MAP_FIELDS.put("CLIENT_PASSWORD",App_Properties.getValue("ITPMStoITPTPassword"));
		
		Globals.CLIENT_SESSION_ID = Globals.OBJ_INTERFACE.ST_ITPT_Login(Globals.STRING_MAP_FIELDS.get("CLIENT_USER_ID"),
												Globals.STRING_MAP_FIELDS.get("CLIENT_PASSWORD"), argStart, argEnd);
				
		Sequencer.seq_log_success_result("CLIENT SESSION ID = "+Globals.CLIENT_SESSION_ID);
		
		if (Globals.CLIENT_SESSION_ID < 0){
			throw new InvalidSessionIdException();
		}
		
		return Constants.ACHIEVE;
		
	}
	
	
	/***
	 *	Receive the arguments passed by the ITPT for Authentication purposes.
	 *  Upon validated information, Session ID will be returned as means of 
	 *  indication that the authentication is successful.
	 * @throws AuthenticationFailedException 
	 */
	public static void seq_itpt_st_system_authentication(String arg0, String arg1) throws AuthenticationFailedException{
	    
		int _sessionID = (int)(System.currentTimeMillis() % 1000000L);
	    
	    String username = App_Properties.getValue("ITPTtoITPMSUserID");
	    String password = App_Properties.getValue("ITPTtoITPMSPassword");

	    Sequencer.seq_append_log("Passing Session ID " + _sessionID + " to ITPMS Interface");
	    
	    if ((username.equals(arg0)) && (password.equals(arg1)))
	    {
	      Globals.SERVER_SESSION_ID = _sessionID;
	      return ;
	    }

	    throw new AuthenticationFailedException();
	}
	
	
	/***
	 *	This will serve as the sequence once the connection has been 
	 *	established between ITPMS and ITPT
	 */
	public static void seq_system_initial_data_sending() throws Exception{
		
		if (App_Properties.getValue("EnInitialSending").contains("1")){
			// Send the Tech Alarm Pending
			ITPMS_Client.ST_ITPT_TechAlarm_Pending();
			
			// Send the Traffic Alert Pending
			ITPMS_Client.ST_ITPT_TrafficAlert_Pending();
			
			// Send the Reading Alarm Pending
			ITPMS_Client.ST_ITPT_ReadingAlarm_Pending();
			
			// Send the current Equipment Status Initial All 
			ITPMS_Client.ST_ITPT_Equip_Status_InitialAll();
		}
		
		// Send End of Initial Sending
		ITPMS_Client.ST_ITPT_End_Of_InitialSending();
		
	}
	
	
	//TODO Create a Sequencer for System Link Recovery
	public static void seq_system_link_recovery(){
		
	}
	
	//TODO Create a Sequencer for Platform to Fallback
	public static void seq_system_platform_fallback_sequence(){
		
	}

	//TODO Create a Sequencer for Fallback to Platform
	public static void seq_system_fallback_platform_sequence(){
		
	}
	
	//TODO Create a Sequencer for Remote Control Response	
	public static void seq_system_remote_control_response(){
		
	}
	
	
	/***
	 * This serve as the database query command structure
	 */
	public static ResultSet seq_system_database_query(String objQuery) throws SQLException{
		
		Globals.DB_CONNECTION.setAutoCommit(false);
		
		Statement argStatement = Globals.DB_CONNECTION.createStatement();
		
		ResultSet argResultSet = argStatement.executeQuery(objQuery);
		
		argStatement.close();
		
		return argResultSet;
	}
	
	
	/***
	 *	This serves as the database insert command structure 
	 */
	public static void seq_system_database_insert(String objStrings) throws SQLException{
		
		Globals.DB_CONNECTION.setAutoCommit(false);
		
		Statement argStatement = Globals.DB_CONNECTION.createStatement();
		
		argStatement.executeQuery(objStrings);
		
		argStatement.execute("COMMIT");
		
		argStatement.close();
	}
	
	
	/***
	 * This module will display data from any entity of the data structure
	 */
	public static void seq_system_display_data_structure(IDLEntity idlObj){
		
		Class<? extends IDLEntity> cls = idlObj.getClass();
		
		// Added line to distinguish between each Data
		seq_append_log(Constants.ASTERISK+cls.getSimpleName()+Constants.ASTERISK);
		
		for(Field mt:idlObj.getClass().getDeclaredFields()){
			try{ 
				cls.getDeclaredField(mt.getName()).setAccessible(true);
				if (!((mt.getName() == "_printMap") || (mt.getName() == "_cmpMap"))){
					seq_append_log(mt.getName()+" = "+cls.getDeclaredField(mt.getName()).get(idlObj));
				}
			} catch (Exception ex) {
			}
		}
	}
	
	/***
	 *	This module will go through with each IDL Implementation Data Structure 
	 */
	public static void seq_system_display_all_data_structure(IDLEntity[] idlObj){
		for(IDLEntity args:idlObj){
			seq_system_display_data_structure(args);
		}
	}

	/**
	 * This module will convert the time from Java Milliseconds
	 */
	public static String seq_java_conversion_time_format(Long javaTimeMilliseconds){
		Date resultdate = new Date(javaTimeMilliseconds);
		return Constants.DATE_TIME_FORMAT.format(resultdate);
	}
	
	/**
	 * Based from the CORBA Client list of interfaces, whatever has been selected  
	 * in CORBA Client will use this type of function in order to invoke the methods 
	 * that is being used.
	 */
	public static void seq_corba_client_testing(String strSelection) throws Exception{
		
		if (strSelection.equals("ST_ITPT_Equip_Status")){
			
			ITPMS_Client.ST_ITPT_Equip_Status(Globals.STRING_MAP_FIELDS.get("EquipStatusDataequipType"));
			
		}else{
			
			Method getMethod = ITPMS_Client.class.getMethod(strSelection, (Class<?>[]) null);
			
			getMethod.invoke(getMethod, (Object[]) null);
			
		}
		
			
	}
	
	
}
