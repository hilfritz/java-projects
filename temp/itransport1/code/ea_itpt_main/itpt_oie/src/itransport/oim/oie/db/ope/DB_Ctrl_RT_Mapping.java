package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.oim.oie.rtattr.RTAttributeMappingItem;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: STEE-InfoComm
 * </p>
 * 
 * @author H.B.
 * @version 6.30 - RT monitoring
 */

public class DB_Ctrl_RT_Mapping {

	private static Logger log = Logger.getLogger(DB_Ctrl_RT_Mapping.class);

	private static Map<String, List<RTAttributeMappingItem>> _map = new HashMap<String, List<RTAttributeMappingItem>>();

	public static boolean init() {
		_map.clear();

		// put all record into buffer (CLASS_ID +","+CTRL_CODE as key)
		final String sql = "SELECT CLASS_ID, CTRL_CODE, ATTR_CODE, THRESHOLD FROM dbo.CTRL_ATTR_MAPPING";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<RTAttributeMappingItem> list = null;//
		log.info("Retrieve data from DB table: dbo.CTRL_ATTR_MAPPING");
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				String _class_id = GlobalVars.ChangeNull(rs.getString("CLASS_ID"));
				String _ctrl_code = GlobalVars.ChangeNull(rs.getString("CTRL_CODE"));
				String _attr_code = GlobalVars.ChangeNull(rs.getString("ATTR_CODE"));
				int _threshold = rs.getInt("THRESHOLD");

				String key = makeKey(_class_id, _ctrl_code);
				RTAttributeMappingItem _item = makeItem(_class_id, _ctrl_code, _attr_code, _threshold);

				if (_map.containsKey(key)) { // key already exists
					list = _map.get(key);
				} else { // a new key
					list = new LinkedList<RTAttributeMappingItem>();
				}

				list.add(_item);
				_map.put(key, list);

			} // while(rs.next())
			log.info("Successfully retrieve data from DB table: dbo.CTRL_ATTR_MAPPING");
			return true;
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	/*
	 * public static String[] getAttr_Code(String _class_id, String _ctrl_code) {
	 * String key = makeKey(_class_id, _ctrl_code); LinkedList list = (LinkedList)
	 * _map.get(key);
	 * 
	 * if(list !=null)
	 * 
	 * { String[] _codeList = new String[list.size()];
	 * 
	 * for (int i = 0; i < list.size(); i++) { RTAttributeMappingItem _value =
	 * (RTAttributeMappingItem) list.get(i); _codeList[i] = _value.attr_code; }
	 * 
	 * if (_codeList.length == 0) {
	 * log.error("DB_Ctrl_RT_Mapping.getAttr_Code() ATTR_CODE code not Found, " +
	 * _class_id + "|" + _ctrl_code); } return _codeList; } else return new
	 * String[0];
	 * 
	 * }
	 */

	/*
	 * public static int getThreshold(String _class_id, String _ctrl_code, String
	 * _attr_code) {
	 * 
	 * String key = makeKey(_class_id, _ctrl_code); LinkedList list = (LinkedList)
	 * _map.get(key); if(list !=null) { for (int i = 0; i < list.size(); i++) {
	 * RTAttributeMappingItem _value = (RTAttributeMappingItem) list.get(i); if
	 * (_value.attr_code.equalsIgnoreCase(_attr_code)) { return _value.threshold *
	 * 1000; } } }
	 * log.error("DB_Ctrl_RT_Mapping.getThreshold() Threshold not Found " +
	 * _class_id + "|" + _ctrl_code); return 600 * 1000; //default value - 600 sec.
	 * }
	 */

	public static int getThreshold(String _class_id, String _ctrl_code) {

		String key = makeKey(_class_id, _ctrl_code);
		List<RTAttributeMappingItem> list = _map.get(key);

		if (list != null && !list.isEmpty()) {
			return list.get(0).threshold * 1000;
		}

		log.warn("DB_Ctrl_RT_Mapping.getThreshold() Threshold not Found " + _class_id + "|" + _ctrl_code);
		return 600 * 1000; // default value - 600 sec.

	}

	private static String makeKey(String _class_id, String _ctrl_code) {
		return _class_id + "," + _ctrl_code;
	}

	private static RTAttributeMappingItem makeItem(String _class_id, String _ctrl_code, String _attr_code,
			int _threshold) {
		return new RTAttributeMappingItem(_class_id, _ctrl_code, _attr_code, _threshold);
	}

	public static boolean isValid(String _class_id, String _ctrl_code) {
		String key = makeKey(_class_id, _ctrl_code);
		List<RTAttributeMappingItem> list = _map.get(key);

		if (list != null)
			return true;
		else
			return false;
	}
}