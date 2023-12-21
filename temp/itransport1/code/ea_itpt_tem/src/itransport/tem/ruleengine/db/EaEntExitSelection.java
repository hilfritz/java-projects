package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import ilog.rules.dbms.IlrDbReference;
import ilog.rules.dbms.IlrDbSelection;

public class EaEntExitSelection extends IlrDbSelection {

	public void setReference(final IlrDbReference reference) {
		final Object[] keys = reference.getKeys();

		this.setObjectId((String) keys[0]);

	}

	public final void setObjectId(final String value) {
		this.addBinaryTest("OBJ_ID", 2, value);
	}

	public final void setObjectId(final String operation, final String value) throws SQLException {
		this.addBinaryTest("OBJ_ID", getOperation(operation), value);
	}

	public final void setType(final String value) {
		this.addBinaryTest("TYPE", 2, value);
	}

	public final void setType(final String operation, final String value) throws SQLException {
		this.addBinaryTest("TYPE", getOperation(operation), value);
	}

	public final void setEacId(final String value) {
		this.addBinaryTest("EAC_ID", 2, value);
	}

	public final void setEacId(final String operation, final String value) throws SQLException {
		this.addBinaryTest("EAC_ID", getOperation(operation), value);
	}

	public final void setRefPoint(final float value) {
		this.addBinaryTest("REF_POINT", 2, value);
	}

	public final void setRefPoint(final String operation, final float value) throws SQLException {
		this.addBinaryTest("REF_POINT", getOperation(operation), value);
	}

	public final void setDir(final int value) {
		this.addBinaryTest("DIR", 2, value);
	}

	public final void setDir(final String operation, final int value) throws SQLException {
		this.addBinaryTest("DIR", getOperation(operation), value);
	}

	public final void setSlipDesc(final String value) {
		this.addBinaryTest("SLIP_DESC", 2, value);
	}

	public final void setSlipDesc(final String operation, final String value) throws SQLException {
		this.addBinaryTest("SLIP_DESC", getOperation(operation), value);
	}

	public final void setSlipDescDir(final int value) {
		this.addBinaryTest("SLIP_DESC_DIR", 2, value);
	}

	public final void setSlipDescDir(final String operation, final int value) throws SQLException {
		this.addBinaryTest("SLIP_DESC_DIR", getOperation(operation), value);

	}
}