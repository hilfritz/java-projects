package itransport.oim.oie.db.his;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.LinkedList;
import java.util.List;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET</p>
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 */
import itransport.His_Equip_Status;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

public class DB_His_Attribute {

	public static boolean insert_HIST_ATTR(String equipId, String attrType, String attrValue) {
		Connection conn = null;
		PreparedStatement ps = null;
		boolean flag = false;
		final String iquery = "insert into dbo.HIST_ATTRIBUTE (EQUIP_ID,ATTRIBUTE_TYPE,ATTRIBUTE) values (?,?,?)";
		try {
			conn = DB_Connection.getHistoryConnection();
			ps = conn.prepareStatement(iquery);
			ps.setString(1, equipId);
			ps.setString(2, attrType);
			ps.setString(3, attrValue);
			ps.executeUpdate();
			flag = true;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			flag = false;
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
		return flag;
	}

	public static void deleteAll() {
		Connection conn = null;
		Statement ps = null;
		final String sql = "DELETE FROM dbo.HIST_ATTRIBUTE";

		try {
			conn = DB_Connection.getHistoryConnection();
			ps = conn.createStatement();
			ps.execute(sql);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	public static His_Equip_Status[] getAll() {
		Connection conn = null;
		Statement ps = null;
		ResultSet rs = null;
		final String sql = "SELECT EQUIP_ID,ATTRIBUTE_TYPE,ATTRIBUTE,DATE_TIME FROM dbo.HIST_ATTRIBUTE WHERE DATE_TIME>? AND DATE_TIME<?";

		List<His_Equip_Status> list = new LinkedList<His_Equip_Status>();
		try {
			conn = DB_Connection.getHistoryConnection();
			ps = conn.createStatement();
			rs = ps.executeQuery(sql);
			while (rs.next()) {
				His_Equip_Status data = new His_Equip_Status();
				data.attrType = GlobalVars.ChangeNull(rs.getString("ATTRIBUTE_TYPE"));
				data.attrValue = GlobalVars.ChangeNull(rs.getString("ATTRIBUTE"));
				data.equipID = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				data.dateTime = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();
				list.add(data);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(rs);
			DB_Connection.close(conn);
		}
		return list.toArray(new His_Equip_Status[0]);
	}

	public static void insert_HIST_ATTR(His_Equip_Status[] values) {
		Connection conn = null;
		PreparedStatement ps = null;
		final String iquery = "insert into dbo.HIST_ATTRIBUTE (EQUIP_ID,ATTRIBUTE_TYPE,ATTRIBUTE,DATE_TIME) values (?,?,?,?)";
		try {
			conn = DB_Connection.getHistoryConnection();
			ps = conn.prepareStatement(iquery);
			for (int i = 0; i < values.length; i++) {
				ps.setString(1, values[i].equipID);
				ps.setString(2, values[i].attrType);
				ps.setString(3, values[i].attrValue);
				ps.setTimestamp(4, new Timestamp(values[i].dateTime));
				ps.addBatch();
			}
			ps.executeBatch();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	// added April 02, 2004--Chen Gang
	public static His_Equip_Status[] getHIST_ATTR(long startTime, long endTime) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		final String sql = "SELECT EQUIP_ID,ATTRIBUTE_TYPE,ATTRIBUTE,DATE_TIME FROM dbo.HIST_ATTRIBUTE WHERE DATE_TIME>? AND DATE_TIME<?";

		List<His_Equip_Status> list = new LinkedList<His_Equip_Status>();
		try {
			conn = DB_Connection.getHistoryConnection();
			ps = conn.prepareStatement(sql);
			ps.setTimestamp(1, new java.sql.Timestamp(startTime));
			ps.setTimestamp(2, new java.sql.Timestamp(endTime));
			rs = ps.executeQuery();
			while (rs.next()) {
				His_Equip_Status data = new His_Equip_Status();
				data.attrType = GlobalVars.ChangeNull(rs.getString("ATTRIBUTE_TYPE"));
				data.attrValue = GlobalVars.ChangeNull(rs.getString("ATTRIBUTE"));
				data.equipID = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				data.dateTime = GlobalVars.ChangeNull(rs.getTimestamp("DATE_TIME")).getTime();
				list.add(data);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(rs);
			DB_Connection.close(conn);
		}
		return list.toArray(new His_Equip_Status[0]);
	}

}
