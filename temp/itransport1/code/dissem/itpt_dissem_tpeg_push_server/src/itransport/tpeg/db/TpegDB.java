package itransport.tpeg.db;

import itransport.mysql.MysqlConnectionPool;
import itransport.tpeg.utils.PasswordUtil;
import itransport.tpeg.utils.TpegPushConfigs;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.apache.log4j.Logger;

public class TpegDB {
	private static final Logger			log				= Logger.getLogger(TpegDB.class);
	private static MysqlConnectionPool	connectionPool	= null;

	/**
	 * Load the MySQL JDBC Driver
	 */
	public static void init() {
		try {
			connectionPool = new MysqlConnectionPool(	TpegPushConfigs.getDBUsername(),
														PasswordUtil.decrypt(TpegPushConfigs.getDBPassword()),
														TpegPushConfigs.getDBPort(),
														TpegPushConfigs.getDBHostname(),
														TpegPushConfigs.getDBSchema(),
														TpegPushConfigs.getDBPoolName(),
														TpegPushConfigs.getDBPoolMaxConn());
		} catch (Exception e) {
			log.error("Failed to load MySQL Connection Pool!", e);
		}
	}

	/**
	 * This method will retrieved a DB connection
	 * 
	 * @return DB Connection
	 * @throws Exception
	 *             Failed to get DB Connection
	 */
	public static Connection getDBConnection() throws Exception {
		Connection conn = null;
		try {
			conn = connectionPool.getConnection();
			return conn;
		} catch (Exception e) {
			log.error("Failed to get DB Connection", e);
			throw e;
		}
	}

	/**
	 * This method will free DB Resources if possible, if the particular
	 * resource is null, will not attempt to free it.
	 * 
	 * @param conn
	 *            DB Connection
	 * @param stmt
	 *            DB Statement
	 * @param rs
	 *            DB ResultSet
	 */
	public static void freeDBResources(Connection conn, Statement stmt, ResultSet rs) {
		freeDBResultSet(rs);
		freeDBStatement(stmt);
		freeDBConnection(conn);
	}

	/**
	 * This method will free DB ResultSet if possible, if the resource is null,
	 * will not attempt to free it.
	 * 
	 * @param rs
	 *            DB ResultSet
	 */
	public static void freeDBResultSet(ResultSet rs) {
		if (rs != null) {
			try {
				rs.close();
			} catch (SQLException e) {
				log.warn("Failed to free ResultSet", e);
			}
		}
	}

	/**
	 * This method will free DB Statement if possible, if the resource is null,
	 * will not attempt to free it.
	 * 
	 * @param stmt
	 *            DB Statement
	 */
	public static void freeDBStatement(Statement stmt) {
		if (stmt != null) {
			try {
				stmt.close();
			} catch (SQLException e) {
				log.warn("Failed to free Statement", e);
			}
		}
	}

	/**
	 * This method will free DB Connection if possible, if the resource is null,
	 * will not attempt to free it.
	 * 
	 * @param conn
	 *            DB Connection
	 */
	public static void freeDBConnection(Connection conn) {
		if (conn != null) {
			try {
				conn.close();
			} catch (SQLException e) {
				log.warn("Failed to free Connection", e);
			}
		}
	}

	/**
	 * Lock the table.
	 * 
	 * @param lockstmt
	 * @param tableName
	 * @return
	 */
	public static boolean lockTable(Statement lockstmt, String tableName) {
		if (lockstmt != null) {
			try {
				lockstmt.execute("LOCK TABLES " + tableName + " WRITE");
				return true;
			} catch (SQLException ex) {
				log.warn("Failed to lock table: " + tableName, ex);
			}

		}
		return false;
	}

	/**
	 * Unlock the table.
	 * 
	 * @param tableName
	 */
	public static void unlockTable(Statement lockstmt) {
		if (lockstmt != null) {
			try {
				lockstmt.execute("UNLOCK TABLES");
			} catch (SQLException ex) {
				log.warn("Failed to unlock table", ex);
			}
		}
	}
}
