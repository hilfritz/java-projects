package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import ilog.rules.dbms.IlrDbReference;
import ilog.rules.dbms.IlrDbSelection;

public class CurrentSitePlanStatusSelection extends IlrDbSelection {
	public void setReference(final IlrDbReference reference) {
		final Object[] keys = reference.getKeys();
		this.setSiteID(((Number) keys[0]).intValue());
	}

	public final void setCtlMode(final int value) {
		this.addBinaryTest("CTL_MODE", 2, value);
	}

	public final void setCtlModeNull() {
		this.addBinaryTest("CTL_MODE", 2, null);
	}

	public final void setCtlMode(final String operation, final int value) throws SQLException {
		this.addBinaryTest("CTL_MODE", getOperation(operation), value);
	}

	public final void setCycleTime(final int value) {
		this.addBinaryTest("CYCLE_TIME", 2, value);
	}

	public final void setCycleTimeNull() {
		this.addBinaryTest("CYCLE_TIME", 2, null);
	}

	public final void setCycleTime(final String operation, final int value) throws SQLException {
		this.addBinaryTest("CYCLE_TIME", getOperation(operation), value);
	}

	public final void setLinkPlanNo(final int value) {
		this.addBinaryTest("LINK_PLAN_NO", 2, value);
	}

	public final void setLinkPlanNoNull() {
		this.addBinaryTest("LINK_PLAN_NO", 2, null);
	}

	public final void setLinkPlanNo(final String operation, final int value) throws SQLException {
		this.addBinaryTest("LINK_PLAN_NO", getOperation(operation), value);
	}

	public final void setOffsetPlanNo(final int value) {
		this.addBinaryTest("OFFSET_PLAN_NO", 2, value);
	}

	public final void setOffsetPlanNoNull() {
		this.addBinaryTest("OFFSET_PLAN_NO", 2, null);
	}

	public final void setOffsetPlanNo(final String operation, final int value) throws SQLException {
		this.addBinaryTest("OFFSET_PLAN_NO", getOperation(operation), value);
	}

	public final void setOpLocked(final int value) {
		this.addBinaryTest("OP_LOCKED", 2, value);
	}

	public final void setOpLockedNull() {
		this.addBinaryTest("OP_LOCKED", 2, null);
	}

	public final void setOpLocked(final String operation, final int value) throws SQLException {
		this.addBinaryTest("OP_LOCKED", getOperation(operation), value);
	}

	public final void setPtA(final int value) {
		this.addBinaryTest("PT_A", 2, value);
	}

	public final void setPtANull() {
		this.addBinaryTest("PT_A", 2, null);
	}

	public final void setPtA(final String operation, final int value) throws SQLException {
		this.addBinaryTest("PT_A", getOperation(operation), value);
	}

	public final void setPtB(final int value) {
		this.addBinaryTest("PT_B", 2, value);
	}

	public final void setPtBNull() {
		this.addBinaryTest("PT_B", 2, null);
	}

	public final void setPtB(final String operation, final int value) throws SQLException {
		this.addBinaryTest("PT_B", getOperation(operation), value);
	}

	public final void setPtC(final int value) {
		this.addBinaryTest("PT_C", 2, value);
	}

	public final void setPtCNull() {
		this.addBinaryTest("PT_C", 2, null);
	}

	public final void setPtC(final String operation, final int value) throws SQLException {
		this.addBinaryTest("PT_C", getOperation(operation), value);
	}

	public final void setPtD(final int value) {
		this.addBinaryTest("PT_D", 2, value);
	}

	public final void setPtDNull() {
		this.addBinaryTest("PT_D", 2, null);
	}

	public final void setPtD(final String operation, final int value) throws SQLException {
		this.addBinaryTest("PT_D", getOperation(operation), value);
	}

	public final void setPtE(final int value) {
		this.addBinaryTest("PT_E", 2, value);
	}

	public final void setPtENull() {
		this.addBinaryTest("PT_E", 2, null);
	}

	public final void setPtE(final String operation, final int value) throws SQLException {
		this.addBinaryTest("PT_E", getOperation(operation), value);
	}

	public final void setPtF(final int value) {
		this.addBinaryTest("PT_F", 2, value);
	}

	public final void setPtFNull() {
		this.addBinaryTest("PT_F", 2, null);
	}

	public final void setPtF(final String operation, final int value) throws SQLException {
		this.addBinaryTest("PT_F", getOperation(operation), value);
	}

	public final void setPtG(final int value) {
		this.addBinaryTest("PT_G", 2, value);
	}

	public final void setPtGNull() {
		this.addBinaryTest("PT_G", 2, null);
	}

	public final void setPtG(final String operation, final int value) throws SQLException {
		this.addBinaryTest("PT_G", getOperation(operation), value);
	}

	public final void setSiteID(final int value) {
		this.addBinaryTest("SITE_ID", 2, value);
	}

	public final void setSiteID(final String operation, final int value) throws SQLException {
		this.addBinaryTest("SITE_ID", getOperation(operation), value);
	}

	public final void setSpLocked(final int value) {
		this.addBinaryTest("SP_LOCKED", 2, value);
	}

	public final void setSpLockedNull() {
		this.addBinaryTest("SP_LOCKED", 2, null);
	}

	public final void setSpLocked(final String operation, final int value) throws SQLException {
		this.addBinaryTest("SP_LOCKED", getOperation(operation), value);
	}

	public final void setSplitPlanNo(final int value) {
		this.addBinaryTest("SPLIT_PLAN_NO", 2, value);
	}

	public final void setSplitPlanNoNull() {
		this.addBinaryTest("SPLIT_PLAN_NO", 2, null);
	}

	public final void setSplitPlanNo(final String operation, final int value) throws SQLException {
		this.addBinaryTest("SPLIT_PLAN_NO", getOperation(operation), value);
	}

	public final void setSsLocks(final int value) {
		this.addBinaryTest("SS_LOCKS", 2, value);
	}

	public final void setSsLocksNull() {
		this.addBinaryTest("SS_LOCKS", 2, null);
	}

	public final void setSsLocks(final String operation, final int value) throws SQLException {
		this.addBinaryTest("SS_LOCKS", getOperation(operation), value);
	}
}