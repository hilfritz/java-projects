/***************************************************************************
 * STERIA ASIA PTE LTD
 * 
 * COPYRIGHT (C) 2010 
 * 
 * SOFTWARE:    ITPMS SIMULATOR
 * 
 * DESCRIPTION: The application will serve as the simulator to test the 
 * 				ITPMS Interface Module. The simulator will help in the the
 * 				development of the ITPMS Simulator.
 * 
 * DEVELOPER:   Harvy Louise Torres
 * 
 * CREATED:		5 July 2011
 * 
 * VERSION:     
 * 
 * BUILD INFO       DATE          DESCRIPTION
 * 1.1.D           6/5/2011       DS - The first release version of Simulator
 * 1.2.D		   8/10/2011	  Simulator with UI Compatability
 * 1.3.D		   8/17/2011      Initial Integration of the UI and the CORBA Interface
 * 
 * 
 * # Legend:
 * SD - Related to Application Design or Modification
 * AD - Related to Application Defect Fixes
 * SP - Related to Special Spin of the Software to 
 *      accomodate such external request
 ***************************************************************************/
package system.application;

import system.gui.Interface;
import system.globals.Globals;

public class App_Boot{
	
	public static void main(String[] args) throws Exception {
		
		main_module(args);
	}
	
	/**
	 * Calls the initialization of the UI
	 */
	protected static void main_module(String[] args) throws Exception{

		Globals.ARGS = args;

		/* Initialize the Mappings */
		Init_Properties.initialize_mapping();
		
		Interface.init_config();
		
	}
	
}
