package itransport.oim.oie.db.ope;

import java.sql.SQLException;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Draft of OIEngine Framework, implementation of OIEngine
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author: Wang Dong Yun
 * @version 1.0, 10 Jun 2003
 */
class TSM_COMPNT {
	String compntType;
	String compntDesc;

	TSM_COMPNT() {
	}

	TSM_COMPNT(String cType, String cDesc) {
		compntType = cType;
		compntDesc = cDesc;
	}
}

class TSM_FAULT_CLASS {
	String faultType;
	String faultDesc;

	TSM_FAULT_CLASS() {
	}

	TSM_FAULT_CLASS(String fType, String fDesc) {
		faultType = fType;
		faultDesc = fDesc;
	}
}

class TSM_SGNL_DETAIL {
	String trfcSgnlID;
	String roadName;
	String signlType;
	String sysType;
	String cntrlrID;
	String poleID;
	String bulbID;

	TSM_SGNL_DETAIL() {
	}

	TSM_SGNL_DETAIL(String sID, String rn, String type, String sType, String cID, String pID, String bID) {
		trfcSgnlID = sID;
		roadName = rn;
		signlType = type;
		sysType = sType;
		cntrlrID = cID;
		poleID = pID;
		bulbID = bID;
	}
}

class TSM_FAULT_RPT_PARTY {
	String partyCode;
	String partyDesc;

	TSM_FAULT_RPT_PARTY() {
	}

	TSM_FAULT_RPT_PARTY(String pCode, String pDesc) {
		partyCode = pCode;
		partyDesc = pDesc;
	}
}

class TSM_RC_CONTRACTOR {
	String contractorID;
	String coName;
	String telNbr;
	String faxNbr;

	TSM_RC_CONTRACTOR() {
	}

	TSM_RC_CONTRACTOR(String id, String name, String tel, String fax) {
		contractorID = id;
		coName = name;
		telNbr = tel;
		faxNbr = fax;
	}
}

class TSM_RC_CONTR_REGION {
	String region;
	String invType;
	String contractorID;

	TSM_RC_CONTR_REGION() {
	}

	TSM_RC_CONTR_REGION(String re, String inv, String id) {
		region = re;
		invType = inv;
		contractorID = id;
	}
}

class TSM_RC_INT_INV {
	String siteID;
	String sgnlID;

	TSM_RC_INT_INV() {
	}

	TSM_RC_INT_INV(String sID, String sgID) {
		siteID = sID;
		sgnlID = sgID;
	}
}

public class DB_TSM {

	public static void saveTSMCompnt(TSM_COMPNT[] compnt) throws SQLException {
		//
		// PreparedStatement pstmt = null;
		// Connection conn = null;
		// try {
		// conn = DB_Connection.getOperationConnection();
		// conn.setAutoCommit(false);
		// pstmt = conn.prepareStatement("truncate table dbo.TSM_COMPNT");
		// pstmt.executeUpdate();
		// pstmt =
		// conn.prepareStatement("insert into dbo.TSM_COMPNT (COMPNT_TYPE,COMPNT_DESC)
		// values (?,?)");
		// for (int i = 0; i < compnt.length; i++) {
		// pstmt.setString(1, compnt[i].compntType);
		// pstmt.setString(2, compnt[i].compntDesc);
		// pstmt.executeUpdate();
		// }
		// conn.commit();
		// }
		// catch (SQLException e) {
		// DB_Connection.rollback(conn);
		// throw e;
		// }
		// finally {
		// DB_Connection.setAutoCommit(conn, true);
		// DB_Connection.close(pstmt);
		// DB_Connection.closeOpe(conn);
		// }
		// }
		//
		// public static void saveFaultClass(TSM_FAULT_CLASS[] fault) throws
		// SQLException {
		//
		// PreparedStatement pstmt = null;
		// Connection conn = null;
		// try {
		// conn = DB_Connection.getOperationConnection();
		// conn.setAutoCommit(false);
		// pstmt = conn.prepareStatement("truncate table dbo.TSM_FAULT_CLASS");
		// pstmt.executeUpdate();
		// pstmt =
		// conn.prepareStatement("insert into dbo.TSM_FAULT_CLASS
		// (FAULT_TYPE,FAULT_DESC) values (?,?)");
		// for (int i = 0; i < fault.length; i++) {
		// log.debug("SaveDB FaultTYpe is :" + fault[i].faultType);
		// log.debug("SaveDB Fault Description is :" + fault[i].faultDesc);
		// pstmt.setString(1, fault[i].faultType);
		// pstmt.setString(2, fault[i].faultDesc);
		// pstmt.executeUpdate();
		// }
		// conn.commit();
		// }
		// catch (SQLException e) {
		// DB_Connection.rollback(conn);
		// throw e;
		// }
		// finally {
		// DB_Connection.setAutoCommit(conn, true);
		// DB_Connection.close(pstmt);
		// DB_Connection.closeOpe(conn);
		// }
		// }
		//
		// public static void saveSgnlDetail(TSM_SGNL_DETAIL[] detail) throws
		// SQLException {
		// PreparedStatement pstmt = null;
		// Connection conn = null;
		// try {
		// conn = DB_Connection.getOperationConnection();
		// conn.setAutoCommit(false);
		// pstmt = conn.prepareStatement("truncate table dbo.TSM_SGNL_DETAIL");
		// pstmt.executeUpdate();
		// pstmt =
		// conn.prepareStatement("insert into dbo.TSM_SGNL_DETAIL (TRFC_SGNL_ID,"
		// +
		// "ROAD_NAME,TYPE_OF_SIGNAL,SYS_TYPE,CNTRLR_CONTR_ID,POLE_CONTR_ID,BULB_CONTR_ID)
		// "
		// + "values (?,?,?,?,?,?,?)");
		// for (int i = 0; i < detail.length; i++) {
		// int j = 1;
		// pstmt.setString(j++, detail[i].trfcSgnlID);
		// pstmt.setString(j++, detail[i].roadName);
		// pstmt.setString(j++, detail[i].signlType);
		// pstmt.setString(j++, detail[i].sysType);
		// pstmt.setString(j++, detail[i].cntrlrID);
		// pstmt.setString(j++, detail[i].poleID);
		// pstmt.setString(j++, detail[i].bulbID);
		// pstmt.executeUpdate();
		// }
		// conn.commit();
		// }
		// catch (SQLException e) {
		// DB_Connection.rollback(conn);
		// throw e;
		// }
		// finally {
		// DB_Connection.setAutoCommit(conn, true);
		// DB_Connection.close(pstmt);
		// DB_Connection.closeOpe(conn);
		// }
		// }
		//
		// public static void saveRptParty(TSM_FAULT_RPT_PARTY[] party) throws
		// SQLException {
		// PreparedStatement pstmt = null;
		// Connection conn = null;
		// try {
		// conn = DB_Connection.getOperationConnection();
		// conn.setAutoCommit(false);
		// pstmt =
		// conn.prepareStatement("truncate table dbo.TSM_FAULT_RPT_PARTY");
		// pstmt.executeUpdate();
		// pstmt =
		// conn.prepareStatement("insert into dbo.TSM_FAULT_RPT_PARTY (RPT_PARTY_CODE,"
		// + "RPT_PARTY_DESC) values (?,?)");
		// for (int i = 0; i < party.length; i++) {
		// pstmt.setString(1, party[i].partyCode);
		// pstmt.setString(2, party[i].partyDesc);
		// pstmt.executeUpdate();
		// }
		// conn.commit();
		// }
		// catch (SQLException e) {
		// DB_Connection.rollback(conn);
		// throw e;
		// }
		// finally {
		// DB_Connection.setAutoCommit(conn, true);
		// DB_Connection.close(pstmt);
		// DB_Connection.closeOpe(conn);
		// }
		// }
		//
		// public static void saveRcContractor(TSM_RC_CONTRACTOR[] contractor)
		// throws SQLException {
		// PreparedStatement pstmt = null;
		// Connection conn = null;
		// try {
		// conn = DB_Connection.getOperationConnection();
		// conn.setAutoCommit(false);
		// pstmt =
		// conn.prepareStatement("truncate table dbo.TSM_RC_CONTRACTOR");
		// pstmt.executeUpdate();
		// pstmt =
		// conn.prepareStatement("insert into dbo.TSM_RC_CONTRACTOR (CONTRACTOR_ID,"
		// + "CO_NAME,TEL_NBR,FAX_NBR) values (?,?,?,?)");
		// for (int i = 0; i < contractor.length; i++) {
		// pstmt.setString(1, contractor[i].contractorID);
		// pstmt.setString(2, contractor[i].coName);
		// pstmt.setString(3, contractor[i].telNbr);
		// pstmt.setString(4, contractor[i].faxNbr);
		// pstmt.executeUpdate();
		// }
		// conn.commit();
		// }
		// catch (SQLException e) {
		// DB_Connection.rollback(conn);
		// throw e;
		// }
		// finally {
		// DB_Connection.setAutoCommit(conn, true);
		// DB_Connection.close(pstmt);
		// DB_Connection.closeOpe(conn);
		// }
		// }
		//
		// public static void saveContrRegion(TSM_RC_CONTR_REGION[] region)
		// throws SQLException {
		// PreparedStatement pstmt = null;
		// Connection conn = null;
		// try {
		// conn = DB_Connection.getOperationConnection();
		// conn.setAutoCommit(false);
		// pstmt =
		// conn.prepareStatement("truncate table dbo.TSM_RC_CONTR_REGION");
		// pstmt.executeUpdate();
		// pstmt =
		// conn.prepareStatement("insert into dbo.TSM_RC_CONTR_REGION (REGION,"
		// + "INV_TYPE,CONTRACTOR_ID) values (?,?,?)");
		// for (int i = 0; i < region.length; i++) {
		// pstmt.setString(1, region[i].region);
		// pstmt.setString(2, region[i].invType);
		// pstmt.setString(3, region[i].contractorID);
		// pstmt.executeUpdate();
		// }
		// conn.commit();
		// }
		// catch (SQLException e) {
		// DB_Connection.rollback(conn);
		// throw e;
		// }
		// finally {
		// DB_Connection.setAutoCommit(conn, true);
		// DB_Connection.close(pstmt);
		// DB_Connection.closeOpe(conn);
		// }
		// }
		//
		// public static void saveIntInv(TSM_RC_INT_INV[] inv) throws
		// SQLException {
		// PreparedStatement pstmt = null;
		// Connection conn = null;
		// try {
		// conn = DB_Connection.getOperationConnection();
		// conn.setAutoCommit(false);
		// pstmt =
		// conn.prepareStatement("update gisdbo.GIS_GLIDE_SITE set CTRLBOX_ID=? where
		// SITE_ID=?");
		// for (int i = 0; i < inv.length; i++) {
		// pstmt.setInt(1, Integer.parseInt(inv[i].sgnlID));
		// pstmt.setInt(2, Integer.parseInt(inv[i].siteID));
		// pstmt.executeUpdate();
		// }
		// conn.commit();
		// }
		// catch (SQLException e) {
		// DB_Connection.rollback(conn);
		// throw e;
		// }
		// finally {
		// DB_Connection.setAutoCommit(conn, true);
		// DB_Connection.close(pstmt);
		// DB_Connection.closeOpe(conn);
		// }
		// }
		//
		// public static TSMComponentStruct[] retrieveConfigTsmCompnt() throws
		// SQLException {
		// log.debug("DB_TSM.retrieveConfigTsmCompnt() START");
		// PreparedStatement pstmt = null;
		// ResultSet rs = null;
		// Connection conn = null;
		// TSMComponentStruct[] returnStruct = null;
		// try {
		// conn = DB_Connection.getOperationConnection();
		// final String query =
		// "select COMPNT_TYPE, COMPNT_DESC from DBO.TSM_COMPNT";
		// pstmt = conn.prepareStatement(query);
		// rs = pstmt.executeQuery();
		// LinkedList vtr = new LinkedList();
		// String type, desc;
		// while (rs.next()) {
		// type = GlobalVars.ChangeNull(rs.getString("COMPNT_TYPE"));
		// desc = GlobalVars.ChangeNull(rs.getString("COMPNT_DESC"));
		// TSMComponentStruct tsmComponent = new TSMComponentStruct(type, desc);
		// vtr.add(tsmComponent);
		// }
		// if (vtr.size() != 0) {
		// returnStruct = (TSMComponentStruct[]) vtr.toArray(new
		// TSMComponentStruct[0]);
		// }
		// else {
		// returnStruct = new TSMComponentStruct[0];
		// }
		// log.debug("DB_TSM.retrieveConfigTsmCompnt() END");
		// }
		// catch (SQLException e) {
		// throw e;
		// }
		// finally {
		// DB_Connection.close(rs);
		// DB_Connection.close(pstmt);
		// DB_Connection.closeOpe(conn);
		// }
		// return returnStruct;
		// } // end retrieveConfigTsmCompnt()
		//
		// public static TSMFaultClassStruct[] retrieveConfigTsmFaultClass()
		// throws SQLException {
		// log.debug("DB_TSM.retrieveConfigTsmFaultClass() START");
		// PreparedStatement pstmt = null;
		// ResultSet rs = null;
		// Connection conn = null;
		// TSMFaultClassStruct[] returnStruct = null;
		// try {
		// conn = DB_Connection.getOperationConnection();
		// final String query =
		// "select FAULT_TYPE, FAULT_DESC from DBO.TSM_FAULT_CLASS";
		// pstmt = conn.prepareStatement(query);
		// rs = pstmt.executeQuery();
		// LinkedList vtr = new LinkedList();
		// String type, desc;
		// while (rs.next()) {
		// type = GlobalVars.ChangeNull(rs.getString("FAULT_TYPE"));
		// desc = GlobalVars.ChangeNull(rs.getString("FAULT_DESC"));
		// TSMFaultClassStruct tsmFaultClass = new TSMFaultClassStruct(type,
		// desc);
		// vtr.add(tsmFaultClass);
		// }
		// if (vtr.size() != 0) {
		// returnStruct = (TSMFaultClassStruct[]) vtr.toArray(new
		// TSMFaultClassStruct[0]);
		// }
		// else {
		// returnStruct = new TSMFaultClassStruct[0];
		// }
		// log.debug("DB_TSM.retrieveConfigTsmFaultClass() END");
		// }
		// catch (SQLException e) {
		// throw e;
		// }
		// finally {
		// DB_Connection.close(rs);
		// DB_Connection.close(pstmt);
		// DB_Connection.closeOpe(conn);
		// }
		// return returnStruct;
		// } // end retrieveConfigTsmFaultClass
		//
		// public static TSMSgnlDetailStruct[] retrieveConfigTsmSgnDetail()
		// throws SQLException {
		// log.debug("DB_TSM.retrieveConfigTsmSgnDetail() START");
		// PreparedStatement pstmt = null;
		// ResultSet rs = null;
		// Connection conn = null;
		// TSMSgnlDetailStruct[] returnStruct = null;
		// try {
		// conn = DB_Connection.getOperationConnection();
		// final String query =
		// "select TRFC_SGNL_ID, ROAD_NAME, TYPE_OF_SIGNAL, SYS_TYPE, " +
		// "CNTRLR_CONTR_ID, POLE_CONTR_ID, BULB_CONTR_ID from DBO.TSM_SGNL_DETAIL";
		// pstmt = conn.prepareStatement(query);
		// rs = pstmt.executeQuery();
		// LinkedList vtr = new LinkedList();
		// String sgnID, roadName, sgnType, sysType, cntrlrID, poleID, bulbID;
		// while (rs.next()) {
		// sgnID = GlobalVars.ChangeNull(rs.getString("TRFC_SGNL_ID"));
		// roadName = GlobalVars.ChangeNull(rs.getString("ROAD_NAME"));
		// sgnType = GlobalVars.ChangeNull(rs.getString("TYPE_OF_SIGNAL"));
		// sysType = GlobalVars.ChangeNull(rs.getString("SYS_TYPE"));
		// cntrlrID = GlobalVars.ChangeNull(rs.getString("CNTRLR_CONTR_ID"));
		// poleID = GlobalVars.ChangeNull(rs.getString("POLE_CONTR_ID"));
		// bulbID = GlobalVars.ChangeNull(rs.getString("BULB_CONTR_ID"));
		// TSMSgnlDetailStruct tsmSgnDetail = new TSMSgnlDetailStruct(sgnID,
		// roadName, sgnType, sysType, cntrlrID, poleID, bulbID);
		// vtr.add(tsmSgnDetail);
		// }
		// if (vtr.size() != 0) {
		// returnStruct = (TSMSgnlDetailStruct[]) vtr.toArray(new
		// TSMSgnlDetailStruct[0]);
		// }
		// else {
		// returnStruct = new TSMSgnlDetailStruct[0];
		// }
		// log.debug("DB_TSM.retrieveConfigTsmSgnDetail() END");
		// }
		// catch (SQLException e) {
		// throw e;
		// }
		// finally {
		// DB_Connection.close(rs);
		// DB_Connection.close(pstmt);
		// DB_Connection.closeOpe(conn);
		// }
		// return returnStruct;
		// } // end retrieveConfigTsmSgnDetail()
		//
		// public static TSMFaultRptPartyStruct[]
		// retrieveConfigTsmFaultRptParty() throws SQLException {
		// log.debug("DB_TSM.retrieveConfigTsmFaultRptParty() START");
		// PreparedStatement pstmt = null;
		// ResultSet rs = null;
		// Connection conn = null;
		// TSMFaultRptPartyStruct[] returnStruct = null;
		// try {
		// conn = DB_Connection.getOperationConnection();
		// final String query =
		// "select RPT_PARTY_CODE, RPT_PARTY_DESC from DBO.TSM_FAULT_RPT_PARTY";
		// pstmt = conn.prepareStatement(query);
		// rs = pstmt.executeQuery();
		// LinkedList vtr = new LinkedList();
		// String code, desc;
		// while (rs.next()) {
		// code = GlobalVars.ChangeNull(rs.getString("RPT_PARTY_CODE"));
		// desc = GlobalVars.ChangeNull(rs.getString("RPT_PARTY_DESC"));
		// TSMFaultRptPartyStruct tsmFaultRptParty = new
		// TSMFaultRptPartyStruct(code, desc);
		// vtr.add(tsmFaultRptParty);
		// }
		// if (vtr.size() != 0) {
		// returnStruct = (TSMFaultRptPartyStruct[]) vtr.toArray(new
		// TSMFaultRptPartyStruct[0]);
		// }
		// else {
		// returnStruct = new TSMFaultRptPartyStruct[0];
		// }
		// log.debug("DB_TSM.retrieveConfigTsmFaultRptParty() END");
		// }
		// catch (SQLException e) {
		// throw e;
		// }
		// finally {
		// DB_Connection.close(rs);
		// DB_Connection.close(pstmt);
		// DB_Connection.closeOpe(conn);
		// }
		// return returnStruct;
		// } // end retrieveConfigTsmFaultRptParty()
		//
		// public static TSMRcContractorStruct[] retrieveConfigTsmRcContractor()
		// throws SQLException {
		// log.debug("DB_TSM.retrieveConfigTsmRcContractor() START");
		// PreparedStatement pstmt = null;
		// ResultSet rs = null;
		// Connection conn = null;
		// TSMRcContractorStruct[] returnStruct = null;
		// try {
		// conn = DB_Connection.getOperationConnection();
		// final String query =
		// "select CONTRACTOR_ID, CO_NAME, TEL_NBR, FAX_NBR from DBO.TSM_RC_CONTRACTOR";
		// pstmt = conn.prepareStatement(query);
		// rs = pstmt.executeQuery();
		// LinkedList vtr = new LinkedList();
		// String id, name, tel, fax;
		// while (rs.next()) {
		// id = GlobalVars.ChangeNull(rs.getString("CONTRACTOR_ID"));
		// name = GlobalVars.ChangeNull(rs.getString("CO_NAME"));
		// tel = GlobalVars.ChangeNull(rs.getString("TEL_NBR"));
		// fax = GlobalVars.ChangeNull(rs.getString("FAX_NBR"));
		// TSMRcContractorStruct tsmRcContractor = new TSMRcContractorStruct(id,
		// name, tel, fax);
		// vtr.add(tsmRcContractor);
		// }
		// if (vtr.size() != 0) {
		// returnStruct = (TSMRcContractorStruct[]) vtr.toArray(new
		// TSMRcContractorStruct[0]);
		// }
		// else {
		// returnStruct = new TSMRcContractorStruct[0];
		// }
		// log.debug("DB_TSM.retrieveConfigTsmRcContractor() END");
		// }
		// catch (SQLException e) {
		// throw e;
		// }
		// finally {
		// DB_Connection.close(rs);
		// DB_Connection.close(pstmt);
		// DB_Connection.closeOpe(conn);
		// }
		// return returnStruct;
		// } // end retrieveConfigTsmRcContractor()
		//
		// public static TSMRcContrRegionStruct[]
		// retrieveConfigTsmRcContrRegion() throws SQLException {
		// log.debug("DB_TSM.retrieveConfigTsmRcContrRegion() START");
		// PreparedStatement pstmt = null;
		// ResultSet rs = null;
		// Connection conn = null;
		// TSMRcContrRegionStruct[] returnStruct = null;
		// try {
		// conn = DB_Connection.getOperationConnection();
		// final String query =
		// "select REGION, INV_TYPE, CONTRACTOR_ID from DBO.TSM_RC_CONTR_REGION";
		// pstmt = conn.prepareStatement(query);
		// rs = pstmt.executeQuery();
		// LinkedList vtr = new LinkedList();
		// String region, invType, id;
		// while (rs.next()) {
		// region = GlobalVars.ChangeNull(rs.getString("REGION"));
		// invType = GlobalVars.ChangeNull(rs.getString("INV_TYPE"));
		// id = GlobalVars.ChangeNull(rs.getString("CONTRACTOR_ID"));
		// TSMRcContrRegionStruct tsmRcContrRegion = new
		// TSMRcContrRegionStruct(region, invType, id);
		// vtr.add(tsmRcContrRegion);
		// }
		// if (vtr.size() != 0) {
		// returnStruct = (TSMRcContrRegionStruct[]) vtr.toArray(new
		// TSMRcContrRegionStruct[0]);
		// }
		// else {
		// returnStruct = new TSMRcContrRegionStruct[0];
		// }
		// log.debug("DB_TSM.retrieveConfigTsmRcContrRegion() END");
		// }
		// catch (SQLException e) {
		// throw e;
		// }
		// finally {
		// DB_Connection.close(rs);
		// DB_Connection.close(pstmt);
		// DB_Connection.closeOpe(conn);
		// }
		// return returnStruct;
		// } // end retrieveConfigTsmRcContrRegion
		//
		// public static TSMRcIntInvStruct[] retrieveConfigTsmRcIntInv() throws
		// SQLException {
		// log.debug("DB_TSM.retrieveConfigTsmRcIntInv() START");
		// PreparedStatement pstmt = null;
		// ResultSet rs = null;
		// Connection conn = null;
		// TSMRcIntInvStruct[] returnStruct = null;
		// try {
		// conn = DB_Connection.getOperationConnection();
		// final String query =
		// "select SITE_ID, CTRLBOX_ID from GISDBO.GIS_GLIDE_SITE";
		// pstmt = conn.prepareStatement(query);
		// rs = pstmt.executeQuery();
		// LinkedList vtr = new LinkedList();
		// String siteID, sgnID, region;
		// while (rs.next()) {
		// siteID = "" + rs.getInt(1);
		// if (siteID == null) {
		// siteID = "";
		// }
		// sgnID = "" + rs.getInt(2);
		// if (sgnID == null) {
		// sgnID = "";
		// }
		// TSMRcIntInvStruct tsmRcIntInv = new TSMRcIntInvStruct(siteID, sgnID,
		// "");
		// vtr.add(tsmRcIntInv);
		// }
		// if (vtr.size() != 0) {
		// returnStruct = (TSMRcIntInvStruct[]) vtr.toArray(new
		// TSMRcIntInvStruct[0]);
		// }
		// else {
		// returnStruct = new TSMRcIntInvStruct[0];
		// }
		// log.debug("DB_TSM.retrieveConfigTsmRcIntInv() END");
		// }
		// catch (SQLException e) {
		// throw e;
		// }
		// finally {
		// DB_Connection.close(rs);
		// DB_Connection.close(pstmt);
		// DB_Connection.closeOpe(conn);
		// }
		// return returnStruct;
		// } // end retrieveConfigTsmRcIntInv

		// public static void main(String[] args) {
		// String propertiesFile = args[0];
		// try {
		// if (!Configs.loadProperties(propertiesFile)) { //properties must be
		// loaded before doing anything
		// System.out.println("Load properties file " + propertiesFile +
		// " failed");
		// System.exit(0);
		// }
		// //init database connection before any database operation
		// DB_Connection.init(15,5);
		// TSM_RC_CONTR_REGION[] tsm = new TSM_RC_CONTR_REGION[1];
		// tsm[0] = new TSM_RC_CONTR_REGION("tc","in","1");
		// DB_TSM.saveContrRegion(tsm);
		// TSM_FAULT_CLASS[] tsm = new TSM_FAULT_CLASS[1];
		// tsm[0] = new TSM_FAULT_CLASS("t","test");
		// DB_TSM.saveFaultClass(tsm);
		// TSM_RC_INT_INV[] tsm = new TSM_RC_INT_INV[1];
		// tsm[0] = new TSM_RC_INT_INV("1","1","re");
		// DB_TSM.saveIntInv(tsm);
		// TSM_RC_CONTRACTOR[] tsm = new TSM_RC_CONTRACTOR[1];
		// tsm[0] = new TSM_RC_CONTRACTOR("1","WDY","123","fax");
		// DB_TSM.saveRcContractor(tsm);
		// TSM_FAULT_RPT_PARTY[] tsm = new TSM_FAULT_RPT_PARTY[1];
		// tsm[0] = new TSM_FAULT_RPT_PARTY("1","test");
		// DB_TSM.saveRptParty(tsm);
		// TSM_SGNL_DETAIL[] tsm = new TSM_SGNL_DETAIL[1];
		// tsm[0] = new TSM_SGNL_DETAIL("1","r","t","1","2","2","3");
		// DB_TSM.saveSgnlDetail(tsm);
		/*
		 * TSM_COMPNT[] tsm = new TSM_COMPNT[1]; tsm[0] = new TSM_COMPNT("t", "test");
		 * DB_TSM.saveTSMCompnt(tsm);
		 */
		// }
		// catch (SQLException e) {
		// e.printStackTrace();
		// }
	}
}
