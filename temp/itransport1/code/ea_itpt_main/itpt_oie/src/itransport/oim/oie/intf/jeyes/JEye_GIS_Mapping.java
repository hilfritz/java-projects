package itransport.oim.oie.intf.jeyes;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import javax.management.InstanceNotFoundException;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.ErrorHandling;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: When a JEye alarm comes, OIE should set udpate GIS table, so GIS
 * can show the alarms on IW
 * </p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

class JEye_GIS_Mapping_Wrapper {
	String eqt_type;
	String table;
	String field;
	String key_field;

	JEye_GIS_Mapping_Wrapper(String eqt_type, String table, String field, String key_field) {
		this.eqt_type = eqt_type;
		this.table = table;
		this.field = field;
		this.key_field = key_field;
	}
}

public class JEye_GIS_Mapping {
	private static Logger log = Logger.getLogger(JEye_GIS_Mapping.class);
	static Map<String, JEye_GIS_Mapping_Wrapper> _map = new HashMap<String, JEye_GIS_Mapping_Wrapper>();

	static {
		// Equipment ID, Equipment Type, Database Table, Field, Key Name
		_map.put("JE_CAM_",
				new JEye_GIS_Mapping_Wrapper("Surveillance Camera", "GIS_JE_PTZ_ATTR", "STATUS_PTZ", "CAMERA_ID"));
		_map.put("JE_ENU_", new JEye_GIS_Mapping_Wrapper("Encoder", "GIS_JE_PTZ_ATTR", "STATUS_ENU", "CAMERA_ID"));

		_map.put("JE_CS_01",
				new JEye_GIS_Mapping_Wrapper("Central Server", "GIS_SYS_HEALTH_CONN", "STATUS", "CONN_ID"));
		_map.put("JE_IWS_01",
				new JEye_GIS_Mapping_Wrapper("Intranet Web Server", "GIS_SYS_HEALTH_CONN", "STATUS", "CONN_ID"));
		_map.put("JE_BCS_01",
				new JEye_GIS_Mapping_Wrapper("Broadcast Station", "GIS_SYS_HEALTH_CONN", "STATUS", "CONN_ID"));
		_map.put("JE_ICS_01",
				new JEye_GIS_Mapping_Wrapper("Image Capturing Server", "GIS_SYS_HEALTH_CONN", "STATUS", "CONN_ID"));

		_map.put("JE_VFELS_01", new JEye_GIS_Mapping_Wrapper("Video FELS", "GIS_SYS_HEALTH_CONN", "STATUS", "CONN_ID"));
		_map.put("JE_ENS_01",
				new JEye_GIS_Mapping_Wrapper("Encoding Station 1", "GIS_SYS_HEALTH_CONN", "STATUS", "CONN_ID"));
		_map.put("JE_ENS_02",
				new JEye_GIS_Mapping_Wrapper("Encoding Station 2", "GIS_SYS_HEALTH_CONN", "STATUS", "CONN_ID"));
		_map.put("JE_ENS_03",
				new JEye_GIS_Mapping_Wrapper("Encoding Station 3", "GIS_SYS_HEALTH_CONN", "STATUS", "CONN_ID"));

		_map.put("JE_EIFELS_01",
				new JEye_GIS_Mapping_Wrapper("External Interface FELS", "GIS_SYS_HEALTH_CONN", "STATUS", "CONN_ID"));
		_map.put("JE_FWS_01",
				new JEye_GIS_Mapping_Wrapper("Firewall Server", "	GIS_SYS_HEALTH_CONN", "STATUS", "CONN_ID"));
		_map.put("JE_CUW_01",
				new JEye_GIS_Mapping_Wrapper("Client User Workstation 1", "GIS_SYS_HEALTH_CONN", "STATUS", "CONN_ID"));
		_map.put("JE_CUW_02",
				new JEye_GIS_Mapping_Wrapper("Client User Workstation 2", "GIS_SYS_HEALTH_CONN", "STATUS", "CONN_ID"));
		_map.put("JE_CUW_03",
				new JEye_GIS_Mapping_Wrapper("Client User Workstation 3", "GIS_SYS_HEALTH_CONN", "STATUS", "CONN_ID"));
		_map.put("JE_DVR_01",
				new JEye_GIS_Mapping_Wrapper("Digital Video Recorder", "GIS_SYS_HEALTH_CONN", "STATUS", "CONN_ID"));

		_map.put("JE_RSW_01",
				new JEye_GIS_Mapping_Wrapper("Layer 3 Router Switch", "GIS_SYS_HEALTH_NODE", "STATUS", "SYS_ID"));

		_map.put("JE_CONC_01",
				new JEye_GIS_Mapping_Wrapper("Concentrator 1", "GIS_SYS_HEALTH_NODE", "STATUS", "SYS_ID"));
		_map.put("JE_SM_01", new JEye_GIS_Mapping_Wrapper("Video Manager", "GIS_SYS_HEALTH_CONN", "STATUS", "CONN_ID"));
		_map.put("JE_WS_01",
				new JEye_GIS_Mapping_Wrapper("Configuration Workstation", "GIS_SYS_HEALTH_CONN", "STATUS", "CONN_ID"));
		_map.put("JE_IT_SLNK", new JEye_GIS_Mapping_Wrapper("Socket link between itransport & jeyes",
				"GIS_SYS_HEALTH_CONN", "STATUS", "CONN_ID"));
		_map.put("JE_IT_CLNK", new JEye_GIS_Mapping_Wrapper("Corba link between itransport & jeyes",
				"GIS_SYS_HEALTH_CONN", "STATUS", "CONN_ID"));
		_map.put("JE_IT_JLNK", new JEye_GIS_Mapping_Wrapper("JDBC link between itransport & jeyes",
				"GIS_SYS_HEALTH_CONN", "STATUS", "CONN_ID"));

		_map.put("JE_UPSAD_01",
				new JEye_GIS_Mapping_Wrapper("UPS Alarm Detection Unit", "GIS_SYS_HEALTH_CONN", "STATUS", "CONN_ID"));

		_map.put("JE_NSW_01",
				new JEye_GIS_Mapping_Wrapper("24 Port Network Switch", "GIS_SYS_HEALTH_NODE", "STATUS", "SYS_ID"));
	}

	/**
	 * get table name, field name and key name (equipmnet id) of a given jeye
	 * equipment
	 * 
	 * @param eqt_id String
	 * @throws Exception
	 * @return String[]
	 */
	private static JEye_GIS_Mapping_Wrapper getTableAndField(String eqt_id) throws InstanceNotFoundException {
		if (eqt_id.startsWith("JE_CAM_"))
			return getTableAndField_Internal("JE_CAM_");
		else if (eqt_id.startsWith("JE_ENU_"))
			return getTableAndField_Internal("JE_ENU_");
		else
			return getTableAndField_Internal(eqt_id);
	}

	private static JEye_GIS_Mapping_Wrapper getTableAndField_Internal(String eqt_id) throws InstanceNotFoundException {
		JEye_GIS_Mapping_Wrapper wrapper = _map.get(eqt_id);
		if (wrapper == null) {
			throw new InstanceNotFoundException("No Table And Field Found For Equipment=" + eqt_id);
		} else
			return wrapper;
	}

	/**
	 * clear the status field in table when an alarm is cleared
	 * 
	 * @param eqt_id String
	 */
	public static void resetGISTalbe(String eqt_id) throws InstanceNotFoundException {
		JEye_GIS_Mapping_Wrapper wrapper = getTableAndField(eqt_id);
		String tableName = wrapper.table;
		String fieldName = wrapper.field;
		String key_field = wrapper.key_field;

		// there is no record for encoders, they use same eqt id as camera, so
		// here we change encoder
		// id (JE_ENU_xxxxx to camera id JE_CAM_xxxxx)
		if (eqt_id.startsWith("JE_ENU_")) {
			eqt_id = "JE_CAM_" + eqt_id.substring(7);
		}

		updateTableField(eqt_id, tableName, fieldName, key_field, 0);// 0--to
																		// clear
																		// the
																		// status
																		// (means
																		// no
																		// alarm)
	}

	/**
	 * set the status field in the table when an alarm comes
	 * 
	 * @param eqt_id String
	 */
	public static void setGISTalbe(String eqt_id) throws InstanceNotFoundException {
		JEye_GIS_Mapping_Wrapper wrapper = getTableAndField(eqt_id);
		String tableName = wrapper.table;
		String fieldName = wrapper.field;
		String key_field = wrapper.key_field;

		// there is no record for encoders, they use same eqt id as camera, so
		// here we change encoder
		// id (JE_ENU_xxxxx to camera id JE_CAM_xxxxx)
		if (eqt_id.startsWith("JE_ENU_")) {
			eqt_id = "JE_CAM_" + eqt_id.substring(7);
		}

		updateTableField(eqt_id, tableName, fieldName, key_field, 1); // 1--to
																		// set
																		// the
																		// status
																		// (means
																		// an
																		// alarm)
	}

	private static void updateTableField(String eqt_id, String tableName, String fieldName, String key_field,
			int value) {
		String sql = "UPDATE gisdbo." + tableName + " SET " + fieldName + " =? WHERE " + key_field + " =?";

		PreparedStatement st = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			st = conn.prepareStatement(sql);
			st.setInt(1, value);
			st.setString(2, eqt_id);
			st.executeUpdate();
		} catch (Exception e) {
			ErrorHandling.DBError("SQL Clause=" + sql, e);
		} finally {
			DB_Connection.close(st);
			DB_Connection.close(conn);
		}
	}

	public synchronized static int getMapSize() {
		return _map.size();
	}

	public synchronized static void init() {
		Connection conn = null;
		final String sql = "select a.EQPT_CODE as EQPT_CODE, a.EQPT_TYP as EQPT_TYP, "
				+ "a.EQUIPMENT_DESCRIPTION as EQUIPMENT_DESCRIPTION from JEYES_EQUIPMENT a, JEYES_SYS_HEALTH_CONN b "
				+ "where a.EQPT_CODE = b.EQPT_CODE order by EQPT_CODE asc";
		PreparedStatement pst = null;
		ResultSet rs = null;
		log.info("Retrieve data from DB table: JEYES_EQUIPMENT, JEYES_SYS_HEALTH_CONN");
		try {
			conn = DB_Connection.getOperationConnection();
			pst = conn.prepareStatement(sql);
			rs = pst.executeQuery();

			while (rs.next()) {
				String eqptCode = rs.getString("EQPT_CODE");
				String desc = rs.getString("EQUIPMENT_DESCRIPTION");

				log.debug("eqptCode=" + eqptCode + ", desc=" + desc);
				_map.put(eqptCode, new JEye_GIS_Mapping_Wrapper(desc, "GIS_SYS_HEALTH_CONN", "STATUS", "CONN_ID"));
			}
			log.info("Successfully retrieve data from DB table: JEYES_EQUIPMENT, JEYES_SYS_HEALTH_CONN");
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
			DB_Connection.close(conn);
		}
	}

}
