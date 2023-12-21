package itransport.oim.intf.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * <p>Title: UMH Interface</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1.1
 */

public class UDBSubMapperOPE2FB extends UDBSubMapper {

	protected static ULogger _log = ULogger.getLogger(UDBSubMapperOPE2FB.class);

	public UDBSubMapperOPE2FB() {
	}

	@Override
	protected PreparedStatement setPrepStmt(int sqlStmtType, String prepStmtStr, PreparedStatement prepStmt, Object obj) throws SQLException {
		switch(sqlStmtType) {
		case SQLSTMT_QUERY: {
			// no setting required; used only for OPE tables
			this.logSQLStmt(super._dbName_OPE + " " + super.expandQuerySQLStmtStr(prepStmtStr, null));
			break;
		}
		case SQLSTMT_DELETE: {
			// no setting required; should only be used for fallback tables
			this.logSQLStmt(super._dbName_FB + " " + super.expandDeleteSQLStmtStr(prepStmtStr, null));
			break;
		}
		case SQLSTMT_INSERT_ITPT_FAILURECLASS: {
			FailureClassHolder srcHolder = (FailureClassHolder) obj;
			String[] params = {srcHolder.sourceID, srcHolder.failureClass, srcHolder.failureClassDesc};
			this.logSQLStmt(super._dbName_FB + " " + super.expandInsertSQLStmtStr(prepStmtStr, params));
			prepStmt.setString(1, srcHolder.sourceID);
			prepStmt.setString(2, srcHolder.failureClass);
			prepStmt.setString(3, srcHolder.failureClassDesc);
			break;
		}
		case SQLSTMT_INSERT_ITPT_PROBLEMCODE: {
			ProblemCodeHolder srcHolder = (ProblemCodeHolder) obj;
			String[] params = {srcHolder.failureClass, srcHolder.problemCode, srcHolder.problemCodeDesc};
			this.logSQLStmt(super._dbName_FB + " " + super.expandInsertSQLStmtStr(prepStmtStr, params));
			prepStmt.setString(1, srcHolder.failureClass);
			prepStmt.setString(2, srcHolder.problemCode);
			prepStmt.setString(3, srcHolder.problemCodeDesc);
			break;
		}
		case SQLSTMT_INSERT_ITPT_SIGNALINV: {
			SignalInventoryHolder srcHolder = (SignalInventoryHolder) obj;
			String[] params = {srcHolder.trafficSignalID, srcHolder.tempRdName, srcHolder.signalType, srcHolder.systemType};
			this.logSQLStmt(super._dbName_FB + " " + super.expandInsertSQLStmtStr(prepStmtStr, params));
			prepStmt.setString(1, srcHolder.trafficSignalID);
			prepStmt.setString(2, srcHolder.tempRdName);
			prepStmt.setString(3, srcHolder.signalType);
			prepStmt.setString(4, srcHolder.systemType);
			break;
		}
		case SQLSTMT_INSERT_ITPT_LABORCODE: {
			LaborCodeHolder srcHolder = (LaborCodeHolder) obj;
			String[] params = {srcHolder.laborCode, srcHolder.name};
			this.logSQLStmt(super._dbName_FB + " " + super.expandInsertSQLStmtStr(prepStmtStr, params));
			prepStmt.setString(1, srcHolder.laborCode);
			prepStmt.setString(2, srcHolder.name);
			break;
		}
		case SQLSTMT_INSERT_ITPT_CONTRACTOR: {
			ContractorHolder srcHolder = (ContractorHolder) obj;
			String[] params = {srcHolder.contractorID, srcHolder.companyName, srcHolder.telNo, srcHolder.faxNo};
			this.logSQLStmt(super._dbName_FB + " " + super.expandInsertSQLStmtStr(prepStmtStr, params));
			prepStmt.setString(1, srcHolder.contractorID);
			prepStmt.setString(2, srcHolder.companyName);
			prepStmt.setString(3, srcHolder.telNo);
			prepStmt.setString(4, srcHolder.faxNo);
			break;
		}
		case SQLSTMT_INSERT_ITPT_WO_STATUS: {
			WOStatusHolder srcHolder = (WOStatusHolder) obj;
			String[] params = {srcHolder.status, srcHolder.desc};
			this.logSQLStmt(super._dbName_FB + " " + super.expandInsertSQLStmtStr(prepStmtStr, params));
			prepStmt.setString(1, srcHolder.status);
			prepStmt.setString(2, srcHolder.desc);
			break;
		}
		case SQLSTMT_INSERT_ITPT_GL_TECHALARM_DESC: {
			GLTechAlarmDescHolder srcHolder = (GLTechAlarmDescHolder) obj;
			String[] params = {String.valueOf(srcHolder.alarmCode), srcHolder.alarmMnemonic, srcHolder.alarmDesc};
			this.logSQLStmt(super._dbName_FB + " " + super.expandInsertSQLStmtStr(prepStmtStr, params));
			prepStmt.setInt(1, srcHolder.alarmCode);
			prepStmt.setString(2, srcHolder.alarmMnemonic);
			prepStmt.setString(3, srcHolder.alarmDesc);
			break;
		}
		default: break;
		}
		return prepStmt;
	}

	@Override
	@Deprecated
	protected boolean mapStaticData() {
//		boolean mapFailureClassRes = false;
//		boolean mapProblemCodeRes = false;
//		boolean mapSignalInvRes = false;
//		boolean mapLaborCodeRes = false;
//		boolean mapContractorRes = false;
//		boolean mapWOStatus = false;
//		boolean mapGLTechAlarmDesc = false;
//
//		Connection srcConn = null;
//		Connection destConn = null;
//
//		// map DBO.UMH_FAILURECLASS
//		try {
//			srcConn = super.getConnectionOPE();
//			destConn = super.getConnectionFB();
//			mapFailureClassRes = super.cloneTable(srcConn, destConn,
//					UDBResultSetHolder.TYPE_FAILURECLASS,
//					super._queryPrepStmtStr_ITPT_FailureClass,
//					super._clearPrepStmtStr_ITPT_FailureClass,
//					super._insPrepStmtStr_ITPT_FailureClass,
//					super.SQLSTMT_INSERT_ITPT_FAILURECLASS);
//			if (!mapFailureClassRes)
//				this.logMapError(super._tableName_ITPT_FailureClass, null);
//		}
//		catch (Exception ex) {
//			this.logMapError(super._tableName_ITPT_FailureClass, ex);
//		}
//		finally {
//			super.freeConnectionFB(destConn);
//			super.freeConnectionOPE(srcConn);
//		}
//
//		// map DBO.UMH_PROBLEMCODE
//		try {
//			srcConn = super.getConnectionOPE();
//			destConn = super.getConnectionFB();
//			mapProblemCodeRes = super.cloneTable(srcConn, destConn,
//					UDBResultSetHolder.TYPE_PROBLEMCODE,
//					super._queryPrepStmtStr_ITPT_ProblemCode,
//					super._clearPrepStmtStr_ITPT_ProblemCode,
//					super._insPrepStmtStr_ITPT_ProblemCode,
//					super.SQLSTMT_INSERT_ITPT_PROBLEMCODE);
//			if (!mapProblemCodeRes)
//				this.logMapError(super._tableName_ITPT_ProblemCode, null);
//		}
//		catch (Exception ex) {
//			this.logMapError(super._tableName_ITPT_ProblemCode, ex);
//		}
//		finally {
//			super.freeConnectionFB(destConn);
//			super.freeConnectionOPE(srcConn);
//		}
//
//		// map DBO.UMH_SIGNALINV
//		try {
//			srcConn = super.getConnectionOPE();
//			destConn = super.getConnectionFB();
//			mapSignalInvRes = super.cloneTable(srcConn, destConn,
//					UDBResultSetHolder.TYPE_SIGNALINV,
//					super._queryPrepStmtStr_ITPT_SignalInv,
//					super._clearPrepStmtStr_ITPT_SignalInv,
//					super._insPrepStmtStr_ITPT_SignalInv,
//					super.SQLSTMT_INSERT_ITPT_SIGNALINV);
//			if (!mapSignalInvRes)
//				this.logMapError(super._tableName_ITPT_SignalInv, null);
//		}
//		catch (Exception ex) {
//			this.logMapError(super._tableName_ITPT_SignalInv, ex);
//		}
//		finally {
//			super.freeConnectionFB(destConn);
//			super.freeConnectionOPE(srcConn);
//		}
//
//		// map DBO.UMH_LABORCODE
//		try {
//			srcConn = super.getConnectionOPE();
//			destConn = super.getConnectionFB();
//			mapLaborCodeRes = super.cloneTable(srcConn, destConn,
//					UDBResultSetHolder.TYPE_LABORCODE,
//					super._queryPrepStmtStr_ITPT_LaborCode,
//					super._clearPrepStmtStr_ITPT_LaborCode,
//					super._insPrepStmtStr_ITPT_LaborCode,
//					super.SQLSTMT_INSERT_ITPT_LABORCODE);
//			if (!mapLaborCodeRes)
//				this.logMapError(super._tableName_ITPT_LaborCode, null);
//		}
//		catch (Exception ex) {
//			this.logMapError(super._tableName_ITPT_LaborCode, ex);
//		}
//		finally {
//			super.freeConnectionFB(destConn);
//			super.freeConnectionOPE(srcConn);
//		}
//
//		// map DBO.UMH_CONTRACTOR
//		try {
//			srcConn = super.getConnectionOPE();
//			destConn = super.getConnectionFB();
//			mapContractorRes = super.cloneTable(srcConn, destConn,
//					UDBResultSetHolder.TYPE_CONTRACTOR,
//					super._queryPrepStmtStr_ITPT_Contractor,
//					super._clearPrepStmtStr_ITPT_Contractor,
//					super._insPrepStmtStr_ITPT_Contractor,
//					super.SQLSTMT_INSERT_ITPT_CONTRACTOR);
//			if (!mapContractorRes)
//				this.logMapError(super._tableName_ITPT_Contractor, null);
//		}
//		catch (Exception ex) {
//			this.logMapError(super._tableName_ITPT_Contractor, ex);
//		}
//		finally {
//			super.freeConnectionFB(destConn);
//			super.freeConnectionOPE(srcConn);
//		}
//
//		// map DBO.UMH_WO_STATUS
//		try {
//			srcConn = super.getConnectionOPE();
//			destConn = super.getConnectionFB();
//			mapWOStatus = super.cloneTable(srcConn, destConn, UDBResultSetHolder.TYPE_WOSTATUS,
//					super._queryPrepStmtStr_ITPT_WOStatus,
//					super._clearPrepStmtStr_ITPT_WOStatus,
//					super._insPrepStmtStr_ITPT_WOStatus,
//					super.SQLSTMT_INSERT_ITPT_WO_STATUS);
//			if (!mapWOStatus)
//				this.logMapError(super._tableName_ITPT_WOStatus, null);
//		}
//		catch (Exception ex) {
//			this.logMapError(super._tableName_ITPT_WOStatus, ex);
//		}
//		finally {
//			super.freeConnectionFB(destConn);
//			super.freeConnectionOPE(srcConn);
//		}
//
//		// map DBO.GLIDE_TECH_ALARM_DESC
//		try {
//			srcConn = super.getConnectionOPE();
//			destConn = super.getConnectionFB();
//			mapGLTechAlarmDesc = super.cloneTable(srcConn, destConn,
//					UDBResultSetHolder.TYPE_GLTECHALARMDESC,
//					super._queryPrepStmtStr_ITPT_GLTechAlarmDesc,
//					super._clearPrepStmtStr_ITPT_GLTechAlarmDesc,
//					super._insPrepStmtStr_ITPT_GLTechAlarmDesc,
//					super.SQLSTMT_INSERT_ITPT_GL_TECHALARM_DESC);
//			if (!mapGLTechAlarmDesc)
//				this.logMapError(super._tableName_ITPT_GLTechAlarmDesc, null);
//		}
//		catch (Exception ex) {
//			this.logMapError(super._tableName_ITPT_GLTechAlarmDesc, ex);
//		}
//		finally {
//			super.freeConnectionFB(destConn);
//			super.freeConnectionOPE(srcConn);
//		}
//
//		return (mapFailureClassRes && mapProblemCodeRes && mapSignalInvRes && mapLaborCodeRes && mapContractorRes && mapWOStatus && mapGLTechAlarmDesc);
		return false;
	}

	/**
	 * Log error message for mapping failure
	 * @param tableName Name of table that fails to map successfully
	 * @param ex Exception encountered
	 */
	private void logMapError(String tableName, Exception ex) {
		super.logMapError(super._dbName_OPE, super._schemaName_ITPT, tableName, super._dbName_FB, super._schemaName_ITPTFB, tableName, ex);
	}

//	public static void main(String[] args) {
//	}
}