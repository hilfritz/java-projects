package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import ilog.rules.dbms.IlrDbReference;
import ilog.rules.dbms.IlrDbSelection;

public class DangerTypeSelection extends IlrDbSelection {
	public void setReference(final IlrDbReference reference) {
		final Object[] keys = reference.getKeys();
		this.setDangerTypeId(((Number) keys[0]).intValue());
	}

	public final void setDispSeq(final int value) {
		this.addBinaryTest("DISP_SEQ", 2, value);
	}

	public final void setDispSeqNull() {
		this.addBinaryTest("DISP_SEQ", 2, null);
	}

	public final void setDispSeq(final String operation, final int value) throws SQLException {
		this.addBinaryTest("DISP_SEQ", getOperation(operation), value);
	}

	public final void setDangerTypeDesc(final String value) {
		this.addBinaryTest("DANGER_TYPE_DESC", 2, value);
	}

	public final void setDangerTypeDesc(final String operation, final String value) throws SQLException {
		this.addBinaryTest("DANGER_TYPE_DESC", getOperation(operation), value);
	}

	public final void setDangerTypeId(final int value) {
		this.addBinaryTest("DANGER_TYPE_ID", 2, value);
	}

	public final void setDangerTypeId(final String operation, final int value) throws SQLException {
		this.addBinaryTest("DANGER_TYPE_ID", getOperation(operation), value);
	}
}