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
 * Expressway Config. (table EWAY_CONFIG)
 */
public class EwayConfig extends TEMDbObject {
	private static final Log LOG = LogFactory.getLog(EwayConfig.class);

	private float ewayErp;
	private String ewayDdo;
	private String ewayDup;
	private int ewayIst;
	private String ewayLab;
	private float ewaySrp;
	private String ewayName;
	private static final String TABLENAME = "DBO.EWAY_CONFIG";
	private static String[] keyColumnNames = { "EWAY_CODE" };
	private static String[] columnNames = { "EWAY_CODE", "EWAY_ERP", "EWAY_DDO", "EWAY_DUP", "EWAY_IST", "EWAY_LAB",
			"EWAY_SRP", "EWAY_NAME" };

	/**
	 * DO NOT USE THIS CONSTRUCTOR - For testing only.
	 */
	protected EwayConfig(final IlrDbDataSource dataSource) {
		super(dataSource);
	}

	protected EwayConfig(final IlrDbDataSource dataSource, final ResultSet result, final boolean withRefSetting)
			throws SQLException {
		super(dataSource);
		if (withRefSetting) {
			setReference(formatReference(result.getInt("EWAY_CODE")));
		}
		this.ewayErp = result.getFloat("EWAY_ERP");
		this.ewayDdo = result.getString("EWAY_DDO");
		this.ewayDup = result.getString("EWAY_DUP");
		this.ewayIst = result.getInt("EWAY_IST");
		this.ewayLab = result.getString("EWAY_LAB");
		this.ewaySrp = result.getFloat("EWAY_SRP");
		this.ewayName = result.getString("EWAY_NAME");
	}

	public EwayConfig(final IlrDbDataSource dataSource, final int ewayCode, final float ewayErp, final String ewayDdo,
			final String ewayDup, final int ewayIst, final String ewayLab, final float ewaySrp, final String ewayName)
			throws SQLException {
		super(dataSource);
		if (ewayDdo == null) {
			throw new SQLException("The ewayDdo value must be different from null");
		}
		if (ewayDup == null) {
			throw new SQLException("The ewayDup value must be different from null");
		}
		if (ewayLab == null) {
			throw new SQLException("The ewayLab value must be different from null");
		}
		setReference(formatReference(ewayCode));
		this.ewayErp = ewayErp;
		this.ewayDdo = ewayDdo;
		this.ewayDup = ewayDup;
		this.ewayIst = ewayIst;
		this.ewayLab = ewayLab;
		this.ewaySrp = ewaySrp;
		this.ewayName = ewayName;
	}

	public final void setEwayErp(final float newValue) throws SQLException {
		this.ewayErp = newValue;
		notifyUpdateIlr(1, true, true);
	}

	public final void setEwayDdo(final String newValue) throws SQLException {
		if (newValue == null) {
			throw new SQLException("The parameter value must be different from null");
		}
		this.ewayDdo = newValue;
		notifyUpdateIlr(2, true, true);
	}

	public final void setEwayDup(final String newValue) throws SQLException {
		if (newValue == null) {
			throw new SQLException("The parameter value must be different from null");
		}
		this.ewayDup = newValue;
		notifyUpdateIlr(3, true, true);
	}

	public final void setEwayIst(final int newValue) throws SQLException {
		this.ewayIst = newValue;
		notifyUpdateIlr(4, true, true);
	}

	public final void setEwayLab(final String newValue) throws SQLException {
		if (newValue == null) {
			throw new SQLException("The parameter value must be different from null");
		}
		this.ewayLab = newValue;
		notifyUpdateIlr(5, true, true);
	}

	public final void setEwaySrp(final float newValue) throws SQLException {
		this.ewaySrp = newValue;
		notifyUpdateIlr(6, true, true);
	}

	public final void setEwayName(final String newValue) throws SQLException {
		this.ewayName = newValue;
		notifyUpdateIlr(7, true, true);
	}

	public final void setEwayNameNull() throws SQLException {
		this.ewayName = null;
		notifyUpdateIlr(7, true, true);
	}

	protected final void set(final IlrDbObject object) {
		final EwayConfig obj2 = (EwayConfig) object;
		this.ewayErp = obj2.ewayErp;
		setModification(1);
		this.ewayDdo = obj2.ewayDdo;
		setModification(2);
		this.ewayDup = obj2.ewayDup;
		setModification(3);
		this.ewayIst = obj2.ewayIst;
		setModification(4);
		this.ewayLab = obj2.ewayLab;
		setModification(5);
		this.ewaySrp = obj2.ewaySrp;
		setModification(6);
		this.ewayName = obj2.ewayName;
		setModification(7);
	}

	public final float getEwayErp() {
		return this.ewayErp;
	}

	public final String getEwayDdo() {
		return this.ewayDdo;
	}

	public final String getEwayDup() {
		return this.ewayDup;
	}

	public final int getEwayIst() {
		return this.ewayIst;
	}

	public final String getEwayLab() {
		return this.ewayLab;
	}

	public final float getEwaySrp() {
		return this.ewaySrp;
	}

	public final String getEwayName() {
		return this.ewayName;
	}

	public final boolean isEwayNameNull() {
		return (getEwayName() == null);
	}

	public final int getEwayCode() {
		final Object key = getReference().getKeys()[0];
		return ((Number) key).intValue();
	}

	public static EwayConfig loadObject(final IlrDbDataSource dataSource, final IlrDbReference reference,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		EwayConfig instance = null;
		try {
			final EwayConfigSelection selection = new EwayConfigSelection();
			selection.setReference(reference);
			final String query = IlrDbObject.formatSelectQuery(TABLENAME, columnNames, selection, dataSource
					.isColumnQuoted());
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			if (result.next()) {
				instance = new EwayConfig(dataSource, result, true);
				instance = (EwayConfig) instance.synchronize(false, withContextNotif);
			}
		} catch (final Exception e) {
			LOG.error("loadObject() - exception caught while closing: " + e.getMessage(), e);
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

	public static Vector loadObjects(final IlrDbDataSource dataSource, final EwayConfigSelection selection,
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
				final EwayConfig instance = new EwayConfig(dataSource, result, true);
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

	public static Vector synchronizeObjects(final IlrDbDataSource dataSource, final EwayConfigSelection selection,
			final boolean withContextNotif) throws SQLException {
		final Vector oldObjects = dataSource.getObjects("EwayConfig");
		final Vector loadedObjects = loadObjects(dataSource, selection, withContextNotif);

		for (int i = 0; i < oldObjects.size(); ++i) {
			final IlrDbObject object = (IlrDbObject) oldObjects.elementAt(i);
			if (!(loadedObjects.contains(object))) {
				object.notifyDeletion(false, withContextNotif);
			}
		}
		return loadedObjects;
	}

	public static EwayConfig insertObject(final IlrDbDataSource dataSource, final boolean withContextNotif,
			final int ewayCode, final float ewayErp, final String ewayDdo, final String ewayDup, final int ewayIst,
			final String ewayLab, final float ewaySrp, final String ewayName) throws SQLException {
		final EwayConfig instance = new EwayConfig(dataSource, ewayCode, ewayErp, ewayDdo, ewayDup, ewayIst, ewayLab,
				ewaySrp, ewayName);

		instance.notifyCreation(true, withContextNotif);
		return instance;
	}

	public final void deleteObject(final boolean withDBNotification) throws SQLException {
		notifyDeletion(withDBNotification, true);
	}

	public static void deleteObjects(final IlrDbDataSource dataSource, final EwayConfigSelection selection,
			final boolean withDBNotification) throws SQLException {
		final String sqlQuery = IlrDbObject.formatSelectQuery(TABLENAME, keyColumnNames, selection, dataSource
				.isColumnQuoted());
		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		while (ite.hasMoreElements()) {
			final EwayConfig instance = getObject(dataSource, (IlrDbReference) ite.nextElement());

			if (instance != null) {
				instance.deleteObject(withDBNotification);
			}
		}
	}

	public static EwayConfig getObject(final IlrDbDataSource dataSource, final IlrDbReference reference)
			throws SQLException {
		return ((EwayConfig) dataSource.getObject(reference));
	}

	public static Vector getObjects(final IlrDbDataSource dataSource, final EwayConfigSelection selection)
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

	public static IlrDbReference formatReference(final int ewayCode) {
		final Object[] keys = { new Integer(ewayCode) };
		return new IlrDbReference(keys, EwayConfig.class);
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
				references.addElement(formatReference(result.getInt("EWAY_CODE")));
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
		final EwayConfigSelection newValues = new EwayConfigSelection();
		if (this.isModified(1)) {
			newValues.setEwayErp(getEwayErp());
		}
		if (this.isModified(2)) {
			newValues.setEwayDdo(getEwayDdo());
		}
		if (this.isModified(3)) {
			newValues.setEwayDup(getEwayDup());
		}
		if (this.isModified(4)) {
			newValues.setEwayIst(getEwayIst());
		}
		if (this.isModified(5)) {
			newValues.setEwayLab(getEwayLab());
		}
		if (this.isModified(6)) {
			newValues.setEwaySrp(getEwaySrp());
		}
		if (this.isModified(7)) {
			newValues.setEwayName(getEwayName());
		}
		final EwayConfigSelection whereClause = new EwayConfigSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatUpdateQuery(TABLENAME, newValues, whereClause);
	}

	public final String getDeleteQuery() throws SQLException {
		final EwayConfigSelection whereClause = new EwayConfigSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatDeleteQuery(TABLENAME, whereClause);
	}

	public final String getInsertQuery() throws SQLException {
		final EwayConfigSelection attribValues = new EwayConfigSelection();
		attribValues.setReference(getReference());
		attribValues.setEwayErp(getEwayErp());
		attribValues.setEwayDdo(getEwayDdo());
		attribValues.setEwayDup(getEwayDup());
		attribValues.setEwayIst(getEwayIst());
		attribValues.setEwayLab(getEwayLab());
		attribValues.setEwaySrp(getEwaySrp());
		attribValues.setEwayName(getEwayName());
		return IlrDbObject.formatInsertQuery(TABLENAME, attribValues);
	}

	public final String toString() {
		Object value = null;

		final StringBuffer str = new StringBuffer(250);
		str.append(super.toString());
		str.append(" (  ewayCode=").append(getEwayCode());
		str.append(" ,  ewayErp=").append(getEwayErp());
		value = getEwayDdo();
		str.append(" , ewayDdo=").append((value == null) ? "null" : value);
		value = getEwayDup();
		str.append(" , ewayDup=").append((value == null) ? "null" : value);
		str.append(" , ewayIst=").append(getEwayIst());
		value = getEwayLab();
		str.append(" , ewayLab=").append((value == null) ? "null" : value);
		str.append(" , ewaySrp=").append(getEwaySrp());
		value = getEwayName();
		str.append(" , eway_name=").append((value == null) ? "null" : value);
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
		result = HASHCODE_PRIME * result + ((this.ewayDdo == null) ? 0 : this.ewayDdo.hashCode());
		result = HASHCODE_PRIME * result + ((this.ewayDup == null) ? 0 : this.ewayDup.hashCode());
		result = HASHCODE_PRIME * result + Float.floatToIntBits(this.ewayErp);
		result = HASHCODE_PRIME * result + this.ewayIst;
		result = HASHCODE_PRIME * result + ((this.ewayLab == null) ? 0 : this.ewayLab.hashCode());
		result = HASHCODE_PRIME * result + ((this.ewayName == null) ? 0 : this.ewayName.hashCode());
		result = HASHCODE_PRIME * result + Float.floatToIntBits(this.ewaySrp);
		return result;
	}

	public final boolean equals(final Object object) {
		if (this == object)
			return true;

		if (!(object instanceof EwayConfig)) {
			return false;
		}
		final EwayConfig obj2 = (EwayConfig) object;
		return (getEwayErp() == obj2.getEwayErp()) && (getEwayDdo().equals(obj2.getEwayDdo()))
				&& (getEwayDup().equals(obj2.getEwayDup())) && (getEwayIst() == obj2.getEwayIst())
				&& (getEwayLab().equals(obj2.getEwayLab())) && (getEwaySrp() == obj2.getEwaySrp())
				&& ((isEwayNameNull() && obj2.isEwayNameNull()) || (getEwayName().equals(obj2.getEwayName())));

	}

}