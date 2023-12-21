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

import itransport.oim.oie.util.ErrorHandling;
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
 * @version 1.0, 10 Jun 2003
 */

public class DB_Region {
	private static Logger log = Logger.getLogger(DB_Region.class);
	private static Map<String, List<Integer>> _map = new HashMap<String, List<Integer>>();

	public synchronized static boolean init() {
		_map.clear();

		// put all record into buffer (region name +"_"+ss no as key)
		// there maybe more than 1 site_id for a given key, so we use a map of
		// List
		final String sql = "SELECT SITE_ID,SS_NO,REGION_NAME FROM dbo.REGION";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			log.info("Retrieve data from DB table: dbo.REGION");
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				Integer site_id = new Integer(rs.getInt("SITE_ID"));
				byte ss_no = rs.getByte("SS_NO");
				String region_name = GlobalVars.ChangeNull(rs.getString("REGION_NAME"));
				String key = makeKey(region_name, ss_no);
				if (_map.containsKey(key)) { // key already exists
					List<Integer> al = _map.get(key);
					al.add(site_id);
				} else { // a new key
					List<Integer> al = new LinkedList<Integer>();
					al.add(site_id);
					_map.put(key, al);
				}
			} // while(rs.next())
			log.info("Successfully retrieve data from DB table: dbo.REGION");
			return true;
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	public synchronized static Integer[] getSite_IDs(String region_name, byte ss_no) {
		String key = makeKey(region_name, ss_no);
		List<Integer> ret = _map.get(key);
		if (ret != null) {
			return ret.toArray(new Integer[0]);
		} else {
			log.error("Site ID(s) not Found for Region Name=" + region_name + ",SS_NO=" + ss_no);
			return new Integer[0];
		}
	}

	private static String makeKey(String region_name, byte ss_no) {
		return region_name + "_" + ss_no;
	}
}
