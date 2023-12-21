/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011
 * 
 * PACKAGE:    	SYSTEM.GUI
 * CLASS:		APP_UI_MAIN_INTERFACE
 * VERSION:     0.2
 * DESCRIPTION: Modules for the UI Interface Processes
 * DEVELOPER:   Harvy Louise Torres
 * CREATED:		17 August 2011

 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/17/2011       Initialization
 * HLT           8/31/2011       Refactoring the code and transferred from the 
 * 								 module App_UI_Main_Interface
 *
 ***************************************************************************/
package system.processes;

import system.gui.*;
import javax.swing.*;
import system.events.*;
import system.globals.*;
import system.properties.Corba_Properties;
import itransportITPMS.*;

public class Proc_Interface extends SwingWorker<Void,Void>{

	protected Void doInBackground() throws Exception {
		
		final String command = Globals.ACT_EVENT;
		
		if (Constants.TEST_ITEMS.equals(command)) {
			
				Sequencer.seq_append_log("   TESTING:  " 
													+ Globals.STRING_MAP_FIELDS.get("SELECTED_RADIO_BUTTON"));
        		
				try {
					
					Sequencer.seq_corba_client_testing(Globals.STRING_MAP_FIELDS.get("SELECTED_RADIO_BUTTON"));
					
				} catch (Exception e1) {
					
					Sequencer.seq_log_failed_result("Error Testing Items!");
				}
				
		}else if (Constants.CLEAR_LOGS.equals(command)) {
		
			Globals.LOGS_TEXT_FIELD.setText("");
		
		}else if (Constants.EXIT_ITEM.equals(command)){
			
			System.exit(0);
		
		}else if (command.startsWith("ST") || command.startsWith("ITPT") || command.startsWith("EA")){

			Globals.STRING_MAP_FIELDS.put("SELECTED_RADIO_BUTTON", command);
			
			SwingUtilities.invokeLater(new Runnable() {
	            
	        	public void run() {
    				
	        		if (command.contains("SystemSettings") || command.contains("TunnelStatus")){
	    				try{
	    					
	    					Dialog newDlg = new Dialog();
	    					
	    	    			newDlg.Create_UI_Dialog(command.toString()+"  Data Structure", command.toString());	
	    				
	    				}catch(Exception frmException){

	    					Sequencer.seq_log_failed_result("Error Filter Modify Structure!");
	    					
	    	        	}
	    				
	        		}else{
	        			
	            		try{
	        				
	            			String searchStructure = null;
	            			
	            			if (command.equals("ST_ITPT_Traffic_Measure") 
	            					|| command.equals("ST_ITPT_Traffic_Measure_5min")){
	            				
	            				searchStructure = "TrafficMeasureData";
	            				
	            			}else if (command.equals("ST_ITPT_Tech_Alarm")){
	            				searchStructure = "TechAlarmData";
	            				
	            			}else if (command.equals("ST_ITPT_Traffic_Alert")){
	            				searchStructure = "TrafficAlertData";
	            				
	            			}else if (command.equals("ST_ITPT_Equip_Status")){
	            				searchStructure = "EquipStatusData";
	            				
	            			}else if (command.equals("ST_ITPT_Reading_Alarm")){
	            				searchStructure = "ReadingAlarmData";
	            				
	            			}else if (command.equals("ST_ITPT_Plant_Reading")){
	            				searchStructure = "PlantReadingData";
	            				
	            			}
	            			
	            			Dialog newDlg = new Dialog();
	            			
	            			newDlg.Create_UI_Dialog(searchStructure+"  Data Structure", searchStructure);	
	        			
	            		}catch(Exception frmException){

	            			//Sequencer.seq_log_failed_result("Error Modify Structure!");
	            			
	                	}
	            		
	        		}
	        		
	            }
	        });
		
		}else if (Constants.START_ORB.equals(command)){
			
			/**
			 * This portion will disable the Connectivity to the ORB channel
			 */
			if (Globals.BTN_ORB.getText().contains("Disable Simulator")){

				/* Send Logout to ST Interface */
				try {
					ITPMS_Client.ST_ITPT_Logout();
				} catch (InvalidSessionIdException e1) {
					Sequencer.seq_log_failed_result("Error Client Loggin Out!");
				}

				Globals.IS_TERMINATE_CLIENT = true;
				
				Globals.CLIENT_SESSION_ID = 0;
				
				Globals.OBJ_INTERFACE = null;
				
				/* Clear the ORB */
				Corba_Properties.clearORB();
				
				/* Change the Button Text */
				Globals.BTN_ORB.setText("Enable Simulator");
				
				/* Deactivate the Buttons */
				Buttons.enable_test_buttons(false);				
		    
	        /**
			 * Enables the ORB channel by initializing the ORB, Clients and Server
			 */
			}else if (Globals.BTN_ORB.getText().contains("Enable Simulator")){
				
				Globals.IS_TERMINATE_CLIENT = false;
				
				/* Initialize the ORB */
				Threads.init_orb_thread();
				
			}
			
		}else if (Constants.LOAD_PROPERTIES.equals(command)){
			
			/* Initialize the Application Properties, Logging and Database. */
			try {
				/* Initialize all the properties in this simulator */
				Sequencer.seq_system_initialize_application(Globals.ARGS);
				
				/* Enable the buttons */
				Buttons.enable_orb_and_structure_buttons(true);
				
			} catch (Exception exception) {
				
				Sequencer.seq_log_failed_result("Error Loading Properties!");
				
			}
			
		}else if (Constants.SHOW_STRUCTURE.equals(command)){
			
			if (Globals.COMP_MENU.getItem(2).getText().contains("Show Data Structure")){
				
				Globals.COMP_MENU.getItem(2).setText("Hide Data Structure");
				
				Globals.SHOW_DATA_STRUCT = true;
				
			}else if (Globals.COMP_MENU.getItem(2).getText().contains("Hide Data Structure")){
				
				Globals.COMP_MENU.getItem(2).setText("Show Data Structure");
				
				Globals.SHOW_DATA_STRUCT = false;
			}
		
		}else if(Constants.SELECT_MODE.equals(command)){
			
			if (Globals.COMP_MODE.getItem(0).getText().contains("Automatic Mode")){
				
				Globals.COMP_MODE.getItem(0).setText("Manual Mode");
				
				Buttons.enable_modify_test_buttons(false);
				
			}else if (Globals.COMP_MODE.getItem(0).getText().contains("Manual Mode")){
				
				Globals.COMP_MODE.getItem(0).setText("Automatic Mode");
				
				Buttons.enable_modify_test_buttons(true);
				
			}
			
		}
		
		return null;
	}

}
