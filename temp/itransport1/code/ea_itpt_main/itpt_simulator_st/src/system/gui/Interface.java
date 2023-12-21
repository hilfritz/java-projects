/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011
 * 
 * PACKAGE:    	SYSTEM.GUI
 * CLASS:		APP_UI_MAIN_INTERFACE
 * VERSION:     0.2
 * DESCRIPTION: Modules for the Menu Bar, Menu Items in the Application
 * DEVELOPER:   Harvy Louise Torres
 * CREATED:		17 August 2011

 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/17/2011       Initialization
 * HLT           8/31/2011       Refactoring the code
 *
 ***************************************************************************/

package system.gui;


import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.io.IOException;

import system.events.*;
import system.globals.*;
import system.processes.Proc_Interface;


public class Interface extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	
	/**
	 * Initialize the Main User Interface for the Simulator
	 */
	public static void init_config(){
		
		java.awt.EventQueue.invokeLater(new Runnable() {
            
        	public void run() {

        		/* Sets the look and feel of the Java Window Application */
                try {
                    
                	UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
                    
                } catch (Exception e) {
			
                	Sequencer.seq_log_failed_result("Error on the Look and Feel! Class=App_UI_Main_Interface Method=init_config");
                	
                }
                
                JFrame.setDefaultLookAndFeelDecorated(true);
            	
                /* Initialize the UI Main Interface */
				try {
					
					Interface appUI = new Interface();

					appUI.setVisible(true);
				
				} catch (IOException e) {
					
					Sequencer.seq_log_failed_result("Error Interface Display! Class=App_UI_Main_Interface Method=init_config");
					
				}
				
				/* Initialize all the properties in this simulator */
				try {
					Sequencer.seq_system_initialize_application(Globals.ARGS);
					
					/* Enable the buttons */
					Buttons.enable_orb_and_structure_buttons(true);
					
				} catch (Exception e) {
					
					Sequencer.seq_log_failed_result("Loading of Propeties Failed!");
					
				}
            }
        });
	}
	
	/**
	 * Creates the Main UI Interface Frame
	 */
    public Interface() throws IOException {

    	setTitle(" STERIA ITRANSPORT SIMULATOR "+Constants.SW_APP_VERSION);
    	
    	/* Container for the Frame Window */
        Container contentPane = getContentPane();
        
        contentPane.add(MenuBar.create_menu_items(this), BorderLayout.PAGE_START);
        
        contentPane.add(Components.create_ui_main_panel(this), BorderLayout.CENTER);
        
        
        /* Frame Properties */
        setResizable(false);
        
        setLocation(0, 0);
        
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        
        pack();
        
        
        /* Initializing the Console Window */
        Console.init_console();
        
    }

	public void actionPerformed(ActionEvent e) {
		
		Globals.ACT_EVENT = e.getActionCommand();
		
		Proc_Interface procAction = new Proc_Interface();
		
		procAction.execute();
		
	}

}
