package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import itransport.ZoneCoverage;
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

public class DB_Zone_Coverage {

	public static ZoneCoverage[] getAll() throws SQLException {
		final String sql = "SELECT * FROM dbo.ZONE_COVERAGE";
		PreparedStatement pstmt = null;
		Connection conn = null;
		ResultSet rs = null;
		List<ZoneCoverage> list = new LinkedList<ZoneCoverage>();
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				ZoneCoverage zc = new ZoneCoverage();
				zc.COVERED_ZONE = rs.getByte("COVERED_ZONE");
				zc.COVERING_ZONE = rs.getByte("COVERING_ZONE");
				list.add(zc);
			}
			return list.toArray(new ZoneCoverage[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}
}
