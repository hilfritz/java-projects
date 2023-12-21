package itransport.tem.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import oracle.jdbc.OracleDriver;
import oracle.jdbc.OracleResultSet;
import oracle.jdbc.OracleResultSetMetaData;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.utils.TEMPpty;

/**
 * Manage database connections
 */
public class DBConnect {
	private static final Log LOG = LogFactory.getLog(DBConnect.class);

	private final String jdbcDriver;
	private final String dbURL;
	private final String dbUser;
	private final String dbPassword;
	private Statement stmt = null;
	private OracleResultSet rsSet = null;
	private PreparedStatement pstmt;
	private Statement tmpStmt = null;
	private Connection connection = null;

	public DBConnect(final String jdbcDriver, final String dbURL, final String dbUser, final String dbPassword)
			throws SQLException {
		this.jdbcDriver = jdbcDriver;
		this.dbURL = dbURL;
		this.dbUser = dbUser;
		this.dbPassword = dbPassword;

		try {
			// LOG.debug("DBConnect(): url=" + dbURL + ", user=" + this.dbUser + ", pwd=" + this.dbPassword);
			connect();

		} catch (final SQLException e) {
			LOG.error("Problem connecting to database " + dbURL + ":" + e.getMessage());
			throw e;
		}
	}

	public final Connection getConnection() {
		return this.connection;
	}

	public final void setConnection(final Connection connection) {
		this.connection = connection;
	}

	public final void setAutoCommit(final boolean flag) throws SQLException {
		try {
			this.connection.setAutoCommit(flag);
		} catch (final SQLException sqle) {
			LOG.error("Error in setting the AutoCommit to " + flag + ":" + sqle.getMessage());
			throw sqle;
		}
		LOG.info("Auto-commit set to " + flag);
	}

	public final void rollback() throws SQLException {
		try {
			this.connection.rollback();
		} catch (final SQLException sqle) {
			LOG.error("Error in rollback:" + sqle.getMessage());
			throw sqle;
		}
		LOG.info("Executions rolled back");
	}

	public final void commit() throws SQLException {
		try {
			this.connection.commit();
		} catch (final SQLException sqle) {
			LOG.error("Error in commiting the changes:" + sqle.getMessage());
			throw sqle;
		}
		LOG.info("Commited changes.");
	}

	public final int executeUpdate(final String sql) throws SQLException {
		int number;
		try {
			number = this.stmt.executeUpdate(sql);
		} catch (final SQLException sqle) {
			LOG.error("Problem executing SQL STATEMENT :" + sql + " :error message: " + sqle.getMessage());
			throw sqle;
		}
		return number;
	}

	public final OracleResultSet executeQuery(final String sql) throws SQLException {
		try {

			this.rsSet = ((OracleResultSet) this.stmt.executeQuery(sql));
		} catch (final SQLException sqle) {
			LOG.error("Problem executing SQL QUERY STATEMENT :" + sql + " :error message: " + sqle.getMessage());
			throw sqle;
		}
		return this.rsSet;
	}

	public final OracleResultSet reExecuteQuery(final String sql) throws SQLException {
		try {
			this.tmpStmt = this.connection.createStatement();
			this.rsSet = ((OracleResultSet) this.tmpStmt.executeQuery(sql));
		} catch (final SQLException sqle) {
			LOG.error("Problem executing SQL QUERY STATEMENT :" + sql + " :error message: " + sqle.getMessage());

			throw sqle;
		}
		return this.rsSet;
	}

	public final void closeStatement() throws SQLException {
		try {
			if (this.tmpStmt != null) {
				this.tmpStmt.close();
			}
			if (this.rsSet != null) {
				this.rsSet.close();
			}
		} catch (final SQLException sqle) {
			LOG.error("Problem closing temp stmt " + sqle.getMessage());

			throw sqle;
		}
	}

	public final OracleResultSet executeQueryPStmt(final PreparedStatement pstmt) throws SQLException {
		try {
			this.rsSet = ((OracleResultSet) pstmt.executeQuery());
		} catch (final SQLException sqle) {
			throw sqle;
		}
		return this.rsSet;
	}

	public final int executeUpdatePStmt(final PreparedStatement pstmt) throws SQLException {
		int number;
		try {
			number = pstmt.executeUpdate();
		} catch (final SQLException sqle) {
			throw sqle;
		}
		return number;
	}

	public final PreparedStatement prepareStatement(final String pstmt) throws SQLException {
		try {
			this.pstmt = this.connection.prepareStatement(pstmt);
		} catch (final SQLException sqle) {
			LOG.error("Problem executing SQL QUERY STATEMENT :" + pstmt);
			throw sqle;
		}
		return this.pstmt;
	}

	public final OracleResultSetMetaData getMetaData(final OracleResultSet resSet) throws SQLException {
		OracleResultSetMetaData rsmd = null;
		try {
			rsmd = (OracleResultSetMetaData) resSet.getMetaData();
		} catch (final SQLException sqle) {
			LOG.error("Problem getting resultset meta data :" + sqle.getMessage());
			throw sqle;
		}
		return rsmd;
	}

	private void connect() throws SQLException {
		if (this.connection != null) {
			this.connection.close();
		}

		try {
			DriverManager.registerDriver(new OracleDriver());
			Class.forName(this.jdbcDriver);

			this.connection = DriverManager.getConnection(this.dbURL, this.dbUser, this.dbPassword);

			if (this.connection != null) {
				// LOG.info("DB connection successful:" + this.dbURL);
				this.stmt = this.connection.createStatement();
				this.connection.setAutoCommit(true);
			}
		} catch (final Exception e) {
			LOG.error("Connection refused while connecting to database :" + e.getMessage(), e);

			if (this.connection != null) {
				this.connection.close();
			}
			final SQLException sqle = new SQLException(e.getMessage());
			throw sqle;
		}
	}

	public final void dbClose() throws SQLException {
		try {
			if (this.connection != null) {
				this.connection.close();
				if (this.stmt != null) {
					this.stmt.close();
				}
				if (this.tmpStmt != null) {
					this.tmpStmt.close();
				}
				if (this.pstmt != null) {
					this.pstmt.close();
				}
				LOG.trace("DBClose():" + this.dbURL);
			}
			if (this.rsSet != null) {
				this.rsSet.close();
			}

		} catch (final SQLException e) {
			LOG.error("SQLException in DBClose(): " + e.getMessage());
			throw e;
		}
	}

	public static DBConnect getLiveConnection() throws SQLException {
		DBConnect dbconnectLive = null;
		try {
			LOG.trace("Get Live Connection");
			dbconnectLive = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLLive, TEMPpty.dbUserLive,
					TEMPpty.dbPasswordLive);
		} catch (SQLException e) {
			LOG.error("Exception in establishing connection to live database " + e.getMessage(), e);
			throw e;
		}
		return dbconnectLive;
	}

	public static DBConnect getTestConnection() throws SQLException {
		DBConnect dbconnectTest = null;
		try {
			LOG.trace("Get Test Connection");
			dbconnectTest = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLTest, TEMPpty.dbUserTest,
					TEMPpty.dbPasswordTest);
		} catch (SQLException e) {
			LOG.error("Exception in establishing connection to test database " + e.getMessage(), e);
			throw e;
		}
		return dbconnectTest;
	}

	public static DBConnect getHistConnection() throws SQLException {
		DBConnect dbconnectHist = null;
		try {
			LOG.trace("Get HistConnection");
			dbconnectHist = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLHist, TEMPpty.dbUserHist,
					TEMPpty.dbPasswordHist);
		} catch (SQLException e) {

			LOG.error("Exception in establishing connection to hist database " + e.getMessage(), e);
			throw e;
		}
		return dbconnectHist;
	}
}