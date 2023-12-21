package system.events;

import java.sql.SQLException;
import java.util.Random;

import org.omg.CORBA.IntHolder;
import org.omg.CORBA.StringHolder;

import system.data.Logger;
import system.data.Data_Arrays;
import system.data.Struct_Container;
import system.globals.Constants;
import system.globals.Globals;
import system.processes.Threads;

import itransportITPMS.*;

public class ITPMS_Server extends itransport_ITPMS_InterfacePOA {

	/**
	 * Receiving the Action Plan Request and process the request 
	 * TODO
	 */
	public synchronized int ITPT_ST_AP_Request(int arg0, int arg1,
			ActionPlanDataHolder arg2) throws InvalidSessionIdException {

		arg2.value = App_Dummy_Data.dummy_plant_action_data(String
				.valueOf(arg1));

		/* Passed the data for processing */
		Logger.read_buffered_data(arg2.value);

		Sequencer.seq_log_success_result("ITPT_ST_AP_Request, Requested = "
				+ arg1);

		return (int) Constants.SUCCESS;
	}

	/**
	 * Traffic Alert Acknowledgment Status: Completed
	 */
	public synchronized int ITPT_ST_Alert_Ack(int arg0, String arg1)
			throws InvalidSessionIdException {

		Sequencer.seq_log_success_result("ITPT_ST_Alert_Ack, Alert ID = "
				+ arg1);

		return (int) Constants.SUCCESS;
	}

	/**
	 * Control Mode Structure Status: Completed
	 */
	public synchronized int ITPT_ST_Ctrl_Mode(int arg0, short arg1)
			throws InvalidSessionIdException {

		Sequencer.seq_log_success_result("ITPT_ST_Ctrl_Mode, Mode = "
				+ Globals.STRING_MAP_FIELDS.get("Ctrl_Mode_" + arg1));

		return (int) Constants.SUCCESS;
	}

	/**
	 * Equipment Status Poll every 1 hour
	 */
	public synchronized int ITPT_ST_Equip_Status_Poll(int arg0, String arg1,
			EquipStatusDataSeqHolder arg2) throws InvalidSessionIdException {

		try {
			arg2.value = Data_Arrays.insert_array_equip_status_data();

			/* Passed the data for processing */
			Logger.read_buffered_data(arg2.value);

			Sequencer.seq_log_success_result("ITPT_ST_Equip_Status_Poll, "
					+ arg1);

		} catch (SQLException e) {

			e.printStackTrace();

		}

		return (int) Constants.SUCCESS;
	}

	/**
	 * Displays the IR data sent by ST Interface
	 */
	public synchronized int ITPT_ST_IR(int arg0, IncidentDataHolder arg1)
			throws InvalidSessionIdException {

		Globals.INCIDENT_HOLDER = arg1.value;

		Data_Arrays.insert_array_ir_data(arg1.value);

		arg1.value.stIncidentID = arg1.value.incidentID + 10;

		/* Passed the data for processing */
		Logger.read_buffered_data(arg1.value);

		Sequencer.seq_log_success_result("ITPT_ST_IR, IR ID = "
				+ arg1.value.incidentID);
		return (int) Constants.SUCCESS;
	}

	/**
	 * Finished the IR
	 */
	public synchronized int ITPT_ST_IR_Finished(int arg0, int arg1)
			throws InvalidSessionIdException {

		Sequencer.seq_log_success_result("ITPT_ST_IR_Finished, IR ID = " + arg1);

		return (int) Constants.SUCCESS;
	}

	/**
	 * IR Get List Status: Complete
	 */
	public synchronized int ITPT_ST_IR_GetList(int arg0,
			IncidentDataSeqHolder arg1) throws InvalidSessionIdException {

		try {
			arg1.value = ((IncidentData[]) Globals.INCIDENT_SEQ_HOLDER
					.toArray((new IncidentData[Globals.INCIDENT_SEQ_HOLDER
							.size()])));
		} catch (Exception ex) {
			arg1.value = Struct_Container.insert_incident_data();
		}

		/* Passed the data for processing */
		Logger.read_buffered_data(arg1.value);

		Sequencer.seq_log_success_result("ITPT_ST_IR_GetList");

		return (int) Constants.SUCCESS;
	}

	/**
	 * Receives the IR Label Status: Complete
	 */
	public synchronized int ITPT_ST_IR_Label_Update(int arg0, short arg1,
			LabelData[] arg2) throws InvalidSessionIdException {

		/* Passed the data for processing */
		Logger.read_buffered_data(arg2);

		Sequencer.seq_log_success_result("ITPT_ST_IR_Label_Update, " + arg1);

		return (int) Constants.SUCCESS;
	}

	/**
	 * ST Interface Invoking Login Status: Complete
	 */
	public synchronized int ITPT_ST_Login(String arg0, String arg1)
			throws AuthenticationFailedException {

		Sequencer.seq_itpt_st_system_authentication(arg0, arg1);

		Sequencer.seq_log_success_result("ITPT_ST_Login, Server Session ID="
				+ Globals.SERVER_SESSION_ID);

		return (int) Globals.SERVER_SESSION_ID;
	}

	/**
	 * ST Interface Invoking Logout Status: Complete
	 */
	public synchronized int ITPT_ST_Logout(int arg0)
			throws InvalidSessionIdException {

		Globals.SERVER_SESSION_ID = Constants.INVALID;

		Sequencer.seq_log_success_result("ITPT_ST_Logout, Server Session ID="
				+ Globals.SERVER_SESSION_ID);

		return (int) Constants.SUCCESS;
	}

	/**
	 * Deletes the Predefined Plan Status: Complete
	 */
	public synchronized int ITPT_ST_PP_Delete(int arg0, int arg1)
			throws InvalidSessionIdException {

		Sequencer.seq_log_success_result("ITPT_ST_PP_Delete, PP ID = " + arg1);

		return (int) Constants.SUCCESS;
	}

	/**
	 * Gets the Predefined Plan
	 */
	public synchronized int ITPT_ST_PP_GetList(int arg0,
			PredefPlanDataSeqHolder arg1) throws InvalidSessionIdException {

		arg1.value = ((PredefPlanData[]) Globals.PREDEFPLAN_SEQ_HOLDER
				.toArray((new PredefPlanData[Globals.PREDEFPLAN_SEQ_HOLDER
						.size()])));

		/* Passed the data for processing */
		Logger.read_buffered_data(arg1.value);

		Sequencer.seq_log_success_result("ITPT_ST_PP_GetList");

		return (int) Constants.SUCCESS;
	}

	/**
	 * Insert the Predefined Plan Status: Complete
	 */
	public synchronized int ITPT_ST_PP_Insert(int arg0, PredefPlanData arg1,
			IntHolder arg2) throws InvalidSessionIdException {

		/* Passed the data for processing */
		Logger.read_buffered_data(arg1);

		arg1.externalID = arg1.ppID + 10;

		arg2.value = arg1.externalID;

		try {
			Globals.PREDEFPLAN_HOLDER = arg1;
			System.out.println("Testing Array");
			Data_Arrays.insert_array_predefplan_data(arg1);
		} catch (Exception ex) {
			System.out.println("Testing Failed");
		}

		Sequencer.seq_log_success_result("ITPT_ST_PP_Insert, PP ID = "
				+ arg1.ppID);

		return (int) Constants.SUCCESS;
	}

	/**
	 * Updates the Predefined Plan Status: Complete
	 */
	public synchronized int ITPT_ST_PP_Update(int arg0, PredefPlanData arg1)
			throws InvalidSessionIdException {

		/* Passed the data for processing */
		Logger.read_buffered_data(arg1);

		Sequencer.seq_log_success_result("ITPT_ST_PP_Update, PP ID = "
				+ arg1.ppID);

		return (int) Constants.SUCCESS;
	}

	/**
	 * Gets the Past Plant Reading
	 */
	public synchronized int ITPT_ST_PastPlantReading_Get(int arg0, long arg1,
			long arg2, String arg3, PlantReadingDataSeqHolder arg4)
			throws InvalidSessionIdException {

		arg4.value = Data_Arrays.insert_all_plant_reading_data();

		/* Passed the data for processing */
		Logger.read_buffered_data(arg4.value);

		Sequencer
				.seq_log_success_result("ITPT_ST_PastPlantReading_Get, "
						+ Sequencer.seq_java_conversion_time_format(arg1)
						+ ", "
						+ Sequencer.seq_java_conversion_time_format(arg2)
						+ ", " + arg3);

		return (int) Constants.SUCCESS;
	}

	/**
	 * Gets the Past Status Change
	 */
	public synchronized int ITPT_ST_PastStatusChange_Get(int arg0, long arg1,
			long arg2, String arg3, EquipStatusDataSeqHolder arg4)
			throws InvalidSessionIdException {

		try {
			arg4.value = Data_Arrays.insert_array_equip_status_data();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		/* Passed the data for processing */
		Logger.read_buffered_data(arg4.value);

		Sequencer
				.seq_log_success_result("ITPT_ST_PastStatusChange_Get, "
						+ Sequencer.seq_java_conversion_time_format(arg1)
						+ ", "
						+ Sequencer.seq_java_conversion_time_format(arg2)
						+ ", " + arg3);

		return (int) Constants.SUCCESS;
	}

	/**
	 * Gets the Past Traffic Measures Status: Complete
	 */
	public synchronized int ITPT_ST_PastTrafficMeasure_Get(int arg0, long arg1,
			long arg2, TrafficMeasureDataSeqHolder arg3)
			throws InvalidSessionIdException {

		arg3.value = App_Dummy_Data.dummy_all_traffic_measure_data();

		Logger.read_buffered_data(arg3.value);

		Sequencer.seq_log_success_result("ITPT_ST_PastTrafficMeasure_Get, "
				+ Sequencer.seq_java_conversion_time_format(arg1) + ", "
				+ Sequencer.seq_java_conversion_time_format(arg2));

		return (int) Constants.SUCCESS;
	}

	/**
	 * Ping from the ST Interface Status: Complete
	 */
	public synchronized int ITPT_ST_Ping(int arg0)
			throws InvalidSessionIdException {
		if (arg0 != -1) {
			return (int) Constants.SUCCESS;
		} else {
			return (int) Constants.FAILURE;
		}
	}

	/**
	 * Reading Alarm Acknowledge Status: Complete
	 */
	public synchronized int ITPT_ST_Reading_Alarm_Ack(int arg0, String arg1,
			String arg2, String arg3) throws InvalidSessionIdException {

		Sequencer
				.seq_log_success_result("ITPT_ST_Reading_Alarm_Ack, equipmentID = "
						+ arg1
						+ ", failureClass = "
						+ arg2
						+ ", alarmCode = "
						+ arg3);

		return (int) Constants.SUCCESS;
	}


	/**
	 * Remote Control Processing
	 */
	public synchronized int ITPT_ST_RemoteControl(int arg0, String arg1,
			String[] arg2, RemoteCtrlDataSeqHolder arg3, longSeqHolder arg4)
			throws InvalidSessionIdException {

		Globals.STRING_MAP_FIELDS.put("RemoteControlExecID", arg1);
		
		Globals.MAP_DATA_FIELDS.put("RemoteControlClassIDList", arg2);

		RemoteCtrlData[] retData = arg3.value;
		
		Globals.REMOTE_CTRL_DATA = arg3.value;
		
		int[] equipStatus = new int[arg2.length];
		
		for (int eachEquip = 0; eachEquip < arg2.length; eachEquip++) {
			equipStatus[eachEquip] = 0;
		}
		
		arg4.value = equipStatus;

		if (arg3.value[0].equipType.contains("RBBI")){
			arg3.value = retData;	
		}else{
			Threads.init_remote_ctrl_resp();	
		}
		
		/* Passed the data for processing */
		Logger.read_buffered_data(arg3.value);

		Sequencer.seq_log_success_result("ITPT_ST_RemoteControl, execID = " + arg1 + ", classIDList = " + arg2 + ", " + arg4);
		
		return (int) Constants.SUCCESS;
	}

	/**
	 * System Settings Get Status: Complete
	 */
	public synchronized int ITPT_ST_SystemSettings_Get(int arg0, String arg1,
			StringHolder arg2) throws InvalidSessionIdException {

		Random random = new Random();
		int x = random.nextInt(1000);
		
		arg2.value = String.valueOf(x);
		
		Sequencer
				.seq_log_success_result("ITPT_ST_SystemSettings_Get, configParamName = "
						+ arg1 + ", configParamValue = " + arg2);
	
		
		return (int) Constants.SUCCESS;
	}

	/**
	 * System Settings Set Status: Complete
	 */
	public synchronized int ITPT_ST_SystemSettings_Set(int arg0, String arg1,
			String arg2) throws InvalidSessionIdException {

		Sequencer
				.seq_log_success_result("ITPT_ST_SystemSettings_Set, configParamName = "
						+ arg1 + ", configParamValue = " + arg2);

		return (int) Constants.SUCCESS;
	}

	/**
	 * Tagging Status: Complete
	 */
	public synchronized int ITPT_ST_Tagging(int arg0, String arg1, String arg2)
			throws InvalidSessionIdException {

		Sequencer.seq_log_success_result("ITPT_ST_Tagging, equipmentID = "
				+ arg1 + ", mode = " + arg2);

		return (int) Constants.SUCCESS;
	}

	/**
	 * Technical Alarm Acknowledge Status: Complete
	 */
	public synchronized int ITPT_ST_Tech_Alarm_Ack(int arg0, String arg1,
			String arg2, String arg3) throws InvalidSessionIdException {

		Sequencer
				.seq_log_success_result("ITPT_ST_Tech_Alarm_Ack, equipmentID = "
						+ arg1
						+ ", failureClass = "
						+ arg2
						+ ", alarmCode = "
						+ arg3);

		return (int) Constants.SUCCESS;
	}

	/**
	 * VMS Category Delete Status: Complete
	 */
	public synchronized int ITPT_ST_VMSCate_Delete(int arg0, short arg1)
			throws InvalidSessionIdException {

		Sequencer
				.seq_log_success_result("ITPT_ST_VMSCate_Delete, categoryID = "
						+ arg1);

		return (int) Constants.SUCCESS;
	}

	/**
	 * VMS Category Insert Status: Complete
	 */
	public synchronized int ITPT_ST_VMSCate_Insert(int arg0, short arg1,
			String arg2) throws InvalidSessionIdException {

		Sequencer
				.seq_log_success_result("ITPT_ST_VMSCate_Insert, categoryID = "
						+ arg1 + ", categoryName = " + arg2);

		return (int) Constants.SUCCESS;
	}

	/**
	 * VMS Category Update Status: Complete
	 */
	public synchronized int ITPT_ST_VMSCate_Update(int arg0, short arg1,
			String arg2) throws InvalidSessionIdException {

		Sequencer
				.seq_log_success_result("ITPT_ST_VMSCate_Update, categoryID = "
						+ arg1 + ", categoryName = " + arg2);

		return (int) Constants.SUCCESS;
	}

	/**
	 * VMS Library Get Data
	 */
	public synchronized int ITPT_ST_VMSLibrary_Get(int arg0, short arg1,
			String arg2, String arg3, VMSMsgDataSeqHolder arg4)
			throws InvalidSessionIdException {

		arg4.value = ((VMSMsgData[]) Globals.VMSMSGDATA_SEQ_HOLDER
				.toArray((new VMSMsgData[Globals.PREDEFPLAN_SEQ_HOLDER.size()])));

		/* Passed the data for processing */
		Logger.read_buffered_data(arg4.value);

		Sequencer.seq_log_success_result("ITPT_ST_VMSLibrary_Get, " + arg1
				+ ", " + arg2 + ", " + arg3);

		return (int) Constants.SUCCESS;
	}

	/**
	 * VMS Library Get Update
	 */
	public synchronized int ITPT_ST_VMSLibrary_GetUpdate(int arg0,
			VMSMsgDataSeqHolder arg1) throws InvalidSessionIdException {

		arg1.value = ((VMSMsgData[]) Globals.VMSMSGDATA_SEQ_HOLDER
				.toArray((new VMSMsgData[Globals.PREDEFPLAN_SEQ_HOLDER.size()])));

		/* Passed the data for processing */
		Logger.read_buffered_data(arg1.value);

		Sequencer.seq_log_success_result("ITPT_ST_VMSLibrary_GetUpdate");

		return (int) Constants.SUCCESS;
	}

	/**
	 * VMS Library Update Status: Complete
	 */
	public synchronized int ITPT_ST_VMSLibrary_Update(int arg0, short arg1,
			String arg2, String arg3, VMSMsgData[] arg4)
			throws InvalidSessionIdException {

		/* Passed the data for processing */
		Logger.read_buffered_data(arg4);

		for (VMSMsgData eachData : arg4) {
			Globals.VMSMSGDATA_SEQ_HOLDER.add(eachData);
		}

		Sequencer
				.seq_log_success_result("ITPT_ST_VMSLibrary_Update, categoryID = "
						+ arg1
						+ ", equipType = "
						+ arg2
						+ ", ewayCode = "
						+ arg3);

		return (int) Constants.SUCCESS;
	}

}
