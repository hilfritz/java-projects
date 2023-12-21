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

public class UDBSubMapperUMH2ITPT extends UDBSubMapper {

	protected static ULogger _log = ULogger.getLogger(UDBSubMapperUMH2ITPT.class);

	public UDBSubMapperUMH2ITPT() {
	}

	@Override
	protected PreparedStatement setPrepStmt(int sqlStmtType, String prepStmtStr, PreparedStatement prepStmt, Object obj) throws SQLException {
		switch(sqlStmtType) {
		case SQLSTMT_QUERY: {
			// no setting required
			this.logSQLStmt(super.expandQuerySQLStmtStr(prepStmtStr, null));
			break;
		}
		case SQLSTMT_DELETE: {
			// no setting required
			this.logSQLStmt(super.expandDeleteSQLStmtStr(prepStmtStr, null));
			break;
		}
		case SQLSTMT_INSERT_ITPT_FAILURECLASS: {
			FailureClassHolder srcHolder = (FailureClassHolder) obj;
			String[] params = {srcHolder.sourceID, srcHolder.failureClass, srcHolder.failureClassDesc};
			this.logSQLStmt(super.expandInsertSQLStmtStr(prepStmtStr, params));
			prepStmt.setString(1, srcHolder.sourceID);
			prepStmt.setString(2, srcHolder.failureClass);
			prepStmt.setString(3, srcHolder.failureClassDesc);
			break;
		}
		case SQLSTMT_INSERT_ITPT_PROBLEMCODE: {
			ProblemCodeHolder srcHolder = (ProblemCodeHolder) obj;
			String[] params = {srcHolder.failureClass, srcHolder.problemCode, srcHolder.problemCodeDesc};
			this.logSQLStmt(super.expandInsertSQLStmtStr(prepStmtStr, params));
			prepStmt.setString(1, srcHolder.failureClass);
			prepStmt.setString(2, srcHolder.problemCode);
			prepStmt.setString(3, srcHolder.problemCodeDesc);
			break;
		}
		case SQLSTMT_INSERT_ITPT_SIGNALINV: {
			SignalInventoryHolder srcHolder = (SignalInventoryHolder) obj;
			String[] params = {srcHolder.trafficSignalID, srcHolder.tempRdName, srcHolder.signalType, srcHolder.systemType};
			this.logSQLStmt(super.expandInsertSQLStmtStr(prepStmtStr, params));
			prepStmt.setString(1, srcHolder.trafficSignalID);
			prepStmt.setString(2, srcHolder.tempRdName);
			prepStmt.setString(3, srcHolder.signalType);
			prepStmt.setString(4, srcHolder.systemType);
			break;
		}
		case SQLSTMT_INSERT_ITPT_LABORCODE: {
			LaborCodeHolder srcHolder = (LaborCodeHolder) obj;
			String[] params = {srcHolder.laborCode, srcHolder.name};
			this.logSQLStmt(super.expandInsertSQLStmtStr(prepStmtStr, params));
			prepStmt.setString(1, srcHolder.laborCode);
			prepStmt.setString(2, srcHolder.name);
			break;
		}
		case SQLSTMT_INSERT_ITPT_CONTRACTOR: {
			ContractorHolder srcHolder = (ContractorHolder) obj;
			String[] params = {srcHolder.contractorID, srcHolder.companyName, srcHolder.telNo, srcHolder.faxNo};
			this.logSQLStmt(super.expandInsertSQLStmtStr(prepStmtStr, params));
			prepStmt.setString(1, srcHolder.contractorID);
			prepStmt.setString(2, srcHolder.companyName);
			prepStmt.setString(3, srcHolder.telNo);
			prepStmt.setString(4, srcHolder.faxNo);
			break;
		}
		case SQLSTMT_INSERT_ITPT_WO_STATUS: {
			WOStatusHolder srcHolder = (WOStatusHolder) obj;
			String[] params = {srcHolder.status, srcHolder.desc};
			this.logSQLStmt(super.expandInsertSQLStmtStr(prepStmtStr, params));
			prepStmt.setString(1, srcHolder.status);
			prepStmt.setString(2, srcHolder.desc);
			break;
		}
		default: break;
		}
		return prepStmt;
	}

	@Override
	public boolean mapStaticData() {
		boolean mapFailureClassRes = false;
		boolean mapProblemCodeRes = false;
		boolean mapSignalInvRes = false;
		boolean mapLaborCodeRes = false;
		boolean mapContractorRes = false;
		boolean mapWOStatusRes = false;

		Connection srcConn = null;
		Connection destConn = null;

		try {
			srcConn = super.getConnectionSTG();
			destConn = super.getConnectionOPE();
			mapFailureClassRes = //mapFailureClass(srcConn, destConn);
			super.cloneTable(srcConn, destConn, UDBResultSetHolder.TYPE_FAILURECLASS, super._queryPrepStmtStr_UMH_FailureClass, super._clearPrepStmtStr_ITPT_FailureClass, super._insPrepStmtStr_ITPT_FailureClass, super.SQLSTMT_INSERT_ITPT_FAILURECLASS);
			if (!mapFailureClassRes)
				this.logMapError(super._tableName_UMH_FailureClass, super._tableName_ITPT_FailureClass, null);
		}
		catch (Exception ex) {
			this.logMapError(super._tableName_UMH_FailureClass, super._tableName_ITPT_FailureClass, ex);
		}
		finally {
			super.freeConnectionOPE(destConn);
			super.freeConnectionSTG(srcConn);
		}

		try {
			srcConn = super.getConnectionSTG();
			destConn = super.getConnectionOPE();
			mapProblemCodeRes = //mapProblemCode(srcConn, destConn);
			super.cloneTable(srcConn, destConn, UDBResultSetHolder.TYPE_PROBLEMCODE, super._queryPrepStmtStr_UMH_ProblemCode, super._clearPrepStmtStr_ITPT_ProblemCode, super._insPrepStmtStr_ITPT_ProblemCode, super.SQLSTMT_INSERT_ITPT_PROBLEMCODE);
			if (!mapProblemCodeRes)
				this.logMapError(super._tableName_UMH_ProblemCode, super._tableName_ITPT_ProblemCode, null);
		}
		catch (Exception ex1) {
			this.logMapError(super._tableName_UMH_ProblemCode, super._tableName_ITPT_ProblemCode, ex1);
		}
		finally {
			super.freeConnectionOPE(destConn);
			super.freeConnectionSTG(srcConn);
		}

		try {
			srcConn = super.getConnectionSTG();
			destConn = super.getConnectionOPE();
			mapSignalInvRes = //mapSignalInv(srcConn, destConn);
			super.cloneTable(srcConn, destConn, UDBResultSetHolder.TYPE_SIGNALINV, super._queryPrepStmtStr_UMH_SignalInv, super._clearPrepStmtStr_ITPT_SignalInv, super._insPrepStmtStr_ITPT_SignalInv, super.SQLSTMT_INSERT_ITPT_SIGNALINV);
			if (!mapSignalInvRes)
				this.logMapError(super._tableName_UMH_SignalInv, super._tableName_ITPT_SignalInv, null);
		}
		catch (Exception ex2) {
			this.logMapError(super._tableName_UMH_SignalInv, super._tableName_ITPT_SignalInv, ex2);
		}
		finally {
			super.freeConnectionOPE(destConn);
			super.freeConnectionSTG(srcConn);
		}

		try {
			srcConn = super.getConnectionSTG();
			destConn = super.getConnectionOPE();
			mapLaborCodeRes = //mapLaborCode(srcConn, destConn);
			super.cloneTable(srcConn, destConn, UDBResultSetHolder.TYPE_LABORCODE, super._queryPrepStmtStr_UMH_LaborCode, super._clearPrepStmtStr_ITPT_LaborCode, super._insPrepStmtStr_ITPT_LaborCode, super.SQLSTMT_INSERT_ITPT_LABORCODE);
			if (!mapLaborCodeRes)
				this.logMapError(super._tableName_UMH_LaborCode, super._tableName_ITPT_LaborCode, null);
		}
		catch (Exception ex3) {
			this.logMapError(super._tableName_UMH_LaborCode, super._tableName_ITPT_LaborCode, ex3);
		}
		finally {
			super.freeConnectionOPE(destConn);
			super.freeConnectionSTG(srcConn);
		}

		try {
			srcConn = super.getConnectionSTG();
			destConn = super.getConnectionOPE();
			mapContractorRes = //mapContractor(srcConn, destConn);
			super.cloneTable(srcConn, destConn, UDBResultSetHolder.TYPE_CONTRACTOR, super._queryPrepStmtStr_UMH_Contractor, super._clearPrepStmtStr_ITPT_Contractor, super._insPrepStmtStr_ITPT_Contractor, super.SQLSTMT_INSERT_ITPT_CONTRACTOR);
			if (!mapContractorRes)
				this.logMapError(super._tableName_UMH_Contractor, super._tableName_ITPT_Contractor, null);
		}
		catch (Exception ex4) {
			this.logMapError(super._tableName_UMH_Contractor, super._tableName_ITPT_Contractor, ex4);
		}
		finally {
			super.freeConnectionOPE(destConn);
			super.freeConnectionSTG(srcConn);
		}

		try {
			srcConn = super.getConnectionSTG();
			destConn = super.getConnectionOPE();
			mapWOStatusRes = //mapWOStatus(srcConn, destConn);
			super.cloneTable(srcConn, destConn, UDBResultSetHolder.TYPE_WOSTATUS, super._queryPrepStmtStr_UMH_WOStatus, super._clearPrepStmtStr_ITPT_WOStatus, super._insPrepStmtStr_ITPT_WOStatus, super.SQLSTMT_INSERT_ITPT_WO_STATUS);
			if (!mapWOStatusRes)
				this.logMapError(super._tableName_UMH_WOStatus, super._tableName_ITPT_WOStatus, null);
		}
		catch (Exception ex5) {
			this.logMapError(super._tableName_UMH_WOStatus, super._tableName_ITPT_WOStatus, ex5);
		}
		finally {
			super.freeConnectionOPE(destConn);
			super.freeConnectionSTG(srcConn);
		}

		return (mapFailureClassRes && mapProblemCodeRes && mapSignalInvRes && mapLaborCodeRes && mapContractorRes && mapWOStatusRes);
	}

	/**
	 * Log mapping error
	 * @param srcTableName Source table name
	 * @param destTableName Destination table name
	 * @param ex Exception encountered
	 */
	private void logMapError(String srcTableName, String destTableName, Exception ex) {
		super.logMapError(super._dbName_STG, super._schemaName_UMH, srcTableName, super._dbName_OPE, super._schemaName_ITPT, destTableName, ex);
	}
}