package itransport.tem.ruleengine;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import ilog.rules.dbms.IlrDbDataSource;
import ilog.rules.dbms.IlrDbObject;

public class TestIRRP147 extends TestTEMEvent {
	private static final Log LOG = LogFactory.getLog(TestIRRP147.class);
	private static final String tableName = "DBO.IR_RP147";

	private static String[] columnNamesIR147 = { "IR_ID", "Q_END_POINT as CONGT_END_POINT", "CONGT_END_TIME",
			"CONGT_START_TIME", "CONGT_STATUS", "END_TIME as END_DATE", "DIR", "DN_NODE_ID", "DN_POINT",
			"DN_NODE_SITE_ID as DN_SITE_ID", "LANE_BLOCKAGE", "CURRENT_DATE as LAST_MOD_DATE", "CAUSE as LINK_IR_ID",
			"LOC_CODE", "LOC_DETAIL", "LOC_TYPE", "ROAD_NAME", "null as TIME_OF_REMOVAL", "\"TYPE\"",
			"START_TIME as START_DATE", "UP_NODE_ID", "UP_POINT", "UP_NODE_SITE_ID as UP_SITE_ID", "0 as TYPE_DETAIL",
			"VERI_STATE", "'TEST' as USER_ID", "IUO_FLAG", "INSERT_DATETIME", "ID" };

	private static String[] columnNamesIR147_light = { "distinct IR_ID", "\"TYPE\"" };

	private Timestamp insertDatetime;
	private int idOfIrRp147;
	private String iuoFlag;
	private Vector loadedObjects = new Vector();
	private Statement stmt = null;
	private ResultSet result = null;

	private Statement stmt2 = null;
	private ResultSet result2 = null;
	private String query = "";
	private String typeQuery = "";
	private int irType = -1;
	private int irTypeDetail = 0;
	private IlrDbDataSource dataSource;

	public TestIRRP147(IlrDbDataSource arg0) {
		super(arg0);
		dataSource = arg0;
		// TODO Auto-generated constructor stub
	}

	public Vector loadObjects(final TestTEMEventSelection selection, final boolean withContextNotif,
			final Timestamp lastRunDate) throws SQLException {

		loadedObjects.clear();
		try {

			// TODO set the format of lastRunDate and use the same format in the TO_TIMESTAMP
			query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(tableName, columnNamesIR147,
					selection, !dataSource.isColumnQuoted())).append(" Where INSERT_DATETIME >").append(
					"TO_TIMESTAMP('").append(lastRunDate).append("', 'YYYY-MM-DD HH24:MI:SS.FF') ORDER BY ID"));

			LOG.error("*** Loading data from : " + tableName);
			LOG.error("*** Last run date is : " + lastRunDate);
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final TestIRRP147 instance = new TestIRRP147(dataSource, result, true);
				irType = instance.getType();

				// accident
				if (irType == 0) {
					typeQuery = "SELECT ACC_TYPE FROM DBO.IR_ACC WHERE IR_ID = " + instance.getIRID();
					// roadwork
				} else if (irType == 1) {
					irTypeDetail = 7;
					typeQuery = "SELECT RD_WK_TYPE FROM DBO.IR_RDWK WHERE IR_ID = " + instance.getIRID();
					// breakdown
				} else if (irType == 3) {
					irTypeDetail = 4;
					typeQuery = "SELECT BREAKDOWN_TYPE FROM DBO.IR_BREAKDOWN WHERE IR_ID = " + instance.getIRID();
					// obstacle
				} else if (irType == 5) {
					irTypeDetail = 9;
					typeQuery = "SELECT OBSTACLE_TYPE FROM DBO.IR_OBSTACLE WHERE IR_ID = " + instance.getIRID();
				}

				// can it be the cause of an out of memory error?

				if (typeQuery.length() > 0) {
					stmt2 = dataSource.getStatement();
					result2 = stmt2.executeQuery(typeQuery);
					while (result2.next()) {
						irTypeDetail = result2.getInt(1);
					}
					instance.setTypeDetail(irTypeDetail);

					result2.close();
					stmt2.close();

				}

				loadedObjects.addElement(instance);
			}

			LOG.debug("*** End of loading data from IR_RP147");

		} catch (final Exception e) {
			LOG.error("Error in Loading data " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
				if (result2 != null) {
					result2.close();
				}

				if (stmt2 != null) {
					stmt2.close();
				}

			} catch (final Exception e) {
				LOG.error("Error in closing result set and statement " + e.getMessage(), e);
			}

		}

		LOG.error("=====> Number of IR loaded " + loadedObjects.size());
		return loadedObjects;
	}

	public Vector loadObjects(final TestTEMEventSelection selection, final boolean withContextNotif)
			throws SQLException {

		loadedObjects.clear();
		try {

			// TODO set the format of lastRunDate and use the same format in the TO_TIMESTAMP
			query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(tableName, columnNamesIR147_light,
					selection, !dataSource.isColumnQuoted())).append(" ORDER BY IR_ID"));

			LOG.error("*** Loading data from : " + tableName);
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final TestIRRP147 instance = new TestIRRP147(dataSource, result);
				irType = instance.getType();

				// accident
				if (irType == 0) {
					typeQuery = "SELECT ACC_TYPE FROM DBO.IR_ACC WHERE IR_ID = " + instance.getIRID();
					// roadwork
				} else if (irType == 1) {
					irTypeDetail = 7;
					typeQuery = "SELECT RD_WK_TYPE FROM DBO.IR_RDWK WHERE IR_ID = " + instance.getIRID();
					// breakdown
				} else if (irType == 3) {
					irTypeDetail = 4;
					typeQuery = "SELECT BREAKDOWN_TYPE FROM DBO.IR_BREAKDOWN WHERE IR_ID = " + instance.getIRID();
					// obstacle
				} else if (irType == 5) {
					irTypeDetail = 9;
					typeQuery = "SELECT OBSTACLE_TYPE FROM DBO.IR_OBSTACLE WHERE IR_ID = " + instance.getIRID();
				}

				// can it be the cause of an out of memory error?

				if (typeQuery.length() > 0) {
					stmt2 = dataSource.getStatement();
					result2 = stmt2.executeQuery(typeQuery);
					while (result2.next()) {
						irTypeDetail = result2.getInt(1);
					}
					instance.setTypeDetail(irTypeDetail);

					result2.close();
					stmt2.close();

				}

				loadedObjects.addElement(instance);
			}

			LOG.debug("*** End of loading data from IR_RP147");

		} catch (final Exception e) {
			LOG.error("Error in Loading data " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
				if (result2 != null) {
					result2.close();
				}

				if (stmt2 != null) {
					stmt2.close();
				}

			} catch (final Exception e) {
				LOG.error("Error in closing result set and statement " + e.getMessage(), e);
			}

		}

		LOG.error("=====> Number of IR loaded " + loadedObjects.size());
		return loadedObjects;
	}

	private TestIRRP147(final IlrDbDataSource dataSource, final ResultSet result, final boolean withRefSetting)
			throws SQLException {
		super(dataSource, result, withRefSetting);
		this.iuoFlag = result.getString("IUO_FLAG");
		this.setInsertDatetime(result.getTimestamp("INSERT_DATETIME"));
		this.setId(result.getInt("ID"));

	}

	private TestIRRP147(final IlrDbDataSource dataSource, final ResultSet result) throws SQLException {
		super(dataSource, result);

	}

	public String getIuoFlag() {
		return iuoFlag;
	}

	public void setIuoFlag(String iuoFlag) {
		this.iuoFlag = iuoFlag;
	}

	public void setInsertDatetime(Timestamp insertDatetime) {
		this.insertDatetime = insertDatetime;
	}

	public Timestamp getInsertDatetime() {
		return insertDatetime;
	}

	public void setId(int newId) {
		this.idOfIrRp147 = newId;
	}

	public int getId() {
		return idOfIrRp147;
	}

}
