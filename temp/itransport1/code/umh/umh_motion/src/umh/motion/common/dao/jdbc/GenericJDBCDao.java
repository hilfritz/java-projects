package umh.motion.common.dao.jdbc;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import umh.motion.common.dao.GenericDao;
import umh.motion.common.util.DateUtil;
import umh.motion.common.util.StringUtil;
import umh.motion.constants.Constants;
import umh.motion.dao.vo.DBVO;
import umh.motion.dao.vo.FailureClassVO;
import umh.motion.pool.ConnectionPool;
import umh.motion.xml.XMLTableStructure;
import weblogic.jdbc.rowset.CachedRowSet;
import weblogic.jdbc.rowset.CachedRowSetImpl;
import weblogic.utils.StringUtils;

public abstract class GenericJDBCDao implements GenericDao {
	private static Log logger = LogFactory.getLog(GenericJDBCDao.class);

	private Connection conn;
	private ConnectionPool connPool;
	private int dbFetchSize = 0;
	private String defaultSites;

	public GenericDao setConnection(final Connection c) {
		this.conn = c;

		return (GenericDao) this;
	}

	public void setConnectionPool(final ConnectionPool connPool) {
		this.connPool = connPool;
	}

	public void setDbFetchSize(final int dbFetchSize) {
		this.dbFetchSize = dbFetchSize;
	}

	protected ConnectionPool getConnectionPool() {
		if (this.connPool == null)
			throw new IllegalStateException("Connection Pool has not been set on DAO before usage");

		return this.connPool;
	}

	protected int getDbFetchSize() {
		return this.dbFetchSize;
	}

	protected String getDefaultSitesInSQL() {
		final StringBuffer sb = new StringBuffer();
		final String[] defaultSitesArr = StringUtil.split(this.defaultSites, ',');
		for (int i = 0; i < defaultSitesArr.length; i++) {
			if (i > 0) {
				sb.append(",");
			}
			sb.append("'").append(defaultSitesArr[i]).append("'");
		}

		return sb.toString();
	}

	protected String getDefaultSites() {
		return this.defaultSites;
	}

	public void setDefaultSites(String defaultSites) {
		this.defaultSites = defaultSites;
	}

	public Connection getConnection() {
		if (this.conn == null)
			throw new IllegalStateException("Connection has not been set on DAO before usage");

		return conn;
	}

	public abstract String getTableName();

	public abstract String getSchemaAndTableName();

	protected String getDBSchema() {
		return Constants.DB_SCHEMA + ".";
	}

	protected String getDBIntfSchema() {
		return Constants.DB_INTF_SCHEMA + ".";
	}

	protected final StringBuffer createSelectQuery(final List columnList) {
		return createSelectQuery(columnList, true);
	}

	protected final StringBuffer createSelectQuery(final List columnList, boolean includeHints) {
		final StringBuffer strbuff = new StringBuffer();
		strbuff.append("SELECT ");
		if (includeHints) {
			strbuff.append(createSQLHint(columnList));
		}
		strbuff.append(createColumns(columnList));

		return strbuff;
	}

	protected final StringBuffer createInsertQuery(final String tableName, final List columnList, final List valueList) {
		final StringBuffer strbuff = new StringBuffer();
		strbuff.append("INSERT INTO ").append(tableName);
		strbuff.append("( ");
		strbuff.append(createColumns(columnList));
		strbuff.append(")");

		strbuff.append("VALUES (");
		for (int i = 0; valueList != null && columnList.size() == valueList.size() && i < valueList.size(); i++) {
			final XMLTableStructure node = (XMLTableStructure) columnList.get(i);
			strbuff.append(formatValue(node.getType(), (String) valueList.get(i)));

			if (i != valueList.size() - 1) {
				strbuff.append(",");
			} else {
				strbuff.append(" ");
			}
		}
		strbuff.append(")");

		return strbuff;
	}

	private final StringBuffer createColumns(final List columnList) {
		final StringBuffer strbuff = new StringBuffer();

		for (int i = 0; columnList != null && i < columnList.size(); i++) {
			final XMLTableStructure node = (XMLTableStructure) columnList.get(i);

			// only interested in columns tag
			if (!StringUtil.isEmptyString(node.getName())) {
				if (!StringUtil.isEmptyString(node.getOverridesql())) {
					strbuff.append(node.getOverridesql());
				} else {
					strbuff.append(node.getName());
				}

				if (i != columnList.size() - 1) {
					// check for the next available column whether it's a field or other
					if (i + 1 <= columnList.size() - 1
							&& !StringUtil.isEmptyString((((XMLTableStructure) columnList.get(i + 1)).getName()))) {
						strbuff.append(",");
					}
				} else {
					strbuff.append(" ");
				}
			}
		}
		return strbuff;
	}

	/**
	 * To create custom SQL defined in the xml file
	 * 
	 */
	protected final StringBuffer createCustomSelectQuery(final List columnList) {
		final StringBuffer strbuff = new StringBuffer();

		for (int i = 0; columnList != null && i < columnList.size(); i++) {
			final XMLTableStructure node = (XMLTableStructure) columnList.get(i);
			if (!StringUtil.isEmptyString(node.getSql())) {
				strbuff.append(node.getSql());
			}
		}

		return strbuff;
	}

	/**
	 * 
	 * To append SQL Hint and particular to oracle db
	 * 
	 */
	protected final StringBuffer createSQLHint(final List columnList) {
		final StringBuffer strbuff = new StringBuffer();

		for (int i = 0; columnList != null && i < columnList.size(); i++) {
			final XMLTableStructure node = (XMLTableStructure) columnList.get(i);
			if (!StringUtil.isEmptyString(node.getSqlhint())) {
				strbuff.append(" ").append(node.getSqlhint()).append(" ");
			}
		}

		return strbuff;
	}

	/**
	 * 
	 * Execute a query and put the output into a cached row set
	 * 
	 * @param sql
	 *            - the query
	 * @return cached row set
	 */
	protected final CachedRowSet executeQuery(final String sql) {
		Connection connection = null;
		CachedRowSet crs = null;
		Statement stmt = null;
		ResultSet rs = null;

		logger.info("executeQuery() SQL=" + sql.toString());
		final long startTime = System.currentTimeMillis();

		final ConnectionPool connPool = getConnectionPool();
		try {
			connection = connPool.getConnection();
			if (connection == null) {
				throw new SQLException("executeQuery() Unable to get connection.");
			}

			stmt = connection
					.createStatement(java.sql.ResultSet.TYPE_FORWARD_ONLY, java.sql.ResultSet.CONCUR_READ_ONLY);
			stmt.setFetchSize(getDbFetchSize());
			rs = stmt.executeQuery(sql);
			crs = new CachedRowSetImpl();
			crs.populate(rs);

		} catch (SQLException e) {
			logger.error("executeQuery() SQLException : ", e);
			e.printStackTrace();
		} catch (Throwable t) {
			logger.error("executeQuery() Throwable : ", t);
			t.printStackTrace();
		} finally {
			try {
				if (rs != null) {
					rs.close();
				}
			} catch (SQLException e) {
				logger.error("executeQuery() SQLException upon closing result set: ", e);
				e.printStackTrace();
			}

			try {
				if (stmt != null) {
					stmt.close();
				}
			} catch (SQLException e) {
				logger.error("executeQuery() SQLException upon closing statement : ", e);
				e.printStackTrace();
			}

			try {
				connPool.free(connection);
			} catch (SQLException e) {
				logger.error("executeQuery() SQLException upon closing connection : ", e);
				e.printStackTrace();
			}
		}

		final long endTime = System.currentTimeMillis();
		final long elapsedTime = endTime - startTime;
		logger.info("Elapsed milliseconds: " + elapsedTime);

		return crs;
	}

	protected final ArrayList executeQuery(final String sql, final List columnList) {
		Connection connection = null;
		ArrayList returnList = null;
		Statement stmt = null;
		ResultSet rs = null;

		logger.info("executeQuery() SQL=" + sql.toString());
		final long startTime = System.currentTimeMillis();

		final ConnectionPool connPool = getConnectionPool();

		try {
			connection = connPool.getConnection();
			if (connection == null) {
				throw new SQLException("executeQuery() Unable to get connection, please check your database.");
			}

			stmt = connection
					.createStatement(java.sql.ResultSet.TYPE_FORWARD_ONLY, java.sql.ResultSet.CONCUR_READ_ONLY);
			stmt.setFetchSize(this.dbFetchSize);
			rs = stmt.executeQuery(sql);

			// OracleWebRowSet webRowSet = new OracleWebRowSet();
			// webRowSet.populate(rs);
			//
			// final StringWriter sw = new StringWriter();
			// webRowSet.writeXml(sw);
			// final StringBuffer swBufferXML = sw.getBuffer();
			// logger.info("executeQuery() XML =" + swBufferXML);
			//
			// final TransformerFactory transformerFactory = TransformerFactory.newInstance();
			//
			// final InputStream input = this.getClass().getResourceAsStream("/config/workorder.xsl");
			// final Source xslDoc = new StreamSource(input);
			//
			// final StringWriter outWriter = new StringWriter();
			// final StreamResult result = new StreamResult(outWriter);
			// final Transformer trasform = transformerFactory.newTransformer(xslDoc);
			//
			// final StringReader reader = new StringReader(swBufferXML.toString());
			// trasform.transform(new StreamSource(reader), result);
			// StringBuffer sb = outWriter.getBuffer();
			// System.out.println("transform=" + sb);
			// logger.info("executeQuery() transform=" + sb);

			if (Constants.FAILURECLASS_TABLE.equalsIgnoreCase(getTableName())) {
				logger.info("Load failure class table.");
				returnList = combineFailureColumnAndValue(rs, columnList);
			} else {
				returnList = combineColumnAndValue(rs, columnList);
			}
		} catch (SQLException e) {
			logger.error("executeQuery(list) SQLException : ", e);
			e.printStackTrace();
		} catch (Throwable t) {
			logger.error("executeQuery(list) Throwable exception : ", t);
			t.printStackTrace();
		} finally {
			try {
				if (rs != null) {
					rs.close();
				}
			} catch (SQLException e) {
				logger.error("executeQuery(list) SQLException upon closing result set: ", e);
				e.printStackTrace();
			}

			try {
				if (stmt != null) {
					stmt.close();
				}
			} catch (SQLException e) {
				logger.error("executeQuery(list) SQLException upon closing statement : ", e);
				e.printStackTrace();
			}

			try {
				connPool.free(connection);
			} catch (SQLException e) {
				logger.error("executeQuery(list) SQLException upon closing connection : ", e);
				e.printStackTrace();
			}
		}

		final long endTime = System.currentTimeMillis();
		final long elapsedTime = endTime - startTime;
		logger.info("Elapsed milliseconds: " + elapsedTime);

		return returnList;
	}

	protected final String executeUpdate(final String sql) {
		String exceptionMsg = null;
		int returnCode = -1;
		PreparedStatement ps = null;
		Connection connection = null;

		logger.info("executeUpdate() SQL=" + sql.toString());
		final long startTime = System.currentTimeMillis();

		final ConnectionPool connPool = getConnectionPool();
		try {
			connection = connPool.getConnection();
			if (connection == null) {
				throw new SQLException("executeUpdate() Unable to get connection.");
			}

			ps = connection.prepareStatement(sql);
			returnCode = ps.executeUpdate();

			// commit
			if (connection != null) {
				connection.commit();
			}
		} catch (SQLException e) {
			exceptionMsg = getStackTrace(e);
			logger.error("executeUpdate() SQLException : ", e);
			e.printStackTrace();
		} catch (Throwable t) {
			exceptionMsg = getStackTrace(t);
			logger.error("executeUpdate() Throwable : ", t);
			t.printStackTrace();
		} finally {
			try {
				if (ps != null) {
					ps.close();
				}
			} catch (SQLException e) {
				exceptionMsg = e.getMessage();
				logger.error("executeUpdate() SQLException upon closing prepared statement : ", e);
				e.printStackTrace();
			}

			try {
				connPool.free(connection);
			} catch (SQLException e) {
				exceptionMsg = e.getMessage();
				logger.error("executeUpdate() SQLException upon closing connection : ", e);
				e.printStackTrace();
			}
		}
		logger.info("executeUpdate() returnCode=" + returnCode);

		final long endTime = System.currentTimeMillis();
		final long elapsedTime = endTime - startTime;
		logger.info("Elapsed milliseconds: " + elapsedTime);

		return exceptionMsg;
	}

	protected static String getStackTrace(final Throwable ex) {
		final StringWriter sw = new StringWriter();
		ex.printStackTrace(new PrintWriter(sw));

		return sw.toString();
	}

	protected void closeResultSet(ResultSet resultSet) {
		try {
			if (resultSet != null) {
				resultSet.close();
			}
		} catch (SQLException sqle) {
			logger.error("closeResultSet() SQLException: ", sqle);
		} finally {
			resultSet = null;
		}
	}

	private ArrayList combineColumnAndValue(final ResultSet resultSet, final List columnlist) {
		final ArrayList returnList = new ArrayList();

		try {
			while (resultSet != null && resultSet.next()) {
				// construct a set
				final ArrayList aSet = new ArrayList();

				for (int j = 0; j < columnlist.size(); j++) {
					final XMLTableStructure node = (XMLTableStructure) columnlist.get(j);

					if (StringUtil.isEmptyString(node.getName())) {
						continue;
					}

					final DBVO dbVO = new DBVO();
					dbVO.setColumnName(node.getName().trim());
					// logger.debug("ColumnName: " + dbVO.getColumnName());

					String tmpValue = resultSet.getString(node.getName().trim());
					tmpValue = tmpValue != null ? tmpValue : "";
					tmpValue = StringUtil.replaceSpecialChars(tmpValue);

					if (tmpValue.indexOf("&") > 0) {
						dbVO.setValue(StringUtil.replace(tmpValue, "&", "&amp;"));
					} else {
						dbVO.setValue(tmpValue);
					}

					if (!StringUtil.isEmptyString(dbVO.getValue())) {
						if (Constants.DATE_TYPE.equalsIgnoreCase(node.getType()) && node.getFormat() != null
								&& DateUtil.HR24_DATE_FORMAT.equalsIgnoreCase(node.getFormat())) {
							final SimpleDateFormat dbFormat = new SimpleDateFormat(DateUtil.ORACLE_DB_JDBC_DATE_FORMAT);
							final SimpleDateFormat newFormat = new SimpleDateFormat(DateUtil.JAVA_DATE_FORMAT);

							try {
								final Date realDate = dbFormat.parse(dbVO.getValue());
								final String finalOutputDate = newFormat.format(realDate);

								dbVO.setValue(finalOutputDate);
							} catch (ParseException e) {
								logger.error("combineColumnAndValue() ParseException : ", e);
								e.printStackTrace();
							}
						}

						if (Constants.DOUBLE_TYPE.equalsIgnoreCase(node.getType()) && node.getFormat() != null
								&& node.getFormat().indexOf("#") != -1) {
							final DecimalFormat df = new DecimalFormat(node.getFormat());
							String formatStr = df.format(Double.parseDouble(dbVO.getValue()));

							if ("".equals(formatStr.substring(0, formatStr.indexOf(".")))) {
								formatStr = "0" + formatStr;
							}

							final double finalDouble = Double.parseDouble(formatStr);
							if (finalDouble == 0) {
								formatStr = "0";
							}

							dbVO.setValue(formatStr);
						}
					}

					aSet.add(dbVO);
				}

				returnList.add(aSet);
			}

		} catch (SQLException e) {
			logger.error("combineColumnAndValue() SQLException", e);
			e.printStackTrace();
		}

		return returnList;
	}

	private ArrayList combineFailureColumnAndValue(final ResultSet resultSet, final List columnList) {
		logger.debug("Entering combineFailureColumnAndValue.");

		final ArrayList returnList = new ArrayList();

		try {
			final Map map = new HashMap();
			while (resultSet != null && resultSet.next()) {
				// construct a set

				// Only iterates 4 keys: Failure Code, Problem Code, Cause Code and Remedy Code
				FailureClassVO parentVO = null;
				final StringBuffer keyIndex = new StringBuffer();
				for (int j = 0; j < 4; j++) {
					final int level = j + 1;

					final FailureClassVO failureClassVO = new FailureClassVO();
					// special retrieval
					String siteId = resultSet.getString("SITEID");
					siteId = siteId != null ? siteId.trim() : "";
					failureClassVO.setSiteId(siteId);

					// code and description (only iterate 2 keys)
					for (int k = 1; k <= 2; k++) {
						final int index = j + Math.abs(level / 2) + (k - 1) + Math.abs(j / 2);
						// logger.debug("j=" + j + ",level=" + level + ", k=" + k);

						XMLTableStructure node = (XMLTableStructure) columnList.get(index);

						String tmpValue = resultSet.getString(node.getName().trim());
						tmpValue = tmpValue != null ? tmpValue.trim() : "";
						tmpValue = StringUtil.replaceSpecialChars(tmpValue);
						// logger.info("tmpValue=" + tmpValue + "[" + node.getName().trim() + "]");

						if (tmpValue.indexOf("&") > 0) {
							tmpValue = StringUtil.replace(tmpValue, "&", "&amp;");
						}
						if (tmpValue.indexOf("<") > 0) {
							tmpValue = StringUtil.replace(tmpValue, "<", "&lt;");
						}
						if (tmpValue.indexOf(">") > 0) {
							tmpValue = StringUtil.replace(tmpValue, ">", "&gt;");
						}
						if (tmpValue.indexOf("\"") > 0) {
							tmpValue = StringUtil.replace(tmpValue, "\"", "&quot;");
						}
						if (tmpValue.indexOf("'") > 0) {
							tmpValue = StringUtil.replace(tmpValue, "'", "&#x27;");
						}
						if (tmpValue.indexOf("/") > 0) {
							tmpValue = StringUtil.replace(tmpValue, "&", "&#x2F;");
						}

						if (k == 1) {
							failureClassVO.setColumnName(node.getName().trim());
							failureClassVO.setValue(tmpValue);
						} else {
							failureClassVO.setColumnDescName(node.getName().trim());
							failureClassVO.setDescValue(tmpValue);
						}
					}

					if (level <= 1) {
						keyIndex.append(failureClassVO.getValue());
						// logger.debug("keyIndex=" + keyIndex);

						if (!map.containsKey(keyIndex.toString())) {
							map.put(keyIndex.toString(), failureClassVO);
						}

						parentVO = (FailureClassVO) map.get(keyIndex.toString());
					} else if (parentVO != null && level > 1 && !StringUtils.isEmptyString(failureClassVO.getValue())) {
						keyIndex.append("|").append(failureClassVO.getValue());
						// logger.debug("level>1 keyIndex=" + keyIndex);

						if (!parentVO.getChilds().containsKey(keyIndex.toString())) {
							parentVO.getChilds().put(keyIndex.toString(), failureClassVO);
						}

						parentVO = (FailureClassVO) parentVO.getChilds().get(keyIndex.toString());
					}
				}
			}

			returnList.add(map);

			// logger.debug("Print failureclass data..");
			// for (Iterator itr = map.keySet().iterator(); itr.hasNext();) {
			// final String key = (String) itr.next();
			// final FailureClassVO failureVO = (FailureClassVO) map.get(key);
			//
			// logger.debug("[FailureCode " + failureVO.getColumnName() + "] = " + failureVO.getValue());
			// logger.debug("[FailureCodeDesc " + failureVO.getColumnDescName() + "] = " + failureVO.getDescValue());
			//
			// // problem code
			// if (failureVO.getChilds() != null && failureVO.getChilds().size() > 0) {
			// for (Iterator itr1 = failureVO.getChilds().keySet().iterator(); itr1.hasNext();) {
			// final String key1 = (String) itr1.next();
			// final FailureClassVO failureVO1 = (FailureClassVO) failureVO.getChilds().get(key1);
			//
			// logger.debug("  [ProblemCode " + failureVO1.getColumnName() + "] = " + failureVO1.getValue());
			// logger.debug("  [ProblemCodeDesc " + failureVO1.getColumnDescName() + "] = "
			// + failureVO1.getDescValue());
			//
			// // cause code
			// if (failureVO1.getChilds() != null && failureVO1.getChilds().size() > 0) {
			// for (Iterator itr2 = failureVO1.getChilds().keySet().iterator(); itr2.hasNext();) {
			// final String key2 = (String) itr2.next();
			// final FailureClassVO failureVO2 = (FailureClassVO) failureVO1.getChilds().get(key2);
			//
			// logger.debug("    [CauseCode " + failureVO2.getColumnName() + "] = "
			// + failureVO2.getValue());
			// logger.debug("    [CauseCodeDesc " + failureVO2.getColumnDescName() + "] = "
			// + failureVO2.getDescValue());
			//
			// // remedy code
			// if (failureVO2.getChilds() != null && failureVO2.getChilds().size() > 0) {
			// for (Iterator itr3 = failureVO2.getChilds().keySet().iterator(); itr3.hasNext();) {
			// final String key3 = (String) itr3.next();
			// final FailureClassVO failureVO3 = (FailureClassVO) failureVO2.getChilds().get(
			// key3);
			//
			// logger.debug("      [RemedyCode " + failureVO3.getColumnName() + "] = "
			// + failureVO3.getValue());
			// logger.debug("      [RemedyCodeDesc " + failureVO3.getColumnDescName() + "] = "
			// + failureVO3.getDescValue());
			// }
			// }
			// }
			// }
			// }
			// }
			// }
		} catch (SQLException e) {
			logger.error("combineFailureColumnAndValue() SQLException", e);
			e.printStackTrace();
		}

		return returnList;
	}

	private final String formatValue(final String type, final String value) {
		final StringBuffer sb = new StringBuffer();

		final String trimValue = StringUtil.trim(value);

		if (Constants.DATE_TYPE.equals(type)) {
			sb.append("TO_DATE('").append(trimValue).append("','" + DateUtil.HR24_DATE_FORMAT + "')");
		} else if (Constants.STRING_TYPE.equals(type)) {
			sb.append("'").append(trimValue).append("'");
		} else {
			sb.append(trimValue);
		}

		return sb.toString();
	}
}
