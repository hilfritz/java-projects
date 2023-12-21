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
 * EAC Layout. (table EAC_ENT_EXI_DESC)
 */
public class EaEntExitDesc extends TEMDbObject {
	private static final Log LOG = LogFactory.getLog(EaEntExitDesc.class);

	private String type; // CVMS, RVMS, CN, SR, LR
	private int dir;
	private float refPoint;
	private String slipDesc;
	private String eacId;
	private int slipDescDir;

	public static final String TABLE_NAME = "DBO.EAC_ENT_EXI_DESC";

	public static String[] keyColumnNames = { "OBJ_ID" };

	public static String[] columnNames = { "OBJ_ID", "TYPE", "EAC_ID", "REF_POINT", "DIR", "SLIP_DESC", "SLIP_DESC_DIR" };

	/**
	 * DO NOT USE THIS CONSTRUCTOR - For testing only.
	 */
	protected EaEntExitDesc(final IlrDbDataSource dataSource) {
		super(dataSource);
	}

	protected EaEntExitDesc(final IlrDbDataSource dataSource, final ResultSet result, final boolean withRefSetting)
			throws SQLException {
		super(dataSource);
		if (withRefSetting) {
			setReference(formatReference(result.getString("OBJ_ID")));
		}

		this.type = result.getString("TYPE");
		this.eacId = result.getString("EAC_ID");
		this.refPoint = result.getFloat("REF_POINT");
		this.dir = result.getInt("DIR");
		this.slipDesc = result.getString("SLIP_DESC");
		this.slipDescDir = result.getInt("SLIP_DESC_DIR");

	}

	public EaEntExitDesc(final IlrDbDataSource dataSource, final String objId, final String type, final String eacId,
			final float refPoint, final int dir, final String slipDesc, final int slipDescDir) throws SQLException {
		super(dataSource);
		if (objId == null) {
			throw new SQLException("The obj_id value must be different from null");
		}
		setReference(formatReference(objId));

		this.type = type;
		this.eacId = eacId;
		this.refPoint = refPoint;
		this.dir = dir;
		this.slipDesc = slipDesc;
		this.slipDescDir = slipDescDir;

	}

	protected void set(final IlrDbObject object) {
		final EaEntExitDesc obj2 = (EaEntExitDesc) object;

		this.type = obj2.type;
		setModification(1);
		this.eacId = obj2.eacId;
		setModification(2);
		this.refPoint = obj2.refPoint;
		setModification(3);
		this.dir = obj2.dir;
		setModification(4);
		this.slipDesc = obj2.slipDesc;
		setModification(5);
		this.slipDescDir = obj2.slipDescDir;
		setModification(6);
	}

	public static Vector loadObject(final IlrDbDataSource dataSource, final EaEntExitSelection selection,
			final boolean withContextNotif, final String objId) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		EaEntExitDesc instance = null;
		Vector vEaEntExitDesc = new Vector();
		try {

			final String query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection, dataSource
					.isColumnQuoted())
					+ " WHERE OBJ_ID= '" + objId + "'";

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				instance = new EaEntExitDesc(dataSource, result, true);
				vEaEntExitDesc.add(instance);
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

		return vEaEntExitDesc;
	}

	public static Vector loadObjects(final IlrDbDataSource dataSource, final EaEntExitSelection selection,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final String query = IlrDbObject.formatSelectQuery(TABLE_NAME, columnNames, selection, dataSource
					.isColumnQuoted());

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final EaEntExitDesc instance = new EaEntExitDesc(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("loadObjects(): " + e.getMessage(), e);
		} finally {
			try {
				stmt.close();
				result.close();
			} catch (final Exception e) {
				LOG.error("loadObjects() - exception caught while closing: " + e.getMessage(), e);
			}
		}

		return loadedObjects;
	}

	public static Vector synchronizeObjects(final IlrDbDataSource dataSource, final EaEntExitSelection selection,
			final boolean withContextNotif) throws SQLException {
		final Vector oldObjects = dataSource.getObjects("EaEntExitDesc");
		final Vector loadedObjects = loadObjects(dataSource, selection, withContextNotif);

		for (int i = 0; i < oldObjects.size(); ++i) {
			final IlrDbObject object = (IlrDbObject) oldObjects.elementAt(i);
			if (!(loadedObjects.contains(object))) {
				object.notifyDeletion(false, withContextNotif);
			}
		}
		return loadedObjects;
	}

	public final String getEacId() {
		return this.eacId;
	}

	public final String getObjectId() {
		final Object key = getReference().getKeys()[0];
		return ((String) key);
	}

	public final int getDir() {
		return this.dir;
	}

	public final String getSlipDesc() {
		return this.slipDesc;
	}

	public final int getSlipDescDir() {
		return this.slipDescDir;
	}

	public String getType() {
		return type;
	}

	public float getRefPoint() {
		return refPoint;
	}

	public void setType(String objectType) {
		this.type = objectType;
		notifyUpdateIlr(1, true, true);
	}

	public void setEacId(String eacId) {
		this.eacId = eacId;
		notifyUpdateIlr(2, true, true);
	}

	public void setRefPoint(float refPoint) {
		this.refPoint = refPoint;
		notifyUpdateIlr(3, true, true);
	}

	public void setDir(int dir) {
		this.dir = dir;
		notifyUpdateIlr(4, true, true);
	}

	public void setSlipDesc(String slipDesc) {
		this.slipDesc = slipDesc;
		notifyUpdateIlr(5, true, true);
	}

	public void setSlipDescDir(int slipDescDir) {
		this.slipDescDir = slipDescDir;
		notifyUpdateIlr(6, true, true);
	}

	public static EaEntExitDesc insertObject(final IlrDbDataSource dataSource, final boolean withContextNotif,
			final String objId, final String type, final String eacId, final float refPoint, final int dir,
			final String slipDesc, final int slipDescDir) throws SQLException {
		final EaEntExitDesc instance = new EaEntExitDesc(dataSource, objId, type, eacId, refPoint, dir, slipDesc,
				slipDescDir);

		instance.notifyCreation(true, withContextNotif);
		return instance;
	}

	public void deleteObject(final boolean withDBNotification) throws SQLException {
		notifyDeletion(withDBNotification, true);
	}

	public static void deleteObjects(final IlrDbDataSource dataSource, final EaEntExitSelection selection,
			final boolean withDBNotification) throws SQLException {
		final String sqlQuery = IlrDbObject.formatSelectQuery(TABLE_NAME, keyColumnNames, selection, dataSource
				.isColumnQuoted());
		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		while (ite.hasMoreElements()) {
			final EaEntExitDesc instance = getObject(dataSource, (IlrDbReference) ite.nextElement());

			if (instance != null) {
				instance.deleteObject(withDBNotification);
			}
		}
	}

	public static EaEntExitDesc getObject(final IlrDbDataSource dataSource, final IlrDbReference reference)
			throws SQLException {
		return ((EaEntExitDesc) dataSource.getObject(reference));
	}

	public static Vector getObjects(final IlrDbDataSource dataSource, final EaEntExitSelection selection)
			throws SQLException {
		final Vector objects = new Vector();
		final String sqlQuery = IlrDbObject.formatSelectQuery(TABLE_NAME, keyColumnNames, selection, dataSource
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

	public static IlrDbReference formatReference(final String objId) {
		final Object[] keys = { objId };

		return new IlrDbReference(keys, EaEntExitDesc.class);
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
				references.addElement(formatReference(result.getString("OBJ_ID")));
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
		String objId = "";
		int dir = -1;
		String locationId = "";

		try {
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(sqlQuery);
			while (result.next()) {
				objId = result.getString(keyColumnNames[0]);
				final IlrDbReference ref = formatReference(objId);

				if (result.wasNull()) {
					continue;
				}

				Object obj = getObject(dataSource, ref);
				if (obj == null) {
					obj = loadObject(dataSource, new EaEntExitSelection(), false, objId);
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

	public String getUpdateQuery() throws SQLException {
		final EaEntExitSelection newValues = new EaEntExitSelection();
		if (this.isModified(1)) {
			newValues.setType(getType());
		}
		if (this.isModified(2)) {
			newValues.setEacId(getEacId());
		}

		if (this.isModified(3)) {
			newValues.setRefPoint(getRefPoint());
		}

		if (this.isModified(4)) {
			newValues.setDir(getDir());
		}

		if (this.isModified(5)) {
			newValues.setSlipDesc(getSlipDesc());
		}

		final EaEntExitSelection whereClause = new EaEntExitSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatUpdateQuery(TABLE_NAME, newValues, whereClause);
	}

	public String getDeleteQuery() throws SQLException {
		final EaEntExitSelection whereClause = new EaEntExitSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatDeleteQuery(TABLE_NAME, whereClause);
	}

	public String getInsertQuery() throws SQLException {
		final EaEntExitSelection attribValues = new EaEntExitSelection();
		attribValues.setReference(getReference());
		attribValues.setType(getType());
		attribValues.setEacId(getEacId());

		attribValues.setRefPoint(getRefPoint());
		attribValues.setDir(getDir());
		attribValues.setSlipDesc(getSlipDesc());

		return IlrDbObject.formatInsertQuery(TABLE_NAME, attribValues);
	}

	public String toString() {
		final StringBuffer str = new StringBuffer();
		str.append(super.toString()).append(" ( ");
		Object value = null;
		value = getObjectId();
		str.append("OBJ_ID").append("=").append(value);
		str.append(" , ");
		value = getType();
		str.append("TYPE").append("=").append(value);
		str.append(" , ");
		str.append("EAC_ID").append("=").append(getEacId());
		str.append(" , ");
		str.append("REF_POINT").append("=").append(getRefPoint());
		str.append(" , ");
		str.append("DIR").append("=").append(getDir());
		str.append(" , ");
		str.append("SLIP_DESC").append("=").append(getSlipDesc());
		str.append(" , ");
		str.append("SLIP_DESC_DIR").append("=").append(getSlipDescDir());
		return str.toString();
	}

}