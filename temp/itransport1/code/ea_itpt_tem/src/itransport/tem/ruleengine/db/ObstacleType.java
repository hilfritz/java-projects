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
 * Obstacle Type. (table IR_OBSTACLE_TYPE)
 */
public class ObstacleType extends TEMDbObject {
	private static final Log LOG = LogFactory.getLog(ObstacleType.class);
	private int dispSeq;
	private boolean flagDispSeqNull;
	private String obstacleTypeDesc = "";
	private static String tableName = "DBO.IR_OBSTACLE_TYPE";
	private static String keyColumnNames[] = { "OBSTACLE_TYPE_ID" };
	private static String columnNames[] = { "DISP_SEQ", "OBSTACLE_TYPE_DESC", "OBSTACLE_TYPE_ID" };

	/**
	 * DO NOT USE THIS CONSTRUCTOR - For testing only.
	 */
	protected ObstacleType(final IlrDbDataSource dataSource) {
		super(dataSource);
	}
	protected ObstacleType(final IlrDbDataSource dataSource, final ResultSet result, final boolean withRefSetting)
	throws SQLException {
		super(dataSource);
		this.flagDispSeqNull = false;
		if (withRefSetting) {
			setReference(formatReference(result.getInt("OBSTACLE_TYPE_ID")));
		}
		this.dispSeq = result.getInt("DISP_SEQ");
		this.flagDispSeqNull = result.wasNull();
		this.obstacleTypeDesc = result.getString("OBSTACLE_TYPE_DESC");
	}

	public ObstacleType(final IlrDbDataSource dataSource, final int dispSeq, final String obstacleTypeDesc,
			final int obstacleTypeId) throws SQLException {
		super(dataSource);
		this.flagDispSeqNull = false;
		if (obstacleTypeDesc == null) {
			throw new SQLException("The obstacleTypeDesc value must be different from null");
		} else {
			setReference(formatReference(obstacleTypeId));
			this.dispSeq = dispSeq;
			this.obstacleTypeDesc = obstacleTypeDesc;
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

	public final void setObstacleTypeDesc(final String newValue) throws SQLException {
		if (newValue == null) {
			throw new SQLException("The parameter value must be different from null");
		} else {
			this.obstacleTypeDesc = newValue;
			notifyUpdateIlr(1, true, true);
			return;
		}
	}

	protected void set(final IlrDbObject object) {
		final ObstacleType obj2 = (ObstacleType) object;
		this.dispSeq = obj2.dispSeq;
		this.flagDispSeqNull = obj2.flagDispSeqNull;
		setModification(0);
		this.obstacleTypeDesc = obj2.obstacleTypeDesc;
		setModification(1);
	}

	public final int getDispSeq() {
		return this.dispSeq;
	}

	public final boolean isDispSeqNull() {
		return this.flagDispSeqNull;
	}

	public final String getObstacleTypeDesc() {
		return this.obstacleTypeDesc;
	}

	public final int getObstacleTypeId() {
		final Object key = getReference().getKeys()[0];
		return ((Number) key).intValue();
	}

	public static ObstacleType loadObject(final IlrDbDataSource dataSource, final IlrDbReference reference,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		ObstacleType instance = null;
		try {
			final ObstacleTypeSelection selection = new ObstacleTypeSelection();
			selection.setReference(reference);
			final String query = IlrDbObject.formatSelectQuery(tableName, columnNames, selection, dataSource
					.isColumnQuoted());
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);
			if (result.next()) {
				instance = new ObstacleType(dataSource, result, true);
				instance = (ObstacleType) instance.synchronize(false, withContextNotif);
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

	public static Vector loadObjects(final IlrDbDataSource dataSource, final ObstacleTypeSelection selection,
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
				final ObstacleType instance = new ObstacleType(dataSource, result, true);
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

	public static Vector synchronizeObjects(final IlrDbDataSource dataSource, final ObstacleTypeSelection selection,
			final boolean withContextNotif) throws SQLException {
		final Vector oldObjects = dataSource.getObjects("ObstacleType");
		final Vector loadedObjects = loadObjects(dataSource, selection, withContextNotif);
		for (int i = 0; i < oldObjects.size(); i++) {
			final IlrDbObject object = (IlrDbObject) oldObjects.elementAt(i);
			if (!loadedObjects.contains(object)) {
				object.notifyDeletion(false, withContextNotif);
			}
		}

		return loadedObjects;
	}

	public static ObstacleType insertObject(final IlrDbDataSource dataSource, final boolean withContextNotif,
			final int dispSeq, final String obstacleTypeDesc, final int obstacleTypeId) throws SQLException {
		final ObstacleType instance = new ObstacleType(dataSource, dispSeq, obstacleTypeDesc, obstacleTypeId);
		instance.notifyCreation(true, withContextNotif);
		return instance;
	}

	public void deleteObject(final boolean withDBNotification) throws SQLException {
		notifyDeletion(withDBNotification, true);
	}

	public static void deleteObjects(final IlrDbDataSource dataSource, final ObstacleTypeSelection selection,
			final boolean withDBNotification) throws SQLException {
		final String sqlQuery = IlrDbObject.formatSelectQuery(tableName, keyColumnNames, selection, dataSource
				.isColumnQuoted());
		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		do {
			if (!ite.hasMoreElements()) {
				break;
			}
			final ObstacleType instance = getObject(dataSource, (IlrDbReference) ite.nextElement());
			if (instance != null) {
				instance.deleteObject(withDBNotification);
			}
		} while (true);
	}

	public static ObstacleType getObject(final IlrDbDataSource dataSource, final IlrDbReference reference)
	throws SQLException {
		return (ObstacleType) dataSource.getObject(reference);
	}

	public static Vector getObjects(final IlrDbDataSource dataSource, final ObstacleTypeSelection selection)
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

	public static IlrDbReference formatReference(final int obstacleTypeId) {
		final Object keys[] = { new Integer(obstacleTypeId) };
		return new IlrDbReference(keys, ObstacleType.class);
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
				final int obstacleTypeId = result.getInt("OBSTACLE_TYPE_ID");
				if (!result.wasNull()) {
					references.addElement(formatReference(obstacleTypeId));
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
		final ObstacleTypeSelection newValues = new ObstacleTypeSelection();
		if (isModified(0)) {
			if (isDispSeqNull()) {
				newValues.setDispSeqNull();
			} else {
				newValues.setDispSeq(getDispSeq());
			}
		}
		if (isModified(1)) {
			newValues.setObstacleTypeDesc(getObstacleTypeDesc());
		}
		final ObstacleTypeSelection whereClause = new ObstacleTypeSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatUpdateQuery(tableName, newValues, whereClause);
	}

	public String getDeleteQuery() throws SQLException {
		final ObstacleTypeSelection whereClause = new ObstacleTypeSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatDeleteQuery(tableName, whereClause);
	}

	public String getInsertQuery() throws SQLException {
		final ObstacleTypeSelection attribValues = new ObstacleTypeSelection();
		attribValues.setReference(getReference());
		if (isDispSeqNull()) {
			attribValues.setDispSeqNull();
		} else {
			attribValues.setDispSeq(getDispSeq());
		}
		attribValues.setObstacleTypeDesc(getObstacleTypeDesc());
		return IlrDbObject.formatInsertQuery(tableName, attribValues);
	}

	public String toString() {
		final StringBuffer str = new StringBuffer();
		str.append(super.toString()).append(" ( ");
		Object value = null;
		str.append("dispSeq").append("=").append(getDispSeq());
		str.append(" , ");
		value = getObstacleTypeDesc();
		str.append("obstacleTypeDesc").append("=").append(value != null ? value : "null");
		str.append(" , ");
		str.append("obstacleTypeId").append("=").append(getObstacleTypeId());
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
		result = HASHCODE_PRIME * result + ((this.obstacleTypeDesc == null) ? 0 : this.obstacleTypeDesc.hashCode());
		return result;
	}

	public boolean equals(final Object object) {
		if (this == object)
			return true;
		if (object instanceof ObstacleType) {
			final ObstacleType obj2 = (ObstacleType) object;
			return  ((isDispSeqNull() && obj2.isDispSeqNull()) || (getDispSeq() == obj2.getDispSeq()))
			&& getObstacleTypeDesc().equals(obj2.getObstacleTypeDesc());
		} else {
			return false;
		}
	}

	public static Hashtable loadObjectTable(final IlrDbDataSource dataSource, final ObstacleTypeSelection selection,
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
			for (result = stmt.executeQuery(query); result.next(); loadedObjects.put(new Integer(typeID), new String(
					typeDesc))) {
				final ObstacleType instance = new ObstacleType(dataSource, result, true);
				typeID = instance.getObstacleTypeId();
				typeDesc = instance.getObstacleTypeDesc();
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
