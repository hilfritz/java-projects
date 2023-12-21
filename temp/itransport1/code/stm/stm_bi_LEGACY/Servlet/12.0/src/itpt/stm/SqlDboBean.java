package itpt.stm;

import java.sql.Connection;
import java.sql.DriverManager;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.hibernate.StatACLDao;
import itpt.stm.utils.ExceptionUtil;

public abstract class SqlDboBean {
	private static Log logger = LogFactory.getLog(SqlDboBean.class);

	private String myOracleDriver = SMconstant.ORACLE_DRIVER;
	private String myURL = SMconstant.ORACLE_URL;
	private String myusername = SMconstant.ORACLE_DBO_USERNAME;
	private String mypassword = SMconstant.ORACLE_DBO_PASSWORD;

	// Connection myConn = DriverManager.getConnection(url, "dev", "dev");

	protected Connection myConn;

	public SqlDboBean() {
	}

	public void makeJDBCConnection() throws Exception {
		Class.forName(myOracleDriver);
		myConn = DriverManager.getConnection(myURL, myusername, mypassword);
	}

	public void makeConnection() throws Exception {
		logger.info("Entering makeConnection.");

		DaoFactory factory = DaoFactory.getInstance();
		try {
			StatACLDao statACLDao = (StatACLDao) factory.getStatACLDao();
			myConn = statACLDao.getConnection();

			logger.info("myConn = " + myConn);
			logger.info("isClosed = " + myConn.isClosed());

			// open using manual JDBC connection
			if (myConn.isClosed()) {
				makeJDBCConnection();
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered exception on makeConnection() = " + ExceptionUtil.getStackTrace(e));
		}
	}

	public abstract void cleanup() throws Exception;

	public void takeDown() throws Exception {
		if (myConn != null) {
			myConn.close();
			myConn = null;
		}
	}

	public void setAutoCommit(boolean commitFlag) throws Exception {
		if (myConn != null)
			myConn.setAutoCommit(commitFlag);
	}

	public void Commit() throws Exception {
		if (myConn != null)
			myConn.commit();
	}

	public void RollBack() throws Exception {
		if (myConn != null)
			myConn.rollback();
	}
}
