package itransport.mysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.regex.Matcher;

import org.apache.commons.dbcp.ConnectionFactory;
import org.apache.commons.dbcp.DriverManagerConnectionFactory;
import org.apache.commons.dbcp.PoolableConnectionFactory;
import org.apache.commons.dbcp.PoolingDriver;
import org.apache.commons.pool.impl.GenericObjectPool;

public class MysqlConnectionPool {
	private static final String	CONNECTION_STRING	= "jdbc:mysql://HOSTNAME:PORT/SCHEMA?user=USERNAME&password=PASSWORD";
	private static final String	DRIVER				= "jdbc:apache:commons:dbcp:";
	private String				poolName			= null;

	/**
	 * This will create the Mysql DB Connection Pool
	 * 
	 * @param username
	 * @param password
	 * @param port
	 * @param ip
	 * @param schema
	 * @param poolName
	 * @param maxPoolSize
	 * @throws Exception
	 */
	public MysqlConnectionPool(	String username,
								String password,
								String port,
								String ip,
								String schema,
								String poolName,
								int maxPoolSize) throws Exception {
		this.poolName = poolName;
		String connectionUrl = getDBConnectionString(username, password, port, ip, schema);
		setupConnectionPool(connectionUrl, maxPoolSize);
	}

	public Connection getConnection() throws Exception {
		return DriverManager.getConnection(getFullDriverString());
	}

	private String getFullDriverString() {
		return DRIVER + poolName;
	}

	private static String
			getDBConnectionString(String username, String password, String port, String ip, String schema) {
		return CONNECTION_STRING.replaceFirst("HOSTNAME", ip)
								.replaceFirst("PORT", port)
								.replaceFirst("SCHEMA", schema)
								.replaceFirst("USERNAME", username)
								.replaceFirst("PASSWORD", Matcher.quoteReplacement(password));
	}

	private void setupConnectionPool(String connectURI, int maxPoolSize) throws Exception {

		DriverManager.registerDriver(new com.mysql.jdbc.Driver());

		//
		// First, we'll need a ObjectPool that serves as the
		// actual pool of connections.
		//
		// We'll use a GenericObjectPool instance, although
		// any ObjectPool implementation will suffice.
		//
		GenericObjectPool connectionPool = new GenericObjectPool(null);
		connectionPool.setMaxActive(maxPoolSize);
		connectionPool.setMaxIdle(10);
		connectionPool.setMinIdle(5);
		connectionPool.setTestWhileIdle(true);
		connectionPool.setMinEvictableIdleTimeMillis(30 * 1000 * 60);
		connectionPool.setTimeBetweenEvictionRunsMillis(30 * 1000 * 60);
		connectionPool.setNumTestsPerEvictionRun(maxPoolSize);

		//
		// Next, we'll create a ConnectionFactory that the
		// pool will use to create Connections.
		// We'll use the DriverManagerConnectionFactory,
		// using the connect string passed in the command line
		// arguments.
		//
		ConnectionFactory connectionFactory = new DriverManagerConnectionFactory(connectURI, null);

		//
		// Now we'll create the PoolableConnectionFactory, which wraps
		// the "real" Connections created by the ConnectionFactory with
		// the classes that implement the pooling functionality.
		//
		new PoolableConnectionFactory(connectionFactory, connectionPool, null, "SELECT 1", false, true);

		//
		// Finally, we create the PoolingDriver itself...
		//
		Class.forName("org.apache.commons.dbcp.PoolingDriver");
		DriverManager.registerDriver(new org.apache.commons.dbcp.PoolingDriver());
		PoolingDriver driver = (PoolingDriver) DriverManager.getDriver(DRIVER);

		//
		// ...and register our pool with it.
		//
		driver.registerPool(poolName, connectionPool);

		//
		// Now we can just use the connect string
		// "jdbc:apache:commons:dbcp:example"
		// to access our pool of Connections.
		//
	}

	public void shutdownConnectionPool() throws Exception {
		PoolingDriver driver = (PoolingDriver) DriverManager.getDriver(DRIVER);
		driver.closePool(poolName);
	}
}
