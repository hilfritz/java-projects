package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import ilog.rules.dbms.IlrDbReference;
import ilog.rules.dbms.IlrDbSelection;

public class RegionSelection extends IlrDbSelection {
	public void setReference(final IlrDbReference reference) {
		final Object[] keys = reference.getKeys();
		this.setSiteId(((Number) keys[0]).intValue());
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

	public final void setRegionName(final String value) {
		this.addBinaryTest("REGION_NAME", 2, value);
	}

	public final void setRegionName(final String operation, final String value) throws SQLException {
		this.addBinaryTest("REGION_NAME", getOperation(operation), value);
	}
}