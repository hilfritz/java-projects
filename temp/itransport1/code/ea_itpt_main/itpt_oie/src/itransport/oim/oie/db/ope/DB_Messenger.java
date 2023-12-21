package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import itransport.MessengerLogItem;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.Utilities;
import itransport.utils.DB_Connection;

public class DB_Messenger {

	public static void storeToDB(String[] _userList, String _fromUser, String _message) {
		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = DB_Connection.getHistoryConnection();

			Timestamp timeStamp = new Timestamp(new Date().getTime());
			String insertQuery = "INSERT INTO DBO.HIST_MESSENGER_LOG (TIME, FROM_USER, TO_USERS, MSG)VALUES (?, ?, ?, ?)";

			pstmt = conn.prepareStatement(insertQuery);
			pstmt.setTimestamp(1, timeStamp);
			pstmt.setString(2, _fromUser);
			pstmt.setString(3, Utilities.join(_userList, ","));
			pstmt.setString(4, _message);
			pstmt.executeUpdate();
			DB_Connection.commit(conn);
		} catch (SQLException ex) {
			ErrorHandling.DBError(ex);
			DB_Connection.rollback(conn);
		} finally {
			DB_Connection.setAutoCommit(conn, true);

			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static MessengerLogItem[] getLog(long startTime, long endTime) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String query = "select * from dbo.HIST_MESSENGER_LOG where TIME >= ? and TIME <= ? ORDER BY TIME";
		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startTime));
			pstmt.setTimestamp(2, new Timestamp(endTime));

			rs = pstmt.executeQuery();
			List<MessengerLogItem> logList = new ArrayList<MessengerLogItem>();
			while (rs.next()) {
				MessengerLogItem item = new MessengerLogItem(GlobalVars.ChangeNull(rs.getTimestamp("TIME")).getTime(),
						GlobalVars.ChangeNull(rs.getString("FROM_USER")),
						GlobalVars.ChangeNull(rs.getString("TO_USERS")), GlobalVars.ChangeNull(rs.getString("MSG")));
				logList.add(item);
			}
			return logList.toArray(new MessengerLogItem[0]);
		} catch (SQLException ex) {
			ErrorHandling.DBError(ex);
			DB_Connection.rollback(conn);
			return null;
		} finally {
			DB_Connection.setAutoCommit(conn, true);

			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

}
