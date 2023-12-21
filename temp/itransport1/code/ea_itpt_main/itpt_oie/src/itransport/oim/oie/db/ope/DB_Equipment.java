package itransport.oim.oie.db.ope;

import java.sql.Array;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.*;
import itransport.oim.oie.alert.TrafficAlertCamInfo;
import itransport.oim.oie.alert.Traffic_Alert_DEM_Item;
import itransport.oim.oie.alert.Traffic_Alert_EMAS_Item;
import itransport.oim.oie.alert.Traffic_Alert_GLIDE_Item;
import itransport.oim.oie.alert.Traffic_Alert_ST_Item;
import itransport.oim.oie.intf.ea.EA_Equip_Status_Buffer;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.TaggingHandling;
import itransport.oim.oie.util.equipment.EquipmentClassifier;
import itransport.utils.DB_Connection;
import itransportEA.EquipStatusData;

/**
 * <p>
 * Title: DB_Equipment
 * </p>
 * <p>
 * Description: Handles database access to map related Tables
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chan Siew Keong
 * @version 1.0, 10 Jun 2003
 */

public class DB_Equipment {
	private static Logger log = Logger.getLogger(DB_Equipment.class);

	public static StrategyClass_Status getStatusStrategyClass(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusStrategyClass() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		StrategyClass_Status returnVal = new StrategyClass_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		String query = "select SAC from " + tableName + " where EQT_ID= ?";
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.Activation_Flag = rs.getShort("SAC");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("DB_Equipment.getStatusStrategyClass() END");
		} catch (SQLException e) {
			throw new SQLException("Equipment - [" + equipID + "] - Error executing query : " + query, e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusStrategyClass

	public static BCP_Status getStatusBCP(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusBCP() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		BCP_Status returnVal = new BCP_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsc,Cir_Brk,Key_Switch from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Dsc = rs.getInt("Dsc");
				returnVal.Cir_Brk = rs.getInt("Cir_Brk");
				returnVal.Key_Switch = rs.getInt("Key_Switch");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusBCP() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusBCP

	public static EPU_Status getStatusEPU(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusEPU() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		EPU_Status returnVal = new EPU_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsv from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Dsv = rs.getInt("Dsv");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusEPU() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusEPU

	public static ANN_Status getStatusANN(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusANN() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		ANN_Status returnVal = new ANN_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusANN() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusANN

	public static UPV_Status getStatusUPV(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusUPV() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		UPV_Status returnVal = new UPV_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsv from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Dsv = rs.getInt("Dsv");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusUPV() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusUPV

	public static UMB_Status getStatusUMB(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusUMB() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		UMB_Status returnVal = new UMB_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsc,Cir_Brk from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Dsc = rs.getInt("Dsc");
				returnVal.Cir_Brk = rs.getInt("Cir_Brk");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusUMB() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusUMB

	public static UNB_Status getStatusUNB(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusUNB() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		UNB_Status returnVal = new UNB_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsc,Cir_Brk from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Dsc = rs.getInt("Dsc");
				returnVal.Cir_Brk = rs.getInt("Cir_Brk");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusUNB() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusUNB

	public static UPS_Status getStatusUPS(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusUPS() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		UPS_Status returnVal = new UPS_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dst,Dsc,Dss,Ups_Op,Ups_Main_Op from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Dsc = rs.getInt("Dsc");
				returnVal.Dss = rs.getInt("Dss");
				returnVal.Dst = rs.getInt("Dst");
				returnVal.Ups_Main_Op = rs.getInt("Ups_Main_Op");
				returnVal.Ups_Op = rs.getInt("Ups_Op");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusUPS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusUPS

	public static EPO_Status getStatusEPO(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusEPO() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		EPO_Status returnVal = new EPO_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsc,Dsb,Cir_Brk from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Cir_Brk = rs.getInt("Cir_Brk");
				returnVal.Dsc = rs.getInt("Dsc");
				returnVal.Dsb = rs.getInt("Dsb");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusEPO() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusEPO

	public static MTS_Status getStatusMTS(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusMTS() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		MTS_Status returnVal = new MTS_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsc,Cir_Brk from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Cir_Brk = rs.getInt("Cir_Brk");
				returnVal.DSc = rs.getInt("Dsc");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusMTS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusMTS

	public static ATS_Status getStatusATS(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusATS() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		ATS_Status returnVal = new ATS_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsc,Cir_Brk from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Cir_Brk = rs.getInt("Cir_Brk");
				returnVal.DSc = rs.getInt("Dsc");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusATS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusATS

	public static GEN_Status getStatusGEN(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusGEN() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		GEN_Status returnVal = new GEN_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dst,Dsu,Dsg,Dsc,Cir_Brk,Gen_Mode,Gen_Running from " + tableName
					+ " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Cir_Brk = rs.getInt("Cir_Brk");
				returnVal.Dsc = rs.getInt("Dsc");
				returnVal.Dsg = rs.getInt("Dsg");
				returnVal.Dst = rs.getInt("Dst");
				returnVal.Dsu = rs.getInt("Dsu");
				returnVal.Gen_Mode = rs.getInt("Gen_Mode");
				returnVal.Gen_Running = rs.getInt("Gen_Running");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusGEN() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusGEN

	public static DCP_Status getStatusDCP(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusDCP() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		DCP_Status returnVal = new DCP_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsc from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Dsc = rs.getInt("Dsc");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusDCP() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusDCP

	public static UVR_Status getStatusUVR(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusUVR() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		UVR_Status returnVal = new UVR_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsu from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Dsu = rs.getInt("Dsu");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusUVR() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusUVR

	public static LMO_Status getStatusLMO(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusLMO() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LMO_Status returnVal = new LMO_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dst,Dsb,Dsc,Dsf,Cir_Brk,Key_Switch from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Cir_Brk = rs.getInt("Cir_Brk");
				returnVal.Dsb = rs.getInt("Dsb");
				returnVal.Dsc = rs.getInt("Dsc");
				returnVal.Dsf = rs.getInt("Dsf");
				returnVal.Dst = rs.getInt("Dst");
				returnVal.Key_Switch = rs.getInt("Key_Switch");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusLMO() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusLMO

	public static LMI_Status getStatusLMI(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusLMI() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LMI_Status returnVal = new LMI_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dst,Dsb,Dsc,Cir_Brk,Key_Switch from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Cir_Brk = rs.getInt("Cir_Brk");
				returnVal.Dsb = rs.getInt("Dsb");
				returnVal.Dsc = rs.getInt("Dsc");
				returnVal.Dst = rs.getInt("Dst");
				returnVal.Key_Switch = rs.getInt("Key_Switch");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusLMI() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusLMI

	public static HVP_Status getStatusHVP(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusHVP() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		HVP_Status returnVal = new HVP_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsc,Dsv from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Dsc = rs.getInt("Dsc");
				returnVal.Dsv = rs.getInt("Dsv");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusHVP() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusHVP

	public static HVM_Status getStatusHVM(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusHVM() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		HVM_Status returnVal = new HVM_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsh,Dsv from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Dsh = rs.getInt("Dsh");
				returnVal.Dsv = rs.getInt("Dsv");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusHVM() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusHVM

	public static HVF_Status getStatusHVF(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusHVF() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		HVF_Status returnVal = new HVF_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dst,Dsb,Dsc,Cir_Brk,Key_Switch from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Cir_Brk = rs.getInt("Cir_Brk");
				returnVal.Dsc = rs.getInt("Dsc");
				returnVal.Dst = rs.getInt("Dst");
				returnVal.Dsb = rs.getInt("Dsb");
				returnVal.Key_Switch = rs.getInt("Key_Switch");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusHVF() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusHVF

	public static HIO_Status getStatusHIO(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusHIO() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		HIO_Status returnVal = new HIO_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dst,Dsb,Dsc,Cir_Brk,Key_Switch from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Cir_Brk = rs.getInt("Cir_Brk");
				returnVal.Dsc = rs.getInt("Dsc");
				returnVal.Dst = rs.getInt("Dst");
				returnVal.Dsb = rs.getInt("Dsb");
				returnVal.Key_Switch = rs.getInt("Key_Switch");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusHIO() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusHIO

	public static HVO_Status getStatusHVO(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusHVO() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		HVO_Status returnVal = new HVO_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dst,Dsb,Dsc,Cir_Brk,Key_Switch from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Cir_Brk = rs.getInt("Cir_Brk");
				returnVal.Dsc = rs.getInt("Dsc");
				returnVal.Dst = rs.getInt("Dst");
				returnVal.Dsb = rs.getInt("Dsb");
				returnVal.Key_Switch = rs.getInt("Key_Switch");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusHVO() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusHVO

	public static HVB_Status getStatusHVB(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusHVB() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		HVB_Status returnVal = new HVB_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsc,Cir_Brk,Key_Switch from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Cir_Brk = rs.getInt("Cir_Brk");
				returnVal.Dsc = rs.getInt("Dsc");
				returnVal.Key_Switch = rs.getInt("Key_Switch");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusHVB() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusHVB

	public static HIP_Status getStatusHIP(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusHIP() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		HIP_Status returnVal = new HIP_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dst,Dsb,Dsc,Cir_Brk,Key_Switch from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));

				returnVal.Cir_Brk = rs.getInt("Cir_Brk");
				returnVal.Dsb = rs.getInt("Dsb");
				returnVal.Dsc = rs.getInt("Dsc");
				returnVal.Dst = rs.getInt("Dst");
				returnVal.Key_Switch = rs.getInt("Key_Switch");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusHIP() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusHIP

	public static HIC_Status getStatusHIC(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusHIC() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		HIC_Status returnVal = new HIC_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusHIC() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusHIC

	public static HIV_Status getStatusHIV(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusHIV() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		HIV_Status returnVal = new HIV_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusHIV() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusHIV

	public static NFA_Status getStatusNFA(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusNFA() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		NFA_Status returnVal = new NFA_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dst,Running from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Dst = rs.getInt("Dst");
				returnVal.Running = rs.getInt("Running");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusNFA() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusNFA

	public static PFA_Status getStatusPFA(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusPFA() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		PFA_Status returnVal = new PFA_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsc,Dsp,Running from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Dsc = rs.getInt("Dsc");
				returnVal.Dsp = rs.getInt("Dsp");
				returnVal.Running = rs.getInt("Running");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusPFA() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusPFA

	public static STA_Status getStatusSTA(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusSTA() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		STA_Status returnVal = new STA_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Tun_Door_Open,ST_Door_Open from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Tun_Door_Open = rs.getInt("Tun_Door_Open");
				returnVal.ST_Door_Open = rs.getInt("ST_Door_Open");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusSTA() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusSTA

	public static BRE_Status getStatusBRE(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusBRE() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		BRE_Status returnVal = new BRE_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusBRE() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusBRE

	public static PDO_Status getStatusPDO(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusPDO() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		PDO_Status returnVal = new PDO_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Tun_Door_Open,East_Exit_Light," + "West_Exit_Light from " + tableName
					+ " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Tun_Door_Open = rs.getInt("Tun_Door_Open");
				returnVal.East_Exit_Light = rs.getInt("East_Exit_Light");
				returnVal.West_Exit_Light = rs.getInt("West_Exit_Light");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusPDO() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusPDO

	public static VDO_Status getStatusVDO(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusVDO() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		VDO_Status returnVal = new VDO_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Tun_Door_Open from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Tun_Door_Open = rs.getInt("Tun_Door_Open");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusVDO() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusVDO

	public static LSW_Status getStatusLSW(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusLSW() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LSW_Status returnVal = new LSW_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dim_Enable,Dim_Level from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Dim_Enable = rs.getInt("Dim_Enable");
				returnVal.Dim_Level = rs.getInt("Dim_Level");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusLSW() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusLSW

	public static LLS_Status getStatusLLS(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusLLS() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LLS_Status returnVal = new LLS_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dim_Enable from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Dim_Enable = rs.getInt("Dim_Enable");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusLLS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusLLS

	public static LLN_Status getStatusLLN(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusLLN() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LLN_Status returnVal = new LLN_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status, Dim_enable from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Dim_Enable = rs.getInt("Dim_Enable");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusLLN() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusLLN

	public static LPA_Status getStatusLPA(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusLPA() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LPA_Status returnVal = new LPA_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Eqt_On from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Eqt_On = rs.getInt("Eqt_On");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusLPA() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusLPA

	public static BLG_Status getStatusBLG(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusBLG() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		BLG_Status returnVal = new BLG_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusBLG() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusBLG

	public static BSW_Status getStatusBSW(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusBSW() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		BSW_Status returnVal = new BSW_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsc,Dsp,Lighting_Status from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Dsc = rs.getInt("Dsc");
				returnVal.Dsp = rs.getInt("Dsp");
				returnVal.Lighting_Status = GlobalVars.ChangeNull(rs.getString("Lighting_Status"));

			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusBSW() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusBSW

	public static PHO_Status getStatusPHO(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusPHO() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		PHO_Status returnVal = new PHO_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsg,Dsl,WW_Indicator,Lighting_Status from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));

				returnVal.Dsg = rs.getInt("Dsg");
				returnVal.Dsl = rs.getInt("Dsl");
				returnVal.Lighting_Status = GlobalVars.ChangeNull(rs.getString("Lighting_Status"));

				returnVal.WW_Indicator = GlobalVars.ChangeNull(rs.getString("WW_Indicator"));

			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusPHO() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusPHO

	public static FPE_Status getStatusFPE(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusFPE() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		FPE_Status returnVal = new FPE_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsp from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));

				returnVal.Dsp = rs.getInt("Dsp");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusFPE() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusFPE

	public static FPP_Status getStatusFPP(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusFPP() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		FPP_Status returnVal = new FPP_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Eqt_On from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));

				returnVal.Eqt_On = rs.getInt("Eqt_On");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusFPP() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusFPP

	public static RTP_Status getStatusRTP(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusRTP() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		RTP_Status returnVal = new RTP_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));

			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusRTP() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusRTP

	public static AIR_Status getStatusAIR(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusAIR() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		AIR_Status returnVal = new AIR_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsf,Dst,Eqt_On,Running from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));

				returnVal.Dsf = rs.getInt("Dsf");
				returnVal.Dst = rs.getInt("Dst");
				returnVal.Eqt_On = rs.getInt("Eqt_On");
				returnVal.Running = rs.getInt("Running");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusAIR() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusAIR

	public static COT_Status getStatusCOT(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusCOT() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		COT_Status returnVal = new COT_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsm from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));

				returnVal.Dsm = rs.getInt("Dsm");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusCOT() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusCOT

	public static COE_Status getStatusCOE(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusCOE() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		COE_Status returnVal = new COE_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsm from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));

				returnVal.Dsm = rs.getInt("Dsm");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusCOE() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusCOE

	public static ANE_Status getStatusANE(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusANE() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		ANE_Status returnVal = new ANE_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,start_dir from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));

				returnVal.Start_Dir = GlobalVars.ChangeNull(rs.getString("start_dir"));

			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusANE() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusANE

	public static VIS_Status getStatusVIS(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusVIS() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		VIS_Status returnVal = new VIS_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsm from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));

				returnVal.Dsm = rs.getInt("Dsm");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusVIS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusVIS

	public static TSF_Status getStatusTSF(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusTSF() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		TSF_Status returnVal = new TSF_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dss,Vlevel from " + tableName + " where EQT_ID= ?";
			// String query = "select status from " + tableName +
			// " where EQT_ID= ?";

			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));

				returnVal.Dss = rs.getInt("Dss");
				returnVal.Vlevel = rs.getInt("Vlevel");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusTSF() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusTSF

	public static TBF_Status getStatusTBF(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusTBF() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		TBF_Status returnVal = new TBF_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select Vlevel from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.Vlevel = rs.getInt("Vlevel");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("DB_Equipment.getStatusTBF() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusTBF()

	public static JFA_Status getStatusJFA(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusJFA() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		JFA_Status returnVal = new JFA_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dst,Dso,Dsc,Dsb,Dsr,Eqt_On from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Dst = rs.getInt("Dst");
				returnVal.Dsc = rs.getInt("Dsc");
				returnVal.Dsb = rs.getInt("Dsb");
				returnVal.Dsr = rs.getInt("Dsr");
				returnVal.Dso = rs.getInt("Dso");
				int Eqt_On = rs.getInt("Eqt_On");
				returnVal.Eqt_On = Eqt_On & 0x0f; // Eqt_On--sts
				returnVal.Stn = (Eqt_On & 0x10) >> 4;
				// if (returnVal.Eqt_On == 5) {
				// returnVal.Stn = 0;
				// }
				// else {
				// returnVal.Stn = 1;
				// }
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusJFA() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusJFA

	public static CLP_Status getStatusCLP(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusCLP() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		CLP_Status returnVal = new CLP_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsf,Dst,Eqt_On from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));

				returnVal.Dsf = rs.getInt("Dsf");
				returnVal.Dst = rs.getInt("Dst");
				returnVal.Eqt_On = rs.getInt("Eqt_On");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusCLP() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusCLP

	public static DWP_Status getStatusDWP(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusDWP() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		DWP_Status returnVal = new DWP_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsf,Dst,Eqt_On from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Dsf = rs.getInt("Dsf");
				returnVal.Dst = rs.getInt("Dst");
				returnVal.Eqt_On = rs.getInt("Eqt_On");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusDWP() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusDWP

	public static TMP_Status getStatusTMP(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusTMP() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		TMP_Status returnVal = new TMP_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsf,Dst,Eqt_On from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));

				returnVal.Dsf = rs.getInt("Dsf");
				returnVal.Dst = rs.getInt("Dst");
				returnVal.Eqt_On = rs.getInt("Eqt_On");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusTMP() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusTMP

	public static CLS_Status getStatusCLS(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusCLS() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		CLS_Status returnVal = new CLS_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Wlevel,Running_Mode from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Wlevel = rs.getInt("Wlevel");
				returnVal.Running_Mode = rs.getInt("Running_Mode");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusCLS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusCLS

	public static DWS_Status getStatusDWS(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusDWS() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		DWS_Status returnVal = new DWS_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Wlevel,Running_Mode from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				if (returnVal.stat == null) {
					returnVal.stat = "";
				}
				returnVal.Wlevel = rs.getInt("Wlevel");
				returnVal.Running_Mode = rs.getInt("Running_Mode");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusDWS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusDWS

	public static TMS_Status getStatusTMS(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusTMS() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		TMS_Status returnVal = new TMS_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Dsp,Dss,Dsc,Eqt_On,Wlevel," + "Clevel,Running_Mode from " + tableName
					+ " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				if (returnVal.stat == null) {
					returnVal.stat = "";
				}
				returnVal.Dsp = rs.getInt("Dsp");
				returnVal.Dss = rs.getInt("Dss");
				returnVal.Dsc = rs.getInt("Dsc");
				returnVal.Eqt_On = rs.getInt("Eqt_On");
				returnVal.Wlevel = rs.getInt("Wlevel");
				returnVal.Clevel = rs.getInt("Clevel");
				returnVal.Running_Mode = rs.getInt("Running_Mode");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusTMS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusTMS

	public static VideoMonitor_Status getStatusMON(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusMON() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		VideoMonitor_Status returnVal = new VideoMonitor_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusMON() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusMON

	public static int setPTZStatus(String eqt_id, short lock_stat) throws SQLException {
		log.debug("DB_Equipment.setPTZStatus() START");
		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _setPTZStatus(eqt_id, lock_stat, false);
//				try {
//					_setPTZStatus(eqt_id, lock_stat, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_Equipment.setPTZStatus() END");
		return count;
	} // end setPTZStatus()

	/**
	 * Sets the PTZ camera as locking in the DB as specified in parameter
	 * 
	 * @param eqt_id       the equipment ID
	 * @param lock_stat    the status the PTZ camera locking
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	public static int _setPTZStatus(String eqt_id, short lock_stat, boolean isFallbackDB) throws SQLException {
		String delete = "delete from DBO.PTZ_CAMERA_LOCKING where EQUIP_ID = ?";
		String add = "insert into DBO.PTZ_CAMERA_LOCKING (EQUIP_ID) values (?)";
		String checkExist = "select count(*) from DBO.PTZ_CAMERA_LOCKING where " + "EQUIP_ID = ?";
		Connection conn = null;
		PreparedStatement pstmt1 = null;
		PreparedStatement pstmt2 = null;
		PreparedStatement pstmt3 = null;

		ResultSet rs1 = null;
		boolean lock;

		if (lock_stat == 0) {
			lock = false;
		} else {
			lock = true;
		}

		int count = 0;
		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return count;
				// check if equipment exists.
			}
			pstmt1 = conn.prepareStatement(checkExist);
			pstmt1.setString(1, eqt_id);
			rs1 = pstmt1.executeQuery();
			int exist = 0;
			if (rs1.next()) {
				exist = rs1.getInt(1);
			}

			// if need to set to LOCK status, and equip was not LOCKed
			if ((lock == true) && (exist == 0)) {
				pstmt2 = conn.prepareStatement(add);
				pstmt2.setString(1, eqt_id);
				count += pstmt2.executeUpdate();
			}
			// if need to set UNLOCK and equipment was LOCKed
			if ((lock == false) && (exist > 0)) {
				pstmt3 = conn.prepareStatement(delete);
				pstmt3.setString(1, eqt_id);
				count += pstmt3.executeUpdate();
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs1);

			DB_Connection.close(pstmt1);
			DB_Connection.close(pstmt2);
			DB_Connection.close(pstmt3);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return count;
	} // end _setPTZStatus()

	public static String[] getAllPTZStatus() throws SQLException {
		log.debug("DB_Equipment.getAllPTZStatus() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		String[] returnVal = null;
		Vector<String> vtr = new Vector<String>();

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select EQUIP_ID from DBO.PTZ_CAMERA_LOCKING";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			String equipID;
			while (rs.next()) {
				equipID = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				vtr.add(equipID);
			}
			if (vtr.size() != 0) {
				returnVal = vtr.toArray(new String[0]);
			} else {
				returnVal = new String[0];
			}
			log.debug("DB_Equipment.getAllPTZStatus() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getAllPTZStatus()

	public static PTZ_Status getStatusPTZ(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusPTZ() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		PTZ_Status returnVal = new PTZ_Status();

		// String tableName = EquipmentClassifier.getTableName(equipID);
		// if (tableName.equals("")) {
		// throw new SQLException("Equipment [" + equipID +
		// "] not recognisable.");
		// }

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from GISDBO.GIS_PTZ_ATTR where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [GISDBO.GIS_PTZ_ATTR].");
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);

			// get lock from table PTZ_CAMERA_LOCKING
			// if locked - equip ID should exist in table. Otherwise, not
			// locked.
			query = "select count(*) from DBO.PTZ_CAMERA_LOCKING where EQUIP_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			int count = 0;
			if (rs.next()) {
				count = rs.getInt(1);
			}
			if (count > 0) {
				returnVal.Locked = 1;
			} else {
				returnVal.Locked = 0;

			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusPTZ() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusPTZ

	public static DET_Status getStatusDET(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusDET() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		DET_Status returnVal = new DET_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Incident,Qlen_Exceed from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Incident = rs.getInt("Incident");
				returnVal.Qlen_Exceed = rs.getInt("Qlen_Exceed");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusDET() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusDET

	public static VTR_Status getStatusVTR(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusVTR() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		VTR_Status returnVal = new VTR_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusVTR() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusVTR

	public static WCS_Status getStatusWCS(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusWCS() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		WCS_Status returnVal = new WCS_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusWCS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusWCS

	public static FireAlarmSys_Status getStatusFIR(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusFIR() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		FireAlarmSys_Status returnVal = new FireAlarmSys_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusLUS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	}

	public static PmcsComms_Status getStatusCOM(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusLUS() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		PmcsComms_Status returnVal = new PmcsComms_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusLUS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;

	}

	public static LUS_Status getStatusLUS(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusLUS() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LUS_Status returnVal = new LUS_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status ,Graphic_Code from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Graphic_Code = GlobalVars.ChangeNull(rs.getString("Graphic_Code"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusLUS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusLUS

	public static TMD_Status getStatusTMD(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusTMD() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		TMD_Status returnVal = new TMD_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status ,Type,Flashing_Mode,Brightness,Graphic_Code,"
					+ "Dsp,ds1,ds2,Line1,Line1a,Line2,Line2a from " + tableName + " where EQT_ID= ?";

			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Type = GlobalVars.ChangeNull(rs.getString("type"));
				returnVal.Flashing_Mode = rs.getInt("Flashing_Mode");
				returnVal.Brightness = rs.getInt("brightness");
				returnVal.Graphic_Code = GlobalVars.ChangeNull(rs.getString("Graphic_Code"));
				returnVal.Dsp = rs.getInt("Dsp");
				returnVal.Ds1 = rs.getInt("Ds1");
				returnVal.Ds2 = rs.getInt("Ds2");

				returnVal.Line1 = GlobalVars.ChangeNull(rs.getString("Line1"));
				returnVal.Line1a = GlobalVars.ChangeNull(rs.getString("Line1a"));
				returnVal.Line2 = GlobalVars.ChangeNull(rs.getString("Line2"));
				returnVal.Line2a = GlobalVars.ChangeNull(rs.getString("Line2a"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusTMD() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusTMD

	public static TED_Status getStatusTED(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusTED() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		TED_Status returnVal = new TED_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,Type,Brightness,Ds1,ds2,ds3," + "Line1,Line1a,Line2,Line2a,Line3,Line3a from "
					+ tableName + " where EQT_ID= ?";

			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Type = GlobalVars.ChangeNull(rs.getString("type"));
				// returnVal.Flashing_Mode = rs.getInt("Flashing_Mode");
				returnVal.Brightness = rs.getInt("brightness");

				returnVal.Ds1 = rs.getInt("Ds1");
				returnVal.Ds2 = rs.getInt("Ds2");
				returnVal.Ds3 = rs.getInt("Ds2");

				returnVal.Line1 = GlobalVars.ChangeNull(rs.getString("Line1"));
				returnVal.Line1a = GlobalVars.ChangeNull(rs.getString("Line1a"));
				returnVal.Line2 = GlobalVars.ChangeNull(rs.getString("Line2"));
				returnVal.Line2a = GlobalVars.ChangeNull(rs.getString("Line2a"));
				returnVal.Line3 = GlobalVars.ChangeNull(rs.getString("Line3"));
				returnVal.Line3a = GlobalVars.ChangeNull(rs.getString("Line3a"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusTED() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusTED

	public static TTD_Status getStatusTTD(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusTTD() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		TTD_Status returnVal = new TTD_Status();
		String classID = EquipmentClassifier.getClassID(equipID);

		// special handling for TTD - change classID to EQT_TYPE_TTD_TUN or
		// EQT_TYPE_TTD_EWAY
		int position = equipID.indexOf("_");
		String instanceID = equipID.substring(position + 1, equipID.length());
		if (instanceID.toUpperCase().startsWith("V1")) {
			// if instanceID starts with V1, it is from tunnel
			classID = EquipmentClassifier.EQT_TYPE_TTD_TUN;
		} else {
			// it is from expressway
			classID = EquipmentClassifier.EQT_TYPE_TTD_EWAY;
		}

		String tableName = EquipmentClassifier.getTableNameFromClassID(classID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status,type,Flashing_Mode,brightness,Dsp,Ds1,Ds2,"
					+ "Ds3,Ds4, Line1,Line1a,Line1b,dest1,dest1a,dest2,dest2a,dest3,dest3a,time1,"
					+ "time1a,time2,time2a,time3,time3a from " + tableName + " where EQT_ID = ?";

			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Type = GlobalVars.ChangeNull(rs.getString("type"));
				returnVal.Flashing_Mode = rs.getInt("Flashing_Mode");
				returnVal.Brightness = rs.getInt("brightness");

				returnVal.Dsp = rs.getInt("Dsp");
				returnVal.Ds1 = rs.getInt("Ds1");
				returnVal.Ds2 = rs.getInt("Ds2");
				returnVal.Ds3 = rs.getInt("Ds3");
				returnVal.Ds4 = rs.getInt("Ds4");

				returnVal.Line1 = GlobalVars.ChangeNull(rs.getString("Line1"));
				returnVal.Line1a = GlobalVars.ChangeNull(rs.getString("Line1a"));
				returnVal.Line1b = GlobalVars.ChangeNull(rs.getString("Line1b"));
				returnVal.Dest1 = GlobalVars.ChangeNull(rs.getString("Dest1"));
				returnVal.Dest1a = GlobalVars.ChangeNull(rs.getString("Dest1a"));
				returnVal.Dest2 = GlobalVars.ChangeNull(rs.getString("Dest2"));
				returnVal.Dest2a = GlobalVars.ChangeNull(rs.getString("Dest2a"));
				returnVal.Dest3 = GlobalVars.ChangeNull(rs.getString("Dest3"));
				returnVal.Dest3a = GlobalVars.ChangeNull(rs.getString("Dest3a"));
				returnVal.Time1 = GlobalVars.ChangeNull(rs.getString("Time1"));
				returnVal.Time1a = GlobalVars.ChangeNull(rs.getString("Time1a"));
				returnVal.Time2 = GlobalVars.ChangeNull(rs.getString("Time2"));

				returnVal.Time2a = GlobalVars.ChangeNull(rs.getString("Time2a"));
				returnVal.Time3 = GlobalVars.ChangeNull(rs.getString("Time3"));
				returnVal.Time3a = GlobalVars.ChangeNull(rs.getString("Time3a"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusTTD() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusTTD

	public static TSD_Status getStatusTSD(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusTSD() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		TSD_Status returnVal = new TSD_Status();
		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status ,Graphic_Code,Brightness,Flashing_Mode,Type,Dsp " + "from " + tableName
					+ " where EQT_ID=?";

			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Graphic_Code = GlobalVars.ChangeNull(rs.getString("Graphic_Code"));
				returnVal.Brightness = rs.getInt("Brightness");
				returnVal.Flashing_Mode = rs.getInt("Flashing_Mode");
				returnVal.Type = GlobalVars.ChangeNull(rs.getString("Type"));
				returnVal.Dsp = rs.getInt("Dsp");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusTSD() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getStatusTSD

	public static TID_Status getStatusTID(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusTID() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		TID_Status returnVal = new TID_Status();
		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status ,Graphic_Code,Brightness,Flashing_Mode,"
					+ "Type,Dsp,Ds1,Ds2,Line1,Line1a,Line2,Line2a from GISDBO.GIS_vms_attr where EQT_ID=?";

			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
				returnVal.Graphic_Code = GlobalVars.ChangeNull(rs.getString("Graphic_Code"));
				returnVal.Brightness = rs.getInt("Brightness");
				returnVal.Flashing_Mode = rs.getInt("Flashing_Mode");
				returnVal.Type = GlobalVars.ChangeNull(rs.getString("Type"));

				returnVal.Dsp = rs.getInt("Dsp");
				returnVal.Ds1 = rs.getInt("Ds1");
				returnVal.Ds2 = rs.getInt("Ds2");

				returnVal.Line1 = GlobalVars.ChangeNull(rs.getString("Line1"));
				returnVal.Line1a = GlobalVars.ChangeNull(rs.getString("Line1a"));
				returnVal.Line2 = GlobalVars.ChangeNull(rs.getString("Line2"));
				returnVal.Line2a = GlobalVars.ChangeNull(rs.getString("Line2a"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusTID() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusTID

	public static SOS_Status getStatusSOS(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusSOS() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		SOS_Status returnVal = new SOS_Status();
		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID=?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusSOS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getStatusSOS

	// TT172
	public static ESP_Status getStatusESP(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusESP() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		ESP_Status returnVal = new ESP_Status();
		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID=?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusESP() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getStatusESP

	public static PET_Status getStatusPET(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusPET() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		PET_Status returnVal = new PET_Status();
		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID_N=? OR EQT_ID_P=?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			pstmt.setString(2, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusPET() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getStatusPET

	public static PEW_Status getStatusPEW(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusPEW() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		PEW_Status returnVal = new PEW_Status();
		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID_N=? OR EQT_ID_P=?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			pstmt.setString(2, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusPEW() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getStatusPEW

	public static PAV_Status getStatusPAV(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusPAV() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		PAV_Status returnVal = new PAV_Status();
		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID_N=? OR EQT_ID_P=?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			pstmt.setString(2, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusPAV() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getStatusPAV

	public static LSC_Status getStatusLSC(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusLSC() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LSC_Status returnVal = new LSC_Status();
		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID_N=? OR EQT_ID_P=?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			pstmt.setString(2, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusLSC() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getStatusLSC

	public static PNW_Status getStatusPNW(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusPNW() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		PNW_Status returnVal = new PNW_Status();
		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID_N=? OR EQT_ID_P=?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			pstmt.setString(2, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusPNW() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getStatusPNW

	public static CUP_Status getStatusCUP(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusCUP() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		CUP_Status returnVal = new CUP_Status();
		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID_N=? OR EQT_ID_P=?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			pstmt.setString(2, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusCUP() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getStatusCUP

	public static TIO_Status getStatusTIO(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusTIO() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		TIO_Status returnVal = new TIO_Status();
		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID=?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusTIO() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getStatusTIO

	public static BIO_Status getStatusBIO(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusBIO() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		BIO_Status returnVal = new BIO_Status();
		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID_N=? OR EQT_ID_P=?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			pstmt.setString(2, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusBIO() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getStatusBIO

	public static NIO_Status getStatusNIO(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusNIO() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		NIO_Status returnVal = new NIO_Status();
		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID_N=? OR EQT_ID_P=?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			pstmt.setString(2, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusNIO() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getStatusNIO

	public static PCC_Status getStatusPCC(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusPCC() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		PCC_Status returnVal = new PCC_Status();
		String tableName = "gisdbo.GIS_SYS_HEALTH_CONN";

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select STATUS from " + tableName + " where CONN_ID=?";

			String[] temp = equipID.substring(2, equipID.length()).split("_");
			String sysHealthId = temp[0] + temp[1] + "_ope";

			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, sysHealthId);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				int value = rs.getInt("STATUS");
				if (value == 0) {
					value = 2;
				} else {
					value = 0;
				}
				log.debug("sysHealthId=" + sysHealthId + ", value=" + value);
				returnVal.stat = "" + value;
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}

			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusPCC() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getStatusPCC

	public static ILF_Status getStatusILF(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusILF() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		ILF_Status returnVal = new ILF_Status();
		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID=?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusILF() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getStatusILF

	public static CAS_Status getStatusCAS(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusCAS() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		CAS_Status returnVal = new CAS_Status();
		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID=?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusCAS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getStatusCAS

	public static EPI_Status getStatusEPI(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusEPI() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		EPI_Status returnVal = new EPI_Status();
		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID=?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusEPI() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getStatusEPI

	public static FCT_Status getStatusFCT(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusFCT() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		FCT_Status returnVal = new FCT_Status();
		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID=?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusFCT() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getStatusFCT

	public static EMAS_VMS_Detail getStatusEMASFullGraphic(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusEMASFullGraphic() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		EMAS_VMS_Detail returnVal = new EMAS_VMS_Detail();
		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID=?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.status = rs.getShort("status");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.status + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusEMASFullGraphic() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	}

	public static MTT_Status getStatusMTT(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusMTT() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		MTT_Status returnVal = new MTT_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusMTT() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusMTT

	public static ATT_Status getStatusATT(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusATT() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		ATT_Status returnVal = new ATT_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusATT() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusATT

	public static HBC_Status getStatusHBC(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusHBC() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		HBC_Status returnVal = new HBC_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusHBC() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusHBC

	public static HBD_Status getStatusHBD(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusHBD() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		HBD_Status returnVal = new HBD_Status();

		String tableName = EquipmentClassifier.getTableName(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select status from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.stat = GlobalVars.ChangeNull(rs.getString("status"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.stat + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusHBD() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusHBD

	public static int setTaggingMode(String equipID, short taggingMode) throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		int returnVal = 0;

		log.debug("DB_Equipment.setTaggingMode() START");
		try {
			conn = DB_Connection.getOperationConnection();
			String query = "";
			String tableName = EquipmentClassifier.getTableName(equipID);
			if (tableName.equals("")) {
				throw new SQLException("Unable to find ZoneID from EquipID:" + equipID);
			}
			query = "select TAGGING from " + tableName + " where EQT_ID = ?";
			query = "update " + tableName + " set TAGGING = ? where EQT_ID = ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setShort(1, taggingMode);
			pstmt.setString(2, equipID);
			returnVal = pstmt.executeUpdate();
			log.debug("DB_Equipment.setTaggingMode() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end setTaggingMode

	// Obsoleted CO_Get_TaggingMode
	// public static int getTaggingMode(String equipID) throws SQLException{
	// PreparedStatement pstmt = null;
	// ResultSet rs = null;
	// Connection conn = null;
	// int returnVal = -1;
	//
	// log.debug("DB_Equipment.getTaggingMode() START");
	// try {
	// conn = DB_Connection.getOperationConnection();
	// String query = "";
	// String tableName = EquipmentClassifier.getTableName(equipID);
	// if (tableName.equals("")) {
	// throw new SQLException("Unable to find ZoneID from EquipID:" + equipID);
	// }
	// query = "select TAGGING from " + tableName + " where EQT_ID = ?";
	// pstmt = conn.prepareStatement(query);
	// pstmt.setString(1, equipID);
	// rs = pstmt.executeQuery();
	// if (rs.next()) { // if record found
	// returnVal = rs.getInt("TAGGING");
	// if (rs.wasNull()) {
	// throw new SQLException("No tagging entry from TABLE:" + tableName +
	// " for equipID:" + equipID);
	// }
	// }
	// else {
	// throw new SQLException("Equipment - [" + equipID +
	// "] not found in database table [" + tableName +
	// "].");
	// }
	// log.debug("DB_Equipment.getTaggingMode() END");
	// }
	// catch (SQLException e) {
	// throw e;
	// }
	// finally {
	// DB_Connection.close(rs);
	// DB_Connection.close(pstmt);
	// DB_Connection.closeOpe(conn);
	// }
	// return returnVal;
	// } // end getTaggingMode

	public static int getZoneFromNode(int nodeID) throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		int returnVal;

		log.debug("DB_Equipment.getZoneFromNode() START");

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select ZONE_ID " + "from GISDBO.GIS_INTERSECTION " + "where NODE_ID = ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, nodeID);
			rs = pstmt.executeQuery();
			returnVal = -1;
			if (rs.next()) {
				returnVal = rs.getByte("ZONE_ID");
			} else {
				throw new SQLException(
						"Node - [" + nodeID + "] not found in database table [GISDBO.GIS_INTERSECTION].");
			}
			log.debug("DB_Equipment.getZoneFromNode() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getZoneFromNode()

	public static int getZoneFromEquip(String equipID) throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		int returnVal = -1;
		boolean tunnel = false;

		log.debug("DB_Equipment.getZoneFromNode() START");

		if (equipID.toUpperCase().startsWith("AX")) {
			tunnel = true;
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "";
			if (tunnel) {
				// if equip is from tunnel, return zone_id as 0
				returnVal = 0;
			} else { // if not in tunnel
				String tableName = EquipmentClassifier.getTableName(equipID);
				if (tableName.equals("")) {
					throw new SQLException("Equipment [" + equipID + "] not recognisable.");
				}
				query = "select ZONE_ID from " + tableName + " where EQT_ID = ?";
				pstmt = conn.prepareStatement(query);
				pstmt.setString(1, equipID);
				rs = pstmt.executeQuery();
				if (rs.next()) { // if record found
					returnVal = rs.getInt("ZONE_ID");
					if (rs.wasNull()) {
						throw new SQLException(
								"Zone ID has a null value in TABLE:" + tableName + " for equipID:" + equipID);
					}
				} else {
					throw new SQLException(
							"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
				}
			} // end else if not in tunnel

			log.debug("DB_Equipment.getZoneFromNode() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getZoneFromEquip

	public static ZoneStruct[] getConfigZone() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<ZoneStruct> vtr = new LinkedList<ZoneStruct>();
		ZoneStruct[] returnStruct = null;

		log.debug("DB_Equipment.getConfigZone() START");

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select ZONE_ID, ZONE_DESC " + "from DBO.ZONE";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			byte zoneID;
			String zoneDesc;
			while (rs.next()) {
				zoneID = rs.getByte("ZONE_ID");
				zoneDesc = GlobalVars.ChangeNull(rs.getString("ZONE_DESC"));
				ZoneStruct config = new ZoneStruct(zoneID, zoneDesc);
				vtr.add(config);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new ZoneStruct[0]);
			} else {
				returnStruct = new ZoneStruct[0];
			}
			log.debug("DB_Equipment.getConfigZone() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigZone()

	public static GlideSaDetMappingStruct[] getConfigSaDetMapping() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<GlideSaDetMappingStruct> vtr = new LinkedList<GlideSaDetMappingStruct>();
		GlideSaDetMappingStruct[] returnStruct = null;

		log.debug("DB_Equipment.getConfigSaDetMapping() START");

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select REGION_NAME, SA_NO, SITE_ID, DET_ID,LINK_ID " + "from DBO.SASI_DET_MAPPING";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			int siteID, linkID;
			short saNo, detID;
			String regName;
			while (rs.next()) {
				regName = GlobalVars.ChangeNull(rs.getString("REGION_NAME"));
				saNo = rs.getShort("SA_NO");
				detID = rs.getShort("DET_ID");
				siteID = rs.getInt("SITE_ID");
				linkID = rs.getInt("LINK_ID");

				GlideSaDetMappingStruct config = new GlideSaDetMappingStruct(regName, siteID, detID, saNo, linkID);
				vtr.add(config);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new GlideSaDetMappingStruct[0]);
			} else {
				returnStruct = new GlideSaDetMappingStruct[0];
			}
			log.debug("DB_Equipment.getConfigSaDetMapping() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigSaDetMapping()

	public static int getConfigGlideDetLinkMapping(int siteID, short detID) throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		int returnVal;

		log.debug("DB_Equipment.getConfigGlideDetLinkMapping() START");

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select B.link_ID from DBO.GLIDE_ARM_DET A, " + "DBO.GLIDE_ARM_LINK B where "
					+ "A.SITE_ID = ? and A.DET_ID = ? and " + "(A.SITE_ID = B.SITE_ID and A.ARM_ID = B.ARM_ID)";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, siteID);
			pstmt.setShort(2, detID);
			rs = pstmt.executeQuery();
			returnVal = -1;
			if (rs.next()) {
				returnVal = rs.getInt("link_ID");
			} else {
				throw new SQLException("Unable to find LinkID from siteID[" + siteID + "] & detID[" + detID + "].");
			}
			log.debug("DB_Equipment.getConfigGlideDetLinkMapping() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getConfigGlideDetLinkMapping()

	public static EmasEqtLinkMappingStruct[] getConfigEMASEqtMap() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<EmasEqtLinkMappingStruct> vtr = new LinkedList<EmasEqtLinkMappingStruct>();
		EmasEqtLinkMappingStruct[] returnStruct = null;

		log.debug("DB_Equipment.getConfigEMASEqtMap() START");

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select EQUIP_ID, LINK_ID " + "from DBO.EMAS_EQUIP_MAPPING";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			int linkID;
			String equipID;
			while (rs.next()) {
				equipID = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				linkID = rs.getInt("LINK_ID");
				EmasEqtLinkMappingStruct config = new EmasEqtLinkMappingStruct(equipID, linkID);
				vtr.add(config);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new EmasEqtLinkMappingStruct[0]);
			} else {
				returnStruct = new EmasEqtLinkMappingStruct[0];
			}
			log.debug("DB_Equipment.getConfigEMASEqtMap() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigEMASEqtMap()

	public static EaEqtLinkMappingStruct[] getConfigEAEqtMap() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		List<EaEqtLinkMappingStruct> vtr = new LinkedList<EaEqtLinkMappingStruct>();
		EaEqtLinkMappingStruct[] returnStruct = null;

		log.debug("DB_Equipment.getConfigEAEqtMap() START");

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select EQUIP_ID, LINK_ID " + "from DBO.EAC_EQUIP_MAPPING";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			int linkID;
			String equipID;
			while (rs.next()) {
				equipID = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				linkID = rs.getInt("LINK_ID");
				EaEqtLinkMappingStruct config = new EaEqtLinkMappingStruct(equipID, linkID);
				vtr.add(config);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new EaEqtLinkMappingStruct[0]);
			} else {
				returnStruct = new EaEqtLinkMappingStruct[0];
			}
			log.debug("DB_Equipment.getConfigEAEqtMap() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigEAEqtMap()

	public static GlideSiteStruct[] getConfigGlideSite() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<GlideSiteStruct> vtr = new LinkedList<GlideSiteStruct>();
		GlideSiteStruct[] returnStruct = null;

		log.debug("DB_Equipment.getConfigGlideSite() START");

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select A.NODE_ID, A.SITE_ID, A.CTRLBOX_ID, B.ZONE_ID "
					+ "from GISDBO.GIS_GLIDE_SITE A, GISDBO.GIS_INTERSECTION B where " + "(A.NODE_ID = B.NODE_ID)";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			int nodeID, siteID, ctrlBoxID;
			byte zoneID;
			while (rs.next()) {
				nodeID = rs.getInt("NODE_ID");
				siteID = rs.getInt("SITE_ID");
				ctrlBoxID = rs.getInt("CTRLBOX_ID");
				zoneID = rs.getByte("ZONE_ID");
				GlideSiteStruct glideSite = new GlideSiteStruct(nodeID, siteID, ctrlBoxID, zoneID);
				vtr.add(glideSite);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new GlideSiteStruct[0]);
			} else {
				returnStruct = new GlideSiteStruct[0];
			}
			log.debug("DB_Equipment.getConfigGlideSite() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigGlideSite()

	public static RegionStruct[] getConfigGlideRegion() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<RegionStruct> vtr = new LinkedList<RegionStruct>();
		RegionStruct[] returnStruct = null;

		log.debug("DB_Equipment.getConfigGlideRegion() START");
		try {
			conn = DB_Connection.getOperationConnection();
			String query = "SELECT SITE_ID, SS_NO, REGION_NAME " + "from DBO.REGION order by REGION_NAME, Site_ID";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			int siteID;
			short ssNo;
			String name;
			while (rs.next()) {
				siteID = rs.getShort("SITE_ID");
				ssNo = rs.getShort("SS_NO");
				name = GlobalVars.ChangeNull(rs.getString("REGION_NAME"));
				RegionStruct config = new RegionStruct(siteID, ssNo, name);
				vtr.add(config);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new RegionStruct[0]);
			} else {
				returnStruct = new RegionStruct[0];
			}
			log.debug("DB_Equipment.getConfigGlideRegion() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigGlideRegion

	public static EWayConfigStruct[] getConfigEway() throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LinkedList<EWayConfigStruct> vtr = new LinkedList<EWayConfigStruct>();
		EWayConfigStruct[] returnStruct = null;

		log.debug("DB_Equipment.getConfigEway() START");

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select EWAY_CODE, EWAY_LAB, EWAY_SRP,"
					+ " EWAY_ERP, EWAY_DUP, EWAY_DDO, EWAY_IST, EWAY_NAME " + "from DBO.EWAY_CONFIG";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			short code, ist;
			float srp, erp;
			String lab, dup, ddo, name;
			while (rs.next()) {
				code = rs.getShort("EWAY_CODE");
				lab = GlobalVars.ChangeNull(rs.getString("EWAY_LAB"));
				srp = rs.getFloat("EWAY_SRP");
				erp = rs.getFloat("EWAY_ERP");
				dup = GlobalVars.ChangeNull(rs.getString("EWAY_DUP"));
				ddo = GlobalVars.ChangeNull(rs.getString("EWAY_DDO"));
				ist = rs.getShort("EWAY_IST");
				name = GlobalVars.ChangeNull(rs.getString("EWAY_NAME"));
				EWayConfigStruct config = new EWayConfigStruct(code, lab, srp, erp, dup, ddo, ist, name);
				vtr.add(config);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new EWayConfigStruct[0]);
			} else {
				returnStruct = new EWayConfigStruct[0];
			}
			log.debug("DB_Equipment.getConfigEway() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getConfigEway()

	public static TrafficAlertCamInfo getCameraInfoForSOS(Traffic_Alert_EMAS_Item alertItem)
			throws SQLException, Exception {
		log.debug("DB_Equipment.getCameraInfoForSOS(" + alertItem.getID() + ") START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		TrafficAlertCamInfo returnVal = new TrafficAlertCamInfo();

		try {
			conn = DB_Connection.getOperationConnection();
			// get direction
			String directionQuery = "select DIR from GISDBO.GIS_SOS_ATTR where EQT_ID = ?";
			pstmt = conn.prepareStatement(directionQuery);
			String equipID = alertItem.getAlertLocationID(); // EquipID
			if (equipID == "") {
				throw new Exception("There is no equipment associated with AlertID [" + alertItem.getID() + "]");
			} else {
				log.debug("SQL[" + directionQuery + "] equipID[" + equipID + "]");
			}
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			int dir = 0;
			if (rs.next()) {
				dir = rs.getInt("DIR"); // can be 1 or 2
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);

			// Get Camera ID and Preset ID
			String query = "";
			if (dir == 2) {
				query = "select B.CAM_ID, B.PRESET_ID from " + "GISDBO.GIS_SOS_ATTR A, DBO.EWAY_PTZ_VIEWING_CONFIG B "
						+ " where A.EQT_ID = ?  and ( A.EWAY_CODE = B.EWAY_CODE " + "and A.DIR = B.EWAY_DIR and "
						+ "A.DST_KM >= B.END_KM and A.DST_KM <= B.START_KM )";
			} else if (dir == 1) {
				query = "select B.CAM_ID, B.PRESET_ID from " + "GISDBO.GIS_SOS_ATTR A, DBO.EWAY_PTZ_VIEWING_CONFIG B "
						+ " where A.EQT_ID = ?  and ( A.EWAY_CODE = B.EWAY_CODE " + "and A.DIR = B.EWAY_DIR and "
						+ "A.DST_KM >= B.START_KM and A.DST_KM <= B.END_KM )";
			} else {
				throw new Exception("Unable to get DIR from equipID[" + equipID + "] associated with AlertID["
						+ alertItem.getID() + "]");
			}
			pstmt = conn.prepareStatement(query);
			if (equipID == "") {
				throw new SQLException("Unable to get equipID from alert [" + alertItem.getID() + "]");
			} else {
				log.debug("SQL[" + query + "] EquipID[" + equipID + "]");
			}
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			String camID;
			short presetID;
			if (rs.next()) {
				camID = GlobalVars.ChangeNull(rs.getString("CAM_ID"));
				presetID = rs.getShort("PRESET_ID");
				returnVal.setCameraID(camID);
				returnVal.setPresetID(presetID);
			} else {
				throw new Exception("Unable to get a Camera within range from equipID[" + equipID
						+ "] associated with alert [" + alertItem.getID() + "]");
			}
			log.debug("DB_Equipment.getCameraInfoForSOS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getCameraInfoForSOS()

	public static TrafficAlertCamInfo getCameraInfoForDET(Traffic_Alert_EMAS_Item alertItem)
			throws SQLException, Exception {
		log.debug("DB_Equipment.getCameraInfoForDET(" + alertItem.getID() + ") START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		TrafficAlertCamInfo returnVal = new TrafficAlertCamInfo();

		try {
			conn = DB_Connection.getOperationConnection();
			// get direction
			String directionQuery = "select DIR from GISDBO.GIS_FELS_TRAFFIC_ATTR where EQT_ID = ?";
			pstmt = conn.prepareStatement(directionQuery);
			String equipID = alertItem.getAlertLocationID(); // EquipID
			if (equipID == "") {
				throw new Exception("There is no equipment associated with AlertID [" + alertItem.getID() + "]");
			} else {
				log.debug("SQL[" + directionQuery + "] equipID[" + equipID + "]");
			}
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			int dir = 0;
			if (rs.next()) {
				dir = rs.getInt("DIR"); // can be 1 or 2
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);

			// Get Camera ID and Preset ID
			String query = "";
			if (dir == 2) { // km runs from large to small
				query = "select B.CAM_ID, B.PRESET_ID from "
						+ "GISDBO.GIS_FELS_TRAFFIC_ATTR A, DBO.EWAY_PTZ_VIEWING_CONFIG B "
						+ " where A.EQT_ID = ?  and ( A.EWAY_CODE = B.EWAY_CODE " + "and A.DIR = B.EWAY_DIR and "
						+ "A.DST_KM >= B.END_KM and A.DST_KM <= B.START_KM )";
			} else if (dir == 1) { // km runs from small to large
				query = "select B.CAM_ID, B.PRESET_ID from "
						+ "GISDBO.GIS_FELS_TRAFFIC_ATTR A, DBO.EWAY_PTZ_VIEWING_CONFIG B "
						+ " where A.EQT_ID = ?  and ( A.EWAY_CODE = B.EWAY_CODE " + "and A.DIR = B.EWAY_DIR and "
						+ "A.DST_KM >= B.START_KM and A.DST_KM <= B.END_KM )";
			} else {
				throw new Exception("Unable to get DIR from equipID[" + equipID + "] associated with AlertID["
						+ alertItem.getID() + "]");
			}
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			String camID;
			short presetID;
			if (rs.next()) {
				camID = GlobalVars.ChangeNull(rs.getString("CAM_ID"));
				presetID = rs.getShort("PRESET_ID");
				returnVal.setCameraID(camID);
				returnVal.setPresetID(presetID);
			} else {
				throw new Exception("Unable to get a Camera within range from equipID[" + equipID
						+ "] associated with alert [" + alertItem.getID() + "]");
			}
			log.debug("DB_Equipment.getCameraInfoForDET() END");
		} catch (SQLException sqle) {
			throw sqle;
		} catch (Exception e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getCameraInfoForDET()

	public static TrafficAlertCamInfo getCameraInfoForDET(Traffic_Alert_ST_Item alertItem)
			throws SQLException, Exception {
		log.debug("DB_Equipment.getCameraInfoForDET(" + alertItem.getID() + ") START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		TrafficAlertCamInfo returnVal = new TrafficAlertCamInfo();

		try {
			conn = DB_Connection.getOperationConnection();
			// get direction
			String directionQuery = "select DIR from GISDBO.GIS_ST_TUN_CAMERA where EQT_ID = ?";
			pstmt = conn.prepareStatement(directionQuery);
			String equipID = alertItem.getAlertLocationID(); // EquipID
			if (equipID == "") {
				throw new Exception("There is no equipment associated with AlertID [" + alertItem.getID() + "]");
			} else {
				log.debug("SQL[" + directionQuery + "] equipID[" + equipID + "]");
			}
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			int dir = 0;
			if (rs.next()) {
				dir = rs.getInt("DIR"); // can be 1 or 2
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);

			// Get Camera ID and Preset ID
			String query = "";
			if (dir == 2) { // km runs from large to small
				query = "select B.CAM_ID, B.PRESET_ID from "
						+ "GISDBO.GIS_ST_TUN_CAMERA A, DBO.EWAY_PTZ_VIEWING_CONFIG B "
						+ " where A.EQT_ID = ?  and ( A.EWAY_CODE = B.EWAY_CODE " + "and A.DIR = B.EWAY_DIR and "
						+ "A.DST_METER >= B.END_KM * 1000 and A.DST_METER <= B.START_KM * 1000 )";
			} else if (dir == 1) { // km runs from small to large
				query = "select B.CAM_ID, B.PRESET_ID from "
						+ "GISDBO.GIS_ST_TUN_CAMERA A, DBO.EWAY_PTZ_VIEWING_CONFIG B "
						+ " where A.EQT_ID = ?  and ( A.EWAY_CODE = B.EWAY_CODE " + "and A.DIR = B.EWAY_DIR and "
						+ "A.DST_METER >= B.START_KM * 1000 and A.DST_METER <= B.END_KM * 1000 )";
			} else {
				throw new Exception("Unable to get DIR from equipID[" + equipID + "] associated with AlertID["
						+ alertItem.getID() + "]");
			}
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			String camID;
			short presetID;
			if (rs.next()) {
				camID = GlobalVars.ChangeNull(rs.getString("CAM_ID"));
				presetID = rs.getShort("PRESET_ID");
				returnVal.setCameraID(camID);
				returnVal.setPresetID(presetID);
			} else {
				throw new Exception("Unable to get a Camera within range from equipID[" + equipID
						+ "] associated with alert [" + alertItem.getID() + "]");
			}
			log.debug("DB_Equipment.getCameraInfoForDET() END");
		} catch (SQLException sqle) {
			throw sqle;
		} catch (Exception e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getCameraInfoForDET()

	public static TrafficAlertCamInfo getCameraInfoForSOS(Traffic_Alert_ST_Item alertItem)
			throws SQLException, Exception {
		log.debug("DB_Equipment.getCameraInfoForSOS(" + alertItem.getID() + ") START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		TrafficAlertCamInfo returnVal = new TrafficAlertCamInfo();

		try {
			conn = DB_Connection.getOperationConnection();
			// get direction
			String directionQuery = "select DIR from GISDBO.GIS_ST_TUN_PHONE where EQT_ID = ?";
			pstmt = conn.prepareStatement(directionQuery);
			String equipID = alertItem.getAlertLocationID(); // EquipID
			if (equipID == "") {
				throw new Exception("There is no equipment associated with AlertID [" + alertItem.getID() + "]");
			} else {
				log.debug("SQL[" + directionQuery + "] equipID[" + equipID + "]");
			}
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			int dir = 0;
			if (rs.next()) {
				dir = rs.getInt("DIR"); // can be 1 or 2
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);

			// Get Camera ID and Preset ID
			String query = "";
			if (dir == 2) {
				query = "select B.CAM_ID, B.PRESET_ID from "
						+ "GISDBO.GIS_ST_TUN_PHONE A, DBO.EWAY_PTZ_VIEWING_CONFIG B "
						+ " where A.EQT_ID = ?  and ( A.EWAY_CODE = B.EWAY_CODE " + "and A.DIR = B.EWAY_DIR and "
						+ "A.DST_METER >= B.END_KM * 1000 and A.DST_METER <= B.START_KM * 1000 )";
			} else if (dir == 1) {
				query = "select B.CAM_ID, B.PRESET_ID from "
						+ "GISDBO.GIS_ST_TUN_PHONE A, DBO.EWAY_PTZ_VIEWING_CONFIG B "
						+ " where A.EQT_ID = ?  and ( A.EWAY_CODE = B.EWAY_CODE " + "and A.DIR = B.EWAY_DIR and "
						+ "A.DST_METER >= B.START_KM * 1000 and A.DST_METER <= B.END_KM * 1000 )";
			} else {
				throw new Exception("Unable to get DIR from equipID[" + equipID + "] associated with AlertID["
						+ alertItem.getID() + "]");
			}
			pstmt = conn.prepareStatement(query);
			if (equipID == "") {
				throw new SQLException("Unable to get equipID from alert [" + alertItem.getID() + "]");
			} else {
				log.debug("SQL[" + query + "] EquipID[" + equipID + "]");
			}
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			String camID;
			short presetID;
			if (rs.next()) {
				camID = GlobalVars.ChangeNull(rs.getString("CAM_ID"));
				presetID = rs.getShort("PRESET_ID");
				returnVal.setCameraID(camID);
				returnVal.setPresetID(presetID);
			} else {
				throw new Exception("Unable to get a Camera within range from equipID[" + equipID
						+ "] associated with alert [" + alertItem.getID() + "]");
			}
			log.debug("DB_Equipment.getCameraInfoForSOS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getCameraInfoForSOS()

	public static TrafficAlertCamInfo getCameraInfoForUCD(Traffic_Alert_GLIDE_Item alertItem)
			throws SQLException, Exception {
		log.debug("DB_Equipment.getCameraInfoForUCD(" + alertItem.getID() + ") START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		TrafficAlertCamInfo returnVal = new TrafficAlertCamInfo();

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select CAM_ID, PRESET_ID from " + "DBO.JUNC_PTZ_VIEWING_CONFIG " + " where LINK_ID = ? ";
			pstmt = conn.prepareStatement(query);
			String linkID = alertItem.getAlertLocationID();
			if (linkID == "") {
				throw new Exception("There is no linkID associated with alert [" + alertItem.getID() + "]");
			} else {
				log.debug("SQL[" + query + "] linkID[" + linkID + "]");
			}
			pstmt.setString(1, linkID);
			rs = pstmt.executeQuery();
			String camID;
			short presetID;
			if (rs.next()) {
				camID = GlobalVars.ChangeNull(rs.getString("CAM_ID"));
				presetID = rs.getShort("PRESET_ID");
				returnVal.setCameraID(camID);
				returnVal.setPresetID(presetID);
			} else {
				throw new Exception("There is no Camera associated with alert [" + alertItem.getID() + "]");
			}
			log.debug("DB_Equipment.getCameraInfoForUCD() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getCameraInfoForUCD()

	public static TrafficAlertCamInfo getCameraInfoForAIDEway(Traffic_Alert_DEM_Item alertItem)
			throws SQLException, Exception {
		log.debug("DB_Equipment.getCameraInfoForAIDEway(" + alertItem.getID() + ") START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		TrafficAlertCamInfo returnVal = new TrafficAlertCamInfo();
		String camID = "";
		short presetID = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			String segmentID = alertItem.getAlertLocationID(); // EquipID

			// Get Camera ID and Preset ID

			String query = "select C.CAM_ID, C.PRESET_ID from DBO.AID_SEGMENT A, "
					+ "DBO.EWAY_CONFIG B, DBO.EWAY_PTZ_VIEWING_CONFIG C where " + "SEGMENT_ID = ? and "
					+ "(A.DIR = C.EWAY_DIR and A.E_NODE_KM >= C.START_KM and "
					+ " A.E_NODE_KM <= C.END_KM) and (A.ROAD_NAME = B.EWAY_NAME) and " + "(B.EWAY_CODE = C.EWAY_CODE)";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, segmentID);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				camID = GlobalVars.ChangeNull(rs.getString("CAM_ID"));
				presetID = rs.getShort("PRESET_ID");
			} else {
				throw new Exception("No camera found for alert [" + alertItem.getID() + "]");
			}
			returnVal.setCameraID(camID);
			returnVal.setPresetID(presetID);

			log.debug("DB_Equipment.getCameraInfoForAIDEway() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getCameraInfoForAIDEway()

	public static TrafficAlertCamInfo getCameraInfoForAIDArterial(Traffic_Alert_DEM_Item alertItem)
			throws SQLException, Exception {
		log.debug("DB_Equipment.getCameraInfoForAIDArterial(" + alertItem.getID() + ") START");
		PreparedStatement pstmt1 = null;
		ResultSet rs1 = null;
		PreparedStatement pstmt2 = null;
		ResultSet rs2 = null;

		Connection conn = null;
		TrafficAlertCamInfo returnVal = new TrafficAlertCamInfo();
		String query = "";
		String camID = "";
		short presetID = 0;
		int[] linkList;
		try {
			conn = DB_Connection.getOperationConnection();

			// 1) Get the link IDs
			query = "select AID_LINK from DBO.AID_SEGMENT where " + "SEGMENT_ID = ? ";
			pstmt1 = conn.prepareStatement(query);
			String segmentID = alertItem.getAlertLocationID();
			if (segmentID == "") {
				throw new Exception("There is no segment ID associated with alertID [" + alertItem.getID() + "]");
			} else {
				log.debug("SQL[" + query + "] segmentID[" + segmentID + "]");
			}
			pstmt1.setString(1, segmentID);
			rs1 = pstmt1.executeQuery();
			// ARRAY linkARRAY;
			Array linkARRAY;
			if (rs1.next()) {
				// linkARRAY = ( (OracleResultSet) rs).getARRAY("AID_LINK");
				linkARRAY = rs1.getArray("AID_LINK");
				if (linkARRAY != null) {
					Object[] objList = (Object[]) linkARRAY.getArray();
					linkList = new int[objList.length];
					for (int i = 0; i < objList.length; i++) {
						linkList[i] = Integer.parseInt(objList[i].toString());
					}
				} else {
					throw new Exception("There is no Links for segmentID [" + alertItem.getID()
							+ "] associated with alert [" + alertItem.getID() + "]");
				}
			} else {
				throw new Exception("No entry found in SEGMENT_ID for segmentID [" + alertItem.getID()
						+ "] associated with alert [" + alertItem.getID() + "]");
			}

			// 2) get one Cam & preset ID
			query = "select CAM_ID, PRESET_ID from DBO.JUNC_PTZ_VIEWING_CONFIG " + "where LINK_ID = ?";
			pstmt2 = conn.prepareStatement(query);
			int listCounter = 0;
			boolean found = false;
			while (!found) {
				pstmt2.setInt(1, linkList[listCounter]);
				rs2 = pstmt2.executeQuery();
				if (rs2.next()) {
					camID = rs2.getString("CAM_ID");
					presetID = rs2.getShort("PRESET_ID");
					found = true;
				}
				listCounter++;
				if (listCounter >= linkList.length) {
					throw new Exception("No Camera found for linkIDs.");
				}
			} // end while
			returnVal.setCameraID(camID);
			returnVal.setPresetID(presetID);

			log.debug("DB_Equipment.getCameraInfoForAIDArterial() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs1);
			DB_Connection.close(pstmt1);
			DB_Connection.close(rs2);
			DB_Connection.close(pstmt2);

			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getCameraInfoForAIDArterial()

	public static VideoMonitorInfoStruct[] getVideoMonitorList() throws SQLException {
		log.debug("DB_Equipment.getVideoMonitorList() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		VideoMonitorInfoStruct[] returnStruct = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement("select EQT_ID, NAME, LOC_DESC from GISDBO.GIS_MON_ATTR");
			rs = pstmt.executeQuery();
			Vector<VideoMonitorInfoStruct> vtr = new Vector<VideoMonitorInfoStruct>();
			String equipID, equipName, locDesc;
			// obtain values from Database
			while (rs.next()) {
				equipID = GlobalVars.ChangeNull(rs.getString("EQT_ID"));
				equipName = GlobalVars.ChangeNull(rs.getString("NAME"));
				locDesc = GlobalVars.ChangeNull(rs.getString("LOC_DESC"));
				VideoMonitorInfoStruct videoInfo = new VideoMonitorInfoStruct(equipID, equipName, locDesc);
				vtr.add(videoInfo);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new VideoMonitorInfoStruct[0]);
			} else {
				returnStruct = new VideoMonitorInfoStruct[0];
			}
			log.debug("DB_Equipment.getVideoMonitorList() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getVideoMonitorList()

	// getEqtInfo to get equipment name and tagging status of ONE equipment
	// id--Added Mar. 03, 2004, Chen Gang
	public static EMASEqtInfoStruct getEqtInfo(String eqt_id, String tableName) throws SQLException {
		String classID = EquipmentClassifier.getClassID(eqt_id);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;

		// special handling for TTD - set classID to EQT_TYPE_TTD for comparison
		// in SQL
		if ((classID.equals(EquipmentClassifier.EQT_TYPE_TTD_EWAY))
				|| (classID.equals(EquipmentClassifier.EQT_TYPE_TTD_TUN))) {
			classID = EquipmentClassifier.EQT_TYPE_TTD;
		}

		// set the SQL query statement
		try {
			conn = DB_Connection.getOperationConnection();
			String query = "";
			String category = EquipmentClassifier.getClassCategory(classID, GlobalVars.ITS_EMAS);

			if (EquipmentClassifier.EQT_CATEGORY_ROAD.equals(category)) {
				query = "select EQT_ID, NAME, DIR, EWAY_CODE, DST_KM,ZONE_ID from " + tableName + " where EQT_ID=?";
			} else {
				query = "select EQT_ID, NAME from " + tableName + " where EQT_ID=?";
			}

			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, eqt_id);
			rs = pstmt.executeQuery();

			// obtain values from Database
			if (rs.next()) {
				EMASEqtInfoStruct ret = new EMASEqtInfoStruct();
				ret.EQT_ID = GlobalVars.ChangeNull(rs.getString("EQT_ID"));
				ret.EQT_NAME = GlobalVars.ChangeNull(rs.getString("NAME"));

				if (EquipmentClassifier.EQT_CATEGORY_PMCS.equals(category)) {
					ret.DIR = -1;
					ret.EWAY_CODE = 0; // 0 for tunnel
					ret.KM_MARK = -1.0F;

				} else if (EquipmentClassifier.EQT_CATEGORY_ROAD.equals(category)) {
					ret.DIR = rs.getByte("DIR");
					ret.EWAY_CODE = rs.getByte("EWAY_CODE");
					ret.KM_MARK = rs.getFloat("DST_KM");
					ret.ZONE_ID = rs.getByte("ZONE_ID");

				} else {
					ret.DIR = -1;
					ret.EWAY_CODE = -1;
					ret.KM_MARK = -1.0F;
				}
				ret.Tagging = TaggingHandling.getTag(eqt_id).tagging;
				ret.comments = TaggingHandling.getTag(eqt_id).comments;
				return ret;
			} else {
				return null;
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static EAEqtInfoStruct[] getEAEqtList(String classID) throws SQLException {

		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		EAEqtInfoStruct[] returnStruct = null;

		String eqpt_code, eqpt_typ, eqpt_desc, loc_code, loc_desc, disable, site, failure_class;
		short eac_code = 0;
		String road_name = "";
		float km_mark = 0f;

		try {

			conn = DB_Connection.getOperationConnection();
			log.info("DB_Equipment.getEAEqtList(" + classID + ") START");

			String query = "";

			if (classID.length() > 0) {
				query = "select e.EQPT_CODE, e.EQPT_TYP, e.EQUIPMENT_DESCRIPTION, e.LOCATION_CODE, "
						+ "e.LOCATION_DESCRIPTION,e.DISABLE, e.SITE,e.FAILURE_CLASS, "
						+ "v.EAC_CODE, v.DST_KM, c.ROADNAME " + "from EAC_EQUIPMENT e "
						+ "LEFT JOIN GISDBO.GIS_EA_VMS v ON e.EQPT_CODE = v.EQT_ID "
						+ "LEFT JOIN VMS_LINK_MAPPING m ON   e.EQPT_CODE = m.EQUIP_ID "
						+ "LEFT JOIN GISDBO.GIS_CARRIAGEWAY c ON m.LINK_ID = c.LINK_ID " + "where "
						+ "UPPER(EQPT_TYP) like '%" + classID.toUpperCase() + "%'";
			} else {
				query = "select e.EQPT_CODE, e.EQPT_TYP, e.EQUIPMENT_DESCRIPTION, e.LOCATION_CODE, "
						+ "e.LOCATION_DESCRIPTION,e.DISABLE, e.SITE,e.FAILURE_CLASS, "
						+ "v.EAC_CODE, v.DST_KM, c.ROADNAME " + "from EAC_EQUIPMENT e "
						+ "LEFT JOIN GISDBO.GIS_EA_VMS v ON e.EQPT_CODE = v.EQT_ID "
						+ "LEFT JOIN VMS_LINK_MAPPING m ON   e.EQPT_CODE = m.EQUIP_ID "
						+ "LEFT JOIN GISDBO.GIS_CARRIAGEWAY c ON m.LINK_ID = c.LINK_ID ";
			}

			log.debug("  SQL:[" + query + "]");
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			Vector<EAEqtInfoStruct> vtr = new Vector<EAEqtInfoStruct>();

			// obtain values from Database
			while (rs.next()) {
				eqpt_code = GlobalVars.ChangeNull(rs.getString("EQPT_CODE"));
				eqpt_typ = GlobalVars.ChangeNull(rs.getString("EQPT_TYP"));
				eqpt_desc = GlobalVars.ChangeNull(rs.getString("EQUIPMENT_DESCRIPTION"));
				loc_code = GlobalVars.ChangeNull(rs.getString("LOCATION_CODE"));
				loc_desc = GlobalVars.ChangeNull(rs.getString("LOCATION_DESCRIPTION"));
				disable = GlobalVars.ChangeNull(rs.getString("DISABLE"));
				site = GlobalVars.ChangeNull(rs.getString("SITE"));
				failure_class = GlobalVars.ChangeNull(rs.getString("FAILURE_CLASS"));

				eac_code = rs.getShort("EAC_CODE");
				km_mark = rs.getFloat("DST_KM");
				road_name = GlobalVars.ChangeNull(rs.getString("ROADNAME"));

				EAEqtInfoStruct eqptInfo = new EAEqtInfoStruct(eqpt_code, eqpt_typ, eqpt_desc, loc_code, loc_desc,
						disable, site, failure_class, TaggingHandling.getTag(eqpt_code).tagging, km_mark, eac_code,
						road_name);

				vtr.add(eqptInfo);
			}

			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new EAEqtInfoStruct[0]);
			} else {
				returnStruct = new EAEqtInfoStruct[0];
			}

			log.info("DB_Equipment.getEqtList(" + classID + ") END. Result = " + returnStruct.length);
		} catch (SQLException e) {
			log.error("DB_Equipment.getEAEqtList", e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getEqtList()

	public static PGSEqtInfoStruct[] getPGSEqtList(String classID) throws SQLException {

		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		PGSEqtInfoStruct[] returnStruct = null;

		String eqpt_code, eqpt_type, eqpt_desc;
		String loc_code, loc_desc, disable, site, failure_class, area_id;
		int link_id;

		try {
			log.debug("DB_Equipment.getPGSEqtList(" + classID + ") START");
			conn = DB_Connection.getOperationConnection();

			String query = "";

			if (classID.length() > 0) {

				query = "select EQPT_CODE, EQPT_TYP, EQUIPMENT_DESCRIPTION, LOCATION_CODE, LOCATION_DESCRIPTION,"
						+ "DISABLE, SITE, FAILURE_CLASS, AREA_ID, LINK_ID from PGS_EQUIPMENT"
						+ " where UPPER(EQPT_TYP) like '%" + classID.toUpperCase() + "%'";
			} else {
				query = "select EQPT_CODE, EQPT_TYP, EQUIPMENT_DESCRIPTION, LOCATION_CODE, LOCATION_DESCRIPTION,"
						+ "DISABLE, SITE, FAILURE_CLASS, AREA_ID, LINK_ID from PGS_EQUIPMENT";
			}

			log.debug("  SQL:[" + query + "]");
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			Vector<PGSEqtInfoStruct> vtr = new Vector<PGSEqtInfoStruct>();

			// obtain values from Database
			while (rs.next()) {
				eqpt_code = GlobalVars.ChangeNull(rs.getString("EQPT_CODE"));
				eqpt_type = GlobalVars.ChangeNull(rs.getString("EQPT_TYP"));
				eqpt_desc = GlobalVars.ChangeNull(rs.getString("EQUIPMENT_DESCRIPTION"));
				loc_code = GlobalVars.ChangeNull(rs.getString("LOCATION_CODE"));
				loc_desc = GlobalVars.ChangeNull(rs.getString("LOCATION_DESCRIPTION"));
				disable = GlobalVars.ChangeNull(rs.getString("DISABLE"));
				site = GlobalVars.ChangeNull(rs.getString("SITE"));
				failure_class = GlobalVars.ChangeNull(rs.getString("SITE"));
				area_id = GlobalVars.ChangeNull(rs.getString("AREA_ID"));
				link_id = rs.getInt("LINK_ID");

				PGSEqtInfoStruct eqptInfo = new PGSEqtInfoStruct(eqpt_code, eqpt_type, eqpt_desc,
						TaggingHandling.getTag(eqpt_code).tagging, loc_code, loc_desc, disable, site, failure_class,
						area_id, link_id);

				vtr.add(eqptInfo);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new PGSEqtInfoStruct[0]);
			} else {
				returnStruct = new PGSEqtInfoStruct[0];
			}

			log.debug("DB_Equipment.getPGSEqtList(" + classID + ") END. Result = " + returnStruct.toString());
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getEqtList()

	public static String ChangeNull(String value) {
		return value == null ? "" : value;
	}

	public static EMASEqtInfoStruct[] getEqtList(String classID) throws SQLException {
		log.debug("DB_Equipment.getEqtList(" + classID + ") START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		EMASEqtInfoStruct[] returnStruct = null;
		String tableName = EquipmentClassifier.getTableNameFromClassID(classID);

		// special handling for TTD - set classID to EQT_TYPE_TTD for comparison
		// in SQL
		if ((classID.equals(EquipmentClassifier.EQT_TYPE_TTD_EWAY))
				|| (classID.equals(EquipmentClassifier.EQT_TYPE_TTD_TUN))) {
			classID = EquipmentClassifier.EQT_TYPE_TTD;
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = null;
			String category = EquipmentClassifier.getClassCategory(classID, GlobalVars.ITS_EMAS);

			// set the SQL query statement
			if (EquipmentClassifier.EQT_CATEGORY_ROAD.equals(category)) {
				query = "select EQT_ID, NAME, DIR, EWAY_CODE, DST_KM,ZONE_ID from " + tableName
						+ " where UPPER(EQT_ID) like '%" + classID + "%'";
			} else if ("gisdbo.GIS_NMS_EQUIP".equalsIgnoreCase(tableName)) {
				query = "select EQT_ID_P AS EQT_ID, EQT_ID_N AS EQT_ID_2, NAME from " + tableName
						+ " where UPPER(EQT_ID_P) like '%" + classID + "%' OR UPPER(EQT_ID_N) like '%" + classID + "%'";
			} else {
				query = "select EQT_ID, NAME from " + tableName + " where UPPER(EQT_ID) like '%" + classID + "%'";
			}

			// log.debug(" SQL:[" + query + "]");
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			Vector<EMASEqtInfoStruct> vtr = new Vector<EMASEqtInfoStruct>();
			String equipID, equipName;
			byte zone_id = 0;
			byte dir, ewayCode;
			float kmMark;

			// obtain values from Database
			while (rs.next()) {
				equipID = GlobalVars.ChangeNull(rs.getString("EQT_ID"));

				if (!equipID.toUpperCase().contains(classID)) {
					equipID = GlobalVars.ChangeNull(rs.getString("EQT_ID_2"));
				}

				equipName = GlobalVars.ChangeNull(rs.getString("NAME"));

				if (EquipmentClassifier.EQT_CATEGORY_PMCS.equals(category)) {
					dir = -1;
					ewayCode = 0; // 0 for tunnel
					kmMark = -1.0F;
				} else if (EquipmentClassifier.EQT_CATEGORY_ROAD.equals(category)) {
					dir = rs.getByte("DIR");
					ewayCode = rs.getByte("EWAY_CODE");
					kmMark = rs.getFloat("DST_KM");
					zone_id = rs.getByte("ZONE_ID");
				} else {
					dir = -1;
					ewayCode = -1;
					kmMark = -1.0F;
				}

				EMASEqtInfoStruct eqptInfo = new EMASEqtInfoStruct(equipID, equipName,
						TaggingHandling.getTag(equipID).tagging, // tagging
						TaggingHandling.getTag(equipID).comments, ewayCode, dir, kmMark, zone_id); // comments
				vtr.add(eqptInfo);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new EMASEqtInfoStruct[0]);
			} else {
				returnStruct = new EMASEqtInfoStruct[0];
			}
			// log.debug(" Obtained records:[" + returnStruct.length + "]");
			log.debug("DB_Equipment.getEqtList(" + classID + ") END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	// added by Chen Gang for JEye lock status, Oct. 31, 2003
	public static PTZ_Status getJEyeLockStatus(String equipID) throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		PTZ_Status ret = new PTZ_Status();
		ret.Locked = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			String query = "Select count(*) from dbo.ptz_camera_locking where EQUIP_ID = ? ";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				ret.Locked = rs.getShort(1);
			}
			return ret;
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static PTZ_Status getKPEStatus(String equipID) throws SQLException {
		// read from table gisdbo.gis_kpe_cctc
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		PTZ_Status ret = new PTZ_Status();
		try {
			conn = DB_Connection.getOperationConnection();
			String query = "Select status from gisdbo.gis_kpe_tun_cctc where EQT_ID = ? ";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				ret.stat = rs.getString(1);
				ret.Locked = 0; // Locked no use
				return ret;
			} else {
				throw new SQLException("No Record Found For Equip ID=" + equipID);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public DB_Equipment() {
	}

	public static EMASEqtInfoStruct[] getEqtList_ST(String classID) throws SQLException {
		log.debug("DB_Equipment.getEqtList_ST(" + classID + ") START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		EMASEqtInfoStruct[] returnStruct = null;
		String tableName = EquipmentClassifier.getTableNameFromClassID_ST(classID);

		String query = "";
		try {
			conn = DB_Connection.getOperationConnection();
			String category = EquipmentClassifier.getClassCategory(classID, GlobalVars.ITS_ST);

			// set the SQL query statement
			if (tableName.contains("GIS_SYS_HEALTH_NODE")) {
				query = "select SYS_ID as EQT_ID, SYS_ID as NAME, null as ZONE_ID from " + tableName
						+ " where UPPER(SYS_ID) like '" + classID + "%'";

			} else if (tableName.contains("GIS_SYS_HEALTH_CONN")) {
				query = "select CONN_ID as EQT_ID, CONN_ID as NAME, null as ZONE_ID from " + tableName
						+ " where UPPER(CONN_ID) like '" + classID + "%'";

			} else if (EquipmentClassifier.EQT_CATEGORY_ROAD.equals(category)) {
				query = "select EQT_ID, NAME, DIR, EWAY_CODE, DST_METER,ZONE_ID from " + tableName
						+ " where UPPER(EQT_ID) like '" + classID + "%'";
			} else {
				query = "select EQT_ID, NAME,ZONE_ID from " + tableName + " where UPPER(EQT_ID) like '" + classID
						+ "%'";
			}

			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			Vector<EMASEqtInfoStruct> vtr = new Vector<EMASEqtInfoStruct>();
			String equipID, equipName;
			byte zone_id = 0;
			byte dir, ewayCode;
			float kmMark;

			// obtain values from Database
			while (rs.next()) {
				equipID = GlobalVars.ChangeNull(rs.getString("EQT_ID"));
				equipName = GlobalVars.ChangeNull(rs.getString("NAME"));
				zone_id = rs.getByte("ZONE_ID");

				if (EquipmentClassifier.EQT_CATEGORY_PMCS.equals(category)) {
					dir = -1;
					ewayCode = 0; // 0 for tunnel
					kmMark = -1.0F;

				} else if (EquipmentClassifier.EQT_CATEGORY_ROAD.equals(category)) {
					dir = rs.getByte("DIR");
					ewayCode = rs.getByte("EWAY_CODE");
					kmMark = rs.getFloat("DST_METER");

				} else {
					dir = -1;
					ewayCode = -1;
					kmMark = -1.0F;
				}

				EMASEqtInfoStruct eqptInfo = new EMASEqtInfoStruct(equipID, equipName,
						TaggingHandling.getTag(equipID).tagging, // tagging
						TaggingHandling.getTag(equipID).comments, ewayCode, dir, kmMark, zone_id); // comments
				vtr.add(eqptInfo);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new EMASEqtInfoStruct[0]);
			} else {
				returnStruct = new EMASEqtInfoStruct[0];
			}
			// log.debug(" Obtained records:[" + returnStruct.length + "]");
			log.debug("DB_Equipment.getEqtList(" + classID + ") END");
		} catch (SQLException e) {
			throw new SQLException("Error getting ST equipment list for class: " + classID + ". SQL Query: " + query,
					e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getEqtList()

	// ////////////// ST Get Status Function /////////////////////////////////
	public static ACM_Status_ST getStatusACM_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusACM_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		ACM_Status_ST returnVal = new ACM_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select ALARM, AC_STATE from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
				returnVal.state = GlobalVars.ChangeNull(rs.getString("AC_STATE"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.state + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusACM_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusACM_ST

	public static FAF_Status_ST getStatusFAF_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusFAF_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		FAF_Status_ST returnVal = new FAF_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select * from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
				returnVal.ac_state = GlobalVars.ChangeNull(rs.getString("AC_STATE"));
				returnVal.fan_state = GlobalVars.ChangeNull(rs.getString("FAN_STATE"));
				returnVal.startstop_control = GlobalVars.ChangeNull(rs.getString("STRT_STP_C"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("DB_Equipment.getStatusFAF_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusACM_ST

	public static IAS_Status_ST getStatusIAS_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusIAS_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		IAS_Status_ST returnVal = new IAS_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select * from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
				returnVal.status = GlobalVars.ChangeNull(rs.getString("STATUS"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.status + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusIAS_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	}

	public static DOR_Status_ST getStatusDOR_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusIAS_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		DOR_Status_ST returnVal = new DOR_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select * from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
				try {
					returnVal.state = GlobalVars.ChangeNull(rs.getString("STATUS"));
				} catch (SQLException sqle) {
					returnVal.state = GlobalVars.ChangeNull(rs.getString("STAte"));
				}
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.state + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusIAS_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	}

	public static EDR_Status_ST getStatusEDR_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusEDR_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		EDR_Status_ST returnVal = new EDR_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select * from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
				returnVal.lockstatus = GlobalVars.ChangeNull(rs.getString("LOCK_STATE"));
				try {
					returnVal.state = GlobalVars.ChangeNull(rs.getString("STATUS"));
				} catch (SQLException sqle) {
					returnVal.state = GlobalVars.ChangeNull(rs.getString("STAte"));
				}
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.state + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusEDR_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	}

	public static BEA_Status_ST getStatusBEA_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusBEA_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		BEA_Status_ST returnVal = new BEA_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select STATUS from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.state = GlobalVars.ChangeNull(rs.getString("STATUS"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.state + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusBEA_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusBEA_ST

	public static CB_Status_ST getStatusCB_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusCB_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		CB_Status_ST returnVal = new CB_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select  ALARM, STATE from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
				returnVal.state = GlobalVars.ChangeNull(rs.getString("STATE"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.state + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusCB_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusCB_ST

	public static TLS_Status_ST getStatusTLS_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusTLS_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		TLS_Status_ST returnVal = new TLS_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select ALARM, OVERRIDE_MODE, SWITCH_STAGE, LIGHT_READING from " + tableName
					+ " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
				returnVal.override_mode = GlobalVars.ChangeNull(rs.getString("OVERRIDE_MODE"));
				returnVal.switch_stage = GlobalVars.ChangeNull(rs.getString("SWITCH_STAGE"));
				returnVal.light_reading = GlobalVars.ChangeNull(rs.getString("LIGHT_READING"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Alarm Status = " + returnVal.alarm + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusTLS_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusTLS_ST

	public static VMS_Status_ST getStatusVMS_ST(String equipID) throws SQLException {
		log.debug("getStatusVMS_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		VMS_Status_ST returnVal = new VMS_Status_ST();

		String defaultColor = "";

		try {
			String SYTEM_ID_ST = "ST";
			String paramName = "";
			String vmsType = equipID.substring(0, 4);

			if (vmsType.toString().compareToIgnoreCase("AVMS") == 0) {
				paramName = "DefaultTextColourAVMS";
			} else if (vmsType.toString().compareToIgnoreCase("EVMS") == 0) {
				paramName = "DefaultTextColourEVMS";
			}

			defaultColor = DB_SystemSettings.getSystemSetting(SYTEM_ID_ST, paramName);

			log.debug("getStatusVMS_ST-default color is: " + returnVal.defaultColor);
		} catch (Exception e) {
			log.error("getStatusVMS_ST-Cannot get default color", e);
		}

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select ALARM, TYPE, FLASH_MODE, DIM_LEVEL, DIM_MODE, PAGE_FLAG, PAGE_MSG from " + tableName
					+ " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
				returnVal.type = GlobalVars.ChangeNull(rs.getString("TYPE"));
				returnVal.flash_mode = GlobalVars.ChangeNull(rs.getString("FLASH_MODE"));
				returnVal.dim_level = GlobalVars.ChangeNull(rs.getString("DIM_LEVEL"));
				returnVal.dim_mode = GlobalVars.ChangeNull(rs.getString("DIM_MODE"));
				returnVal.page_flag = GlobalVars.ChangeNull(rs.getString("PAGE_FLAG"));
				returnVal.page_msg = GlobalVars.ChangeNull(rs.getString("PAGE_MSG"));

				returnVal.equipId = equipID;
				returnVal.defaultColor = defaultColor;

			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Alarm Status = " + returnVal.alarm + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusVMS_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusVMS_ST

	public static GEN_Status_ST getStatusGEN_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusGEN_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		GEN_Status_ST returnVal = new GEN_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select ALARM, STATE, CONT_HR, MAINT_HR from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
				returnVal.state = GlobalVars.ChangeNull(rs.getString("STATE"));
				returnVal.cont_hr = GlobalVars.ChangeNull(rs.getString("CONT_HR"));
				returnVal.maint_hr = GlobalVars.ChangeNull(rs.getString("MAINT_HR"));

			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Alarm Status = " + returnVal.alarm + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusGEN_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusGEN_ST

	public static JFN_Status_ST getStatusJFN_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusJFN_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		JFN_Status_ST returnVal = new JFN_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select * from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
				returnVal.dir_status = GlobalVars.ChangeNull(rs.getString("DIR_STATUS"));
				returnVal.local_mode = GlobalVars.ChangeNull(rs.getString("LOCAL_MODE"));
				returnVal.maint_mode = GlobalVars.ChangeNull(rs.getString("MAINT_MODE"));
				returnVal.cont_hr = GlobalVars.ChangeNull(rs.getString("CONT_HR"));
				returnVal.maint_hr = GlobalVars.ChangeNull(rs.getString("MAINT_HR"));
				returnVal.freq_start = GlobalVars.ChangeNull(rs.getString("FREQ_START"));
				returnVal.freq_stop = GlobalVars.ChangeNull(rs.getString("FREQ_STOP"));
				returnVal.curr_mode = GlobalVars.ChangeNull(rs.getString("CURR_MODE"));
				returnVal.status = GlobalVars.ChangeNull(rs.getString("STATUS"));
				returnVal.fan_mode = GlobalVars.ChangeNull(rs.getString("FAN_MODE"));

				log.debug("ret=" + returnVal);

			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Alarm Status = " + returnVal.alarm + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusJFN_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusJFN_ST

	public static LUS_Status_ST getStatusLUS_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusLUS_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LUS_Status_ST returnVal = new LUS_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select ALARM, NO_LANE, DIM_LEVEL, DIM_MODE, DISP_STATUS from " + tableName
					+ " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
				returnVal.no_lane = GlobalVars.ChangeNull(rs.getString("NO_LANE"));
				returnVal.dim_level = GlobalVars.ChangeNull(rs.getString("DIM_LEVEL"));
				returnVal.dim_mode = GlobalVars.ChangeNull(rs.getString("DIM_MODE"));
				returnVal.disp_status = GlobalVars.ChangeNull(rs.getString("DISP_STATUS"));

			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Alarm Status = " + returnVal.alarm + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusLUS_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusLUS_ST

	public static NES_Status_ST getStatusNES_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusNES_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		NES_Status_ST returnVal = new NES_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select ALARM, STATUS from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
				returnVal.state = GlobalVars.ChangeNull(rs.getString("STATUS"));

			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Alarm Status = " + returnVal.alarm + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusNES_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusNES_ST

	public static LSC_Status_ST getStatusLSC_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusLSC_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		LSC_Status_ST returnVal = new LSC_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select * from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
				returnVal.lsc_request = GlobalVars.ChangeNull(rs.getString("REQUEST"));
				returnVal.cur_emer_mode = GlobalVars.ChangeNull(rs.getString("CURR_MODE"));
				returnVal.cur_ctrl_mode = GlobalVars.ChangeNull(rs.getString("CTRL_STATUS"));
				returnVal.cur_itpms_mode = GlobalVars.ChangeNull(rs.getString("STATUS"));
				returnVal.cur_ven_mode = GlobalVars.ChangeNull(rs.getString("CUR_VEN_MO"));
				returnVal.sug_ven_mode = GlobalVars.ChangeNull(rs.getString("SUG_VEN_MO"));

			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Alarm Status = " + returnVal.alarm + " for equipID= " + equipID);
			log.debug("DB_Equipment.DB_Equipment.getStatusLSC_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusLSC_ST

	public static NLT_Status_ST getStatusNLT_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusNLT_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		NLT_Status_ST returnVal = new NLT_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select ALARM, STATUS from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
				returnVal.state = GlobalVars.ChangeNull(rs.getString("STATUS"));

			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Alarm Status = " + returnVal.alarm + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusNLT_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusNLT_ST

	public static MVF_Status_ST getStatusMVF_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusMVF_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		MVF_Status_ST returnVal = new MVF_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select * from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
				returnVal.pwr_state = GlobalVars.ChangeNull(rs.getString("PWR_STATE"));
				returnVal.fan_state = GlobalVars.ChangeNull(rs.getString("FAN_STATE"));
				returnVal.cont_hr = GlobalVars.ChangeNull(rs.getString("CONT_HR"));
				returnVal.maint_hr = GlobalVars.ChangeNull(rs.getString("MAINT_HR"));

			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Alarm Status = " + returnVal.alarm + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusMVF_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusMVF_ST

	public static TLC_Status_ST getStatusTLC_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusTLC_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		TLC_Status_ST returnVal = new TLC_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select * from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
				returnVal.state = GlobalVars.ChangeNull(rs.getString("STATE"));
				returnVal.mode = GlobalVars.ChangeNull(rs.getString("MODE_"));
				returnVal.local_status = GlobalVars.ChangeNull(rs.getString("LOCAL_"));

			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Alarm Status = " + returnVal.alarm + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusTLC_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusTLC_ST

	public static STE_Status_ST getStatusSTE_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusSTE_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		STE_Status_ST returnVal = new STE_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select * from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.state = GlobalVars.ChangeNull(rs.getString("STATE"));
				returnVal.bottomstatus = GlobalVars.ChangeNull(rs.getString("BOT_STATE"));
				returnVal.topstatus = GlobalVars.ChangeNull(rs.getString("TOP_STATE"));

			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Status = " + returnVal.state + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusSTE_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusSTE_ST

	public static FOP_Status_ST getStatusFOP_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusFOP_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		FOP_Status_ST returnVal = new FOP_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select * from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
				returnVal.state = GlobalVars.ChangeNull(rs.getString("STATUS"));
				returnVal.cont_hr = GlobalVars.ChangeNull(rs.getString("CONT_HR"));
				returnVal.maint_hr = GlobalVars.ChangeNull(rs.getString("MAINT_HR"));

			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Alarm Status = " + returnVal.alarm + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusFOP_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusFOP_ST

	public static TS_Status_ST getStatusTS_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusTS_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		TS_Status_ST returnVal = new TS_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select * from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
				returnVal.state = GlobalVars.ChangeNull(rs.getString("STATUS"));
				returnVal.mode = GlobalVars.ChangeNull(rs.getString("MODE_"));
				returnVal.dim_level = GlobalVars.ChangeNull(rs.getString("DIM_LEVEL"));
				returnVal.dim_mode = GlobalVars.ChangeNull(rs.getString("DIM_MODE"));

			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Alarm Status = " + returnVal.alarm + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusTS_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusTS_ST

	public static DSV_Status_ST getStatusDSV_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusDSV_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		DSV_Status_ST returnVal = new DSV_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select * from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
				returnVal.state = GlobalVars.ChangeNull(rs.getString("STATE"));

			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Alarm Status = " + returnVal.alarm + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusDSV_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusDSV_ST

	public static PTZ_Status_ST getStatusPTZ_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusPTZ_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		PTZ_Status_ST returnVal = new PTZ_Status_ST();

		try {

			conn = DB_Connection.getOperationConnection();
			/*
			 * conn = DB_Connection.getOperationConnection(); String query =
			 * "select status from GISDBO.GIS_PTZ_ATTR where EQT_ID= ?"; pstmt =
			 * conn.prepareStatement(query); pstmt.setString(1, equipID); rs =
			 * pstmt.executeQuery(); if (rs.next()) { returnVal.stat =
			 * GlobalVars.ChangeNull(rs.getString("status")); } else { throw new
			 * SQLException("Equipment - [" + equipID +
			 * "] not found in database table [GISDBO.GIS_PTZ_ATTR]."); }
			 * DB_Connection.close(rs); DB_Connection.close(pstmt);
			 */
			// get lock from table PTZ_CAMERA_LOCKING
			// if locked - equip ID should exist in table. Otherwise, not
			// locked.
			String query = "select count(*) from DBO.PTZ_CAMERA_LOCKING where EQUIP_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			int count = 0;
			if (rs.next()) {
				count = rs.getInt(1);
			}
			if (count > 0) {
				returnVal.Locked = 1;
			} else {
				returnVal.Locked = 0;

			}
			log.debug("Locked Status = " + returnVal.Locked + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusPTZ_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusPTZ_ST

	public static RBBI_Status_ST getStatusRBBI_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusRBBI_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		RBBI_Status_ST returnVal = new RBBI_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select ALARM, MSG_ID1, MSG_ID2, MSG_ID3, MSG_ID4, CHANNEL_ID1, CHANNEL_ID2, CHANNEL_ID3, CHANNEL_ID4 from "
					+ tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
				returnVal.msg_id1 = GlobalVars.ChangeNull(rs.getString("MSG_ID1"));
				returnVal.msg_id2 = GlobalVars.ChangeNull(rs.getString("MSG_ID2"));
				returnVal.msg_id3 = GlobalVars.ChangeNull(rs.getString("MSG_ID3"));
				returnVal.msg_id4 = GlobalVars.ChangeNull(rs.getString("MSG_ID4"));
				returnVal.channel_id1 = GlobalVars.ChangeNull(rs.getString("CHANNEL_ID1"));
				returnVal.channel_id2 = GlobalVars.ChangeNull(rs.getString("CHANNEL_ID2"));
				returnVal.channel_id3 = GlobalVars.ChangeNull(rs.getString("CHANNEL_ID3"));
				returnVal.channel_id4 = GlobalVars.ChangeNull(rs.getString("CHANNEL_ID4"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Alarm Status = " + returnVal.alarm + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusRBBI_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusRBBI_ST

	public static WWCP_Status_ST getStatusWWCP_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusWWCP_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		WWCP_Status_ST returnVal = new WWCP_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select * from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
				returnVal.controlstatus = GlobalVars.ChangeNull(rs.getString("STATE"));
				returnVal.mode = GlobalVars.ChangeNull(rs.getString("MODE_"));

			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Alarm Status = " + returnVal.alarm + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusDSV_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusWWCP_ST

	public static CAL_Status_ST getStatusCAL_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusCAL_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		CAL_Status_ST returnVal = new CAL_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select * from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.calstate = GlobalVars.ChangeNull(rs.getString("STATE"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Calendar Status = " + returnVal.calstate);
			log.debug("DB_Equipment.getStatusDSV_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusCAL_ST

	/**
	 * 
	 * @param equipID
	 * @return
	 * @throws SQLException version 6.34
	 */

	/*
	 * public static int getAlarmValue_ST(String equipID) throws SQLException {
	 * log.debug("DB_Equipment.getAlarmValue_ST() START"); PreparedStatement pstmt =
	 * null; ResultSet rs = null; Connection conn = null; int iAlarm;
	 * 
	 * String tableName = EquipmentClassifier.getTableName_ST(equipID); if
	 * (tableName.equals("")) { throw new SQLException("Equipment [" + equipID +
	 * "] not recognisable."); }
	 * 
	 * try { conn = DB_Connection.getOperationConnection(); String query =
	 * "select ALARM from " + tableName + " where EQT_ID= ?"; pstmt =
	 * conn.prepareStatement(query); pstmt.setString(1, equipID); rs =
	 * pstmt.executeQuery(); if (rs.next()) { iAlarm = rs.getInt("ALARM"); } else {
	 * throw new SQLException("Equipment - [" + equipID +
	 * "] not found in database table [" + tableName + "]."); }
	 * log.debug("Alarm value = " + iAlarm + " for equipID= " + equipID);
	 * log.debug("DB_Equipment.getAlarmValue_ST() END"); } catch (SQLException e) {
	 * throw e; } finally { DB_Connection.close(rs); DB_Connection.close(pstmt);
	 * DB_Connection.closeOpe(conn); }
	 * 
	 * return iAlarm; }
	 */

	/**
	 * 
	 * @param equipID
	 * @param alarmStatus
	 * @return
	 * @throws SQLException version 6.34 function redesign
	 */
	public static int setAlarmValue_EA(String equipID, String alarmStatus) throws SQLException {
		log.debug("DB_Equipment.setAlarmValue_EA() START equipID =" + equipID + ", alarmStatus =" + alarmStatus);
		PreparedStatement pstmt = null;
		Connection conn = null;

		int iAlarm = 0;

		try {
			conn = DB_Connection.getOperationConnection();

			String query;

			String tableName = EquipmentClassifier.getTableNameFromClassID_EA(GlobalVars.getClassID_EA(equipID));
			if (!tableName.equals("")) {
				query = "update " + tableName + " set ALARM =? where EQT_ID= ?";
				pstmt = conn.prepareStatement(query);
				pstmt.setInt(1, Integer.parseInt(alarmStatus));
				pstmt.setString(2, equipID);
				pstmt.executeUpdate();

				// throw new SQLException("Equipment [" + equipID +
				// "] not recognisable.");
			}

			log.debug("DB_Equipment.setAlarmStatus_EA() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return iAlarm;
	} // end setAlarmStatus_ST

	public static int setEAEquipStatusList(EquipStatusData[] dataList) throws SQLException {
		log.debug("DB_Equipment.setStatusValue_EAEquip() START");
		PreparedStatement pstmt = null;
		PreparedStatement pstmt2 = null;
		Connection conn = null;

		Vector<EquipStatusData> gis_ea_vms_update_list = new Vector<EquipStatusData>();
		Vector<EquipStatusData> gis_fels_attr_update_list = new Vector<EquipStatusData>();

		int iStatus = 0;

		try {
			conn = DB_Connection.getOperationConnection();

			for (int i = 0; i < dataList.length; i++) {
				EquipStatusData data = dataList[i];

				if (!DB_EAEquipment.isValidEquipment(data.equipID) || !data.statusCode.contains("Stat")) {
					log.warn("DB_Equipment.setStatusValue_EAEquip() not a valid Equipment=" + data.equipID
							+ ", or status code is not OPE Status(it is dim level or dim mode)=" + data.statusCode);
					continue;
				}

				// MTAN 2010-02-25 Update to GISDB only when there is changes
				short currentStatus = EA_Equip_Status_Buffer.get(data.equipID).status;

				if (currentStatus != data.statusValue) {
					String tableName = EquipmentClassifier
							.getTableNameFromClassID_EA(GlobalVars.getClassID_EA(data.equipID));
					if (!tableName.equals("")) {

						if (tableName.equals(EquipmentClassifier.GIS_EA_FELS_TABLE))
							gis_fels_attr_update_list.add(data);
						else if (tableName.equals(EquipmentClassifier.GIS_EA_VMS_TABLE))
							gis_ea_vms_update_list.add(data);
					}
				}
			} // end of loop

			String query;

			// Update GIS EA FELS ATTR Table
			query = "update " + EquipmentClassifier.GIS_EA_FELS_TABLE + " set STATUS =? where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);

			for (int i = 0; i < gis_fels_attr_update_list.size(); i++) {

				EquipStatusData data = gis_fels_attr_update_list.get(i);
				pstmt.setString(1, String.valueOf(data.statusValue));
				pstmt.setString(2, data.equipID);

				iStatus = pstmt.executeUpdate();

				if (iStatus > 0) {
					log.debug("DB_Equipment:setEAEquipStatusList Update Status to GISDBO."
							+ EquipmentClassifier.GIS_EA_FELS_TABLE + ", equiptId=" + data.equipID + ", status="
							+ data.statusValue);
				} else {
					log.debug("DB_Equipment:setEAEquipStatusList Update Status to GISDBO."
							+ EquipmentClassifier.GIS_EA_FELS_TABLE + ", equiptId=" + data.equipID + ", status="
							+ data.statusValue);
				}
			}

			query = "update " + EquipmentClassifier.GIS_EA_VMS_TABLE + " set STATUS =? where EQT_ID= ?";
			pstmt2 = conn.prepareStatement(query);

			for (int i = 0; i < gis_ea_vms_update_list.size(); i++) {

				EquipStatusData data = gis_ea_vms_update_list.get(i);
				pstmt2.setString(1, String.valueOf(data.statusValue));
				pstmt2.setString(2, data.equipID);

				iStatus = pstmt2.executeUpdate();

				if (iStatus > 0) {
					log.debug("DB_Equipment:setEAEquipStatusList Update Status to GISDBO."
							+ EquipmentClassifier.GIS_EA_VMS_TABLE + ", equiptId=" + data.equipID + ", status="
							+ data.statusValue);
				} else {
					log.debug("DB_Equipment:setEAEquipStatusList Update Status to GISDBO."
							+ EquipmentClassifier.GIS_EA_VMS_TABLE + ", equiptId=" + data.equipID + ", status="
							+ data.statusValue);
				}
			}

			query = "update " + EquipmentClassifier.GIS_EA_VMS_TABLE + " set STATUS =? where EQT_ID= ?";
			pstmt2 = conn.prepareStatement(query);

			for (int i = 0; i < gis_ea_vms_update_list.size(); i++) {

				EquipStatusData data = gis_ea_vms_update_list.get(i);
				pstmt2.setString(1, String.valueOf(data.statusValue));
				pstmt2.setString(2, data.equipID);

				iStatus = pstmt2.executeUpdate();

				if (iStatus > 0) {
					log.debug("DB_Equipment:setEAEquipStatusList Update Status to GISDBO."
							+ EquipmentClassifier.GIS_EA_VMS_TABLE + ", equiptId=" + data.equipID + ", status="
							+ data.statusValue);
				} else {
					log.debug("DB_Equipment:setEAEquipStatusList Update Status to GISDBO."
							+ EquipmentClassifier.GIS_EA_VMS_TABLE + ", equiptId=" + data.equipID + ", status="
							+ data.statusValue);
				}
			}

		} catch (SQLException e) {
			iStatus = -1;
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(pstmt2);
			DB_Connection.close(conn);
		}

		return iStatus;
	} // end setStatusValue_EA

	public static int setAlarmValue_EA_CONN(String equipID, boolean alarmStatus) throws SQLException {
		log.debug("DB_Equipment.setAlarmValue_EA_CONN() START");
		PreparedStatement pstmt = null;
		Connection conn = null;

		int iAlarm;

		if (alarmStatus) {
			iAlarm = 1;
		} else {
			iAlarm = 0;

		}
		if (iAlarm < 0) {
			iAlarm = 0;
		}

		String tableName = "GISDBO.GIS_SYS_HEALTH_CONN";
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();

			String query = "update " + tableName + " set STATUS =? where CONN_ID= ?";

			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, iAlarm);
			pstmt.setString(2, equipID);
			pstmt.executeUpdate();

			log.debug("Alarm value = " + iAlarm + " for CONN_ID= " + equipID);
			log.debug("DB_Equipment.setAlarmStatus_EA_CONN() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return iAlarm;
	} // end setAlarmStatus_EA_CONN

	// modified ver 6.23 by H.B , add "synchronized"
	/**
	 * 
	 * @param equipID
	 * @param alarmStatus
	 * @return
	 * @throws SQLException version 6.34 function redesign
	 */
	// public static synchronized int setAlarmValue_ST(String equipID, boolean
	// alarmStatus) throws SQLException {
	public static synchronized int setAlarmValue_ST(String equipID, boolean alarmStatus) throws SQLException {
		log.debug("DB_Equipment.setAlarmValue_ST() START");
		PreparedStatement pstmt = null;
		Connection conn = null;

		String[] tableNames = EquipmentClassifier.getTableNames_ST(equipID);
		if (tableNames.length == 0) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection(false);
			String query;

			for (String tableName : tableNames) {

				if (tableName.equalsIgnoreCase("GISDBO.GIS_SYS_HEALTH_NODE")) {

					log.debug("EQT_ID=" + equipID + ", before STATUS="
							+ queryColumnValue(conn, tableName, "STATUS", "SYS_ID = '" + equipID + "'"));

					if (alarmStatus) {
						query = "update " + tableName + " set STATUS =1 where SYS_ID= ?";

					} else {
						query = "update " + tableName + " set STATUS =0 where SYS_ID= ?";
					}
					log.debug("Alarm update for " + equipID + " : " + query);

					pstmt = conn.prepareStatement(query);
					pstmt.setString(1, equipID);
					pstmt.executeUpdate();
					DB_Connection.close(pstmt);
					log.debug("EQT_ID=" + equipID + ", after STATUS="
							+ queryColumnValue(conn, tableName, "STATUS", "SYS_ID = '" + equipID + "'"));
				} else {

					log.debug("EQT_ID=" + equipID + ", table:" + tableName + ", before ALARM="
							+ queryColumnValue(conn, tableName, "ALARM", "EQT_ID = '" + equipID + "'"));

					if (alarmStatus) {
						query = "update " + tableName
								+ " set ALARM =(select case when ALARM <1 then 1 else ALARM +1 end from " + tableName
								+ " where EQT_ID=?) where EQT_ID=? ";
					} else {
						query = "update " + tableName
								+ " set ALARM =(select case when ALARM <1 then 0 else ALARM -1 end from " + tableName
								+ " where EQT_ID=?) where EQT_ID=? ";
					}
					log.debug("Alarm update for " + equipID + " : " + query);
					pstmt = conn.prepareStatement(query);

					pstmt.setString(1, equipID);
					pstmt.setString(2, equipID);
					pstmt.executeUpdate();
					DB_Connection.close(pstmt);
					log.debug("EQT_ID=" + equipID + ", table:" + tableName + ", after ALARM="
							+ queryColumnValue(conn, tableName, "ALARM", "EQT_ID = '" + equipID + "'"));
				}
			}

			DB_Connection.commit(conn);
			log.debug("DB_Equipment.setAlarmStatus_ST() END");
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return 0;
	} // end setAlarmStatus_ST

	public static int setAlarmValue_ST_CONN(String equipID, boolean alarmStatus) throws SQLException {
		log.debug("DB_Equipment.setAlarmValue_ST_CONN() START");
		PreparedStatement pstmt = null;
		Connection conn = null;

		int iAlarm;

		if (alarmStatus) {
			iAlarm = 1;
		} else {
			iAlarm = 0;

		}
		if (iAlarm < 0) {
			iAlarm = 0;
		}

		String tableName = "GISDBO.GIS_SYS_HEALTH_CONN";
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();

			String query = "update " + tableName + " set STATUS =? where CONN_ID= ?";

			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, iAlarm);
			pstmt.setString(2, equipID);
			pstmt.executeUpdate();

			log.debug("Alarm value = " + iAlarm + " for CONN_ID= " + equipID);
			log.debug("DB_Equipment.setAlarmStatus_ST_CONN() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return iAlarm;
	} // end setAlarmStatus_ST_CONN

	public static int setFireAlarmValue_ST(String equipID, boolean alarmStatus) throws SQLException {
		log.debug("DB_Equipment.setAlarmValue_ST() START");
		PreparedStatement pstmt = null;
		Connection conn = null;
		int iAlarm = 0;

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		String classID = EquipmentClassifier.getClassID_ST(equipID);
		if (classID.equals("N/A")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		if ("GISDBO.GIS_ST_PMCS_FIRE_AREA".equalsIgnoreCase(tableName)
				&& ("FAZ".equalsIgnoreCase(classID) || "FMC".equalsIgnoreCase(classID)
						|| "FAS".equalsIgnoreCase(classID) || "FAST".equalsIgnoreCase(classID))) {
			iAlarm = (alarmStatus) ? 0 : 1;
		} else {
			iAlarm = (alarmStatus) ? 1 : 0;
		}

		try {
			conn = DB_Connection.getOperationConnection();

			log.debug("EQT_ID=" + equipID + ", table:" + tableName + ", before FIRE_ALARM="
					+ queryColumnValue(conn, tableName, "FIRE_ALARM", "EQT_ID = '" + equipID + "'"));

			String query = "update " + tableName + " set FIRE_ALARM =? where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, iAlarm);
			pstmt.setString(2, equipID);
			pstmt.executeUpdate();

			log.debug("EQT_ID=" + equipID + ", table:" + tableName + ", after FIRE_ALARM="
					+ queryColumnValue(conn, tableName, "FIRE_ALARM", "EQT_ID = '" + equipID + "'"));

			log.debug("Alarm value = " + iAlarm + " for equipID= " + equipID);
			log.debug("DB_Equipment.getAlarmStatus_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return iAlarm;
	} // end setFireAlarmStatus_ST

	/**
	 * getEqtInfo to get equipment name and tagging status of ONE equipment id-
	 */

	public static EMASEqtInfoStruct getEqtInfo_ST(String eqt_id) throws SQLException {
		String classID = EquipmentClassifier.getClassID_ST(eqt_id);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;

		String tableName = EquipmentClassifier.getTableNameFromClassID_ST(classID);

		// set the SQL query statement
		try {
			conn = DB_Connection.getOperationConnection();
			String query = "";
			String category = EquipmentClassifier.getClassCategory(classID, GlobalVars.ITS_ST);

			if (EquipmentClassifier.EQT_CATEGORY_ROAD.equals(category)) {
				query = "select EQT_ID, NAME, DIR, EWAY_CODE, DST_METER,ZONE_ID from " + tableName + " where EQT_ID=?";
			} else {
				query = "select EQT_ID, NAME,ZONE_ID from " + tableName + " where EQT_ID=?";
			}

			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, eqt_id);
			rs = pstmt.executeQuery();

			// obtain values from Database
			if (rs.next()) {
				EMASEqtInfoStruct ret = new EMASEqtInfoStruct();
				ret.EQT_ID = GlobalVars.ChangeNull(rs.getString("EQT_ID"));
				ret.EQT_NAME = GlobalVars.ChangeNull(rs.getString("NAME"));
				ret.ZONE_ID = rs.getByte("ZONE_ID");

				if (EquipmentClassifier.EQT_CATEGORY_PMCS.equals(category)) {
					ret.DIR = -1;
					ret.EWAY_CODE = 0; // 0 for tunnel
					ret.KM_MARK = -1.0F;
				} else if (EquipmentClassifier.EQT_CATEGORY_ROAD.equals(category)) {
					ret.DIR = rs.getByte("DIR");
					ret.EWAY_CODE = rs.getByte("EWAY_CODE");
					ret.KM_MARK = rs.getFloat("DST_METER");
				} else {
					ret.DIR = -1;
					ret.EWAY_CODE = -1;
					ret.KM_MARK = -1.0F;
				}
				ret.Tagging = TaggingHandling.getTag(eqt_id).tagging;
				ret.comments = TaggingHandling.getTag(eqt_id).comments;
				return ret;
			} else {
				return null;
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static RBBI_Message_Struct[] getRBBIMessageList(short zone_id) throws SQLException {
		log.debug("DB_Equipment.getRBBIMessageList START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		RBBI_Message_Struct[] returnStruct = null;

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "";

			query = "select MSG_ID, MSG_TITLE, MSG_TEXT, MSG_ZONE, MSG_FILENAME from DBO.RBBI_MESSAGE where ZONE_ID = ?";

			pstmt = conn.prepareStatement(query);
			pstmt.setShort(1, zone_id);
			rs = pstmt.executeQuery();
			Vector<RBBI_Message_Struct> vtr = new Vector<RBBI_Message_Struct>();
			String msg_id, msg_title, msg_text, msg_zone, msg_filename;

			// obtain values from Database
			while (rs.next()) {
				msg_id = GlobalVars.ChangeNull(rs.getString("MSG_ID"));
				msg_title = GlobalVars.ChangeNull(rs.getString("MSG_TITLE"));
				msg_text = GlobalVars.ChangeNull(rs.getString("MSG_TEXT"));
				msg_zone = GlobalVars.ChangeNull(rs.getString("MSG_ZONE"));
				msg_filename = GlobalVars.ChangeNull(rs.getString("MSG_FILENAME"));

				RBBI_Message_Struct rbbiInfo = new RBBI_Message_Struct(msg_id, msg_title, msg_text, msg_zone,
						msg_filename);

				if (log.isDebugEnabled()) {
					log.debug("found: " + rbbiInfo);
				}
				vtr.add(rbbiInfo);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new RBBI_Message_Struct[0]);
			} else {
				returnStruct = new RBBI_Message_Struct[0];
			}

			log.debug("DB_Equipment.getRBBIMessageList END - " + returnStruct.length + " Reccords found");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getRBBIMessageList()

	public static OTHERS_Status_ST getStatusOTHERS_ST(String equipID) throws SQLException {
		log.debug("DB_Equipment.getStatusOTHERS_ST() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		OTHERS_Status_ST returnVal = new OTHERS_Status_ST();

		String tableName = EquipmentClassifier.getTableName_ST(equipID);
		if (tableName.equals("")) {
			throw new SQLException("Equipment [" + equipID + "] not recognisable.");
		}

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select ALARM from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				returnVal.alarm = GlobalVars.ChangeNull(rs.getString("ALARM"));
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Alarm = " + returnVal.alarm + " for equipID= " + equipID);
			log.debug("DB_Equipment.getStatusOTHERS_ST() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnVal;
	} // end getStatusOTHERS_ST

	// /////////////////////////////ver ERS/////////////////////////////////////
	public static synchronized int setAlarmValue_ERS(String equipID, boolean alarmStatus) throws SQLException {
		log.debug("DB_Equipment.setAlarmValue_ERS() START");
		PreparedStatement pstmt = null;
		Connection conn = null;

		int iAlarm;

		String tableName = "GISDBO.GIS_ERS_ATTR";

		try {
			conn = DB_Connection.getOperationConnection();

			String query = "update " + tableName + " set ALARM =? where EQT_ID= ?";
			if (alarmStatus) {
				iAlarm = getAlarmValue_ERS(equipID) + 1;
			} else {
				iAlarm = getAlarmValue_ERS(equipID) - 1;
			}
			if (iAlarm < 0) {
				iAlarm = 0;
			}

			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, iAlarm);
			pstmt.setString(2, equipID);
			pstmt.executeUpdate();

			log.debug("Alarm value = " + iAlarm + " for equipID= " + equipID);
			log.debug("DB_Equipment.setAlarmStatus_ERS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return iAlarm;
	} // end

	public static int getAlarmValue_ERS(String equipID) throws SQLException {
		log.debug("DB_Equipment.getAlarmValue_ERS() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		int iAlarm;

		String tableName = "GISDBO.GIS_ERS_ATTR";

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select ALARM from " + tableName + " where EQT_ID= ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, equipID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				iAlarm = rs.getInt("ALARM");
			} else {
				throw new SQLException(
						"Equipment - [" + equipID + "] not found in database table [" + tableName + "].");
			}
			log.debug("Alarm value = " + iAlarm + " for equipID= " + equipID);
			log.debug("DB_Equipment.getAlarmValue_ERS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return iAlarm;
	} // end

	public static byte getEAZoneID(String equipment_id) throws SQLException {

		String tableName = EquipmentClassifier.getTableNameFromClassID_EA(GlobalVars.getClassID_EA(equipment_id));

		if (tableName.length() > 0) {

			final String sql = "select ZONE_ID from " + tableName + " where eqt_id=?";

			Connection con = null;
			PreparedStatement st = null;
			ResultSet rs = null;
			byte result = 0;
			try {
				con = DB_Connection.getOperationConnection();
				st = con.prepareStatement(sql);
				st.setString(1, equipment_id);
				log.debug("DB_Equipment.getEAZoneID = [" + sql + "] for equipID= " + equipment_id);
				rs = st.executeQuery();
				if (rs.next()) {
					log.debug("DB_Equipment.getEAZoneID = [" + result + "]");
					result = rs.getByte("ZONE_ID");
					return result;
				} // if(rs.next())
				else {
					log.debug("DB_Equipment.getEAZoneID = No zone ID found");
					return DB_ZoneEquip.INVALIDATE_ZONE_ID;
				}
			} // try
			catch (SQLException e) {
				throw e;
			} finally {
				DB_Connection.close(con);
				DB_Connection.close(st);
				DB_Connection.close(rs);
			}
		} else {
			log.debug("DB_Equipment.getEAZoneID Tablename not found. Default - Control Room");
			return 99;
		}
	}

	// handling LOS Data got from EA (catering for RP147)
	public static int update(itransportEA.LOSData[] losDataList) throws SQLException {

		String query = "INSERT INTO dbo.HIST_EAC_LOS_DATA(" + "EQUIP_ID,DET_TIME," + "LANE_ID,LANE_TYPE,LEVEL_CODE)"
				+ " VALUES (?,?, ?,?,?)";

		Connection conn = null;

		PreparedStatement pstmt = null;

		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);

			for (int i = 0; i < losDataList.length; i++) {
				pstmt.setString(1, losDataList[i].equipID);
				pstmt.setTimestamp(2, new Timestamp(losDataList[i].detTime));
				pstmt.setInt(3, losDataList[i].laneID);
				pstmt.setInt(4, losDataList[i].laneType);
				pstmt.setInt(5, losDataList[i].levelCode);
				pstmt.execute();
			}

		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

		finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);

		}

		return GlobalVars.RETURN_SUCCESS;

	}

	private static String queryColumnValue(Connection conn, String table, String column, String condition)
			throws SQLException {
		String result = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		try {
			psmt = conn.prepareStatement("SELECT " + column + " FROM " + table + " WHERE " + condition);
			rs = psmt.executeQuery();
			if (rs.next()) {
				result = rs.getString(column);
			}
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(psmt);
		}

		return result;
	}

}
