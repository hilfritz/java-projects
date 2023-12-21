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

/**
 * Arterial Road object.
 */
public class ARObject extends TEMDbObject {
	private static final Log LOG = LogFactory.getLog(ARObject.class);

	private int ciFlag;
	private boolean flagCiFlagNull = false;
	private String phaseID;
	private String regionName;
	private int saID;
	private boolean flagSaIDNull = false;
	private int siteID;
	private boolean flagSiteIDNull = false;
	private int ssID;
	private boolean flagSsIDNull = false;
	private int travelTime;
	private boolean flagTravelTimeNull = false;

	private static final String TABLENAME = "DBO.ROUTE";

	private static final String[] keyColumnNames = { "ROUTE_ID", "SEQ_ID" };

	private static final String[] columnNames = { "CI_FLAG", "PHASE_ID", "REGION_NAME", "ROUTE_ID", "SA_ID", "SEQ_ID",
			"SITE_ID", "SS_ID", "TRAVEL_TIME" };

	/**
	 * DO NOT USE THIS CONSTRUCTOR - For testing only.
	 */
	protected ARObject(final IlrDbDataSource dataSource, final String namespace) {
		super(dataSource);
		// tableName = "";
		// if (StringUtils.isNotEmpty(namespace)) {
		// tableName = namespace + ".";
		// }
		// tableName += "ROUTE";
		// LOG.info("TEST ARObject: using tablename=" + tableName);
	}

	protected ARObject(final IlrDbDataSource dataSource, final ResultSet result, final boolean withRefSetting)
			throws SQLException {
		super(dataSource);
		if (withRefSetting) {
			setReference(formatReference(result.getInt("ROUTE_ID"), result.getInt("SEQ_ID")));
		}

		this.ciFlag = result.getInt("CI_FLAG");
		this.flagCiFlagNull = result.wasNull();
		this.phaseID = result.getString("PHASE_ID");
		this.regionName = result.getString("REGION_NAME");
		this.saID = result.getInt("SA_ID");
		this.flagSaIDNull = result.wasNull();
		this.siteID = result.getInt("SITE_ID");
		this.flagSiteIDNull = result.wasNull();
		this.ssID = result.getInt("SS_ID");
		this.flagSsIDNull = result.wasNull();
		this.travelTime = result.getInt("TRAVEL_TIME");
		this.flagTravelTimeNull = result.wasNull();
	}

	public ARObject(final IlrDbDataSource dataSource, final int ciFlag, final String phaseID, final String regionName,
			final int routeID, final int saID, final int seqID, final int siteID, final int ssID, final int travelTime)
			throws SQLException {
		super(dataSource);
		setReference(formatReference(routeID, seqID));

		this.ciFlag = ciFlag;
		this.phaseID = phaseID;
		this.regionName = regionName;
		this.saID = saID;
		this.siteID = siteID;
		this.ssID = ssID;
		this.travelTime = travelTime;
	}

	public final void setCiFlag(final int newValue) {
		this.ciFlag = newValue;
		this.flagCiFlagNull = false;
		notifyUpdateIlr(0, true, true);
	}

	public final void setCiFlagNull() {
		this.ciFlag = 0;
		this.flagCiFlagNull = true;
		notifyUpdateIlr(0, true, true);
	}

	public final void setPhaseID(final String newValue) {
		this.phaseID = newValue;
		notifyUpdateIlr(1, true, true);
	}

	public final void setPhaseIDNull() {
		this.phaseID = null;
		notifyUpdateIlr(1, true, true);
	}

	public final void setRegionName(final String newValue) {
		this.regionName = newValue;
		notifyUpdateIlr(2, true, true);
	}

	public final void setRegionNameNull() {
		this.regionName = null;
		notifyUpdateIlr(2, true, true);
	}

	public final void setSaID(final int newValue) {
		this.saID = newValue;
		this.flagSaIDNull = false;
		notifyUpdateIlr(4, true, true);
	}

	public final void setSaIDNull() {
		this.saID = 0;
		this.flagSaIDNull = true;
		notifyUpdateIlr(4, true, true);
	}

	public final void setSiteID(final int newValue) {
		this.siteID = newValue;
		this.flagSiteIDNull = false;
		notifyUpdateIlr(6, true, true);
	}

	public final void setSiteIDNull() {
		this.siteID = 0;
		this.flagSiteIDNull = true;
		notifyUpdateIlr(6, true, true);
	}

	public final void setSsID(final int newValue) {
		this.ssID = newValue;
		this.flagSsIDNull = false;
		notifyUpdateIlr(7, true, true);
	}

	public final void setSsIDNull() {
		this.ssID = 0;
		this.flagSsIDNull = true;
		notifyUpdateIlr(7, true, true);
	}

	public final void setTravelTime(final int newValue) {
		this.travelTime = newValue;
		this.flagTravelTimeNull = false;
		notifyUpdateIlr(8, true, true);
	}

	public final void setTravelTimeNull() {
		this.travelTime = 0;
		this.flagTravelTimeNull = true;
		notifyUpdateIlr(8, true, true);
	}

	protected final void set(final IlrDbObject object) {
		final ARObject obj2 = (ARObject) object;
		this.ciFlag = obj2.ciFlag;
		this.flagCiFlagNull = obj2.flagCiFlagNull;
		setModification(0);
		this.phaseID = obj2.phaseID;
		setModification(1);
		this.regionName = obj2.regionName;
		setModification(2);
		this.saID = obj2.saID;
		this.flagSaIDNull = obj2.flagSaIDNull;
		setModification(4);
		this.siteID = obj2.siteID;
		this.flagSiteIDNull = obj2.flagSiteIDNull;
		setModification(6);
		this.ssID = obj2.ssID;
		this.flagSsIDNull = obj2.flagSsIDNull;
		setModification(7);
		this.travelTime = obj2.travelTime;
		this.flagTravelTimeNull = obj2.flagTravelTimeNull;
		setModification(8);
	}

	public final int getCiFlag() {
		return this.ciFlag;
	}

	public final boolean isCiFlagNull() {
		return this.flagCiFlagNull;
	}

	public final String getPhaseID() {
		return this.phaseID;
	}

	public final boolean isPhaseIDNull() {
		return (getPhaseID() == null);
	}

	public final String getRegionName() {
		return this.regionName;
	}

	public final boolean isRegionNameNull() {
		return (getRegionName() == null);
	}

	public final int getSaID() {
		return this.saID;
	}

	public final boolean isSaIDNull() {
		return this.flagSaIDNull;
	}

	public final int getSiteID() {
		return this.siteID;
	}

	public final boolean isSiteIDNull() {
		return this.flagSiteIDNull;
	}

	public final int getSsID() {
		return this.ssID;
	}

	public final boolean isSsIDNull() {
		return this.flagSsIDNull;
	}

	public final int getTravelTime() {
		return this.travelTime;
	}

	public final boolean isTravelTimeNull() {
		return this.flagTravelTimeNull;
	}

	public final int getRouteID() {
		final Object key = getReference().getKeys()[0];
		return ((Number) key).intValue();
	}

	public final int getSeqID() {
		final Object key = getReference().getKeys()[1];
		return ((Number) key).intValue();
	}

	public static ARObject loadObject(final IlrDbDataSource dataSource, final IlrDbReference reference,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		ARObject instance = null;
		try {
			final ARObjectSelection selection = new ARObjectSelection();
			selection.setReference(reference);
			final String query = IlrDbObject.formatSelectQuery(TABLENAME, columnNames, selection, dataSource
					.isColumnQuoted());
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			if (result.next()) {
				instance = new ARObject(dataSource, result, true);
				instance = (ARObject) instance.synchronize(false, withContextNotif);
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

		return instance;
	}

	public static Vector loadObjects(final IlrDbDataSource dataSource, final ARObjectSelection selection,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final String query = IlrDbObject.formatSelectQuery(TABLENAME, columnNames, selection, dataSource
					.isColumnQuoted());
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);
			while (result.next()) {
				final ARObject instance = new ARObject(dataSource, result, true);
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

	public static Vector synchronizeObjects(final IlrDbDataSource dataSource, final ARObjectSelection selection,
			final boolean withContextNotif) throws SQLException {
		final Vector oldObjects = dataSource.getObjects("ARObject");
		final Vector loadedObjects = loadObjects(dataSource, selection, withContextNotif);

		for (int i = 0; i < oldObjects.size(); ++i) {
			final IlrDbObject object = (IlrDbObject) oldObjects.elementAt(i);
			if (!(loadedObjects.contains(object))) {
				object.notifyDeletion(false, withContextNotif);
			}
		}
		return loadedObjects;
	}

	public static ARObject insertObject(final IlrDbDataSource dataSource, final boolean withContextNotif,
			final int ciFlag, final String phaseID, final String regionName, final int routeID, final int saID,
			final int seqID, final int siteID, final int ssID, final int travelTime) throws SQLException {
		final ARObject instance = new ARObject(dataSource, ciFlag, phaseID, regionName, routeID, saID, seqID, siteID,
				ssID, travelTime);

		instance.notifyCreation(true, withContextNotif);
		return instance;
	}

	public final void deleteObject(final boolean withDBNotification) throws SQLException {
		notifyDeletion(withDBNotification, true);
	}

	public static void deleteObjects(final IlrDbDataSource dataSource, final ARObjectSelection selection,
			final boolean withDBNotification) throws SQLException {
		final String sqlQuery = IlrDbObject.formatSelectQuery(TABLENAME, keyColumnNames, selection, dataSource
				.isColumnQuoted());
		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		while (ite.hasMoreElements()) {
			final ARObject instance = getObject(dataSource, (IlrDbReference) ite.nextElement());

			if (instance != null) {
				instance.deleteObject(withDBNotification);
			}
		}
	}

	public static ARObject getObject(final IlrDbDataSource dataSource, final IlrDbReference reference)
			throws SQLException {
		return ((ARObject) dataSource.getObject(reference));
	}

	public static Vector getObjects(final IlrDbDataSource dataSource, final ARObjectSelection selection)
			throws SQLException {
		final Vector objects = new Vector();
		final String sqlQuery = IlrDbObject.formatSelectQuery(TABLENAME, keyColumnNames, selection, dataSource
				.isColumnQuoted());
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

	public static IlrDbReference formatReference(final int routeID, final int seqID) {
		final Object[] keys = { new Integer(routeID), new Integer(seqID) };

		return new IlrDbReference(keys, ARObject.class);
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
				references.addElement(formatReference(result.getInt("ROUTE_ID"), result.getInt("SEQ_ID")));
			}
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Error while closing the statements", e);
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
				final int routeId = result.getInt(keyColumnNames[0]);
				final int seqId = result.getInt(keyColumnNames[1]);
				if (result.wasNull()) {
					continue;
				}
				final IlrDbReference ref = formatReference(routeId, seqId);

				Object obj = getObject(dataSource, ref);
				if (obj == null) {
					obj = loadObject(dataSource, ref, false);
				}
				if (obj != null) {
					objects.addElement(obj);
				}
			}
		} catch (final Exception e) {
			LOG.error("Exception caught while parsing references: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught while closing db objects: " + e.getMessage(), e);
			}

		}

		return objects;
	}

	public final String getUpdateQuery() throws SQLException {
		final ARObjectSelection newValues = new ARObjectSelection();
		if (this.isModified(0)) {
			if (isCiFlagNull()) {
				newValues.setCiFlagNull();
			} else {
				newValues.setCiFlag(getCiFlag());
			}
		}
		if (this.isModified(1)) {
			newValues.setPhaseID(getPhaseID());
		}
		if (this.isModified(2)) {
			newValues.setRegionName(getRegionName());
		}
		if (this.isModified(4)) {
			if (isSaIDNull()) {
				newValues.setSaIDNull();
			} else {
				newValues.setSaID(getSaID());
			}
		}
		if (this.isModified(6)) {
			if (isSiteIDNull()) {
				newValues.setSiteIDNull();
			} else {
				newValues.setSiteID(getSiteID());
			}
		}
		if (this.isModified(7)) {
			if (isSsIDNull()) {
				newValues.setSsIDNull();
			} else {
				newValues.setSsID(getSsID());
			}
		}
		if (this.isModified(8)) {
			if (isTravelTimeNull()) {
				newValues.setTravelTimeNull();
			} else {
				newValues.setTravelTime(getTravelTime());
			}
		}
		final ARObjectSelection whereClause = new ARObjectSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatUpdateQuery(TABLENAME, newValues, whereClause);
	}

	public final String getDeleteQuery() throws SQLException {
		final ARObjectSelection whereClause = new ARObjectSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatDeleteQuery(TABLENAME, whereClause);
	}

	public final String getInsertQuery() throws SQLException {
		final ARObjectSelection attribValues = new ARObjectSelection();
		attribValues.setReference(getReference());
		if (isCiFlagNull()) {
			attribValues.setCiFlagNull();
		} else {
			attribValues.setCiFlag(getCiFlag());
		}
		attribValues.setPhaseID(getPhaseID());
		attribValues.setRegionName(getRegionName());
		if (isSaIDNull()) {
			attribValues.setSaIDNull();
		} else {
			attribValues.setSaID(getSaID());
		}
		if (isSiteIDNull()) {
			attribValues.setSiteIDNull();
		} else {
			attribValues.setSiteID(getSiteID());
		}
		if (isSsIDNull()) {
			attribValues.setSsIDNull();
		} else {
			attribValues.setSsID(getSsID());
		}
		if (isTravelTimeNull()) {
			attribValues.setTravelTimeNull();
		} else {
			attribValues.setTravelTime(getTravelTime());
		}
		return IlrDbObject.formatInsertQuery(TABLENAME, attribValues);
	}

	private static final int HASHCODE1 = 1231;
	private static final int HASHCODE2 = 1237;
	private static final int HASHCODE_PRIME = 31;

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#hashCode()
	 */
	public final int hashCode() {
		int result = 1;
		result = HASHCODE_PRIME * result + this.ciFlag;
		result = HASHCODE_PRIME * result + (this.flagCiFlagNull ? HASHCODE1 : HASHCODE2);
		result = HASHCODE_PRIME * result + (this.flagSaIDNull ? HASHCODE1 : HASHCODE2);
		result = HASHCODE_PRIME * result + (this.flagSiteIDNull ? HASHCODE1 : HASHCODE2);
		result = HASHCODE_PRIME * result + (this.flagSsIDNull ? HASHCODE1 : HASHCODE2);
		result = HASHCODE_PRIME * result + (this.flagTravelTimeNull ? HASHCODE1 : HASHCODE2);
		result = HASHCODE_PRIME * result + ((this.phaseID == null) ? 0 : this.phaseID.hashCode());
		result = HASHCODE_PRIME * result + ((this.regionName == null) ? 0 : this.regionName.hashCode());
		result = HASHCODE_PRIME * result + this.saID;
		result = HASHCODE_PRIME * result + this.siteID;
		result = HASHCODE_PRIME * result + this.ssID;
		result = HASHCODE_PRIME * result + this.travelTime;
		return result;
	}

	public final String toString() {
		final StringBuffer str = new StringBuffer();
		str.append(super.toString()).append(" ( ");
		Object value = null;
		str.append("ciFlag").append("=").append(getCiFlag());
		str.append(" , ");
		value = getPhaseID();
		str.append("phaseID").append("=").append((value == null) ? "null" : value);
		str.append(" , ");
		value = getRegionName();
		str.append("regionName").append('=').append((value == null) ? "null" : value);
		str.append(" , ").append("routeID").append('=').append(getRouteID());
		str.append(" , ").append("saID").append('=').append(getSaID());
		str.append(" , ").append("seqID").append('=').append(getSeqID());
		str.append(" , ").append("siteID").append('=').append(getSiteID());
		str.append(" , ").append("ssID").append('=').append(getSsID());
		str.append(" , ").append("travelTime").append('=').append(getTravelTime());
		str.append(" ) ");
		return str.toString();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	public final boolean equals(final Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof ARObject)) {
			return false;
		}
		final ARObject other = (ARObject) obj;

		boolean areEquals = true;
		areEquals &= this.flagCiFlagNull == other.flagCiFlagNull;
		areEquals &= this.ciFlag == other.ciFlag;
		areEquals &= this.flagSaIDNull == other.flagSaIDNull;
		areEquals &= this.saID == other.saID;
		areEquals &= this.flagSiteIDNull == other.flagSiteIDNull;

		if (this.siteID != other.siteID) {
			return false;
		}
		if (this.flagSsIDNull != other.flagSsIDNull) {
			return false;
		}
		if (this.ssID != other.ssID) {
			return false;
		}
		if (this.flagTravelTimeNull != other.flagTravelTimeNull) {
			return false;
		}
		if (this.travelTime != other.travelTime) {
			return false;
		}
		if (this.phaseID == null) {
			if (other.phaseID != null) {
				return false;
			}
		} else if (!this.phaseID.equals(other.phaseID)) {
			return false;
		}
		if (this.regionName == null) {
			if (other.regionName != null) {
				return false;
			}
		} else if (!this.regionName.equals(other.regionName)) {
			return false;
		}
		return areEquals;
	}

	public void resetRelations() throws SQLException {
	}

	public static Vector loadObjects(final IlrDbDataSource dataSource, final ARObjectSelection selection,
			final boolean withContextNotif, final int routeID) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final String query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(TABLENAME, columnNames,
					selection, dataSource.isColumnQuoted())).append(" where route_id=").append(routeID));

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final ARObject instance = new ARObject(dataSource, result, true);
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

	public final void setRouteID(final int newValue) {
		setReference(formatReference(newValue, getSeqID()));

		notifyUpdateIlr(10, true, true);
	}

	public final void setSeqID(final int newValue) {
		setReference(formatReference(getRouteID(), newValue));

		notifyUpdateIlr(11, true, true);
	}
}