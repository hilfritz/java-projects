package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.Equip_Tagging;
import itransport.oim.oie.util.ErrorHandling;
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
 * @author Chen Gang
 * @version 1.0
 */

public class DB_EMAS_Equip_Tagging {
	private static Logger log = Logger.getLogger(DB_EMAS_Equip_Tagging.class);

	public static void save(String user_id, String EquipmentId, String tagging, String Comments) throws SQLException {
		try {
			_save(user_id, EquipmentId, tagging, Comments, false);
//			if (GlobalVars.isPlatformMode()) { // in platform mode, sync to
//												// fallback db
//				try {
//					_save(user_id, EquipmentId, tagging, Comments, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
//			}
		} catch (SQLException e) {
			throw e;
		}
	}

	private static void _save(String user_id, String EquipmentId, String tagging, String Comments, boolean isFallbackDB)
			throws SQLException {

		Connection conn = null;
		PreparedStatement pstmt1 = null;
		PreparedStatement pstmt2 = null;
		final String sqlDelete = "DELETE From DBO.EMAS_Equip_Tagging WHERE Equip_ID=?";
		final String sqlInsert = "INSERT Into DBO.EMAS_Equip_Tagging(Equip_ID,Tagging,Comments,User_ID) VALUES(?,?,?,?)";

		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection(false);
			} else {
//				conn = DB_Connection.getFallbackConnection(false);
				return;
			}
			pstmt1 = conn.prepareStatement(sqlDelete);
			pstmt1.setString(1, EquipmentId);

			int i = 1;
			pstmt2 = conn.prepareStatement(sqlInsert);
			pstmt2.setString(i++, EquipmentId);
			pstmt2.setString(i++, tagging);
			pstmt2.setString(i++, Comments);
			pstmt2.setString(i++, user_id);

			pstmt1.execute();
			pstmt2.executeUpdate();

			conn.commit();
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(pstmt1);
			DB_Connection.close(pstmt2);

			DB_Connection.setAutoCommit(conn, true);

			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
	}
//	@Deprecated
//	public static itransport.Equip_Tagging[] readFromFallbackDB() {
//		final String sql = "SELECT Equip_ID,Tagging,Comments,User_ID FROM DBO.EMAS_Equip_Tagging";
//		List list = new LinkedList();
//		Connection conn = null;
//		PreparedStatement pst = null;
//		ResultSet rs = null;
//		try {
//			conn = DB_Connection.getFallbackConnection();
//			pst = conn.prepareStatement(sql);
//			rs = pst.executeQuery();
//			while (rs.next()) {
//				Equip_Tagging data = new Equip_Tagging();
//				data.equipID = GlobalVars.ChangeNull(rs.getString("Equip_ID"));
//				data.tagging = rs.getShort("Tagging");
//				data.comments = GlobalVars.ChangeNull(rs.getString("Comments"));
//				data.userID = GlobalVars.ChangeNull(rs.getString("User_ID"));
//				list.add(data);
//			}
//		} catch (SQLException e) {
//			ErrorHandling.DBError(e);
//		} finally {
//			DB_Connection.close(pst);
//			DB_Connection.close(rs);
//			DB_Connection.close(conn);
//		}
//		return (Equip_Tagging[]) list.toArray(new Equip_Tagging[0]);
//	}

	public static void saveToPlatformDB(itransport.Equip_Tagging[] data) {
		final String sqlDelete = "DELETE From DBO.EMAS_Equip_Tagging";
		final String sqlInsert = "INSERT Into DBO.EMAS_Equip_Tagging(Equip_ID,Tagging,Comments,User_ID) VALUES(?,?,?,?)";

		Connection conn = null;
		PreparedStatement pst1 = null;
		PreparedStatement pst2 = null;
		try {
			conn = DB_Connection.getOperationConnection(false);
			pst1 = conn.prepareStatement(sqlDelete);
			int nb = pst1.executeUpdate();
			log.debug("DB_EMAS_Equip_Tagging.saveToPlatformDB(), " + nb + " EMAS_Equip_Tagging deleted from OPE DB...");

			pst2 = conn.prepareStatement(sqlInsert);
			for (int i = 0; i < data.length; i++) {
				pst2.setString(1, data[i].equipID);
				pst2.setShort(2, data[i].tagging);
				pst2.setString(3, data[i].comments);
				pst2.setString(4, data[i].userID);
				pst2.addBatch();
			}
			pst2.executeBatch();
			DB_Connection.commit(conn);
			log.debug("DB_EMAS_Equip_Tagging.saveToPlatformDB(), " + data.length
					+ " EMAS_Equip_Tagging added in OPE DB...");
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(pst1);
			DB_Connection.close(pst2);
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(conn);
		}
	}

	public static itransport.Equip_Tagging[] readFromDB() {
		final String sql = "SELECT Equip_ID,Tagging,Comments,User_ID FROM DBO.EMAS_Equip_Tagging";
		List<Equip_Tagging> list = new LinkedList<Equip_Tagging>();
		Connection conn = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			log.info("Retrieve data from DB table: DBO.EMAS_Equip_Tagging");
			conn = DB_Connection.getOperationConnection();
			pst = conn.prepareStatement(sql);
			rs = pst.executeQuery();
			while (rs.next()) {
				Equip_Tagging data = new Equip_Tagging();
				data.equipID = GlobalVars.ChangeNull(rs.getString("Equip_ID"));
				data.tagging = rs.getShort("Tagging");
				data.comments = GlobalVars.ChangeNull(rs.getString("Comments"));
				data.userID = GlobalVars.ChangeNull(rs.getString("User_ID"));
				list.add(data);
			}
			log.info("Successfully retrieve data from DB table: DBO.EMAS_Equip_Tagging");
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(pst);
			DB_Connection.close(rs);
			DB_Connection.close(conn);
		}
		return list.toArray(new Equip_Tagging[0]);
	}

}
