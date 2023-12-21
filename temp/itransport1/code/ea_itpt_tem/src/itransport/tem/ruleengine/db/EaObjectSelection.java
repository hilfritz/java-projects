package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import ilog.rules.dbms.IlrDbReference;
import ilog.rules.dbms.IlrDbSelection;

public class EaObjectSelection extends IlrDbSelection {

	public void setReference(final IlrDbReference reference) {
		final Object[] keys = reference.getKeys();

		this.setObjectId((String) keys[0]);
		this.setDir(((Number) keys[1]).intValue());
		this.setObjLocationId((String) keys[2]);
	}

	public final void setObjectId(final String value) {
		this.addBinaryTest("OBJ_ID", 2, value);
	}

	public final void setObjectId(final String operation, final String value) throws SQLException {
		this.addBinaryTest("OBJ_ID", getOperation(operation), value);
	}

	public final void setObjectType(final String value) {
		this.addBinaryTest("OBJ_TYPE", 2, value);
	}

	public final void setObjectType(final String operation, final String value) throws SQLException {
		this.addBinaryTest("OBJ_TYPE", getOperation(operation), value);
	}

	public final void setObjectName(final String value) {
		this.addBinaryTest("OBJ_NAME", 2, value);
	}

	public final void setObjectName(final String operation, final String value) throws SQLException {
		this.addBinaryTest("OBJ_NAME", getOperation(operation), value);
	}

	public final void setShortName(final String value) {
		this.addBinaryTest("SHORT_NAME", 2, value);
	}

	public final void setShortName(final String operation, final String value) throws SQLException {
		this.addBinaryTest("SHORT_NAME", getOperation(operation), value);
	}

	public final void setObjLocationId(final String value) {
		this.addBinaryTest("OBJ_LOCATION_ID", 2, value);
	}

	public final void setObjLocationId(final String operation, final String value) throws SQLException {
		this.addBinaryTest("OBJ_LOCATION_ID", getOperation(operation), value);
	}

	public final void setDir(final int value) {
		this.addBinaryTest("DIR", 2, value);
	}

	public final void setDir(final String operation, final int value) throws SQLException {
		this.addBinaryTest("DIR", getOperation(operation), value);
	}

	public final void setInhibition(final int value) {
		this.addBinaryTest("INHIBITION", 2, value);
	}

	public final void setInhibition(final String operation, final int value) throws SQLException {
		this.addBinaryTest("INHIBITION", getOperation(operation), value);
	}

	public final void setPriorityDirection(final int value) {
		this.addBinaryTest("PRIORITY_DIR", 2, value);
	}

	public final void setPriorityDirection(final String operation, final int value) throws SQLException {
		this.addBinaryTest("PRIORITY_DIR", getOperation(operation), value);
	}

	public final void setRefPoint(final float value) {
		this.addBinaryTest("REF_POINT", 2, value);
	}

	public final void setRefPoint(final String operation, final float value) throws SQLException {
		this.addBinaryTest("REF_POINT", getOperation(operation), value);
	}

	public final void setLocCode(final int value) {
		this.addBinaryTest("LOC_CODE", 2, value);
	}

	public final void setLocCode(final String operation, final int value) throws SQLException {
		this.addBinaryTest("LOC_CODE", getOperation(operation), value);
	}

	public final void setLocType(final int value) {
		this.addBinaryTest("LOC_TYPE", 2, value);
	}

	public final void setLocType(final String operation, final int value) throws SQLException {
		this.addBinaryTest("LOC_TYPE", getOperation(operation), value);
	}

	public final void setAssocAdjRoadId(final String value) {
		this.addBinaryTest("ASSOC_ADJ_ROAD_ID", 2, value);
	}

	public final void setAssocAdjRoadIdNull() {
		this.addBinaryTest("ASSOC_ADJ_ROAD_ID", 2, null);
	}

	public final void setAssocAdjRoadId(final String operation, final String value) throws SQLException {
		this.addBinaryTest("ASSOC_ADJ_ROAD_ID", getOperation(operation), value);
	}

	public final void setAssocRefPoint(final String value) {
		this.addBinaryTest("ASSOC_REF_POINT", 2, value);
	}

	public final void setAssocRefRoad(final String value) {
		this.addBinaryTest("ASSOC_REF_ROAD", 2, value);
	}

	public final void setAssocRefPointNull() {
		this.addBinaryTest("ASSOC_REF_POINT", 2, null);
	}

	public final void setAssocRefRoadNull() {
		this.addBinaryTest("ASSOC_REF_ROAD", 2, null);
	}

	public final void setAssocRefPoint(final String operation, final String value) throws SQLException {
		this.addBinaryTest("ASSOC_REF_POINT", getOperation(operation), value);
	}

	public final void setAssocRefRoad(final String operation, final String value) throws SQLException {
		this.addBinaryTest("ASSOC_REF_ROAD", getOperation(operation), value);
	}

}