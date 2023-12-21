/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2010 
 * 
 * PACKAGE:    	SYSTEM.GUI
 * CLASS:		APP_UI_DIALOG
 * DESCRIPTION: Creates the dialog box instance
 * DEVELOPER:   Harvy Louise Torres
 * CREATED:		17 August 2011

 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/17/2011       Initialization
 * HLT           8/18/2011       Added Combo Box components
 *
 ***************************************************************************/
package system.gui;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

import system.data.Data_Arrays;
import system.globals.Constants;
import system.globals.Globals;
import system.processes.Proc_Dlg_Action;


public class Dialog extends WindowAdapter implements ActionListener, WindowListener{

	private static final long serialVersionUID = 1L;

	public final static String GET_DATA = "get_data";
	
	/**
	 * This module will create a dialog box once the Modify Structure button from the main form is pressed  
	 * @throws Exception 
	 */
	public void Create_UI_Dialog(String frmeTitle, String strStructure) throws Exception {
		
		Globals.DLG_FRAME = new JFrame(frmeTitle);
		
        Container contentPane = Globals.DLG_FRAME.getContentPane();
        
        Globals.DLG_LISTENER = this;
        
        contentPane.add(Components.create_dialog_main_panel(strStructure), BorderLayout.CENTER);
        
        contentPane.add(Components.create_button_object("USE DATA",GET_DATA, this), BorderLayout.PAGE_END);
        
        Globals.DLG_FRAME.setResizable(false);
        
        Globals.DLG_FRAME.pack();
        
        //Globals.DLG_FRAME.setLocationRelativeTo(null);
        
        Globals.DLG_FRAME.addWindowListener(this);
        
        Globals.DLG_FRAME.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        
        Globals.DLG_FRAME.setVisible(true);
        
        Buttons.enable_radio_buttons(false);
        
	}
	
	/**
	 * Creates the panel view to handle the boxes 
	 * @throws Exception 
	 */
	protected static JComponent create_main_panel(Object objStructure) throws Exception{

		JPanel objPanel = new JPanel();
		
		String[] getSeqString = null;
		
		if (objStructure.toString().contains("SystemSettings") || objStructure.toString().contains("TunnelStatus")){
			
			if (objStructure.toString().contains("SystemSettings")){
				
				String[] temp = {"ConfigParam","ConfigParamValue"};
				
				getSeqString = temp;
			
			}else if (objStructure.toString().contains("TunnelStatus")){
				
				String [] temp = {"TunnelID","TunnelMode"};
				
				getSeqString = temp; 
			
			}
			
			objPanel.add(Boxes.ui_generic_boxing(getSeqString,Boxes.vertBox, ""));
			
		}else{
			
			Data_Arrays.IDLDataUpdate((String) objStructure);
			
			getSeqString = Globals.MAP_DATA_FIELDS.get(objStructure);
			
	 		objPanel.add(Boxes.ui_generic_boxing(getSeqString,  
					Boxes.vertBox, (String) objStructure));
		}
		
		return objPanel;
	}
	
	/**
	 * Performs the action once the button is pressed. The data will be used to send data to ITPMS Interface
	 */
	public void actionPerformed(ActionEvent e) {
		
		Globals.DLG_EVENT = e.getActionCommand();

		Proc_Dlg_Action dlgActionProc = new Proc_Dlg_Action();
		
		dlgActionProc.execute();

		if (!Constants.SELECT_EQPT_ID.equals(Globals.DLG_EVENT)){
			Globals.DLG_FRAME.setEnabled(false);
			
			Buttons.enable_radio_buttons(true);
		}

	}
	
	/********************************* WINDOW EVENT LISTENERS ************************************/
	
	public void windowClosed(WindowEvent arg0) {
		
		Boxes.vertBox.removeAll();
		
	}

	public void windowActivated(WindowEvent arg0) {}
	
	public void windowClosing(WindowEvent arg0) {
		
		Buttons.enable_radio_buttons(true);
		
	}
	
	public void windowDeactivated(WindowEvent arg0) {}
	
	public void windowDeiconified(WindowEvent arg0) {}

	public void windowIconified(WindowEvent arg0) {}

	public void windowOpened(WindowEvent arg0) {}
	
	/********************************* END OF WINDOW EVENT LISTENERS ************************************/
	
	
}
