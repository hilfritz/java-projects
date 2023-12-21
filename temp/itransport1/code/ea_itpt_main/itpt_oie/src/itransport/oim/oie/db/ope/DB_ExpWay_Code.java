package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>Title: OIEngine Framework</p>
 * <p>Description: Draft of OIEngine Framework, implementation of OIEngine</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET</p>
 * @author Wang Dong Yun
 * @version 1.0, 10 Jun 2003
 */

import itransport.utils.DB_Connection;

public class DB_ExpWay_Code {
	private static Logger log = Logger.getLogger(DB_ExpWay_Code.class);

	public static final int INVALIDE_EWAY_CODE = -1;

	public static int getCode(String road_name) {
		// read from table Eway_Config
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		int code = INVALIDE_EWAY_CODE;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement("select EWAY_CODE from dbo.EWAY_CONFIG where EWAY_NAME=?");
			pstmt.setString(1, road_name);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				code = rs.getInt(1);
			} else {
				log.warn("Express Way Code not Found for Road Name=" + road_name);
			}
		} catch (SQLException se) {
			ErrorHandling.DBError(se);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return code;
	}

	public static String getRoadName(int code) {
		// read from table Eway_Config, get road name from express way code
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		String roadName = "Not Found";
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement("select EWAY_NAME from dbo.EWAY_CONFIG where EWAY_CODE=?");
			pstmt.setInt(1, code);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				roadName = GlobalVars.ChangeNull(rs.getString(1));
			}
		} catch (SQLException se) {
			ErrorHandling.DBError(se);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return roadName;
	}

	public static boolean init() {
		return true; //
	}
}
