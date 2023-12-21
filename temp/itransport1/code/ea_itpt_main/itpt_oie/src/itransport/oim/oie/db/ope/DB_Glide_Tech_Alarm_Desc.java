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

import itransport.GLIDE_Tech_Alarm_Desc;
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
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class DB_Glide_Tech_Alarm_Desc {
	private static Logger log = Logger.getLogger(DB_Glide_Tech_Alarm_Desc.class);
	private static Map<Integer, String> _map = new HashMap<Integer, String>();

	public static String getDesc(int alarm_code) {
		String temp = _map.get(new Integer(alarm_code));
		if (temp != null) {
			return temp;
		} else {
			return "No Found";
		}
	}

	public static void init() throws SQLException {
		try {
			GLIDE_Tech_Alarm_Desc[] list = getAll();
			for (int i = 0; i < list.length; i++) {
				_map.put(new Integer(list[i].alarm_code), list[i].alarm_memonic);
			}
		} catch (SQLException e) {
			throw e;
		}
	}

	public static GLIDE_Tech_Alarm_Desc[] getAll() throws SQLException {
		final String sql = "SELECT ALARM_CODE,ALARM_MNEMONIC,ALARM_DESC FROM dbo.GLIDE_TECH_ALARM_DESC Order By ALARM_CODE";
		List<GLIDE_Tech_Alarm_Desc> list = new LinkedList<GLIDE_Tech_Alarm_Desc>();
		log.info("Retrieve data from DB table: dbo.GLIDE_TECH_ALARM_DESC");
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				GLIDE_Tech_Alarm_Desc ret = new GLIDE_Tech_Alarm_Desc();
				ret.alarm_code = rs.getInt("ALARM_CODE");
				ret.alarm_memonic = GlobalVars.ChangeNull(rs.getString("ALARM_MNEMONIC"));
				ret.alarm_desc = GlobalVars.ChangeNull(rs.getString("ALARM_DESC"));
				list.add(ret);
			}
			log.info("Successfully retrieve data from DB table: dbo.GLIDE_TECH_ALARM_DESC");
			return list.toArray(new GLIDE_Tech_Alarm_Desc[0]);
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}
}
