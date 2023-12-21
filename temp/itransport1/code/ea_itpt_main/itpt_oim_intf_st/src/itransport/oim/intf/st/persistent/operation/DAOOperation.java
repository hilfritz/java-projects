package itransport.oim.intf.st.persistent.operation;

import itransport.ST_VMS_Type;
import itransport.oim.intf.st.util.Constant;
import itransport.oim.intf.st.util.helper.EquipStatusHelper;
import itransport.utils.DB_Connection;
import itransportITPMS.AVMSMsgPageDataSeqHelper;
import itransportITPMS.EVMSMsgPageDataSeqHelper;
import itransportITPMS.TMDMsgPageDataSeqHelper;
import itransportITPMS.VMSMsgData;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: DAOOperation
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Huang Bo
 * @version 1.0
 */

public class DAOOperation {
	private static Logger log = Logger.getLogger(DAOOperation.class);

	public long getUpdatedDate() throws SQLException {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		long latestTime = 0L;
		try {
			conn = DB_Connection.getOperationConnection(false);
			ps = conn.prepareStatement(SQLHelper.getMAPPING_UPDATE_QUERY_SQL());
			rs = ps.executeQuery();
			if (rs.next()) {
				latestTime = rs.getTimestamp("UPDATE_DATE").getTime();
			}
		} catch (final Exception e) {
			log.debug("[DAOOperation] getUpdatedDate() failed.", e);
		} finally {
			DB_Connection.close(conn, ps, rs);
		}
		return latestTime;
	}

	public void listAllSTEqtMapping(final Map<String, Integer> map) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement ps = null;
		try {
			conn = DB_Connection.getOperationConnection(false);
			ps = conn.prepareStatement(SQLHelper.getST_EQT_MAPPING_QUERY_SQL());
			rs = ps.executeQuery();
			while (rs.next()) {
				map.put(rs.getString("EQUIP_ID"), new Integer(rs.getInt("LINK_ID")));
			}
		} catch (final Exception e) {
			log.debug("[DAOOperation] listAllSTEqtMapping() failed.", e);
		} finally {
			DB_Connection.close(conn, ps, rs);
		}
	}

	public Integer getExpressWayCode(final String roadName) throws SQLException {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			conn = DB_Connection.getOperationConnection(false);
			ps = conn.prepareStatement(SQLHelper.getEXP_CODE_QUERY_SQL(roadName));
			rs = ps.executeQuery();
			if (rs.next()) {
				return rs.getInt("EWAY_CODE");
			}
		} catch (final Exception e) {
			log.error("[DAOOperation] getExpressWayCode() failed, using default value", e);
		} finally {
			DB_Connection.close(conn, ps, rs);
		}
		return null;
	}

	public String getRoadName(final long exCode) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			conn = DB_Connection.getOperationConnection(false);
			ps = conn.prepareStatement(SQLHelper.getROAD_NAME_QUERY_SQL(exCode));
			rs = ps.executeQuery();
			if (rs.next()) {
				return rs.getString("EWAY_NAME");
			}
		} catch (final Exception e) {
			log.error("[DAOOperation] getRoadName() failed, using default value", e);
		} finally {
			DB_Connection.close(conn, ps, rs);
		}
		return null;
	}

	public int deleteVMSLibrary(final String eCode, final String catID, final String type) throws SQLException {
		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection(false);
			if (type.startsWith(Constant.PREFIX_AVMS)) {
				pstmt = conn.prepareStatement(SQLHelper.getVMS_Library_DELETE_SQL(ST_VMS_Type.ST_AVMS));

			} else if (type.startsWith(Constant.PREFIX_EVMS)) {
				pstmt = conn.prepareStatement(SQLHelper.getVMS_Library_DELETE_SQL(ST_VMS_Type.ST_EVMS));

			} else if (type.startsWith(Constant.PREFIX_TMD)) {
				pstmt = conn.prepareStatement(SQLHelper.getVMS_Library_DELETE_SQL(ST_VMS_Type.ST_TMD));

			}
			pstmt.setInt(1, Integer.parseInt(eCode));
			pstmt.setInt(2, Integer.parseInt(catID));

			final int result = pstmt.executeUpdate();
			DB_Connection.commit(conn);
			return result;
		} catch (final Exception ex) {
			DB_Connection.rollback(conn);
			log.debug("[DAOOperation] deleteVMSLibrary(VMSPageData) error", ex);
			return Constant.FAILURE;
		} finally {
			DB_Connection.close(conn, pstmt);
		}

	}

	public int insert(final VMSMsgData vmsData, int num) throws SQLException {
		PreparedStatement pstmt = null;
		Connection conn = null;
		if (vmsData == null) {
			log.info("[DAOOperation]insert(VMSMsgData) failed, VMSMsgData is null!");
			return Constant.FAILURE;
		}

		try {
			conn = DB_Connection.getOperationConnection(false);
			String[] data = null;
			if (vmsData.equipType.startsWith(Constant.PREFIX_AVMS)) {
				data = EquipStatusHelper.formatVMSMsgPageDataForGIS(AVMSMsgPageDataSeqHelper.extract(vmsData.pages));
				pstmt = conn.prepareStatement(SQLHelper.getVMS_Library_SQL(ST_VMS_Type.ST_AVMS));

			} else if (vmsData.equipType.startsWith(Constant.PREFIX_EVMS)) {
				data = EquipStatusHelper.formatVMSMsgPageDataForGIS(EVMSMsgPageDataSeqHelper.extract(vmsData.pages));
				pstmt = conn.prepareStatement(SQLHelper.getVMS_Library_SQL(ST_VMS_Type.ST_EVMS));

			} else if (vmsData.equipType.startsWith(Constant.PREFIX_TMD)) {
				data = EquipStatusHelper.formatVMSMsgPageDataForGIS(TMDMsgPageDataSeqHelper.extract(vmsData.pages));
				pstmt = conn.prepareStatement(SQLHelper.getVMS_Library_SQL(ST_VMS_Type.ST_TMD));
			}
			final boolean res = prepare(vmsData.categoryID, vmsData.expresswayCode, vmsData.inhibition, data, num,
					pstmt);

			if (res == false) {
				DB_Connection.rollback(conn);
				return Constant.FAILURE;
			}

			final int result = pstmt.executeUpdate();
			DB_Connection.commit(conn);
			return result;
		} catch (final Exception ex) {
			DB_Connection.rollback(conn);
			log.debug("[DAOOperation]insert(VMSPageData) error", ex);
			return Constant.FAILURE;
		} finally {
			DB_Connection.close(conn, pstmt);
		}

	}

	public void insert_VMS_Library(final List<VMSMsgData> list) throws SQLException {
		int num = 1;
		for (VMSMsgData data : list) {
			insert(data, num);
			num++;
		}
	}

	private boolean prepare(final String cateID, final String eCode, final boolean inhi, final String[] pages,
			final int num, final PreparedStatement ps) throws SQLException {
		try {
			ps.setInt(1, num);
			ps.setInt(2, Integer.parseInt(eCode));
			ps.setInt(3, Integer.parseInt(cateID));
			if (inhi) {
				ps.setInt(4, 1);
			} else {
				ps.setInt(4, 0);
			}
			ps.setString(5, pages[0]);
			ps.setString(6, pages[1]);
			ps.setString(7, pages[2]);
		} catch (final NumberFormatException e) {
			log.debug("[DAOOperation] prepare(VMS) error!", e);
			return false;
		}
		return true;
	}

}