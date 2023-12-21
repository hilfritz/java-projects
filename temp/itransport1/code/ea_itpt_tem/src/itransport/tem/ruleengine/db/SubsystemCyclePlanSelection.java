package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import ilog.rules.dbms.IlrDbReference;
import ilog.rules.dbms.IlrDbSelection;

public class SubsystemCyclePlanSelection extends IlrDbSelection {
	public void setReference(final IlrDbReference reference) {
		final Object[] keys = reference.getKeys();
		this.setRegion((String) keys[0]);
		this.setSsNo(((Number) keys[1]).intValue());
	}

	public final void setCycleLength(final int value) {
		this.addBinaryTest("CYCLE_LENGTH", 2, value);
	}

	public final void setCycleLengthNull() {
		this.addBinaryTest("CYCLE_LENGTH", 2, null);
	}

	public final void setCycleLength(final String operation, final int value) throws SQLException {
		this.addBinaryTest("CYCLE_LENGTH", getOperation(operation), value);
	}

	public final void setCyclePlanNo(final int value) {
		this.addBinaryTest("CYCLE_PLAN_NO", 2, value);
	}

	public final void setCyclePlanNoNull() {
		this.addBinaryTest("CYCLE_PLAN_NO", 2, null);
	}

	public final void setCyclePlanNo(final String operation, final int value) throws SQLException {
		this.addBinaryTest("CYCLE_PLAN_NO", getOperation(operation), value);
	}

	public final void setRegion(final String value) {
		this.addBinaryTest("REGION", 2, value);
	}

	public final void setRegion(final String operation, final String value) throws SQLException {
		this.addBinaryTest("REGION", getOperation(operation), value);
	}

	public final void setSsNo(final int value) {
		this.addBinaryTest("SS_NO", 2, value);
	}

	public final void setSsNo(final String operation, final int value) throws SQLException {
		this.addBinaryTest("SS_NO", getOperation(operation), value);
	}
}