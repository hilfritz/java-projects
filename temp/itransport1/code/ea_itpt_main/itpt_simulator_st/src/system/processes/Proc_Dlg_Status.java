/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * PACKAGE:    	SYSTEM.PROCESSES
 * CLASS:		APP_DIALOG_STATUS_VALUE
 * VERSION:     2.1
 * DESCRIPTION: Background process once the button has been pressed in the 
 * 				App UI Status Value Dialog
 * DEVELOPER:   Harvy Louise Torres
 * CREATED:		17 August 2011

 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/31/2011       Initialization
 *
 ***************************************************************************/
package system.processes;

import system.data.Data_Arrays;
import javax.swing.SwingWorker;
import system.globals.Globals;
import system.gui.Dlg_Status;

public class Proc_Dlg_Status  extends SwingWorker<Void,Void>{

	protected Void doInBackground() throws Exception {

		if (Dlg_Status.GET_DATA.equals(Globals.DLG_SUB_EVENT)) {

			String[] splitStr = Globals.DLG_SUB_FRAME.getTitle().split(" ");
			
			try {
				
				Data_Arrays.update_sub_textfield_values(splitStr[0]);
				
			} catch (Exception ex) {
				
				ex.printStackTrace();
				
			} 
		} 
		
		return null;
	}

}
