/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2010 
 * 
 * PACKAGE:    	SYSTEM.EVENTS
 * CLASS:		APP_CORBA_CLIENT
 * VERSION:     2.1
 * DESCRIPTION: Client Corba functions
 * DEVELOPER:   Harvy Louise Torres
 * CREATED:		17 August 2011

 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/17/2011       Initialization
 * HLT			 8/31/2011		 Refactor the code. No bug fixed
 * HLT			 9/7/2011		 Finalized the code for sending to ITPMS Intf
 * 								  * All Pendings items are Pending Module
 *
 ***************************************************************************/

package system.events;

import itransportITPMS.EquipStatusData;

public class ITPMS_Client extends Sequencer{
	
	/**
	 * Login Authentication Module to ITPMS Interfaces
	 * Status: Completed
	 */
	public static void ST_ITPT_Login() throws Exception {
		
		try{
			
			seq_log_success_result("ST_ITPT_Login = " + seq_st_itpt_system_authentication());
			
		}catch(Exception ex){
			
			seq_log_failed_result("ST_ITPT_Login");
			
		}
	}

	
	/**
	 * Logout the connectivity from the ITPMS Interface
	 * Status: Completed
	 */
	public static void ST_ITPT_Logout() throws Exception {
		
		try{
			
			seq_log_success_result("ST_ITPT_Logout = " +
					
					OBJ_INTERFACE.ST_ITPT_Logout((int) CLIENT_SESSION_ID));
			
		}catch(Exception ex){

			seq_log_failed_result("ST_ITPT_Logout");
			
		}
	}

	/**
	 * Querying the connectivity of the other party 
	 * Status: Completed
	 */
	public static void ST_ITPT_Ping() throws Exception {
		try{
			
			OBJ_INTERFACE.ST_ITPT_Ping((int) CLIENT_SESSION_ID);
			
		}catch(Exception ex){
			
			IS_CLIENT_PING_DEAD = true;
			
			seq_log_failed_result("Ping Failed, Retrying...");
			
		}
	}

	/**
	 * Sending the Traffic Measure Data to ITPM Interface 
	 * Status: Completed
	 */
	public static void ST_ITPT_Traffic_Measure() throws Exception {
		try{
			seq_log_success_result("ST_ITPT_Traffic_Measure = "+

					OBJ_INTERFACE.ST_ITPT_Traffic_Measure((int) CLIENT_SESSION_ID, insert_array_traffic_measure_data()));
		}catch(Exception ex){

			seq_log_failed_result("ST_ITPT_Traffic_Measure");
			
		}
	}

	/**
	 * Sending the Traffic Measure Data to ITPM Interface every 5 mins
	 * Status: Completed
	 */
	public static void ST_ITPT_Traffic_Measure_5min() throws Exception {
		try{
			seq_log_success_result("ST_ITPT_Traffic_Measure_5min = "+

					OBJ_INTERFACE.ST_ITPT_Traffic_Measure_5min((int) CLIENT_SESSION_ID, insert_array_traffic_measure_data()));
			
		}catch(Exception ex){

			seq_log_failed_result("ST_ITPT_Traffic_Measure_5min");
			
		}
	}

	/**
	 * Sending the Traffic Alert Data to ITPM Interface 
	 * Status: Completed
	 */	
	public static void ST_ITPT_Traffic_Alert() throws Exception {
		try{
			
			seq_log_success_result("ST_ITPT_Traffic_Alert = "+

					OBJ_INTERFACE.ST_ITPT_Traffic_Alert((int) CLIENT_SESSION_ID, insert_traffic_alert_data()));
			
		}catch(Exception ex){

			seq_log_failed_result("ST_ITPT_Traffic_Alert");
			
		}
	}
	
	/**
	 * Sending the Equipment Status to ITPM Interface 
	 * Status: Complete
	 */	
	public static void ST_ITPT_Equip_Status(String classID) throws Exception {
		try{
			seq_log_success_result("ST_ITPT_Equip_Status = "+
					
					OBJ_INTERFACE.ST_ITPT_Equip_Status((int) CLIENT_SESSION_ID,
																classID, 
																insert_equip_status_data()));
			
		}catch(Exception ex){

			seq_log_failed_result("ST_ITPT_Equip_Status");
			
		}
	}
	
	/**
	 * Function Overloading!
	 * This equipment status is used for the Remote Control Response.
	 * Status: Complete
	 */	
	public static void ST_ITPT_Equip_Status(String classID, EquipStatusData arg0) throws Exception {
		try{
			seq_log_success_result("ST_ITPT_Equip_Status = "+
					
					OBJ_INTERFACE.ST_ITPT_Equip_Status((int) CLIENT_SESSION_ID,
																"classID", 
																arg0));
			
		}catch(Exception ex){

			seq_log_failed_result("ST_ITPT_Equip_Status");
			
		}
	}
	
	/**
	 * Sending the Technical Alarm Data to ITPM Interface 
	 * Status: Complete
	 */	
	public static void ST_ITPT_Tech_Alarm() throws Exception {
		try{

			seq_log_success_result("ST_ITPT_Tech_Alarm = "+

					OBJ_INTERFACE.ST_ITPT_Tech_Alarm((int) CLIENT_SESSION_ID, 
							
														insert_tech_alarm_data()));
			
		}catch(Exception ex){

			seq_log_failed_result("ST_ITPT_Tech_Alarm");
			
		}
	}
	
	/**
	 * Sending the Reading Alarm Data to ITPM Interface 
	 * Status: Complete
	 */	
	public static void ST_ITPT_Reading_Alarm() throws Exception {
		try{
			
			seq_log_success_result("ST_ITPT_Reading_Alarm = "+

					OBJ_INTERFACE.ST_ITPT_Reading_Alarm((int) CLIENT_SESSION_ID, 
														insert_reading_alarm_data()));
			
		}catch(Exception ex){

			seq_log_failed_result("ST_ITPT_Reading_Alarm");
			
		}
	}

	/**
	 * Sending the Plant Reading Data to ITPM Interface 
	 * Status: Completed
	 */	
	public static void ST_ITPT_Plant_Reading() throws Exception {
		try{
			
			seq_log_success_result("ST_ITPT_Plant_Reading = "+
					
					OBJ_INTERFACE.ST_ITPT_Plant_Reading((int) CLIENT_SESSION_ID, insert_plant_reading_data()));
			
		}catch(Exception ex){
			
			seq_log_failed_result("ST_ITPT_Plant_Reading");
			
		}
	}
	
	/**
	 * Sending the Technical Alarm Pending to ITPM Interface 
	 * Status: Pending
	 */	
	public static void ST_ITPT_TechAlarm_Pending() throws Exception {
		try{
			
			seq_log_success_result("ST_ITPT_TechAlarm_Pending = "+
					
					OBJ_INTERFACE.ST_ITPT_TechAlarm_Pending((int) CLIENT_SESSION_ID, 
							
																	insert_array_tech_alarm_data()));
			
		}catch(Exception ex){

			seq_log_failed_result("ST_ITPT_TechAlarm_Pending");
			
		}
	}

	/**
	 * Sending the Reading Alarm Pending to ITPM Interface 
	 * Status: Pending
	 */	
	public static void ST_ITPT_ReadingAlarm_Pending() throws Exception {
		try{
			
			seq_log_success_result("ST_ITPT_ReadingAlarm_Pending = "+

					OBJ_INTERFACE.ST_ITPT_ReadingAlarm_Pending((int) CLIENT_SESSION_ID, 
							
																	insert_array_reading_alarm_data()));
			
		}catch(Exception ex){
			
			seq_log_failed_result("ST_ITPT_ReadingAlarm_Pending");
			
		}
	}

	/**
	 * Sending the Traffic Alert Pending to ITPM Interface 
	 * Status: Pending
	 */	
	public static void ST_ITPT_TrafficAlert_Pending() throws Exception {
		try{
			
			seq_log_success_result("ST_ITPT_TrafficAlert_Pending = "+
					
					OBJ_INTERFACE.ST_ITPT_TrafficAlert_Pending((int) CLIENT_SESSION_ID, 
							
																	insert_array_traffic_alert_data()));
			
		}catch(Exception ex){

			seq_log_failed_result("ST_ITPT_TrafficAlert_Pending");
			
		}
	}
	
	/**
	 * Sending the Equipment Status Initial All to ITPM Interface 
	 * Status: Complete
	 */	
	public static void ST_ITPT_Equip_Status_InitialAll() throws Exception {
		
		try{
			
			seq_log_success_result("ST_ITPT_Equip_Status_InitialAll = "+
					
					OBJ_INTERFACE.ST_ITPT_Equip_Status_InitialAll((int) CLIENT_SESSION_ID,
							
															"classID",
															
															insert_array_equip_status_data()));
			
		}catch(Exception ex){

		     seq_log_failed_result("ST_ITPT_Equip_Status_InitialAll");
			
		}
	}

	/**
	 * After all logical data has been initially sent to ITPMS Interface, this module will be sent out for indication
	 * that the initial sending has been already performed. 
	 * Status: Completed
	 */
	public static void ST_ITPT_End_Of_InitialSending() throws Exception {
		
		try{
			
			seq_log_success_result("ST_ITPT_End_Of_InitialSending = "+
					
					OBJ_INTERFACE.ST_ITPT_End_Of_InitialSending((int) CLIENT_SESSION_ID));
			
		}catch(Exception ex){

			seq_log_failed_result("ST_ITPT_End_Of_InitialSending");
			
		}
	}

	/**
	 * Sending the Remote Control Response to ITPMS Interface once received the Remote Control
	 * Status: Completed
	 */
	public static void ST_ITPT_RemoteCtrl_Resp(String execID, int stepNum, int execStatus) throws Exception {
		try{
			
			seq_log_success_result("ST_ITPT_RemoteCtrl_Resp = "+
					
					OBJ_INTERFACE.ST_ITPT_RemoteCtrl_Resp((int) CLIENT_SESSION_ID, 
														execID, stepNum, execStatus));
			
		}catch(Exception ex){

			seq_log_failed_result("ST_ITPT_RemoteCtrl_Resp");
			
		}
	}
	
	/**
	 * Sending the System Settings Update to ITPMS Interface
	 * Status: Completed
	 */
	public static void ST_ITPT_SystemSettings_Update() throws Exception {
		try{
			
			seq_log_success_result("ST_ITPT_SystemSettings_Update = "+
					
					OBJ_INTERFACE.ST_ITPT_SystemSettings_Update(
							(int) CLIENT_SESSION_ID, 
							STRING_MAP_FIELDS.get("ConfigParam"), 
							STRING_MAP_FIELDS.get("ConfigParamValue")));
			
		}catch(Exception ex){

			seq_log_failed_result("ST_ITPT_SystemSettings_Update");
			
		}
	}

	/**
	 * Sending the Tunnel Status Update to ITPMS Interface
	 * Status: Completed
	 */
	public static void ST_ITPT_TunnelStatus_Update() throws Exception {
		try{
			
			seq_log_success_result("ST_ITPT_TunnelStatus_Update = "+
					
					OBJ_INTERFACE.ST_ITPT_TunnelStatus_Update(
							(int) CLIENT_SESSION_ID, 
							STRING_MAP_FIELDS.get("TunnelID"), 
							Integer.parseInt(STRING_MAP_FIELDS.get("TunnelMode"))));
		
		}catch(Exception ex){

			seq_log_failed_result("ST_ITPT_TunnelStatus_Update");
			
		}
	}


}
