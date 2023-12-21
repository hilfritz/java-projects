package itransport.oim.intf.emas2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.EMASLaneTrafficMeasure;
import itransport.EMASLaneTrafficMeasureSeqHolder;
import itransport.EMASTrafficMeasure;
import itransport.EMASTrafficMeasureSeqHolder;
import itransport.PMCS;
import itransport.PMCSSeqHolder;
import itransport.SatusChange;
import itransport.SatusChangeSeqHolder;
import itransport.Tech_Alarm_EMAS;
import itransport.Tech_Alarm_EMAS_SeqHolder;
import itransport.Traffic_Alert_EMAS;
import itransport.Traffic_Alert_EMAS_SeqHolder;

public class TrafficMeasure {
	private static Logger log = Logger.getLogger(TrafficMeasure.class);

	public static int getPastTrafficMeasures(Date sDate, Date eDate, EMASTrafficMeasureSeqHolder trafficMeasureResult) {
		log.info("getPastTrafficMeasures Start, sDate=" + sDate + ", eDate=" + eDate);
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		trafficMeasureResult.value = new EMASTrafficMeasure[0];
		final String sql = "SELECT FELS_CODE || EQT_CODE || '_' || EQI_CODE, MEAS_DATE, "
				+ "NVL(MEAS_FLOW,-1), NVL(MEAS_OCCRATE,-1), NVL(MEAS_SPEED,-1), NVL(MEAS_HEAD,-1), "
				+ "NVL(MEAS_DELAY,-1), NVL(MEAS_VLENGTH,-1), "
				+ "NVL(MEAS_FLOW1,-1), NVL(MEAS_FLOW2,-1), NVL(MEAS_FLOW3,-1), NVL(MEAS_FLOW4,-1), NVL(MEAS_FLOW5,-1) "
				+ "FROM MEASURES WHERE MEAS_DATE BETWEEN ? AND ? AND MEAS_PERIOD = 5 " + "ORDER BY MEAS_DATE DESC";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setTimestamp(1, new Timestamp(sDate.getTime()));
			pstmt.setTimestamp(2, new Timestamp(eDate.getTime()));
			rs = pstmt.executeQuery();
			List<EMASTrafficMeasure> r = new LinkedList<EMASTrafficMeasure>();
			while (rs.next()) {
				EMASTrafficMeasure item = new EMASTrafficMeasure();
				item.LinkId = 0;
				item.countingStation = rs.getString(1);
				item.dateTime = DB_Connection.processDate(rs.getTimestamp(2));
				item.FlowForAllVehicles = rs.getShort(3);
				item.AverageOccupancyRate = rs.getShort(4);
				item.AverageSpeed = rs.getShort(5);
				item.AverageHeadway = rs.getShort(6);
				item.AverageDelay = rs.getShort(7);
				item.AverageVehicleLength = rs.getShort(8);
				item.FlowOfClass1Vehicle = rs.getShort(9);
				item.FlowOfClass2Vehicle = rs.getShort(10);
				item.FlowOfClass3Vehicle = rs.getShort(11);
				item.FlowOfClass4Vehicle = rs.getShort(12);
				item.FlowOfClass5Vehicle = rs.getShort(13);
				r.add(item);
			}
			trafficMeasureResult.value = r.toArray(new EMASTrafficMeasure[r.size()]);
			log.info("getPastTrafficMeasures End, result.value.length=" + trafficMeasureResult.value.length);
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("getPastTrafficMeasures Failed", e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(rs);
			DB_Connection.close(conn);
		}
	}

	public static int getPastLaneTrafficMeasures(Date sDate, Date eDate, boolean is5Min,
			EMASLaneTrafficMeasureSeqHolder trafficMeasureResult) {
		log.info("getPastLaneTrafficMeasures Start, sDate=" + sDate + ", eDate=" + eDate + ", is5Min=" + is5Min);
		int measPeriod = is5Min ? 5 : 1;
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		trafficMeasureResult.value = new EMASLaneTrafficMeasure[0];
		final String sql = "SELECT FELS_CODE || EQT_CODE || '_' || EQI_CODE, MEAS_DATE, "
				+ "NVL(LANE_NO, -1), NVL(MEAS_FLOW,-1), NVL(MEAS_OCCRATE,-1), NVL(MEAS_SPEED,-1), "
				+ "NVL(MEAS_HEAD,-1), NVL(MEAS_DELAY,-1), NVL(MEAS_VLENGTH,-1), "
				+ "NVL(MEAS_FLOW1,-1), NVL(MEAS_FLOW2,-1), NVL(MEAS_FLOW3,-1), NVL(MEAS_FLOW4,-1), NVL(MEAS_FLOW5,-1) "
				+ "FROM LANEMEASURES WHERE MEAS_DATE BETWEEN ? AND ? AND MEAS_PERIOD = ? ORDER BY MEAS_DATE DESC";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setTimestamp(1, new Timestamp(sDate.getTime()));
			pstmt.setTimestamp(2, new Timestamp(eDate.getTime()));
			pstmt.setInt(3, measPeriod);
			rs = pstmt.executeQuery();
			List<EMASLaneTrafficMeasure> r = new LinkedList<EMASLaneTrafficMeasure>();
			while (rs.next()) {
				EMASLaneTrafficMeasure item = new EMASLaneTrafficMeasure();
				item.LinkId = 0;
				item.countingStation = rs.getString(1);
				item.dateTime = DB_Connection.processDate(rs.getTimestamp(2));
				item.laneID = rs.getShort(3);
				item.FlowForAllVehicles = rs.getShort(4);
				item.AverageOccupancyRate = rs.getShort(5);
				item.AverageSpeed = rs.getShort(6);
				item.AverageHeadway = rs.getShort(7);
				item.AverageDelay = rs.getShort(8);
				item.AverageVehicleLength = rs.getShort(9);
				item.FlowOfClass1Vehicle = rs.getShort(10);
				item.FlowOfClass2Vehicle = rs.getShort(11);
				item.FlowOfClass3Vehicle = rs.getShort(12);
				item.FlowOfClass4Vehicle = rs.getShort(13);
				item.FlowOfClass5Vehicle = rs.getShort(14);
				r.add(item);
			}
			trafficMeasureResult.value = r.toArray(new EMASLaneTrafficMeasure[r.size()]);
			log.info("getPastLaneTrafficMeasures End, result.value.length=" + trafficMeasureResult.value.length);
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("getPastLaneTrafficMeasures Failed", e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(rs);
			DB_Connection.close(conn);
		}
	}

	public static int getPastPMCSMeasures(Date sDate, Date eDate, PMCSSeqHolder PMCS_result) {
		log.info("getPastPMCSMeasures Start, sDate=" + sDate + ", eDate=" + eDate);
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		PMCS_result.value = new PMCS[0];
		final String sql = "SELECT FELS_CODE || EQT_CODE || '_' || EQI_CODE, MEAS_DATE, "
				+ "MEAS_TYPE, MEAS_VALUE FROM PMCS_MEASURES "
				+ "WHERE MEAS_DATE BETWEEN ? AND ? ORDER BY MEAS_DATE DESC";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setTimestamp(1, new Timestamp(sDate.getTime()));
			pstmt.setTimestamp(2, new Timestamp(eDate.getTime()));
			rs = pstmt.executeQuery();
			List<PMCS> r = new LinkedList<PMCS>();
			while (rs.next()) {
				PMCS item = new PMCS();
				item.equipmentId = rs.getString(1);
				item.PMCSDT = DB_Connection.processDate(rs.getTimestamp(2));
				item.PMCSType = rs.getShort(3);
				item.PMCSValue = rs.getFloat(4);
				r.add(item);
			}
			PMCS_result.value = r.toArray(new PMCS[r.size()]);
			log.info("getPastPMCSMeasures End, result.value.length=" + PMCS_result.value.length);
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("getPastPMCSMeasures Failed", e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(rs);
			DB_Connection.close(conn);
		}
	}

	public static int getPastTrafficAlerts(Date sDate, Date eDate, Traffic_Alert_EMAS_SeqHolder alerts) {
		log.info("getPastTrafficAlerts Start, sDate=" + sDate + ", eDate=" + eDate);
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		alerts.value = new Traffic_Alert_EMAS[0];
		final String sql = "SELECT FELS_CODE || EQT_CODE || '_' || EQI_CODE, AT_CODE, JALE_TDATE, "
				+ "JALE_ADATE, NVL(JALE_LAB, CHR(0)) FROM JALE "
				+ "WHERE JALE_TDATE BETWEEN ? AND ? ORDER BY JALE_TDATE DESC";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setTimestamp(1, new Timestamp(sDate.getTime()));
			pstmt.setTimestamp(2, new Timestamp(eDate.getTime()));
			rs = pstmt.executeQuery();
			List<Traffic_Alert_EMAS> r = new LinkedList<Traffic_Alert_EMAS>();
			while (rs.next()) {
				Traffic_Alert_EMAS item = new Traffic_Alert_EMAS();
				item.equipmentId = rs.getString(1);
				item.alertCode = rs.getString(2);
				item.detectDate = DB_Connection.processDate(rs.getTimestamp(3));
				item.ackDate = DB_Connection.processDate(rs.getTimestamp(4));
				item.alertDescription = rs.getString(5);
				r.add(item);
			}
			alerts.value = r.toArray(new Traffic_Alert_EMAS[r.size()]);
			log.info("getPastTrafficAlerts End, result.value.length=" + alerts.value.length);
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("getPastTrafficAlerts Failed", e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(rs);
			DB_Connection.close(conn);
		}
	}

	public static int getPastTechnicalAlarms(Date sDate, Date eDate, Tech_Alarm_EMAS_SeqHolder alarms) {
		log.info("getPastTechnicalAlarms Start, sDate=" + sDate + ", eDate=" + eDate);
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		alarms.value = new Tech_Alarm_EMAS[0];
		final String sql = "SELECT FELS_CODE || EQT_CODE || '_' || EQI_CODE, AT_CODE, JALA_TDATE, "
				+ "JALA_ADATE, JALA_DISDATE, NVL(JALA_LAB, CHR(0)) FROM JALA "
				+ "WHERE JALA_TDATE BETWEEN ? AND ? ORDER BY JALA_TDATE DESC";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setTimestamp(1, new Timestamp(sDate.getTime()));
			pstmt.setTimestamp(2, new Timestamp(eDate.getTime()));
			rs = pstmt.executeQuery();
			List<Tech_Alarm_EMAS> r = new LinkedList<Tech_Alarm_EMAS>();
			while (rs.next()) {
				Tech_Alarm_EMAS item = new Tech_Alarm_EMAS();
				item.equipmentId = rs.getString(1);
				item.alarmCode = rs.getString(2);
				item.detectDate = DB_Connection.processDate(rs.getTimestamp(3));
				item.ackDate = DB_Connection.processDate(rs.getTimestamp(4));
				item.clearDate = DB_Connection.processDate(rs.getTimestamp(5));
				item.freeText = rs.getString(6);

				// Set UMH fields
				item.alarm_id = "";
				item.userId = "";
				item.zoneId = 0;
				item.status = "";
				item.desc = "";
				item.UMH_send_flag = "";
				item.report_time = 0;
				item.work_order_priority = 0;
				item.reported_failure_class = "";
				item.remarks = "";
				item.reported_by = "";
				item.caller_name = "";
				item.caller_contact_no = "";
				item.caller_time = 0;
				item.cso_name = "";
				item.dup = false;

				r.add(item);
			}
			alarms.value = r.toArray(new Tech_Alarm_EMAS[r.size()]);
			log.info("getPastTechnicalAlarms End, result.value.length=" + alarms.value.length);
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("getPastTechnicalAlarms Failed", e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(rs);
			DB_Connection.close(conn);
		}
	}

	public static int getCurrentAlerts(Traffic_Alert_EMAS_SeqHolder alerts) {
		log.info("getCurrentAlerts Start");
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		alerts.value = new Traffic_Alert_EMAS[0];
		final String sql = "SELECT FELS_CODE || EQT_CODE || '_' || EQI_CODE, AT_CODE, LALE_DATE, "
				+ "NVL(LALE_LAB, CHR(0)) FROM LALE ORDER BY LALE_DATE DESC";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			List<Traffic_Alert_EMAS> r = new LinkedList<Traffic_Alert_EMAS>();
			while (rs.next()) {
				Traffic_Alert_EMAS item = new Traffic_Alert_EMAS();
				item.equipmentId = rs.getString(1);
				item.alertCode = rs.getString(2);
				item.detectDate = DB_Connection.processDate2(rs.getTimestamp(3));
				item.ackDate = 0; // No Ack date in next
				item.alertDescription = rs.getString(4);
				r.add(item);
			}
			alerts.value = r.toArray(new Traffic_Alert_EMAS[r.size()]);
			log.info("getCurrentAlerts End, result.value.length=" + alerts.value.length);
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("getCurrentAlerts Failed", e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(rs);
			DB_Connection.close(conn);
		}
	}

	public static int getCurrentAlarms(Tech_Alarm_EMAS_SeqHolder alarms) {
		log.info("getCurrentAlarms Start");
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		alarms.value = new Tech_Alarm_EMAS[0];
		final String sql = "SELECT FELS_CODE || EQT_CODE || '_' || EQI_CODE, AT_CODE, LALA_DATE, "
				+ "LALA_ACKDATE, LALA_DISDATE, NVL(LALA_LAB, CHR(0)) FROM LALA ORDER BY LALA_DATE DESC";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			List<Tech_Alarm_EMAS> r = new LinkedList<Tech_Alarm_EMAS>();
			while (rs.next()) {
				Tech_Alarm_EMAS item = new Tech_Alarm_EMAS();
				item.equipmentId = rs.getString(1);
				item.alarmCode = rs.getString(2);
				item.detectDate = DB_Connection.processDate(rs.getTimestamp(3));
				item.ackDate = DB_Connection.processDate(rs.getTimestamp(4));
				item.clearDate = DB_Connection.processDate(rs.getTimestamp(5));
				item.freeText = rs.getString(6);

				// Set UMH fields
				item.alarm_id = "";
				item.userId = "";
				item.zoneId = 0;
				item.status = "";
				item.desc = "";
				item.UMH_send_flag = "";
				item.report_time = 0;
				item.work_order_priority = 0;
				item.reported_failure_class = "";
				item.remarks = "";
				item.reported_by = "";
				item.caller_name = "";
				item.caller_contact_no = "";
				item.caller_time = 0;
				item.cso_name = "";
				item.dup = false;

				r.add(item);
			}
			alarms.value = r.toArray(new Tech_Alarm_EMAS[r.size()]);
			log.info("getCurrentAlarms End, result.value.length=" + alarms.value.length);
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("getCurrentAlarms Failed", e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(rs);
			DB_Connection.close(conn);
		}
	}

	public static int getPastStatusChanges(Date sDate, Date eDate, SatusChangeSeqHolder status_result) {
		log.info("getPastStatusChanges Start, sDate=" + sDate + ", eDate=" + eDate);
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		status_result.value = new SatusChange[0];
		final String sql = "SELECT FELS_CODE || EQT_CODE || '_' || EQI_CODE, AT_CODE, LEVT_DATE, "
				+ "NVL(LEVT_LAB, CHR(0)) FROM LEVT WHERE LEVT_DATE BETWEEN ? AND ? UNION "
				+ "SELECT FELS_CODE || EQT_CODE || '_' || EQI_CODE, AT_CODE, JEVT_DATE, "
				+ "NVL(JEVT_DESC, CHR(0)) FROM JEVT WHERE JEVT_DATE BETWEEN ? AND ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setTimestamp(1, new Timestamp(sDate.getTime()));
			pstmt.setTimestamp(2, new Timestamp(eDate.getTime()));
			pstmt.setTimestamp(3, new Timestamp(sDate.getTime()));
			pstmt.setTimestamp(4, new Timestamp(eDate.getTime()));
			rs = pstmt.executeQuery();
			List<SatusChange> r = new LinkedList<SatusChange>();
			while (rs.next()) {
				SatusChange item = new SatusChange();
				item.equipmentId = rs.getString(1);
				item.Attr = rs.getString(2);
				item.ChangeDT = DB_Connection.processDate(rs.getTimestamp(3));
				item.Description = rs.getString(4);
				r.add(item);
			}
			status_result.value = r.toArray(new SatusChange[r.size()]);
			log.info("getPastStatusChanges End, result.value.length=" + status_result.value.length);
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("getPastStatusChanges Failed", e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(rs);
			DB_Connection.close(conn);
		}
	}
}
