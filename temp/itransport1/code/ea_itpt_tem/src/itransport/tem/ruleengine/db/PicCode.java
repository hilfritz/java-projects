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
 * Pictogram code (table PIC_CODE)
 */
public class PicCode extends TEMDbObject {
	private static final Log LOG = LogFactory.getLog(PicCode.class);

	private String codeDesc = "";
	private String picFileName = "";
	// added for RP147-EA to differentiate EMAS pic codes from EA pic codes
	private String systemId = "";
	// added for EMAS Enhancement
	private String equipType = "";

	private static String tableName = "DBO.PIC_CODE";
	private static String[] keyColumnNames = { "CODE_ID" };
	private static String[] columnNames = { "CODE_DESC", "CODE_ID", "PIC_FILE_NAME", "ITS_ID", "EQUIP_TYPE" };

	/**
	 * DO NOT USE THIS CONSTRUCTOR - For testing only.
	 */
	protected PicCode(final IlrDbDataSource dataSource) {
		super(dataSource);
	}

	protected PicCode(final IlrDbDataSource dataSource, final ResultSet result, final boolean withRefSetting)
			throws SQLException {
		super(dataSource);

		this.codeDesc = result.getString("CODE_DESC");
		this.picFileName = result.getString("PIC_FILE_NAME");
		this.systemId = result.getString("ITS_ID");
		this.equipType = result.getString("EQUIP_TYPE");

		if (withRefSetting) {
			final Object[] keys = { new Integer(result.getInt("CODE_ID")), systemId, equipType };
			setReference(new IlrDbReference(keys, PicCode.class));
		}
	}

	public PicCode(final IlrDbDataSource dataSource, final String codeDesc, final int codeID, final String picFileName)
			throws SQLException {
		super(dataSource);
		if (picFileName == null) {
			throw new SQLException("The picFileName value must be different from null");
		}
		setReference(formatReference(codeID));
		this.codeDesc = codeDesc;
		this.picFileName = picFileName;
	}

	public PicCode(final IlrDbDataSource dataSource, final String codeDesc, final int codeID, final String picFileName,
			final String systemId) throws SQLException {
		super(dataSource);
		if (picFileName == null) {
			throw new SQLException("The picFileName value must be different from null");
		}
		setReference(formatReference(codeID));
		this.codeDesc = codeDesc;
		this.picFileName = picFileName;
		this.systemId = systemId;
	}

	public final void setCodeDesc(final String newValue) throws SQLException {
		this.codeDesc = newValue;
		notifyUpdateIlr(0, true, true);
	}

	public final void setCodeDescNull() throws SQLException {
		this.codeDesc = null;
		notifyUpdateIlr(0, true, true);
	}

	public final void setPicFileName(final String newValue) throws SQLException {
		if (newValue == null) {
			throw new SQLException("The parameter value must be different from null");
		}
		this.picFileName = newValue;
		notifyUpdateIlr(2, true, true);
	}

	public final void setSystemId(final String newValue) throws SQLException {
		if (newValue == null) {
			throw new SQLException("The parameter value must be different from null");
		}
		this.systemId = newValue;
		notifyUpdateIlr(3, true, true);
	}

	protected final void set(final IlrDbObject object) {
		final PicCode obj2 = (PicCode) object;
		this.codeDesc = obj2.codeDesc;
		setModification(0);
		this.picFileName = obj2.picFileName;
		setModification(2);
		this.systemId = obj2.systemId;
		setModification(3);
	}

	public final String getCodeDesc() {
		return this.codeDesc;
	}

	public final String getSystemId() {
		return this.systemId;
	}

	public final boolean isCodeDescNull() {
		return (getCodeDesc() == null);
	}

	public final boolean isSystemIdNull() {
		return (getSystemId() == null);
	}

	public final String getPicFileName() {
		return this.picFileName;
	}

	public String getEquipType() {
		return equipType;
	}

	public void setEquipType(String equipType) {
		this.equipType = equipType;
	}

	public final int getCodeID() {
		final Object key = getReference().getKeys()[0];
		return ((Number) key).intValue();
	}

	public static PicCode loadObject(final IlrDbDataSource dataSource, final IlrDbReference reference,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		PicCode instance = null;
		try {
			final PicCodeSelection selection = new PicCodeSelection();
			selection.setReference(reference);
			final String query = IlrDbObject.formatSelectQuery(tableName, columnNames, selection,
					dataSource.isColumnQuoted());
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			if (result.next()) {
				instance = new PicCode(dataSource, result, true);
				instance = (PicCode) instance.synchronize(false, withContextNotif);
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

	public static Vector loadObjects(final IlrDbDataSource dataSource, final PicCodeSelection selection,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final String query = IlrDbObject.formatSelectQuery(tableName, columnNames, selection,
					dataSource.isColumnQuoted());
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final PicCode instance = new PicCode(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}
		} catch (final Exception e) {
			LOG.error("PicCode.loadObjects() caught Exception: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("PicCode.loadObjects() caught Exception while closing: " + e.getMessage(), e);
			}
		}

		return loadedObjects;
	}

	public static Vector synchronizeObjects(final IlrDbDataSource dataSource, final PicCodeSelection selection,
			final boolean withContextNotif) throws SQLException {
		final Vector oldObjects = dataSource.getObjects("PicCode");
		final Vector loadedObjects = loadObjects(dataSource, selection, withContextNotif);

		for (int i = 0; i < oldObjects.size(); ++i) {
			final IlrDbObject object = (IlrDbObject) oldObjects.elementAt(i);
			if (!(loadedObjects.contains(object))) {
				object.notifyDeletion(false, withContextNotif);
			}
		}
		return loadedObjects;
	}

	public static PicCode insertObject(final IlrDbDataSource dataSource, final boolean withContextNotif,
			final String codeDesc, final int codeID, final String picFileName) throws SQLException {
		final PicCode instance = new PicCode(dataSource, codeDesc, codeID, picFileName);

		instance.notifyCreation(true, withContextNotif);
		return instance;
	}

	public final void deleteObject(final boolean withDBNotification) throws SQLException {
		notifyDeletion(withDBNotification, true);
	}

	public static void deleteObjects(final IlrDbDataSource dataSource, final PicCodeSelection selection,
			final boolean withDBNotification) throws SQLException {
		final String sqlQuery = IlrDbObject.formatSelectQuery(tableName, keyColumnNames, selection,
				dataSource.isColumnQuoted());
		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		while (ite.hasMoreElements()) {
			final PicCode instance = getObject(dataSource, (IlrDbReference) ite.nextElement());

			if (instance != null) {
				instance.deleteObject(withDBNotification);
			}
		}
	}

	public static PicCode getObject(final IlrDbDataSource dataSource, final IlrDbReference reference)
			throws SQLException {
		return ((PicCode) dataSource.getObject(reference));
	}

	public static Vector getObjects(final IlrDbDataSource dataSource, final PicCodeSelection selection)
			throws SQLException {
		final Vector objects = new Vector();
		final String sqlQuery = IlrDbObject.formatSelectQuery(tableName, keyColumnNames, selection,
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

	public static IlrDbReference formatReference(final int codeID) {
		final Object[] keys = { new Integer(codeID) };
		return new IlrDbReference(keys, PicCode.class);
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
				references.addElement(formatReference(result.getInt("CODE_ID")));
			}

		} catch (final Exception e) {
			LOG.error("PicCode.readReferences() caught Exception: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("PicCode.readReferences() caught Exception while closing: " + e.getMessage(), e);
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
			LOG.error("PicCode.readAndResolveReferences() caught Exception: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("PicCode.readAndResolveReferences() caught Exception while closing: " + e.getMessage(), e);
			}
		}

		return objects;
	}

	public final String getUpdateQuery() throws SQLException {
		final PicCodeSelection newValues = new PicCodeSelection();
		if (this.isModified(0)) {
			newValues.setCodeDesc(getCodeDesc());
		}
		if (this.isModified(2)) {
			newValues.setPicFileName(getPicFileName());
		}
		final PicCodeSelection whereClause = new PicCodeSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatUpdateQuery(tableName, newValues, whereClause);
	}

	public final String getDeleteQuery() throws SQLException {
		final PicCodeSelection whereClause = new PicCodeSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatDeleteQuery(tableName, whereClause);
	}

	public final String getInsertQuery() throws SQLException {
		final PicCodeSelection attribValues = new PicCodeSelection();
		attribValues.setReference(getReference());
		attribValues.setCodeDesc(getCodeDesc());
		attribValues.setPicFileName(getPicFileName());
		return IlrDbObject.formatInsertQuery(tableName, attribValues);
	}

	public final String toString() {
		final StringBuffer str = new StringBuffer();
		str.append(super.toString()).append(" ( ");
		Object value = null;
		value = getCodeDesc();
		str.append("codeDesc").append("=").append((value == null) ? "null" : value);
		str.append(" , ");
		str.append("codeID").append("=").append(getCodeID());
		str.append(" , ");
		value = getPicFileName();
		str.append("picFileName").append("=").append((value == null) ? "null" : value);
		str.append(" , ");
		value = getSystemId();
		str.append("systemId").append("=").append((value == null) ? "null" : value);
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
		result = HASHCODE_PRIME * result + ((this.codeDesc == null) ? 0 : this.codeDesc.hashCode());
		result = HASHCODE_PRIME * result + ((this.picFileName == null) ? 0 : this.picFileName.hashCode());
		return result;
	}

	public final boolean equals(final Object object) {
		if (this == object)
			return true;
		if (object instanceof PicCode) {
			final PicCode obj2 = (PicCode) object;
			return ((isCodeDescNull()) && (obj2.isCodeDescNull()))
					|| ((getCodeDesc().equals(obj2.getCodeDesc())) && (getPicFileName().equals(obj2.getPicFileName())));
		}

		return false;
	}

	public void resetRelations() throws SQLException {
	}
}