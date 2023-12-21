
package itransport.sysaw.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import oracle.jdbc.OracleDriver;
import oracle.jdbc.OracleResultSet;
import oracle.jdbc.OracleResultSetMetaData;

import itransport.sysaw.utils.SYSAWPpty;
import java.sql.CallableStatement;
import java.sql.Types;
import org.apache.log4j.Logger;

/**
 * This class manages DB connection hanlding and query processing.
 */
public class SYSAWDBConn {
	private static final Logger LOG = Logger.getLogger(SYSAWDBConn.class);

	private final String jdbcDriver;
	private final String dbURL;
	private final String dbUser;
	private final String dbPassword;
	private Statement stmt = null;
	private OracleResultSet rs = null;
	private PreparedStatement pstmt;
	private Statement tmpStmt = null;
        private CallableStatement cs = null;
	private Connection connection = null;

	public SYSAWDBConn(final String jdbcDriver, final String dbURL, final String dbUser, final String dbPassword)
			throws SQLException {
		this.jdbcDriver = jdbcDriver;
		this.dbURL = dbURL;
		this.dbUser = dbUser;
		this.dbPassword = dbPassword;
		try {
			LOG.trace("DBConnect(): url=" + dbURL + ", user=" + this.dbUser + ", pwd=" + this.dbPassword);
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

	public final void setAutoCommit(final boolean on) throws SQLException {
		try {
			this.connection.setAutoCommit(on);
                        LOG.info("Auto-commit set to " + on);
		} catch (final SQLException sqle) {
			LOG.error("Error in setting the AutoCommit to " + on + ":" + sqle.getMessage());
			throw sqle;
		}
	}

	public final void rollback() {
		try {
			this.connection.rollback();
                        LOG.info("Executions rolled back");
		} catch (final SQLException sqle) {
			LOG.error("Error in rollback:" + sqle.getMessage());
		}
	}

	public final void commit() throws SQLException {
		try {
			this.connection.commit();
                        LOG.info("Commited changes.");
		} catch (final SQLException sqle) {
			LOG.error("Error in commiting the changes:" + sqle.getMessage());
			throw sqle;
		}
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
			this.rs = ((OracleResultSet) this.stmt.executeQuery(sql));
		} catch (final SQLException sqle) {
			LOG.error("Problem executing SQL QUERY STATEMENT :" + sql + " :error message: " + sqle.getMessage());
			throw sqle;
		}
		return this.rs;
	}

	public final OracleResultSet reExecuteQuery(final String sql) throws SQLException {
		try {
			this.tmpStmt = this.connection.createStatement();
			this.rs = ((OracleResultSet) this.tmpStmt.executeQuery(sql));
		} catch (final SQLException sqle) {
			LOG.error("Problem executing SQL QUERY STATEMENT :" + sql + " :error message: " + sqle.getMessage());

			throw sqle;
		}
		return this.rs;
	}

	public final void closeStatement() throws SQLException {
		try {
			if (this.tmpStmt != null) {
				this.tmpStmt.close();
			}
			if (this.rs != null) {
				this.rs.close();
			}
		} catch (final SQLException sqle) {
			LOG.error("Problem closing temp stmt " + sqle.getMessage());

			throw sqle;
		}
	}

	public final OracleResultSet executeQueryPStmt(final PreparedStatement pstmt) throws SQLException {
		try {
			this.rs = ((OracleResultSet) pstmt.executeQuery());
		} catch (final SQLException sqle) {
			throw sqle;
		}
		return this.rs;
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



        public final String executeCallableStatement(final String cstmt) throws SQLException{
            try {
			this.cs = this.connection.prepareCall(cstmt);
                        this.cs.registerOutParameter(1, Types.VARCHAR);
                        this.cs.execute();
                        return this.cs.getString(1);
		} catch (final SQLException sqle) {
			LOG.error("Problem executing CallableStatement STATEMENT :" + cs);
			throw sqle;
		}
        }

	public final OracleResultSetMetaData getMetaData(final OracleResultSet rs) throws SQLException {
		OracleResultSetMetaData rsmd = null;
		try {
			rsmd = (OracleResultSetMetaData) rs.getMetaData();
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
				LOG.trace("DB connection successful:" + this.dbURL);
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
                                if (this.cs != null) {
					this.cs.close();
				}
				LOG.trace("DBClose():" + this.dbURL);
			}
			if (this.rs != null) {
				this.rs.close();
			}

		} catch (final SQLException e) {
			LOG.error("SQLException in DBClose(): " + e.getMessage());
			throw e;
		}
	}

	public static SYSAWDBConn getLiveConnection() throws SQLException {
		SYSAWDBConn dbconnectLive = null;
		try {
			LOG.trace("Get Live Connection");
			dbconnectLive = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLLive, SYSAWPpty.dbUserLive,
					SYSAWPpty.dbPasswordLive);
		} catch (SQLException e) {
			LOG.error("Exception in establishing connection to live database " + e.getMessage(), e);
			throw e;
		}
		return dbconnectLive;
	}

	public static SYSAWDBConn getTestConnection() throws SQLException {
		SYSAWDBConn dbconnectTest = null;
		try {
			LOG.trace("Get Test Connection");
			dbconnectTest = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLTest, SYSAWPpty.dbUserTest,
					SYSAWPpty.dbPasswordTest);
		} catch (SQLException e) {
			LOG.error("Exception in establishing connection to test database " + e.getMessage(), e);
			throw e;
		}
		return dbconnectTest;
	}

	public static SYSAWDBConn getHistConnection() throws SQLException {
		SYSAWDBConn dbconnectHist = null;
		try {
			LOG.trace("Get HistConnection");
			dbconnectHist = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLHist, SYSAWPpty.dbUserHist,
					SYSAWPpty.dbPasswordHist);
		} catch (SQLException e) {

			LOG.error("Exception in establishing connection to hist database " + e.getMessage(), e);
			throw e;
		}
		return dbconnectHist;
	}

        public static SYSAWDBConn getTIDMConnection() throws SQLException {
		SYSAWDBConn dbconnectTidm = null;
		try {
			LOG.trace("Get TIDMConnection");
			dbconnectTidm = new SYSAWDBConn(SYSAWPpty.jdbcDriver, SYSAWPpty.dbURLHist, SYSAWPpty.dbUserHist,
					SYSAWPpty.dbPasswordHist);
		} catch (SQLException e) {

			LOG.error("Exception in establishing connection to TIDM database " + e.getMessage(), e);
			throw e;
		}
		return dbconnectTidm;
	}
}