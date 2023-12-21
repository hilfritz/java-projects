package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.Reading_Alarm_Fire;
import itransport.Reading_Alarm_PMCS;
import itransport.Reading_Alarm_ST;
import itransport.Tech_Alarm_EMAS;
import itransport.Tech_Alarm_ERS;
import itransport.Tech_Alarm_GLIDE;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;
import itransportEA.TechAlarmData;

/*
 * <p>Title: </p>
 * <p>Description: Read description for EMAS and GLIDE tech alarm</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Chen Gang
 * @version 1.0, Sep. 16, 2003
 */

public class DB_Alarm_Desc {

	private static Logger log = Logger.getLogger(DB_Alarm_Desc.class);

	private static Map<String, String> _descEMAS = new HashMap<String, String>(); // eqt
																					// type
																					// +
																					// alarm
																					// code
																					// as
																					// key
	private static Map<Integer, String> _descGLIDE = new HashMap<Integer, String>(); // alarm
																						// code
																						// as
																						// key
	private static Map<String, String> _descERS = new HashMap<String, String>(); // ver
																					// ERS
																					// ->
																					// alarm
																					// code
																					// as
																					// key

	// ST oct 2010: added for EA
	private static Map<String, String> _descEA = new HashMap<String, String>(); // eqt
																				// type
																				// +
																				// alarm
																				// code
																				// as
																				// key
	private static Map<String, String> _EA_umh_problem_code = new HashMap<String, String>(); // eqt
																								// type
																								// +
																								// alarm
																								// code
																								// as
																								// key

	private static final String INVALID_DESC = "";

	/**
	 * to read description into Map for fast access
	 */
	public static void init() {
		initForEMAS();
		initForGLIDE();
		// ST oct 2010: added for EA
		initForEA();
		initForUMHProblemCodeForEA();

		if (GlobalVars.isPlatformMode()) {
			initForERS(); /* ver ERS */
		}
	}

	// ST oct 2010: added for EA
	private static void initForEA() {
		// read all desc of ea alarm
		final String sql = "SELECT ALARM_DESC, EQT_TYPE, ALARM_CODE FROM dbo.EAC_TECH_ALARM_DESC";

		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			log.info("Retrieve data from DB table: dbo.EAC_TECH_ALARM_DESC");
			con = DB_Connection.getOperationConnection();
			pst = con.prepareStatement(sql);
			rs = pst.executeQuery();
			while (rs.next()) {
				String desc = GlobalVars.ChangeNull(rs.getString("ALARM_DESC"));
				String eqtType = GlobalVars.ChangeNull(rs.getString("EQT_TYPE"));
				String alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_CODE"));
				_descEA.put(eqtType.toUpperCase() + alarmCode.toUpperCase(), desc);
			} // while(rs.next())
			log.info("Successfully retrieve data from DB table: dbo.EAC_TECH_ALARM_DESC");
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
			DB_Connection.close(con);
		}
	}

	// Mar 2011
	private static void initForUMHProblemCodeForEA() {
		// read all desc of ea alarm
		final String sql = "SELECT FAILURE_CLASS, ALARM_CODE, UMH_PROBLEMCODE FROM dbo.UMH_PROBLEMCODE_EA";

		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			log.info("Retrieve data from DB table: dbo.UMH_PROBLEMCODE_EA");
			con = DB_Connection.getOperationConnection();
			pst = con.prepareStatement(sql);
			rs = pst.executeQuery();
			while (rs.next()) {
				String failureClass = GlobalVars.ChangeNull(rs.getString("FAILURE_CLASS"));
				String alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_CODE"));
				String problemCode = GlobalVars.ChangeNull(rs.getString("UMH_PROBLEMCODE"));
				_EA_umh_problem_code.put(failureClass.toUpperCase() + alarmCode.toUpperCase(), problemCode);
			} // while(rs.next())
			log.info("Successfully retrieve data from DB table: dbo.UMH_PROBLEMCODE_EA");
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
			DB_Connection.close(con);
		}
	}

	private static void initForEMAS() {
		// read all desc of emas alarm
		final String sql = "SELECT ALARM_DESC, EQT_TYPE, ALARM_CODE FROM dbo.EMAS_TECH_ALARM_DESC";

		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			log.info("Retrieve data from DB table: dbo.EMAS_TECH_ALARM_DESC");
			con = DB_Connection.getOperationConnection();
			pst = con.prepareStatement(sql);
			rs = pst.executeQuery();
			while (rs.next()) {
				String desc = GlobalVars.ChangeNull(rs.getString("ALARM_DESC"));
				String eqtType = GlobalVars.ChangeNull(rs.getString("EQT_TYPE"));
				String alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_CODE"));
				_descEMAS.put(eqtType.toUpperCase() + alarmCode.toUpperCase(), desc);
			} // while(rs.next())
			log.info("Successfully retrieve data from DB table: dbo.EMAS_TECH_ALARM_DESC");
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
			DB_Connection.close(con);
		}
	}

	private static void initForGLIDE() {
		final String sql = "SELECT ALARM_DESC, ALARM_CODE FROM dbo.GLIDE_TECH_ALARM_DESC";

		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			log.info("Retrieve data from DB table: dbo.GLIDE_TECH_ALARM_DESC");
			con = DB_Connection.getOperationConnection();
			pst = con.prepareStatement(sql);
			rs = pst.executeQuery();
			while (rs.next()) {
				String desc = GlobalVars.ChangeNull(rs.getString("ALARM_DESC"));
				int alarmCode = rs.getInt("ALARM_CODE");
				_descGLIDE.put(new Integer(alarmCode), desc);
			} // while(rs.next())
			log.info("Successfully retrieve data from DB table: dbo.GLIDE_TECH_ALARM_DESC");
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
			DB_Connection.close(con);
		}
	}

	// ////////////////////////ver ERS///////////////////////////
	private static void initForERS() {
		final String sql = "SELECT ALARM_DESC, ALARM_CODE FROM dbo.ERS_TECH_ALARM_DESC";

		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			log.info("Retrieve data from DB table: dbo.ERS_TECH_ALARM_DESC");
			con = DB_Connection.getOperationConnection();
			pst = con.prepareStatement(sql);
			rs = pst.executeQuery();
			while (rs.next()) {
				String desc = GlobalVars.ChangeNull(rs.getString("ALARM_DESC"));
				String alarmCode = GlobalVars.ChangeNull(rs.getString("ALARM_CODE"));
				_descERS.put(alarmCode, desc);
			} // while(rs.next())
			log.info("Successfully retrieve data from DB table: dbo.ERS_TECH_ALARM_DESC");
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
			DB_Connection.close(con);
		}
	}

	// ////////////////////////////////////////////////////////////

	// get description of an EMAS alarm
	public static String getDesc(Tech_Alarm_EMAS alarm) {
		String temp = getDesc(alarm.equipmentId, alarm.alarmCode);
		if (temp != null) {
			return temp;
		} else {
			log.warn("Alarm Description Not Found For Alarm=" + alarm.toString());
			return INVALID_DESC;
		}
	}

	// get description of an EA alarm
	public static String getDesc(TechAlarmData alarm) {
		String temp = getDesc(alarm.equipID, alarm.alarmCode);
		if (temp != null) {
			return temp;
		} else {
			log.warn("EA Alarm Description Not Found For Alarm=" + alarm.toString());
			return INVALID_DESC;
		}
	}

	public static String getDesc(Reading_Alarm_PMCS alarm) {
		String temp = getDesc(alarm.equipmentId, alarm.alarmCode);
		if (temp != null) {
			return temp;
		} else {
			log.warn("Alarm Description Not Found For Alarm=" + alarm.toString());
			return INVALID_DESC;
		}
	}

	public static String getDesc(Reading_Alarm_ST alarm) {
		String temp = getDesc(alarm.equipmentId, alarm.alarmCode);
		if (temp != null) {
			return temp;
		} else {
			log.warn("Alarm Description Not Found For Alarm=" + alarm.toString());
			return INVALID_DESC;
		}
	}

	public static String getDesc(Reading_Alarm_Fire alarm) {
		String temp = getDesc(alarm.equipmentId, alarm.alarmCode);
		if (temp != null) {
			return temp;
		} else {
			log.warn("Alarm Description Not Found For Alarm=" + alarm.toString());
			return INVALID_DESC;
		}
	}

	public static String getDescByEqtID(String eqt_id, String alarm_code) {
		String temp = getDesc(eqt_id, alarm_code);
		if (temp != null) {
			return temp;
		} else {
			log.warn("Alarm Description Not Found For Equipment ID=" + eqt_id + ", Alarm Code=" + alarm_code);
			return INVALID_DESC;
		}
	}

	private static String getDesc(String eqt_id, String alarm_code) {
		try {
			String eqt_type = GlobalVars.getClassID(eqt_id);
			return updateDescriptionHBB(eqt_id, alarm_code,
					_descEMAS.get(eqt_type.toUpperCase() + alarm_code.toUpperCase()));
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return null;
		}
	}

	private static String updateDescriptionHBB(String eqtId, String alarmCode, String desc) {
		String output = null;
		try {
			if ("hbb".equalsIgnoreCase(GlobalVars.getClassID(eqtId))
					&& ("dst".equalsIgnoreCase(alarmCode) || "dss".equalsIgnoreCase(alarmCode))) {

				String prefix = "";
				if (eqtId.lastIndexOf("_vt11") != -1) {
					prefix = "VT11/VT12 ";
				} else if (eqtId.lastIndexOf("_vt21") != -1) {
					prefix = "VT21/VT22 ";
				} else if (eqtId.lastIndexOf("_vt31") != -1) {
					prefix = "VT31/VT32 ";
				} else if (eqtId.lastIndexOf("_vt41") != -1) {
					prefix = "VT41/VT42 ";
				} else if (eqtId.lastIndexOf("_vt51") != -1) {
					prefix = "VT51/VT52 ";
				}

				output = prefix + desc;
			} else {
				output = desc;
			}
		} catch (Exception ex) {
			log.error("updateDescriptionHBB eqtId=" + eqtId + ", alarmCode=" + alarmCode + ", desc=" + desc, ex);
			output = desc;
		}
		return output;
	}

	public static String getUMHProblemCodeForEA(String failureClass, int alarmCode) {
		try {
			return _EA_umh_problem_code.get(failureClass.toUpperCase() + String.valueOf(alarmCode).toUpperCase());
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return null;
		}
	}

	// get description of an EA alarm
	public static String getDesc(String eqtId, int alarmCode) {
		try {
			String eqtType = GlobalVars.getClassID_EA(eqtId);
			return _descEA.get(eqtType.toUpperCase() + String.valueOf(alarmCode).toUpperCase());
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return null;
		}
	}

	public static String getDescFromDB(String eqtId, int alarmCode) {

		String eqtType = GlobalVars.getClassID_EA(eqtId);
		log.debug("DB_Alarm_Desc.getDescFromDB =" + eqtType + ", alarmCode=" + alarmCode);
		final String sql = "SELECT ALARM_DESC FROM dbo.EAC_TECH_ALARM_DESC " + "where EQT_TYPE =? and ALARM_CODE=?";

		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		String desc = "No Matching Alarm Code";
		try {
			con = DB_Connection.getOperationConnection();
			pst = con.prepareStatement(sql);
			pst.setString(1, eqtType);
			pst.setString(2, String.valueOf(alarmCode));
			rs = pst.executeQuery();
			while (rs.next()) {
				desc = GlobalVars.ChangeNull(rs.getString("ALARM_DESC"));
				_descEA.put(eqtType + alarmCode, desc);
			} // while(rs.next())

		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
			DB_Connection.close(con);
		}

		return desc;

	}

	public static String getDesc(Tech_Alarm_GLIDE alarm) {
		String temp = _descGLIDE.get(new Integer(alarm.alarm_type));
		if (temp != null) {
			return temp;
		} else {
			log.warn("Alarm Description Not Found For Alarm=" + alarm.toString());
			return INVALID_DESC;
		}

		// String sql =
		// "SELECT ALARM_DESC FROM dbo.GLIDE_TECH_ALARM_DESC WHERE ALARM_CODE=?";
		//
		// Connection con = null;
		// PreparedStatement pst = null;
		// ResultSet rs = null;
		// try {
		// con = DB_Connection.getOperationConnection();
		// pst = con.prepareStatement(sql);
		// pst.setInt(1, alarm.alarm_type);
		// rs = pst.executeQuery();
		// if (rs.next()) {
		// String temp = rs.getString("ALARM_DESC");
		// if (temp != null)
		// return temp;
		// } //if(rs.next())
		// log.warn("GLIDE Alarm Desc not Found for Alarm Code=" +
		// alarm.alarm_type);
		// return "";
		// } //try
		// catch (SQLException e) {
		// ErrorHandling.DBError(e);
		// return "";
		// }
		// finally {
		// DB_Connection.closeOpe(con);
		// DB_Connection.close(pst);
		// DB_Connection.close(rs);
		// }
	}

	// /////////////////////ver ERS -> get DESC//////////////////
	public static String getDesc(Tech_Alarm_ERS alarm) {
		String temp = getDesc_ERS(alarm.alarmCode);
		if (temp != null) {
			return temp;
		} else {
			log.warn("Alarm Description Not Found For Alarm=" + alarm.toString());
			return INVALID_DESC;
		}
	}

	private static String getDesc_ERS(String alarm_code) {
		try {
			return _descERS.get(alarm_code);
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return null;
		}
	}
	// //////////////////////////////////////////////////////////

}
