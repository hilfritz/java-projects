package itransport.oim.oie.db.his.umh;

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

public class DB_His_UMH_WOChild {
	public static void save(String parentID, String childID) throws SQLException {
		final String sql = "INSERT INTO dbo.HIST_UMH_WO_CHILD(PARENT_WO_ID,CHILD_WO_ID) VALUES (?,?)";

		Connection con = null;
		PreparedStatement st = null;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			int i = 1;
			st.setString(i++, parentID);
			st.setString(i++, childID);
			st.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
		}
	}

	public static String[] getAll(String parent_id) throws SQLException {
		final String sql = "select CHILD_WO_ID from dbo.HIST_UMH_WO_CHILD WHERE PARENT_WO_ID=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<String> list = new LinkedList<String>();
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			st.setString(1, parent_id);
			rs = st.executeQuery();
			while (rs.next()) {
				String childID = GlobalVars.ChangeNull(rs.getString(1));
				list.add(childID);
			}
			return list.toArray(new String[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}
}
