package itransport.tem.ruleengine;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.Date;
import java.util.Enumeration;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import ilog.rules.dbms.IlrDbDataSource;
import ilog.rules.dbms.IlrDbObject;
import ilog.rules.dbms.IlrDbReference;
import itransport.tem.common.TEMEvent;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

public class TestTEMEvent extends IlrDbObject {
	public TestTEMEvent(IlrDbDataSource arg0) {
		super(arg0);
		// TODO Auto-generated constructor stub
	}

	private static final Log LOG = LogFactory.getLog(TestTEMEvent.class);
	private float congtEndPoint;
	private boolean flagCongtEndPointNull = false;
	private Timestamp congtEndTime;
	private Timestamp congtStartTime;
	private int congtStatus;
	private Timestamp endDate;
	private int dir;
	private boolean flagDirNull = false;
	private int dnNodeID;
	private boolean flagDnNodeIDNull = false;
	private float dnPoint;
	private boolean flagDnPointNull = false;
	private int dnSiteID;
	private boolean flagDnSiteIDNull = false;
	private String laneBlockage;
	private Timestamp lastModDate;
	private int linkIRID;
	private boolean flagLinkIRIDNull = false;
	private int locCode;
	private String locDetail;
	private int locType;
	private String roadName;
	private Timestamp timeOfRemoval;
	private int type;
	private Timestamp startDate;
	private int upNodeID;
	private boolean flagUpNodeIDNull = false;
	private float upPoint;
	private boolean flagUpPointNull = false;
	private int upSiteID;
	private boolean flagUpSiteIDNull = false;
	private int typeDetail;
	private boolean flagTypeDetailNull = false;
	private int veriState;
	private String userID;
	private int displayIrId = -1;
	private int nbOfVeh = -1;
	private int dangerType = 0;
	public static String tableName = TEMPpty.testIRTableName;
	public static String[] keyColumnNames = { "IR_ID" };

	public static String[] columnNames = { "IR_ID", "CONGT_END_POINT", "CONGT_END_TIME", "CONGT_START_TIME",
			"CONGT_STATUS", "END_DATE", "DIR", "DN_NODE_ID", "DN_POINT", "DN_SITE_ID", "LANE_BLOCKAGE",
			"LAST_MOD_DATE", "LINK_IR_ID", "LOC_CODE", "LOC_DETAIL", "LOC_TYPE", "ROAD_NAME", "TIME_OF_REMOVAL",
			"TYPE", "START_DATE", "UP_NODE_ID", "UP_POINT", "UP_SITE_ID", "TYPE_DETAIL", "VERI_STATE", "USER_ID",
			"DISPLAY_IR_ID", "NB_OF_VEH", "DANGER_TYPE" };

	public static String[] columnNamesIR = { "IR_ID", "Q_END_POINT as CONGT_END_POINT", "CONGT_END_TIME",
			"CONGT_START_TIME", "CONGT_STATUS", "END_TIME as END_DATE", "DIR", "DN_NODE_ID", "DN_POINT",
			"DN_NODE_SITE_ID as DN_SITE_ID", "LANE_BLOCKAGE", "CURRENT_DATE as LAST_MOD_DATE", "CAUSE as LINK_IR_ID",
			"LOC_CODE", "LOC_DETAIL", "LOC_TYPE", "ROAD_NAME", "null as TIME_OF_REMOVAL", "\"TYPE\"",
			"START_TIME as START_DATE", "UP_NODE_ID", "UP_POINT", "UP_NODE_SITE_ID as UP_SITE_ID", "0 as TYPE_DETAIL",
			"VERI_STATE", "'TEST' as USER_ID" };

	protected TestTEMEvent(final IlrDbDataSource dataSource, final ResultSet result, final boolean withRefSetting)
			throws SQLException {
		super(dataSource);
		if (withRefSetting) {
			setReference(formatReference(result.getInt("IR_ID")));
		}
		this.congtEndPoint = result.getFloat("CONGT_END_POINT");
		this.flagCongtEndPointNull = result.wasNull();
		this.congtEndTime = result.getTimestamp("CONGT_END_TIME");
		this.congtStartTime = result.getTimestamp("CONGT_START_TIME");
		this.congtStatus = result.getInt("CONGT_STATUS");
		this.endDate = result.getTimestamp("END_DATE");
		this.dir = result.getInt("DIR");
		this.flagDirNull = result.wasNull();
		this.dnNodeID = result.getInt("DN_NODE_ID");
		this.flagDnNodeIDNull = result.wasNull();
		this.dnPoint = result.getFloat("DN_POINT");
		this.flagDnPointNull = result.wasNull();
		this.dnSiteID = result.getInt("DN_SITE_ID");
		this.flagDnSiteIDNull = result.wasNull();
		this.laneBlockage = result.getString("LANE_BLOCKAGE");
		this.lastModDate = result.getTimestamp("LAST_MOD_DATE");
		final Date today = new Date();
		this.lastModDate = new Timestamp(today.getTime());
		this.linkIRID = result.getInt("LINK_IR_ID");
		this.flagLinkIRIDNull = result.wasNull();
		this.locCode = result.getInt("LOC_CODE");
		this.locDetail = result.getString("LOC_DETAIL");
		this.locType = result.getInt("LOC_TYPE");
		this.roadName = result.getString("ROAD_NAME");
		this.timeOfRemoval = result.getTimestamp("TIME_OF_REMOVAL");
		this.type = result.getInt("TYPE");
		this.startDate = result.getTimestamp("START_DATE");
		this.upNodeID = result.getInt("UP_NODE_ID");
		this.flagUpNodeIDNull = result.wasNull();
		this.upPoint = result.getFloat("UP_POINT");
		this.flagUpPointNull = result.wasNull();
		this.upSiteID = result.getInt("UP_SITE_ID");
		this.flagUpSiteIDNull = result.wasNull();
		this.typeDetail = result.getInt("TYPE_DETAIL");
		this.flagTypeDetailNull = result.wasNull();
		if (this.flagTypeDetailNull) {
			this.typeDetail = 7;
		}
		this.veriState = result.getInt("VERI_STATE");
		this.userID = result.getString("USER_ID");
		this.displayIrId = result.getInt("DISPLAY_IR_ID");
		this.setNbOfVeh(result.getInt("NB_OF_VEH"));
		this.setDangerType(result.getInt("DANGER_TYPE"));
	}

	public TestTEMEvent(final IlrDbDataSource dataSource, final ResultSet result) throws SQLException {
		super(dataSource);
		setReference(formatReference(result.getInt("IR_ID")));
		this.type = result.getInt("TYPE");
	}

	public TestTEMEvent(final IlrDbDataSource dataSource, final int IRID, final float congtEndPoint,
			final Timestamp congtEndTime, final Timestamp congtStartTime, final int congtStatus,
			final Timestamp endDate, final int dir, final int dnNodeID, final float dnPoint, final int dnSiteID,
			final String laneBlockage, final Timestamp lastModDate, final int linkIRID, final int locCode,
			final String locDetail, final int locType, final String roadName, final Timestamp timeOfRemoval,
			final int type, final Timestamp startDate, final int upNodeID, final float upPoint, final int upSiteID,
			final int typeDetail, final int veriState, final String userID, final int displayIrId, final int nbOfVeh)
			throws SQLException {
		super(dataSource);
		if (roadName == null) {
			throw new SQLException("The roadName value must be different from null");
		}
		if (startDate == null) {
			throw new SQLException("The startDate value must be different from null");
		}
		setReference(formatReference(IRID));
		this.congtEndPoint = congtEndPoint;
		this.congtEndTime = congtEndTime;
		this.congtStartTime = congtStartTime;
		this.congtStatus = congtStatus;
		this.endDate = endDate;
		this.dir = dir;
		this.dnNodeID = dnNodeID;
		this.dnPoint = dnPoint;
		this.dnSiteID = dnSiteID;
		this.laneBlockage = laneBlockage;
		this.lastModDate = lastModDate;
		this.linkIRID = linkIRID;
		this.locCode = locCode;
		this.locDetail = locDetail;
		this.locType = locType;
		this.roadName = roadName;
		this.timeOfRemoval = timeOfRemoval;
		this.type = type;
		this.startDate = startDate;
		this.upNodeID = upNodeID;
		this.upPoint = upPoint;
		this.upSiteID = upSiteID;
		this.typeDetail = typeDetail;
		this.veriState = veriState;
		this.displayIrId = displayIrId;
		// this.userID = userID;
	}

	public final void setCongtEndPoint(final float newValue) throws SQLException {
		this.congtEndPoint = newValue;
		this.flagCongtEndPointNull = false;
		notifyUpdate(1, true, true);
	}

	public final void setCongtEndPointNull() throws SQLException {
		this.congtEndPoint = 0.0F;
		this.flagCongtEndPointNull = true;
		notifyUpdate(1, true, true);
	}

	public final void setCongtEndTime(final Timestamp newValue) throws SQLException {
		this.congtEndTime = newValue;
		notifyUpdate(2, true, true);
	}

	public final void setCongtEndTimeNull() throws SQLException {
		this.congtEndTime = null;
		notifyUpdate(2, true, true);
	}

	public final void setCongtStartTime(final Timestamp newValue) throws SQLException {
		this.congtStartTime = newValue;
		notifyUpdate(3, true, true);
	}

	public final void setCongtStartTimeNull() throws SQLException {
		this.congtStartTime = null;
		notifyUpdate(3, true, true);
	}

	public final void setCongtStatus(final int newValue) throws SQLException {
		this.congtStatus = newValue;
		notifyUpdate(4, true, true);
	}

	public final void setEndDate(final Timestamp newValue) throws SQLException {
		this.endDate = newValue;
		notifyUpdate(5, true, true);
	}

	public final void setEndDateNull() throws SQLException {
		this.endDate = null;
		notifyUpdate(5, true, true);
	}

	public final void setDir(final int newValue) throws SQLException {
		this.dir = newValue;
		this.flagDirNull = false;
		notifyUpdate(6, true, true);
	}

	public final void setDirNull() throws SQLException {
		this.dir = 0;
		this.flagDirNull = true;
		notifyUpdate(6, true, true);
	}

	public final void setDnNodeID(final int newValue) throws SQLException {
		this.dnNodeID = newValue;
		this.flagDnNodeIDNull = false;
		notifyUpdate(7, true, true);
	}

	public final void setDnNodeIDNull() throws SQLException {
		this.dnNodeID = 0;
		this.flagDnNodeIDNull = true;
		notifyUpdate(7, true, true);
	}

	public final void setDnPoint(final float newValue) throws SQLException {
		this.dnPoint = newValue;
		this.flagDnPointNull = false;
		notifyUpdate(8, true, true);
	}

	public final void setDnPointNull() throws SQLException {
		this.dnPoint = 0.0F;
		this.flagDnPointNull = true;
		notifyUpdate(8, true, true);
	}

	public final void setDnSiteID(final int newValue) throws SQLException {
		this.dnSiteID = newValue;
		this.flagDnSiteIDNull = false;
		notifyUpdate(9, true, true);
	}

	public final void setDnSiteIDNull() throws SQLException {
		this.dnSiteID = 0;
		this.flagDnSiteIDNull = true;
		notifyUpdate(9, true, true);
	}

	public final void setLaneBlockage(final String newValue) throws SQLException {
		this.laneBlockage = newValue;
		notifyUpdate(10, true, true);
	}

	public final void setLaneBlockageNull() throws SQLException {
		this.laneBlockage = null;
		notifyUpdate(10, true, true);
	}

	public final void setLastModDate(final Timestamp newValue) throws SQLException {
		this.lastModDate = newValue;
		notifyUpdate(11, true, true);
	}

	public final void setLastModDateNull() throws SQLException {
		this.lastModDate = null;
		notifyUpdate(11, true, true);
	}

	public final void setLinkIRID(final int newValue) throws SQLException {
		this.linkIRID = newValue;
		this.flagLinkIRIDNull = false;
		notifyUpdate(12, true, true);
	}

	public final void setLinkIRIDNull() throws SQLException {
		this.linkIRID = 0;
		this.flagLinkIRIDNull = true;
		notifyUpdate(12, true, true);
	}

	public final void setLocCode(final int newValue) throws SQLException {
		this.locCode = newValue;
		notifyUpdate(13, true, true);
	}

	public final void setLocDetail(final String newValue) throws SQLException {
		this.locDetail = newValue;
		notifyUpdate(14, true, true);
	}

	public final void setLocDetailNull() throws SQLException {
		this.locDetail = null;
		notifyUpdate(14, true, true);
	}

	public final void setLocType(final int newValue) throws SQLException {
		this.locType = newValue;
		notifyUpdate(15, true, true);
	}

	public final void setRoadName(final String newValue) throws SQLException {
		if (newValue == null) {
			throw new SQLException("The parameter value must be different from null");
		}
		this.roadName = newValue;
		notifyUpdate(16, true, true);
	}

	public final void setTimeOfRemoval(final Timestamp newValue) throws SQLException {
		this.timeOfRemoval = newValue;
		notifyUpdate(17, true, true);
	}

	public final void setTimeOfRemovalNull() throws SQLException {
		this.timeOfRemoval = null;
		notifyUpdate(17, true, true);
	}

	public final void setType(final int newValue) throws SQLException {
		this.type = newValue;
		notifyUpdate(18, true, true);
	}

	public final void setStartDate(final Timestamp newValue) throws SQLException {
		if (newValue == null) {
			throw new SQLException("The parameter value must be different from null");
		}
		this.startDate = newValue;
		notifyUpdate(19, true, true);
	}

	public final void setUpNodeID(final int newValue) throws SQLException {
		this.upNodeID = newValue;
		this.flagUpNodeIDNull = false;
		notifyUpdate(20, true, true);
	}

	public final void setUpNodeIDNull() throws SQLException {
		this.upNodeID = 0;
		this.flagUpNodeIDNull = true;
		notifyUpdate(20, true, true);
	}

	public final void setUpPoint(final float newValue) throws SQLException {
		this.upPoint = newValue;
		this.flagUpPointNull = false;
		notifyUpdate(21, true, true);
	}

	public final void setUpPointNull() throws SQLException {
		this.upPoint = 0.0F;
		this.flagUpPointNull = true;
		notifyUpdate(21, true, true);
	}

	public final void setUpSiteID(final int newValue) throws SQLException {
		this.upSiteID = newValue;
		this.flagUpSiteIDNull = false;
		notifyUpdate(22, true, true);
	}

	public final void setUpSiteIDNull() throws SQLException {
		this.upSiteID = 0;
		this.flagUpSiteIDNull = true;
		notifyUpdate(22, true, true);
	}

	public final void setTypeDetail(final int newValue) throws SQLException {
		this.typeDetail = newValue;
		this.flagTypeDetailNull = false;
		notifyUpdate(23, true, true);
	}

	public final void setTypeDetailNull() throws SQLException {
		this.typeDetail = 0;
		this.flagTypeDetailNull = true;
		notifyUpdate(23, true, true);
	}

	public final void setVeriState(final int newValue) throws SQLException {
		this.veriState = newValue;
		notifyUpdate(24, true, true);
	}

	public final void setUserID(final String newValue) throws SQLException {
		this.userID = newValue;
		notifyUpdate(25, true, true);
	}

	public final void setUserIDNull() throws SQLException {
		this.userID = null;
		notifyUpdate(25, true, true);
	}

	public final void setDisplayIrId(final int newValue) throws SQLException {
		this.displayIrId = newValue;
		notifyUpdate(26, true, true);
	}

	protected void set(final IlrDbObject object) {
		final TestTEMEvent obj2 = (TestTEMEvent) object;
		this.congtEndPoint = obj2.congtEndPoint;
		this.flagCongtEndPointNull = obj2.flagCongtEndPointNull;
		setModification(1);
		this.congtEndTime = obj2.congtEndTime;
		setModification(2);
		this.congtStartTime = obj2.congtStartTime;
		setModification(3);
		this.congtStatus = obj2.congtStatus;
		setModification(4);
		this.endDate = obj2.endDate;
		setModification(5);
		this.dir = obj2.dir;
		this.flagDirNull = obj2.flagDirNull;
		setModification(6);
		this.dnNodeID = obj2.dnNodeID;
		this.flagDnNodeIDNull = obj2.flagDnNodeIDNull;
		setModification(7);
		this.dnPoint = obj2.dnPoint;
		this.flagDnPointNull = obj2.flagDnPointNull;
		setModification(8);
		this.dnSiteID = obj2.dnSiteID;
		this.flagDnSiteIDNull = obj2.flagDnSiteIDNull;
		setModification(9);
		this.laneBlockage = obj2.laneBlockage;
		setModification(10);
		this.lastModDate = obj2.lastModDate;
		setModification(11);
		this.linkIRID = obj2.linkIRID;
		this.flagLinkIRIDNull = obj2.flagLinkIRIDNull;
		setModification(12);
		this.locCode = obj2.locCode;
		setModification(13);
		this.locDetail = obj2.locDetail;
		setModification(14);
		this.locType = obj2.locType;
		setModification(15);
		this.roadName = obj2.roadName;
		setModification(16);
		this.timeOfRemoval = obj2.timeOfRemoval;
		setModification(17);
		this.type = obj2.type;
		setModification(18);
		this.startDate = obj2.startDate;
		setModification(19);
		this.upNodeID = obj2.upNodeID;
		this.flagUpNodeIDNull = obj2.flagUpNodeIDNull;
		setModification(20);
		this.upPoint = obj2.upPoint;
		this.flagUpPointNull = obj2.flagUpPointNull;
		setModification(21);
		this.upSiteID = obj2.upSiteID;
		this.flagUpSiteIDNull = obj2.flagUpSiteIDNull;
		setModification(22);
		this.typeDetail = obj2.typeDetail;
		this.flagTypeDetailNull = obj2.flagTypeDetailNull;
		setModification(23);
		this.veriState = obj2.veriState;
		setModification(24);
		this.userID = obj2.userID;
		setModification(25);
		this.displayIrId = obj2.displayIrId;
		setModification(26);
	}

	public final float getCongtEndPoint() {
		return this.congtEndPoint;
	}

	public final boolean isCongtEndPointNull() {
		return this.flagCongtEndPointNull;
	}

	public final Timestamp getCongtEndTime() {
		return this.congtEndTime;
	}

	public final boolean isCongtEndTimeNull() {
		return (getCongtEndTime() == null);
	}

	public final Timestamp getCongtStartTime() {
		return this.congtStartTime;
	}

	public final boolean isCongtStartTimeNull() {
		return (getCongtStartTime() == null);
	}

	public final int getCongtStatus() {
		return this.congtStatus;
	}

	public final Timestamp getEndDate() {
		return this.endDate;
	}

	public final boolean isEndDateNull() {
		return (getEndDate() == null);
	}

	public final int getDir() {
		return this.dir;
	}

	public final boolean isDirNull() {
		return this.flagDirNull;
	}

	public final int getDnNodeID() {
		return this.dnNodeID;
	}

	public final boolean isDnNodeIDNull() {
		return this.flagDnNodeIDNull;
	}

	public final float getDnPoint() {
		return this.dnPoint;
	}

	public final boolean isDnPointNull() {
		return this.flagDnPointNull;
	}

	public final int getDnSiteID() {
		return this.dnSiteID;
	}

	public final boolean isDnSiteIDNull() {
		return this.flagDnSiteIDNull;
	}

	public final String getLaneBlockage() {
		return this.laneBlockage;
	}

	public final boolean isLaneBlockageNull() {
		return (getLaneBlockage() == null);
	}

	public final Timestamp getLastModDate() {
		return this.lastModDate;
	}

	public final boolean isLastModDateNull() {
		return (getLastModDate() == null);
	}

	public final int getLinkIRID() {
		return this.linkIRID;
	}

	public final boolean isLinkIRIDNull() {
		return this.flagLinkIRIDNull;
	}

	public final int getLocCode() {
		return this.locCode;
	}

	public final String getLocDetail() {
		return this.locDetail;
	}

	public final boolean isLocDetailNull() {
		return (getLocDetail() == null);
	}

	public final int getLocType() {
		return this.locType;
	}

	public final String getRoadName() {
		return this.roadName;
	}

	public final Timestamp getTimeOfRemoval() {
		return this.timeOfRemoval;
	}

	public final boolean isTimeOfRemovalNull() {
		return (getTimeOfRemoval() == null);
	}

	public final int getType() {
		return this.type;
	}

	public final Timestamp getStartDate() {
		return this.startDate;
	}

	public final int getUpNodeID() {
		return this.upNodeID;
	}

	public final boolean isUpNodeIDNull() {
		return this.flagUpNodeIDNull;
	}

	public final float getUpPoint() {
		return this.upPoint;
	}

	public final boolean isUpPointNull() {
		return this.flagUpPointNull;
	}

	public final int getUpSiteID() {
		return this.upSiteID;
	}

	public final boolean isUpSiteIDNull() {
		return this.flagUpSiteIDNull;
	}

	public final int getTypeDetail() {
		return this.typeDetail;
	}

	public final boolean isTypeDetailNull() {
		return this.flagTypeDetailNull;
	}

	public final int getVeriState() {
		return this.veriState;
	}

	public final String getUserID() {
		return this.userID;
	}

	public final boolean isUserIDNull() {
		return (getUserID() == null);
	}

	public final int getIRID() {
		final Object key = getReference().getKeys()[0];
		return ((Number) key).intValue();
	}

	public static Vector loadObjects(final IlrDbDataSource dataSource, final TestTEMEventSelection selection,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		tableName = TEMPpty.testIRTableName;
		try {
			LOG.trace("=== Loading data from : " + tableName);
			String query = "";

			if (tableName.equals("DBO.IR")) {
				query = IlrDbObject
						.formatSelectQuery(tableName, columnNamesIR, selection, !dataSource.isColumnQuoted());
			} else {
				query = IlrDbObject.formatSelectQuery(tableName, columnNames, selection, dataSource.isColumnQuoted());
			}
			LOG.trace("Loading Event with: "+ query);
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final TestTEMEvent instance = new TestTEMEvent(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("Error in Loading data " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Error in closing result set and statement " + e.getMessage(), e);
			}

		}

		return loadedObjects;
	}

	public static TestTEMEvent loadObjects(final IlrDbDataSource dataSource, final TestTEMEventSelection selection,
			final boolean withContextNotif, final int IRID) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			LOG.error("*** Loading data from : " + tableName);
			String query = "";

			if (tableName.equals("DBO.IR")) {
				query = String
						.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(tableName, columnNamesIR, selection,
								!dataSource.isColumnQuoted())).append(" Where \"IR_ID\"='").append(IRID).append("'"));
			} else {
				query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(tableName, columnNames,
						selection, dataSource.isColumnQuoted())).append(" Where \"IR_ID\"='").append(IRID).append("'"));
			}

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final TestTEMEvent instance = new TestTEMEvent(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("Error in Loading data " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Error in closing result set and statement " + e.getMessage(), e);
			}

		}

		return ((TestTEMEvent) loadedObjects.elementAt(0));
	}

	public static Vector synchronizeObjects(final IlrDbDataSource dataSource, final TestTEMEventSelection selection,
			final boolean withContextNotif) throws SQLException {
		final Vector oldObjects = dataSource.getObjects("TestCase");
		final Vector loadedObjects = loadObjects(dataSource, selection, withContextNotif);

		for (int i = 0; i < oldObjects.size(); ++i) {
			final IlrDbObject object = (IlrDbObject) oldObjects.elementAt(i);
			if (!(loadedObjects.contains(object))) {
				object.notifyDeletion(false, withContextNotif);
			}
		}
		return loadedObjects;
	}

	public static TestTEMEvent insertObject(final IlrDbDataSource dataSource, final boolean withContextNotif,
			final int IRID, final float congtEndPoint, final Timestamp congtEndTime, final Timestamp congtStartTime,
			final int congtStatus, final Timestamp endDate, final int dir, final int dnNodeID, final float dnPoint,
			final int dnSiteID, final String laneBlockage, final Timestamp lastModDate, final int linkIRID,
			final int locCode, final String locDetail, final int locType, final String roadName,
			final Timestamp timeOfRemoval, final int type, final Timestamp startDate, final int upNodeID,
			final float upPoint, final int upSiteID, final int typeDetail, final int veriState, final String userID,
			final int displayIrId, final int nbOfVeh) throws SQLException {
		final TestTEMEvent instance = new TestTEMEvent(dataSource, IRID, congtEndPoint, congtEndTime, congtStartTime,
				congtStatus, endDate, dir, dnNodeID, dnPoint, dnSiteID, laneBlockage, lastModDate, linkIRID, locCode,
				locDetail, locType, roadName, timeOfRemoval, type, startDate, upNodeID, upPoint, upSiteID, typeDetail,
				veriState, userID, displayIrId, nbOfVeh);

		instance.notifyCreation(true, withContextNotif);
		return instance;
	}

	public void deleteObject(final boolean withDBNotification) throws SQLException {
		notifyDeletion(withDBNotification, true);
	}

	public static void deleteObjects(final IlrDbDataSource dataSource, final TestTEMEventSelection selection,
			final boolean withDBNotification) throws SQLException {
		final String sqlQuery = IlrDbObject.formatSelectQuery(tableName, keyColumnNames, selection, dataSource
				.isColumnQuoted());

		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		while (ite.hasMoreElements()) {
			final TestTEMEvent instance = getObject(dataSource, (IlrDbReference) ite.nextElement());

			if (instance != null) {
				instance.deleteObject(withDBNotification);
			}

		}
	}

	public static TestTEMEvent getObject(final IlrDbDataSource dataSource, final IlrDbReference reference)
			throws SQLException {
		return ((TestTEMEvent) dataSource.getObject(reference));
	}

	public static Vector getObjects(final IlrDbDataSource dataSource, final TestTEMEventSelection selection)
			throws SQLException {
		final Vector objects = new Vector();
		final String sqlQuery = IlrDbObject.formatSelectQuery(tableName, keyColumnNames, selection, dataSource
				.isColumnQuoted());

		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		while (ite.hasMoreElements()) {
			final Object instance = getObject(dataSource, (IlrDbReference) ite.nextElement());

			if (instance != null) {
				;
			}
			objects.addElement(instance);
		}

		return objects;
	}

	public static IlrDbReference formatReference(final int IRID) {
		final Object[] keys = { new Integer(IRID) };

		return new IlrDbReference(keys, TestTEMEvent.class);
	}

	public static Vector readReferences(final IlrDbDataSource dataSource, final String sqlQuery,
			final String[] keyColumnNames) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector references = new Vector();
		try {
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(sqlQuery);
			while (result.next()) {
				references.addElement(formatReference(result.getInt("IR_ID")));
			}
		} catch (final Exception e) {
			LOG.error("Error in readReferences " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Error in closing result set and statement " + e.getMessage(), e);
			}

		}

		return references;
	}

	public String getUpdateQuery() throws SQLException {
		final TestTEMEventSelection newValues = new TestTEMEventSelection();
		if (this.isModified(1)) {
			if (isCongtEndPointNull()) {
				newValues.setCongtEndPointNull();
			} else {
				newValues.setCongtEndPoint(getCongtEndPoint());
			}
		}
		if (this.isModified(2)) {
			newValues.setCongtEndTime(getCongtEndTime());
		}
		if (this.isModified(3)) {
			newValues.setCongtStartTime(getCongtStartTime());
		}
		if (this.isModified(4)) {
			newValues.setCongtStatus(getCongtStatus());
		}
		if (this.isModified(5)) {
			newValues.setEndDate(getEndDate());
		}
		if (this.isModified(6)) {
			if (isDirNull()) {
				newValues.setDirNull();
			} else {
				newValues.setDir(getDir());
			}
		}
		if (this.isModified(7)) {
			if (isDnNodeIDNull()) {
				newValues.setDnNodeIDNull();
			} else {
				newValues.setDnNodeID(getDnNodeID());
			}
		}
		if (this.isModified(8)) {
			if (isDnPointNull()) {
				newValues.setDnPointNull();
			} else {
				newValues.setDnPoint(getDnPoint());
			}
		}
		if (this.isModified(9)) {
			if (isDnSiteIDNull()) {
				newValues.setDnSiteIDNull();
			} else {
				newValues.setDnSiteID(getDnSiteID());
			}
		}
		if (this.isModified(10)) {
			newValues.setLaneBlockage(getLaneBlockage());
		}
		if (this.isModified(11)) {
			newValues.setLastModDate(getLastModDate());
		}
		if (this.isModified(12)) {
			if (isLinkIRIDNull()) {
				newValues.setLinkIRIDNull();
			} else {
				newValues.setLinkIRID(getLinkIRID());
			}
		}
		if (this.isModified(13)) {
			newValues.setLocCode(getLocCode());
		}
		if (this.isModified(14)) {
			newValues.setLocDetail(getLocDetail());
		}
		if (this.isModified(15)) {
			newValues.setLocType(getLocType());
		}
		if (this.isModified(16)) {
			newValues.setRoadName(getRoadName());
		}
		if (this.isModified(17)) {
			newValues.setTimeOfRemoval(getTimeOfRemoval());
		}
		if (this.isModified(18)) {
			newValues.setType(getType());
		}
		if (this.isModified(19)) {
			newValues.setStartDate(getStartDate());
		}
		if (this.isModified(20)) {
			if (isUpNodeIDNull()) {
				newValues.setUpNodeIDNull();
			} else {
				newValues.setUpNodeID(getUpNodeID());
			}
		}
		if (this.isModified(21)) {
			if (isUpPointNull()) {
				newValues.setUpPointNull();
			} else {
				newValues.setUpPoint(getUpPoint());
			}
		}
		if (this.isModified(22)) {
			if (isUpSiteIDNull()) {
				newValues.setUpSiteIDNull();
			} else {
				newValues.setUpSiteID(getUpSiteID());
			}
		}
		if (this.isModified(23)) {
			if (isTypeDetailNull()) {
				newValues.setTypeDetailNull();
			} else {
				newValues.setTypeDetail(getTypeDetail());
			}
		}
		if (this.isModified(24)) {
			newValues.setVeriState(getVeriState());
		}
		if (this.isModified(25)) {
			newValues.setUserID(getUserID());
		}
		final TestTEMEventSelection whereClause = new TestTEMEventSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatUpdateQuery(tableName, newValues, whereClause);
	}

	public String getDeleteQuery() throws SQLException {
		final TestTEMEventSelection whereClause = new TestTEMEventSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatDeleteQuery(tableName, whereClause);
	}

	public String getInsertQuery() throws SQLException {
		final TestTEMEventSelection attribValues = new TestTEMEventSelection();
		attribValues.setReference(getReference());
		if (isCongtEndPointNull()) {
			attribValues.setCongtEndPointNull();
		} else {
			attribValues.setCongtEndPoint(getCongtEndPoint());
		}
		attribValues.setCongtEndTime(getCongtEndTime());
		attribValues.setCongtStartTime(getCongtStartTime());
		attribValues.setCongtStatus(getCongtStatus());
		attribValues.setEndDate(getEndDate());
		if (isDirNull()) {
			attribValues.setDirNull();
		} else {
			attribValues.setDir(getDir());
		}
		if (isDnNodeIDNull()) {
			attribValues.setDnNodeIDNull();
		} else {
			attribValues.setDnNodeID(getDnNodeID());
		}
		if (isDnPointNull()) {
			attribValues.setDnPointNull();
		} else {
			attribValues.setDnPoint(getDnPoint());
		}
		if (isDnSiteIDNull()) {
			attribValues.setDnSiteIDNull();
		} else {
			attribValues.setDnSiteID(getDnSiteID());
		}
		attribValues.setLaneBlockage(getLaneBlockage());
		attribValues.setLastModDate(getLastModDate());
		if (isLinkIRIDNull()) {
			attribValues.setLinkIRIDNull();
		} else {
			attribValues.setLinkIRID(getLinkIRID());
		}
		attribValues.setLocCode(getLocCode());
		attribValues.setLocDetail(getLocDetail());
		attribValues.setLocType(getLocType());
		attribValues.setRoadName(getRoadName());
		attribValues.setTimeOfRemoval(getTimeOfRemoval());
		attribValues.setType(getType());
		attribValues.setStartDate(getStartDate());
		if (isUpNodeIDNull()) {
			attribValues.setUpNodeIDNull();
		} else {
			attribValues.setUpNodeID(getUpNodeID());
		}
		if (isUpPointNull()) {
			attribValues.setUpPointNull();
		} else {
			attribValues.setUpPoint(getUpPoint());
		}
		if (isUpSiteIDNull()) {
			attribValues.setUpSiteIDNull();
		} else {
			attribValues.setUpSiteID(getUpSiteID());
		}
		if (isTypeDetailNull()) {
			attribValues.setTypeDetailNull();
		} else {
			attribValues.setTypeDetail(getTypeDetail());
		}
		attribValues.setVeriState(getVeriState());
		attribValues.setUserID(getUserID());
		return IlrDbObject.formatInsertQuery(tableName, attribValues);
	}

	public String toString() {
		final StringBuffer str = new StringBuffer();
		str.append(super.toString()).append(" ( ");
		Object value = null;
		str.append("IRID").append('=').append(getIRID());
		str.append(" , ");
		str.append("congtEndPoint").append('=').append(getCongtEndPoint());
		str.append(" , ");
		value = getCongtEndTime();
		str.append("congtEndTime").append('=').append((value == null) ? "null" : value);

		str.append(" , ");
		value = getCongtStartTime();
		str.append("congtStartTime").append('=').append((value == null) ? "null" : value);

		str.append(" , ").append("congtStatus").append('=').append(getCongtStatus());
		str.append(" , ");
		value = getEndDate();
		str.append("endDate").append('=').append((value == null) ? "null" : value);
		str.append(" , ").append("dir").append('=').append(getDir());
		str.append(" , ").append("dnNodeID").append('=').append(getDnNodeID());
		str.append(" , ").append("dnPoint").append('=').append(getDnPoint());
		str.append(" , ").append("dnSiteID").append('=').append(getDnSiteID());
		str.append(" , ");
		value = getLaneBlockage();
		str.append("laneBlockage").append('=').append((value == null) ? "null" : value);

		str.append(" , ");
		value = getLastModDate();
		str.append("lastModDate").append('=').append((value == null) ? "null" : value);

		str.append(" , ").append("linkIRID").append("=").append(getLinkIRID());
		str.append(" , ").append("locCode").append("=").append(getLocCode());
		str.append(" , ");
		value = getLocDetail();
		str.append("locDetail").append("=").append((value == null) ? "null" : value);
		str.append(" , ").append("locType").append("=").append(getLocType());
		str.append(" , ");
		value = getRoadName();
		str.append("roadName").append("=").append((value == null) ? "null" : value);
		str.append(" , ");
		value = getTimeOfRemoval();
		str.append("timeOfRemoval").append("=").append((value == null) ? "null" : value);

		str.append(" , ").append("type").append("=").append(getType());
		str.append(" , ");
		value = getStartDate();
		str.append("startDate").append("=").append((value == null) ? "null" : value);
		str.append(" , ").append("upNodeID").append("=").append(getUpNodeID());
		str.append(" , ").append("upPoint").append("=").append(getUpPoint());
		str.append(" , ").append("upSiteID").append("=").append(getUpSiteID());
		str.append(" , ").append("typeDetail").append("=").append(getTypeDetail());
		str.append(" , ").append("veriState").append("=").append(getVeriState());
		str.append(" , ");
		value = getUserID();
		str.append("userID").append("=").append((value == null) ? "null" : value);
		str.append(" ) ");
		return str.toString();
	}

	public boolean equals(final Object object) {
		if (object instanceof TestTEMEvent) {
			final TestTEMEvent obj2 = (TestTEMEvent) object;
			return ((super.equals(obj2)) && ((((isCongtEndPointNull()) && (obj2.isCongtEndPointNull())) || ((getCongtEndPoint() == obj2
					.getCongtEndPoint()) && ((((isCongtEndTimeNull()) && (obj2.isCongtEndTimeNull())) || ((getCongtEndTime()
					.equals(obj2.getCongtEndTime())) && ((((isCongtStartTimeNull()) && (obj2.isCongtStartTimeNull())) || ((getCongtStartTime()
					.equals(obj2.getCongtStartTime()))
					&& (getCongtStatus() == obj2.getCongtStatus()) && ((((isEndDateNull()) && (obj2.isEndDateNull())) || ((getEndDate()
					.equals(obj2.getEndDate())) && ((((isDirNull()) && (obj2.isDirNull())) || ((getDir() == obj2
					.getDir()) && ((((isDnNodeIDNull()) && (obj2.isDnNodeIDNull())) || ((getDnNodeID() == obj2
					.getDnNodeID()) && ((((isDnPointNull()) && (obj2.isDnPointNull())) || ((getDnPoint() == obj2
					.getDnPoint()) && ((((isDnSiteIDNull()) && (obj2.isDnSiteIDNull())) || ((getDnSiteID() == obj2
					.getDnSiteID()) && ((((isLaneBlockageNull()) && (obj2.isLaneBlockageNull())) || ((getLaneBlockage()
					.equals(obj2.getLaneBlockage())) && ((((isLastModDateNull()) && (obj2.isLastModDateNull())) || ((getLastModDate()
					.equals(obj2.getLastModDate())) && ((((isLinkIRIDNull()) && (obj2.isLinkIRIDNull())) || ((getLinkIRID() == obj2
					.getLinkIRID())
					&& (getLocCode() == obj2.getLocCode()) && ((((isLocDetailNull()) && (obj2.isLocDetailNull())) || ((getLocDetail()
					.equals(obj2.getLocDetail()))
					&& (getLocType() == obj2.getLocType()) && (getRoadName().equals(obj2.getRoadName())) && ((((isTimeOfRemovalNull()) && (obj2
					.isTimeOfRemovalNull())) || ((getTimeOfRemoval().equals(obj2.getTimeOfRemoval()))
					&& (getType() == obj2.getType()) && (getStartDate().equals(obj2.getStartDate())) && ((((isUpNodeIDNull()) && (obj2
					.isUpNodeIDNull())) || ((getUpNodeID() == obj2.getUpNodeID()) && ((((isUpPointNull()) && (obj2
					.isUpPointNull())) || ((getUpPoint() == obj2.getUpPoint()) && ((((isUpSiteIDNull()) && (obj2
					.isUpSiteIDNull())) || ((getUpSiteID() == obj2.getUpSiteID()) && ((((isTypeDetailNull()) && (obj2
					.isTypeDetailNull())) || ((getTypeDetail() == obj2.getTypeDetail())
					&& (getVeriState() == obj2.getVeriState()) && ((((isUserIDNull()) && (obj2.isUserIDNull())) || (getUserID()
					.equals(obj2.getUserID()))))))))))))))))))))))))))))))))))))))))))))))))))))))));
		}

		return false;
	}

	public void resetRelations() throws SQLException {
	}

	public TEMEvent getTEMEvent() throws TEMException {
		long congtEndTime;
		long congtStartTime;
		long endDate;
		String locDetail;
		long timeOfRemoval;
		long startDate;
		final int irId = getIRID();
		final float congtEndPoint = this.congtEndPoint;

		if (this.congtEndTime == null) {
			congtEndTime = 0;
		} else {
			congtEndTime = this.congtEndTime.getTime();
			LOG.debug("Congt end time is (long format) : " + congtEndTime);

			// TODO: get the long default value properly (and not hardcoded)
			// 1800000 is the long default value for defult timestamp on windows
			// 660000 is the default value on AIX
			if (congtEndTime == 1800000 || congtEndTime == 660000) {
				congtEndTime = 0;
			}
		}

		if (this.congtStartTime == null) {
			congtStartTime = 0;
		} else {
			congtStartTime = this.congtStartTime.getTime();
		}

		final int congtStatus_ = this.congtStatus;

		if (this.endDate == null) {
			endDate = 0;
		} else {
			endDate = this.endDate.getTime();
		}

		final int direct = this.dir;
		final int dnNodId = this.dnNodeID;
		final float dnPt = this.dnPoint;
		final int dnSiteId = this.dnSiteID;
		final String laneBlk = this.laneBlockage;

		final int linkIRID_ = this.linkIRID;
		final int locCode_ = this.locCode;

		if (isLocDetailNull()) {
			locDetail = "null";
		} else {
			locDetail = this.locDetail;
		}

		final int locType_ = this.locType;
		final String roadName_ = this.roadName;

		if (this.timeOfRemoval == null) {
			timeOfRemoval = 0;
		} else {
			timeOfRemoval = this.timeOfRemoval.getTime();
		}

		final int type_ = this.type;

		if (this.startDate == null) {
			startDate = 0;
		} else {
			startDate = this.startDate.getTime();
		}

		final int upNodD = this.upNodeID;
		final float upPt = this.upPoint;
		final int upSiteId = this.upSiteID;
		final int typeDtail = this.typeDetail;
		final int veriSta = this.veriState;
		final int displayLinkIrId = this.displayIrId;
		final int nbOfVehicle = this.nbOfVeh;
		final int dangerType = this.dangerType;

		final TEMEvent event = new TEMEvent(irId, type_, startDate, endDate, direct, roadName_, upPt, dnPt, upNodD,
				dnNodId, upSiteId, dnSiteId, locType_, locCode_, locDetail, veriSta, laneBlk, congtStatus_,
				congtStartTime, congtEndTime, congtEndPoint, timeOfRemoval, linkIRID_, typeDtail, displayLinkIrId,
				nbOfVehicle);
		event.setDangerType(dangerType);

		return event;
	}

	public int getDisplayIrId() {
		return displayIrId;
	}

	public void setNbOfVeh(int nbOfVeh) {
		this.nbOfVeh = nbOfVeh;
	}

	public int getNbOfVeh() {
		return nbOfVeh;
	}
	
	public void setDangerType (int dangerType) {
		this.dangerType = dangerType;
	}
	
	public int getDangerType () {
		return this.dangerType;
	}
}