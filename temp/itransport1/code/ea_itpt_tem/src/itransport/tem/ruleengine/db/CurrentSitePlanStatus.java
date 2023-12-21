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
 * Current Site Plan Status (table SITE_PLAN_STATUS)
 */
public class CurrentSitePlanStatus extends TEMDbObject {
	private static final Log LOG = LogFactory.getLog(CurrentSitePlanStatus.class);
	private int ctlMode = -1;
	private boolean flagControlModeNull = false;
	private int cycleTime = -1;
	private boolean flagCycleTimeNull = false;
	private int linkPlanNumber = -1;
	private boolean flagLinkPlanNumberNull = false;
	private int offsetPlanNumber = -1;
	private boolean flagOffsetPlanNumberNull = false;
	private int opLocked = -1;
	private boolean flagOpLockedNull = false;
	private int pointA = -1;
	private boolean flagPointANull = false;
	private int pointB = -1;
	private boolean flagPointBNull = false;
	private int pointC = -1;
	private boolean flagPointCNull = false;
	private int pointD = -1;
	private boolean flagPointDNull = false;
	private int pointE = -1;
	private boolean flagPointENull = false;
	private int pointF = -1;
	private boolean flagPointFNull = false;
	private int pointG = -1;
	private boolean flagPointGNull = false;
	private int spLocked = -1;
	private boolean flagSpLockedNull = false;
	private int splitPlanNumber = -1;
	private boolean flagSplitPlanNumberNull = false;
	private int ssLocks = -1;
	private boolean flagSsLocksNull = false;

	private static String tableName = "DBO.SITE_PLAN_STATUS";
	private static String[] keyColumnNames = { "SITE_ID" };
	private static String[] columnNames = { "CTL_MODE", "CYCLE_TIME", "LINK_PLAN_NO", "OFFSET_PLAN_NO", "OP_LOCKED",
			"PT_A", "PT_B", "PT_C", "PT_D", "PT_E", "PT_F", "PT_G", "SITE_ID", "SP_LOCKED", "SPLIT_PLAN_NO", "SS_LOCKS" };

	/**
	 * DO NOT USE THIS CONSTRUCTOR - For testing only.
	 */
	protected CurrentSitePlanStatus(final IlrDbDataSource dataSource) {
		super(dataSource);
	}

	protected CurrentSitePlanStatus(final IlrDbDataSource dataSource, final ResultSet result,
			final boolean withRefSetting) throws SQLException {
		super(dataSource);
		if (withRefSetting) {
			setReference(formatReference(result.getInt("SITE_ID")));
		}
		this.ctlMode = result.getInt("CTL_MODE");
		this.flagControlModeNull = result.wasNull();
		this.cycleTime = result.getInt("CYCLE_TIME");
		this.flagCycleTimeNull = result.wasNull();
		this.linkPlanNumber = result.getInt("LINK_PLAN_NO");
		this.flagLinkPlanNumberNull = result.wasNull();
		this.offsetPlanNumber = result.getInt("OFFSET_PLAN_NO");
		this.flagOffsetPlanNumberNull = result.wasNull();
		this.opLocked = result.getInt("OP_LOCKED");
		this.flagOpLockedNull = result.wasNull();
		this.pointA = result.getInt("PT_A");
		this.flagPointANull = result.wasNull();
		this.pointB = result.getInt("PT_B");
		this.flagPointBNull = result.wasNull();
		this.pointC = result.getInt("PT_C");
		this.flagPointCNull = result.wasNull();
		this.pointD = result.getInt("PT_D");
		this.flagPointDNull = result.wasNull();
		this.pointE = result.getInt("PT_E");
		this.flagPointENull = result.wasNull();
		this.pointF = result.getInt("PT_F");
		this.flagPointFNull = result.wasNull();
		this.pointG = result.getInt("PT_G");
		this.flagPointGNull = result.wasNull();
		this.spLocked = result.getInt("SP_LOCKED");
		this.flagSpLockedNull = result.wasNull();
		this.splitPlanNumber = result.getInt("SPLIT_PLAN_NO");
		this.flagSplitPlanNumberNull = result.wasNull();
		this.ssLocks = result.getInt("SS_LOCKS");
		this.flagSsLocksNull = result.wasNull();
	}

	public CurrentSitePlanStatus(final IlrDbDataSource dataSource, final int ctl_mode, final int cycle_time,
			final int link_plan_no, final int offset_plan_no, final int op_locked, final int pt_a, final int pt_b,
			final int pt_c, final int pt_d, final int pt_e, final int pt_f, final int pt_g, final int site_id,
			final int sp_locked, final int split_plan_no, final int ss_locks) throws SQLException {
		super(dataSource);
		setReference(formatReference(site_id));
		this.ctlMode = ctl_mode;
		this.cycleTime = cycle_time;
		this.linkPlanNumber = link_plan_no;
		this.offsetPlanNumber = offset_plan_no;
		this.opLocked = op_locked;
		this.pointA = pt_a;
		this.pointB = pt_b;
		this.pointC = pt_c;
		this.pointD = pt_d;
		this.pointE = pt_e;
		this.pointF = pt_f;
		this.pointG = pt_g;
		this.spLocked = sp_locked;
		this.splitPlanNumber = split_plan_no;
		this.ssLocks = ss_locks;
	}

	public final void setCtlMode(final int newValue) throws SQLException {
		this.ctlMode = newValue;
		this.flagControlModeNull = false;
		notifyUpdateIlr(0, true, true);
	}

	public final void setCtlModeNull() throws SQLException {
		this.ctlMode = 0;
		this.flagControlModeNull = true;
		notifyUpdateIlr(0, true, true);
	}

	public final void setCycleTime(final int newValue) throws SQLException {
		this.cycleTime = newValue;
		this.flagCycleTimeNull = false;
		notifyUpdateIlr(1, true, true);
	}

	public final void setCycleTimeNull() throws SQLException {
		this.cycleTime = 0;
		this.flagCycleTimeNull = true;
		notifyUpdateIlr(1, true, true);
	}

	public final void setLinkPlanNo(final int newValue) throws SQLException {
		this.linkPlanNumber = newValue;
		this.flagLinkPlanNumberNull = false;
		notifyUpdateIlr(2, true, true);
	}

	public final void setLinkPlanNoNull() throws SQLException {
		this.linkPlanNumber = 0;
		this.flagLinkPlanNumberNull = true;
		notifyUpdateIlr(2, true, true);
	}

	public final void setOffsetPlanNo(final int newValue) throws SQLException {
		this.offsetPlanNumber = newValue;
		this.flagOffsetPlanNumberNull = false;
		notifyUpdateIlr(3, true, true);
	}

	public final void setOffsetPlanNoNull() throws SQLException {
		this.offsetPlanNumber = 0;
		this.flagOffsetPlanNumberNull = true;
		notifyUpdateIlr(3, true, true);
	}

	public final void setOpLocked(final int newValue) throws SQLException {
		this.opLocked = newValue;
		this.flagOpLockedNull = false;
		notifyUpdateIlr(4, true, true);
	}

	public final void setOpLockedNull() throws SQLException {
		this.opLocked = 0;
		this.flagOpLockedNull = true;
		notifyUpdateIlr(4, true, true);
	}

	public final void setPtA(final int newValue) throws SQLException {
		this.pointA = newValue;
		this.flagPointANull = false;
		notifyUpdateIlr(5, true, true);
	}

	public final void setPtANull() throws SQLException {
		this.pointA = 0;
		this.flagPointANull = true;
		notifyUpdateIlr(5, true, true);
	}

	public final void setPtB(final int newValue) throws SQLException {
		this.pointB = newValue;
		this.flagPointBNull = false;
		notifyUpdateIlr(6, true, true);
	}

	public final void setPtBNull() throws SQLException {
		this.pointB = 0;
		this.flagPointBNull = true;
		notifyUpdateIlr(6, true, true);
	}

	public final void setPtC(final int newValue) throws SQLException {
		this.pointC = newValue;
		this.flagPointCNull = false;
		notifyUpdateIlr(7, true, true);
	}

	public final void setPtCNull() throws SQLException {
		this.pointC = 0;
		this.flagPointCNull = true;
		notifyUpdateIlr(7, true, true);
	}

	public final void setPtD(final int newValue) throws SQLException {
		this.pointD = newValue;
		this.flagPointDNull = false;
		notifyUpdateIlr(8, true, true);
	}

	public final void setPtDNull() throws SQLException {
		this.pointD = 0;
		this.flagPointDNull = true;
		notifyUpdateIlr(8, true, true);
	}

	public final void setPtE(final int newValue) throws SQLException {
		this.pointE = newValue;
		this.flagPointENull = false;
		notifyUpdateIlr(9, true, true);
	}

	public final void setPtENull() throws SQLException {
		this.pointE = 0;
		this.flagPointENull = true;
		notifyUpdateIlr(9, true, true);
	}

	public final void setPtF(final int newValue) throws SQLException {
		this.pointF = newValue;
		this.flagPointFNull = false;
		notifyUpdateIlr(10, true, true);
	}

	public final void setPtFNull() throws SQLException {
		this.pointF = 0;
		this.flagPointFNull = true;
		notifyUpdateIlr(10, true, true);
	}

	public final void setPtG(final int newValue) throws SQLException {
		this.pointG = newValue;
		this.flagPointGNull = false;
		notifyUpdateIlr(11, true, true);
	}

	public final void setPtGNull() throws SQLException {
		this.pointG = 0;
		this.flagPointGNull = true;
		notifyUpdateIlr(11, true, true);
	}

	public final void setSpLocked(final int newValue) throws SQLException {
		this.spLocked = newValue;
		this.flagSpLockedNull = false;
		notifyUpdateIlr(13, true, true);
	}

	public final void setSpLockedNull() throws SQLException {
		this.spLocked = 0;
		this.flagSpLockedNull = true;
		notifyUpdateIlr(13, true, true);
	}

	public final void setSplitPlanNo(final int newValue) throws SQLException {
		this.splitPlanNumber = newValue;
		this.flagSplitPlanNumberNull = false;
		notifyUpdateIlr(14, true, true);
	}

	public final void setSplitPlanNoNull() throws SQLException {
		this.splitPlanNumber = 0;
		this.flagSplitPlanNumberNull = true;
		notifyUpdateIlr(14, true, true);
	}

	public final void setSsLocks(final int newValue) throws SQLException {
		this.ssLocks = newValue;
		this.flagSsLocksNull = false;
		notifyUpdateIlr(15, true, true);
	}

	public final void setSsLocksNull() throws SQLException {
		this.ssLocks = 0;
		this.flagSsLocksNull = true;
		notifyUpdateIlr(15, true, true);
	}

	protected final void set(final IlrDbObject object) {
		final CurrentSitePlanStatus obj2 = (CurrentSitePlanStatus) object;
		this.ctlMode = obj2.ctlMode;
		this.flagControlModeNull = obj2.flagControlModeNull;
		setModification(0);
		this.cycleTime = obj2.cycleTime;
		this.flagCycleTimeNull = obj2.flagCycleTimeNull;
		setModification(1);
		this.linkPlanNumber = obj2.linkPlanNumber;
		this.flagLinkPlanNumberNull = obj2.flagLinkPlanNumberNull;
		setModification(2);
		this.offsetPlanNumber = obj2.offsetPlanNumber;
		this.flagOffsetPlanNumberNull = obj2.flagOffsetPlanNumberNull;
		setModification(3);
		this.opLocked = obj2.opLocked;
		this.flagOpLockedNull = obj2.flagOpLockedNull;
		setModification(4);
		this.pointA = obj2.pointA;
		this.flagPointANull = obj2.flagPointANull;
		setModification(5);
		this.pointB = obj2.pointB;
		this.flagPointBNull = obj2.flagPointBNull;
		setModification(6);
		this.pointC = obj2.pointC;
		this.flagPointCNull = obj2.flagPointCNull;
		setModification(7);
		this.pointD = obj2.pointD;
		this.flagPointDNull = obj2.flagPointDNull;
		setModification(8);
		this.pointE = obj2.pointE;
		this.flagPointENull = obj2.flagPointENull;
		setModification(9);
		this.pointF = obj2.pointF;
		this.flagPointFNull = obj2.flagPointFNull;
		setModification(10);
		this.pointG = obj2.pointG;
		this.flagPointGNull = obj2.flagPointGNull;
		setModification(11);
		this.spLocked = obj2.spLocked;
		this.flagSpLockedNull = obj2.flagSpLockedNull;
		setModification(13);
		this.splitPlanNumber = obj2.splitPlanNumber;
		this.flagSplitPlanNumberNull = obj2.flagSplitPlanNumberNull;
		setModification(14);
		this.ssLocks = obj2.ssLocks;
		this.flagSsLocksNull = obj2.flagSsLocksNull;
		setModification(15);
	}

	public final int getCtlMode() {
		return this.ctlMode;
	}

	public final boolean isCtlModeNull() {
		return this.flagControlModeNull;
	}

	public final int getCycleTime() {
		return this.cycleTime;
	}

	public final boolean isCycleTimeNull() {
		return this.flagCycleTimeNull;
	}

	public final int getLinkPlanNo() {
		return this.linkPlanNumber;
	}

	public final boolean isLinkPlanNoNull() {
		return this.flagLinkPlanNumberNull;
	}

	public final int getOffsetPlanNo() {
		return this.offsetPlanNumber;
	}

	public final boolean isOffsetPlanNoNull() {
		return this.flagOffsetPlanNumberNull;
	}

	public final int getOpLocked() {
		return this.opLocked;
	}

	public final boolean isOpLockedNull() {
		return this.flagOpLockedNull;
	}

	public final int getPtA() {
		return this.pointA;
	}

	public final boolean isPtANull() {
		return this.flagPointANull;
	}

	public final int getPtB() {
		return this.pointB;
	}

	public final boolean isPtBNull() {
		return this.flagPointBNull;
	}

	public final int getPtC() {
		return this.pointC;
	}

	public final boolean isPtCNull() {
		return this.flagPointCNull;
	}

	public final int getPtD() {
		return this.pointD;
	}

	public final boolean isPtDNull() {
		return this.flagPointDNull;
	}

	public final int getPtE() {
		return this.pointE;
	}

	public final boolean isPtENull() {
		return this.flagPointENull;
	}

	public final int getPtF() {
		return this.pointF;
	}

	public final boolean isPtFNull() {
		return this.flagPointFNull;
	}

	public final int getPtG() {
		return this.pointG;
	}

	public final boolean isPtGNull() {
		return this.flagPointGNull;
	}

	public final int getSpLocked() {
		return this.spLocked;
	}

	public final boolean isSpLockedNull() {
		return this.flagSpLockedNull;
	}

	public final int getSplitPlanNo() {
		return this.splitPlanNumber;
	}

	public final boolean isSplitPlanNoNull() {
		return this.flagSplitPlanNumberNull;
	}

	public final int getSsLocks() {
		return this.ssLocks;
	}

	public final boolean isSsLocksNull() {
		return this.flagSsLocksNull;
	}

	public final int getSiteID() {
		final Object key = getReference().getKeys()[0];
		return ((Number) key).intValue();
	}

	public static CurrentSitePlanStatus loadObject(final IlrDbDataSource dataSource, final IlrDbReference reference,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		CurrentSitePlanStatus instance = null;
		try {
			final CurrentSitePlanStatusSelection selection = new CurrentSitePlanStatusSelection();
			selection.setReference(reference);
			final String query = IlrDbObject.formatSelectQuery(tableName, columnNames, selection, dataSource
					.isColumnQuoted());
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			if (result.next()) {
				instance = new CurrentSitePlanStatus(dataSource, result, true);
				instance = (CurrentSitePlanStatus) instance.synchronize(false, withContextNotif);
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

	public static Vector loadObjects(final IlrDbDataSource dataSource, final CurrentSitePlanStatusSelection selection,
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
				final CurrentSitePlanStatus instance = new CurrentSitePlanStatus(dataSource, result, true);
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

	public static Vector synchronizeObjects(final IlrDbDataSource dataSource,
			final CurrentSitePlanStatusSelection selection, final boolean withContextNotif) throws SQLException {
		final Vector oldObjects = dataSource.getObjects("CurrentSitePlanStatus");
		final Vector loadedObjects = loadObjects(dataSource, selection, withContextNotif);

		for (int i = 0; i < oldObjects.size(); ++i) {
			final IlrDbObject object = (IlrDbObject) oldObjects.elementAt(i);
			if (!(loadedObjects.contains(object))) {
				object.notifyDeletion(false, withContextNotif);
			}
		}
		return loadedObjects;
	}

	public static CurrentSitePlanStatus insertObject(final IlrDbDataSource dataSource, final boolean withContextNotif,
			final int ctl_mode, final int cycle_time, final int link_plan_no, final int offset_plan_no,
			final int op_locked, final int pt_a, final int pt_b, final int pt_c, final int pt_d, final int pt_e,
			final int pt_f, final int pt_g, final int site_id, final int sp_locked, final int split_plan_no,
			final int ss_locks) throws SQLException {
		final CurrentSitePlanStatus instance = new CurrentSitePlanStatus(dataSource, ctl_mode, cycle_time,
				link_plan_no, offset_plan_no, op_locked, pt_a, pt_b, pt_c, pt_d, pt_e, pt_f, pt_g, site_id, sp_locked,
				split_plan_no, ss_locks);

		instance.notifyCreation(true, withContextNotif);
		return instance;
	}

	public final void deleteObject(final boolean withDBNotification) throws SQLException {
		notifyDeletion(withDBNotification, true);
	}

	public static void deleteObjects(final IlrDbDataSource dataSource, final CurrentSitePlanStatusSelection selection,
			final boolean withDBNotification) throws SQLException {
		final String sqlQuery = IlrDbObject.formatSelectQuery(tableName, keyColumnNames, selection, dataSource
				.isColumnQuoted());
		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		while (ite.hasMoreElements()) {
			final CurrentSitePlanStatus instance = getObject(dataSource, (IlrDbReference) ite.nextElement());

			if (instance != null) {
				instance.deleteObject(withDBNotification);
			}
		}
	}

	public static CurrentSitePlanStatus getObject(final IlrDbDataSource dataSource, final IlrDbReference reference)
			throws SQLException {
		return ((CurrentSitePlanStatus) dataSource.getObject(reference));
	}

	public static Vector getObjects(final IlrDbDataSource dataSource, final CurrentSitePlanStatusSelection selection)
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

	public static IlrDbReference formatReference(final int site_id) {
		final Object[] keys = { new Integer(site_id) };
		return new IlrDbReference(keys, CurrentSitePlanStatus.class);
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
		final CurrentSitePlanStatusSelection newValues = new CurrentSitePlanStatusSelection();
		if (this.isModified(0)) {
			if (isCtlModeNull()) {
				newValues.setCtlModeNull();
			} else {
				newValues.setCtlMode(getCtlMode());
			}
		}
		if (this.isModified(1)) {
			if (isCycleTimeNull()) {
				newValues.setCycleTimeNull();
			} else {
				newValues.setCycleTime(getCycleTime());
			}
		}
		if (this.isModified(2)) {
			if (isLinkPlanNoNull()) {
				newValues.setLinkPlanNoNull();
			} else {
				newValues.setLinkPlanNo(getLinkPlanNo());
			}
		}
		if (this.isModified(3)) {
			if (isOffsetPlanNoNull()) {
				newValues.setOffsetPlanNoNull();
			} else {
				newValues.setOffsetPlanNo(getOffsetPlanNo());
			}
		}
		if (this.isModified(4)) {
			if (isOpLockedNull()) {
				newValues.setOpLockedNull();
			} else {
				newValues.setOpLocked(getOpLocked());
			}
		}
		if (this.isModified(5)) {
			if (isPtANull()) {
				newValues.setPtANull();
			} else {
				newValues.setPtA(getPtA());
			}
		}
		if (this.isModified(6)) {
			if (isPtBNull()) {
				newValues.setPtBNull();
			} else {
				newValues.setPtB(getPtB());
			}
		}
		if (this.isModified(7)) {
			if (isPtCNull()) {
				newValues.setPtCNull();
			} else {
				newValues.setPtC(getPtC());
			}
		}
		if (this.isModified(8)) {
			if (isPtDNull()) {
				newValues.setPtDNull();
			} else {
				newValues.setPtD(getPtD());
			}
		}
		if (this.isModified(9)) {
			if (isPtENull()) {
				newValues.setPtENull();
			} else {
				newValues.setPtE(getPtE());
			}
		}
		if (this.isModified(10)) {
			if (isPtFNull()) {
				newValues.setPtFNull();
			} else {
				newValues.setPtF(getPtF());
			}
		}
		if (this.isModified(11)) {
			if (isPtGNull()) {
				newValues.setPtGNull();
			} else {
				newValues.setPtG(getPtG());
			}
		}
		if (this.isModified(13)) {
			if (isSpLockedNull()) {
				newValues.setSpLockedNull();
			} else {
				newValues.setSpLocked(getSpLocked());
			}
		}
		if (this.isModified(14)) {
			if (isSplitPlanNoNull()) {
				newValues.setSplitPlanNoNull();
			} else {
				newValues.setSplitPlanNo(getSplitPlanNo());
			}
		}
		if (this.isModified(15)) {
			if (isSsLocksNull()) {
				newValues.setSsLocksNull();
			} else {
				newValues.setSsLocks(getSsLocks());
			}
		}
		final CurrentSitePlanStatusSelection whereClause = new CurrentSitePlanStatusSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatUpdateQuery(tableName, newValues, whereClause);
	}

	public final String getDeleteQuery() throws SQLException {
		final CurrentSitePlanStatusSelection whereClause = new CurrentSitePlanStatusSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatDeleteQuery(tableName, whereClause);
	}

	public final String getInsertQuery() throws SQLException {
		final CurrentSitePlanStatusSelection attribValues = new CurrentSitePlanStatusSelection();
		attribValues.setReference(getReference());
		if (isCtlModeNull()) {
			attribValues.setCtlModeNull();
		} else {
			attribValues.setCtlMode(getCtlMode());
		}
		if (isCycleTimeNull()) {
			attribValues.setCycleTimeNull();
		} else {
			attribValues.setCycleTime(getCycleTime());
		}
		if (isLinkPlanNoNull()) {
			attribValues.setLinkPlanNoNull();
		} else {
			attribValues.setLinkPlanNo(getLinkPlanNo());
		}
		if (isOffsetPlanNoNull()) {
			attribValues.setOffsetPlanNoNull();
		} else {
			attribValues.setOffsetPlanNo(getOffsetPlanNo());
		}
		if (isOpLockedNull()) {
			attribValues.setOpLockedNull();
		} else {
			attribValues.setOpLocked(getOpLocked());
		}
		if (isPtANull()) {
			attribValues.setPtANull();
		} else {
			attribValues.setPtA(getPtA());
		}
		if (isPtBNull()) {
			attribValues.setPtBNull();
		} else {
			attribValues.setPtB(getPtB());
		}
		if (isPtCNull()) {
			attribValues.setPtCNull();
		} else {
			attribValues.setPtC(getPtC());
		}
		if (isPtDNull()) {
			attribValues.setPtDNull();
		} else {
			attribValues.setPtD(getPtD());
		}
		if (isPtENull()) {
			attribValues.setPtENull();
		} else {
			attribValues.setPtE(getPtE());
		}
		if (isPtFNull()) {
			attribValues.setPtFNull();
		} else {
			attribValues.setPtF(getPtF());
		}
		if (isPtGNull()) {
			attribValues.setPtGNull();
		} else {
			attribValues.setPtG(getPtG());
		}
		if (isSpLockedNull()) {
			attribValues.setSpLockedNull();
		} else {
			attribValues.setSpLocked(getSpLocked());
		}
		if (isSplitPlanNoNull()) {
			attribValues.setSplitPlanNoNull();
		} else {
			attribValues.setSplitPlanNo(getSplitPlanNo());
		}
		if (isSsLocksNull()) {
			attribValues.setSsLocksNull();
		} else {
			attribValues.setSsLocks(getSsLocks());
		}
		return IlrDbObject.formatInsertQuery(tableName, attribValues);
	}

	public final String toString() {
		final StringBuffer str = new StringBuffer(250);
		str.append(super.toString());
		str.append(" ( ctl_mode=").append(getCtlMode());
		str.append(" , cycle_time=").append(getCycleTime());
		str.append(" , link_plan_no=").append(getLinkPlanNo());
		str.append(" , offset_plan_no=").append(getOffsetPlanNo());
		str.append(" , op_locked=").append(getOpLocked());
		str.append(" , pt_a=").append(getPtA());
		str.append(" , pt_b=").append(getPtB());
		str.append(" , pt_c=").append(getPtC());
		str.append(" , pt_d=").append(getPtD());
		str.append(" , pt_e=").append(getPtE());
		str.append(" , pt_f=").append(getPtF());
		str.append(" , pt_g=").append(getPtG());
		str.append(" , site_id=").append(getSiteID());
		str.append(" , sp_locked=").append(getSpLocked());
		str.append(" , split_plan_no=").append(getSplitPlanNo());
		str.append(" , ss_locks=").append(getSsLocks());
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
		result = HASHCODE_PRIME * result + this.ctlMode;
		result = HASHCODE_PRIME * result + this.cycleTime;
		result = HASHCODE_PRIME * result + (this.flagControlModeNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + (this.flagCycleTimeNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + (this.flagLinkPlanNumberNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + (this.flagOffsetPlanNumberNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + (this.flagOpLockedNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + (this.flagPointANull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + (this.flagPointBNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + (this.flagPointCNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + (this.flagPointDNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + (this.flagPointENull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + (this.flagPointFNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + (this.flagPointGNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + (this.flagSpLockedNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + (this.flagSplitPlanNumberNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + (this.flagSsLocksNull ? HASHCODE_SALT1 : HASHCODE_SALT2);
		result = HASHCODE_PRIME * result + this.linkPlanNumber;
		result = HASHCODE_PRIME * result + this.offsetPlanNumber;
		result = HASHCODE_PRIME * result + this.opLocked;
		result = HASHCODE_PRIME * result + this.pointA;
		result = HASHCODE_PRIME * result + this.pointB;
		result = HASHCODE_PRIME * result + this.pointC;
		result = HASHCODE_PRIME * result + this.pointD;
		result = HASHCODE_PRIME * result + this.pointE;
		result = HASHCODE_PRIME * result + this.pointF;
		result = HASHCODE_PRIME * result + this.pointG;
		result = HASHCODE_PRIME * result + this.spLocked;
		result = HASHCODE_PRIME * result + this.splitPlanNumber;
		result = HASHCODE_PRIME * result + this.ssLocks;
		return result;
	}

	public final boolean equals(final Object object) {
		if (this == object) {
			return true;
		}

		if (object instanceof CurrentSitePlanStatus) {
			final CurrentSitePlanStatus obj2 = (CurrentSitePlanStatus) object;
			return ((isCtlModeNull() && obj2.isCtlModeNull()) || (getCtlMode() == obj2.getCtlMode()))
					&& ((isCycleTimeNull() && obj2.isCycleTimeNull()) || (getCycleTime() == obj2.getCycleTime()))
					&& ((isLinkPlanNoNull() && obj2.isLinkPlanNoNull()) || (getLinkPlanNo() == obj2.getLinkPlanNo()))
					&& ((isOffsetPlanNoNull() && obj2.isOffsetPlanNoNull()) || (getOffsetPlanNo() == obj2
							.getOffsetPlanNo()))
					&& ((isOpLockedNull() && obj2.isOpLockedNull()) || (getOpLocked() == obj2.getOpLocked()))
					&& ((isPtANull() && obj2.isPtANull()) || (getPtA() == obj2.getPtA()))
					&& ((isPtBNull() && obj2.isPtBNull()) || (getPtB() == obj2.getPtB()))
					&& ((isPtCNull() && obj2.isPtCNull()) || (getPtC() == obj2.getPtC()))
					&& ((isPtDNull() && obj2.isPtDNull()) || (getPtD() == obj2.getPtD()))
					&& ((isPtENull() && obj2.isPtENull()) || (getPtE() == obj2.getPtE()))
					&& ((isPtFNull() && obj2.isPtFNull()) || (getPtF() == obj2.getPtF()))
					&& ((isPtGNull() && obj2.isPtGNull()) || (getPtG() == obj2.getPtG()))
					&& ((isSpLockedNull() && obj2.isSpLockedNull()) || (getSpLocked() == obj2.getSpLocked()))
					&& ((isSplitPlanNoNull() && obj2.isSplitPlanNoNull()) || (getSplitPlanNo() == obj2.getSplitPlanNo()))
					&& ((isSsLocksNull() && obj2.isSsLocksNull()) || (getSsLocks() == obj2.getSsLocks()));
		}

		return false;
	}

	public static Vector loadObjects(final IlrDbDataSource dataSource, final CurrentSitePlanStatusSelection selection,
			final boolean withContextNotif, final int siteId) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final StringBuffer query = new StringBuffer(IlrDbObject.formatSelectQuery(tableName, columnNames,
					selection, dataSource.isColumnQuoted()));
			query.append(" WHERE (\"SITE_ID\"='").append(siteId).append("')");

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query.toString());

			while (result.next()) {
				final CurrentSitePlanStatus instance = new CurrentSitePlanStatus(dataSource, result, true);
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

	public static CurrentSitePlanStatus getCurrentSitePlanStatus(final IlrDbDataSource dataSource,
			final CurrentSitePlanStatusSelection selection, final boolean withContextNotif, final int siteId)
			throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final String query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(tableName, columnNames,
					selection, dataSource.isColumnQuoted())).append(" Where (\"SITE_ID\"='").append(siteId)
					.append("')"));

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final CurrentSitePlanStatus instance = new CurrentSitePlanStatus(dataSource, result, true);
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

		return ((CurrentSitePlanStatus) loadedObjects.elementAt(0));
	}

	public static Hashtable loadObjectTable(final IlrDbDataSource dataSource,
			final CurrentSitePlanStatusSelection selection, final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Hashtable loadedObjects = new Hashtable();
		try {
			final String query = IlrDbObject.formatSelectQuery(tableName, columnNames, selection, dataSource
					.isColumnQuoted());
			stmt = dataSource.getStatement();
			int id;
			Object syncObject;

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);
			CurrentSitePlanStatus instance = null;
			while (result.next()) {
				instance = new CurrentSitePlanStatus(dataSource, result, true);
				id = instance.getSiteID();
				syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.put(new Integer(id), syncObject);
			}

		} catch (Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
		return loadedObjects;
	}

}