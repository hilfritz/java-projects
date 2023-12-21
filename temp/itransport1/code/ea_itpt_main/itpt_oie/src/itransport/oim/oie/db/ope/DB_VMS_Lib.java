package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.Eac_Config_VMS_Lib;
import itransport.Pgs_Config_VMS_Lib;
import itransport.ST_VMS_Type;
import itransport.T_CVMS;
import itransport.T_RVMS;
import itransport.T_ST_VMS;
import itransport.T_TED;
import itransport.T_TEP;
import itransport.T_TIC;
import itransport.T_TID;
import itransport.T_TIP;
import itransport.T_TMD;
import itransport.T_TSP;
import itransport.T_TTD;
import itransport.T_TTP;
import itransport.T_VMS1;
import itransport.T_VMS2;
import itransport.VMSLibGeneralStruct;
import itransport.VMSMsgCateStruct;
import itransport.VmsTemplate;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.vms.VMSMsg;
import itransport.oim.oie.vms.VMSTemplate;
import itransport.utils.DB_Connection;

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
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 */
class VMS_Default_Msg_Item {
	String _equip_id;
	String _default_msg;
}

public class DB_VMS_Lib {
	private static Logger log = Logger.getLogger(DB_VMS_Lib.class);
	private static final int MAX_CATEGORY_LABEL = 99999;
	private static final int DELETE_FLAG_FALSE = 0;
	private static final int DELETE_FLAG_TRUE = 1;

	private static HashMap<Integer, VMSTemplate> _templateDetailMap = new HashMap<Integer, VMSTemplate>();

	/**
	 * Retrieves all TED messages for the given expressway & category
	 * 
	 * @param expressway The expressway of interest
	 * @param category   The cateogry of interest
	 * @return An array of TED messages
	 * @throws SQLException
	 */
	public static T_TED[] retrieveTED(int expressway, int category) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_TED[] returnStruct = null;
		short expwayCode, inhibition;
		int catLabel, tedSeqNo;
		String line1, line2, line3, line1a, line2a, line3a;

		log.debug("DB_VMS_Lib.retrieveTED() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select EXPWAY_CODE,CATEGORY_LABEL,TED_SEQ_NO, INHIBITION, LINE1, LINE2, "
					+ "LINE3, LINE1A, LINE2A, LINE3A from DBO.TED_LIBRARY "
					+ "where EXPWAY_CODE = ? AND CATEGORY_LABEL= ? ORDER BY TED_SEQ_NO";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, expressway);
			pstmt.setInt(2, category);
			rs = pstmt.executeQuery();
			LinkedList<T_TED> vtr = new LinkedList<T_TED>();
			while (rs.next()) {
				expwayCode = rs.getShort("EXPWAY_CODE");
				catLabel = rs.getInt("CATEGORY_LABEL");
				tedSeqNo = rs.getInt("TED_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");
				line1 = GlobalVars.ChangeNull(rs.getString("LINE1"));
				line2 = GlobalVars.ChangeNull(rs.getString("LINE2"));
				line3 = GlobalVars.ChangeNull(rs.getString("LINE3"));
				line1a = GlobalVars.ChangeNull(rs.getString("LINE1A"));
				line2a = GlobalVars.ChangeNull(rs.getString("LINE2A"));
				line3a = GlobalVars.ChangeNull(rs.getString("LINE3A"));
				T_TED tedLib = new T_TED(expwayCode, catLabel, inhibition, tedSeqNo, line1, line2, line3, line1a,
						line2a, line3a);
				vtr.add(tedLib);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new T_TED[0]);
			} else {
				returnStruct = new T_TED[0];
			}
			log.debug("DB_VMS_Lib.retrieveTED() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end retrieveTED()

	/**
	 * Retrieves all TEDs
	 * 
	 * @return list of TED
	 * @throws SQLException
	 */
	public static T_TED[] retrieveTED() throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_TED[] returnStruct = null;
		short expwayCode, inhibition;
		int catLabel, tedSeqNo;
		String line1, line2, line3, line1a, line2a, line3a;

		log.debug("DB_VMS_Lib.retrieveTED() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select EXPWAY_CODE,CATEGORY_LABEL,TED_SEQ_NO, INHIBITION, LINE1, LINE2, "
					+ "LINE3, LINE1A, LINE2A, LINE3A from DBO.TED_LIBRARY ";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			LinkedList<T_TED> vtr = new LinkedList<T_TED>();
			while (rs.next()) {
				expwayCode = rs.getShort("EXPWAY_CODE");
				catLabel = rs.getInt("CATEGORY_LABEL");
				tedSeqNo = rs.getInt("TED_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");
				line1 = GlobalVars.ChangeNull(rs.getString("LINE1"));
				line2 = GlobalVars.ChangeNull(rs.getString("LINE2"));
				line3 = GlobalVars.ChangeNull(rs.getString("LINE3"));
				line1a = GlobalVars.ChangeNull(rs.getString("LINE1A"));
				line2a = GlobalVars.ChangeNull(rs.getString("LINE2A"));
				line3a = GlobalVars.ChangeNull(rs.getString("LINE3A"));
				T_TED tedLib = new T_TED(expwayCode, catLabel, inhibition, tedSeqNo, line1, line2, line3, line1a,
						line2a, line3a);
				vtr.add(tedLib);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new T_TED[0]);
			} else {
				returnStruct = new T_TED[0];
			}
			log.debug("DB_VMS_Lib.retrieveTED() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end retrieveTED()

	/**
	 * Retrieves all CVMS messages for the given expressway & category
	 * 
	 * @param expressway The expressway of interest
	 * @param category   The cateogry of interest
	 * @return An array of CVMS messages
	 * @throws SQLException
	 */
	public static T_CVMS[] retrieveCVMS(short expressway, int category) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_CVMS[] returnStruct = null;
		short expwayCode, inhibition, picCode1, picCode2, picCode3, picCode4 = 0, picCode5 = 0, flashing;
		byte displayMode, toggleMode;
		int catLabel, cvmsSeqNo, templateId;
		String line1, line2, line3, line4, line5, line6;
		String lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6;

		try {

			conn = DB_Connection.getOperationConnection();

			final String query = "select EAC_ID,CATEGORY_LABEL,CVMS_SEQ_NO, INHIBITION, LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6,"
					+ " LINE_COLOR_1, LINE_COLOR_2, LINE_COLOR_3, LINE_COLOR_4, LINE_COLOR_5, LINE_COLOR_6, TEMPLATE_ID, "
					+ " PIC_CODE_1, PIC_CODE_2, PIC_CODE_3, FLASHING, DISPLAY_MODE, TOGGLE_MODE, PIC_CODE_4, PIC_CODE_5 from DBO.CVMS_LIBRARY "
					+ "where EAC_ID=? AND CATEGORY_LABEL=? ORDER BY CVMS_SEQ_NO";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, expressway);
			pstmt.setInt(2, category);
			rs = pstmt.executeQuery();

			LinkedList<T_CVMS> cvmsList = new LinkedList<T_CVMS>();
			while (rs.next()) {
				expwayCode = rs.getShort("EAC_ID");
				catLabel = rs.getInt("CATEGORY_LABEL");
				cvmsSeqNo = rs.getInt("CVMS_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");

				line1 = GlobalVars.ChangeNull(rs.getString("LINE_1"));
				line2 = GlobalVars.ChangeNull(rs.getString("LINE_2"));
				line3 = GlobalVars.ChangeNull(rs.getString("LINE_3"));
				line4 = GlobalVars.ChangeNull(rs.getString("LINE_4"));
				line5 = GlobalVars.ChangeNull(rs.getString("LINE_5"));
				line6 = GlobalVars.ChangeNull(rs.getString("LINE_6"));
				lineColor1 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_1"));
				lineColor2 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_2"));
				lineColor3 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_3"));
				lineColor4 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_4"));
				lineColor5 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_5"));
				lineColor6 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_6"));

				templateId = rs.getInt("TEMPLATE_ID");
				picCode1 = rs.getShort("PIC_CODE_1");
				picCode2 = rs.getShort("PIC_CODE_2");
				picCode3 = rs.getShort("PIC_CODE_3");
				picCode4 = rs.getShort("PIC_CODE_4");
				picCode5 = rs.getShort("PIC_CODE_5");
				flashing = rs.getShort("FLASHING");
				displayMode = (byte) rs.getInt("DISPLAY_MODE");
				toggleMode = (byte) rs.getInt("TOGGLE_MODE");
				T_CVMS cvmsLib = new T_CVMS(expwayCode, catLabel, inhibition, cvmsSeqNo, templateId, line1, line2,
						line3, line4, line5, line6, lineColor1, lineColor2, lineColor3, lineColor4, lineColor5,
						lineColor6, picCode1, picCode2, picCode3, picCode4, picCode5, flashing, displayMode,
						toggleMode);
				cvmsList.add(cvmsLib);
			}
			if (cvmsList.size() != 0) {
				returnStruct = cvmsList.toArray(new T_CVMS[0]);
			} else {
				returnStruct = new T_CVMS[0];
			}

		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	/**
	 * Retrieves all VMS1 messages for the given expressway & category
	 * 
	 * @param expressway The expressway of interest
	 * @param category   The cateogry of interest
	 * @return An array of CVMS messages
	 * @throws SQLException
	 */
	public static T_VMS1[] retrieveVMS1(short eac_code, int category) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_VMS1[] returnStruct = null;
		short expwayCode, inhibition;
		int catLabel, cvmsSeqNo;
		String line1, line2, line3, line4, line5, line6;

		try {

			conn = DB_Connection.getOperationConnection();

			final String query = "select AREA_ID,CATEGORY_LABEL,VMS1_SEQ_NO, INHIBITION, "
					+ "LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6 from PGS_VMS1_LIBRARY "
					+ "where AREA_ID=? AND CATEGORY_LABEL=? ORDER BY VMS1_SEQ_NO";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, eac_code);
			pstmt.setInt(2, category);
			rs = pstmt.executeQuery();

			LinkedList<T_VMS1> vms1List = new LinkedList<T_VMS1>();
			while (rs.next()) {
				expwayCode = rs.getShort("AREA_ID");
				catLabel = rs.getInt("CATEGORY_LABEL");
				cvmsSeqNo = rs.getInt("VMS1_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");
				line1 = ChangeNull(rs.getString("LINE_1"));
				line2 = ChangeNull(rs.getString("LINE_2"));
				line3 = ChangeNull(rs.getString("LINE_3"));
				line4 = ChangeNull(rs.getString("LINE_4"));
				line5 = ChangeNull(rs.getString("LINE_5"));
				line6 = ChangeNull(rs.getString("LINE_6"));

				T_VMS1 vms1Lib = new T_VMS1(expwayCode, catLabel, inhibition, cvmsSeqNo, line1, line2, line3, line4,
						line5, line6
				/*
				 * ,picCode1,picCode2,picCode3,picCode4,picCode5,flashing,
				 * displayMode,toggleMode
				 */
				);
				vms1List.add(vms1Lib);
			}
			if (vms1List.size() != 0) {
				returnStruct = vms1List.toArray(new T_VMS1[0]);
			} else {
				returnStruct = new T_VMS1[0];
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	/**
	 * Retrieves all VMS2 messages for the given expressway & category
	 * 
	 * @param expressway The expressway of interest
	 * @param category   The cateogry of interest
	 * @return An array of CVMS messages
	 * @throws SQLException
	 */
	public static T_VMS2[] retrieveVMS2(short expressway, int category) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_VMS2[] returnStruct = null;
		short expwayCode, inhibition;
		int catLabel, cvmsSeqNo;
		String line1, line2, line3;
		try {

			conn = DB_Connection.getOperationConnection();
			final String query = "select AREA_ID,CATEGORY_LABEL,VMS2_SEQ_NO, INHIBITION, LINE_1, LINE_2, LINE_3 "
					+ "  from DBO.PGS_VMS2_LIBRARY " + "where AREA_ID=? AND CATEGORY_LABEL=? ORDER BY VMS2_SEQ_NO";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, expressway);
			pstmt.setInt(2, category);
			rs = pstmt.executeQuery();

			LinkedList<T_VMS2> vms2List = new LinkedList<T_VMS2>();
			while (rs.next()) {
				expwayCode = rs.getShort("AREA_ID");
				catLabel = rs.getInt("CATEGORY_LABEL");
				cvmsSeqNo = rs.getInt("VMS2_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");
				line1 = ChangeNull(rs.getString("LINE_1"));
				line2 = ChangeNull(rs.getString("LINE_2"));
				line3 = ChangeNull(rs.getString("LINE_3"));

				T_VMS2 vms2Lib = new T_VMS2(expwayCode, catLabel, inhibition, cvmsSeqNo, line1, line2, line3);
				vms2List.add(vms2Lib);
			}
			if (vms2List.size() != 0) {
				returnStruct = vms2List.toArray(new T_VMS2[0]);
			} else {
				returnStruct = new T_VMS2[0];
			}

		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	/**
	 * Retrieves all RVMS messages for the given expressway & category
	 * 
	 * @param expressway The expressway of interest
	 * @param category   The cateogry of interest
	 * @return An array of CVMS messages
	 * @throws SQLException
	 */
	public static T_RVMS[] retrieveRVMS(short expressway, int category) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_RVMS[] returnStruct = null;
		short expwayCode = 0, inhibition = 0, picCode1, picCode2 = 0, picCode3 = 0, picCode4 = 0, picCode5 = 0,
				flashing = 0;
		byte displayMode = 0, toggleMode = 0;
		int catLabel = 0, cvmsSeqNo = 0, templateId = 0;
		String line1, line2, line3, line4, line5, line6;
		String lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6;

		try {

			conn = DB_Connection.getOperationConnection();
			log.debug("DB_VMS_Lib.retrieveRVMS() Get connection... ");

			final String query = "select EAC_ID,CATEGORY_LABEL,RVMS_SEQ_NO, INHIBITION, "
					+ "LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6,"
					+ " PIC_CODE_1, PIC_CODE_2, PIC_CODE_3, PIC_CODE_4,PIC_CODE_5, "
					+ "LINE_COLOR_1, LINE_COLOR_2, LINE_COLOR_3, " + "LINE_COLOR_4, LINE_COLOR_5, LINE_COLOR_6,"
					+ "FLASHING, DISPLAY_MODE, TOGGLE_MODE, TEMPLATE_ID from DBO.RVMS_LIBRARY "
					+ "where EAC_ID=? AND CATEGORY_LABEL=? ORDER BY RVMS_SEQ_NO";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, expressway);
			pstmt.setInt(2, category);
			rs = pstmt.executeQuery();
			LinkedList<T_RVMS> vms1List = new LinkedList<T_RVMS>();

			while (rs.next()) {

				expwayCode = rs.getShort("EAC_ID");
				catLabel = rs.getInt("CATEGORY_LABEL");
				cvmsSeqNo = rs.getInt("RVMS_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");
				templateId = rs.getInt("TEMPLATE_ID");

				line1 = GlobalVars.ChangeNull(rs.getString("LINE_1"));
				line2 = GlobalVars.ChangeNull(rs.getString("LINE_2"));
				line3 = GlobalVars.ChangeNull(rs.getString("LINE_3"));
				line4 = GlobalVars.ChangeNull(rs.getString("LINE_4"));
				line5 = GlobalVars.ChangeNull(rs.getString("LINE_5"));
				line6 = GlobalVars.ChangeNull(rs.getString("LINE_6"));
				lineColor1 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_1"));
				lineColor2 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_2"));
				lineColor3 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_3"));
				lineColor4 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_4"));
				lineColor5 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_5"));
				lineColor6 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_6"));

				picCode1 = rs.getShort("PIC_CODE_1");
				picCode2 = rs.getShort("PIC_CODE_2");
				picCode3 = rs.getShort("PIC_CODE_3");
				picCode4 = rs.getShort("PIC_CODE_4");
				picCode5 = rs.getShort("PIC_CODE_5");
				flashing = rs.getShort("FLASHING");
				displayMode = (byte) rs.getInt("DISPLAY_MODE");
				toggleMode = (byte) rs.getInt("TOGGLE_MODE");

				T_RVMS vms1Lib = new T_RVMS(expwayCode, catLabel, inhibition, cvmsSeqNo, templateId, line1, line2,
						line3, line4, line5, line6, lineColor1, lineColor2, lineColor3, lineColor4, lineColor5,
						lineColor6, picCode1, picCode2, picCode3, picCode4, picCode5, flashing, displayMode,
						toggleMode);

				vms1List.add(vms1Lib);
			}
			if (vms1List.size() != 0) {
				returnStruct = vms1List.toArray(new T_RVMS[0]);
			} else {
				returnStruct = new T_RVMS[0];
			}

		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	public static String ChangeNull(String value) {
		return value == null ? "" : value;
	}

	/**
	 * Retrieves all TID messages for the given expressway & category
	 * 
	 * @param expressway The expressway of interest
	 * @param category   The cateogry of interest
	 * @return An array of TID messages
	 * @throws SQLException
	 */
	public static T_TID[] retrieveTID(int expressway, int category) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_TID[] returnStruct = null;
		short expwayCode, inhibition, picCode, flashing;
		int catLabel, tidSeqNo;
		String line1, line2, line1a, line2a;

		log.debug("DB_VMS_Lib.retrieveTID() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select EXPWAY_CODE,CATEGORY_LABEL,TID_SEQ_NO, INHIBITION, LINE1, LINE2, "
					+ "LINE1A, LINE2A, PIC_CODE, FLASHING from DBO.TID_LIBRARY "
					+ "where EXPWAY_CODE=? AND CATEGORY_LABEL=? ORDER BY TID_SEQ_NO";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, expressway);
			pstmt.setInt(2, category);
			rs = pstmt.executeQuery();

			LinkedList<T_TID> vtr = new LinkedList<T_TID>();
			while (rs.next()) {
				expwayCode = rs.getShort("EXPWAY_CODE");
				catLabel = rs.getInt("CATEGORY_LABEL");
				tidSeqNo = rs.getInt("TID_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");
				line1 = GlobalVars.ChangeNull(rs.getString("LINE1"));
				line2 = GlobalVars.ChangeNull(rs.getString("LINE2"));
				line1a = GlobalVars.ChangeNull(rs.getString("LINE1A"));
				line2a = GlobalVars.ChangeNull(rs.getString("LINE2A"));
				picCode = rs.getShort("PIC_CODE");
				flashing = rs.getShort("FLASHING");
				T_TID tidLib = new T_TID(expwayCode, catLabel, inhibition, tidSeqNo, line1, line2, line1a, line2a,
						picCode, flashing);
				vtr.add(tidLib);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new T_TID[0]);
			} else {
				returnStruct = new T_TID[0];
			}
			log.debug("DB_VMS_Lib.retrieveTID() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end retrieveTID()

	/**
	 * Gets all TID
	 * 
	 * @return list of TIDs
	 * @throws SQLException
	 */
	public static T_TID[] retrieveTID() throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_TID[] returnStruct = null;
		short expwayCode, inhibition, picCode, flashing;
		int catLabel, tidSeqNo;
		String line1, line2, line1a, line2a;

		log.debug("DB_VMS_Lib.retrieveTID() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select EXPWAY_CODE,CATEGORY_LABEL,TID_SEQ_NO, INHIBITION, LINE1, LINE2, "
					+ "LINE1A, LINE2A, PIC_CODE, FLASHING from DBO.TID_LIBRARY ";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();

			LinkedList<T_TID> vtr = new LinkedList<T_TID>();
			while (rs.next()) {
				expwayCode = rs.getShort("EXPWAY_CODE");
				catLabel = rs.getInt("CATEGORY_LABEL");
				tidSeqNo = rs.getInt("TID_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");
				line1 = GlobalVars.ChangeNull(rs.getString("LINE1"));
				line2 = GlobalVars.ChangeNull(rs.getString("LINE2"));
				line1a = GlobalVars.ChangeNull(rs.getString("LINE1A"));
				line2a = GlobalVars.ChangeNull(rs.getString("LINE2A"));
				picCode = rs.getShort("PIC_CODE");
				flashing = rs.getShort("FLASHING");
				T_TID tidLib = new T_TID(expwayCode, catLabel, inhibition, tidSeqNo, line1, line2, line1a, line2a,
						picCode, flashing);
				vtr.add(tidLib);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new T_TID[0]);
			} else {
				returnStruct = new T_TID[0];
			}
			log.debug("DB_VMS_Lib.retrieveTID() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end retrieveTID()

	/**
	 * Retrieves all TMD messages for the given expressway & category
	 * 
	 * @param expressway The expressway of interest
	 * @param category   The cateogry of interest
	 * @return An array of TMD messages
	 * @throws SQLException
	 */
	public static T_TMD[] retrieveTMD(int expressway, int category) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		T_TMD[] returnStruct = null;
		short expwayCode, inhibition, picCode, flashing;
		int catLabel, tmdSeqNo;
		String line1, line2, line1a, line2a;

		log.debug("DB_VMS_Lib.retrieveTMD() START");
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select EXPWAY_CODE,CATEGORY_LABEL,TMD_SEQ_NO, INHIBITION, LINE1, LINE2, "
					+ "LINE1A, LINE2A, PIC_CODE, FLASHING from DBO.TMD_LIBRARY "
					+ "where EXPWAY_CODE=? AND CATEGORY_LABEL=? ORDER BY TMD_SEQ_NO";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, expressway);
			pstmt.setInt(2, category);
			rs = pstmt.executeQuery();

			LinkedList<T_TMD> vtr = new LinkedList<T_TMD>();
			while (rs.next()) {
				expwayCode = rs.getShort("EXPWAY_CODE");
				catLabel = rs.getInt("CATEGORY_LABEL");
				tmdSeqNo = rs.getInt("TMD_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");
				line1 = GlobalVars.ChangeNull(rs.getString("LINE1"));
				line2 = GlobalVars.ChangeNull(rs.getString("LINE2"));
				line1a = GlobalVars.ChangeNull(rs.getString("LINE1A"));
				line2a = GlobalVars.ChangeNull(rs.getString("LINE2A"));
				picCode = rs.getShort("PIC_CODE");
				flashing = rs.getShort("FLASHING");

				T_TMD tmdLib = new T_TMD(expwayCode, catLabel, inhibition, tmdSeqNo, line1, line2, line1a, line2a,
						picCode, flashing);

				vtr.add(tmdLib);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new T_TMD[0]);
			} else {
				returnStruct = new T_TMD[0];
			}
			log.debug("DB_VMS_Lib.retrieveTMD() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end retrieveTMD()

	/**
	 * Gets all TMDs
	 * 
	 * @return list of TMDs
	 * @throws SQLException
	 */
	public static T_TMD[] retrieveTMD() throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		T_TMD[] returnStruct = null;
		short expwayCode, inhibition, picCode, flashing;
		int catLabel, tmdSeqNo;
		String line1, line2, line1a, line2a;

		log.debug("DB_VMS_Lib.retrieveTMD() START");
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select EXPWAY_CODE,CATEGORY_LABEL,TMD_SEQ_NO, INHIBITION, LINE1, LINE2, "
					+ "LINE1A, LINE2A, PIC_CODE, FLASHING from DBO.TMD_LIBRARY ";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();

			LinkedList<T_TMD> vtr = new LinkedList<T_TMD>();
			while (rs.next()) {
				expwayCode = rs.getShort("EXPWAY_CODE");
				catLabel = rs.getInt("CATEGORY_LABEL");
				tmdSeqNo = rs.getInt("TMD_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");
				line1 = GlobalVars.ChangeNull(rs.getString("LINE1"));
				line2 = GlobalVars.ChangeNull(rs.getString("LINE2"));
				line1a = GlobalVars.ChangeNull(rs.getString("LINE1A"));
				line2a = GlobalVars.ChangeNull(rs.getString("LINE2A"));
				picCode = rs.getShort("PIC_CODE");
				flashing = rs.getShort("FLASHING");

				T_TMD tmdLib = new T_TMD(expwayCode, catLabel, inhibition, tmdSeqNo, line1, line2, line1a, line2a,
						picCode, flashing);

				vtr.add(tmdLib);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new T_TMD[0]);
			} else {
				returnStruct = new T_TMD[0];
			}
			log.debug("DB_VMS_Lib.retrieveTMD() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end retrieveTMD()

	/**
	 * Retrieves all TTD messages for the given expressway & category
	 * 
	 * @param expressway The expressway of interest
	 * @param category   The cateogry of interest
	 * @return An array of TTD messages
	 * @throws SQLException
	 */
	public static T_TTD[] retrieveTTD(int expressway, int category) throws SQLException {
		// retrieves all the messages for this expressway and this category from
		// table <VMS_type>_LIBRARY;
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_TTD[] returnStruct = null;
		short expwayCode, inhibition;
		int catLabel, ttdSeqNo;
		String line1, line1a, line1b;

		log.debug("DB_VMS_Lib.retrieveTTD() START");
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select EXPWAY_CODE,CATEGORY_LABEL,TTD_SEQ_NO, INHIBITION, LINE1, LINE1A, "
					+ "LINE1B from DBO.TTD_LIBRARY " + "where EXPWAY_CODE=? AND CATEGORY_LABEL=? ORDER BY TTD_SEQ_NO";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, expressway);
			pstmt.setInt(2, category);
			rs = pstmt.executeQuery();
			LinkedList<T_TTD> vtr = new LinkedList<T_TTD>();
			while (rs.next()) {
				expwayCode = rs.getShort("EXPWAY_CODE");
				catLabel = rs.getInt("CATEGORY_LABEL");
				ttdSeqNo = rs.getInt("TTD_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");
				line1 = GlobalVars.ChangeNull(rs.getString("LINE1"));
				line1a = GlobalVars.ChangeNull(rs.getString("LINE1A"));
				line1b = GlobalVars.ChangeNull(rs.getString("LINE1B"));
				T_TTD ttdLib = new T_TTD(expwayCode, catLabel, inhibition, ttdSeqNo, line1, line1a, line1b);
				vtr.add(ttdLib);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new T_TTD[0]);
			} else {
				returnStruct = new T_TTD[0];
			}
			log.debug("DB_VMS_Lib.retrieveTTD() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end retrieveTTD()

	/**
	 * Gets all TTDs
	 * 
	 * @return list of TTDs
	 * @throws SQLException
	 */
	public static T_TTD[] retrieveTTD() throws SQLException {
		// retrieves all the messages for this expressway and this category from
		// table <VMS_type>_LIBRARY;
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_TTD[] returnStruct = null;
		short expwayCode, inhibition;
		int catLabel, ttdSeqNo;
		String line1, line1a, line1b;

		log.debug("DB_VMS_Lib.retrieveTTD() START");
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select EXPWAY_CODE,CATEGORY_LABEL,TTD_SEQ_NO, INHIBITION, LINE1, LINE1A, "
					+ "LINE1B from DBO.TTD_LIBRARY ";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			LinkedList<T_TTD> vtr = new LinkedList<T_TTD>();
			while (rs.next()) {
				expwayCode = rs.getShort("EXPWAY_CODE");
				catLabel = rs.getInt("CATEGORY_LABEL");
				ttdSeqNo = rs.getInt("TTD_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");
				line1 = GlobalVars.ChangeNull(rs.getString("LINE1"));
				line1a = GlobalVars.ChangeNull(rs.getString("LINE1A"));
				line1b = GlobalVars.ChangeNull(rs.getString("LINE1B"));
				T_TTD ttdLib = new T_TTD(expwayCode, catLabel, inhibition, ttdSeqNo, line1, line1a, line1b);
				vtr.add(ttdLib);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new T_TTD[0]);
			} else {
				returnStruct = new T_TTD[0];
			}
			log.debug("DB_VMS_Lib.retrieveTTD() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end retrieveTTD()

	/**
	 * Updates default message n VMS_DEFAULT_MSG table
	 * 
	 * @param eqtID   The equipment ID's message to change
	 * @param message The new message
	 * @return The number of rows changed
	 * @throws SQLException
	 */
	public static int updateDefaultMsg(String eqtID, String message) throws SQLException {
		try {
			if (GlobalVars.isPlatformMode()) {
				int count = _updateDefaultMsg(eqtID, message, false);
//				try {
//					_updateDefaultMsg(eqtID, message, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
				return count;
			} else {
				return 0;
			}
		} catch (SQLException e) {
			throw e;
		}
	}

	public static int _updateDefaultMsg(String eqtID, String message, boolean isFallbackDB) throws SQLException {
		log.debug("DB_VMS_Lib.updateDefaultMsg() START");

		String update;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;
		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return count;
			}
			update = "update DBO.VMS_DEFAULT_MSG set " + "DEFAULT_MSG = ? " + "where EQUIP_ID = ?";
			pstmt = conn.prepareStatement(update);
			pstmt.setString(1, message);
			pstmt.setString(2, eqtID);
			count = pstmt.executeUpdate();

			log.debug("DB_VMS_Lib.updateDefaultMsg() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);

			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);

			}
		}
		return count;
	} // end updateDefaultMsg()

	/**
	 * Retrieves the default message given the Eqt ID
	 * 
	 * @param eqtID The Eqt to obtain the default message
	 * @return The default message or null if not found
	 * @throws SQLException
	 */
	public static String retrieveDefaultMsg(String eqtID) throws SQLException {
		log.debug("DB_VMS_Lib.retrieveDefaultMsg() START");

		final String query = "select DEFAULT_MSG from DBO.VMS_DEFAULT_MSG where EQUIP_ID = ?";
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		String message = null;

		try {
			conn = DB_Connection.getOperationConnection();

			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, eqtID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				message = GlobalVars.ChangeNull(rs.getString("DEFAULT_MSG"));
			}
			return message;
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	} // end retrieveDefaultMsg

	public static Vector<VMSMsg> retrieveDefaultMsg(String vmsType, int ewayCode) throws SQLException {
		String query;
		boolean isEA = false;
		boolean isPGS = false;

		if (vmsType.startsWith("ST_")) {
			vmsType = vmsType.substring(vmsType.indexOf('_') + 1);

			query = "select A.equip_id, A.default_msg from DBO.VMS_DEFAULT_MSG A, "
					+ "(select eway_code, eqt_id from gisdbo.gis_st_vms where eway_code = ? "
					+ "union select eway_code, eqt_id from gisdbo.gis_st_tun_vms where eway_code = ?) B "
					+ "where UPPER(A.equip_id) like '%" + vmsType.toUpperCase() + "%' and (A.equip_id = B.eqt_id)";

		} else if (vmsType.equalsIgnoreCase("CVMS") || vmsType.equalsIgnoreCase("RVMS")) {
			isEA = true;
			isPGS = false;
			query = "select A.equip_id, A.default_msg from DBO.VMS_DEFAULT_MSG A, gisdbo.gis_ea_vms B"
					+ " where B.eac_code = ? and UPPER(A.equip_id) like '%" + vmsType.toUpperCase()
					+ "%' and (A.equip_id = B.eqt_id)";
		} else if (vmsType.equalsIgnoreCase("VMS1") || vmsType.equalsIgnoreCase("VMS2")) {
			isEA = true;
			isPGS = true;
			query = "select A.equip_id, A.default_msg from DBO.VMS_DEFAULT_MSG A, pgs_equipment B "
					+ "where B.AREA_ID= ? and UPPER(A.equip_id) like '%" + vmsType.toUpperCase()
					+ "%' and (A.equip_id = B.eqpt_code)";
		}

		else {
			query = "select A.equip_id, A.default_msg from DBO.VMS_DEFAULT_MSG A, "
					+ "(select eway_code, eqt_id from gisdbo.gis_vms_attr where eway_code = ? "
					+ "union select eway_code, eqt_id from gisdbo.gis_tun_vms_attr where eway_code = ?) B "
					+ "where UPPER(A.equip_id) like '%" + vmsType.toUpperCase() + "%' and (A.equip_id = B.eqt_id)";

		}
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		String message = "";
		String equipID = "";
		Vector<VMSMsg> vtr = new Vector<VMSMsg>();

		try {

			conn = DB_Connection.getOperationConnection();

			pstmt = conn.prepareStatement(query);
			if (!isPGS)
				pstmt.setInt(1, ewayCode);
			else
				pstmt.setString(1, String.valueOf(ewayCode));
			if (!isEA)
				pstmt.setInt(2, ewayCode);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				message = ChangeNull(rs.getString("DEFAULT_MSG"));
				equipID = ChangeNull(rs.getString("EQUIP_ID"));
				vtr.add(new VMSMsg(equipID, message));
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(rs);
			DB_Connection.close(conn);
		}

		return vtr;
	} // end retrieveDefaultMsg

	/**
	 * Inserts TID if the expressway code and category matches
	 * 
	 * @param expressway the expressway code of interest
	 * @param category   the category of interest
	 * @param tidmsg_lst The structure containing the TID
	 * @return The number of TIDs inserted.
	 * @throws SQLException
	 */
	public static int insertTID(short expressway, int category, itransport.T_TID[] tidmsg_lst) throws SQLException {
		log.debug("DB_VMS_Lib.insertTID() START");

		String update;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			update = "insert into DBO.TID_LIBRARY (TID_SEQ_NO, EXPWAY_CODE, CATEGORY_LABEL, INHIBITION, "
					+ "LINE1, LINE2, LINE1A, LINE2A, PIC_CODE, FLASHING) values (?,?,?,?,?,?,?,?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < tidmsg_lst.length; i++) {
				pstmt.setInt(1, tidmsg_lst[i].seq_No);
				pstmt.setInt(2, tidmsg_lst[i].expway_code);
				pstmt.setInt(3, tidmsg_lst[i].category_label);
				pstmt.setInt(4, tidmsg_lst[i].Inhibition);
				pstmt.setString(5, tidmsg_lst[i].Line1);
				pstmt.setString(6, tidmsg_lst[i].Line2);
				pstmt.setString(7, tidmsg_lst[i].Line1A);
				pstmt.setString(8, tidmsg_lst[i].Line2A);
				pstmt.setShort(9, tidmsg_lst[i].GraphicCode);
				pstmt.setShort(10, tidmsg_lst[i].Flashing);
				// insert if expressway code and category label are the same.
				if ((tidmsg_lst[i].expway_code == expressway) && (tidmsg_lst[i].category_label == category)) {
					count += pstmt.executeUpdate();
				}
			}
			log.debug("DB_VMS_Lib.insertTID() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	} // end insertTID()

	/**
	 * Removes TID for expressway code and category
	 * 
	 * @param expressway The expressway code to remove
	 * @param category   The category to remove
	 * @return The number of TIDs removed
	 * @throws SQLException
	 */
	public static int removeTID(short expressway, int category) throws SQLException {
		log.debug("DB_VMS_Lib.removeTID() START");

		String update;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			update = "delete from DBO.TID_LIBRARY where EXPWAY_CODE=? AND CATEGORY_LABEL= ?";
			pstmt = conn.prepareStatement(update);
			pstmt.setShort(1, expressway);
			pstmt.setInt(2, category);
			count = pstmt.executeUpdate();
			log.debug("DB_VMS_Lib.removeTID() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	} // end removeTID()

	public static int replaceTID(short expressway, int category, itransport.T_TID[] tidmsg_lst) throws SQLException {
		log.debug("DB_VMS_Lib.replaceTID() START");

		final String update = "insert into DBO.TID_LIBRARY (TID_SEQ_NO, EXPWAY_CODE, "
				+ "CATEGORY_LABEL, INHIBITION, LINE1, LINE2, LINE1A, LINE2A, PIC_CODE, "
				+ "FLASHING) values (?,?,?,?,?,?,?,?,?,?)";
		final String delete = "delete from DBO.TID_LIBRARY where " + "EXPWAY_CODE=? AND CATEGORY_LABEL= ?";

		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			DB_Connection.setAutoCommit(conn, false);
			// execute delete
			pstmt = conn.prepareStatement(delete);
			pstmt.setShort(1, expressway);
			pstmt.setInt(2, category);
			count += pstmt.executeUpdate();
			pstmt.close();
			// execute insert
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < tidmsg_lst.length; i++) {
				pstmt.setInt(1, tidmsg_lst[i].seq_No);
				pstmt.setInt(2, tidmsg_lst[i].expway_code);
				pstmt.setInt(3, tidmsg_lst[i].category_label);
				pstmt.setInt(4, tidmsg_lst[i].Inhibition);
				pstmt.setString(5, tidmsg_lst[i].Line1);
				pstmt.setString(6, tidmsg_lst[i].Line2);
				pstmt.setString(7, tidmsg_lst[i].Line1A);
				pstmt.setString(8, tidmsg_lst[i].Line2A);
				pstmt.setShort(9, tidmsg_lst[i].GraphicCode);
				pstmt.setShort(10, tidmsg_lst[i].Flashing);
				// insert if expressway code and category label are the same.
				if ((tidmsg_lst[i].expway_code == expressway) && (tidmsg_lst[i].category_label == category)) {
					count += pstmt.executeUpdate();
				}
			}
			DB_Connection.commit(conn);
			log.debug("DB_VMS_Lib.replaceTID() END");
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	} // end replaceTID()

	public static void replaceCVMSLibraryInDB(short eac_code, int category, itransport.T_CVMS[] cvmsmsg_lst)
			throws SQLException {

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {

			conn = DB_Connection.getOperationConnection(false);

			final String delete = "delete from DBO.CVMS_LIBRARY where " + "EAC_ID=? AND CATEGORY_LABEL= ?";

			// execute delete
			pstmt = conn.prepareStatement(delete);
			pstmt.setShort(1, eac_code);
			pstmt.setInt(2, category);
			pstmt.executeUpdate();
			pstmt.close();

			insertCVMSLibraryInDB(conn, cvmsmsg_lst);
			DB_Connection.commit(conn);

		} finally {
			DB_Connection.rollback(conn);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

	}

	public static void updateCVMSLibraryInDB(itransport.T_CVMS[] cvmsmsg_lst) throws SQLException {

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {

			conn = DB_Connection.getOperationConnection(false);

			final String delete = "delete from DBO.CVMS_LIBRARY where " + "EAC_ID=? AND CATEGORY_LABEL= ?";

			// execute delete
			pstmt = conn.prepareStatement(delete);
			for (int i = 0; i < cvmsmsg_lst.length; i++) {
				pstmt.setInt(1, cvmsmsg_lst[i].eac_code);
				pstmt.setInt(2, cvmsmsg_lst[i].category_label);
				// insert if expressway code and category label are the same.
				pstmt.addBatch();
			}
			pstmt.executeBatch();
			pstmt.close();

			insertCVMSLibraryInDB(conn, cvmsmsg_lst);
			DB_Connection.commit(conn);

		} finally {
			DB_Connection.rollback(conn);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

	}

	public static void insertCVMSLibraryInDB(Connection conn, itransport.T_CVMS[] cvmsmsg_lst) throws SQLException {

		final String update = "insert into DBO.CVMS_LIBRARY (CVMS_SEQ_NO, EAC_ID, "
				+ "CATEGORY_LABEL, INHIBITION, LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6, "
				+ "PIC_CODE_1, PIC_CODE_2, PIC_CODE_3,"
				+ "FLASHING, LINE_COLOR_1, LINE_COLOR_2, LINE_COLOR_3,LINE_COLOR_4,LINE_COLOR_5,LINE_COLOR_6,"
				+ "TEMPLATE_ID,  DISPLAY_MODE, TOGGLE_MODE, PIC_CODE_4, PIC_CODE_5) " + "values (?,?,"
				+ "?,?,?,?,?,?,?,?," + "?,?,?," + "?,?,?,?,?,?,?," + "?,?,?,?,?)";

		PreparedStatement pstmt = null;
		try {
			// execute insert
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < cvmsmsg_lst.length; i++) {
				pstmt.setInt(1, cvmsmsg_lst[i].seq_No);
				pstmt.setInt(2, cvmsmsg_lst[i].eac_code);
				pstmt.setInt(3, cvmsmsg_lst[i].category_label);
				pstmt.setInt(4, cvmsmsg_lst[i].Inhibition);
				pstmt.setString(5, cvmsmsg_lst[i].Line1);
				pstmt.setString(6, cvmsmsg_lst[i].Line2);
				pstmt.setString(7, cvmsmsg_lst[i].Line3);
				pstmt.setString(8, cvmsmsg_lst[i].Line4);
				pstmt.setString(9, cvmsmsg_lst[i].Line5);
				pstmt.setString(10, cvmsmsg_lst[i].Line6);
				pstmt.setShort(11, cvmsmsg_lst[i].PicCode1);
				pstmt.setShort(12, cvmsmsg_lst[i].PicCode2);
				pstmt.setShort(13, cvmsmsg_lst[i].PicCode3);
				pstmt.setShort(14, cvmsmsg_lst[i].Flashing);
				pstmt.setString(15, cvmsmsg_lst[i].LineColor1);
				pstmt.setString(16, cvmsmsg_lst[i].LineColor2);
				pstmt.setString(17, cvmsmsg_lst[i].LineColor3);
				pstmt.setString(18, cvmsmsg_lst[i].LineColor4);
				pstmt.setString(19, cvmsmsg_lst[i].LineColor5);
				pstmt.setString(20, cvmsmsg_lst[i].LineColor6);
				pstmt.setInt(21, cvmsmsg_lst[i].templateId);
				pstmt.setByte(22, cvmsmsg_lst[i].DisplayMode);
				pstmt.setByte(23, cvmsmsg_lst[i].ToggleMode);
				pstmt.setShort(24, cvmsmsg_lst[i].PicCode4);
				pstmt.setShort(25, cvmsmsg_lst[i].PicCode5);
				// insert if expressway code and category label are the same.
				pstmt.addBatch();
			}
			pstmt.executeBatch();

		} finally {
			DB_Connection.close(pstmt);
		}
	}

	public static void replaceRVMSLibraryInDB(short eac_code, int category, itransport.T_RVMS[] rvmsmsg_lst)
			throws SQLException {

		PreparedStatement pstmt = null;
		Connection conn = null;

		try {
			conn = DB_Connection.getOperationConnection(false);

			final String delete = "delete from DBO.RVMS_LIBRARY where " + "EAC_ID=? AND CATEGORY_LABEL= ?";

			// execute delete
			pstmt = conn.prepareStatement(delete);
			pstmt.setShort(1, eac_code);
			pstmt.setInt(2, category);
			pstmt.executeUpdate();

			insertRVMSLibraryInDB(conn, rvmsmsg_lst);
			DB_Connection.commit(conn);

		} finally {
			DB_Connection.rollback(conn);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void updateRVMSLibraryInDB(itransport.T_RVMS[] rvmsmsg_lst) throws SQLException {

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {

			conn = DB_Connection.getOperationConnection(false);

			final String delete = "delete from DBO.RVMS_LIBRARY where " + "EAC_ID=? AND CATEGORY_LABEL= ?";

			// execute delete
			pstmt = conn.prepareStatement(delete);
			for (int i = 0; i < rvmsmsg_lst.length; i++) {
				pstmt.setInt(1, rvmsmsg_lst[i].eac_code);
				pstmt.setInt(2, rvmsmsg_lst[i].category_label);
				// insert if expressway code and category label are the same.
				pstmt.addBatch();
			}
			pstmt.executeBatch();

			insertRVMSLibraryInDB(conn, rvmsmsg_lst);
			DB_Connection.commit(conn);

		} finally {
			DB_Connection.rollback(conn);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void insertRVMSLibraryInDB(Connection conn, itransport.T_RVMS[] rvmsmsg_lst) throws SQLException {

		final String update = "insert into DBO.RVMS_LIBRARY (RVMS_SEQ_NO, EAC_ID, CATEGORY_LABEL, INHIBITION, "
				+ "LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6, "
				+ "PIC_CODE_1, PIC_CODE_2, PIC_CODE_3, PIC_CODE_4, PIC_CODE_5, "
				+ "FLASHING, LINE_COLOR_1, LINE_COLOR_2, LINE_COLOR_3,LINE_COLOR_4,LINE_COLOR_5,LINE_COLOR_6,"
				+ "TEMPLATE_ID,  DISPLAY_MODE, TOGGLE_MODE) " + "values (?,?,?,?," + "?,?,?,?,?,?," + "?,?,?,?,?,"
				+ "?,?,?,?,?,?,?," + "?,?,?)";

		// execute insert
		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < rvmsmsg_lst.length; i++) {
				pstmt.setInt(1, rvmsmsg_lst[i].seq_No);
				pstmt.setInt(2, rvmsmsg_lst[i].eac_code);
				pstmt.setInt(3, rvmsmsg_lst[i].category_label);
				pstmt.setInt(4, rvmsmsg_lst[i].Inhibition);
				pstmt.setString(5, rvmsmsg_lst[i].Line1);
				pstmt.setString(6, rvmsmsg_lst[i].Line2);
				pstmt.setString(7, rvmsmsg_lst[i].Line3);
				pstmt.setString(8, rvmsmsg_lst[i].Line4);
				pstmt.setString(9, rvmsmsg_lst[i].Line5);
				pstmt.setString(10, rvmsmsg_lst[i].Line6);
				pstmt.setShort(11, rvmsmsg_lst[i].PicCode1);
				pstmt.setShort(12, rvmsmsg_lst[i].PicCode2);
				pstmt.setShort(13, rvmsmsg_lst[i].PicCode3);
				pstmt.setShort(14, rvmsmsg_lst[i].PicCode4);
				pstmt.setShort(15, rvmsmsg_lst[i].PicCode5);
				pstmt.setShort(16, rvmsmsg_lst[i].Flashing);
				pstmt.setString(17, rvmsmsg_lst[i].LineColor1);
				pstmt.setString(18, rvmsmsg_lst[i].LineColor2);
				pstmt.setString(19, rvmsmsg_lst[i].LineColor3);
				pstmt.setString(20, rvmsmsg_lst[i].LineColor4);
				pstmt.setString(21, rvmsmsg_lst[i].LineColor5);
				pstmt.setString(22, rvmsmsg_lst[i].LineColor6);
				pstmt.setInt(23, rvmsmsg_lst[i].templateId);
				pstmt.setByte(24, rvmsmsg_lst[i].DisplayMode);
				pstmt.setByte(25, rvmsmsg_lst[i].ToggleMode);
				// insert if expressway code and category label are the same.
				pstmt.addBatch();
			}
			pstmt.executeBatch();

		} finally {
			DB_Connection.close(pstmt);
		}
	}

	public static void replaceVMS1LibraryInDB(short eac_code, int category, itransport.T_VMS1[] vmsmsg_lst)
			throws SQLException {

		PreparedStatement pstmt = null;
		Connection conn = null;

		try {
			conn = DB_Connection.getOperationConnection(false);

			final String delete = "delete from DBO.PGS_VMS1_LIBRARY where " + "AREA_ID=? AND CATEGORY_LABEL= ?";

			// execute delete
			pstmt = conn.prepareStatement(delete);
			pstmt.setShort(1, eac_code);
			pstmt.setInt(2, category);
			pstmt.executeUpdate();

			insertVMS1LibraryInDB(conn, vmsmsg_lst);
			DB_Connection.commit(conn);

		} finally {
			DB_Connection.rollback(conn);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void updateVMS1LibraryInDB(itransport.T_VMS1[] vmsmsg_lst) throws SQLException {

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {

			conn = DB_Connection.getOperationConnection(false);

			final String delete = "delete from DBO.PGS_VMS1_LIBRARY where "
					+ "VMS1_SEQ_NO=? AND AREA_ID=? AND CATEGORY_LABEL= ?";

			// execute delete
			pstmt = conn.prepareStatement(delete);
			for (int i = 0; i < vmsmsg_lst.length; i++) {
				pstmt.setInt(2, vmsmsg_lst[i].area_code);
				pstmt.setInt(3, vmsmsg_lst[i].category_label);
				// insert if expressway code and category label are the same.
				pstmt.addBatch();
			}
			pstmt.executeBatch();

			insertVMS1LibraryInDB(conn, vmsmsg_lst);
			DB_Connection.commit(conn);

		} finally {
			DB_Connection.rollback(conn);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void insertVMS1LibraryInDB(Connection conn, itransport.T_VMS1[] vmsmsg_lst) throws SQLException {

		final String update = "insert into DBO.PGS_VMS1_LIBRARY (VMS1_SEQ_NO, AREA_ID, CATEGORY_LABEL, INHIBITION, "
				+ "LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6) " + "values (?,?,?,?," + "?,?,?,?,?,?)";

		PreparedStatement pstmt = null;

		try {
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < vmsmsg_lst.length; i++) {
				pstmt.setInt(1, vmsmsg_lst[i].seq_No);
				pstmt.setInt(2, vmsmsg_lst[i].area_code);
				pstmt.setInt(3, vmsmsg_lst[i].category_label);
				pstmt.setInt(4, vmsmsg_lst[i].Inhibition);
				pstmt.setString(5, vmsmsg_lst[i].Line1);
				pstmt.setString(6, vmsmsg_lst[i].Line2);
				pstmt.setString(7, vmsmsg_lst[i].Line3);
				pstmt.setString(8, vmsmsg_lst[i].Line4);
				pstmt.setString(9, vmsmsg_lst[i].Line5);
				pstmt.setString(10, vmsmsg_lst[i].Line6);
				pstmt.addBatch();
			}
			pstmt.executeBatch();
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	public static void updateVMS2LibraryInDB(itransport.T_VMS2[] vmsmsg_lst) throws SQLException {

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {

			conn = DB_Connection.getOperationConnection(false);

			final String delete = "delete from DBO.PGS_VMS2_LIBRARY where " + "AND AREA_ID=? AND CATEGORY_LABEL= ?";

			// execute delete
			pstmt = conn.prepareStatement(delete);
			for (int i = 0; i < vmsmsg_lst.length; i++) {
				pstmt.setInt(1, vmsmsg_lst[i].area_code);
				pstmt.setInt(2, vmsmsg_lst[i].category_label);
				// insert if expressway code and category label are the same.
				pstmt.addBatch();
			}
			pstmt.executeBatch();

			insertVMS2LibraryInDB(conn, vmsmsg_lst);
			DB_Connection.commit(conn);

		} finally {
			DB_Connection.rollback(conn);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void replaceVMS2LibraryInDB(short eac_code, int category, itransport.T_VMS2[] vmsmsg_lst)
			throws SQLException {

		PreparedStatement pstmt = null;
		Connection conn = null;

		try {
			conn = DB_Connection.getOperationConnection(false);

			final String delete = "delete from DBO.PGS_VMS2_LIBRARY where " + "AREA_ID=? AND CATEGORY_LABEL= ?";

			// execute delete
			pstmt = conn.prepareStatement(delete);
			pstmt.setShort(1, eac_code);
			pstmt.setInt(2, category);
			pstmt.executeUpdate();

			insertVMS2LibraryInDB(conn, vmsmsg_lst);
			DB_Connection.commit(conn);

		} finally {
			DB_Connection.rollback(conn);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static void insertVMS2LibraryInDB(Connection conn, itransport.T_VMS2[] vmsmsg_lst) throws SQLException {

		final String update = "insert into DBO.PGS_VMS2_LIBRARY (VMS2_SEQ_NO, AREA_ID, CATEGORY_LABEL, INHIBITION, "
				+ "LINE_1, LINE_2, LINE_3) " + "values (?,?,?,?," + "?,?,?)";

		PreparedStatement pstmt = null;

		try {
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < vmsmsg_lst.length; i++) {
				pstmt.setInt(1, vmsmsg_lst[i].seq_No);
				pstmt.setInt(2, vmsmsg_lst[i].area_code);
				pstmt.setInt(3, vmsmsg_lst[i].category_label);
				pstmt.setInt(4, vmsmsg_lst[i].Inhibition);
				pstmt.setString(5, vmsmsg_lst[i].Line1);
				pstmt.setString(6, vmsmsg_lst[i].Line2);
				pstmt.setString(7, vmsmsg_lst[i].Line3);
				pstmt.addBatch();
			}
			pstmt.executeBatch();
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	/**
	 * Inserts TMD if the expressway code and category matches
	 * 
	 * @param expressway the expressway code of interest
	 * @param category   the category of interest
	 * @param tmdmsg_lst The structure containing the TMD
	 * @return The number of TMDs inserted.
	 * @throws SQLException
	 */
	public static int insertTMD(short expressway, int category, itransport.T_TMD[] tmdmsg_lst) throws SQLException {
		log.debug("DB_VMS_Lib.insertTMD() START");

		String update;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			update = "insert into DBO.TMD_LIBRARY (TMD_SEQ_NO, EXPWAY_CODE, CATEGORY_LABEL, INHIBITION, "
					+ "LINE1, LINE2, LINE1A, LINE2A, PIC_CODE, FLASHING) values (?,?,?,?,?,?,?,?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < tmdmsg_lst.length; i++) {
				pstmt.setInt(1, tmdmsg_lst[i].seq_No);
				pstmt.setInt(2, tmdmsg_lst[i].expway_code);
				pstmt.setInt(3, tmdmsg_lst[i].category_label);
				pstmt.setInt(4, tmdmsg_lst[i].Inhibition);
				pstmt.setString(5, tmdmsg_lst[i].Line1);
				pstmt.setString(6, tmdmsg_lst[i].Line2);
				pstmt.setString(7, tmdmsg_lst[i].Line1A);
				pstmt.setString(8, tmdmsg_lst[i].Line2A);
				pstmt.setShort(9, tmdmsg_lst[i].GraphicCode);
				pstmt.setShort(10, tmdmsg_lst[i].Flashing);
				// insert if expressway code and category label are the same.
				if ((tmdmsg_lst[i].expway_code == expressway) && (tmdmsg_lst[i].category_label == category)) {
					count += pstmt.executeUpdate();
				}
			}
			log.debug("DB_VMS_Lib.insertTMD() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	} // end insertTMD

	/**
	 * Removes TMD for expressway code and category
	 * 
	 * @param expressway The expressway code to remove
	 * @param category   The category to remove
	 * @return The number of TMDs removed
	 * @throws SQLException
	 */
	public static int removeTMD(short expressway, int category) throws SQLException {
		log.debug("DB_VMS_Lib.removeTMD() START");

		String update;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			conn = DB_Connection.getOperationConnection();
			update = "delete from DBO.TMD_LIBRARY where EXPWAY_CODE=? AND CATEGORY_LABEL=?";
			pstmt = conn.prepareStatement(update);
			pstmt.setShort(1, expressway);
			pstmt.setInt(2, category);
			count = pstmt.executeUpdate();
			log.debug("DB_VMS_Lib.removeTMD() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	} // end removeTMD()

	public static int replaceTMD(short expressway, int category, itransport.T_TMD[] tmdmsg_lst) throws SQLException {
		log.debug("DB_VMS_Lib.replaceTMD() START");

		final String update = "insert into DBO.TMD_LIBRARY (TMD_SEQ_NO, EXPWAY_CODE, "
				+ "CATEGORY_LABEL, INHIBITION, LINE1, LINE2, LINE1A, LINE2A, PIC_CODE, "
				+ "FLASHING) values (?,?,?,?,?,?,?,?,?,?)";
		final String delete = "delete from DBO.TMD_LIBRARY where " + "EXPWAY_CODE=? AND CATEGORY_LABEL=?";

		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			DB_Connection.setAutoCommit(conn, false);
			// execute delete
			pstmt = conn.prepareStatement(delete);
			pstmt.setShort(1, expressway);
			pstmt.setInt(2, category);
			count += pstmt.executeUpdate();
			pstmt.close();

			// execute insert
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < tmdmsg_lst.length; i++) {
				pstmt.setInt(1, tmdmsg_lst[i].seq_No);
				pstmt.setInt(2, tmdmsg_lst[i].expway_code);
				pstmt.setInt(3, tmdmsg_lst[i].category_label);
				pstmt.setInt(4, tmdmsg_lst[i].Inhibition);
				pstmt.setString(5, tmdmsg_lst[i].Line1);
				pstmt.setString(6, tmdmsg_lst[i].Line2);
				pstmt.setString(7, tmdmsg_lst[i].Line1A);
				pstmt.setString(8, tmdmsg_lst[i].Line2A);
				pstmt.setShort(9, tmdmsg_lst[i].GraphicCode);
				pstmt.setShort(10, tmdmsg_lst[i].Flashing);
				// insert if expressway code and category label are the same.
				if ((tmdmsg_lst[i].expway_code == expressway) && (tmdmsg_lst[i].category_label == category)) {
					count += pstmt.executeUpdate();
				}
			}
			DB_Connection.commit(conn);
			log.debug("DB_VMS_Lib.replaceTMD() END");
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	} // end replaceTMD

	/**
	 * Inserts TED if the expressway code and category matches
	 * 
	 * @param expressway the expressway code of interest
	 * @param category   the category of interest
	 * @param tedmsg_lst The structure containing the TED
	 * @return The number of TEDs inserted.
	 * @throws SQLException
	 */
	public static int insertTED(short expressway, int category, itransport.T_TED[] tedmsg_lst) throws SQLException {
		log.debug("DB_VMS_Lib.insertTED() START");

		String update;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			conn = DB_Connection.getOperationConnection();
			update = "insert into DBO.TED_LIBRARY (TED_SEQ_NO, EXPWAY_CODE, CATEGORY_LABEL, INHIBITION, "
					+ "LINE1, LINE2, LINE3, LINE1A, LINE2A, LINE3A) values (?,?,?,?,?,?,?,?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < tedmsg_lst.length; i++) {
				pstmt.setInt(1, tedmsg_lst[i].seq_No);
				pstmt.setInt(2, tedmsg_lst[i].expway_code);
				pstmt.setInt(3, tedmsg_lst[i].category_label);
				pstmt.setInt(4, tedmsg_lst[i].Inhibition);
				pstmt.setString(5, tedmsg_lst[i].Line1);
				pstmt.setString(6, tedmsg_lst[i].Line2);
				pstmt.setString(7, tedmsg_lst[i].Line3);
				pstmt.setString(8, tedmsg_lst[i].Line1A);
				pstmt.setString(9, tedmsg_lst[i].Line2A);
				pstmt.setString(10, tedmsg_lst[i].Line3A);
				// insert if expressway code and category label are the same.
				if ((tedmsg_lst[i].expway_code == expressway) && (tedmsg_lst[i].category_label == category)) {
					count += pstmt.executeUpdate();
				}
			}
			log.debug("DB_VMS_Lib.insertTED() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	} // end insertTED()

	/**
	 * Removes TED for expressway code and category
	 * 
	 * @param expressway The expressway code to remove
	 * @param category   The category to remove
	 * @return The number of TEDs removed
	 * @throws SQLException
	 */
	public static int removeTED(short expressway, int category) throws SQLException {
		log.debug("DB_VMS_Lib.removeTED() START");

		String update;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			conn = DB_Connection.getOperationConnection();
			update = "delete from DBO.TED_LIBRARY where EXPWAY_CODE=? AND CATEGORY_LABEL=?";
			pstmt = conn.prepareStatement(update);
			pstmt.setShort(1, expressway);
			pstmt.setInt(2, category);
			count = pstmt.executeUpdate();
			log.debug("DB_VMS_Lib.removeTED() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	} // end removeTED()

	public static int replaceTED(short expressway, int category, itransport.T_TED[] tedmsg_lst) throws SQLException {
		log.debug("DB_VMS_Lib.replaceTED() START");

		final String update = "insert into DBO.TED_LIBRARY (TED_SEQ_NO, EXPWAY_CODE, "
				+ "CATEGORY_LABEL, INHIBITION, LINE1, LINE2, LINE3, LINE1A, LINE2A, "
				+ "LINE3A) values (?,?,?,?,?,?,?,?,?,?)";
		final String delete = "delete from DBO.TED_LIBRARY where EXPWAY_CODE=? AND CATEGORY_LABEL=?";
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			conn = DB_Connection.getOperationConnection();
			DB_Connection.setAutoCommit(conn, false);
			// execute delete
			pstmt = conn.prepareStatement(delete);
			pstmt.setShort(1, expressway);
			pstmt.setInt(2, category);
			count += pstmt.executeUpdate();
			pstmt.close();

			// execute insert
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < tedmsg_lst.length; i++) {
				pstmt.setInt(1, tedmsg_lst[i].seq_No);
				pstmt.setInt(2, tedmsg_lst[i].expway_code);
				pstmt.setInt(3, tedmsg_lst[i].category_label);
				pstmt.setInt(4, tedmsg_lst[i].Inhibition);
				pstmt.setString(5, tedmsg_lst[i].Line1);
				pstmt.setString(6, tedmsg_lst[i].Line2);
				pstmt.setString(7, tedmsg_lst[i].Line3);
				pstmt.setString(8, tedmsg_lst[i].Line1A);
				pstmt.setString(9, tedmsg_lst[i].Line2A);
				pstmt.setString(10, tedmsg_lst[i].Line3A);
				// insert if expressway code and category label are the same.
				if ((tedmsg_lst[i].expway_code == expressway) && (tedmsg_lst[i].category_label == category)) {
					count += pstmt.executeUpdate();
				}
			}
			DB_Connection.commit(conn);
			log.debug("DB_VMS_Lib.replaceTED() END");
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	} // end replaceTED()

	/**
	 * Inserts TTD if the expressway code and category matches
	 * 
	 * @param expressway the expressway code of interest
	 * @param category   the category of interest
	 * @param ttdmsg_lst The structure containing the TTD
	 * @return The number of TTDs inserted.
	 * @throws SQLException
	 */
	public static int insertTTD(short expressway, int category, itransport.T_TTD[] ttdmsg_lst) throws SQLException {
		log.debug("DB_VMS_Lib.insertTTD() START");

		String update;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			conn = DB_Connection.getOperationConnection();
			update = "insert into DBO.TTD_LIBRARY (TTD_SEQ_NO, EXPWAY_CODE, CATEGORY_LABEL, INHIBITION, "
					+ "LINE1, LINE1A, LINE1B) values (?,?,?,?,?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < ttdmsg_lst.length; i++) {
				pstmt.setInt(1, ttdmsg_lst[i].seq_No);
				pstmt.setInt(2, ttdmsg_lst[i].expway_code);
				pstmt.setInt(3, ttdmsg_lst[i].category_label);
				pstmt.setInt(4, ttdmsg_lst[i].Inhibition);
				pstmt.setString(5, ttdmsg_lst[i].Line1);
				pstmt.setString(6, ttdmsg_lst[i].Line1A);
				pstmt.setString(7, ttdmsg_lst[i].Line1B);
				// insert if expressway code and category label are the same.
				if ((ttdmsg_lst[i].expway_code == expressway) && (ttdmsg_lst[i].category_label == category)) {
					count += pstmt.executeUpdate();
				}
			}
			log.debug("DB_VMS_Lib.insertTTD() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return count;
	} // end insertTTD()

	/**
	 * Removes TTD for expressway code and category
	 * 
	 * @param expressway The expressway code to remove
	 * @param category   The category to remove
	 * @return The number of TTDs removed
	 * @throws SQLException
	 */
	public static int removeTTD(short expressway, int category) throws SQLException {
		log.debug("DB_VMS_Lib.removeTTD() START");

		String update;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			conn = DB_Connection.getOperationConnection();
			update = "delete from DBO.TTD_LIBRARY where EXPWAY_CODE=? AND CATEGORY_LABEL=?";
			pstmt = conn.prepareStatement(update);
			pstmt.setShort(1, expressway);
			pstmt.setInt(2, category);
			count = pstmt.executeUpdate();
			log.debug("DB_VMS_Lib.removeTTD() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return count;
	} // end removeTTD()

	public static int replaceTTD(short expressway, int category, itransport.T_TTD[] ttdmsg_lst) throws SQLException {
		log.debug("DB_VMS_Lib.replaceTTD() START");

		final String update = "insert into DBO.TTD_LIBRARY (TTD_SEQ_NO, EXPWAY_CODE, "
				+ "CATEGORY_LABEL, INHIBITION, LINE1, LINE1A, LINE1B) " + "values (?,?,?,?,?,?,?)";
		final String delete = "delete from DBO.TTD_LIBRARY where EXPWAY_CODE=? AND CATEGORY_LABEL=?";
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			conn = DB_Connection.getOperationConnection();
			DB_Connection.setAutoCommit(conn, false);
			// execute delete
			pstmt = conn.prepareStatement(delete);
			pstmt.setShort(1, expressway);
			pstmt.setInt(2, category);
			count += pstmt.executeUpdate();
			pstmt.close();

			// execute insert
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < ttdmsg_lst.length; i++) {
				pstmt.setInt(1, ttdmsg_lst[i].seq_No);
				pstmt.setInt(2, ttdmsg_lst[i].expway_code);
				pstmt.setInt(3, ttdmsg_lst[i].category_label);
				pstmt.setInt(4, ttdmsg_lst[i].Inhibition);
				pstmt.setString(5, ttdmsg_lst[i].Line1);
				pstmt.setString(6, ttdmsg_lst[i].Line1A);
				pstmt.setString(7, ttdmsg_lst[i].Line1B);
				// insert if expressway code and category label are the same.
				if ((ttdmsg_lst[i].expway_code == expressway) && (ttdmsg_lst[i].category_label == category)) {
					count += pstmt.executeUpdate();
				}
			}
			DB_Connection.commit(conn);
			log.debug("DB_VMS_Lib.replaceTTD() END");
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return count;
	} // end replaceTTD()

	/**
	 * 
	 * Retrieves all categories of the VMS
	 * 
	 * @return An array of categories
	 * @throws SQLException
	 * 
	 *                      01/08/2006 query data will be default sort by name
	 *                      ascending alphabetical order
	 */
	public static VMSMsgCateStruct[] retrieveCategory() throws SQLException {

		log.debug("DB_VMS_Lib.retrieveCategory() START");

		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		VMSMsgCateStruct[] returnStruct = null;
		int categoryLabel;
		String categoryName;

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select CATEGORY_LABEL, CATEGORY_NAME from DBO.VMS_MSG_CATEGORY where DEL_FLAG = ? order by CATEGORY_NAME";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, DELETE_FLAG_FALSE);
			rs = pstmt.executeQuery();
			LinkedList<VMSMsgCateStruct> vtr = new LinkedList<VMSMsgCateStruct>();
			while (rs.next()) {
				categoryLabel = rs.getInt("CATEGORY_LABEL");
				categoryName = GlobalVars.ChangeNull(rs.getString("CATEGORY_NAME"));
				VMSMsgCateStruct vmsMsgCate = new VMSMsgCateStruct(categoryLabel, categoryName);
				vtr.add(vmsMsgCate);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new VMSMsgCateStruct[0]);
			} else {
				returnStruct = new VMSMsgCateStruct[0];
			}
			log.debug("DB_VMS_Lib.retrieveCategory() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnStruct;
	} // end retrieveCategory()

	/**
	 * Inserts a new category to VMS
	 * 
	 * @param name Name of category to insert
	 * @return inserted catogory.
	 * @throws SQLException
	 */
	public static int insertCategory(String name) throws SQLException {
		log.debug("DB_VMS_Lib.insertCategory() START");
		int nextCategory = 0;

		try {
			if (GlobalVars.isPlatformMode()) {
				nextCategory = _insertCategory(name, false);
//				try {
//					_insertCategory(name, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_VMS_Lib.insertCategory() END");
		return nextCategory;
	} // end insertCategory()

	/**
	 * Inserts the VMS message category to the DB as specified in parameter
	 * 
	 * @param name         the name of the new category
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	public static int _insertCategory(String name, boolean isFallbackDB) throws SQLException {
		final String update = "insert into DBO.VMS_MSG_CATEGORY (CATEGORY_LABEL, CATEGORY_NAME, DEL_FLAG) VALUES (?,?,?)";
		final String searchMax = "select max(CATEGORY_LABEL) from DBO.VMS_MSG_CATEGORY";

		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		int nextCategory = 0;
		int count = 0;

		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return nextCategory;
				// get a new Category Label (Number)
			}

			pstmt = conn.prepareStatement(searchMax);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				nextCategory = rs.getInt(1) + 1; // set new ID as one greater
				// than the largest value.
			} else {
				throw new SQLException("Unable to obtain a new Category Label.");
			}
			if (nextCategory > MAX_CATEGORY_LABEL) {
				throw new SQLException("Maximum Category Labels exceeded in table VMS_MSG_CATEGORY");
			}
			rs.close();
			pstmt.close();

			// write new category name and label into DB
			pstmt = conn.prepareStatement(update);
			pstmt.setInt(1, nextCategory);
			pstmt.setString(2, name);
			pstmt.setInt(3, DELETE_FLAG_FALSE);
			count = pstmt.executeUpdate();
			if (count == 0) {
				throw new SQLException("Unable to create new Category Label.");
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return nextCategory;
	} // end _insertCategory()

	/**
	 * Updates the category
	 * 
	 * @param category Category to be updated
	 * @param name     Name to change to
	 * @return Number of rows affected
	 * @throws SQLException
	 */

	public static int updateCategory(int category, String name) throws SQLException {
		log.debug("DB_VMS_Lib.updateCategory() START");
		int nextCategory = 0;

		try {
			if (GlobalVars.isPlatformMode()) {
				nextCategory = _updateCategory(category, name, false);
//				try {
//					_updateCategory(category, name, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_VMS_Lib.updateCategory() END");
		return nextCategory;
	} // end insertCategory()

	public static int _updateCategory(int category, String name, boolean isFallbackDB) throws SQLException {
		final String update = "update DBO.VMS_MSG_CATEGORY set CATEGORY_NAME = ? where CATEGORY_LABEL = ?";
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;
		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return count;
			}

			pstmt = conn.prepareStatement(update);
			pstmt.setString(1, name);
			pstmt.setInt(2, category);
			count = pstmt.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);

			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return count;
	} // end updateCategory()

	/**
	 * Remove a category
	 * 
	 * @param category Category label to remove
	 * @return Number of categories removed
	 * @throws SQLException
	 */
	public static int removeCategory(int category) throws SQLException {
		log.debug("DB_VMS_Lib.removeCategory() START");
		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _removeCategory(category, false);
//				try {
//					_removeCategory(category, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_VMS_Lib.removeCategory() END");
		return count;

	} // end removeCategory

	/**
	 * Removes the VMS message category from the DB as specified in parameter
	 * 
	 * @param category     the category to be removed
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	public static int _removeCategory(int category, boolean isFallbackDB) throws SQLException {
		final String update = "update DBO.VMS_MSG_CATEGORY set DEL_FLAG = ? where CATEGORY_LABEL = ?";
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;
		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return count;
				// update =
				// "delete from DBO.VMS_MSG_CATEGORY where CATEGORY_LABEL = ?";
			}

			pstmt = conn.prepareStatement(update);
			pstmt.setInt(1, DELETE_FLAG_TRUE);
			pstmt.setInt(2, category);
			count = pstmt.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return count;

	} // _end removeCategory

	public static VMS_Default_Msg_Item[] getAll() {
		final String sql = "SELECT EQUIP_ID,DEFAULT_MSG FROM dbo.VMS_DEFAULT_MSG";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<VMS_Default_Msg_Item> ll = new LinkedList<VMS_Default_Msg_Item>();
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				VMS_Default_Msg_Item ret = new VMS_Default_Msg_Item();
				ret._equip_id = GlobalVars.ChangeNull(rs.getString("EQUIP_ID"));
				ret._default_msg = GlobalVars.ChangeNull(rs.getString("DEFAULT_MSG"));
				ll.add(ret);
			} // while(rs.next())
			return ll.toArray(new VMS_Default_Msg_Item[0]);
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
			return new VMS_Default_Msg_Item[0];
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	/**
	 * Retrieves all VMS messages for the given expressway & category
	 * 
	 * @param vmsType    Type of vms (AVMS, EVMS...)
	 * @param expressway The expressway of interest
	 * @param category   The cateogry of interest
	 * @return An array of VMS messages
	 * @throws SQLException
	 */
	public static T_ST_VMS[] retrieveST_VMS(ST_VMS_Type vmsType, int expressway, int category) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_ST_VMS[] returnStruct = null;
		short expwayCode, inhibition;
		int catLabel, vmsSeqNo;
		String page_flag, page_msg, flash_mode;

		log.debug("DB_VMS_Lib.retrieveST_VMS() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select EXPRESSWAY_CODE,CATEGORY_LABEL," + vmsType.toString()
					+ "_SEQ_NO, INHIBITION, PAGE_FLAG, PAGE_MSG, FLASH_MODE " + "from DBO." + vmsType.toString()
					+ "_LIBRARY " + "where EXPRESSWAY_CODE=? AND CATEGORY_LABEL=? ORDER BY " + vmsType.toString()
					+ "_SEQ_NO";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, expressway);
			pstmt.setInt(2, category);
			rs = pstmt.executeQuery();

			LinkedList<T_ST_VMS> vtr = new LinkedList<T_ST_VMS>();
			while (rs.next()) {
				expwayCode = rs.getShort("EXPRESSWAY_CODE");
				catLabel = rs.getInt("CATEGORY_LABEL");
				vmsSeqNo = rs.getInt(vmsType.toString() + "_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");
				page_flag = GlobalVars.ChangeNull(rs.getString("PAGE_FLAG"));
				page_msg = GlobalVars.ChangeNull(rs.getString("PAGE_MSG"));
				flash_mode = GlobalVars.ChangeNull(rs.getString("FLASH_MODE"));

				T_ST_VMS vmsLib = new T_ST_VMS(vmsType, expwayCode, catLabel, inhibition, vmsSeqNo, page_flag, page_msg,
						flash_mode);
				vtr.add(vmsLib);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new T_ST_VMS[0]);
			} else {
				returnStruct = new T_ST_VMS[0];
			}
			log.debug("DB_VMS_Lib.retrieveVMS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end retrieveVMS()

	/**
	 * Retrieves all VMS messages
	 * 
	 * @param vmsType Type of vms (AVMS, EVMS...)
	 * @return An array of VMS messages
	 * @throws SQLException
	 */
	public static T_ST_VMS[] retrieveST_VMS(ST_VMS_Type vmsType) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_ST_VMS[] returnStruct = null;
		short expwayCode, inhibition;
		int catLabel, vmsSeqNo;
		String page_flag, page_msg, flash_mode;

		log.debug("DB_VMS_Lib.retrieveST_VMS() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select EXPRESSWAY_CODE,CATEGORY_LABEL," + vmsType.toString()
					+ "_SEQ_NO, INHIBITION, PAGE_FLAG, PAGE_MSG, FLASH_MODE " + "from DBO." + vmsType.toString()
					+ "_LIBRARY " + "ORDER BY " + vmsType.toString() + "_SEQ_NO";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();

			LinkedList<T_ST_VMS> vtr = new LinkedList<T_ST_VMS>();
			while (rs.next()) {
				expwayCode = rs.getShort("EXPRESSWAY_CODE");
				catLabel = rs.getInt("CATEGORY_LABEL");
				vmsSeqNo = rs.getInt(vmsType.toString() + "_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");
				page_flag = GlobalVars.ChangeNull(rs.getString("PAGE_FLAG"));
				page_msg = GlobalVars.ChangeNull(rs.getString("PAGE_MSG"));
				flash_mode = GlobalVars.ChangeNull(rs.getString("FLASH_MODE"));

				T_ST_VMS vmsLib = new T_ST_VMS(vmsType, expwayCode, catLabel, inhibition, vmsSeqNo, page_flag, page_msg,
						flash_mode);
				vtr.add(vmsLib);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new T_ST_VMS[0]);
			} else {
				returnStruct = new T_ST_VMS[0];
			}
			log.debug("DB_VMS_Lib.retrieveVMS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end retrieveVMS()

	public static int replaceST_VMS(ST_VMS_Type vmsType, short expressway, int category, itransport.T_ST_VMS[] msg_lst)
			throws SQLException {
		log.debug("DB_VMS_Lib.replaceST_VMS() START");

		final String update = "insert into DBO." + vmsType.toString() + "_LIBRARY (" + vmsType.toString()
				+ "_SEQ_NO, EXPRESSWAY_CODE, CATEGORY_LABEL, INHIBITION, PAGE_FLAG, PAGE_MSG, FLASH_MODE) "
				+ "values (?,?,?,?,?,?,?)";
		final String delete = "delete from DBO." + vmsType.toString() + "_LIBRARY where "
				+ "EXPRESSWAY_CODE=? AND CATEGORY_LABEL= ?";

		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			DB_Connection.setAutoCommit(conn, false);
			// execute delete
			pstmt = conn.prepareStatement(delete);
			pstmt.setShort(1, expressway);
			pstmt.setInt(2, category);
			count += pstmt.executeUpdate();
			pstmt.close();
			// execute insert
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < msg_lst.length; i++) {
				pstmt.setInt(1, msg_lst[i].Seq_No);
				pstmt.setInt(2, msg_lst[i].Expway_Code);
				pstmt.setInt(3, msg_lst[i].Category_Label);
				pstmt.setInt(4, msg_lst[i].Inhibition);
				pstmt.setString(5, msg_lst[i].Page_Flag);
				pstmt.setString(6, msg_lst[i].Page_Msg);
				pstmt.setString(7, msg_lst[i].Flash_Mode);

				// insert if expressway code and category label are the same.
				if ((msg_lst[i].Expway_Code == expressway) && (msg_lst[i].Category_Label == category)) {
					count += pstmt.executeUpdate();
				}
			}
			DB_Connection.commit(conn);
			log.debug("DB_VMS_Lib.replaceST_VMS() END");
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	} // end replaceVMS()

	/**
	 * 
	 * Retrieves all categories of the VMS by Expressway code
	 * 
	 * @return An array of VMSLibGeneralStruct categories
	 * @throws SQLException
	 * 
	 *                      for filtering dropdown list data at IW CCM VMS
	 *                      Configuration
	 */
	public static VMSLibGeneralStruct[] getEwayVMSCategory(short expressway) throws SQLException {

		log.debug("DB_VMS_Lib.getEwayVMSCategory() START");

		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		VMSLibGeneralStruct[] returnStruct = null;
		int categoryLabel;

		try {
			conn = DB_Connection.getOperationConnection();
			LinkedList<VMSLibGeneralStruct> vtr = new LinkedList<VMSLibGeneralStruct>();

			// TID
			final String queryTID = "select Distinct CATEGORY_LABEL from DBO.TID_LIBRARY where EXPWAY_CODE =?  ";
			pstmt = conn.prepareStatement(queryTID);
			pstmt.setInt(1, expressway);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				categoryLabel = rs.getInt("CATEGORY_LABEL");
				VMSLibGeneralStruct vmsMsgCate = new VMSLibGeneralStruct("TID", expressway, categoryLabel);
				vtr.add(vmsMsgCate);
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			// ////////////////////////////////////////////

			// TED
			final String queryTED = "select Distinct CATEGORY_LABEL from DBO.TED_LIBRARY where EXPWAY_CODE =?  ";
			pstmt = conn.prepareStatement(queryTED);
			pstmt.setInt(1, expressway);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				categoryLabel = rs.getInt("CATEGORY_LABEL");
				VMSLibGeneralStruct vmsMsgCate = new VMSLibGeneralStruct("TED", expressway, categoryLabel);
				vtr.add(vmsMsgCate);
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);

			// TMD
			final String queryTMD = "select Distinct CATEGORY_LABEL from DBO.TMD_LIBRARY where EXPWAY_CODE =?  ";
			pstmt = conn.prepareStatement(queryTMD);
			pstmt.setInt(1, expressway);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				categoryLabel = rs.getInt("CATEGORY_LABEL");
				VMSLibGeneralStruct vmsMsgCate = new VMSLibGeneralStruct("TMD", expressway, categoryLabel);
				vtr.add(vmsMsgCate);
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);

			// TTD
			final String queryTTD = "select Distinct CATEGORY_LABEL from DBO.TTD_LIBRARY where EXPWAY_CODE =?  ";
			pstmt = conn.prepareStatement(queryTTD);
			pstmt.setInt(1, expressway);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				categoryLabel = rs.getInt("CATEGORY_LABEL");
				VMSLibGeneralStruct vmsMsgCate = new VMSLibGeneralStruct("TTD", expressway, categoryLabel);
				vtr.add(vmsMsgCate);
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);

			// TSP
			final String queryTSP = "select Distinct CATEGORY_LABEL from DBO.TSP_LIBRARY where EXPWAY_CODE =?  ";
			pstmt = conn.prepareStatement(queryTSP);
			pstmt.setInt(1, expressway);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				categoryLabel = rs.getInt("CATEGORY_LABEL");
				VMSLibGeneralStruct vmsMsgCate = new VMSLibGeneralStruct("TSP", expressway, categoryLabel);
				vtr.add(vmsMsgCate);
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);

			// TIC
			final String queryTIC = "select Distinct CATEGORY_LABEL from DBO.TIC_LIBRARY where EXPWAY_CODE =?  ";
			pstmt = conn.prepareStatement(queryTIC);
			pstmt.setInt(1, expressway);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				categoryLabel = rs.getInt("CATEGORY_LABEL");
				VMSLibGeneralStruct vmsMsgCate = new VMSLibGeneralStruct("TIC", expressway, categoryLabel);
				vtr.add(vmsMsgCate);
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);

			// TIP
			final String queryTIP = "select Distinct CATEGORY_LABEL from DBO.TIP_LIBRARY where EXPWAY_CODE =?  ";
			pstmt = conn.prepareStatement(queryTIP);
			pstmt.setInt(1, expressway);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				categoryLabel = rs.getInt("CATEGORY_LABEL");
				VMSLibGeneralStruct vmsMsgCate = new VMSLibGeneralStruct("TIP", expressway, categoryLabel);
				vtr.add(vmsMsgCate);
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);

			// TEP
			final String queryTEP = "select Distinct CATEGORY_LABEL from DBO.TEP_LIBRARY where EXPWAY_CODE =?  ";
			pstmt = conn.prepareStatement(queryTEP);
			pstmt.setInt(1, expressway);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				categoryLabel = rs.getInt("CATEGORY_LABEL");
				VMSLibGeneralStruct vmsMsgCate = new VMSLibGeneralStruct("TEP", expressway, categoryLabel);
				vtr.add(vmsMsgCate);
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);

			// TTP
			final String queryTTP = "select Distinct CATEGORY_LABEL from DBO.TTP_LIBRARY where EXPWAY_CODE =?  ";
			pstmt = conn.prepareStatement(queryTTP);
			pstmt.setInt(1, expressway);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				categoryLabel = rs.getInt("CATEGORY_LABEL");
				VMSLibGeneralStruct vmsMsgCate = new VMSLibGeneralStruct("TTP", expressway, categoryLabel);
				vtr.add(vmsMsgCate);
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);

			// ST AVMS
			final String querySTAVMS = "select Distinct CATEGORY_LABEL from DBO." + ST_VMS_Type.ST_AVMS.toString()
					+ "_LIBRARY where EXPRESSWAY_CODE =?  ";
			pstmt = conn.prepareStatement(querySTAVMS);
			pstmt.setInt(1, expressway);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				categoryLabel = rs.getInt("CATEGORY_LABEL");
				VMSLibGeneralStruct vmsMsgCate = new VMSLibGeneralStruct(ST_VMS_Type.ST_AVMS.toString(), expressway,
						categoryLabel);
				vtr.add(vmsMsgCate);
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);

			// ST EVMS
			final String querySTEVMS = "select Distinct CATEGORY_LABEL from DBO." + ST_VMS_Type.ST_EVMS.toString()
					+ "_LIBRARY where EXPRESSWAY_CODE =?  ";
			pstmt = conn.prepareStatement(querySTEVMS);
			pstmt.setInt(1, expressway);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				categoryLabel = rs.getInt("CATEGORY_LABEL");
				VMSLibGeneralStruct vmsMsgCate = new VMSLibGeneralStruct(ST_VMS_Type.ST_EVMS.toString(), expressway,
						categoryLabel);
				vtr.add(vmsMsgCate);
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);

			// ST TMD
			final String querySTTMD = "select Distinct CATEGORY_LABEL from DBO." + ST_VMS_Type.ST_TMD.toString()
					+ "_LIBRARY where EXPRESSWAY_CODE =?  ";
			pstmt = conn.prepareStatement(querySTTMD);
			pstmt.setInt(1, expressway);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				categoryLabel = rs.getInt("CATEGORY_LABEL");
				VMSLibGeneralStruct vmsMsgCate = new VMSLibGeneralStruct(ST_VMS_Type.ST_TMD.toString(), expressway,
						categoryLabel);
				vtr.add(vmsMsgCate);
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);

			// EA CVMS and RVMS
			final String queryCVMS = "select Distinct CATEGORY_LABEL from DBO.CVMS_LIBRARY where EAC_ID =?  ";
			pstmt = conn.prepareStatement(queryCVMS);
			pstmt.setInt(1, expressway);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				categoryLabel = rs.getInt("CATEGORY_LABEL");
				VMSLibGeneralStruct vmsMsgCate = new VMSLibGeneralStruct("CVMS", expressway, categoryLabel);
				vtr.add(vmsMsgCate);
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);

			final String queryRVMS = "select Distinct CATEGORY_LABEL from DBO.RVMS_LIBRARY where EAC_ID =?  ";
			pstmt = conn.prepareStatement(queryRVMS);
			pstmt.setInt(1, expressway);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				categoryLabel = rs.getInt("CATEGORY_LABEL");
				VMSLibGeneralStruct vmsMsgCate = new VMSLibGeneralStruct("RVMS", expressway, categoryLabel);
				vtr.add(vmsMsgCate);
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);

			// EA CVMS and RVMS
			final String queryPGSVMS1 = "select Distinct CATEGORY_LABEL from DBO.PGS_VMS1_LIBRARY where AREA_ID =?  ";
			pstmt = conn.prepareStatement(queryPGSVMS1);
			pstmt.setInt(1, expressway);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				categoryLabel = rs.getInt("CATEGORY_LABEL");
				VMSLibGeneralStruct vmsMsgCate = new VMSLibGeneralStruct("VMS1", expressway, categoryLabel);
				vtr.add(vmsMsgCate);
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);

			final String queryPGSVMS2 = "select Distinct CATEGORY_LABEL from DBO.PGS_VMS2_LIBRARY where AREA_ID =?  ";
			pstmt = conn.prepareStatement(queryPGSVMS2);
			pstmt.setInt(1, expressway);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				categoryLabel = rs.getInt("CATEGORY_LABEL");
				VMSLibGeneralStruct vmsMsgCate = new VMSLibGeneralStruct("VMS2", expressway, categoryLabel);
				vtr.add(vmsMsgCate);
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);

			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new VMSLibGeneralStruct[0]);
			} else {
				returnStruct = new VMSLibGeneralStruct[0];
			}
			log.debug("DB_VMS_Lib.getEwayVMSCategory() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return returnStruct;
	} // end getEwayVMSCategory()

	/**
	 * Retrieves all EA Corrior
	 * 
	 * @param N .A.
	 * @return An array of Corridor ID and name
	 * @throws SQLException
	 */
	public static Eac_Config_VMS_Lib[] retrieveEACConfig() throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		Eac_Config_VMS_Lib[] returnStruct = null;
		int eac_code;
		String eac_desc;

		log.debug("Eac_Config_VMS_Lib.retrieveEACConfig() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select EAC_ID, EAC_DESC " + "from DBO.EAC_CONFIG ORDER BY EAC_ID";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();

			LinkedList<Eac_Config_VMS_Lib> resultList = new LinkedList<Eac_Config_VMS_Lib>();
			while (rs.next()) {
				eac_code = rs.getInt("EAC_ID");
				eac_desc = GlobalVars.ChangeNull(rs.getString("EAC_DESC"));
				Eac_Config_VMS_Lib eacConfig = new Eac_Config_VMS_Lib(eac_code, eac_desc);
				resultList.add(eacConfig);
			}
			if (resultList.size() != 0) {
				returnStruct = resultList.toArray(new Eac_Config_VMS_Lib[0]);
			} else {
				returnStruct = new Eac_Config_VMS_Lib[0];
			}
			log.debug("Eac_Config_VMS_Lib.retrieveVMS2() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	/**
	 * Retrieves all EA Corrior
	 * 
	 * @param N .A.
	 * @return An array of Corridor ID and name
	 * @throws SQLException
	 */
	public static Pgs_Config_VMS_Lib[] retrievePGSConfig() throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		Pgs_Config_VMS_Lib[] returnStruct = null;
		int pgs_area_id;
		String pgs_area_name;

		try {

			conn = DB_Connection.getOperationConnection();

			final String query = "select AREA_ID, AREA_DESC " + "from DBO.PGS_CONFIG ORDER BY AREA_ID";

			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();

			LinkedList<Pgs_Config_VMS_Lib> resultList = new LinkedList<Pgs_Config_VMS_Lib>();
			while (rs.next()) {
				pgs_area_id = rs.getInt("AREA_ID");
				pgs_area_name = ChangeNull(rs.getString("AREA_DESC"));
				Pgs_Config_VMS_Lib pgsConfig = new Pgs_Config_VMS_Lib(pgs_area_id, pgs_area_name);
				resultList.add(pgsConfig);
			}
			if (resultList.size() != 0) {
				returnStruct = resultList.toArray(new Pgs_Config_VMS_Lib[0]);
			} else {
				returnStruct = new Pgs_Config_VMS_Lib[0];
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	public static VMSTemplate getTemplateDetails(int templateId) {
		return _templateDetailMap.get(new Integer(templateId));
	}

	public static VmsTemplate[] retrieveEaVmsTemplateConfig() throws SQLException {
		VmsTemplate[] buffer = retrieveVmsTemplateConfig();
		ArrayList<VmsTemplate> output = new ArrayList<VmsTemplate>();

		for (VmsTemplate template : buffer) {
			if ("RVMS".equalsIgnoreCase(template.vmsType) || "CVMS".equalsIgnoreCase(template.vmsType)
					|| "VMS1".equalsIgnoreCase(template.vmsType) || "VMS2".equalsIgnoreCase(template.vmsType)) {
				output.add(template);
			}
		}

		return output.toArray(new VmsTemplate[0]);
	}

	public static VmsTemplate[] retrieveEmasFgVmsTemplateConfig() throws SQLException {
		VmsTemplate[] buffer = retrieveVmsTemplateConfig();
		ArrayList<VmsTemplate> output = new ArrayList<VmsTemplate>();

		for (VmsTemplate template : buffer) {
			if ("TIP".equalsIgnoreCase(template.vmsType) || "TTP".equalsIgnoreCase(template.vmsType)
					|| "TSP".equalsIgnoreCase(template.vmsType) || "TEP".equalsIgnoreCase(template.vmsType)) {
				output.add(template);
			}
		}

		return output.toArray(new VmsTemplate[0]);
	}

	public static VmsTemplate[] retrieveVmsTemplateConfig() throws SQLException {
		Connection conn = null;
		final String sql = "SELECT * from dbo.VMS_TEMPLATE_CONFIG";
		PreparedStatement pst = null;
		ResultSet rs = null;
		List<VmsTemplate> list = new ArrayList<VmsTemplate>();

		try {
			log.info("Retrieve data from DB table: dbo.VMS_TEMPLATE_CONFIG");
			conn = DB_Connection.getOperationConnection();
			pst = conn.prepareStatement(sql);
			rs = pst.executeQuery();
			while (rs.next()) {
				int template_id = rs.getInt("TEMPLATE_ID");
				String description = rs.getString("TEMPLATE_DESCRIPTION");
				short no_text_line = rs.getShort("NO_OF_TEXT_LINE");
				short no_pic_id = rs.getShort("NO_OF_PIC_ID");
				String vms_type = rs.getString("VMS_TYPE");
				short main_picto_width = rs.getShort("MAIN_PICTO_WIDTH");
				short main_picto_height = rs.getShort("MAIN_PICTO_HEIGHT");
				boolean display = rs.getBoolean("DISPLAY");
				String content = rs.getString("CONTENT");

				log.debug(template_id + ", " + description + ", " + no_text_line + ", " + no_pic_id);

				VmsTemplate temp = new VmsTemplate(template_id, vms_type, description, no_text_line, no_pic_id,
						main_picto_width, main_picto_height, display, content);

				list.add(temp);
			}
			log.info("Successfully retrieve data from DB table: dbo.VMS_TEMPLATE_CONFIG");
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
			DB_Connection.close(conn);
		}

		return list.toArray(new VmsTemplate[0]);
	}

	public synchronized static void init() {
		Connection conn = null;
		final String sql = "SELECT * from dbo.VMS_TEMPLATE_CONFIG";
		PreparedStatement pst = null;
		ResultSet rs = null;

		try {
			log.info("Retrieve data from DB table: dbo.VMS_TEMPLATE_CONFIG");
			conn = DB_Connection.getOperationConnection();
			pst = conn.prepareStatement(sql);
			rs = pst.executeQuery();
			// synchronized(_site_box){
			_templateDetailMap.clear();
			while (rs.next()) {
				int template_id = rs.getInt("TEMPLATE_ID");
				String description = rs.getString("TEMPLATE_DESCRIPTION");
				int no_text_line = rs.getInt("NO_OF_TEXT_LINE");
				int no_pic_id = rs.getInt("NO_OF_PIC_ID");
				String vms_type = rs.getString("VMS_TYPE");
				int main_picto_width = rs.getInt("MAIN_PICTO_WIDTH");
				int main_picto_height = rs.getInt("MAIN_PICTO_HEIGHT");
				boolean display = rs.getBoolean("DISPLAY");
				String content = rs.getString("CONTENT");

				log.debug(template_id + ", " + description + ", " + no_text_line + ", " + no_pic_id);

				VMSTemplate temp = new VMSTemplate(template_id, vms_type, description, no_text_line, no_pic_id,
						main_picto_width, main_picto_height, display, content);
				_templateDetailMap.put(new Integer(template_id), temp);

			}
			log.info("Successfully retrieve data from DB table: dbo.VMS_TEMPLATE_CONFIG");
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
			DB_Connection.close(conn);
		}
	}

	public static T_RVMS[] retrieveRVMS() throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_RVMS[] returnStruct = null;
		short expwayCode = 0, inhibition = 0, picCode1, picCode2 = 0, picCode3 = 0, picCode4 = 0, picCode5 = 0,
				flashing = 0;
		byte displayMode = 0, toggleMode = 0;
		int catLabel = 0, cvmsSeqNo = 0, templateId = 0;
		String line1, line2, line3, line4, line5, line6;
		String lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6;

		try {

			conn = DB_Connection.getOperationConnection();
			log.debug("DB_VMS_Lib.retrieveRVMS() Get connection... ");

			final String query = "select EAC_ID,CATEGORY_LABEL,RVMS_SEQ_NO, INHIBITION, "
					+ "LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6,"
					+ " PIC_CODE_1, PIC_CODE_2, PIC_CODE_3, PIC_CODE_4,PIC_CODE_5, "
					+ "LINE_COLOR_1, LINE_COLOR_2, LINE_COLOR_3, " + "LINE_COLOR_4, LINE_COLOR_5, LINE_COLOR_6,"
					+ "FLASHING, DISPLAY_MODE, TOGGLE_MODE, TEMPLATE_ID from DBO.RVMS_LIBRARY ";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			LinkedList<T_RVMS> rvmsList = new LinkedList<T_RVMS>();

			while (rs.next()) {
				expwayCode = rs.getShort("EAC_ID");
				catLabel = rs.getInt("CATEGORY_LABEL");
				cvmsSeqNo = rs.getInt("RVMS_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");
				templateId = rs.getInt("TEMPLATE_ID");

				line1 = GlobalVars.ChangeNull(rs.getString("LINE_1"));
				line2 = GlobalVars.ChangeNull(rs.getString("LINE_2"));
				line3 = GlobalVars.ChangeNull(rs.getString("LINE_3"));
				line4 = GlobalVars.ChangeNull(rs.getString("LINE_4"));
				line5 = GlobalVars.ChangeNull(rs.getString("LINE_5"));
				line6 = GlobalVars.ChangeNull(rs.getString("LINE_6"));
				lineColor1 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_1"));
				lineColor2 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_2"));
				lineColor3 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_3"));
				lineColor4 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_4"));
				lineColor5 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_5"));
				lineColor6 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_6"));

				picCode1 = rs.getShort("PIC_CODE_1");
				picCode2 = rs.getShort("PIC_CODE_2");
				picCode3 = rs.getShort("PIC_CODE_3");
				picCode4 = rs.getShort("PIC_CODE_4");
				picCode5 = rs.getShort("PIC_CODE_5");
				flashing = rs.getShort("FLASHING");
				displayMode = (byte) rs.getInt("DISPLAY_MODE");
				toggleMode = (byte) rs.getInt("TOGGLE_MODE");

				T_RVMS vms1Lib = new T_RVMS(expwayCode, catLabel, inhibition, cvmsSeqNo, templateId, line1, line2,
						line3, line4, line5, line6, lineColor1, lineColor2, lineColor3, lineColor4, lineColor5,
						lineColor6, picCode1, picCode2, picCode3, picCode4, picCode5, flashing, displayMode,
						toggleMode);

				rvmsList.add(vms1Lib);
			}
			if (rvmsList.size() != 0) {
				returnStruct = rvmsList.toArray(new T_RVMS[0]);
			} else {
				returnStruct = new T_RVMS[0];
			}

		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	public static T_CVMS[] retrieveCVMS() throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_CVMS[] returnStruct = null;
		short expwayCode, inhibition, picCode1, picCode2, picCode3, picCode4 = 0, picCode5 = 0, flashing;
		byte displayMode, toggleMode;
		int catLabel, cvmsSeqNo, templateId;
		String line1, line2, line3, line4, line5, line6;
		String lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6;

		try {

			conn = DB_Connection.getOperationConnection();

			final String query = "select EAC_ID,CATEGORY_LABEL,CVMS_SEQ_NO, INHIBITION, LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6,"
					+ " LINE_COLOR_1, LINE_COLOR_2, LINE_COLOR_3, LINE_COLOR_4, LINE_COLOR_5, LINE_COLOR_6, TEMPLATE_ID, "
					+ " PIC_CODE_1, PIC_CODE_2, PIC_CODE_3, FLASHING, DISPLAY_MODE, TOGGLE_MODE, PIC_CODE_4, PIC_CODE_5 from DBO.CVMS_LIBRARY ";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();

			LinkedList<T_CVMS> cvmsList = new LinkedList<T_CVMS>();
			while (rs.next()) {
				expwayCode = rs.getShort("EAC_ID");
				catLabel = rs.getInt("CATEGORY_LABEL");
				cvmsSeqNo = rs.getInt("CVMS_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");

				line1 = GlobalVars.ChangeNull(rs.getString("LINE_1"));
				line2 = GlobalVars.ChangeNull(rs.getString("LINE_2"));
				line3 = GlobalVars.ChangeNull(rs.getString("LINE_3"));
				line4 = GlobalVars.ChangeNull(rs.getString("LINE_4"));
				line5 = GlobalVars.ChangeNull(rs.getString("LINE_5"));
				line6 = GlobalVars.ChangeNull(rs.getString("LINE_6"));
				lineColor1 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_1"));
				lineColor2 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_2"));
				lineColor3 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_3"));
				lineColor4 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_4"));
				lineColor5 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_5"));
				lineColor6 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_6"));

				templateId = rs.getInt("TEMPLATE_ID");
				picCode1 = rs.getShort("PIC_CODE_1");
				picCode2 = rs.getShort("PIC_CODE_2");
				picCode3 = rs.getShort("PIC_CODE_3");
				picCode4 = rs.getShort("PIC_CODE_4");
				picCode5 = rs.getShort("PIC_CODE_5");
				flashing = rs.getShort("FLASHING");
				displayMode = (byte) rs.getInt("DISPLAY_MODE");
				toggleMode = (byte) rs.getInt("TOGGLE_MODE");
				T_CVMS cvmsLib = new T_CVMS(expwayCode, catLabel, inhibition, cvmsSeqNo, templateId, line1, line2,
						line3, line4, line5, line6, lineColor1, lineColor2, lineColor3, lineColor4, lineColor5,
						lineColor6, picCode1, picCode2, picCode3, picCode4, picCode5, flashing, displayMode,
						toggleMode);
				cvmsList.add(cvmsLib);
			}
			if (cvmsList.size() != 0) {
				returnStruct = cvmsList.toArray(new T_CVMS[0]);
			} else {
				returnStruct = new T_CVMS[0];
			}

		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	public static T_VMS1[] retrieveVMS1() throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_VMS1[] returnStruct = null;
		short expwayCode, inhibition;
		int catLabel, cvmsSeqNo;
		String line1, line2, line3, line4, line5, line6;

		try {

			conn = DB_Connection.getOperationConnection();

			final String query = "select AREA_ID,CATEGORY_LABEL,VMS1_SEQ_NO, INHIBITION, "
					+ "LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6 from PGS_VMS1_LIBRARY ";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();

			LinkedList<T_VMS1> vms1List = new LinkedList<T_VMS1>();
			while (rs.next()) {
				expwayCode = rs.getShort("AREA_ID");
				catLabel = rs.getInt("CATEGORY_LABEL");
				cvmsSeqNo = rs.getInt("VMS1_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");
				line1 = ChangeNull(rs.getString("LINE_1"));
				line2 = ChangeNull(rs.getString("LINE_2"));
				line3 = ChangeNull(rs.getString("LINE_3"));
				line4 = ChangeNull(rs.getString("LINE_4"));
				line5 = ChangeNull(rs.getString("LINE_5"));
				line6 = ChangeNull(rs.getString("LINE_6"));

				T_VMS1 vms1Lib = new T_VMS1(expwayCode, catLabel, inhibition, cvmsSeqNo, line1, line2, line3, line4,
						line5, line6
				/*
				 * ,picCode1,picCode2,picCode3,picCode4,picCode5,flashing,
				 * displayMode,toggleMode
				 */
				);
				vms1List.add(vms1Lib);
			}
			if (vms1List.size() != 0) {
				returnStruct = vms1List.toArray(new T_VMS1[0]);
			} else {
				returnStruct = new T_VMS1[0];
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	public static T_VMS2[] retrieveVMS2() throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_VMS2[] returnStruct = null;
		short expwayCode, inhibition;
		int catLabel, cvmsSeqNo;
		String line1, line2, line3;
		try {

			conn = DB_Connection.getOperationConnection();
			final String query = "select AREA_ID,CATEGORY_LABEL,VMS2_SEQ_NO, INHIBITION, LINE_1, LINE_2, LINE_3 "
					+ "  from DBO.PGS_VMS2_LIBRARY ";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();

			LinkedList<T_VMS2> vms2List = new LinkedList<T_VMS2>();
			while (rs.next()) {
				expwayCode = rs.getShort("AREA_ID");
				catLabel = rs.getInt("CATEGORY_LABEL");
				cvmsSeqNo = rs.getInt("VMS2_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");
				line1 = ChangeNull(rs.getString("LINE_1"));
				line2 = ChangeNull(rs.getString("LINE_2"));
				line3 = ChangeNull(rs.getString("LINE_3"));
				T_VMS2 vms2Lib = new T_VMS2(expwayCode, catLabel, inhibition, cvmsSeqNo, line1, line2, line3);
				vms2List.add(vms2Lib);
			}
			if (vms2List.size() != 0) {
				returnStruct = vms2List.toArray(new T_VMS2[0]);
			} else {
				returnStruct = new T_VMS2[0];
			}

		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	public static T_TSP[] retrieveTSP() throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_TSP[] returnStruct = null;
		short expwayCode, inhibition, picCode1, picCode2, picCode3, picCode4 = 0, picCode5 = 0, flashing;
		byte displayMode, toggleMode;
		int catLabel, seqNo, templateId;
		String line1, line2, line3, line4, line5, line6;
		String lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6;

		try {

			conn = DB_Connection.getOperationConnection();

			final String query = "select EXPWAY_CODE,CATEGORY_LABEL,TSP_SEQ_NO, INHIBITION, LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6,"
					+ " LINE_COLOR_1, LINE_COLOR_2, LINE_COLOR_3, LINE_COLOR_4, LINE_COLOR_5, LINE_COLOR_6, TEMPLATE_ID, "
					+ " PIC_CODE_1, PIC_CODE_2, PIC_CODE_3, FLASHING, DISPLAY_MODE, TOGGLE_MODE, PIC_CODE_4, PIC_CODE_5 from DBO.TSP_LIBRARY";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();

			LinkedList<T_TSP> tspList = new LinkedList<T_TSP>();
			while (rs.next()) {
				expwayCode = rs.getShort("EXPWAY_CODE");
				catLabel = rs.getInt("CATEGORY_LABEL");
				seqNo = rs.getInt("TSP_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");

				line1 = GlobalVars.ChangeNull(rs.getString("LINE_1"));
				line2 = GlobalVars.ChangeNull(rs.getString("LINE_2"));
				line3 = GlobalVars.ChangeNull(rs.getString("LINE_3"));
				line4 = GlobalVars.ChangeNull(rs.getString("LINE_4"));
				line5 = GlobalVars.ChangeNull(rs.getString("LINE_5"));
				line6 = GlobalVars.ChangeNull(rs.getString("LINE_6"));
				lineColor1 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_1"));
				lineColor2 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_2"));
				lineColor3 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_3"));
				lineColor4 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_4"));
				lineColor5 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_5"));
				lineColor6 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_6"));

				templateId = rs.getInt("TEMPLATE_ID");
				picCode1 = rs.getShort("PIC_CODE_1");
				picCode2 = rs.getShort("PIC_CODE_2");
				picCode3 = rs.getShort("PIC_CODE_3");
				picCode4 = rs.getShort("PIC_CODE_4");
				picCode5 = rs.getShort("PIC_CODE_5");
				flashing = rs.getShort("FLASHING");
				displayMode = (byte) rs.getInt("DISPLAY_MODE");
				toggleMode = (byte) rs.getInt("TOGGLE_MODE");
				T_TSP tspLib = new T_TSP(expwayCode, catLabel, inhibition, seqNo, templateId, line1, line2, line3,
						line4, line5, line6, lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6,
						picCode1, picCode2, picCode3, picCode4, picCode5, flashing, displayMode, toggleMode);
				tspList.add(tspLib);
			}
			if (tspList.size() != 0) {
				returnStruct = tspList.toArray(new T_TSP[0]);
			} else {
				returnStruct = new T_TSP[0];
			}

			log.debug("tspList.size=" + tspList.size());

		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	public static T_TTP[] retrieveTTP() throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_TTP[] returnStruct = null;
		short expwayCode, inhibition, picCode1, picCode2, picCode3, picCode4 = 0, picCode5 = 0, flashing;
		byte displayMode, toggleMode;
		int catLabel, seqNo, templateId;
		String line1, line2, line3, line4, line5, line6;
		String lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6;

		try {

			conn = DB_Connection.getOperationConnection();

			final String query = "select EXPWAY_CODE,CATEGORY_LABEL,TTP_SEQ_NO, INHIBITION, LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6,"
					+ " LINE_COLOR_1, LINE_COLOR_2, LINE_COLOR_3, LINE_COLOR_4, LINE_COLOR_5, LINE_COLOR_6, TEMPLATE_ID, "
					+ " PIC_CODE_1, PIC_CODE_2, PIC_CODE_3, FLASHING, DISPLAY_MODE, TOGGLE_MODE, PIC_CODE_4, PIC_CODE_5 from DBO.TTP_LIBRARY";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();

			LinkedList<T_TTP> ttpList = new LinkedList<T_TTP>();
			while (rs.next()) {
				expwayCode = rs.getShort("EXPWAY_CODE");
				catLabel = rs.getInt("CATEGORY_LABEL");
				seqNo = rs.getInt("TTP_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");

				line1 = GlobalVars.ChangeNull(rs.getString("LINE_1"));
				line2 = GlobalVars.ChangeNull(rs.getString("LINE_2"));
				line3 = GlobalVars.ChangeNull(rs.getString("LINE_3"));
				line4 = GlobalVars.ChangeNull(rs.getString("LINE_4"));
				line5 = GlobalVars.ChangeNull(rs.getString("LINE_5"));
				line6 = GlobalVars.ChangeNull(rs.getString("LINE_6"));
				lineColor1 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_1"));
				lineColor2 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_2"));
				lineColor3 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_3"));
				lineColor4 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_4"));
				lineColor5 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_5"));
				lineColor6 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_6"));

				templateId = rs.getInt("TEMPLATE_ID");
				picCode1 = rs.getShort("PIC_CODE_1");
				picCode2 = rs.getShort("PIC_CODE_2");
				picCode3 = rs.getShort("PIC_CODE_3");
				picCode4 = rs.getShort("PIC_CODE_4");
				picCode5 = rs.getShort("PIC_CODE_5");
				flashing = rs.getShort("FLASHING");
				displayMode = (byte) rs.getInt("DISPLAY_MODE");
				toggleMode = (byte) rs.getInt("TOGGLE_MODE");
				T_TTP ttpLib = new T_TTP(expwayCode, catLabel, inhibition, seqNo, templateId, line1, line2, line3,
						line4, line5, line6, lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6,
						picCode1, picCode2, picCode3, picCode4, picCode5, flashing, displayMode, toggleMode);
				ttpList.add(ttpLib);
			}
			if (ttpList.size() != 0) {
				returnStruct = ttpList.toArray(new T_TTP[0]);
			} else {
				returnStruct = new T_TTP[0];
			}

			log.debug("ttpList.size=" + ttpList.size());

		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	public static T_TEP[] retrieveTEP() throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_TEP[] returnStruct = null;
		short expwayCode, inhibition, picCode1, picCode2, picCode3, picCode4 = 0, picCode5 = 0, flashing;
		byte displayMode, toggleMode;
		int catLabel, seqNo, templateId;
		String line1, line2, line3, line4, line5, line6;
		String lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6;

		try {

			conn = DB_Connection.getOperationConnection();

			final String query = "select EXPWAY_CODE,CATEGORY_LABEL,TEP_SEQ_NO, INHIBITION, LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6,"
					+ " LINE_COLOR_1, LINE_COLOR_2, LINE_COLOR_3, LINE_COLOR_4, LINE_COLOR_5, LINE_COLOR_6, TEMPLATE_ID, "
					+ " PIC_CODE_1, PIC_CODE_2, PIC_CODE_3, FLASHING, DISPLAY_MODE, TOGGLE_MODE, PIC_CODE_4, PIC_CODE_5 from DBO.TEP_LIBRARY";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();

			LinkedList<T_TEP> tepList = new LinkedList<T_TEP>();
			while (rs.next()) {
				expwayCode = rs.getShort("EXPWAY_CODE");
				catLabel = rs.getInt("CATEGORY_LABEL");
				seqNo = rs.getInt("TEP_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");

				line1 = GlobalVars.ChangeNull(rs.getString("LINE_1"));
				line2 = GlobalVars.ChangeNull(rs.getString("LINE_2"));
				line3 = GlobalVars.ChangeNull(rs.getString("LINE_3"));
				line4 = GlobalVars.ChangeNull(rs.getString("LINE_4"));
				line5 = GlobalVars.ChangeNull(rs.getString("LINE_5"));
				line6 = GlobalVars.ChangeNull(rs.getString("LINE_6"));
				lineColor1 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_1"));
				lineColor2 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_2"));
				lineColor3 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_3"));
				lineColor4 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_4"));
				lineColor5 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_5"));
				lineColor6 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_6"));

				templateId = rs.getInt("TEMPLATE_ID");
				picCode1 = rs.getShort("PIC_CODE_1");
				picCode2 = rs.getShort("PIC_CODE_2");
				picCode3 = rs.getShort("PIC_CODE_3");
				picCode4 = rs.getShort("PIC_CODE_4");
				picCode5 = rs.getShort("PIC_CODE_5");
				flashing = rs.getShort("FLASHING");
				displayMode = (byte) rs.getInt("DISPLAY_MODE");
				toggleMode = (byte) rs.getInt("TOGGLE_MODE");
				T_TEP tepLib = new T_TEP(expwayCode, catLabel, inhibition, seqNo, templateId, line1, line2, line3,
						line4, line5, line6, lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6,
						picCode1, picCode2, picCode3, picCode4, picCode5, flashing, displayMode, toggleMode);
				tepList.add(tepLib);
			}
			if (tepList.size() != 0) {
				returnStruct = tepList.toArray(new T_TEP[0]);
			} else {
				returnStruct = new T_TEP[0];
			}

			log.debug("tepList.size=" + tepList.size());

		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	public static T_TIP[] retrieveTIP() throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_TIP[] returnStruct = null;
		short expwayCode, inhibition, picCode1, picCode2, picCode3, picCode4 = 0, picCode5 = 0, flashing;
		byte displayMode, toggleMode;
		int catLabel, seqNo, templateId;
		String line1, line2, line3, line4, line5, line6;
		String lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6;

		try {

			conn = DB_Connection.getOperationConnection();

			final String query = "select EXPWAY_CODE,CATEGORY_LABEL,TIP_SEQ_NO, INHIBITION, LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6,"
					+ " LINE_COLOR_1, LINE_COLOR_2, LINE_COLOR_3, LINE_COLOR_4, LINE_COLOR_5, LINE_COLOR_6, TEMPLATE_ID, "
					+ " PIC_CODE_1, PIC_CODE_2, PIC_CODE_3, FLASHING, DISPLAY_MODE, TOGGLE_MODE, PIC_CODE_4, PIC_CODE_5 from DBO.TIP_LIBRARY";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();

			LinkedList<T_TIP> tipList = new LinkedList<T_TIP>();
			while (rs.next()) {
				expwayCode = rs.getShort("EXPWAY_CODE");
				catLabel = rs.getInt("CATEGORY_LABEL");
				seqNo = rs.getInt("TIP_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");

				line1 = GlobalVars.ChangeNull(rs.getString("LINE_1"));
				line2 = GlobalVars.ChangeNull(rs.getString("LINE_2"));
				line3 = GlobalVars.ChangeNull(rs.getString("LINE_3"));
				line4 = GlobalVars.ChangeNull(rs.getString("LINE_4"));
				line5 = GlobalVars.ChangeNull(rs.getString("LINE_5"));
				line6 = GlobalVars.ChangeNull(rs.getString("LINE_6"));
				lineColor1 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_1"));
				lineColor2 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_2"));
				lineColor3 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_3"));
				lineColor4 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_4"));
				lineColor5 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_5"));
				lineColor6 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_6"));

				templateId = rs.getInt("TEMPLATE_ID");
				picCode1 = rs.getShort("PIC_CODE_1");
				picCode2 = rs.getShort("PIC_CODE_2");
				picCode3 = rs.getShort("PIC_CODE_3");
				picCode4 = rs.getShort("PIC_CODE_4");
				picCode5 = rs.getShort("PIC_CODE_5");
				flashing = rs.getShort("FLASHING");
				displayMode = (byte) rs.getInt("DISPLAY_MODE");
				toggleMode = (byte) rs.getInt("TOGGLE_MODE");
				T_TIP tipLib = new T_TIP(expwayCode, catLabel, inhibition, seqNo, templateId, line1, line2, line3,
						line4, line5, line6, lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6,
						picCode1, picCode2, picCode3, picCode4, picCode5, flashing, displayMode, toggleMode);
				tipList.add(tipLib);
			}
			if (tipList.size() != 0) {
				returnStruct = tipList.toArray(new T_TIP[0]);
			} else {
				returnStruct = new T_TIP[0];
			}
			log.debug("tipList.size=" + tipList.size());

		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	public static T_TIC[] retrieveTIC() throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_TIC[] returnStruct = null;
		short expwayCode, inhibition, picCode1, picCode2, picCode3, picCode4 = 0, picCode5 = 0, flashing;
		byte displayMode, toggleMode;
		int catLabel, seqNo, templateId;
		String line1, line2, line3, line4, line5, line6;
		String lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6;

		try {

			conn = DB_Connection.getOperationConnection();

			final String query = "select EXPWAY_CODE,CATEGORY_LABEL,TIC_SEQ_NO, INHIBITION, LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6,"
					+ " LINE_COLOR_1, LINE_COLOR_2, LINE_COLOR_3, LINE_COLOR_4, LINE_COLOR_5, LINE_COLOR_6, TEMPLATE_ID, "
					+ " PIC_CODE_1, PIC_CODE_2, PIC_CODE_3, FLASHING, DISPLAY_MODE, TOGGLE_MODE, PIC_CODE_4, PIC_CODE_5 from DBO.TIC_LIBRARY";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();

			LinkedList<T_TIC> ticList = new LinkedList<T_TIC>();
			while (rs.next()) {
				expwayCode = rs.getShort("EXPWAY_CODE");
				catLabel = rs.getInt("CATEGORY_LABEL");
				seqNo = rs.getInt("TIC_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");

				line1 = GlobalVars.ChangeNull(rs.getString("LINE_1"));
				line2 = GlobalVars.ChangeNull(rs.getString("LINE_2"));
				line3 = GlobalVars.ChangeNull(rs.getString("LINE_3"));
				line4 = GlobalVars.ChangeNull(rs.getString("LINE_4"));
				line5 = GlobalVars.ChangeNull(rs.getString("LINE_5"));
				line6 = GlobalVars.ChangeNull(rs.getString("LINE_6"));
				lineColor1 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_1"));
				lineColor2 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_2"));
				lineColor3 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_3"));
				lineColor4 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_4"));
				lineColor5 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_5"));
				lineColor6 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_6"));

				templateId = rs.getInt("TEMPLATE_ID");
				picCode1 = rs.getShort("PIC_CODE_1");
				picCode2 = rs.getShort("PIC_CODE_2");
				picCode3 = rs.getShort("PIC_CODE_3");
				picCode4 = rs.getShort("PIC_CODE_4");
				picCode5 = rs.getShort("PIC_CODE_5");
				flashing = rs.getShort("FLASHING");
				displayMode = (byte) rs.getInt("DISPLAY_MODE");
				toggleMode = (byte) rs.getInt("TOGGLE_MODE");
				T_TIC ticLib = new T_TIC(expwayCode, catLabel, inhibition, seqNo, templateId, line1, line2, line3,
						line4, line5, line6, lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6,
						picCode1, picCode2, picCode3, picCode4, picCode5, flashing, displayMode, toggleMode);
				ticList.add(ticLib);
			}
			if (ticList.size() != 0) {
				returnStruct = ticList.toArray(new T_TIC[0]);
			} else {
				returnStruct = new T_TIC[0];
			}

			log.debug("ticList.size=" + ticList.size());

		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	public static T_TSP[] retrieveTSP(short eway_code, int cate) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_TSP[] returnStruct = null;
		short expwayCode, inhibition, picCode1, picCode2, picCode3, picCode4 = 0, picCode5 = 0, flashing;
		byte displayMode, toggleMode;
		int catLabel, seqNo, templateId;
		String line1, line2, line3, line4, line5, line6;
		String lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6;

		try {

			conn = DB_Connection.getOperationConnection();

			final String query = "select EXPWAY_CODE,CATEGORY_LABEL,TSP_SEQ_NO, INHIBITION, LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6,"
					+ " LINE_COLOR_1, LINE_COLOR_2, LINE_COLOR_3, LINE_COLOR_4, LINE_COLOR_5, LINE_COLOR_6, TEMPLATE_ID, "
					+ " PIC_CODE_1, PIC_CODE_2, PIC_CODE_3, FLASHING, DISPLAY_MODE, TOGGLE_MODE, PIC_CODE_4, PIC_CODE_5 from DBO.TSP_LIBRARY"
					+ " where EXPWAY_CODE = ? and CATEGORY_LABEL = ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setShort(1, eway_code);
			pstmt.setInt(2, cate);
			rs = pstmt.executeQuery();

			LinkedList<T_TSP> tspList = new LinkedList<T_TSP>();
			while (rs.next()) {
				expwayCode = rs.getShort("EXPWAY_CODE");
				catLabel = rs.getInt("CATEGORY_LABEL");
				seqNo = rs.getInt("TSP_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");

				line1 = GlobalVars.ChangeNull(rs.getString("LINE_1"));
				line2 = GlobalVars.ChangeNull(rs.getString("LINE_2"));
				line3 = GlobalVars.ChangeNull(rs.getString("LINE_3"));
				line4 = GlobalVars.ChangeNull(rs.getString("LINE_4"));
				line5 = GlobalVars.ChangeNull(rs.getString("LINE_5"));
				line6 = GlobalVars.ChangeNull(rs.getString("LINE_6"));
				lineColor1 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_1"));
				lineColor2 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_2"));
				lineColor3 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_3"));
				lineColor4 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_4"));
				lineColor5 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_5"));
				lineColor6 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_6"));

				templateId = rs.getInt("TEMPLATE_ID");
				picCode1 = rs.getShort("PIC_CODE_1");
				picCode2 = rs.getShort("PIC_CODE_2");
				picCode3 = rs.getShort("PIC_CODE_3");
				picCode4 = rs.getShort("PIC_CODE_4");
				picCode5 = rs.getShort("PIC_CODE_5");
				flashing = rs.getShort("FLASHING");
				displayMode = (byte) rs.getInt("DISPLAY_MODE");
				toggleMode = (byte) rs.getInt("TOGGLE_MODE");
				T_TSP tspLib = new T_TSP(expwayCode, catLabel, inhibition, seqNo, templateId, line1, line2, line3,
						line4, line5, line6, lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6,
						picCode1, picCode2, picCode3, picCode4, picCode5, flashing, displayMode, toggleMode);
				tspList.add(tspLib);
			}
			if (tspList.size() != 0) {
				returnStruct = tspList.toArray(new T_TSP[0]);
			} else {
				returnStruct = new T_TSP[0];
			}

			log.debug("tspList.size=" + tspList.size());

		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	public static T_TTP[] retrieveTTP(short eway_code, int cate) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_TTP[] returnStruct = null;
		short expwayCode, inhibition, picCode1, picCode2, picCode3, picCode4 = 0, picCode5 = 0, flashing;
		byte displayMode, toggleMode;
		int catLabel, seqNo, templateId;
		String line1, line2, line3, line4, line5, line6;
		String lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6;

		try {

			conn = DB_Connection.getOperationConnection();

			final String query = "select EXPWAY_CODE,CATEGORY_LABEL,TTP_SEQ_NO, INHIBITION, LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6,"
					+ " LINE_COLOR_1, LINE_COLOR_2, LINE_COLOR_3, LINE_COLOR_4, LINE_COLOR_5, LINE_COLOR_6, TEMPLATE_ID, "
					+ " PIC_CODE_1, PIC_CODE_2, PIC_CODE_3, FLASHING, DISPLAY_MODE, TOGGLE_MODE, PIC_CODE_4, PIC_CODE_5 from DBO.TTP_LIBRARY"
					+ " where EXPWAY_CODE = ? and CATEGORY_LABEL = ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setShort(1, eway_code);
			pstmt.setInt(2, cate);
			rs = pstmt.executeQuery();

			LinkedList<T_TTP> ttpList = new LinkedList<T_TTP>();
			while (rs.next()) {
				expwayCode = rs.getShort("EXPWAY_CODE");
				catLabel = rs.getInt("CATEGORY_LABEL");
				seqNo = rs.getInt("TTP_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");

				line1 = GlobalVars.ChangeNull(rs.getString("LINE_1"));
				line2 = GlobalVars.ChangeNull(rs.getString("LINE_2"));
				line3 = GlobalVars.ChangeNull(rs.getString("LINE_3"));
				line4 = GlobalVars.ChangeNull(rs.getString("LINE_4"));
				line5 = GlobalVars.ChangeNull(rs.getString("LINE_5"));
				line6 = GlobalVars.ChangeNull(rs.getString("LINE_6"));
				lineColor1 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_1"));
				lineColor2 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_2"));
				lineColor3 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_3"));
				lineColor4 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_4"));
				lineColor5 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_5"));
				lineColor6 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_6"));

				templateId = rs.getInt("TEMPLATE_ID");
				picCode1 = rs.getShort("PIC_CODE_1");
				picCode2 = rs.getShort("PIC_CODE_2");
				picCode3 = rs.getShort("PIC_CODE_3");
				picCode4 = rs.getShort("PIC_CODE_4");
				picCode5 = rs.getShort("PIC_CODE_5");
				flashing = rs.getShort("FLASHING");
				displayMode = (byte) rs.getInt("DISPLAY_MODE");
				toggleMode = (byte) rs.getInt("TOGGLE_MODE");
				T_TTP ttpLib = new T_TTP(expwayCode, catLabel, inhibition, seqNo, templateId, line1, line2, line3,
						line4, line5, line6, lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6,
						picCode1, picCode2, picCode3, picCode4, picCode5, flashing, displayMode, toggleMode);
				ttpList.add(ttpLib);
			}
			if (ttpList.size() != 0) {
				returnStruct = ttpList.toArray(new T_TTP[0]);
			} else {
				returnStruct = new T_TTP[0];
			}

			log.debug("ttpList.size=" + ttpList.size());

		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	public static T_TEP[] retrieveTEP(short eway_code, int cate) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_TEP[] returnStruct = null;
		short expwayCode, inhibition, picCode1, picCode2, picCode3, picCode4 = 0, picCode5 = 0, flashing;
		byte displayMode, toggleMode;
		int catLabel, seqNo, templateId;
		String line1, line2, line3, line4, line5, line6;
		String lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6;

		try {

			conn = DB_Connection.getOperationConnection();

			final String query = "select EXPWAY_CODE,CATEGORY_LABEL,TEP_SEQ_NO, INHIBITION, LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6,"
					+ " LINE_COLOR_1, LINE_COLOR_2, LINE_COLOR_3, LINE_COLOR_4, LINE_COLOR_5, LINE_COLOR_6, TEMPLATE_ID, "
					+ " PIC_CODE_1, PIC_CODE_2, PIC_CODE_3, FLASHING, DISPLAY_MODE, TOGGLE_MODE, PIC_CODE_4, PIC_CODE_5 from DBO.TEP_LIBRARY"
					+ " where EXPWAY_CODE = ? and CATEGORY_LABEL = ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setShort(1, eway_code);
			pstmt.setInt(2, cate);
			rs = pstmt.executeQuery();

			LinkedList<T_TEP> tepList = new LinkedList<T_TEP>();
			while (rs.next()) {
				expwayCode = rs.getShort("EXPWAY_CODE");
				catLabel = rs.getInt("CATEGORY_LABEL");
				seqNo = rs.getInt("TEP_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");

				line1 = GlobalVars.ChangeNull(rs.getString("LINE_1"));
				line2 = GlobalVars.ChangeNull(rs.getString("LINE_2"));
				line3 = GlobalVars.ChangeNull(rs.getString("LINE_3"));
				line4 = GlobalVars.ChangeNull(rs.getString("LINE_4"));
				line5 = GlobalVars.ChangeNull(rs.getString("LINE_5"));
				line6 = GlobalVars.ChangeNull(rs.getString("LINE_6"));
				lineColor1 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_1"));
				lineColor2 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_2"));
				lineColor3 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_3"));
				lineColor4 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_4"));
				lineColor5 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_5"));
				lineColor6 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_6"));

				templateId = rs.getInt("TEMPLATE_ID");
				picCode1 = rs.getShort("PIC_CODE_1");
				picCode2 = rs.getShort("PIC_CODE_2");
				picCode3 = rs.getShort("PIC_CODE_3");
				picCode4 = rs.getShort("PIC_CODE_4");
				picCode5 = rs.getShort("PIC_CODE_5");
				flashing = rs.getShort("FLASHING");
				displayMode = (byte) rs.getInt("DISPLAY_MODE");
				toggleMode = (byte) rs.getInt("TOGGLE_MODE");
				T_TEP tepLib = new T_TEP(expwayCode, catLabel, inhibition, seqNo, templateId, line1, line2, line3,
						line4, line5, line6, lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6,
						picCode1, picCode2, picCode3, picCode4, picCode5, flashing, displayMode, toggleMode);
				tepList.add(tepLib);
			}
			if (tepList.size() != 0) {
				returnStruct = tepList.toArray(new T_TEP[0]);
			} else {
				returnStruct = new T_TEP[0];
			}

			log.debug("tepList.size=" + tepList.size());

		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	public static T_TIP[] retrieveTIP(short eway_code, int cate) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_TIP[] returnStruct = null;
		short expwayCode, inhibition, picCode1, picCode2, picCode3, picCode4 = 0, picCode5 = 0, flashing;
		byte displayMode, toggleMode;
		int catLabel, seqNo, templateId;
		String line1, line2, line3, line4, line5, line6;
		String lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6;

		try {

			conn = DB_Connection.getOperationConnection();

			final String query = "select EXPWAY_CODE,CATEGORY_LABEL,TIP_SEQ_NO, INHIBITION, LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6,"
					+ " LINE_COLOR_1, LINE_COLOR_2, LINE_COLOR_3, LINE_COLOR_4, LINE_COLOR_5, LINE_COLOR_6, TEMPLATE_ID, "
					+ " PIC_CODE_1, PIC_CODE_2, PIC_CODE_3, FLASHING, DISPLAY_MODE, TOGGLE_MODE, PIC_CODE_4, PIC_CODE_5 from DBO.TIP_LIBRARY"
					+ " where EXPWAY_CODE = ? and CATEGORY_LABEL = ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setShort(1, eway_code);
			pstmt.setInt(2, cate);
			rs = pstmt.executeQuery();

			LinkedList<T_TIP> tipList = new LinkedList<T_TIP>();
			while (rs.next()) {
				expwayCode = rs.getShort("EXPWAY_CODE");
				catLabel = rs.getInt("CATEGORY_LABEL");
				seqNo = rs.getInt("TIP_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");

				line1 = GlobalVars.ChangeNull(rs.getString("LINE_1"));
				line2 = GlobalVars.ChangeNull(rs.getString("LINE_2"));
				line3 = GlobalVars.ChangeNull(rs.getString("LINE_3"));
				line4 = GlobalVars.ChangeNull(rs.getString("LINE_4"));
				line5 = GlobalVars.ChangeNull(rs.getString("LINE_5"));
				line6 = GlobalVars.ChangeNull(rs.getString("LINE_6"));
				lineColor1 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_1"));
				lineColor2 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_2"));
				lineColor3 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_3"));
				lineColor4 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_4"));
				lineColor5 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_5"));
				lineColor6 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_6"));

				templateId = rs.getInt("TEMPLATE_ID");
				picCode1 = rs.getShort("PIC_CODE_1");
				picCode2 = rs.getShort("PIC_CODE_2");
				picCode3 = rs.getShort("PIC_CODE_3");
				picCode4 = rs.getShort("PIC_CODE_4");
				picCode5 = rs.getShort("PIC_CODE_5");
				flashing = rs.getShort("FLASHING");
				displayMode = (byte) rs.getInt("DISPLAY_MODE");
				toggleMode = (byte) rs.getInt("TOGGLE_MODE");
				T_TIP tipLib = new T_TIP(expwayCode, catLabel, inhibition, seqNo, templateId, line1, line2, line3,
						line4, line5, line6, lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6,
						picCode1, picCode2, picCode3, picCode4, picCode5, flashing, displayMode, toggleMode);
				tipList.add(tipLib);
			}
			if (tipList.size() != 0) {
				returnStruct = tipList.toArray(new T_TIP[0]);
			} else {
				returnStruct = new T_TIP[0];
			}
			log.debug("tipList.size=" + tipList.size());

		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	public static T_TIC[] retrieveTIC(short eway_code, int cate) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		T_TIC[] returnStruct = null;
		short expwayCode, inhibition, picCode1, picCode2, picCode3, picCode4 = 0, picCode5 = 0, flashing;
		byte displayMode, toggleMode;
		int catLabel, seqNo, templateId;
		String line1, line2, line3, line4, line5, line6;
		String lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6;

		try {

			conn = DB_Connection.getOperationConnection();

			final String query = "select EXPWAY_CODE,CATEGORY_LABEL,TIC_SEQ_NO, INHIBITION, LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6,"
					+ " LINE_COLOR_1, LINE_COLOR_2, LINE_COLOR_3, LINE_COLOR_4, LINE_COLOR_5, LINE_COLOR_6, TEMPLATE_ID, "
					+ " PIC_CODE_1, PIC_CODE_2, PIC_CODE_3, FLASHING, DISPLAY_MODE, TOGGLE_MODE, PIC_CODE_4, PIC_CODE_5 from DBO.TIC_LIBRARY"
					+ " where EXPWAY_CODE = ? and CATEGORY_LABEL = ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setShort(1, eway_code);
			pstmt.setInt(2, cate);
			rs = pstmt.executeQuery();

			LinkedList<T_TIC> ticList = new LinkedList<T_TIC>();
			while (rs.next()) {
				expwayCode = rs.getShort("EXPWAY_CODE");
				catLabel = rs.getInt("CATEGORY_LABEL");
				seqNo = rs.getInt("TIC_SEQ_NO");
				inhibition = rs.getShort("INHIBITION");

				line1 = GlobalVars.ChangeNull(rs.getString("LINE_1"));
				line2 = GlobalVars.ChangeNull(rs.getString("LINE_2"));
				line3 = GlobalVars.ChangeNull(rs.getString("LINE_3"));
				line4 = GlobalVars.ChangeNull(rs.getString("LINE_4"));
				line5 = GlobalVars.ChangeNull(rs.getString("LINE_5"));
				line6 = GlobalVars.ChangeNull(rs.getString("LINE_6"));
				lineColor1 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_1"));
				lineColor2 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_2"));
				lineColor3 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_3"));
				lineColor4 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_4"));
				lineColor5 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_5"));
				lineColor6 = GlobalVars.ChangeNull(rs.getString("LINE_COLOR_6"));

				templateId = rs.getInt("TEMPLATE_ID");
				picCode1 = rs.getShort("PIC_CODE_1");
				picCode2 = rs.getShort("PIC_CODE_2");
				picCode3 = rs.getShort("PIC_CODE_3");
				picCode4 = rs.getShort("PIC_CODE_4");
				picCode5 = rs.getShort("PIC_CODE_5");
				flashing = rs.getShort("FLASHING");
				displayMode = (byte) rs.getInt("DISPLAY_MODE");
				toggleMode = (byte) rs.getInt("TOGGLE_MODE");
				T_TIC ticLib = new T_TIC(expwayCode, catLabel, inhibition, seqNo, templateId, line1, line2, line3,
						line4, line5, line6, lineColor1, lineColor2, lineColor3, lineColor4, lineColor5, lineColor6,
						picCode1, picCode2, picCode3, picCode4, picCode5, flashing, displayMode, toggleMode);
				ticList.add(ticLib);
			}
			if (ticList.size() != 0) {
				returnStruct = ticList.toArray(new T_TIC[0]);
			} else {
				returnStruct = new T_TIC[0];
			}

			log.debug("ticList.size=" + ticList.size());

		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	public static int replaceTSP(short eway_code, int cate, T_TSP[] tspSeq) throws SQLException {
		log.debug("DB_VMS_Lib.replaceTSP() START");

		final String update = "insert into DBO.TSP_LIBRARY (TSP_SEQ_NO, EXPWAY_CODE, CATEGORY_LABEL, INHIBITION, "
				+ "LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6, "
				+ "PIC_CODE_1, PIC_CODE_2, PIC_CODE_3, PIC_CODE_4, PIC_CODE_5, "
				+ "FLASHING, LINE_COLOR_1, LINE_COLOR_2, LINE_COLOR_3,LINE_COLOR_4,LINE_COLOR_5,LINE_COLOR_6,"
				+ "TEMPLATE_ID,  DISPLAY_MODE, TOGGLE_MODE) " + "values (?,?,?,?," + "?,?,?,?,?,?," + "?,?,?,?,?,"
				+ "?,?,?,?,?,?,?," + "?,?,?)";
		final String delete = "delete from DBO.TSP_LIBRARY where EXPWAY_CODE=? AND CATEGORY_LABEL= ?";

		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			DB_Connection.setAutoCommit(conn, false);
			// execute delete
			pstmt = conn.prepareStatement(delete);
			pstmt.setShort(1, eway_code);
			pstmt.setInt(2, cate);
			count += pstmt.executeUpdate();
			pstmt.close();
			// execute insert
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < tspSeq.length; i++) {
				pstmt.setInt(1, tspSeq[i].seq_No);
				pstmt.setInt(2, tspSeq[i].eway_code);
				pstmt.setInt(3, tspSeq[i].category_label);
				pstmt.setInt(4, tspSeq[i].Inhibition);
				pstmt.setString(5, tspSeq[i].Line1);
				pstmt.setString(6, tspSeq[i].Line2);
				pstmt.setString(7, tspSeq[i].Line3);
				pstmt.setString(8, tspSeq[i].Line4);
				pstmt.setString(9, tspSeq[i].Line5);
				pstmt.setString(10, tspSeq[i].Line6);
				pstmt.setShort(11, tspSeq[i].PicCode1);
				pstmt.setShort(12, tspSeq[i].PicCode2);
				pstmt.setShort(13, tspSeq[i].PicCode3);
				pstmt.setShort(14, tspSeq[i].PicCode4);
				pstmt.setShort(15, tspSeq[i].PicCode5);
				pstmt.setShort(16, tspSeq[i].Flashing);
				pstmt.setString(17, tspSeq[i].LineColor1);
				pstmt.setString(18, tspSeq[i].LineColor2);
				pstmt.setString(19, tspSeq[i].LineColor3);
				pstmt.setString(20, tspSeq[i].LineColor4);
				pstmt.setString(21, tspSeq[i].LineColor5);
				pstmt.setString(22, tspSeq[i].LineColor6);
				pstmt.setInt(23, tspSeq[i].templateId);
				pstmt.setByte(24, tspSeq[i].DisplayMode);
				pstmt.setByte(25, tspSeq[i].ToggleMode);
				// insert if expressway code and category label are the same.
				pstmt.addBatch();
			}
			pstmt.executeBatch();
			DB_Connection.commit(conn);
			log.debug("DB_VMS_Lib.replaceTSP() END");
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	}

	public static int replaceTTP(short eway_code, int cate, T_TTP[] ttpSeq) throws SQLException {
		log.debug("DB_VMS_Lib.replaceTTP() START");

		final String update = "insert into DBO.TTP_LIBRARY (TTP_SEQ_NO, EXPWAY_CODE, CATEGORY_LABEL, INHIBITION, "
				+ "LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6, "
				+ "PIC_CODE_1, PIC_CODE_2, PIC_CODE_3, PIC_CODE_4, PIC_CODE_5, "
				+ "FLASHING, LINE_COLOR_1, LINE_COLOR_2, LINE_COLOR_3,LINE_COLOR_4,LINE_COLOR_5,LINE_COLOR_6,"
				+ "TEMPLATE_ID,  DISPLAY_MODE, TOGGLE_MODE) " + "values (?,?,?,?," + "?,?,?,?,?,?," + "?,?,?,?,?,"
				+ "?,?,?,?,?,?,?," + "?,?,?)";
		final String delete = "delete from DBO.TTP_LIBRARY where EXPWAY_CODE=? AND CATEGORY_LABEL= ?";

		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			DB_Connection.setAutoCommit(conn, false);
			// execute delete
			pstmt = conn.prepareStatement(delete);
			pstmt.setShort(1, eway_code);
			pstmt.setInt(2, cate);
			count += pstmt.executeUpdate();
			pstmt.close();
			// execute insert
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < ttpSeq.length; i++) {
				pstmt.setInt(1, ttpSeq[i].seq_No);
				pstmt.setInt(2, ttpSeq[i].eway_code);
				pstmt.setInt(3, ttpSeq[i].category_label);
				pstmt.setInt(4, ttpSeq[i].Inhibition);
				pstmt.setString(5, ttpSeq[i].Line1);
				pstmt.setString(6, ttpSeq[i].Line2);
				pstmt.setString(7, ttpSeq[i].Line3);
				pstmt.setString(8, ttpSeq[i].Line4);
				pstmt.setString(9, ttpSeq[i].Line5);
				pstmt.setString(10, ttpSeq[i].Line6);
				pstmt.setShort(11, ttpSeq[i].PicCode1);
				pstmt.setShort(12, ttpSeq[i].PicCode2);
				pstmt.setShort(13, ttpSeq[i].PicCode3);
				pstmt.setShort(14, ttpSeq[i].PicCode4);
				pstmt.setShort(15, ttpSeq[i].PicCode5);
				pstmt.setShort(16, ttpSeq[i].Flashing);
				pstmt.setString(17, ttpSeq[i].LineColor1);
				pstmt.setString(18, ttpSeq[i].LineColor2);
				pstmt.setString(19, ttpSeq[i].LineColor3);
				pstmt.setString(20, ttpSeq[i].LineColor4);
				pstmt.setString(21, ttpSeq[i].LineColor5);
				pstmt.setString(22, ttpSeq[i].LineColor6);
				pstmt.setInt(23, ttpSeq[i].templateId);
				pstmt.setByte(24, ttpSeq[i].DisplayMode);
				pstmt.setByte(25, ttpSeq[i].ToggleMode);
				// insert if expressway code and category label are the same.
				pstmt.addBatch();
			}
			pstmt.executeBatch();
			DB_Connection.commit(conn);
			log.debug("DB_VMS_Lib.replaceTTP() END");
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	}

	public static int replaceTEP(short eway_code, int cate, T_TEP[] tepSeq) throws SQLException {
		log.debug("DB_VMS_Lib.replaceTEP() START");

		final String update = "insert into DBO.TEP_LIBRARY (TEP_SEQ_NO, EXPWAY_CODE, CATEGORY_LABEL, INHIBITION, "
				+ "LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6, "
				+ "PIC_CODE_1, PIC_CODE_2, PIC_CODE_3, PIC_CODE_4, PIC_CODE_5, "
				+ "FLASHING, LINE_COLOR_1, LINE_COLOR_2, LINE_COLOR_3,LINE_COLOR_4,LINE_COLOR_5,LINE_COLOR_6,"
				+ "TEMPLATE_ID,  DISPLAY_MODE, TOGGLE_MODE) " + "values (?,?,?,?," + "?,?,?,?,?,?," + "?,?,?,?,?,"
				+ "?,?,?,?,?,?,?," + "?,?,?)";
		final String delete = "delete from DBO.TEP_LIBRARY where EXPWAY_CODE=? AND CATEGORY_LABEL= ?";

		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			DB_Connection.setAutoCommit(conn, false);
			// execute delete
			pstmt = conn.prepareStatement(delete);
			pstmt.setShort(1, eway_code);
			pstmt.setInt(2, cate);
			count += pstmt.executeUpdate();
			pstmt.close();
			// execute insert
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < tepSeq.length; i++) {
				pstmt.setInt(1, tepSeq[i].seq_No);
				pstmt.setInt(2, tepSeq[i].eway_code);
				pstmt.setInt(3, tepSeq[i].category_label);
				pstmt.setInt(4, tepSeq[i].Inhibition);
				pstmt.setString(5, tepSeq[i].Line1);
				pstmt.setString(6, tepSeq[i].Line2);
				pstmt.setString(7, tepSeq[i].Line3);
				pstmt.setString(8, tepSeq[i].Line4);
				pstmt.setString(9, tepSeq[i].Line5);
				pstmt.setString(10, tepSeq[i].Line6);
				pstmt.setShort(11, tepSeq[i].PicCode1);
				pstmt.setShort(12, tepSeq[i].PicCode2);
				pstmt.setShort(13, tepSeq[i].PicCode3);
				pstmt.setShort(14, tepSeq[i].PicCode4);
				pstmt.setShort(15, tepSeq[i].PicCode5);
				pstmt.setShort(16, tepSeq[i].Flashing);
				pstmt.setString(17, tepSeq[i].LineColor1);
				pstmt.setString(18, tepSeq[i].LineColor2);
				pstmt.setString(19, tepSeq[i].LineColor3);
				pstmt.setString(20, tepSeq[i].LineColor4);
				pstmt.setString(21, tepSeq[i].LineColor5);
				pstmt.setString(22, tepSeq[i].LineColor6);
				pstmt.setInt(23, tepSeq[i].templateId);
				pstmt.setByte(24, tepSeq[i].DisplayMode);
				pstmt.setByte(25, tepSeq[i].ToggleMode);
				// insert if expressway code and category label are the same.
				pstmt.addBatch();
			}
			pstmt.executeBatch();
			DB_Connection.commit(conn);
			log.debug("DB_VMS_Lib.replaceTEP() END");
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	}

	public static int replaceTIP(short eway_code, int cate, T_TIP[] tipSeq) throws SQLException {
		log.debug("DB_VMS_Lib.replaceTIP() START");

		final String update = "insert into DBO.TIP_LIBRARY (TIP_SEQ_NO, EXPWAY_CODE, CATEGORY_LABEL, INHIBITION, "
				+ "LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6, "
				+ "PIC_CODE_1, PIC_CODE_2, PIC_CODE_3, PIC_CODE_4, PIC_CODE_5, "
				+ "FLASHING, LINE_COLOR_1, LINE_COLOR_2, LINE_COLOR_3,LINE_COLOR_4,LINE_COLOR_5,LINE_COLOR_6,"
				+ "TEMPLATE_ID,  DISPLAY_MODE, TOGGLE_MODE) " + "values (?,?,?,?," + "?,?,?,?,?,?," + "?,?,?,?,?,"
				+ "?,?,?,?,?,?,?," + "?,?,?)";
		final String delete = "delete from DBO.TIP_LIBRARY where EXPWAY_CODE=? AND CATEGORY_LABEL= ?";

		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			DB_Connection.setAutoCommit(conn, false);
			// execute delete
			pstmt = conn.prepareStatement(delete);
			pstmt.setShort(1, eway_code);
			pstmt.setInt(2, cate);
			count += pstmt.executeUpdate();
			pstmt.close();
			// execute insert
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < tipSeq.length; i++) {
				pstmt.setInt(1, tipSeq[i].seq_No);
				pstmt.setInt(2, tipSeq[i].eway_code);
				pstmt.setInt(3, tipSeq[i].category_label);
				pstmt.setInt(4, tipSeq[i].Inhibition);
				pstmt.setString(5, tipSeq[i].Line1);
				pstmt.setString(6, tipSeq[i].Line2);
				pstmt.setString(7, tipSeq[i].Line3);
				pstmt.setString(8, tipSeq[i].Line4);
				pstmt.setString(9, tipSeq[i].Line5);
				pstmt.setString(10, tipSeq[i].Line6);
				pstmt.setShort(11, tipSeq[i].PicCode1);
				pstmt.setShort(12, tipSeq[i].PicCode2);
				pstmt.setShort(13, tipSeq[i].PicCode3);
				pstmt.setShort(14, tipSeq[i].PicCode4);
				pstmt.setShort(15, tipSeq[i].PicCode5);
				pstmt.setShort(16, tipSeq[i].Flashing);
				pstmt.setString(17, tipSeq[i].LineColor1);
				pstmt.setString(18, tipSeq[i].LineColor2);
				pstmt.setString(19, tipSeq[i].LineColor3);
				pstmt.setString(20, tipSeq[i].LineColor4);
				pstmt.setString(21, tipSeq[i].LineColor5);
				pstmt.setString(22, tipSeq[i].LineColor6);
				pstmt.setInt(23, tipSeq[i].templateId);
				pstmt.setByte(24, tipSeq[i].DisplayMode);
				pstmt.setByte(25, tipSeq[i].ToggleMode);
				// insert if expressway code and category label are the same.
				pstmt.addBatch();
			}
			pstmt.executeBatch();
			DB_Connection.commit(conn);
			log.debug("DB_VMS_Lib.replaceTIP() END");
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	}

	public static int replaceTIC(short eway_code, int cate, T_TIC[] ticSeq) throws SQLException {
		log.debug("DB_VMS_Lib.replaceTIC() START");

		final String update = "insert into DBO.TIC_LIBRARY (TIC_SEQ_NO, EXPWAY_CODE, CATEGORY_LABEL, INHIBITION, "
				+ "LINE_1, LINE_2, LINE_3, LINE_4, LINE_5, LINE_6, "
				+ "PIC_CODE_1, PIC_CODE_2, PIC_CODE_3, PIC_CODE_4, PIC_CODE_5, "
				+ "FLASHING, LINE_COLOR_1, LINE_COLOR_2, LINE_COLOR_3,LINE_COLOR_4,LINE_COLOR_5,LINE_COLOR_6,"
				+ "TEMPLATE_ID,  DISPLAY_MODE, TOGGLE_MODE) " + "values (?,?,?,?," + "?,?,?,?,?,?," + "?,?,?,?,?,"
				+ "?,?,?,?,?,?,?," + "?,?,?)";
		final String delete = "delete from DBO.TIC_LIBRARY where EXPWAY_CODE=? AND CATEGORY_LABEL= ?";

		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;
		try {
			conn = DB_Connection.getOperationConnection();
			DB_Connection.setAutoCommit(conn, false);
			// execute delete
			pstmt = conn.prepareStatement(delete);
			pstmt.setShort(1, eway_code);
			pstmt.setInt(2, cate);
			count += pstmt.executeUpdate();
			pstmt.close();
			// execute insert
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < ticSeq.length; i++) {
				pstmt.setInt(1, ticSeq[i].seq_No);
				pstmt.setInt(2, ticSeq[i].eway_code);
				pstmt.setInt(3, ticSeq[i].category_label);
				pstmt.setInt(4, ticSeq[i].Inhibition);
				pstmt.setString(5, ticSeq[i].Line1);
				pstmt.setString(6, ticSeq[i].Line2);
				pstmt.setString(7, ticSeq[i].Line3);
				pstmt.setString(8, ticSeq[i].Line4);
				pstmt.setString(9, ticSeq[i].Line5);
				pstmt.setString(10, ticSeq[i].Line6);
				pstmt.setShort(11, ticSeq[i].PicCode1);
				pstmt.setShort(12, ticSeq[i].PicCode2);
				pstmt.setShort(13, ticSeq[i].PicCode3);
				pstmt.setShort(14, ticSeq[i].PicCode4);
				pstmt.setShort(15, ticSeq[i].PicCode5);
				pstmt.setShort(16, ticSeq[i].Flashing);
				pstmt.setString(17, ticSeq[i].LineColor1);
				pstmt.setString(18, ticSeq[i].LineColor2);
				pstmt.setString(19, ticSeq[i].LineColor3);
				pstmt.setString(20, ticSeq[i].LineColor4);
				pstmt.setString(21, ticSeq[i].LineColor5);
				pstmt.setString(22, ticSeq[i].LineColor6);
				pstmt.setInt(23, ticSeq[i].templateId);
				pstmt.setByte(24, ticSeq[i].DisplayMode);
				pstmt.setByte(25, ticSeq[i].ToggleMode);
				// insert if expressway code and category label are the same.
				pstmt.addBatch();
			}
			pstmt.executeBatch();
			DB_Connection.commit(conn);
			log.debug("DB_VMS_Lib.replaceTIC() END");
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return count;
	}

}
