/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * PACKAGE:    	SYSTEM.PROPERTIES
 * CLASS:		APP_CONFIGURATION
 * VERSION:     0.1
 * DESCRIPTION: Simulator Configurations
 * DEVELOPER:   Harvy Louise Torres
 * CREATED:		17 August 2011

 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/31/2011       Initialization
 *
 ***************************************************************************/
package system.gui;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import system.globals.Globals;
import system.processes.Proc_Dlg_Status;

public class Dlg_Status  extends WindowAdapter implements ActionListener, WindowListener{

	public final static String GET_DATA = "get_data";
	
	/**
	 * This module will create a dialog box once the Equipment Status Value has been Selected  
	 */
	public void Create_UI_Dialog(String frmeTitle, String strStructure) throws Exception {
		
		Globals.DLG_SUB_FRAME = new JFrame(frmeTitle);
		
        
		Container contentPane = Globals.DLG_SUB_FRAME.getContentPane();
        
        contentPane.add(Components.create_status_value_dialog_main_panel(strStructure), BorderLayout.CENTER);
        
        contentPane.add(Components.create_button_object("USE DATA",GET_DATA, this), BorderLayout.PAGE_END);
        
        
        /* Frame Properties */
        Globals.DLG_SUB_FRAME.setResizable(false);
        
        Globals.DLG_SUB_FRAME.pack();
        
        Globals.DLG_SUB_FRAME.setLocationRelativeTo(null);
        
        Globals.DLG_SUB_FRAME.addWindowListener(this);
        
        Globals.DLG_SUB_FRAME.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        
        Globals.DLG_SUB_FRAME.setVisible(true);
        
	}
	
	/**
	 * Action Performed for the Sub Dialog button
	 */
	public void actionPerformed(ActionEvent e) {
		
		Globals.DLG_SUB_EVENT = e.getActionCommand();

		Proc_Dlg_Status dlgActionProc = new Proc_Dlg_Status();
		
		dlgActionProc.execute();
		
		Globals.DLG_SUB_FRAME.dispose();
		
		Globals.DLG_FRAME.setEnabled(true);
		
	}
	
	/********************************* WINDOW EVENT LISTENERS ************************************/
	
	public void windowClosed(WindowEvent arg0) {
		Boxes.vertBox.removeAll();
	}

	public void windowActivated(WindowEvent arg0) {}
	
	public void windowClosing(WindowEvent arg0) {
		
		Globals.DLG_FRAME.setEnabled(true);
		
	}
	
	public void windowDeactivated(WindowEvent arg0) {}
	
	public void windowDeiconified(WindowEvent arg0) {}

	public void windowIconified(WindowEvent arg0) {}

	public void windowOpened(WindowEvent arg0) {}
	
	/********************************* END OF WINDOW EVENT LISTENERS ************************************/

}
