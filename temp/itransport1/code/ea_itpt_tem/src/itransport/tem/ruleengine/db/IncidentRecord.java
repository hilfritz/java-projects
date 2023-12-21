package itransport.tem.ruleengine.db;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Vector;

import oracle.jdbc.OraclePreparedStatement;
import oracle.jdbc.OracleResultSet;
import oracle.jdbc.OracleResultSetMetaData;
import oracle.sql.CHAR;
import oracle.sql.CharacterSet;
import oracle.sql.NUMBER;
import oracle.sql.TIMESTAMP;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.TEMEvent;
import itransport.tem.common.TEMPlan;
import itransport.tem.db.DBConnect;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

public class IncidentRecord {
	private static final Log LOG = LogFactory.getLog(IncidentRecord.class);

	public IncidentRecord() {

	}

	private static DBConnect establishTestConnection() throws SQLException {
		DBConnect dbconnectTest = null;
		try {
			LOG.trace("establishTestConnection");
			dbconnectTest = DBConnect.getTestConnection();
		} catch (SQLException exc) {
			LOG.error("Exception in establishing connection to test database", exc);
			throw exc;
		}
		return dbconnectTest;
	}

	private static DBConnect establishLiveConnection() throws SQLException {
		DBConnect dbconnectLive = null;
		try {
			LOG.trace("establishLiveConnection");
			dbconnectLive = DBConnect.getLiveConnection();

		} catch (SQLException exc) {
			LOG.error("Exception in establishing connection to live database", exc);
			throw exc;
		}
		return dbconnectLive;
	}

	private static void endLiveConnection(DBConnect dbconnectLive) throws SQLException {
		try {
			if (dbconnectLive != null) {
				dbconnectLive.dbClose();
			}
		} catch (SQLException exc) {

			LOG.error("Exception in ending connection to live database", exc);
			throw exc;
		}
	}

	private static DBConnect establishHistConnection() throws SQLException {
		DBConnect dbconnectHist = null;
		try {
			LOG.trace("establishHistConnection");
			dbconnectHist = DBConnect.getHistConnection();
		} catch (SQLException exc) {

			LOG.error("Exception in establishing connection to hist database", exc);
			throw exc;
		}
		return dbconnectHist;
	}

	private static void endTestConnection(DBConnect dbconnectTest) throws SQLException {
		try {
			if (dbconnectTest != null) {
				dbconnectTest.dbClose();
			}
		} catch (SQLException exc) {

			LOG.error("Exception in ending connection to database", exc);
			throw exc;
		}
	}

	private static void endHistConnection(DBConnect dbconnectHist) throws SQLException {
		try {
			if (dbconnectHist != null) {
				dbconnectHist.dbClose();
			}
		} catch (SQLException exc) {

			LOG.error("Exception in ending connection to live database", exc);
			throw exc;
		}
	}

	public static Vector loadEventsFromDatabase(String queryStr, int table) throws TEMException {
		String sqlString = "";
		OracleResultSet resultSet = null;
		OracleResultSetMetaData rsmd = null;
		Vector TEMEventVtr = new Vector();
		DBConnect dbConnect = null;
		try {
			String dbTable;
			switch (table) {
			case 2: // '\002'
				dbTable = "DBO.TEM_EVENT_TEST";
				dbConnect = establishTestConnection();
				break;

			case 1: // '\001'
				dbTable = "DBO.IR";
				dbConnect = establishLiveConnection();
				break;

			case 4: // '\004'
				dbTable = "DBO.HIST_TEM_EVENT";
				dbConnect = establishHistConnection();
				break;

			case 3: // '\003'
			default:
				throw new TEMException("Unknown table type received: " + table);
			}
			if (queryStr == null || queryStr.equals("")) {
				sqlString = "SELECT * FROM " + dbTable;
			} else {
				sqlString = String.valueOf(new StringBuffer("SELECT * FROM ").append(dbTable).append(" WHERE ").append(
						queryStr));
			}

			LOG.trace("loadEventsFromDatabase() sql: " + sqlString);

			resultSet = dbConnect.executeQuery(sqlString);
			rsmd = dbConnect.getMetaData(resultSet);
			int column_count = rsmd.getColumnCount();
			String column_type[] = new String[column_count];
			String column_name[] = new String[column_count];
			for (int i = 1; i <= column_count; i++) {
				column_type[i - 1] = rsmd.getColumnTypeName(i);
				column_name[i - 1] = rsmd.getColumnName(i);
			}

			while (resultSet.next())
				try {
					TEMEvent TEMEvent = new TEMEvent();
					String strTmp = null;
					for (int i = 1; i <= column_count; i++) {
						strTmp = String.valueOf(new StringBuffer("Col ").append(i).append(": ").append(
								column_name[i - 1]).append(": ").append(column_type[i - 1]).append(": "));
						NUMBER valueNb;
						Timestamp valueTs;
						CHAR valueChar;

						if (column_name[i - 1].equals("IR_ID")) {
							valueNb = resultSet.getNUMBER(i);
							strTmp = strTmp + String.valueOf(valueNb);
							TEMEvent.setIRID(valueNb.intValue());
							continue;
						}
						if (column_name[i - 1].equals("TYPE")) {
							valueNb = resultSet.getNUMBER(i);
							strTmp = strTmp + String.valueOf(valueNb);
							TEMEvent.setType(valueNb.intValue());
							continue;
						}
						if (column_name[i - 1].equals("START_DATE") || column_name[i - 1].equals("START_TIME")) {
							valueTs = resultSet.getTimestamp(i);
							strTmp = strTmp + String.valueOf(valueTs);
							TEMEvent.setStartTime(valueTs.getTime());
							continue;
						}
						if (column_name[i - 1].equals("END_DATE") || column_name[i - 1].equals("END_TIME")) {
							valueTs = resultSet.getTimestamp(i);
							if (valueTs != null) {
								strTmp = strTmp + String.valueOf(valueTs);
								TEMEvent.setEndTime(valueTs.getTime());
							} else {
								TEMEvent.setEndTime(TEMPpty.notAppTime);
							}
							continue;
						}
						if (column_name[i - 1].equals("DIR")) {
							valueNb = resultSet.getNUMBER(i);
							if (valueNb != null) {
								strTmp = strTmp + String.valueOf(valueNb);
								TEMEvent.setDir(valueNb.intValue());
							}
							continue;
						}
						if (column_name[i - 1].equals("ROAD_NAME")) {
							valueChar = resultSet.getCHAR(i);
							strTmp = strTmp + String.valueOf(valueChar);
							TEMEvent.setRoadName(String.valueOf(valueChar));
							continue;
						}
						if (column_name[i - 1].equals("UP_POINT")) {
							valueNb = resultSet.getNUMBER(i);
							if (valueNb != null) {
								strTmp = strTmp + String.valueOf(valueNb);
								TEMEvent.setUpPointKm(valueNb.floatValue());
							} else {
								TEMEvent.setUpPointKm(TEMPpty.notAppKm);
							}
							continue;
						}
						if (column_name[i - 1].equals("DN_POINT")) {
							valueNb = resultSet.getNUMBER(i);
							if (valueNb != null) {
								strTmp = strTmp + String.valueOf(valueNb);
								TEMEvent.setDnPointKm(valueNb.floatValue());
							} else {
								TEMEvent.setDnPointKm(TEMPpty.notAppKm);
							}
							continue;
						}
						if (column_name[i - 1].equals("UP_NODE_ID")) {
							valueNb = resultSet.getNUMBER(i);
							if (valueNb != null) {
								strTmp = strTmp + String.valueOf(valueNb);
								TEMEvent.setUpNodeID(valueNb.intValue());
							} else {
								TEMEvent.setUpNodeID(TEMPpty.notAppNodeId);
							}
							continue;
						}
						if (column_name[i - 1].equals("UP_SITE_ID") || column_name[i - 1].equals("UP_NODE_SITE_ID")) {
							valueNb = resultSet.getNUMBER(i);
							LOG.trace("get upSiteId= " + valueNb);
																									
							
							if (valueNb != null) {
								
								// YL
								if (valueNb.equals("-1")) {
									TEMEvent.setUpSiteID(TEMPpty.notAppSiteId);
								}
								else {
								// END YL
								
								strTmp = strTmp + String.valueOf(valueNb);
								TEMEvent.setUpSiteID(valueNb.intValue());
								}
							} else {
								TEMEvent.setUpSiteID(TEMPpty.notAppSiteId);
							}
							continue;
						}
						if (column_name[i - 1].equals("DN_NODE_ID")) {
							valueNb = resultSet.getNUMBER(i);
							if (valueNb != null) {
								strTmp = strTmp + String.valueOf(valueNb);
								TEMEvent.setDnNodeID(valueNb.intValue());
							} else {
								TEMEvent.setDnNodeID(TEMPpty.notAppNodeId);
							}
							continue;
						}
						if (column_name[i - 1].equals("DN_SITE_ID") || column_name[i - 1].equals("DN_NODE_SITE_ID")) {
							
							valueNb = resultSet.getNUMBER(i);
							LOG.trace("get dnSiteId= " + valueNb);
							if (valueNb != null) {
															
								// YL
								if (valueNb.equals("-1")) {
									TEMEvent.setDnSiteID(TEMPpty.notAppSiteId);
								}
								else {
								// END YL
								
								strTmp = strTmp + String.valueOf(valueNb);
								TEMEvent.setDnSiteID(valueNb.intValue());
								}
							}
							else {
								TEMEvent.setDnSiteID(TEMPpty.notAppSiteId);
							}
							continue;
						}
						if (column_name[i - 1].equals("LOC_TYPE")) {
							valueNb = resultSet.getNUMBER(i);
							strTmp = strTmp + String.valueOf(valueNb);
							TEMEvent.setLocType(valueNb.intValue());
							continue;
						}
						if (column_name[i - 1].equals("LOC_CODE")) {
							valueNb = resultSet.getNUMBER(i);
							strTmp = strTmp + String.valueOf(valueNb);
							TEMEvent.setLocCode(valueNb.intValue());
							continue;
						}
						if (column_name[i - 1].equals("LOC_DETAIL")) {
							valueChar = resultSet.getCHAR(i);
							if (valueChar != null) {
								strTmp = strTmp + String.valueOf(valueChar);
								TEMEvent.setLocDetail(String.valueOf(valueChar));
							} else {
								TEMEvent.setLocDetail(" ");
							}
							continue;
						}
						if (column_name[i - 1].equals("VERI_STATE")) {
							valueNb = resultSet.getNUMBER(i);
							strTmp = strTmp + String.valueOf(valueNb);
							TEMEvent.setVerifyState(valueNb.intValue());
							continue;
						}
						if (column_name[i - 1].equals("LANE_BLOCKAGE")) {
							valueChar = resultSet.getCHAR(i);
							if (valueChar != null) {
								strTmp = strTmp + String.valueOf(valueChar);
								TEMEvent.setLaneBlockage(String.valueOf(valueChar));
							}
							continue;
						}
						if (column_name[i - 1].equals("CONGT_STATUS")) {
							valueNb = resultSet.getNUMBER(i);
							strTmp = strTmp + String.valueOf(valueNb);
							TEMEvent.setCongtStatus(valueNb.intValue());
							continue;
						}
						if (column_name[i - 1].equals("CONGT_START_TIME")) {
							valueTs = resultSet.getTimestamp(i);
							if (valueTs != null) {
								strTmp = strTmp + String.valueOf(valueTs);
								TEMEvent.setCongtStartTime(valueTs.getTime());
							} else {
								TEMEvent.setCongtStartTime(TEMPpty.notAppTime);
							}
							continue;
						}
						if (column_name[i - 1].equals("CONGT_END_TIME")) {
							valueTs = resultSet.getTimestamp(i);
							if (valueTs != null) {
								strTmp = strTmp + String.valueOf(valueTs);
								TEMEvent.setCongtEndTime(valueTs.getTime());
							} else {
								TEMEvent.setCongtEndTime(TEMPpty.notAppTime);
							}
							continue;
						}
						if (column_name[i - 1].equals("CONGT_END_POINT") || column_name[i - 1].equals("Q_END_POINT")) {
							if (table == 1) {
								valueNb = resultSet.getNUMBER(i);
								if (valueNb != null) {
									strTmp = strTmp + String.valueOf(valueNb);
									TEMEvent.setEwayCongtEndPointKm(valueNb.floatValue());
								} else {
									TEMEvent.setEwayCongtEndPointKm(TEMPpty.notAppKm);
								}
								continue;
							}
							if (table == 2) {
								valueChar = resultSet.getCHAR(i);
								if (valueChar != null) {
									strTmp = strTmp + String.valueOf(valueChar);
									String str = String.valueOf(valueChar);
									if (str.indexOf(",") > 0) {
										String subStr = str.substring(0, str.indexOf(","));
										TEMEvent.setEwayCongtEndPointKm(Float.parseFloat(subStr));
									} else {
										TEMEvent.setEwayCongtEndPointKm(valueChar.floatValue());
									}
								} else {
									TEMEvent.setEwayCongtEndPointKm(TEMPpty.notAppKm);
								}
								continue;
							}
							valueChar = resultSet.getCHAR(i);
							if (valueChar != null) {
								strTmp = strTmp + String.valueOf(valueChar);
								TEMEvent.setCumCongtEndPt(String.valueOf(valueChar));
							} else {
								TEMEvent.setCumCongtEndPt("");
							}
							continue;
						}
						if (column_name[i - 1].equals("TIME_OF_REMOVAL")) {
							valueTs = resultSet.getTimestamp(i);
							if (valueTs != null) {
								strTmp = strTmp + String.valueOf(valueTs);
								TEMEvent.setWreckageRemovalTime(valueTs.getTime());
							} else {
								TEMEvent.setWreckageRemovalTime(0L);
							}
							continue;
						}
						if (column_name[i - 1].equals("LINK_IR_ID") || column_name[i - 1].equals("CAUSE")) {
							valueNb = resultSet.getNUMBER(i);
							if (valueNb != null) {
								strTmp = strTmp + String.valueOf(valueNb);
								TEMEvent.setLinkIRID(valueNb.intValue());
							} else {
								TEMEvent.setLinkIRID(TEMPpty.notAppIrId);
							}
							continue;
						}
						if (column_name[i - 1].equals("TYPE_DETAIL")) {
							valueNb = resultSet.getNUMBER(i);
							if (valueNb != null) {
								strTmp = strTmp + String.valueOf(valueNb);
								TEMEvent.setTypeDetail(valueNb.intValue());
							} else {
								TEMEvent.setTypeDetail(-1);
							}
							continue;
						}

						// add DISPLAY LINK ID
						if (column_name[i - 1].equals("DISPLAY_LINK_ID")) {
							valueNb = resultSet.getNUMBER(i);
							if (valueNb != null) {
								strTmp = strTmp + String.valueOf(valueNb);
								TEMEvent.setDisplayLinkIrId(valueNb.intValue());
							} else {
								TEMEvent.setDisplayLinkIrId(-1);
							}
							continue;
						}

						// add NB of VEH
						if (column_name[i - 1].equals("NB_OF_VEH")) {
							valueNb = resultSet.getNUMBER(i);
							if (valueNb != null) {
								strTmp = strTmp + String.valueOf(valueNb);
								TEMEvent.setNbOfVehicle(valueNb.intValue());
							} else {
								TEMEvent.setNbOfVehicle(1);
							}
							continue;
						}

						// add IMPORTANT
						if (column_name[i - 1].equals("IMPORTANT")) {
							valueNb = resultSet.getNUMBER(i);
							if (valueNb != null) {
								strTmp = strTmp + String.valueOf(valueNb);
								TEMEvent.setImportantFlag(valueNb.intValue());
							} else {
								TEMEvent.setImportantFlag(0);
							}
							continue;
						}

						if (column_name[i - 1].equals("USER_ID")) {
							valueChar = resultSet.getCHAR(i);
							if (valueChar != null) {
								strTmp = strTmp + String.valueOf(valueChar);
								TEMEvent.setUserID(String.valueOf(valueChar));
							}
							continue;
						}
						if (!column_name[i - 1].equals("LAST_MOD_DATE"))
							continue;
						valueTs = resultSet.getTimestamp(i);
						if (valueTs != null)
							strTmp = strTmp + String.valueOf(valueTs);
					}

					TEMEventVtr.addElement(TEMEvent);
				} catch (TEMException ce) {
					LOG.error("Error with TEMEvent attributes, not adding IR to vector. " + ce.getMessage(), ce);
				}
		} catch (SQLException sqle) {
			LOG.error("Unable to access DB to get TEMEvent : " + sqle.getMessage(), sqle);
			TEMException temEx = new TEMException("Unable to access DB to get TEMEvent : " + sqle.getMessage());
			throw temEx;
		} finally {
			try {
				if (resultSet != null)
					resultSet.close();

				switch (table) {
				case 2: // '\002'
					endTestConnection(dbConnect);
					break;

				case 1: // '\001'
					endLiveConnection(dbConnect);
					break;

				case 4: // '\004'
					endHistConnection(dbConnect);
					break;
				}
			} catch (SQLException sqlE) {
				LOG.error("Error in closing connection: " + sqlE.getMessage(), sqlE);
			}
		}

		return TEMEventVtr;
	}

	public static void insertEventIntoDatabase(TEMEvent TEMEvent, int table) throws TEMException {
		String sqlPrepared = "";
		String sqlcount = "";
		OracleResultSet result = null;
		int count = 0;
		DBConnect dbconnect = null;
		OraclePreparedStatement prepStmt = null;
		if (TEMEvent == null) {
			LOG.error("Null TEMEvent received for inserting to table");
			throw new TEMException("Null TEMEvent received for inserting to table");
		}
		String dbTable = "";
		try {
			switch (table) {
			case 2: // '\002'
				dbTable = "DBO.TEM_EVENT_TEST";
				dbconnect = establishTestConnection();
				break;

			case 1: // '\001'
				dbTable = "DBO.IR";
				LOG.error("Table owned by OIE. Should not allow TEM to insert IR to " + dbTable);
				throw new TEMException("Table owned by OIE. Should not allow TEM to insert IR to " + dbTable);

			case 4: // '\004'
				dbTable = "DBO.HIST_TEM_EVENT";
				dbconnect = establishHistConnection();
				break;

			case 3: // '\003'
			default:
				LOG.error("Unknown table type received for inserting IR");
				throw new TEMException("Unknown table type received for inserting IR");
			}
			sqlcount = String.valueOf(new StringBuffer("SELECT COUNT(1) FROM ").append(dbTable).append(" WHERE IR_ID=")
					.append(TEMEvent.getIrId()));
			result = dbconnect.executeQuery(sqlcount);
			while (result.next()) {
				count = result.getNUMBER("COUNT(1)").intValue();
			}

			if (count <= 0) {
				sqlPrepared = String.valueOf(new StringBuffer("INSERT INTO ").append(dbTable).append(" (").append(
						" IR_ID").append(", TYPE").append(", START_DATE").append(", END_DATE").append(", DIR").append(
						", ROAD_NAME").append(", UP_POINT").append(", DN_POINT").append(", UP_NODE_ID").append(
						", UP_SITE_ID").append(", DN_NODE_ID").append(", DN_SITE_ID").append(", LOC_TYPE").append(
						", LOC_CODE").append(", LOC_DETAIL").append(", VERI_STATE").append(", LANE_BLOCKAGE").append(
						", CONGT_STATUS").append(", CONGT_START_TIME").append(", CONGT_END_TIME").append(
						", CONGT_END_POINT").append(", TIME_OF_REMOVAL").append(", LINK_IR_ID").append(", TYPE_DETAIL")
						.append(", DISPLAY_IR_ID").append(", NB_OF_VEH").append(", IMPORTANT"));
				if (table == 2) {
					sqlPrepared = sqlPrepared + ", USER_ID, LAST_MOD_DATE";
				}
				sqlPrepared = sqlPrepared
						+ ") VALUES ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?";
				if (table == 2) {
					sqlPrepared = sqlPrepared + ", ?, ?";
				}

				sqlPrepared = sqlPrepared + ")";

				LOG.info("SQL string is : " + sqlPrepared);

				CharacterSet characterSet = CharacterSet.make(1);
				prepStmt = (OraclePreparedStatement) dbconnect.prepareStatement(sqlPrepared);

				java.util.Date curDate = new java.util.Date();
				int columnCount = 0;
				prepStmt.setNUMBER(++columnCount, new NUMBER(TEMEvent.getIrId()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(TEMEvent.getType()));
				prepStmt.setTIMESTAMP(++columnCount, new TIMESTAMP(new Timestamp(TEMEvent.getStartTime())));
				prepStmt.setTIMESTAMP(++columnCount, new TIMESTAMP(new Timestamp(TEMEvent.getEndTime())));
				prepStmt.setNUMBER(++columnCount, new NUMBER(TEMEvent.getDir()));
				prepStmt.setCHAR(++columnCount, new CHAR(TEMEvent.getRoadName(), characterSet));
				prepStmt.setNUMBER(++columnCount, new NUMBER(TEMEvent.getUpPointKm()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(TEMEvent.getDnPointKm()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(TEMEvent.getUpNodeID()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(TEMEvent.getUpSiteID()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(TEMEvent.getDnNodeID()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(TEMEvent.getDnSiteID()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(TEMEvent.getLocType()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(TEMEvent.getLocCode()));
				prepStmt.setCHAR(++columnCount, new CHAR(TEMEvent.getLocDetail(), characterSet));
				prepStmt.setNUMBER(++columnCount, new NUMBER(TEMEvent.getVerifyState()));
				prepStmt.setCHAR(++columnCount, new CHAR(TEMEvent.getLaneBlockage(), characterSet));
				prepStmt.setNUMBER(++columnCount, new NUMBER(TEMEvent.getCongtStatus()));
				prepStmt.setTIMESTAMP(++columnCount, new TIMESTAMP(new Timestamp(TEMEvent.getCongtStartTime())));
				prepStmt.setTIMESTAMP(++columnCount, new TIMESTAMP(new Timestamp(TEMEvent.getCongtEndTime())));
				if (table == 1)
					prepStmt.setNUMBER(++columnCount, new NUMBER(TEMEvent.getEwayCongtEndPointKm()));
				else
					prepStmt.setCHAR(++columnCount, new CHAR(String.valueOf(TEMEvent.getEwayCongtEndPointKm()),
							characterSet));
				prepStmt.setTIMESTAMP(++columnCount, new TIMESTAMP(new Timestamp(TEMEvent.getWreckageRemovalTime())));
				prepStmt.setNUMBER(++columnCount, new NUMBER(TEMEvent.getLinkIRID()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(TEMEvent.getTypeDetail()));

				// ST 03/08/2010: added for RP147-EA
				prepStmt.setNUMBER(++columnCount, new NUMBER(TEMEvent.getDisplayLinkIrId()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(TEMEvent.getNbOfVehicle()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(TEMEvent.getImportantFlag()));

				if (table == 2) {
					prepStmt.setCHAR(++columnCount, new CHAR(TEMEvent.getUserID(), characterSet));
					prepStmt.setTIMESTAMP(++columnCount, new TIMESTAMP(new Timestamp(curDate.getTime())));
				}
				prepStmt.execute();
				LOG.debug(new StringBuffer(" insertEventIntoDatabase(): IR=[").append(TEMEvent.getIrId()).append(
						"] into ").append(dbTable));
			}
		} catch (SQLException sqle) {
			LOG.error("Error connecting to database: " + sqle.getMessage());
			throw new TEMException("Error connecting to database:" + sqle.getMessage());
		} finally {
			try {
				if (result != null)
					result.close();
				if (prepStmt != null)
					prepStmt.close();
				switch (table) {
				case 2: // '\002'
					endTestConnection(dbconnect);
					break;

				case 4: // '\004'
					endHistConnection(dbconnect);
					break;

				case 1: // '\001'
					endLiveConnection(dbconnect);
					break;
				}
				if (count > 0) {
					updateEventIntoDatabase(TEMEvent, table);
				}

				// ST: test memory leak
				dbconnect = null;
			} catch (SQLException sqle) {
				LOG.error("Error ending connection to database:" + sqle.getMessage());
				throw new TEMException("Error ending connection to database:" + sqle.getMessage());
			}
		}
	}

	public static void updateEventIntoDatabase(TEMEvent temEvent, int table) throws TEMException {
		String dbTable = "";
		String sqlGetCongt = "";
		String sqlCount = "";
		OracleResultSet result = null;
		OraclePreparedStatement prepStmt = null;
		int count = 0;
		DBConnect dbconnect = null;
		if (temEvent == null) {
			LOG.error("Null temEvent received for inserting to table");
			throw new TEMException("Null TEMevent received for inserting to table");
		}
		try {
			switch (table) {
			case 2: // '\002'
				dbTable = "DBO.TEM_EVENT_TEST";
				dbconnect = establishTestConnection();
				break;

			case 1: // '\001'
				dbTable = "DBO.IR";
				LOG.error("Table owned by OIE. Should not allow TEM to update IR in " + dbTable);
				throw new TEMException("Table owned by OIE. Should not allow TEM to update IR in " + dbTable);

			case 4: // '\004'
				dbTable = "DBO.HIST_TEM_EVENT";
				dbconnect = establishHistConnection();
				break;

			case 3: // '\003'
			default:
				LOG.error("Unknown table type received for updating IR");
				throw new TEMException("Unknown table type received for updating IR");
			}
			sqlCount = String.valueOf(new StringBuffer("SELECT COUNT(1) FROM ").append(dbTable).append(" WHERE IR_ID=")
					.append(temEvent.getIrId()));

			result = dbconnect.executeQuery(sqlCount);

			while (result.next()) {
				count = result.getNUMBER("COUNT(1)").intValue();
			}

			if (count > 0) {
				if (table == 4) {
					sqlGetCongt = String.valueOf(new StringBuffer("SELECT CONGT_END_POINT FROM ").append(dbTable)
							.append(" WHERE IR_ID=").append(temEvent.getIrId()));
					CHAR cumCongtEndPt;
					result = dbconnect.executeQuery(sqlGetCongt);

					while (result.next()) {
						cumCongtEndPt = result.getCHAR("CONGT_END_POINT");
						temEvent.setCumCongtEndPt(cumCongtEndPt.stringValue());
					}

					float currentCongt = temEvent.getEwayCongtEndPointKm();
					temEvent.addCumCongtEndPt(String.valueOf(currentCongt));
				}
				String sqlPrepared = "";
				sqlPrepared = String.valueOf(new StringBuffer("UPDATE ").append(dbTable).append(" SET").append(
						" TYPE=?").append(", START_DATE=?").append(", END_DATE=?").append(", DIR=?").append(
						", ROAD_NAME=?").append(", UP_POINT=?").append(", DN_POINT=?").append(", UP_NODE_ID=?").append(
						", UP_SITE_ID=?").append(", DN_NODE_ID=?").append(", DN_SITE_ID=?").append(", LOC_TYPE=?")
						.append(", LOC_CODE=?").append(", LOC_DETAIL=?").append(", VERI_STATE=?").append(
								", LANE_BLOCKAGE=?").append(", CONGT_STATUS=?").append(", CONGT_START_TIME=?").append(
								", CONGT_END_TIME=?").append(", CONGT_END_POINT=?").append(", TIME_OF_REMOVAL=?")
						.append(", LINK_IR_ID=?").append(", TYPE_DETAIL=?").append(", DISPLAY_IR_ID=?").append(
								", NB_OF_VEH=?").append(", IMPORTANT=?"));
				if (table == 2) {
					sqlPrepared = sqlPrepared + ", USER_ID=?, LAST_MOD_DATE=?";
				}
				sqlPrepared = sqlPrepared + " WHERE IR_ID=? ";

				CharacterSet characterSet = CharacterSet.make(1);

				prepStmt = (OraclePreparedStatement) dbconnect.prepareStatement(sqlPrepared);

				java.util.Date curDate = new java.util.Date();
				int columnCount = 0;
				prepStmt.setNUMBER(++columnCount, new NUMBER(temEvent.getType()));
				prepStmt.setTIMESTAMP(++columnCount, new TIMESTAMP(new Timestamp(temEvent.getStartTime())));
				prepStmt.setTIMESTAMP(++columnCount, new TIMESTAMP(new Timestamp(temEvent.getEndTime())));
				prepStmt.setNUMBER(++columnCount, new NUMBER(temEvent.getDir()));
				prepStmt.setCHAR(++columnCount, new CHAR(temEvent.getRoadName(), characterSet));
				prepStmt.setNUMBER(++columnCount, new NUMBER(temEvent.getUpPointKm()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(temEvent.getDnPointKm()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(temEvent.getUpNodeID()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(temEvent.getUpSiteID()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(temEvent.getDnNodeID()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(temEvent.getDnSiteID()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(temEvent.getLocType()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(temEvent.getLocCode()));
				prepStmt.setCHAR(++columnCount, new CHAR(temEvent.getLocDetail(), characterSet));
				prepStmt.setNUMBER(++columnCount, new NUMBER(temEvent.getVerifyState()));
				prepStmt.setCHAR(++columnCount, new CHAR(temEvent.getLaneBlockage(), characterSet));
				prepStmt.setNUMBER(++columnCount, new NUMBER(temEvent.getCongtStatus()));
				prepStmt.setTIMESTAMP(++columnCount, new TIMESTAMP(new Timestamp(temEvent.getCongtStartTime())));
				prepStmt.setTIMESTAMP(++columnCount, new TIMESTAMP(new Timestamp(temEvent.getCongtEndTime())));
				if (table == 1) {
					prepStmt.setNUMBER(++columnCount, new NUMBER(temEvent.getEwayCongtEndPointKm()));
				} else if (table == 2) {
					prepStmt.setCHAR(++columnCount, new CHAR(String.valueOf(temEvent.getEwayCongtEndPointKm()),
							characterSet));
				} else {
					prepStmt.setCHAR(++columnCount, new CHAR(String.valueOf(temEvent.getCumCongtEndPointKm()),
							characterSet));
				}
				prepStmt.setTIMESTAMP(++columnCount, new TIMESTAMP(new Timestamp(temEvent.getWreckageRemovalTime())));
				prepStmt.setNUMBER(++columnCount, new NUMBER(temEvent.getLinkIRID()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(temEvent.getTypeDetail()));

				// ST 03/08/2010: added for RP147
				prepStmt.setNUMBER(++columnCount, new NUMBER(temEvent.getDisplayLinkIrId()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(temEvent.getNbOfVehicle()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(temEvent.getImportantFlag()));

				if (table == 2) {
					prepStmt.setCHAR(++columnCount, new CHAR(temEvent.getUserID(), characterSet));
					prepStmt.setTIMESTAMP(++columnCount, new TIMESTAMP(new Timestamp(curDate.getTime())));
				}
				prepStmt.setNUMBER(++columnCount, new NUMBER(temEvent.getIrId()));
				prepStmt.execute();
				LOG.debug(new StringBuffer(" updateEventIntoDatabase(): IR=").append(temEvent.getIrId()).append(" to ")
						.append(dbTable));
			}
		} catch (SQLException sqle) {
			LOG.error("Error connecting to database:" + sqle.getMessage(), sqle);
			throw new TEMException("Error connecting to database:" + sqle.getMessage(), sqle);
		} finally {
			try {
				if (result != null)
					result.close();
				if (prepStmt != null)
					prepStmt.close();
				switch (table) {
				case 2: // '\002'
					endTestConnection(dbconnect);
					break;

				case 4: // '\004'
					endHistConnection(dbconnect);
					break;

				case 1: // '\001'
					endLiveConnection(dbconnect);
					break;
				}
				if (count <= 0) {
					insertEventIntoDatabase(temEvent, table);
				}

			} catch (SQLException sqle) {
				LOG.error("Error ending connection to database:" + sqle.getMessage(), sqle);
				throw new TEMException("Error ending connection to database:" + sqle.getMessage(), sqle);
			}
		}
	}

	public static Vector loadTEMPlanFromDatabase(String queryStr, int table) throws TEMException {
		String sqlString = "";
		OracleResultSet resultSet = null;
		OracleResultSetMetaData rsmd = null;
		String dbTable = "";
		Vector planList = new Vector();
		DBConnect dbconnect = null;
		try {
			switch (table) {
			case 2: // '\002'
				throw new TEMException("load TEMPlan FromDatabase() should not be called for TEST environment");

			case 1: // '\001'
				dbTable = "DBO.IP";
				dbconnect = establishLiveConnection();
				break;

			case 4: // '\004'
				dbTable = "DBO.HIST_TEM_PLAN";
				dbconnect = establishHistConnection();
				break;

			case 5: // '\005'
				dbTable = "DBO.HIST_ACTIVATED_IP";
				dbconnect = establishHistConnection();
				break;

			case 3: // '\003'
			default:
				throw new TEMException("Unknown table type received: " + table);
			}
			String cntQuery;
			if (queryStr == null || queryStr.equals("")) {
				cntQuery = "SELECT COUNT(*) cnt FROM " + dbTable;
				sqlString = "SELECT * FROM " + dbTable;
			} else {
				cntQuery = String.valueOf(new StringBuffer("SELECT COUNT(*) cnt FROM ").append(dbTable).append(" ")
						.append("maintbl").append(" WHERE ").append(queryStr));
				sqlString = String.valueOf(new StringBuffer("SELECT * FROM ").append(dbTable).append(" ").append(
						"maintbl").append(" WHERE ").append(queryStr));
				
				if ("DBO.HIST_TEM_PLAN".equals(dbTable) ||"DBO.HIST_ACTIVATED_IP".equals(dbTable) ){
					cntQuery = String.valueOf(new StringBuffer("SELECT COUNT(*) cnt FROM ").append(dbTable).append(" ")
							.append("maintbl").append(queryStr));
					sqlString = String.valueOf(new StringBuffer("SELECT maintbl.* FROM ").append(dbTable).append(" ").append(
							"maintbl").append(queryStr));
				}
			}
			LOG.trace("loadTEMPlanFromDatabase(): sql=" + sqlString);
			resultSet = dbconnect.executeQuery(cntQuery);

			while (resultSet.next()) {
				if (resultSet.getInt("cnt") >= TEMPpty.maxRecordsCount) {
					throw new TEMException("Retrieved record count is more than the maximal value ("
							+ TEMPpty.maxRecordsCount + "), please change query condition");
				}
			}

			resultSet = dbconnect.executeQuery(sqlString);
			rsmd = dbconnect.getMetaData(resultSet);
			int column_count = rsmd.getColumnCount();
			String column_type[] = new String[column_count];
			String column_name[] = new String[column_count];
			for (int i = 1; i <= column_count; i++) {
				column_type[i - 1] = rsmd.getColumnTypeName(i);
				column_name[i - 1] = rsmd.getColumnName(i);
			}

			while (resultSet.next())
				try {
					String str = "";
					TEMPlan plan = new TEMPlan();
					for (int i = 1; i <= column_count; i++) {
						str = String.valueOf(new StringBuffer("Col ").append(i).append(": ").append(column_name[i - 1])
								.append(": ").append(column_type[i - 1]).append(": "));
						if (column_name[i - 1].equals("IR_ID")) {
							NUMBER value = resultSet.getNUMBER(i);
							str = str + String.valueOf(value);
							plan.setIRID(value.intValue());
							continue;
						}
						if (column_name[i - 1].equals("IP_ID")) {
							NUMBER value = resultSet.getNUMBER(i);
							str = str + String.valueOf(value);
							plan.setIPID(value.intValue());
							continue;
						}
						if (column_name[i - 1].equals("GEN_DATE") || column_name[i - 1].equals("ISSUE_DATE")
								|| column_name[i - 1].equals("ACTIVATED_DATE")) {
							Timestamp value = resultSet.getTimestamp(i);
							str = str + String.valueOf(value);
							plan.setIpTime(value.getTime());
							continue;
						}
						if (column_name[i - 1].equals("CONFIDENCE_INDEX")) {
							NUMBER value = resultSet.getNUMBER(i);
							str = str + String.valueOf(value);
							plan.setCI(value.floatValue());
						} else {
							str = str
									+ String.valueOf(new StringBuffer("Data item :").append(column_type[i - 1]).append(
											" not needed to add into plan."));
						}
					}

					planList.addElement(plan);
				} catch (Exception ce) {
					LOG.error("Error in temPlan attributes, not adding to vector:" + ce.getMessage(), ce);
				}
		} catch (SQLException sqle) {
			LOG.error("loadTEMPlanFromDatabase(): " + sqle.getMessage());
			throw new TEMException("loadTEMPlanFromDatabase(): " + sqle.getMessage(), sqle);
		} finally {
			try {

				if (resultSet != null) {
					resultSet.close();
				}
				switch (table) {
				case 1: // '\001'
					endLiveConnection(dbconnect);
					break;

				case 4: // '\004'
					endHistConnection(dbconnect);
					break;

				case 5: // '\005'
					endHistConnection(dbconnect);
					break;
				}
			} catch (SQLException sqle) {
				LOG.error("loadTEMPlanFromDatabase(): " + sqle.getMessage(), sqle);
			}
		}

		return planList;
	}

	public static void loadLiveIRTypeDetailFromDatabase(DBConnect dbconnect, TEMEvent temEvent) throws Exception {
		OracleResultSet resultSet;
		int type;
		int irid;
		boolean hasTimeOfRemoval;
		boolean hasDangerType;
		resultSet = null;
		String sqlString = null;
		type = temEvent.getType();
		irid = temEvent.getIrId();
		hasTimeOfRemoval = true;
		hasDangerType = false;
		int typedetail = TEMPpty.notAppTypeDetail;
		try {
			label0: {

				switch (type) {
				case 0: // '\0'
					sqlString = "SELECT ACC_TYPE,TIME_OF_REMOVAL,DANGER_TYPE FROM DBO.IR_ACC WHERE IR_ID=" + String.valueOf(irid);
					hasDangerType = true;
					break;

				case 1: // '\001'
					sqlString = "SELECT RD_WK_TYPE FROM DBO.IR_RDWK WHERE IR_ID=" + irid;
					hasTimeOfRemoval = false;
					break;

				case 3: // '\003'
					sqlString = "SELECT BREAKDOWN_TYPE,TIME_OF_REMOVAL FROM DBO.IR_BREAKDOWN WHERE IR_ID=" + irid;
					break;

				case 4: // '\004'
					sqlString = "SELECT WEATHER_EVENT FROM DBO.IR_WEATHER WHERE IR_ID=" + irid;
					hasTimeOfRemoval = false;
					break;

				case 5: // '\005'
					sqlString = "SELECT OBSTACLE_TYPE,TIME_OF_REMOVAL FROM DBO.IR_OBSTACLE WHERE IR_ID="
							+ String.valueOf(irid);
					break;

				case 14: // '\016'
					sqlString = "SELECT DANGER_TYPE,TIME_OF_REMOVAL FROM DBO.IR_UNATTEND_VEH WHERE IR_ID="
							+ String.valueOf(irid);
					break;

				case 2: // '\002'
				case 6: // '\006'
				case 7: // '\007'
				case 8: // '\b'
				case 9: // '\t'
				case 10: // '\n'
				case 11: // '\013'
				case 12: // '\f'
				case 13: // '\r'
				default:
					sqlString = null;
					break;
				}
				if (sqlString == null)
					break label0;
				resultSet = dbconnect.executeQuery(sqlString);
				if (!resultSet.next()) {
					break label0;
				}

				typedetail = resultSet.getNUMBER(1).intValue();
				temEvent.setTypeDetail(typedetail);
				StringBuffer buffer = new StringBuffer("loadLiveIRTypeDetailFromDatabase() for IR=").append(irid).append(", Type=")
				.append(type).append(" Typedetail=").append(typedetail);
				
				if (hasTimeOfRemoval) {
					Timestamp value = resultSet.getTimestamp(2);
					temEvent.setWreckageRemovalTime(value.getTime());
					buffer.append(" TimeOfRemoval=").append(value);
				}
				
				if (hasDangerType) {
					int dangerType = resultSet.getNUMBER(3).intValue();
					temEvent.setDangerType(dangerType);
					buffer.append(" DangerType=").append(dangerType);
				}
				
				LOG.trace(buffer);
			}
		} catch (Exception e) {
			LOG.error("Error in loadLiveIRTypeDetailFromDatabase(). " + e.getMessage());
			throw new Exception(e.getMessage());
		}

		finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
			} catch (Exception e) {
				LOG.error("Error in loadLiveIRTypeDetailFromDatabase(). " + e.getMessage(), e);
			}
		}

	}
}
