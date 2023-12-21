package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import ilog.rules.dbms.IlrDbReference;
import ilog.rules.dbms.IlrDbSelection;

public class EwayConfigSelection extends IlrDbSelection {
	public void setReference(final IlrDbReference reference) {
		final Object[] keys = reference.getKeys();
		this.setEwayCode(((Number) keys[0]).intValue());
	}

	public final void setEwayCode(final int value) {
		this.addBinaryTest("EWAY_CODE", 2, value);
	}

	public final void setEwayCode(final String operation, final int value) throws SQLException {
		this.addBinaryTest("EWAY_CODE", getOperation(operation), value);
	}

	public final void setEwayErp(final float value) {
		this.addBinaryTest("EWAY_ERP", 2, value);
	}

	public final void setEwayErp(final String operation, final float value) throws SQLException {
		this.addBinaryTest("EWAY_ERP", getOperation(operation), value);
	}

	public final void setEwayDdo(final String value) {
		this.addBinaryTest("EWAY_DDO", 2, value);
	}

	public final void setEwayDdo(final String operation, final String value) throws SQLException {
		this.addBinaryTest("EWAY_DDO", getOperation(operation), value);
	}

	public final void setEwayDup(final String value) {
		this.addBinaryTest("EWAY_DUP", 2, value);
	}

	public final void setEwayDup(final String operation, final String value) throws SQLException {
		this.addBinaryTest("EWAY_DUP", getOperation(operation), value);
	}

	public final void setEwayIst(final int value) {
		this.addBinaryTest("EWAY_IST", 2, value);
	}

	public final void setEwayIst(final String operation, final int value) throws SQLException {
		this.addBinaryTest("EWAY_IST", getOperation(operation), value);
	}

	public final void setEwayLab(final String value) {
		this.addBinaryTest("EWAY_LAB", 2, value);
	}

	public final void setEwayLab(final String operation, final String value) throws SQLException {
		this.addBinaryTest("EWAY_LAB", getOperation(operation), value);
	}

	public final void setEwaySrp(final float value) {
		this.addBinaryTest("EWAY_SRP", 2, value);
	}

	public final void setEwaySrp(final String operation, final float value) throws SQLException {
		this.addBinaryTest("EWAY_SRP", getOperation(operation), value);
	}

	public final void setEwayName(final String value) {
		this.addBinaryTest("EWAY_NAME", 2, value);
	}

	public final void setEwayNameNull() {
		this.addBinaryTest("EWAY_NAME", 2, null);
	}

	public final void setEwayName(final String operation, final String value) throws SQLException {
		this.addBinaryTest("EWAY_NAME", getOperation(operation), value);
	}
}