package system.gui;

import javax.swing.*;
import system.globals.*;

public class Buttons {
	
	/**
	 * This function will be used during the CORBA ORB Connection
	 */
	public static void enable_test_buttons(boolean setStatus){
		
		/* Enables the Test Button */
		Globals.BTN_TEST.setEnabled(setStatus);
	}

	/**
	 *  Set the status of the ORB and structure buttons 
	 */
	public static void enable_orb_and_structure_buttons(boolean setStatus){
        
		/* Enables the ORB Button */
		Globals.BTN_ORB.setEnabled(setStatus);
        
	}
	
	public static void enable_modify_test_buttons(boolean setStatus){
		
		Globals.BTN_TEST.setEnabled(setStatus);
		
		if (Globals.BTN_ORB.getText().contains("Enable")){
			Globals.BTN_TEST.setEnabled(false);
		}
	}
	
	/**
	 *  Enabling/Disabling Radio Buttons
	 */
	public static void enable_radio_buttons(boolean enableRadioButtons){
		
		for(JRadioButton obj:Globals.LIST_RADIO_BUTTONS){
			
			obj.setEnabled(enableRadioButtons);
			
		}
		
	}
	
}
