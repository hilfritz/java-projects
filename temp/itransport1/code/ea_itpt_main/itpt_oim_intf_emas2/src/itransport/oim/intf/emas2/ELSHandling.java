package itransport.oim.intf.emas2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.T_ELS;
import itransport.T_ELSHolder;
import itransport.T_ELS_Accident;
import itransport.T_ELS_AccidentHelper;
import itransport.T_ELS_Diversion;
import itransport.T_ELS_DiversionHelper;
import itransport.T_ELS_Misc;
import itransport.T_ELS_MiscHelper;
import itransport.T_ELS_Obstacle;
import itransport.T_ELS_ObstacleHelper;
import itransport.T_ELS_Partner;
import itransport.T_ELS_Roadblock;
import itransport.T_ELS_RoadblockHelper;
import itransport.T_ELS_Roadwork;
import itransport.T_ELS_RoadworkHelper;
import itransport.T_ELS_SeqHolder;
import itransport.T_ELS_SlowTraffic;
import itransport.T_ELS_SlowTrafficHelper;
import itransport.T_ELS_UnattendedVehicle;
import itransport.T_ELS_UnattendedVehicleHelper;
import itransport.T_ELS_VehInfo;
import itransport.T_ELS_VehicleBreakdown;
import itransport.T_ELS_VehicleBreakdownHelper;
import itransport.T_ELS_Weather;
import itransport.T_ELS_WeatherHelper;

public class ELSHandling {
	private static final String ELS_TABLE = "ELS";
	private static final String VEH_INFO_TABLE = "VEH_INFO_BUF";
	private static final String PARTNER_TABLE = "ELS_PARTNERS_BUF";
	private static Logger log = Logger.getLogger(ELSHandling.class);

	public static int insertELS(T_ELS els) {
		if (els == null)
			return GlobalVars.RETURN_FAILED;

		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		final String sql = "INSERT INTO " + ELS_TABLE + " ("
				+ "ELS_NUM, ELS_ORI, ELS_ORI_OTHER, ELS_DIR, ELS_SDT, ELS_EDT, "
				+ "ELS_UPRP, ELS_DWRP, ELS_KBUPRP, ELS_KBDWRP, ELS_COM, "
				+ "ELS_SHD1, ELS_L1D1, ELS_L2D1, ELS_L3D1, ELS_L4D1, ELS_L5D1, ELS_L6D1, ELS_L7D1, "
				+ "ELS_SHD2, ELS_L1D2, ELS_L2D2, ELS_L3D2, ELS_L4D2, ELS_L5D2, ELS_L6D2, ELS_L7D2, "
				+ "LACO_EVTTYPE, LACO_EVTQUALIF, EX_CODE, ELS_CNUM, ELS_LOC_TYP, ELS_LOC_EQT, ELS_LOC_COD, "
				+ "ELS_SIM, ELS_IMAGE_CAPTURED, ELS_PTZ, ELS_ZONE_ID, ELS_IR_ID, "
				+ "ELS_ST_PT_X, ELS_END_PT_X, ELS_ST_PT_Y, ELS_END_PT_Y) VALUES " + "(?,?,?,?,?,?," + "?,?,?,?,?,"
				+ "?,?,?,?,?,?,?,?," + "?,?,?,?,?,?,?,?," + "?,?,?,?,?,?,?," + "?,?,?,?,?," + "?,?,?,?)";
		final String sqlSeq = "SELECT ELS_NUM_SEQ.NEXTVAL FROM DUAL";
		try {
			conn = DB_Connection.getEmasConnection();

			// Get ELS sequence number
			pstmt = conn.prepareStatement(sqlSeq);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				els.ELSID = rs.getInt(1);
			} else {
				log.error("insertELS Failed, Cannot get new ELS ID");
				return GlobalVars.RETURN_FAILED;
			}
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);

			pstmt = conn.prepareStatement(sql);

			int i = 1;
			pstmt.setInt(i++, els.ELSID);
			pstmt.setInt(i++, els.Detector);
			pstmt.setString(i++, els.OtherDetector);
			pstmt.setInt(i++, els.Direction);
			pstmt.setTimestamp(i++, DB_Connection.getDate(els.StartDT));
			pstmt.setTimestamp(i++, DB_Connection.getDate(els.EndDT));

			pstmt.setFloat(i++, els.UpstreamRP);
			pstmt.setFloat(i++, els.DownstreamRP);
			pstmt.setFloat(i++, els.KBUpstreamRP);
			pstmt.setFloat(i++, els.KBDownstreamRP);
			pstmt.setString(i++, els.Comment);

			pstmt.setInt(i++, els.SHDir1);
			pstmt.setInt(i++, els.Lane1Dir1);
			pstmt.setInt(i++, els.Lane2Dir1);
			pstmt.setInt(i++, els.Lane3Dir1);
			pstmt.setInt(i++, els.Lane4Dir1);
			pstmt.setInt(i++, els.Lane5Dir1);
			pstmt.setInt(i++, els.Lane6Dir1);
			pstmt.setInt(i++, els.Lane7Dir1);

			pstmt.setInt(i++, els.SHDir2);
			pstmt.setInt(i++, els.Lane1Dir2);
			pstmt.setInt(i++, els.Lane2Dir2);
			pstmt.setInt(i++, els.Lane3Dir2);
			pstmt.setInt(i++, els.Lane4Dir2);
			pstmt.setInt(i++, els.Lane5Dir2);
			pstmt.setInt(i++, els.Lane6Dir2);
			pstmt.setInt(i++, els.Lane7Dir2);

			pstmt.setInt(i++, els.EventType);
			pstmt.setInt(i++, els.EventQualif);
			pstmt.setLong(i++, els.ExCode);
			pstmt.setLong(i++, els.CauseELS);
			pstmt.setInt(i++, els.LocType);
			pstmt.setString(i++, els.LocEquip);
			pstmt.setString(i++, els.LocCode);

			pstmt.setInt(i++, els.Simulated);
			pstmt.setString(i++, els.CaptureImage);
			pstmt.setString(i++, els.PTZ);
			pstmt.setInt(i++, els.Zone_ID);
			pstmt.setInt(i++, els.IR_ID);

			pstmt.setFloat(i++, els.St_Pt_X);
			pstmt.setFloat(i++, els.End_Pt_X);
			pstmt.setFloat(i++, els.St_Pt_Y);
			pstmt.setFloat(i++, els.End_Pt_Y);

			pstmt.executeUpdate();
			conn.commit();

			if (insertPartner(els) != GlobalVars.RETURN_SUCCESS) {
				log.error("insertELS Failed, insertPartner failed");
				return GlobalVars.RETURN_FAILED;
			}
			if (insertDetail(els) != GlobalVars.RETURN_SUCCESS) {
				log.error("insertELS Failed, insertDetail failed");
				return GlobalVars.RETURN_FAILED;
			}
			if (insertVehInfo(els) != GlobalVars.RETURN_SUCCESS) {
				log.error("insertELS Failed, insertVehInfo failed");
				return GlobalVars.RETURN_FAILED;
			}
			return els.ELSID;
		} catch (SQLException e) {
			log.error("insertELS Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(rs);
			DB_Connection.close(conn);
		}
	}

	private static int insertPartner(T_ELS els) {
		if (els == null)
			return GlobalVars.RETURN_FAILED;

		if (els.Partners.length == 0) {
			return GlobalVars.RETURN_SUCCESS;
		}

		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "INSERT INTO ELS_PARTNERS_BUF ("
				+ "ELS_NUM, ELS_PARTNERS_TYPE, ELS_PARTNERS_VEH, ELS_PARTNERS_NAME, ELS_PARTNERS_NOT, "
				+ "ELS_PARTNERS_ARR, ELS_PARTNERS_DEP) VALUES (" + "?,?,?,?,?,?,?)";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			for (T_ELS_Partner partner : els.Partners) {
				int i = 1;
				pstmt.setInt(i++, els.ELSID);
				pstmt.setInt(i++, partner.Type);
				pstmt.setString(i++, partner.Vehicle);
				pstmt.setString(i++, partner.Name);
				pstmt.setTimestamp(i++, DB_Connection.getDate(partner.NotifyDT));
				pstmt.setTimestamp(i++, DB_Connection.getDate(partner.ArriveDT));
				pstmt.setTimestamp(i++, DB_Connection.getDate(partner.DepartDT));
				pstmt.addBatch();
			}

			pstmt.executeBatch();
			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("insertPartner Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int insertDetail(T_ELS els) {
		switch (els.EventType) {
		case GlobalVars.TYPE_Accident:
			return insertAccident(els, T_ELS_AccidentHelper.extract(els.els_type));
		case GlobalVars.TYPE_RoadWork:
			return insertRoadwork(els, T_ELS_RoadworkHelper.extract(els.els_type));
		case GlobalVars.TYPE_VehicleBreakdown:
			return insertVehicleBreakdown(els, T_ELS_VehicleBreakdownHelper.extract(els.els_type));
		case GlobalVars.TYPE_UnattendedVehicle:
			return insertUnattendedVehicle(els, T_ELS_UnattendedVehicleHelper.extract(els.els_type));
		case GlobalVars.TYPE_Weather:
			return insertWeather(els, T_ELS_WeatherHelper.extract(els.els_type));
		case GlobalVars.TYPE_Obstacle:
			return insertObstacle(els, T_ELS_ObstacleHelper.extract(els.els_type));
		case GlobalVars.TYPE_SlowTraffic:
			return insertSlowTraffic(els, T_ELS_SlowTrafficHelper.extract(els.els_type));
		case GlobalVars.TYPE_RoadBlock:
			return insertRoadblock(els, T_ELS_RoadblockHelper.extract(els.els_type));
		case GlobalVars.TYPE_Miscellaneous:
			return insertMisc(els, T_ELS_MiscHelper.extract(els.els_type));
		case GlobalVars.TYPE_Diversion:
			return insertDiversion(els, T_ELS_DiversionHelper.extract(els.els_type));
		default:
			return GlobalVars.RETURN_FAILED;
		}
	}

	private static int insertVehInfo(T_ELS els) {
		if (els == null)
			return GlobalVars.RETURN_FAILED;

		if (els.Vehicles.length == 0) {
			return GlobalVars.RETURN_SUCCESS;
		}

		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "INSERT INTO VEH_INFO_BUF (" + "ELS_NUM, VEH_NOT, VEH_ARR, VEH_DEP, VEH_OFFNAME, "
				+ "VEH_IDTOWED, VEH_IDTOWING, VEH_CATTOWED, VEH_CATTOWING, VEH_TOWINGCOM, "
				+ "VEH_EMASTCREPORT, VEH_CPBLLOT, VEH_TOWINGTYPE) VALUES (" + "?,?,?,?,?, ?,?,?,?,?, ?,?,?)";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			for (T_ELS_VehInfo vehicle : els.Vehicles) {
				int i = 1;
				pstmt.setInt(i++, els.ELSID);
				pstmt.setTimestamp(i++, DB_Connection.getDate(vehicle.VehNotifyDT));
				pstmt.setTimestamp(i++, DB_Connection.getDate(vehicle.VehArriveDT));
				pstmt.setTimestamp(i++, DB_Connection.getDate(vehicle.VehDepartureDT));
				pstmt.setString(i++, vehicle.VehOfficerName);

				pstmt.setString(i++, vehicle.VehIDTowed);
				pstmt.setString(i++, vehicle.VehIDTowing);
				pstmt.setInt(i++, vehicle.VehCatTowed);
				pstmt.setInt(i++, vehicle.VehCatTowing);
				pstmt.setString(i++, vehicle.VehTowingCom);

				pstmt.setString(i++, vehicle.VehEMASTCReport);
				pstmt.setString(i++, vehicle.VehCPBLLOT);
				pstmt.setInt(i++, vehicle.VehTowingType);

				pstmt.addBatch();
			}

			pstmt.executeBatch();
			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("insertVehInfo Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int insertAccident(T_ELS els, T_ELS_Accident detail) {
		if (els == null)
			return GlobalVars.RETURN_FAILED;

		if (detail == null)
			return GlobalVars.RETURN_FAILED;

		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "INSERT INTO ACC_BUF ("
				+ "ELS_NUM, LACO_ACCSTATE, LACO_ACCTYPE, ACC_TYPE_OTHER, ACC_KILL, ACC_SEINJ, "
				+ "ACC_SLINJ, ACC_DAM_GOV, ACC_DANGERTYPE, ACC_DANGEROTHER, ACC_REMSHD) VALUES (" + "?,?,?,?,?,?, "
				+ "?,?,?,?,?)";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			int i = 1;
			pstmt.setInt(i++, els.ELSID);
			pstmt.setInt(i++, detail.RoadState);
			pstmt.setInt(i++, detail.AccType);
			pstmt.setString(i++, detail.AccTypeOther);
			pstmt.setInt(i++, detail.NumKilled);
			pstmt.setInt(i++, detail.NumSeriousInjury);

			pstmt.setInt(i++, detail.NumSlightInjury);
			pstmt.setString(i++, detail.DamageGov);
			pstmt.setInt(i++, detail.AccDangerType);
			pstmt.setString(i++, detail.AccDangerOTher);
			pstmt.setTimestamp(i++, DB_Connection.getDate(detail.DTRemShd));

			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("insertAccident Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int insertRoadwork(T_ELS els, T_ELS_Roadwork detail) {
		if (els == null)
			return GlobalVars.RETURN_FAILED;

		if (detail == null)
			return GlobalVars.RETURN_FAILED;

		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "INSERT INTO CHA_BUF ("
				+ "ELS_NUM, CHA_PERMIT, CHA_CONTRACTOR, CHA_SUPERVISOR, CHA_SUPHP, CHA_TYPE, "
				+ "CHA_MAINTCOM, CHA_REPAIRCOM, CHA_TYPEOTHER) VALUES (" + "?,?,?,?,?,?, " + "?,?,?)";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			int i = 1;
			pstmt.setInt(i++, els.ELSID);
			pstmt.setString(i++, detail.Permit);
			pstmt.setString(i++, detail.Contractor);
			pstmt.setString(i++, detail.Supervisor);
			pstmt.setString(i++, detail.Handphone);
			pstmt.setInt(i++, detail.RoadworkType);

			pstmt.setString(i++, detail.MaintComment);
			pstmt.setString(i++, detail.RepairComment);
			pstmt.setString(i++, detail.TypeOther);

			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("insertRoadwork Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int insertVehicleBreakdown(T_ELS els, T_ELS_VehicleBreakdown detail) {
		if (els == null)
			return GlobalVars.RETURN_FAILED;

		if (detail == null)
			return GlobalVars.RETURN_FAILED;

		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "INSERT INTO BRK_BUF ("
				+ "ELS_NUM, BRK_TYPE, BRK_TYPEOTHER, BRK_DANGERTYPE, BRK_DANGEROTHER, BRK_DAMVEH, BRK_REMSHD) "
				+ "VALUES (?,?,?,?,?,?,?)";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			int i = 1;
			pstmt.setInt(i++, els.ELSID);
			pstmt.setInt(i++, detail.BreakType);
			pstmt.setString(i++, detail.BreakTypeOther);
			pstmt.setInt(i++, detail.DangerType);
			pstmt.setString(i++, detail.DangerTypeOther);
			pstmt.setString(i++, detail.DamageVeh);
			pstmt.setTimestamp(i++, DB_Connection.getDate(detail.DTRemShd));

			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("insertVehicleBreakdown Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int insertUnattendedVehicle(T_ELS els, T_ELS_UnattendedVehicle detail) {
		if (els == null)
			return GlobalVars.RETURN_FAILED;

		if (detail == null)
			return GlobalVars.RETURN_FAILED;

		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "INSERT INTO UNA_BUF ("
				+ "ELS_NUM, UNA_VALUABLES, UNA_CLEARANCE, UNA_TPID, UNA_DANGERTYPE, UNA_DANGEROTHER, "
				+ "UNA_OTHERS, UNA_DAMGOV, UNA_REMSHD) " + "VALUES (?,?,?,?,?,?, ?,?,?)";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			int i = 1;
			pstmt.setInt(i++, els.ELSID);
			pstmt.setString(i++, detail.Valuables);
			pstmt.setInt(i++, detail.Clearance);
			pstmt.setString(i++, detail.TPID);
			pstmt.setInt(i++, detail.DangerType);
			pstmt.setString(i++, detail.DangerTypeOther);

			pstmt.setString(i++, detail.Others);
			pstmt.setString(i++, detail.DamGov);
			pstmt.setTimestamp(i++, DB_Connection.getDate(detail.DTRemShd));

			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("insertUnattendedVehicle Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int insertWeather(T_ELS els, T_ELS_Weather detail) {
		if (els == null)
			return GlobalVars.RETURN_FAILED;

		if (detail == null)
			return GlobalVars.RETURN_FAILED;

		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "INSERT INTO WEA_BUF ("
				+ "ELS_NUM, LACO_WEACOND, LACO_WEAEVT, LACO_OPINION, LACO_VISIBILITY) " + "VALUES (?,?,?,?,?)";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			int i = 1;
			pstmt.setInt(i++, els.ELSID);
			pstmt.setInt(i++, detail.Condition);
			pstmt.setInt(i++, detail.Event);
			pstmt.setInt(i++, detail.Opinion);
			pstmt.setInt(i++, detail.Visibility);

			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("insertWeather Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int insertObstacle(T_ELS els, T_ELS_Obstacle detail) {
		if (els == null)
			return GlobalVars.RETURN_FAILED;

		if (detail == null)
			return GlobalVars.RETURN_FAILED;

		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "INSERT INTO OBS_BUF (" + "ELS_NUM, OBS_TYPE, OBS_DATE, OBS_OTHER) " + "VALUES (?,?,?,?)";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			int i = 1;
			pstmt.setInt(i++, els.ELSID);
			pstmt.setInt(i++, detail.ObjectType);
			pstmt.setTimestamp(i++, DB_Connection.getDate(detail.RemovalDT));
			pstmt.setString(i++, detail.Other);

			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("insertObstacle Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int insertSlowTraffic(T_ELS els, T_ELS_SlowTraffic detail) {
		if (els == null)
			return GlobalVars.RETURN_FAILED;

		if (detail == null)
			return GlobalVars.RETURN_FAILED;

		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "INSERT INTO HVTRAF_BUF (" + "ELS_NUM, LACO_HVTSTATE, HVT_CUMLENGTH) " + "VALUES (?,?,?)";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			int i = 1;
			pstmt.setInt(i++, els.ELSID);
			pstmt.setInt(i++, detail.TrafficState);
			pstmt.setInt(i++, detail.CongestionLength);

			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("insertSlowTraffic Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int insertRoadblock(T_ELS els, T_ELS_Roadblock detail) {
		if (els == null)
			return GlobalVars.RETURN_FAILED;

		if (detail == null)
			return GlobalVars.RETURN_FAILED;

		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "INSERT INTO RD_BLOCK_BUF (" + "ELS_NUM) " + "VALUES (?)";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			pstmt.setInt(1, els.ELSID);

			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("insertRoadblock Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int insertMisc(T_ELS els, T_ELS_Misc detail) {
		if (els == null)
			return GlobalVars.RETURN_FAILED;

		if (detail == null)
			return GlobalVars.RETURN_FAILED;

		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "INSERT INTO MISC_BUF (" + "ELS_NUM) " + "VALUES (?)";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			pstmt.setInt(1, els.ELSID);

			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("insertMisc Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int insertDiversion(T_ELS els, T_ELS_Diversion detail) {
		if (els == null)
			return GlobalVars.RETURN_FAILED;

		if (detail == null)
			return GlobalVars.RETURN_FAILED;

		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "INSERT INTO DIV_BUF (" + "ELS_NUM) " + "VALUES (?)";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			pstmt.setInt(1, els.ELSID);

			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("insertDiversion Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int deleteELS(long els_number) {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		final String sql = "SELECT LACO_EVTTYPE FROM " + ELS_TABLE + " WHERE ELS_NUM = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setLong(1, els_number);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				int type = rs.getInt(1);
				String tableName = getELSTable(type); // Detail table name

				if (deleteELSInfo(els_number, tableName) != GlobalVars.RETURN_SUCCESS) {
					return GlobalVars.RETURN_FAILED;
				}
				if (deleteELSInfo(els_number, PARTNER_TABLE) != GlobalVars.RETURN_SUCCESS) {
					return GlobalVars.RETURN_FAILED;
				}
				if (deleteELSInfo(els_number, VEH_INFO_TABLE) != GlobalVars.RETURN_SUCCESS) {
					return GlobalVars.RETURN_FAILED;
				}
				if (deleteELSInfo(els_number, ELS_TABLE) != GlobalVars.RETURN_SUCCESS) {
					return GlobalVars.RETURN_FAILED;
				}
			} else {
				log.warn("deleteELS Failed, Cannot find ELS: " + els_number);
				return GlobalVars.RETURN_FAILED;
			}
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("deleteELS Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(rs);
			DB_Connection.close(conn);
		}
	}

	private static String getELSTable(int type) {
		switch (type) {
		case GlobalVars.TYPE_Accident:
			return "ACC_BUF";
		case GlobalVars.TYPE_RoadWork:
			return "CHA_BUF";
		case GlobalVars.TYPE_VehicleBreakdown:
			return "BRK_BUF";
		case GlobalVars.TYPE_UnattendedVehicle:
			return "UNA_BUF";
		case GlobalVars.TYPE_Weather:
			return "WEA_BUF";
		case GlobalVars.TYPE_Obstacle:
			return "OBS_BUF";
		case GlobalVars.TYPE_SlowTraffic:
			return "HVTRAF_BUF";
		case GlobalVars.TYPE_RoadBlock:
			return "RD_BLOCK_BUF";
		case GlobalVars.TYPE_Miscellaneous:
			return "MISC_BUF";
		case GlobalVars.TYPE_Diversion:
			return "DIV_BUF";
		default:
			return null;
		}
	}

	private static int deleteELSInfo(long els_number, String tableName) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "DELETE FROM " + tableName + " WHERE ELS_NUM = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setLong(1, els_number);
			pstmt.executeUpdate();
			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("deleteELSInfo Failed, tableName=" + tableName, e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int getELS(int ELSID, T_ELSHolder ELS_result) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String sql = "SELECT ELS_NUM, ELS_ORI, NVL(ELS_ORI_OTHER,CHR(0)), NVL(ELS_DIR, -1), "
				+ "ELS_SDT, ELS_EDT, NVL(ELS_UPRP, -1), NVL(ELS_DWRP, -1), NVL(ELS_KBUPRP, -1), NVL(ELS_KBDWRP, -1), "
				+ "NVL(ELS_COM,CHR(0)), NVL(ELS_SHD1, -1), NVL(ELS_L1D1, -1), NVL(ELS_L2D1, -1), NVL(ELS_L3D1, -1), "
				+ "NVL(ELS_L4D1, -1), NVL(ELS_L5D1, -1), NVL(ELS_L6D1, -1), NVL(ELS_L7D1, -1), NVL(ELS_SHD2, -1), "
				+ "NVL(ELS_L1D2, -1), NVL(ELS_L2D2, -1), NVL(ELS_L3D2, -1), NVL(ELS_L4D2, -1), NVL(ELS_L5D2, -1), "
				+ "NVL(ELS_L6D2, -1), NVL(ELS_L7D2, -1), LACO_EVTTYPE, LACO_EVTQUALIF, EX_CODE, NVL(ELS_CNUM, -1), "
				+ "NVL(ELS_LOC_TYP, -1), NVL(ELS_LOC_EQT,CHR(0)), NVL(ELS_LOC_COD,CHR(0)), NVL(ELS_SIM, 0), "
				+ "NVL(ELS_IMAGE_CAPTURED, CHR(0)), NVL(ELS_PTZ,CHR(0)), NVL(ELS_ZONE_ID, -1), NVL(ELS_IR_ID, -1), "
				+ "NVL(ELS_ST_PT_X, -1), NVL(ELS_END_PT_X, -1), NVL(ELS_ST_PT_Y, -1), NVL(ELS_END_PT_Y, -1) " + "FROM "
				+ ELS_TABLE + " WHERE ELS_NUM = ?";

		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, ELSID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				T_ELS els = new T_ELS();
				int i = 1;

				els.ELSID = rs.getInt(i++);
				els.Detector = rs.getInt(i++);
				els.OtherDetector = rs.getString(i++);
				els.Direction = rs.getInt(i++);

				els.StartDT = DB_Connection.processDate(rs.getTimestamp(i++));
				els.EndDT = DB_Connection.processDate(rs.getTimestamp(i++));
				els.UpstreamRP = rs.getFloat(i++);
				els.DownstreamRP = rs.getFloat(i++);
				els.KBUpstreamRP = rs.getFloat(i++);
				els.KBDownstreamRP = rs.getFloat(i++);

				els.Comment = rs.getString(i++);
				els.SHDir1 = rs.getInt(i++);
				els.Lane1Dir1 = rs.getInt(i++);
				els.Lane2Dir1 = rs.getInt(i++);
				els.Lane3Dir1 = rs.getInt(i++);

				els.Lane4Dir1 = rs.getInt(i++);
				els.Lane5Dir1 = rs.getInt(i++);
				els.Lane6Dir1 = rs.getInt(i++);
				els.Lane7Dir1 = rs.getInt(i++);
				els.SHDir2 = rs.getInt(i++);

				els.Lane1Dir2 = rs.getInt(i++);
				els.Lane2Dir2 = rs.getInt(i++);
				els.Lane3Dir2 = rs.getInt(i++);
				els.Lane4Dir2 = rs.getInt(i++);
				els.Lane5Dir2 = rs.getInt(i++);

				els.Lane6Dir2 = rs.getInt(i++);
				els.Lane7Dir2 = rs.getInt(i++);
				els.EventType = rs.getInt(i++);
				els.EventQualif = rs.getInt(i++);
				els.ExCode = rs.getLong(i++);
				els.CauseELS = rs.getLong(i++);

				els.LocType = rs.getInt(i++);
				els.LocEquip = rs.getString(i++);
				els.LocCode = rs.getString(i++);
				els.Simulated = rs.getInt(i++);

				els.CaptureImage = rs.getString(i++);
				els.PTZ = rs.getString(i++);
				els.Zone_ID = rs.getInt(i++);
				els.IR_ID = rs.getInt(i++);

				els.St_Pt_X = rs.getFloat(i++);
				els.End_Pt_X = rs.getFloat(i++);
				els.St_Pt_Y = rs.getFloat(i++);
				els.End_Pt_Y = rs.getFloat(i++);

				if (getELSPartner(ELSID, els) != GlobalVars.RETURN_SUCCESS) {
					log.error("getELS Failed, getELSPartner failed");
					return GlobalVars.RETURN_FAILED;
				}
				if (getELSDetail(ELSID, els) != GlobalVars.RETURN_SUCCESS) {
					log.error("getELS Failed, getELSDetail failed");
					return GlobalVars.RETURN_FAILED;
				}
				if (getELSVehInfo(ELSID, els) != GlobalVars.RETURN_SUCCESS) {
					log.error("getELS Failed, getELSVehInfo failed");
					return GlobalVars.RETURN_FAILED;
				}

				ELS_result.value = els;
				return GlobalVars.RETURN_SUCCESS;
			} else {
				log.warn("getELS Failed, record not found, ELSID=" + ELSID);
				return GlobalVars.RETURN_FAILED;
			}
		} catch (SQLException e) {
			log.error("getELS Failed, ELSID=" + ELSID, e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int getPastAndCurrentELS(long startDate, long endDate, T_ELS_SeqHolder T_ELS_Sequence) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		T_ELS_Sequence.value = new T_ELS[0];
		final String sql = "SELECT ELS_NUM, ELS_ORI, NVL(ELS_ORI_OTHER,CHR(0)), NVL(ELS_DIR, -1), ELS_SDT, "
				+ "ELS_EDT, NVL(ELS_UPRP, -1), NVL(ELS_DWRP, -1), NVL(ELS_KBUPRP, -1), NVL(ELS_KBDWRP, -1), "
				+ "NVL(ELS_COM,CHR(0)), NVL(ELS_SHD1, -1), NVL(ELS_L1D1, -1), NVL(ELS_L2D1, -1), NVL(ELS_L3D1, -1), "
				+ "NVL(ELS_L4D1, -1), NVL(ELS_L5D1, -1), NVL(ELS_L6D1, -1), NVL(ELS_L7D1, -1), "
				+ "NVL(ELS_SHD2, -1), NVL(ELS_L1D2, -1), NVL(ELS_L2D2, -1), NVL(ELS_L3D2, -1), "
				+ "NVL(ELS_L4D2, -1), NVL(ELS_L5D2, -1), NVL(ELS_L6D2, -1), NVL(ELS_L7D2, -1), "
				+ "LACO_EVTTYPE, LACO_EVTQUALIF, EX_CODE, NVL(ELS_CNUM, -1), NVL(ELS_LOC_TYP, -1), "
				+ "NVL(ELS_LOC_EQT,CHR(0)), NVL(ELS_LOC_COD,CHR(0)), NVL(ELS_SIM, 0), NVL(ELS_IMAGE_CAPTURED, CHR(0)), "
				+ "NVL(ELS_PTZ,CHR(0)), NVL(ELS_ZONE_ID, -1), NVL(ELS_IR_ID, -1), NVL(ELS_ST_PT_X, -1), "
				+ "NVL(ELS_END_PT_X, -1), NVL(ELS_ST_PT_Y, -1), NVL(ELS_END_PT_Y, -1) " + "FROM " + ELS_TABLE
				+ " WHERE (ELS_EDT is NULL) or (ELS_EDT BETWEEN ? AND ?)";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setTimestamp(1, DB_Connection.getDate(startDate));
			pstmt.setTimestamp(2, DB_Connection.getDate(endDate));
			rs = pstmt.executeQuery();
			List<T_ELS> r = new LinkedList<T_ELS>();
			while (rs.next()) {
				T_ELS els = new T_ELS();
				int i = 1;

				els.ELSID = rs.getInt(i++);
				els.Detector = rs.getInt(i++);
				els.OtherDetector = rs.getString(i++);
				els.Direction = rs.getInt(i++);
				els.StartDT = DB_Connection.processDate(rs.getTimestamp(i++));

				els.EndDT = DB_Connection.processDate(rs.getTimestamp(i++));
				els.UpstreamRP = rs.getFloat(i++);
				els.DownstreamRP = rs.getFloat(i++);
				els.KBUpstreamRP = rs.getFloat(i++);
				els.KBDownstreamRP = rs.getFloat(i++);

				els.Comment = rs.getString(i++);
				els.SHDir1 = rs.getInt(i++);
				els.Lane1Dir1 = rs.getInt(i++);
				els.Lane2Dir1 = rs.getInt(i++);
				els.Lane3Dir1 = rs.getInt(i++);

				els.Lane4Dir1 = rs.getInt(i++);
				els.Lane5Dir1 = rs.getInt(i++);
				els.Lane6Dir1 = rs.getInt(i++);
				els.Lane7Dir1 = rs.getInt(i++);

				els.SHDir2 = rs.getInt(i++);
				els.Lane1Dir2 = rs.getInt(i++);
				els.Lane2Dir2 = rs.getInt(i++);
				els.Lane3Dir2 = rs.getInt(i++);

				els.Lane4Dir2 = rs.getInt(i++);
				els.Lane5Dir2 = rs.getInt(i++);
				els.Lane6Dir2 = rs.getInt(i++);
				els.Lane7Dir2 = rs.getInt(i++);

				els.EventType = rs.getInt(i++);
				els.EventQualif = rs.getInt(i++);
				els.ExCode = rs.getLong(i++);
				els.CauseELS = rs.getLong(i++);
				els.LocType = rs.getInt(i++);

				els.LocEquip = rs.getString(i++);
				els.LocCode = rs.getString(i++);
				els.Simulated = rs.getInt(i++);
				els.CaptureImage = rs.getString(i++);

				els.PTZ = rs.getString(i++);
				els.Zone_ID = rs.getInt(i++);
				els.IR_ID = rs.getInt(i++);
				els.St_Pt_X = rs.getFloat(i++);

				els.End_Pt_X = rs.getFloat(i++);
				els.St_Pt_Y = rs.getFloat(i++);
				els.End_Pt_Y = rs.getFloat(i++);

				if (getELSPartner(els.ELSID, els) != GlobalVars.RETURN_SUCCESS) {
					log.error("getELS Failed, getELSPartner failed");
				}
				if (getELSDetail(els.ELSID, els) != GlobalVars.RETURN_SUCCESS) {
					log.error("getELS Failed, getELSDetail failed");
				}
				if (getELSVehInfo(els.ELSID, els) != GlobalVars.RETURN_SUCCESS) {
					log.error("getELS Failed, getELSVehInfo failed");
				}
				r.add(els);
			}
			T_ELS_Sequence.value = r.toArray(new T_ELS[r.size()]);
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("getELS Failed", e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int getELSPartner(int ELSID, T_ELS els) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String sql = "SELECT ELS_NUM, ELS_PARTNERS_TYPE, NVL(ELS_PARTNERS_VEH, CHR(0)), "
				+ "NVL(ELS_PARTNERS_NAME, CHR(0)), ELS_PARTNERS_NOT, ELS_PARTNERS_ARR, "
				+ "ELS_PARTNERS_DEP FROM ELS_PARTNERS_BUFWHERE ELS_NUM = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, ELSID);
			rs = pstmt.executeQuery();
			List<T_ELS_Partner> r = new LinkedList<T_ELS_Partner>();
			while (rs.next()) {
				T_ELS_Partner item = new T_ELS_Partner();

				int i = 1;
				item.ELSID = rs.getInt(i++);
				item.Type = rs.getInt(i++);
				item.Vehicle = rs.getString(i++);

				item.Name = rs.getString(i++);
				item.NotifyDT = DB_Connection.processDate(rs.getTimestamp(i++));
				item.ArriveDT = DB_Connection.processDate(rs.getTimestamp(i++));

				item.DepartDT = DB_Connection.processDate(rs.getTimestamp(i++));

				r.add(item);
			}
			els.Partners = r.toArray(new T_ELS_Partner[r.size()]);
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("getELSPartner Failed, ELSID=" + ELSID, e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int getELSDetail(int ELSID, T_ELS els) {
		switch (els.EventType) {
		case GlobalVars.TYPE_Accident:
			return getELSAccident(els);
		case GlobalVars.TYPE_RoadWork:
			return getELSRoadwork(els);
		case GlobalVars.TYPE_VehicleBreakdown:
			return getELSVehicleBreakdown(els);
		case GlobalVars.TYPE_UnattendedVehicle:
			return getELSUnattendedVehicle(els);
		case GlobalVars.TYPE_Weather:
			return getELSWeather(els);
		case GlobalVars.TYPE_Obstacle:
			return getELSObstacle(els);
		case GlobalVars.TYPE_SlowTraffic:
			return getELSSlowTraffic(els);
		case GlobalVars.TYPE_RoadBlock:
			return getELSRoadblock(els);
		case GlobalVars.TYPE_Miscellaneous:
			return getELSMisc(els);
		case GlobalVars.TYPE_Diversion:
			return getELSDiversion(els);
		default:
			return GlobalVars.RETURN_FAILED;
		}
	}

	private static int getELSAccident(T_ELS els) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String sql = "SELECT ELS_NUM, LACO_ACCSTATE, LACO_ACCTYPE, NVL(ACC_TYPE_OTHER,CHR(0)), "
				+ "NVL(ACC_KILL, 0), NVL(ACC_SEINJ, 0), NVL(ACC_SLINJ, 0), NVL(ACC_DAM_GOV, CHR(0)), "
				+ "NVL(ACC_DANGERTYPE, -1), NVL(ACC_DANGEROTHER,CHR(0)), ACC_REMSHD " + "FROM ACC_BUFWHERE ELS_NUM = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, els.ELSID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				T_ELS_Accident detail = new T_ELS_Accident();

				int i = 1;
				detail.ELSID = rs.getInt(i++);
				detail.RoadState = rs.getInt(i++);
				detail.AccType = rs.getInt(i++);
				detail.AccTypeOther = rs.getString(i++);

				detail.NumKilled = rs.getInt(i++);
				detail.NumSeriousInjury = rs.getInt(i++);
				detail.NumSlightInjury = rs.getInt(i++);
				detail.DamageGov = rs.getString(i++);

				detail.AccDangerType = rs.getInt(i++);
				detail.AccDangerOTher = rs.getString(i++);
				detail.DTRemShd = DB_Connection.processDate(rs.getTimestamp(i++));

				els.els_type = GlobalVars.orb.create_any();
				T_ELS_AccidentHelper.insert(els.els_type, detail);
				return GlobalVars.RETURN_SUCCESS;
			} else {
				log.warn("getELSAccident Failed, record not found, ELSID=" + els.ELSID);
				return GlobalVars.RETURN_FAILED;
			}
		} catch (SQLException e) {
			log.error("getELSAccident Failed, ELSID=" + els.ELSID, e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int getELSRoadwork(T_ELS els) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String sql = "SELECT ELS_NUM, NVL(CHA_PERMIT, CHR(0)), NVL(CHA_CONTRACTOR, CHR(0)), "
				+ "NVL(CHA_SUPERVISOR, CHR(0)), NVL(CHA_SUPHP, CHR(0)), NVL(CHA_TYPE, -1), NVL(CHA_MAINTCOM, CHR(0)), "
				+ "NVL(CHA_REPAIRCOM, CHR(0)), NVL(CHA_TYPEOTHER, CHR(0)) FROM CHA_BUF WHERE ELS_NUM = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, els.ELSID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				T_ELS_Roadwork detail = new T_ELS_Roadwork();

				int i = 1;
				detail.ELSID = rs.getInt(i++);
				detail.Permit = rs.getString(i++);
				detail.Contractor = rs.getString(i++);

				detail.Supervisor = rs.getString(i++);
				detail.Handphone = rs.getString(i++);
				detail.RoadworkType = rs.getInt(i++);
				detail.MaintComment = rs.getString(i++);

				detail.RepairComment = rs.getString(i++);
				detail.TypeOther = rs.getString(i++);

				els.els_type = GlobalVars.orb.create_any();
				T_ELS_RoadworkHelper.insert(els.els_type, detail);
				return GlobalVars.RETURN_SUCCESS;
			} else {
				log.warn("getELSRoadwork Failed, record not found, ELSID=" + els.ELSID);
				return GlobalVars.RETURN_FAILED;
			}
		} catch (SQLException e) {
			log.error("getELSRoadwork Failed, ELSID=" + els.ELSID, e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int getELSVehicleBreakdown(T_ELS els) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String sql = "SELECT ELS_NUM, NVL(BRK_TYPE, -1), NVL(BRK_TYPEOTHER, CHR(0)), BRK_DANGERTYPE, "
				+ "NVL(BRK_DANGEROTHER, CHR(0)), NVL(BRK_DAMVEH, CHR(0)), BRK_REMSHD "
				+ "FROM BRK_BUF WHERE ELS_NUM = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, els.ELSID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				T_ELS_VehicleBreakdown detail = new T_ELS_VehicleBreakdown();

				int i = 1;
				detail.ELSID = rs.getInt(i++);
				detail.BreakType = rs.getInt(i++);
				detail.BreakTypeOther = rs.getString(i++);
				detail.DangerType = rs.getInt(i++);

				detail.DangerTypeOther = rs.getString(i++);
				detail.DamageVeh = rs.getString(i++);
				detail.DTRemShd = DB_Connection.processDate(rs.getTimestamp(i++));

				els.els_type = GlobalVars.orb.create_any();
				T_ELS_VehicleBreakdownHelper.insert(els.els_type, detail);
				return GlobalVars.RETURN_SUCCESS;
			} else {
				log.warn("getELSVehicleBreakdown Failed, record not found, ELSID=" + els.ELSID);
				return GlobalVars.RETURN_FAILED;
			}
		} catch (SQLException e) {
			log.error("getELSVehicleBreakdown Failed, ELSID=" + els.ELSID, e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int getELSUnattendedVehicle(T_ELS els) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String sql = "SELECT ELS_NUM, NVL(UNA_VALUABLES, CHR(0)), NVL(UNA_CLEARANCE, -1), "
				+ "NVL(UNA_TPID, CHR(0)), NVL(UNA_DANGERTYPE, -1), NVL(UNA_DANGEROTHER, CHR(0)), "
				+ "NVL(UNA_OTHERS, CHR(0)), NVL(UNA_DAMGOV, CHR(0)), UNA_REMSHD FROM UNA_BUF WHERE ELS_NUM = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, els.ELSID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				T_ELS_UnattendedVehicle detail = new T_ELS_UnattendedVehicle();

				int i = 1;
				detail.ELSID = rs.getInt(i++);
				detail.Valuables = rs.getString(i++);
				detail.Clearance = rs.getInt(i++);

				detail.TPID = rs.getString(i++);
				detail.DangerType = rs.getInt(i++);
				detail.DangerTypeOther = rs.getString(i++);

				detail.Others = rs.getString(i++);
				detail.DamGov = rs.getString(i++);
				detail.DTRemShd = DB_Connection.processDate(rs.getTimestamp(i++));

				els.els_type = GlobalVars.orb.create_any();
				T_ELS_UnattendedVehicleHelper.insert(els.els_type, detail);
				return GlobalVars.RETURN_SUCCESS;
			} else {
				log.warn("getELSUnattendedVehicle Failed, record not found, ELSID=" + els.ELSID);
				return GlobalVars.RETURN_FAILED;
			}
		} catch (SQLException e) {
			log.error("getELSUnattendedVehicle Failed, ELSID=" + els.ELSID, e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int getELSWeather(T_ELS els) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String sql = "SELECT ELS_NUM, LACO_WEACOND, LACO_WEAEVT, LACO_OPINION, LACO_VISIBILITY "
				+ "FROM WEA_BUF WHERE ELS_NUM = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, els.ELSID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				T_ELS_Weather detail = new T_ELS_Weather();

				int i = 1;
				detail.ELSID = rs.getInt(i++);
				detail.Condition = rs.getInt(i++);
				detail.Event = rs.getInt(i++);
				detail.Opinion = rs.getInt(i++);
				detail.Visibility = rs.getInt(i++);

				els.els_type = GlobalVars.orb.create_any();
				T_ELS_WeatherHelper.insert(els.els_type, detail);
				return GlobalVars.RETURN_SUCCESS;
			} else {
				log.warn("getELSWeather Failed, record not found, ELSID=" + els.ELSID);
				return GlobalVars.RETURN_FAILED;
			}
		} catch (SQLException e) {
			log.error("getELSWeather Failed, ELSID=" + els.ELSID, e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int getELSObstacle(T_ELS els) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String sql = "SELECT ELS_NUM, OBS_TYPE, OBS_DATE, NVL(OBS_OTHER, CHR(0)) "
				+ "FROM OBS_BUF WHERE ELS_NUM = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, els.ELSID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				T_ELS_Obstacle detail = new T_ELS_Obstacle();

				int i = 1;
				detail.ELSID = rs.getInt(i++);
				detail.ObjectType = rs.getInt(i++);
				detail.RemovalDT = DB_Connection.processDate(rs.getTimestamp(i++));
				detail.Other = rs.getString(i++);

				els.els_type = GlobalVars.orb.create_any();
				T_ELS_ObstacleHelper.insert(els.els_type, detail);
				return GlobalVars.RETURN_SUCCESS;
			} else {
				log.warn("getELSObstacle Failed, record not found, ELSID=" + els.ELSID);
				return GlobalVars.RETURN_FAILED;
			}
		} catch (SQLException e) {
			log.error("getELSObstacle Failed, ELSID=" + els.ELSID, e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int getELSSlowTraffic(T_ELS els) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String sql = "SELECT ELS_NUM, LACO_HVTSTATE, NVL(HVT_CUMLENGTH,-1) "
				+ "FROM HVTRAF_BUF WHERE ELS_NUM = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, els.ELSID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				T_ELS_SlowTraffic detail = new T_ELS_SlowTraffic();

				int i = 1;
				detail.ELSID = rs.getInt(i++);
				detail.TrafficState = rs.getInt(i++);
				detail.CongestionLength = rs.getInt(i++);

				els.els_type = GlobalVars.orb.create_any();
				T_ELS_SlowTrafficHelper.insert(els.els_type, detail);
				return GlobalVars.RETURN_SUCCESS;
			} else {
				log.warn("getELSSlowTraffic Failed, record not found, ELSID=" + els.ELSID);
				return GlobalVars.RETURN_FAILED;
			}
		} catch (SQLException e) {
			log.error("getELSSlowTraffic Failed, ELSID=" + els.ELSID, e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int getELSRoadblock(T_ELS els) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String sql = "SELECT ELS_NUM FROM RD_BLOCK_BUF WHERE ELS_NUM = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, els.ELSID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				T_ELS_Roadblock detail = new T_ELS_Roadblock();

				detail.ELSID = rs.getInt(1);

				els.els_type = GlobalVars.orb.create_any();
				T_ELS_RoadblockHelper.insert(els.els_type, detail);
				return GlobalVars.RETURN_SUCCESS;
			} else {
				log.warn("getELSRoadblock Failed, record not found, ELSID=" + els.ELSID);
				return GlobalVars.RETURN_FAILED;
			}
		} catch (SQLException e) {
			log.error("getELSRoadblock Failed, ELSID=" + els.ELSID, e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int getELSMisc(T_ELS els) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String sql = "SELECT ELS_NUM FROM MISC_BUF WHERE ELS_NUM = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, els.ELSID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				T_ELS_Misc detail = new T_ELS_Misc();

				detail.ELSID = rs.getInt(1);

				els.els_type = GlobalVars.orb.create_any();
				T_ELS_MiscHelper.insert(els.els_type, detail);
				return GlobalVars.RETURN_SUCCESS;
			} else {
				log.warn("getELSMisc Failed, record not found, ELSID=" + els.ELSID);
				return GlobalVars.RETURN_FAILED;
			}
		} catch (SQLException e) {
			log.error("getELSMisc Failed, ELSID=" + els.ELSID, e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int getELSDiversion(T_ELS els) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String sql = "SELECT ELS_NUM FROM MISC_BUF WHERE ELS_NUM = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, els.ELSID);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				T_ELS_Diversion detail = new T_ELS_Diversion();

				detail.ELSID = rs.getInt(1);

				els.els_type = GlobalVars.orb.create_any();
				T_ELS_DiversionHelper.insert(els.els_type, detail);
				return GlobalVars.RETURN_SUCCESS;
			} else {
				log.warn("getELSDiversion Failed, record not found, ELSID=" + els.ELSID);
				return GlobalVars.RETURN_FAILED;
			}
		} catch (SQLException e) {
			log.error("getELSDiversion Failed, ELSID=" + els.ELSID, e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int getELSVehInfo(int ELSID, T_ELS els) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String sql = "SELECT ELS_NUM, VEH_NOT, VEH_ARR, VEH_DEP, NVL(VEH_OFFNAME, CHR(0)), "
				+ "NVL(VEH_IDTOWED, CHR(0)), NVL(VEH_IDTOWING, CHR(0)), NVL(VEH_CATTOWED, -1), "
				+ "NVL(VEH_CATTOWING, -1), NVL(VEH_TOWINGCOM, CHR(0)), NVL(VEH_EMASTCREPORT, CHR(0)), "
				+ "NVL(VEH_CPBLLOT, CHR(0)), NVL(VEH_TOWINGTYPE, -1) FROM VEH_INFO_BUF WHERE ELS_NUM = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, ELSID);
			rs = pstmt.executeQuery();
			List<T_ELS_VehInfo> r = new LinkedList<T_ELS_VehInfo>();
			while (rs.next()) {
				T_ELS_VehInfo item = new T_ELS_VehInfo();

				int i = 1;
				item.ELSID = rs.getInt(i++);
				item.VehNotifyDT = DB_Connection.processDate(rs.getTimestamp(i++));
				item.VehArriveDT = DB_Connection.processDate(rs.getTimestamp(i++));
				item.VehDepartureDT = DB_Connection.processDate(rs.getTimestamp(i++));
				item.VehOfficerName = rs.getString(i++);

				item.VehIDTowed = rs.getString(i++);
				item.VehIDTowing = rs.getString(i++);
				item.VehCatTowed = rs.getInt(i++);

				item.VehCatTowing = rs.getInt(i++);
				item.VehTowingCom = rs.getString(i++);
				item.VehEMASTCReport = rs.getString(i++);

				item.VehCPBLLOT = rs.getString(i++);
				item.VehTowingType = rs.getInt(i++);

				r.add(item);
			}
			els.Vehicles = r.toArray(new T_ELS_VehInfo[r.size()]);
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("getELSVehInfo Failed, ELSID=" + ELSID, e);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int updateELS(T_ELS els) {
		if (els == null)
			return GlobalVars.RETURN_FAILED;

		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		final String sql = "UPDATE " + ELS_TABLE + " SET ELS_ORI=?, ELS_ORI_OTHER=?, ELS_DIR=?, ELS_SDT=?, ELS_EDT=?, "
				+ "ELS_UPRP=?, ELS_DWRP=?, ELS_KBUPRP=?, ELS_KBDWRP=?, ELS_COM=?, "
				+ "ELS_SHD1=?, ELS_L1D1=?, ELS_L2D1=?, ELS_L3D1=?, ELS_L4D1=?, ELS_L5D1=?, ELS_L6D1=?, ELS_L7D1=?, "
				+ "ELS_SHD2=?, ELS_L1D2=?, ELS_L2D2=?, ELS_L3D2=?, ELS_L4D2=?, ELS_L5D2=?, ELS_L6D2=?, ELS_L7D2=?, "
				+ "LACO_EVTTYPE=?, LACO_EVTQUALIF=?, EX_CODE=?, ELS_CNUM=?, ELS_LOC_TYP=?, ELS_LOC_EQT=?, "
				+ "ELS_LOC_COD=?, ELS_SIM=?, ELS_IMAGE_CAPTURED=?, ELS_PTZ=?, ELS_ZONE_ID=?, ELS_IR_ID=?, "
				+ "ELS_ST_PT_X=?, ELS_END_PT_X=?, ELS_ST_PT_Y=?, ELS_END_PT_Y=? " + "WHERE ELS_NUM = ?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			int i = 1;
			pstmt.setInt(i++, els.Detector);
			pstmt.setString(i++, els.OtherDetector);
			pstmt.setInt(i++, els.Direction);
			pstmt.setTimestamp(i++, DB_Connection.getDate(els.StartDT));
			pstmt.setTimestamp(i++, DB_Connection.getDate(els.EndDT));

			pstmt.setFloat(i++, els.UpstreamRP);
			pstmt.setFloat(i++, els.DownstreamRP);
			pstmt.setFloat(i++, els.KBUpstreamRP);
			pstmt.setFloat(i++, els.KBDownstreamRP);
			pstmt.setString(i++, els.Comment);

			pstmt.setInt(i++, els.SHDir1);
			pstmt.setInt(i++, els.Lane1Dir1);
			pstmt.setInt(i++, els.Lane2Dir1);
			pstmt.setInt(i++, els.Lane3Dir1);
			pstmt.setInt(i++, els.Lane4Dir1);
			pstmt.setInt(i++, els.Lane5Dir1);
			pstmt.setInt(i++, els.Lane6Dir1);
			pstmt.setInt(i++, els.Lane7Dir1);

			pstmt.setInt(i++, els.SHDir2);
			pstmt.setInt(i++, els.Lane1Dir2);
			pstmt.setInt(i++, els.Lane2Dir2);
			pstmt.setInt(i++, els.Lane3Dir2);
			pstmt.setInt(i++, els.Lane4Dir2);
			pstmt.setInt(i++, els.Lane5Dir2);
			pstmt.setInt(i++, els.Lane6Dir2);
			pstmt.setInt(i++, els.Lane7Dir2);

			pstmt.setInt(i++, els.EventType);
			pstmt.setInt(i++, els.EventQualif);
			pstmt.setLong(i++, els.ExCode);
			pstmt.setLong(i++, els.CauseELS);
			pstmt.setInt(i++, els.LocType);
			pstmt.setString(i++, els.LocEquip);

			pstmt.setString(i++, els.LocCode);
			pstmt.setInt(i++, els.Simulated);
			pstmt.setString(i++, els.CaptureImage);
			pstmt.setString(i++, els.PTZ);
			pstmt.setInt(i++, els.Zone_ID);
			pstmt.setInt(i++, els.IR_ID);

			pstmt.setFloat(i++, els.St_Pt_X);
			pstmt.setFloat(i++, els.End_Pt_X);
			pstmt.setFloat(i++, els.St_Pt_Y);
			pstmt.setFloat(i++, els.End_Pt_Y);

			pstmt.setInt(i++, els.ELSID);

			pstmt.executeUpdate();
			conn.commit();
			if (updatePartner(els) != GlobalVars.RETURN_SUCCESS) {
				log.error("updateELS Failed, updatePartner failed");
				return GlobalVars.RETURN_FAILED;
			}
			if (updateDetail(els) != GlobalVars.RETURN_SUCCESS) {
				log.error("updateELS Failed, updateDetail failed");
				return GlobalVars.RETURN_FAILED;
			}
			if (updateVehInfo(els) != GlobalVars.RETURN_SUCCESS) {
				log.error("updateELS Failed, updateVehInfo failed");
				return GlobalVars.RETURN_FAILED;
			}
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("updateELS Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(rs);
			DB_Connection.close(conn);
		}
	}

	private static int updatePartner(T_ELS els) {
		// Update partner = delete + insert
		if (deleteELSInfo(els.ELSID, PARTNER_TABLE) != GlobalVars.RETURN_SUCCESS)
			return GlobalVars.RETURN_FAILED;
		return insertPartner(els);
	}

	private static int updateVehInfo(T_ELS els) {
		// Update vehicle info = delete + insert
		if (deleteELSInfo(els.ELSID, VEH_INFO_TABLE) != GlobalVars.RETURN_SUCCESS)
			return GlobalVars.RETURN_FAILED;
		return insertVehInfo(els);
	}

	private static int updateDetail(T_ELS els) {
		switch (els.EventType) {
		case GlobalVars.TYPE_Accident:
			return updateAccident(els, T_ELS_AccidentHelper.extract(els.els_type));
		case GlobalVars.TYPE_RoadWork:
			return updateRoadwork(els, T_ELS_RoadworkHelper.extract(els.els_type));
		case GlobalVars.TYPE_VehicleBreakdown:
			return updateVehicleBreakdown(els, T_ELS_VehicleBreakdownHelper.extract(els.els_type));
		case GlobalVars.TYPE_UnattendedVehicle:
			return updateUnattendedVehicle(els, T_ELS_UnattendedVehicleHelper.extract(els.els_type));
		case GlobalVars.TYPE_Weather:
			return updateWeather(els, T_ELS_WeatherHelper.extract(els.els_type));
		case GlobalVars.TYPE_Obstacle:
			return updateObstacle(els, T_ELS_ObstacleHelper.extract(els.els_type));
		case GlobalVars.TYPE_SlowTraffic:
			return updateSlowTraffic(els, T_ELS_SlowTrafficHelper.extract(els.els_type));
		case GlobalVars.TYPE_RoadBlock:
		case GlobalVars.TYPE_Miscellaneous:
		case GlobalVars.TYPE_Diversion:
			return GlobalVars.RETURN_SUCCESS;
		default:
			return GlobalVars.RETURN_FAILED;
		}
	}

	private static int updateAccident(T_ELS els, T_ELS_Accident detail) {
		if (els == null)
			return GlobalVars.RETURN_FAILED;

		if (detail == null)
			return GlobalVars.RETURN_FAILED;

		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "UPDATE ACC_BUF SET "
				+ "LACO_ACCSTATE=?, LACO_ACCTYPE=?, ACC_TYPE_OTHER=?, ACC_KILL=?, ACC_SEINJ=?, "
				+ "ACC_SLINJ=?, ACC_DAM_GOV=?, ACC_DANGERTYPE=?, ACC_DANGEROTHER=?, ACC_REMSHD=? " + "WHERE ELS_NUM=?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			int i = 1;
			pstmt.setInt(i++, detail.RoadState);
			pstmt.setInt(i++, detail.AccType);
			pstmt.setString(i++, detail.AccTypeOther);
			pstmt.setInt(i++, detail.NumKilled);
			pstmt.setInt(i++, detail.NumSeriousInjury);

			pstmt.setInt(i++, detail.NumSlightInjury);
			pstmt.setString(i++, detail.DamageGov);
			pstmt.setInt(i++, detail.AccDangerType);
			pstmt.setString(i++, detail.AccDangerOTher);
			pstmt.setTimestamp(i++, DB_Connection.getDate(detail.DTRemShd));

			pstmt.setInt(i++, els.ELSID);

			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("updateAccident Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int updateRoadwork(T_ELS els, T_ELS_Roadwork detail) {
		if (els == null)
			return GlobalVars.RETURN_FAILED;

		if (detail == null)
			return GlobalVars.RETURN_FAILED;

		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "UPDATE CHA_BUF SET "
				+ "CHA_PERMIT=?, CHA_CONTRACTOR=?, CHA_SUPERVISOR=?, CHA_SUPHP=?, CHA_TYPE=?, "
				+ "CHA_MAINTCOM=?, CHA_REPAIRCOM=?, CHA_TYPEOTHER=? WHERE ELS_NUM=?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			int i = 1;
			pstmt.setString(i++, detail.Permit);
			pstmt.setString(i++, detail.Contractor);
			pstmt.setString(i++, detail.Supervisor);
			pstmt.setString(i++, detail.Handphone);
			pstmt.setInt(i++, detail.RoadworkType);

			pstmt.setString(i++, detail.MaintComment);
			pstmt.setString(i++, detail.RepairComment);
			pstmt.setString(i++, detail.TypeOther);

			pstmt.setInt(i++, els.ELSID);

			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("updateRoadwork Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int updateVehicleBreakdown(T_ELS els, T_ELS_VehicleBreakdown detail) {
		if (els == null)
			return GlobalVars.RETURN_FAILED;

		if (detail == null)
			return GlobalVars.RETURN_FAILED;

		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "UPDATE BRK_BUF SET "
				+ "BRK_TYPE=?, BRK_TYPEOTHER=?, BRK_DANGERTYPE=?, BRK_DANGEROTHER=?, BRK_DAMVEH=?, BRK_REMSHD=? "
				+ "WHERE ELS_NUM=?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			int i = 1;
			pstmt.setInt(i++, detail.BreakType);
			pstmt.setString(i++, detail.BreakTypeOther);
			pstmt.setInt(i++, detail.DangerType);
			pstmt.setString(i++, detail.DangerTypeOther);
			pstmt.setString(i++, detail.DamageVeh);
			pstmt.setTimestamp(i++, DB_Connection.getDate(detail.DTRemShd));

			pstmt.setInt(i++, els.ELSID);

			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("updateVehicleBreakdown Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int updateUnattendedVehicle(T_ELS els, T_ELS_UnattendedVehicle detail) {
		if (els == null)
			return GlobalVars.RETURN_FAILED;

		if (detail == null)
			return GlobalVars.RETURN_FAILED;

		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "UPDATE UNA_BUF SET "
				+ "UNA_VALUABLES=?, UNA_CLEARANCE=?, UNA_TPID=?, UNA_DANGERTYPE=?, UNA_DANGEROTHER=?, "
				+ "UNA_OTHERS=?, UNA_DAMGOV=?, UNA_REMSHD=? " + "WHERE ELS_NUM=?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			int i = 1;
			pstmt.setString(i++, detail.Valuables);
			pstmt.setInt(i++, detail.Clearance);
			pstmt.setString(i++, detail.TPID);
			pstmt.setInt(i++, detail.DangerType);
			pstmt.setString(i++, detail.DangerTypeOther);

			pstmt.setString(i++, detail.Others);
			pstmt.setString(i++, detail.DamGov);
			pstmt.setTimestamp(i++, DB_Connection.getDate(detail.DTRemShd));

			pstmt.setInt(i++, els.ELSID);

			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("updateUnattendedVehicle Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int updateWeather(T_ELS els, T_ELS_Weather detail) {
		if (els == null)
			return GlobalVars.RETURN_FAILED;

		if (detail == null)
			return GlobalVars.RETURN_FAILED;

		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "UPDATE WEA_BUF SET " + "LACO_WEACOND=?, LACO_WEAEVT=?, LACO_OPINION=?, LACO_VISIBILITY=? "
				+ "WHERE ELS_NUM=?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			int i = 1;
			pstmt.setInt(i++, detail.Condition);
			pstmt.setInt(i++, detail.Event);
			pstmt.setInt(i++, detail.Opinion);
			pstmt.setInt(i++, detail.Visibility);

			pstmt.setInt(i++, els.ELSID);

			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("updateWeather Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int updateObstacle(T_ELS els, T_ELS_Obstacle detail) {
		if (els == null)
			return GlobalVars.RETURN_FAILED;

		if (detail == null)
			return GlobalVars.RETURN_FAILED;

		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "UPDATE OBS_BUF SET " + "OBS_TYPE=?, OBS_DATE=?, OBS_OTHER=? " + "WHERE ELS_NUM=?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			int i = 1;
			pstmt.setInt(i++, detail.ObjectType);
			pstmt.setTimestamp(i++, DB_Connection.getDate(detail.RemovalDT));
			pstmt.setString(i++, detail.Other);

			pstmt.setInt(i++, els.ELSID);

			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("updateObstacle Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static int updateSlowTraffic(T_ELS els, T_ELS_SlowTraffic detail) {
		if (els == null)
			return GlobalVars.RETURN_FAILED;

		if (detail == null)
			return GlobalVars.RETURN_FAILED;

		Connection conn = null;
		PreparedStatement pstmt = null;
		final String sql = "UPDATE HVTRAF_BUF SET " + "LACO_HVTSTATE=?, HVT_CUMLENGTH=? " + "WHERE ELS_NUM=?";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);

			int i = 1;
			pstmt.setInt(i++, els.ELSID);
			pstmt.setInt(i++, detail.TrafficState);
			pstmt.setInt(i++, detail.CongestionLength);

			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("updateSlowTraffic Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}
}
