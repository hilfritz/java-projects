package itransport.oim.oie.db.his;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

import itransport.utils.DB_Connection;

public class DB_His_CMS_Info {

	public static void save(String cmdId, int capacity, int avaiLots, long detTime) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt1 = null;
		final String sqlInsert = "INSERT Into DBO.HIST_CMS_INFO(CMS_ID,CAPACITY,AVAI_LOTS,DET_TIME) VALUES(?,?,?,?)";

		int i = 1;
		try {

			conn = DB_Connection.getHistoryConnection();
			conn.setAutoCommit(false);
			pstmt1 = conn.prepareStatement(sqlInsert);
			pstmt1.setString(i++, cmdId);
			pstmt1.setInt(i++, capacity);
			pstmt1.setInt(i++, avaiLots);
			pstmt1.setTimestamp(i++, new Timestamp(detTime));

			pstmt1.executeUpdate();

			conn.commit();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(pstmt1);
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
	}

}
