package itransport.oim.oie.corba.server;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.PortableServer.POA;

import itransport.ITPT_UMH_GLAlarmClose;
import itransport.ITPT_UMH_GLAlarmClose_ListHolder;
import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.ITPT_UMH_ITSAlarmOpen_ListHolder;
import itransport.UMH_ITPT_WO;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.intf.umh.UMHDupAlarmHandling;
import itransport.oim.oie.intf.umh.UMHSendHandling;
import itransport.oim.oie.intf.umh.UMHWorkOrderHandling;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.SystemStatusHandling;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Wrapper class of umh_oi CORBA server
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class CorbaServerUMH extends itransport.umh.corba.UMH_OIPOA {

	private static Logger log = Logger.getLogger(CorbaServerUMH.class);

	/**
	 * Call this function to initialize CORBA server for UMH
	 * 
	 * @throws Exception
	 * @return boolean
	 */
	public static boolean init() throws Exception {
		POA my_poa = GlobalVars.getRootPOA();
		CorbaServerUMH servant = new CorbaServerUMH();

		byte[] ap_id = my_poa.activate_object(servant);
		itransport.umh.corba.UMH_OI ap = itransport.umh.corba.UMH_OIHelper.narrow(my_poa.id_to_reference(ap_id));

		// get naming context
		NamingContextExt rootContext = GlobalVars.getNamingContext();

		String fullName = Configs.getProjectContextName() + "/" + Configs.getOIContextName() + "/"
				+ Configs.getUMH_OIInterfaceName();

		NameComponent[] ns_name = rootContext.to_name(fullName);
		GlobalVars.bindObject(rootContext, ns_name, ap);

		// activate servant
		my_poa.the_POAManager().activate();
		return true;
	}

	/**
	 * UO_Request_Message_AlarmClosed
	 * 
	 * @param Buffer_Type      int 0 for EMAS alarms, 1 for GLIDE alarms, 2 for UMH2
	 *                         alarms
	 * @param Max_Number_Msg   int
	 * @param Alarm_Close_List ITPT_UMH_GLAlarmClose_ListHolder
	 * @return int
	 */
	@Override
	public int UO_Request_Message_AlarmClosed(int Buffer_Type, int Max_Number_Msg,
			ITPT_UMH_GLAlarmClose_ListHolder Alarm_Close_List) {
		log.info("UO_Request_Message_AlarmClosed() Start, Buffer_Type=" + Buffer_Type + ", Max_Number_Msg="
				+ Max_Number_Msg);
		if (Buffer_Type == 1) { // to get glide alarm
			Alarm_Close_List.value = UMHSendHandling.getSendData_GLIDEClose(Max_Number_Msg);
		} else if (Buffer_Type == 2) {
			Alarm_Close_List.value = UMHSendHandling.getSendData_UMH2Close(Max_Number_Msg);
		} else {
			log.warn("UO_Request_Message_AlarmClosed(), Wrong Buffer Type=" + Buffer_Type);
			Alarm_Close_List.value = new ITPT_UMH_GLAlarmClose[0];
			return GlobalVars.RETURN_FAILED;
		}
		log.info("UO_Request_Message_AlarmClosed() End, Got Data Len=" + Alarm_Close_List.value.length);
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * UO_Request_Message_AlarmOpen
	 * 
	 * @param Buffer_Type    int 0 for EMAS alarms, 1 for GLIDE alarms, 2 for UMH2
	 *                       alarms
	 * @param Max_Number_Msg int
	 * @param Alarm_List     ITPT_UMH_ITSAlarmOpen_ListHolder
	 * @return int
	 */
	@Override
	public int UO_Request_Message_AlarmOpen(int Buffer_Type, int Max_Number_Msg,
			ITPT_UMH_ITSAlarmOpen_ListHolder Alarm_List) {
		log.info("UO_Request_Message_AlarmOpen() Start, Buffer_Type=" + Buffer_Type + ", Max_Number_Msg="
				+ Max_Number_Msg);
		if (Buffer_Type == 0) { // to get emas alarm
			Alarm_List.value = UMHSendHandling.getSendData_EMAS(Max_Number_Msg);
		} else if (Buffer_Type == 1) { // to get glide alarm
			Alarm_List.value = UMHSendHandling.getSendData_GLIDE(Max_Number_Msg);
		} else if (Buffer_Type == 2) {
			Alarm_List.value = UMHSendHandling.getSendData_UMH2(Max_Number_Msg);
		} else {
			log.warn("UO_Request_Message_AlarmOpen(), Wrong Buffer Type=" + Buffer_Type);
			Alarm_List.value = new ITPT_UMH_ITSAlarmOpen[0];
			return GlobalVars.RETURN_FAILED;
		}
		log.info("UO_Request_Message_AlarmOpen() End, Got Data Len=" + Alarm_List.value.length);
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * UO_Work_Order passed from UMH to UMH Interface and then to OIE
	 * 
	 * @param WO UMH_ITPT_WO[]
	 * @return int
	 */
	@Override
	public int UO_Work_Order(UMH_ITPT_WO[] WO) {
		log.info("UO_Work_Order() Start, WO Len=" + WO.length);
		for (int i = 0; i < WO.length; i++) {
			UMHWorkOrderHandling.newWorkOrder(WO[i]);
		}
		log.info("UO_Work_Order() End");

		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * UO_UMH_Link_Status
	 * 
	 * @param Status boolean
	 * @return int
	 */
	@Override
	public int UO_UMH_Link_Status(boolean Status) {
		log.info("UO_UMH_Link_Status(), Status=" + Status);
		if (Status) {
			SystemStatusHandling.UMHLinkup();
		} else {
			SystemStatusHandling.UMHLinkdown("UMH Link Down");
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * UO_SMS_Server_Status
	 * 
	 * @param Status boolean
	 * @return int
	 */
	@Override
	public int UO_SMS_Server_Status(boolean Status) {
		log.info("UO_SMS_Server_Status(), Status=" + Status);
		SystemStatusHandling.SMSServerStatusChanged(Status);
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * UO_Message_Sent
	 * 
	 * @param Buffer_Type int 0 for EMAS alarms, 1 for GLIDE alarms, 2 for GLIDE
	 *                    close, 3 for UMH2 alarms , 4 for umh2 alarm close
	 * @param Msg_ID_List String[]
	 * @return int
	 */
	@Override
	public int UO_Message_Sent(int Buffer_Type, int[] unique_id) {
		log.info("UO_Message_Sent() Start, Buffer_Type=" + Buffer_Type + ", Data Len=" + unique_id.length);
		for (int i = 0; i < unique_id.length; i++) {
			log.debug("Unique ID[" + i + "]=" + unique_id[i]);
		}

		int ret = GlobalVars.RETURN_SUCCESS;
		switch (Buffer_Type) {
		case 0: // emas alarm
			UMHSendHandling.sentSuccess_EMAS(unique_id);
			break;
		case 1: // get glide alarm
			UMHSendHandling.sentSuccess_GLIDE(unique_id);
			break;
		case 2:// get glide close alarm
			UMHSendHandling.sentSuccess_GLIDEClose(unique_id);
			break;
		case 3:// get umh2 alarm
			UMHSendHandling.sendSuccess_UMH2(unique_id);
			break;
		case 4:// get umh2 alarm close
			UMHSendHandling.sendSuccess_UMH2Close(unique_id);
			break;
		default:
			log.warn("UO_Message_Sent(), Wrong Buffer Type=" + Buffer_Type);
			ret = GlobalVars.RETURN_FAILED;
		}
		log.info("UO_Message_Sent() End");
		return ret;
	}

	/**
	 * UO_Duplicate_Alarm
	 * 
	 * @param Alarm                 ITPT_UMH_ITSAlarmOpen
	 * @param Duplicated_WO_ID_List String[]
	 * @return int
	 */
	@Override
	public int UO_Duplicate_Alarm(ITPT_UMH_ITSAlarmOpen Alarm, String[] Duplicated_WO_ID_List) {
		log.info("UO_Duplicate_Alarm() Start, Alarm ID=" + Alarm.Alarm_ID);
		for (int i = 0; i < Duplicated_WO_ID_List.length; i++) {
			log.debug("Duplicated_WO_ID_List[" + i + "]=" + Duplicated_WO_ID_List[i]);
		}
		UMHDupAlarmHandling.duplicate_Alarm(Alarm, Duplicated_WO_ID_List);
		log.info("UO_Duplicate_Alarm() End, Alarm ID=" + Alarm.Alarm_ID);
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * UO_Ping
	 * 
	 * @return boolean
	 */
	@Override
	public boolean UO_Ping() {
		log.info("UO_Ping()");
		boolean ret = true;
		return ret;
	}

	/**
	 * UO_Power_Status
	 * 
	 * @param Status int 1--AC Mode, 2--UPS Mode, 3--Shutdown
	 * @return int
	 */
	@Override
	public int UO_Power_Status(int Status) {
		log.info("UO_Power_Status(), Status=" + Status);
		SystemStatusHandling.PowerStatusChanged(Status);
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * UO_Stagging_Server_Status
	 * 
	 * @param Status boolean
	 * @return int
	 */
	@Override
	public int UO_Stagging_Server_Status(boolean Status) {
		log.info("UO_Staging_Server_Status(), Status=" + Status);
		// SystemStatusHandling.StagingServerStatusChanged(Status);
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * UMH Interface notify OIE after static data updated, then OIE should inform
	 * all IW to reload these static data from table: UMH_FailureClass,
	 * UMH_ProblemCode, UMH_SignalInv, UMH_laborCode, UMH_Contractor, UMH_WO_Status
	 * 
	 * @return int
	 */
	@Override
	public int UO_Static_Data_Changed() {
		log.info("UO_Static_Data_Changed()");
		CorbaEventChannel.notifyUMHStaticDataChanged();
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int UO_SMS_Request(String SMSNumber, String SMSContent) {
		log.info("UO_SMS_Request() Start, SMSNumber=" + SMSNumber + ", SMSContent=" + SMSContent);
		if (CorbaClientDEM.OD_SMS_Request(SMSNumber, SMSContent) == GlobalVars.RETURN_SUCCESS) {
			log.info("UO_SMS_Request() End");
			return GlobalVars.RETURN_SUCCESS;
		} else {
			log.error("Failed to send SMS to TIHUB");
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public int UO_SMS_Link_Status() {
		log.info("UO_SMS_Link_Status()");
		if (CorbaClientDEM.OD_SMS_Link_Status() == GlobalVars.RETURN_SUCCESS) {
			return GlobalVars.RETURN_SUCCESS;
		} else {
			log.error("Tihub returns failure for sms link status");
			return GlobalVars.RETURN_FAILED;
		}
	}
}
