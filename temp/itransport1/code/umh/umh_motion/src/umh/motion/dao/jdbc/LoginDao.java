package umh.motion.dao.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import umh.motion.common.dao.jdbc.GenericJDBCDao;
import umh.motion.common.util.AESCrypt;
import umh.motion.constants.Constants;
import umh.motion.xml.XMLConfigSingleton;

public class LoginDao extends GenericJDBCDao {
	private static Log logger = LogFactory.getLog(LoginDao.class);

	private String dbDriverName;
	private String dbURL;
	private String saltKey;

	public LoginDao setConnection(final Connection c, final String dbURL, final String dbDriverName,
			final String saltKey) {
		super.setConnection(c);

		setDbURL(dbURL);
		setDbDriverName(dbDriverName);
		setSaltKey(saltKey);

		return (LoginDao) this;
	}

	public String verifyUser(String username, String password) {
		logger.info("verifyUser username[" + username + "], password[" + password + "]");
		String result = "false";
		String decryptedPass = "";

		try {
			Class.forName(getDbDriverName());

			// trim the username and password
			username = (username != null) ? username.trim() : username;
			password = (password != null) ? password.trim() : password;

			// decrypt the user
			try {
				decryptedPass = AESCrypt.decrypt(password, getSaltKey());
			} catch (Exception e) {
				logger.error("Error on AESCrypt.decrypt for password=" + password, e);
				e.printStackTrace();
			}

			final Connection connection = DriverManager.getConnection(getDbURL(), username, decryptedPass);
			connection.close();

			result = "success";
		} catch (ClassNotFoundException cnfe) {
			logger.error("Error upon loading oracle driver.", cnfe);

			cnfe.printStackTrace();
		} catch (SQLException sqle) {
			logger.error("Login Failed :", sqle);

			if (sqle.getMessage().indexOf("ORA-28000") != -1) {
				result = "locked";
			}
			sqle.printStackTrace();
		}

		return result;
	}

	/**
	 * This method need DBA privileges
	 */
	public ArrayList getUserType(String username, final String result) {
		final XMLConfigSingleton xmlConfig = XMLConfigSingleton.getInstance();
		final Map map = xmlConfig.getMap();

		// -------------------------------------------------------
		final List userList = (List) map.get(getTableName() + ".xml");
		// -------------------------------------------------------

		username = (username != null) ? username.trim().toUpperCase() : username;

		final StringBuffer sql = new StringBuffer();

		if ("success".equalsIgnoreCase(result)) {
			sql.append("SELECT DECODE(labor.IS_CONTRACTOR,'Y', 1, 0) USERTYPE, ");
			sql
					.append("DECODE(usergroups.STATUS, 'ACTIVE', DECODE(sign(usergroups.EXPIRATION-sysdate),-1, 3, 1), 0) ISVALID, ");
			sql.append("usergroups.LABORCODE ");
			sql.append("FROM " + getDBSchema() + "MAXUSERGROUPS usergroups, ");
			sql.append(getDBSchema() + "LABOR labor WHERE usergroups.usrname='" + username + "' ");
			// sql.append("and usergroups.SITEID=labor.PRIMARYSITEID ");
			sql.append("and usergroups.LABORCODE = labor.LABORCODE ");
			// sql.append("and usergroups.GRPNAME not in ('GP_SYSADM') ");
		} else {
			final int isValid = ("false".equalsIgnoreCase(result)) ? 0 : ("locked".equalsIgnoreCase(result)) ? 2 : 0;

			sql.append("SELECT '' USERTYPE, " + isValid + " ISVALID, '' LABORCODE FROM DUAL ");
		}

		logger.info("getUserType() SQL execution..");

		final ArrayList returnList = super.executeQuery(sql.toString(), userList);

		return returnList;
	}

	public String getTableName() {
		return Constants.USER_TABLE;
	}

	public String getSchemaAndTableName() {
		return getDBSchema() + getTableName();
	}

	private String getDbDriverName() {
		return dbDriverName;
	}

	public void setDbDriverName(String dbDriverName) {
		this.dbDriverName = dbDriverName;
	}

	private String getDbURL() {
		return dbURL;
	}

	public void setDbURL(String dbURL) {
		this.dbURL = dbURL;
	}

	private String getSaltKey() {
		return saltKey;
	}

	public void setSaltKey(String saltKey) {
		this.saltKey = saltKey;
	}
}
