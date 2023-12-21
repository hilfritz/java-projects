package itransport.oim.oie.corba.server;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.PortableServer.POA;

import itransport.FgVmsBitmap;
import itransport.ea.EAAdjustedSpeedData;
import itransport.ea.EATrafficMeasure;
import itransport.oim.oie.alarm.tech.TechAlarmHandling;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.alarm.tech.Tech_Alarm_EA_Item;
import itransport.oim.oie.alert.TrafficAlertHandling;
import itransport.oim.oie.alert.Traffic_Alert_EA_Item;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.EA_OI_Interface;
import itransport.oim.oie.corba.EA_OI_InterfaceHelper;
import itransport.oim.oie.corba.EA_OI_InterfacePOA;
import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.corba.client.CorbaClientEMAS;
import itransport.oim.oie.db.his.DB_His_Traffic_Measure;
import itransport.oim.oie.db.ope.DB_LinkID_EAEquip;
import itransport.oim.oie.intf.ea.EALinkRecoveryHandling;
import itransport.oim.oie.intf.ea.EAVMSMsgHandling;
import itransport.oim.oie.intf.emas.EMASEquipCtrlHandling;
import itransport.oim.oie.ip.IPHandling;
import itransport.oim.oie.pp.PPHandling;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.TrafficMeasureHandling;
import itransport.oim.oie.util.equipment.EquipmentClassifier;
import itransport.oim.oie.util.equipment.EquipmentHandling;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.oim.oie.vms.EaVmsHandling;
import itransport.oim.oie.vms.VmsHandling;
import itransportEA.AdjustedSpeedData;
import itransportEA.AlertSnapshotData;
import itransportEA.CMSInfoData;
import itransportEA.EquipStatusData;
import itransportEA.LOSData;
import itransportEA.Tech_Alarm_EA;
import itransportEA.TrafficAlertData;
import itransportEA.Traffic_Alert_EA;
import itransportEA.TravelTimeData;
import itransportEA.VMSMsgData;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Wrapper class of EA_oi CORBA server
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: STERIA
 * </p>
 * 
 * @author ST
 * @version 1.0, October 2010
 */

public class CorbaServerEA extends EA_OI_InterfacePOA {

	private static Logger log = Logger.getLogger(CorbaServerEA.class);

	/**
	 * Call this function to initialize CORBA server for EA
	 * 
	 * @throws Exception
	 * @return boolean
	 */
	public static boolean init() throws Exception {
		POA my_poa = GlobalVars.getRootPOA();

		CorbaServerEA servant = new CorbaServerEA();

		byte[] ap_id = my_poa.activate_object(servant);
		EA_OI_Interface ap = EA_OI_InterfaceHelper.narrow(my_poa.id_to_reference(ap_id));

		// get naming context
		NamingContextExt rootContext = GlobalVars.getNamingContext();

		String fullName = Configs.getProjectContextName() + "/" + Configs.getOIContextName() + "/"
				+ Configs.getEA_OIInterfaceName();

		// String fullName = Configs.getEA_OIInterfaceName();

		NameComponent[] ns_name = rootContext.to_name(fullName);
		GlobalVars.bindObject(rootContext, ns_name, ap);

		// activate servant
		my_poa.the_POAManager().activate();
		return true;
	}

	@Override
	public int EA_OI_AlertSnapshot(String alertID, AlertSnapshotData snapshot) {
		log.info("EA_OI_AlertSnapshot() Start, alertID=" + alertID + ", snapshot.length="
				+ snapshot.snapshotFile.length);
		TrafficAlertHandling.handleSnapShotReply(alertID, snapshot);
		log.info("EA_OI_AlertSnapshot() End ");
		return 0;
	}

	@Override
	public int EA_OI_LinkDown() {
		log.warn("EA_OI_LinkDown()");
		SystemStatusHandling.EA_Linkdown();
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int EA_OI_LinkUp() {
		log.info("EA_OI_LinkUp()");
		SystemStatusHandling.EA_Interface_Ready();
		SystemStatusHandling.EA_Linkup();
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int EA_OI_Ping() {
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int EA_OI_AdjustedSpeed_Set(AdjustedSpeedData[] adjustedSpeedDataList) {
		log.info("EA_OI_AdjustedSpeed() Start, Data Len=" + adjustedSpeedDataList.length);

		int ret = GlobalVars.RETURN_FAILED;
		// PMCS_EA_TrafficMeasure_Timer.reset();
		// first we need to map EquipID to LinkID for each measure
		// Is it needed?

		EAAdjustedSpeedData[] eaList = new EAAdjustedSpeedData[adjustedSpeedDataList.length];

		for (int i = 0; i < adjustedSpeedDataList.length; i++) {
			EAAdjustedSpeedData ea = new EAAdjustedSpeedData();
			ea.linkId = DB_LinkID_EAEquip.getLinkID(adjustedSpeedDataList[i].equipID);

			ea.adjustedSpeed = adjustedSpeedDataList[i].adjustedSpeed;
			ea.timestamp = adjustedSpeedDataList[i].timestamp;
			ea.measureType = adjustedSpeedDataList[i].measureType;

			eaList[i] = ea;
		}

		if (GlobalVars.isPlatformMode()) {
			// in platform mode, send traffic measure to DEM
			if (CorbaClientDEM.OD_EA_Adjusted_Speed(eaList)) {
				ret = GlobalVars.RETURN_SUCCESS;
			} else {
				ret = GlobalVars.RETURN_FAILED;
			}
		}
		log.info("EA_OI_AdjustedSpeed() End");
		return ret;
	}

	@Override
	@Deprecated
	public int EA_OI_End_Of_InitialSending() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int EA_OI_PGSCarparkData_Set(CMSInfoData[] carparkInfoList) {
		log.info("EA_OI_PGSCarparkData_Set() START size=" + carparkInfoList.length);
		int ret = processPGSCarparkInfo(carparkInfoList);
		log.info("EA_OI_PGSCarparkData_Set() END ret=" + ret);
		return ret;
	}

	@Override
	public int EA_OI_PGSPastCarparkData_End() {
		log.info("EA_OI_PGSPastCarparkData_End()");
		EALinkRecoveryHandling.receivedPGS();
		return 0;
	}

	@Override
	public int EA_OI_PGSPastCarparkData_Set(CMSInfoData[] carparkInfoList) {
		log.info("EA_OI_PGSPastCarparkData_Set(), size=" + carparkInfoList.length);
		EquipmentHandling.processCMSInfo(carparkInfoList);
		return GlobalVars.RETURN_SUCCESS;

	}

	@Override
	@Deprecated
	public int EA_OI_PGSPastCarparkData_Start(int numOfCarparks) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int EA_OI_PastTrafficMeasure_End() {
		log.info("EA_OI_PastTrafficMeasure_End()");
		EALinkRecoveryHandling.receivedTrafficMeasure();
		return 0;
	}

	@Override
	public int EA_OI_PastTrafficMeasure_Set(itransportEA.EATrafficMeasure[] tmList) {
		log.info("EA_OI_PastTrafficMeasure_Set() Start, EATrafficMeasure list=" + tmList.length);

		try {
			DB_His_Traffic_Measure.saveBatch(tmList);
		} catch (Exception e) {
			log.error(e);
			return GlobalVars.RETURN_FAILED;
		}

		log.info("EA_OI_PastTrafficMeasure_Set() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	@Deprecated
	public int EA_OI_PastTrafficMeasure_Start(int numOfDetectors) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int EA_OI_TechAlarm_Pending(Tech_Alarm_EA[] alarmList) {
		log.info("EA_OI_TechAlarm_Pending() Start, alarmList.length=" + alarmList.length);
		if (alarmList != null) {
			Tech_Alarm_EA_Item[] alarmItems = new Tech_Alarm_EA_Item[alarmList.length];
			for (int i = 0; i < alarmList.length; i++) {
				alarmItems[i] = new Tech_Alarm_EA_Item(alarmList[i]);

			}
			TechAlarmHandling.initBufferFromEA(alarmItems);
			// tell IW to refresh alarm
			CorbaEventChannel.alarmListRefresh();

		}

		TechAlarmHandling.checkEASubSystemsLinkHealthStatus();
		log.info("EA_OI_TechAlarm_Pending() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int EA_OI_Tech_Alarm(Tech_Alarm_EA[] alarmList) {
		log.info("EA_OI_Tech_Alarm() Start, alarmList.length=" + alarmList.length);
		processTechAlarm(alarmList);
		TechAlarmHandling.checkEASubSystemsLinkHealthStatus();
		log.info("EA_OI_Tech_Alarm() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int EA_OI_Traffic_Alert(Traffic_Alert_EA alert) {
		log.info("EA_OI_Traffic_Alert() Start, alertID=" + alert.alertID);
		Traffic_Alert_EA_Item alert_item = new Traffic_Alert_EA_Item(alert);
		int ret = TrafficAlertHandling.handleNew(alert_item);
		log.info("EA_OI_Traffic_Alert() End");
		return ret;

	}

	@Override
	public int EA_OI_RemoteCtrl_Resp(String execID, String cmdID, int execStatus) {
		log.info("EA_OI_RemoteCtrl_Resp() Start, cmdID=" + cmdID + ", status=" + execStatus + ", execID=" + execID);

		int ret = GlobalVars.RETURN_FAILED;

		if (PPHandling.isPPCommand(cmdID)) {
			log.info("EA_OI_RemoteCtrl_Resp(), PP Cmd");
			ret = PPHandling.handleEAAck(cmdID, execStatus); // an ack for a cmd
																// in a PP for
																// PP cmd send
																// out one time
		} else if (IPHandling.isIPCommand(cmdID)) {
			log.info("EA_OI_RemoteCtrl_Resp(), IP Cmd");
			ret = IPHandling.handleEAAck(cmdID, execStatus); // an ack for a cmd
																// in a IP
		} else {
			log.info("EA_OI_RemoteCtrl_Resp(), Remote Control");
			ret = EMASEquipCtrlHandling.handleEAAck(execID, cmdID, execStatus);
		}

		log.info("EA_OI_RemoteCtrl_Resp() End");
		return ret;
	}

	@Override
	public int EA_OI_Traffic_Measure(itransportEA.EATrafficMeasure[] tmList) {
		log.info("EA_OI_Traffic_Measure() Start, Data Len=" + tmList.length);

		int ret;
		// first we need to map EquipID to LinkID for each measure

		ret = sendTrafficMeasureToDEM(tmList);

		try {
			DB_His_Traffic_Measure.saveBatch(tmList);
		} catch (Exception e) {
			log.error(e);
		}
		log.info("EO_Traffic_Measure() End");
		return ret;
	}

	@Override
	public int EA_OI_Equip_Status(String classID, EquipStatusData[] statusList) {
		log.info("EA_OI_Equip_Status()");
		EquipmentHandling.processEqtStatus_EA(statusList);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int EA_OI_Equip_Status_InitialAll(String systemID, EquipStatusData[] statusList) {
		log.info("EA_OI_Equip_Status_InitialAll() Start, statusList=" + statusList.length);
		if (systemID.equals(GlobalVars.ITS_EA) || systemID.equals(GlobalVars.ITS_PGS)
				|| systemID.equals(GlobalVars.ITS_RCS)) {
			EquipmentHandling.processEqtStatus_EA(statusList);
			log.info("EA_OI_Equip_Status_InitialAll() End");
			return GlobalVars.RETURN_SUCCESS;
		} else {
			log.warn("EA_OI_Equip_Status_InitialAll() Failed");
			return GlobalVars.RETURN_FAILED;
		}

	}

	@Override
	public int EA_OI_LOS_Set(LOSData[] losDataList) {

		log.info("EA_OI_LOS_Set(), Data Len=" + losDataList.length);

		// int ret;
		// LOSData[] eaList = new LOSData[losDataList.length];
		//
		// for (int i = 0; i < losDataList.length; i++) {
		// LOSData ea = new LOSData();
		// ea.equipID = losDataList[i].equipID;
		// ea.detTime = losDataList[i].detTime;
		// ea.laneID = losDataList[i].laneID;
		// ea.laneType = losDataList[i].laneType;
		// ea.levelCode = losDataList[i].levelCode;
		//
		// eaList[i]=ea;
		// }
		//
		// update HIST_LINK_DATA table.
		EquipmentHandling.update(losDataList);
		int ret = GlobalVars.RETURN_SUCCESS;
		return ret;
	}

	@Override
	public int EA_OI_TrafficAlert_Pending(TrafficAlertData[] alertlist) {
		log.info("EA_OI_TrafficAlert_Pending()");

		/**
		 * Create new alert if the alert do not exists in the system. Otherwise, ack the
		 * alert, and refresh the buffer.
		 */

		processTrafficAlert(alertlist);

		return GlobalVars.RETURN_SUCCESS;

	}

	@Override
	public int EA_OI_VMSMessage_InitialAll(String systemID, VMSMsgData[] vmsMsgDataList) {
		log.info("EA_OI_VMSMessage_InitialAll() START");
		if (systemID.equalsIgnoreCase(GlobalVars.ITS_EA) || systemID.equals(GlobalVars.ITS_PGS)) {
			EquipmentHandling.processVMSMessageUpdate(vmsMsgDataList);
			log.info("EA_OI_VMSMessage_InitialAll() success END size =" + vmsMsgDataList.length);
			return GlobalVars.RETURN_SUCCESS;
		} else {
			log.info("EA_OI_VMSMessage_InitialAll() failure END size =" + vmsMsgDataList.length);
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public int EA_OI_VMSMessage_Update(String equipType, String equipmentID, VMSMsgData msg) {
		log.info("EA_OI_VMSMessage_Update() START, equipType=" + equipType + ", equipmentID=" + equipmentID);
		if (EquipmentClassifier.isEAVMSEquipment(equipType) || EquipmentClassifier.isPGSVMSEquipment(equipType)) {

			FgVmsBitmap bitmap = new FgVmsBitmap();
			bitmap.equipId = equipmentID;
			bitmap.systemId = "EA";
			bitmap.roadName = EaVmsHandling.getVmsRoadName(equipmentID);
			bitmap.dateTime = new Date().getTime();

			EAVMSMsgHandling.convertVMSMessage(equipType, equipmentID, msg, bitmap);

			VmsHandling.sendVmsBitmapToDEM(bitmap);

			log.info("EA_OI_VMSMessage_Update() START 2");
			EquipmentHandling.sendVMSMessageToIW(equipType, equipmentID);
			log.info("EA_OI_VMSMessage_Update() END");
			return GlobalVars.RETURN_SUCCESS;
		} else {
			log.info("EA_OI_VMSMessage_Update() END");
			return GlobalVars.RETURN_FAILED;
		}
	}

	@Override
	public int EA_OI_TravelTime_Update(TravelTimeData[] ttList) {
		TravelTimeData[] data_list = ttList;
		log.info("EA_OI_TravelTime_Update() Start, Data Len=" + data_list.length);
		sendTravelTimeToEMAS(data_list);
		int ret = sendTravelTimeToDEM(data_list);
		log.info("EA_OI_TravelTime_Update() End, ret =" + ret);
		return ret;
	}

	private static int sendTravelTimeToEMAS(TravelTimeData[] data_list) {
		List<itransport.TravelTimeData> vtr = new ArrayList<itransport.TravelTimeData>();
		itransport.TravelTimeData[] travelTimeList;
		int ret = GlobalVars.RETURN_FAILED;
		for (TravelTimeData data : data_list) {
			itransport.TravelTimeData tt = new itransport.TravelTimeData();
			tt.ODID = data.ODID;
			tt.measureType = data.measureType;
			tt.confidenceLevel = data.confidenceLevel;
			tt.timeStamp = data.timeStamp;
			tt.travelTime = data.travelTime;

			vtr.add(tt);
		}

		if (vtr.size() > 0) {
			travelTimeList = vtr.toArray(new itransport.TravelTimeData[0]);
		} else {
			travelTimeList = new itransport.TravelTimeData[0];
		}

		ret = CorbaClientEMAS.OE_EA_TravelTime(travelTimeList);
		return ret;
	}

	public static int sendTravelTimeToDEM(TravelTimeData[] data_list) {
		List<itransport.ea.TravelTime> vtr = new ArrayList<itransport.ea.TravelTime>();
		itransport.ea.TravelTime[] travelTimeList;
		int ret = GlobalVars.RETURN_FAILED;
		for (TravelTimeData data : data_list) {
			itransport.ea.TravelTime tt = new itransport.ea.TravelTime();
			tt.ODID = data.ODID;
			tt.measureType = data.measureType;
			tt.confidenceLevel = data.confidenceLevel;
			tt.timeStamp = data.timeStamp;
			tt.travelTimeValue = data.travelTime;

			vtr.add(tt);
		}

		if (vtr.size() > 0) {
			travelTimeList = vtr.toArray(new itransport.ea.TravelTime[0]);
		} else {
			travelTimeList = new itransport.ea.TravelTime[0];
		}

		if (GlobalVars.isPlatformMode()) {
			// in platform mode, send traffic measure to DEM
			if (CorbaClientDEM.OD_EA_TT(travelTimeList)) {
				ret = GlobalVars.RETURN_SUCCESS;
			} else {
				ret = GlobalVars.RETURN_FAILED;
			}
		} else {
			ret = GlobalVars.RETURN_SUCCESS;
		}

		return ret;

	}

	public static int sendTrafficMeasureToDEM(itransportEA.EATrafficMeasure[] tmList) {
		int ret = GlobalVars.RETURN_FAILED;
		EATrafficMeasure[] eaTmList = new EATrafficMeasure[tmList.length];

		for (int i = 0; i < tmList.length; i++) {
			EATrafficMeasure eaTm = new EATrafficMeasure();
			eaTm.linkId = DB_LinkID_EAEquip.getLinkID(tmList[i].equipID);

			eaTm.averageHeadway = tmList[i].averageHeadway;
			eaTm.averageOccupancy = tmList[i].averageOccupancy;
			eaTm.averageSpeed = tmList[i].averageSpeed;
			eaTm.classCount1 = tmList[i].classCount1;
			eaTm.classCount2 = tmList[i].classCount2;
			eaTm.classCount3 = tmList[i].classCount3;
			eaTm.classCount4 = tmList[i].classCount4;
			eaTm.classCount5 = tmList[i].classCount5;
			eaTm.detTime = tmList[i].detTime;
			eaTm.equipId = tmList[i].equipID;
			eaTm.laneId = tmList[i].laneID;
			eaTm.laneType = tmList[i].laneType;
			eaTm.measureType = tmList[i].measureType;
			eaTm.volume = tmList[i].volume;

			eaTmList[i] = eaTm;
		}

		if (GlobalVars.isPlatformMode()) {
			// in platform mode, send traffic measure to DEM
			if (CorbaClientDEM.OD_EA_Traffic_Measure(eaTmList)) {
				ret = GlobalVars.RETURN_SUCCESS;
			} else {
				ret = GlobalVars.RETURN_FAILED;
			}
		} else {
			// Under fall back mode, EMAS update to LINK_DATA table.
			// EA Traffic measure is supposed to update to which table?
			TrafficMeasureHandling.fuse(eaTmList);

			ret = GlobalVars.RETURN_SUCCESS;
		}

		return ret;
	}

	public static int processPGSCarparkInfo(CMSInfoData[] carparkInfoList) {
		EquipmentHandling.processCMSInfo(carparkInfoList);

		List<itransport.ea.CMSInfo> vtr = new ArrayList<itransport.ea.CMSInfo>();
		itransport.ea.CMSInfo[] infoList;
		for (CMSInfoData data : carparkInfoList) {
			itransport.ea.CMSInfo info = new itransport.ea.CMSInfo();
			info.avaiLots = data.avaiLots;
			info.capacity = data.capacity;
			info.cmsID = data.cmsID;
			info.detTime = data.detTime;

			vtr.add(info);
		}

		if (vtr.size() > 0) {
			infoList = vtr.toArray(new itransport.ea.CMSInfo[0]);
		} else {
			infoList = new itransport.ea.CMSInfo[0];
		}

		if (CorbaClientDEM.OD_CMS(infoList)) {
			return GlobalVars.RETURN_SUCCESS;
		} else
			return GlobalVars.RETURN_FAILED;
	}

	public static void processTechAlarm(Tech_Alarm_EA[] alarmList) {

		log.info("handleTechAlarm() Start, alarmList.length=" + alarmList.length);

		for (Tech_Alarm_EA alarm : alarmList) {
			log.info("handleTechAlarm() Start, Alarm ID=" + alarm.alarm_id);
			Tech_Alarm_EA_Item item = new Tech_Alarm_EA_Item(alarm);

			if (Short.parseShort(alarm.status) == Tech_Alarm_Base.EA_STATUS_RAISED) {
				log.info("handleTechAlarm() RAISED");
				TechAlarmHandling.handleNew(item);
			}
			if (Short.parseShort(alarm.status) == Tech_Alarm_Base.EA_STATUS_CLEARED || alarm.clearDate != 0) {
				log.info("handleTechAlarm() CLEARED");
				TechAlarmHandling.handleClearanceFromEA(item);
			}
			if (Short.parseShort(alarm.status) == Tech_Alarm_Base.EA_STATUS_ACKNOWLEDGED) {
				log.info("handleTechAlarm() ACKNOWLEDGED");
				TechAlarmHandling.handleEAAckAlarm(item);
			}

			log.info("handleTechAlarm() End, alarm.status=" + alarm.status);
		}

	}

	public static void processTrafficAlert(TrafficAlertData[] alertlist) {
		try {
			log.info("processTrafficAlert() START, alertlist=" + alertlist.length);
			Traffic_Alert_EA[] newAlertList;
			List<Traffic_Alert_EA> vtr = new ArrayList<Traffic_Alert_EA>();
			for (TrafficAlertData alert : alertlist) {
				Traffic_Alert_EA alert1 = new Traffic_Alert_EA();

				alert1.alertID = alert.alertID;
				alert1.equipID = alert.equipID;
				alert1.detTime = alert.detTime;
				alert1.incidentType = alert.incidentType;
				alert1.laneAffected = alert.laneAffected;

				vtr.add(alert1);

			}

			if (vtr.size() == 0) {
				newAlertList = new Traffic_Alert_EA[0];
			} else {
				newAlertList = vtr.toArray(new Traffic_Alert_EA[0]);
			}

			TrafficAlertHandling.initBufferFromEA(newAlertList);
			// tell IW to refresh alert
			CorbaEventChannel.alertListRefresh();
			log.info("processTrafficAlert() END");
		} catch (Exception e) {
			log.error(e);
		}
	}

}
