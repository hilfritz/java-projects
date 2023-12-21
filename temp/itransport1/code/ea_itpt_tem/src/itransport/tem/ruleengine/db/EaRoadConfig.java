package itransport.tem.ruleengine.db;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Enumeration;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import ilog.rules.dbms.IlrDbDataSource;
import ilog.rules.dbms.IlrDbObject;
import ilog.rules.dbms.IlrDbReference;
import itransport.tem.constants.EventType;
import itransport.tem.constants.LocationCode;
import itransport.tem.ruleengine.TEMEventDetail;

/**
 * EAC Road config. (table EAC_ROAD_CONFIG)
 */
public class EaRoadConfig extends TEMDbObject {

	private static final Log LOG = LogFactory.getLog(EaRoadConfig.class);
	private String roadName;
	private String roadShortName;
	private float startKm;
	private float endKm;
	private int dir;
	private String locDetail;

	// for road on main carriageway, the dirName is the name of the end point of the EAC corridor on the given direction
	// for CN, the dirName is the name of the EAC or EWAY where the CN is leading to on direction 1
	// for LR, the dirName is the name of the EAC where the LR is leading to on direction 1. Can be null if the origin
	// of the LR on direction 1 is EAC
	private String dirName;

	// for road on main carriageway, the originName is the name of the start point of the EAC corridor on the given
	// direction
	// for CN, the originName is the name of the EAC or EWAY where the CN starts on direction 1
	// for LR, the originName is the name of the EAC where it starts on direction 1. Can be null if the LR on direction
	// 1 goes towards the EAC
	private String originName;
	private String roadType;

	public static final String TABLE_NAME = "DBO.EAC_ROAD_CONFIG";

	public static String[] keyColumnNames = { "EAC_ID", "ROAD_ID" };

	public static String[] columnNames = { "EAC_ID", "ROAD_ID", "ROAD_NAME", "SHORT_NAME", "START_KM", "END_KM", "DIR",
			"DIR_NAME", "ORIGIN_NAME", "ROAD_TYPE" };

	/**
	 * DO NOT USE THIS CONSTRUCTOR - For testing only.
	 */
	protected EaRoadConfig(final IlrDbDataSource dataSource) {
		super(dataSource);
	}

	protected EaRoadConfig(final IlrDbDataSource dataSource, final ResultSet result, final boolean withRefSetting)
			throws SQLException {
		super(dataSource);
		if (withRefSetting) {
			setReference(formatReference(result.getString("EAC_ID"), result.getString("ROAD_ID")));
		}

		this.roadName = result.getString("ROAD_NAME");
		this.roadShortName = result.getString("SHORT_NAME");
		this.startKm = result.getFloat("START_KM");
		this.endKm = result.getFloat("END_KM");
		this.dir = result.getInt("DIR");
		this.dirName = result.getString("DIR_NAME");
		this.originName = result.getString("ORIGIN_NAME");
		this.roadType = result.getString("ROAD_TYPE");

	}

	public EaRoadConfig(final IlrDbDataSource dataSource, final String eacId, final String roadId,
			final String roadName, final String roadShortName, final float startKm, final float endKm, final int dir,
			final String dirName, final String originName, final String roadType) throws SQLException {
		super(dataSource);
		if (eacId == null) {
			throw new SQLException("The eacId value must be different from null");
		}
		setReference(formatReference(eacId, roadId));

		this.roadName = roadName;
		this.roadShortName = roadShortName;
		this.startKm = startKm;
		this.endKm = endKm;
		this.dir = dir;
		this.dirName = dirName;
		this.originName = originName;
		this.roadType = roadType;

	}

	public EaRoadConfig(String eacId, String roadId, String roadName, String shortName, float startKm, float endKm,
			int dir, String dirName, String originName, String roadType) throws SQLException {

		super(null);

		if (eacId == null) {
			throw new SQLException("The eacId value must be different from null");
		}
		setReference(formatReference(eacId, roadId));

		this.roadName = roadName;
		this.roadShortName = shortName;
		this.startKm = startKm;
		this.endKm = endKm;
		this.dir = dir;
		this.dirName = dirName;
		this.originName = originName;
		this.roadType = roadType;
	}

	protected void set(final IlrDbObject object) {
		final EaRoadConfig obj2 = (EaRoadConfig) object;

		this.roadName = obj2.roadName;
		setModification(2);
		this.roadShortName = obj2.roadShortName;
		setModification(3);
		this.startKm = obj2.startKm;
		setModification(4);
		this.endKm = obj2.endKm;
		setModification(5);
		this.dir = obj2.dir;
		setModification(6);
		this.dirName = obj2.dirName;
		setModification(7);
		this.originName = obj2.originName;
		setModification(8);
		this.roadType = obj2.roadType;
		setModification(9);
	}

	public final String getEacId() {
		final Object key = getReference().getKeys()[0];
		return ((String) key);
	}

	public final String getRoadId() {
		final Object key = getReference().getKeys()[1];
		return ((String) key);
	}

	public static EaRoadConfig loadObject(final IlrDbDataSource dataSource, final IlrDbReference reference,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		EaRoadConfig instance = null;
		try {
			final EaRoadConfigSelection selection = new EaRoadConfigSelection();
			selection.setReference(reference);
			final String query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection,
					dataSource.isColumnQuoted());

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			if (result.next()) {
				instance = new EaRoadConfig(dataSource, result, true);
				instance = (EaRoadConfig) instance.synchronize(false, withContextNotif);
			}
		} catch (final Exception e) {
			LOG.error("loadObject(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("loadObject() - exception caught while closing: " + e.getMessage(), e);
			}

		}

		return instance;
	}

	public static Vector loadObjects(final IlrDbDataSource dataSource, final EwayObjectSelection selection,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final String query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection,
					dataSource.isColumnQuoted());

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final EaRoadConfig instance = new EaRoadConfig(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("loadObjects(): " + e.getMessage(), e);
		} finally {
			try {
				stmt.close();
				result.close();
			} catch (final Exception e) {
				LOG.error("loadObjects() - exception caught while closing: " + e.getMessage(), e);
			}
		}

		return loadedObjects;
	}

	public static Vector synchronizeObjects(final IlrDbDataSource dataSource, final EwayObjectSelection selection,
			final boolean withContextNotif) throws SQLException {
		final Vector oldObjects = dataSource.getObjects("EaRoadConfig");
		final Vector loadedObjects = loadObjects(dataSource, selection, withContextNotif);

		for (int i = 0; i < oldObjects.size(); ++i) {
			final IlrDbObject object = (IlrDbObject) oldObjects.elementAt(i);
			if (!(loadedObjects.contains(object))) {
				object.notifyDeletion(false, withContextNotif);
			}
		}
		return loadedObjects;
	}

	public String getRoadName() {
		return roadName;
	}

	public String getRoadShortName() {
		return roadShortName;
	}

	public float getStartKm() {
		return startKm;
	}

	public float getEndKm() {
		return endKm;
	}

	public int getDir() {
		return dir;
	}

	public String getDirName() {
		return dirName;
	}

	public String getRoadType() {
		return roadType;
	}

	public void setRoadName(String roadName) {
		this.roadName = roadName;
		notifyUpdateIlr(2, true, true);
	}

	public void setRoadShortName(String shortName) {
		this.roadShortName = shortName;
		notifyUpdateIlr(3, true, true);
	}

	public void setStartKm(float startKm) {
		this.startKm = startKm;
		notifyUpdateIlr(4, true, true);
	}

	public void setEndKm(float endKm) {
		this.endKm = endKm;
		notifyUpdateIlr(5, true, true);
	}

	public void setDir(int dir) {
		this.dir = dir;
		notifyUpdateIlr(6, true, true);
	}

	public void setDirName(String dirName) {
		this.dirName = dirName;
		notifyUpdateIlr(7, true, true);
	}

	public void setOriginName(String originName) {
		this.originName = originName;
		notifyUpdateIlr(8, true, true);
	}

	public void setRoadType(String roadType) {
		this.roadType = roadType;
		notifyUpdateIlr(9, true, true);
	}

	public String getOriginName() {
		if (originName == null) {
			return "";
		}
		return originName;
	}

	public static EaRoadConfig insertObject(final IlrDbDataSource dataSource, final boolean withContextNotif,
			final String eacId, final String roadId, final String roadName, final String roadShortName,
			final float startKm, final float endKm, final int dir, final String dirName, final String originName,
			final String roadType) throws SQLException {
		final EaRoadConfig instance = new EaRoadConfig(dataSource, eacId, roadId, roadName, roadShortName, startKm,
				endKm, dir, dirName, originName, roadType);

		instance.notifyCreation(true, withContextNotif);
		return instance;
	}

	public void deleteObject(final boolean withDBNotification) throws SQLException {
		notifyDeletion(withDBNotification, true);
	}

	public static void deleteObjects(final IlrDbDataSource dataSource, final EwayObjectSelection selection,
			final boolean withDBNotification) throws SQLException {
		final String sqlQuery = IlrDbObject.formatSelectQuery(TABLE_NAME, keyColumnNames, selection,
				dataSource.isColumnQuoted());
		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		while (ite.hasMoreElements()) {
			final EaRoadConfig instance = getObject(dataSource, (IlrDbReference) ite.nextElement());

			if (instance != null) {
				instance.deleteObject(withDBNotification);
			}
		}
	}

	public static EaRoadConfig getObject(final IlrDbDataSource dataSource, final IlrDbReference reference)
			throws SQLException {
		return ((EaRoadConfig) dataSource.getObject(reference));
	}

	public static Vector getObjects(final IlrDbDataSource dataSource, final EaRoadConfigSelection selection)
			throws SQLException {
		final Vector objects = new Vector();
		final String sqlQuery = IlrDbObject.formatSelectQuery(TABLE_NAME, keyColumnNames, selection,
				dataSource.isColumnQuoted());
		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		while (ite.hasMoreElements()) {
			final Object instance = getObject(dataSource, (IlrDbReference) ite.nextElement());

			if (instance != null) {
				objects.addElement(instance);
			}
		}

		return objects;
	}

	public static IlrDbReference formatReference(final String eacId, final String roadId) {
		final Object[] keys = { eacId, roadId };

		return new IlrDbReference(keys, EaObject.class);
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
				references.addElement(formatReference(result.getString("EAC_ID"), result.getString("ROAD_ID")));
			}
		} catch (final Exception e) {
			LOG.error("readReferences(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("readReferences() - exception caught while closing: " + e.getMessage(), e);
			}
		}

		return references;
	}

	public static Vector readAndResolveReferences(final IlrDbDataSource dataSource, final String sqlQuery,
			final String[] keyColumnNames) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector objects = new Vector();
		try {
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(sqlQuery);
			while (result.next()) {
				final IlrDbReference ref = formatReference(result.getString(keyColumnNames[0]),
						result.getString(keyColumnNames[1]));

				if (result.wasNull()) {
					continue;
				}
				Object obj = getObject(dataSource, ref);

				if (obj == null) {
					obj = loadObject(dataSource, ref, false);
				}
				if (obj != null) {
					objects.addElement(obj);
				}
			}

		} catch (final Exception e) {
			LOG.error("readAndResolveReferences(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("readAndResolveReferences() - exception caught while closing: " + e.getMessage(), e);
			}
		}

		return objects;
	}

	public String getUpdateQuery() throws SQLException {
		final EaRoadConfigSelection newValues = new EaRoadConfigSelection();
		if (this.isModified(2)) {
			newValues.setRoadName(getRoadName());
		}
		if (this.isModified(3)) {
			newValues.setRoadShortName(getRoadShortName());
		}

		if (this.isModified(4)) {
			newValues.setStartKm(getStartKm());
		}

		if (this.isModified(5)) {
			newValues.setEndKm(getEndKm());
		}

		if (this.isModified(6)) {
			newValues.setDir(getDir());
		}

		if (this.isModified(7)) {
			newValues.setDirName(getDirName());
		}

		if (this.isModified(8)) {
			newValues.setOriginName(getOriginName());
		}

		if (this.isModified(9)) {
			newValues.setRoadType(getRoadType());
		}

		final EaRoadConfigSelection whereClause = new EaRoadConfigSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatUpdateQuery(TABLE_NAME, newValues, whereClause);
	}

	public String getDeleteQuery() throws SQLException {
		final EaRoadConfigSelection whereClause = new EaRoadConfigSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatDeleteQuery(TABLE_NAME, whereClause);
	}

	public String getInsertQuery() throws SQLException {
		final EaRoadConfigSelection attribValues = new EaRoadConfigSelection();
		attribValues.setReference(getReference());

		attribValues.setRoadName(getRoadName());
		attribValues.setRoadShortName(getRoadShortName());
		attribValues.setStartKm(getStartKm());
		attribValues.setEndKm(getEndKm());
		attribValues.setDir(getDir());
		attribValues.setDirName(getDirName());
		attribValues.setOriginName(getOriginName());
		attribValues.setOriginName(getRoadType());

		return IlrDbObject.formatInsertQuery(TABLE_NAME, attribValues);
	}

	public String toString() {
		final StringBuffer str = new StringBuffer();
		str.append(super.toString()).append(" ( ");
		Object value = null;
		value = getEacId();
		str.append("EAC_ID").append("=").append(value);
		str.append(" , ");
		value = getRoadId();
		str.append("ROAD_ID").append("=").append(value);
		str.append(" , ");
		str.append("SHORT_NAME").append("=").append(getRoadShortName());
		str.append(" , ");
		str.append("START_KM").append("=").append(getStartKm());
		str.append(" , ");
		str.append("END_KM").append("=").append(getEndKm());
		str.append(" , ");
		str.append("DIR").append("=").append(getDir());
		str.append(" , ");
		str.append("DIR_NAME").append("=").append(getDirName());
		str.append(" , ");
		str.append("ORIGIN_NAME").append("=").append(getOriginName());
		str.append(" , ");
		str.append("ROAD_TYPE").append("=").append(getRoadType());

		return str.toString();
	}

	public static EaRoadConfig getRoadConfig(final IlrDbDataSource dataSource, final EaRoadConfigSelection selection,
			final boolean withContextNotif, final int dir, final TEMEventDetail event) throws SQLException {
		String roadName = event.getRoadName();
		int locCode = event.getLocCode();
		float startKm = event.getDnPointKm();
		String locDetail = event.getLocDetail();

		// YL add startKm to fix the Wayang Satu F/O bug

		Statement stmt = null;
		ResultSet result = null;
		EaRoadConfig eaObj = null;

		try {
			String query = "";
			String roadType = "";
			String roadTypeWhere = "";
			String locationDetail = "";

			// need to differentiate by loc code because the road name is not unique: a cn rd and a rd on main
			// carriageway cam have the same name
			// main ir of junction IR (loc code=3) is always on main carriageway
			if (locCode == LocationCode.EA_MAIN_CORRIDOR || locCode == LocationCode.EA_JUNCTION
					|| locCode == LocationCode.EA_SLIP_RD_ENT_TO_EAC || locCode == LocationCode.EA_SLIP_RD_EXIT_FR_EAC) {
				roadType = "EAC";
			} else if (locCode == LocationCode.EA_CONNECTING_ROAD) {
				roadType = "CN";
			} else if (locCode == LocationCode.EA_LEADING_ROAD) {
				roadType = "LR";
			} else if (locCode == LocationCode.EA_FLY_OVER) {
				roadType = "FO";
			} else if (locCode == LocationCode.EA_UNDERPASS) {
				roadType = "UP";
			}

			if (roadType.length() > 0) {
				// YL modified for CN/LR IR error in IP generation
				if (locCode == LocationCode.EA_SLIP_RD_ENT_TO_EAC || locCode == LocationCode.EA_SLIP_RD_EXIT_FR_EAC) {
					// Added by Su @20170123 SIMS AVENUE has both EAC and LR
					// records. (IT/16/10000516)
					if ("SIMS AVENUE".equalsIgnoreCase(roadName) && "eaexi_ucssimsway2".equalsIgnoreCase(locDetail)) {
						roadTypeWhere = " AND ROAD_TYPE = 'EAC'";
					} else if ("SIMS AVENUE".equalsIgnoreCase(roadName) && "eaexi_ucspayalebarrd".equalsIgnoreCase(locDetail)) {
						roadTypeWhere = " AND ROAD_TYPE = 'EAC'";
					} else if ("SIMS AVENUE".equalsIgnoreCase(roadName)) {
						roadTypeWhere = " AND ROAD_TYPE = 'LR'";
					//Added by ZR @20190523 to fix Clementi Road Exit as there are few Clementi Road in EAC_ROAD_CONFIG table
					} else if ("CLEMENTI ROAD".equalsIgnoreCase(roadName)) {
						roadTypeWhere = " AND ROAD_TYPE IN ('EAC','LR','CN') AND EAC_ID = '" + event.getEaId() + "'";
					} else {
						roadTypeWhere = " AND ROAD_TYPE IN ('EAC','LR','CN')";
					}
				} else {
					// end of YL modification
					roadTypeWhere = " AND ROAD_TYPE = '" + roadType + "'";
				}
			}

			// only for connecting road
			if ((locCode == LocationCode.EA_CONNECTING_ROAD || locCode == LocationCode.EA_LEADING_ROAD) && locDetail != null && locDetail.trim().length() > 0) {
				locationDetail = " AND ROAD_ID='" + locDetail + "' ";
			}

			// Do we need the direction actually?

			if (roadName.equalsIgnoreCase("THOMSON ROAD") && startKm >= 11.89) {
				query = "SELECT EAC_ID, ROAD_ID, ROAD_NAME, SHORT_NAME, START_KM, "
						+ "END_KM, DIR, DIR_NAME, ORIGIN_NAME, ROAD_TYPE "
						+ "FROM DBO.EAC_ROAD_CONFIG WHERE EAC_ID = '51' "
						+ "AND ROAD_NAME ='Thomson Road' AND ROAD_TYPE = 'EAC'";
			} else if (roadName.equalsIgnoreCase("THOMSON ROAD") && startKm < 4.09) {
				query = "SELECT EAC_ID, ROAD_ID, ROAD_NAME, SHORT_NAME, START_KM, "
						+ "END_KM, DIR, DIR_NAME, ORIGIN_NAME, ROAD_TYPE "
						+ "FROM DBO.EAC_ROAD_CONFIG WHERE EAC_ID = '53' "
						+ "AND ROAD_NAME ='Thomson Road' AND ROAD_TYPE = 'EAC'";

			} else if (roadName.equalsIgnoreCase("DUNEARN ROAD") && roadType.equals("FO")) {
				if (startKm < 1.91) {
					query = "SELECT EAC_ID, ROAD_ID, ROAD_NAME, SHORT_NAME, START_KM, "
							+ "END_KM, DIR, DIR_NAME, ORIGIN_NAME, ROAD_TYPE "
							+ "FROM DBO.EAC_ROAD_CONFIG WHERE ROAD_ID = 'ea_newtonfo2'";
				}

				if (startKm > 3.2) {
					query = "SELECT EAC_ID, ROAD_ID, ROAD_NAME, SHORT_NAME, START_KM, "
							+ "END_KM, DIR, DIR_NAME, ORIGIN_NAME, ROAD_TYPE "
							+ "FROM DBO.EAC_ROAD_CONFIG WHERE ROAD_ID = 'ea_wayangsfo2'";

					// LOG.trace("yl3333_query= " + query);
				}
			} else if (roadName.equalsIgnoreCase("BUKIT TIMAH ROAD") && (dir == 0 || dir == 1) && roadType.equals("FO")) {
				if (startKm < 1.91) {
					query = "SELECT EAC_ID, ROAD_ID, ROAD_NAME, SHORT_NAME, START_KM, "
							+ "END_KM, DIR, DIR_NAME, ORIGIN_NAME, ROAD_TYPE "
							+ "FROM DBO.EAC_ROAD_CONFIG WHERE ROAD_ID = 'ea_newtonfo1'";
				}

				if (startKm > 3.2) {
					query = "SELECT EAC_ID, ROAD_ID, ROAD_NAME, SHORT_NAME, START_KM, "
							+ "END_KM, DIR, DIR_NAME, ORIGIN_NAME, ROAD_TYPE "
							+ "FROM DBO.EAC_ROAD_CONFIG WHERE ROAD_ID = 'ea_wayangsfo1'";

					// LOG.trace("yl3333_query= " + query);
				}
			} else if (roadName.equalsIgnoreCase("BRADDELL ROAD") && roadType.equals("UP")) {
				if (startKm <= 8.49) {
					query = "SELECT EAC_ID, ROAD_ID, ROAD_NAME, SHORT_NAME, START_KM, "
							+ "END_KM, DIR, DIR_NAME, ORIGIN_NAME, ROAD_TYPE " + "FROM DBO.EAC_ROAD_CONFIG "
							+ " WHERE UPPER(ROAD_NAME) = UPPER('" + roadName + "') " + roadTypeWhere
							+ " AND START_KM <= 8.49";

					LOG.trace("yl3333_query= " + query);
				}

				if (startKm >= 9) {
					query = "SELECT EAC_ID, ROAD_ID, ROAD_NAME, SHORT_NAME, START_KM, "
							+ "END_KM, DIR, DIR_NAME, ORIGIN_NAME, ROAD_TYPE " + "FROM DBO.EAC_ROAD_CONFIG"
							+ " WHERE UPPER(ROAD_NAME) = UPPER('" + roadName + "') " + roadTypeWhere
							+ " AND START_KM >= 9";

					LOG.trace("yl3333_query= " + query);
				}
			} else if ("Newton Road".equalsIgnoreCase(roadName) && event.getLinkIRID() > 0) {
				// Newton road is the connection road to two EACs (EAC_50 and EAC_53),
				// When the event is sub IR caused by another event, take the DIR_NAME as the EAC_ID.
				query = "SELECT DIR_NAME EAC_ID, ROAD_ID, ROAD_NAME, SHORT_NAME, START_KM, "
					+ "END_KM, DIR, DIR_NAME, ORIGIN_NAME, ROAD_TYPE " + "FROM DBO.EAC_ROAD_CONFIG"
					+ " WHERE UPPER(ROAD_NAME) = UPPER('" + roadName + "') " + roadTypeWhere
					+ locationDetail + " AND DIR = " + dir;
			} else {
				query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection, dataSource.isColumnQuoted())
						+ " WHERE UPPER(ROAD_NAME) = UPPER('" + roadName + "') " + roadTypeWhere + locationDetail;
				// AND DIR = " + dir;
			}

			LOG.trace("getRoadConfig_query= " + query);

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			if (result.next()) {
				final EaRoadConfig instance = new EaRoadConfig(dataSource, result, true);
				eaObj = (EaRoadConfig) instance.synchronize(false, withContextNotif);
			}
			// LOG.trace("yl2222_44444_eaObj= " + eaObj);

		} catch (final Exception e) {
			LOG.error("Exception caught in getting road config for EA IR: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught in getting road config for EA IR: " + e.getMessage(), e);
			}
		}
		return eaObj;
	}

	public static String getRoadOnEAC(final IlrDbDataSource dataSource, final EaRoadConfigSelection selection,
			final boolean withContextNotif, final int dir, final String eacId, final float refPoint)
			throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		EaRoadConfig eaObj = null;
		String roadName = "";

		try {
			String query = "";

			// YL - check here

			query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection, dataSource.isColumnQuoted())
					+ " WHERE DIR = " + dir + " AND START_KM < " + refPoint + " AND END_KM >= " + refPoint;

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			if (result.next()) {
				final EaRoadConfig instance = new EaRoadConfig(dataSource, result, true);
				eaObj = (EaRoadConfig) instance.synchronize(false, withContextNotif);
				roadName = eaObj.getRoadName();
			}

		} catch (final Exception e) {
			LOG.error("Exception caught in getting exitA for EA IR: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught in getting exitA for EA IR: " + e.getMessage(), e);
			}
		}
		return roadName;
	}
}