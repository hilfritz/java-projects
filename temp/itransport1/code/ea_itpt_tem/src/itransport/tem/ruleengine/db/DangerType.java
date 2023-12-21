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
 * Danger Type. (table IR_DANGER_TYPE)
 */
public class DangerType extends TEMDbObject {
	private static final Log LOG = LogFactory.getLog(DangerType.class);
	private int dispSeq;
	private boolean flagDispSeqNull;
	private String dangerTypeDesc = "";
	private static String tableName = "DBO.IR_DANGER_TYPE";
	private static String keyColumnNames[] = { "DANGER_TYPE_ID" };
	private static String columnNames[] = { "DISP_SEQ", "DANGER_TYPE_DESC", "DANGER_TYPE_ID" };

	/**
	 * DO NOT USE THIS CONSTRUCTOR - For testing only.
	 */
	protected DangerType(final IlrDbDataSource dataSource) {
		super(dataSource);
	}

	protected DangerType(final IlrDbDataSource dataSource, final ResultSet result, final boolean withRefSetting)
			throws SQLException {
		super(dataSource);
		this.flagDispSeqNull = false;
		if (withRefSetting) {
			setReference(formatReference(result.getInt("DANGER_TYPE_ID")));
		}
		this.dispSeq = result.getInt("DISP_SEQ");
		this.flagDispSeqNull = result.wasNull();
		this.dangerTypeDesc = result.getString("DANGER_TYPE_DESC");
	}

	public DangerType(final IlrDbDataSource dataSource, final int dispSeq, final String DangerTypeDesc,
			final int DangerTypeId) throws SQLException {
		super(dataSource);
		this.flagDispSeqNull = false;
		if (DangerTypeDesc == null) {
			throw new SQLException("The DangerTypeDesc value must be different from null");
		} else {
			setReference(formatReference(DangerTypeId));
			this.dispSeq = dispSeq;
			this.dangerTypeDesc = DangerTypeDesc;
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

	public final void setDangerTypeDesc(final String newValue) throws SQLException {
		if (newValue == null) {
			throw new SQLException("The parameter value must be different from null");
		} else {
			this.dangerTypeDesc = newValue;
			notifyUpdateIlr(1, true, true);
			return;
		}
	}

	protected void set(final IlrDbObject object) {
		final DangerType obj2 = (DangerType) object;
		this.dispSeq = obj2.dispSeq;
		this.flagDispSeqNull = obj2.flagDispSeqNull;
		setModification(0);
		this.dangerTypeDesc = obj2.dangerTypeDesc;
		setModification(1);
	}

	public final int getDispSeq() {
		return this.dispSeq;
	}

	public final boolean isDispSeqNull() {
		return this.flagDispSeqNull;
	}

	public final String getDangerTypeDesc() {
		return this.dangerTypeDesc;
	}

	public final int getDangerTypeId() {
		final Object key = getReference().getKeys()[0];
		return ((Number) key).intValue();
	}

	public static DangerType loadObject(final IlrDbDataSource dataSource, final IlrDbReference reference,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		DangerType instance = null;
		try {
			final DangerTypeSelection selection = new DangerTypeSelection();
			selection.setReference(reference);
			final String query = IlrDbObject.formatSelectQuery(tableName, columnNames, selection,
					dataSource.isColumnQuoted());
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);
			if (result.next()) {
				instance = new DangerType(dataSource, result, true);
				instance = (DangerType) instance.synchronize(false, withContextNotif);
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

	public static Vector loadObjects(final IlrDbDataSource dataSource, final DangerTypeSelection selection,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final String query = IlrDbObject.formatSelectQuery(tableName, columnNames, selection,
					dataSource.isColumnQuoted());
			stmt = dataSource.getStatement();
			Object syncObject;
			for (result = stmt.executeQuery(query); result.next(); loadedObjects.addElement(syncObject)) {
				final DangerType instance = new DangerType(dataSource, result, true);
				syncObject = instance.synchronize(false, withContextNotif);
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

	public static Vector synchronizeObjects(final IlrDbDataSource dataSource, final DangerTypeSelection selection,
			final boolean withContextNotif) throws SQLException {
		final Vector oldObjects = dataSource.getObjects("DangerType");
		final Vector loadedObjects = loadObjects(dataSource, selection, withContextNotif);
		for (int i = 0; i < oldObjects.size(); i++) {
			final IlrDbObject object = (IlrDbObject) oldObjects.elementAt(i);
			if (!loadedObjects.contains(object)) {
				object.notifyDeletion(false, withContextNotif);
			}
		}

		return loadedObjects;
	}

	public static DangerType insertObject(final IlrDbDataSource dataSource, final boolean withContextNotif,
			final int dispSeq, final String DangerTypeDesc, final int DangerTypeId) throws SQLException {
		final DangerType instance = new DangerType(dataSource, dispSeq, DangerTypeDesc, DangerTypeId);
		instance.notifyCreation(true, withContextNotif);
		return instance;
	}

	public void deleteObject(final boolean withDBNotification) throws SQLException {
		notifyDeletion(withDBNotification, true);
	}

	public static void deleteObjects(final IlrDbDataSource dataSource, final DangerTypeSelection selection,
			final boolean withDBNotification) throws SQLException {
		final String sqlQuery = IlrDbObject.formatSelectQuery(tableName, keyColumnNames, selection,
				dataSource.isColumnQuoted());
		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		do {
			if (!ite.hasMoreElements()) {
				break;
			}
			final DangerType instance = getObject(dataSource, (IlrDbReference) ite.nextElement());
			if (instance != null) {
				instance.deleteObject(withDBNotification);
			}
		} while (true);
	}

	public static DangerType getObject(final IlrDbDataSource dataSource, final IlrDbReference reference)
			throws SQLException {
		return (DangerType) dataSource.getObject(reference);
	}

	public static Vector getObjects(final IlrDbDataSource dataSource, final DangerTypeSelection selection)
			throws SQLException {
		final Vector objects = new Vector();
		final String sqlQuery = IlrDbObject.formatSelectQuery(tableName, keyColumnNames, selection,
				dataSource.isColumnQuoted());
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

	public static IlrDbReference formatReference(final int DangerTypeId) {
		final Object keys[] = { new Integer(DangerTypeId) };
		return new IlrDbReference(keys, DangerType.class);
	}

	public static Vector readReferences(final IlrDbDataSource dataSource, final String sqlQuery,
			final String keyColumnNames[]) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector references = new Vector();
		try {
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(sqlQuery);
			while (result.next()) {
				final int DangerTypeId = result.getInt("DANGER_TYPE_ID");
				if (!result.wasNull()) {
					references.addElement(formatReference(DangerTypeId));
				}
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
		return references;
	}

	public static Vector readAndResolveReferences(final IlrDbDataSource dataSource, final String sqlQuery,
			final String keyColumnNames[]) throws SQLException {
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
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
		return objects;
	}

	public String getUpdateQuery() throws SQLException {
		final DangerTypeSelection newValues = new DangerTypeSelection();
		if (isModified(0)) {
			if (isDispSeqNull()) {
				newValues.setDispSeqNull();
			} else {
				newValues.setDispSeq(getDispSeq());
			}
		}
		if (isModified(1)) {
			newValues.setDangerTypeDesc(getDangerTypeDesc());
		}
		final DangerTypeSelection whereClause = new DangerTypeSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatUpdateQuery(tableName, newValues, whereClause);
	}

	public String getDeleteQuery() throws SQLException {
		final DangerTypeSelection whereClause = new DangerTypeSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatDeleteQuery(tableName, whereClause);
	}

	public String getInsertQuery() throws SQLException {
		final DangerTypeSelection attribValues = new DangerTypeSelection();
		attribValues.setReference(getReference());
		if (isDispSeqNull()) {
			attribValues.setDispSeqNull();
		} else {
			attribValues.setDispSeq(getDispSeq());
		}
		attribValues.setDangerTypeDesc(getDangerTypeDesc());
		return IlrDbObject.formatInsertQuery(tableName, attribValues);
	}

	public String toString() {
		final StringBuffer str = new StringBuffer();
		str.append(super.toString()).append(" ( ");
		Object value = null;
		str.append("dispSeq").append("=").append(getDispSeq());
		str.append(" , ");
		value = getDangerTypeDesc();
		str.append("DangerTypeDesc").append("=").append(value != null ? value : "null");
		str.append(" , ");
		str.append("DangerTypeId").append("=").append(getDangerTypeId());
		str.append(" ) ");
		return str.toString();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#hashCode()
	 */
	public int hashCode() {
		int result = 1;
		result = HASHCODE_PRIME * result + this.dispSeq;
		result = HASHCODE_PRIME * result + (this.flagDispSeqNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + ((this.dangerTypeDesc == null) ? 0 : this.dangerTypeDesc.hashCode());
		return result;
	}

	public boolean equals(final Object object) {
		if (this == object)
			return true;
		if (object instanceof DangerType) {
			final DangerType obj2 = (DangerType) object;
			return ((isDispSeqNull() && obj2.isDispSeqNull()) || (getDispSeq() == obj2.getDispSeq()))
					&& getDangerTypeDesc().equals(obj2.getDangerTypeDesc());
		} else {
			return false;
		}
	}

	public static Hashtable loadObjectTable(final IlrDbDataSource dataSource, final DangerTypeSelection selection,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Hashtable loadedObjects = new Hashtable();
		try {
			final String query = IlrDbObject.formatSelectQuery(tableName, columnNames, selection,
					dataSource.isColumnQuoted());
			stmt = dataSource.getStatement();
			int typeID;
			String typeDesc;
			for (result = stmt.executeQuery(query); result.next(); loadedObjects.put(new Integer(typeID), new String(
					typeDesc))) {
				final DangerType instance = new DangerType(dataSource, result, true);
				typeID = instance.getDangerTypeId();
				typeDesc = instance.getDangerTypeDesc();
				final Object syncObject = instance.synchronize(false, withContextNotif);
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
