package itpt.stm.commons.dao.hibernate;


import java.lang.reflect.Method;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

import oracle.jdbc.OracleConnection;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.HibernateException;
import org.hibernate.connection.C3P0ConnectionProvider;
import org.hibernate.connection.ConnectionProvider;

import com.mchange.v2.c3p0.C3P0ProxyConnection;

import itpt.stm.utils.ExceptionUtil;

/**
 * This class is used to implement proxy connection on oracle database using a datasource.
 * 
 * @author Suharman Djaja
 * @version 1.0   $Date: 2008/08/29 08:17:53 $ 29082008
 */
public class ProxyConnectionProvider extends C3P0ConnectionProvider implements ConnectionProvider 
{
	private Method getRawConnectionMethod;
	public static String userName;
	
	public static Log logger = LogFactory.getLog(ProxyConnectionProvider.class);

	public void configure(Properties props) throws HibernateException 
	{
		super.configure(props);
	}

	public static Connection getRawConnection(Connection con) 
	{
        return con;
    }

	public synchronized Connection getConnection() throws SQLException
	{
		logger.debug("Entering getConnection");

		String user = getUserName();

		Connection my = super.getConnection();
		
		if (user == null) 
		{
			logger.debug("Connection = "+ my);
			return my;
		} 
		else 
		{
			try 
			{
				this.getRawConnectionMethod = getClass().getMethod("getRawConnection", new Class[] {Connection.class});
			}
			catch (NoSuchMethodException ex) 
			{
				throw new IllegalStateException("Internal error in getting getRawConnection() method : " + ex.getMessage());
			}

			OracleConnection conn = null;
			if (my instanceof C3P0ProxyConnection) 
			{
				C3P0ProxyConnection cpCon = (C3P0ProxyConnection) my;
				try {
					conn = (OracleConnection) cpCon.rawConnectionOperation(
							this.getRawConnectionMethod, null, new Object[] {C3P0ProxyConnection.RAW_CONNECTION});
				}
				catch (Exception ex) 
				{
					ex.printStackTrace();
					logger.error("Could not retrieve C3P0's raw connection" + ExceptionUtil.getStackTrace(ex));
				}
			}

			logger.debug("OracleConnection = "+ conn);

			// close any proxy sessions that would still exist on the connection
			if (conn != null && conn.isProxySession())
			{
				logger.debug("Close opened connection");
				conn.close(OracleConnection.PROXY_SESSION);
				conn.close();
			}
			
			Properties prop = new Properties();
			prop.put(OracleConnection.PROXY_USER_NAME, getUserName());

			if (conn != null)
			{
				logger.debug("OpenProxySession with username = "+ getUserName());
				conn.openProxySession(OracleConnection.PROXYTYPE_USER_NAME, prop);
			}
			else
			{
				logger.debug("OracleConnection is null");
			}
	
			return conn;
		}
	}

	public void closeConnection(Connection conn) throws SQLException 
	{
		logger.debug("Entering Close connection = " + conn);
		// check whether it's an instance of OracleConnection
        if ( conn instanceof OracleConnection ) 
        {
        	logger.debug("Close Oracle Connection");
        	OracleConnection oconn = (OracleConnection) conn;
        	if (oconn.isProxySession()) 
        	{
        		logger.debug("Close Oracle Proxy Session");
        		oconn.close(OracleConnection.PROXY_SESSION);
        	}
        	oconn.close();
    		super.closeConnection(oconn);
        }
        else
        {
        	logger.debug("Close Normal Oracle Session");
        	conn.close();
        	super.closeConnection(conn);
        }
    }

	/*public void close() 
	{
		logger.debug("Entering Close");
		
		try
		{
			if ( super.getConnection() instanceof OracleConnection ) {
	        	((OracleConnection) super.getConnection()).close(OracleConnection.PROXY_SESSION);
	        } else {
				super.close();
			}
		} catch(SQLException e) {
			e.printStackTrace();
		}
	}*/

	public String getUserName() 
	{
		return userName;
	}

	public void close() throws HibernateException 
	{
	
	}

	public boolean supportsAggressiveRelease()
	{
		return false;
	}
}
