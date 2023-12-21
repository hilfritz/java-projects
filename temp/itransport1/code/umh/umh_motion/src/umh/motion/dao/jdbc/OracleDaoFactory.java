package umh.motion.dao.jdbc;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import umh.motion.common.util.StringUtil;
import umh.motion.dao.DaoFactory;
import umh.motion.pool.ConnectionPool;

public class OracleDaoFactory extends DaoFactory {
	private static Log logger = LogFactory.getLog(OracleDaoFactory.class);

	private static final ThreadLocal tls = new ThreadLocal();
	private static final ThreadLocal tlsPool = new ThreadLocal();
	private static final String DRIVER_NAME = "oracle.jdbc.driver.OracleDriver";

	private String dbUsername;
	private String dbPassword;
	private String url;
	private String driverName;
	private int dbFetchSize;
	private String appServerName;

	// for "virtual" workroder
	private String siteId;
	private String woSeed;

	private String defaultSites;

	private int rowsLimit;

	private String saltKey;

	// Connection pool
	private int minPool;
	private int maxPool;

	public OracleDaoFactory() {
		getProperty();
	}

	public LoginDao getLoginDao() {
		final LoginDao loginDao = new LoginDao();
		loginDao.setConnection(getCurrentConnection(), getURL(), getDriverName(), getSaltKey());
		loginDao.setConnectionPool(getCurrentConnectionPool());
		loginDao.setDbFetchSize(getDbFetchSize());
		loginDao.setDefaultSites(getDefaultSites());

		return loginDao;
	}

	public CompanyDao getCompanyDao() {
		final CompanyDao companyDao = new CompanyDao();
		companyDao.setConnection(getCurrentConnection());
		companyDao.setConnectionPool(getCurrentConnectionPool());
		companyDao.setDbFetchSize(getDbFetchSize());
		companyDao.setDefaultSites(getDefaultSites());

		return companyDao;
	}

	public EquipmentDao getEquipmentDao() {
		final EquipmentDao equipmentDao = new EquipmentDao();
		equipmentDao.setConnection(getCurrentConnection());
		equipmentDao.setConnectionPool(getCurrentConnectionPool());
		equipmentDao.setDbFetchSize(getDbFetchSize());
		equipmentDao.setDefaultSites(getDefaultSites());

		return equipmentDao;
	}

	public EquipmentTypeDao getEquipmentTypeDao() {
		final EquipmentTypeDao equipmentTypeDao = new EquipmentTypeDao();
		equipmentTypeDao.setConnection(getCurrentConnection());
		equipmentTypeDao.setConnectionPool(getCurrentConnectionPool());
		equipmentTypeDao.setDbFetchSize(getDbFetchSize());
		equipmentTypeDao.setDefaultSites(getDefaultSites());

		return equipmentTypeDao;
	}

	public LocationTypeDao getLocationTypeDao() {
		final LocationTypeDao locationTypeDao = new LocationTypeDao();
		locationTypeDao.setConnection(getCurrentConnection());
		locationTypeDao.setConnectionPool(getCurrentConnectionPool());
		locationTypeDao.setDbFetchSize(getDbFetchSize());
		locationTypeDao.setDefaultSites(getDefaultSites());

		return locationTypeDao;
	}

	public LocationDao getLocationDao() {
		final LocationDao locationDao = new LocationDao();
		locationDao.setConnection(getCurrentConnection());
		locationDao.setConnectionPool(getCurrentConnectionPool());
		locationDao.setDbFetchSize(getDbFetchSize());
		locationDao.setDefaultSites(getDefaultSites());

		return locationDao;
	}

	public WOPriorityDao getWOPriorityDao() {
		final WOPriorityDao woPriorityDao = new WOPriorityDao();
		woPriorityDao.setConnection(getCurrentConnection());
		woPriorityDao.setConnectionPool(getCurrentConnectionPool());
		woPriorityDao.setDbFetchSize(getDbFetchSize());
		woPriorityDao.setDefaultSites(getDefaultSites());

		return woPriorityDao;
	}

	public LaborDao getLaborDao() {
		final LaborDao laborDao = new LaborDao();
		laborDao.setConnection(getCurrentConnection());
		laborDao.setConnectionPool(getCurrentConnectionPool());
		laborDao.setDbFetchSize(getDbFetchSize());
		laborDao.setDefaultSites(getDefaultSites());

		return laborDao;
	}

	public LaborGroupsDao getLaborGroupsDao() {
		final LaborGroupsDao laborGroupsDao = new LaborGroupsDao();
		laborGroupsDao.setConnection(getCurrentConnection());
		laborGroupsDao.setConnectionPool(getCurrentConnectionPool());
		laborGroupsDao.setDbFetchSize(getDbFetchSize());
		laborGroupsDao.setDefaultSites(getDefaultSites());

		return laborGroupsDao;
	}

	public FailureClassDao getFailureClassDao() {
		final FailureClassDao failureClassDao = new FailureClassDao();
		failureClassDao.setConnection(getCurrentConnection());
		failureClassDao.setConnectionPool(getCurrentConnectionPool());
		failureClassDao.setDbFetchSize(getDbFetchSize());
		failureClassDao.setDefaultSites(getDefaultSites());

		return failureClassDao;
	}

	public ServiceContractDao getServiceContractDao() {
		final ServiceContractDao serviceContractDao = new ServiceContractDao();
		serviceContractDao.setConnection(getCurrentConnection());
		serviceContractDao.setConnectionPool(getCurrentConnectionPool());
		serviceContractDao.setDbFetchSize(getDbFetchSize());
		serviceContractDao.setDefaultSites(getDefaultSites());

		return serviceContractDao;
	}

	public RequestWorkorderIDDao getRequestWorkorderIDDao() {
		final RequestWorkorderIDDao requestWorkorderIDDao = new RequestWorkorderIDDao();
		requestWorkorderIDDao.setConnection(getCurrentConnection());
		requestWorkorderIDDao.setConnectionPool(getCurrentConnectionPool());
		requestWorkorderIDDao.setSiteId(getSiteId());
		requestWorkorderIDDao.setWOSeed(getWOSeed());

		return requestWorkorderIDDao;
	}

	public WorkorderDao getWorkorderDao() {
		final WorkorderDao workorderDao = new WorkorderDao();
		workorderDao.setConnection(getCurrentConnection(), getSaltKey());
		workorderDao.setConnectionPool(getCurrentConnectionPool());
		workorderDao.setDbFetchSize(getDbFetchSize());
		workorderDao.setDbUsername(getDbUsername());
		workorderDao.setDbPassword(getDbPassword());
		workorderDao.setAppServerName(getAppServerName());
		workorderDao.setDefaultSites(getDefaultSites());
		workorderDao.setRowsLimit(getRowsLimit());

		return workorderDao;
	}

	protected synchronized Connection getConnection() {
		Connection con = null;

		try {
			Class.forName(DRIVER_NAME);

			con = DriverManager.getConnection(getURL(), getDbUsername(), getDbPassword());
		} catch (ClassNotFoundException e) {
			logger.error("ClassNotFoundException on getConnection(): ", e);
			con = null;
		} catch (SQLException e) {
			logger.error("SQLException on getConnection(): ", e);
			e.printStackTrace();

			con = null;
		}

		return con;
	}

	protected synchronized ConnectionPool getConnectionPool() {
		ConnectionPool connectionPool = null;

		try {
			connectionPool = new ConnectionPool(DRIVER_NAME, getURL(), getDbUsername(), getDbPassword(), getMinPool(),
					getMaxPool(), true);

			// connectionPool = new ConnectionPool(DRIVER_NAME, getURL(), getDbUsername(), getDbPassword());
		} catch (SQLException sqle) {
			sqle.printStackTrace();
			logger.error("[OracleDaoFactory] Error making pool: ", sqle);
			connectionPool = null;
		}

		return connectionPool;
	}

	private synchronized ConnectionPool getCurrentConnectionPool() {
		ConnectionPool connPool = (ConnectionPool) tlsPool.get();
		if (connPool == null) {
			connPool = getConnectionPool();
			tlsPool.set(connPool);
		}

		return connPool;
	}

	private synchronized Connection getCurrentConnection() {
		Connection conn = (Connection) tls.get();
		if (conn == null) {
			conn = getConnection();
			tls.set(conn);
		}

		return conn;
	}

	public synchronized void flushSession() throws SQLException {
		Connection conn = (Connection) tls.get();
		if (conn != null) {
			conn.commit();
		}
	}

	public synchronized void closeSession() throws SQLException {
		Connection conn = (Connection) tls.get();
		if (conn != null && !conn.isClosed()) {
			conn.close();
		}
		conn = null;
		tls.set(null);
	}

	private final void getProperty() {
		final Properties pt = new Properties();

		try {
			pt.load(this.getClass().getResourceAsStream("/webservice.properties"));
			final String ptyDBServerName = pt.getProperty("PTY_MOTION_DBSERVERNAME");
			final String ptyDBPortNumber = pt.getProperty("PTY_MOTION_DBPORTNUMBER");
			final String ptyDBUsername = pt.getProperty("PTY_MOTION_DBUSERNAME");
			final String ptyEncDbPassword = pt.getProperty("PTY_MOTION_ENCUMHDBLOGIN");
			final String ptyDBSid = pt.getProperty("PTY_MOTION_DBSID");
			final String ptyDBDriverName = pt.getProperty("PTY_MOTION_DBDRIVERNAME");
			final String ptyDBFetchSize = pt.getProperty("PTY_MOTION_DBFETCHSIZE");
			final String ptyWOSiteId = pt.getProperty("PTY_MOTION_WORKORDER_SITEID");
			final String ptyWOSeed = pt.getProperty("PTY_MOTION_WORKORDER_SEED");
			final String ptyAppServerName = pt.getProperty("PTY_MOTION_APPSERVERNAME");
			final String ptyDefaultSites = pt.getProperty("PTY_MOTION_WORKORDER_DEFAULT_SITES");
			final String ptyInitConPool = pt.getProperty("PTY_MOTION_INITIAL_CONN");
			final String ptyMaxConPool = pt.getProperty("PTY_MOTION_MAXIMUM_CONN");
			final String ptyRowsLimit = pt.getProperty("PTY_MOTION_ROWS_LIMIT");
			final String ptySaltKey = pt.getProperty("PTY_MOTION_SALTKEY");

			String decDbPassword = "";
			byte[] dec;
			if (ptyEncDbPassword != null) {
				dec = new sun.misc.BASE64Decoder().decodeBuffer(ptyEncDbPassword);
				decDbPassword = new String(dec, "UTF8");
			}

			setDbUsername(ptyDBUsername);
			setDbPassword(decDbPassword);
			setURL("jdbc:oracle:thin:@" + ptyDBServerName + ":" + ptyDBPortNumber + ":" + ptyDBSid);
			setDriverName((ptyDBDriverName == null) ? DRIVER_NAME : ptyDBDriverName);
			setAppServerName(ptyAppServerName);

			if (!StringUtil.isEmptyString(ptyDBFetchSize)) {
				final int intDbFetchSize = Integer.parseInt(ptyDBFetchSize);
				setDbFetchSize(intDbFetchSize);
			}

			setSiteId(ptyWOSiteId);
			setWOSeed(ptyWOSeed);
			setDefaultSites(ptyDefaultSites);

			if (!StringUtil.isEmptyString(ptyInitConPool)) {
				final int intInitPool = Integer.parseInt(ptyInitConPool);
				setMinPool(intInitPool);
			}

			if (!StringUtil.isEmptyString(ptyMaxConPool)) {
				final int intMaxPool = Integer.parseInt(ptyMaxConPool);
				setMaxPool(intMaxPool);
			}

			if (!StringUtil.isEmptyString(ptyRowsLimit)) {
				final int intMaxRowsLimit = Integer.parseInt(ptyRowsLimit);
				setRowsLimit(intMaxRowsLimit);
			} else {
				setRowsLimit(100);
			}

			setSaltKey(ptySaltKey);
		} catch (IOException ioe) {
			logger.error("[WebService] Encountered IO Exception", ioe);
			ioe.printStackTrace();
		}
	}

	private final String getDbUsername() {
		return dbUsername;
	}

	private void setDbUsername(String dbUsername) {
		this.dbUsername = dbUsername;
	}

	private final String getDbPassword() {
		return dbPassword;
	}

	private void setDbPassword(final String dbPassword) {
		this.dbPassword = dbPassword;
	}

	private final String getURL() {
		return url;
	}

	public void setURL(final String url) {
		this.url = url;
	}

	private final String getDriverName() {
		return driverName;
	}

	private void setDriverName(final String driverName) {
		this.driverName = driverName;
	}

	private final int getDbFetchSize() {
		return dbFetchSize;
	}

	private void setDbFetchSize(final int dbFetchSize) {
		this.dbFetchSize = dbFetchSize;
	}

	private final String getSiteId() {
		return siteId;
	}

	private void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	private String getWOSeed() {
		return woSeed;
	}

	private void setWOSeed(final String woSeed) {
		this.woSeed = woSeed;
	}

	private String getAppServerName() {
		return appServerName;
	}

	private void setAppServerName(final String appServerName) {
		this.appServerName = appServerName;
	}

	private String getDefaultSites() {
		return defaultSites;
	}

	private void setDefaultSites(String defaultSites) {
		this.defaultSites = defaultSites;
	}

	private int getMinPool() {
		return minPool;
	}

	private void setMinPool(int minPool) {
		this.minPool = minPool;
	}

	private int getMaxPool() {
		return maxPool;
	}

	private void setMaxPool(int maxPool) {
		this.maxPool = maxPool;
	}

	public int getRowsLimit() {
		return rowsLimit;
	}

	public void setRowsLimit(int rowsLimit) {
		this.rowsLimit = rowsLimit;
	}

	private String getSaltKey() {
		return saltKey;
	}

	public void setSaltKey(String saltKey) {
		this.saltKey = saltKey;
	}
}
