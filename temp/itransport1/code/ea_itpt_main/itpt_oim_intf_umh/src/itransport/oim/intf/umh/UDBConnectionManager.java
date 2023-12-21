package itransport.oim.intf.umh;

import itransport.utils.DB_Connection;
import itransport.utils.DB_Connection.CONN;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * <p>Title: UMH Interface</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1.1
 */

public class UDBConnectionManager {

	static private ULogger _log = ULogger.getLogger(UDBConnectionManager.class);

	static private UDBConnectionManager instance= new UDBConnectionManager(); // The single instance

	/**
	 * A private constructor since this is a Singleton
	 */
	private UDBConnectionManager() {
	}

	/**
	 * Returns the single instance, creating one if it's the
	 * first time this method is called.
	 *
	 * @return DBConnectionManager The single instance.
	 */
	public static synchronized UDBConnectionManager getInstance() {
		return instance;
	}

	/**
	 * Returns an open connection. If no one is available, and the max
	 * number of connections has not been reached, a new connection is
	 * created.
	 *
	 * @param name The pool name as defined in the properties file
	 * @return Connection The connection or null
	 */
	public Connection getConnection(String name) throws SQLException {
		/*if (UConsts.DB_CONNPOOLNAME_FB.equals(name)) {
			return DB_Connection.getConnection(CONN.FB);
		}  else*/ if (UConsts.DB_CONNPOOLNAME_OPE.equals(name)) {
			return DB_Connection.getConnection(CONN.OPE);
		}  else if (UConsts.DB_CONNPOOLNAME_STG.equals(name)) {
			return DB_Connection.getConnection(CONN.STG);
		}
		return null;
	}

	/**
	 * Returns a connection to the named pool.
	 *
	 * @param name The pool name as defined in the properties file
	 * @param con The Connection
	 */
	public void freeConnection(String name, Connection con) {
		DB_Connection.close(con);
	}


	/**
	 * Loads properties and initializes the instance with its values.
	 */
	public static void initInstance() throws SQLException {
		DB_Connection.initPool(CONN.OPE, 
				UConfigs.getDB_OpURL(), 
				USecurityManager.getOpDBUserID(), 
				USecurityManager.getOpDBDecPwd(), 
				UConfigs.getDB_OpMaxConn());

//		DB_Connection.initPool(CONN.FB,
//				UConfigs.getDB_FbURL(), 
//				USecurityManager.getFbDBUserID(), 
//				USecurityManager.getFbDBDecPwd(), 
//				UConfigs.getDB_FbMaxConn());

		DB_Connection.initPool(CONN.STG,
				UConfigs.getDB_StgURL(), 
				USecurityManager.getStgSrvDBUserID(), 
				USecurityManager.getStgSrvDBDecPwd(), 
				UConfigs.getDB_StgMaxConn());
	}
}