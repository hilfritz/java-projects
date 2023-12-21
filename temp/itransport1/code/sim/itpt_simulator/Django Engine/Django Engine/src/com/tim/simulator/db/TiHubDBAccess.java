package com.tim.simulator.db;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to access the database (opearational or historical).</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.apache.log4j.Logger;

import oracle.jdbc.pool.OracleConnectionCacheImpl;
import oracle.jdbc.pool.OracleConnectionPoolDataSource;
import com.tim.simulator.utils.TiHubCallBack;
import com.tim.simulator.utils.TiHubCallBack;
import com.tim.simulator.visibroker.TiHubCommon;
import com.tim.simulator.utils.TiHubConstant;
import com.tim.simulator.utils.TiHubConstant;

public class TiHubDBAccess {
	private static final Logger log = Logger.getLogger(TiHubDBAccess.class);
	
	private static Object _ope_lock = new Object();
	private static int _ope_con_count = 0;

	private static Object _his_lock = new Object();
	private static int _his_con_count = 0;

	// private static Integer _ope_con_count = new Integer(0);
	// private static Integer _his_con_count = new Integer(0);

	static {
		getOPEConnectionPools();
		getHISConnectionPools();
	}

	/** constructor -- get connection parameters from a property file */
	public TiHubDBAccess() {
	}

	/** get i-transport operational database connection */
	public static Connection getOpeConnecton() {
		Connection conn = null;
		int try_count = 0;
		final TiHubCallBack cbfn = new TiHubCallBack();
		final String msg = null;

		while (try_count < 3) {
			try {
				conn = DBConnection.getOpeCxPool().getConnection();
				// ((OracleConnection)conn).registerTAFCallback(cbfn,msg);
				conn.setAutoCommit(false);
				try_count = 3;
				// synchronized (_ope_con_count)
				synchronized (_ope_lock) {
					// _ope_con_count = new Integer(_ope_con_count.intValue()+1);
					// log.info("Operational database connection count: "+_ope_con_count.intValue());
					_ope_con_count++;
					// log.info("Operational database connection count: "+_ope_con_count);
				}
			} catch (final Exception e) {
				try_count++;
				// e.printStackTrace();
				log.error(e);
				// log.info("get operation DB connection failure, will try 30 seconds later!");
				// TiHubCommon.getErrorLog().write("TiHubDBAccess.getOpeConnection "+e.toString());
				try {
					Thread.sleep(30 * 1000); // half a minute
				} catch (final Exception timeout) {
					// timeout.printStackTrace();
					log.error(timeout);
					// TiHubCommon.getErrorLog().write("TiHubDBAccess.getOpeConnection "+timeout.toString());
				}
			}
		}
		return conn;
	}

	/** get i-transport historical database connection */
	public static Connection getHistConnection() {
		Connection conn = null;
		int try_count = 0;
		final TiHubCallBack cbfn = new TiHubCallBack();
		final String msg = null;

		while (try_count < 3) {
			try {
				conn = DBConnection.getHistCxPool().getConnection();
				// ((OracleConnection)conn).registerTAFCallback(cbfn,msg);
				conn.setAutoCommit(false);
				try_count = 3;
				// synchronized (_his_con_count)
				synchronized (_his_lock) {
					// _his_con_count = new Integer(_his_con_count.intValue()+1);
					// log.info("Historical database connection count: "+_his_con_count.intValue());
					_his_con_count++;
					// log.info("Historical database connection count: "+_his_con_count);
				}
			} catch (final Exception e) {
				try_count++;
				// e.printStackTrace();
				log.error(e);
				// log.info("get historical DB connection failure, will try 30 seconds later!");
				// TiHubCommon.getErrorLog().write("TiHubDBAccess.getHistConnection "+e.toString());
				try {
					Thread.sleep(30 * 1000); // half a minute
				} catch (final Exception timeout) {
					// timeout.printStackTrace();
					log.error(timeout);
					// TiHubCommon.getErrorLog().write("TiHubDBAccess.getHistConnection "+timeout.toString());
				}
			}
		}
		return conn;
	}

	/** close operational conneciton */
	// public static void close(Connection conn)
	// {
	// try
	// {
	// if (conn!=null)
	// {
	// conn.close();
	// }
	// }
	// catch(SQLException e)
	// {
	// log.info(e.getMessage());
	// e.printStackTrace();
	// TiHubCommon.getErrorLog().write("TiHubDBAccess.close(conneciton) "+e.toString());
	// }
	// finally
	// {
	// conn = null;
	// }
	// }

	/** close operational database conneciton */
	public static void closeOPE(Connection conn) {
		try {
			if (conn != null) {
				conn.close();
				// synchronized (_ope_con_count)
				synchronized (_ope_lock) {
					// _ope_con_count = new Integer(_ope_con_count.intValue()-1);
					// log.info("operational database connection count: "+_ope_con_count.intValue());
					_ope_con_count--;
					// log.info("operational database connection count: "+_ope_con_count);
				}
			}
		} catch (final SQLException e) {
			// log.info(e.getMessage());
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubDBAccess.closeOPE (conneciton) "+e.toString());
		} finally {
			conn = null;
		}
	}

	/** close historical database conneciton */
	public static void closeHIS(Connection conn) {
		try {
			if (conn != null) {
				conn.close();
				// synchronized (_his_con_count)
				synchronized (_his_lock) {
					// _his_con_count = new Integer(_his_con_count.intValue()-1);
					// log.info("Historical database connection count: "+_his_con_count.intValue());
					_his_con_count--;
					// log.info("Historical database connection count: "+_his_con_count);
				}
			}
		} catch (final SQLException e) {
			// log.info(e.getMessage());
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubDBAccess.closeHis (conneciton) "+e.toString());
		} finally {
			conn = null;
		}
	}

	/** close statement */
	public static void close(Statement stmt) {
		try {
			if (stmt != null) {
				stmt.close();
			}
		} catch (final SQLException e) {
			// log.info(e.getMessage());
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubDBAccess.close (statement) "+e.toString());
		} finally {
			stmt = null;
		}
	}

	/** close result set */
	public static void close(ResultSet rs) {
		try {
			if (rs != null) {
				rs.close();
			}
		} catch (final SQLException e) {
			// log.info(e.getMessage());
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubDBAccess.close (resultset) "+e.toString());
		} finally {
			rs = null;
		}
	}

	/** close prepared statement */
	public static void close(PreparedStatement pstmt) {
		try {
			if (pstmt != null) {
				pstmt.close();
			}
		} catch (final SQLException e) {
			// log.info(e.getMessage());
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubDBAccess.close (preparedstatement) "+e.toString());
		} finally {
			pstmt = null;
		}
	}

	/** get i-transport operational database connection pool */
	public static void getOPEConnectionPools() {
		DBConnection.setOpeCxPool(null);
		int try_count = 0;
		final String tnsname = TiHubConstant.getOracleOpeTNSName();
		final String username = TiHubConstant.getOracleOpeUserName();
		final String passwd = TiHubConstant.getOracleOpePassword();

		// TODO: change to thin driver for testing
		// final String url_str = "jdbc:oracle:oci8:@" + tnsname;

		final String url_str = "jdbc:oracle:thin:@" + tnsname;
		boolean flag = false;

		while (try_count < 3) {
			try {
				final OracleConnectionPoolDataSource pooledOperationDS = new OracleConnectionPoolDataSource();
				pooledOperationDS.setURL(url_str);
				pooledOperationDS.setUser(username);
				pooledOperationDS.setPassword(passwd);
				DBConnection.setOpeCxPool(new OracleConnectionCacheImpl(pooledOperationDS));
				DBConnection.getOpeCxPool().setMaxLimit(TiHubConstant.getMaxOpePool());
				DBConnection.getOpeCxPool().setMinLimit(2);
				// DBConnection.getOpeCxPool().setCacheScheme(OracleConnectionCacheImpl.DYNAMIC_SCHEME);
				DBConnection.getOpeCxPool().setCacheScheme(OracleConnectionCacheImpl.FIXED_RETURN_NULL_SCHEME);
				// log.info("Connection pool created for operational DB");
				log.info("Connection pool created for operational DB");
				try_count = 3;
				flag = true;
			} catch (final SQLException se) {
				try_count++;
				flag = false;
				// se.printStackTrace();
				log.error(se);
				// System.err.println("Operational DB Connection pool creation error");
				// System.err.println("try to reconnect every 30 secones");
				// TiHubCommon.getErrorLog().write("TiHubDBAccess.getOPEConnectionPools "+se.toString());
				try {
					Thread.sleep(30 * 1000); // half a minute
				} catch (final Exception timeout) {
					// timeout.printStackTrace();
					log.error(timeout);
					// TiHubCommon.getErrorLog().write("TiHubDBAccess.getOPEConnectionPools "+timeout.toString());
				}
			} catch (final Exception e) {
				// e.printStackTrace();
				log.error(e);
				// TiHubCommon.getErrorLog().write("TiHubDBAccess.getOPEConnectionPools "+e.toString());
			}
		}
		if (!flag) {
			System.exit(0);
		}
	}

	/** get i-transport historical database connection pool */
	public static void getHISConnectionPools() {
		DBConnection.setHistCxPool(null);
		int try_count = 0;
		final String tnsname = TiHubConstant.getOracleHistTNSName();
		final String username = TiHubConstant.getOracleHistUserName();
		final String passwd = TiHubConstant.getOracleHistPassword();
		// final String url_str = "jdbc:oracle:oci8:@" + tnsname;
		final String url_str = "jdbc:oracle:thin:@" + tnsname;
		boolean flag = false;

		while (try_count < 3) {
			try {
				final OracleConnectionPoolDataSource pooledOperationDS = new OracleConnectionPoolDataSource();
				pooledOperationDS.setURL(url_str);
				pooledOperationDS.setUser(username);
				pooledOperationDS.setPassword(passwd);
				DBConnection.setHistCxPool(new OracleConnectionCacheImpl(pooledOperationDS));
				DBConnection.getHistCxPool().setMaxLimit(TiHubConstant.getMaxHistPool());
				DBConnection.getHistCxPool().setMinLimit(2);
				// DBConnection.getHistCxPool().setCacheScheme(OracleConnectionCacheImpl.DYNAMIC_SCHEME);
				DBConnection.getHistCxPool().setCacheScheme(OracleConnectionCacheImpl.FIXED_RETURN_NULL_SCHEME);
				// log.info("Connection pool created for historical DB");
				log.info("Connection pool created for historical DB");
				try_count = 3;
				flag = true;
			} catch (final SQLException se) {
				try_count++;
				flag = false;
				// se.printStackTrace();
				log.error(se);
				// System.err.println("Historical DB Connection pool creation error");
				// System.err.println("try to reconnect every 30 secones");
				// TiHubCommon.getErrorLog().write("TiHubDBAccess.getHISConnectionPools "+se.toString());
				try {
					Thread.sleep(30 * 1000); // half a minute
				} catch (final Exception timeout) {
					// timeout.printStackTrace();
					log.error(timeout);
					// TiHubCommon.getErrorLog().write("TiHubDBAccess.getHISConnectionPools "+timeout.toString());
				}
			} catch (final Exception e) {
				// e.printStackTrace();
				log.error(e);
				// TiHubCommon.getErrorLog().write("TiHubDBAccess.getHISConnectionPools "+e.toString());
			}
		}
		if (!flag) {
			System.exit(0);
		}
	}

	/** execute the select query and return the resultset */
	/*
	 * public static ResultSet executeQuery(Connection con, String query) { ResultSet rs = null; Statement stmt = null;
	 * try { stmt = con.createStatement(); //set the query timeout to 5 minutes stmt.setQueryTimeout(5 * 60 * 1000); rs
	 * = stmt.executeQuery(query); } catch (Exception e) { log.info("the query timeout error");
	 * e.printStackTrace(); }
	 * 
	 * return rs; }
	 */
	/** execute the delete, update and insert query */
	/*
	 * public static int executeUpdate(String query, Connection con) { int rec_no = 0; Statement stmt = null;
	 * 
	 * try { stmt = con.createStatement(); //set the query timeout to 5 minutes rec_no = stmt.executeUpdate(query); }
	 * catch (Exception e) { log.info("the query timeout error"); e.printStackTrace(); }
	 * 
	 * return rec_no; }
	 */
	/*
	 * public static PreparedStatement prepareStatement(String sql_str, Connection con) { PreparedStatement ps = null;
	 * try { ps = con.prepareStatement(sql_str); } catch(Exception e) { e.printStackTrace(); } return ps; }
	 */
	/** check if current date is holiday */
	/*
	 * public static int getIndex(Connection con) { int ret = 0; try { Calendar cal = Calendar.getInstance(); String str
	 * = "" + cal.get(Calendar.YEAR) + "-"; int temp = cal.get(Calendar.MONTH) + 1; str = (temp < 10) ? (str + "0" +
	 * temp) : (str + temp); temp = cal.get(Calendar.DAY_OF_MONTH); str = (temp < 10) ? (str + "-0" + temp) : (str + "-"
	 * + temp); String m_txt = "SELECT * FROM dbo.HOLIDAY WHERE date='" + str + "'"; stmt = con.createStatement(); //set
	 * the query timeout to 5 minutes stmt.setQueryTimeout(5 * 60 * 1000); rs = stmt.executeQuery(query);
	 * 
	 * ResultSet mrs = executeQuery(con,m_txt); if (mrs.next()) { ret = 8; } else { ret = cal.get(Calendar.DAY_OF_WEEK);
	 * } } catch (Exception e) { e.printStackTrace(); } return ret; }
	 */
	/*
	 * public static void rollback(Connection con) { try { con.rollback(); } catch(Exception e) { e.printStackTrace(); }
	 * }
	 */
	/*
	 * public static void commit(Connection con) { try { con.commit(); } catch(Exception e) { e.printStackTrace(); } }
	 */
	/** disconnect from the Oracle database */
	/*
	 * public static void disconnt(Connection con) { try { con.close(); log.info("the connection is closed!");
	 * } catch(Exception e) { e.printStackTrace(); } }
	 */
}