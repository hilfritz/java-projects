package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.TreeMap;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>Title: OIEngine Framework</p>
 * <p>Description: Draft of OIEngine Framework, implementation of OIEngine</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET</p>
 * @author: Wang Dong Yun
 * @version 1.0, 10 Jun 2003
 */

import itransport.utils.DB_Connection;

public class DB_NodeID_Glide {
	private static Logger log = Logger.getLogger(DB_NodeID_Glide.class);
	private static TreeMap<Integer, Integer> siteMap_ = new TreeMap<Integer, Integer>();

	public synchronized static boolean init() {
		siteMap_.clear();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		final String sql = "select SITE_ID,NODE_ID from gisdbo.GIS_GLIDE_SITE";
		try {
			log.info("Retrieve data from DB table: gisdbo.GIS_GLIDE_SITE");
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				int siteId = rs.getInt("SITE_ID");
				int nodeId = rs.getInt("NODE_ID");
				siteMap_.put(new Integer(siteId), new Integer(nodeId));
			}
			log.info("Successfully retrieve data from DB table: gisdbo.GIS_GLIDE_SITE");
			return true;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static synchronized int getNodeID(int siteID) {
		// return corresponding node id of this site id from table GLIDE_SITE
		Integer i = siteMap_.get(new Integer(siteID));
		if (i != null) {
			return i.intValue();
		} else {
			log.warn("Node ID not Found, siteID=" + siteID);
			return -1;
		}
	}

//	public static void main(String[] args) throws Exception {
//		String propertiesFile = args[0];
//		if (!Configs.loadProperties(propertiesFile)) { // properties must be
//														// loaded before doing
//														// anything
//			System.out.println("Load properties file " + propertiesFile
//					+ " failed");
//			System.exit(0);
//		}
//		// init database connection before any database operation
//		GlobalVars.initDBPools();
//		DB_NodeID_Glide.init();
//		System.out.println(getNodeID(4342));
//	}
}
