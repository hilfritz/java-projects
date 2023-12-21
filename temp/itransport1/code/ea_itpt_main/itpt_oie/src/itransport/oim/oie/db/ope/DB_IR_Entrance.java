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
 * @version 1.1
 */

import itransport.utils.DB_Connection;

public class DB_IR_Entrance {
	private static Logger log = Logger.getLogger(DB_IR_Entrance.class);

	public static String getEntranceName(String code) {
		// read from table EWAY_LAYOUT
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		String name = "";
		final String sql = "select SLIP_DESC from dbo.EWAY_LAYOUT where OBJ_ID=?";
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, code);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				name = GlobalVars.ChangeNull(rs.getString(1));
			} else {
				log.error("Entrance Name not Found for Express Way Code=" + code);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return name;
	}

	public static String getEntranceCode(String name) {
		// read from table EWAY_LAYOUT
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		String code = "";
		final String sql = "select OBJ_ID from dbo.EWAY_LAYOUT where SLIP_DESC=?";
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, name);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				code = GlobalVars.ChangeNull(rs.getString(1));
			} else {
				log.error("Entrance Code not Found for Express Way=" + name);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return code;
	}

	public static String getExitName(String code) {
		return getEntranceName(code);
	}

	public static String getExitCode(String name) {
		return getEntranceCode(name);
	}

//	public static void main(String[] args) {
//		DB_IR_Entrance DB_IR_Entrance1 = new DB_IR_Entrance();
//	}
}
