package itransport.oim.oie.db.gis;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import javax.management.InstanceNotFoundException;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.ErrorHandling;
/**
 * <p>Title: OIEngine Framework</p>
 * <p>Description: Draft of OIEngine Framework, implementation of OIEngine</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET</p>
 * @author: Chen Gang
 * @version 1.0, 10 Jun 2003
 * Update: This table become useful again. update status field whenever a glide
 * alarm comes. Sep. 15, 2003
 */
import itransport.utils.DB_Connection;

public class DB_GIS_Glide_Site {

	private static Logger log = Logger.getLogger(DB_GIS_Glide_Site.class);
	// map between control box id (key) and site id (value)
	private static Map<String, Integer> _site_box = new HashMap<String, Integer>();

	// map between site id (key) and control box id (value)
	private static Map<Integer, String> _control_box = new HashMap<Integer, String>();

	// update ONE BIT of status field of table GIS_GLIDE_SITE accroding to
	// alarm_type.
	// value of alarm_type varies from 0 to 31 corrrespoind to status (a 32-bit
	// int)
	// To update x-th bit of status if alarm_type==x.
	public synchronized static void update(int site_id, int alarm_type, boolean status)
			throws SQLException, InstanceNotFoundException {
		if (alarm_type < 0 || alarm_type > 31) {
			throw new SQLException("Wrong Glide Alarm Type");
		}

		final String sql = "UPDATE gisdbo.GIS_GLIDE_SITE SET STATUS=? WHERE SITE_ID=?";
		Connection conn = null;
		PreparedStatement st = null;

		try {
			conn = DB_Connection.getOperationConnection();
			int current_status = getCurrentStatus(conn, site_id);

			int bitmask = 0x01;
			bitmask <<= alarm_type;
			if (status) { // this bit should set to 1
				current_status |= bitmask;
			} else { // set this bit to 0
				current_status &= ~bitmask;

			}
			st = conn.prepareStatement(sql);
			int i = 1;

			st.setInt(i++, current_status);
			st.setInt(i++, site_id);
			st.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(st);
			DB_Connection.close(conn);
		}
	}

	private static int getCurrentStatus(Connection conn, int site_id) throws SQLException, InstanceNotFoundException {
		final String sql = "SELECT status from gisdbo.GIS_GLIDE_SITE WHERE SITE_ID=?";
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			pst = conn.prepareStatement(sql);
			int i = 1;
			pst.setInt(i++, site_id);
			rs = pst.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			} else {
				throw new InstanceNotFoundException(
						"Glide Site ID not Found in Table GIS_GLIDE_SITE, Site ID=" + site_id);
			}
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
		}
	}

	// public static int getCurrentStatus(int site_id) throws SQLException {
	// Connection conn=DB_Connection.getOperationConnection();
	// try {
	// return getCurrentStatus(conn,site_id);
	// } //try
	// catch (SQLException e) {
	// throw e;
	// }
	// finally {
	// DB_Connection.closeOpe(conn);
	// }
	// }

	public static int[] getAllSiteID() throws SQLException {
		Connection conn = null;
		final String sql = "SELECT SITE_ID from gisdbo.GIS_GLIDE_SITE";
		PreparedStatement pst = null;
		ResultSet rs = null;
		List<Integer> list = new LinkedList<Integer>();
		try {
			conn = DB_Connection.getOperationConnection();
			pst = conn.prepareStatement(sql);
			rs = pst.executeQuery();
			while (rs.next()) {
				list.add(new Integer(rs.getShort(1)));
			}
			int[] ret = new int[list.size()];
			for (int i = 0; i < list.size(); i++) {
				Integer temp = list.get(i);
				ret[i] = temp.intValue();
			}
			return ret;
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
			DB_Connection.close(conn);
		}
	}

	public synchronized static void init() {
		Connection conn = null;
		final String sql = "SELECT SITE_ID,CTRLBOX_ID from gisdbo.GIS_GLIDE_SITE";
		PreparedStatement pst = null;
		ResultSet rs = null;

		try {
			log.info("Retrieve data from DB table: gisdbo.GIS_GLIDE_SITE");
			conn = DB_Connection.getOperationConnection();
			pst = conn.prepareStatement(sql);
			rs = pst.executeQuery();
			// synchronized(_site_box){
			_site_box.clear();
			_control_box.clear();
			while (rs.next()) {
				int site_id = rs.getInt("SITE_ID");
				String box = rs.getString("CTRLBOX_ID");
				if (box != null) {
					_site_box.put(box, new Integer(site_id));
					_control_box.put(new Integer(site_id), box);
				}
			}
			log.info("Retrieve data from DB table: gisdbo.GIS_GLIDE_SITE");
			// }
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
			DB_Connection.close(conn);
		}
	}

	public synchronized static int getSite_ID(String loc_code) {
		// synchronized(_site_box){
		Integer site_id = _site_box.get(loc_code);
		if (site_id != null) {
			return site_id.intValue();
		} else {
			log.warn("getSite_ID(), Not Found, loc_code=" + loc_code);
			return -1;
		}
		// }
	}

	public synchronized static String getController_ID(int source_id) {
		// synchronized(_site_box){
		String control_box = _control_box.get(Integer.valueOf(source_id));
		if (control_box != null) {
			return control_box;
		} else {
			log.warn("getController_ID(), Not Found, source_id=" + source_id);
			return "Not Found";
		}
	}

	public static List<Integer> getAlarmSiteIDs() {
		final String sql = "SELECT SITE_ID FROM gisdbo.GIS_GLIDE_SITE WHERE STATUS <>0";
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<Integer> list = new LinkedList<Integer>();
		try {
			conn = DB_Connection.getOperationConnection();

			st = conn.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				list.add(new Integer(rs.getInt("SITE_ID")));
			}
			return list;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return list;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(conn);
		}
	}

	public static void reset(int site_id) throws SQLException {
		final String sql = "UPDATE gisdbo.GIS_GLIDE_SITE SET STATUS=0 WHERE SITE_ID=?";
		Connection conn = null;
		PreparedStatement st = null;

		try {
			conn = DB_Connection.getOperationConnection();
			st = conn.prepareStatement(sql);

			st.setInt(1, site_id);
			st.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(st);
			DB_Connection.close(conn);
		}
	}

}
