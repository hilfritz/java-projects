package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import ilog.rules.dbms.IlrDbReference;
import ilog.rules.dbms.IlrDbSelection;

public class SiteSplitPlanSelection extends IlrDbSelection {
	public void setReference(final IlrDbReference reference) {
		final Object[] keys = reference.getKeys();
		this.setPhaseId((String) keys[0]);
		this.setSiteId(((Number) keys[1]).intValue());
		this.setSplitPlanNo(((Number) keys[2]).intValue());
	}

	public final void setDcl(final int value) {
		this.addBinaryTest("DCL", 2, value);
	}

	public final void setDclNull() {
		this.addBinaryTest("DCL", 2, null);
	}

	public final void setDcl(final String operation, final int value) throws SQLException {
		this.addBinaryTest("DCL", getOperation(operation), value);
	}

	public final void setFeatures(final int value) {
		this.addBinaryTest("FEATURES", 2, value);
	}

	public final void setFeaturesNull() {
		this.addBinaryTest("FEATURES", 2, null);
	}

	public final void setFeatures(final String operation, final int value) throws SQLException {
		this.addBinaryTest("FEATURES", getOperation(operation), value);
	}

	public final void setFlags(final int value) {
		this.addBinaryTest("FLAGS", 2, value);
	}

	public final void setFlags(final String operation, final int value) throws SQLException {
		this.addBinaryTest("FLAGS", getOperation(operation), value);
	}

	public final void setLateDemandThreshold(final int value) {
		this.addBinaryTest("LATE_DEMAND_THRESHOLD", 2, value);
	}

	public final void setLateDemandThresholdNull() {
		this.addBinaryTest("LATE_DEMAND_THRESHOLD", 2, null);
	}

	public final void setLateDemandThreshold(final String operation, final int value) throws SQLException {
		this.addBinaryTest("LATE_DEMAND_THRESHOLD", getOperation(operation), value);
	}

	public final void setNextPahse(final String value) {
		this.addBinaryTest("NEXT_PHASE", 2, value);
	}

	public final void setNextPahseNull() {
		this.addBinaryTest("NEXT_PHASE", 2, null);
	}

	public final void setNextPahse(final String operation, final String value) throws SQLException {
		this.addBinaryTest("NEXT_PHASE", getOperation(operation), value);
	}

	public final void setPhaseId(final String value) {
		this.addBinaryTest("PHASE_ID", 2, value);
	}

	public final void setPhaseId(final String operation, final String value) throws SQLException {
		this.addBinaryTest("PHASE_ID", getOperation(operation), value);
	}

	public final void setSiteId(final int value) {
		this.addBinaryTest("SITE_ID", 2, value);
	}

	public final void setSiteId(final String operation, final int value) throws SQLException {
		this.addBinaryTest("SITE_ID", getOperation(operation), value);
	}

	public final void setSplitPlanNo(final int value) {
		this.addBinaryTest("SPLIT_PLAN_NO", 2, value);
	}

	public final void setSplitPlanNo(final String operation, final int value) throws SQLException {
		this.addBinaryTest("SPLIT_PLAN_NO", getOperation(operation), value);
	}

	public final void setSplitVal(final int value) {
		this.addBinaryTest("SPLIT_VAL", 2, value);
	}

	public final void setSplitValNull() {
		this.addBinaryTest("SPLIT_VAL", 2, null);
	}

	public final void setSplitVal(final String operation, final int value) throws SQLException {
		this.addBinaryTest("SPLIT_VAL", getOperation(operation), value);
	}
}