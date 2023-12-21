package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import ilog.rules.dbms.IlrDbReference;
import ilog.rules.dbms.IlrDbSelection;

public class IRTypeSelection extends IlrDbSelection {
	private static final Log LOG = LogFactory.getLog(IRTypeSelection.class);

	public void setReference(final IlrDbReference reference) {

		final Object[] keys = reference.getKeys();
		LOG.debug("setReference " + keys[0]);
		this.setTypeId(((Number) keys[0]).intValue());
		LOG.debug("setReference OK");
	}

	public final void setTypeDesc(final String value) {
		this.addBinaryTest("TYPE_DESC", 2, value);
		LOG.debug("setTypeDesc " + value + " OK");
	}

	public final void setTypeDesc(final String operation, final String value) throws SQLException {
		this.addBinaryTest("TYPE_DESC", getOperation(operation), value);
		LOG.debug("setTypeDesc operation = " + operation + ", value = " + value + " OK");
	}

	public final void setTypeId(final int value) {
		this.addBinaryTest("TYPE_ID", 2, value);
		LOG.debug("setTypeId value = " + value + " OK");
	}

	public final void setTypeId(final String operation, final int value) throws SQLException {
		this.addBinaryTest("TYPE_ID", getOperation(operation), value);
		LOG.debug("setTypeId operation = " + operation + ", value = " + value + " OK");
	}
}