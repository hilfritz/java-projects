package com.tim.simulator.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Hashtable;

import org.apache.log4j.Logger;

public class DataConfig {
	private static final Logger	log	= Logger.getLogger(DataConfig.class);

	public static Hashtable retrievePgsAreasValues() {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String txt = "SELECT CMS_ID, AREA, NAME, LINK_ID FROM DBO.PGS_CARPARK";
		Hashtable pgsAreas = new Hashtable();

		conn = TiHubDBAccess.getOpeConnecton();
		try {
			ps = conn.prepareStatement(txt);

			ps.setQueryTimeout(300000);
			rs = ps.executeQuery(txt);

			while (rs.next()) {
				pgsAreas.put(rs.getString("CMS_ID"),
						rs.getString("AREA") + ";" + rs.getString("NAME") + ";" + rs.getString("LINK_ID"));
			}
		} catch (SQLException e) {
			log.error("Error", e);
		} finally {
			try {
				if (rs != null) {
					rs.close();
				}
				if (ps != null) {
					ps.close();
				}

				if (conn != null) {
					conn.close();
				}
			} catch (SQLException e) {
				log.error(e);
			}

		}
		return pgsAreas;

	}
}
