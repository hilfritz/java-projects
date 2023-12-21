package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * <p>Title: </p>
 * <p>Description: Implements the work flow of EMAS strategy control</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET</p>
 * @author Wang Dong Yun
 * @version 1.0, 10 Jun 2003, modified by Chen Gang, April 23, 2004
 *
 */

import itransport.SitePlan_Status;
import itransport.structIPCmd;
import itransport.oim.oie.util.ErrorHandling;
import itransport.utils.DB_Connection;

public class DB_EQP_Status_Before_IP {

	public static void saveEMAS_Attr_Value(Connection conn, int ir_id, int ip_id, String eqt_id, String attr_value) {
		final String sql = "INSERT INTO dbo.EQT_STATUS_BEF_IP (EQUIP_ID,IR_ID,IP_ID,LAST_ATTR_VALUE) values (?,?,?,?)";
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement(sql);
			int i = 1;
			ps.setString(i++, eqt_id);
			ps.setInt(i++, ir_id);
			ps.setInt(i++, ip_id);

			ps.setString(i++, attr_value);
			ps.executeUpdate();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(ps);
		}
	}

	public static void saveGLIDE_Status(Connection conn, int ir_id, int ip_id, structIPCmd cmd,
			SitePlan_Status site_status) {
		final String sql = "INSERT INTO dbo.EQT_STATUS_BEF_IP (EQUIP_ID,IR_ID,IP_ID,  LAST_CL,LAST_SP,LAST_LP,  LAST_OP) values (?,?,?, ?,?,?, ?)";
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement(sql);
			int i = 1;
			ps.setString(i++, cmd.eqt_site_id);
			ps.setInt(i++, ir_id);
			ps.setInt(i++, ip_id);

			ps.setShort(i++, site_status.CYCLE_TIME);
			ps.setShort(i++, site_status.SPLIT_PLAN_NO);
			ps.setShort(i++, site_status.LINK_PLAN_NO);

			ps.setShort(i++, site_status.OP_LOCKED);
			ps.executeUpdate();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(ps);
		}
	}

	public static void saveST_Attr_Value(Connection conn, int ir_id, int ip_id, String eqt_id, String attr_value) {
		final String sql = "INSERT INTO dbo.EQT_STATUS_BEF_IP (EQUIP_ID,IR_ID,IP_ID,LAST_ATTR_VALUE) values (?,?,?,?)";
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement(sql);
			int i = 1;
			ps.setString(i++, eqt_id);
			ps.setInt(i++, ir_id);
			ps.setInt(i++, ip_id);

			ps.setString(i++, attr_value);
			ps.executeUpdate();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(ps);
		}
	}

	public static boolean exists(Connection conn, String eqt_id) {
		final String sql = "SELECT EQUIP_ID FROM dbo.EQT_STATUS_BEF_IP WHERE EQUIP_ID=?";
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, eqt_id);
			rs = ps.executeQuery();
			if (rs.next()) {
				return true;
			} else {
				return false;
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
	}

	public static void saveEA_Attr_Value(Connection conn, int irId, int ipId, String eqtId, String msg) {
		final String sql = "INSERT INTO dbo.EQT_STATUS_BEF_IP (EQUIP_ID,IR_ID,IP_ID,LAST_ATTR_VALUE) values (?,?,?,?)";
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement(sql);
			int i = 1;
			ps.setString(i++, eqtId);
			ps.setInt(i++, irId);
			ps.setInt(i++, ipId);

			ps.setString(i++, msg);
			ps.executeUpdate();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(ps);
		}

	}

}
