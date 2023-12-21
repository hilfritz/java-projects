package itransport.oim.oie.db.his;

import java.sql.Array;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.HistCmdLogForViewing;
import itransport.HistEqpCmdLogStruct;
import itransport.HistIrCmdLogStruct;
import itransport.HistOpeCmdLogStruct;
import itransport.HistPPCmdLogStruct;
import itransport.IR;
import itransport.PrdPlanStruct;
import itransport.oim.oie.ir.IR_Item;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.pp.PP_Item;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.Utilities;
import itransport.oim.oie.util.logging.LogHandling;
import itransport.utils.DB_Connection;
import oracle.sql.ARRAY;
import oracle.sql.ArrayDescriptor;
import oracle.sql.STRUCT;
import oracle.sql.StructDescriptor;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * log operator commands into four tables in TI Hub database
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

public class DB_His_Log {
	private static Logger log = Logger.getLogger(DB_His_Log.class);
	// next cmd types should save to table: HIST_OPE_CMD_LOG
	public static final String CMD_TYPE_USER_LOGIN = "LOGIN"; // KEY=ZONE_ID
	public static final String CMD_TYPE_USER_LOGOUT = "LOGOUT"; // KEY=ZONE_ID
	public static final String CMD_TYPE_USER_ADD = "USER_A"; // USER ID
	public static final String CMD_TYPE_USER_MODIFY = "USER_M"; // USER ID
	public static final String CMD_TYPE_USER_DELETE = "USER_D"; // USER ID

	public static final String CMD_TYPE_ALARM_DELETE = "ALARM_D"; // NULL
	public static final String CMD_TYPE_AVALANCHE_FILTERING = "AVALA_FILT"; // NULL
	public static final String CMD_TYPE_EMAS_ACTION_PLAN_EXEC = "EMAS_AP_EXEC"; // ELS
																				// ID

	public static final String CMD_TYPE_UMH_ALARM_SEND = "UMH_ALARM_SEND";
	public static final String CMD_TYPE_UMH_CANCEL_DUP_ALARM = "CANCEL_DUPALARM";
	public static final String CMD_TYPE_UMH_REMOVE_BUFFER = "REMOVE_BUFFER";

	// next cmd types (ALL EQUIP CONTROL ) should save to table:
	// HIST_EQP_CMD_LOG
	public static final String SYS_ID_EMAS = "EM"; // SYSTEM ID FOR EMAS
	public static final String SYS_ID_GLIDE = "GL"; // SYSTEM ID FOR GLIDE
	public static final String SYS_ID_EA = "EA"; // SYSTEM ID FOR EMAS

	// next cmd types should save to table: HIST_IR_CMD_LOG
	// public static final String CMD_TYPE_IR_ADD = "Create";//IR_A"; //ADD AN
	// IR
	// public static final String CMD_TYPE_IR_UPDATE = "Update";//IR_U"; //IR
	// UPDATE
	// public static final String CMD_TYPE_IR_CLOSE = "Close";//IR_C"; //IR
	// CLOSE
	// public static final String CMD_TYPE_IR_DELETE = "Delete";//IR_D"; //IR
	// DELETE
	// public static final String CMD_TYPE_IP_EXECUTE = "Execute";//IP_E"; //IP
	// EXECUTE

	// next cmd types should save to table: HIST_PP_CMD_LOG
	// public static final String CMD_TYPE_PREDEFINED_PLAN_ADD =
	// "Create";//PP_A"; //ADD A PREDEFINED PLAN
	// public static final String CMD_TYPE_PREDEFINED_PLAN_UPDATE =
	// "Update";//PP_U"; //UPDATE A PREDEFINED PLAN
	// public static final String CMD_TYPE_PREDEFINED_PLAN_DELETE =
	// "Delete";//PP_D"; //DELETE A PREDEFINED PLAN
	// public static final String CMD_TYPE_PREDEFINED_PLAN_EXECUTE =
	// "Execute";//PP_E"; //EXECUTE A PREDEFINED PLAN

	// public static final String CMD_TYPE_SCHEDULED_PLAN_ADD = "SPP_A"; //ADD A
	// PREDEFINED PLAN
	// public static final String CMD_TYPE_SCHEDULED_PLAN_MODIFY = "SPP_M";
	// //UPDATE A PREDEFINED PLAN
	// public static final String CMD_TYPE_SCHEDULED_PLAN_DELETE = "SPP_D";
	// //DELETE A PREDEFINED PLAN

	private static final int user_id_L = 10;
	private static final int IW_ID_L = 3;
	private static final int USER_PROF_L = 3;

	// EQP
	private static final int EQP_SYS_ID_L = 2;
	private static final int EQP_EQUIP_SITE_ID_L = 20;
	private static final int EQP_CTRL_TYPE_L = 10;
	private static final int EQP_PARA_L = 100;

	// IR
	private static final int IR_CMD_TYPE_L = 8;

	private static final int PP_CMD_TYPE_L = 8;

	// OPE
	private static final int OPE_CMD_TYPE_L = 15;
	private static final int OPE_CMD_KEY_L = 20;

	private static final int OPE_PARA_L = 2000;

	// /// version 6.15 OPE PARA length from 100 to 350. bug fixed.

	public static void logGLIDE_Eqp_Cmd(UserProfile user_profile, int site_id, String cmd_type, String cmd_para) {
		try {
			logEqpCmd(new java.util.Date(), user_profile.getUserID(), user_profile.getIwID(),
					user_profile.getProfileID(), DB_His_Log.SYS_ID_GLIDE, String.valueOf(site_id), cmd_type, cmd_para);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

	}

	public static void logEMAS_Eqp_Cmd(UserProfile user_profile, String equip_id, String cmd_type, String cmd_para) {
		try {
			logEqpCmd(new java.util.Date(), user_profile.getUserID(), user_profile.getIwID(),
					user_profile.getProfileID(), DB_His_Log.SYS_ID_EMAS, equip_id, cmd_type, cmd_para);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

	}

	public static void logST_Eqp_Cmd(UserProfile user_profile, String equip_id, String cmd_type, String cmd_para) {
		try {
			logEqpCmd(new java.util.Date(), user_profile.getUserID(), user_profile.getIwID(),
					user_profile.getProfileID(), DB_His_Log.SYS_ID_EMAS, equip_id, cmd_type, cmd_para);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

	}

	public static void logEA_Eqp_Cmd(UserProfile user_profile, String equip_id, String cmd_type, String cmd_para) {
		try {
			logEqpCmd(new java.util.Date(), user_profile.getUserID(), user_profile.getIwID(),
					user_profile.getProfileID(), DB_His_Log.SYS_ID_EA, equip_id, cmd_type, cmd_para);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

	}

	public static void logIRCmd(UserProfile user_profile, IR ir, String cmd_type) {
		try {
			logIRCmd(System.currentTimeMillis(), user_profile.getUserID(), user_profile.getIwID(),
					user_profile.getProfileID(), cmd_type, ir.irmain.IR_ID, ir.irmain.ELS_ID1, ir.irmain.LOC_TYPE,
					(short) 0); // ip id, only for
								// IP execute
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	// log an IP execution
	public static void logIPCmd(UserProfile user_profile, short ip_id, IR ir, itransport.structIPCmd[] cmd_list,
			long issue_time) {
		try {
			logIRCmd(issue_time, user_profile.getUserID(), user_profile.getIwID(), user_profile.getProfileID(),
					IR_Item.LOG_CMD_IP_EXECUTE, ir.irmain.IR_ID, ir.irmain.ELS_ID1, ir.irmain.LOC_TYPE, ip_id);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	// private static void logIPCmd(Date date,
	// String user_id,
	// String iw_id,
	// String user_profile_id,
	// int type,
	// int ir_id,
	// int els_id1,
	// int ip_id,
	// itransport.structIPCmd[] cmd_list) throws SQLException{
	// Connection conn = null;
	// PreparedStatement pstmt = null;
	// int count = 0;
	//
	// String query =
	// "insert into dbo.HIST_IR_CMD_LOG (DATE_TIME,user_id,IW_ID,USER_PROF," +
	// "CMD_TYPE,IR_ID, ELS_ID, IR_LOC_TYPE, IP_ID) values (?,?,?,?,?,?,?,?,?)";
	// try {
	// conn = DB_Connection.getHistoryConnection();
	// pstmt = conn.prepareStatement(query);
	// pstmt.setTimestamp(1, new Timestamp(date.getTime()));
	// pstmt.setString(2, Utilities.stringTruncate(userID, user_id_L));
	// pstmt.setString(3, Utilities.stringTruncate(iwID, IW_ID_L));
	// pstmt.setString(4, Utilities.stringTruncate(userProf, USER_PROF_L));
	// pstmt.setString(5, Utilities.stringTruncate(cmdType, IR_CMD_TYPE_L));
	// pstmt.setInt(6, irID);
	// pstmt.setInt(7, elsID);
	// pstmt.setShort(8, irLocType);
	// pstmt.setShort(9, ipID);
	// count = pstmt.executeUpdate();
	// }
	// catch (SQLException e) {
	// throw e;
	// }
	// finally {
	// DB_Connection.close(pstmt);
	// DB_Connection.closeHist(conn);
	// }
	// log.debug("DB_His_Log.logIRCmd() END");
	// return count;
	//
	//
	// }

	public static void logOPECmd(UserProfile user_profile, String cmdType, String cmdKey, String cmdPara) {
		try {
			logOPECmd(new java.util.Date(), user_profile.getUserID(), user_profile.getIwID(),
					user_profile.getProfileID(), cmdType, cmdKey, cmdPara);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public static int logOPECmd(HistOpeCmdLogStruct[] list) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		int count = 0;
		log.debug("DB_His_Log.logOPECmd(),HistOpeCmdLogStruct[] START");
		try {
			conn = DB_Connection.getHistoryConnection();
			DB_Connection.setAutoCommit(conn, false);
			final String query = "insert into dbo.HIST_OPE_CMD_LOG (DATE_TIME,user_id,IW_ID,USER_PROF,"
					+ "CMD_TYPE, CMD_KEY, CMD_PARA) values (?,?,?,?,?,?,?)";
			pstmt = conn.prepareStatement(query);
			for (int i = 0; i < list.length; i++) {
				pstmt.setTimestamp(1, new Timestamp(list[i].DATE_TIME));
				pstmt.setString(2, Utilities.stringTruncate(list[i].USER_ID, user_id_L));
				pstmt.setString(3, Utilities.stringTruncate(list[i].IW_ID, IW_ID_L));
				pstmt.setString(4, Utilities.stringTruncate(list[i].USER_PROF, USER_PROF_L));
				pstmt.setString(5, Utilities.stringTruncate(list[i].CMD_TYPE, OPE_CMD_TYPE_L));
				pstmt.setString(6, Utilities.stringTruncate(list[i].CMD_KEY, OPE_CMD_KEY_L));
				pstmt.setString(7, Utilities.stringTruncate(list[i].CMD_PARA, OPE_PARA_L));
				count += pstmt.executeUpdate();
			}
			DB_Connection.commit(conn);
		} catch (NumberFormatException ne) {
			ErrorHandling.MiscError("non-number in a numeric field detected in logging of Opr Cmd", ne);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.logOPECmd() END");
		return count;
	} // end logOPECmd()

	public static void logPPCmd(UserProfile user_profile, PrdPlanStruct pp, String cmdType) {
		try {
			logPPCmd(new java.util.Date(), user_profile.getUserID(), user_profile.getIwID(),
					user_profile.getProfileID(), cmdType, pp.PP_HEADER.PP_ID, pp.PP_HEADER.PP_TYPE, pp.PP_CMD_LIST);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public static int logEqpCmd(HistEqpCmdLogStruct[] list) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		int count = 0;
		log.debug("DB_His_Log.logEqpCmd() START");
		final String query = "insert into dbo.HIST_EQP_CMD_LOG (DATE_TIME,user_id,IW_ID,USER_PROF,"
				+ "SYS_ID,EQUIP_SITE_ID,CTRL_TYPE,PARA) values (?,?,?,?,?,?,?,?)";

		try {
			conn = DB_Connection.getHistoryConnection();
			DB_Connection.setAutoCommit(conn, false);
			pstmt = conn.prepareStatement(query);
			for (int i = 0; i < list.length; i++) {
				pstmt.setTimestamp(1, new Timestamp(list[i].DATE_TIME));
				pstmt.setString(2, Utilities.stringTruncate(list[i].USER_ID, user_id_L));
				pstmt.setString(3, Utilities.stringTruncate(list[i].IW_ID, IW_ID_L));
				pstmt.setString(4, Utilities.stringTruncate(list[i].USER_PROF, USER_PROF_L));
				pstmt.setString(5, Utilities.stringTruncate(list[i].SYS_ID, EQP_SYS_ID_L));
				pstmt.setString(6, Utilities.stringTruncate(list[i].EQUIP_SITE_ID, EQP_EQUIP_SITE_ID_L));
				pstmt.setString(7, Utilities.stringTruncate(list[i].CTRL_TYPE, EQP_CTRL_TYPE_L));
				pstmt.setString(8, Utilities.stringTruncate(list[i].PARA, EQP_PARA_L));
				count += pstmt.executeUpdate();
			}
			DB_Connection.commit(conn);
		} catch (NumberFormatException ne) {
			ErrorHandling.MiscError("non-number in a numeric field detected in logging of Equip Cmd", ne);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.logEqpCmd() END");
		return count;
	}

	public static int logEqpCmd(java.util.Date date, String userID, String iwID, String userProf, String sysID,
			String equipSiteID, String ctrlType, String para) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		int count = 0;
		log.debug("DB_His_Log.logEqpCmd() START");
		final String query = "insert into dbo.HIST_EQP_CMD_LOG (DATE_TIME,user_id,IW_ID,USER_PROF,"
				+ "SYS_ID,EQUIP_SITE_ID,CTRL_TYPE,PARA) values (?,?,?,?,?,?,?,?)";

		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(date.getTime()));
			pstmt.setString(2, Utilities.stringTruncate(userID, user_id_L));
			pstmt.setString(3, Utilities.stringTruncate(iwID, IW_ID_L));
			pstmt.setString(4, Utilities.stringTruncate(userProf, USER_PROF_L));
			pstmt.setString(5, Utilities.stringTruncate(sysID, EQP_SYS_ID_L));
			pstmt.setString(6, Utilities.stringTruncate(equipSiteID, EQP_EQUIP_SITE_ID_L));
			pstmt.setString(7, Utilities.stringTruncate(ctrlType, EQP_CTRL_TYPE_L));
			pstmt.setString(8, Utilities.stringTruncate(para, EQP_PARA_L));
			count = pstmt.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.logEqpCmd() END");
		return count;
	} // end logEqpCmd()

	public static int logIRCmd(HistIrCmdLogStruct[] list) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		int count = 0;
		log.debug("DB_His_Log.logIRCmd() START");

		final String query = "insert into dbo.HIST_IR_CMD_LOG (DATE_TIME,user_id,IW_ID,USER_PROF,"
				+ "CMD_TYPE,IR_ID, ELS_ID, IR_LOC_TYPE, IP_ID) values (?,?,?,?,?,?,?,?,?)";
		try {
			conn = DB_Connection.getHistoryConnection();
			DB_Connection.setAutoCommit(conn, false);
			pstmt = conn.prepareStatement(query);
			for (int i = 0; i < list.length; i++) {
				pstmt.setTimestamp(1, new Timestamp(list[i].DATE_TIME));
				pstmt.setString(2, Utilities.stringTruncate(list[i].USER_ID, user_id_L));
				pstmt.setString(3, Utilities.stringTruncate(list[i].IW_ID, IW_ID_L));
				pstmt.setString(4, Utilities.stringTruncate(list[i].USER_PROF, USER_PROF_L));
				pstmt.setString(5, Utilities.stringTruncate(list[i].CMD_TYPE, IR_CMD_TYPE_L));
				pstmt.setInt(6, Integer.parseInt(list[i].IR_ID));
				pstmt.setInt(7, Integer.parseInt(list[i].ELS_ID));
				pstmt.setShort(8, Short.parseShort(list[i].IR_LOC_TYPE));
				pstmt.setShort(9, Short.parseShort(list[i].IP_ID));
				count += pstmt.executeUpdate();
			}
			DB_Connection.commit(conn);
		} catch (NumberFormatException ne) {
			ErrorHandling.MiscError("non-number in a numeric field detected in logging of IRCmd", ne);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.logIRCmd() END");
		return count;
	} // end logIRCmd()

	public static int logIRCmd(long time, String userID, String iwID, String userProf, String cmdType, int irID,
			int elsID, short irLocType, short ipID) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		int count = 0;
		log.debug("DB_His_Log.logIRCmd() START");

		final String query = "insert into dbo.HIST_IR_CMD_LOG (DATE_TIME,user_id,IW_ID,USER_PROF,"
				+ "CMD_TYPE,IR_ID, ELS_ID, IR_LOC_TYPE, IP_ID) values (?,?,?,?,?,?,?,?,?)";
		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(time));
			pstmt.setString(2, Utilities.stringTruncate(userID, user_id_L));
			pstmt.setString(3, Utilities.stringTruncate(iwID, IW_ID_L));

			pstmt.setString(4, Utilities.stringTruncate(userProf, USER_PROF_L));
			pstmt.setString(5, Utilities.stringTruncate(cmdType, IR_CMD_TYPE_L));
			pstmt.setInt(6, irID);

			pstmt.setInt(7, elsID);
			pstmt.setShort(8, irLocType);
			pstmt.setShort(9, ipID);
			count = pstmt.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.logIRCmd() END");
		return count;
	} // end logIRCmd()

	public static int logPPCmd(HistPPCmdLogStruct[] list) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		int count = 0;
		log.debug("DB_His_Log.logPPCmd(HistPPCmdLogStruct[] list) START");
		final String query = "insert into dbo.HIST_PP_CMD_LOG (DATE_TIME,user_id,IW_ID,USER_PROF,"
				+ "CMD_TYPE, PP_ID, PP_TYPE) values (?,?,?,?,?,?,?)";

		try {
			conn = DB_Connection.getHistoryConnection();
			DB_Connection.setAutoCommit(conn, false);
			pstmt = conn.prepareStatement(query);

			for (int i = 0; i < list.length; i++) {
				pstmt.setTimestamp(1, new Timestamp(list[i].DATE_TIME));
				pstmt.setString(2, list[i].USER_ID);
				pstmt.setString(3, list[i].IW_ID);
				pstmt.setString(4, list[i].USER_PROF);
				pstmt.setString(5, list[i].CMD_TYPE);
				pstmt.setString(6, list[i].PP_ID);
				pstmt.setShort(7, Short.parseShort(list[i].PP_TYPE));
				count += pstmt.executeUpdate();
			}
			DB_Connection.commit(conn);
		} catch (NumberFormatException ne) {
			ErrorHandling.MiscError("non-number in a numeric field detected in logging of PPCmd", ne);
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.logPPCmd(HistPPCmdLogStruct[] list) END");
		return count;
	} // end logPPCmd()

	public static int logPPCmd(java.util.Date date, String userID, String iwID, String userProf, String cmdType,
			int ppID, short ppType, itransport.PPCmdStruct[] ppList) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		int count = 0;
		log.debug("DB_His_Log.logPPCmd() START");
		final String query = "insert into dbo.HIST_PP_CMD_LOG (DATE_TIME,user_id,IW_ID,USER_PROF,"
				+ "CMD_TYPE, PP_ID, PP_TYPE, PP_LIST) values (?,?,?,?,?,?,?,?)";

		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);

			Object[] cmdListArray = new Object[ppList.length];
			for (int i = 0; i < ppList.length; i++) {
				// 5 items in hist_pp_cmd_obj for database
				Object[] ppCmdAttribs = new Object[5];
				ppCmdAttribs[0] = new Integer(ppList[i].CMD_ID);
				ppCmdAttribs[1] = ppList[i].SYS_ID;
				ppCmdAttribs[2] = ppList[i].EQT_SITE_ID;
				ppCmdAttribs[3] = ppList[i].CTRL_TYPE;
				ppCmdAttribs[4] = ppList[i].CMD_PARA;
				// ppList[i].CONFIRM is not recorded in Table

				StructDescriptor sd = StructDescriptor.createDescriptor("DBO.HIST_PP_CMD_OBJ",
						DB_Connection.getPhysicalConnection(conn));
				STRUCT ppCmdStruct = new STRUCT(sd, DB_Connection.getPhysicalConnection(conn), ppCmdAttribs);
				cmdListArray[i] = ppCmdStruct;
			}

			ArrayDescriptor ad = ArrayDescriptor.createDescriptor("DBO.HIST_PP_CMD_TBL",
					DB_Connection.getPhysicalConnection(conn));
			ARRAY ppCmdARRAY = new ARRAY(ad, DB_Connection.getPhysicalConnection(conn), cmdListArray);

			pstmt.setTimestamp(1, new Timestamp(date.getTime()));
			pstmt.setString(2, Utilities.stringTruncate(userID, user_id_L));
			pstmt.setString(3, Utilities.stringTruncate(iwID, IW_ID_L));
			pstmt.setString(4, Utilities.stringTruncate(userProf, USER_PROF_L));
			pstmt.setString(5, Utilities.stringTruncate(cmdType, PP_CMD_TYPE_L));
			pstmt.setInt(6, ppID);
			pstmt.setShort(7, ppType);
			pstmt.setArray(8, ppCmdARRAY);
			count = pstmt.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.logPPCmd() END");
		return count;
	} // end logPPCmd()

	public static int logOPECmd(java.util.Date date, String userID, String iwID, String userProf, String cmdType,
			String cmdKey, String cmdPara) throws SQLException {
		return logOPECmd(date.getTime(), userID, iwID, userProf, cmdType, cmdKey, cmdPara);
	} // end logOPECmd()

	public static int logOPECmd(long time, String userID, String iwID, String userProf, String cmdType, String cmdKey,
			String cmdPara) throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		int count = 0;
		log.debug("DB_His_Log.logOPECmd() START");
		try {
			conn = DB_Connection.getHistoryConnection();
			final String query = "insert into dbo.HIST_OPE_CMD_LOG (DATE_TIME,user_id,IW_ID,USER_PROF,"
					+ "CMD_TYPE, CMD_KEY, CMD_PARA) values (?,?,?,?,?,?,?)";
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(time));
			pstmt.setString(2, Utilities.stringTruncate(userID, user_id_L));
			pstmt.setString(3, Utilities.stringTruncate(iwID, IW_ID_L));
			pstmt.setString(4, Utilities.stringTruncate(userProf, USER_PROF_L));
			pstmt.setString(5, Utilities.stringTruncate(cmdType, OPE_CMD_TYPE_L));
			pstmt.setString(6, Utilities.stringTruncate(cmdKey, OPE_CMD_KEY_L));
			pstmt.setString(7, Utilities.stringTruncate(cmdPara, OPE_PARA_L));
			count = pstmt.executeUpdate();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.logOPECmd() END");
		return count;
	} // end logOPECmd()

	public static HistCmdLogForViewing[] getManualLogs(long startDate, long endDate, String userID) throws Exception {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String query = "select DATE_TIME, IW_ID, USER_PROF, SYS_ID, EQUIP_SITE_ID, "
				+ "CTRL_TYPE, PARA from dbo.HIST_EQP_CMD_LOG " + "where DATE_TIME > ? and DATE_TIME < ? and "
				+ "USER_ID = ?";

		HistCmdLogForViewing[] returnStruct = null;
		log.debug("DB_His_Log.getManualLogs(" + startDate + "," + endDate + "," + userID + ") START");
		try {
			conn = DB_Connection.getHistoryConnection();
			java.sql.Timestamp timestamp;
			long time = 0;
			String iwID, userProf, sysID, equipSiteID, ctrlType, para;
			Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();

			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			pstmt.setString(3, userID);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				timestamp = rs.getTimestamp("DATE_TIME");
				if (timestamp != null) {
					time = timestamp.getTime();
				} else {
					time = 0;
				}
				iwID = GlobalVars.ChangeNull(rs.getString("IW_ID"));
				userProf = GlobalVars.ChangeNull(rs.getString("USER_PROF"));
				sysID = GlobalVars.ChangeNull(rs.getString("SYS_ID"));
				equipSiteID = GlobalVars.ChangeNull(rs.getString("EQUIP_SITE_ID"));
				ctrlType = GlobalVars.ChangeNull(rs.getString("CTRL_TYPE"));
				para = GlobalVars.ChangeNull(rs.getString("PARA"));
				HistCmdLogForViewing item = new HistCmdLogForViewing(time, LogHandling.TYPE_MANUAL, userID, iwID,
						userProf, sysID + LogHandling.DELIMETER + equipSiteID + LogHandling.DELIMETER + ctrlType
								+ LogHandling.DELIMETER + para);
				vtr.add(item);
			}
			if (vtr.size() > 0) {
				returnStruct = vtr.toArray(new HistCmdLogForViewing[0]);
			} else {
				returnStruct = new HistCmdLogForViewing[0];
			}
		} catch (Exception e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.getManualLogs() END");
		return returnStruct;
	} // end getManualLogs()

	public static HistCmdLogForViewing[] getManualLogs(long startDate, long endDate) throws Exception {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String query = "select DATE_TIME, IW_ID, USER_PROF, SYS_ID, EQUIP_SITE_ID, "
				+ "CTRL_TYPE, PARA, USER_ID from dbo.HIST_EQP_CMD_LOG " + "where DATE_TIME > ? and DATE_TIME < ? ";
		HistCmdLogForViewing[] returnStruct = null;
		log.debug("DB_His_Log.getManualLogs(" + startDate + "," + endDate + ") START");
		try {
			conn = DB_Connection.getHistoryConnection();
			java.sql.Timestamp timestamp;
			long time = 0;
			String iwID, userProf, sysID, equipSiteID, ctrlType, para;
			Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();

			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			rs = pstmt.executeQuery();
			String _userID;

			while (rs.next()) {
				timestamp = rs.getTimestamp("DATE_TIME");
				if (timestamp != null) {
					time = timestamp.getTime();
				} else {
					time = 0;
				}
				iwID = GlobalVars.ChangeNull(rs.getString("IW_ID"));
				userProf = GlobalVars.ChangeNull(rs.getString("USER_PROF"));
				sysID = GlobalVars.ChangeNull(rs.getString("SYS_ID"));
				equipSiteID = GlobalVars.ChangeNull(rs.getString("EQUIP_SITE_ID"));
				ctrlType = GlobalVars.ChangeNull(rs.getString("CTRL_TYPE"));
				para = GlobalVars.ChangeNull(rs.getString("PARA"));
				_userID = GlobalVars.ChangeNull(rs.getString("USER_ID"));
				HistCmdLogForViewing item = new HistCmdLogForViewing(time, LogHandling.TYPE_MANUAL, _userID, iwID,
						userProf, sysID + LogHandling.DELIMETER + equipSiteID + LogHandling.DELIMETER + ctrlType
								+ LogHandling.DELIMETER + para);
				vtr.add(item);
			}
			if (vtr.size() > 0) {
				returnStruct = vtr.toArray(new HistCmdLogForViewing[0]);
			} else {
				returnStruct = new HistCmdLogForViewing[0];
			}
		} catch (Exception e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.getManualLogs() END");
		return returnStruct;
	} // end getManualLogs()

	public static HistCmdLogForViewing[] getMiscLogs(long startDate, long endDate, String userID) throws Exception {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String query = "select DATE_TIME, IW_ID, USER_PROF, "
				+ "CMD_TYPE, CMD_KEY, CMD_PARA from dbo.HIST_OPE_CMD_LOG "
				+ "where DATE_TIME > ? and DATE_TIME < ? and " + "USER_ID = ?";

		HistCmdLogForViewing[] returnStruct = null;
		log.debug("DB_His_Log.getMiscLogs(" + startDate + "," + endDate + "," + userID + ") START");
		try {
			conn = DB_Connection.getHistoryConnection();
			java.sql.Timestamp timestamp;
			long time = 0;
			String iwID, userProf, cmdType, cmdKey, cmdPara;
			Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();

			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			pstmt.setString(3, userID);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				timestamp = rs.getTimestamp("DATE_TIME");
				if (timestamp != null) {
					time = timestamp.getTime();
				} else {
					time = 0;
				}
				iwID = GlobalVars.ChangeNull(rs.getString("IW_ID"));
				userProf = GlobalVars.ChangeNull(rs.getString("USER_PROF"));
				cmdType = GlobalVars.ChangeNull(rs.getString("CMD_TYPE"));
				cmdKey = GlobalVars.ChangeNull(rs.getString("CMD_KEY"));
				cmdPara = GlobalVars.ChangeNull(rs.getString("CMD_PARA"));
				HistCmdLogForViewing item = new HistCmdLogForViewing(time, LogHandling.TYPE_MISCELLANEOUS, userID, iwID,
						userProf, cmdType + LogHandling.DELIMETER + cmdKey + LogHandling.DELIMETER + cmdPara);
				vtr.add(item);
			}
			if (vtr.size() > 0) {
				returnStruct = vtr.toArray(new HistCmdLogForViewing[0]);
			} else {
				returnStruct = new HistCmdLogForViewing[0];
			}
		} catch (Exception e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.getMiscLogs() END");
		return returnStruct;
	} // end getMiscLogs()

	public static HistCmdLogForViewing[] getMiscLogs(long startDate, long endDate) throws Exception {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String query = "select DATE_TIME, IW_ID, USER_PROF, "
				+ "CMD_TYPE, CMD_KEY, CMD_PARA, USER_ID from dbo.HIST_OPE_CMD_LOG "
				+ "where DATE_TIME > ? and DATE_TIME < ? ";

		HistCmdLogForViewing[] returnStruct = null;
		log.debug("DB_His_Log.getMiscLogs(" + startDate + "," + endDate + ") START");
		try {
			conn = DB_Connection.getHistoryConnection();
			java.sql.Timestamp timestamp;
			long time = 0;
			String iwID, userProf, cmdType, cmdKey, cmdPara;
			Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();

			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			rs = pstmt.executeQuery();
			String _userID;

			while (rs.next()) {
				timestamp = rs.getTimestamp("DATE_TIME");
				if (timestamp != null) {
					time = timestamp.getTime();
				} else {
					time = 0;
				}
				iwID = GlobalVars.ChangeNull(rs.getString("IW_ID"));
				userProf = GlobalVars.ChangeNull(rs.getString("USER_PROF"));
				cmdType = GlobalVars.ChangeNull(rs.getString("CMD_TYPE"));
				cmdKey = GlobalVars.ChangeNull(rs.getString("CMD_KEY"));
				cmdPara = GlobalVars.ChangeNull(rs.getString("CMD_PARA"));
				_userID = GlobalVars.ChangeNull(rs.getString("USER_ID"));
				HistCmdLogForViewing item = new HistCmdLogForViewing(time, LogHandling.TYPE_MISCELLANEOUS, _userID,
						iwID, userProf, cmdType + LogHandling.DELIMETER + cmdKey + LogHandling.DELIMETER + cmdPara);
				vtr.add(item);
			}
			if (vtr.size() > 0) {
				returnStruct = vtr.toArray(new HistCmdLogForViewing[0]);
			} else {
				returnStruct = new HistCmdLogForViewing[0];
			}
		} catch (Exception e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.getMiscLogs() END");
		return returnStruct;
	} // end getMiscLogs()

	public static HistCmdLogForViewing[] getIRHandlingLogs(long startDate, long endDate, String userID)
			throws Exception {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String query = "select DATE_TIME, IW_ID, USER_PROF, "
				+ "CMD_TYPE, IR_ID, ELS_ID, IR_LOC_TYPE, IP_ID from dbo.HIST_IR_CMD_LOG "
				+ "where DATE_TIME > ? and DATE_TIME < ? and " + "USER_ID = ?";

		HistCmdLogForViewing[] returnStruct = null;
		log.debug("DB_His_Log.getIRHandlingLogs(" + startDate + "," + endDate + "," + userID + ") START");
		try {
			conn = DB_Connection.getHistoryConnection();
			java.sql.Timestamp timestamp;
			long time = 0;
			String iwID, userProf, cmdType;
			int irID, elsID, irLocType, ipID;
			Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();

			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			pstmt.setString(3, userID);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				timestamp = rs.getTimestamp("DATE_TIME");
				if (timestamp != null) {
					time = timestamp.getTime();
				} else {
					time = 0;
				}
				iwID = GlobalVars.ChangeNull(rs.getString("IW_ID"));
				userProf = GlobalVars.ChangeNull(rs.getString("USER_PROF"));
				cmdType = GlobalVars.ChangeNull(rs.getString("CMD_TYPE"));
				irID = rs.getInt("IR_ID");
				elsID = rs.getInt("ELS_ID");
				irLocType = rs.getInt("IR_LOC_TYPE");
				ipID = rs.getInt("IP_ID");

				HistCmdLogForViewing item = new HistCmdLogForViewing(time, LogHandling.TYPE_IRHANDLING, userID, iwID,
						userProf, cmdType + LogHandling.DELIMETER + irID + LogHandling.DELIMETER + elsID
								+ LogHandling.DELIMETER + irLocType + LogHandling.DELIMETER + ipID);
				vtr.add(item);
			}
			if (vtr.size() > 0) {
				returnStruct = vtr.toArray(new HistCmdLogForViewing[0]);
			} else {
				returnStruct = new HistCmdLogForViewing[0];
			}
		} catch (Exception e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.getIRHandlingLogs() END");
		return returnStruct;
	} // end getIRHandlingLogs()

	public static HistCmdLogForViewing[] getIRHandlingLogs(long startDate, long endDate) throws Exception {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String query = "select DATE_TIME, IW_ID, USER_PROF, "
				+ "CMD_TYPE, IR_ID, ELS_ID, IR_LOC_TYPE, IP_ID, USER_ID from dbo.HIST_IR_CMD_LOG "
				+ "where DATE_TIME > ? and DATE_TIME < ? ";

		HistCmdLogForViewing[] returnStruct = null;
		log.debug("DB_His_Log.getIRHandlingLogs(" + startDate + "," + endDate + ") START");
		try {
			conn = DB_Connection.getHistoryConnection();
			java.sql.Timestamp timestamp;
			long time = 0;
			String iwID, userProf, cmdType;
			int irID, elsID, irLocType, ipID;
			Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();

			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			rs = pstmt.executeQuery();
			String _userID;

			while (rs.next()) {
				timestamp = rs.getTimestamp("DATE_TIME");
				if (timestamp != null) {
					time = timestamp.getTime();
				} else {
					time = 0;
				}
				iwID = GlobalVars.ChangeNull(rs.getString("IW_ID"));
				userProf = GlobalVars.ChangeNull(rs.getString("USER_PROF"));
				cmdType = GlobalVars.ChangeNull(rs.getString("CMD_TYPE"));
				irID = rs.getInt("IR_ID");
				elsID = rs.getInt("ELS_ID");
				irLocType = rs.getInt("IR_LOC_TYPE");
				ipID = rs.getInt("IP_ID");
				_userID = GlobalVars.ChangeNull(rs.getString("USER_ID"));
				HistCmdLogForViewing item = new HistCmdLogForViewing(time, LogHandling.TYPE_IRHANDLING, _userID, iwID,
						userProf, cmdType + LogHandling.DELIMETER + irID + LogHandling.DELIMETER + elsID
								+ LogHandling.DELIMETER + irLocType + LogHandling.DELIMETER + ipID);
				vtr.add(item);
			}
			if (vtr.size() > 0) {
				returnStruct = vtr.toArray(new HistCmdLogForViewing[0]);
			} else {
				returnStruct = new HistCmdLogForViewing[0];
			}
		} catch (Exception e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.getIRHandlingLogs() END");
		return returnStruct;
	} // end getIRHandlingLogs()

	public static HistCmdLogForViewing[] getActivateIPLogs(long startDate, long endDate, String userID)
			throws Exception {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String query = "select B.ACTIVATED_DATE, A.IW_ID, A.USER_PROF, A.IR_ID, A.IP_ID, "
				+ "B.ACTIVATED_IP from dbo.HIST_IR_CMD_LOG A, dbo.HIST_ACTIVATED_IP B "
				+ "where B.ACTIVATED_DATE > ? and B.ACTIVATED_DATE < ? and "
				+ "A.IP_ID = B.IP_ID and A.IR_ID = B.IR_ID and "
				+ "to_char(A.DATE_TIME,'YYYYMMDD HH24MISS')=to_char(B.ACTIVATED_DATE,'YYYYMMDD HH24MISS') and "
				+ "A.USER_ID = ?";

		HistCmdLogForViewing[] returnStruct = null;
		log.debug("DB_His_Log.getActivateIPLogs(" + startDate + "," + endDate + "," + userID + ") START");
		try {
			conn = DB_Connection.getHistoryConnection();
			java.sql.Timestamp timestamp;
			long time = 0;
			String iwID, userProf, sysID, eqtCtrlType, eqtSiteID, cmdList, cmdStatus;
			int irID, ipID;
			// ARRAY activatedIPARRAY;
			Array activatedIPARRAY;
			Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();

			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			pstmt.setString(3, userID);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				timestamp = rs.getTimestamp("ACTIVATED_DATE");
				if (timestamp != null) {
					time = timestamp.getTime();
				} else {
					time = 0;
				}
				iwID = GlobalVars.ChangeNull(rs.getString("IW_ID"));
				userProf = GlobalVars.ChangeNull(rs.getString("USER_PROF"));
				irID = rs.getInt("IR_ID");
				ipID = rs.getInt("IP_ID");
				// activatedIPARRAY =
				// ((OracleResultSet)rs).getARRAY("ACTIVATED_IP");
				activatedIPARRAY = rs.getArray("ACTIVATED_IP");
				if (activatedIPARRAY != null) {
					Object[] activatedIPList = (Object[]) activatedIPARRAY.getArray();
					for (int i = 0; i < activatedIPList.length; i++) {
						STRUCT struct = (STRUCT) activatedIPList[i];
						Object[] attribs = struct.getAttributes();
						if (attribs[0] != null) {
							attribs[0].toString();
						} else {
						}
						if (attribs[1] != null) {
							sysID = attribs[1].toString();
						} else {
							sysID = "";
						}
						if (attribs[2] != null) {
							eqtCtrlType = attribs[2].toString();
						} else {
							eqtCtrlType = "";
						}
						if (attribs[3] != null) {
							eqtSiteID = attribs[3].toString();
						} else {
							eqtSiteID = "";
						}
						if (attribs[4] != null) {
							cmdList = attribs[4].toString();
						} else {
							cmdList = "";
						}
						if (attribs[5] != null) {
							cmdStatus = attribs[5].toString();
						} else {
							cmdStatus = ""; // it can be one of:
											// OA;OR;MA;MR;NA;NR (O-original
											// M-modified, N-New, R-Rejected,
											// A-Accept)

						}
						HistCmdLogForViewing item = new HistCmdLogForViewing(time, LogHandling.TYPE_ACTIVATEIP, userID,
								iwID, userProf,
								irID + LogHandling.DELIMETER + ipID + LogHandling.DELIMETER + sysID
										+ LogHandling.DELIMETER + eqtCtrlType + LogHandling.DELIMETER + eqtSiteID
										+ LogHandling.DELIMETER + cmdList + LogHandling.DELIMETER + cmdStatus);
						vtr.add(item);

					} // end for
				} else {
					// no record - do nothing
				}
			}
			if (vtr.size() > 0) {
				returnStruct = vtr.toArray(new HistCmdLogForViewing[0]);
			} else {
				returnStruct = new HistCmdLogForViewing[0];
			}
		} catch (Exception e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.getActivateIPLogs() END");
		return returnStruct;
	} // end getIRHandlingLogs()

	public static HistCmdLogForViewing[] getActivateIPLogs(long startDate, long endDate) throws Exception {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String query = "select B.ACTIVATED_DATE, A.IW_ID, A.USER_PROF, A.IR_ID, A.IP_ID, A.USER_ID, "
				+ "B.ACTIVATED_IP from dbo.HIST_IR_CMD_LOG A, dbo.HIST_ACTIVATED_IP B "
				+ "where B.ACTIVATED_DATE > ? and B.ACTIVATED_DATE < ? and "
				+ "A.IP_ID = B.IP_ID and A.IR_ID = B.IR_ID and "
				+ "to_char(A.DATE_TIME,'YYYYMMDD HH24MISS')=to_char(B.ACTIVATED_DATE,'YYYYMMDD HH24MISS')";

		HistCmdLogForViewing[] returnStruct = null;
		log.debug("DB_His_Log.getActivateIPLogs(" + startDate + "," + endDate + ") START");
		try {
			conn = DB_Connection.getHistoryConnection();
			long time = 0;
			String iwID, userProf, sysID, eqtCtrlType, eqtSiteID, cmdList, cmdStatus;
			int irID, ipID;
			// ARRAY activatedIPARRAY;
			Array activatedIPARRAY;
			java.sql.Timestamp timestamp;
			Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();

			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			rs = pstmt.executeQuery();
			String _userID;

			while (rs.next()) {
				timestamp = rs.getTimestamp("ACTIVATED_DATE");
				if (timestamp != null) {
					time = timestamp.getTime();
				} else {
					time = 0;
				}
				iwID = GlobalVars.ChangeNull(rs.getString("IW_ID"));
				userProf = GlobalVars.ChangeNull(rs.getString("USER_PROF"));
				_userID = GlobalVars.ChangeNull(rs.getString("USER_ID"));
				irID = rs.getInt("IR_ID");
				ipID = rs.getInt("IP_ID");
				// activatedIPARRAY =
				// ((OracleResultSet)rs).getARRAY("ACTIVATED_IP");
				activatedIPARRAY = rs.getArray("ACTIVATED_IP");
				if (activatedIPARRAY != null) {
					Object[] activatedIPList = (Object[]) activatedIPARRAY.getArray();
					for (int i = 0; i < activatedIPList.length; i++) {
						STRUCT struct = (STRUCT) activatedIPList[i];
						Object[] attribs = struct.getAttributes();
						if (attribs[0] != null) {
							attribs[0].toString();
						} else {
						}
						if (attribs[1] != null) {
							sysID = attribs[1].toString();
						} else {
							sysID = "";
						}
						if (attribs[2] != null) {
							eqtCtrlType = attribs[2].toString();
						} else {
							eqtCtrlType = "";
						}
						if (attribs[3] != null) {
							eqtSiteID = attribs[3].toString();
						} else {
							eqtSiteID = "";
						}
						if (attribs[4] != null) {
							cmdList = attribs[4].toString();
						} else {
							cmdList = "";
						}
						if (attribs[5] != null) {
							cmdStatus = attribs[5].toString();
						} else {
							cmdStatus = "";

						}
						HistCmdLogForViewing item = new HistCmdLogForViewing(time, LogHandling.TYPE_ACTIVATEIP, _userID,
								iwID, userProf,
								irID + LogHandling.DELIMETER + ipID + LogHandling.DELIMETER + sysID
										+ LogHandling.DELIMETER + eqtCtrlType + LogHandling.DELIMETER + eqtSiteID
										+ LogHandling.DELIMETER + cmdList + LogHandling.DELIMETER + cmdStatus);
						vtr.add(item);

					} // end for
				} else {
					// no record - do nothing
				}
			}
			if (vtr.size() > 0) {
				returnStruct = vtr.toArray(new HistCmdLogForViewing[0]);
			} else {
				returnStruct = new HistCmdLogForViewing[0];
			}
		} catch (Exception e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.getActivateIPLogs() END");
		return returnStruct;
	} // end getActivateIPLogs()

	public static HistCmdLogForViewing[] getPPConfigLogs(long startDate, long endDate, String userID) throws Exception {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String query = "select DATE_TIME, IW_ID, USER_PROF, "
				+ "CMD_TYPE, PP_ID, PP_TYPE from dbo.HIST_PP_CMD_LOG " + "where DATE_TIME > ? and DATE_TIME < ? and "
				+ "USER_ID = ? and CMD_TYPE<>?";

		HistCmdLogForViewing[] returnStruct = null;
		log.debug("DB_His_Log.getPPConfigLogs(" + startDate + "," + endDate + "," + userID + ") START");
		try {
			conn = DB_Connection.getHistoryConnection();
			java.sql.Timestamp timestamp;
			long time = 0;
			String iwID, userProf, cmdType;
			int ppID, ppType;
			Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();

			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			pstmt.setString(3, userID);
			pstmt.setString(4, PP_Item.LOG_PREDEFINED_PLAN_EXECUTE);

			rs = pstmt.executeQuery();

			while (rs.next()) {
				timestamp = rs.getTimestamp("DATE_TIME");
				if (timestamp != null) {
					time = timestamp.getTime();
				} else {
					time = 0;
				}
				iwID = GlobalVars.ChangeNull(rs.getString("IW_ID"));
				userProf = GlobalVars.ChangeNull(rs.getString("USER_PROF"));
				cmdType = GlobalVars.ChangeNull(rs.getString("CMD_TYPE"));
				ppID = rs.getInt("PP_ID");
				ppType = rs.getInt("PP_TYPE");

				HistCmdLogForViewing item = new HistCmdLogForViewing(time, LogHandling.TYPE_PPCONFIG, userID, iwID,
						userProf, cmdType + LogHandling.DELIMETER + ppID + LogHandling.DELIMETER + ppType);
				vtr.add(item);
			}
			if (vtr.size() > 0) {
				returnStruct = vtr.toArray(new HistCmdLogForViewing[0]);
			} else {
				returnStruct = new HistCmdLogForViewing[0];
			}
		} catch (Exception e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.getPPConfigLogs() END");
		return returnStruct;
	} // end getPPConfigLogs()

	public static HistCmdLogForViewing[] getPPConfigLogs(long startDate, long endDate) throws Exception {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String query = "select DATE_TIME, IW_ID, USER_PROF, "
				+ "CMD_TYPE, PP_ID, PP_TYPE, USER_ID from dbo.HIST_PP_CMD_LOG "
				+ "where DATE_TIME > ? and DATE_TIME < ?  and CMD_TYPE<>?";

		HistCmdLogForViewing[] returnStruct = null;
		log.debug("DB_His_Log.getPPConfigLogs(" + startDate + "," + endDate + ") START");
		try {
			conn = DB_Connection.getHistoryConnection();
			java.sql.Timestamp timestamp;
			long time = 0;
			String iwID, userProf, cmdType;
			int ppID, ppType;
			Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();

			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			pstmt.setString(3, PP_Item.LOG_PREDEFINED_PLAN_EXECUTE);
			rs = pstmt.executeQuery();
			String _userID;

			while (rs.next()) {
				timestamp = rs.getTimestamp("DATE_TIME");
				if (timestamp != null) {
					time = timestamp.getTime();
				} else {
					time = 0;
				}
				iwID = GlobalVars.ChangeNull(rs.getString("IW_ID"));
				userProf = GlobalVars.ChangeNull(rs.getString("USER_PROF"));
				cmdType = GlobalVars.ChangeNull(rs.getString("CMD_TYPE"));
				ppID = rs.getInt("PP_ID");
				ppType = rs.getInt("PP_TYPE");
				_userID = GlobalVars.ChangeNull(rs.getString("USER_ID"));
				HistCmdLogForViewing item = new HistCmdLogForViewing(time, LogHandling.TYPE_PPCONFIG, _userID, iwID,
						userProf, cmdType + LogHandling.DELIMETER + ppID + LogHandling.DELIMETER + ppType);
				vtr.add(item);
			}
			if (vtr.size() > 0) {
				returnStruct = vtr.toArray(new HistCmdLogForViewing[0]);
			} else {
				returnStruct = new HistCmdLogForViewing[0];
			}
		} catch (Exception e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.getPPConfigLogs() END");
		return returnStruct;
	} // end getPPConfigLogs()

	public static HistCmdLogForViewing[] getActivatePPLogs(long startDate, long endDate, String userID)
			throws Exception {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String query = "select DATE_TIME, IW_ID, USER_PROF, "
				+ "PP_ID, PP_TYPE, PP_LIST from dbo.HIST_PP_CMD_LOG " + "where DATE_TIME > ? and DATE_TIME < ? and "
				+ "USER_ID = ? and CMD_TYPE=? ";

		HistCmdLogForViewing[] returnStruct = null;
		// ARRAY PPCmdARRAY;
		Array PPCmdARRAY;
		log.debug("DB_His_Log.getActivatePPLogs(" + startDate + "," + endDate + "," + userID + ") START");
		try {
			conn = DB_Connection.getHistoryConnection();
			java.sql.Timestamp timestamp;
			long time = 0;
			String iwID, userProf;
			int ppID, ppType;
			String sysID, equipSiteID, ctrlType, para;
			Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();

			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			pstmt.setString(3, userID);
			pstmt.setString(4, PP_Item.LOG_PREDEFINED_PLAN_EXECUTE);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				timestamp = rs.getTimestamp("DATE_TIME");
				if (timestamp != null) {
					time = timestamp.getTime();
				} else {
					time = 0;
				}
				iwID = GlobalVars.ChangeNull(rs.getString("IW_ID"));
				userProf = GlobalVars.ChangeNull(rs.getString("USER_PROF"));
				ppID = rs.getInt("PP_ID");
				ppType = rs.getInt("PP_TYPE");
				// PPCmdARRAY = ((OracleResultSet)rs).getARRAY("PP_LIST");
				PPCmdARRAY = rs.getArray("PP_LIST");
				if (PPCmdARRAY != null) {
					Object[] PPCmdList = (Object[]) PPCmdARRAY.getArray();
					for (int i = 0; i < PPCmdList.length; i++) {
						STRUCT struct = (STRUCT) PPCmdList[i];
						Object[] attribs = struct.getAttributes();
						if (attribs[0] != null) {
							attribs[0].toString();
						} else {
						}
						if (attribs[1] != null) {
							sysID = attribs[1].toString();
						} else {
							sysID = "";
						}
						if (attribs[2] != null) {
							equipSiteID = attribs[2].toString();
						} else {
							equipSiteID = "";
						}
						if (attribs[3] != null) {
							ctrlType = attribs[3].toString();
						} else {
							ctrlType = "";
						}
						if (attribs[4] != null) {
							para = attribs[4].toString();
						} else {
							para = "";

						}
						HistCmdLogForViewing item = new HistCmdLogForViewing(time, LogHandling.TYPE_ACTIVATEPP, userID,
								iwID, userProf,
								ppID + LogHandling.DELIMETER + ppType + LogHandling.DELIMETER + sysID
										+ LogHandling.DELIMETER + equipSiteID + LogHandling.DELIMETER + ctrlType
										+ LogHandling.DELIMETER + para);
						vtr.add(item);
					}
				} // if PPCmdARRAY != null
			}
			if (vtr.size() > 0) {
				returnStruct = vtr.toArray(new HistCmdLogForViewing[0]);
			} else {
				returnStruct = new HistCmdLogForViewing[0];
			}
		} catch (Exception e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.getActivatePPLogs() END");
		return returnStruct;
	} // end getActivatePPLogs()

	public static HistCmdLogForViewing[] getReleasePPLogs(long startDate, long endDate, String userID)
			throws Exception {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String query = "select DATE_TIME, IW_ID, USER_PROF, "
				+ "PP_ID, PP_TYPE, PP_LIST from dbo.HIST_PP_CMD_LOG " + "where DATE_TIME > ? and DATE_TIME < ? and "
				+ "USER_ID = ? and CMD_TYPE=? ";

		HistCmdLogForViewing[] returnStruct = null;
		// ARRAY PPCmdARRAY;
		Array PPCmdARRAY;
		log.debug("DB_His_Log.getActivatePPLogs(" + startDate + "," + endDate + "," + userID + ") START");
		try {
			conn = DB_Connection.getHistoryConnection();
			java.sql.Timestamp timestamp;
			long time = 0;
			String iwID, userProf;
			int ppID, ppType;
			String sysID, equipSiteID, ctrlType, para;
			Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();

			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			pstmt.setString(3, userID);
			pstmt.setString(4, PP_Item.LOG_PREDEFINED_PLAN_RELEASE);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				timestamp = rs.getTimestamp("DATE_TIME");
				if (timestamp != null) {
					time = timestamp.getTime();
				} else {
					time = 0;
				}
				iwID = GlobalVars.ChangeNull(rs.getString("IW_ID"));
				userProf = GlobalVars.ChangeNull(rs.getString("USER_PROF"));
				ppID = rs.getInt("PP_ID");
				ppType = rs.getInt("PP_TYPE");
				// PPCmdARRAY = ((OracleResultSet)rs).getARRAY("PP_LIST");
				PPCmdARRAY = rs.getArray("PP_LIST");
				if (PPCmdARRAY != null) {
					Object[] PPCmdList = (Object[]) PPCmdARRAY.getArray();
					for (int i = 0; i < PPCmdList.length; i++) {
						STRUCT struct = (STRUCT) PPCmdList[i];
						Object[] attribs = struct.getAttributes();
						if (attribs[0] != null) {
							attribs[0].toString();
						} else {
						}
						if (attribs[1] != null) {
							sysID = attribs[1].toString();
						} else {
							sysID = "";
						}
						if (attribs[2] != null) {
							equipSiteID = attribs[2].toString();
						} else {
							equipSiteID = "";
						}
						if (attribs[3] != null) {
							ctrlType = attribs[3].toString();
						} else {
							ctrlType = "";
						}
						if (attribs[4] != null) {
							para = attribs[4].toString();
						} else {
							para = "";

						}
						HistCmdLogForViewing item = new HistCmdLogForViewing(time, LogHandling.TYPE_RELEASEPP, userID,
								iwID, userProf,
								ppID + LogHandling.DELIMETER + ppType + LogHandling.DELIMETER + sysID
										+ LogHandling.DELIMETER + equipSiteID + LogHandling.DELIMETER + ctrlType
										+ LogHandling.DELIMETER + para);
						vtr.add(item);
					}
				} // if PPCmdARRAY != null
			}
			if (vtr.size() > 0) {
				returnStruct = vtr.toArray(new HistCmdLogForViewing[0]);
			} else {
				returnStruct = new HistCmdLogForViewing[0];
			}
		} catch (Exception e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.getReleasePPLogs() END");
		return returnStruct;

	}

	public static HistCmdLogForViewing[] getReleasePPLogs(long startDate, long endDate) throws Exception {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String query = "select DATE_TIME, IW_ID, USER_PROF, "
				+ "PP_ID, PP_TYPE, PP_LIST, USER_ID from dbo.HIST_PP_CMD_LOG "
				+ "where DATE_TIME > ? and DATE_TIME < ? and CMD_TYPE=? ";

		HistCmdLogForViewing[] returnStruct = null;
		// ARRAY PPCmdARRAY;
		Array PPCmdARRAY;
		log.debug("DB_His_Log.getReleasePPLogs(" + startDate + "," + endDate + ") START");
		try {
			conn = DB_Connection.getHistoryConnection();
			java.sql.Timestamp timestamp;
			long time = 0;
			String iwID, userProf;
			int ppID, ppType;
			String sysID, equipSiteID, ctrlType, para;
			Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			pstmt.setString(3, PP_Item.LOG_PREDEFINED_PLAN_RELEASE);
			rs = pstmt.executeQuery();
			String _userID;

			while (rs.next()) {
				timestamp = rs.getTimestamp("DATE_TIME");
				if (timestamp != null) {
					time = timestamp.getTime();
				} else {
					time = 0;
				}
				iwID = GlobalVars.ChangeNull(rs.getString("IW_ID"));
				userProf = GlobalVars.ChangeNull(rs.getString("USER_PROF"));
				ppID = rs.getInt("PP_ID");
				ppType = rs.getInt("PP_TYPE");
				_userID = GlobalVars.ChangeNull(rs.getString("USER_ID"));

				PPCmdARRAY = rs.getArray("PP_LIST");
				if (PPCmdARRAY != null) {
					Object[] PPCmdList = (Object[]) PPCmdARRAY.getArray();
					for (int i = 0; i < PPCmdList.length; i++) {
						STRUCT struct = (STRUCT) PPCmdList[i];
						Object[] attribs = struct.getAttributes();
						sysID = (attribs[1] != null ? attribs[1].toString() : "");
						equipSiteID = (attribs[2] != null ? attribs[2].toString() : "");
						ctrlType = (attribs[3] != null ? attribs[3].toString() : "");
						para = (attribs[4] != null ? attribs[4].toString() : "");
						HistCmdLogForViewing item = new HistCmdLogForViewing(time, LogHandling.TYPE_RELEASEPP, _userID,
								iwID, userProf,
								ppID + LogHandling.DELIMETER + ppType + LogHandling.DELIMETER + sysID
										+ LogHandling.DELIMETER + equipSiteID + LogHandling.DELIMETER + ctrlType
										+ LogHandling.DELIMETER + para);
						vtr.add(item);
					}
				} // if PPCmdARRAY != null
			}
			if (vtr.size() > 0) {
				returnStruct = vtr.toArray(new HistCmdLogForViewing[0]);
			} else {
				returnStruct = new HistCmdLogForViewing[0];
			}
		} catch (Exception e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.getReleasePPLogs() END");
		return returnStruct;
	}

	public static HistCmdLogForViewing[] getActivatePPLogs(long startDate, long endDate) throws Exception {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String query = "select DATE_TIME, IW_ID, USER_PROF, "
				+ "PP_ID, PP_TYPE, PP_LIST, USER_ID from dbo.HIST_PP_CMD_LOG "
				+ "where DATE_TIME > ? and DATE_TIME < ? and CMD_TYPE=? ";

		HistCmdLogForViewing[] returnStruct = null;
		// ARRAY PPCmdARRAY;
		Array PPCmdARRAY;
		log.debug("DB_His_Log.getActivatePPLogs(" + startDate + "," + endDate + ") START");
		try {
			conn = DB_Connection.getHistoryConnection();
			java.sql.Timestamp timestamp;
			long time = 0;
			String iwID, userProf;
			int ppID, ppType;
			String sysID, equipSiteID, ctrlType, para;
			Vector<HistCmdLogForViewing> vtr = new Vector<HistCmdLogForViewing>();
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(startDate));
			pstmt.setTimestamp(2, new Timestamp(endDate));
			pstmt.setString(3, PP_Item.LOG_PREDEFINED_PLAN_EXECUTE);
			rs = pstmt.executeQuery();
			String _userID;

			while (rs.next()) {
				timestamp = rs.getTimestamp("DATE_TIME");
				if (timestamp != null) {
					time = timestamp.getTime();
				} else {
					time = 0;
				}
				iwID = GlobalVars.ChangeNull(rs.getString("IW_ID"));
				userProf = GlobalVars.ChangeNull(rs.getString("USER_PROF"));
				ppID = rs.getInt("PP_ID");
				ppType = rs.getInt("PP_TYPE");
				_userID = GlobalVars.ChangeNull(rs.getString("USER_ID"));

				PPCmdARRAY = rs.getArray("PP_LIST");
				if (PPCmdARRAY != null) {
					Object[] PPCmdList = (Object[]) PPCmdARRAY.getArray();
					for (int i = 0; i < PPCmdList.length; i++) {
						STRUCT struct = (STRUCT) PPCmdList[i];
						Object[] attribs = struct.getAttributes();
						sysID = (attribs[1] != null ? attribs[1].toString() : "");
						equipSiteID = (attribs[2] != null ? attribs[2].toString() : "");
						ctrlType = (attribs[3] != null ? attribs[3].toString() : "");
						para = (attribs[4] != null ? attribs[4].toString() : "");
						HistCmdLogForViewing item = new HistCmdLogForViewing(time, LogHandling.TYPE_ACTIVATEPP, _userID,
								iwID, userProf,
								ppID + LogHandling.DELIMETER + ppType + LogHandling.DELIMETER + sysID
										+ LogHandling.DELIMETER + equipSiteID + LogHandling.DELIMETER + ctrlType
										+ LogHandling.DELIMETER + para);
						vtr.add(item);
					}
				} // if PPCmdARRAY != null
			}
			if (vtr.size() > 0) {
				returnStruct = vtr.toArray(new HistCmdLogForViewing[0]);
			} else {
				returnStruct = new HistCmdLogForViewing[0];
			}
		} catch (Exception e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_His_Log.getActivatePPLogs() END");
		return returnStruct;
	} // end getActivatePPLogs()

	private DB_His_Log() {
	}

	// ---- for testing

//	private static void _testEqpCmdLog() {
//		System.out.println("Testing Equipment Command Logging...");
//		try {
//			logEqpCmd(new Date(System.currentTimeMillis()), "user1", "iw1",
//					"pr1", "EM", "eqt1", "ctrl1", "para1");
//		} catch (SQLException e) {
//			System.out.println("ERROR Testing Equipment Command Logging");
//			e.printStackTrace();
//		}
//		System.out.println("Done Testing Equipment Command Logging");
//	} // end _testEqpCmdLog
//
//	private static void _testOpeCmdLog() {
//		System.out.println("Testing Operator Command Logging...");
//		try {
//			logOPECmd(new Date(System.currentTimeMillis()), "user1", "iw1",
//					"pr1", "Tp1", "key1", "para1");
//		} catch (SQLException e) {
//			System.out.println("ERROR Testing Operator Command Logging");
//			e.printStackTrace();
//		}
//		System.out.println("Done Testing Operator Command Logging");
//	} // end _testOpeCmdLog
//
//	private static void _testIRCmdLog() {
//		System.out.println("Testing IR Command Logging...");
//		try {
//			logIRCmd(System.currentTimeMillis(), "user1", "iw1", "pr1", "IR_A",
//					100, 100, (short) 1, (short) 1);
//		} catch (SQLException e) {
//			System.out.println("ERROR Testing IR Command Logging");
//			e.printStackTrace();
//		}
//		System.out.println("Done Testing IR Command Logging");
//	} // end _testIRCmdLog
//
//	private static void _testPPCmdLog() {
//		System.out.println("Testing PP Command Logging...");
//		PPCmdStruct[] ppCmdList = new PPCmdStruct[3];
//		ppCmdList[0] = new PPCmdStruct(0, "s0", "c0", "s0", "p0", (short) 1, 1);
//		ppCmdList[1] = new PPCmdStruct(0, "s1", "c1", "s1", "p1", (short) 1, 1);
//		ppCmdList[2] = new PPCmdStruct(0, "s2", "c2", "s2", "p2", (short) 1, 1);
//
//		try {
//			logPPCmd(new Date(System.currentTimeMillis()), "user1", "iw1",
//					"pr1", "t1", 100, (short) 1, ppCmdList);
//		} catch (SQLException e) {
//			System.out.println("ERROR Testing PP Command Logging");
//			e.printStackTrace();
//		}
//		System.out.println("Done Testing PP Command Logging");
//	} // end _testPPCmdLog
//
//	public static void main(String[] args) {
//		String propertiesFile = args[0];
//		System.out.println(Utilities.stringTruncate(null, 15));
//		/*
//		 * try { if (!Configs.loadProperties(propertiesFile)) { //properties
//		 * must be loaded before doing anything
//		 * System.out.println("Load properties file " + propertiesFile +
//		 * " failed"); System.exit(0); } //init database connection before any
//		 * database operation DB_Connection.init(15,5); // logOPECmd(new
//		 * Date(System.currentTimeMillis()),"iw1","1","p1","te","st","29"); //
//		 * _testEqpCmdLog(); // passed 20030811 // 20030812 - added time of
//		 * database logging // _testIRCmdLog(); // passed 20030811 // 20030812 -
//		 * added time of database logging // _testOpeCmdLog(); // passed
//		 * 20030811 // 20030812 - added time of database logging //
//		 * _testPPCmdLog();// passed 20030811 // 20030812 - added time of
//		 * database logging } catch (SQLException e) { e.printStackTrace(); }
//		 */
//	}
}
