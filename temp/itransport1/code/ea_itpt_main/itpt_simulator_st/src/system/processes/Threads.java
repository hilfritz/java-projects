/********************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * PACKAGE:    	SYSTEM.PROCESSES
 * CLASS:		APP_THREADS
 * VERSION:     1.4
 * DESCRIPTION: Simulator Threads
 * DEVELOPER:   Harvy Louise Torres
 * CREATED:		17 August 2011

 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/17/2011       Initialization
 * HLT			 8/23/2011		 Remove the thread instance of the Pipe Reader
 * 								 - PipeReader1 & PipeReader2
 * HLT			 8/24/2011		 Added comments for understanding of the code
 * HLT			 9/5/2011		 Modified the Structure of the CORBA Clients
 * 								 and Server to improve the connection process
 *
 ********************************************************************************/

package system.processes;

import system.data.*;
import system.events.*;
import system.globals.*;
import itransportITPMS.*;

public class Threads extends Sequencer{

	 /***
	  * Initialize the Remote Control Response
	  */
	  public static void init_remote_ctrl_resp()
	  {
	    new Thread(new Runnable() {
	      public void run() {
		      try {
		    	try {
		    		
		    		Logger.read_buffered_data(Globals.REMOTE_CTRL_DATA);
		    		
		    		// Loop thru each of the Remote Control Equipments
		    		for(RemoteCtrlData eachData:Globals.REMOTE_CTRL_DATA){
		    			
		    			ITPMS_Client.ST_ITPT_RemoteCtrl_Resp(Globals.STRING_MAP_FIELDS.get("RemoteControlExecID"), Globals.REMOTE_CTRL_STEP_NUM, 0);
		    			
		    			EquipStatusData arg0 = new EquipStatusData();
		    			
		    			arg0.equipID = eachData.equipID;
		    			arg0.equipType = eachData.equipType;
		    			arg0.statusCode = eachData.cmdCode;
		    			arg0.statusValue = eachData.cmdValue;
		    			
		    			Logger.read_buffered_data(arg0);
		    			
		    			ITPMS_Client.ST_ITPT_Equip_Status(eachData.equipType, arg0);
		    			
		    			Globals.REMOTE_CTRL_STEP_NUM = Globals.REMOTE_CTRL_STEP_NUM + 1;
		    			
		    		}
		  			
		    		Globals.REMOTE_CTRL_STEP_NUM = 0;
		    		
		  		} catch (Exception e) {
		  			e.printStackTrace();
		  		}
			  } catch (Exception e) {
				  seq_log_failed_result("Error Starting the Remote Control Response, Class=App_Thread Method=init_orb_thread");
			  }
	      }
	    }).start();
	  }

	  /***
	  * Initialize the Visibroker ORB Thread 
	  */
	  public static void init_orb_thread()
	  {
	    new Thread(new Runnable() {
	      public void run() {
		      try {
		    	  	/* Starts the Sequencer for the CORBA ORB Connection*/
					seq_system_corba_orb_connection();
			        
	    			/* Initializes the Server Threading */
				    init_server_thread();
				    
			  } catch (Exception e) {

				  seq_log_failed_result("Error Initialization of ORB Thread, Class=App_Thread Method=init_orb_thread");
			  
			  }
	      }
	    }).start();
	  }
	  
	  
	 /***
	  * Initialize how the client will initially do the connection and do authentication. 
	  * Once connection has been established, the tread still continues to run waiting for 
	  * users input upon selecting the CORBA clients functions
	  */
	  public static void init_client_thread()
	  {
	    new Thread(new Runnable() {
	      public void run() {
				
	  		 seq_log_success_result("Client Thread Running");
		  		
	    	 while(true){
				    
	    		 try {
						
		    			if (Globals.OBJ_INTERFACE == null){
		    				
			    			/* Sequencer to get the CORBA Client Objects */
			    			seq_system_corba_client_connection();
						    
		    			} else {
		    				
		    				try{
		    					
		    					/* Checks the Session ID if it is valid then ping once confirmed */
		    					if (Globals.CLIENT_SESSION_ID <= 4){
		    						
		    						seq_st_itpt_system_authentication();
		    				  		
		    						seq_system_initial_data_sending();
		    						
		    					}else{
		    						
									ITPMS_Client.ST_ITPT_Ping();
									
									if(!Data_Checking.is_client_ping_inactive()){
										set_sleep_mode(30000);	
									}else{
										set_sleep_mode(2000);
									}
		    					}
		    					
		    				}catch (AuthenticationFailedException ex){
		    					
								seq_log_failed_result("Login Failed, Retrying...");
								
								Data_Checking.initialize_client_session();
								
								set_sleep_mode(10000);
								
		    				}catch (InvalidSessionIdException ex){
		    					
				    			IS_CLIENT_PING_DEAD = true;
				    			
								seq_log_failed_result("Ping Failed, Retrying...");
								
								if(Data_Checking.is_client_ping_inactive()){
									set_sleep_mode(2000);
								}
		    				}
		    			}
		    			
		    		} catch (Exception e) {
		    			
		    			seq_log_failed_result("ITPMS to ITPT Connection Failed, Retrying...");
	
		    			Data_Checking.initialize_client_session();
		    			
		    			set_sleep_mode(10000);
		    		}
		    	
		    		if (Globals.IS_TERMINATE_CLIENT == true){
		    			break;
		    		}
		      }
    	  }
	    }).start();
	  }
	  
	  
	  /**
	   * Initialize the server for request from the ITPMS Interface and respond to the request. 
	   * System will be initialize prior waiting for the request
	   */
	  public static void init_server_thread()
	  {
	    new Thread(new Runnable() {
	      public void run() {
	      	  try {
	    		  
	      		seq_system_corba_server_connection();
	    		  
	      	  } catch (Exception e) {
	    		
	      		seq_log_failed_result("Error CORBA Server Thread, Class=App_Server_Process");
	      		  
	      	  }
	      }
	    }).start();
	  }
	  
	  
	  /**
	   * Sets the sleep mode
	   */
	  public static void set_sleep_mode(long sleepTime){
		  try {
			Thread.sleep(sleepTime);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	  }
}
