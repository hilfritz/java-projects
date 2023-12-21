package itransport.tim.diss.sysaw;

import itransport.tim.diss.mysqlbean.PasswordProcess;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class DissemDbConnection {
	private static String	hostName			= null;
	private static String	portNo				= null;
	private static String	schemaName			= null;
	private static String	userName			= null;
	private static String	password			= null;
	private static String	connectionString	= null;

	public static void configure(Properties prop) {

		try {
			hostName = prop.getProperty("MYSQL_HOSTNAME");
			portNo = prop.getProperty("MYSQL_PORT");
			schemaName = prop.getProperty("MYSQL_DBNAME");
			userName = prop.getProperty("MYSQL_USRENAME");
			password = PasswordProcess.decrypt(prop.getProperty("MYSQL_PASSWORD"));

			connectionString = "jdbc:mysql://" + hostName + ":" + portNo + "/" + schemaName + "?user=" + userName
								+ "&password=" + password;

			Class.forName("com.mysql.jdbc.Driver").newInstance();
			DriverManager.setLoginTimeout(120);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(connectionString);
	}

	public static void closeConnection(Connection conn) {
		try {
			if (conn != null) {
				conn.close();
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

	public static void closeStatement(Statement stmt) {
		try {
			if (stmt != null) {
				stmt.close();
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

	public static void closeResultset(ResultSet rs) {
		try {
			if (rs != null) {
				rs.close();
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

	public static void rollback(Connection conn) {
		try {
			if (conn != null) {
				conn.rollback();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
