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
 * Site Split Link Plan. (table SS_LINK_PLAN)
 */
public class SSLinkPlan extends TEMDbObject {
	private static final Log LOG = LogFactory.getLog(SSLinkPlan.class);

	private int hclOffset;
	private boolean flagHclOffsetNull = false;
	private int lclOffset;
	private boolean flagLclOffsetNull = false;
	private String phaseID = "";
	private int siteId;
	private static String tableName = "DBO.SS_LINK_PLAN";
	private static String[] keyColumnNames = { "PLAN_NO", "REGION_NAME", "SS_NO" };

	private static String[] columnNames = { "HCL", "LCL", "PHASE_ID", "PLAN_NO", "REGION_NAME", "SITE_ID", "SS_NO" };

	/**
	 * DO NOT USE THIS CONSTRUCTOR - For testing only.
	 */
	protected SSLinkPlan(final IlrDbDataSource dataSource) {
		super(dataSource);
	}

	protected SSLinkPlan(final IlrDbDataSource dataSource, final ResultSet result, final boolean withRefSetting)
			throws SQLException {
		super(dataSource);
		if (withRefSetting) {
			setReference(formatReference(result.getInt("PLAN_NO"), result.getString("REGION_NAME"), result
					.getInt("SS_NO")));
		}

		this.hclOffset = result.getInt("HCL");
		this.flagHclOffsetNull = result.wasNull();
		this.lclOffset = result.getInt("LCL");
		this.flagLclOffsetNull = result.wasNull();
		this.phaseID = result.getString("PHASE_ID");
		this.siteId = result.getInt("SITE_ID");
	}

	public SSLinkPlan(final IlrDbDataSource dataSource, final int hclOffset, final int lclOffset, final String phaseId,
			final int planNo, final String regionName, final int siteId, final int ssNo) throws SQLException {
		super(dataSource);
		if (regionName == null) {
			throw new SQLException("The regionName value must be different from null");
		}
		setReference(formatReference(planNo, regionName, ssNo));

		this.hclOffset = hclOffset;
		this.lclOffset = lclOffset;
		this.phaseID = phaseId;
		this.siteId = siteId;
	}

	public final void setHclOffset(final int newValue) throws SQLException {
		this.hclOffset = newValue;
		this.flagHclOffsetNull = false;
		notifyUpdateIlr(0, true, true);
	}

	public final void setHclOffsetNull() throws SQLException {
		this.hclOffset = 0;
		this.flagHclOffsetNull = true;
		notifyUpdateIlr(0, true, true);
	}

	public final void setLclOffset(final int newValue) throws SQLException {
		this.lclOffset = newValue;
		this.flagLclOffsetNull = false;
		notifyUpdateIlr(1, true, true);
	}

	public final void setLclOffsetNull() throws SQLException {
		this.lclOffset = 0;
		this.flagLclOffsetNull = true;
		notifyUpdateIlr(1, true, true);
	}

	public final void setPhaseID(final String newValue) throws SQLException {
		this.phaseID = newValue;
		notifyUpdateIlr(2, true, true);
	}

	public final void setPhaseIDNull() throws SQLException {
		this.phaseID = null;
		notifyUpdateIlr(2, true, true);
	}

	public final void setSiteId(final int newValue) throws SQLException {
		this.siteId = newValue;
		notifyUpdateIlr(5, true, true);
	}

	protected final void set(final IlrDbObject object) {
		final SSLinkPlan obj2 = (SSLinkPlan) object;
		this.hclOffset = obj2.hclOffset;
		this.flagHclOffsetNull = obj2.flagHclOffsetNull;
		setModification(0);
		this.lclOffset = obj2.lclOffset;
		this.flagLclOffsetNull = obj2.flagLclOffsetNull;
		setModification(1);
		this.phaseID = obj2.phaseID;
		setModification(2);
		this.siteId = obj2.siteId;
		setModification(5);
	}

	public final int getHclOffset() {
		return this.hclOffset;
	}

	public final boolean isHclOffsetNull() {
		return this.flagHclOffsetNull;
	}

	public final int getLclOffset() {
		return this.lclOffset;
	}

	public final boolean isLclOffsetNull() {
		return this.flagLclOffsetNull;
	}

	public final String getPhaseID() {
		return this.phaseID;
	}

	public final boolean isPhaseIDNull() {
		return (getPhaseID() == null);
	}

	public final int getSiteId() {
		return this.siteId;
	}

	public final int getPlanNo() {
		final Object key = getReference().getKeys()[0];
		return ((Number) key).intValue();
	}

	public final String getRegionName() {
		final Object key = getReference().getKeys()[1];
		return ((String) key);
	}

	public final int getSsNo() {
		final Object key = getReference().getKeys()[2];
		return ((Number) key).intValue();
	}

	public static SSLinkPlan loadObject(final IlrDbDataSource dataSource, final IlrDbReference reference,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		SSLinkPlan instance = null;
		try {
			final SSLinkPlanSelection selection = new SSLinkPlanSelection();
			selection.setReference(reference);
			final String query = IlrDbObject.formatSelectQuery(tableName, columnNames, selection, dataSource
					.isColumnQuoted());
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			if (result.next()) {
				instance = new SSLinkPlan(dataSource, result, true);
				instance = (SSLinkPlan) instance.synchronize(false, withContextNotif);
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

	public static Vector loadObjects(final IlrDbDataSource dataSource, final SSLinkPlanSelection selection,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final String query = IlrDbObject.formatSelectQuery(tableName, columnNames, selection, dataSource
					.isColumnQuoted());
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final SSLinkPlan instance = new SSLinkPlan(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("loadObjects(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("loadObjects() - exception caught while closing: " + e.getMessage(), e);
			}
		}

		return loadedObjects;
	}

	public static Vector loadObjects(final IlrDbDataSource dataSource, final SSLinkPlanSelection selection,
			final boolean withContextNotif, final int ssId1, final int ssId2) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final String query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(tableName, columnNames,
					selection, dataSource.isColumnQuoted())).append(" WHERE (\"SS_NO\" = '").append(ssId1).append(
					"') OR (\"SS_NO\" = '").append(ssId2).append("')"));

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final SSLinkPlan instance = new SSLinkPlan(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}
		} catch (final Exception e) {
			LOG.error("loadObjects(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("loadObjects() - exception caught while closing: " + e.getMessage(), e);
			}

		}

		return loadedObjects;
	}

	public static Vector synchronizeObjects(final IlrDbDataSource dataSource, final SSLinkPlanSelection selection,
			final boolean withContextNotif) throws SQLException {
		final Vector oldObjects = dataSource.getObjects("SSLinkPlan");
		final Vector loadedObjects = loadObjects(dataSource, selection, withContextNotif);

		for (int i = 0; i < oldObjects.size(); ++i) {
			final IlrDbObject object = (IlrDbObject) oldObjects.elementAt(i);
			if (!(loadedObjects.contains(object))) {
				object.notifyDeletion(false, withContextNotif);
			}
		}
		return loadedObjects;
	}

	public static SSLinkPlan insertObject(final IlrDbDataSource dataSource, final boolean withContextNotif,
			final int hclOffset, final int lclOffset, final String phaseId, final int planNo, final String regionName,
			final int siteId, final int ssNo) throws SQLException {
		final SSLinkPlan instance = new SSLinkPlan(dataSource, hclOffset, lclOffset, phaseId, planNo, regionName,
				siteId, ssNo);

		instance.notifyCreation(true, withContextNotif);
		return instance;
	}

	public final void deleteObject(final boolean withDBNotification) throws SQLException {
		notifyDeletion(withDBNotification, true);
	}

	public static void deleteObjects(final IlrDbDataSource dataSource, final SSLinkPlanSelection selection,
			final boolean withDBNotification) throws SQLException {
		final String sqlQuery = IlrDbObject.formatSelectQuery(tableName, keyColumnNames, selection, dataSource
				.isColumnQuoted());
		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		while (ite.hasMoreElements()) {
			final SSLinkPlan instance = getObject(dataSource, (IlrDbReference) ite.nextElement());

			if (instance != null) {
				instance.deleteObject(withDBNotification);
			}
		}
	}

	public static SSLinkPlan getObject(final IlrDbDataSource dataSource, final IlrDbReference reference)
			throws SQLException {
		return ((SSLinkPlan) dataSource.getObject(reference));
	}

	public static Vector getObjects(final IlrDbDataSource dataSource, final SSLinkPlanSelection selection)
			throws SQLException {
		final Vector objects = new Vector();
		final String sqlQuery = IlrDbObject.formatSelectQuery(tableName, keyColumnNames, selection, dataSource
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

	public static IlrDbReference formatReference(final int planNo, final String regionName, final int ssNo) {
		final Object[] keys = { new Integer(planNo), regionName, new Integer(ssNo) };

		return new IlrDbReference(keys, SSLinkPlan.class);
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
				references.addElement(formatReference(result.getInt("PLAN_NO"), result.getString("REGION_NAME"), result
						.getInt("SS_NO")));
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
				final IlrDbReference ref = formatReference(result.getInt(keyColumnNames[0]), result
						.getString(keyColumnNames[1]), result.getInt(keyColumnNames[2]));
				Object obj = null;
				if (!(result.wasNull())) {
					obj = getObject(dataSource, ref);
				}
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

	public final String getUpdateQuery() throws SQLException {
		final SSLinkPlanSelection newValues = new SSLinkPlanSelection();
		if (this.isModified(0)) {
			if (isHclOffsetNull()) {
				newValues.setHclOffsetNull();
			} else {
				newValues.setHclOffset(getHclOffset());
			}
		}
		if (this.isModified(1)) {
			if (isLclOffsetNull()) {
				newValues.setLclOffsetNull();
			} else {
				newValues.setLclOffset(getLclOffset());
			}
		}
		if (this.isModified(2)) {
			newValues.setPhaseID(getPhaseID());
		}
		if (this.isModified(5)) {
			newValues.setSiteId(getSiteId());
		}
		final SSLinkPlanSelection whereClause = new SSLinkPlanSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatUpdateQuery(tableName, newValues, whereClause);
	}

	public final String getDeleteQuery() throws SQLException {
		final SSLinkPlanSelection whereClause = new SSLinkPlanSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatDeleteQuery(tableName, whereClause);
	}

	public final String getInsertQuery() throws SQLException {
		final SSLinkPlanSelection attribValues = new SSLinkPlanSelection();
		attribValues.setReference(getReference());
		if (isHclOffsetNull()) {
			attribValues.setHclOffsetNull();
		} else {
			attribValues.setHclOffset(getHclOffset());
		}
		if (isLclOffsetNull()) {
			attribValues.setLclOffsetNull();
		} else {
			attribValues.setLclOffset(getLclOffset());
		}
		attribValues.setPhaseID(getPhaseID());
		attribValues.setSiteId(getSiteId());
		return IlrDbObject.formatInsertQuery(tableName, attribValues);
	}

	public final String toString() {
		Object value = null;

		final StringBuffer str = new StringBuffer(250);
		str.append(super.toString());
		str.append(" (  hclOffset=").append(getHclOffset());
		str.append(" ,  lclOffset=").append(getLclOffset());
		value = getPhaseID();
		str.append(" , phase_Id=").append((value == null) ? "null" : value);
		str.append(" , planNo=").append(getPlanNo());
		value = getRegionName();
		str.append(" , regionName=").append((value == null) ? "null" : value);
		str.append(" , siteId=").append(getSiteId());
		str.append(" , ssNo=").append(getSsNo());
		str.append(" ) ");
		return str.toString();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#hashCode()
	 */
	public final int hashCode() {
		int result = 1;
		result = HASHCODE_PRIME * result + (this.flagHclOffsetNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + (this.flagLclOffsetNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + this.hclOffset;
		result = HASHCODE_PRIME * result + this.lclOffset;
		result = HASHCODE_PRIME * result + ((this.phaseID == null) ? 0 : this.phaseID.hashCode());
		result = HASHCODE_PRIME * result + this.siteId;
		return result;
	}

	public final boolean equals(final Object object) {
		if (this == object)
			return true;
		if (!(object instanceof SSLinkPlan)) {
			return false;
		}
		final SSLinkPlan obj2 = (SSLinkPlan) object;
		return ((isHclOffsetNull() && obj2.isHclOffsetNull()) || (getHclOffset() == obj2.getHclOffset()))
				&& ((isLclOffsetNull() && obj2.isLclOffsetNull()) || (getLclOffset() == obj2.getLclOffset()))
				&& ((isPhaseIDNull() && obj2.isPhaseIDNull()) || (getPhaseID().equals(obj2.getPhaseID())))
				&& (getSiteId() == obj2.getSiteId());

	}
}