/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * PACKAGE:    	SYSTEM.PROCESSES
 * CLASS:		APP_DIALOG_ACTION_PROCESS
 * VERSION:     2.1
 * DESCRIPTION: Simulator Configurations
 * DEVELOPER:   Harvy Louise Torres
 * CREATED:		17 August 2011

 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/31/2011       Initialization
 *
 ***************************************************************************/
package system.processes;

import system.gui.*;
import system.globals.*;

import javax.swing.SwingWorker;
import system.events.Sequencer;
import system.data.Data_Arrays;
import system.database.DB_Queries;

public class Proc_Dlg_Action extends SwingWorker<Void,Void>{

	protected Void doInBackground() throws Exception {

		if (Dialog.GET_DATA.equals(Globals.DLG_EVENT)) {
			
			if (Globals.DLG_FRAME.getTitle().contains("Login")){
				
				Globals.STRING_MAP_FIELDS.put("ClientUsername", Boxes.lstTextField.get(0).getText());
				Globals.STRING_MAP_FIELDS.put("ClientPassword", Boxes.lstTextField.get(1).getText());

			}else if (Globals.DLG_FRAME.getTitle().contains("SystemSettings")){
				
				Globals.STRING_MAP_FIELDS.put("ConfigParam", Boxes.lstTextField.get(0).getText());
				Globals.STRING_MAP_FIELDS.put("ConfigParamValue", Boxes.lstTextField.get(1).getText());

			}else if (Globals.DLG_FRAME.getTitle().contains("TunnelStatus")){
				
				Globals.STRING_MAP_FIELDS.put("TunnelID", Boxes.lstTextField.get(0).getText());
				Globals.STRING_MAP_FIELDS.put("TunnelMode", Boxes.lstTextField.get(1).getText());
				
			}else{
				
				String[] splitStr = Globals.DLG_FRAME.getTitle().split(" ");
				
				try {
					
					Data_Arrays.update_textfield_values(splitStr[0]);
					
				} catch (Exception ex) {
					
					ex.printStackTrace();
					
				} 
			}
			
			Globals.DLG_FRAME.dispose();
			
		} else if (Constants.SELECT_STATUS_CODE.equals(Globals.DLG_EVENT)){
		
			java.awt.EventQueue.invokeLater(new Runnable() {
	            
	        	public void run() {
    				
            		try{
							
            			 if (Boxes.lstComboBox.get(2).getSelectedItem().toString().equals("AVMS_GET_DISP_MSG")){
            				 Boxes.lstComboBox.get(3).removeAllItems();
            				 Boxes.lstComboBox.get(3).addItem("AVMSMsgPageData");
            				 create_dialog();
            				 
            			 }else if (Boxes.lstComboBox.get(2).getSelectedItem().toString().equals("AVMS_GET_DIM_LVL")){
            				 Boxes.lstComboBox.get(3).removeAllItems();
            				 Boxes.lstComboBox.get(3).addItem("stAVMS_CurrDimLvl");
            				 create_dialog();
            				 
            			 }else if (Boxes.lstComboBox.get(2).getSelectedItem().toString().equals("EVMS_GET_DISP_MSG")){
            				 Boxes.lstComboBox.get(3).removeAllItems();
            				 Boxes.lstComboBox.get(3).addItem("EVMSMsgPageData");
            				 create_dialog();
            				 
            			 }else if (Boxes.lstComboBox.get(2).getSelectedItem().toString().equals("EVMS_GET_DIM_LVL")){
            				 Boxes.lstComboBox.get(3).removeAllItems();
            				 Boxes.lstComboBox.get(3).addItem("stEVMS_CurrDimLvl");
            				 create_dialog();
            				 
            			 }else if (Boxes.lstComboBox.get(2).getSelectedItem().toString().equals("TMD_GET_DISP_MSG")){
            				 Boxes.lstComboBox.get(3).removeAllItems();
            				 Boxes.lstComboBox.get(3).addItem("TMDMsgPageData");
            				 create_dialog();
            				 
            			 }else if (Boxes.lstComboBox.get(2).getSelectedItem().toString().equals("TMD_GET_DIM_LVL")){
            				 Boxes.lstComboBox.get(3).removeAllItems();
            				 Boxes.lstComboBox.get(3).addItem("stTMD_CurrDimLvl");
            				 create_dialog();
            				 
            			 }else if (Boxes.lstComboBox.get(2).getSelectedItem().toString().equals("TSD_GET_DISP_MSG")){
            				 Boxes.lstComboBox.get(3).removeAllItems();
            				 Boxes.lstComboBox.get(3).addItem("TSDMsgPageData");
            				 create_dialog();
            				 
            			 }else if (Boxes.lstComboBox.get(2).getSelectedItem().toString().equals("TSD_GET_DIM_LVL")){
            				 Boxes.lstComboBox.get(3).removeAllItems();
            				 Boxes.lstComboBox.get(3).addItem("stTSD_CurrDimLvl");
            				 create_dialog();
            				 
            			 }else if (Boxes.lstComboBox.get(2).getSelectedItem().toString().equals("LUS_DISP_ASP")){
            				 Boxes.lstComboBox.get(3).removeAllItems();
            				 for(int x=51; x<100; x++){
            					 Boxes.lstComboBox.get(3).addItem(x);	 
            				 }
            			 
            			 }else if (Boxes.lstComboBox.get(2).getSelectedItem().toString().equals("LUS_GET_DIM_LVL")){
            				 Boxes.lstComboBox.get(3).removeAllItems();
            				 Boxes.lstComboBox.get(3).addItem("stLUS_CurrDimLvl");
            				 create_dialog();
            				 
            			 }else if (Boxes.lstComboBox.get(2).getSelectedItem().toString().equals("RBBI_MSG_LIST")){
            				 Boxes.lstComboBox.get(3).removeAllItems();
            				 Boxes.lstComboBox.get(3).addItem("stRBBI_CurrMsg");
            				 create_dialog();
            				 
            			 }else if (Boxes.lstComboBox.get(2).getSelectedItem().toString().equals("RBIW_MSG_LIST")){
            				 Boxes.lstComboBox.get(3).removeAllItems();
            				 Boxes.lstComboBox.get(3).addItem("stRBIW_CurrMsg");
            				 create_dialog();
            				 
            			 }else if (Boxes.lstComboBox.get(2).getSelectedItem().toString().equals("PLC")){
            				 Boxes.lstComboBox.get(3).removeAllItems();
            				 Boxes.lstComboBox.get(3).addItem("1");
            				 Boxes.lstComboBox.get(3).addItem("0");
            			 }
            			
            		}catch(Exception frmException){
        			
            			Sequencer.seq_log_failed_result("Error Modify Structure!");
            			
                	}
    				
	            }
	        });
			
			Globals.DLG_FRAME.setEnabled(false);
	
		} else if (Constants.SELECT_EQPT_ID.equals(Globals.DLG_EVENT)){
			
			java.awt.EventQueue.invokeLater(new Runnable() {
	            
	        	public void run() {
    				
					if (Globals.DLG_FRAME.getTitle().contains("Status")){
						
						Boxes.lstComboBox.get(0).removeAllItems();
						
						Object[] seqEptType = null;
						
						try {
							seqEptType = DB_Queries.query_eqpt_type((String)Boxes.lstComboBox.get(1).getSelectedItem());
						} catch (Exception e) {
							e.printStackTrace();
						}
						
						for(Object eachData: seqEptType){
							Boxes.lstComboBox.get(0).addItem(eachData);
						}
						
					}else if (Globals.DLG_FRAME.getTitle().contains("Alarm")){
						
						Object queryFailureClass = null;
						
						Boxes.lstComboBox.get(1).removeAllItems();
						Boxes.lstComboBox.get(2).removeAllItems();
						
						Object[] seqProblemCode = null;
						Object[] seqFailureClass = null;
						
						try {
							seqFailureClass = DB_Queries.query_failure_class((String)Boxes.lstComboBox.get(0).getSelectedItem());
						} catch (Exception e) {
							e.printStackTrace();
						}
						
						for(Object eachData: seqFailureClass){
							Boxes.lstComboBox.get(1).addItem(eachData);
							queryFailureClass = eachData;
						}
						
						try {
							seqProblemCode = DB_Queries.query_problem_code((String)queryFailureClass);
						} catch (Exception e) {
							e.printStackTrace();
						}
						
						for(Object eachData: seqProblemCode){
							Boxes.lstComboBox.get(2).addItem(eachData);
						}
						
					}
	            }
	        });
		}
		
		return null;
	}

	
	public static void create_dialog() throws Exception{
		
		Dlg_Status newDlg = new Dlg_Status();
		
		newDlg.Create_UI_Dialog(Boxes.lstComboBox.get(3).getSelectedItem()
				+"  Data Structure", (String) Boxes.lstComboBox.get(3).getSelectedItem());
		
	}
}
