package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.log4j.Logger;
import org.omg.CORBA.ShortHolder;

import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

public class DB_Emas_Toggle_Duration {
	private static Logger log = Logger.getLogger(DB_Emas_Toggle_Duration.class);

	private static String QUERY_SQL = "SELECT DURATION FROM EMAS_TOGGLE_DURATION WHERE CLASS_ID = ?";
	private static String UPDATE_SQL = "UPDATE EMAS_TOGGLE_DURATION SET DURATION = ? WHERE CLASS_ID = ?";

	public static int SetEmasToggleDuration(String equipmentType, short duration) {
		int result;

		Connection conn = null;
		PreparedStatement psmt = null;
		try {
			conn = DB_Connection.getOperationConnection(false);
			psmt = conn.prepareStatement(UPDATE_SQL);
			psmt.setShort(1, duration);
			psmt.setString(2, equipmentType);

			int count = psmt.executeUpdate();
			DB_Connection.commit(conn);

			if (count > 0) {
				result = GlobalVars.RETURN_SUCCESS;
			} else {
				result = GlobalVars.RETURN_FAILED;
			}
		} catch (Exception ex) {
			log.error("Error in SetEmasToggleDuration equipmentType=" + equipmentType + ", duration=" + duration, ex);
			result = GlobalVars.RETURN_FAILED;
			DB_Connection.rollback(conn);
		} finally {
			DB_Connection.close(psmt);
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}

		return result;
	}

	public static int GetEmasToggleDuration(String equipmentType, ShortHolder duration) {
		int result;

		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		try {
			conn = DB_Connection.getOperationConnection();
			psmt = conn.prepareStatement(QUERY_SQL);
			psmt.setString(1, equipmentType);

			rs = psmt.executeQuery();
			if (rs.next()) {
				duration.value = rs.getShort("DURATION");
				result = GlobalVars.RETURN_SUCCESS;
			} else {
				duration.value = -1;
				result = GlobalVars.RETURN_FAILED;
			}
		} catch (Exception ex) {
			log.error("Error in GetEmasToggleDuration equipmentType=" + equipmentType, ex);
			duration.value = -1;
			result = GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(psmt);
			DB_Connection.close(conn);
		}

		return result;
	}
}
