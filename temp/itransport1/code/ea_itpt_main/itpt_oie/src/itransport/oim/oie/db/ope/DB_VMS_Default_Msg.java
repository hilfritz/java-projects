package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: To read deault msg for VMS equipment, which used as default
 * value for default control of a VMS equipment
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

public class DB_VMS_Default_Msg {
	private final static String msgVMS = "0,0,,";
	private final static String msgTMD = "0,0,,";
	private final static String msgTED = ",,";
	private final static String msgTTD = "0,";
	private final static String msgASI = "0,0";
	private final static String msgLUS = "0";

	private static Map<String, String> _msg = new HashMap<String, String>();
	static {
		_msg.put("vms", msgVMS);
		_msg.put("tmd", msgTMD);
		_msg.put("ted", msgTED);
		_msg.put("ttd", msgTTD);
		_msg.put("asi", msgASI);
		_msg.put("lus", msgLUS);
	}

	public static String getDefaultMsgByClassID(String equipID) {
		try {
			String class_id = GlobalVars.getClassID(equipID);
			String temp = readDefaultMsgFromDBByClassID(class_id);
			if (temp != null) {
				return temp;
			} else {
				return _msg.get(class_id);
			}
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return null;
		}
	}

	public static String getDefaultMsgByClassIDST(String equipID) {
		try {
			String class_id = GlobalVars.getClassID_ST(equipID);
			String temp = readDefaultMsgFromDBByClassID(class_id);
			if (temp != null) {
				return temp;
			} else {
				return _msg.get(class_id);
			}
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return null;
		}
	}

	private static String readDefaultMsgFromDBByClassID(String class_id) {
		final String sql = "SELECT DEFAULT_MSG FROM dbo.VMS_DEFAULT_MSG_BY_CLASS WHERE CLASS_ID=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setString(1, class_id);
			rs = st.executeQuery();
			if (rs.next()) {
				return rs.getString("DEFAULT_MSG");
			} // if(rs.next())
			else {
				return null;
			}
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
			return null;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	public static String getDefaultMsg(String equipID) {
		final String sql = "SELECT DEFAULT_MSG FROM dbo.VMS_DEFAULT_MSG WHERE EQUIP_ID=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setString(1, equipID);
			rs = st.executeQuery();
			if (rs.next()) {
				return rs.getString("DEFAULT_MSG");
			} // if(rs.next())
			else {
				return null;
			}
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
			return null;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	// table vms_default_msg_by_class
	// key: column class_id: vms, asi, ttd,ted, tmd,lus
	// vlaue: column msg: default msg of the class id
}
