package itransport.utils;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.commons.dbcp.AbandonedConfig;
import org.apache.commons.dbcp.AbandonedObjectPool;
import org.apache.commons.dbcp.AbandonedTrace;
import org.apache.commons.dbcp.ConnectionFactory;
import org.apache.commons.dbcp.DelegatingConnection;
import org.apache.commons.dbcp.DriverManagerConnectionFactory;
import org.apache.commons.dbcp.PoolableConnectionFactory;
import org.apache.commons.dbcp.PoolingDataSource;
import org.apache.commons.pool.ObjectPool;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;

import itransport.utils.logging.LoggingOutputStream;
import itransport.utils.run.Sched.SchedJob;
import oracle.jdbc.OracleConnection;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: DB Datasource Access Class
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 */
public abstract class DB_Connection {

	private static Logger log = Logger.getLogger(DB_Connection.class);

	public static enum CONN {
		OPE, HIST, /* FB, */ STG, GIS
	};

	static private PrintWriter logAbandonned = new PrintWriter(
			new PrintStream(new LoggingOutputStream(Logger.getLogger(AbandonedTrace.class), Level.WARN), false));

	private static Map<CONN, DataSourceWrapper> POOLS = new HashMap<CONN, DataSourceWrapper>();

	private static class DataSourceWrapper {
		protected DataSource ds = null;
		protected ObjectPool pool = null;

		public DataSourceWrapper(DataSource ds, ObjectPool pool) {
			this.ds = ds;
			this.pool = pool;
		}
	}

	static {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Class.forName("org.apache.commons.dbcp.PoolingDriver");
		} catch (Exception e) {
			log.error("Unable to load DB Acces classes", e);
		}

	}

	public static void initPool(CONN name, String url, String user, String pwd, int maxActive) throws SQLException {

		log.info("Init DB Connection pool " + name + ": " + url + " - max size:" + maxActive);
		//
		// First, we'll need a ObjectPool that serves as the
		// actual pool of connections.
		//
		// We'll use a GenericObjectPool instance, although
		// any ObjectPool implementation will suffice.
		//
		AbandonedConfig abandonedConfig = new AbandonedConfig();
		abandonedConfig.setLogAbandoned(true);
		abandonedConfig.setLogWriter(logAbandonned);
		abandonedConfig.setRemoveAbandoned(true);
		abandonedConfig.setRemoveAbandonedTimeout(30 * 60); // 30 min

		AbandonedObjectPool connectionPool = new AbandonedObjectPool(null, abandonedConfig);
		connectionPool.setMaxActive(maxActive);
		connectionPool.setMaxWait(10000);
		
		//
		// Next, we'll create a ConnectionFactory that the
		// pool will use to create Connections.
		// We'll use the DriverManagerConnectionFactory,
		// using the connect string passed in the command line
		// arguments.
		//
		ConnectionFactory connectionFactory = new DriverManagerConnectionFactory(url, user, pwd);
		//
		// Now we'll create the PoolableConnectionFactory, which wraps
		// the "real" Connections created by the ConnectionFactory with
		// the classes that implement the pooling functionality.
		//

		final boolean defaultReadOnly = false;
		final boolean defaultAutoCommit = true;
		final String validationQuery = "select sysdate from dual";
		new PoolableConnectionFactory(connectionFactory, connectionPool, null, validationQuery, defaultReadOnly,
				defaultAutoCommit, abandonedConfig);

		//
		// Finally, we create the PoolingDriver itself,
		// passing in the object pool we created.
		//
		PoolingDataSource poolingDataSource = new PoolingDataSource(connectionPool);
		poolingDataSource.setAccessToUnderlyingConnectionAllowed(true);
		
		POOLS.put(name, new DataSourceWrapper(poolingDataSource, connectionPool));

	}

	public static void testConnection(CONN poolName) throws SQLException {
		Connection conn = null;
		Statement st = null;
		ResultSet rs = null;
		try {
			conn = POOLS.get(poolName).ds.getConnection();
			st = conn.createStatement();
			rs = st.executeQuery("select sysdate from dual");

		} finally {
			close(rs);
			close(st);
			close(conn);
		}
	}

	public static void close(Connection conn) {
		if (conn != null) {
			try {
				conn.close();
			} catch (Exception e) {
				log.error(e);
			}
		}
	}

	public static void close(Connection conn, Statement stmt, ResultSet rs) {
		close(rs);
		close(stmt);
		close(conn);
	}

	public static void close(Connection conn, Statement stmt) {
		close(stmt);
		close(conn);
	}

	public static Connection getConnection(CONN poolName) throws SQLException {
		Connection con = POOLS.get(poolName).ds.getConnection();
		return con;
	}

	public static Connection getConnection(CONN poolName, boolean autoCommit) throws SQLException {
		Connection con = getConnection(poolName);
		con.setAutoCommit(autoCommit);
		return con;
	}

	public static Connection getOperationConnection() throws SQLException {
		Connection con = getConnection(CONN.OPE);
		return con;
	}

	public static Connection getOperationConnection(boolean autocommit) throws SQLException {
		Connection con = getConnection(CONN.OPE, autocommit);
		return con;
	}

	public static Connection getHistoryConnection() throws SQLException {
		Connection con = getConnection(CONN.HIST);
		return con;
	}

	public static Connection getHistoryConnection(boolean autocommit) throws SQLException {
		Connection con = getConnection(CONN.HIST, autocommit);
		return con;
	}
//	
//	public static Connection getFallbackConnection() throws SQLException {
//		Connection con = getConnection(CONN.FB);
//		return con;
//	}
//	
//	public static Connection getFallbackConnection(boolean autocommit) throws SQLException {
//		Connection con = getConnection(CONN.FB, autocommit);
//		return con;
//	}

	// in platform, fallback db may not be ready but OIE can still work
//	
//	public static boolean isFallbackDBReady() {
//		try {
//			testConnection(CONN.FB);
//			return true;
//		} catch (Exception e) {
//			return false;
//		}
//	}

	public static void close(ResultSet rs) {
		if (rs != null) {
			try {
				rs.close();
			} catch (Exception e) {
			}
			rs = null;
		}
	}

	public static void close(PreparedStatement pstmt) {
		if (pstmt != null) {
			try {
				pstmt.close();
			} catch (Exception e) {
			}
			pstmt = null;
		}
	}

	public static void close(Statement stmt) {
		if (stmt != null) {
			try {
				stmt.close();
			} catch (Exception e) {
			}
			stmt = null;
		}
	}

	public static void rollback(Connection conn) {
		try {
			conn.rollback();
		} catch (Exception e) {
			log.error(e);
		}
	}

	public static void commit(Connection conn) throws SQLException {
		conn.commit();
	}

	public static void setAutoCommit(Connection conn, boolean bAuto) {
		try {
			conn.setAutoCommit(bAuto);
		} catch (Exception e) {
			log.error(e);
		}
	}

	public static Connection getPhysicalConnection(Connection conn) {

		if (conn instanceof DelegatingConnection) {
			return getPhysicalConnection(((DelegatingConnection) conn).getDelegate());
		} else if (conn instanceof OracleConnection) {
			return conn;
		} else {
			log.warn("Unkwown connection class!!!! " + conn.getClass().getName());
			return conn;
		}
	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			logAbandonned.flush();
			if (log.isInfoEnabled()) {
				for (CONN conn : POOLS.keySet()) {
					log.info("Pool: " + conn + "\tactive: " + POOLS.get(conn).pool.getNumActive() + "\tidle: "
							+ POOLS.get(conn).pool.getNumIdle());
				}
			}
		}
	}
}
