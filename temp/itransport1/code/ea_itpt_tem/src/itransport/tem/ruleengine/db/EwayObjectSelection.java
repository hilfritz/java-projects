package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import ilog.rules.dbms.IlrDbReference;
import ilog.rules.dbms.IlrDbSelection;

public class EwayObjectSelection extends IlrDbSelection {
	public void setReference(final IlrDbReference reference) {
		final Object[] keys = reference.getKeys();
		this.setDir(((Number) keys[0]).intValue());
		this.setObjID((String) keys[1]);
	}

	public final void setAssoEnt(final String value) {
		this.addBinaryTest("ASSO_ENT", 2, value);
	}

	public final void setAssoEntNull() {
		this.addBinaryTest("ASSO_ENT", 2, null);
	}

	public final void setAssoEnt(final String operation, final String value) throws SQLException {
		this.addBinaryTest("ASSO_ENT", getOperation(operation), value);
	}

	public final void setAssoEway(final String value) {
		this.addBinaryTest("ASSO_EWAY", 2, value);
	}

	public final void setAssoEwayNull() {
		this.addBinaryTest("ASSO_EWAY", 2, null);
	}

	public final void setAssoEway(final String operation, final String value) throws SQLException {
		this.addBinaryTest("ASSO_EWAY", getOperation(operation), value);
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

	public final void setObjID(final String value) {
		this.addBinaryTest("OBJ_ID", 2, value);
	}

	public final void setObjID(final String operation, final String value) throws SQLException {
		this.addBinaryTest("OBJ_ID", getOperation(operation), value);
	}

	public final void setObjType(final String value) {
		this.addBinaryTest("OBJ_TYPE", 2, value);
	}

	public final void setObjTypeNull() {
		this.addBinaryTest("OBJ_TYPE", 2, null);
	}

	public final void setObjType(final String operation, final String value) throws SQLException {
		this.addBinaryTest("OBJ_TYPE", getOperation(operation), value);
	}

	public final void setRefPoint(final float value) {
		this.addBinaryTest("REF_POINT", 2, value);
	}

	public final void setRefPointNull() {
		this.addBinaryTest("REF_POINT", 2, null);
	}

	public final void setRefPoint(final String operation, final float value) throws SQLException {
		this.addBinaryTest("REF_POINT", getOperation(operation), value);
	}

	public final void setRoadName(final String value) {
		this.addBinaryTest("ROAD_NAME", 2, value);
	}

	public final void setRoadNameNull() {
		this.addBinaryTest("ROAD_NAME", 2, null);
	}

	public final void setRoadName(final String operation, final String value) throws SQLException {
		this.addBinaryTest("ROAD_NAME", getOperation(operation), value);
	}

	public final void setRouteID(final String value) {
		this.addBinaryTest("ROUTE_ID", 2, value);
	}

	public final void setRouteIDNull() {
		this.addBinaryTest("ROUTE_ID", 2, null);
	}

	public final void setRouteID(final String operation, final String value) throws SQLException {
		this.addBinaryTest("ROUTE_ID", getOperation(operation), value);
	}

	public final void setSlipDesc(final String value) {
		this.addBinaryTest("SLIP_DESC", 2, value);
	}

	public final void setSlipDescNull() {
		this.addBinaryTest("SLIP_DESC", 2, null);
	}

	public final void setSlipDesc(final String operation, final String value) throws SQLException {
		this.addBinaryTest("SLIP_DESC", getOperation(operation), value);
	}
}