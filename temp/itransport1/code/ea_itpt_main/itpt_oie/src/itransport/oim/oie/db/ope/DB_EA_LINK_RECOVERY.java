package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Date;

import org.apache.log4j.Logger;

import itransport.oim.oie.db.his.DB_His_Traffic_Measure;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

/**
 * This class will handle the database access to EA_LINK_RECOVERY table
 * 
 * @author kokkuan.ang
 * 
 */
public class DB_EA_LINK_RECOVERY {
	private static Logger log = Logger.getLogger(DB_EA_LINK_RECOVERY.class);
	private static final String GET_FAILURE_DATE_QUERY = "SELECT LAST_FAILURE FROM EA_LINK_RECOVERY WHERE SYSTEM_ID = ?";
	private static final String SET_FAILURE_DATE_QUERY = "UPDATE EA_LINK_RECOVERY SET LAST_FAILURE = ? WHERE SYSTEM_ID = ? AND LAST_FAILURE IS NULL";
	private static final String CLEAR_FAILURE_DATE_QUERY = "UPDATE EA_LINK_RECOVERY SET LAST_FAILURE = NULL WHERE SYSTEM_ID = ?";

	/**
	 * Get failure date for EA Link from database
	 * 
	 * @return
	 */
	public static Date getEaLinkFailureDate() {
		return getFailureDate(GlobalVars.EA_LINK_RECOVERY_SYSTEM_ID);
	}

	/**
	 * Get failure date for PGS Link from database
	 * 
	 * @return
	 */
	public static Date getPgsLinkFailureDate() {
		return getFailureDate(GlobalVars.PGS_LINK_RECOVERY_SYSTEM_ID);
	}

	/**
	 * Get failure date for RCS Link from database
	 * 
	 * @return
	 */
	public static Date getRcsLinkFailureDate() {
		return getFailureDate(GlobalVars.RCS_LINK_RECOVERY_SYSTEM_ID);
	}

	/**
	 * Get failure date for TFELS Link from database
	 * 
	 * @return
	 */
	public static Date getTfelsLinkFailureDate() {
		return getFailureDate(GlobalVars.TFELS_LINK_RECOVERY_SYSTEM_ID);
	}

	/**
	 * Set the failure date of EA Link into database
	 * 
	 * @param failureDate
	 */
	public static void setEaLinkFailureDate(Date failureDate) {
		setFailureDate(GlobalVars.EA_LINK_RECOVERY_SYSTEM_ID, failureDate);
	}

	/**
	 * Set the failure date of PGS Link into database
	 * 
	 * @param failureDate
	 */
	public static void setPgsLinkFailureDate(Date failureDate) {
		setFailureDate(GlobalVars.PGS_LINK_RECOVERY_SYSTEM_ID, failureDate);
	}

	/**
	 * Set the failure date of RCS Link into database
	 * 
	 * @param failureDate
	 */
	public static void setRcsLinkFailureDate(Date failureDate) {
		setFailureDate(GlobalVars.RCS_LINK_RECOVERY_SYSTEM_ID, failureDate);
	}

	/**
	 * Set the failure date of TFELS Link into database
	 * 
	 * @param failureDate
	 */
	public static void setTfelsLinkFailureDate(Date failureDate) {
		setFailureDate(GlobalVars.TFELS_LINK_RECOVERY_SYSTEM_ID, failureDate);
	}

	private static Date getFailureDate(String systemId) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Date eaLinkFailureDate = null;

		try {
			log.info("Retrieve data from DB table: "+GET_FAILURE_DATE_QUERY);
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(GET_FAILURE_DATE_QUERY);

			pstmt.setString(1, systemId);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				eaLinkFailureDate = rs.getTimestamp("LAST_FAILURE");
			}
			log.info("Successfully retrieve data from DB table: "+GET_FAILURE_DATE_QUERY);
		} catch (Exception ex) {
			ErrorHandling.DBError(ex);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return eaLinkFailureDate;
	}

	private static void setFailureDate(String eaLinkRecoverySystemId, Date failureDate) {
		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = DB_Connection.getOperationConnection(false);
			pstmt = conn.prepareStatement(SET_FAILURE_DATE_QUERY);

			Timestamp timestamp = (failureDate == null ? null : new Timestamp(failureDate.getTime()));
			pstmt.setTimestamp(1, timestamp);
			pstmt.setString(2, eaLinkRecoverySystemId);
			pstmt.executeUpdate();

			DB_Connection.commit(conn);
		} catch (Exception ex) {
			ErrorHandling.DBError(ex);
			DB_Connection.rollback(conn);
		} finally {

			DB_Connection.setAutoCommit(conn, true);

			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	/**
	 * Clear the failure date of PGS Link into database
	 */
	public static void clearPgsLinkFailureDate() {
		clearFailureDate(GlobalVars.PGS_LINK_RECOVERY_SYSTEM_ID);
	}

	/**
	 * Clear the failure date of TFELS Link into database
	 */
	public static void clearTfelsLinkFailureDate() {
		clearFailureDate(GlobalVars.TFELS_LINK_RECOVERY_SYSTEM_ID);
	}

	/**
	 * Clear the failure date of EA Link into database
	 */
	public static void clearEaLinkFailureDate() {
		clearFailureDate(GlobalVars.EA_LINK_RECOVERY_SYSTEM_ID);
	}

	/**
	 * Clear the failure date of RCS Link into database
	 */
	public static void clearRcsLinkFailureDate() {
		clearFailureDate(GlobalVars.RCS_LINK_RECOVERY_SYSTEM_ID);
	}

	private static void clearFailureDate(String eaLinkRecoverySystemId) {
		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = DB_Connection.getOperationConnection(false);
			pstmt = conn.prepareStatement(CLEAR_FAILURE_DATE_QUERY);

			pstmt.setString(1, eaLinkRecoverySystemId);
			pstmt.executeUpdate();

			DB_Connection.commit(conn);
		} catch (Exception ex) {
			ErrorHandling.DBError(ex);
			DB_Connection.rollback(conn);
		} finally {

			DB_Connection.setAutoCommit(conn, true);

			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}
}
