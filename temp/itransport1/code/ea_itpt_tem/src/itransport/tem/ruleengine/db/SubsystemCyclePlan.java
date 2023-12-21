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
 * Subsystem Cycle Plan (table SS_CYCLE_PLAN)
 */
public class SubsystemCyclePlan extends TEMDbObject {
	private static final Log LOG = LogFactory.getLog(SubsystemCyclePlan.class);

	private int cycleLength;
	private boolean flagCycleLengthNull = false;
	private int cyclePlanNo;
	private boolean flagCyclePlanNoNull = false;

	private static String tableName = "DBO.SS_CYCLE_PLAN";
	private static String[] keyColumnNames = { "REGION", "SS_NO" };

	private static String[] columnNames = { "CYCLE_LENGTH", "CYCLE_PLAN_NO", "REGION", "SS_NO" };

	/**
	 * DO NOT USE THIS CONSTRUCTOR - For testing only.
	 */
	protected SubsystemCyclePlan(final IlrDbDataSource dataSource) {
		super(dataSource);
	}

	protected SubsystemCyclePlan(final IlrDbDataSource dataSource, final ResultSet result, final boolean withRefSetting)
			throws SQLException {
		super(dataSource);
		if (withRefSetting) {
			setReference(formatReference(result.getString("REGION"), result.getInt("SS_NO")));
		}

		this.cycleLength = result.getInt("CYCLE_LENGTH");
		this.flagCycleLengthNull = result.wasNull();
		this.cyclePlanNo = result.getInt("CYCLE_PLAN_NO");
		this.flagCyclePlanNoNull = result.wasNull();
	}

	public SubsystemCyclePlan(final IlrDbDataSource dataSource, final int cycleLength, final int cyclePlanNo,
			final String region, final int ssNo) throws SQLException {
		super(dataSource);
		if (region == null) {
			throw new SQLException("The region value must be different from null");
		}
		setReference(formatReference(region, ssNo));

		this.cycleLength = cycleLength;
		this.cyclePlanNo = cyclePlanNo;
	}

	public final void setCycleLength(final int newValue) throws SQLException {
		this.cycleLength = newValue;
		this.flagCycleLengthNull = false;
		notifyUpdateIlr(0, true, true);
	}

	public final void setCycleLengthNull() throws SQLException {
		this.cycleLength = 0;
		this.flagCycleLengthNull = true;
		notifyUpdateIlr(0, true, true);
	}

	public final void setCyclePlanNo(final int newValue) throws SQLException {
		this.cyclePlanNo = newValue;
		this.flagCyclePlanNoNull = false;
		notifyUpdateIlr(1, true, true);
	}

	public final void setCyclePlanNoNull() throws SQLException {
		this.cyclePlanNo = 0;
		this.flagCyclePlanNoNull = true;
		notifyUpdateIlr(1, true, true);
	}

	protected final void set(final IlrDbObject object) {
		final SubsystemCyclePlan obj2 = (SubsystemCyclePlan) object;
		this.cycleLength = obj2.cycleLength;
		this.flagCycleLengthNull = obj2.flagCycleLengthNull;
		setModification(0);
		this.cyclePlanNo = obj2.cyclePlanNo;
		this.flagCyclePlanNoNull = obj2.flagCyclePlanNoNull;
		setModification(1);
	}

	public final int getCycleLength() {
		return this.cycleLength;
	}

	public final boolean isCycleLengthNull() {
		return this.flagCycleLengthNull;
	}

	public final int getCyclePlanNo() {
		return this.cyclePlanNo;
	}

	public final boolean isCyclePlanNoNull() {
		return this.flagCyclePlanNoNull;
	}

	public final String getRegion() {
		final Object key = getReference().getKeys()[0];
		return ((String) key);
	}

	public final int getSsNo() {
		final Object key = getReference().getKeys()[1];
		return ((Number) key).intValue();
	}

	public static SubsystemCyclePlan loadObject(final IlrDbDataSource dataSource, final IlrDbReference reference,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		SubsystemCyclePlan instance = null;
		try {
			final SubsystemCyclePlanSelection selection = new SubsystemCyclePlanSelection();
			selection.setReference(reference);
			final String query = IlrDbObject.formatSelectQuery(tableName, columnNames, selection, dataSource
					.isColumnQuoted());
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			if (result.next()) {
				instance = new SubsystemCyclePlan(dataSource, result, true);
				instance = (SubsystemCyclePlan) instance.synchronize(false, withContextNotif);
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

	public static Vector loadObjects(final IlrDbDataSource dataSource, final SubsystemCyclePlanSelection selection,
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
				final SubsystemCyclePlan instance = new SubsystemCyclePlan(dataSource, result, true);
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

	public static Vector synchronizeObjects(final IlrDbDataSource dataSource,
			final SubsystemCyclePlanSelection selection, final boolean withContextNotif) throws SQLException {
		final Vector oldObjects = dataSource.getObjects("SubsystemCyclePlan");
		final Vector loadedObjects = loadObjects(dataSource, selection, withContextNotif);

		for (int i = 0; i < oldObjects.size(); ++i) {
			final IlrDbObject object = (IlrDbObject) oldObjects.elementAt(i);
			if (!(loadedObjects.contains(object))) {
				object.notifyDeletion(false, withContextNotif);
			}
		}
		return loadedObjects;
	}

	public static SubsystemCyclePlan insertObject(final IlrDbDataSource dataSource, final boolean withContextNotif,
			final int cycleLength, final int cyclePlanNo, final String region, final int ssNo) throws SQLException {
		final SubsystemCyclePlan instance = new SubsystemCyclePlan(dataSource, cycleLength, cyclePlanNo, region, ssNo);

		instance.notifyCreation(true, withContextNotif);
		return instance;
	}

	public final void deleteObject(final boolean withDBNotification) throws SQLException {
		notifyDeletion(withDBNotification, true);
	}

	public static void deleteObjects(final IlrDbDataSource dataSource, final SubsystemCyclePlanSelection selection,
			final boolean withDBNotification) throws SQLException {
		final String sqlQuery = IlrDbObject.formatSelectQuery(tableName, keyColumnNames, selection, dataSource
				.isColumnQuoted());
		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		while (ite.hasMoreElements()) {
			final SubsystemCyclePlan instance = getObject(dataSource, (IlrDbReference) ite.nextElement());

			if (instance != null) {
				instance.deleteObject(withDBNotification);
			}
		}
	}

	public static SubsystemCyclePlan getObject(final IlrDbDataSource dataSource, final IlrDbReference reference)
			throws SQLException {
		return ((SubsystemCyclePlan) dataSource.getObject(reference));
	}

	public static Vector getObjects(final IlrDbDataSource dataSource, final SubsystemCyclePlanSelection selection)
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

	public static IlrDbReference formatReference(final String region, final int ssNo_) {
		final Object[] keys = { region, new Integer(ssNo_) };

		return new IlrDbReference(keys, SubsystemCyclePlan.class);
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
				references.addElement(formatReference(result.getString("REGION"), result.getInt("SS_NO")));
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
				final IlrDbReference ref = formatReference(result.getString(keyColumnNames[0]), result
						.getInt(keyColumnNames[1]));

				if (result.wasNull()) {
					continue;
				}
				Object obj = getObject(dataSource, ref);
				if (obj == null) {
					obj = loadObject(dataSource, ref, false);
				}
				if (obj == null) {
					continue;
				}
				objects.addElement(obj);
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
		final SubsystemCyclePlanSelection newValues = new SubsystemCyclePlanSelection();
		if (this.isModified(0)) {
			if (isCycleLengthNull()) {
				newValues.setCycleLengthNull();
			} else {
				newValues.setCycleLength(getCycleLength());
			}
		}
		if (this.isModified(1)) {
			if (isCyclePlanNoNull()) {
				newValues.setCyclePlanNoNull();
			} else {
				newValues.setCyclePlanNo(getCyclePlanNo());
			}
		}
		final SubsystemCyclePlanSelection whereClause = new SubsystemCyclePlanSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatUpdateQuery(tableName, newValues, whereClause);
	}

	public final String getDeleteQuery() throws SQLException {
		final SubsystemCyclePlanSelection whereClause = new SubsystemCyclePlanSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatDeleteQuery(tableName, whereClause);
	}

	public final String getInsertQuery() throws SQLException {
		final SubsystemCyclePlanSelection attribValues = new SubsystemCyclePlanSelection();
		attribValues.setReference(getReference());
		if (isCycleLengthNull()) {
			attribValues.setCycleLengthNull();
		} else {
			attribValues.setCycleLength(getCycleLength());
		}
		if (isCyclePlanNoNull()) {
			attribValues.setCyclePlanNoNull();
		} else {
			attribValues.setCyclePlanNo(getCyclePlanNo());
		}
		return IlrDbObject.formatInsertQuery(tableName, attribValues);
	}

	public final String toString() {
		final Object region = getRegion();

		final StringBuffer str = new StringBuffer(250);
		str.append(super.toString());
		str.append(" (  cycleLength=").append(getCycleLength());
		str.append(" , cyclePlanNo=").append(getCyclePlanNo());
		str.append(" , region=").append((region == null) ? "null" : region);
		str.append(" , ssNo_=").append(getSsNo());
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
		result = HASHCODE_PRIME * result + this.cycleLength;
		result = HASHCODE_PRIME * result + this.cyclePlanNo;
		result = HASHCODE_PRIME * result + (this.flagCycleLengthNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + (this.flagCyclePlanNoNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		return result;
	}

	public final boolean equals(final Object object) {
		if (this == object)
			return true;

		if (!(object instanceof SubsystemCyclePlan)) {
			return false;
		}

		final SubsystemCyclePlan obj2 = (SubsystemCyclePlan) object;
		return ((isCycleLengthNull() && obj2.isCycleLengthNull()) || (getCycleLength() == obj2.getCycleLength()))
				&& ((isCyclePlanNoNull() && obj2.isCyclePlanNoNull()) || (getCyclePlanNo() == obj2.getCyclePlanNo()));
	}

	public static Vector loadObjects(final IlrDbDataSource dataSource, final SubsystemCyclePlanSelection selection,
			final boolean withContextNotif, final int subsystemId) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final String query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(tableName, columnNames,
					selection, dataSource.isColumnQuoted())).append(" WHERE ( ( \"SS_NO\" = '").append(subsystemId)
					.append("' ) ) order by \"CYCLE_LENGTH\""));

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final SubsystemCyclePlan instance = new SubsystemCyclePlan(dataSource, result, true);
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

	public static Vector loadObjects(final IlrDbDataSource dataSource, final SubsystemCyclePlanSelection selection,
			final boolean withContextNotif, final String region, final int subsystemId) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final String query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(tableName, columnNames,
					selection, dataSource.isColumnQuoted())).append(" WHERE ( ( \"SS_NO\" = '").append(subsystemId)
					.append("') and (\"REGION\"='").append(region).append("' ) ) order by \"CYCLE_LENGTH\""));

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final SubsystemCyclePlan instance = new SubsystemCyclePlan(dataSource, result, true);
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
}