package itransport.oim.oie.db.ope.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.UMH_FailureClass;
import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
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
 * Copyright: Copyright (c) 2004
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class DB_UMH_FailureClass {
	private static Logger log = Logger.getLogger(DB_UMH_FailureClass.class);

	public static UMH_FailureClass[] getAll() throws SQLException {
		final String sql = "SELECT FAILURE_CLASS,FAILURE_CLASS_DESC,SOURCEID FROM dbo.UMH_FAILURECLASS";

		List<UMH_FailureClass> list = new LinkedList<UMH_FailureClass>();

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				UMH_FailureClass ret = new UMH_FailureClass();
				ret.FailureClass = GlobalVars.ChangeNull(rs.getString("FAILURE_CLASS"));
				ret.desc = GlobalVars.ChangeNull(rs.getString("FAILURE_CLASS_DESC"));
				ret.source_id = GlobalVars.ChangeNull(rs.getString("SOURCEID"));
				log.debug("UMH_FailureClass=" + ret);
				list.add(ret);
			}
			return list.toArray(new UMH_FailureClass[0]);
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	private static String getSource_ID(String failure_class) throws SQLException {
		final String sql = "SELECT SOURCEID FROM dbo.UMH_FAILURECLASS WHERE upper(FAILURE_CLASS)=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setString(1, failure_class);
			rs = st.executeQuery();
			if (rs.next()) {
				return GlobalVars.ChangeNull(rs.getString("SOURCEID"));
			} else {
				throw new SQLException("No Source ID Found For FAILURE_CLASS=" + failure_class);
			}
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	public static boolean isEMASCallin(String failure_class) {
		try {
			String source_id = getSource_ID(failure_class.toUpperCase());
			return source_id.equals("EMAS") || source_id.equals("CTE");
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	public static boolean isGLIDECallin(String failure_class) {
		try {
			String source_id = getSource_ID(failure_class);
			return source_id.equals("GLIDE") || source_id.equals("TLS");
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	/* ver 6.26 - MJR94 - new "Caller_Origin" field */
	public static boolean isSTCallin(String failure_class) {
		try {
			String source_id = getSource_ID(failure_class.toUpperCase());
			return source_id.equals("ST");
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	public static boolean isEACallin(String failure_class) {
		try {
			String source_id = getSource_ID(failure_class.toUpperCase());
			return source_id.equals(Tech_Alarm_Base.ORIGIN_EA);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	public static boolean isPGSCallin(String failure_class) {
		try {
			String source_id = getSource_ID(failure_class.toUpperCase());
			return source_id.equals(Tech_Alarm_Base.ORIGIN_PGS);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	public static boolean isItptCallin(String failure_class) {
		try {
			String source_id = getSource_ID(failure_class.toUpperCase());
			return source_id.equals(Tech_Alarm_Base.ORIGIN_ITPT);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

}
