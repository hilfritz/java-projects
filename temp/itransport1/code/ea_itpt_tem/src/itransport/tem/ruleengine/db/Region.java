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
 * Region. (table REGION)
 */
public class Region extends TEMDbObject {
	private static final Log LOG = LogFactory.getLog(Region.class);

	private int ssNo;
	private String regionName = "";
	private static String tableName = "DBO.REGION";
	private static String[] keyColumnNames = { "SITE_ID" };
	private static String[] columnNames = { "SITE_ID", "SS_NO", "REGION_NAME" };

	/**
	 * DO NOT USE THIS CONSTRUCTOR - For testing only.
	 */
	protected Region(final IlrDbDataSource dataSource) {
		super(dataSource);
	}

	protected Region(final IlrDbDataSource dataSource, final ResultSet result, final boolean withRefSetting)
			throws SQLException {
		super(dataSource);
		if (withRefSetting) {
			setReference(formatReference(result.getInt("SITE_ID")));
		}
		this.ssNo = result.getInt("SS_NO");
		this.regionName = result.getString("REGION_NAME");
	}

	public Region(final IlrDbDataSource dataSource, final int siteId, final int ssNo, final String regionName)
			throws SQLException {
		super(dataSource);
		if (regionName == null) {
			throw new SQLException("The regionName value must be different from null");
		}
		setReference(formatReference(siteId));
		this.ssNo = ssNo;
		this.regionName = regionName;
	}

	public final void setSsNo(final int newValue) throws SQLException {
		this.ssNo = newValue;
		notifyUpdateIlr(1, true, true);
	}

	public final void setRegionName(final String newValue) throws SQLException {
		if (newValue == null) {
			throw new SQLException("The parameter value must be different from null");
		}
		this.regionName = newValue;
		notifyUpdateIlr(2, true, true);
	}

	protected final void set(final IlrDbObject object) {
		final Region obj2 = (Region) object;
		this.ssNo = obj2.ssNo;
		setModification(1);
		this.regionName = obj2.regionName;
		setModification(2);
	}

	public final int getSsNo() {
		return this.ssNo;
	}

	public final String getRegionName() {
		return this.regionName;
	}

	public final int getSiteId() {
		final Object key = getReference().getKeys()[0];
		return ((Number) key).intValue();
	}

	public static Region loadObject(final IlrDbDataSource dataSource, final IlrDbReference reference,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		Region instance = null;
		try {
			final RegionSelection selection = new RegionSelection();
			selection.setReference(reference);
			final String query = IlrDbObject.formatSelectQuery(tableName, columnNames, selection, dataSource
					.isColumnQuoted());
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			if (result.next()) {
				instance = new Region(dataSource, result, true);
				instance = (Region) instance.synchronize(false, withContextNotif);
			}
		} catch (final Exception e) {
			LOG.error("loadObject()" + e.getMessage(), e);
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

	public static Vector loadObjects(final IlrDbDataSource dataSource, final RegionSelection selection,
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
				final Region instance = new Region(dataSource, result, true);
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

	public static Vector synchronizeObjects(final IlrDbDataSource dataSource, final RegionSelection selection,
			final boolean withContextNotif) throws SQLException {
		final Vector oldObjects = dataSource.getObjects("Region");
		final Vector loadedObjects = loadObjects(dataSource, selection, withContextNotif);

		for (int i = 0; i < oldObjects.size(); ++i) {
			final IlrDbObject object = (IlrDbObject) oldObjects.elementAt(i);
			if (!(loadedObjects.contains(object))) {
				object.notifyDeletion(false, withContextNotif);
			}
		}
		return loadedObjects;
	}

	public static Region insertObject(final IlrDbDataSource dataSource, final boolean withContextNotif,
			final int siteId, final int ssNo, final String regionName) throws SQLException {
		final Region instance = new Region(dataSource, siteId, ssNo, regionName);

		instance.notifyCreation(true, withContextNotif);
		return instance;
	}

	public final void deleteObject(final boolean withDBNotification) throws SQLException {
		notifyDeletion(withDBNotification, true);
	}

	public static void deleteObjects(final IlrDbDataSource dataSource, final RegionSelection selection,
			final boolean withDBNotification) throws SQLException {
		final String sqlQuery = IlrDbObject.formatSelectQuery(tableName, keyColumnNames, selection, dataSource
				.isColumnQuoted());
		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		while (ite.hasMoreElements()) {
			final Region instance = getObject(dataSource, (IlrDbReference) ite.nextElement());

			if (instance != null) {
				instance.deleteObject(withDBNotification);
			}
		}
	}

	public static Region getObject(final IlrDbDataSource dataSource, final IlrDbReference reference)
			throws SQLException {
		return ((Region) dataSource.getObject(reference));
	}

	public static Vector getObjects(final IlrDbDataSource dataSource, final RegionSelection selection)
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

	public static IlrDbReference formatReference(final int siteId) {
		final Object[] keys = { new Integer(siteId) };
		return new IlrDbReference(keys, Region.class);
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
				references.addElement(formatReference(result.getInt("SITE_ID")));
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
				final IlrDbReference ref = formatReference(result.getInt(keyColumnNames[0]));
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

	public final String getUpdateQuery() throws SQLException {
		final RegionSelection newValues = new RegionSelection();
		if (this.isModified(1)) {
			newValues.setSsNo(getSsNo());
		}
		if (this.isModified(2)) {
			newValues.setRegionName(getRegionName());
		}
		final RegionSelection whereClause = new RegionSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatUpdateQuery(tableName, newValues, whereClause);
	}

	public final String getDeleteQuery() throws SQLException {
		final RegionSelection whereClause = new RegionSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatDeleteQuery(tableName, whereClause);
	}

	public final String getInsertQuery() throws SQLException {
		final RegionSelection attribValues = new RegionSelection();
		attribValues.setReference(getReference());
		attribValues.setSsNo(getSsNo());
		attribValues.setRegionName(getRegionName());
		return IlrDbObject.formatInsertQuery(tableName, attribValues);
	}

	public final String toString() {
		final Object value = getRegionName();

		final StringBuffer str = new StringBuffer(200);
		str.append(super.toString());
		str.append(" ( siteId=").append(getSiteId());
		str.append(" , ssNo=").append(getSsNo());
		str.append(" , regionName=").append((value == null) ? "null" : value);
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
		result = HASHCODE_PRIME * result + ((this.regionName == null) ? 0 : this.regionName.hashCode());
		result = HASHCODE_PRIME * result + this.ssNo;
		return result;
	}

	public final boolean equals(final Object object) {
		if (this == object)
			return true;
		if (!(object instanceof Region)) {
			return false;
		}
		final Region obj2 = (Region) object;
		return (getSsNo() == obj2.getSsNo()) && (getRegionName().equals(obj2.getRegionName()));
	}

	public static Vector loadObjectsBySiteID(final IlrDbDataSource dataSource, final RegionSelection selection,
			final boolean withContextNotif, final int siteID) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final String query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(tableName, columnNames,
					selection, dataSource.isColumnQuoted())).append(" where SITE_ID=").append(siteID));

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final Region instance = new Region(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("loadObjectsBySiteID(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("loadObjectsBySiteID() - exception caught while closing: " + e.getMessage(), e);
			}

		}

		return loadedObjects;
	}
}