package itransport.oim.intf.st.persistent.history;

import itransport.oim.intf.st.buffer.STEquipMappingManager;
import itransport.oim.intf.st.util.Constant;
import itransport.oim.intf.st.util.Constant.Tunnel;
import itransport.oim.intf.st.util.helper.EquipStatusHelper;
import itransport.utils.DB_Connection;
import itransportITPMS.EquipStatusData;
import itransportITPMS.PlantReadingData;
import itransportITPMS.TrafficMeasureData;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;

import javax.management.InvalidAttributeValueException;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title:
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

public class DAOHistory {
	private static Logger log = Logger.getLogger(DAOHistory.class);

	public void insert(final TrafficMeasureData[] list, final int interval) throws SQLException {
		PreparedStatement ps = null;
		Connection conn = null;

		try {
			conn = DB_Connection.getHistoryConnection(false);

			final String sql = SQLHelper.getTRAFFIC_MEASURE_SQL();
			ps = conn.prepareStatement(sql);
			for (TrafficMeasureData tData : list) {
				// 1429_DEC_05: check whether the link id is in the buffer or not, if it not found ignore it
				if (STEquipMappingManager.getInstance().checkLinkID(tData.equipID)) { // end
					final int linkid = STEquipMappingManager.getInstance().getLinkID(tData.equipID);

					ps.setInt(1, linkid);
					ps.setTimestamp(2, new Timestamp(tData.detTime));
					ps.setShort(3, tData.laneID);
					ps.setShort(4, tData.averageSpeed);
					ps.setShort(5, tData.totalVolume);
					ps.setShort(6, tData.averageOccupancy);
					ps.setShort(7, tData.averageHeadway);
					ps.setShort(8, tData.class1Volume);
					ps.setShort(9, tData.class2Volume);
					ps.setShort(10, tData.class3Volume);
					ps.setShort(11, tData.class4Volume);
					ps.setShort(12, tData.class5Volume);
					ps.setInt(13, interval);

					ps.addBatch();
				} else {
					log.error("[DAOHistory] insert_Traffic_Measure() (" + tData.equipID
							+ ") Not found in the EquipMapping Buffer!");
				}
			}
			ps.executeBatch();
			conn.commit();
			log.info("[DAOHistory]insert_Traffic_Measure() done! " + list.length + " measures processed");
		} catch (final Exception ex) {
			log.debug("[DAOHistory]insert_Traffic_Measure() Error", ex);
			try {
				conn.rollback();
			} catch (final Exception e) {
				log.debug("[DAOHistory]insert_Traffic_Measure() Rollback Error", e);
			}
			throw new SQLException(ex.getMessage(), ex);
		} finally {
			DB_Connection.close(conn, ps);
		}
	}

	public void insert(final PlantReadingData reading) throws SQLException {
		PreparedStatement pstmt = null;
		Connection conn = null;

		if (reading.readingValue == null) {
			log.info("[DAOHistory]insert(PlantReadingData) Failed, value is null!");
			return;
		}
		try {
			// conn = this.getConnection(false);
			conn = DB_Connection.getHistoryConnection(false);

			final String sql = SQLHelper.getPLANT_READING_SQL();
			pstmt = conn.prepareStatement(sql);

			this.prepare(reading, pstmt);
			final int result = pstmt.executeUpdate();

			if (result == 0) {
				log.warn("[DAOHistory]insert(PlantReadingData) No Rows affected!");
			} else {
				log.info("[DAOHistory]insert(PlantReadingData) done!");
			}

			conn.commit();
		} catch (final Exception ex) {
			log.debug("[DAOHistory]insert(PlantReadingData) Error", ex);
			try {
				conn.rollback();
			} catch (final Exception e) {
				log.debug("[DAOHistory]insert(PlantReadingData) Rollback Error", e);
			}
			throw new SQLException(ex.getMessage());
		} finally {
			DB_Connection.close(conn, pstmt);
		}

	}

	public void insert(final PlantReadingData[] list) throws SQLException {
		PreparedStatement pstmt = null;
		Connection conn = null;

		try {
			// conn = this.getConnection(false);
			conn = DB_Connection.getHistoryConnection(false);

			final String sql = SQLHelper.getPLANT_READING_SQL();
			pstmt = conn.prepareStatement(sql);

			for (int i = 0; i < list.length; i++) {
				this.prepare(list[i], pstmt);
				pstmt.addBatch();
			}
			pstmt.executeBatch();
			conn.commit();

			log.info("[DAOHistory]insert(PlantReadingData[]) done! " + list.length + " readings processed)");

		} catch (final Exception ex) {
			log.debug("[DAOHistory]insert(PlantReadingData[]) Error", ex);
			try {
				conn.rollback();
			} catch (final Exception e) {
				log.debug("[DAOHistory]insert(PlantReadingData[]) Rollback Error", e);
			}
			throw new SQLException(ex.getMessage());
		} finally {
			DB_Connection.close(conn, pstmt);
		}

	}

	public void insert(final EquipStatusData[] list) throws SQLException {
		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			// conn = this.getConnection(false);
			conn = DB_Connection.getHistoryConnection(false);

			final String sql = SQLHelper.getEQUIP_STATUS_SQL();
			pstmt = conn.prepareStatement(sql);

			for (int i = 0; i < list.length; i++) {
				final String value = EquipStatusHelper.formatEquipValueHIS(list[i]);
				if (value != null) {
					pstmt.setString(1, list[i].equipID);
					pstmt.setTimestamp(2, new Timestamp(System.currentTimeMillis()));
					pstmt.setString(3, list[i].statusCode);
					pstmt.setString(4, value);
					pstmt.setString(5, Constant.getTunnelID(list[i].equipID));

					pstmt.addBatch();
				}
			}
			pstmt.executeBatch();

			log.info("[DAOHistory]insert(EquipStatusData[]) done!" + list.length + " status processed)");
			conn.commit();
		} catch (final Exception ex) {
			log.debug("[DAOHistory]insert(EquipStatusData[]) Error", ex);
			try {
				conn.rollback();
			} catch (final Exception e) {
				log.debug("[DAOHistory]insert(EquipStatusData[]) Rollback Error", e);
			}
			throw new SQLException(ex.getMessage());
		} finally {
			DB_Connection.close(conn, pstmt);
		}

	}

	/**
	 * To update history database
	 * 
	 * @param eData
	 * @return
	 * @throws SQLException
	 */

	public void insert(final EquipStatusData eData) throws SQLException {
		PreparedStatement pstmt = null;
		Connection conn = null;
		if (eData.statusValue == null) {
			log.info("[DAOHistory]insert(EquipStatusData eData) failed,statusValue is null!");
			return;
		}

		try {
			// conn = this.getConnection(false);
			conn = DB_Connection.getHistoryConnection(false);

			final String sql = SQLHelper.getEQUIP_STATUS_SQL();
			pstmt = conn.prepareStatement(sql);

			this.prepare(eData, pstmt);
			final int result = pstmt.executeUpdate();

			if (result == 0) {
				log.warn("[DAOHistory]insert(EquipStatusData) No Rows affected!");
			} else {
				log.info("[DAOHistory]insert(EquipStatusData) done!");
			}

			// DBUtil.commit(conn);
			conn.commit();
		} catch (final Exception ex) {
			log.debug("[DAOHistory]insert(EquipStatusData) Error", ex);
			try {
				conn.rollback();
			} catch (final Exception e) {
				log.debug("[DAOHistory]insert(EquipStatusData) Rollback Error", e);
			}
			throw new SQLException(ex.getMessage());
		} finally {
			DB_Connection.close(conn, pstmt);
		}
	}

	public long getUpdatedDate(final int action, Tunnel tunnel, Date date) throws SQLException {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		final long latestTime = 0L;
		try {
			// conn = this.getConnection(false);
			conn = DB_Connection.getHistoryConnection(false);

			switch (action) {
			case Constant.PAST_TRAFFIC_MEASURE:
				final String sql_tm = SQLHelper.getUPDATE_TIME_QUERY_SQL(Constant.PAST_TRAFFIC_MEASURE);
				ps = conn.prepareStatement(sql_tm);
				break;
			case Constant.PAST_EQUIP_STATUS:
				final String sql_es = SQLHelper.getUPDATE_TIME_QUERY_SQL(Constant.PAST_EQUIP_STATUS);
				ps = conn.prepareStatement(sql_es);
				break;
			case Constant.PAST_PLANT_READING:
				final String sql_pr = SQLHelper.getUPDATE_TIME_QUERY_SQL(Constant.PAST_PLANT_READING);
				ps = conn.prepareStatement(sql_pr);
				break;
			default:
				break;
			}

			ps.setTimestamp(1, new java.sql.Timestamp(date.getTime()));
			if (tunnel != null) {
				ps.setString(2, tunnel.getID());
			}
			rs = ps.executeQuery();
			if (rs.next()) {
				final java.sql.Timestamp dt = rs.getTimestamp(1);
				if (dt != null) {
					return dt.getTime();
				}
			}
			conn.commit();
		} finally {
			DB_Connection.close(conn, ps, rs);
		}
		return latestTime;
	}

	private void prepare(final EquipStatusData eData, final PreparedStatement ps) throws SQLException,
			InvalidAttributeValueException {
		final String value = EquipStatusHelper.formatEquipValueHIS(eData);
		if (value == null) {

		}
		final Timestamp det = new Timestamp(System.currentTimeMillis());
		ps.setString(1, eData.equipID);
		ps.setTimestamp(2, det);
		ps.setString(3, eData.statusCode);
		ps.setString(4, value);
		ps.setString(5, Constant.getTunnelID(eData.equipID));
	}

	private void prepare(final PlantReadingData reading, final PreparedStatement pstmt) throws SQLException,
			InvalidAttributeValueException {
		pstmt.setString(1, reading.equipID);
		pstmt.setTimestamp(2, new Timestamp(reading.detTime));
		pstmt.setString(3, reading.readingCode);
		pstmt.setString(4, reading.readingValue.toString());
		pstmt.setString(5, Constant.getTunnelID(reading.equipID));
	}

}