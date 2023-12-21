package itransport.oim.oie.db.gis;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.log4j.Logger;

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

public class DB_GIS_Intersection {

	private static Logger log = Logger.getLogger(DB_GIS_Intersection.class);

	public static String getLocDesc(int node_id) {
		final String sql = "SELECT LOC_DESC FROM gisdbo.GIS_INTERSECTION WHERE NODE_ID=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setInt(1, node_id);
			rs = st.executeQuery();
			if (rs.next()) {
				String temp = GlobalVars.ChangeNull(rs.getString("LOC_DESC"));
				if (!temp.equals("")) {
					return temp;
				}
			} // if(rs.next())
			log.warn("Loc Description not Found for Node ID=" + node_id);
			return "";
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
			return "";
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	private DB_GIS_Intersection() {
	}

}
