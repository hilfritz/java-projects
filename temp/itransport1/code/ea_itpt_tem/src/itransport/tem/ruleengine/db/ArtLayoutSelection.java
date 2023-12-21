package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import ilog.rules.dbms.IlrDbReference;
import ilog.rules.dbms.IlrDbSelection;

public class ArtLayoutSelection extends IlrDbSelection {
	public void setReference(final IlrDbReference reference) {
		final Object[] keys = reference.getKeys();
		this.setEndNode(((Number) keys[0]).intValue());
		this.setIncidentLocID(((Number) keys[1]).intValue());
		this.setStartNode(((Number) keys[2]).intValue());
	}

	public final void setEndNode(final int value) {
		this.addBinaryTest("E_NODE", 2, value);
	}

	public final void setEndNode(final String operation, final int value) throws SQLException {
		this.addBinaryTest("E_NODE", getOperation(operation), value);
	}

	public final void setIncidentLocID(final int value) {
		this.addBinaryTest("INC_LOC_ID", 2, value);
	}

	public final void setIncidentLocID(final String operation, final int value) throws SQLException {
		this.addBinaryTest("INC_LOC_ID", getOperation(operation), value);
	}

	public final void setStartNode(final int value) {
		this.addBinaryTest("S_NODE", 2, value);
	}

	public final void setStartNode(final String operation, final int value) throws SQLException {
		this.addBinaryTest("S_NODE", getOperation(operation), value);
	}

	public final void setRoadName(final String value) {
		this.addBinaryTest("ROAD_NAME", 2, value);
	}

	public final void setRoadName(final String operation, final String value) throws SQLException {
		this.addBinaryTest("ROAD_NAME", getOperation(operation), value);
	}

	public final void setRouteList(final String value) {
		this.addBinaryTest("ROUTE_LIST", 2, value);
	}

	public final void setRouteList(final String operation, final String value) throws SQLException {
		this.addBinaryTest("ROUTE_LIST", getOperation(operation), value);
	}
}