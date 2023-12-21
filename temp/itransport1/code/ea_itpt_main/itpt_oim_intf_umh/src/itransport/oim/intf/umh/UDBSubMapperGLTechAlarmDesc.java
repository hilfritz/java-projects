package itransport.oim.intf.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Vector;

/**
 * <p>Title: UMH Interface</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1.1
 */

public class UDBSubMapperGLTechAlarmDesc extends UDBSubMapper {

	protected static ULogger _log = ULogger.getLogger(UDBSubMapperGLTechAlarmDesc.class);

	public UDBSubMapperGLTechAlarmDesc() {
	}

	@Override
	protected PreparedStatement setPrepStmt(int sqlStmtType, String prepStmtStr, PreparedStatement prepStmt, Object obj) throws SQLException {
		switch(sqlStmtType) {
		case SQLSTMT_QUERY: {
			// no setting required
			this.logSQLStmt(super.expandQuerySQLStmtStr(prepStmtStr, null));
			break;
		}
		case SQLSTMT_QUERY_COND_FAILURECLASS: {
			// query DBO.UMH_FAILURECLASS based on "FailureClass" in DBO.UMH_PROBLEMCODE
			ProblemCodeHolder srcHolder = (ProblemCodeHolder) obj;
			String[] params = {srcHolder.failureClass};
			this.logSQLStmt(super.expandQueryCondSQLStmtStr(prepStmtStr, params));
			prepStmt.setString(1, srcHolder.failureClass);
			break;
		}
		case SQLSTMT_QUERY_COND_GL_TECHALARM_DESC: {
			// query DBO.GLIDE_TECH_ALARM_DESC based on "ProblemCode" in DBO.UMH_PROBLEMCODE
			ProblemCodeHolder srcHolder = (ProblemCodeHolder) obj;
			String[] params = {srcHolder.problemCode};
			this.logSQLStmt(super.expandQueryCondSQLStmtStr(prepStmtStr, params));
			prepStmt.setString(1, srcHolder.problemCode);
			break;
		}
		case SQLSTMT_INSERT_ITPT_GL_TECHALARM_DESC: {
			//"INSERT INTO " + _schemaName_ITPT + "." + _tableName_ITPT_GLTechAlarmDesc + " (ALARM_CODE, ALARM_MNEMONIC, ALARM_DESC) VALUES (?,?,?)";
			GLTechAlarmDescHolder srcHolder = (GLTechAlarmDescHolder) obj;
			String[] params = {String.valueOf(srcHolder.alarmCode), srcHolder.alarmMnemonic, srcHolder.alarmDesc};
			this.logSQLStmt(super.expandInsertSQLStmtStr(prepStmtStr, params));
			prepStmt.setInt(1, srcHolder.alarmCode);
			prepStmt.setString(2, srcHolder.alarmMnemonic);
			prepStmt.setString(3, srcHolder.alarmDesc);
			break;
		}
		case SQLSTMT_UPDATE_ITPT_GL_TECHALARM_DESC: {
			//"UPDATE " + _schemaName_ITPT + "." + _tableName_ITPT_GLTechAlarmDesc + " SET ALARM_CODE = ?, ALARM_MNEMONIC = ?, ALARM_DESC = ? WHERE ALARM_MNEMONIC = ?";
			GLTechAlarmDescHolder srcHolder = (GLTechAlarmDescHolder) obj;
			String[] params = {String.valueOf(srcHolder.alarmCode), srcHolder.alarmMnemonic, srcHolder.alarmDesc, srcHolder.alarmMnemonic};
			this.logSQLStmt(super.expandUpdateSQLStmtStr(prepStmtStr, params));
			prepStmt.setInt(1, srcHolder.alarmCode);
			prepStmt.setString(2, srcHolder.alarmMnemonic);
			prepStmt.setString(3, srcHolder.alarmDesc);
			prepStmt.setString(4, srcHolder.alarmMnemonic);
			break;
		}
		case SQLSTMT_IDSEQ_ITPT_GL_TECHALARM_DESC: {
			// no setting required
			this.logSQLStmt(super.expandQuerySQLStmtStr(prepStmtStr, null));
			break;
		}
		default: break;
		}
		return prepStmt;
	}

	/**
	 * Check whether an alarm with the specified SourceID is a GLIDE alarm
	 * @param sourceID Indicator for alarm source
	 * @return True if alarm source is GLIDE, False if alarm source is not GLIDE
	 */
	private static boolean isSource_GLIDE(String sourceID) {
		return ((sourceID.compareTo(_glTechAlarm_SrcID_GLIDE) == 0) ? true : false);
	}

	/**
	 * Check whether an alarm with the specified SourceID is a TLS alarm
	 * @param sourceID Indicator for alarm source
	 * @return True if alarm source is TLS, False if alarm source is not TLS
	 */
	private static boolean isSource_TLS(String sourceID) {
		return ((sourceID.compareTo(_glTechAlarm_SrcID_TLS) == 0) ? true : false);
	}

	/**
	 * Check whether an alarm with the specified SourceID is a GLIDE/TLS alarm
	 * @param sourceID Indicator for alarm source
	 * @return True if alarm source is GLIDE/TLS, False if alarm source is not GLIDE/TLS
	 */
	private static boolean isGLIDE_TLS(String sourceID) {
		return ((isSource_GLIDE(sourceID) || isSource_TLS(sourceID)) ? true : false);
	}

	@Override
	protected boolean mapStaticData() {
		boolean res = false;
		int rowsInserted = 0;
		int rowsUpdated = 0;

		Connection conn = null;
		try {
			conn = super.getConnectionOPE();
			super.beginTransaction(conn);

			// get all rows in DBO.UMH_PROBLEMCODE
			UDBResultSetHolder problemCodeRSHolder = super.execPrepStmtQueryByObj(super.SQLSTMT_QUERY, conn, super._queryPrepStmtStr_ITPT_ProblemCode, null, true);
			Vector problemCodeHolders = super.extractProblemCodeData(problemCodeRSHolder);

			int problemCodeCnt = problemCodeHolders.size();
			for (int i = 0; i < problemCodeCnt; i++) {
				Object obj_pc = problemCodeHolders.elementAt(i);
				if (obj_pc != null) {
					// get row in DBO.UMH_FAILURECLASS corresponding to "FailureClass" of selected row in DBO.UMH_PROBLEMCODE
					ProblemCodeHolder problemCodeHolder = (ProblemCodeHolder) obj_pc;
					UDBResultSetHolder failureClassRSHolder = super.execPrepStmtQueryByObj(super.SQLSTMT_QUERY_COND_FAILURECLASS, conn, super._queryCondPrepStmtStr_ITPT_FailureClass, problemCodeHolder, true);
					Vector failureClassHolders = super.extractFailureClassData(failureClassRSHolder);

					int failureClassCnt = failureClassHolders.size();
					for (int j=0; j<failureClassCnt; j++) {
						// get "SourceID" for each shortlisted row in DBO.UMH_FAILURECLASS
						Object obj_fc = failureClassHolders.elementAt(j);
						if (obj_fc != null) {
							FailureClassHolder failureClassHolder = (FailureClassHolder) obj_fc;
							if (isGLIDE_TLS(failureClassHolder.sourceID)) {
								// check whether "ProblemCode" from DBO.UMH_PROBLEMCODE already exists as "AlarmMnemonic" in DBO.GLIDE_TECH_ALARM_DESC
								UDBResultSetHolder glTechAlarmDescRSHolder = super.execPrepStmtQueryByObj(super.SQLSTMT_QUERY_COND_GL_TECHALARM_DESC, conn, super._queryCondPrepStmtStr_ITPT_GLTechAlarmDesc, problemCodeHolder, true);
								Vector glTechAlarmDescHolders = super.extractGLTechAlarmDescData(glTechAlarmDescRSHolder);

								// insert new record if existing "AlarmMnemonic" is not found, otherwise update
								if (glTechAlarmDescHolders.size() > 0) {
									// update existing record
									rowsUpdated += updateGLTechAlarmDesc(conn, glTechAlarmDescRSHolder, problemCodeHolder, glTechAlarmDescHolders);
								}
								else {
									// insert new record
									rowsInserted += insertGLTechAlarmDesc(conn, glTechAlarmDescRSHolder, problemCodeHolder, glTechAlarmDescHolders);
								}
							}
						}
					}
				}
			}
			super.endTransaction(conn);

			res = true;
		}
		catch (SQLException ex) {
			_log.warn( ex.toString(), "Map GLTechAlarmDesc failed.", 0);
			_log.exception(ex);
			try {
				super.rollback(conn);
			}
			catch (SQLException ex1) {
				_log.warn( ex.toString(), "Map GLTechAlarmDesc rollback failed.", 0,ex1);
			}
		}
		finally {
			super.freeConnectionOPE(conn);
		}

		return res;
	}

	private int updateGLTechAlarmDesc(Connection conn, UDBResultSetHolder glTechAlarmDescRSHolder, ProblemCodeHolder problemCodeHolder, Vector glTechAlarmDescHolders) throws SQLException {
		int rowUpdated = 0;
		if ((glTechAlarmDescHolders != null) && (glTechAlarmDescHolders.size() > 0)) {
			Object obj = glTechAlarmDescHolders.elementAt(0);
			if (obj != null) {
				GLTechAlarmDescHolder oldDescHolder = (GLTechAlarmDescHolder) obj;
				oldDescHolder.alarmDesc = trimString(problemCodeHolder.problemCodeDesc, glTechAlarmDescRSHolder.getColPrecision("ALARM_DESC"));
				rowUpdated = super.execPrepStmtUpdateByObj(super.SQLSTMT_UPDATE_ITPT_GL_TECHALARM_DESC, conn, super._updPrepStmtStr_ITPT_GLTechAlarmDesc, oldDescHolder);
			}
		}
		return rowUpdated;
	}

	private int insertGLTechAlarmDesc(Connection conn, UDBResultSetHolder glTechAlarmDescRSHolder, ProblemCodeHolder problemCodeHolder, Vector glTechAlarmDescHolders) throws SQLException {
		GLTechAlarmDescHolder newDescHolder = new GLTechAlarmDescHolder(getUniqueID(conn), problemCodeHolder.problemCode, trimString(problemCodeHolder.problemCodeDesc, glTechAlarmDescRSHolder.getColPrecision("ALARM_DESC")));
		return super.execPrepStmtUpdateByObj(super.SQLSTMT_INSERT_ITPT_GL_TECHALARM_DESC, conn, super._insPrepStmtStr_ITPT_GLTechAlarmDesc, newDescHolder);
	}

	/**
	 * Truncate specified string to maxLen
	 * @param orgStr String to truncate
	 * @param maxLen Maximum number of characters in string
	 * @return Truncated string
	 */
	private String trimString(String orgStr, int maxLen) {
		String newStr = orgStr.trim();
		return ((newStr.length() > maxLen) ? newStr.substring(0, maxLen) : newStr);
	}

	/**
	 * Get unique ID based on the sequence generator for GLIDE_TECH_ALARM_DESC
	 * @param conn Connection to use for getting the unique ID
	 * @return Unique ID
	 * @throws SQLException
	 */
	private int getUniqueID(Connection conn) throws SQLException {
		UDBResultSetHolder rsHolder = super.execPrepStmtQueryByObj(super.SQLSTMT_IDSEQ_ITPT_GL_TECHALARM_DESC, conn, super._idSeqPrepStmtStr_ITPT_GLTechAlarmDesc, null, true);
		if (rsHolder.getRowsStored() > 0) {
			rsHolder.first();
			return rsHolder.getInt(1);
		}
		else
			return 0;
	}
}