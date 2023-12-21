package itransport.tem.ruleengine;

import java.sql.SQLException;
import java.sql.Timestamp;

import ilog.rules.dbms.IlrDbReference;
import ilog.rules.dbms.IlrDbSelection;

public class TestTEMEventSelection extends IlrDbSelection {
	public void setReference(final IlrDbReference reference) {
		final Object[] keys = reference.getKeys();
		this.setIRID(((Number) keys[0]).intValue());
	}

	public final void setIRID(final int value) {
		this.addBinaryTest("IR_ID", 2, value);
	}

	public final void setIRID(final String operation, final int value) throws SQLException {
		this.addBinaryTest("IR_ID", getOperation(operation), value);
	}

	public final void setCongtEndPoint(final float value) {
		this.addBinaryTest("CONGT_END_POINT", 2, value);
	}

	public final void setCongtEndPointNull() {
		this.addBinaryTest("CONGT_END_POINT", 2, null);
	}

	public final void setCongtEndPoint(final String operation, final float value) throws SQLException {
		this.addBinaryTest("CONGT_END_POINT", getOperation(operation), value);
	}

	public final void setCongtEndTime(final Timestamp value) {
		this.addBinaryTest("CONGT_END_TIME", 2, value);
	}

	public final void setCongtEndTimeNull() {
		this.addBinaryTest("CONGT_END_TIME", 2, null);
	}

	public final void setCongtEndTime(final String operation, final Timestamp value) throws SQLException {
		this.addBinaryTest("CONGT_END_TIME", getOperation(operation), value);
	}

	public final void setCongtStartTime(final Timestamp value) {
		this.addBinaryTest("CONGT_START_TIME", 2, value);
	}

	public final void setCongtStartTimeNull() {
		this.addBinaryTest("CONGT_START_TIME", 2, null);
	}

	public final void setCongtStartTime(final String operation, final Timestamp value) throws SQLException {
		this.addBinaryTest("CONGT_START_TIME", getOperation(operation), value);
	}

	public final void setCongtStatus(final int value) {
		this.addBinaryTest("CONGT_STATUS", 2, value);
	}

	public final void setCongtStatus(final String operation, final int value) throws SQLException {
		this.addBinaryTest("CONGT_STATUS", getOperation(operation), value);
	}

	public final void setEndDate(final Timestamp value) {
		this.addBinaryTest("END_DATE", 2, value);
	}

	public final void setEndDateNull() {
		this.addBinaryTest("END_DATE", 2, null);
	}

	public final void setEndDate(final String operation, final Timestamp value) throws SQLException {
		this.addBinaryTest("END_DATE", getOperation(operation), value);
	}

	public final void setDir(final int value) {
		this.addBinaryTest("DIR", 2, value);
	}

	public final void setDirNull() {
		this.addBinaryTest("DIR", 2, null);
	}

	public final void setDir(final String operation, final int value) throws SQLException {
		this.addBinaryTest("DIR", getOperation(operation), value);
	}

	public final void setDnNodeID(final int value) {
		this.addBinaryTest("DN_NODE_ID", 2, value);
	}

	public final void setDnNodeIDNull() {
		this.addBinaryTest("DN_NODE_ID", 2, null);
	}

	public final void setDnNodeID(final String operation, final int value) throws SQLException {
		this.addBinaryTest("DN_NODE_ID", getOperation(operation), value);
	}

	public final void setDnPoint(final float value) {
		this.addBinaryTest("DN_POINT", 2, value);
	}

	public final void setDnPointNull() {
		this.addBinaryTest("DN_POINT", 2, null);
	}

	public final void setDnPoint(final String operation, final float value) throws SQLException {
		this.addBinaryTest("DN_POINT", getOperation(operation), value);
	}

	public final void setDnSiteID(final int value) {
		this.addBinaryTest("DN_SITE_ID", 2, value);
	}

	public final void setDnSiteIDNull() {
		this.addBinaryTest("DN_SITE_ID", 2, null);
	}

	public final void setDnSiteID(final String operation, final int value) throws SQLException {
		this.addBinaryTest("DN_SITE_ID", getOperation(operation), value);
	}

	public final void setLaneBlockage(final String value) {
		this.addBinaryTest("LANE_BLOCKAGE", 2, value);
	}

	public final void setLaneBlockageNull() {
		this.addBinaryTest("LANE_BLOCKAGE", 2, null);
	}

	public final void setLaneBlockage(final String operation, final String value) throws SQLException {
		this.addBinaryTest("LANE_BLOCKAGE", getOperation(operation), value);
	}

	public final void setLastModDate(final Timestamp value) {
		this.addBinaryTest("LAST_MOD_DATE", 2, value);
	}

	public final void setLastModDateNull() {
		this.addBinaryTest("LAST_MOD_DATE", 2, null);
	}

	public final void setLastModDate(final String operation, final Timestamp value) throws SQLException {
		this.addBinaryTest("LAST_MOD_DATE", getOperation(operation), value);
	}

	public final void setLinkIRID(final int value) {
		this.addBinaryTest("LINK_IR_ID", 2, value);
	}

	public final void setLinkIRIDNull() {
		this.addBinaryTest("LINK_IR_ID", 2, null);
	}

	public final void setLinkIRID(final String operation, final int value) throws SQLException {
		this.addBinaryTest("LINK_IR_ID", getOperation(operation), value);
	}

	public final void setLocCode(final int value) {
		this.addBinaryTest("LOC_CODE", 2, value);
	}

	public final void setLocCode(final String operation, final int value) throws SQLException {
		this.addBinaryTest("LOC_CODE", getOperation(operation), value);
	}

	public final void setLocDetail(final String value) {
		this.addBinaryTest("LOC_DETAIL", 2, value);
	}

	public final void setLocDetailNull() {
		this.addBinaryTest("LOC_DETAIL", 2, null);
	}

	public final void setLocDetail(final String operation, final String value) throws SQLException {
		this.addBinaryTest("LOC_DETAIL", getOperation(operation), value);
	}

	public final void setLocType(final int value) {
		this.addBinaryTest("LOC_TYPE", 2, value);
	}

	public final void setLocType(final String operation, final int value) throws SQLException {
		this.addBinaryTest("LOC_TYPE", getOperation(operation), value);
	}

	public final void setRoadName(final String value) {
		this.addBinaryTest("ROAD_NAME", 2, value);
	}

	public final void setRoadName(final String operation, final String value) throws SQLException {
		this.addBinaryTest("ROAD_NAME", getOperation(operation), value);
	}

	public final void setTimeOfRemoval(final Timestamp value) {
		this.addBinaryTest("TIME_OF_REMOVAL", 2, value);
	}

	public final void setTimeOfRemovalNull() {
		this.addBinaryTest("TIME_OF_REMOVAL", 2, null);
	}

	public final void setTimeOfRemoval(final String operation, final Timestamp value) throws SQLException {
		this.addBinaryTest("TIME_OF_REMOVAL", getOperation(operation), value);
	}

	public final void setType(final int value) {
		this.addBinaryTest("TYPE", 2, value);
	}

	public final void setType(final String operation, final int value) throws SQLException {
		this.addBinaryTest("TYPE", getOperation(operation), value);
	}

	public final void setStartDate(final Timestamp value) {
		this.addBinaryTest("START_DATE", 2, value);
	}

	public final void setStartDate(final String operation, final Timestamp value) throws SQLException {
		this.addBinaryTest("START_DATE", getOperation(operation), value);
	}

	public final void setUpNodeID(final int value) {
		this.addBinaryTest("UP_NODE_ID", 2, value);
	}

	public final void setUpNodeIDNull() {
		this.addBinaryTest("UP_NODE_ID", 2, null);
	}

	public final void setUpNodeID(final String operation, final int value) throws SQLException {
		this.addBinaryTest("UP_NODE_ID", getOperation(operation), value);
	}

	public final void setUpPoint(final float value) {
		this.addBinaryTest("UP_POINT", 2, value);
	}

	public final void setUpPointNull() {
		this.addBinaryTest("UP_POINT", 2, null);
	}

	public final void setUpPoint(final String operation, final float value) throws SQLException {
		this.addBinaryTest("UP_POINT", getOperation(operation), value);
	}

	public final void setUpSiteID(final int value) {
		this.addBinaryTest("UP_SITE_ID", 2, value);
	}

	public final void setUpSiteIDNull() {
		this.addBinaryTest("UP_SITE_ID", 2, null);
	}

	public final void setUpSiteID(final String operation, final int value) throws SQLException {
		this.addBinaryTest("UP_SITE_ID", getOperation(operation), value);
	}

	public final void setTypeDetail(final int value) {
		this.addBinaryTest("TYPE_DETAIL", 2, value);
	}

	public final void setTypeDetailNull() {
		this.addBinaryTest("TYPE_DETAIL", 2, null);
	}

	public final void setTypeDetail(final String operation, final int value) throws SQLException {
		this.addBinaryTest("TYPE_DETAIL", getOperation(operation), value);
	}

	public final void setVeriState(final int value) {
		this.addBinaryTest("VERI_STATE", 2, value);
	}

	public final void setVeriState(final String operation, final int value) throws SQLException {
		this.addBinaryTest("VERI_STATE", getOperation(operation), value);
	}

	public final void setUserID(final String value) {
		this.addBinaryTest("USER_ID", 2, value);
	}

	public final void setUserIDNull() {
		this.addBinaryTest("USER_ID", 2, null);
	}

	public final void setUserID(final String operation, final String value) throws SQLException {
		this.addBinaryTest("USER_ID", getOperation(operation), value);
	}
}