package itransport.oim.intf.ers;

import itransport.utils.DB_Connection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.LinkedList;

import org.apache.log4j.Logger;
/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2007</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public class DBAdapter {

	private static Logger log = Logger.getLogger(DBAdapter.class);

	private final static String sql_hist = "INSERT INTO DBO.HIST_ERS_ATTRIBUTE(" +
	"EQUIP_ID, DATE_TIME, ATTRIBUTE) VALUES(?,?,?)";
	private final static String sql_ope = "UPDATE GISDBO.GIS_ERS_ATTR SET STATUS = ? WHERE EQT_ID = ?";
	private final static String sql_alarm_search = "SELECT count(*) FROM DBO.TECHNICAL_ALARM WHERE ALARM_ID = ?";

	public static void insertHIST(String sign_id, long time, String status){
		PreparedStatement pstmt = null;
		Connection conn = null;

		try {
			//conn = this.getConnection(false);
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(sql_hist);

			Timestamp det = new Timestamp(time);
			pstmt.setString(1, sign_id);
			pstmt.setTimestamp(2, det);
			pstmt.setString(3, status);

			int result = pstmt.executeUpdate();

			if (result == 0)
				log.warn("DBAapter::insertHIST() No Rows affected!");
			else
				log.info("DBAapter::insertHIST() done -> sign_id = "+sign_id);

			//conn.commit();
		}
		catch (Exception ex) {
			log.debug("DBAapter::insertHIST() Error", ex);
			try{
				conn.rollback();
			}catch(Exception e){
				log.debug("DBAapter::insertHIST() Rollback Error", e);
			}
		}
		finally {
			DB_Connection.close(conn);
			DB_Connection.close(pstmt);
			//       DBConnection.close(rs);

		}
	}


	public static int updateGIS(String sign_id, String status){
		Connection conn = null;
		PreparedStatement ps = null;
		try{
			//conn = DBConnection.getOperationConnection(false);
			conn = DB_Connection.getOperationConnection();
			ps = conn.prepareStatement(sql_ope);
			//Statement s = conn.createStatement();
			ps.setString(1, status);
			ps.setString(2, sign_id);

			int res =  ps.executeUpdate();

			//conn.commit();

			return 0;
		}catch (Exception ex) {
			log.info("DBAapter::updateGIS()) failed -> "+sign_id, ex);
			try {
				conn.rollback();
			}
			catch(Exception me) {
				log.info("DBAapter::updateGIS() failed -> "+sign_id+" Rollback failed!",me);
			}
		}
		finally {
			DB_Connection.close(conn);
			DB_Connection.close(ps);
		}
		return 0;
	}


	public static int checkERSTechAlarm(String alarmid) {
		LinkedList alarmlist = new LinkedList();
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			//conn = DBConnection.getOperationConnection(false);
			conn = DB_Connection.getOperationConnection();

			ps = conn.prepareStatement(sql_alarm_search);
			ps.setString(1, alarmid);
			rs = ps.executeQuery();

			int num = 0;
			if (rs.next()) {
				num = rs.getInt(1);
			}
			return num;
		}
		catch (Exception e) {
			log.debug("DBAapter::checkERSTechAlarm() failed", e);
		}
		finally {
			DB_Connection.close(conn);
			DB_Connection.close(ps);
		}
		return 0;
	}
}