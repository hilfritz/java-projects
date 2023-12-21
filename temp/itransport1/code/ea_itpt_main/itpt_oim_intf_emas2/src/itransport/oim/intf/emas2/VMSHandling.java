package itransport.oim.intf.emas2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.T_TED;
import itransport.T_TED_SeqHolder;
import itransport.T_TEP;
import itransport.T_TEP_SeqHolder;
import itransport.T_TIC;
import itransport.T_TIC_SeqHolder;
import itransport.T_TID;
import itransport.T_TID_SeqHolder;
import itransport.T_TIP;
import itransport.T_TIP_SeqHolder;
import itransport.T_TMD;
import itransport.T_TMD_SeqHolder;
import itransport.T_TSP;
import itransport.T_TSP_SeqHolder;
import itransport.T_TTD;
import itransport.T_TTD_SeqHolder;
import itransport.T_TTP;
import itransport.T_TTP_SeqHolder;

public class VMSHandling {
	private static Logger log = Logger.getLogger(VMSHandling.class);

	private static final int TID_LEN = 18;
	private static final int TMD_LEN = 18;
	private static final int TED_LEN = 6;
	private static final int TTD_LEN = 15;
	private static final int TTP_LEN = 29;
	private static final int TEP_LEN = 29;
	private static final int TSP_LEN = 29;
	private static final int TIP_LEN = 29;
	private static final int TIC_LEN = 29;

	public static void preprocessing(T_TID[] vmsSeq) {
		for (int i = 0; i < vmsSeq.length; ++i) {
			vmsSeq[i].Line1 = vmsSeq[i].Line1.substring(0, TID_LEN);
			vmsSeq[i].Line2 = vmsSeq[i].Line2.substring(0, TID_LEN);
			vmsSeq[i].Line1A = vmsSeq[i].Line1A.substring(0, TID_LEN);
			vmsSeq[i].Line2A = vmsSeq[i].Line2A.substring(0, TID_LEN);
		}
	}

	public static void preprocessing(T_TMD[] vmsSeq) {
		for (int i = 0; i < vmsSeq.length; ++i) {
			vmsSeq[i].Line1 = vmsSeq[i].Line1.substring(0, TMD_LEN);
			vmsSeq[i].Line2 = vmsSeq[i].Line2.substring(0, TMD_LEN);
			vmsSeq[i].Line1A = vmsSeq[i].Line1A.substring(0, TMD_LEN);
			vmsSeq[i].Line2A = vmsSeq[i].Line2A.substring(0, TMD_LEN);
		}
	}

	public static void preprocessing(T_TED[] vmsSeq) {
		for (int i = 0; i < vmsSeq.length; ++i) {
			vmsSeq[i].Line1 = vmsSeq[i].Line1.substring(0, TED_LEN);
			vmsSeq[i].Line2 = vmsSeq[i].Line2.substring(0, TED_LEN);
			vmsSeq[i].Line3 = vmsSeq[i].Line3.substring(0, TED_LEN);
			vmsSeq[i].Line1A = vmsSeq[i].Line1A.substring(0, TED_LEN);
			vmsSeq[i].Line2A = vmsSeq[i].Line2A.substring(0, TED_LEN);
			vmsSeq[i].Line3A = vmsSeq[i].Line3A.substring(0, TED_LEN);
		}
	}

	public static void preprocessing(T_TTD[] vmsSeq) {
		for (int i = 0; i < vmsSeq.length; ++i) {
			vmsSeq[i].Line1 = vmsSeq[i].Line1.substring(0, TTD_LEN);
			vmsSeq[i].Line1A = vmsSeq[i].Line1A.substring(0, TTD_LEN);
			vmsSeq[i].Line1B = vmsSeq[i].Line1B.substring(0, TTD_LEN);
		}
	}

	public static void preprocessing(T_TTP[] vmsSeq) {
		for (int i = 0; i < vmsSeq.length; ++i) {
			vmsSeq[i].Line1 = vmsSeq[i].Line1.substring(0, TTP_LEN);
			vmsSeq[i].Line2 = vmsSeq[i].Line2.substring(0, TTP_LEN);
			vmsSeq[i].Line3 = vmsSeq[i].Line3.substring(0, TTP_LEN);
			vmsSeq[i].Line4 = vmsSeq[i].Line4.substring(0, TTP_LEN);
			vmsSeq[i].Line5 = vmsSeq[i].Line5.substring(0, TTP_LEN);
			vmsSeq[i].Line6 = vmsSeq[i].Line6.substring(0, TTP_LEN);
			vmsSeq[i].LineColor1 = vmsSeq[i].LineColor1.substring(0, TTP_LEN);
			vmsSeq[i].LineColor2 = vmsSeq[i].LineColor2.substring(0, TTP_LEN);
			vmsSeq[i].LineColor3 = vmsSeq[i].LineColor3.substring(0, TTP_LEN);
			vmsSeq[i].LineColor4 = vmsSeq[i].LineColor4.substring(0, TTP_LEN);
			vmsSeq[i].LineColor5 = vmsSeq[i].LineColor5.substring(0, TTP_LEN);
			vmsSeq[i].LineColor6 = vmsSeq[i].LineColor6.substring(0, TTP_LEN);
		}
	}

	public static void preprocessing(T_TEP[] vmsSeq) {
		for (int i = 0; i < vmsSeq.length; ++i) {
			vmsSeq[i].Line1 = vmsSeq[i].Line1.substring(0, TEP_LEN);
			vmsSeq[i].Line2 = vmsSeq[i].Line2.substring(0, TEP_LEN);
			vmsSeq[i].Line3 = vmsSeq[i].Line3.substring(0, TEP_LEN);
			vmsSeq[i].Line4 = vmsSeq[i].Line4.substring(0, TEP_LEN);
			vmsSeq[i].Line5 = vmsSeq[i].Line5.substring(0, TEP_LEN);
			vmsSeq[i].Line6 = vmsSeq[i].Line6.substring(0, TEP_LEN);
			vmsSeq[i].LineColor1 = vmsSeq[i].LineColor1.substring(0, TEP_LEN);
			vmsSeq[i].LineColor2 = vmsSeq[i].LineColor2.substring(0, TEP_LEN);
			vmsSeq[i].LineColor3 = vmsSeq[i].LineColor3.substring(0, TEP_LEN);
			vmsSeq[i].LineColor4 = vmsSeq[i].LineColor4.substring(0, TEP_LEN);
			vmsSeq[i].LineColor5 = vmsSeq[i].LineColor5.substring(0, TEP_LEN);
			vmsSeq[i].LineColor6 = vmsSeq[i].LineColor6.substring(0, TEP_LEN);
		}
	}

	public static void preprocessing(T_TSP[] vmsSeq) {
		for (int i = 0; i < vmsSeq.length; ++i) {
			vmsSeq[i].Line1 = vmsSeq[i].Line1.substring(0, TSP_LEN);
			vmsSeq[i].Line2 = vmsSeq[i].Line2.substring(0, TSP_LEN);
			vmsSeq[i].Line3 = vmsSeq[i].Line3.substring(0, TSP_LEN);
			vmsSeq[i].Line4 = vmsSeq[i].Line4.substring(0, TSP_LEN);
			vmsSeq[i].Line5 = vmsSeq[i].Line5.substring(0, TSP_LEN);
			vmsSeq[i].Line6 = vmsSeq[i].Line6.substring(0, TSP_LEN);
			vmsSeq[i].LineColor1 = vmsSeq[i].LineColor1.substring(0, TSP_LEN);
			vmsSeq[i].LineColor2 = vmsSeq[i].LineColor2.substring(0, TSP_LEN);
			vmsSeq[i].LineColor3 = vmsSeq[i].LineColor3.substring(0, TSP_LEN);
			vmsSeq[i].LineColor4 = vmsSeq[i].LineColor4.substring(0, TSP_LEN);
			vmsSeq[i].LineColor5 = vmsSeq[i].LineColor5.substring(0, TSP_LEN);
			vmsSeq[i].LineColor6 = vmsSeq[i].LineColor6.substring(0, TSP_LEN);
		}
	}

	public static void preprocessing(T_TIP[] vmsSeq) {
		for (int i = 0; i < vmsSeq.length; ++i) {
			vmsSeq[i].Line1 = vmsSeq[i].Line1.substring(0, TIP_LEN);
			vmsSeq[i].Line2 = vmsSeq[i].Line2.substring(0, TIP_LEN);
			vmsSeq[i].Line3 = vmsSeq[i].Line3.substring(0, TIP_LEN);
			vmsSeq[i].Line4 = vmsSeq[i].Line4.substring(0, TIP_LEN);
			vmsSeq[i].Line5 = vmsSeq[i].Line5.substring(0, TIP_LEN);
			vmsSeq[i].Line6 = vmsSeq[i].Line6.substring(0, TIP_LEN);
			vmsSeq[i].LineColor1 = vmsSeq[i].LineColor1.substring(0, TIP_LEN);
			vmsSeq[i].LineColor2 = vmsSeq[i].LineColor2.substring(0, TIP_LEN);
			vmsSeq[i].LineColor3 = vmsSeq[i].LineColor3.substring(0, TIP_LEN);
			vmsSeq[i].LineColor4 = vmsSeq[i].LineColor4.substring(0, TIP_LEN);
			vmsSeq[i].LineColor5 = vmsSeq[i].LineColor5.substring(0, TIP_LEN);
			vmsSeq[i].LineColor6 = vmsSeq[i].LineColor6.substring(0, TIP_LEN);
		}
	}

	public static void preprocessing(T_TIC[] vmsSeq) {
		for (int i = 0; i < vmsSeq.length; ++i) {
			vmsSeq[i].Line1 = vmsSeq[i].Line1.substring(0, TIC_LEN);
			vmsSeq[i].Line2 = vmsSeq[i].Line2.substring(0, TIC_LEN);
			vmsSeq[i].Line3 = vmsSeq[i].Line3.substring(0, TIC_LEN);
			vmsSeq[i].Line4 = vmsSeq[i].Line4.substring(0, TIC_LEN);
			vmsSeq[i].Line5 = vmsSeq[i].Line5.substring(0, TIC_LEN);
			vmsSeq[i].Line6 = vmsSeq[i].Line6.substring(0, TIC_LEN);
			vmsSeq[i].LineColor1 = vmsSeq[i].LineColor1.substring(0, TIC_LEN);
			vmsSeq[i].LineColor2 = vmsSeq[i].LineColor2.substring(0, TIC_LEN);
			vmsSeq[i].LineColor3 = vmsSeq[i].LineColor3.substring(0, TIC_LEN);
			vmsSeq[i].LineColor4 = vmsSeq[i].LineColor4.substring(0, TIC_LEN);
			vmsSeq[i].LineColor5 = vmsSeq[i].LineColor5.substring(0, TIC_LEN);
			vmsSeq[i].LineColor6 = vmsSeq[i].LineColor6.substring(0, TIC_LEN);
		}
	}

	public static int setTID(int expresswayCode, int categoryLabel, int operationMode, T_TID[] vmsSeq) {
		final String vmsType = "TID";
		final String tableName = "MSG_TID";
		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sqlDel = "DELETE FROM " + tableName + " WHERE VMS_TYPE = ? AND EX_CODE = ? AND CAT_ID = ?";
		final String sqlIns = "INSERT INTO " + tableName + " ( "
				+ "MSG_ID, VMS_TYPE, EX_CODE, CAT_ID, OP_MODE, MSG_IST, LINE1, LINE2, LINE1A, LINE2A, GRAPHIC, FLASH "
				+ ") VALUES	( MSG_ID_SEQ.NEXTVAL, ?,?,?,?,?,?,?,?,?,?,? )";
		try {
			conn = DB_Connection.getEmasConnection();

			// Delete old record
			pstmt = conn.prepareStatement(sqlDel);
			pstmt.setString(1, vmsType);
			pstmt.setInt(2, expresswayCode);
			pstmt.setInt(3, categoryLabel);
			pstmt.executeUpdate();

			// Insert new record
			DB_Connection.close(pstmt);
			pstmt = conn.prepareStatement(sqlIns);
			for (T_TID item : vmsSeq) {
				int i = 1;
				pstmt.setString(i++, vmsType);
				pstmt.setInt(i++, expresswayCode);
				pstmt.setInt(i++, categoryLabel);
				pstmt.setInt(i++, operationMode);
				pstmt.setInt(i++, item.Inhibition);
				pstmt.setString(i++, item.Line1);
				pstmt.setString(i++, item.Line2);
				pstmt.setString(i++, item.Line1A);
				pstmt.setString(i++, item.Line2A);
				pstmt.setShort(i++, item.GraphicCode);
				pstmt.setShort(i++, item.Flashing);
				pstmt.addBatch();
			}
			pstmt.executeBatch();
			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("setTID Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int setTMD(int expresswayCode, int categoryLabel, int operationMode, T_TMD[] vmsSeq) {
		final String vmsType = "TMD";
		final String tableName = "MSG_TMD";
		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sqlDel = "DELETE FROM " + tableName + " WHERE VMS_TYPE = ? AND EX_CODE = ? AND CAT_ID = ?";
		final String sqlIns = "INSERT INTO " + tableName + " ( "
				+ "MSG_ID, VMS_TYPE, EX_CODE, CAT_ID, OP_MODE, MSG_IST, LINE1, LINE2, LINE1A, LINE2A, GRAPHIC, FLASH "
				+ ") VALUES	( MSG_ID_SEQ.NEXTVAL, ?,?,?,?,?,?,?,?,?,?,? )";
		try {
			conn = DB_Connection.getEmasConnection();

			// Delete old record
			pstmt = conn.prepareStatement(sqlDel);
			pstmt.setString(1, vmsType);
			pstmt.setInt(2, expresswayCode);
			pstmt.setInt(3, categoryLabel);
			pstmt.executeUpdate();

			// Insert new record
			DB_Connection.close(pstmt);
			pstmt = conn.prepareStatement(sqlIns);
			for (T_TMD item : vmsSeq) {
				int i = 1;
				pstmt.setString(i++, vmsType);
				pstmt.setInt(i++, expresswayCode);
				pstmt.setInt(i++, categoryLabel);
				pstmt.setInt(i++, operationMode);
				pstmt.setInt(i++, item.Inhibition);
				pstmt.setString(i++, item.Line1);
				pstmt.setString(i++, item.Line2);
				pstmt.setString(i++, item.Line1A);
				pstmt.setString(i++, item.Line2A);
				pstmt.setShort(i++, item.GraphicCode);
				pstmt.setShort(i++, item.Flashing);
				pstmt.addBatch();
			}
			pstmt.executeBatch();
			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("setTMD Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int setTED(int expresswayCode, int categoryLabel, int operationMode, T_TED[] vmsSeq) {
		final String vmsType = "TED";
		final String tableName = "MSG_TED";
		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sqlDel = "DELETE FROM " + tableName + " WHERE VMS_TYPE = ? AND EX_CODE = ? AND CAT_ID = ?";
		final String sqlIns = "INSERT INTO " + tableName + " ( "
				+ "MSG_ID, VMS_TYPE, EX_CODE, CAT_ID, OP_MODE, MSG_IST, LINE1, LINE2, LINE3, LINE1A, LINE2A, LINE3A "
				+ ") VALUES	( MSG_ID_SEQ.NEXTVAL, ?,?,?,?,?,?,?,?,?,?,? )";
		try {
			conn = DB_Connection.getEmasConnection();

			// Delete old record
			pstmt = conn.prepareStatement(sqlDel);
			pstmt.setString(1, vmsType);
			pstmt.setInt(2, expresswayCode);
			pstmt.setInt(3, categoryLabel);
			pstmt.executeUpdate();

			// Insert new record
			DB_Connection.close(pstmt);
			pstmt = conn.prepareStatement(sqlIns);
			for (T_TED item : vmsSeq) {
				int i = 1;
				pstmt.setString(i++, vmsType);
				pstmt.setInt(i++, expresswayCode);
				pstmt.setInt(i++, categoryLabel);
				pstmt.setInt(i++, operationMode);
				pstmt.setInt(i++, item.Inhibition);
				pstmt.setString(i++, item.Line1);
				pstmt.setString(i++, item.Line2);
				pstmt.setString(i++, item.Line3);
				pstmt.setString(i++, item.Line1A);
				pstmt.setString(i++, item.Line2A);
				pstmt.setString(i++, item.Line3A);
				pstmt.addBatch();
			}
			pstmt.executeBatch();
			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("setTED Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int setTTD(int expresswayCode, int categoryLabel, int operationMode, T_TTD[] vmsSeq) {
		final String vmsType = "TTD";
		final String tableName = "MSG_TTD";
		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sqlDel = "DELETE FROM " + tableName + " WHERE VMS_TYPE = ? AND EX_CODE = ? AND CAT_ID = ?";
		final String sqlIns = "INSERT INTO " + tableName + " ( "
				+ "MSG_ID, VMS_TYPE, EX_CODE, CAT_ID, OP_MODE, MSG_IST, LINE1, LINE1A, LINE1B "
				+ ") VALUES	( MSG_ID_SEQ.NEXTVAL, ?,?,?,?,?,?,?,? )";
		try {
			conn = DB_Connection.getEmasConnection();

			// Delete old record
			pstmt = conn.prepareStatement(sqlDel);
			pstmt.setString(1, vmsType);
			pstmt.setInt(2, expresswayCode);
			pstmt.setInt(3, categoryLabel);
			pstmt.executeUpdate();

			// Insert new record
			DB_Connection.close(pstmt);
			pstmt = conn.prepareStatement(sqlIns);
			for (T_TTD item : vmsSeq) {
				int i = 1;
				pstmt.setString(i++, vmsType);
				pstmt.setInt(i++, expresswayCode);
				pstmt.setInt(i++, categoryLabel);
				pstmt.setInt(i++, operationMode);
				pstmt.setInt(i++, item.Inhibition);
				pstmt.setString(i++, item.Line1);
				pstmt.setString(i++, item.Line1A);
				pstmt.setString(i++, item.Line1B);
				pstmt.addBatch();
			}
			pstmt.executeBatch();
			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("setTTD Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int setTTP(int expresswayCode, int categoryLabel, int operationMode, T_TTP[] vmsSeq) {
		return setFullGraphicVMS("TTP", expresswayCode, categoryLabel, operationMode, FullGraphicVMS.convert(vmsSeq));
	}

	public static int setTEP(int expresswayCode, int categoryLabel, int operationMode, T_TEP[] vmsSeq) {
		return setFullGraphicVMS("TEP", expresswayCode, categoryLabel, operationMode, FullGraphicVMS.convert(vmsSeq));
	}

	public static int setTSP(int expresswayCode, int categoryLabel, int operationMode, T_TSP[] vmsSeq) {
		return setFullGraphicVMS("TSP", expresswayCode, categoryLabel, operationMode, FullGraphicVMS.convert(vmsSeq));
	}

	public static int setTIP(int expresswayCode, int categoryLabel, int operationMode, T_TIP[] vmsSeq) {
		return setFullGraphicVMS("TIP", expresswayCode, categoryLabel, operationMode, FullGraphicVMS.convert(vmsSeq));
	}

	public static int setTIC(int expresswayCode, int categoryLabel, int operationMode, T_TIC[] vmsSeq) {
		return setFullGraphicVMS("TIC", expresswayCode, categoryLabel, operationMode, FullGraphicVMS.convert(vmsSeq));
	}

	private static int setFullGraphicVMS(String vmsType, int expresswayCode, int categoryLabel, int operationMode,
			FullGraphicVMS[] vmsSeq) {
		final String tableName = "MSG_VMS_FG";
		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sqlDel = "DELETE FROM " + tableName + " WHERE VMS_TYPE = ? AND EX_CODE = ? AND CAT_ID = ?";
		final String sqlIns = "INSERT INTO " + tableName + " ( "
				+ "MSG_ID, VMS_TYPE, EX_CODE, CAT_ID, OP_MODE, MSG_IST, "
				+ "LINE1, LINE2, LINE3, LINE4, LINE5, LINE6, LINE1_COLOR, LINE2_COLOR, LINE3_COLOR, LINE4_COLOR, LINE5_COLOR, LINE6_COLOR, "
				+ "PIC_CODE1, PIC_CODE2, PIC_CODE3, PIC_CODE4, PIC_CODE5, FLASHING, DISPLAY_MODE, TOGGLE_MODE"
				+ ") VALUES	( MSG_ID_SEQ.NEXTVAL, ?,?,?,?,?,?, ?,?,?,?,?,?,?,?,?,?,?,?, ?,?,?,?,?,?,?,? )";
		try {
			conn = DB_Connection.getEmasConnection();

			// Delete old record
			pstmt = conn.prepareStatement(sqlDel);
			pstmt.setString(1, vmsType);
			pstmt.setInt(2, expresswayCode);
			pstmt.setInt(3, categoryLabel);
			pstmt.executeUpdate();

			// Insert new record
			DB_Connection.close(pstmt);
			pstmt = conn.prepareStatement(sqlIns);
			for (FullGraphicVMS item : vmsSeq) {
				int i = 1;
				pstmt.setString(i++, vmsType);
				pstmt.setInt(i++, expresswayCode);
				pstmt.setInt(i++, categoryLabel);
				pstmt.setInt(i++, operationMode);
				pstmt.setInt(i++, item.Inhibition);

				pstmt.setString(i++, item.Line1);
				pstmt.setString(i++, item.Line2);
				pstmt.setString(i++, item.Line3);
				pstmt.setString(i++, item.Line4);
				pstmt.setString(i++, item.Line5);
				pstmt.setString(i++, item.Line6);
				pstmt.setString(i++, item.LineColor1);
				pstmt.setString(i++, item.LineColor2);
				pstmt.setString(i++, item.LineColor3);
				pstmt.setString(i++, item.LineColor4);
				pstmt.setString(i++, item.LineColor5);
				pstmt.setString(i++, item.LineColor6);

				pstmt.setShort(i++, item.PicCode1);
				pstmt.setShort(i++, item.PicCode2);
				pstmt.setShort(i++, item.PicCode3);
				pstmt.setShort(i++, item.PicCode4);
				pstmt.setShort(i++, item.PicCode5);
				pstmt.setShort(i++, item.Flashing);
				pstmt.setByte(i++, item.DisplayMode);
				pstmt.setByte(i++, item.ToggleMode);
				pstmt.addBatch();
			}
			pstmt.executeBatch();
			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("setFullGraphicVMS Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int getTID(int exCode, int labelNo, T_TID_SeqHolder vms_result) {
		final String vmsType = "TID";
		final String tableName = "MSG_TID";
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		vms_result.value = new T_TID[0];
		final String sql = "SELECT NVL(MSG_IST,-1), NVL(LINE1, CHR(0)), NVL(LINE2, CHR(0)), "
				+ "NVL(LINE1A, CHR(0)), NVL(LINE2A, CHR(0)), NVL(GRAPHIC,-1), NVL(FLASH,-1) " + "FROM " + tableName
				+ " WHERE VMS_TYPE = ? AND EX_CODE = ? AND CAT_ID = ? ORDER BY MSG_ID DESC";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, vmsType);
			pstmt.setInt(2, exCode);
			pstmt.setInt(3, labelNo);
			rs = pstmt.executeQuery();

			List<T_TID> r = new LinkedList<T_TID>();
			while (rs.next()) {
				T_TID item = new T_TID();
				int i = 1;
				item.Inhibition = rs.getInt(i++);
				item.Line1 = rs.getString(i++);
				item.Line2 = rs.getString(i++);
				item.Line1A = rs.getString(i++);
				item.Line2A = rs.getString(i++);
				item.GraphicCode = rs.getShort(i++);
				item.Flashing = rs.getShort(i++);
				r.add(item);
			}
			vms_result.value = r.toArray(new T_TID[r.size()]);
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("getTID Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int getTMD(int exCode, int labelNo, T_TMD_SeqHolder vms_result) {
		final String vmsType = "TMD";
		final String tableName = "MSG_TMD";
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		vms_result.value = new T_TMD[0];
		final String sql = "SELECT NVL(MSG_IST,-1), NVL(LINE1, CHR(0)), NVL(LINE2, CHR(0)), "
				+ "NVL(LINE1A, CHR(0)), NVL(LINE2A, CHR(0)), NVL(GRAPHIC,-1), NVL(FLASH,-1) " + "FROM " + tableName
				+ " WHERE VMS_TYPE = ? AND EX_CODE = ? AND CAT_ID = ? ORDER BY MSG_ID DESC";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, vmsType);
			pstmt.setInt(2, exCode);
			pstmt.setInt(3, labelNo);
			rs = pstmt.executeQuery();

			List<T_TMD> r = new LinkedList<T_TMD>();
			while (rs.next()) {
				T_TMD item = new T_TMD();
				int i = 1;
				item.Inhibition = rs.getInt(i++);
				item.Line1 = rs.getString(i++);
				item.Line2 = rs.getString(i++);
				item.Line1A = rs.getString(i++);
				item.Line2A = rs.getString(i++);
				item.GraphicCode = rs.getShort(i++);
				item.Flashing = rs.getShort(i++);
				r.add(item);
			}
			vms_result.value = r.toArray(new T_TMD[r.size()]);
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("getTMD Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int getTED(int exCode, int labelNo, T_TED_SeqHolder vms_result) {
		final String vmsType = "TED";
		final String tableName = "MSG_TED";
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		vms_result.value = new T_TED[0];
		final String sql = "SELECT NVL(MSG_IST,-1), NVL(LINE1, CHR(0)), NVL(LINE2, CHR(0)), "
				+ "NVL(LINE3, CHR(0)), NVL(LINE1A, CHR(0)), NVL(LINE2A, CHR(0)), NVL(LINE3A, CHR(0)) " + "FROM "
				+ tableName + " WHERE VMS_TYPE = ? AND EX_CODE = ? AND CAT_ID = ? ORDER BY MSG_ID DESC";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, vmsType);
			pstmt.setInt(2, exCode);
			pstmt.setInt(3, labelNo);
			rs = pstmt.executeQuery();

			List<T_TED> r = new LinkedList<T_TED>();
			while (rs.next()) {
				T_TED item = new T_TED();
				int i = 1;
				item.Inhibition = rs.getInt(i++);
				item.Line1 = rs.getString(i++);
				item.Line2 = rs.getString(i++);
				item.Line3 = rs.getString(i++);
				item.Line1A = rs.getString(i++);
				item.Line2A = rs.getString(i++);
				item.Line3A = rs.getString(i++);
				r.add(item);
			}
			vms_result.value = r.toArray(new T_TED[r.size()]);
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("getTED Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int getTTD(int exCode, int labelNo, T_TTD_SeqHolder vms_result) {
		final String vmsType = "TTD";
		final String tableName = "MSG_TTD";
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		vms_result.value = new T_TTD[0];
		final String sql = "SELECT NVL(MSG_IST,-1), NVL(LINE1, CHR(0)), NVL(LINE1A, CHR(0)), NVL(LINE1B, CHR(0)) "
				+ "FROM " + tableName + " WHERE VMS_TYPE = ? AND EX_CODE = ? AND CAT_ID = ? ORDER BY MSG_ID DESC";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, vmsType);
			pstmt.setInt(2, exCode);
			pstmt.setInt(3, labelNo);
			rs = pstmt.executeQuery();

			List<T_TTD> r = new LinkedList<T_TTD>();
			while (rs.next()) {
				T_TTD item = new T_TTD();
				int i = 1;
				item.Inhibition = rs.getInt(i++);
				item.Line1 = rs.getString(i++);
				item.Line1A = rs.getString(i++);
				item.Line1B = rs.getString(i++);
				r.add(item);
			}
			vms_result.value = r.toArray(new T_TTD[r.size()]);
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("getTTD Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int getFullGraphicVMS(String vmsType, int exCode, int labelNo, FullGraphicVMS_SeqHolder vms_result) {
		final String tableName = "MSG_VMS_FG";
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		vms_result.value = new FullGraphicVMS[0];
		final String sql = "SELECT NVL(EX_CODE, -1), NVL(CAT_ID, -1), NVL(MSG_IST, -1), NVL(TPL_ID, -1), "
				+ "NVL(LINE1, CHR(0)), NVL(LINE2, CHR(0)), NVL(LINE3, CHR(0)), NVL(LINE4, CHR(0)), NVL(LINE5, CHR(0)), NVL(LINE6, CHR(0)), "
				+ "NVL(LINE1_COLOR, CHR(0)), NVL(LINE2_COLOR, CHR(0)), NVL(LINE3_COLOR, CHR(0)), "
				+ "NVL(LINE4_COLOR, CHR(0)), NVL(LINE5_COLOR, CHR(0)), NVL(LINE6_COLOR, CHR(0)), "
				+ "NVL(PIC_CODE1, -1), NVL(PIC_CODE2, -1), NVL(PIC_CODE3, -1), NVL(PIC_CODE4, -1), NVL(PIC_CODE5, -1), "
				+ "NVL(FLASHING, -1), NVL(DISPLAY_MODE, -1), NVL(TOGGLE_MODE, -1) " + "FROM " + tableName
				+ " WHERE VMS_TYPE = ? AND EX_CODE = ? AND CAT_ID = ? ORDER BY MSG_ID DESC";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, vmsType);
			pstmt.setInt(2, exCode);
			pstmt.setInt(3, labelNo);
			rs = pstmt.executeQuery();

			List<FullGraphicVMS> r = new LinkedList<FullGraphicVMS>();
			int seq = 0;
			while (rs.next()) {
				FullGraphicVMS item = new FullGraphicVMS();
				int i = 1;
				item.eway_code = rs.getInt(i++);
				item.category_label = rs.getInt(i++);
				item.Inhibition = rs.getInt(i++);
				item.seq_No = ++seq;
				item.templateId = rs.getInt(i++);

				item.Line1 = rs.getString(i++);
				item.Line2 = rs.getString(i++);
				item.Line3 = rs.getString(i++);
				item.Line4 = rs.getString(i++);
				item.Line5 = rs.getString(i++);
				item.Line6 = rs.getString(i++);

				item.LineColor1 = rs.getString(i++);
				item.LineColor2 = rs.getString(i++);
				item.LineColor3 = rs.getString(i++);

				item.LineColor4 = rs.getString(i++);
				item.LineColor5 = rs.getString(i++);
				item.LineColor6 = rs.getString(i++);

				item.PicCode1 = rs.getShort(i++);
				item.PicCode2 = rs.getShort(i++);
				item.PicCode3 = rs.getShort(i++);
				item.PicCode4 = rs.getShort(i++);
				item.PicCode5 = rs.getShort(i++);

				item.Flashing = rs.getShort(i++);
				item.DisplayMode = rs.getByte(i++);
				item.ToggleMode = rs.getByte(i++);
				r.add(item);
			}
			vms_result.value = r.toArray(new FullGraphicVMS[r.size()]);
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("getFullGraphicVMS Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int getTTP(int exCode, int labelNo, T_TTP_SeqHolder vms_result) {
		FullGraphicVMS_SeqHolder vmsSeq = new FullGraphicVMS_SeqHolder();
		int ret = getFullGraphicVMS("TTP", exCode, labelNo, vmsSeq);
		vms_result.value = FullGraphicVMS.convertToTTP(vmsSeq.value);
		return ret;
	}

	public static int getTEP(int exCode, int labelNo, T_TEP_SeqHolder vms_result) {
		FullGraphicVMS_SeqHolder vmsSeq = new FullGraphicVMS_SeqHolder();
		int ret = getFullGraphicVMS("TEP", exCode, labelNo, vmsSeq);
		vms_result.value = FullGraphicVMS.convertToTEP(vmsSeq.value);
		return ret;
	}

	public static int getTSP(int exCode, int labelNo, T_TSP_SeqHolder vms_result) {
		FullGraphicVMS_SeqHolder vmsSeq = new FullGraphicVMS_SeqHolder();
		int ret = getFullGraphicVMS("TSP", exCode, labelNo, vmsSeq);
		vms_result.value = FullGraphicVMS.convertToTSP(vmsSeq.value);
		return ret;
	}

	public static int getTIP(int exCode, int labelNo, T_TIP_SeqHolder vms_result) {
		FullGraphicVMS_SeqHolder vmsSeq = new FullGraphicVMS_SeqHolder();
		int ret = getFullGraphicVMS("TIP", exCode, labelNo, vmsSeq);
		vms_result.value = FullGraphicVMS.convertToTIP(vmsSeq.value);
		return ret;
	}

	public static int getTIC(int exCode, int labelNo, T_TIC_SeqHolder vms_result) {
		FullGraphicVMS_SeqHolder vmsSeq = new FullGraphicVMS_SeqHolder();
		int ret = getFullGraphicVMS("TIC", exCode, labelNo, vmsSeq);
		vms_result.value = FullGraphicVMS.convertToTIC(vmsSeq.value);
		return ret;
	}

	public static int insertVMSCategory(int categoryLabel, String categoryName) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "INSERT INTO MSG_CAT (CAT_ID, CAT_LAB) VALUES (?,?)";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, categoryLabel);
			pstmt.setString(2, categoryName);
			pstmt.executeUpdate();
			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("insertVMSCategory Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int updateVMSCategory(int categoryLabel, String categoryName) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "UPDATE MSG_CAT SET CAT_LAB=? WHERE CAT_ID=?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, categoryName);
			pstmt.setInt(2, categoryLabel);
			pstmt.executeUpdate();
			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("updateVMSCategory Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int deleteVMSCategory(int categoryLabel) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "DELETE FROM MSG_CAT WHERE CAT_ID=?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, categoryLabel);
			pstmt.executeUpdate();
			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("deleteVMSCategory Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}
}

class FullGraphicVMS {
	public int eway_code;
	public int category_label;
	public int Inhibition;
	public int seq_No;
	public int templateId;
	public java.lang.String Line1;
	public java.lang.String Line2;
	public java.lang.String Line3;
	public java.lang.String Line4;
	public java.lang.String Line5;
	public java.lang.String Line6;
	public java.lang.String LineColor1;
	public java.lang.String LineColor2;
	public java.lang.String LineColor3;
	public java.lang.String LineColor4;
	public java.lang.String LineColor5;
	public java.lang.String LineColor6;
	public short PicCode1;
	public short PicCode2;
	public short PicCode3;
	public short PicCode4;
	public short PicCode5;
	public short Flashing;
	public byte DisplayMode;
	public byte ToggleMode;

	public static FullGraphicVMS[] convert(T_TTP[] vms) {
		FullGraphicVMS[] result = new FullGraphicVMS[vms.length];
		for (int i = 0; i < vms.length; ++i) {
			result[i].eway_code = vms[i].eway_code;
			result[i].category_label = vms[i].category_label;
			result[i].Inhibition = vms[i].Inhibition;
			result[i].seq_No = vms[i].seq_No;
			result[i].templateId = vms[i].templateId;
			result[i].Line1 = vms[i].Line1;
			result[i].Line2 = vms[i].Line2;
			result[i].Line3 = vms[i].Line3;
			result[i].Line4 = vms[i].Line4;
			result[i].Line5 = vms[i].Line5;
			result[i].Line6 = vms[i].Line6;
			result[i].LineColor1 = vms[i].LineColor1;
			result[i].LineColor2 = vms[i].LineColor2;
			result[i].LineColor3 = vms[i].LineColor3;
			result[i].LineColor4 = vms[i].LineColor4;
			result[i].LineColor5 = vms[i].LineColor5;
			result[i].LineColor6 = vms[i].LineColor6;
			result[i].PicCode1 = vms[i].PicCode1;
			result[i].PicCode2 = vms[i].PicCode2;
			result[i].PicCode3 = vms[i].PicCode3;
			result[i].PicCode4 = vms[i].PicCode4;
			result[i].PicCode5 = vms[i].PicCode5;
			result[i].Flashing = vms[i].Flashing;
			result[i].DisplayMode = vms[i].DisplayMode;
			result[i].ToggleMode = vms[i].ToggleMode;
		}
		return result;
	}

	public static FullGraphicVMS[] convert(T_TEP[] vms) {
		FullGraphicVMS[] result = new FullGraphicVMS[vms.length];
		for (int i = 0; i < vms.length; ++i) {
			result[i].eway_code = vms[i].eway_code;
			result[i].category_label = vms[i].category_label;
			result[i].Inhibition = vms[i].Inhibition;
			result[i].seq_No = vms[i].seq_No;
			result[i].templateId = vms[i].templateId;
			result[i].Line1 = vms[i].Line1;
			result[i].Line2 = vms[i].Line2;
			result[i].Line3 = vms[i].Line3;
			result[i].Line4 = vms[i].Line4;
			result[i].Line5 = vms[i].Line5;
			result[i].Line6 = vms[i].Line6;
			result[i].LineColor1 = vms[i].LineColor1;
			result[i].LineColor2 = vms[i].LineColor2;
			result[i].LineColor3 = vms[i].LineColor3;
			result[i].LineColor4 = vms[i].LineColor4;
			result[i].LineColor5 = vms[i].LineColor5;
			result[i].LineColor6 = vms[i].LineColor6;
			result[i].PicCode1 = vms[i].PicCode1;
			result[i].PicCode2 = vms[i].PicCode2;
			result[i].PicCode3 = vms[i].PicCode3;
			result[i].PicCode4 = vms[i].PicCode4;
			result[i].PicCode5 = vms[i].PicCode5;
			result[i].Flashing = vms[i].Flashing;
			result[i].DisplayMode = vms[i].DisplayMode;
			result[i].ToggleMode = vms[i].ToggleMode;
		}
		return result;
	}

	public static FullGraphicVMS[] convert(T_TSP[] vms) {
		FullGraphicVMS[] result = new FullGraphicVMS[vms.length];
		for (int i = 0; i < vms.length; ++i) {
			result[i].eway_code = vms[i].eway_code;
			result[i].category_label = vms[i].category_label;
			result[i].Inhibition = vms[i].Inhibition;
			result[i].seq_No = vms[i].seq_No;
			result[i].templateId = vms[i].templateId;
			result[i].Line1 = vms[i].Line1;
			result[i].Line2 = vms[i].Line2;
			result[i].Line3 = vms[i].Line3;
			result[i].Line4 = vms[i].Line4;
			result[i].Line5 = vms[i].Line5;
			result[i].Line6 = vms[i].Line6;
			result[i].LineColor1 = vms[i].LineColor1;
			result[i].LineColor2 = vms[i].LineColor2;
			result[i].LineColor3 = vms[i].LineColor3;
			result[i].LineColor4 = vms[i].LineColor4;
			result[i].LineColor5 = vms[i].LineColor5;
			result[i].LineColor6 = vms[i].LineColor6;
			result[i].PicCode1 = vms[i].PicCode1;
			result[i].PicCode2 = vms[i].PicCode2;
			result[i].PicCode3 = vms[i].PicCode3;
			result[i].PicCode4 = vms[i].PicCode4;
			result[i].PicCode5 = vms[i].PicCode5;
			result[i].Flashing = vms[i].Flashing;
			result[i].DisplayMode = vms[i].DisplayMode;
			result[i].ToggleMode = vms[i].ToggleMode;
		}
		return result;
	}

	public static FullGraphicVMS[] convert(T_TIP[] vms) {
		FullGraphicVMS[] result = new FullGraphicVMS[vms.length];
		for (int i = 0; i < vms.length; ++i) {
			result[i].eway_code = vms[i].eway_code;
			result[i].category_label = vms[i].category_label;
			result[i].Inhibition = vms[i].Inhibition;
			result[i].seq_No = vms[i].seq_No;
			result[i].templateId = vms[i].templateId;
			result[i].Line1 = vms[i].Line1;
			result[i].Line2 = vms[i].Line2;
			result[i].Line3 = vms[i].Line3;
			result[i].Line4 = vms[i].Line4;
			result[i].Line5 = vms[i].Line5;
			result[i].Line6 = vms[i].Line6;
			result[i].LineColor1 = vms[i].LineColor1;
			result[i].LineColor2 = vms[i].LineColor2;
			result[i].LineColor3 = vms[i].LineColor3;
			result[i].LineColor4 = vms[i].LineColor4;
			result[i].LineColor5 = vms[i].LineColor5;
			result[i].LineColor6 = vms[i].LineColor6;
			result[i].PicCode1 = vms[i].PicCode1;
			result[i].PicCode2 = vms[i].PicCode2;
			result[i].PicCode3 = vms[i].PicCode3;
			result[i].PicCode4 = vms[i].PicCode4;
			result[i].PicCode5 = vms[i].PicCode5;
			result[i].Flashing = vms[i].Flashing;
			result[i].DisplayMode = vms[i].DisplayMode;
			result[i].ToggleMode = vms[i].ToggleMode;
		}
		return result;
	}

	public static FullGraphicVMS[] convert(T_TIC[] vms) {
		FullGraphicVMS[] result = new FullGraphicVMS[vms.length];
		for (int i = 0; i < vms.length; ++i) {
			result[i].eway_code = vms[i].eway_code;
			result[i].category_label = vms[i].category_label;
			result[i].Inhibition = vms[i].Inhibition;
			result[i].seq_No = vms[i].seq_No;
			result[i].templateId = vms[i].templateId;
			result[i].Line1 = vms[i].Line1;
			result[i].Line2 = vms[i].Line2;
			result[i].Line3 = vms[i].Line3;
			result[i].Line4 = vms[i].Line4;
			result[i].Line5 = vms[i].Line5;
			result[i].Line6 = vms[i].Line6;
			result[i].LineColor1 = vms[i].LineColor1;
			result[i].LineColor2 = vms[i].LineColor2;
			result[i].LineColor3 = vms[i].LineColor3;
			result[i].LineColor4 = vms[i].LineColor4;
			result[i].LineColor5 = vms[i].LineColor5;
			result[i].LineColor6 = vms[i].LineColor6;
			result[i].PicCode1 = vms[i].PicCode1;
			result[i].PicCode2 = vms[i].PicCode2;
			result[i].PicCode3 = vms[i].PicCode3;
			result[i].PicCode4 = vms[i].PicCode4;
			result[i].PicCode5 = vms[i].PicCode5;
			result[i].Flashing = vms[i].Flashing;
			result[i].DisplayMode = vms[i].DisplayMode;
			result[i].ToggleMode = vms[i].ToggleMode;
		}
		return result;
	}

	public static T_TTP[] convertToTTP(FullGraphicVMS[] vms) {
		T_TTP[] result = new T_TTP[vms.length];
		for (int i = 0; i < vms.length; ++i) {
			result[i].eway_code = vms[i].eway_code;
			result[i].category_label = vms[i].category_label;
			result[i].Inhibition = vms[i].Inhibition;
			result[i].seq_No = vms[i].seq_No;
			result[i].templateId = vms[i].templateId;
			result[i].Line1 = vms[i].Line1;
			result[i].Line2 = vms[i].Line2;
			result[i].Line3 = vms[i].Line3;
			result[i].Line4 = vms[i].Line4;
			result[i].Line5 = vms[i].Line5;
			result[i].Line6 = vms[i].Line6;
			result[i].LineColor1 = vms[i].LineColor1;
			result[i].LineColor2 = vms[i].LineColor2;
			result[i].LineColor3 = vms[i].LineColor3;
			result[i].LineColor4 = vms[i].LineColor4;
			result[i].LineColor5 = vms[i].LineColor5;
			result[i].LineColor6 = vms[i].LineColor6;
			result[i].PicCode1 = vms[i].PicCode1;
			result[i].PicCode2 = vms[i].PicCode2;
			result[i].PicCode3 = vms[i].PicCode3;
			result[i].PicCode4 = vms[i].PicCode4;
			result[i].PicCode5 = vms[i].PicCode5;
			result[i].Flashing = vms[i].Flashing;
			result[i].DisplayMode = vms[i].DisplayMode;
			result[i].ToggleMode = vms[i].ToggleMode;
		}
		return result;
	}

	public static T_TEP[] convertToTEP(FullGraphicVMS[] vms) {
		T_TEP[] result = new T_TEP[vms.length];
		for (int i = 0; i < vms.length; ++i) {
			result[i].eway_code = vms[i].eway_code;
			result[i].category_label = vms[i].category_label;
			result[i].Inhibition = vms[i].Inhibition;
			result[i].seq_No = vms[i].seq_No;
			result[i].templateId = vms[i].templateId;
			result[i].Line1 = vms[i].Line1;
			result[i].Line2 = vms[i].Line2;
			result[i].Line3 = vms[i].Line3;
			result[i].Line4 = vms[i].Line4;
			result[i].Line5 = vms[i].Line5;
			result[i].Line6 = vms[i].Line6;
			result[i].LineColor1 = vms[i].LineColor1;
			result[i].LineColor2 = vms[i].LineColor2;
			result[i].LineColor3 = vms[i].LineColor3;
			result[i].LineColor4 = vms[i].LineColor4;
			result[i].LineColor5 = vms[i].LineColor5;
			result[i].LineColor6 = vms[i].LineColor6;
			result[i].PicCode1 = vms[i].PicCode1;
			result[i].PicCode2 = vms[i].PicCode2;
			result[i].PicCode3 = vms[i].PicCode3;
			result[i].PicCode4 = vms[i].PicCode4;
			result[i].PicCode5 = vms[i].PicCode5;
			result[i].Flashing = vms[i].Flashing;
			result[i].DisplayMode = vms[i].DisplayMode;
			result[i].ToggleMode = vms[i].ToggleMode;
		}
		return result;
	}

	public static T_TSP[] convertToTSP(FullGraphicVMS[] vms) {
		T_TSP[] result = new T_TSP[vms.length];
		for (int i = 0; i < vms.length; ++i) {
			result[i].eway_code = vms[i].eway_code;
			result[i].category_label = vms[i].category_label;
			result[i].Inhibition = vms[i].Inhibition;
			result[i].seq_No = vms[i].seq_No;
			result[i].templateId = vms[i].templateId;
			result[i].Line1 = vms[i].Line1;
			result[i].Line2 = vms[i].Line2;
			result[i].Line3 = vms[i].Line3;
			result[i].Line4 = vms[i].Line4;
			result[i].Line5 = vms[i].Line5;
			result[i].Line6 = vms[i].Line6;
			result[i].LineColor1 = vms[i].LineColor1;
			result[i].LineColor2 = vms[i].LineColor2;
			result[i].LineColor3 = vms[i].LineColor3;
			result[i].LineColor4 = vms[i].LineColor4;
			result[i].LineColor5 = vms[i].LineColor5;
			result[i].LineColor6 = vms[i].LineColor6;
			result[i].PicCode1 = vms[i].PicCode1;
			result[i].PicCode2 = vms[i].PicCode2;
			result[i].PicCode3 = vms[i].PicCode3;
			result[i].PicCode4 = vms[i].PicCode4;
			result[i].PicCode5 = vms[i].PicCode5;
			result[i].Flashing = vms[i].Flashing;
			result[i].DisplayMode = vms[i].DisplayMode;
			result[i].ToggleMode = vms[i].ToggleMode;
		}
		return result;
	}

	public static T_TIP[] convertToTIP(FullGraphicVMS[] vms) {
		T_TIP[] result = new T_TIP[vms.length];
		for (int i = 0; i < vms.length; ++i) {
			result[i].eway_code = vms[i].eway_code;
			result[i].category_label = vms[i].category_label;
			result[i].Inhibition = vms[i].Inhibition;
			result[i].seq_No = vms[i].seq_No;
			result[i].templateId = vms[i].templateId;
			result[i].Line1 = vms[i].Line1;
			result[i].Line2 = vms[i].Line2;
			result[i].Line3 = vms[i].Line3;
			result[i].Line4 = vms[i].Line4;
			result[i].Line5 = vms[i].Line5;
			result[i].Line6 = vms[i].Line6;
			result[i].LineColor1 = vms[i].LineColor1;
			result[i].LineColor2 = vms[i].LineColor2;
			result[i].LineColor3 = vms[i].LineColor3;
			result[i].LineColor4 = vms[i].LineColor4;
			result[i].LineColor5 = vms[i].LineColor5;
			result[i].LineColor6 = vms[i].LineColor6;
			result[i].PicCode1 = vms[i].PicCode1;
			result[i].PicCode2 = vms[i].PicCode2;
			result[i].PicCode3 = vms[i].PicCode3;
			result[i].PicCode4 = vms[i].PicCode4;
			result[i].PicCode5 = vms[i].PicCode5;
			result[i].Flashing = vms[i].Flashing;
			result[i].DisplayMode = vms[i].DisplayMode;
			result[i].ToggleMode = vms[i].ToggleMode;
		}
		return result;
	}

	public static T_TIC[] convertToTIC(FullGraphicVMS[] vms) {
		T_TIC[] result = new T_TIC[vms.length];
		for (int i = 0; i < vms.length; ++i) {
			result[i].eway_code = vms[i].eway_code;
			result[i].category_label = vms[i].category_label;
			result[i].Inhibition = vms[i].Inhibition;
			result[i].seq_No = vms[i].seq_No;
			result[i].templateId = vms[i].templateId;
			result[i].Line1 = vms[i].Line1;
			result[i].Line2 = vms[i].Line2;
			result[i].Line3 = vms[i].Line3;
			result[i].Line4 = vms[i].Line4;
			result[i].Line5 = vms[i].Line5;
			result[i].Line6 = vms[i].Line6;
			result[i].LineColor1 = vms[i].LineColor1;
			result[i].LineColor2 = vms[i].LineColor2;
			result[i].LineColor3 = vms[i].LineColor3;
			result[i].LineColor4 = vms[i].LineColor4;
			result[i].LineColor5 = vms[i].LineColor5;
			result[i].LineColor6 = vms[i].LineColor6;
			result[i].PicCode1 = vms[i].PicCode1;
			result[i].PicCode2 = vms[i].PicCode2;
			result[i].PicCode3 = vms[i].PicCode3;
			result[i].PicCode4 = vms[i].PicCode4;
			result[i].PicCode5 = vms[i].PicCode5;
			result[i].Flashing = vms[i].Flashing;
			result[i].DisplayMode = vms[i].DisplayMode;
			result[i].ToggleMode = vms[i].ToggleMode;
		}
		return result;
	}
}

class FullGraphicVMS_SeqHolder {
	public FullGraphicVMS[] value;
}
