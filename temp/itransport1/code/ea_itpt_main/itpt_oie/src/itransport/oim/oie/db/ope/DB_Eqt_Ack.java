package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.Equip_AckStatus;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Draft of OIEngine Framework, implementation of OIEngine
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 22 Jul 2004
 */

public class DB_Eqt_Ack {
	private static Logger log = Logger.getLogger(DB_Eqt_Ack.class);
	public static itransport.Equip_AckStatus getAckStatus(String eqt_id, String ctrlType) throws SQLException {
		final String sql = "SELECT ACK_STATUS,CTRL_VALUE,ACK_TIME,IW_ID FROM dbo.EQT_ACK WHERE EQUIP_ID=? AND CTRL_TYPE=?";
		Connection conn = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pst = conn.prepareStatement(sql);
			pst.setString(1, eqt_id);
			pst.setString(2, ctrlType);
			rs = pst.executeQuery();
			if (rs.next()) {
				itransport.Equip_AckStatus ack = new itransport.Equip_AckStatus();
				ack.ackStatus = rs.getInt("ACK_STATUS");
				ack.ctrlValue = GlobalVars.ChangeNull(rs.getString("CTRL_VALUE"));
				ack.ackTime = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				ack.iw_id = GlobalVars.ChangeNull(rs.getString("IW_ID"));
				ack.ctrlType = ctrlType;
				return ack;
			} else {
				throw new SQLException("No Ack Status Found For EQUIP_ID=" + eqt_id + ", CTRL_TYPE=" + ctrlType);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
			DB_Connection.close(conn);
		}
	}

	public static itransport.Equip_AckStatus[] getAckStatus(String eqt_id) throws SQLException {
		final String sql = "SELECT ACK_STATUS,CTRL_VALUE,ACK_TIME,IW_User FROM dbo.EQT_ACK WHERE EQUIP_ID=?";
		Connection conn = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		List<Equip_AckStatus> list = new LinkedList<Equip_AckStatus>();
		try {
			conn = DB_Connection.getOperationConnection();
			pst = conn.prepareStatement(sql);
			pst.setString(1, eqt_id);
			rs = pst.executeQuery();

			while (rs.next()) {
				itransport.Equip_AckStatus ack = new itransport.Equip_AckStatus();
				ack.ackStatus = rs.getInt("ACK_STATUS");
				ack.ctrlValue = GlobalVars.ChangeNull(rs.getString("CTRL_VALUE"));
				ack.ctrlType = GlobalVars.ChangeNull(rs.getString("CTRL_TYPE"));
				ack.iw_id = GlobalVars.ChangeNull(rs.getString("IW_ID"));
				ack.ackTime = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();
				list.add(ack);
			}
			return list.toArray(new itransport.Equip_AckStatus[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
			DB_Connection.close(conn);
		}
	}

	public static void save(String eqt_id, String ctrlType, String ctrlValue, String iw_id, int ackStatus)
			throws SQLException {
		final String sql = "INSERT INTO dbo.EQT_ACK (EQUIP_ID,CTRL_TYPE,CTRL_VALUE,IW_ID,ACK_STATUS) VALUES(?,?,?,?,?)";
		Connection conn = null;
		PreparedStatement pst = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pst = conn.prepareStatement(sql);
			pst.setString(1, eqt_id);
			pst.setString(2, ctrlType);
			pst.setString(3, ctrlValue);

			pst.setString(4, iw_id);
			pst.setInt(5, ackStatus);
			pst.executeUpdate();
		} catch (SQLException e) {
			throw new SQLException("Error inserting values into dbo.EQT_ACK : eqt_id=" + eqt_id + ",ctrlType="
					+ ctrlType + ",ctrlValue=" + ctrlValue + ",iw_id=" + iw_id + ",ackStatus=" + ackStatus, e);
		} finally {
			DB_Connection.close(pst);
			DB_Connection.close(conn);
		}
	}

	public static int update(String eqt_id, String ctrlType, String ctrlValue, String iw_id, int ackStatus)
			throws SQLException {
		final String sql = "UPDATE dbo.EQT_ACK SET ACK_STATUS=?, CTRL_VALUE=?,IW_ID=? WHERE EQUIP_ID=? AND CTRL_TYPE=?";
		Connection conn = null;
		PreparedStatement pst = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pst = conn.prepareStatement(sql);

			pst.setInt(1, ackStatus);
			pst.setString(2, ctrlValue);
			pst.setString(3, iw_id);

			pst.setString(4, eqt_id);
			pst.setString(5, ctrlType);

			return pst.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pst);
			DB_Connection.close(conn);
		}
	}

	public static Map<String, List<Equip_AckStatus>> readAll() throws SQLException {
		final String sql = "SELECT * FROM dbo.EQT_ACK";
		Connection conn = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			log.info("Retrieve data from DB table: dbo.EQT_ACK");
			conn = DB_Connection.getOperationConnection();
			pst = conn.prepareStatement(sql);
			rs = pst.executeQuery();
			Map<String, List<Equip_AckStatus>> map = new HashMap<String, List<Equip_AckStatus>>();

			while (rs.next()) {
				String eqt_id = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				itransport.Equip_AckStatus ack = new itransport.Equip_AckStatus();
				ack.ackStatus = rs.getInt("ACK_STATUS");
				ack.ctrlValue = GlobalVars.ChangeNull(rs.getString("CTRL_VALUE"));
				ack.ctrlType = GlobalVars.ChangeNull(rs.getString("CTRL_TYPE"));

				ack.iw_id = GlobalVars.ChangeNull(rs.getString("IW_ID"));
				ack.ackTime = GlobalVars.ChangeNull(rs.getTimestamp("ACK_TIME")).getTime();

				List<Equip_AckStatus> list = map.get(eqt_id);
				if (list == null) {
					list = new LinkedList<Equip_AckStatus>();
					map.put(eqt_id, list);
				}
				list.add(ack);
			}
			log.info("Successfully retrieve data from DB table: dbo.EQT_ACK");
			return map;
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
			DB_Connection.close(conn);
		}
	}

}
