package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.LinkedList;
import java.util.List;

import itransport.EMAS_NoRT_Struct;
import itransport.oim.oie.rtattr.RTAttributeMonitoringData;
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
 * Company: STEE-InfoComm
 * </p>
 * 
 * @author H.B.
 * @version 6.30 - RT monitoring
 */

public class DB_Ctrl_RT_Pending {

	public static void saveOPE(RTAttributeMonitoringData _noRtAttr) throws SQLException {
		final String pendingInsert = "insert into dbo.NO_RT_ATTR (" + "EQUIP_ID, ATTR_CODE, "
				+ "IW_ID,CTRL_CODE,CTRL_VALUE,ZONE_ID, " + "FELS_ACK_TIME) values (?,?, ?,?,?,?, ?)";

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			int i = 1;
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(pendingInsert);

			pstmt.setString(i++, _noRtAttr.eqt_id);
			pstmt.setString(i++, _noRtAttr.attr_code);

			pstmt.setString(i++, _noRtAttr.iw_id);
			pstmt.setString(i++, _noRtAttr.ctrl_code);
			pstmt.setString(i++, _noRtAttr.ctrl_value);
			pstmt.setByte(i++, _noRtAttr.zone_id);

			pstmt.setTimestamp(i++, new Timestamp(_noRtAttr.acktime));

			pstmt.executeUpdate();
			// conn.commit();
		} catch (SQLException e) {
			// DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	/*
	 * public static void delete(String eqt_id, String attr_code) throws
	 * SQLException { PreparedStatement pstmt = null; Connection conn = null; try {
	 * int i = 1; conn = DB_Connection.getOperationConnection(); pstmt =
	 * conn.prepareStatement(
	 * "delete from dbo.NO_RT_ATTR where EQUIP_ID=?  AND ATTR_CODE=?");
	 * pstmt.setString(i++, eqt_id); pstmt.setString(i++, attr_code);
	 * 
	 * pstmt.executeUpdate(); //conn.commit(); } catch (SQLException e) {
	 * //DB_Connection.rollback(conn); throw e; } finally {
	 * DB_Connection.close(pstmt); DB_Connection.closeOpe(conn); } }
	 */

	public static void deleteByCtrlCode(String eqt_id, String ctrl_code) throws SQLException {
		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			int i = 1;
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement("delete from dbo.NO_RT_ATTR where EQUIP_ID=?  AND CTRL_CODE=?");
			pstmt.setString(i++, eqt_id);
			pstmt.setString(i++, ctrl_code);

			pstmt.executeUpdate();
			// conn.commit();
		} catch (SQLException e) {
			// DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void saveHIST(RTAttributeMonitoringData _noRtAttr) throws SQLException {
		final String pendingInsert = "insert into dbo.HIST_NO_RT_ATTR (" + "EQUIP_ID, ATTR_CODE, "
				+ "IW_ID, CTRL_CODE, CTRL_VALUE,ZONE_ID, " + "FELS_ACK_TIME, USR_ACK_TIME) values (?,?, ?,?,?,?, ?,?)";

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			int i = 1;
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(pendingInsert);

			pstmt.setString(i++, _noRtAttr.eqt_id);
			pstmt.setString(i++, _noRtAttr.attr_code);

			pstmt.setString(i++, _noRtAttr.iw_id);
			pstmt.setString(i++, _noRtAttr.ctrl_code);
			pstmt.setString(i++, _noRtAttr.ctrl_value);
			pstmt.setByte(i++, _noRtAttr.zone_id);

			pstmt.setTimestamp(i++, new Timestamp(_noRtAttr.acktime));
			pstmt.setTimestamp(i++, new Timestamp(System.currentTimeMillis()));

			pstmt.executeUpdate();
			// conn.commit();
		} catch (SQLException e) {
			// DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static itransport.EMAS_NoRT_Struct[] readAllFromDB() {
		final String sql = "SELECT * FROM DBO.NO_RT_ATTR";
		List<EMAS_NoRT_Struct> list = new LinkedList<EMAS_NoRT_Struct>();
		Connection conn = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pst = conn.prepareStatement(sql);
			rs = pst.executeQuery();
			while (rs.next()) {
				itransport.EMAS_NoRT_Struct data = new itransport.EMAS_NoRT_Struct();
				data.eqt_id = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				data.ctrl_code = GlobalVars.ChangeNull(rs.getString("CTRL_CODE"));
				data.attr_code = GlobalVars.ChangeNull(rs.getString("ATTR_CODE"));
				data.ctrl_value = GlobalVars.ChangeNull(rs.getString("CTRL_VALUE"));
				data.zone_id = rs.getByte("ZONE_ID");
				data.iw_id = GlobalVars.ChangeNull(rs.getString("IW_ID"));
				data.ack_time = GlobalVars.ChangeNull(rs.getTimestamp("FELS_ACK_TIME")).getTime();
				list.add(data);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(pst);
			DB_Connection.close(rs);
			DB_Connection.close(conn);
		}
		return list.toArray(new itransport.EMAS_NoRT_Struct[0]);
	}

	/*
	 * public static RTAttributeMonitoringData[] get(String eqt_id, String attrCode)
	 * { final String sql =
	 * "SELECT * FROM DBO.NO_RT_ATTR where EQUIP_ID=?  AND ATTR_CODE=? ";
	 * 
	 * Connection conn = null; PreparedStatement pstmt = null; ResultSet rs = null;
	 * List list = new LinkedList(); try { conn =
	 * DB_Connection.getOperationConnection(); pstmt = conn.prepareStatement(sql);
	 * 
	 * pstmt.setString(1, eqt_id); pstmt.setString(2, attrCode); rs =
	 * pstmt.executeQuery();
	 * 
	 * while (rs.next()) { RTAttributeMonitoringData data = new
	 * RTAttributeMonitoringData(); data.eqt_id =
	 * GlobalVars.ChangeNull(rs.getString("EQUIP_ID")); data.ctrl_code =
	 * GlobalVars.ChangeNull(rs.getString("CTRL_CODE")); data.attr_code =
	 * GlobalVars.ChangeNull(rs.getString("ATTR_CODE")); data.ctrl_value =
	 * GlobalVars.ChangeNull(rs.getString("CTRL_VALUE")); data.zone_id =
	 * rs.getByte("ZONE_ID"); data.iw_id =
	 * GlobalVars.ChangeNull(rs.getString("IW_ID")); data.acktime =
	 * GlobalVars.ChangeNull(rs.getTimestamp("FELS_ACK_TIME")).getTime();
	 * list.add(data); }
	 * 
	 * } catch (SQLException e) { ErrorHandling.DBError(e); } finally {
	 * DB_Connection.close(pstmt); DB_Connection.close(rs);
	 * DB_Connection.closeOpe(conn); } return (RTAttributeMonitoringData[])
	 * list.toArray(new RTAttributeMonitoringData[0]);
	 * 
	 * }
	 */

	public static RTAttributeMonitoringData[] get(String eqt_id, String ctrl_code) {
		final String sql = "SELECT * FROM DBO.NO_RT_ATTR where EQUIP_ID=?  AND CTRL_CODE=? ";

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<RTAttributeMonitoringData> list = new LinkedList<RTAttributeMonitoringData>();
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);

			pstmt.setString(1, eqt_id);
			pstmt.setString(2, ctrl_code);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				RTAttributeMonitoringData data = new RTAttributeMonitoringData();
				data.eqt_id = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				data.ctrl_code = GlobalVars.ChangeNull(rs.getString("CTRL_CODE"));
				data.attr_code = GlobalVars.ChangeNull(rs.getString("ATTR_CODE"));
				data.ctrl_value = GlobalVars.ChangeNull(rs.getString("CTRL_VALUE"));
				data.zone_id = rs.getByte("ZONE_ID");
				data.iw_id = GlobalVars.ChangeNull(rs.getString("IW_ID"));
				data.acktime = GlobalVars.ChangeNull(rs.getTimestamp("FELS_ACK_TIME")).getTime();
				list.add(data);
			}

		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(rs);
			DB_Connection.close(conn);
		}
		return list.toArray(new RTAttributeMonitoringData[0]);

	}

}