package itransport.oim.oie.util.sys;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.db.ope.DB_Health_Status;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The buffer to hold current status (down/up) of every system ID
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

public class System_Status_Buffer {
	private static Logger log = Logger.getLogger(System_Status_Buffer.class);
	private final Map<String, Integer> _status_buffer = new HashMap<String, Integer>();
	private final Integer STATUS_GOOD = new Integer(DB_Health_Status.STATUS_GOOD);
	private final Integer STATUS_BAD = new Integer(DB_Health_Status.STATUS_BAD);

	public System_Status_Buffer() {
		String[] sys_ids = System_ID.getAllSystemIDs();
		for (int i = 0; i < sys_ids.length; i++) {

			if (sys_ids[i].equalsIgnoreCase(System_ID.OI_ENGINE))
				continue;

			saveStatusToBuffer(sys_ids[i], STATUS_BAD);
			saveStatusToDB(sys_ids[i], STATUS_BAD);
		}

		String[] iw_ids = System_ID.getAllIWIDs();
		for (int i = 0; i < iw_ids.length; i++) {
			saveStatusToBuffer(iw_ids[i], STATUS_BAD);
			saveStatusToDB(iw_ids[i], STATUS_BAD);
		}

		// DB and OIE are always up when init
		saveStatusToBuffer(System_ID.OI_ENGINE, STATUS_GOOD);
		saveStatusToDB(System_ID.OI_ENGINE, STATUS_GOOD);
		saveStatusToBuffer(System_ID.OIE_DB, STATUS_GOOD);
		saveStatusToDB(System_ID.OIE_DB, STATUS_GOOD);

		// init EA Subsystem
		String[] ea_ids = System_ID.getEASubsystemIDs();
		for (int i = 0; i < ea_ids.length; i++) {
			saveStatusToBuffer(ea_ids[i], STATUS_BAD);
			saveStatusToDB(ea_ids[i], STATUS_BAD);
		}
	}

	/**
	 * save the status into buffer only when it is different from the old one
	 * 
	 * @param system_id String
	 * @param status    Integer
	 * @return boolean, true when save into buffer (means the new status is
	 *         different from the old one. false when the 2 values are equal so no
	 *         save action happend
	 */
	private boolean saveStatusToBuffer(String system_id, Integer status) {
		synchronized (_status_buffer) {
			Integer old_status = _status_buffer.get(system_id);
			if (!status.equals(old_status)) {
				if (log.isInfoEnabled()) {
					StringBuffer message = new StringBuffer("System ID=").append(system_id).append(", New Status=")
							.append(status);

					// Print stack in case of status changing to bad
					if (STATUS_BAD.equals(status)) {
						StackTraceElement[] trace = Thread.currentThread().getStackTrace();
						for (int i = 2; i < trace.length; i++)
							message.append("\n\tat ").append(trace[i]);
					}
					log.info(message);
				}
				_status_buffer.put(system_id, status);
				return true;
			} else
				return false;
		}
	}

	private void saveStatusToDB(String system_id, Integer status) {
		log.debug("System_Status_Buffer.saveStatusToDB() Start, System ID=" + system_id + ", Status=" + status);

		try {
			DB_Health_Status.saveTo_GIS_SYS_HEALTH_CONN(System.currentTimeMillis(), status.shortValue(), system_id);
		} catch (SQLException e) {
			log.warn(e);
		}
		log.debug("System_Status_Buffer.saveStatusToDB() End, System ID=" + system_id);
	}

	/**
	 * return true only when status is different from the value old status
	 * 
	 * @param system_id String
	 * @param msg       String
	 * @return boolean
	 */
	public boolean statusChangedToBad(String system_id, String msg) {
		// action taken only when status changed
		if (saveStatusToBuffer(system_id, STATUS_BAD)) { // status is changed
			saveStatusToDB(system_id, STATUS_BAD);
			informAllCCMs(system_id, DB_Health_Status.STATUS_BAD, msg);
			return true; // status changed
		} else {
			return false; // no status changed
		}
	}

	// For EA Subsystem only
	public boolean statusChangedToBad(String system_id) {
		// action taken only when status changed
		if (saveStatusToBuffer(system_id, STATUS_BAD)) { // status is changed
			saveStatusToDB(system_id, STATUS_BAD);
			return true; // status changed
		} else {
			return false; // no status changed
		}
	}

	public boolean statusChangedToGood(String system_id) {
		// action taken only when status changed
		if (saveStatusToBuffer(system_id, STATUS_GOOD)) { // status changed
			log.debug("system_id=" + system_id + ", change system status=true, change to=" + STATUS_GOOD);
			saveStatusToDB(system_id, STATUS_GOOD);
			return true;
		} else {
			log.debug("system_id=" + system_id + ", change system status=false, change to=" + STATUS_GOOD);
			return false; // no status changed
		}
	}

	// For EA Subsystem only

	public boolean statusChangedToGood(String system_id, String msg) {
		// action taken only when status changed
		if (saveStatusToBuffer(system_id, STATUS_GOOD)) { // status changed
			saveStatusToDB(system_id, STATUS_GOOD);
			informAllCCMs(system_id, DB_Health_Status.STATUS_GOOD, msg);
			return true;
		} else {
			return false; // no status changed
		}
	}

	public void statusChanged(String system_id, String msg, short status) {
		// action taken only when status changed
		if (saveStatusToBuffer(system_id, new Integer(status))) {
			saveStatusToDB(system_id, new Integer(status));
			informAllCCMs(system_id, status, msg);
		}
	}

	public void informIWSystemStatus() {
		short status;
		String msg;
		String sysid;

		// emas interface
		sysid = System_ID.EMAS_INTERFACE1;
		if (isStatusGood(sysid)) {
			status = DB_Health_Status.STATUS_GOOD;
			msg = "EMAS Interface Up";
		} else {
			status = DB_Health_Status.STATUS_BAD;
			msg = "EMAS Interface Down";
		}
		informAllCCMs(sysid, status, msg);

		// emas interface2
		sysid = System_ID.EMAS_INTERFACE2;
		if (isStatusGood(sysid)) {
			status = DB_Health_Status.STATUS_GOOD;
			msg = "EMAS Interface2 Up";
		} else {
			status = DB_Health_Status.STATUS_BAD;
			msg = "EMAS Interface2 Down";
		}
		informAllCCMs(sysid, status, msg);

		// emas
		sysid = System_ID.EMAS;
		if (isStatusGood(sysid)) {
			status = DB_Health_Status.STATUS_GOOD;
			msg = "EMAS Up";
		} else {
			status = DB_Health_Status.STATUS_BAD;
			msg = "EMAS Down";
		}
		informAllCCMs(sysid, status, msg);

		// glide interface
		sysid = System_ID.GLIDE_INTERFACE;
		if (isStatusGood(sysid)) {
			status = DB_Health_Status.STATUS_GOOD;
			msg = "Glide Interface Up";
		} else {
			status = DB_Health_Status.STATUS_BAD;
			msg = "Glide Interface Down";
		}
		informAllCCMs(sysid, status, msg);

		// glide
		sysid = System_ID.GLIDE;
		if (isStatusGood(sysid)) {
			status = DB_Health_Status.STATUS_GOOD;
			msg = "GLIDE Up";
		} else {
			status = DB_Health_Status.STATUS_BAD;
			msg = "GLIDE Down";
		}
		informAllCCMs(sysid, status, msg);

		// TEM
		sysid = System_ID.TEM;
		if (isStatusGood(sysid)) {
			status = DB_Health_Status.STATUS_GOOD;
			msg = "Inference Up";
		} else {
			status = DB_Health_Status.STATUS_BAD;
			msg = "Inference Down";
		}
		informAllCCMs(sysid, status, msg);

	}

	public void informDEM(String system_id, boolean status) {
		// dem only works in platform
		if (GlobalVars.isPlatformMode()) {
			CorbaClientDEM.OD_SystemStatus(system_id, status);
		}
	}

	private void informAllCCMs(String system_id, short status, String error_msg) {
		if (error_msg == null) {
			error_msg = "Error Message Not Available (null)";
		}

		int down_node = DB_Health_Status.getDownNodesCount();
		int down_comm = DB_Health_Status.getDownCommCount();

		itransport.SystemProblemStruct data = new itransport.SystemProblemStruct(system_id, status, error_msg,
				(short) (down_node + down_comm));
		CorbaEventChannel.informAllCCM(data);
		log.debug("System ID=" + system_id + ", status=" + status);
	}

	public short getStatus(String conn_id) {
		Integer ret = _status_buffer.get(conn_id);
		if (ret != null)
			return ret.shortValue();
		else {
			log.error("System_Status_Buffer.getStatus(), Invalid System ID=" + conn_id);
			return DB_Health_Status.STATUS_BAD;
		}
	}

	public boolean isStatusGood(String conn_id) {
		synchronized (_status_buffer) {
			Integer ret = _status_buffer.get(conn_id);
			if (ret != null) {
				return ret.shortValue() == DB_Health_Status.STATUS_GOOD;
			}
		}
		log.error("System_Status_Buffer.isStatusGood(), Invalid System ID=" + conn_id);
		return false;
	}

	public boolean isEMASStatusGood() {
		return isStatusGood(System_ID.EMAS) && isStatusGood(System_ID.EMAS_INTERFACE1);
	}

	public boolean isGlideStatusGood() {
		return isStatusGood(System_ID.GLIDE) && isStatusGood(System_ID.GLIDE_INTERFACE);
	}

	public boolean isDEMStatusGood() {
		return isStatusGood(System_ID.DEM);
	}

	public boolean isTEMStatusGood() {
		return isStatusGood(System_ID.DEM) && isStatusGood(System_ID.TEM);
	}

	public boolean isUMHStatusGood() {
		return isStatusGood(System_ID.UMH) && isStatusGood(System_ID.UMH_INTERFACE);
	}

	public boolean isEAStatusGood() {
		return isStatusGood(System_ID.EA) && isStatusGood(System_ID.EA_INTERFACE);
	}

	public long getOIEUpTime_Platform() {
		try {
			Timestamp f = DB_Health_Status.getOIEUpTime_Platform();
			return f.getTime();
		} catch (SQLException e) {
			log.warn(e);
			return 0;
		}
	}

//	public long getOIEUpTime_Fallback() {
//		try {
//			Timestamp f = DB_Health_Status.getOIEUpTime_Fallback();
//			return f.getTime();
//		} catch (SQLException e) {
//			log.warn(e);
//			return 0;
//		}
//	}

	// added for KPE, Sep. 08, 2005, Chen Gang
	public boolean isKPEStatusGood() {
		return isStatusGood(System_ID.KPE_MCE) && isStatusGood(System_ID.KPE_MCE_INTERFACE);
	}

	// added for KPE, Sep. 08, 2005, end

	public boolean isSTStatusGood() {
		return isStatusGood(System_ID.ST) && isStatusGood(System_ID.ST_INTERFACE);
	}

	// ////////////////////ver ERS - flag of ERS Link///////////////////
	public boolean isERSStatusGood() {
		return isStatusGood(System_ID.ERS) && isStatusGood(System_ID.ERS_INTERFACE);
	}
	// ///////////////////////////////////////////////////////////////////////

}
