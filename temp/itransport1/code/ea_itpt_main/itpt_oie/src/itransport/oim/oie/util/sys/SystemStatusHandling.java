package itransport.oim.oie.util.sys;

import java.io.FileWriter;
import java.sql.SQLException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.Interface_Status;
import itransport.oim.oie.alarm.reading.ReadingAlarmHandling;
import itransport.oim.oie.alarm.tech.TechAlarmHandling;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientUMH;
import itransport.oim.oie.db.ope.DB_Health_Status;
import itransport.oim.oie.db.ope.umh.DB_UMH_Send_Status;
import itransport.oim.oie.intf.ea.EALinkRecoveryHandling;
import itransport.oim.oie.intf.kpe.KPEEqtHandling;
import itransport.oim.oie.intf.umh.UMHLinkStatusHandling;
import itransport.oim.oie.intf.umh.UMHSendHandling;
import itransport.oim.oie.ip.IPHandling;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The centre point to handle system status in OIE. If the status
 * of a given system ID changed, it will update the status into both buffer and
 * database, and do required business logic if any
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
 */

public class SystemStatusHandling {
	private static Logger log = Logger.getLogger(SystemStatusHandling.class);
	private static Map<String, Interface_Status> _send_ext_link = new HashMap<String, Interface_Status>();
	private static System_Status_Buffer _status_buffer = null;

	public static void init() {
		_status_buffer = new System_Status_Buffer();
		try {
			if (GlobalVars.isPlatformMode()) {
				Interface_Status[] status = DB_UMH_Send_Status.getAll();
				for (int i = 0; i < status.length; i++) {
					_send_ext_link.put(status[i].system_id, status[i]);
				}
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public static void informIWSystemStatus() {
		_status_buffer.informIWSystemStatus();
	}

	public static short getStatus(String conn_id) {
		return _status_buffer.getStatus(conn_id);
	}

	public static boolean isUMHStatusGood() {
		return _status_buffer.isUMHStatusGood();
	}

	public static boolean isEMASStatusGood() {
		return _status_buffer.isEMASStatusGood();
	}

	public static boolean isEAStatusGood() {
		return _status_buffer.isEAStatusGood();
	}

	public static boolean isEAInterfaceStatusGood() {
		return _status_buffer.isStatusGood(System_ID.EA_INTERFACE);
	}

	public static boolean isTFELSStatusGood() {
		// Good if at least 1 of the 3 Hardware links is up
		// And software link is up
		return (((_status_buffer.isStatusGood("tfels1") || _status_buffer.isStatusGood("tfels2")
				|| _status_buffer.isStatusGood("tfels3")) && _status_buffer.isStatusGood("tfelapp")));
	}

	public static boolean isPGSStatusGood() {
		// Good if at least one of the 2 hardware links is up
		// And the software link is up
		return ((_status_buffer.isStatusGood("pgslk1") || _status_buffer.isStatusGood("pgslk2"))
				&& _status_buffer.isStatusGood("ccssw"));
	}

	public static boolean isRCSStatusGood() {
		// Good if at least one of the 2 hardware links is up
		// And the software link is up
		return ((_status_buffer.isStatusGood("rcs1") || _status_buffer.isStatusGood("rcs2"))
				&& _status_buffer.isStatusGood("reif"));
	}

	public static boolean isGlideStatusGood() {
		return _status_buffer.isGlideStatusGood();
	}

	public static boolean isDEMStatusGood() {
		return _status_buffer.isDEMStatusGood();
	}

	public static boolean statusChangedToBad(String system_id, String msg) {
		return _status_buffer.statusChangedToBad(system_id, msg);
	}

	public static boolean statusChangedToGood(String system_id, String msg) {
		return _status_buffer.statusChangedToGood(system_id, msg);
	}

	public static void EMASInterfaceReady() {
		log.info("EMAS Interface1 Corba Ready");
		String system_id = System_ID.EMAS_INTERFACE1;
		if (_status_buffer.statusChangedToGood(system_id, "EMAS Interface1 Corba Ready")) {
			_status_buffer.informDEM(system_id, true);
			UMHLinkStatusHandling.EMASInterfaceReady();
		}
	}

	public static void EMASInterfaceError(String msg) {
		log.warn("EMAS Interface1 Corba Error: " + msg);
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		String system_id = System_ID.EMAS_INTERFACE1;
		if (_status_buffer.statusChangedToBad(system_id, "EMAS Interface1 Corba Error " + msg)) {
			_status_buffer.informDEM(system_id, false);
			UMHLinkStatusHandling.EMASInterfaceError();
		}

		system_id = System_ID.EMAS;
		if (_status_buffer.statusChangedToBad(system_id, "EMAS Supposed Down Due To EMAS Interface1 Corba Error")) {
			_status_buffer.informDEM(system_id, false);
			UMHLinkStatusHandling.EMASError();
		}
	}

	public static void EMASInterface2Ready() {
		String system_id = System_ID.EMAS_INTERFACE2;
		if (_status_buffer.statusChangedToGood(system_id, "EMAS Interface2 Corba Ready")) {
			_status_buffer.informDEM(system_id, true);
			UMHLinkStatusHandling.EmasInterface2Ready();
		}
	}

	public static void EMASInterface2Error(String msg) {
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		String system_id = System_ID.EMAS_INTERFACE2;
		if (_status_buffer.statusChangedToBad(system_id, "EMAS Interface2 Corba Error " + msg)) {
			_status_buffer.informDEM(system_id, false);
			UMHLinkStatusHandling.EmasInterface2Error();
		}
	}

	/**
	 * Modified by Yang xiaobo 01/05/2006 Set EmasEquipDown as an Options
	 * 
	 * @return
	 */

	public static int EMAS_Linkdown(boolean bSetEquipDown) {
		String system_id = System_ID.EMAS;

		log.warn("SystemStatusHandling.EMAS_Linkdown(" + bSetEquipDown + ")");
		if (_status_buffer.statusChangedToBad(system_id, "EMAS Link Down")) {
			// tell dem EMAS link is down
			_status_buffer.informDEM(system_id, false);
			UMHLinkStatusHandling.EMASError();
			// to set all emas equipment down when emas link down
			if (bSetEquipDown)
				DB_Health_Status.setEMASEquipDown();

			KPEEqtHandling.EMASLinkdown();
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int EMAS_Linkup() {
		String system_id = System_ID.EMAS;

		log.info("SystemStatusHandling.EMAS_Linkup()");
		if (_status_buffer.statusChangedToGood(system_id, "EMAS Link Up")) {
			// tell DEM EMAS link is up
			_status_buffer.informDEM(system_id, true);
			UMHLinkStatusHandling.EMASReady();
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	/***
	 * RP147 Steria MTAN
	 * 
	 * @return
	 */
	public static int EA_Linkup() {
		String system_id = System_ID.EA;

		if (_status_buffer.statusChangedToGood(system_id, "EA Link Up")) {
			log.info("SystemStatusHandling.EA_Linkup(), EA Link is UP ...");
			// tell DEM EA link is up
			_status_buffer.informDEM(system_id, true);
			UMHLinkStatusHandling.EAReady();
			EALinkRecoveryHandling.eaLinkUp();
		}

		return GlobalVars.RETURN_SUCCESS;
	}

	// added by Wang Dongyun on 01/03/2005 for KPE
	public static boolean KPE_Linkdown() {
		String system_id = System_ID.KPE_MCE;
		boolean ret = _status_buffer.statusChangedToBad(system_id, "KPE Link Down");
		if (ret) {
			// tell DEM that KPE link is down
			_status_buffer.informDEM(system_id, false);
		}
		return ret;
	}

	public static boolean KPE_Linkup() {
		String system_id = System_ID.KPE_MCE;
		boolean ret = _status_buffer.statusChangedToGood(system_id, "KPE Link Up");
		if (ret) {
			// tell DEM that KPE link is up
			_status_buffer.informDEM(system_id, true);
		}
		return ret;
	}

	public static boolean isKPEStatusGood() {
		return _status_buffer.isKPEStatusGood();
	}

	public static boolean EA_SubSystem_LinkDown(String conn_id, Date startDate) {

		log.debug("SystemStatusHandling.EA_SubSystem_LinkDown(" + conn_id + "," + startDate + ")");
		boolean changed = _status_buffer.statusChangedToBad(conn_id);
		if (changed) {
			log.warn("SystemStatusHandling.EA_SubSystem_LinkDown(" + conn_id + "), " + conn_id + " is DOWN");
			// Check TFELS Hardware links
			if (!isTFELSStatusGood()) {
				TFELS_LinkDown(startDate, "all the TFELS hardware links are down");
			}

			// Check PGS Hardware & Software links
			if (!isPGSStatusGood()) {
				PGS_LinkDown(startDate, "all the PGS hardware and software links are down");
			}

			// Check RCS Hardware links
			if (!isRCSStatusGood()) {
				RCS_LinkDown(startDate, "all the RCS hardware are down");
			}
		}

		return changed;
	}

	public static boolean EA_SubSystem_Linkup(String conn_id, Date startDate) {

		log.debug("SystemStatusHandling.EA_SubSystem_Linkup(" + conn_id + "," + startDate + ")");
		boolean changed = _status_buffer.statusChangedToGood(conn_id);
		if (changed) {
			log.info("SystemStatusHandling.EA_SubSystem_Linkup(" + conn_id + "), " + conn_id + " is UP");

			// Check TFELS Hardware links
			if (isTFELSStatusGood()) {
				TFELS_Linkup(startDate);
			}

			// Check PGS Hardware & Software links
			if (isPGSStatusGood()) {
				PGS_Linkup(startDate);
			}

			// Check RCS Hardware links
			if (isRCSStatusGood()) {
				RCS_Linkup(startDate);
			}
		}
		return changed;
	}

	public static boolean EA_Linkdown() {
		String system_id = System_ID.EA;
		boolean ret = _status_buffer.statusChangedToBad(system_id, "EA Link Down");
		if (ret) {
			log.warn("SystemStatusHandling.EA_Linkdown(), EA Link is DOWN ...");

			// tell DEM that EA link is down
			_status_buffer.informDEM(system_id, false);
			UMHLinkStatusHandling.EAError();
			EALinkRecoveryHandling.eaLinkDown();
		}

		return ret;
	}

	public static boolean ST_Linkup() {
		String system_id = System_ID.ST;
		boolean ret = _status_buffer.statusChangedToGood(system_id, "Short Tunnel Link Up");
		if (ret) {
			// tell DEM that ST link is up
			_status_buffer.informDEM(system_id, true);
			UMHLinkStatusHandling.STReady();
		}
		return ret;
	}

	public static boolean ST_Linkdown() {
		String system_id = System_ID.ST;
		boolean ret = _status_buffer.statusChangedToBad(system_id, "Short Tunnel Link Down");
		if (ret) {
			// tell DEM that ST link is down
			_status_buffer.informDEM(system_id, false);
			UMHLinkStatusHandling.STError();
		}
		return ret;
	}

	public static boolean ST_Tunnel_Linkup(String tunnelName) {
		boolean ret = _status_buffer.statusChangedToGood("MPX_" + tunnelName + "_ERR", tunnelName + " Tunnel Link Up");
		if (ret) {
			UMHLinkStatusHandling.STTunnelReady(tunnelName);
		}
		return ret;
	}

	public static boolean ST_Tunnel_Linkdown(String tunnelName) {
		boolean ret = _status_buffer.statusChangedToBad("MPX_" + tunnelName + "_ERR", tunnelName + " Tunnel Link Down");
		if (ret) {
			UMHLinkStatusHandling.STTunnelError(tunnelName);
		}
		return ret;
	}

	public static boolean isSTStatusGood() {
		return _status_buffer.isSTStatusGood();
	}

	public static int EMAS_PMCS_TrafficMeasure_Timeout() {
		log.debug("SystemStatusHandling.EMAS_PMCS_TrafficMeasure_Timeout()");

		String system_id = System_ID.EMAS_PMCS_TRAFFIC;
		if (_status_buffer.statusChangedToBad(system_id, "EMAS PMCS/Traffic Mesaure Time out")) {
			// an EMASd alert
			WriteTrafficMeasureWarningFile(String.valueOf(1));
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int EA_GLIDE_DataSending_Timeout() {
		log.debug("SystemStatusHandling.EA_GLIDE_DataSending_Timeout()");

		String system_id = System_ID.EA_GLIDE_DATA;
		if (_status_buffer.statusChangedToBad(system_id, "EA GLIDE Data Sending Time out")) {
			// an EMASd alert
			// WriteTrafficMeasureWarningFile(String.valueOf(1));
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int EMAS_PMCS_TrafficMeasure_Reset() {
		log.debug("SystemStatusHandling.EMAS_PMCS_TrafficMeasure_Reset()");
		String system_id = System_ID.EMAS_PMCS_TRAFFIC;
		if (_status_buffer.statusChangedToGood(system_id, "EMAS PMCS/Traffic Mesaure Time Reset")) {
			// an EMASd alert disappeared
			WriteTrafficMeasureWarningFile(String.valueOf(0));
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	// public static int EA_GLIDE_DataSending_Reset() {
	// log.debug("SystemStatusHandling.EA_GLIDE_DataSending_Reset()");
	// String system_id = System_ID.EMAS_PMCS_TRAFFIC;
	// if (_status_buffer.statusChangedToGood(system_id,
	// "EMAS PMCS/Traffic Mesaure Time Reset")) {
	// //an EMASd alert disappeared
	// WriteTrafficMeasureWarningFile(String.valueOf(0));
	// }
	// return GlobalVars.RETURN_SUCCESS;
	// }
	//

	public static void GLIDEInterfaceReady() {
		String system_id = System_ID.GLIDE_INTERFACE;

		if (_status_buffer.statusChangedToGood(system_id, "Corba GLIDE Interface Ready")) {
			_status_buffer.informDEM(system_id, true);
			UMHLinkStatusHandling.GLIDEInterfaceReady();
		}
	}

	public static void GLIDEInterfaceError(String msg) {
		String system_id = System_ID.GLIDE_INTERFACE;

		if (_status_buffer.statusChangedToGood(system_id, "Corba GLIDE Interface Ready")) {
			_status_buffer.informDEM(system_id, true);
			UMHLinkStatusHandling.GLIDEInterfaceError();
		}

		system_id = System_ID.GLIDE;
		if (_status_buffer.statusChangedToBad(system_id, "GLIDE Supposed Down Due To GLIDE Interface Corba Error")) {
			_status_buffer.informDEM(system_id, true);
			UMHLinkStatusHandling.GLIDEError();
		}
	}

	// write value (0---no alert, 1-- alert) to file to indicate if an emasd
	// alert exists
	synchronized private static void WriteTrafficMeasureWarningFile(String value) {
		String fname = Configs.getEMASDFileName();
		FileWriter fwriter = null;

		try {
			fwriter = new FileWriter(fname);
			fwriter.write(value);
			fwriter.flush();
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
		} finally {
			if (fwriter != null) {
				try {
					fwriter.close();
					fwriter = null;
				} catch (Exception e) {
					ErrorHandling.MiscError(e);
				}
			}
		}
	}

	public static int GLIDE_Linkdown() {
		String system_id = System_ID.GLIDE;
		if (_status_buffer.statusChangedToBad(system_id, "Glide Link Down")) {
			// tell dem that GLIDE link is down
			_status_buffer.informDEM(system_id, false);
			UMHLinkStatusHandling.GLIDEError();
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	public static void GLIDE_Ready() {
		String system_id = System_ID.GLIDE;
		if (_status_buffer.statusChangedToGood(system_id, "GLIDE Link Up")) {
			// tell dem GLIDE link is up
			_status_buffer.informDEM(system_id, true);
			UMHLinkStatusHandling.GLIDEReady();
		}
	}

	public static void GLIDE_Linkup(int duration) {
		log.debug("SystemStatusHandling.Glide_Linkup(), duration=" + duration);

		String system_id = System_ID.GLIDE;
		if (_status_buffer.statusChangedToGood(system_id, "GLIDE Link Up")) {
			// tell dem GLIDE link is up
			_status_buffer.informDEM(system_id, true);
			UMHLinkStatusHandling.GLIDEReady();
		}
	}

	public static void RIMSGIS_InterfacceReady() {
		String system_id = System_ID.RIMS_GIS_INTERFACE;
		_status_buffer.statusChangedToGood(system_id, "RIMS GIS Link Up");
	}

	// public static void RIMSGIS_InterfacceDown() {
	// String system_id = System_ID.RIMS_GIS_INTERFACE;
	// _status_buffer.statusChangedToGood(system_id, "RIMS GIS Down");
	// }

	public static boolean isTEMStatusGood() {
		return _status_buffer.isTEMStatusGood();
	}

	// public static int JEyeIII_Linkdown() {
	// String system_id = System_ID.JEYE3;
	// _status_buffer.statusChangedToBad(system_id,"JEyeIII Link Down");
	// return GlobalVars.RETURN_SUCCESS;
	// }
	//
	// public static int JEyeIII_Linkup(int duration) {
	// String system_id = System_ID.JEYE3;
	// _status_buffer.statusChangedToGood(system_id, "JEyeIII Link Up");
	// return GlobalVars.RETURN_SUCCESS;
	// }

	// newly added for rims-Jul. 22, 2003
	public static int OIETSMLinkUP(long downPeriod) {
		log.debug("OIETSMLinkUP, downPeriod=" + downPeriod);

		// tell iws
		String system_id = System_ID.RIMS_TSM_INTERFACE;
		_status_buffer.statusChangedToGood(system_id, "OIE TSM Linkup");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int TSMRIMSLinkDown() {
		log.debug("TSMRIMSLinkDown");
		String system_id = System_ID.RIMS_TSM;
		_status_buffer.statusChangedToBad(system_id, "TSM RIMS Link Down");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int OIETSMLinkDown() {
		log.debug("OIETSMLinkDown");
		String system_id = System_ID.RIMS_TSM_INTERFACE;
		_status_buffer.statusChangedToBad(system_id, "OI TSM Link Down");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int TSMRIMSLinkUP(long downPeriod) {
		log.debug("TSMRIMSLinkUP, downPeriod=" + downPeriod);
		String system_id = System_ID.RIMS_TSM;
		_status_buffer.statusChangedToGood(system_id, "TSM RIMS Link Up");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int SimulateLinkDown() {
		String system_id = System_ID.SIMULATE;
		_status_buffer.statusChangedToBad(system_id, "DEM Simulate Module Link Down");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int SimulateLinkup() {
		String system_id = System_ID.SIMULATE;
		_status_buffer.statusChangedToGood(system_id, "DEM Simulate Module Link Up");
		return GlobalVars.RETURN_SUCCESS;
	}

	// public static int DEMLinkDown() {
	// String system_id = System_ID.DEM;
	// _status_buffer.statusChangedToBad(system_id,"DEM Module Link Down");
	// return GlobalVars.RETURN_SUCCESS;
	// }

	public static int TEMLinkDown() {
		String system_id = System_ID.TEM;
		if (_status_buffer.statusChangedToBad(system_id, "TEM Inference Module Link Down")) {
			GlobalVars.setAutoMode(false);
			CorbaEventChannel.sendToAllCCM_switchTEM((short) 1); // manual
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int TEMLinkup() {
		String system_id = System_ID.TEM;
		if (_status_buffer.statusChangedToGood(system_id, "TEM Inference Module Link Up")) {
			if (IPHandling.isIPAvailable()) {
				GlobalVars.setAutoMode(true);
				CorbaEventChannel.sendToAllCCM_switchTEM((short) 0); // 0--auto
			} else {
				GlobalVars.setAutoMode(false);
				CorbaEventChannel.sendToAllCCM_switchTEM((short) 1); // manual
			}
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int RIMSGISLinkDOwn() {
		String system_id = System_ID.RIMS_GIS_INTERFACE;
		_status_buffer.statusChangedToBad(system_id, "RIMS GIS Interface Link Down");

		system_id = System_ID.RIMS_GIS;
		_status_buffer.statusChangedToBad(system_id, "RIMS GIS Supposed Down Due to Interface Link Down");

		return GlobalVars.RETURN_SUCCESS;
	}

	public static int ERPInferenceLinkDown() {
		String system_id = System_ID.ERP_INTERFACE;
		_status_buffer.statusChangedToBad(system_id, "ERP Inference Link Down");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int ERPInterfaceLinkup() {
		String system_id = System_ID.ERP_INTERFACE;
		_status_buffer.statusChangedToGood(system_id, "ERP Inference Link Up");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int ERPLinkDown() {
		String system_id = System_ID.ERP;
		_status_buffer.statusChangedToBad(system_id, "ERP Link Down");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int ERPLinkup() {
		String system_id = System_ID.ERP;
		_status_buffer.statusChangedToGood(system_id, "ERP Link Up");
		return GlobalVars.RETURN_SUCCESS;
	}

	// public static int RIMSRoadOpeningLinkDown() {
	// String system_id = System_ID.RIMS_RO_INTERFACE;
	// _status_buffer.statusChangedToBad(system_id,"RIMS Road Openning Interface
	// Link Down");
	// return GlobalVars.RETURN_SUCCESS;
	// }

	public static int JEye1InferenceLinkDown() {
		String system_id = System_ID.JEYE1_INTERFACE;
		_status_buffer.statusChangedToBad(system_id, "JEye1 Inference Link Down");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int JEye1InterfaceLinkup() {
		String system_id = System_ID.JEYE1_INTERFACE;
		_status_buffer.statusChangedToGood(system_id, "JEye1 Inference Link Up");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int JEye1LinkDown() {
		String system_id = System_ID.JEYE1;
		_status_buffer.statusChangedToBad(system_id, "JEye1 Link Down");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int JEye1Linkup() {
		String system_id = System_ID.JEYE1;
		_status_buffer.statusChangedToGood(system_id, "JEye1 Link Up");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int RIMS_ROInferenceLinkDown() {
		String system_id = System_ID.RIMS_RO_INTERFACE;
		_status_buffer.statusChangedToBad(system_id, "RIMS_RO Inference Link Down");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int RIMS_ROInterfaceLinkup() {
		String system_id = System_ID.RIMS_RO_INTERFACE;
		_status_buffer.statusChangedToGood(system_id, "RIMS_RO Inference Link Up");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int RIMS_ROLinkDown() {
		String system_id = System_ID.RIMS_RO;
		_status_buffer.statusChangedToBad(system_id, "RIMS_RO Link Down");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int RIMS_ROLinkup() {
		String system_id = System_ID.RIMS_RO;
		_status_buffer.statusChangedToGood(system_id, "RIMS_RO Link Up");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int DBLinkDown() {
		String system_id = System_ID.OIE_DB;
		_status_buffer.statusChangedToBad(system_id, "DB Link Down");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int DBLinkup() {
		String system_id = System_ID.OIE_DB;
		_status_buffer.statusChangedToGood(system_id, "DB Link Up");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int FallbackDBLinkDown() {
		String system_id = System_ID.OIE_FALLBACK_DB;
		_status_buffer.statusChangedToBad(system_id, "Fallback DB Link Down");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int FallbackDBLinkup() {
		String system_id = System_ID.OIE_FALLBACK_DB;
		_status_buffer.statusChangedToGood(system_id, "Fallback DB Link Up");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int OIELinkup() {
		String system_id = System_ID.OI_ENGINE;
		_status_buffer.statusChangedToGood(system_id, "OI Engine Up");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static void UMHLinkup() {
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		String system_id = System_ID.UMH;
		String msg = "UMH Linkup";
		_status_buffer.statusChangedToGood(system_id, msg);

		// if UMH link up, change all send flags of tech alarms from 'E' to 'W'
		TechAlarmHandling.setAllFlagsToWait();

		// tell UMH interface all the status of EMAS&GLIDE, Mar. 02
		String[] id = { System_ID.EMAS, System_ID.EMAS_INTERFACE1, System_ID.GLIDE, System_ID.GLIDE_INTERFACE,
				System_ID.EA_INTERFACE, System_ID.EA, System_ID.PGS };

		boolean[] status = { _status_buffer.isStatusGood(id[0]), _status_buffer.isStatusGood(id[1]),
				_status_buffer.isStatusGood(id[2]), _status_buffer.isStatusGood(id[3]),
				_status_buffer.isStatusGood(id[4]), _status_buffer.isStatusGood(id[5]),
				_status_buffer.isStatusGood(id[6]) };
		CorbaClientUMH.OU_System_Status(id, status);
	}

	public static void UMHLinkdown(String msg) {
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		String system_id = System_ID.UMH;
		_status_buffer.statusChangedToBad(system_id, msg);
		TechAlarmHandling.setAllFlagsToError();
		ReadingAlarmHandling.setAllFlagsToError();
	}

	public static void UMHInterfaceError(String msg) {
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		String system_id = System_ID.UMH_INTERFACE;
		_status_buffer.statusChangedToBad(system_id, msg);
		system_id = System_ID.UMH;
		_status_buffer.statusChangedToBad(system_id, "UMH Supposed Down Due To UMH Interface Error");
	}

	// added by Wang Dongyun on 01/03/2005
	public static void KPEInterfaceError(String msg) {
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		String system_id = System_ID.KPE_MCE_INTERFACE;
		_status_buffer.statusChangedToBad(system_id, msg);
		_status_buffer.informDEM(system_id, false);

		system_id = System_ID.KPE_MCE;
		_status_buffer.statusChangedToBad(system_id, "KPE Supposed Down Due To KPE Interface Error");
	}

	public static void KPEInterfaceReady(String msg) {
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		String system_id = System_ID.KPE_MCE_INTERFACE;
		_status_buffer.statusChangedToGood(system_id, msg);
		_status_buffer.informDEM(system_id, true);
	}

	//

	// added by Yang xiaobo August 2006
	public static void STInterfaceError(String msg) {
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		String system_id = System_ID.ST_INTERFACE;
		if (_status_buffer.statusChangedToBad(system_id, msg)) {
			_status_buffer.informDEM(system_id, false);
			UMHLinkStatusHandling.STInterfaceError();
			ST_Linkdown();
		}
	}

	public static void STInterfaceReady(String msg) {
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		String system_id = System_ID.ST_INTERFACE;
		if (_status_buffer.statusChangedToGood(system_id, msg)) {
			_status_buffer.informDEM(system_id, true);
			UMHLinkStatusHandling.STInterfaceReady();
			ST_Linkup();
		}
	}

	//

	public static void UMHInterfaceReady(String msg) {
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		String system_id = System_ID.UMH_INTERFACE;
		_status_buffer.statusChangedToGood(system_id, msg);
	}

	public static void PowerStatusChanged(int status) {
		String system_id = System_ID.POWER;
		String msg;
		switch (status) {
		case 1: // AC Mode
			msg = "AC Mode";
			_status_buffer.statusChanged(system_id, msg, (short) status);
			break;
		case 2: // UPS Mode
			msg = "UPS Mode";
			_status_buffer.statusChanged(system_id, msg, (short) status);
			break;
		case 3: // Shutdown
			msg = "Shutdown";
			_status_buffer.statusChanged(system_id, msg, (short) status);
			break;
		default:
			msg = "Unknown Mode=" + status;
			Exception e = new Exception(msg);
			log.warn(e);
		}
	}

	public static void StagingServerStatusChanged(boolean status) {
		String system_id = System_ID.STAGING_SERVER;
		if (status) {
			_status_buffer.statusChangedToGood(system_id, " Linkup");
		} else {
			_status_buffer.statusChangedToBad(system_id, " Linkdown");
		}
	}

	public static void SMSServerStatusChanged(boolean status) {
		String system_id = System_ID.SMS_SERVER;
		if (status) {
			_status_buffer.statusChangedToGood(system_id, " Linkup");
		} else {
			_status_buffer.statusChangedToBad(system_id, " Linkdown");
		}
	}

	public static int TrafficScan_Linkdown() {
		log.debug("SystemStatusHandling.TrafficScan_Linkdown()");
		String system_id = System_ID.TRAFFIC_SCAN;
		_status_buffer.statusChangedToBad(system_id, "TrafficScan Linkdown");

		system_id = System_ID.TRAFFIC_SCAN_NO_TRAFFIC_DATA;
		_status_buffer.statusChangedToBad(system_id, "Traffic Scan NoData Due to TrafficScan Down");

		return GlobalVars.RETURN_SUCCESS;
	}

	public static int TrafficScan_Linkup() {
		log.debug("SystemStatusHandling.TrafficScan_Linkup()");
		String system_id = System_ID.TRAFFIC_SCAN;

		_status_buffer.statusChangedToGood(system_id, "TrafficScan Linkup");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int TrafficScan_NoData_Open() {
		log.debug("SystemStatusHandling.TrafficScan_NoData_Open()");
		String system_id = System_ID.TRAFFIC_SCAN_NO_TRAFFIC_DATA;

		_status_buffer.statusChangedToBad(system_id, "TrafficScan NoData Open");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int TrafficScan_NoData_Close() {
		log.debug("SystemStatusHandling.TrafficScan_NoData_Close()");
		String system_id = System_ID.TRAFFIC_SCAN_NO_TRAFFIC_DATA;

		_status_buffer.statusChangedToGood(system_id, "TrafficScan NoData Close");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int TrafficScanInterface_LinkDown() {
		log.debug("SystemStatusHandling.TrafficScanInterface_LinkDown()");
		String system_id = System_ID.TRAFFIC_SCAN_INTERFACE;
		_status_buffer.statusChangedToBad(system_id, "Traffic Scan Interface Link Down");

		system_id = System_ID.TRAFFIC_SCAN;
		_status_buffer.statusChangedToBad(system_id, "Traffic Scan Supposed Down Due to Interface Down");

		system_id = System_ID.TRAFFIC_SCAN_NO_TRAFFIC_DATA;
		_status_buffer.statusChangedToBad(system_id, "Traffic Scan NoData Due to Interface Down");

		return GlobalVars.RETURN_SUCCESS;
	}

	public static int TrafficScanInterface_Linkup() {
		log.debug("SystemStatusHandling.TrafficScanInterface_Linkup()");
		String system_id = System_ID.TRAFFIC_SCAN_INTERFACE;
		_status_buffer.statusChangedToGood(system_id, "Traffic Scan Interface Link Up");
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int TCS_Linkdown() {
		log.debug("SystemStatusHandling.TCS_Linkdown()");
		String system_id = System_ID.TCS;

		if (_status_buffer.statusChangedToBad(system_id, "TCS Linkdown")) {
			UMHLinkStatusHandling.TCSError();
		}

		return GlobalVars.RETURN_SUCCESS;
	}

	public static int TCS_Linkup() {
		log.debug("SystemStatusHandling.TCS_Linkup()");
		String system_id = System_ID.TCS;

		if (_status_buffer.statusChangedToGood(system_id, "TCS Linkup")) {
			UMHLinkStatusHandling.TCSReady();
		}

		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * JEye3Linkdown
	 * 
	 * @return int
	 */
	public static int JEye3Linkdown() {
		String system_id = System_ID.JEYE3;
		if (_status_buffer.statusChangedToBad(system_id, "JEye3 Linkdown")) {
			log.debug("SystemStatusHandling.JEye3Linkdown()");
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * JEye3Linkup
	 * 
	 * @return int
	 */
	public static int JEye3Linkup() {
		String system_id = System_ID.JEYE3;
		if (_status_buffer.statusChangedToGood(system_id, "JEye3 Link Up")) {
			log.debug("SystemStatusHandling.JEye3Linkup()");
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * setSendExtLink
	 * 
	 * @param info Interface_Status
	 * @return int
	 */
	public static int setSendExtLink(Interface_Status info) {
		synchronized (_send_ext_link) {
			_send_ext_link.put(info.system_id, info);
		}

		try {
			if (info.system_id.equals(System_ID.JEYE3) && !isSendJEyeExtLink()) { // to
																					// remove
																					// JEye
																					// link
																					// failure
																					// from
																					// UMH
																					// send
																					// buffer
				log.debug("SystemStatusHandling.setSendExtLink(), To Remove JEye Link Failure");
				UMHSendHandling.removeJEyeLinkFailure();
				UMHSendHandling.removeJEyeLinkFailureClose();
			} else if (info.system_id.equals(System_ID.TRAFFIC_SCAN) && !isSendTrafficScanExtLink()) { // to remove TS
																										// link
																										// failure from
																										// UMH send
																										// buffer
				log.debug("SystemStatusHandling.setSendExtLink(), To Remove TrafficScan Link Failure");
				UMHSendHandling.removeTrafficScanLinkFailure();
				UMHSendHandling.removeTrafficScanNoDataFailure();

				UMHSendHandling.removeTrafficScanLinkFailureClose();
				UMHSendHandling.removeTrafficScanNoDataFailureClose();
			}
		} catch (Exception e) {
			log.warn(e);
		}

		CorbaEventChannel.updateSendExtLink(info);
		try {
			DB_UMH_Send_Status.update(info);
			return GlobalVars.RETURN_SUCCESS;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	/**
	 * getSendExtLink
	 * 
	 * @return Interface_Status[]
	 */
	public static Interface_Status[] getSendExtLinks() {
		synchronized (_send_ext_link) {
			return _send_ext_link.values().toArray(new Interface_Status[0]);
		}
	}

	private static Interface_Status getSendExtLink(String sys_id) {
		synchronized (_send_ext_link) {
			return _send_ext_link.get(sys_id);
		}
	}

	public static boolean isSendSTExtLink() {
		Interface_Status info = getSendExtLink(System_ID.ST);
		if (info == null)
			log.debug("SystemStatusHandling.isSendSTExtLink(), Info=null");
		else
			log.debug("SystemStatusHandling.isSendSTExtLink(), Info=" + info.toString());
		return info != null && info.status == 1;// 1--send, 0--not send
	}

	public static boolean isSendJEyeExtLink() {
		Interface_Status info = getSendExtLink(System_ID.JEYE3);
		if (info == null)
			log.debug("SystemStatusHandling.isSendJEyeExtLink(), Info=null");
		else
			log.debug("SystemStatusHandling.isSendJEyeExtLink(), Info=" + info.toString());
		return info != null && info.status == 1;
	}

	public static boolean isSendTrafficScanExtLink() {
		Interface_Status info = getSendExtLink(System_ID.TRAFFIC_SCAN);
		if (info == null)
			log.debug("SystemStatusHandling.isSendTrafficScanExtLink(), Info=null");
		else
			log.debug("SystemStatusHandling.isSendTrafficScanExtLink(), Info=" + info.toString());
		return info != null && info.status == 1;
	}

	// ////////////////////////ver ERS - Link Status
	// Handling/////////////////////
	public static boolean ERS_Linkup() {
		String system_id = System_ID.ERS;
		boolean ret = _status_buffer.statusChangedToGood(system_id, "ERS Link Up");
		if (ret) {
			// tell DEM that ERS link is up
			_status_buffer.informDEM(system_id, true);
		}
		return ret;
	}

	public static boolean ERS_Linkdown() {
		String system_id = System_ID.ERS;
		boolean ret = _status_buffer.statusChangedToBad(system_id, "ERS Link Down");
		if (ret) {
			// tell DEM that ERS link is down
			_status_buffer.informDEM(system_id, false);
		}
		return ret;
	}

	public static boolean isERSStatusGood() {
		return _status_buffer.isERSStatusGood();
	}

	public static void ERSInterfaceError(String msg) {
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		String system_id = System_ID.ERS_INTERFACE;
		_status_buffer.statusChangedToBad(system_id, msg);
		_status_buffer.informDEM(system_id, false);

		system_id = System_ID.ERS;
		_status_buffer.statusChangedToBad(system_id, "ERS Supposed Down Due To ERS Interface Error");
	}

	public static void ERSInterfaceReady(String msg) {
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		String system_id = System_ID.ERS_INTERFACE;
		_status_buffer.statusChangedToGood(system_id, msg);
		_status_buffer.informDEM(system_id, true);
	}

	// ////////////////////////////////////////end of
	// ERS//////////////////////////

	public static void EA_Interface_Ready() {
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		String system_id = System_ID.EA_INTERFACE;
		if (_status_buffer.statusChangedToGood(system_id, "EA Interface Corba Ready")) {
			_status_buffer.informDEM(system_id, true);
			UMHLinkStatusHandling.EAInterfaceReady();
		}
	}

	public static void EA_Interface_Error(String msg) {
		String system_id = System_ID.EA_INTERFACE;
		boolean ret = _status_buffer.statusChangedToBad(system_id, "EA Interface Down");
		if (ret) {
			// tell DEM that EA link is down
			_status_buffer.informDEM(system_id, false);
			UMHLinkStatusHandling.EAInterfaceError();
			EA_Linkdown();
		}
	}

	private static void PGS_Linkup(Date startDate) {

		log.debug("SystemStatusHandling.PGS_Linkup(" + startDate + "), START");

		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		String system_id = System_ID.PGS;
		if (_status_buffer.statusChangedToGood(system_id, "PGS Link Up")) {
			log.info("SystemStatusHandling.PGS_Linkup(" + startDate + "), PGS Link is UP ...");
			UMHLinkStatusHandling.PGSReady();
			EALinkRecoveryHandling.pgsLinkUp(startDate);
		}
		log.debug("SystemStatusHandling.PGS_Linkup(), END");
	}

	private static void PGS_LinkDown(Date startDate, String msg) {
		log.debug("SystemStatusHandling.PGS_LinkDown(" + startDate + "," + msg + "), START");
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		String system_id = System_ID.PGS;
		if (_status_buffer.statusChangedToBad(system_id, msg)) {
			log.warn("SystemStatusHandling.PGS_LinkDown(" + startDate + "), PGS Link is DOWN ...");
			UMHLinkStatusHandling.PGSError();
			EALinkRecoveryHandling.pgsLinkDown(startDate);
		}
		log.debug("SystemStatusHandling.PGS_LinkDown(), END");
	}

	private static void RCS_Linkup(Date startDate) {

		log.debug("SystemStatusHandling.RCS_Linkup(" + startDate + "), START");

		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		String system_id = System_ID.RCS;
		if (_status_buffer.statusChangedToGood(system_id, "RCS Link Up")) {
			log.info("SystemStatusHandling.RCS_Linkup(" + startDate + "), RCS Link is UP ...");
			EALinkRecoveryHandling.rcsLinkUp(startDate);
		}
		log.debug("SystemStatusHandling.RCS_Linkup(), END");
	}

	private static void RCS_LinkDown(Date startDate, String msg) {
		log.debug("SystemStatusHandling.RCS_LinkDown(" + startDate + "," + msg + "), START");
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		String system_id = System_ID.RCS;
		if (_status_buffer.statusChangedToBad(system_id, msg)) {
			log.warn("SystemStatusHandling.RCS_LinkDown(" + startDate + "), RCS Link is DOWN ...");
			EALinkRecoveryHandling.rcsLinkDown(startDate);
		}
		log.debug("SystemStatusHandling.RCS_LinkDown(), END");
	}

	private static void TFELS_Linkup(Date startDate) {

		log.debug("SystemStatusHandling.TFELS_Linkup(" + startDate + "), START");

		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		String system_id = System_ID.TFELS;
		if (_status_buffer.statusChangedToGood(system_id, "TFELS Link Up")) {
			log.info("SystemStatusHandling.TFELS_Linkup(" + startDate + "), TFELS Link is UP ...");
			EALinkRecoveryHandling.tfelsLinkUp(startDate);
		}
		log.debug("SystemStatusHandling.TFELS_Linkup(), END");
	}

	private static void TFELS_LinkDown(Date startDate, String msg) {
		log.debug("SystemStatusHandling.TFELS_LinkDown(" + startDate + "," + msg + "), START");
		// 1 print error msg, 2 notify all iw, 3 save to healthstatus
		String system_id = System_ID.TFELS;
		if (_status_buffer.statusChangedToBad(system_id, msg)) {
			log.warn("SystemStatusHandling.TFELS_LinkDown(" + startDate + "), TFELS Link is DOWN ...");
			EALinkRecoveryHandling.tfelsLinkDown(startDate);
		}
		log.debug("SystemStatusHandling.TFELS_LinkDown(), END");
	}
}
