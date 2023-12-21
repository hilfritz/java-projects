/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * PACKAGE:    	SYSTEM.GUI
 * CLASS:		APP_UI_MENUBAR
 * VERSION:     0.1
 * DESCRIPTION: Modules for the Menu Bar, Menu Items in the Application
 * DEVELOPER:   Harvy Louise Torres
 * CREATED:		17 August 2011

 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/31/2011       Initialization
 *
 ***************************************************************************/
package system.gui;

import javax.swing.*;
import java.awt.event.*;
import system.globals.*;

public class MenuBar {

	/**
	 * Specific module to create a menu items for the Menu Bar
	 */
	protected static JComponent create_menu_items(ActionListener objActionListener){
		
		JMenuBar objMenuBar = new JMenuBar();
		
		/* Creates Menu File*/
		JMenu mainMenu = new JMenu("File");
		
		mainMenu.setMnemonic(KeyEvent.VK_A);
		
		mainMenu.getAccessibleContext().setAccessibleDescription("The only menu in this program that has menu items");
		
		objMenuBar.add(mainMenu);
		
		/* Creates Menu Options*/
		Globals.COMP_MENU = new JMenu("Options");
		
		Globals.COMP_MENU.setMnemonic(KeyEvent.VK_A);
		
		Globals.COMP_MENU.getAccessibleContext().setAccessibleDescription("The only menu in this program that has menu items");
		
		objMenuBar.add(Globals.COMP_MENU);
		
		
		/* Creates Mode Options */
		Globals.COMP_MODE = new JMenu("Mode");
		
		Globals.COMP_MODE.setMnemonic(KeyEvent.VK_A);
		
		Globals.COMP_MODE.getAccessibleContext().setAccessibleDescription("The only menu in this program that has menu items");
		
		objMenuBar.add(Globals.COMP_MODE);
		
		
		/* Creates Menu for the Clear Log Text from the Text Fields */
		JMenuItem loadMenuItem= new JMenuItem("Load Properties", KeyEvent.VK_L);
		
		loadMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_L, ActionEvent.ALT_MASK));
		
		loadMenuItem.setActionCommand(Constants.LOAD_PROPERTIES);
		
		loadMenuItem.addActionListener(objActionListener);
		
		
		/* Creates Menu for the Clear Log Text from the Text Fields */
		JMenuItem clearMenuItem= new JMenuItem("Clear Logs", KeyEvent.VK_M);
		
		clearMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_M, ActionEvent.ALT_MASK));
		
		clearMenuItem.setActionCommand(Constants.CLEAR_LOGS);
		
		clearMenuItem.addActionListener(objActionListener);
		
		
		/* Creates Show Values from the Data Structure */
		JMenuItem showMenuItem= new JMenuItem("Show Data Structure", KeyEvent.VK_S);
		
		showMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.ALT_MASK));
		
		showMenuItem.setActionCommand(Constants.SHOW_STRUCTURE);
		
		showMenuItem.addActionListener(objActionListener);
		

		/* Creates Selection for the Simulator Mode */
		JMenuItem modeItems= new JMenuItem("Automatic Mode", KeyEvent.VK_M);
		
		modeItems.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_M, ActionEvent.ALT_MASK));
		
		modeItems.setActionCommand(Constants.SELECT_MODE);
		
		modeItems.addActionListener(objActionListener);
		
		
		/* Creates Exit Menu Item */
		JMenuItem exitMenuItem= new JMenuItem("Exit", KeyEvent.VK_X);
		
		exitMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_X, ActionEvent.ALT_MASK));
		
		exitMenuItem.setActionCommand(Constants.EXIT_ITEM);
		
		exitMenuItem.addActionListener(objActionListener);
		
		
		/* Inserts the Menu Items to the Menu Bar */
		Globals.COMP_MENU.add(loadMenuItem);
		
		Globals.COMP_MENU.add(clearMenuItem);
		
		Globals.COMP_MENU.add(showMenuItem);
		
		Globals.COMP_MODE.add(modeItems);
		
		mainMenu.add(exitMenuItem);
		
		
		return objMenuBar;
	}
	
}
