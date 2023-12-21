/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011
 * 
 * PACKAGE:    	SYSTEM.GUI
 * CLASS:		APP_UI_COMPONENTS
 * VERSION:     0.2
 * DESCRIPTION: Modules for the Menu Bar, Menu Items in the Application
 * DEVELOPER:   Harvy Louise Torres
 * CREATED:		17 August 2011

 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/17/2011       Initialization
 * HLT           8/31/2011       Replace the source code of the panels from
 * 								 the Net Beans IDE source codes
 *
 ***************************************************************************/
package system.gui;

import java.awt.*;
import javax.swing.*;

import system.data.Data_Arrays;
import system.globals.*;

import java.awt.event.*;
import javax.swing.tree.*;
import javax.swing.event.*;

public class Components {

	/**
	 * Main UI Panel for the Dialog that will be used when selecting the Data Structure
	 * @throws Exception 
	 */
    protected static JPanel create_dialog_main_panel(Object objStructure) throws Exception{
    	
    	JPanel objPanel = new JPanel();
    	
		
    	Box boxVertical = Box.createVerticalBox();
		
		boxVertical.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
		
    	
        objPanel.setLayout(new BoxLayout(objPanel, BoxLayout.X_AXIS));
        
        objPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        
		String[] getSeqString = null;
		
		if (objStructure.toString().contains("SystemSettings") || objStructure.toString().contains("TunnelStatus")){
			
			if (objStructure.toString().contains("SystemSettings")){
				
				String[] temp = {"ConfigParam","ConfigParamValue"};
				
				getSeqString = temp;
			
			}else if (objStructure.toString().contains("TunnelStatus")){
				
				String [] temp = {"TunnelID","TunnelMode"};
				
				getSeqString = temp; 
			
			}
			
			JComponent newComponent = Boxes.ui_generic_boxing(getSeqString, boxVertical, "");
			
			objPanel.add(newComponent);
			
		}else{
			
			Data_Arrays.IDLDataUpdate((String) objStructure);
			
			getSeqString = Globals.MAP_DATA_FIELDS.get(objStructure);
			
			JComponent newComponent = Boxes.ui_generic_boxing(getSeqString, boxVertical, (String) objStructure);
				
	 		objPanel.add(newComponent);
		}
        
        
        objPanel.add(Box.createRigidArea(new Dimension(0,5)));
        
        return objPanel;
    }
    
	/**
	 * Main UI Panel for the Status Value Dialog that will be used when selecting the Data Structure
	 */
    protected static JPanel create_status_value_dialog_main_panel(Object objStructure) throws Exception{
    	
    	String[] getSeqString = null;
    	
    	
    	JPanel objPanel = new JPanel();
    	
    	
    	Box boxVertical = Box.createVerticalBox();
		
		boxVertical.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
		
    	
        objPanel.setLayout(new BoxLayout(objPanel, BoxLayout.X_AXIS));
        
        objPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
		
		
		Data_Arrays.IDLDataUpdate((String) objStructure);
		
		getSeqString = Globals.MAP_DATA_FIELDS.get(objStructure);
		
		JComponent newComponent = Boxes.ui_generic_sub_boxing(getSeqString, boxVertical, (String) objStructure);
		
        
		objPanel.add(newComponent);
        
        objPanel.add(Box.createRigidArea(new Dimension(0,5)));
        
        
        return objPanel;
    }
    
    /**
     * Center Panel for the Main User Interface
     */
    protected static JPanel create_ui_main_panel(ActionListener objActionListener){
    	
        JPanel objPanel = new JPanel();
        
        JPanel objUpperPanel = create_ui_radio_button_panels(objActionListener);
        
        JPanel objLowerPanel = create_ui_textfield_panel();
        
        GroupLayout objPanelLayout = new GroupLayout(objPanel);
        
        objPanel.setLayout(objPanelLayout);
        
        objPanelLayout.setHorizontalGroup(
        		objPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, objPanelLayout.createSequentialGroup()
                    .addContainerGap()
                    .addGroup(objPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(objLowerPanel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(objUpperPanel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addContainerGap())
            );
        
        objPanelLayout.setVerticalGroup(
        		objPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(objPanelLayout.createSequentialGroup()
                    .addComponent(objUpperPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(objLowerPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addContainerGap())
            );
        
        Buttons.enable_test_buttons(false);
        
        return objPanel;
    }
    
    /**
     * Creates text field panel
     */
    public static JPanel create_ui_textfield_panel(){
    	
    	JPanel objPanel = new JPanel();
    	
    	JLabel objLabel = (JLabel) create_label_object("APPLICATION LOGS");
    	
    	JComponent objTextField = Components.create_texfield_logs_object();
    	
    	GroupLayout objPanelLayout = new GroupLayout(objPanel);
    	
    	objPanel.setLayout(objPanelLayout);
    	
    	objPanelLayout.setHorizontalGroup(
                objPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(objPanelLayout.createSequentialGroup()
                    .addGroup(objPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(objLabel))
                    .addContainerGap(901, Short.MAX_VALUE))
                .addComponent(objTextField, javax.swing.GroupLayout.DEFAULT_SIZE, 1014, Short.MAX_VALUE)
        );
        
       objPanelLayout.setVerticalGroup(
            objPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(objPanelLayout.createSequentialGroup()
                .addComponent(objLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(objTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 352, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    	
       return objPanel;
    }
    
    /**
     *  This panel will create radio buttons for ITPMS
     */
    protected static JPanel create_ui_radio_button_panels(ActionListener objActionListener){
    	
    	JPanel objPanel = new JPanel();
    	
    	Globals.LIST_RADIO_BUTTONS.clear();
    	
    	JLabel objLabel = (JLabel) create_label_object("ITPMS - ITPT INTERFACE CORBA OPTIONS");
    	
	       
        Globals.BTN_ORB = (JButton) Components.create_button_object("Enable Simulator", 
        													Constants.START_ORB, objActionListener);
        
        Globals.BTN_TEST = (JButton) Components.create_button_object("Bug Me!", 
        													Constants.TEST_ITEMS, objActionListener);
    	
    	ButtonGroup btnGroup = new ButtonGroup();
    	
    	GroupLayout objPanelLayout = new GroupLayout(objPanel);
    	
        objPanel.setLayout(objPanelLayout);
		
        for (Object eachObject: App_DS_Constants.ITPMS_MENU){
	    	
	    	JRadioButton rbButton = new JRadioButton();
	    	
	    	rbButton  = (JRadioButton) create_radio_button_object((String) eachObject, (String) eachObject, objActionListener);
	    	
	    	btnGroup.add((AbstractButton) rbButton);
	    	
	    	Globals.LIST_RADIO_BUTTONS.add(rbButton);
		}
        
        objPanelLayout.setHorizontalGroup(
                objPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(objPanelLayout.createSequentialGroup()
                    .addContainerGap()
                    .addGroup(objPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(objLabel)
                        .addGroup(objPanelLayout.createSequentialGroup()
                            .addGroup(objPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(12))
                                .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(0))
                                .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(4))
                                .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(8)))
                            .addGap(39, 39, 39)
                            .addGroup(objPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(1))
                                .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(9))
                                .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(13))
                                .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(5)))
                            .addGap(49, 49, 49)
                            .addGroup(objPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(objPanelLayout.createSequentialGroup()
                                    .addGroup(objPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(6))
                                        .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(2))
                                        .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(10)))
                                    .addGap(91, 91, 91)
                                    .addGroup(objPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(11))
                                        .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(7))
                                        .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(3))))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, objPanelLayout.createSequentialGroup()
                                    .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(14))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(15)))))
                        .addGroup(objPanelLayout.createSequentialGroup()
                            .addComponent(Globals.BTN_ORB)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(Globals.BTN_TEST)))
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            );
            objPanelLayout.setVerticalGroup(
                objPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(objPanelLayout.createSequentialGroup()
                    .addContainerGap()
                    .addGroup(objPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(objPanelLayout.createSequentialGroup()
                            .addComponent(objLabel)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(0)))
                        .addGroup(objPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(3))
                            .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(2))
                            .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(1))))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(objPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(4))
                        .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(7))
                        .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(6))
                        .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(5)))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(objPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(8))
                        .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(11))
                        .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(10))
                        .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(9)))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(objPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(12))
                        .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(15))
                        .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(14))
                        .addComponent((Component) Globals.LIST_RADIO_BUTTONS.get(13)))
                    .addGap(18, 18, 18)
                    .addGroup(objPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(Globals.BTN_ORB)
                        .addComponent(Globals.BTN_TEST))
                    .addContainerGap(17, Short.MAX_VALUE))
            );
                    
        return objPanel;
    }
    
	
	/**
	 * <OBSOLETE>
	 * 9/2/11 - Removed due to changes of the UI
	 * Specific module to create a list in tree format
	 */
	protected static JComponent create_list_tree(Object[] hierarchy){
		
		DefaultMutableTreeNode root = processHierarchy(hierarchy);
		
		JTree objTree = new JTree(root);
		
		objTree.setLayout(new BoxLayout(objTree, BoxLayout.X_AXIS));
		
		objTree.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
		
		objTree.setFont(create_font_style("Serif", Font.PLAIN, 12));
		
		objTree.scrollPathToVisible(new TreePath(root.getLastLeaf().getPath()));
		
		objTree.addTreeSelectionListener(new TreeSelectionListener() {
		      public void valueChanged(TreeSelectionEvent e) {
		    	  /*DefaultMutableTreeNode node = (DefaultMutableTreeNode) e.getPath().getLastPathComponent();
		          App_Globals.TREE_OBJ = node.toString();*/
		        }
		      });

		return new JScrollPane(objTree,
				JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	}
	
	/**
	 * This module is used to populate the nodes
	 */
	protected static DefaultMutableTreeNode processHierarchy(Object[] hierarchy) {
	    
		DefaultMutableTreeNode node = new DefaultMutableTreeNode(hierarchy[0]);
	    
		DefaultMutableTreeNode child;
	    
	    for(int i=1; i<hierarchy.length; i++) {
	      Object nodeSpecifier = hierarchy[i];
	      
	      if (nodeSpecifier instanceof Object[]) 
	        child = processHierarchy((Object[])nodeSpecifier);
	      else
	        child = new DefaultMutableTreeNode(nodeSpecifier); 
	      
	      node.add(child);
	    }
	    
	    return(node);
	}	
	
	/**
	 * Creates textfield for the logging data 
	 */
	protected static JComponent create_texfield_logs_object(){
		
		Globals.LOGS_TEXT_FIELD.setEditable(false);
		
		Globals.LOGS_TEXT_FIELD.setAlignmentX((float)0.0);
		
		Globals.LOGS_TEXT_FIELD.setFont(create_font_style("Serif", Font.PLAIN, 14));
		
		return new JScrollPane(Globals.LOGS_TEXT_FIELD,
				JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	}
	
	protected static JComponent create_combobox_object(String[] cmbItems){
		
		JComboBox objComboBox = new JComboBox(cmbItems);
		
		objComboBox.setAlignmentX((float)0.0);
		
		objComboBox.setFont(create_font_style("Serif", Font.PLAIN, 14));
		
		return objComboBox;
	}
	
	/**
	 * Module to insert items into the box.
	 */
	protected static JComponent add_item_box(Box objBox, Object addObj){
		
		objBox.add((Component) addObj);
		
		objBox.setAlignmentX((float) 0.0);
		
		return objBox;
	}
	
	/**
	 * Create and return the Vertical box 
	 */
	protected static JComponent create_object_vertical_box(){
		
		Box boxVertical = Box.createVerticalBox();
		
		boxVertical.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
		
		return boxVertical;
	}
	
	/**
	 * Creates and return the Horizontal box 
	 */
	protected static JComponent create_object_horizontal_box(){
		
		Box boxHorizontal = Box.createHorizontalBox();
		
		boxHorizontal.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
		
		return boxHorizontal;
	}
	
	/**
	 * Module to create a label
	 */
	protected static JComponent create_label_object(String strText){
		
		JLabel lblObj = new JLabel(strText);
		
		lblObj.setFont(create_font_style("Serif", Font.BOLD, 12));
		
		return lblObj;
	}
	
	/**
	 * Creates a font style based from user specification
	 */
	protected static Font create_font_style(String fontName, int fontStyle, int fontSize){
		
		Font displayFont = new Font(fontName, fontStyle, fontSize);
		
		return displayFont;
	}
	
	/**
	 * Module to create buttons
	 */
	protected static JComponent create_button_object(String strText, String actionCommand, ActionListener objActionListener){
		
		JButton btnObj = new JButton(strText);
		
		btnObj.setActionCommand(actionCommand);
        
		btnObj.addActionListener(objActionListener);
		
		return btnObj;
	}
	
	/**
	 * Module to create radio button
	 */
	protected static JComponent create_radio_button_object(String strText, String actionCommand, ActionListener objActionListener){
		
		JRadioButton rbObj = new JRadioButton(strText);
		
		rbObj.setActionCommand(actionCommand);
		
		rbObj.addActionListener(objActionListener);
		
		return rbObj;
	}
	
	/**
	 * Creates a Vertical Box Container.  
	 */
	protected static JComponent ui_vertical_box_container(Box verticalBox, Box horizontalBox, JComponent anyComponent, 
			boolean createRigidArea, boolean createHorizontalStruct){
		
		verticalBox.add(add_item_box(horizontalBox,anyComponent));
		
		verticalBox.add(add_item_box(horizontalBox,Box.createHorizontalStrut(5))); 
		
		if (createRigidArea){

			verticalBox.add(Box.createRigidArea(new Dimension(5,0)));
		}
		
		return verticalBox;
	}
	
	
}
