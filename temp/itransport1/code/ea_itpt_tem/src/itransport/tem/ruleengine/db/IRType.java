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
 * Incident Report Type. (table IR_TYPE)
 */
public class IRType extends TEMDbObject {
	private static final Log LOG = LogFactory.getLog(IRType.class);

	private String typeDesc = "";
	private static String tableName = "DBO.IR_TYPE";
	private static String[] keyColumnNames = { "TYPE_ID" };
	private static String[] columnNames = { "TYPE_DESC", "TYPE_ID" };
	
	/**
	 * DO NOT USE THIS CONSTRUCTOR - For testing only.
	 */
	protected IRType(final IlrDbDataSource dataSource) {
		super(dataSource);
	}
	
	protected IRType(final IlrDbDataSource dataSource, final ResultSet result, final boolean withRefSetting)
			throws SQLException {
		super(dataSource);
		if (withRefSetting) {
			setReference(formatReference(result.getInt("TYPE_ID")));
		}
		this.typeDesc = result.getString("TYPE_DESC");
	}

	public IRType(final IlrDbDataSource dataSource, final String typeDesc, final int typeId) throws SQLException {
		super(dataSource);
		if (typeDesc == null) {
			throw new SQLException("The typeDesc value must be different from null");
		} else {
			setReference(formatReference(typeId));
			this.typeDesc = typeDesc;
			return;
		}
	}

	public final void setTypeDesc(final String newValue) throws SQLException {
		if (newValue == null) {
			throw new SQLException("The parameter value must be different from null");
		} else {
			this.typeDesc = newValue;
			notifyUpdateIlr(0, true, true);
			return;
		}
	}

	protected final void set(final IlrDbObject object) {
		final IRType obj2 = (IRType) object;
		this.typeDesc = obj2.typeDesc;
		setModification(0);
	}

	public final String getTypeDesc() {
		return this.typeDesc;
	}

	public final int getTypeId() {
		final Object key = getReference().getKeys()[0];
		return ((Number) key).intValue();
	}

	public static IRType loadObject(final IlrDbDataSource dataSource, final IlrDbReference reference,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		IRType instance = null;
		try {
			final IRTypeSelection selection = new IRTypeSelection();
			selection.setReference(reference);
			final String query = IlrDbObject.formatSelectQuery(tableName, columnNames, selection, dataSource
					.isColumnQuoted());
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);
			if (result.next()) {
				instance = new IRType(dataSource, result, true);
				instance = (IRType) instance.synchronize(false, withContextNotif);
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

	public static Vector loadObjects(final IlrDbDataSource dataSource, final IRTypeSelection selection,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final String query = IlrDbObject.formatSelectQuery(tableName, columnNames, selection, dataSource
					.isColumnQuoted());
			stmt = dataSource.getStatement();
			Object syncObject;
			for (result = stmt.executeQuery(query); result.next(); loadedObjects.addElement(syncObject)) {
				final IRType instance = new IRType(dataSource, result, true);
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

	public static Vector synchronizeObjects(final IlrDbDataSource dataSource, final IRTypeSelection selection,
			final boolean withContextNotif) throws SQLException {
		final Vector oldObjects = dataSource.getObjects("IRType");
		final Vector loadedObjects = loadObjects(dataSource, selection, withContextNotif);
		for (int i = 0; i < oldObjects.size(); i++) {
			final IlrDbObject object = (IlrDbObject) oldObjects.elementAt(i);
			if (!loadedObjects.contains(object)) {
				object.notifyDeletion(false, withContextNotif);
			}
		}

		return loadedObjects;
	}

	public static IRType insertObject(final IlrDbDataSource dataSource, final boolean withContextNotif,
			final String typeDesc, final int typeId) throws SQLException {
		final IRType instance = new IRType(dataSource, typeDesc, typeId);
		instance.notifyCreation(true, withContextNotif);
		return instance;
	}

	public final void deleteObject(final boolean withDBNotification) throws SQLException {
		notifyDeletion(withDBNotification, true);
	}

	public static void deleteObjects(final IlrDbDataSource dataSource, final IRTypeSelection selection,
			final boolean withDBNotification) throws SQLException {
		final String sqlQuery = IlrDbObject.formatSelectQuery(tableName, keyColumnNames, selection, dataSource
				.isColumnQuoted());
		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		do {
			if (!ite.hasMoreElements()) {
				break;
			}
			final IRType instance = getObject(dataSource, (IlrDbReference) ite.nextElement());
			if (instance != null) {
				instance.deleteObject(withDBNotification);
			}
		} while (true);
	}

	public static IRType getObject(final IlrDbDataSource dataSource, final IlrDbReference reference)
			throws SQLException {
		return (IRType) dataSource.getObject(reference);
	}

	public static Vector getObjects(final IlrDbDataSource dataSource, final IRTypeSelection selection)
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

	public static IlrDbReference formatReference(final int typeId) {
		final Object[] keys = { new Integer(typeId) };
		return new IlrDbReference(keys, IRType.class);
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
				references.addElement(formatReference(result.getInt("TYPE_ID")));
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

	public final String getUpdateQuery() throws SQLException {
		final IRTypeSelection newValues = new IRTypeSelection();
		if (isModified(0)) {
			newValues.setTypeDesc(getTypeDesc());
		}
		final IRTypeSelection whereClause = new IRTypeSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatUpdateQuery(tableName, newValues, whereClause);
	}

	public final String getDeleteQuery() throws SQLException {
		final IRTypeSelection whereClause = new IRTypeSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatDeleteQuery(tableName, whereClause);
	}

	public final String getInsertQuery() throws SQLException {
		final IRTypeSelection attribValues = new IRTypeSelection();
		attribValues.setReference(getReference());
		attribValues.setTypeDesc(getTypeDesc());
		return IlrDbObject.formatInsertQuery(tableName, attribValues);
	}

	public final String toString() {
		final StringBuffer str = new StringBuffer();
		str.append(super.toString()).append(" ( ");
		Object value = null;
		value = getTypeDesc();
		str.append("typeDesc").append("=").append(value != null ? value : "null");
		str.append(" , ");
		str.append("typeId").append("=").append(getTypeId());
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
		result = HASHCODE_PRIME * result + ((this.typeDesc == null) ? 0 : this.typeDesc.hashCode());
		return result;
	}

	public boolean equals(final Object object) {
		if (this == object)
			return true;
		if (object instanceof IRType) {
			final IRType obj2 = (IRType) object;
			return getTypeDesc().equals(obj2.getTypeDesc());
		} else {
			return false;
		}
	}

	public static Hashtable loadObjectTable(final IlrDbDataSource dataSource, final IRTypeSelection selection,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Hashtable loadedObjects = new Hashtable();
		try {
			final String query = IlrDbObject.formatSelectQuery(tableName, columnNames, selection, dataSource
					.isColumnQuoted());
			stmt = dataSource.getStatement();
			int typeID;
			String typeDesc;
			for (result = stmt.executeQuery(query); result.next(); loadedObjects.put(new Integer(typeID),  typeDesc)) {
				final IRType instance = new IRType(dataSource, result, true);
				typeID = instance.getTypeId();
				typeDesc = instance.getTypeDesc();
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