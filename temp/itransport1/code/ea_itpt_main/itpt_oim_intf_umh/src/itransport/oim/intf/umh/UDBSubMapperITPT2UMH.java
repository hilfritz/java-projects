package itransport.oim.intf.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;

/**
 * <p>Title: UMH Interface</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1.1
 */

public class UDBSubMapperITPT2UMH extends UDBSubMapper {
	private final static SimpleDateFormat _formatter = new SimpleDateFormat("yyyyMMddHHmmss");

	protected static ULogger _log = ULogger.getLogger(UDBSubMapperITPT2UMH.class);

	public UDBSubMapperITPT2UMH() {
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
		case SQLSTMT_INSERT_UMH_LINENUM: {
			SiteInventoryHolder srcHolder = (SiteInventoryHolder) obj;
			String[] params = {String.valueOf(srcHolder.siteID), srcHolder.teleLineNo};
			this.logSQLStmt(super.expandInsertSQLStmtStr(prepStmtStr, params));
			prepStmt.setString(1, String.valueOf(srcHolder.siteID));
			prepStmt.setString(2, srcHolder.teleLineNo);
			break;
		}
		case SQLSTMT_INSERT_UMH_REGCOMPNUM: {
			RegionHolder srcHolder = (RegionHolder) obj;
			String[] params = {String.valueOf(srcHolder.siteID), srcHolder.regionName};
			this.logSQLStmt(super.expandInsertSQLStmtStr(prepStmtStr, params));
			prepStmt.setString(1, String.valueOf(srcHolder.siteID));
			prepStmt.setString(2, srcHolder.regionName);
			break;
		}
		case SQLSTMT_INSERT_UMH_LOCNAME: {
			SiteStConfigHolder srcHolder = (SiteStConfigHolder) obj;
			String[] params = {String.valueOf(srcHolder.siteID), srcHolder.streetName};
			this.logSQLStmt(super.expandInsertSQLStmtStr(prepStmtStr, params));
			prepStmt.setString(1, String.valueOf(srcHolder.siteID));
			prepStmt.setString(2, srcHolder.streetName);
			break;
		}
		case SQLSTMT_INSERT_UMH_CTRLBOXNUM: {
			SiteInventoryHolder srcHolder = (SiteInventoryHolder) obj;
			String[] params = {String.valueOf(srcHolder.siteID), srcHolder.ctrlBoxNo};
			this.logSQLStmt(super.expandInsertSQLStmtStr(prepStmtStr, params));
			prepStmt.setString(1, String.valueOf(srcHolder.siteID));
			prepStmt.setString(2, srcHolder.ctrlBoxNo);
			break;
		}
		case SQLSTMT_INSERT_UMH_LEASELINE_LASTUPDTIME: {
			LeaseLineLastUpdateTimeHolder srcHolder = (LeaseLineLastUpdateTimeHolder) obj;
			String[] params = {srcHolder.timestamp};
			this.logSQLStmt(super.expandInsertSQLStmtStr(prepStmtStr, params));
			prepStmt.setString(1, srcHolder.timestamp);
			break;
		}
		case SQLSTMT_UPDATE_UMH_LEASELINE_LASTUPDTIME: {
			LeaseLineLastUpdateTimeHolder srcHolder = (LeaseLineLastUpdateTimeHolder) obj;
			String[] params = {srcHolder.timestamp};
			this.logSQLStmt(super.expandUpdateSQLStmtStr(prepStmtStr, params));
			prepStmt.setString(1, srcHolder.timestamp);
			break;
		}
		default: break;
		}
		return prepStmt;
	}

	protected static String getTimestamp() {
		return _formatter.format(new Date());
	}

	@Override
	public boolean mapStaticData() {
		boolean res = false;
		final String mapMsg = "Map " + super._dbName_OPE + " to " + super._dbName_STG;

		Connection srcConn = null;
		Connection destConn = null;
		try {
			srcConn = super.getConnectionOPE();
			destConn = super.getConnectionSTG();

			super.beginTransaction(srcConn);
			super.beginTransaction(destConn);

			// query source tables
			UDBResultSetHolder rsHolder_SiteInv = super.execPrepStmtQueryByObj(super.SQLSTMT_QUERY, srcConn, super._queryPrepStmtStr_ITPT_SiteInv, null, true);
			UDBResultSetHolder rsHolder_Region = super.execPrepStmtQueryByObj(super.SQLSTMT_QUERY, srcConn, super._queryPrepStmtStr_ITPT_Region, null, true);
			UDBResultSetHolder rsHolder_SiteStConfig = super.execPrepStmtQueryByObj(super.SQLSTMT_QUERY, srcConn, super._queryPrepStmtStr_ITPT_SiteStConfig, null, true);

			// extract and store query results in holders
			Vector siteInventoryHolders = super.extractSiteInventoryData(rsHolder_SiteInv);
			Vector regionHolders = super.extractRegionData(rsHolder_Region);
			Vector siteStConfigHolders = super.extractSiteStConfigData(rsHolder_SiteStConfig);

			// clear destination tables
			int rowsDel_LineNum = super.execPrepStmtUpdateByObj(super.SQLSTMT_DELETE, destConn, super._clearPrepStmtStr_UMH_LineNum, null);
			int rowsDel_RegCompNum = super.execPrepStmtUpdateByObj(super.SQLSTMT_DELETE, destConn, super._clearPrepStmtStr_UMH_RegCompNum, null);
			int rowsDel_LocName = super.execPrepStmtUpdateByObj(super.SQLSTMT_DELETE, destConn, super._clearPrepStmtStr_UMH_LocName, null);
			int rowsDel_CtrlBoxNum = super.execPrepStmtUpdateByObj(super.SQLSTMT_DELETE, destConn, super._clearPrepStmtStr_UMH_CtrlBoxNum, null);

			// insert data into destination tables
			int[] rowsIns_LineNum = super.execPrepStmtUpdateByVector(super.SQLSTMT_INSERT_UMH_LINENUM, destConn, super._insPrepStmtStr_UMH_LineNum, siteInventoryHolders);
			int[] rowsIns_RegCompNum = super.execPrepStmtUpdateByVector(super.SQLSTMT_INSERT_UMH_REGCOMPNUM, destConn, super._insPrepStmtStr_UMH_RegCompNum, regionHolders);
			int[] rowsIns_LocName = super.execPrepStmtUpdateByVector(super.SQLSTMT_INSERT_UMH_LOCNAME, destConn, super._insPrepStmtStr_UMH_LocName, siteStConfigHolders);
			int[] rowsIns_CtrlBoxNum = super.execPrepStmtUpdateByVector(super.SQLSTMT_INSERT_UMH_CTRLBOXNUM, destConn, super._insPrepStmtStr_UMH_CtrlBoxNum, siteInventoryHolders);

			// update/insert timestamp
			UDBResultSetHolder rsHolder_LeaseLineLastUpdTime = super.execPrepStmtQueryByObj(super.SQLSTMT_QUERY, destConn, super._queryPrepStmtStr_UMH_LeaseLine_LastUpdTime, null, false);
			int rowsUpd_LeaseLineLastUpdTime = 0;
			int rowsIns_LeaseLineLastUpdTime = 0;
			LeaseLineLastUpdateTimeHolder leaseLineLastUpdTimeHolder = new LeaseLineLastUpdateTimeHolder(getTimestamp());
			if (rsHolder_LeaseLineLastUpdTime.getRowCount() > 0)
				rowsUpd_LeaseLineLastUpdTime = super.execPrepStmtUpdateByObj(super.SQLSTMT_UPDATE_UMH_LEASELINE_LASTUPDTIME, destConn, super._updPrepStmtStr_UMH_LeaseLine_LastUpdTime, leaseLineLastUpdTimeHolder);
			else
				rowsIns_LeaseLineLastUpdTime = super.execPrepStmtUpdateByObj(super.SQLSTMT_INSERT_UMH_LEASELINE_LASTUPDTIME, destConn, super._insPrepStmtStr_UMH_LeaseLine_LastUpdTime, leaseLineLastUpdTimeHolder);

			super.endTransaction(srcConn);
			super.endTransaction(destConn);

			res = true;
		}
		catch (SQLException ex) {
			_log.warn( ex.toString(), mapMsg + " failed.", 0);
			_log.exception(ex);
			try {
				super.rollback(destConn);
			}
			catch (SQLException ex1) {
				_log.warn( ex1.toString(), mapMsg + " rollback failed.", 0);
				_log.exception(ex1);
			}
		}
		finally {
			super.freeConnectionSTG(destConn);
			super.freeConnectionOPE(srcConn);
		}
	return res;
	}
}