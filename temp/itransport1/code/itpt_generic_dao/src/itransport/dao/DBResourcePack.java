package itransport.dao;

import itransport.dao.util.DBLogger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBResourcePack {
	protected DBLogger log;

	private Connection connection;
	private PreparedStatement prepareStatement;
	private ResultSet resultSet;
	private Statement statement;

	protected DBResourcePack(Connection connection, DBLogger log) {
		this.setConnection(connection);
		this.log = log;
	}

	public Connection getConnection() {
		return connection;
	}

	public PreparedStatement getPrepareStatement() {
		return prepareStatement;
	}

	public Statement getStatement() {
		return statement;
	}

	public ResultSet getResultSet() {
		return resultSet;
	}

	protected void setConnection(Connection connection) {
		this.connection = connection;
	}

	protected void setPrepareStatement(PreparedStatement prepareStatement) {
		this.prepareStatement = prepareStatement;
	}

	protected void setStatement(Statement statement) {
		this.statement = statement;
	}

	protected void setResultSet(
			ResultSet prepareStatementResultSet) {
		this.resultSet = prepareStatementResultSet;
	}

	public PreparedStatement initPrepareStatement(String preparedStatementQuery)
			throws SQLException {
		if (preparedStatementQuery == null) {
			throw new SQLException(
					"Cannot initialize PreparedStatement with null Query.");
		}
		if (this.getPrepareStatement() != null) {
			releasePreparedStatement();
		}
		this.setPrepareStatement(connection
				.prepareStatement(preparedStatementQuery));
		return this.getPrepareStatement();
	}

	public int[] executeBatchPrepareStatement() throws SQLException {
		if (this.getPrepareStatement() == null) {
			throw new SQLException(
					"PrepareStatement is not initialized before execution.");
		}
		return this.getPrepareStatement().executeBatch();
	}

	public boolean executePrepareStatement() throws SQLException {
		if (this.getPrepareStatement() == null) {
			throw new SQLException(
					"PrepareStatement is not initialized before execution.");
		}
		return this.getPrepareStatement().execute();
	}

	public ResultSet queryPrepareStatement() throws SQLException {
		if (this.getPrepareStatement() == null) {
			throw new SQLException(
					"PrepareStatement is not initialized before execution.");
		}
		this.setResultSet(this.getPrepareStatement()
				.executeQuery());
		return this.getResultSet();
	}

	public boolean executeStatement(String statementQuery) throws SQLException {
		if (this.getStatement() != null) {
			releaseStatement();
		}
		this.setStatement(this.getConnection().createStatement());
		return this.getStatement().execute(statementQuery);
	}

	public ResultSet queryStatement(String statementQuery) throws SQLException {
		if (this.getStatement() != null) {
			releaseStatement();
		}
		this.setStatement(this.getConnection().createStatement());
		this.setResultSet(this.getStatement().executeQuery(statementQuery));
		return this.getResultSet();
	}

	public void release() {
		releaseStatement();

		releasePreparedStatement();

		releaseConnection();
	}

	private void releaseConnection() {
		if (connection != null) {
			try {
				connection.close();
			} catch (Exception e) {
				log.error("Error when releasing Connection", e);
			} finally {
				connection = null;
			}
		}
	}

	private void releasePreparedStatement() {
		releaseResultSet();
		if (prepareStatement != null) {
			try {
				prepareStatement.close();
			} catch (Exception e) {
				log.error("Error when releasing PrepareStatement", e);
			} finally {
				prepareStatement = null;
			}
		}
	}

	private void releaseStatement() {
		releaseResultSet();
		if (statement != null) {
			try {
				statement.close();
			} catch (Exception e) {
				log.error("Error when releasing Statement", e);
			} finally {
				statement = null;
			}
		}
	}

	private void releaseResultSet() {
		if (resultSet != null) {
			try {
				resultSet.close();
			} catch (Exception e) {
				log.error("Error when releasing ResultSet (PreparedStatement)",
						e);
			} finally {
				resultSet = null;
			}
		}
	}
}
