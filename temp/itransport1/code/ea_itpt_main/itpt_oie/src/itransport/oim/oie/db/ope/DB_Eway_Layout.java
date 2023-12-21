package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.log4j.Logger;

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

public class DB_Eway_Layout {
	private static Logger log = Logger.getLogger(DB_Eway_Layout.class);

	public static double getKM_Mark(String locCode) throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "SELECT REF_POINT FROM DBO.EWAY_LAYOUT WHERE OBJ_ID=?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, locCode);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				double temp = rs.getDouble("REF_POINT");
				log.debug("getKM_Mark=" + temp + ", OBJ_ID=" + locCode);
				return temp;
			} else {
				throw new SQLException("No REF_POINT Found For OBJ_ID=" + locCode);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static double getMaxInLessLUS(String locCode, float km_mark) throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "SELECT max(ref_point) as MaxInLessLUS FROM dbo.eway_layout WHERE obj_type='LUS' and asso_ent= ? and ref_point <= ?";
			pstmt = conn.prepareStatement(query);

			pstmt.setString(1, locCode);
			pstmt.setFloat(2, km_mark);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				double temp = rs.getDouble("MaxInLessLUS");
				if (temp > Double.MIN_VALUE) { // lus should >0
					log.debug("getMaxInLessLUS=" + temp);
					return temp;
				}
			}
			log.debug("getMaxInLessLUS no result found");
			throw new SQLException(
					"No MaxInLessLUS Found For asso_ent=" + locCode + ", KM_Mark=" + km_mark + ", obj_type=LUS");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static double getMinInLargerLUS(String locCode, float km_mark) throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "SELECT min(ref_point) as MinInLargerLUS FROM dbo.eway_layout WHERE obj_type='LUS' and asso_ent= ? and ref_point >= ?";
			pstmt = conn.prepareStatement(query);

			pstmt.setString(1, locCode);
			pstmt.setFloat(2, km_mark);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				double temp = rs.getDouble("MinInLargerLUS");
				if (temp > Double.MIN_VALUE) {
					log.debug("getMinInLargerLUS=" + temp);
					return temp;
				}
			}
			log.debug("getMinInLargerLUS no result found");
			throw new SQLException(
					"No MinInLargerLUS Found For asso_ent=" + locCode + ", KM_Mark=" + km_mark + ", obj_type=LUS");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static double getMinLUS(String locCode) throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "SELECT min(ref_point) as MinLUS FROM dbo.eway_layout WHERE obj_type='LUS' and asso_ent= ?";
			pstmt = conn.prepareStatement(query);

			pstmt.setString(1, locCode);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				double temp = rs.getDouble("MinLUS");
				if (temp > Double.MIN_VALUE) {
					log.debug("getMinLUS=" + temp);
					return temp;
				}
			}
			log.debug("getMinLUS no result found");
			throw new SQLException("No MinLUS Found For asso_ent=" + locCode + ", obj_type=LUS");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static double getMaxLUS(String locCode) throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "SELECT max(ref_point) as MaxLUS FROM dbo.eway_layout WHERE obj_type='LUS' and asso_ent= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, locCode);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				double temp = rs.getDouble("MaxLUS");
				if (temp > Double.MIN_VALUE) {
					log.debug("getMaxLUS=" + temp);
					return temp;
				}
			}
			log.debug("getMaxLUS no result found");
			throw new SQLException("No MaxLUS Found For asso_ent=" + locCode + ", obj_type=LUS");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static double getTED(String locCode) throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "SELECT ref_point FROM dbo.eway_layout WHERE asso_ent = ? and obj_type='TED'";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, locCode);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				double temp = rs.getDouble("ref_point");
				log.debug("getTED=" + temp);
				return temp;
			} else {
				log.debug("getTED no result found");
				throw new SQLException("No ref_point Found For asso_ent=" + locCode + ", obj_type=TED");
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

}
