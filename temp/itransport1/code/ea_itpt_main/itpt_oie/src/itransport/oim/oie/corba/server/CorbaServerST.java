package itransport.oim.oie.corba.server;

import java.util.Date;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.PortableServer.POA;

import itransport.Reading_Alarm_ST;
import itransport.STTrafficMeasure;
import itransport.Tech_Alarm_ST;
import itransport.Traffic_Alert_ST;
import itransport.oim.oie.alarm.reading.ReadingAlarmHandling;
import itransport.oim.oie.alarm.reading.Reading_Alarm_Base;
import itransport.oim.oie.alarm.reading.Reading_Alarm_ST_Item;
import itransport.oim.oie.alarm.tech.TechAlarmHandling;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.alarm.tech.Tech_Alarm_ST_Item;
import itransport.oim.oie.alert.TrafficAlertHandling;
import itransport.oim.oie.alert.Traffic_Alert_ST_Item;
import itransport.oim.oie.ap.APHandling;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.ST_OI_Interface;
import itransport.oim.oie.corba.ST_OI_InterfaceHelper;
import itransport.oim.oie.corba.ST_OI_InterfacePOA;
import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.corba.client.CorbaClientST;
import itransport.oim.oie.db.ope.DB_Equipment;
import itransport.oim.oie.db.ope.DB_SystemSettings;
import itransport.oim.oie.intf.emas.EMASEquipCtrlHandling;
import itransport.oim.oie.intf.st.STEqtHandling;
import itransport.oim.oie.ip.IPHandling;
import itransport.oim.oie.ir.IRHandling;
import itransport.oim.oie.pp.PPHandling;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.PicCodeHandling;
import itransport.oim.oie.util.TrafficMeasureHandling;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.oim.oie.util.sys.System_ID;
import itransport.oim.oie.vms.VmsHandling;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Wrapper class of ST_oi CORBA server
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: STEE inform -comm
 * </p>
 * 
 * @author Yang xiaobo
 * @version 1.0, August 2006
 */

public class CorbaServerST extends ST_OI_InterfacePOA {

	private static Logger log = Logger.getLogger(CorbaServerST.class);
	private static final String SYTEM_ID_ST = "ST";

	/**
	 * Call this function to initialize CORBA server for ST
	 * 
	 * @throws Exception
	 * @return boolean
	 */
	public static boolean init() throws Exception {
		POA my_poa = GlobalVars.getRootPOA();

		CorbaServerST servant = new CorbaServerST();

		byte[] ap_id = my_poa.activate_object(servant);
		ST_OI_Interface ap = ST_OI_InterfaceHelper.narrow(my_poa.id_to_reference(ap_id));

		// get naming context
		NamingContextExt rootContext = GlobalVars.getNamingContext();

		String fullName = Configs.getProjectContextName() + "/" + Configs.getOIContextName() + "/"
				+ Configs.getST_OIInterfaceName();

		NameComponent[] ns_name = rootContext.to_name(fullName);
		GlobalVars.bindObject(rootContext, ns_name, ap);

		// activate servant
		my_poa.the_POAManager().activate();
		return true;
	}

	@Override
	public int SO_Ping() {
		// do nothing here
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int SO_LinkDown() {

		log.debug("SO_LinkDown() Start");
		log.info("SO_LinkDown()");
		SystemStatusHandling.ST_Linkdown();
		log.debug("SO_LinkDown() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int SO_LinkUp() {
		log.debug("SO_LinkUp() Start");
		log.info("SO_LinkUp()");
		SystemStatusHandling.ST_Linkup();

		// when switch from platform to fallback
//		if (GlobalVars.isFallbackMode() && GlobalVars.getPreviousRunningMode() == GlobalVars.MODE_PLATFORM
//				&& !InitIR.gotIRSuccessFromST()) {
//			log.debug("SO_LinkUp(), To Get IR From Short Tunnel");
//			IRHandling.initCurrentIRBufferFromST();
//		}

		if (/*
			 * (GlobalVars.isFallbackMode() && GlobalVars.getPreviousRunningMode() ==
			 * GlobalVars.MODE_FALLBACK) ||
			 */ (GlobalVars.isPlatformMode() && GlobalVars.getPreviousRunningMode() == GlobalVars.MODE_PLATFORM)) {
			log.debug("SO_LinkUp(), To Send out All Open ST IR");
			IRHandling.sendAllSTIRToST();
		}

		// if we switch mode from fallback to platform (F2P) we need restore
		// some data from FB database
		if (GlobalVars.isPlatformMode() && GlobalVars.getPreviousRunningMode() == GlobalVars.MODE_FALLBACK) {
			log.debug("ErrorHandling.STInterfaceCorbaReady(), To Inform ST Interface get VMS Message from ST");
			CorbaClientST.OS_VMSlibrary_GetUpdate_F2P();

		}

		log.debug("SO_LinkUp() End");
		return GlobalVars.RETURN_SUCCESS;

	}

	@Override
	public int SO_TunnelUp(String tunnelName) {
		log.debug("SO_TunnelUp(" + tunnelName + ") Start");
		log.info("SO_TunnelUp(" + tunnelName + ")");
		SystemStatusHandling.ST_Tunnel_Linkup(tunnelName);
		log.debug("SO_TunnelUp(" + tunnelName + ") End");
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int SO_TunnelDown(String tunnelName) {
		log.debug("SO_TunnelDown(" + tunnelName + ") Start");
		log.info("SO_TunnelDown(" + tunnelName + ")");
		SystemStatusHandling.ST_Tunnel_Linkdown(tunnelName);
		log.debug("SO_TunnelDown(" + tunnelName + ") End");
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * SO_Equipment_Refresh, tell GIS to refresh an equipment
	 * 
	 * @param equipmentID String
	 * @return int
	 */

	@Override
	public int SO_Equipment_Refresh(String[] equipmentIDs) {
		return STEqtHandling.ST_Eqt_Refresh(equipmentIDs);
	}

	/**
	 * SO_Data_Ready, after all equipment data got from ST, ST interface call this
	 * function. OIE should tell GIS to refresh all equipments
	 * 
	 * @return int
	 */

	@Override
	public int SO_Data_Ready() {
		return STEqtHandling.ST_Data_Ready();
	}

	@Override
	public int SO_Traffic_Measure(STTrafficMeasure[] tm) {

		log.info("SO_Traffic_Measure() Start, Data Len=" + tm.length);
		int ret;
		if (GlobalVars.isPlatformMode()) {
			// in paltform mode, send traffic measure to DEM
			ret = CorbaClientDEM.OD_ST_Traffic_Measure(tm);

		} else {
			TrafficMeasureHandling.fuse(tm);
			ret = GlobalVars.RETURN_SUCCESS;
		}
		log.info("ST_Traffic_Measure() End");
		return ret;
	}

	@Override
	public int SO_Traffic_Alert(Traffic_Alert_ST alert_data) {
		log.info("SO_Traffic_Alert() Start, alert_data.alert_id=" + alert_data.alert_id);

		Traffic_Alert_ST_Item alert = new Traffic_Alert_ST_Item(alert_data);
		int ret = TrafficAlertHandling.handleNew(alert);
		log.info("SO_Traffic_Alert() End");
		return ret;

	}

	@Override
	public int SO_Tech_Alarm(Tech_Alarm_ST alarm) {
		synchronized (this.getClass()) {
			log.info("SO_Tech_Alarm() Start, Alarm=" + alarm.alarm_id);
			if (log.isDebugEnabled()) {
				log.debug("Tech_Alarm_ST=" + alarm);
			}

			Tech_Alarm_ST_Item item = new Tech_Alarm_ST_Item(alarm);

			if (alarm.status == Tech_Alarm_Base.STATUS_CLOSED || alarm.clearDate != 0) {
				TechAlarmHandling.handleClearanceFromST(item);

			} else if (alarm.status == Tech_Alarm_Base.STATUS_OPEN) {
				TechAlarmHandling.handleNew(item);
			}
			log.info("SO_Tech_Alarm() End");

			return GlobalVars.RETURN_SUCCESS;
		}

	}

	@Override
	public int SO_Reading_Alarm(Reading_Alarm_ST alarm) {
		synchronized (this.getClass()) {
			log.info("SO_Reading_Alarm() Start, equipmentId=" + alarm.equipmentId);
			if (log.isDebugEnabled()) {
				log.debug("Reading_Alarm_ST=" + alarm);
			}

			Reading_Alarm_ST_Item item = new Reading_Alarm_ST_Item(alarm);

			if (alarm.status == Reading_Alarm_Base.STATUS_CLOSED || alarm.clearTime != 0) {
				ReadingAlarmHandling.handleClearanceFromST(item.getID());
			} else if (alarm.status == Reading_Alarm_Base.STATUS_OPEN) {

				ReadingAlarmHandling.handleNew(item);
			}
			log.info("SO_Reading_Alarm() End, Alarm ID=" + item.getID());

			return GlobalVars.RETURN_SUCCESS;
		}
	}

	@Override
	public int SO_TechAlarm_Pending(Tech_Alarm_ST[] alarmList) {

		if (alarmList != null) {
			log.info("SO_Tech_Alarm_Pending() Start, alarmList.length=" + alarmList.length);
			Tech_Alarm_ST_Item[] alarmItems = new Tech_Alarm_ST_Item[alarmList.length];
			for (int i = 0; i < alarmList.length; i++) {
				alarmItems[i] = new Tech_Alarm_ST_Item(alarmList[i]);

			}
			TechAlarmHandling.initBufferFromST(alarmItems);
			// tell IW to refresh alarm
			CorbaEventChannel.alarmListRefresh();
			log.info("SO_Tech_Alarm_Pending() End");
		}

		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int SO_ReadingAlarm_Pending(Reading_Alarm_ST[] alarmList) {

		if (alarmList != null) {
			log.info("SO_Reading_Alarm_Pending() Start, alarmList.length=" + alarmList.length);
			Reading_Alarm_ST_Item[] alarmItems = new Reading_Alarm_ST_Item[alarmList.length];
			for (int i = 0; i < alarmList.length; i++) {
				alarmItems[i] = new Reading_Alarm_ST_Item(alarmList[i]);

			}
			ReadingAlarmHandling.initBufferFromST(alarmItems);
			// tell IW to refresh alarm
			CorbaEventChannel.alarmListRefresh();
			log.info("SO_Tech_Alarm_Pending() End");
		}

		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int SO_TrafficAlert_Pending(Traffic_Alert_ST[] alertList) {

		log.info("SO_TrafficAlert_Pending() Start, alertList.length=" + alertList.length);

		TrafficAlertHandling.initBufferFromST(alertList);
		// tell IW to refresh alert
		CorbaEventChannel.alertListRefresh();

		log.info("SO_TrafficAlert_Pending() End");

		return GlobalVars.RETURN_SUCCESS;

	}

	@Override
	public int SO_Update_System_Setting(String name, String value) {
		log.info("SO_Update_System_Setting() Start, name=" + name + ", value=" + value);
		DB_SystemSettings.updateSystemSettings(SYTEM_ID_ST, name, name, value);
		log.info("SO_Update_System_Setting() End");

		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int SO_VMS_Message(String equipmentID, String textDisplay) {
		try {
			log.info("SO_VMS_Message() Start, equipmentID=" + equipmentID + ", textDisplay=" + textDisplay);
			CorbaClientDEM.OD_ST_VMS_Message(equipmentID, System_ID.ST, textDisplay);
			VmsHandling.handleStVmsUpdate(equipmentID, new Date().getTime());

			boolean isSGTColorVMS = (equipmentID.contains("AVMS_02") || equipmentID.contains("EVMS_02"));

			if (isSGTColorVMS) {
				log.debug("Trigger CCM to generate ST Color VMS image");
				CorbaEventChannel.sendSTColorVmsUpdate(DB_Equipment.getStatusVMS_ST(equipmentID));
			}

			log.info("SO_VMS_Message() End");
		} catch (Exception e) {
			log.error("SO_VMS_Message() Error", e);
		}
		return GlobalVars.RETURN_SUCCESS;

	}

	@Override
	public int SO_RemoteCtrl_Resp(String execID, int stepNum, int retValue) {
		log.info("SO_RemoteCtrl_Resp(" + execID + "," + stepNum + "," + retValue + ") Start");

		stepNum = stepNum + 1;

		int ret = GlobalVars.RETURN_FAILED;
		if (EMASEquipCtrlHandling.isEMASRemoteControl(execID)) {
			// for ST an ack for a remote control
			ret = EMASEquipCtrlHandling.handleSTAck(execID, retValue);
		} else if (PPHandling.isPPCommand(execID)) {
			ret = PPHandling.handleSTAck(execID, retValue);
			// an ack for a cmd in a PP for PP cmd send out one time
		} else if (PPHandling.isPPCommand(execID + '_' + stepNum)) {
			ret = PPHandling.handleSTAck(execID + '_' + stepNum, retValue);
			// an ack for a cmd in a PP cmd List send out one time
		} else if (IPHandling.isIPCommand(execID)) {
			ret = IPHandling.handleSTAck(execID, retValue);
			// an ack for a cmd in a IP
		} else if (APHandling.isAPCommand(execID)) {
			ret = APHandling.handleSTAck(execID, retValue);
			// an ack for a cmd in a AP
		} else if (PicCodeHandling.isVMSPICSlotCommand(execID)) {
			// VMS pic deploy
			ret = PicCodeHandling.handleSTAck(execID, retValue);
		} else {
			log.warn("Command ID not Found in Buffer, Command ID=" + execID + stepNum);
			ret = GlobalVars.RETURN_FAILED;
		}
		log.info("SO_RemoteCtrl_Resp() End");
		return ret;

	}

}
