package itransport.oim.oie.db.ope.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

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
 * @author not attributable
 * @version 1.0
 */

public class DB_UMH_DuplicateWO {
	public DB_UMH_DuplicateWO() {
	}

	public static void save(RECV_DUP_ALARM_WO_Item item) throws SQLException {
		final String sql = "INSERT INTO dbo.UMH_RECV_DUP_ALARM_WO(DUP_ALARM_ID,WO_ID) VALUES (?,?)";
		Connection con = null;
		PreparedStatement st = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			int i = 1;
			st.setLong(i++, item._dup_alarm_id);
			st.setString(i++, item._wo_id);
			st.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
		}
	}

	public static RECV_DUP_ALARM_WO_Item[] getAll() throws SQLException {
		final String sql = "select DUP_ALARM_ID,WO_ID from dbo.UMH_RECV_DUP_ALARM_WO";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		RECV_DUP_ALARM_WO_Item item = null;
		List<RECV_DUP_ALARM_WO_Item> list = new LinkedList<RECV_DUP_ALARM_WO_Item>();
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				item = new RECV_DUP_ALARM_WO_Item();
				item._dup_alarm_id = rs.getLong(1);
				item._wo_id = GlobalVars.ChangeNull(rs.getString(2));
				list.add(item);
			}
			return list.toArray(new RECV_DUP_ALARM_WO_Item[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}
}

class RECV_DUP_ALARM_WO_Item {
	long _dup_alarm_id;
	String _wo_id;
}
