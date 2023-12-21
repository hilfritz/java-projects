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
 * Site Split Plan. (table SITE_SPLIT_PLAN)
 */
public class SiteSplitPlan extends TEMDbObject {
	private static final Log LOG = LogFactory.getLog(SiteSplitPlan.class);

	private int dcl;
	private boolean flagDclNull = false;
	private int features;
	private boolean flagFeaturesNull = false;
	private int flags;
	private int lateDemandThreshold;
	private boolean flagLateDemandThresholdNull = false;
	private String nextPhase = "";
	private int splitVal;
	private boolean flagSplitValNull = false;

	private static String tableName = "DBO.SITE_SPLIT_PLAN";

	private static String[] keyColumnNames = { "PHASE_ID", "SITE_ID", "SPLIT_PLAN_NO" };

	private static String[] columnNames = { "DCL", "FEATURES", "FLAGS", "LATE_DEMAND_THRESHOLD", "NEXT_PHASE",
			"PHASE_ID", "SITE_ID", "SPLIT_PLAN_NO", "SPLIT_VAL" };

	/**
	 * DO NOT USE THIS CONSTRUCTOR - For testing only.
	 */
	protected SiteSplitPlan(final IlrDbDataSource dataSource) {
		super(dataSource);
	}

	protected SiteSplitPlan(final IlrDbDataSource dataSource, final ResultSet result, final boolean withRefSetting)
			throws SQLException {
		super(dataSource);
		if (withRefSetting) {
			setReference(formatReference(result.getString("PHASE_ID"), result.getInt("SITE_ID"), result
					.getInt("SPLIT_PLAN_NO")));
		}

		this.dcl = result.getInt("DCL");
		this.flagDclNull = result.wasNull();
		this.features = result.getInt("FEATURES");
		this.flagFeaturesNull = result.wasNull();
		this.flags = result.getInt("FLAGS");
		this.lateDemandThreshold = result.getInt("LATE_DEMAND_THRESHOLD");
		this.flagLateDemandThresholdNull = result.wasNull();
		this.nextPhase = result.getString("NEXT_PHASE");
		this.splitVal = result.getInt("SPLIT_VAL");
		this.flagSplitValNull = result.wasNull();
	}

	public SiteSplitPlan(final IlrDbDataSource dataSource, final int dcl, final int features, final int flags,
			final int lateDemandThreshold, final String nextPahse, final String phaseId, final int siteId,
			final int splitPlanNo, final int splitVal) throws SQLException {
		super(dataSource);
		if (phaseId == null) {
			throw new SQLException("The phaseId value must be different from null");
		}
		setReference(formatReference(phaseId, siteId, splitPlanNo));

		this.dcl = dcl;
		this.features = features;
		this.flags = flags;
		this.lateDemandThreshold = lateDemandThreshold;
		this.nextPhase = nextPahse;
		this.splitVal = splitVal;
	}

	public final void setDcl(final int newValue) throws SQLException {
		this.dcl = newValue;
		this.flagDclNull = false;
		notifyUpdateIlr(0, true, true);
	}

	public final void setDclNull() throws SQLException {
		this.dcl = 0;
		this.flagDclNull = true;
		notifyUpdateIlr(0, true, true);
	}

	public final void setFeatures(final int newValue) throws SQLException {
		this.features = newValue;
		this.flagFeaturesNull = false;
		notifyUpdateIlr(1, true, true);
	}

	public final void setFeaturesNull() throws SQLException {
		this.features = 0;
		this.flagFeaturesNull = true;
		notifyUpdateIlr(1, true, true);
	}

	public final void setFlags(final int newValue) throws SQLException {
		this.flags = newValue;
		notifyUpdateIlr(2, true, true);
	}

	public final void setLateDemandThreshold(final int newValue) throws SQLException {
		this.lateDemandThreshold = newValue;
		this.flagLateDemandThresholdNull = false;
		notifyUpdateIlr(3, true, true);
	}

	public final void setLateDemandThresholdNull() throws SQLException {
		this.lateDemandThreshold = 0;
		this.flagLateDemandThresholdNull = true;
		notifyUpdateIlr(3, true, true);
	}

	public final void setNextPhase(final String newValue) throws SQLException {
		this.nextPhase = newValue;
		notifyUpdateIlr(4, true, true);
	}

	public final void setNextPhaseNull() throws SQLException {
		this.nextPhase = null;
		notifyUpdateIlr(4, true, true);
	}

	public final void setSplitVal(final int newValue) throws SQLException {
		this.splitVal = newValue;
		this.flagSplitValNull = false;
		notifyUpdateIlr(8, true, true);
	}

	public final void setSplitValNull() throws SQLException {
		this.splitVal = 0;
		this.flagSplitValNull = true;
		notifyUpdateIlr(8, true, true);
	}

	protected final void set(final IlrDbObject object) {
		final SiteSplitPlan obj2 = (SiteSplitPlan) object;
		this.dcl = obj2.dcl;
		this.flagDclNull = obj2.flagDclNull;
		setModification(0);
		this.features = obj2.features;
		this.flagFeaturesNull = obj2.flagFeaturesNull;
		setModification(1);
		this.flags = obj2.flags;
		setModification(2);
		this.lateDemandThreshold = obj2.lateDemandThreshold;
		this.flagLateDemandThresholdNull = obj2.flagLateDemandThresholdNull;
		setModification(3);
		this.nextPhase = obj2.nextPhase;
		setModification(4);
		this.splitVal = obj2.splitVal;
		this.flagSplitValNull = obj2.flagSplitValNull;
		setModification(8);
	}

	public final int getDcl() {
		return this.dcl;
	}

	public final boolean isDclNull() {
		return this.flagDclNull;
	}

	public final int getFeatures() {
		return this.features;
	}

	public final boolean isFeaturesNull() {
		return this.flagFeaturesNull;
	}

	public final int getFlags() {
		return this.flags;
	}

	public final int getLateDemandThreshold() {
		return this.lateDemandThreshold;
	}

	public final boolean isLateDemandThresholdNull() {
		return this.flagLateDemandThresholdNull;
	}

	public final String getNextPhase() {
		return this.nextPhase;
	}

	public final boolean isNextPahseNull() {
		return (getNextPhase() == null);
	}

	public final int getSplitVal() {
		return this.splitVal;
	}

	public final boolean isSplitValNull() {
		return this.flagSplitValNull;
	}

	public final String getPhaseId() {
		final Object key = getReference().getKeys()[0];
		return ((String) key);
	}

	public final int getSiteId() {
		final Object key = getReference().getKeys()[1];
		return ((Number) key).intValue();
	}

	public final int getSplitPlanNo() {
		final Object key = getReference().getKeys()[2];
		return ((Number) key).intValue();
	}

	public static SiteSplitPlan loadObject(final IlrDbDataSource dataSource, final IlrDbReference reference,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		SiteSplitPlan instance = null;
		try {
			final SiteSplitPlanSelection selection = new SiteSplitPlanSelection();
			selection.setReference(reference);
			final String query = IlrDbObject.formatSelectQuery(tableName, columnNames, selection, dataSource
					.isColumnQuoted());

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			if (result.next()) {
				instance = new SiteSplitPlan(dataSource, result, true);
				instance = (SiteSplitPlan) instance.synchronize(false, withContextNotif);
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

	public static Vector loadObjects(final IlrDbDataSource dataSource, final SiteSplitPlanSelection selection,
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
				final SiteSplitPlan instance = new SiteSplitPlan(dataSource, result, true);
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

	public static Vector synchronizeObjects(final IlrDbDataSource dataSource, final SiteSplitPlanSelection selection,
			final boolean withContextNotif) throws SQLException {
		final Vector oldObjects = dataSource.getObjects("SiteSplitPlan");
		final Vector loadedObjects = loadObjects(dataSource, selection, withContextNotif);

		for (int i = 0; i < oldObjects.size(); ++i) {
			final IlrDbObject object = (IlrDbObject) oldObjects.elementAt(i);
			if (!(loadedObjects.contains(object))) {
				object.notifyDeletion(false, withContextNotif);
			}
		}
		return loadedObjects;
	}

	public static SiteSplitPlan insertObject(final IlrDbDataSource dataSource, final boolean withContextNotif,
			final int dcl, final int features, final int flags, final int lateDemandThreshold, final String nextPahse,
			final String phaseId, final int siteId, final int splitPlanNo, final int splitVal) throws SQLException {
		final SiteSplitPlan instance = new SiteSplitPlan(dataSource, dcl, features, flags, lateDemandThreshold,
				nextPahse, phaseId, siteId, splitPlanNo, splitVal);

		instance.notifyCreation(true, withContextNotif);
		return instance;
	}

	public final void deleteObject(final boolean withDBNotification) throws SQLException {
		notifyDeletion(withDBNotification, true);
	}

	public static void deleteObjects(final IlrDbDataSource dataSource, final SiteSplitPlanSelection selection,
			final boolean withDBNotification) throws SQLException {
		final String sqlQuery = IlrDbObject.formatSelectQuery(tableName, keyColumnNames, selection, dataSource
				.isColumnQuoted());

		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		while (ite.hasMoreElements()) {
			final SiteSplitPlan instance = getObject(dataSource, (IlrDbReference) ite.nextElement());

			if (instance != null) {
				instance.deleteObject(withDBNotification);
			}
		}
	}

	public static SiteSplitPlan getObject(final IlrDbDataSource dataSource, final IlrDbReference reference)
			throws SQLException {
		return ((SiteSplitPlan) dataSource.getObject(reference));
	}

	public static Vector getObjects(final IlrDbDataSource dataSource, final SiteSplitPlanSelection selection)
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

	public static IlrDbReference formatReference(final String phaseId, final int siteId, final int splitPlanNo) {
		final Object[] keys = { phaseId, new Integer(siteId), new Integer(splitPlanNo) };

		return new IlrDbReference(keys, SiteSplitPlan.class);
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
				references.addElement(formatReference(result.getString("PHASE_ID"), result.getInt("SITE_ID"), result
						.getInt("SPLIT_PLAN_NO")));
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
						.getInt(keyColumnNames[1]), result.getInt(keyColumnNames[2]));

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
		final SiteSplitPlanSelection newValues = new SiteSplitPlanSelection();
		if (this.isModified(0)) {
			if (isDclNull()) {
				newValues.setDclNull();
			} else {
				newValues.setDcl(getDcl());
			}
		}
		if (this.isModified(1)) {
			if (isFeaturesNull()) {
				newValues.setFeaturesNull();
			} else {
				newValues.setFeatures(getFeatures());
			}
		}
		if (this.isModified(2)) {
			newValues.setFlags(getFlags());
		}
		if (this.isModified(3)) {
			if (isLateDemandThresholdNull()) {
				newValues.setLateDemandThresholdNull();
			} else {
				newValues.setLateDemandThreshold(getLateDemandThreshold());
			}
		}
		if (this.isModified(4)) {
			newValues.setNextPahse(getNextPhase());
		}
		if (this.isModified(8)) {
			if (isSplitValNull()) {
				newValues.setSplitValNull();
			} else {
				newValues.setSplitVal(getSplitVal());
			}
		}
		final SiteSplitPlanSelection whereClause = new SiteSplitPlanSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatUpdateQuery(tableName, newValues, whereClause);
	}

	public final String getDeleteQuery() throws SQLException {
		final SiteSplitPlanSelection whereClause = new SiteSplitPlanSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatDeleteQuery(tableName, whereClause);
	}

	public final String getInsertQuery() throws SQLException {
		final SiteSplitPlanSelection attribValues = new SiteSplitPlanSelection();
		attribValues.setReference(getReference());
		if (isDclNull()) {
			attribValues.setDclNull();
		} else {
			attribValues.setDcl(getDcl());
		}
		if (isFeaturesNull()) {
			attribValues.setFeaturesNull();
		} else {
			attribValues.setFeatures(getFeatures());
		}
		attribValues.setFlags(getFlags());
		if (isLateDemandThresholdNull()) {
			attribValues.setLateDemandThresholdNull();
		} else {
			attribValues.setLateDemandThreshold(getLateDemandThreshold());
		}
		attribValues.setNextPahse(getNextPhase());
		if (isSplitValNull()) {
			attribValues.setSplitValNull();
		} else {
			attribValues.setSplitVal(getSplitVal());
		}
		return IlrDbObject.formatInsertQuery(tableName, attribValues);
	}

	public final String toString() {
		Object value = null;

		final StringBuffer str = new StringBuffer(250);
		str.append(super.toString());
		str.append(" ( dcl=").append(getDcl());
		str.append(" , features=").append(getFeatures());
		str.append(" , flags=").append(getFlags());
		str.append(" , lateDemandThreshold=").append(getLateDemandThreshold());
		value = getNextPhase();
		str.append(" , nextPhase=").append((value == null) ? "null" : value);
		value = getPhaseId();
		str.append(" , phaseId=").append((value == null) ? "null" : value);
		str.append(" , siteId=").append(getSiteId());
		str.append(" , splitPlanNo=").append(getSplitPlanNo());
		str.append(" , splitVal=").append(getSplitVal());
		str.append(" ) ");
		return str.toString();
	}

	public final int hashCode() {
		int result = 1;
		result = HASHCODE_PRIME * result + this.dcl;
		result = HASHCODE_PRIME * result + this.features;
		result = HASHCODE_PRIME * result + (this.flagDclNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + (this.flagFeaturesNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + (this.flagLateDemandThresholdNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + (this.flagSplitValNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + this.flags;
		result = HASHCODE_PRIME * result + this.lateDemandThreshold;
		result = HASHCODE_PRIME * result + ((this.nextPhase == null) ? 0 : this.nextPhase.hashCode());
		result = HASHCODE_PRIME * result + this.splitVal;
		return result;
	}

	public final boolean equals(final Object object) {
		if (this == object)
			return true;
		if (!(object instanceof SiteSplitPlan)) {
			return false;
		}
		final SiteSplitPlan obj2 = (SiteSplitPlan) object;
		return ((isDclNull() && obj2.isDclNull()) || (getDcl() == obj2.getDcl()))
				&& ((isFeaturesNull() && obj2.isFeaturesNull()) || (getFeatures() == obj2.getFeatures()))
				&& (getFlags() == obj2.getFlags())
				&& ((isLateDemandThresholdNull() && obj2.isLateDemandThresholdNull()) || (getLateDemandThreshold() == obj2
						.getLateDemandThreshold()))
				&& ((isNextPahseNull() && obj2.isNextPahseNull()) || (getNextPhase().equals(obj2.getNextPhase())))
				&& ((isSplitValNull() && obj2.isSplitValNull()) || (getSplitVal() == obj2.getSplitVal()));
	}

	public SiteSplitPlan(final IlrDbDataSource dataSource, final SiteSplitPlan s) throws SQLException {
		super(dataSource);
		if (s.getPhaseId() == null) {
			throw new SQLException("The phaseId value must be different from null");
		}
		setReference(formatReference(s.getPhaseId(), s.getSiteId(), 0));

		this.dcl = s.getDcl();
		this.features = s.getFeatures();
		this.flags = s.getFlags();
		this.lateDemandThreshold = s.getLateDemandThreshold();
		this.nextPhase = s.getNextPhase();
		this.splitVal = 0;
	}

	public static Vector loadObjects(final IlrDbDataSource dataSource, final SiteSplitPlanSelection selection,
			final boolean withContextNotif, final int siteId, final char phase) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final String query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(tableName, columnNames,
					selection, dataSource.isColumnQuoted())).append(" WHERE ( ( \"SITE_ID\" = '").append(siteId)
					.append("' ) AND ( \"PHASE_ID\" = '").append(phase).append("' ) ) order by \"SPLIT_VAL\""));

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final SiteSplitPlan instance = new SiteSplitPlan(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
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

	public static Vector getSiteIdList(final IlrDbDataSource dataSource, final SiteSplitPlanSelection selection,
			final boolean withContextNotif, final int planNo1) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final String query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(tableName, columnNames,
					selection, dataSource.isColumnQuoted())).append(" WHERE (  \"SPLIT_PLAN_NO\" = '").append(planNo1)
					.append("' ) "));

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final SiteSplitPlan instance = new SiteSplitPlan(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("getSiteIdList(): " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("getSiteIdList() - exception caught while closing: " + e.getMessage(), e);
			}

		}

		return loadedObjects;
	}

	public static Vector loadObjects(final IlrDbDataSource dataSource, final SiteSplitPlanSelection selection,
			final boolean withContextNotif, final int siteId) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final String query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(tableName, columnNames,
					selection, dataSource.isColumnQuoted())).append(" WHERE ( ( \"SITE_ID\" = '").append(siteId)
					.append("' ) ) order by \"SITE_ID\",\"SPLIT_PLAN_NO\",\"PHASE_ID\""));

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final SiteSplitPlan instance = new SiteSplitPlan(dataSource, result, true);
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