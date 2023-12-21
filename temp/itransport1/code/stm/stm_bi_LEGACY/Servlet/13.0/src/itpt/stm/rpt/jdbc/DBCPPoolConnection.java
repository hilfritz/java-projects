package itpt.stm.rpt.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

import javax.sql.DataSource;

import org.apache.commons.dbcp.cpdsadapter.DriverAdapterCPDS;
import org.apache.commons.dbcp.datasources.SharedPoolDataSource;

import itpt.stm.exceptions.DBException;


/**
 * NOT IN USED
 *
 */
public class DBCPPoolConnection 
{
	private static DataSource ds;

	public DBCPPoolConnection()
	{
	}

	public void initDriver(Properties prop) throws DBException
	{
		try
		{
			DriverAdapterCPDS cpds = new DriverAdapterCPDS();
	        cpds.setDriver(prop.getProperty("db.driver"));
	        cpds.setUrl(prop.getProperty("db.url"));
	        cpds.setUser(prop.getProperty("db.user"));
	        cpds.setPassword(prop.getProperty("db.password"));

	        String dbMaxConnection = prop.getProperty("db.maxactiveconnection");

	        SharedPoolDataSource tds = new SharedPoolDataSource();
	        tds.setConnectionPoolDataSource(cpds);
	        tds.setMaxActive(new Integer(dbMaxConnection).intValue());
	        tds.setMaxWait(50);

	        ds = tds;
		}
		catch(Exception e)
		{
			throw new DBException(e);
		}
	}

	public Connection getConnection() throws SQLException
	{
		 return (ds != null) ? ds.getConnection() : null;
	} 

	public synchronized void close() throws Exception 
	{
		if (ds != null)
		{
			DriverAdapterCPDS cpds = (DriverAdapterCPDS) ((SharedPoolDataSource)ds).getConnectionPoolDataSource();
			if (cpds.getUrl() != null)
			{
				DriverManager.deregisterDriver(DriverManager.getDriver(cpds.getUrl()));
			}
			((SharedPoolDataSource)ds).close();
		}
    }

	/*public static void setupDriver(String connectURI) throws Exception 
	{
        //
        // First, we'll need a ObjectPool that serves as the
        // actual pool of connections.
        //
        // We'll use a GenericObjectPool instance, although
        // any ObjectPool implementation will suffice.
        //
        ObjectPool connectionPool = new GenericObjectPool(null);

        //
        // Next, we'll create a ConnectionFactory that the
        // pool will use to create Connections.
        // We'll use the DriverManagerConnectionFactory,
        // using the connect string passed in the command line
        // arguments.
        //
        ConnectionFactory connectionFactory = new DriverManagerConnectionFactory(connectURI,null);

        //
        // Now we'll create the PoolableConnectionFactory, which wraps
        // the "real" Connections created by the ConnectionFactory with
        // the classes that implement the pooling functionality.
        //
        PoolableConnectionFactory poolableConnectionFactory = new PoolableConnectionFactory(connectionFactory,connectionPool,null,null,false,true);

        //
        // Finally, we create the PoolingDriver itself...
        //
        Class.forName("org.apache.commons.dbcp.PoolingDriver");
        PoolingDriver driver = (PoolingDriver) DriverManager.getDriver("jdbc:apache:commons:dbcp:");

        //
        // ...and register our pool with it.
        //
        driver.registerPool("example",connectionPool);

        //
        // Now we can just use the connect string "jdbc:apache:commons:dbcp:example"
        // to access our pool of Connections.
        //
    }*/
}
