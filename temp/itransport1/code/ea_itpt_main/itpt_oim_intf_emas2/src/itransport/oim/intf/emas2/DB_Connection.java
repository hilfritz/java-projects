package itransport.oim.intf.emas2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.Calendar;

import javax.sql.DataSource;

import org.apache.commons.dbcp.AbandonedConfig;
import org.apache.commons.dbcp.AbandonedObjectPool;
import org.apache.commons.dbcp.ConnectionFactory;
import org.apache.commons.dbcp.DriverManagerConnectionFactory;
import org.apache.commons.dbcp.PoolableConnectionFactory;
import org.apache.commons.dbcp.PoolingDataSource;
import org.apache.commons.pool.ObjectPool;
import org.apache.log4j.Logger;

public class DB_Connection {
	private static Logger log = Logger.getLogger(DB_Connection.class);
	private static DataSourceWrapper pools;

	private static class DataSourceWrapper {
		protected DataSource ds = null;
		private ObjectPool pool = null;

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
			log.error("Unable to load DB access classes", e);
		}
	}

	public static long processDate(Timestamp ts) {
		// Cut second field:
		// XEDIL_ORA_DATEFMT = DD/MM/YYYY HH24:MI
		if (ts == null) {
			return 0;
		}
		Calendar c = Calendar.getInstance();
		c.setTimeInMillis(ts.getTime());
		c.set(Calendar.SECOND, 0);
		c.set(Calendar.MILLISECOND, 0);
		return c.getTimeInMillis();
	}

	public static long processDate2(Timestamp ts) {
		// DO NOT cut second field:
		// XEDIL_ORA_DATEFMT2 = DD/MM/YYYY HH24:MI:SS
		if (ts == null) {
			return 0;
		}
		Calendar c = Calendar.getInstance();
		c.setTimeInMillis(ts.getTime());
		c.set(Calendar.MILLISECOND, 0);
		return c.getTimeInMillis();
	}

	public static Timestamp getDate(long t) {
		// Cut second field:
		// XEDIL_ORA_DATEFMT = DD/MM/YYYY HH24:MI
		Calendar c = Calendar.getInstance();
		c.setTimeInMillis(t);
		c.set(Calendar.SECOND, 0);
		c.set(Calendar.MILLISECOND, 0);
		return new Timestamp(c.getTimeInMillis());
	}

	public static Timestamp getDate2(long t) {
		// DO NOT cut second field:
		// XEDIL_ORA_DATEFMT2 = DD/MM/YYYY HH24:MI:SS
		Calendar c = Calendar.getInstance();
		c.setTimeInMillis(t);
		c.set(Calendar.MILLISECOND, 0);
		return new Timestamp(c.getTimeInMillis());
	}

	public static void init(String url, String user, String pwd, int maxActive) {
		log.info("Init EMAS DB connection pool, url=" + url + ", user=" + user + ", maxActive=" + maxActive);
		//
		// First, we'll need a ObjectPool that serves as the
		// actual pool of connections.
		//
		// We'll use a GenericObjectPool instance, although
		// any ObjectPool implementation will suffice.
		//
		AbandonedConfig abandonedConfig = new AbandonedConfig();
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

		pools = new DataSourceWrapper(poolingDataSource, connectionPool);
	}

	public static Connection getEmasConnection() throws SQLException {
		return getEmasConnection(false);
	}

	public static Connection getEmasConnection(boolean autoCommit) throws SQLException {
		Connection conn = pools.ds.getConnection();
		conn.setAutoCommit(autoCommit);
		return conn;
	}

	public static void close(Connection conn) {
		if (conn != null)
			try {
				conn.close();
			} catch (SQLException e) {
				log.error(e);
			}
	}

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

	public static void setAutoCommit(Connection conn, boolean autoCommit) {
		try {
			conn.setAutoCommit(autoCommit);
		} catch (Exception e) {
			log.error(e);
		}
	}

	public static void rollback(Connection conn) {
		try {
			conn.rollback();
		} catch (Exception e) {
			log.error(e);
		}
	}
}
