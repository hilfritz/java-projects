package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.SystemSettings;
import itransport.utils.DB_Connection;

public class DB_SystemSettings {
	private static Logger log = Logger.getLogger(DB_SystemSettings.class);
	private static HashMap<String, SystemSettings> map = new HashMap<String, SystemSettings>();
	public static final String SYTEM_ID_EA = "EA";
	public static final String SYTEM_ID_ITPT_EA = "ITPT_EA";

	public static void init() {
		// read all desc of ea alarm
		final String sql = "SELECT PARAM_NAME, PARAM_DESCRIPTION, SYSTEM, PARAM_VALUE FROM dbo.SYSTEM_SETTING";

		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			pst = con.prepareStatement(sql);
			rs = pst.executeQuery();
			while (rs.next()) {
				String paramName = GlobalVars.ChangeNull(rs.getString("PARAM_NAME"));
				String paramDesc = GlobalVars.ChangeNull(rs.getString("PARAM_DESCRIPTION"));
				String system = GlobalVars.ChangeNull(rs.getString("SYSTEM"));
				String paramValue = GlobalVars.ChangeNull(rs.getString("PARAM_VALUE"));
				SystemSettings ss = new SystemSettings(paramName, paramDesc, system, paramValue);
				log.debug("init. DB_SystemSettings- " + ss.toString());
				map.put(system + "_" + paramName, ss);
			} // while(rs.next())
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
			DB_Connection.close(con);
		}
	}

	/**
	 * Valid systemID: EA Configuration for EMAS Arterial CCS ITPT_EA Configuration
	 * in I-transport for the EMAS Arterial functions
	 * 
	 * @param systemId
	 */

	public static SystemSettings[] loadBySystem(String systemId) {
		String sql = "SELECT PARAM_NAME, PARAM_DESCRIPTION, SYSTEM, PARAM_VALUE FROM dbo.SYSTEM_SETTING where SYSTEM=?";

		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			pst = con.prepareStatement(sql);
			pst.setString(1, systemId);
			rs = pst.executeQuery();
			while (rs.next()) {
				String paramName = GlobalVars.ChangeNull(rs.getString("PARAM_NAME"));
				String paramDesc = GlobalVars.ChangeNull(rs.getString("PARAM_DESCRIPTION"));
				String system = GlobalVars.ChangeNull(rs.getString("SYSTEM"));
				String paramValue = GlobalVars.ChangeNull(rs.getString("PARAM_VALUE"));
				SystemSettings ss = new SystemSettings(paramName, paramDesc, system, paramValue);
				log.debug("loadBySystem. DB_SystemSettings- " + ss.toString());
				map.put(system + "_" + paramName, ss);
			} // while(rs.next())

			Iterator<SystemSettings> iter = map.values().iterator();

			SystemSettings[] list = new SystemSettings[map.size()];

			int i = 0;
			while (iter.hasNext()) {
				list[i] = iter.next();
			}

			log.debug("loadBySystem. results size = " + list.length);

			return list;
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
			DB_Connection.close(con);
		}

		return new SystemSettings[0];
	}

	public static void updateSystemSettings(String system, String paramName, String paramDesc, String paramValue) {
		String checkSql = "SELECT COUNT(*) FROM dbo.SYSTEM_SETTING WHERE SYSTEM = ? AND PARAM_NAME = ?";
		String insertSql = "INSERT into dbo.SYSTEM_SETTING (SYSTEM, PARAM_NAME, PARAM_DESCRIPTION, PARAM_VALUE) values (?,?,?,?)";
		String updateSql = "UPDATE dbo.SYSTEM_SETTING SET PARAM_VALUE =? WHERE PARAM_NAME = ? AND SYSTEM = ?";

		Connection con = null;
		PreparedStatement checkPst = null;
		PreparedStatement insertPst = null;
		PreparedStatement updatePst = null;
		ResultSet checkRs = null;

		int count = 0;

		try {
			con = DB_Connection.getOperationConnection();
			checkPst = con.prepareStatement(checkSql);
			checkPst.setString(1, system);
			checkPst.setString(2, paramName);
			checkRs = checkPst.executeQuery();

			if (checkRs.next()) {
				count = checkRs.getInt(1);
			}

			log.info("DB_SystemSettings.updateSystemSettings paramName=" + paramName + ", system=" + system + ", count="
					+ count);

			if (count > 0) {
				log.debug("Update system setting. ");
				updatePst = con.prepareStatement(updateSql);
				updatePst.setString(1, paramValue);
				updatePst.setString(2, paramName);
				updatePst.setString(3, system);

				updatePst.executeUpdate();
			} else {
				log.debug("New system setting, " + "system=" + system + ", paramName=" + paramName + ", paramValue="
						+ paramValue);

				insertPst = con.prepareStatement(insertSql);
				insertPst.setString(1, system);
				insertPst.setString(2, paramName);
				insertPst.setString(3, paramDesc);
				insertPst.setString(4, paramValue);

				insertPst.executeUpdate();
			}
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			if (checkPst != null) {
				DB_Connection.close(checkPst);
				checkPst = null;
			}

			if (insertPst != null) {
				DB_Connection.close(insertPst);
				insertPst = null;
			}

			if (updatePst != null) {
				DB_Connection.close(updatePst);
				updatePst = null;
			}

			if (checkRs != null) {
				DB_Connection.close(checkRs);
				checkRs = null;
			}

			if (con != null) {
				DB_Connection.close(con);
				con = null;
			}
		}
	}

	public static String getSystemSetting(String system, String paramName) {
		String result = "";
		String sql = "SELECT PARAM_VALUE FROM dbo.SYSTEM_SETTING WHERE SYSTEM = ? AND PARAM_NAME = ?";

		Connection con = null;
		PreparedStatement queryPst = null;
		ResultSet queryRs = null;

		try {
			con = DB_Connection.getOperationConnection();
			queryPst = con.prepareStatement(sql);
			queryPst.setString(1, system);
			queryPst.setString(2, paramName);
			queryRs = queryPst.executeQuery();

			if (queryRs.next()) {
				result = queryRs.getString(1);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);

			return null;
		} finally {
			if (queryPst != null) {
				DB_Connection.close(queryPst);
				queryPst = null;
			}

			if (queryRs != null) {
				DB_Connection.close(queryRs);
				queryRs = null;
			}

			if (con != null) {
				DB_Connection.close(con);
				con = null;
			}
		}
		return result;
	}

	public static int setSystemSettings(String paramName, String paramValue) {
		String sql = "UPDATE dbo.SYSTEM_SETTING set PARAM_VALUE =? where PARAM_NAME =?";

		Connection con = null;
		PreparedStatement pst = null;
		int count = 0;
		try {
			con = DB_Connection.getOperationConnection();
			pst = con.prepareStatement(sql);
			pst.setString(1, paramValue);
			pst.setString(2, paramName);
			count = pst.executeUpdate();

			log.debug("DB_SystemSettings.setSystemSettingsm paramName=" + paramName + ", paramValue=" + paramValue
					+ ", count=" + count);

			return count;
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(pst);
			DB_Connection.close(con);
		}

		return count;
	}
}
