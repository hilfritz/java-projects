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
import itransport.tem.db.DBConnect;
import itransport.tem.utils.DataConfig;

/**
 * EAC Layout. (table EAC_OBJECT_LAYOUT)
 */
public class EaObject extends TEMDbObject {
	private static final Log LOG = LogFactory.getLog(EaObject.class);

	private String objectType; // CVMS, RVMS, CN, SR, LR
	private String objectName;
	private String objectShortName;
	private float refPoint;
	private int locCode;
	private int locType;
	private int inhibition;
	private String associatedRefPoint;
	private String associatedRefRoad;
	private boolean flagAssocRefPointNull = false;
	private boolean flagAssocRefRoadNull = false;
	private int priorityDirection;

	public static final String TABLE_NAME = "DBO.EAC_OBJECT_LAYOUT";

	public static String[] keyColumnNames = { "OBJ_ID", "DIR", "OBJ_LOCATION_ID" };

	public static String[] columnNames = { "OBJ_ID", "OBJ_TYPE", "OBJ_NAME", "OBJ_SHORT_NAME", "OBJ_LOCATION_ID",
			"REF_POINT", "LOC_CODE", "LOC_TYPE", "DIR", "INHIBITION", "ASSOC_REF_POINT", "ASSOC_REF_ROAD",
			"PRIORITY_DIR" };

	/**
	 * DO NOT USE THIS CONSTRUCTOR - For testing only.
	 */
	protected EaObject(final IlrDbDataSource dataSource) {
		super(dataSource);
	}

	protected EaObject(final IlrDbDataSource dataSource, final ResultSet result, final boolean withRefSetting)
			throws SQLException {
		super(dataSource);
		if (withRefSetting) {
			setReference(formatReference(result.getString("OBJ_ID"), result.getInt("DIR"),
					result.getString("OBJ_LOCATION_ID")));
		}

		this.objectType = result.getString("OBJ_TYPE");
		this.objectName = result.getString("OBJ_NAME");
		this.refPoint = result.getFloat("REF_POINT");
		this.locCode = result.getInt("LOC_CODE");
		this.locType = result.getInt("LOC_TYPE");
		this.inhibition = result.getInt("INHIBITION");
		this.associatedRefPoint = result.getString("ASSOC_REF_POINT");
		this.flagAssocRefPointNull = result.wasNull();
		this.objectShortName = result.getString("OBJ_SHORT_NAME");
		this.associatedRefRoad = result.getString("ASSOC_REF_ROAD");
		this.flagAssocRefRoadNull = result.wasNull();
		this.priorityDirection = result.getInt("PRIORITY_DIR");

	}

	public EaObject(final IlrDbDataSource dataSource, final String objId, final String objType, final String objName,
			final String objShortName, final String objLocationId, final float refPoint, final int locCode,
			final int locType, final int dir, final int inhibition, final String assocRefPoint,
			final String assocRefRoad, final int priorityDir) throws SQLException {
		super(dataSource);
		if (objId == null) {
			throw new SQLException("The obj_id value must be different from null");
		}
		setReference(formatReference(objId, dir, objLocationId));

		this.objectType = objType;
		this.objectName = objName;
		this.objectShortName = objShortName;
		this.refPoint = refPoint;
		this.locCode = locCode;
		this.locType = locType;
		this.inhibition = inhibition;
		this.associatedRefPoint = assocRefPoint;
		this.associatedRefRoad = assocRefRoad;
		this.priorityDirection = priorityDir;

	}

	protected void set(final IlrDbObject object) {
		final EaObject obj2 = (EaObject) object;

		this.objectType = obj2.objectType;
		setModification(1);
		this.objectName = obj2.objectName;
		setModification(2);
		this.objectShortName = obj2.objectShortName;
		setModification(3);
		this.refPoint = obj2.refPoint;
		setModification(5);
		this.locCode = obj2.locCode;
		setModification(6);
		this.locType = obj2.locType;
		setModification(7);
		this.inhibition = obj2.inhibition;
		setModification(9);
		this.associatedRefPoint = obj2.associatedRefPoint;
		setModification(10);
		this.flagAssocRefPointNull = obj2.flagAssocRefPointNull;
		this.associatedRefRoad = obj2.associatedRefRoad;
		setModification(11);
		this.flagAssocRefRoadNull = obj2.flagAssocRefRoadNull;
	}

	public final int getInhibition() {
		return this.inhibition;
	}

	public final String getObjectId() {
		final Object key = getReference().getKeys()[0];
		return ((String) key);
	}

	public final int getDir() {
		final Object key = getReference().getKeys()[1];
		return ((Number) key).intValue();
	}

	public final String getLocationId() {
		final Object key = getReference().getKeys()[2];
		return ((String) key);
	}

	public final boolean isAssocRefPointNull() {
		return this.flagAssocRefPointNull;
	}

	public final boolean isAssocRefRoadNull() {
		return this.flagAssocRefRoadNull;
	}

	public static EaObject loadObject(final IlrDbDataSource dataSource, final EaObjectSelection selection,
			final boolean withContextNotif, final String objId, final int dir, final String locationId)
			throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		EaObject instance = null;
		try {

			final String query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection,
					dataSource.isColumnQuoted())
					+ " WHERE (DIR = "
					+ dir
					+ " OR DIR = 0) AND OBJ_LOCATION_ID = '"
					+ locationId
					+ "' AND OBJ_ID= '"
					+ objId + "'";

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			if (result.next()) {
				instance = new EaObject(dataSource, result, true);
				instance = (EaObject) instance.synchronize(false, withContextNotif);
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

	public static EaObject loadObject(final IlrDbDataSource dataSource, final EaObjectSelection selection,
			final boolean withContextNotif, final String objId, final String locationId) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		EaObject instance = null;
		try {

			final String query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection,
					dataSource.isColumnQuoted())
					+ " WHERE OBJ_LOCATION_ID = '" + locationId + "' AND OBJ_ID= '" + objId + "'";

			LOG.trace("EaObject:loadObject::query = " + query);
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			if (result.next()) {
				instance = new EaObject(dataSource, result, true);
				instance = (EaObject) instance.synchronize(false, withContextNotif);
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

	public static Vector loadObjects(final IlrDbDataSource dataSource, final EaObjectSelection selection,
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
				final EaObject instance = new EaObject(dataSource, result, true);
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

	public static Vector loadObjects(final IlrDbDataSource dataSource, final EaObjectSelection selection,
			final boolean withContextNotif, final String locationId, final String objId) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final String query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection,
					dataSource.isColumnQuoted())
					+ " WHERE UPPER(OBJ_LOCATION_ID) = UPPER('"
					+ locationId
					+ "') AND UPPER(OBJ_ID)= UPPER('"
					+ objId
					+ "')";

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final EaObject instance = new EaObject(dataSource, result, true);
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

	public static Vector synchronizeObjects(final IlrDbDataSource dataSource, final EaObjectSelection selection,
			final boolean withContextNotif) throws SQLException {
		final Vector oldObjects = dataSource.getObjects("EaObject");
		final Vector loadedObjects = loadObjects(dataSource, selection, withContextNotif);

		for (int i = 0; i < oldObjects.size(); ++i) {
			final IlrDbObject object = (IlrDbObject) oldObjects.elementAt(i);
			if (!(loadedObjects.contains(object))) {
				object.notifyDeletion(false, withContextNotif);
			}
		}
		return loadedObjects;
	}

	public String getObjectType() {
		return objectType;
	}

	public String getObjectName() {
		return objectName;
	}

	public float getRefPoint() {
		return refPoint;
	}

	public int getLocCode() {
		return locCode;
	}

	public int getLocType() {
		return locType;
	}

	public String getAssociatedRefPoint() {
		return associatedRefPoint;
	}

	public String getAssociatedRefRoad() {
		return associatedRefRoad;
	}

	public void setObjectType(String objectType) {
		this.objectType = objectType;
		notifyUpdateIlr(1, true, true);
	}

	public void setObjectName(String objectName) {
		this.objectName = objectName;
		notifyUpdateIlr(2, true, true);
	}

	public void setObjectShortName(String objectShortName) {
		this.objectShortName = objectShortName;
		notifyUpdateIlr(3, true, true);
	}

	public void setRefPoint(float refPoint) {
		this.refPoint = refPoint;
		notifyUpdateIlr(5, true, true);
	}

	public void setLocCode(int locCode) {
		this.locCode = locCode;
		notifyUpdateIlr(6, true, true);
	}

	public void setLocType(int locType) {
		this.locType = locType;
		notifyUpdateIlr(7, true, true);
	}

	public void setInhibition(int inhibition) {
		this.inhibition = inhibition;
		notifyUpdateIlr(9, true, true);
	}

	public void setAssociatedRefPoint(String associatedRefPoint) {
		this.associatedRefPoint = associatedRefPoint;
		this.flagAssocRefPointNull = false;
		notifyUpdateIlr(10, true, true);
	}

	public void setAssociatedRefPointNull(float associatedRefPoint) {
		this.associatedRefPoint = "";
		this.flagAssocRefPointNull = true;
		notifyUpdateIlr(10, true, true);
	}

	public void setAssociatedRefRoad(String associatedRefRoad) {
		this.associatedRefRoad = associatedRefRoad;
		this.flagAssocRefRoadNull = false;
		notifyUpdateIlr(11, true, true);
	}

	public void setPriorityDirection(int priorityDir) {
		this.priorityDirection = priorityDir;
		notifyUpdateIlr(12, true, true);
	}

	public void setAssociatedRefRoadNull(float associatedRefRoad) {
		this.associatedRefRoad = "";
		this.flagAssocRefRoadNull = true;
		notifyUpdateIlr(11, true, true);
	}

	public String getObjectShortName() {
		return objectShortName;
	}

	public int getPriorityDirection() {
		return priorityDirection;
	}

	public static EaObject insertObject(final IlrDbDataSource dataSource, final boolean withContextNotif,
			final String objId, final String objType, final String objName, final String objShortName,
			final String objLocationId, final float refPoint, final int locCode, final int locType, final int dir,
			final String predefJctName, final int inhibition, final String assocRefPoint, final String assocRefRoad,
			final int priorityDir) throws SQLException {

		final EaObject instance = new EaObject(dataSource, objId, objType, objName, objShortName, objLocationId,
				refPoint, locCode, locType, dir, inhibition, assocRefPoint, assocRefRoad, priorityDir);

		instance.notifyCreation(true, withContextNotif);
		return instance;
	}

	public void deleteObject(final boolean withDBNotification) throws SQLException {
		notifyDeletion(withDBNotification, true);
	}

	public static void deleteObjects(final IlrDbDataSource dataSource, final EaObjectSelection selection,
			final boolean withDBNotification) throws SQLException {
		final String sqlQuery = IlrDbObject.formatSelectQuery(TABLE_NAME, keyColumnNames, selection,
				dataSource.isColumnQuoted());
		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		while (ite.hasMoreElements()) {
			final EaObject instance = getObject(dataSource, (IlrDbReference) ite.nextElement());

			if (instance != null) {
				instance.deleteObject(withDBNotification);
			}
		}
	}

	public static EaObject getObject(final IlrDbDataSource dataSource, final IlrDbReference reference)
			throws SQLException {
		return ((EaObject) dataSource.getObject(reference));
	}

	public static Vector getObjects(final IlrDbDataSource dataSource, final EaObjectSelection selection)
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

	public static IlrDbReference formatReference(final String objId, final int dir, final String roadId) {
		final Object[] keys = { objId, new Integer(dir), roadId };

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
				references.addElement(formatReference(result.getString("OBJ_ID"), result.getInt("DIR"),
						result.getString("OBJ_LOCATION_ID")));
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
		String objId = "";
		int dir = -1;
		String locationId = "";

		try {
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(sqlQuery);
			while (result.next()) {
				objId = result.getString(keyColumnNames[0]);
				dir = result.getInt(keyColumnNames[1]);
				locationId = result.getString(keyColumnNames[2]);
				final IlrDbReference ref = formatReference(objId, dir, locationId);

				if (result.wasNull()) {
					continue;
				}

				Object obj = getObject(dataSource, ref);
				if (obj == null) {
					obj = loadObject(dataSource, new EaObjectSelection(), false, objId, dir, locationId);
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
		final EaObjectSelection newValues = new EaObjectSelection();
		if (this.isModified(1)) {
			newValues.setObjectType(getObjectType());
		}
		if (this.isModified(2)) {
			newValues.setObjectName(getObjectName());
		}

		if (this.isModified(3)) {
			newValues.setShortName(getObjectName());
		}

		if (this.isModified(5)) {
			newValues.setRefPoint(getRefPoint());
		}

		if (this.isModified(6)) {
			newValues.setLocCode(getLocCode());
		}

		if (this.isModified(7)) {
			newValues.setLocType(getLocType());
		}

		if (this.isModified(9)) {
			newValues.setInhibition(getInhibition());
		}

		if (this.isModified(10)) {
			if (isAssocRefPointNull()) {
				newValues.setAssocRefPointNull();
			} else {
				newValues.setAssocRefPoint(getAssociatedRefPoint());
			}

		}

		if (this.isModified(11)) {
			if (isAssocRefRoadNull()) {
				newValues.setAssocRefRoadNull();
			} else {
				newValues.setAssocRefRoad(getAssociatedRefRoad());
			}

		}

		if (this.isModified(12)) {
			newValues.setPriorityDirection(getPriorityDirection());
		}
		final EaObjectSelection whereClause = new EaObjectSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatUpdateQuery(TABLE_NAME, newValues, whereClause);
	}

	public String getDeleteQuery() throws SQLException {
		final EaObjectSelection whereClause = new EaObjectSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatDeleteQuery(TABLE_NAME, whereClause);
	}

	public String getInsertQuery() throws SQLException {
		final EaObjectSelection attribValues = new EaObjectSelection();
		attribValues.setReference(getReference());
		attribValues.setObjectType(getObjectType());
		attribValues.setObjectName(getObjectName());

		attribValues.setRefPoint(getRefPoint());
		attribValues.setLocCode(getLocCode());
		attribValues.setLocType(getLocType());
		attribValues.setInhibition(getInhibition());

		if (isAssocRefPointNull()) {
			attribValues.setAssocRefPointNull();
		} else {
			attribValues.setAssocRefPoint(getAssociatedRefPoint());
		}

		if (isAssocRefRoadNull()) {
			attribValues.setAssocRefRoadNull();
		} else {
			attribValues.setAssocRefRoad(getAssociatedRefRoad());
		}

		return IlrDbObject.formatInsertQuery(TABLE_NAME, attribValues);
	}

	public String toString() {
		final StringBuffer str = new StringBuffer();
		str.append(super.toString()).append(" ( ");
		Object value = null;
		value = getObjectId();
		str.append("OBJ_ID").append("=").append(value);
		str.append(" , ");
		value = getObjectType();
		str.append("OBJ_TYPE").append("=").append(value);
		str.append(" , ");
		str.append("OBJ_NAME").append("=").append(getObjectName());
		str.append(" , ");
		str.append("OBJ_SHORT_NAME").append("=").append(getObjectShortName());
		str.append(" , ");
		str.append("ROAD_ID").append("=").append(getLocationId());
		str.append(" , ");
		str.append("REF_POINT").append("=").append(getRefPoint());
		str.append(" , ");
		str.append("LOC_CODE").append("=").append(getLocCode());
		str.append(" , ");
		str.append("LOC_TYPE").append("=").append(getLocType());
		str.append(" , ");
		str.append("DIR").append("=").append(getDir());
		str.append(" , ");
		str.append("INHIBITION").append("=").append(getInhibition());
		str.append(" , ");
		str.append("ASSOC_REF_POINT").append("=")
				.append(isAssocRefPointNull() ? "null" : String.valueOf(getAssociatedRefPoint()));
		str.append("ASSOC_REF_ROAD").append("=")
				.append(isAssocRefRoadNull() ? "null" : String.valueOf(getAssociatedRefRoad()));

		// YL123
		// LOG.trace("yl3333_str.toString()= " + str.toString());

		return str.toString();
	}

	public static Vector getAllUpstreamObj(final IlrDbDataSource dataSource, final EaObjectSelection selection,
			final boolean withContextNotif, final float refPoint, final int dir, String eacId) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();

		try {
			String query = "";

			String sortMode = "";
			String relation = "";

			if (dir == 1) {
				sortMode = "desc";
				relation = "<=";
			} else {
				sortMode = "";
				relation = ">=";
			}

			query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection, dataSource.isColumnQuoted())
					+ " WHERE (DIR = " + dir + " OR DIR = 0) AND OBJ_LOCATION_ID = '" + eacId + "' AND REF_POINT "
					+ relation + " " + refPoint + " ORDER by REF_POINT " + sortMode;

			// YL
			LOG.trace("getAllUpstreamObj_query= " + query);

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final EaObject instance = new EaObject(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
		return loadedObjects;
	}

	public static Vector getAllUpstreamAvms(final IlrDbDataSource dataSource, final EaObjectSelection selection,
			final boolean withContextNotif, final float refPoint, final int dir, String eacId) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();

		try {
			String query = "";
			String sortMode = "";
			String relation = "";

			if (dir == 1) {
				sortMode = "desc";
				relation = "<=";
			} else {
				sortMode = "";
				relation = ">=";
			}

			query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection, dataSource.isColumnQuoted())
					+ " WHERE (DIR = " + dir + " OR DIR = 0) AND OBJ_LOCATION_ID = '" + eacId + "' AND REF_POINT "
					+ relation + " " + refPoint + " AND OBJ_TYPE in ('CVMS', 'RVMS') " + // EVMS, AVMS
					"ORDER by REF_POINT " + sortMode;

			LOG.trace("getAllUpstreamAvms_query== " + query);

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);
			LOG.trace("natChangesDev::queryResult" + result.getString("OBJ_ID")+","+result.getInt("DIR")+","
					+result.getString("OBJ_LOCATION_ID"));
			while (result.next()) {
				final EaObject instance = new EaObject(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
		return loadedObjects;
	}
	
	// Added for Marymount Road special case.
	public static Vector getSpecialCaseEAObjects(final IlrDbDataSource dataSource, final EaObjectSelection selection,
			final boolean withContextNotif, final String roadID, final int dir)throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		
		try {
			String query = "";

			query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection, dataSource.isColumnQuoted())
					+ " WHERE OBJ_LOCATION_ID='"+roadID+"' AND DIR=" + dir + " AND OBJ_TYPE IN ('RVMS', 'CVMS')";

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final EaObject instance = new EaObject(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
		return loadedObjects;
	}

	public static int getPriorityDirection(final IlrDbDataSource dataSource, final EaObjectSelection selection,
			final boolean withContextNotif, final String roadName) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		int priorityDir = 0;

		try {
			String query = "";

			query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection, dataSource.isColumnQuoted())
					+ " WHERE OBJ_NAME = '" + roadName + "' AND OBJ_TYPE in ('CN', 'LR') ";

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			if (result.next()) {
				final EaObject instance = new EaObject(dataSource, result, true);
				priorityDir = instance.getPriorityDirection();
			}

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
		return priorityDir;
	}

	public static EaObject getFirstDnExit(final IlrDbDataSource dataSource, final EaObjectSelection selection,
			final boolean withContextNotif, final float refPoint, final int dir, String eacId) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		EaObject eaObj = null;

		try {
			String query = "";
			String sortMode = "";
			String relation = "";

			if (dir == 1) {
				sortMode = "asc";
				relation = ">=";
			} else {
				sortMode = "desc";
				relation = "<=";
			}

			// query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection, dataSource.isColumnQuoted())
			// + " WHERE (DIR = " + dir + " OR DIR = 0) AND OBJ_TYPE in ('LR', 'CN') AND OBJ_LOCATION_ID = '"
			// + eacId + "' AND (PRIORITY_DIR = " + dir + " OR PRIORITY_DIR = 0) AND REF_POINT " + relation + " "
			// + refPoint + " ORDER by REF_POINT " + sortMode;

			// old design
			// query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection, dataSource.isColumnQuoted())
			// + " WHERE (DIR = " + dir
			// + " OR DIR = 0) AND OBJ_TYPE = 'REFPT' AND OBJ_LOCATION_ID = '" + eacId
			// + "' AND PRIORITY_DIR = " + dir + " AND REF_POINT " + relation + " "
			// + refPoint + " ORDER by REF_POINT " + sortMode;

			// new design (use reference point based on dir)
			query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection, dataSource.isColumnQuoted())
					+ " WHERE (DIR = " + dir + " OR DIR = 0) AND OBJ_TYPE = 'REFPT' AND OBJ_LOCATION_ID = '" + eacId
					+ "' AND REF_POINT " + relation + " " + refPoint + " ORDER by REF_POINT " + sortMode;

			// LOG.debug("getFirstDnExit query= " + query);

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			if (result.next()) {
				final EaObject instance = new EaObject(dataSource, result, true);
				eaObj = (EaObject) instance.synchronize(false, withContextNotif);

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
		return eaObj;
	}

	public static EaObject getFirstUpExit(final IlrDbDataSource dataSource, final EaObjectSelection selection,
			final boolean withContextNotif, final float refPoint, final int dir, String eacId) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		EaObject eaObj = null;

		try {
			String query = "";
			String sortMode = "";
			String relation = "";

			if (dir == 1) {
				sortMode = "desc";
				relation = "<=";
			} else {
				sortMode = "asc";
				relation = ">=";
			}

			// query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection, dataSource.isColumnQuoted())
			// + " WHERE (DIR = " + dir + " OR DIR = 0) AND OBJ_TYPE in ('LR', 'CN') AND OBJ_LOCATION_ID = '"
			// + eacId + "' AND (PRIORITY_DIR = " + dir + " OR PRIORITY_DIR = 0) AND REF_POINT " + relation + " "
			// + refPoint + " ORDER by REF_POINT " + sortMode;

			// query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection, dataSource.isColumnQuoted())
			// + " WHERE (DIR = " + dir
			// + " OR DIR = 0) AND OBJ_TYPE = 'REFPT' AND OBJ_LOCATION_ID = '" + eacId
			// + "' AND PRIORITY_DIR = " + dir + " AND REF_POINT " + relation + " "
			// + refPoint + " ORDER by REF_POINT " + sortMode;

			query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection, dataSource.isColumnQuoted())
					+ " WHERE DIR = " + dir + "  AND OBJ_TYPE = 'REFPT' AND OBJ_LOCATION_ID = '" + eacId
					+ "' AND PRIORITY_DIR = " + dir + " AND REF_POINT " + relation + " " + refPoint
					+ " ORDER by REF_POINT " + sortMode;

			// LOG.debug("getFirstUpExit query= " + query);

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			if (result.next()) {
				final EaObject instance = new EaObject(dataSource, result, true);
				eaObj = (EaObject) instance.synchronize(false, withContextNotif);
			}

			// LOG.trace("eaObj= " + eaObj);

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
		return eaObj;
	}

	public static EaObject getDirectCnLr(final IlrDbDataSource dataSource, final EaObjectSelection selection,
			final boolean withContextNotif, final String objId, final float refPoint) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		EaObject eaObj = null;

		try {
			String query = "";

			query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection, dataSource.isColumnQuoted())
					+ " WHERE OBJ_ID <> '" + objId + "' AND OBJ_TYPE in ('LR', 'CN') AND REF_POINT = " + refPoint 
					+ " AND OBJ_LOCATION_ID IN ( SELECT OBJ_LOCATION_ID FROM " + TABLE_NAME + " WHERE OBJ_ID = '" + objId + "' )";

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final EaObject instance = new EaObject(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				eaObj = (EaObject) syncObject;
			}

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
		return eaObj;
	}

	public static Vector getAllObjOnCn(final IlrDbDataSource dataSource, final EaObjectSelection selection,
			final boolean withContextNotif, final String cnLrRdId, String eacId, String roadName) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();

		try {
			String query = "";

			query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection, dataSource.isColumnQuoted())
					+ " WHERE OBJ_LOCATION_ID = '" + cnLrRdId
					+ "' AND DIR = (SELECT DIR FROM EAC_ROAD_CONFIG WHERE UPPER(ROAD_ID) = UPPER('" + cnLrRdId
					+ "') AND ROAD_TYPE IN ('CN', 'LR') AND UPPER(DIR_NAME)=UPPER('" + eacId + "'))";

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final EaObject instance = new EaObject(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
		return loadedObjects;
	}

	public static Vector getAllObjOnLr(final IlrDbDataSource dataSource, final EaObjectSelection selection,
			final boolean withContextNotif, final String cnLrRdId, int dir) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();

		try {
			String query = "";

			query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection, dataSource.isColumnQuoted())
					+ " WHERE OBJ_LOCATION_ID = '" + cnLrRdId + "' AND DIR = " + dir;

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final EaObject instance = new EaObject(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
		return loadedObjects;
	}

	public static Vector getAffectedEqtOnCnLr(IlrDbDataSource dataSource, EaObjectSelection eaObjectSelection,
			boolean withContextNotif, float refPoint, int dir, String roadName) {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();

		try {
			String query = "";
			String sortMode = "";
			String relation = "";

			if (dir == 1) {
				sortMode = "desc";
				relation = "<=";
			} else {
				sortMode = "asc";
				relation = ">=";
			}

			roadName = DataConfig.getDBDefinedRoadName(roadName);

			query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, eaObjectSelection,
					dataSource.isColumnQuoted())
					+ " WHERE OBJ_LOCATION_ID in (SELECT OBJ_ID FROM EAC_OBJECT_LAYOUT WHERE UPPER(OBJ_NAME)= UPPER('"
					+ roadName
					+ "')) AND DIR="
					+ dir
					+ " AND REF_POINT "
					+ relation
					+ " "
					+ refPoint
					+ " ORDER BY REF_POINT " + sortMode;

			LOG.trace("getAffectedEqtOnCnLr::query = " + query);

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final EaObject instance = new EaObject(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
		return loadedObjects;
	}
	
	// Added by Tian He, 17/12/2014
	// to check whether a given road name is unique for Connecting Road or
	// Leading Road.
	public static boolean isUniqueCNLRRoadName(IlrDbDataSource dataSource,
			String roadName) {
		boolean result = true;

		String query = "SELECT COUNT(*) FROM DBO.EAC_OBJECT_LAYOUT WHERE UPPER(OBJ_NAME) LIKE UPPER('"
				+ roadName + "') AND OBJ_TYPE IN ('CN', 'LR')";
		Statement stmt = null;
		ResultSet resultset = null;

		try {
			stmt = dataSource.getStatement();
			resultset = stmt.executeQuery(query);
			if (resultset.next()) {
				int totalOccurance = resultset.getInt(1);
				if (totalOccurance >= 2) {
					result = false;
				}
			}
			if(result) {
				LOG.trace("isUniqueCNLRRoadName: \"" + roadName + "\" is unique.");
			}
			else {
				LOG.trace("isUniqueCNLRRoadName: \"" + roadName + "\" is NOT unique.");
			}
		} catch (SQLException e) {
			LOG.error("checkUniqueCNLRRoadName(IlrDbDataSource dataSource, String roadName) hits error/s when checking the road name.");
		} finally {
			try {
				resultset.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}

		return result;
	}

	public static boolean isUniqueCNLRRoadName(DBConnect dbLive,
			String roadName) {

		boolean result = true;

		String query = "SELECT COUNT(*) FROM DBO.EAC_OBJECT_LAYOUT WHERE UPPER(OBJ_NAME) LIKE UPPER('"
				+ roadName + "') AND OBJ_TYPE IN ('CN', 'LR')";
		ResultSet resultset = null;

		try {
			resultset = dbLive.executeQuery(query);
			if (resultset.next()) {
				int totalOccurance = resultset.getInt(1);
				if (totalOccurance >= 2) {
					result = false;
				}
			}
			if(result) {
				LOG.trace("isUniqueCNLRRoadName: \"" + roadName + "\" is unique.");
			}
			else {
				LOG.trace("isUniqueCNLRRoadName: \"" + roadName + "\" is NOT unique.");
			}
		} catch (SQLException e) {
			LOG.error("checkUniqueCNLRRoadName(IlrDbDataSource dataSource, String roadName) hits error/s when checking the road name.");
		} finally {
			try {
				resultset.close();
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}

		return result;
	}

	// Added by Tian He, 17/12/2014
	// get the equipment on Connecting/Leading Road and ensure only equipment on
	// given road_ID will be considered.
	public static Vector getAffectedEqtOnCnLrbyRoadID(
			IlrDbDataSource dataSource, EaObjectSelection eaObjectSelection,
			boolean withContextNotif, float refPoint, int dir, String roadName,
			String road_ID) {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();

		try {
			String query = "";
			String sortMode = "";
			String relation = "";

			if (dir == 1) {
				sortMode = "desc";
				relation = "<=";
			} else {
				sortMode = "asc";
				relation = ">=";
			}

			roadName = DataConfig.getDBDefinedRoadName(roadName);

			query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames,
					eaObjectSelection, dataSource.isColumnQuoted())
					+ " WHERE OBJ_LOCATION_ID in (SELECT OBJ_ID FROM EAC_OBJECT_LAYOUT WHERE UPPER(OBJ_NAME)= UPPER('"
					+ roadName
					+ "')) AND OBJ_LOCATION_ID='"
					+ road_ID
					+ "' AND DIR="
					+ dir
					+ " AND REF_POINT "
					+ relation
					+ " "
					+ refPoint
					+ " ORDER BY REF_POINT " + sortMode;

			LOG.trace("getAffectedEqtOnCnLrbyRoadID::query = " + query);

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final EaObject instance = new EaObject(dataSource, result, true);
				final Object syncObject = instance.synchronize(false,
						withContextNotif);
				loadedObjects.addElement(syncObject);
				//LOGTRACENATASHA
				LOG.trace("LOGTRACENATASHA::getAffectedEqtOnCnLrbyRoadID::queryResults:/n OBJ_TYPE="+instance.getObjectType()+
						" OBJ_NAME="+instance.getObjectName()+
						" REF_POINT="+instance.getRefPoint()+
						" LOC_CODE="+instance.getLocCode()+
						" LOC_TYPE="+instance.getLocType()+
						" INHIBITION="+instance.getInhibition()+
						" DIR"+instance.getDir()+
						" OBJ_SHORT_NAME="+instance.getObjectShortName());
				/*
				 		this.objectType = result.getString("OBJ_TYPE");
			this.objectName = result.getString("OBJ_NAME");
			this.refPoint = result.getFloat("REF_POINT");
			this.locCode = result.getInt("LOC_CODE");
			this.locType = result.getInt("LOC_TYPE");
			this.inhibition = result.getInt("INHIBITION");
			this.associatedRefPoint = result.getString("ASSOC_REF_POINT");
			this.flagAssocRefPointNull = result.wasNull();
			this.objectShortName = result.getString("OBJ_SHORT_NAME");
			this.associatedRefRoad = result.getString("ASSOC_REF_ROAD");
			this.flagAssocRefRoadNull = result.wasNull();
			this.priorityDirection = result.getInt("PRIORITY_DIR");
				 */

				
			}

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
		return loadedObjects;
	}
	
}