package itransport.oim.intf.emas2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.T_CMD;
import itransport.T_SCN;
import itransport.T_SCN_PROG;
import itransport.T_SCN_PROG_SeqHolder;
import itransport.T_SCN_SeqHolder;

public class Scenario {
	private static Logger log = Logger.getLogger(Scenario.class);

	public static int insertScenario(int fireMode, int deactivationFlag, int inhibitionState, String scenarioName,
			T_CMD[] cmdseq) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String sql = "INSERT INTO SCENARIO ( " + "SCN_NUM, SCN_LAB, SCN_IST, SCN_FIRE, SCN_DESACTIVATION "
				+ ") VALUES	( ?,?,?,?,? )";
		final String sqlseq = "SELECT SCN_NUM_SEQ.NEXTVAL FROM DUAL";
		try {
			// Get sequence number
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sqlseq);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				int scnid = rs.getInt(1);
				DB_Connection.close(rs);
				DB_Connection.close(pstmt);

				pstmt = conn.prepareStatement(sql);

				pstmt.setInt(1, scnid);
				pstmt.setString(2, scenarioName);
				pstmt.setInt(3, inhibitionState);
				pstmt.setInt(4, fireMode);
				pstmt.setInt(5, deactivationFlag);

				pstmt.executeUpdate();
				conn.commit();
				if (insertCmds(scnid, cmdseq) != GlobalVars.RETURN_SUCCESS) {
					log.error("insertScenario Failed, insertCmds failed");
					return GlobalVars.RETURN_FAILED;
				} else {
					// return Scenario ID
					return scnid;
				}
			} else {
				log.error("insertScenario Failed, cannot get new scenario number");
				return GlobalVars.RETURN_FAILED;
			}
		} catch (SQLException e) {
			log.error("insertScenario Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int insertCmds(int scnid, T_CMD[] cmdseq) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "INSERT INTO CMD ( "
				+ "CMD_NUM, SCN_NUM, FELS_CODE, EQT_CODE, EQI_CODE, AT_CODE, CMD_VAL, CMD_DELAY, CONFIRM "
				+ ") VALUES	( CMD_NUM_SEQ.NEXTVAL, ?, ?, ?, ?, ?, ?, ?, ? )";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			for (T_CMD cmd : cmdseq) {
				pstmt.setInt(1, scnid);
				pstmt.setString(2, cmd.equipmentid.substring(0, 3));
				pstmt.setString(3, cmd.equipmentid.substring(3, 6));
				pstmt.setString(4, cmd.equipmentid.substring(7));
				pstmt.setString(5, cmd.AttrCode);
				pstmt.setString(6, cmd.AttrValue);
				pstmt.setShort(7, cmd.Delay);
				pstmt.setShort(8, cmd.Confirm);

				pstmt.addBatch();
			}
			pstmt.executeBatch();
			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("insertCmds Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int updateScenario(int scnid, int fireMode, int deactivationFlag, int inhibitionState,
			String scenarioName, T_CMD[] cmdseq) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "UPDATE SCENARIO SET "
				+ "SCN_LAB = ?, SCN_IST = ?, SCN_FIRE = ?, SCN_DESACTIVATION = ? WHERE SCN_NUM = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			pstmt.setString(1, scenarioName);
			pstmt.setInt(2, inhibitionState);
			pstmt.setInt(3, fireMode);
			pstmt.setInt(4, deactivationFlag);
			pstmt.setInt(5, scnid);

			pstmt.executeUpdate();
			conn.commit();
			if (deleteCmds(scnid) != GlobalVars.RETURN_SUCCESS) {
				log.error("updateScenario Failed, deleteCmds failed");
				return GlobalVars.RETURN_FAILED;
			}
			if (insertCmds(scnid, cmdseq) != GlobalVars.RETURN_SUCCESS) {
				log.error("updateScenario Failed, insertCmds failed");
				return GlobalVars.RETURN_FAILED;
			}
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("updateScenario Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int deleteCmds(int scnid) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "DELETE FROM CMD WHERE SCN_NUM = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, scnid);
			pstmt.executeUpdate();
			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("deleteCmds Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int deleteScenario(int scnid) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "DELETE FROM SCENARIO WHERE SCN_NUM = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			pstmt.setInt(1, scnid);

			pstmt.executeUpdate();
			conn.commit();
			if (deleteCmds(scnid) != GlobalVars.RETURN_SUCCESS) {
				log.error("deleteScenario Failed, deleteCmds failed");
				return GlobalVars.RETURN_FAILED;
			}
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("deleteScenario Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int getScenario(int scntype, int scndeactivation, T_SCN_SeqHolder scn_result) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		scn_result.value = new T_SCN[0];
		final String sql = "SELECT SCN_NUM, NVL(SCN_LAB,CHR(0)), NVL(SCN_IST,-1), NVL(SCN_FIRE,-1), "
				+ "NVL(SCN_DESACTIVATION,-1) FROM SCENARIO WHERE SCN_FIRE = ? AND SCN_DESACTIVATION = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			pstmt.setInt(1, scntype);
			pstmt.setInt(2, scndeactivation);

			rs = pstmt.executeQuery();

			List<T_SCN> r = new LinkedList<T_SCN>();
			while (rs.next()) {
				T_SCN item = new T_SCN();
				item.SCNID = rs.getInt(1);
				item.Description = rs.getString(2);
				item.Inhibition = rs.getInt(3);
				item.Fire = rs.getInt(4);
				item.Deactivation = rs.getInt(5);
				if (getCmds(item.SCNID, item) != GlobalVars.RETURN_SUCCESS) {
					log.warn("getScenario Failed, getCmds failed, Scenario ID=" + item.SCNID);
				}
				r.add(item);
			}
			scn_result.value = r.toArray(new T_SCN[r.size()]);
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("getScenario Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int getCmds(int scnid, T_SCN scn) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String sql = "SELECT SCN_NUM, TRIM(FELS_CODE) || TRIM(EQT_CODE) || '_' || TRIM(EQI_CODE), "
				+ "NVL(AT_CODE, CHR(0)), NVL(CMD_VAL, CHR(0)), NVL(CMD_DELAY,-1), NVL(CONFIRM,-1) "
				+ "FROM CMD WHERE SCN_NUM = ? AND ROWNUM < 100 ORDER BY CMD_NUM DESC";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			pstmt.setInt(1, scnid);

			rs = pstmt.executeQuery();

			List<T_CMD> r = new LinkedList<T_CMD>();
			while (rs.next()) {
				T_CMD item = new T_CMD();
				item.SCNID = rs.getInt(1);
				item.equipmentid = rs.getString(2);
				if (item.equipmentid.equals("_"))
					item.equipmentid = "";
				item.AttrCode = rs.getString(3);
				item.AttrValue = rs.getString(4);
				item.Delay = rs.getShort(5);
				item.Confirm = rs.getShort(6);
				r.add(item);
			}
			scn.CmdList = r.toArray(new T_CMD[r.size()]);
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("getCmds Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int deleteScheduledScn(int scheduleID) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "DELETE FROM SCN_PROG WHERE SCN_PROG_NUM = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			pstmt.setInt(1, scheduleID);

			pstmt.executeUpdate();
			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("deleteScheduledScn Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int insertScheduledScn(int scheduleID, int scenarioID, long scheduleDate, int frequencyType,
			int frequency) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "INSERT INTO SCN_PROG ( " + "SCN_PROG_NUM, SCN_NUM, SCN_DATE, SCN_TYPE_FREQ, SCN_FREQ "
				+ ") VALUES ( ?,?,?,?,? )";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			pstmt.setInt(1, scheduleID);
			pstmt.setLong(2, scenarioID);
			pstmt.setTimestamp(3, DB_Connection.getDate(scheduleDate));
			pstmt.setInt(4, frequencyType);
			pstmt.setInt(5, frequency);

			pstmt.executeUpdate();
			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("insertScheduledScn Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int setScheduledScn(int scheduleID, int scenarioID, long scheduleDate, int frequencyType,
			int frequency) {
		if (deleteScheduledScn(scheduleID) != GlobalVars.RETURN_SUCCESS) {
			log.error("setScheduledScn Failed, deleteScheduledScn failed");
		}
		if (insertScheduledScn(scheduleID, scenarioID, scheduleDate, frequencyType,
				frequency) != GlobalVars.RETURN_SUCCESS) {
			log.error("setScheduledScn Failed, insertScheduledScn failed");
		}
		return GlobalVars.RETURN_SUCCESS;
	}

	public static int getScheduledScn(T_SCN_PROG_SeqHolder scn_prog) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		scn_prog.value = new T_SCN_PROG[0];
		final String sql = "SELECT SCN_PROG_NUM, SCN_NUM, SCN_DATE, NVL(SCN_TYPE_FREQ,-1), NVL(SCN_FREQ,-1) "
				+ "FROM SCN_PROG";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();

			List<T_SCN_PROG> r = new LinkedList<T_SCN_PROG>();
			while (rs.next()) {
				T_SCN_PROG item = new T_SCN_PROG();
				item.PROGID = rs.getShort(1);
				item.SCNID = rs.getShort(2);
				item.ScheduleDT = DB_Connection.processDate(rs.getTimestamp(3));
				item.FreqType = rs.getShort(4);
				item.Freq = rs.getShort(5);
				r.add(item);
			}
			scn_prog.value = r.toArray(new T_SCN_PROG[r.size()]);
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("getScheduledScn Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}
}
