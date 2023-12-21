package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import ilog.rules.dbms.IlrDbReference;
import ilog.rules.dbms.IlrDbSelection;

public class ARObjectSelection extends IlrDbSelection {
	public void setReference(final IlrDbReference reference) {
		final Object[] keys = reference.getKeys();
		this.setRouteID(((Number) keys[0]).intValue());
		this.setSeqID(((Number) keys[1]).intValue());
	}

	public final void setCiFlag(final int value) {
		this.addBinaryTest("CI_FLAG", 2, value);
	}

	public final void setCiFlagNull() {
		this.addBinaryTest("CI_FLAG", 2, null);
	}

	public final void setCiFlag(final String operation, final int value) throws SQLException {
		this.addBinaryTest("CI_FLAG", getOperation(operation), value);
	}

	public final void setPhaseID(final String value) {
		this.addBinaryTest("PHASE_ID", 2, value);
	}

	public final void setPhaseIDNull() {
		this.addBinaryTest("PHASE_ID", 2, null);
	}

	public final void setPhaseID(final String operation, final String value) throws SQLException {
		this.addBinaryTest("PHASE_ID", getOperation(operation), value);
	}

	public final void setRegionName(final String value) {
		this.addBinaryTest("REGION_NAME", 2, value);
	}

	public final void setRegionNameNull() {
		this.addBinaryTest("REGION_NAME", 2, null);
	}

	public final void setRegionName(final String operation, final String value) throws SQLException {
		this.addBinaryTest("REGION_NAME", getOperation(operation), value);
	}

	public final void setRouteID(final int value) {
		this.addBinaryTest("ROUTE_ID", 2, value);
	}

	public final void setRouteID(final String operation, final int value) throws SQLException {
		this.addBinaryTest("ROUTE_ID", getOperation(operation), value);
	}

	public final void setSaID(final int value) {
		this.addBinaryTest("SA_ID", 2, value);
	}

	public final void setSaIDNull() {
		this.addBinaryTest("SA_ID", 2, null);
	}

	public final void setSaID(final String operation, final int value) throws SQLException {
		this.addBinaryTest("SA_ID", getOperation(operation), value);
	}

	public final void setSeqID(final int value) {
		this.addBinaryTest("SEQ_ID", 2, value);
	}

	public final void setSeqID(final String operation, final int value) throws SQLException {
		this.addBinaryTest("SEQ_ID", getOperation(operation), value);
	}

	public final void setSiteID(final int value) {
		this.addBinaryTest("SITE_ID", 2, value);
	}

	public final void setSiteIDNull() {
		this.addBinaryTest("SITE_ID", 2, null);
	}

	public final void setSiteID(final String operation, final int value) throws SQLException {
		this.addBinaryTest("SITE_ID", getOperation(operation), value);
	}

	public final void setSsID(final int value) {
		this.addBinaryTest("SS_ID", 2, value);
	}

	public final void setSsIDNull() {
		this.addBinaryTest("SS_ID", 2, null);
	}

	public final void setSsID(final String operation, final int value) throws SQLException {
		this.addBinaryTest("SS_ID", getOperation(operation), value);
	}

	public final void setTravelTime(final int value) {
		this.addBinaryTest("TRAVEL_TIME", 2, value);
	}

	public final void setTravelTimeNull() {
		this.addBinaryTest("TRAVEL_TIME", 2, null);
	}

	public final void setTravelTime(final String operation, final int value) throws SQLException {
		this.addBinaryTest("TRAVEL_TIME", getOperation(operation), value);
	}
}