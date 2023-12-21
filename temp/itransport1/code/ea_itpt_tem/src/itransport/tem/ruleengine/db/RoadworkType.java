package itransport.tem.ruleengine.db;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import ilog.rules.dbms.IlrDbDataSource;
import ilog.rules.dbms.IlrDbObject;
import ilog.rules.dbms.IlrDbReference;

/**
 * Road work type (table IR_RDWK_TYPE).
 */
public class RoadworkType extends TEMDbObject {
	private static final Log LOG = LogFactory.getLog(RoadworkType.class);

	private int dispSeq;
	private boolean flagDispSeqNull;
	private String rdwkTypeDesc = "";
	private static String tableName = "DBO.IR_RDWK_TYPE";
	private static String[] keyColumnNames = { "RDWK_TYPE_ID" };
	private static String[] columnNames = { "DISP_SEQ", "RDWK_TYPE_DESC", "RDWK_TYPE_ID" };
	/**
	 * DO NOT USE THIS CONSTRUCTOR - For testing only.
	 */
	protected RoadworkType(final IlrDbDataSource dataSource) {
		super(dataSource);
	}
	protected RoadworkType(final IlrDbDataSource dataSource, final ResultSet result, final boolean withRefSetting)
			throws SQLException {
		super(dataSource);
		this.flagDispSeqNull = false;
		if (withRefSetting) {
			setReference(formatReference(result.getInt("RDWK_TYPE_ID")));
		}
		this.dispSeq = result.getInt("DISP_SEQ");
		this.flagDispSeqNull = result.wasNull();
		this.rdwkTypeDesc = result.getString("RDWK_TYPE_DESC");
	}

	public RoadworkType(final IlrDbDataSource dataSource, final int dispSeq, final String rdwkTypeDesc,
			final int rdwkTypeId) throws SQLException {
		super(dataSource);
		this.flagDispSeqNull = false;
		if (rdwkTypeDesc == null) {
			throw new SQLException("The rdwkTypeDesc value must be different from null");
		} else {
			setReference(formatReference(rdwkTypeId));
			this.dispSeq = dispSeq;
			this.rdwkTypeDesc = rdwkTypeDesc;
			return;
		}
	}

	public final void setDispSeq(final int newValue) throws SQLException {
		this.dispSeq = newValue;
		this.flagDispSeqNull = false;
		notifyUpdateIlr(0, true, true);
	}

	public final void setDispSeqNull() throws SQLException {
		this.dispSeq = 0;
		this.flagDispSeqNull = true;
		notifyUpdateIlr(0, true, true);
	}

	public final void setRdwkTypeDesc(final String newValue) throws SQLException {
		if (newValue == null) {
			throw new SQLException("The parameter value must be different from null");
		} else {
			this.rdwkTypeDesc = newValue;
			notifyUpdateIlr(1, true, true);
			return;
		}
	}

	protected final void set(final IlrDbObject object) {
		final RoadworkType obj2 = (RoadworkType) object;
		this.dispSeq = obj2.dispSeq;
		this.flagDispSeqNull = obj2.flagDispSeqNull;
		setModification(0);
		this.rdwkTypeDesc = obj2.rdwkTypeDesc;
		setModification(1);
	}

	public final int getDispSeq() {
		return this.dispSeq;
	}

	public final boolean isDispSeqNull() {
		return this.flagDispSeqNull;
	}

	public final String getRdwkTypeDesc() {
		return this.rdwkTypeDesc;
	}

	public final int getRdwkTypeId() {
		final Object key = getReference().getKeys()[0];
		return ((Number) key).intValue();
	}

	public static RoadworkType loadObject(final IlrDbDataSource dataSource, final IlrDbReference reference,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		RoadworkType instance = null;
		try {
			final RoadworkTypeSelection selection = new RoadworkTypeSelection();
			selection.setReference(reference);
			final String query = IlrDbObject.formatSelectQuery(tableName, columnNames, selection, dataSource
					.isColumnQuoted());
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);
			if (result.next()) {
				instance = new RoadworkType(dataSource, result, true);
				instance = (RoadworkType) instance.synchronize(false, withContextNotif);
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

	public static Vector loadObjects(final IlrDbDataSource dataSource, final RoadworkTypeSelection selection,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final String query = String.valueOf(
					String.valueOf(IlrDbObject.formatSelectQuery(tableName, columnNames, selection, dataSource
							.isColumnQuoted()))).concat(" ORDER BY \"RDWK_TYPE_ID\"");
			stmt = dataSource.getStatement();
			Object syncObject;
			for (result = stmt.executeQuery(query); result.next(); loadedObjects.addElement(syncObject)) {
				final RoadworkType instance = new RoadworkType(dataSource, result, true);
				syncObject = instance.synchronize(false, withContextNotif);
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

	public static Vector synchronizeObjects(final IlrDbDataSource dataSource, final RoadworkTypeSelection selection,
			final boolean withContextNotif) throws SQLException {
		final Vector oldObjects = dataSource.getObjects("RoadworkType");
		final Vector loadedObjects = loadObjects(dataSource, selection, withContextNotif);
		for (int i = 0; i < oldObjects.size(); i++) {
			final IlrDbObject object = (IlrDbObject) oldObjects.elementAt(i);
			if (!loadedObjects.contains(object)) {
				object.notifyDeletion(false, withContextNotif);
			}
		}

		return loadedObjects;
	}

	public static RoadworkType insertObject(final IlrDbDataSource dataSource, final boolean withContextNotif,
			final int dispSeq, final String rdwkTypeDesc, final int rdwkTypeId) throws SQLException {
		final RoadworkType instance = new RoadworkType(dataSource, dispSeq, rdwkTypeDesc, rdwkTypeId);
		instance.notifyCreation(true, withContextNotif);
		return instance;
	}

	public final void deleteObject(final boolean withDBNotification) throws SQLException {
		notifyDeletion(withDBNotification, true);
	}

	public static void deleteObjects(final IlrDbDataSource dataSource, final RoadworkTypeSelection selection,
			final boolean withDBNotification) throws SQLException {
		final String sqlQuery = IlrDbObject.formatSelectQuery(tableName, keyColumnNames, selection, dataSource
				.isColumnQuoted());
		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		do {
			if (!ite.hasMoreElements()) {
				break;
			}
			final RoadworkType instance = getObject(dataSource, (IlrDbReference) ite.nextElement());
			if (instance != null) {
				instance.deleteObject(withDBNotification);
			}
		} while (true);
	}

	public static RoadworkType getObject(final IlrDbDataSource dataSource, final IlrDbReference reference)
			throws SQLException {
		return (RoadworkType) dataSource.getObject(reference);
	}

	public static Vector getObjects(final IlrDbDataSource dataSource, final RoadworkTypeSelection selection)
			throws SQLException {
		final Vector objects = new Vector();
		final String sqlQuery = IlrDbObject.formatSelectQuery(tableName, keyColumnNames, selection, dataSource
				.isColumnQuoted());
		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		do {
			if (!ite.hasMoreElements()) {
				break;
			}
			final Object instance = getObject(dataSource, (IlrDbReference) ite.nextElement());
			if (instance != null) {
				objects.addElement(instance);
			}
		} while (true);
		return objects;
	}

	public static IlrDbReference formatReference(final int rdwkTypeId) {
		final Object[] keys = { new Integer(rdwkTypeId) };
		return new IlrDbReference(keys, RoadworkType.class);
	}

	public static Vector readReferences(final IlrDbDataSource dataSource, final String sqlQuery,
			final String[] keyColumnNames) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector references = new Vector();
		try {
			stmt = dataSource.getStatement();
			for (result = stmt.executeQuery(sqlQuery); result.next();) {
				final int rdwkTypeId = result.getInt("RDWK_TYPE_ID");
				if (!result.wasNull()) {
					references.addElement(formatReference(rdwkTypeId));
				}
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
			do {
				if (!result.next()) {
					break;
				}
				final IlrDbReference ref = formatReference(result.getInt(keyColumnNames[0]));
				if (!result.wasNull()) {
					Object obj = getObject(dataSource, ref);
					if (obj == null) {
						obj = loadObject(dataSource, ref, false);
					}
					if (obj != null) {
						objects.addElement(obj);
					}
				}
			} while (true);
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
		final RoadworkTypeSelection newValues = new RoadworkTypeSelection();
		if (isModified(0)) {
			if (isDispSeqNull()) {
				newValues.setDispSeqNull();
			} else {
				newValues.setDispSeq(getDispSeq());
			}
		}
		if (isModified(1)) {
			newValues.setRdwkTypeDesc(getRdwkTypeDesc());
		}
		final RoadworkTypeSelection whereClause = new RoadworkTypeSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatUpdateQuery(tableName, newValues, whereClause);
	}

	public final String getDeleteQuery() throws SQLException {
		final RoadworkTypeSelection whereClause = new RoadworkTypeSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatDeleteQuery(tableName, whereClause);
	}

	public final String getInsertQuery() throws SQLException {
		final RoadworkTypeSelection attribValues = new RoadworkTypeSelection();
		attribValues.setReference(getReference());
		if (isDispSeqNull()) {
			attribValues.setDispSeqNull();
		} else {
			attribValues.setDispSeq(getDispSeq());
		}
		attribValues.setRdwkTypeDesc(getRdwkTypeDesc());
		return IlrDbObject.formatInsertQuery(tableName, attribValues);
	}

	public final String toString() {
		final Object value = getRdwkTypeDesc();

		final StringBuffer str = new StringBuffer(250);
		str.append(super.toString());
		str.append(" ( dispSeq=").append(getDispSeq());
		str.append(" , rdwkTypeDesc=").append(value == null ? "null" : value);
		str.append(" , rdwkTypeId=").append(getRdwkTypeId());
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
		result = HASHCODE_PRIME * result + this.dispSeq;
		result = HASHCODE_PRIME * result + (this.flagDispSeqNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + ((this.rdwkTypeDesc == null) ? 0 : this.rdwkTypeDesc.hashCode());
		return result;
	}

	public final boolean equals(final Object object) {
		if (this == object)
			return true;
		if (object instanceof RoadworkType) {
			final RoadworkType obj2 = (RoadworkType) object;
			return ((isDispSeqNull() && obj2.isDispSeqNull()) || (getDispSeq() == obj2.getDispSeq()))
					&& getRdwkTypeDesc().equals(obj2.getRdwkTypeDesc());
		} else {
			return false;
		}
	}

	public static Hashtable loadObjectTable(final IlrDbDataSource dataSource, final RoadworkTypeSelection selection,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Hashtable loadedObjects = new Hashtable();
		try {
			final String query = IlrDbObject.formatSelectQuery(tableName, columnNames, selection, dataSource
					.isColumnQuoted());
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);
			do {
				if (!result.next()) {
					break;
				}
				final RoadworkType instance = new RoadworkType(dataSource, result, true);
				if (instance.getDispSeq() > 0) {
					final int typeID = instance.getRdwkTypeId();
					final String typeDesc = instance.getRdwkTypeDesc();
					final Object syncObject = instance.synchronize(false, withContextNotif);
					loadedObjects.put(new Integer(typeID), new String(typeDesc));
				}
			} while (true);
		} catch (final Exception e) {
			LOG.error("loadObjectTable(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("loadObjectTable() - exception caught while closing: " + e.getMessage(), e);
			}
		}
		return loadedObjects;
	}

}
