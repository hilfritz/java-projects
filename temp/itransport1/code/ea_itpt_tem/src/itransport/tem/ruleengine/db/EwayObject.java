package itransport.tem.ruleengine.db;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Enumeration;
import java.util.StringTokenizer;
import java.util.Vector;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import ilog.rules.dbms.IlrDbDataSource;
import ilog.rules.dbms.IlrDbObject;
import ilog.rules.dbms.IlrDbReference;
import itransport.tem.common.TEMEvent;
import itransport.tem.constants.EquipmentType;
import itransport.tem.constants.EventType;
import itransport.tem.constants.ExpresswayName;
import itransport.tem.ruleengine.TEMEventDetail;
import itransport.tem.utils.TEMPpty;

/**
 * Expressway Layout. (table EWAY_LAYOUT)
 */
public class EwayObject extends TEMDbObject implements Comparable {
	private static final Log LOG = LogFactory.getLog(EwayObject.class);

	private String assoEnt;
	private String assoEway;
	private int inhibition;
	private String objType;
	private float refPoint;
	private boolean flagRefPointNull = false;
	private String roadName;
	private String routeID;
	private String slipDesc;
	/** store referenced lab name from EWAY_CONFIG */
	private String ewayLabName;
	public static final String TABLE_NAME = "DBO.EWAY_LAYOUT";
	public static String[] keyColumnNames = { "DIR", "OBJ_ID" };

	public static String[] columnNames = { "ASSO_ENT", "ASSO_EWAY", "DIR", "INHIBITION", "OBJ_ID", "OBJ_TYPE",
			"REF_POINT", "ROAD_NAME", "ROUTE_ID", "SLIP_DESC" };

	/**
	 * DO NOT USE THIS CONSTRUCTOR - For testing only.
	 */
	protected EwayObject(final IlrDbDataSource dataSource) {
		super(dataSource);
	}

	protected EwayObject(final IlrDbDataSource dataSource, final ResultSet result, final boolean withRefSetting)
			throws SQLException {
		super(dataSource);

		if (withRefSetting) {
			setReference(formatReference(result.getInt("DIR"), result.getString("OBJ_ID")));
		}

		this.assoEnt = result.getString("ASSO_ENT");
		this.assoEway = result.getString("ASSO_EWAY");
		this.inhibition = result.getInt("INHIBITION");
		this.objType = result.getString("OBJ_TYPE");

		// To simulate the change of VMS type
		String objID = result.getString("OBJ_ID");
		if (!StringUtils.isEmpty(TEMPpty.changeOfVMSType)) {
			final StringTokenizer st = new StringTokenizer(TEMPpty.changeOfVMSType, ",");
			while (st.hasMoreTokens()) {
				String oldObjID = st.nextToken();
				if (oldObjID.equalsIgnoreCase(objID)) {
					this.objType = EquipmentType.TIP;
				}
			}
		}

		this.refPoint = result.getFloat("REF_POINT");
		this.flagRefPointNull = result.wasNull();
		this.roadName = result.getString("ROAD_NAME");
		this.routeID = result.getString("ROUTE_ID");
		this.slipDesc = result.getString("SLIP_DESC");
		this.ewayLabName = "";
	}

	public EwayObject(final IlrDbDataSource dataSource, final String assoEnt, final String assoEway, final int dir,
			final int inhibition, final String objId, final String objType, final float refPoint,
			final String roadName, final String routeId, final String slipDescription) throws SQLException {
		super(dataSource);

		if (objId == null) {
			throw new SQLException("The obj_id value must be different from null");
		}

		setReference(formatReference(dir, objId));

		this.assoEnt = assoEnt;
		this.assoEway = assoEway;
		this.inhibition = inhibition;
		this.objType = objType;
		this.refPoint = refPoint;
		this.roadName = roadName;
		this.routeID = routeId;
		this.slipDesc = slipDescription;
	}

	public final void setAssoEnt(final String newValue) throws SQLException {
		this.assoEnt = newValue;
		notifyUpdateIlr(0, true, true);
	}

	public final void setAssoEntNull() throws SQLException {
		this.assoEnt = null;
		notifyUpdateIlr(0, true, true);
	}

	public final void setAssoEway(final String newValue) throws SQLException {
		this.assoEway = newValue;
		notifyUpdateIlr(1, true, true);
	}

	public final void setAssoEwayNull() throws SQLException {
		this.assoEway = null;
		notifyUpdateIlr(1, true, true);
	}

	public final void setInhibition(final int newValue) throws SQLException {
		this.inhibition = newValue;
		notifyUpdateIlr(3, true, true);
	}

	public final void setObjType(final String newValue) throws SQLException {
		this.objType = newValue;
		notifyUpdateIlr(5, true, true);
	}

	public final void setObjTypeNull() throws SQLException {
		this.objType = null;
		notifyUpdateIlr(5, true, true);
	}

	public final void setRefPoint(final float newValue) throws SQLException {
		this.refPoint = newValue;
		this.flagRefPointNull = false;
		notifyUpdateIlr(6, true, true);
	}

	public final void setRefPointNull() throws SQLException {
		this.refPoint = 0.0F;
		this.flagRefPointNull = true;
		notifyUpdateIlr(6, true, true);
	}

	public final void setRoadName(final String newValue) throws SQLException {
		this.roadName = newValue;
		notifyUpdateIlr(7, true, true);
	}

	public final void setRoadNameNull() throws SQLException {
		this.roadName = null;
		notifyUpdateIlr(7, true, true);
	}

	public final void setRouteID(final String newValue) throws SQLException {
		this.routeID = newValue;
		notifyUpdateIlr(8, true, true);
	}

	public final void setRouteIDNull() throws SQLException {
		this.routeID = null;
		notifyUpdateIlr(8, true, true);
	}

	public final void setSlipDesc(final String newValue) throws SQLException {
		this.slipDesc = newValue;
		notifyUpdateIlr(9, true, true);
	}

	public final void setSlipDescNull() throws SQLException {
		this.slipDesc = null;
		notifyUpdateIlr(9, true, true);
	}

	protected void set(final IlrDbObject object) {
		final EwayObject obj2 = (EwayObject) object;
		this.assoEnt = obj2.assoEnt;
		setModification(0);
		this.assoEway = obj2.assoEway;
		setModification(1);
		this.inhibition = obj2.inhibition;
		setModification(3);
		this.objType = obj2.objType;
		setModification(5);
		this.refPoint = obj2.refPoint;
		this.flagRefPointNull = obj2.flagRefPointNull;
		setModification(6);
		this.roadName = obj2.roadName;
		setModification(7);
		this.routeID = obj2.routeID;
		setModification(8);
		this.slipDesc = obj2.slipDesc;
		setModification(9);
	}

	public final String getAssoEnt() {
		return this.assoEnt;
	}

	public final boolean isAssoEntNull() {
		return (getAssoEnt() == null);
	}

	public final String getAssoEway() {
		return this.assoEway;
	}

	public final boolean isAssoEwayNull() {
		return (getAssoEway() == null);
	}

	public final int getInhibition() {
		return this.inhibition;
	}

	public final String getObjType() {
		return this.objType;
	}

	public final boolean isObjTypeNull() {
		return (getObjType() == null);
	}

	public final float getRefPoint() {
		return this.refPoint;
	}

	public final boolean isRefPointNull() {
		return this.flagRefPointNull;
	}

	public final String getRoadName() {
		return this.roadName;
	}

	public final boolean isRoadNameNull() {
		return (getRoadName() == null);
	}

	public final String getRouteID() {
		return this.routeID;
	}

	public final boolean isRouteIDNull() {
		return (getRouteID() == null);
	}

	public final String getSlipDesc() {
		return this.slipDesc;
	}

	public final boolean isSlipDescNull() {
		return (getSlipDesc() == null);
	}

	public final int getDir() {
		final Object key = getReference().getKeys()[0];
		return ((Number) key).intValue();
	}

	public final String getObjID() {
		final Object key = getReference().getKeys()[1];
		return ((String) key);
	}

	public String getEwayLabName() {
		return ewayLabName;
	}

	public void setEwayLabName(String ewayLabName) {
		this.ewayLabName = ewayLabName;
	}

	public static EwayObject loadObject(final IlrDbDataSource dataSource, final IlrDbReference reference,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		EwayObject instance = null;
		try {
			final EwayObjectSelection selection = new EwayObjectSelection();
			selection.setReference(reference);
			final String query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection,
					dataSource.isColumnQuoted());

			LOG.trace("SQL Statement 1= " + query);

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			if (result.next()) {
				instance = new EwayObject(dataSource, result, true);
				instance = (EwayObject) instance.synchronize(false, withContextNotif);
			}
		} catch (final Exception e) {
			LOG.error("Exception caught on loadObject(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught on loadObject() while closing connection: " + e.getMessage(), e);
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
			LOG.trace("SQL Statement 2= " + query);
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final EwayObject instance = new EwayObject(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("Exception caught on loadObjects(): " + e.getMessage(), e);
		} finally {
			try {
				stmt.close();
				result.close();
			} catch (final Exception e) {
				LOG.error("Exception caught on loadObjects() while closing connection: " + e.getMessage(), e);
			}
		}

		return loadedObjects;
	}

	public static Vector synchronizeObjects(final IlrDbDataSource dataSource, final EwayObjectSelection selection,
			final boolean withContextNotif) throws SQLException {
		final Vector oldObjects = dataSource.getObjects("EwayObject");
		final Vector loadedObjects = loadObjects(dataSource, selection, withContextNotif);

		for (int i = 0; i < oldObjects.size(); ++i) {
			final IlrDbObject object = (IlrDbObject) oldObjects.elementAt(i);
			if (!(loadedObjects.contains(object))) {
				object.notifyDeletion(false, withContextNotif);
			}
		}
		return loadedObjects;
	}

	public static EwayObject insertObject(final IlrDbDataSource dataSource, final boolean withContextNotif,
			final String assoEnt, final String assoEway, final int dir, final int inhibition, final String objId,
			final String objType, final float refPoint, final String roadName, final String routeId,
			final String slipDescription) throws SQLException {
		final EwayObject instance = new EwayObject(dataSource, assoEnt, assoEway, dir, inhibition, objId, objType,
				refPoint, roadName, routeId, slipDescription);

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
		LOG.trace("SQL Statement 3= " + sqlQuery);
		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		while (ite.hasMoreElements()) {
			final EwayObject instance = getObject(dataSource, (IlrDbReference) ite.nextElement());

			if (instance != null) {
				instance.deleteObject(withDBNotification);
			}
		}
	}

	public static EwayObject getObject(final IlrDbDataSource dataSource, final IlrDbReference reference)
			throws SQLException {
		return ((EwayObject) dataSource.getObject(reference));
	}

	public static Vector getObjects(final IlrDbDataSource dataSource, final EwayObjectSelection selection)
			throws SQLException {
		final Vector objects = new Vector();
		final String sqlQuery = IlrDbObject.formatSelectQuery(TABLE_NAME, keyColumnNames, selection,
				dataSource.isColumnQuoted());

		LOG.trace("SQL Statement 4= " + sqlQuery);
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

	public static IlrDbReference formatReference(final int dir, final String objId) {
		final Object[] keys = { new Integer(dir), objId };

		return new IlrDbReference(keys, EwayObject.class);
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
				references.addElement(formatReference(result.getInt("DIR"), result.getString("OBJ_ID")));
			}

		} catch (final Exception e) {
			LOG.error("Exception caught on readReferences(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught on readReferences() while closing connection: " + e.getMessage(), e);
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
				final IlrDbReference ref = formatReference(result.getInt(keyColumnNames[0]),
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
			LOG.error("Exception caught on readAndResolveReferences(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught on readAndResolveReferences() while closing connection: " + e.getMessage(),
						e);
			}
		}

		return objects;
	}

	public String getUpdateQuery() throws SQLException {
		final EwayObjectSelection newValues = new EwayObjectSelection();
		if (this.isModified(0)) {
			newValues.setAssoEnt(getAssoEnt());
		}
		if (this.isModified(1)) {
			newValues.setAssoEway(getAssoEway());
		}
		if (this.isModified(3)) {
			newValues.setInhibition(getInhibition());
		}
		if (this.isModified(5)) {
			newValues.setObjType(getObjType());
		}
		if (this.isModified(6)) {
			if (isRefPointNull()) {
				newValues.setRefPointNull();
			} else {
				newValues.setRefPoint(this.getRefPoint());
			}
		}
		if (this.isModified(7)) {
			newValues.setRoadName(getRoadName());
		}
		if (this.isModified(8)) {
			newValues.setRouteID(getRouteID());
		}
		if (this.isModified(9)) {
			newValues.setSlipDesc(getSlipDesc());
		}
		final EwayObjectSelection whereClause = new EwayObjectSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatUpdateQuery(TABLE_NAME, newValues, whereClause);
	}

	public String getDeleteQuery() throws SQLException {
		final EwayObjectSelection whereClause = new EwayObjectSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatDeleteQuery(TABLE_NAME, whereClause);
	}

	public String getInsertQuery() throws SQLException {
		final EwayObjectSelection attribValues = new EwayObjectSelection();
		attribValues.setReference(getReference());
		attribValues.setAssoEnt(getAssoEnt());
		attribValues.setAssoEway(getAssoEway());
		attribValues.setInhibition(getInhibition());
		attribValues.setObjType(getObjType());

		if (isRefPointNull()) {
			attribValues.setRefPointNull();
		} else {
			attribValues.setRefPoint(this.getRefPoint());
		}

		attribValues.setRoadName(getRoadName());
		attribValues.setRouteID(getRouteID());
		attribValues.setSlipDesc(getSlipDesc());

		return IlrDbObject.formatInsertQuery(TABLE_NAME, attribValues);
	}

	public String toString() {
		final StringBuffer str = new StringBuffer();
		str.append(super.toString()).append(" ( ");
		Object value = null;
		value = getAssoEnt();
		str.append("asso_ent").append("=").append((value == null) ? "null" : value);
		str.append(" , ");
		value = getAssoEway();
		str.append("asso_eway").append("=").append((value == null) ? "null" : value);
		str.append(" , ");
		str.append("dir").append("=").append(getDir());
		str.append(" , ");
		str.append("inhibition").append("=").append(getInhibition());
		str.append(" , ");
		value = getObjID();
		str.append("obj_id").append("=").append((value == null) ? "null" : value);
		str.append(" , ");
		value = getObjType();
		str.append("obj_type").append("=").append((value == null) ? "null" : value);
		str.append(" , ");
		str.append("ref_point").append("=").append(this.getRefPoint());
		str.append(" , ");
		value = getRoadName();
		str.append("road_name").append("=").append((value == null) ? "null" : value);
		str.append(" , ");
		value = getRouteID();
		str.append("route_id").append("=").append((value == null) ? "null" : value);
		str.append(" , ");
		value = getSlipDesc();
		str.append("slip_desc").append("=").append((value == null) ? "null" : value);
		str.append(" ) ");

		return str.toString();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#hashCode()
	 */
	// TODO: Check "Dir" and "ObjID" which is not included here
	public int hashCode() {
		int result = 1;
		result = HASHCODE_PRIME * result + ((this.assoEnt == null) ? 0 : this.assoEnt.hashCode());
		result = HASHCODE_PRIME * result + ((this.assoEway == null) ? 0 : this.assoEway.hashCode());
		result = HASHCODE_PRIME * result + (this.flagRefPointNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + this.inhibition;
		result = HASHCODE_PRIME * result + ((this.objType == null) ? 0 : this.objType.hashCode());
		result = HASHCODE_PRIME * result + Float.floatToIntBits(this.refPoint);
		result = HASHCODE_PRIME * result + ((this.roadName == null) ? 0 : this.roadName.hashCode());
		result = HASHCODE_PRIME * result + ((this.routeID == null) ? 0 : this.routeID.hashCode());
		result = HASHCODE_PRIME * result + ((this.slipDesc == null) ? 0 : this.slipDesc.hashCode());

		return result;
	}

	public boolean equals(final Object object) {
		if (this == object)
			return true;

		if (!(object instanceof EwayObject)) {
			return false;
		}

		final EwayObject obj2 = (EwayObject) object;
		return ((isAssoEntNull() && obj2.isAssoEntNull()) || (getAssoEnt().equals(obj2.getAssoEnt())))
				&& ((isAssoEwayNull() && obj2.isAssoEwayNull()) || (getAssoEway().equals(obj2.getAssoEway())))
				&& (getInhibition() == obj2.getInhibition())
				&& ((isObjTypeNull() && obj2.isObjTypeNull()) || (getObjType().equals(obj2.getObjType())))
				&& ((isRefPointNull() && obj2.isRefPointNull()) || (getRefPoint() == obj2.getRefPoint()))
				&& ((isRoadNameNull() && obj2.isRoadNameNull()) || (getRoadName().equals(obj2.getRoadName())))
				&& ((isRouteIDNull() && obj2.isRouteIDNull()) || (getRouteID().equals(obj2.getRouteID())))
				&& ((isSlipDescNull() && obj2.isSlipDescNull()) || (getSlipDesc().equals(obj2.getSlipDesc())));
	}

	public static Vector getAllObjectsOnEway(final IlrDbDataSource dataSource, final EwayObjectSelection selection,
			final boolean withContextNotif, final int dir, String roadName) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		Vector loadedObjects = new Vector();
		String query = null;

		try {
			String sortMode = "";
			if (dir == 1) {
				sortMode = "desc";
			} else {
				sortMode = "";
			}

			if (ExpresswayName.CTE.equals(roadName) || ExpresswayName.TUN.equals(roadName)) {
				StringBuffer strBuf = new StringBuffer(
						"SELECT ASSO_ENT, ASSO_EWAY, DIR, INHIBITION, OBJ_ID, OBJ_TYPE, REF_POINT, ROAD_NAME, ROUTE_ID, SLIP_DESC FROM ");
				strBuf.append(TABLE_NAME);
				strBuf.append(" where dir=");
				strBuf.append(dir);
				strBuf.append(" and road_name in ('CTE','TUN')");
				strBuf.append(" union select a.ASSO_ENT, a.ASSO_EWAY, a.DIR, a.INHIBITION, a.OBJ_ID, a.OBJ_TYPE, b.REF_POINT, a.ROAD_NAME, a.ROUTE_ID, a.SLIP_DESC");
				strBuf.append(" from ");
				strBuf.append(TABLE_NAME);
				strBuf.append(" a, ");
				strBuf.append(TABLE_NAME);
				strBuf.append(" b where a.dir=");
				strBuf.append(dir);
				strBuf.append(" and b.dir=");
				strBuf.append(dir);
				strBuf.append(" and a.asso_eway in ('CTE','TUN')");
				strBuf.append(" and a.asso_ent=b.obj_id order by ref_point ");
				strBuf.append(sortMode);
				query = String.valueOf(strBuf);
			} else {
				StringBuffer strBuf = new StringBuffer(
						"SELECT ASSO_ENT, ASSO_EWAY, DIR, INHIBITION, OBJ_ID, OBJ_TYPE, REF_POINT, ROAD_NAME, ROUTE_ID, SLIP_DESC FROM ");
				strBuf.append(TABLE_NAME);
				strBuf.append(" where dir=");
				strBuf.append(dir);
				strBuf.append(" and road_name ='");
				strBuf.append(roadName);
				strBuf.append("'");
				strBuf.append(" union select a.ASSO_ENT, a.ASSO_EWAY, a.DIR, a.INHIBITION, a.OBJ_ID, a.OBJ_TYPE, b.REF_POINT, a.ROAD_NAME, a.ROUTE_ID, a.SLIP_DESC");
				strBuf.append(" from ");
				strBuf.append(TABLE_NAME);
				strBuf.append(" a, ");
				strBuf.append(TABLE_NAME);
				strBuf.append(" b where a.dir=");
				strBuf.append(dir);
				strBuf.append(" and b.dir=");
				strBuf.append(dir);
				strBuf.append(" and a.asso_eway='");
				strBuf.append(roadName);
				strBuf.append("' and a.asso_ent=b.obj_id order by ref_point ");
				strBuf.append(sortMode);

				query = String.valueOf(strBuf);
			}

			LOG.debug("Query = " + query);

			stmt = dataSource.getStatement();
			EwayObject instance;
			for (result = stmt.executeQuery(query); result.next(); loadedObjects.addElement(instance))
				instance = new EwayObject(dataSource, result, true);

		} catch (Exception e) {
			LOG.error("Exception caught on getAllObjectsOnEway(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (Exception e) {
				LOG.error("Exception caught on getAllObjectsOnEway(): " + e.getMessage(), e);
			}
		}
		return loadedObjects;

	}

	public static Vector getAllUpstreamObj(final IlrDbDataSource dataSource, final EwayObjectSelection selection,
			final boolean withContextNotif, final float ref_point, final int dir, String roadName,
			final String laneBloackage, final String raw_obj_type, final boolean inSameLane) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		String tempRoadName = roadName;
		final Vector loadedObjects = new Vector();
		try {
			String query;
			String sortMode = "";
			String relation = "";
			final String obj_type = getObjTypes(raw_obj_type);

			if (dir == 1) {
				sortMode = "desc";
				relation = "<=";
			} else {
				sortMode = "";
				relation = ">=";
			}

			if ((ExpresswayName.CTE.equals(roadName)) || (ExpresswayName.TUN.equals(roadName))) {
				tempRoadName = "CTE%') or (\"ROAD_NAME\" LIKE '%TUN";
			}

			if (inSameLane) {
				query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames,
						selection, dataSource.isColumnQuoted())).append(" WHERE ( ( \"DIR\" = '").append(dir)
						.append("' ) AND ( \"OBJ_ID\" LIKE '%").append(laneBloackage)
						.append("' ) AND (( \"OBJ_TYPE\" = '").append(obj_type)
						.append("' )) AND ( \"ROAD_NAME\" LIKE '%").append(tempRoadName)
						.append("%') AND ( \"REF_POINT\"").append(relation).append("'").append(ref_point)
						.append("' ) ) ORDER by \"REF_POINT\" ").append(sortMode));
			} else {
				query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames,
						selection, dataSource.isColumnQuoted())).append(" WHERE ( ( \"DIR\" = '").append(dir)
						.append("' ) AND ( \"OBJ_TYPE\" = '").append(obj_type)
						.append("' ) AND (( \"ROAD_NAME\" LIKE '%").append(tempRoadName)
						.append("%')) AND ( \"REF_POINT\"").append(relation).append("'").append(ref_point));

				if ((roadName.equals("CTE")) || (roadName.equals("TUN"))) {
					query = query + "' AND ASSO_ENT IS NULL )) ORDER by \"REF_POINT\" ";
				} else {
					query = query + "' ) ) ORDER by \"REF_POINT\" ";
				}
				query = query + sortMode;
			}

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final EwayObject instance = new EwayObject(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);

				if (EquipmentType.LUS.equals(instance.getObjType())) {
					if (instance.getAssoEnt() == null) {
						loadedObjects.addElement(syncObject);
					}
				}

				if (EquipmentType.TED.equals(instance.getObjType())) {
					if (instance.getAssoEnt() == null) {
						loadedObjects.addElement(syncObject);
					}
				}

				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("Exception caught on getAllUpstreamObj(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught on getAllUpstreamObj(): " + e.getMessage(), e);
			}
		}
		return loadedObjects;
	}

	public static Vector getAffectedEntrances(IlrDbDataSource dataSource, final EwayObjectSelection selection,
			final boolean withContextNotif, final int dir, final String roadName, final float refPoint,
			final float congtEndPoint) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		if (dataSource == null) {
			dataSource = (new DbSource()).getDbSource();
		}
		try {
			if (!dataSource.isConnected()) {
				dataSource.connect();
			}
			String query;
			String sortMode = "";
			String relation1 = "";
			String relation2 = "";

			if (dir == 1) {
				sortMode = "desc";
				relation1 = "<=";
				relation2 = ">";
			} else {
				sortMode = "";
				relation1 = ">=";
				relation2 = "<";
			}
			query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection,
					dataSource.isColumnQuoted())).append(" WHERE  \"OBJ_TYPE\" = 'ENT' AND \"DIR\" = ").append(dir)
					.append(" AND \"ROAD_NAME\" = '").append(roadName).append("' AND  \"REF_POINT\"").append(relation1)
					.append(refPoint));

			if (congtEndPoint > 0) {
				query = query + " AND \"REF_POINT\"" + relation2 + congtEndPoint;

			}
			query = query + (" ORDER by \"REF_POINT\"");
			query = query + sortMode;

			LOG.debug("query = " + query);
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final EwayObject instance = new EwayObject(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);

				if (congtEndPoint <= 0) {
					break;
				}
			}

		} catch (final Exception e) {
			LOG.error("Exception caught on getAffectedEntrances(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught on getAffectedEntrances(): " + e.getMessage(), e);
			}
		}
		return loadedObjects;
	}

	public static float getRefPoint(final IlrDbDataSource dataSource, final EwayObjectSelection selection,
			final boolean withContextNotif, final String objId) throws SQLException {
		float ref;
		Statement stmt = null;
		ResultSet result = null;
		Vector loadedObjects = new Vector();
		try {
			final String query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames,
					selection, dataSource.isColumnQuoted())).append(" WHERE \"OBJ_ID\" = '").append(objId).append("'"));

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			// YL
			// LOG.trace("YL111_query" + query);
			// LOG.trace("YL111_stmt" + stmt);

			loadedObjects = new Vector();
			while (result.next()) {
				final EwayObject instance = new EwayObject(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}
		} catch (final Exception e) {
			LOG.error("Exception caught on getRefPoint(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught on getRefPoint() while closing connection: " + e.getMessage(), e);
			}

		}

		if (loadedObjects.elementAt(0) == null) {
			ref = 99.989998F;
		} else {
			ref = ((EwayObject) loadedObjects.elementAt(0)).getRefPoint();
		}

		return ref;
	}

	public static Vector getObjs(final IlrDbDataSource dataSource, final EwayObjectSelection selection,
			final boolean withContextNotif, final int dir, String roadName, final String obj_type) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		String tempRoadName = roadName;
		final Vector loadedObjects = new Vector();

		try {
			String sortMode = "";
			if (dir == 1) {
				sortMode = "desc";
			} else {
				sortMode = "";
			}

			if ((ExpresswayName.CTE.equals(roadName)) || (ExpresswayName.TUN.equals(roadName))) {
				tempRoadName = "CTE%') OR ( \"ROAD_NAME\" LIKE '%TUN";
			}

			final String query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames,
					selection, dataSource.isColumnQuoted())).append(" WHERE ( ( DIR = ").append(dir)
					.append(") AND ( OBJ_TYPE = '").append(obj_type).append("' ) AND (( ROAD_NAME LIKE '%")
					.append(tempRoadName).append("' )) ) ORDER by REF_POINT ").append(sortMode));

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final EwayObject instance = new EwayObject(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("Exception caught on getObjs(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught on getObjs() while closing: " + e.getMessage(), e);
			}
		}

		return loadedObjects;
	}

	public static Vector getAllExits(final IlrDbDataSource dataSource, final EwayObjectSelection selection,
			final boolean withContextNotif, final int dir, String roadName) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		String tempRoadName = roadName;
		String exceptionConditions = "";
		
		final Vector loadedObjects = new Vector();
		try {
			String sortMode = "";
			if (dir == 1) {
				sortMode = "desc";
			} else {
				sortMode = "";
			}

			if ((ExpresswayName.CTE.equals(roadName)) || (ExpresswayName.TUN.equals(roadName))) {
				tempRoadName = "CTE%') OR ( \"ROAD_NAME\" LIKE '%TUN";
				// Added by Tian He, @ 2014-11-04 after TT187 migration...
				 // for CTE, the "KG JAVA TUNNEL" and "CHIN SWEE TUNNEL" should not be fetched as displaying exit,
				 // Their existance are necessary, because TEM use it to keep the in tunnel reference point.
				exceptionConditions = "AND ( OBJ_ID not in ('kbexi_tunnkgjava','kbexi_tunnchinswee','kbexi_tunskgjava','kbexi_tunschinswee')) ";
			}

			final String query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames,
					selection, dataSource.isColumnQuoted())).append(" WHERE ( ( DIR = ").append(dir)
					.append(") AND ( OBJ_TYPE = 'EXI' ) AND (( ROAD_NAME LIKE '%").append(tempRoadName)
					.append("' )) ").append(exceptionConditions).append(" ) ORDER by \"REF_POINT\" ").append(sortMode));

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final EwayObject instance = new EwayObject(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}
		} catch (final Exception e) {
			LOG.error("Exception caught on getAllExits(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught on getAllExits() while closing connection: " + e.getMessage(), e);
			}
		}

		return loadedObjects;
	}

	public static String getObjTypes(final String obj_type) {
		final char[] ch = obj_type.toCharArray();
		int num = 0;

		for (int i = 0; i < ch.length; ++i) {
			if (ch[i] == '&') {
				++num;
			}
		}

		final StringTokenizer st = new StringTokenizer(obj_type, "&");
		final StringBuffer s = new StringBuffer();

		if (num == 0) {
			return obj_type;
		}

		for (int i = 0; i <= num; ++i) {
			if (i == 0) {
				s.append(st.nextToken());
			} else {
				s.append("' or \"OBJ_TYPE\" = '").append(st.nextToken());
			}
		}
		return s.toString();
	}

	public static Vector getRelevantTTDList(final IlrDbDataSource dataSource, final EwayObjectSelection selection,
			final boolean withContextNotif, final TEMEvent event) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();

		try {
			final int dir = event.getDir();
			String assoEway = event.getRoadName();
			final String assoEntrance = event.getLocDetail();

			if ((ExpresswayName.CTE.equals(assoEway)) || (ExpresswayName.TUN.equals(assoEway))) {
				assoEway = "%CTE%' OR \"ASSO_EWAY\" LIKE '%TUN%";
			}

			final String query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames,
					selection, dataSource.isColumnQuoted())).append(" where ((dir='").append(dir)
					.append("') and (asso_eway like '").append(assoEway).append("') and (asso_ent='")
					.append(assoEntrance).append("'))"));

			LOG.debug("getRelevantTTDList:query = " + query);
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final EwayObject instance = new EwayObject(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("Exception caught on getRelevantTTDList(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught on getRelevantTTDList() while closing connection: " + e.getMessage(), e);
			}
		}

		return loadedObjects;
	}

	public static Vector getRelevantTEPList(final IlrDbDataSource dataSource, final EwayObjectSelection selection,
			final boolean withContextNotif, final TEMEvent event) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();

		try {
			final int dir = event.getDir();
			String roadName = event.getRoadName();
			final String assoEntrance = event.getLocDetail();

			if ((ExpresswayName.CTE.equals(roadName)) || (ExpresswayName.TUN.equals(roadName))) {
				roadName = "CTE' OR \"ROAD_NAME\" = 'TUN";
			}

			final String query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames,
					selection, dataSource.isColumnQuoted())).append(" where ((dir='").append(dir)
					.append("') and (ROAD_NAME = '").append(roadName).append("') and (asso_ent='").append(assoEntrance)
					.append("'))"));

			LOG.debug("getRelevantTEPList:query = " + query);
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final EwayObject instance = new EwayObject(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("Exception caught on getRelevantTEPList(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught on getRelevantTEPList() while closing connection: " + e.getMessage(), e);
			}
		}

		return loadedObjects;
	}

	public static Vector loadObjectsForGUI(final IlrDbDataSource dataSource, final boolean objStartWithKB)
			throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			String temp = " where obj_id not like 'kb%'";
			if (objStartWithKB) {
				temp = " where obj_id like 'kb%'";
			}
			final String query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, new EwayObjectSelection(),
					dataSource.isColumnQuoted()) + temp;

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final EwayObject instance = new EwayObject(dataSource, result, true);
				loadedObjects.addElement(instance);
			}
		} catch (final Exception e) {
			LOG.error("Exception caught on loadObjectsForGUI(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught on loadObjectsForGUI() while closing connection: " + e.getMessage(), e);
			}

		}

		return loadedObjects;
	}

	public static Vector loadObjectsWithObjtype(final IlrDbDataSource dataSource, final String objType)
			throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final String temp = String.valueOf(new StringBuffer(" where obj_type like '").append(objType).append("'"));

			final String query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, new EwayObjectSelection(),
					dataSource.isColumnQuoted()) + temp;

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final EwayObject instance = new EwayObject(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, true);
				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("Exception caught on loadObjectsWithObjtype(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught on loadObjectsWithObjtype() while closing connection: " + e.getMessage(), e);
			}
		}

		return loadedObjects;
	}

	public final void setDir(final int dir) throws SQLException {
		setReference(formatReference(dir, getObjID()));

		notifyUpdateIlr(10, true, true);
	}

	public final void setObjID(final String objID) throws SQLException {
		setReference(formatReference(getDir(), objID));

		notifyUpdateIlr(11, true, true);
	}

	public static int getPicCode(String eqtID, TEMEventDetail event) {
		String road_name = event.getRoadName();
		int dir = event.getDir();
		IlrDbDataSource dbSource = null;
		ResultSet rs = null;
		int count = -1;
		float upPointKM = event.getUpPointKm();
		int eventTypeCode = event.getType();
		int eventSubTypeCode = event.getTypeDetail();
		int temp = 4;

		if (eventTypeCode == EventType.ACCIDENT) {
			temp = 6;
		} else if (eventTypeCode == EventType.VEHICLE_BREAKDOWN) {
			temp = 41;
		} else if (eventTypeCode == EventType.HEAVY_TRAFFIC) {
			temp = 5;
		} else if (eventTypeCode == EventType.ROADWORK) {
			if (eventSubTypeCode == 0 || eventSubTypeCode == 1 || eventSubTypeCode == 4) {
				temp = 4;
			} else {
				temp = 7;
			}
		} else {
			temp = 4;
		}

		if (event.getDnPointKm() == event.getUpPointKm() && event.getQLength() > (float) 0) {
			upPointKM = event.getUpPointKm() + (float) (dir * 2 - 3) * event.getQLength();
		}

		if (event.getLocCode() == 0 && event.isTotalClosure()) {
			String sqlString = String.valueOf(new StringBuffer("SELECT COUNT(*) CNT FROM ").append(TABLE_NAME)
					.append(" a, ").append(TABLE_NAME).append(" b,").append(TABLE_NAME)
					.append(" c WHERE a.road_name='").append(road_name).append("' AND a.dir=").append(dir)
					.append(" AND b.obj_id='").append(eqtID).append("'"));
			sqlString = sqlString
					.concat(" AND INSTR(a.asso_eway,b.road_name||'/'||b.dir)>0 AND c.road_name=a.road_name AND c.dir=a.dir AND c.obj_type='EXI' AND (c.ref_point BETWEEN ");

			if (dir == 1) {
				sqlString = String.valueOf(new StringBuffer(sqlString).append(" a.ref_point AND ").append(upPointKM)
						.append(")"));
			} else {
				sqlString = String.valueOf(new StringBuffer(sqlString).append(upPointKM).append(" and a.ref_point)"));
			}

			try {
				dbSource = (new DbSource()).getDbSource();
				rs = dbSource.executeSelectQuery(sqlString);
				while (rs.next()) {
					count = rs.getInt("CNT");
				}

			} catch (Exception sqle) {
				LOG.error("sqlString=" + sqlString);
				LOG.error("Exception caught on getPicCode():", sqle);
			} finally {
				try {
					rs.close();
					dbSource.disconnect();
					if (TEMPpty.logLevel <= 2) {
						DbSource.dbClosedCount2++;
					}
					LOG.trace("DbSource Closed count:" + DbSource.dbClosedCount2);
				} catch (Exception exc) {
					LOG.trace("Exception in Config " + exc.getMessage(), exc);
				}
			}

			if (count == 0) {
				temp = 20;
			}
		}
		return temp;
	}

	/**
	 * To get the Picto-gram for EWAY incident.
	 * This function is created because Adjoining EWAY should not be considering total closure case.
	 * 
	 * This is a fixes for Bugzilla Ticket 18805 or Work Order:IT/15/10000109
	 * 
	 * @author Tian He @ 2015/07/06
	 * @param eqtID
	 * @param event
	 * @return
	 */
	public static int getAdjEwayPicCode(String eqtID, TEMEventDetail event) {
		int eventTypeCode = event.getType();
		int eventSubTypeCode = event.getTypeDetail();
		int temp = 4;

		if (eventTypeCode == EventType.ACCIDENT) {
			temp = 6;
		} else if (eventTypeCode == EventType.VEHICLE_BREAKDOWN) {
			temp = 41;
		} else if (eventTypeCode == EventType.HEAVY_TRAFFIC) {
			temp = 5;
		} else if (eventTypeCode == EventType.ROADWORK) {
			if (eventSubTypeCode == 0 || eventSubTypeCode == 1 || eventSubTypeCode == 4) {
				temp = 4;
			} else {
				temp = 7;
			}
		} else {
			temp = 4;
		}

		return temp;
	}

	public static Vector getAffectedTIDforEa(IlrDbDataSource dataSource, EaObjectSelection eaObjectSelection,
			boolean b, String exitName) {
		Vector exitKmMark = new Vector();
		return getAffectedTIDforEa(dataSource, eaObjectSelection, b, exitName, exitKmMark);
	}

	public static Vector getAffectedTIDforEa(IlrDbDataSource dataSource, EaObjectSelection eaObjectSelection,
			boolean b, String exitName, Vector exitKmMark) {
		// YL
		LOG.debug("Entering getAffectedTIDforEa. ExitName=" + exitName + ", exitKmMark=" + exitKmMark);

		Statement stmt = null;
		ResultSet result = null;
		Vector loadedObjects = new Vector();
		String query = null;
		try {
			StringBuffer strBuf = new StringBuffer(
					"SELECT a.REF_POINT \"EXIT_REF_POINT\", b.ASSO_ENT, b.ASSO_EWAY, b.DIR, b.INHIBITION, b.OBJ_ID, b.OBJ_TYPE, b.REF_POINT, b.ROAD_NAME, b.ROUTE_ID, b.SLIP_DESC FROM ");
			strBuf.append(TABLE_NAME + " a, " + TABLE_NAME + " b");
			strBuf.append(" WHERE a.OBJ_ID = '");
			strBuf.append(exitName.trim());
			strBuf.append("' AND a.dir = b.dir AND DECODE (a.road_name, 'TUN', 'CTE', a.road_name) = DECODE (b.road_name, 'TUN', 'CTE', b.road_name) AND DECODE (a.dir, 1, a.ref_point, b.ref_point) > DECODE (a.dir, 1, b.ref_point, a.ref_point ) AND b.obj_type in ('"
					+ EquipmentType.EXI + "','" + EquipmentType.TIP + "'");
			if (!TEMPpty.disabledExistingVMS) {
				strBuf.append(",'" + EquipmentType.TID + "'");
			}
			strBuf.append(")");
			strBuf.append(" ORDER BY b.ref_point * DECODE (a.dir, 1, -1, 1) ASC");

			stmt = dataSource.getStatement();

			query = strBuf.toString();
			LOG.debug("getAffectedTIDforEa:query = " + query);

			result = stmt.executeQuery(query);

			EwayObject instance;
			for (result = stmt.executeQuery(query); result.next(); loadedObjects.addElement(instance)) {
				instance = new EwayObject(dataSource, result, true);
				if (exitKmMark.size() == 0) {
					exitKmMark.add(Float.valueOf(result.getFloat("EXIT_REF_POINT")));
				}
			}

		} catch (Exception e) {
			LOG.error("Exception caught on getAffectedTIDforEa(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (Exception e) {
				LOG.error("Exception caught on getAffectedTIDforEa(): " + e.getMessage(), e);
			}
		}

		return loadedObjects;
	}

	public int compareTo(Object arg0) {
		int result = -1;
		EwayObject ewayObj = (EwayObject) arg0;

		if (this.refPoint > ewayObj.getRefPoint()) {
			result = 1;
		} else if (this.refPoint == ewayObj.getRefPoint()) {
			result = 0;
		} else if (this.refPoint < ewayObj.getRefPoint()) {
			result = -1;
		}

		return result;
	}
}