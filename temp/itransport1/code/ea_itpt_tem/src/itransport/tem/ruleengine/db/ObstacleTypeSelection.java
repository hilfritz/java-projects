package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import ilog.rules.dbms.IlrDbReference;
import ilog.rules.dbms.IlrDbSelection;

public class ObstacleTypeSelection extends IlrDbSelection {
	public void setReference(final IlrDbReference reference) {
		final Object[] keys = reference.getKeys();
		this.setObstacleTypeId(((Number) keys[0]).intValue());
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

	public final void setObstacleTypeDesc(final String value) {
		this.addBinaryTest("OBSTACLE_TYPE_DESC", 2, value);
	}

	public final void setObstacleTypeDesc(final String operation, final String value) throws SQLException {
		this.addBinaryTest("OBSTACLE_TYPE_DESC", getOperation(operation), value);
	}

	public final void setObstacleTypeId(final int value) {
		this.addBinaryTest("OBSTACLE_TYPE_ID", 2, value);
	}

	public final void setObstacleTypeId(final String operation, final int value) throws SQLException {
		this.addBinaryTest("OBSTACLE_TYPE_ID", getOperation(operation), value);
	}
}