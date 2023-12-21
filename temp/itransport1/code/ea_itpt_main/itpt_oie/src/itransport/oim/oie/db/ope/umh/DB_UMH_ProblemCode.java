package itransport.oim.oie.db.ope.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.UMH_ProblemCode;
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

public class DB_UMH_ProblemCode {
	private static Logger log = Logger.getLogger(DB_UMH_ProblemCode.class);

	/**
	 * get a failure class by problem code for GLIDE alarm or GLIDE callin alarm
	 * 
	 * @param code String
	 * @throws SQLException
	 * @return String
	 */
	public static String getFailureClass_GLIDE(String code) throws SQLException {
		final String sql = "SELECT a.failure_class,problem_code,sourceid "
				+ "FROM dbo.umh_problemcode a INNER JOIN dbo.umh_failureclass b "
				+ "ON a.failure_class=b.failure_class "
				+ "WHERE (sourceid='GLIDE' OR sourceid='TLS') AND problem_code=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setString(1, code);
			rs = st.executeQuery();
			if (rs.next()) {
				return GlobalVars.ChangeNull(rs.getString("FAILURE_CLASS"));// cannnot
																			// use
																			// a.FAILURE_CLASS
			} else {
				throw new SQLException("Failure Class Not Found For Problem Code=" + code);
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

	public static UMH_ProblemCode[] getAll() throws SQLException {
		final String sql = "SELECT FAILURE_CLASS,PROBLEM_CODE,PROBLEM_CODE_DESC FROM dbo.UMH_PROBLEMCODE";

		String sql2 = "select b.EQT_TYPE as FAILURE_CLASS, a.UMH_PROBLEMCODE as PROBLEM_CODE, b.ALARM_DESC as PROBLEM_CODE_DESC "
				+ "from EAC_TECH_ALARM_DESC b, UMH_PROBLEMCODE_EA a "
				+ "where a.FAILURE_CLASS = b.EQT_TYPE and a.ALARM_CODE = b.ALARM_CODE";
		List<UMH_ProblemCode> list = new LinkedList<UMH_ProblemCode>();

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		PreparedStatement st2 = null;
		ResultSet rs2 = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();

			st2 = con.prepareStatement(sql2);
			rs2 = st2.executeQuery();
			while (rs.next()) {
				UMH_ProblemCode ret = new UMH_ProblemCode();
				ret.FailureClass = GlobalVars.ChangeNull(rs.getString("FAILURE_CLASS"));
				ret.Problem_Code = GlobalVars.ChangeNull(rs.getString("PROBLEM_CODE"));
				ret.desc = GlobalVars.ChangeNull(rs.getString("PROBLEM_CODE_DESC"));
				log.debug("UMH ProblemCode_1=" + ret);
				list.add(ret);
			}

			while (rs2.next()) {
				UMH_ProblemCode ret = new UMH_ProblemCode();
				ret.FailureClass = GlobalVars.ChangeNull(rs2.getString("FAILURE_CLASS"));
				ret.Problem_Code = GlobalVars.ChangeNull(rs2.getString("PROBLEM_CODE"));
				ret.desc = GlobalVars.ChangeNull(rs2.getString("PROBLEM_CODE_DESC"));
				log.debug("UMH ProblemCode_2=" + ret);
				list.add(ret);
			}

			return list.toArray(new UMH_ProblemCode[0]);
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
			DB_Connection.close(st2);
			DB_Connection.close(rs2);

		}

	}

	// get alarm desc for JEye alarms
	public static String getDesc_JEye(String failure_class, String problem_code) throws SQLException {
		return getDesc_internal(failure_class, problem_code);
	}

	// get alarm desc for ST alarms
	public static String getDesc_ST(String failure_class, String problem_code) throws SQLException {
		return getDesc_internal(failure_class, problem_code);
	}

	// get alarm desc for EA alarms
	public static String getDesc_EA(String failure_class, int problem_code) throws SQLException {
		return getDesc_internal(failure_class, String.valueOf(problem_code));
	}

	// get alarm desc for TS alarms
	public static String getDesc_TS(String failure_class, String problem_code) throws SQLException {
		return getDesc_internal(failure_class, problem_code);
	}

	// get alarm desc for TCS alarms
	public static String getDesc_TCS(String failure_class, String problem_code) throws SQLException {
		return getDesc_internal(failure_class, problem_code);
	}

	// get alarm desc for Itransport alarms
	public static String getDesc_Itpt(String failure_class, String problem_code) throws SQLException {
		return getDesc_internal(failure_class, problem_code);
	}

	private static String getDesc_internal(String failure_class, String problem_code) throws SQLException {
		final String sql = "SELECT PROBLEM_CODE_DESC FROM dbo.UMH_PROBLEMCODE WHERE FAILURE_CLASS=? AND PROBLEM_CODE=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);

			st.setString(1, failure_class.toUpperCase());
			st.setString(2, problem_code.toUpperCase());
			rs = st.executeQuery();

			if (rs.next()) {
				return GlobalVars.ChangeNull(rs.getString("PROBLEM_CODE_DESC"));
			} else
				throw new SQLException("No Description Found For Failure Class=" + failure_class + " And Problem Code="
						+ problem_code);

		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

}
