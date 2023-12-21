/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * PACKAGE:    	SYSTEM.GUI
 * CLASS:		APP_UI_BOXES
 * VERSION:     1.3
 * DESCRIPTION: Create components inside the box
 * DEVELOPER:   Harvy Louise Torres
 * CREATED:		17 August 2011

 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/17/2011       Initialization
 * HLT           8/22/2011       Added ComboBox components for the Equipment 
 * 								 or VMS usage
 * HLT			 8/31/2011		 Added another functionality for boxing the
 * 								 equipment status value
 *
 ***************************************************************************/
package system.gui;

import java.util.*;
import javax.swing.*;
import system.database.DB_Properties;
import system.database.DB_Queries;
import system.globals.*;


public class Boxes extends DB_Queries{

	public static Box vertBox = (Box) Components.create_object_vertical_box();

	public static List<JTextField> lstTextField = new ArrayList<JTextField>();
	
	public static List<JTextField> lstSubTextField = new ArrayList<JTextField>();
	
	public static List<JComboBox> lstComboBox = new ArrayList<JComboBox>();

	/**
	 * Builds the Components inside the Vertical Box. This box will be generated every time the Modify Structure button is pressed 
	 */
	protected static JComponent ui_generic_boxing(String[] seqStrings, Box objBox, String strStructure) throws Exception{
		
		/* Clears the components */
		clear_list_components();
		
		for(int x = 0; x < seqStrings.length; x++){
			
			Box objHBoxes = (Box) Components.create_object_horizontal_box();

			JTextField objTextField = new JTextField(10); 
			
			objBox = (Box) Components.ui_vertical_box_container(objBox, objHBoxes, Components.create_label_object(seqStrings[x]), false, true);
			
			/* Structure pertains to the Date Time */
			if(seqStrings[x].contains("detTime") || seqStrings[x].contains("DateTime")){
				
				objBox = (Box) Components.ui_vertical_box_container(objBox, objHBoxes, Components.create_label_object(new Date().toString()), true, false);
				
				Globals.STRING_MAP_FIELDS.put(strStructure+seqStrings[x], String.valueOf((long) (new Date().getTime())));
			
			/* Structure pertains to Equipment Status*/
			}else if(seqStrings[x].contains("equipID") || seqStrings[x].contains("failureClass") || seqStrings[x].contains("equipType") ||
															seqStrings[x].contains("statusValue") || seqStrings[x].contains("statusCode")||
															seqStrings[x].contains("alarmCode")){
				
				JComboBox objComboBox = new JComboBox();
				
				/* Retrieve the value from the DB or the constant strings and populate to the ComboBox accordingly */
				if (seqStrings[x].contains("equipID")){
					
					objComboBox = new JComboBox(DB_Properties.retrieve_results(query_eqpt_code(), "EQPT_CODE"));
					
					objComboBox.setAutoscrolls(true);
										
					objComboBox.setActionCommand(Constants.SELECT_EQPT_ID);
					
					objComboBox.addActionListener(Globals.DLG_LISTENER);
					
				}else if (seqStrings[x].contains("equipType")){

					objComboBox = new JComboBox();
					
				}else if (seqStrings[x].contains("failureClass")){
					
					objComboBox= new JComboBox();
					
				}else if (seqStrings[x].contains("alarmCode")){
					
					objComboBox= new JComboBox();
					
				}else if (seqStrings[x].contains("statusCode")){
						
					/* Load the Selection List for the Equipment Status Values */
					objComboBox = new JComboBox(App_DS_Constants.EQPT_STATUS_CODE);
					
					objComboBox.setActionCommand(Constants.SELECT_STATUS_CODE);
					
					objComboBox.addActionListener(Globals.DLG_LISTENER);

					
				}else if (seqStrings[x].contains("statusValue")){
						
					/* Load the Selection List for the Equipment Status Values */
					objComboBox = new JComboBox();
					
					objComboBox.setActionCommand(Constants.SELECT_STATUS_VALUE);
					
					objComboBox.addActionListener(Globals.DLG_LISTENER);
					
				}
				
				/* Gets the value of the mapped data and selects the data set in the ComboBox */
				if (Globals.STRING_MAP_FIELDS.get(strStructure+seqStrings[x])!= null){
					
					objComboBox.setSelectedItem(Globals.STRING_MAP_FIELDS.get(strStructure+seqStrings[x]));
					
				}
				
				objBox = (Box) Components.ui_vertical_box_container(objBox, objHBoxes, objComboBox, true, false);
				
				lstComboBox.add(objComboBox);

				
			}else{
				
				objTextField.setText(Globals.STRING_MAP_FIELDS.get(strStructure+seqStrings[x]));
				
				objBox = (Box) Components.ui_vertical_box_container(objBox, objHBoxes, objTextField, true, false);
				
				lstTextField.add(objTextField);
				
			}
		}
		
		return objBox;
	}
	
	/**
	 * Builds the component for the Status Value
	 */
	protected static JComponent ui_generic_sub_boxing(String[] seqStrings, Box objBox, String strStructure) throws Exception{
		
		/* Clears the component */
		lstSubTextField.clear();
		
		for(int x = 0; x < seqStrings.length; x++){
			
			Box objHBoxes = (Box) Components.create_object_horizontal_box();

			JTextField objTextField = new JTextField(10); 
			
			objBox = (Box) Components.ui_vertical_box_container(objBox, objHBoxes, Components.create_label_object(seqStrings[x]), false, true);
			
			objTextField.setText(Globals.STRING_MAP_FIELDS.get(strStructure+seqStrings[x]));
			
			objBox = (Box) Components.ui_vertical_box_container(objBox, objHBoxes, objTextField, true, false);
			
			lstSubTextField.add(objTextField);
		}
		
		return objBox;
	}
	
	/**
	 *  Clears all the items inside the components 
	 */
	protected static void clear_list_components(){
		
		/* Clear the items for the TextField */
		lstTextField.clear();
		
		/* Clear the items for the ComboBox */
		lstComboBox.clear();
	}
	
	
}
