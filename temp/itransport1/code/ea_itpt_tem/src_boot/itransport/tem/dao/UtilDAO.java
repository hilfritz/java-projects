package itransport.tem.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.db.DBConnect;
import itransport.tem.utils.TEMPpty;

public final class UtilDAO {

	private static final Log LOG = LogFactory.getLog(UtilDAO.class);

	private UtilDAO() {
		super();
	}

	public static Connection getOpeDBConnection() {
		DBConnect dbconnectLive = null;
		Connection conn = null;
		try {
			LOG.trace("establishLiveConnection");
			dbconnectLive = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLLive, TEMPpty.dbUserLive,
					TEMPpty.dbPasswordLive);
			conn = dbconnectLive.getConnection();

		} catch (final SQLException ex) {
			LOG.error("Exception in UtilDAO.getDBConnection(): " + ex.getMessage());
		}

		return conn;
	}

	public static Connection getHistDBConnection() {
		DBConnect dbconnectLive = null;
		Connection conn = null;
		try {
			LOG.trace("establishHistConnection");
			dbconnectLive = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLHist, TEMPpty.dbUserHist,
					TEMPpty.dbPasswordHist);
			conn = dbconnectLive.getConnection();

		} catch (final SQLException ex) {
			LOG.error("Exception in UtilDAO.getDBConnection(): " + ex.getMessage());
		}

		return conn;
	}

	public static Connection getTestDBConnection() {
		DBConnect dbconnectTest = null;
		Connection conn = null;
		try {
			LOG.trace("establishTestConnection");
			dbconnectTest = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLTest, TEMPpty.dbUserTest,
					TEMPpty.dbPasswordTest);
			conn = dbconnectTest.getConnection();

		} catch (final SQLException ex) {
			LOG.error("Exception in UtilDAO.getDBConnection(): " + ex.getMessage());
		}

		return conn;
	}

	public static void closeDBConnection(final Connection conn) {
		if (conn != null) {
			try {
				conn.close();
			} catch (final SQLException ex) {
				LOG.error("Exception in closeDBConnection(): " + ex.getMessage());
			}
		}

	}

	public static void closeStatement(final Statement stmt) {
		if (stmt != null) {
			try {
				stmt.close();
			} catch (final SQLException ex) {
				LOG.error(stmt, ex);
			}
		}
	}

	public static void closeResultSet(final ResultSet result) {
		if (result != null) {
			try {
				result.close();
			} catch (final SQLException ex) {
				LOG.error(result, ex);
			}
		}

	}

}
