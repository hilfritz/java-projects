package itransport.oim.intf.rimsro;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import org.apache.log4j.Logger;

/**
 * This class encapsulates all the database handling functions.
 *
 * @author	Wang Shao Jun (CET)
 * @project	TI-HUB
 */

public class DB_Handler 
{
	protected Connection con_;
	private static Logger log = Logger.getLogger(DB_Handler.class);

	/** connection parameters */
	String _hostname;
	String _listenport;
	String _serviceid;
	String _username;
	String _passwd;
	String _connect_str;
	boolean _status = false;

	/** resultset & statement & return value*/
	ResultSet _rs;
	Statement _stmt;
	int _rc;

	/**
	 * Initialize parameters and register jdbc driver.
	 */
	public DB_Handler(String hostname, String listener_port, String service_id,
			String user_name, String password) 
	{
		try 
		{
			_hostname = hostname;
			_listenport = listener_port;
			_serviceid = service_id;
			_username = user_name;
			_passwd = password;
			DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
			_connect_str = "jdbc:oracle:thin:@"+_hostname+":"+_listenport+":"+_serviceid;
			log.info(_connect_str);
		}
		catch(Exception e) 
		{
			log.error("DB_Handler.DB_Handler "+e.toString());
			System.err.println(this);
			System.err.println(e);
			System.exit(1);
		}
	} /* END OF CONSTRUCTOR */

	/**
	 * Connect to the Oracle database
	 *
	 * @return	true if connection is established successfully, false otherwise.
	 */
	public boolean connect() 
	{
		try 
		{
			//load Oracle driver
			DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
			//connect to the remote database
			con_ = DriverManager.getConnection(_connect_str, _username, _passwd);
			//System.out.println("Connected to the Oracle server with " + _connect_str);
			log.info("Connected to the Oracle server with " + _connect_str);
			_status = true;
		}
		catch(Exception e) 
		{
			log.error("DB_Handler.connect "+e.toString());
			_status = false;
			//e.printStackTrace();
			//System.err.println("Connect error");
		}
		return _status;
	} /* END OF connect() */

	/**
	 * Execute the query and return the resultset.
	 *
	 * @param query	String the query to be executed.
	 * @return		the result of the query
	 */
	public ResultSet exec(String query) 
	{
		try 
		{
			_stmt = con_.createStatement();
			_rs = _stmt.executeQuery(query);
		}
		catch(Exception e) 
		{
			log.error("DB_Handler.exec "+e.toString());
			//e.printStackTrace();
		}
		return _rs;
	} /* END OF exec() */

	/**
	 * Execute the query and return the resultset. 
	 * This function will close the existing opened statement and resultset.
	 *
	 * @param query	String the query to be executed.
	 * @return		the result of the query
	 */
	public ResultSet execWithStatementRelease(String query) 
	{
		disconnt();
		connect();
		
		try 
		{
			_stmt = con_.createStatement();
			_rs = _stmt.executeQuery(query);
		}
		catch(Exception e) 
		{
			log.error("DB_Handler.exec ", e);
		}
		return _rs;
	} /* END OF exec() */

	/**
	 * Execute the update (insert,delete,update) and return the int (rowCount that is affected).
	 *
	 * @param query	the update query to be executed.
	 * @return		the number of rows affected.
	 */
	public int execUpdate(String query) 
	{
		try 
		{
			_stmt = con_.createStatement();
			_rc = _stmt.executeUpdate(query);
		}
		catch(Exception e) 
		{
			log.error("DB_Handler.execUpdate "+e.toString());
			//e.printStackTrace();
		}
		return _rc;
	} /* END OF exec() */

	/**
	 * Disconnect from the Oracle database
	 */
	public void disconnt() 
	{
		if (_rs!=null)
		{
			try
			{
				_rs.close();
			}
			catch(Exception e)
			{}
			finally
			{
				_rs = null;
			}
		}
		if (_stmt!=null)
		{
			try
			{
				_stmt.close();
			}
			catch(Exception e)
			{}
			finally
			{
				_stmt = null;
			}
		}
		if (con_!=null)
		{
			try
			{
				con_.close();
			}
			catch(Exception e)
			{}
			finally
			{
				con_ = null;
			}
		}
	} /* END OF disconnt() */
} /* END OF CLASS: DB_Handler */