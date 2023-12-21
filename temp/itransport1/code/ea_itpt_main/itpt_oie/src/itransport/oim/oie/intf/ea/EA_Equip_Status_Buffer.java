package itransport.oim.oie.intf.ea;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.CVMS_Status;
import itransport.EAEqt_Status;
import itransport.RVMS_Status;
import itransport.VMS1_Status;
import itransport.VMS2_Status;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.TaggingHandling;
import itransport.oim.oie.util.equipment.EquipmentClassifier;
import itransport.oim.oie.util.equipment.EquipmentHandling;

public class EA_Equip_Status_Buffer {
	private static Logger log = Logger.getLogger(EA_Equip_Status_Buffer.class);

	/**
	 * CVMS Equipment: Store as CVMS_Status Struct RVMS Equipment: Store as
	 * RVMS_Status Struct PGS Equipment: Store as VMS1_Status Struct Store as
	 * VMS1_Status Struct
	 * 
	 * Other Equipments: Store as EAEqt_Status Struct
	 * 
	 */

	private static Map<String, EAEqt_Status> _map = new HashMap<String, EAEqt_Status>();
	private static Map<String, CVMS_Status> _map_cvms = new HashMap<String, CVMS_Status>();
	private static Map<String, RVMS_Status> _map_rvms = new HashMap<String, RVMS_Status>();
	private static Map<String, VMS1_Status> _map_vms1 = new HashMap<String, VMS1_Status>();
	private static Map<String, VMS2_Status> _map_vms2 = new HashMap<String, VMS2_Status>();

	public static final short EA_STATUS_ERROR = 0;
	public static final short EA_STATUS_NORMAL = 2;
	public static final short EA_STATUS_MANUAL = 3; // Only apply for CVMS or
													// RVMS

	public static final short EA_TAGGING_REMOTE = 1; // Controllable
	public static final short EA_TAGGING_LOCAL = 2; // Not controllable

	public static final short PGS_STATUS_ERROR = 0;
	public static final short PGS_STATUS_OFF = 1;
	public static final short PGS_STATUS_NORMAL = 2;

	public static final short PGS_TAGGING_REMOTE = 1; // Controllable
	public static final short PGS_TAGGING_LOCAL = 2; // Not controllable
	int sleepTime = 3600; // default 1 hour

	// public static synchronized void addStatus(String equip_id,EAEqt_Status
	// status) {
	// String key = equip_id;
	// _map.put(key, status);
	// }

	public static synchronized EAEqt_Status get(String equip_id) {
		String key = equip_id;
		EAEqt_Status status = _map.get(key);
		if (status == null) {
			status = new EAEqt_Status();
			status.status = -1;
			// status = Configs.getDefaultOpeStatus();
		}

		status.tagging = TaggingHandling.getTag(equip_id).tagging;
		return status;
	}

	public static synchronized EAEqt_Status[] getStatusList() {
		log.debug("EA_Equip_Status.getStatusList START");
		Iterator<EAEqt_Status> it = _map.values().iterator();
		java.util.Vector<EAEqt_Status> list = new java.util.Vector<EAEqt_Status>();
		EAEqt_Status[] returnStruct = null;

		while (it.hasNext()) {
			EAEqt_Status alert = it.next();
			if (alert.status != 0 && alert.status != 2) {
				log.error("EA_Equip_Status_Buffer.status is NOT VALID - ID=" + alert.equipID + ", status= "
						+ alert.status);
			}
			list.add(alert);
		} // while

		if (list.size() != 0) {
			returnStruct = list.toArray(new EAEqt_Status[0]);
		} else {
			returnStruct = new EAEqt_Status[0];
		}

		log.debug("EA_Equip_Status.getStatusList END. size =" + returnStruct.length);
		return returnStruct;
	}

	// private EAEqt_Status updateDBStatus(String equip_id)
	// {
	// PreparedStatement pstmt = null;
	// ResultSet rs = null;
	// Connection conn = null;
	// EAEqt_Status returnVal = new EAEqt_Status();
	//
	// if(!TESTING_MODE)
	// conn = DB_Connection.getOperationConnection();
	// else
	// conn = new DB_Connection_Pool_CacheThin(driverURL, accessUser, accessPwd,
	// poolSizeOpe).getConn();
	// String query =
	// "update DBO.PGS_EQUIPMENT set STATUS=?, DETECT_DATE=? where EQUIP_ID=? ";
	// pstmt = conn.prepareStatement(query);
	// pstmt.setShort(1, equipID);
	// rs = pstmt.executeQuery();
	// if (rs.next()) {
	// returnVal.status = rs.getShort("STATUS");
	// returnVal.tagging = TaggingHandling.getTag(equipID).tagging;
	// } else {
	// throw new SQLException("Equipment - [" + equipID +
	// "] not found in database table PGS_EQUIPMENT.");
	// }
	// }

	public static synchronized void save(EAEqt_Status equipStatus) {
		String key = getHashKey(equipStatus.equipID);
		if (_map.containsKey(key)) {
			_map.remove(key);
		}
		_map.put(key, equipStatus);

	}

	private static String getHashKey(String equipID) {
		return equipID;
	}

	// public void run() {
	//
	// while (true) {
	// try {
	// Thread.sleep(sleepTime * 1000);
	// }
	// catch (InterruptedException e) {
	// //do nothing
	// }
	//
	// log.debug("EA_Equip_Status_Buffer.run = Polling Getall status..." );
	// itransportEA.EquipStatusDataSeqHolder statusList = new
	// itransportEA.EquipStatusDataSeqHolder();
	// CorbaClientEA.OI_EA_Equip_StatusAll_Poll("EA", statusList);
	//
	// log.debug("EA_Equip_Status_Buffer.run = Polling... Status list = " +
	// statusList.toString().length() );
	// EquipmentHandling.processEqtStatus_EA(statusList.value);
	//
	// } //while
	// }

	public static synchronized RVMS_Status saveRVMSMsg(String equipId, RVMS_Status statusStruct) {
		String key = getHashKey(equipId);
		if (_map_rvms.containsKey(key)) {
			RVMS_Status status = _map_rvms.get(key);
			// statusStruct.vmsStat = status.vmsStat;
			// statusStruct.dimLvl = status.dimLvl;
			// statusStruct.dimMode = status.dimMode;
			status.pages = statusStruct.pages;
			status.displayMode = statusStruct.displayMode;
			status.toggleMode = statusStruct.toggleMode;
			status.tagging = statusStruct.tagging;

			_map_rvms.put(equipId, status);

		} else {
			_map_rvms.put(equipId, statusStruct);
		}

		return _map_rvms.get(key);
	}

	public static synchronized CVMS_Status saveCVMSMsg(String equipId, CVMS_Status statusStruct) {
		String key = getHashKey(equipId);
		if (_map_cvms.containsKey(key)) {
			CVMS_Status status = _map_cvms.get(key);
			status.pages = statusStruct.pages;
			status.displayMode = statusStruct.displayMode;
			status.toggleMode = statusStruct.toggleMode;
			status.tagging = statusStruct.tagging;

			_map_cvms.put(equipId, status);
		} else {
			_map_cvms.put(equipId, statusStruct);
		}

		return _map_cvms.get(key);
	}

	public static synchronized VMS1_Status saveVMS1Msg(String equipId, VMS1_Status statusStruct) {
		String key = getHashKey(equipId);
		if (_map_vms1.containsKey(key)) {
			VMS1_Status status = _map_vms1.get(key);

			status.pages = statusStruct.pages;
			status.displayMode = statusStruct.displayMode;
			status.endTime = statusStruct.endTime;
			status.messageMode = statusStruct.messageMode;
			status.schedule = statusStruct.schedule;
			status.ScrollingTime = statusStruct.ScrollingTime;
			status.startTime = statusStruct.startTime;
			status.toggleTime = statusStruct.toggleTime;
			status.tagging = statusStruct.tagging;
			_map_vms1.put(equipId, status);
		} else {
			// Construct a new PGSVMS_Page
			itransport.PGSVMS_Page[] pages = new itransport.PGSVMS_Page[0];
			statusStruct.pages = pages;
			_map_vms1.put(equipId, statusStruct);
		}

		return _map_vms1.get(key);
	}

	public static synchronized VMS2_Status saveVMS2Msg(String equipId, VMS2_Status statusStruct) {
		try {
			String key = getHashKey(equipId);
			if (_map_vms2.containsKey(key)) {
				VMS2_Status status = _map_vms2.get(key);

				status.pages = statusStruct.pages;
				status.displayMode = statusStruct.displayMode;
				status.endTime = statusStruct.endTime;
				status.messageMode = statusStruct.messageMode;
				status.schedule = statusStruct.schedule;
				status.ScrollingTime = statusStruct.ScrollingTime;
				status.startTime = statusStruct.startTime;
				status.toggleTime = statusStruct.toggleTime;
				status.tagging = statusStruct.tagging;

				_map_vms2.put(equipId, status);
			} else {
				// Construct a new PGSVMS_Page
				itransport.PGSVMS_Page[] pages = new itransport.PGSVMS_Page[0];
				statusStruct.pages = pages;
				_map_vms2.put(equipId, statusStruct);
			}

			return _map_vms2.get(key);
		} catch (Exception e) {
			log.error(e);
		}

		return new VMS2_Status();
	}

	public static synchronized RVMS_Status saveRVMSStatus(String equipID, String statusCode, RVMS_Status statusStruct) {
		String key = getHashKey(equipID);
		if (_map_rvms.containsKey(key)) {
			if (statusCode.equals(EquipmentHandling.RVMS_STATUS_CODE_VMS)) {
				RVMS_Status returnValue = _map_rvms.get(key);
				returnValue.displayMode = statusStruct.displayMode;
				returnValue.toggleMode = statusStruct.toggleMode;
				returnValue.pages = statusStruct.pages;
			} else if (statusCode.equals(EquipmentHandling.RVMS_STATUS_CODE_STATUS)) {
				RVMS_Status returnValue = _map_rvms.get(key);

				returnValue.vmsStat = statusStruct.vmsStat;
				returnValue.tagging = TaggingHandling.getTag(equipID).tagging;
			} else if (statusCode.equals(EquipmentHandling.RVMS_STATUS_CODE_DIM_LEVEL)) {
				RVMS_Status returnValue = _map_rvms.get(key);
				returnValue.dimLvl = statusStruct.dimLvl;
			} else if (statusCode.equals(EquipmentHandling.RVMS_STATUS_CODE_DIM_MODE)) {
				RVMS_Status returnValue = _map_rvms.get(key);
				returnValue.dimMode = statusStruct.dimMode;
			}

		} else {
			// Construct a new EAVMS_Page
			itransport.EAVMS_Page[] pages = new itransport.EAVMS_Page[0];
			statusStruct.pages = pages;
			_map_rvms.put(key, statusStruct);

		}
		return _map_rvms.get(key);
	}

	public static synchronized CVMS_Status saveCVMSStatus(String equipID, String statusCode, CVMS_Status statusStruct) {
		try {
			String key = getHashKey(equipID);
			if (_map_cvms.containsKey(key)) {
				if (statusCode.equals(EquipmentHandling.CVMS_STATUS_CODE_VMS)) {
					CVMS_Status returnValue = _map_cvms.get(key);
					returnValue.displayMode = statusStruct.displayMode;
					returnValue.toggleMode = statusStruct.toggleMode;
					returnValue.pages = statusStruct.pages;
				} else if (statusCode.equals(EquipmentHandling.CVMS_STATUS_CODE_STATUS)) {
					CVMS_Status returnValue = _map_cvms.get(key);
					returnValue.vmsStat = statusStruct.vmsStat;
					returnValue.tagging = TaggingHandling.getTag(equipID).tagging;
				} else if (statusCode.equals(EquipmentHandling.CVMS_STATUS_CODE_DIM_LEVEL)) {
					CVMS_Status returnValue = _map_cvms.get(key);
					returnValue.dimLvl = statusStruct.dimLvl;
				} else if (statusCode.equals(EquipmentHandling.CVMS_STATUS_CODE_DIM_MODE)) {
					CVMS_Status returnValue = _map_cvms.get(key);
					returnValue.dimMode = statusStruct.dimMode;
				}

			} else {
				// Construct a new PGSVMS_Page
				itransport.EAVMS_Page[] pages = new itransport.EAVMS_Page[0];
				statusStruct.pages = pages;
				_map_cvms.put(key, statusStruct);
			}

			return _map_cvms.get(key);
		} catch (Exception e) {
			log.error(e);
		}

		return new CVMS_Status();
	}

	public static synchronized VMS1_Status saveVMS1Status(String equipID, String statusCode, VMS1_Status statusStruct) {
		try {
			String key = getHashKey(equipID);
			if (_map_vms1.containsKey(key)) {
				VMS1_Status returnValue = _map_vms1.get(key);

				if (statusCode.equals(EquipmentHandling.VMS1_STATUS_CODE_STATUS)) {
					returnValue.vmsStat = statusStruct.vmsStat;
					returnValue.tagging = TaggingHandling.getTag(equipID).tagging;
				} else if (statusCode.equals(EquipmentHandling.VMS1_STATUS_CODE_BRIGHT_LEVEL)) {
					returnValue.brightLvl = statusStruct.brightLvl;
				} else if (statusCode.equals(EquipmentHandling.VMS1_STATUS_CODE_DIM_MODE)) {
					returnValue.dimMode = statusStruct.dimMode;
				}

			} else {
				// Construct a new PGSVMS_Page
				itransport.PGSVMS_Page[] pages = new itransport.PGSVMS_Page[0];
				statusStruct.pages = pages;
				_map_vms1.put(key, statusStruct);
			}
			return _map_vms1.get(key);
		} catch (Exception e) {
			log.error(e);
		}

		return new VMS1_Status();
	}

	public static synchronized VMS2_Status saveVMS2Status(String equipID, String statusCode, VMS2_Status statusStruct) {
		try {
			String key = getHashKey(equipID);
			if (_map_vms2.containsKey(key)) {
				VMS2_Status returnValue = _map_vms2.get(key);

				if (statusCode.equals(EquipmentHandling.VMS2_STATUS_CODE_STATUS)) {
					returnValue.vmsStat = statusStruct.vmsStat;
					returnValue.tagging = TaggingHandling.getTag(equipID).tagging;
				} else if (statusCode.equals(EquipmentHandling.VMS2_STATUS_CODE_BRIGHT_LEVEL)) {
					returnValue.brightLvl = statusStruct.brightLvl;
				} else if (statusCode.equals(EquipmentHandling.VMS2_STATUS_CODE_DIM_MODE)) {
					returnValue.dimMode = statusStruct.dimMode;
				}

			} else {
				itransport.PGSVMS_Page[] pages = new itransport.PGSVMS_Page[0];
				statusStruct.pages = pages;
				_map_vms2.put(key, statusStruct);
			}
			return _map_vms2.get(key);

		} catch (Exception e) {
			log.error(e);
		}

		return new VMS2_Status();
	}

	public static Map<String, EAEqt_Status> get_map() {
		return _map;
	}

	public static void set_map(Map<String, EAEqt_Status> _map) {
		EA_Equip_Status_Buffer._map = _map;
	}

	public static synchronized Boolean isOperational(String eqt_id) {
		try {
			String classId = GlobalVars.getClassID_EA(eqt_id);
			if (classId.equals("RVMS") || classId.equals("CVMS"))
				return (get(eqt_id).status == EA_STATUS_NORMAL);
			else if (classId.equals("VMS1") || classId.equals("VMS2"))
				return (get(eqt_id).status == PGS_STATUS_NORMAL);
			else
				return false;
		} catch (Exception e) {
			log.error(e);
			return false;
		}
	}

	public static synchronized Boolean isTagged(String eqt_id) {
		try {
			String classId = GlobalVars.getClassID_EA(eqt_id);
			if (classId.equals("RVMS") || classId.equals("CVMS"))
				return (get(eqt_id).tagging == EA_STATUS_MANUAL);
			else
				return false;
		} catch (Exception e) {
			log.error(e);
			return false;
		}
	}

	public static synchronized void updateCVMS_Tagging(String equipId) {
		CVMS_Status status = _map_cvms.get(equipId);
		if (status != null) {
			status.tagging = TaggingHandling.getTag(equipId).tagging;
		} else {
			status = new CVMS_Status();
			status.tagging = TaggingHandling.getTag(equipId).tagging;
			status.pages = new itransport.EAVMS_Page[0];
		}
	}

	public static synchronized void updateRVMS_Tagging(String equipId) {
		RVMS_Status status = _map_rvms.get(equipId);
		if (status != null) {
			status.tagging = TaggingHandling.getTag(equipId).tagging;
		} else {
			status = new RVMS_Status();
			status.tagging = TaggingHandling.getTag(equipId).tagging;
			status.pages = new itransport.EAVMS_Page[0];
		}
	}

	public static synchronized String getVMSStatusForRevertIP(String equipId) {

		if (EquipmentClassifier.isRVMSEquipment(equipId)) {
			RVMS_Status status = getRVMSStatus(equipId);
			if (status == null)
				return null;
			else
				return EAVMSMsgHandling.changeEARVMSCurrentStatustoIFMFormat(status);
		} else if (EquipmentClassifier.isCVMSEquipment(equipId)) {
			CVMS_Status status = getCVMSStatus(equipId);
			if (status == null)
				return null;
			else
				return EAVMSMsgHandling.changeEACVMSCurrentStatustoIFMFormat(status);
		}

		return null;
	}

	public static synchronized String getCVMSStatusForRevertIP(String equipId) {
		CVMS_Status status = getCVMSStatus(equipId);
		if (status == null)
			return null;
		else
			return EAVMSMsgHandling.changeEACVMSCurrentStatustoIFMFormat(status);
	}

	public static synchronized RVMS_Status getRVMSStatus(String equipId) {
		RVMS_Status status = _map_rvms.get(equipId);
		if (status != null) {
			status.tagging = TaggingHandling.getTag(equipId).tagging;
		} else {
			status = new RVMS_Status();
			status.tagging = TaggingHandling.getTag(equipId).tagging;
			status.pages = new itransport.EAVMS_Page[0];
			log.error("EA_Equip_Status_Buffer.getRVMSStatus. get status is null, equipID=" + equipId);
		}
		return status;
	}

	public static synchronized CVMS_Status getCVMSStatus(String equipId) {
		CVMS_Status status = _map_cvms.get(equipId);
		// Update Taggin gstatus
		if (status != null) {
			status.tagging = TaggingHandling.getTag(equipId).tagging;
		} else {
			status = new CVMS_Status();
			status.tagging = TaggingHandling.getTag(equipId).tagging;
			status.pages = new itransport.EAVMS_Page[0];
			log.error("EA_Equip_Status_Buffer.getCVMSStatus. get status is null, equipID=" + equipId);
		}
		return status;
	}

	public static synchronized VMS1_Status getVMS1Status(String equipId) {
		VMS1_Status status = _map_vms1.get(equipId);

		if (status != null) {
			status.tagging = TaggingHandling.getTag(equipId).tagging;
		} else {
			status = new VMS1_Status();
			status.tagging = TaggingHandling.getTag(equipId).tagging;
			status.pages = new itransport.PGSVMS_Page[0];
			log.error("EA_Equip_Status_Buffer.getVMS1Status. get status is null, equipID=" + equipId);
		}
		return status;
	}

	public static synchronized VMS2_Status getVMS2Status(String equipId) {
		VMS2_Status status = _map_vms2.get(equipId);

		if (status != null) {
			status.tagging = TaggingHandling.getTag(equipId).tagging;
		} else {
			status = new VMS2_Status();
			status.tagging = TaggingHandling.getTag(equipId).tagging;
			status.pages = new itransport.PGSVMS_Page[0];
			log.error("EA_Equip_Status_Buffer.getVMS2Status. get status is null, equipID=" + equipId);
		}
		return status;
	}

	public EA_Equip_Status_Buffer() {
		// sleepTime = Configs.getEA_EqtStatus_Buffer_SleepTime();
		// log.debug("EA_Equip_Status_Buffer: Sleep time =" + sleepTime);
		// Thread d = new Thread(this,"EA_Equip_Status_Buffer");
		// d.start();
	}

	public static Map<String, CVMS_Status> get_map_cvms() {
		return _map_cvms;
	}

	public static void set_map_cvms(Map<String, CVMS_Status> _map_cvms) {
		EA_Equip_Status_Buffer._map_cvms = _map_cvms;
	}

	public static Map<String, RVMS_Status> get_map_rvms() {
		return _map_rvms;
	}

	public static void set_map_rvms(Map<String, RVMS_Status> _map_rvms) {
		EA_Equip_Status_Buffer._map_rvms = _map_rvms;
	}

	public static Map<String, VMS1_Status> get_map_vms1() {
		return _map_vms1;
	}

	public static void set_map_vms1(Map<String, VMS1_Status> _map_vms1) {
		EA_Equip_Status_Buffer._map_vms1 = _map_vms1;
	}

	public static Map<String, VMS2_Status> get_map_vms2() {
		return _map_vms2;
	}

	public static void set_map_vms2(Map<String, VMS2_Status> _map_vms2) {
		EA_Equip_Status_Buffer._map_vms2 = _map_vms2;
	}

}
