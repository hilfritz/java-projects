package itransport.oim.oie.corba.server;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Date;
import java.util.HashMap;
import java.util.Vector;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.PortableServer.POA;

import itransport.EMAS_VMS_Msg;
import itransport.Reading_Alarm_Fire;
import itransport.Reading_Alarm_PMCS;
import itransport.Tech_Alarm_EMAS;
import itransport.Traffic_Alert_EMAS;
import itransport.TravelTimeData;
import itransport.structAPCmd;
import itransport.oim.oie.alarm.InitAlarm;
import itransport.oim.oie.alarm.reading.ReadingAlarmHandling;
import itransport.oim.oie.alarm.reading.Reading_Alarm_Base;
import itransport.oim.oie.alarm.reading.Reading_Alarm_Fire_Item;
import itransport.oim.oie.alarm.reading.Reading_Alarm_PMCS_Item;
import itransport.oim.oie.alarm.tech.TechAlarmHandling;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.alarm.tech.Tech_Alarm_EMAS_Item;
import itransport.oim.oie.alert.InitAlert;
import itransport.oim.oie.alert.TrafficAlertHandling;
import itransport.oim.oie.alert.Traffic_Alert_EMAS_Item;
import itransport.oim.oie.ap.APHandling;
import itransport.oim.oie.ap.AP_Item;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.EMAS_OI_Interface;
import itransport.oim.oie.corba.EMAS_OI_InterfaceHelper;
import itransport.oim.oie.corba.EMAS_OI_InterfacePOA;
import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.db.his.DB_His_Emas_Pmcs_Rt_Attr;
import itransport.oim.oie.db.ope.DB_LinkID_EMASEquip;
import itransport.oim.oie.db.ope.DB_RTAttribute_Alarm;
import itransport.oim.oie.db.ope.DB_ZoneEquip;
import itransport.oim.oie.intf.emas.EMASEquipCtrlHandling;
import itransport.oim.oie.intf.emas.EMAS_AvalancheHandling;
import itransport.oim.oie.intf.emas.EMAS_PMCS_Measure_Buffer;
import itransport.oim.oie.intf.emas.EMAS_VMS_Handling;
import itransport.oim.oie.intf.emas.T3Handling;
import itransport.oim.oie.intf.emas.VideoHandling;
import itransport.oim.oie.ip.IPHandling;
import itransport.oim.oie.ip.IP_VMSMsg_Buffer;
import itransport.oim.oie.pmcs.PMCSMeasure;
import itransport.oim.oie.pmcs.PMCS_TrafficMeasure_Timer;
import itransport.oim.oie.pp.PPHandling;
import itransport.oim.oie.pp.PP_Item;
import itransport.oim.oie.rtattr.RTAttributeHandling;
import itransport.oim.oie.rtattr.RTAttribute_ClassID_Mapping;
import itransport.oim.oie.rtattr.RTAttribute_UpdateDB;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.Filter_Setting;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.TTDThresholdHandling;
import itransport.oim.oie.util.TrafficMeasureHandling;
import itransport.oim.oie.util.equipment.EquipmentClassifier;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.oim.oie.vms.VmsHandling;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Wrapper class of emas_oi CORBA server
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 * 
 *          History
 * 
 *          ID Date Remarks 18378 14 April 2015 Added status marking for
 *          fullgraphic equipment
 */

public class CorbaServerEMAS extends EMAS_OI_InterfacePOA {

	private static Logger log = Logger.getLogger(CorbaServerEMAS.class);

	private static ThreadPoolExecutor executor = (ThreadPoolExecutor) Executors.newFixedThreadPool(1);

	/**
	 * Call this function to initialize CORBA server for EMAS
	 * 
	 * @throws Exception
	 * @return boolean
	 */
	public static boolean init() throws Exception {
		POA my_poa = GlobalVars.getRootPOA();
		CorbaServerEMAS servant = new CorbaServerEMAS();

		byte[] ap_id = my_poa.activate_object(servant);
		EMAS_OI_Interface ap = EMAS_OI_InterfaceHelper.narrow(my_poa.id_to_reference(ap_id));

		// get naming context
		NamingContextExt rootContext = GlobalVars.getNamingContext();

		String fullName = Configs.getProjectContextName() + "/" + Configs.getOIContextName() + "/"
				+ Configs.getEMAS_OIInterfaceName();

		NameComponent[] ns_name = rootContext.to_name(fullName);
		GlobalVars.bindObject(rootContext, ns_name, ap);

		// activate servant
		my_poa.the_POAManager().activate();
		return true;
	}

	/**
	 * 
	 * @param eqtID
	 * @param attrType
	 * @param attrValue
	 * @param DetectDate
	 * @return
	 * 
	 *         Version 6.12 add Filter function to pass RT Event.
	 */

	@Override
	public int EO_RT_Attribute(java.lang.String[] eqtID, java.lang.String[] attrType, java.lang.String[] attrValue,
			long[] DetectDate) {
		// p40 Initial RT attributes (obtained during link initialisation)
		if (eqtID.length == 1) {
			log.info("EO_RT_Attribute() Start, eqtID=" + eqtID[0] + ", attrType=" + attrType[0] + ", attrValue="
					+ attrValue[0]);
		} else {
			log.info("EO_RT_Attribute() Start With Data Length=" + eqtID.length);

		}
		String class_id = "";
		boolean init = eqtID.length > 1 ? true : false;
		boolean passedFilter = true;
		boolean passedFilterEvent = true;

		Connection OPECon = null;
		Connection HISCon = null;
		int ret = 0;

		try {
			DB_His_Emas_Pmcs_Rt_Attr.insert_HIST_EMAS_PMCS_RT_ATTR(eqtID, attrType, attrValue, DetectDate);

			OPECon = DB_Connection.getOperationConnection(false);
			HISCon = DB_Connection.getHistoryConnection(false);

			HashMap<String, String> vmsMessageChangedEqtId = new HashMap<String, String>();
			for (int i = 0; i < eqtID.length; i++) {
				class_id = GlobalVars.getClassID(eqtID[i]);
				passedFilter = RTAttributeHandling.passFilter(class_id, attrType[i]);
				if (passedFilter) {
					ret = RT_Attribute_Batch(class_id, eqtID[i], attrType[i], attrValue[i], DetectDate[i], OPECon,
							HISCon, init, vmsMessageChangedEqtId);
					log.info("EO_RT_Attribute, Class ID=" + class_id + ", eqtID[i]=" + eqtID[i] + " attrType[i]="
							+ attrType[i] + ", attrValue[i]=" + attrValue[i] + ", DetectDate[i]=" + DetectDate[i]
							+ ". ret=" + ret);

				} else {
					log.info("EO_RT_Attribute, Class ID=" + class_id + ", Attr Type=" + attrType[i] + " Discarded");
				}

			} // for
			DB_Connection.commit(OPECon);
			DB_Connection.commit(HISCon);

			VmsHandling.handleEmasUpdate(vmsMessageChangedEqtId);
		} catch (SQLException e) {
			DB_Connection.rollback(OPECon);
			DB_Connection.rollback(HISCon);
			ErrorHandling.DBError(e);
		} catch (Exception ex) {
			log.error("Error in EO_RT_Attribute", ex);
		} finally {
			DB_Connection.setAutoCommit(OPECon, true);
			DB_Connection.setAutoCommit(HISCon, true);
			DB_Connection.close(OPECon);
			DB_Connection.close(HISCon);
		}

		log.info("EO_RT_Attribute() UpdateDB End");

		/* ver 6.30 - RT monitoring */
		/* ver 6.30 - RT monitoring */
		/*
		 * if (GlobalVars._VMS_MONITORING) { for (int i = 0; i < eqtID.length; i++) {
		 * String _eqt_id = eqtID[i]; String _class_id = GlobalVars.getClassID(_eqt_id);
		 * if (GlobalVars.isVMS(_class_id)) { // only monitoring EMAS vms equipment
		 * //RTAttributeMonitoring.delete(_eqt_id,attrType[0]);
		 * GlobalVars.rt_mon.delete(_eqt_id, attrType[0]); } } // end for }
		 */

		// when normal rt attribute comes (length of array==1), send equiptment
		// id through CorbaEventChannel to IW
		if (eqtID.length == 1 && ret == GlobalVars.RETURN_SUCCESS && passedFilter) {

			passedFilterEvent = RTAttributeHandling.passFilterEvent(class_id, attrType[0]);
			if (passedFilterEvent) {
				Integer match_no = RTAttribute_ClassID_Mapping.getClassNumber(class_id);
				if (match_no != null) {
					int no = match_no.intValue();
					if (no != 0 && no != 1 && no != 2) {
						CorbaEventChannel.RTAttibuteArrived(eqtID[0]);
						// next code commented May 28, 2004, Shao Jun said it
						// had been done by GIS (ZhangLi)
						// added May 26, 2004, Chen Gang, send event to IW (then
						// to GIS) to refresh
						// ventilation box if some ventilation section updated
						/*
						 * if (no == 60 && attrType[0].equals("stv")) { //ventilation level if
						 * (eqtID.equals("axtsf_ts02"))
						 * CorbaEventChannel.RTAttibuteArrived("axtbf_tb01"); else if
						 * (eqtID.equals("axtsf_ts05"))
						 * CorbaEventChannel.RTAttibuteArrived("axtbf_tb02"); else if
						 * (eqtID.equals("axtsf_ts09"))
						 * CorbaEventChannel.RTAttibuteArrived("axtbf_tb03"); else if
						 * (eqtID.equals("axtsf_ts13"))
						 * CorbaEventChannel.RTAttibuteArrived("axtbf_tb04"); }
						 */
						// end of added May 26, 2004
						// end of next code commented May 28, 2004
						// ////////////////////////////////////////////////////////////////
					}
				}

			} else {
				log.info("EO_RT_Attribute, Class ID=" + class_id + ", Attr Type=" + attrType[0] + " Event Discarded");
			}

		}
		log.info("EO_RT_Attribute() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	private int RT_Attribute_Batch(String class_id, java.lang.String equipID, java.lang.String attrType,
			java.lang.String attrValue, long DetectDate, Connection OPECon, Connection HISCon, boolean init,
			HashMap<String, String> vmsMessageChangedEqtId) {
		// log.info("CorbaServerEMAS.RT_Attribute_Batch() Start");
		if (attrType.startsWith("ds")) {
			byte zone_id = DB_ZoneEquip.getZoneID(equipID);
			if (!Filter_Setting.passFilter(class_id, equipID, zone_id, attrType)) {
				log.info("RT_Attribute_Batch(), RT Attribute Filtered, class_id=" + class_id + ", equipID=" + equipID
						+ ", zone_id=" + zone_id + ", attrType=" + attrType);
				return GlobalVars.RETURN_SUCCESS;
			}
		}

		if (GlobalVars.isPlatformMode()) {
			// Feb. 12, 2004. TTD threshold alarm handled only on platform
			if (class_id.equals("ttd") && attrType.equals("sst")) { // special
																	// handling
																	// for sst
				// if this rt attribute contains a ttd threshold alarm
				if (TTDThresholdHandling.handleTTDThresholdAlarm(equipID, attrType, attrValue, DetectDate)) {
					// log.info("CorbaServerEMAS.RT_Attribute_Batch() End");
					// Modified Jul. 20, 2005. Chen Gang, do not return event if
					// there is a threshold alarm
					// return GlobalVars.RETURN_SUCCESS;
					// Jul. 20, 2005. End
				}
			}
		}

		// otherwise tread as normal rt attribute
		int ret = RTAttributeHandling.process_RTAttibute_Batch(class_id, equipID, attrType, attrValue, DetectDate,
				OPECon, HISCon, init, vmsMessageChangedEqtId);
		// log.info("CorbaServerEMAS.RT_Attribute_Batch() End");

		// ////////// Yang xiaobo, to generate dummy fire alarm for stf RT 1
		if (class_id.equals("fir") && attrType.equals("stf") && attrValue.equals("1")) {

			log.info("RT_Attribute_Batch(), System generate dummy fire alarm Start " + equipID);
			Reading_Alarm_Fire alarm_data = new Reading_Alarm_Fire("", DetectDate, 0, 0, "", equipID, attrType, "", "",
					"Fire alarm", (byte) 0, "", 0L, (byte) 0, "", "", "", "", "", 0L, "", false,
					(short) Reading_Alarm_Base.TYPE_FIRE_ALARM);/*
																 * ver 6.26 - MJR94 - new "Caller_Origin" field
																 */

			Reading_Alarm_Fire_Item alarm = new Reading_Alarm_Fire_Item(alarm_data);
			ReadingAlarmHandling.handleNew(alarm);
			log.info("RT_Attribute_Batch(), System generate dummy fire alarm End " + equipID);

		}
		// /////////////////////////////////////////////

		return ret;
	}

	@Override
	public int EO_Ping() {
		// do nothing here
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * Modified by Yang xiaobo 01/05/2006 Set EmasEquipDown as an Option set Emas
	 * Equip Down when detect EMAS down.
	 * 
	 * @return
	 */

	@Override
	public int EO_EMASLinkDown() {
		log.warn("EO_EMASLinkDown()");
		return SystemStatusHandling.EMAS_Linkdown(true);
	}

	@Override
	public int EO_EMASLinkUp(int duration) {
		log.info("EO_EMASLinkup(), duration=" + duration);
		// if duration==0, then the link with emas is first time set up
		// p40, Initial RT attributes (obtained during link initialisation)
		return SystemStatusHandling.EMAS_Linkup();
	}

	@Override
	public int EO_RT_Attribute_End() {
		// when emas send rt attribute ended, emas interface will call this
		// function
		log.info("EO_RT_Attribute_End() Start");
		SystemStatusHandling.EMAS_Linkup();

		// update EMAS technical alarms inside Technical_Alarm_Buffer
		// Once the EMAS link is established, OI engine will
		// get EMAS technical alarms to update Technical_Alarm_Buffe,
		// Reading alarm buffer and Traffic alert buffer

		log.info("EO_RT_Attribute_End(), Get EMAS Alarm From EMAS2");
		if (InitAlarm.iniEMASAlarmFromEMAS2()) {
			InitAlarm.setNeedInitEMASAlarm(false);
		} else {
			InitAlarm.setNeedInitEMASAlarm(true);
		}
		log.info("EO_RT_Attribute_End(), Get EMAS Alert From EMAS2");
		if (InitAlert.initFromEMAS2()) {
			InitAlert.setNeedInitEMASAlert(false);
		} else {
			InitAlert.setNeedInitEMASAlert(true);

			// added Oct. 18, 2004--CG, To read missed PMCS and Traffic Measure
			// while link down (or OIE down)
			// only for platform
		}
		if (GlobalVars.isPlatformMode()) {
			log.info("EO_RT_Attribute_End(), Read PMCS From EMAS2");
			if (GlobalVars.RETURN_SUCCESS == PMCSMeasure.readPMCSFromEMAS2()) {
				log.info("EO_RT_Attribute_End(), Read PMCS Success");
			} else {
				log.warn("EO_RT_Attribute_End(), Read PMCS Failed");
			}

			// log.info("EO_RT_Attribute_End(), To Read Taffic Measure From EMAS2");

			// //////////////// Obsolete version 6.11
			// ///////////////////////////
			/*
			 * if (GlobalVars.RETURN_SUCCESS ==
			 * TrafficMeasure_GapFiller.readTrafficMeasureFromEMAS2()) {
			 * log.debug("EO_RT_Attribute_End(), Read Traffic Measure Success"); } else {
			 * log.warn("EO_RT_Attribute_End(), Read TrafficMeasure Failed"); }
			 */
			// ////////////////////////////////////////////////////

		}
		// added Oct. 18, 2004--end

		// send default avalanche filtering if need
		if (!EMAS_AvalancheHandling.hasSentDefaultToEMAS()) {
			EMAS_AvalancheHandling.sendDefaultToEMAS();
		}

		// if we are now in platform mode and previous mode=fallback
		// T3 init in FCM->PCM, but only for one time (if emas interface
		// down/up, the end of attribute
		// will come again, but t3 handling won't do twice.
		if (GlobalVars.isPlatformMode() && GlobalVars.getPreviousRunningMode() == GlobalVars.MODE_FALLBACK) {
			if (Configs.getT3Length() < 0) {
				T3Handling.init();
			}
		}
		// tell IW rt attribute end so gis should refresh itself (because so
		// many RT attributes come
		// GIS is unable to refresh to frequently for each individul event.
		CorbaEventChannel.sendRefreshGIS();
		log.info("EO_RT_Attribute_End() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int EO_Traffic_Alert(long DetectDate, java.lang.String EquipmentId, java.lang.String TrafficAlertCode,
			java.lang.String Description) {
		log.info("EO_Traffic_Alert() Start, DetectDate=" + new Date(DetectDate) + ", EquipmentId=" + EquipmentId
				+ ", TrafficAlertCode=" + TrafficAlertCode + ", Description=" + Description);
		int ret;
		try {
			Traffic_Alert_EMAS alert_data = new Traffic_Alert_EMAS("", "", DetectDate, (byte) 0, 0, EquipmentId,
					TrafficAlertCode, "", Description, ' ', "", 0f); // km_mark
			Traffic_Alert_EMAS_Item alert = new Traffic_Alert_EMAS_Item(alert_data);
			ret = TrafficAlertHandling.handleNew(alert);
		} catch (Exception ex) {
			log.error("Error in EO_Traffic_Alert", ex);
			ret = GlobalVars.RETURN_FAILED;
		}
		log.info("EO_Traffic_Alert() End, ret=" + ret);
		return ret;
	}

	@Override
	public int EO_Technical_Alarm(long DetectDate, java.lang.String EquipmentId, java.lang.String AlarmCode,
			java.lang.String FreeText) {
		log.info("EO_Technical_Alarm() Start, DetectDate=" + new Date(DetectDate) + ", EquipmentId=" + EquipmentId
				+ ", AlarmCode=" + AlarmCode + ", FreeText=" + FreeText);
		String class_id = GlobalVars.getClassID(EquipmentId);
		if (class_id.equals("lus")) {
			// save alarmCode to table gis_tun_lus_attr
			String sql = "UPDATE gisdbo.gis_tun_lus_attr SET " + AlarmCode + " =? WHERE EQT_ID=?";
			DB_RTAttribute_Alarm.updateTable(sql, 1, EquipmentId);
		} else if (class_id.equals("vtr")) {
			// save alarmcode to table gis_fels_traffic_attr
			String sql = "UPDATE gisdbo.gis_fels_traffic_attr SET " + AlarmCode + " =? WHERE EQT_ID=?";
			DB_RTAttribute_Alarm.updateTable(sql, 1, EquipmentId);
		} else if (class_id.equals("det")) {
			// save alarmcode to table gis_fels_traffic_attr
			String sql = "UPDATE gisdbo.gis_fels_traffic_attr SET " + AlarmCode + " =? WHERE EQT_ID=?";
			DB_RTAttribute_Alarm.updateTable(sql, 1, EquipmentId);
		}

		// else if (class_id.equals("fir")) {
		// save alarmcode to table gis_pmcs_fire_area
		// String sql =
		// "UPDATE gisdbo.gis_pmcs_fire_area SET fire_alarm =? WHERE EQT_ID=?";
		// DB_RTAttribute_Alarm.updateTable(sql, 1, EquipmentId);
		// }
		// Yang xiaobo annotated ,duo to rules changed April 2006

		if (Reading_Alarm_Base.isPMCSReadingAlarm(class_id, AlarmCode)) {
			// got a reading alarm
			Reading_Alarm_PMCS alarm_data = new Reading_Alarm_PMCS("", DetectDate, 0, 0, "", EquipmentId, AlarmCode,
					FreeText, "", "", (byte) 0, "", 0L, (byte) 0, "", "", "", "", "", 0L, "", false,
					(short) Tech_Alarm_Base.UMH_ORIGIN_EMAS);/*
																 * ver 6.26 - MJR94 - new "Caller_Origin" field
																 */
			Reading_Alarm_PMCS_Item alarm = new Reading_Alarm_PMCS_Item(alarm_data);
			int ret = ReadingAlarmHandling.handleNew(alarm);
			log.info("EO_Technical_Alarm() End");
			return ret;
		} else if (Reading_Alarm_Base.isFireReadingAlarm(class_id, AlarmCode)) {
			// got a fire alarm
			Reading_Alarm_Fire alarm_data = new Reading_Alarm_Fire("", DetectDate, 0, 0, "", EquipmentId, AlarmCode,
					FreeText, "", "", (byte) 0, "", 0L, (byte) 0, "", "", "", "", "", 0L, "", false,
					(short) Tech_Alarm_Base.UMH_ORIGIN_EMAS);/*
																 * ver 6.26 - MJR94 - new "Caller_Origin" field
																 */

			Reading_Alarm_Fire_Item alarm = new Reading_Alarm_Fire_Item(alarm_data);
			int ret = ReadingAlarmHandling.handleNew(alarm);
			log.info("EO_Technical_Alarm() End");
			return ret;
		}
		// important modify, no more EMAS Equipment Alarm any more, all alarms
		// from EMAS
		// are EMAS Alarm
		/* ver 6.26 - MJR94 - new "Caller_Origin" field EMAS origin -> (short)0 */
		else if (AlarmCode.startsWith("ds") || AlarmCode.equals("ope")) {
			// got a rt attribute defect

			Tech_Alarm_EMAS alarm_data = new Tech_Alarm_EMAS("", "", (byte) 0, DetectDate, 0L, 0L, "", EquipmentId,
					AlarmCode, FreeText, "", "N", 0L, // desc
					(byte) 0, class_id, "", "", "", "", 0, "", false // cso_name
					, (short) Tech_Alarm_Base.UMH_ORIGIN_EMAS); /*
																 * ver 6.26 - MJR94 - new "Caller_Origin" field
																 */

			Tech_Alarm_EMAS_Item alarm = new Tech_Alarm_EMAS_Item(alarm_data);
			int ret = TechAlarmHandling.handleNew(alarm);
			log.info("EO_Technical_Alarm() End");
			return ret;
		} else {
			// got a defect
			Tech_Alarm_EMAS alarm_data = new Tech_Alarm_EMAS("", "", (byte) 0, DetectDate, 0L, 0L, "", EquipmentId,
					AlarmCode, FreeText, "", "N", 0L, // description
					(byte) 0, class_id, "", "", "", "", 0, "", false,
					(short) Tech_Alarm_Base.UMH_ORIGIN_EMAS); /*
																 * ver 6.26 - MJR94 - new "Caller_Origin" field
																 */

			Tech_Alarm_EMAS_Item alarm = new Tech_Alarm_EMAS_Item(alarm_data);
			int ret = TechAlarmHandling.handleNew(alarm);
			log.info("EO_Technical_Alarm() End");
			return ret;
		}
	}

	@Override
	public int EO_Remote_Control_FELS_ACK(java.lang.String cmd_id, int ack_code) {
		log.info("EO_Remote_Control_FELS_ACK(), cmd_id=" + cmd_id + ", ack_code=" + ack_code);
		executor.submit(new FELS_Ack_HandlingThread(cmd_id, ack_code));
		return GlobalVars.RETURN_SUCCESS;
	}

	private class FELS_Ack_HandlingThread implements Runnable {
		private String _cmd_id;
		private int _ack_code;
		private Logger log = Logger.getLogger(FELS_Ack_HandlingThread.class);

		public FELS_Ack_HandlingThread(java.lang.String cmd_id, int ack_code) {
			this._cmd_id = cmd_id;
			this._ack_code = ack_code;
		}

		@Override
		public void run() {
			try {
				log.info("FELS_Ack_HandlingThread Start");
				int ret;
				if (EMASEquipCtrlHandling.isEMASRemoteControl(_cmd_id)) { // an ack for a
																			// remote
																			// control
					ret = EMASEquipCtrlHandling.handleFELSAck(_cmd_id, _ack_code);
				} else if (PPHandling.isPPCommand(_cmd_id)) {
					ret = PPHandling.handleFELSAck(_cmd_id, _ack_code); // an ack for a
																		// cmd in a PP
				} else if (IPHandling.isIPCommand(_cmd_id)) {
					ret = IPHandling.handleFELSAck(_cmd_id, _ack_code); // an ack for a
																		// cmd in an IP
				} else if (APHandling.isAPCommand(_cmd_id)) {
					ret = APHandling.handleFELSAck(_cmd_id, _ack_code); // an ack for a
																		// cmd in an AP
				} else if (T3Handling.isT3CMD(_cmd_id)) {
					T3Handling.handleFELSAck(_cmd_id, _ack_code); // ack for a T3 cmd,
																	// just remove the cmd
																	// id and do nothing els
					ret = GlobalVars.RETURN_SUCCESS;
				} else if (VideoHandling.isCameraControl(_cmd_id)) {
					VideoHandling.handleCamFELSAck(_cmd_id, _ack_code);
					ret = GlobalVars.RETURN_SUCCESS;
				} else if (VideoHandling.isMonitorControl(_cmd_id)) {
					VideoHandling.handleMonFELSAck(_cmd_id, _ack_code);
					ret = GlobalVars.RETURN_SUCCESS;
				} else {
					log.warn("Command ID not Found in Buffer, Command ID=" + _cmd_id);
					ret = GlobalVars.RETURN_FAILED;
				}
				log.info("FELS_Ack_HandlingThread End, ret=" + ret + ".");
			} catch (Exception e) {
				log.error("Error when handling FELS ACK. ", e);
			}
		}
	}

	@Override
	public int EO_Remote_Control_CCS_ACK(java.lang.String cmd_id, int ack_code) {
		log.info("EO_Remote_Control_CCS_ACK() Start, cmd_id=" + cmd_id + ", ack_code=" + ack_code);
		int ret;
		if (EMASEquipCtrlHandling.isEMASRemoteControl(cmd_id)) { // ack for a
																	// remote
																	// control
			ret = EMASEquipCtrlHandling.handleCCSAck(cmd_id, ack_code);
		} else if (PPHandling.isPPCommand(cmd_id)) { // ack for a cmd as part of
														// a PP
			ret = PPHandling.handleCCSAck(cmd_id, ack_code);
		} else if (IPHandling.isIPCommand(cmd_id)) { // ack for a cmd as part of
														// an IP
			ret = IPHandling.handleCCSAck(cmd_id, ack_code);
		} else if (APHandling.isAPCommand(cmd_id)) {
			ret = APHandling.handleCCSAck(cmd_id, ack_code); // an ack for a cmd
																// in an AP
		} else if (T3Handling.isT3CMD(cmd_id)) {
			T3Handling.handleCCSAck(cmd_id, ack_code);
			ret = GlobalVars.RETURN_SUCCESS; // ack for a T3 cmd, do nothing
		} else if (VideoHandling.isCameraControl(cmd_id)) {
			VideoHandling.handleCamCCSAck(cmd_id, ack_code);
			ret = GlobalVars.RETURN_SUCCESS;
		} else if (VideoHandling.isMonitorControl(cmd_id)) {
			VideoHandling.handleMonCCSAck(cmd_id, ack_code);
			ret = GlobalVars.RETURN_SUCCESS;
		} else {
			log.warn("Command ID not Found in Buffer, Command ID=" + cmd_id);
			ret = GlobalVars.RETURN_FAILED;
		}
		log.info("EO_Remote_Control_CCS_ACK() End");
		return ret;
	}

	@Override
	public int EO_Traffic_Measure(String FELSCode, itransport.EMASTrafficMeasure[] tm) {
		log.info("EO_Traffic_Measure() Start, FELSCode=" + FELSCode + ", Data Len=" + tm.length);

		int ret;
		PMCS_TrafficMeasure_Timer.reset();
		// first we need to map EquipID to LinkID for each measure
		for (int i = 0; i < tm.length; i++) {
			// Occupancy should be transferred (devided by 10, according to
			// DunYun) before send to DEM
			tm[i].AverageOccupancyRate /= 10;
			tm[i].LinkId = DB_LinkID_EMASEquip.getLinkID(tm[i].countingStation);
		}

		if (GlobalVars.isPlatformMode()) {
			// in paltform mode, send traffic measure to DEM
			if (CorbaClientDEM.OD_EMAS_Traffic_Measure(tm)) {
				ret = GlobalVars.RETURN_SUCCESS;
			} else {
				ret = GlobalVars.RETURN_FAILED;
			}
		} else {
			TrafficMeasureHandling.fuse(tm);
			ret = GlobalVars.RETURN_SUCCESS;
		}
		log.info("EO_Traffic_Measure() End");
		return ret;
	}

	@Override
	public int EO_PMCS_Measure(long[] DetectDate, java.lang.String[] eqtID, long[] measureCode, float[] Measure,
			boolean saveToHisDB) {
		if (eqtID.length == 1) {
			log.info("EO_PMCS_Measure() Start, eqtID=" + eqtID[0] + ", measureCode=" + measureCode[0] + ", Measure="
					+ Measure[0]);
		} else {
			log.info("EO_PMCS_Measure() Start With Data Length=" + eqtID.length);

		}
		PMCS_TrafficMeasure_Timer.reset();
		int ret;

		log.info("EO_PMCS_Measure() UpdateDB");
		Connection conn = null;
		try {
			DB_His_Emas_Pmcs_Rt_Attr.handlePmcsMeasure(DetectDate, eqtID, Measure);

			conn = DB_Connection.getOperationConnection(false);
			for (int i = 0; i < eqtID.length; i++) {
				PMCSMeasure.process_PMCSMeasure(conn, DetectDate[i], eqtID[i], (int) measureCode[i], Measure[i]);

			} // for
			DB_Connection.commit(conn);
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
		log.info("EO_PMCS_Measure() UpdateDB End");

		// Mar. 19, 2004. PMCS is so frequent that GIS cannot refresh in time,
		// so here do not send
		// Mar. 26, 2004. Still send PMCS to GIS
		// in normal state (array length==1), after save to db, notify iw so GIS
		// can read it
		if (eqtID.length == 1) {
			EMAS_PMCS_Measure_Buffer.add(eqtID[0]);
		}

		if (GlobalVars.isPlatformMode() && eqtID.length == 1 && saveToHisDB) {
			log.info("EO_PMCS_Measure() Sava To HisDB");
			try {
				ret = PMCSMeasure.saveToHisDB(DetectDate[0], eqtID[0], measureCode[0], Measure[0]);
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
				ret = GlobalVars.RETURN_FAILED;
			}
		} else { // in fallback mode, not save to his db
			ret = GlobalVars.RETURN_SUCCESS;

		}
		log.info("EO_PMCS_Measure() End");
		return ret;
	}

	@Deprecated
	public int EO_TTD_Threshold_Alarm(java.lang.String EquipmentId, java.lang.String Destination, int TravelTime,
			int ThresholdTime) {
		// NOTE: this method will be never used becuse this alarm is
		// passed by function EO_Technical_Alarm()
		throw new java.lang.UnsupportedOperationException(
				"Method EO_TTD_Threshold_Alarm() should NOT be called becuse this alarm now sent by function EO_Technical_Alarm().");
	}

	@Override
	public int EO_Avalanche_Filtering_ACK(java.lang.String CommandIdentifier, int AcknowledgementCode) {
		log.info("EO_Avalanche_Filtering_ACK() Start, CommandIdentifier=" + CommandIdentifier + ", AcknowledgementCode="
				+ AcknowledgementCode);
		int ret = EMAS_AvalancheHandling.handleAvalancheAck(CommandIdentifier, AcknowledgementCode);
		log.info("EO_Avalanche_Filtering_ACK() End, ret=" + ret);
		return ret;
	}

	@Override
	public int EO_CLAID_Control_ACK(java.lang.String CommandIdentifier, int AcknowledgementCode) {
		log.info("EO_CLAID_Control_ACK() Start, CommandIdentifier=" + CommandIdentifier + ", AcknowledgementCode="
				+ AcknowledgementCode);
		int ret = EMASEquipCtrlHandling.handleCLAIDAck(CommandIdentifier, AcknowledgementCode);
		log.info("EO_CLAID_Control_ACK() End, ret=" + ret);
		return ret;
	}

	@Override
	public int EO_AP_Start(int elsID, int apID, short numControl, short numFax, short numPaging, short numPhone) {
		log.info("EO_AP_Start(), elsID=" + elsID + ", apID=" + apID + ", numControl=" + numControl + ", numFax="
				+ numFax + ", numPaging=" + numPaging + ", numPhone" + numPhone);
		APHandling.AP_Start(elsID, apID, numControl, numFax, numPaging, numPhone);
		int ret = GlobalVars.RETURN_SUCCESS;
		return ret;
	}

	@Override
	public int EO_AP_Fax_Msg(int elsID, int apID, String requestID, String firstName, String lastName, String groupName,
			String faxNumber) {
		log.info("EO_AP_Fax_Msg(), elsID=" + elsID + ", apID=" + apID + ", requestID=" + requestID + ", firstName="
				+ firstName + ", lastName=" + lastName + ", groupName" + groupName + ", faxNumber" + faxNumber);
		structAPCmd cmd = new structAPCmd();
		cmd.cmd_parameter_list = ""; // firstName + "," +lastName + ","
										// +groupName + "," +faxNumber;
		cmd.eqt_ctrl_type = AP_Item.CMD_TYPE_FAX;
		cmd.cmd_status = "";
		cmd.eqt_ope_status = "";
		cmd.eqt_site_id = "";
		cmd.eqt_tagging_status = "";
		cmd.sys_id = PP_Item.CMD_TYPE_EMAS; // .CMD_TYPE_IT;
		cmd.req_id = requestID;

		APHandling.AP_Msg_Fax(elsID, apID, cmd);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int EO_AP_Pager_Msg(int elsID, int apID, String requestID, String firstName, String lastName,
			String pagerNumber, String pagerMsg) {
		log.info("EO_AP_Pager_Msg(), elsID=" + elsID + ", apID=" + apID + ", requestID=" + requestID + ", firstName="
				+ firstName + ", lastName=" + lastName + ", pagerNumber" + pagerNumber + ", pagerMsg" + pagerMsg);
		structAPCmd cmd = new structAPCmd();
		cmd.cmd_parameter_list = ""; // firstName+"," +lastName+","
										// +pagerNumber+"," +pagerMsg;
		cmd.eqt_ctrl_type = AP_Item.CMD_TYPE_PAGE;
		cmd.cmd_status = "";
		cmd.eqt_ope_status = "";
		cmd.eqt_site_id = "";
		cmd.eqt_tagging_status = "";
		cmd.sys_id = PP_Item.CMD_TYPE_EMAS; // CMD_TYPE_IT;
		cmd.req_id = requestID;

		APHandling.AP_Msg_Page(elsID, apID, cmd);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int EO_AP_Phone_Msg(int elsID, int apID, String requestID, String firstName, String lastName,
			String phoneNumbers, String groupName) {
		log.info("EO_AP_Phone_Msg(), elsID=" + elsID + ", apID=" + apID + ", requestID=" + requestID + ", firstName="
				+ firstName + ", lastName=" + lastName + ", phoneNumbers" + phoneNumbers + ", groupName" + groupName);
		structAPCmd cmd = new structAPCmd();
		cmd.cmd_parameter_list = ""; // firstName + "," + lastName + "," +
										// groupName + "," + phoneNumbers;
		cmd.eqt_ctrl_type = AP_Item.CMD_TYPE_PHONE;
		cmd.cmd_status = "";
		cmd.eqt_ope_status = "";
		cmd.eqt_site_id = "";
		cmd.eqt_tagging_status = "";
		cmd.sys_id = PP_Item.CMD_TYPE_EMAS; // CMD_TYPE_IT;
		cmd.req_id = requestID;

		APHandling.AP_Msg_Phone(elsID, apID, cmd);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int EO_AP_Ctrl_Msg(int elsID, int apID, String requestID, String equipInst, String attr, String value) {
		log.info("EO_AP_Ctrl_Msg(), elsID=" + elsID + ", apID=" + apID + ", requestID=" + requestID + ", equipInst="
				+ equipInst + ", attr=" + attr + ", value" + value);
		structAPCmd cmd = new structAPCmd();
		if (equipInst.equals(AP_Item.CMD_TYPE_DELAY) && attr.equals("cdd")) { // delay
																				// cmd
			cmd.sys_id = PP_Item.CMD_TYPE_DELAY;
			cmd.eqt_ctrl_type = "";
			cmd.eqt_site_id = "";
			cmd.cmd_parameter_list = value;

			cmd.eqt_ope_status = "";
			cmd.eqt_tagging_status = "";
			cmd.cmd_status = "";
		} else {
			cmd.sys_id = PP_Item.CMD_TYPE_EMAS;
			cmd.eqt_ctrl_type = attr;
			cmd.eqt_site_id = equipInst;
			cmd.cmd_parameter_list = value;
		}
		cmd.req_id = requestID;

		APHandling.AP_Msg_Ctrl(elsID, apID, cmd);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int EO_AP_End(int elsID, int apID) {
		log.info("EO_AP_End(), ELS ID=" + elsID + ", AP ID=" + apID);
		APHandling.AP_End(elsID, apID);
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int EO_TravelTime_Update(TravelTimeData[] ttList) {

		Vector<itransportEA.TravelTimeData> vtr = new Vector<itransportEA.TravelTimeData>();
		itransportEA.TravelTimeData[] sendList;

		for (TravelTimeData data : ttList) {
			itransportEA.TravelTimeData _data = new itransportEA.TravelTimeData();
			_data.confidenceLevel = data.confidenceLevel;
			_data.measureType = 2;
			_data.ODID = data.ODID;
			_data.timeStamp = data.timeStamp;
			if (data.travelTime == 0) {
				_data.travelTime = -99;
			} else {
				_data.travelTime = data.travelTime;
			}
			vtr.add(_data);
		}

		if (vtr.size() > 0) {
			sendList = vtr.toArray(new itransportEA.TravelTimeData[0]);
		} else {
			sendList = new itransportEA.TravelTimeData[0];
		}

		return CorbaClientEA.OI_EA_TravelTime_Update(sendList);

	}

	@Override
	public int EO_Vms_Update(long[] DetectDates, String[] EquipmentIds, String[] AttributeTypes,
			EMAS_VMS_Msg[] vmsMsgs) {
		log.info("EO_Vms_Update Start, size=" + DetectDates.length);

		int result = GlobalVars.RETURN_SUCCESS;
		for (int i = 0; i < DetectDates.length; i++) {
			if (EquipmentClassifier.isEMASFullGraphicEquipment(GlobalVars.getClassID(EquipmentIds[i]))) {
				int ret = EMAS_VMS_Handling.updateVms(EquipmentIds[i], vmsMsgs[i]);

				if (ret == GlobalVars.RETURN_FAILED) {
					result = GlobalVars.RETURN_FAILED;
				} else {
					IP_VMSMsg_Buffer.setEmasFgVms(EquipmentIds[i], vmsMsgs[i]);
					VmsHandling.handleEmasFgVmsUpdate(DetectDates[i], EquipmentIds[i], vmsMsgs[i].pages);
					CorbaEventChannel
							.sendEmasVmsUpdate(EMAS_VMS_Handling.populateVmsDetail(EquipmentIds[i], vmsMsgs[i]));

					// 18378: Added for the equipment status to be updated
					RTAttribute_UpdateDB.processOne(EquipmentIds[i], "ope", "2", DetectDates[i], 110);

				}
			} else {
				result = GlobalVars.RETURN_FAILED;
			}
		}

		log.info("EO_Vms_Update Start: ret=" + result);
		return result;
	}

}
