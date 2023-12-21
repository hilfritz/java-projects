package itransport.tem.ruleengine.db;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import ilog.rules.dbms.IlrDbBasicIntegrityManager;
import ilog.rules.dbms.IlrDbDataSource;

import itransport.tem.utils.TEMPpty;

public class DbSource {
	private static final Log LOG = LogFactory.getLog(DbSource.class);
	private final String jdbcDriver;
	private final String dbURL;
	private final String dbUser;
	private final String dbPassword;
	private final String dbURLTest;
	private final String dbUserTest;
	private final String dbPasswordTest;
	private final String dbURLHist;
	private final String dbUserHist;
	private final String dbPasswordHist;
	public static int dbConnectCount2 = 0;
	public static int dbClosedCount2 = 0;

	public DbSource() {
		this.jdbcDriver = TEMPpty.jdbcDriver;

		this.dbURL = TEMPpty.dbURLLive;
		this.dbUser = TEMPpty.dbUserLive;
		this.dbPassword = TEMPpty.dbPasswordLive;

		this.dbURLTest = TEMPpty.dbURLTest;
		this.dbUserTest = TEMPpty.dbUserTest;
		this.dbPasswordTest = TEMPpty.dbPasswordTest;

		this.dbURLHist = TEMPpty.dbURLHist;
		this.dbUserHist = TEMPpty.dbUserHist;
		this.dbPasswordHist = TEMPpty.dbPasswordHist;
	}

	public IlrDbDataSource getDbSource() {
		IlrDbDataSource dataSrc = null;
		try {
			dataSrc = new IlrDbDataSource(this.dbURL, this.dbUser, this.dbPassword);
			IlrDbDataSource.registerJdbcDriver(this.jdbcDriver);
			dataSrc.setIntegrityManager(new IlrDbBasicIntegrityManager());
			dataSrc.connect();

		} catch (final Exception e) {
			LOG.error("Exception in getDbSource: " + e.getMessage());
		}
		return dataSrc;
	}

	public IlrDbDataSource getDbSourceTest() {
		IlrDbDataSource dataSrc = null;
		try {
			dataSrc = new IlrDbDataSource(this.dbURLTest, this.dbUserTest, this.dbPasswordTest);

			IlrDbDataSource.registerJdbcDriver(this.jdbcDriver);
			dataSrc.setIntegrityManager(new IlrDbBasicIntegrityManager());
			dataSrc.connect();

		} catch (final Exception e) {
			LOG.error("Exception in getDbSourceTest: " + e.getMessage());
		}
		return dataSrc;
	}

	public IlrDbDataSource getDbSourceHist() {
		IlrDbDataSource dataSrc = null;
		try {
			dataSrc = new IlrDbDataSource(this.dbURLHist, this.dbUserHist, this.dbPasswordHist);

			IlrDbDataSource.registerJdbcDriver(this.jdbcDriver);
			dataSrc.setIntegrityManager(new IlrDbBasicIntegrityManager());
			dataSrc.connect();

		} catch (final Exception e) {
			LOG.error("Exception in getDbSourceHist: " + e.getMessage());
		}
		return dataSrc;
	}
}