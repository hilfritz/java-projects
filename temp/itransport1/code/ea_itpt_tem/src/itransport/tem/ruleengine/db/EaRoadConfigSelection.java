package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import ilog.rules.dbms.IlrDbReference;
import ilog.rules.dbms.IlrDbSelection;

public class EaRoadConfigSelection extends IlrDbSelection {

	public void setReference(final IlrDbReference reference) {
		final Object[] keys = reference.getKeys();

		this.setEacId((String) keys[0]);
		this.setRoadId((String) keys[1]);
	}

	public final void setEacId(final String value) {
		this.addBinaryTest("EAC_ID", 2, value);
	}

	public final void setEacId(final String operation, final String value) throws SQLException {
		this.addBinaryTest("EAC_ID", getOperation(operation), value);
	}

	public final void setRoadId(final String value) {
		this.addBinaryTest("ROAD_ID", 2, value);
	}

	public final void setObjectType(final String operation, final String value) throws SQLException {
		this.addBinaryTest("ROAD_ID", getOperation(operation), value);
	}

	public final void setRoadName(final String value) {
		this.addBinaryTest("ROAD_NAME", 2, value);
	}

	public final void setRoadName(final String operation, final String value) throws SQLException {
		this.addBinaryTest("ROAD_NAME", getOperation(operation), value);
	}

	public final void setRoadShortName(final String value) {
		this.addBinaryTest("SHORT_NAME", 2, value);
	}

	public final void setRoadShortName(final String operation, final String value) throws SQLException {
		this.addBinaryTest("SHORT_NAME", getOperation(operation), value);
	}

	public final void setStartKm(final float value) {
		this.addBinaryTest("START_KM", 2, value);
	}

	public final void setStartKm(final String operation, final float value) throws SQLException {
		this.addBinaryTest("START_KM", getOperation(operation), value);
	}

	public final void setEndKm(final float value) {
		this.addBinaryTest("END_KM", 2, value);
	}

	public final void setEndKm(final String operation, final float value) throws SQLException {
		this.addBinaryTest("END_KM", getOperation(operation), value);
	}

	public final void setDir(final int value) {
		this.addBinaryTest("DIR", 2, value);
	}

	public final void setDir(final String operation, final int value) throws SQLException {
		this.addBinaryTest("DIR", getOperation(operation), value);
	}

	public final void setDirName(final String value) {
		this.addBinaryTest("DIR_NAME", 2, value);
	}

	public final void setDirName(final String operation, final String value) throws SQLException {
		this.addBinaryTest("DIR_NAME", getOperation(operation), value);
	}

	public void setOriginName(final String value) {
		this.addBinaryTest("ORIGIN_NAME", 2, value);
	}

	public void setOriginName(final String operation, final String value) throws SQLException {
		this.addBinaryTest("ORIGIN_NAME", getOperation(operation), value);
	}

	public void setRoadType(final String value) {
		this.addBinaryTest("ROAD_TYPE", 2, value);
	}

	public void setRoadType(final String operation, final String value) throws SQLException {
		this.addBinaryTest("ROAD_TYPE", getOperation(operation), value);
	}

}