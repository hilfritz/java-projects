package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import ilog.rules.dbms.IlrDbReference;
import ilog.rules.dbms.IlrDbSelection;

public class SSLinkPlanSelection extends IlrDbSelection {
	public void setReference(final IlrDbReference reference) {
		final Object[] keys = reference.getKeys();
		this.setPlanNo(((Number) keys[0]).intValue());
		this.setRegionName((String) keys[1]);
		this.setSsNo(((Number) keys[2]).intValue());
	}

	public final void setHclOffset(final int value) {
		this.addBinaryTest("HCL", 2, value);
	}

	public final void setHclOffsetNull() {
		this.addBinaryTest("HCL", 2, null);
	}

	public final void setHclOffset(final String operation, final int value) throws SQLException {
		this.addBinaryTest("HCL", getOperation(operation), value);
	}

	public final void setLclOffset(final int value) {
		this.addBinaryTest("LCL", 2, value);
	}

	public final void setLclOffsetNull() {
		this.addBinaryTest("LCL", 2, null);
	}

	public final void setLclOffset(final String operation, final int value) throws SQLException {
		this.addBinaryTest("LCL", getOperation(operation), value);
	}

	public final void setPhaseID(final String value) {
		this.addBinaryTest("PHASE_ID", 2, value);
	}

	public final void setPhaseIDNull() {
		this.addBinaryTest("PHASE_ID", 2, null);
	}

	public final void setPhaseID(final String operation, final String value) throws SQLException {
		this.addBinaryTest("PHASE_ID", getOperation(operation), value);
	}

	public final void setPlanNo(final int value) {
		this.addBinaryTest("PLAN_NO", 2, value);
	}

	public final void setPlanNo(final String operation, final int value) throws SQLException {
		this.addBinaryTest("PLAN_NO", getOperation(operation), value);
	}

	public final void setRegionName(final String value) {
		this.addBinaryTest("REGION_NAME", 2, value);
	}

	public final void setRegionName(final String operation, final String value) throws SQLException {
		this.addBinaryTest("REGION_NAME", getOperation(operation), value);
	}

	public final void setSiteId(final int value) {
		this.addBinaryTest("SITE_ID", 2, value);
	}

	public final void setSiteId(final String operation, final int value) throws SQLException {
		this.addBinaryTest("SITE_ID", getOperation(operation), value);
	}

	public final void setSsNo(final int value) {
		this.addBinaryTest("SS_NO", 2, value);
	}

	public final void setSsNo(final String operation, final int value) throws SQLException {
		this.addBinaryTest("SS_NO", getOperation(operation), value);
	}
}