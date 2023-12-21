package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import ilog.rules.dbms.IlrDbReference;
import ilog.rules.dbms.IlrDbSelection;

public class PicCodeSelection extends IlrDbSelection {
	public void setReference(final IlrDbReference reference) {
		final Object[] keys = reference.getKeys();
		this.setCodeID(((Number) keys[0]).intValue());
	}

	public final void setCodeDesc(final String value) {
		this.addBinaryTest("CODE_DESC", 2, value);
	}

	public final void setCodeDescNull() {
		this.addBinaryTest("CODE_DESC", 2, null);
	}

	public final void setCodeDesc(final String operation, final String value) throws SQLException {
		this.addBinaryTest("CODE_DESC", getOperation(operation), value);
	}

	public final void setCodeID(final int value) {
		this.addBinaryTest("CODE_ID", 2, value);
	}

	public final void setCodeID(final String operation, final int value) throws SQLException {
		this.addBinaryTest("CODE_ID", getOperation(operation), value);
	}

	public final void setPicFileName(final String value) {
		this.addBinaryTest("PIC_FILE_NAME", 2, value);
	}

	public final void setPicFileName(final String operation, final String value) throws SQLException {
		this.addBinaryTest("PIC_FILE_NAME", getOperation(operation), value);
	}
}