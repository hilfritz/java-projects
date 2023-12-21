package itransport.oim.oie.db.his;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.IR_Accident;
import itransport.IR_Main;
import itransport.IR_Miscellaneous;
import itransport.IR_Obstacle;
import itransport.IR_Partner;
import itransport.IR_PlantFailure;
import itransport.IR_RoadWork;
import itransport.IR_SlowTraffic;
import itransport.IR_Tow;
import itransport.IR_UnattendedVehicle;
import itransport.IR_VehicleBreakdown;
import itransport.IR_Weather;
import itransport.Itpt_IR;
import itransport.oim.oie.ir.IR_Ex;
import itransport.oim.oie.ir.IR_Type_Base;
import itransport.oim.oie.ir.InitIR;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: This class is used to write incident information to tables
 * HIST_IR, HIST_IR_PARTNER, HIST_IR_TOW, HIST_IR_ACC, HIST_IR_RDWK,
 * HIST_IR_UNATTEND_VEH, HIST_IR_BREAKDOWN, HIST_IR_OBSTACLE, HIST_IR_SLOWTRAF
 * and HIST_IR_WEATHER.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author: Wang Dong Yun
 * @version 1.0, 10 Jun 2003
 * 
 *          version 6.18, add FAX_COMMENTS
 * 
 *          History
 * 
 *          ID Date Remarks 900246 29 April 2015 For saving of past congestion
 *          900246 7 May 2015 Additional recording of the congestion (start_time
 *          and end_time)
 */

public class DB_His_IR {
	private static Logger log = Logger.getLogger(DB_His_IR.class);

	// save main IR record
	public static void save(Connection conn, IR_Main irmain) throws SQLException {
		final String ir_query = "insert into dbo.HIST_IR (" + "IR_ID,ELS_ID1,ELS_ID2," + "Tunnel_X,Tunnel_Y,"
				+ "ZONE_ID,TYPE,START_TIME," + "END_TIME,ROAD_NAME,UP_POINT," + "DN_POINT,UP_LINK_ID,DN_LINK_ID,"
				+ "START_X_COOR,START_Y_COOR,END_X_COOR," + "END_Y_COOR,LOC_TYPE,LOC_CODE,"
				+ "LANE_BLOCKAGE,CAM_ID,SOURCE," + "SOURCE_OTH,COMMENTS,DIR," + "CAUSE,LOC_DETAIL,UP_NODE_ID,"
				+ "DN_NODE_ID,UP_NODE_DESC,DN_NODE_DESC," + "DIST_TO_UPNODE,CONGT_STATUS,CONGT_START_TIME,"
				+ "CONGT_END_TIME,Q_END_POINT,Q_END_X_COOR,"
				+ "Q_END_Y_COOR,FAX_COMMENTS,VERI_STATE,DISPATCH_VRS_TIME,DISPATCH_LTM_TIME) values (?,?,?, ?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?,"
				+ "?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?)";

		PreparedStatement pstmt = null;
		try {
			// insert into table HIST_IR
			pstmt = conn.prepareStatement(ir_query);
			int i = 1;
			pstmt.setInt(i++, irmain.IR_ID);
			pstmt.setInt(i++, irmain.ELS_ID1);
			pstmt.setInt(i++, irmain.ELS_ID2);

			pstmt.setDouble(i++, irmain.tunnel_x);
			pstmt.setDouble(i++, irmain.tunnel_y);

			pstmt.setByte(i++, irmain.ZONE_ID);
			pstmt.setByte(i++, irmain.TYPE);
			pstmt.setTimestamp(i++, new Timestamp(irmain.START_TIME));

			pstmt.setTimestamp(i++, new Timestamp(irmain.END_TIME));
			pstmt.setString(i++, irmain.ROAD_NAME);
			pstmt.setFloat(i++, irmain.UP_POINT);

			pstmt.setFloat(i++, irmain.DN_POINT);
			pstmt.setInt(i++, irmain.UP_LINK_ID);
			pstmt.setInt(i++, irmain.DN_LINK_ID);

			pstmt.setDouble(i++, irmain.START_X_COOR);
			pstmt.setDouble(i++, irmain.START_Y_COOR);
			pstmt.setDouble(i++, irmain.END_X_COOR);

			pstmt.setDouble(i++, irmain.END_Y_COOR);
			pstmt.setByte(i++, irmain.LOC_TYPE);
			pstmt.setByte(i++, irmain.LOC_CODE);

			pstmt.setString(i++, irmain.LANE_BLOCKAGE);
			pstmt.setString(i++, irmain.CAM_ID);
			pstmt.setByte(i++, irmain.SOURCE);

			pstmt.setString(i++, irmain.SOURCE_OTH);
			pstmt.setString(i++, irmain.COMMENTS);
			pstmt.setByte(i++, irmain.DIR);

			pstmt.setInt(i++, irmain.CAUSE);
			pstmt.setString(i++, irmain.LOC_DETAIL);
			pstmt.setInt(i++, irmain.UP_NODE_ID);

			pstmt.setInt(i++, irmain.DN_NODE_ID);
			pstmt.setString(i++, irmain.UP_NODE_DESC);
			pstmt.setString(i++, irmain.DN_NODE_DESC);

			pstmt.setInt(i++, irmain.DIST_TO_UPNODE);
			pstmt.setByte(i++, irmain.CONGT_STATUS);
			pstmt.setTimestamp(i++, new Timestamp(irmain.CONGT_START_TIME));

			pstmt.setTimestamp(i++, new Timestamp(irmain.CONGT_END_TIME));
			pstmt.setFloat(i++, irmain.Q_END_POINT);
			pstmt.setDouble(i++, irmain.Q_END_X_COOR);

			pstmt.setDouble(i++, irmain.Q_END_Y_COOR);

			pstmt.setString(i++, irmain.FAX_COMMENTS);

			pstmt.setInt(i++, irmain.VERI_STATE);
			pstmt.setTimestamp(i++, new Timestamp(irmain.DISPATCH_VRS_TIME));
			pstmt.setTimestamp(i++, new Timestamp(irmain.DISPATCH_LTM_TIME));

			pstmt.executeUpdate();
			save(conn, irmain.Partner);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	public static void save(Connection conn, IR_Main irmain, IR_Ex irex) throws SQLException {
		final String ir_query = "insert into dbo.HIST_IR (" + "IR_ID,ELS_ID1,ELS_ID2," + "Tunnel_X,Tunnel_Y,"
				+ "ZONE_ID,TYPE,START_TIME," + "END_TIME,ROAD_NAME,UP_POINT," + "DN_POINT,UP_LINK_ID,DN_LINK_ID,"
				+ "START_X_COOR,START_Y_COOR,END_X_COOR," + "END_Y_COOR,LOC_TYPE,LOC_CODE,"
				+ "LANE_BLOCKAGE,CAM_ID,SOURCE," + "SOURCE_OTH,COMMENTS,DIR," + "CAUSE,LOC_DETAIL,UP_NODE_ID,"
				+ "DN_NODE_ID,UP_NODE_DESC,DN_NODE_DESC," + "DIST_TO_UPNODE,CONGT_STATUS,CONGT_START_TIME,"
				+ "CONGT_END_TIME,Q_END_POINT,Q_END_X_COOR,"
				+ "Q_END_Y_COOR,FAX_COMMENTS,VERI_STATE, DISPATCH_VRS_TIME,DISPATCH_LTM_TIME,DISPLAY_IR_ID, NB_OF_VEH,IMPORTANT, MAX_Q_LENGTH) "
				+ "values (?,?,?, ?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?,"
				+ "?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,? ,?,?,?)";

		PreparedStatement pstmt = null;
		try {
			// insert into table HIST_IR
			pstmt = conn.prepareStatement(ir_query);
			int i = 1;
			pstmt.setInt(i++, irmain.IR_ID);
			pstmt.setInt(i++, irmain.ELS_ID1);
			pstmt.setInt(i++, irmain.ELS_ID2);

			pstmt.setDouble(i++, irmain.tunnel_x);
			pstmt.setDouble(i++, irmain.tunnel_y);

			pstmt.setByte(i++, irmain.ZONE_ID);
			pstmt.setByte(i++, irmain.TYPE);
			pstmt.setTimestamp(i++, new Timestamp(irmain.START_TIME));

			pstmt.setTimestamp(i++, new Timestamp(irmain.END_TIME));
			pstmt.setString(i++, irmain.ROAD_NAME);
			pstmt.setFloat(i++, irmain.UP_POINT);

			pstmt.setFloat(i++, irmain.DN_POINT);
			pstmt.setInt(i++, irmain.UP_LINK_ID);
			pstmt.setInt(i++, irmain.DN_LINK_ID);

			pstmt.setDouble(i++, irmain.START_X_COOR);
			pstmt.setDouble(i++, irmain.START_Y_COOR);
			pstmt.setDouble(i++, irmain.END_X_COOR);

			pstmt.setDouble(i++, irmain.END_Y_COOR);
			pstmt.setByte(i++, irmain.LOC_TYPE);
			pstmt.setByte(i++, irmain.LOC_CODE);

			pstmt.setString(i++, irmain.LANE_BLOCKAGE);
			pstmt.setString(i++, irmain.CAM_ID);
			pstmt.setByte(i++, irmain.SOURCE);

			pstmt.setString(i++, irmain.SOURCE_OTH);
			pstmt.setString(i++, irmain.COMMENTS);
			pstmt.setByte(i++, irmain.DIR);

			pstmt.setInt(i++, irmain.CAUSE);
			pstmt.setString(i++, irmain.LOC_DETAIL);
			pstmt.setInt(i++, irmain.UP_NODE_ID);

			pstmt.setInt(i++, irmain.DN_NODE_ID);
			pstmt.setString(i++, irmain.UP_NODE_DESC);
			pstmt.setString(i++, irmain.DN_NODE_DESC);

			pstmt.setInt(i++, irmain.DIST_TO_UPNODE);
			pstmt.setByte(i++, irmain.CONGT_STATUS);
			pstmt.setTimestamp(i++, new Timestamp(irmain.CONGT_START_TIME));

			pstmt.setTimestamp(i++, new Timestamp(irmain.CONGT_END_TIME));
			pstmt.setFloat(i++, irmain.Q_END_POINT);
			pstmt.setDouble(i++, irmain.Q_END_X_COOR);

			pstmt.setDouble(i++, irmain.Q_END_Y_COOR);

			pstmt.setString(i++, irmain.FAX_COMMENTS);

			pstmt.setInt(i++, irmain.VERI_STATE);
			pstmt.setTimestamp(i++, new Timestamp(irmain.DISPATCH_VRS_TIME));
			pstmt.setTimestamp(i++, new Timestamp(irmain.DISPATCH_LTM_TIME));
			pstmt.setInt(i++, irex.link_ir_id);
			pstmt.setShort(i++, irex.nbOfVehicle);
			pstmt.setBoolean(i++, irex.important);
			pstmt.setFloat(i++, irex.maxqEndPoint);

			pstmt.executeUpdate();

			saveCongestionLengthToHisDB(conn, irmain.IR_ID);

			save(conn, irmain.Partner);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	// 900246: Added for saving historical congestion length
	public static void saveCongestionLengthToHisDB(Connection histConn, int ir_id) throws SQLException {
		Connection opeConn = null;
		PreparedStatement srcPstmt = null;
		PreparedStatement destPstmt = null;
		ResultSet rs = null;

		try {
			opeConn = DB_Connection.getOperationConnection();
			srcPstmt = opeConn.prepareStatement(
					"SELECT DATE_TIME, START_TIME, END_TIME, START_POINT, END_POINT FROM DBO.IR_CONGESTION_LEN WHERE IR_ID = ? ORDER BY DATE_TIME DESC");
			srcPstmt.setInt(1, ir_id);
			rs = srcPstmt.executeQuery();

			destPstmt = histConn.prepareStatement(
					"INSERT INTO DBO.HIST_IR_CONGESTION_LEN (IR_ID,DATE_TIME,START_TIME,END_TIME,START_POINT,END_POINT) VALUES (?,?,?,?,?,?)");
			while (rs.next()) {
				destPstmt.setInt(1, ir_id);
				destPstmt.setTimestamp(2, rs.getTimestamp("DATE_TIME"));
				destPstmt.setTimestamp(3, rs.getTimestamp("START_TIME"));
				destPstmt.setTimestamp(4, rs.getTimestamp("END_TIME"));
				destPstmt.setFloat(5, rs.getFloat("START_POINT"));
				destPstmt.setFloat(6, rs.getFloat("END_POINT"));

				destPstmt.executeUpdate();
			}

			srcPstmt = opeConn.prepareStatement("DELETE FROM DBO.IR_CONGESTION_LEN WHERE IR_ID = ?");
			srcPstmt.setInt(1, ir_id);
			srcPstmt.executeQuery();

		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(srcPstmt);
			DB_Connection.close(opeConn);

			DB_Connection.close(destPstmt);
		}
	}

	public static boolean delete(Connection conn, int ir_id) throws SQLException {
		// deletes the IR from tables HIST_IR and HIST_IR_<type>
		final String sql = "DELETE from dbo.HIST_IR where IR_ID=?";
		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, ir_id);
			return pstmt.execute();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	public static boolean delete(int ir_id) throws SQLException {
		// deletes the IR from tables HIST_IR and HIST_IR_<type>
		Connection conn = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			delete(conn, ir_id);
			return true;
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(conn);
		}
	}

	// save accident to historical database
	public static void save(Connection conn, IR_Accident ir) throws SQLException {
		final String acc_query = "insert into dbo.HIST_IR_ACC (" + "IR_ID,START_TIME,TIME_OF_REMOVAL,"
				+ "ACC_TYPE,ACC_TYPE_OTH,ROAD_STATE," + "FATAL_NO,SERIOUS_NO,SLIGHT_NO,"
				+ "DAMAGE,DANGER_TYPE,DANGER_TYPE_OTH) values (?,?,?, ?,?,?, ?,?,?, ?,?,?)";
		PreparedStatement pstmt = null;
		try {
			// insert into table HIST_IR_ACC
			pstmt = conn.prepareStatement(acc_query);
			int i = 1;
			pstmt.setInt(i++, ir.IR_ID);
			pstmt.setTimestamp(i++, new Timestamp(ir.START_TIME));
			pstmt.setTimestamp(i++, new Timestamp(ir.TIME_OF_REMOVAL));

			pstmt.setByte(i++, ir.ACC_TYPE);
			pstmt.setString(i++, ir.ACC_TYPE_OTH);
			pstmt.setByte(i++, ir.ROAD_STATE);

			pstmt.setInt(i++, ir.FATAL_NO);
			pstmt.setInt(i++, ir.SERIOUS_NO);
			pstmt.setInt(i++, ir.SLIGHT_NO);

			pstmt.setString(i++, ir.DAMAGE);
			pstmt.setByte(i++, ir.DANGER_TYPE);
			pstmt.setString(i++, ir.DANGER_TYPE_OTH);

			pstmt.executeUpdate();
			save(conn, ir.irtow);
			// conn.commit();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	private static void save(Connection conn, IR_Partner[] partner) throws SQLException {
		final String partner_query = "insert into dbo.HIST_PARTNER (" + "IR_ID,NOTIFY_DATE,ARRI_DATE,"
				+ "DEPART_DATE,OFFICER_NAME,VEH_NUM," + "TYPE) values (?,?,?, ?,?,?, ?)";

		PreparedStatement pstmt = null;
		try {
			// insert into HIST_IR_PARTNER
			pstmt = conn.prepareStatement(partner_query);
			for (int k = 0; k < partner.length; k++) {
				int i = 1;
				pstmt.setInt(i++, partner[k].IR_ID);
				pstmt.setTimestamp(i++, new Timestamp(partner[k].NOTIFY_DATE));
				pstmt.setTimestamp(i++, new Timestamp(partner[k].ARRI_DATE));

				pstmt.setTimestamp(i++, new Timestamp(partner[k].DEPART_DATE));
				pstmt.setString(i++, partner[k].OFFICER_NAME);
				pstmt.setString(i++, partner[k].VEH_NUM);

				pstmt.setByte(i++, partner[k].TYPE);
				pstmt.executeUpdate();
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	private static void save(Connection conn, IR_Tow[] tow) throws SQLException {
		final String tow_query = "insert into dbo.HIST_TOW (" + "IR_ID,NOTIFY_DATE,ARRI_DATE,"
				+ "DEPART_DATE,OFFICER_NAME,TOWED_VEH_NO," + "TOWING_VEH_NO,TOWED_VEH_CAT,TOWING_VEH_CAT,"
				+ "TOWING_COMPANY,TC_REPORT_NO,CAR_PARK_NO," + "TOWING_TYPE) values (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?)";

		PreparedStatement pstmt = null;
		try {
			// insert into HIST_IR_TOW
			pstmt = conn.prepareStatement(tow_query);
			for (int k = 0; k < tow.length; k++) {
				int i = 1;
				pstmt.setInt(i++, tow[k].IR_ID);
				pstmt.setTimestamp(i++, new Timestamp(tow[k].NOTIFY_DATE));
				pstmt.setTimestamp(i++, new Timestamp(tow[k].ARRI_DATE));

				pstmt.setTimestamp(i++, new Timestamp(tow[k].DEPART_DATE));
				pstmt.setString(i++, tow[k].OFFICER_NAME);
				pstmt.setString(i++, tow[k].TOWED_VEH_NO);

				pstmt.setString(i++, tow[k].TOWING_VEH_NO);
				pstmt.setByte(i++, tow[k].TOWED_VEH_CAT);
				pstmt.setByte(i++, tow[k].TOWING_VEH_CAT);

				pstmt.setString(i++, tow[k].TOWING_COMPANY);
				pstmt.setString(i++, tow[k].TC_REPORT_NO);
				pstmt.setString(i++, tow[k].CAR_PARK_NO);

				pstmt.setByte(i++, tow[k].TOWING_TYPE);

				pstmt.executeUpdate();
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	// save road work to historical database
	public static void save(Connection conn, IR_RoadWork ir) throws SQLException {
		final String roadwork_query = "insert into dbo.HIST_IR_RDWK (" + "IR_ID,START_TIME,WK_PERMIT_NO,"
				+ "CONTRACT_COMPANY,SITE_SUPER_NAME,SITE_SUPER_NO,"
				+ "RD_WK_TYPE,RD_WK_TYPE_DESC) values (?,?,?, ?,?,?, ?,?)";

		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement(roadwork_query);
			int i = 1;
			pstmt.setInt(i++, ir.IR_ID);
			pstmt.setTimestamp(i++, new Timestamp(ir.START_TIME));
			pstmt.setString(i++, ir.WK_PERMIT_NO);

			pstmt.setString(i++, ir.CONTRACT_COMPANY);
			pstmt.setString(i++, ir.SITE_SUPER_NAME);
			pstmt.setString(i++, ir.SITE_SUPER_NO);

			pstmt.setByte(i++, ir.RD_WK_TYPE);
			pstmt.setString(i++, ir.RD_WK_TYPE_DESC);

			pstmt.executeUpdate();
			// dy
			save(conn, ir.irtow);
			// dy
		} catch (SQLException e) {
			// DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	// save unattened vehicle to historical database
	public static void save(Connection conn, IR_UnattendedVehicle ir) throws SQLException {
		final String un_attended_veh_query = "insert into dbo.HIST_IR_UNATTEND_VEH ("
				+ "IR_ID,START_TIME,TIME_OF_REMOVAL," + "DAMAGE,DANGER_TYPE,DANGER_TYPE_OTH,"
				+ "VALUABLE,CL_BY_TP,CL_TP_OFFICER," + "OTH) values (?,?,?, ?,?,?, ?,?,?, ?)";

		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement(un_attended_veh_query);
			int i = 1;
			// IR_ID,"+
			// "START_TIME,TIME_OF_REMOVAL,DAMAGE,DANGER_TYPE,DANGER_TYPE_OTH,VALUABLE,CL_BY_TP,"+
			// "CL_TP_OFFICER,OTH
			pstmt.setInt(i++, ir.IR_ID);
			pstmt.setTimestamp(i++, new Timestamp(ir.START_TIME));
			pstmt.setTimestamp(i++, new Timestamp(ir.TIME_OF_REMOVAL));

			pstmt.setString(i++, ir.DAMAGE);
			pstmt.setByte(i++, ir.DANGER_TYPE);
			pstmt.setString(i++, ir.DANGER_TYPE_OTH);

			pstmt.setString(i++, ir.VALUABLE);
			pstmt.setByte(i++, ir.CL_BY_TP);
			pstmt.setString(i++, ir.CL_TP_OFFICER);

			pstmt.setString(i++, ir.OTH);

			pstmt.executeUpdate();
			save(conn, ir.irtow);
			// conn.commit();
		} catch (SQLException e) {
			// DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	// store vehicle breakdown to historical database
	public static void save(Connection conn, IR_VehicleBreakdown ir) throws SQLException {
		final String breakdown_query = "insert into dbo.HIST_IR_BREAKDOWN (" + "IR_ID,START_TIME,TIME_OF_REMOVAL,"
				+ "DAMAGE,DANGER_TYPE,DANGER_TYPE_OTH," + "BREAKDOWN_TYPE,BREAKDOWN_TYPE_OTH) "
				+ "values (?,?,?, ?,?,?, ?,?)";

		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement(breakdown_query);
			int i = 1;
			// breakdown_query="insert into HIST_IR_BREAKDOWN (IR_ID,START_TIME,"+
			// "TIME_OF_REMOVAL,DAMAGE,DANGER_TYPE,DANGER_TYPE_OTH,BREAKDOWN_TYPE,BREAKDOWN_TYPE_OTH

			pstmt.setInt(i++, ir.IR_ID);
			pstmt.setTimestamp(i++, new Timestamp(ir.START_TIME));
			pstmt.setTimestamp(i++, new Timestamp(ir.TIME_OF_REMOVAL));

			pstmt.setString(i++, ir.DAMAGE);
			pstmt.setByte(i++, ir.DANGER_TYPE);
			pstmt.setString(i++, ir.DANGER_TYPE_OTH);

			pstmt.setByte(i++, ir.BREAKDOWN_TYPE);
			pstmt.setString(i++, ir.BREAKDOWN_TYPE_OTH);

			pstmt.executeUpdate();
			save(conn, ir.irtow);
			// conn.commit();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	// save obstacle to historical database
	public static void save(Connection conn, IR_Obstacle ir) throws SQLException {
		final String obstacle_query = "insert into dbo.HIST_IR_OBSTACLE (" + "IR_ID,START_TIME,TIME_OF_REMOVAL,"
				+ "OBSTACLE_TYPE,OBSTACLE_TYPE_OTH) " + "values (?,?,?, ?,?)";

		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement(obstacle_query);
			int i = 1;
			// obstacle_query="insert into HIST_IR_OBSTACLE (IR_ID,START_TIME,"+
			// "TIME_OF_REMOVAL,OBSTACLE_TYPE,OBSTACLE_TYPE_OTH

			pstmt.setInt(i++, ir.IR_ID);
			pstmt.setTimestamp(i++, new Timestamp(ir.START_TIME));
			pstmt.setTimestamp(i++, new Timestamp(ir.TIME_OF_REMOVAL));

			pstmt.setShort(i++, ir.OBSTACLE_TYPE);
			pstmt.setString(i++, ir.OBSTACLE_TYPE_OTH);

			pstmt.executeUpdate();
			save(conn, ir.irtow);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	// save slow traffic to historical database
	public static void save(Connection conn, IR_SlowTraffic ir) throws SQLException {
		final String slowtraffic_query = "insert into dbo.HIST_IR_SLOWTRAF (" + "IR_ID,START_TIME,TRAFFIC_STATE,"
				+ "CUMU_CONGT) values (?,?,?, ?)";

		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement(slowtraffic_query);
			int i = 1;
			// slowtraffic_query="insert into HIST_IR_SLOWTRAF (IR_ID,START_TIME,"+
			// "TRAFFIC_STATE,CUMU_CONGT
			pstmt.setInt(i++, ir.IR_ID);
			pstmt.setTimestamp(i++, new Timestamp(ir.START_TIME));
			pstmt.setByte(i++, ir.TRAFFIC_STATE);

			pstmt.setInt(i++, ir.CUMU_CONGT);

			pstmt.executeUpdate();
			// conn.commit();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	// save weather to historical database
	public static void save(Connection conn, IR_Weather ir) throws SQLException {
		final String weather_query = "insert into dbo.HIST_IR_WEATHER (" + "IR_ID,START_TIME,WEATHER_EVENT,"
				+ "WEATHER_DETAIL,OPINION,VISIBILITY) values (" + "?,?,?, ?,?,?)";

		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement(weather_query);
			int i = 1;
			// weather_query="insert into HIST_IR_WEATHER (IR_ID,START_TIME,"+
			// "WEATHER_EVENT,WEATHER_DETAIL,OPINION,VISIBILITY
			pstmt.setInt(i++, ir.IR_ID);
			pstmt.setTimestamp(i++, new Timestamp(ir.START_TIME));
			pstmt.setByte(i++, ir.WEATHER_EVENT);

			pstmt.setByte(i++, ir.WEATHER_DETAIL);
			pstmt.setByte(i++, ir.OPINION);
			pstmt.setByte(i++, ir.VISIBILITY);

			pstmt.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	public static IR_Obstacle getIR_Obstacle(Connection conn, int ir_id) throws SQLException {
		PreparedStatement ps = null;
		ResultSet rs = null;
//		Vector tow = new Vector<Object>();
//		IR_Tow towItem = null;
		final String sql = "select * from dbo.HIST_IR_Obstacle where IR_ID=?";
		try {
			IR_Obstacle obs = new IR_Obstacle();
			// get obstacle information
			ps = conn.prepareStatement(sql);
			ps.setInt(1, ir_id);
			rs = ps.executeQuery();
			if (rs.next()) {
				obs.IR_ID = ir_id;
				obs.START_TIME = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();
				obs.TIME_OF_REMOVAL = GlobalVars.ChangeNull(rs.getTimestamp("TIME_OF_REMOVAL")).getTime();
				obs.OBSTACLE_TYPE = rs.getShort("OBSTACLE_TYPE");
				obs.OBSTACLE_TYPE_OTH = GlobalVars.ChangeNull(rs.getString("OBSTACLE_TYPE_OTH"));
				rs.close();

				// ps =
				// conn.prepareStatement("select * from dbo.HIST_TOW where IR_ID=?");
				// ps.setInt(1, ir_id);
				// rs = ps.executeQuery();
				// while (rs.next()) {
				// towItem = new IR_Tow();
				// towItem.IR_ID = ir_id;
				// towItem.NOTIFY_DATE =
				// GlobalVars.ChangeNull(rs.getTimestamp("NOTIFY_DATE")).getTime();
				// towItem.ARRI_DATE =
				// GlobalVars.ChangeNull(rs.getTimestamp("ARRI_DATE")).getTime();
				// towItem.DEPART_DATE =
				// GlobalVars.ChangeNull(rs.getTimestamp("DEPART_DATE")).getTime();
				//
				// towItem.OFFICER_NAME =
				// GlobalVars.ChangeNull(rs.getString("OFFICER_NAME"));
				// towItem.TOWED_VEH_NO =
				// GlobalVars.ChangeNull(rs.getString("TOWED_VEH_NO"));
				// towItem.TOWING_VEH_NO =
				// GlobalVars.ChangeNull(rs.getString("TOWING_VEH_NO"));
				//
				// towItem.TOWED_VEH_CAT = rs.getByte("TOWED_VEH_CAT");
				// towItem.TOWING_VEH_CAT = rs.getByte("TOWING_VEH_CAT");
				// towItem.TOWING_COMPANY =
				// GlobalVars.ChangeNull(rs.getString("TOWING_COMPANY"));
				//
				// towItem.TC_REPORT_NO =
				// GlobalVars.ChangeNull(rs.getString("TC_REPORT_NO"));
				// towItem.CAR_PARK_NO =
				// GlobalVars.ChangeNull(rs.getString("CAR_PARK_NO"));
				// towItem.TOWING_TYPE = rs.getByte("TOWING_TYPE");
				//
				// tow.add(towItem);
				// }
				// obs.irtow = (IR_Tow[]) tow.toArray(new IR_Tow[0]);
				obs.irtow = getTow(conn, ir_id);
				return obs;
			} else {
				throw new SQLException("No Obstacle Found for IR ID=" + ir_id);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
	}

	// get IR common information
	/**
	 * 
	 * @param conn
	 * @param irID
	 * @return
	 * @throws SQLException
	 * 
	 *                      version 6.18 add FAX_COMMENTS
	 */
	public static IR_Main getIRMain(Connection conn, int irID) throws SQLException {
		PreparedStatement ps = null;
		ResultSet rs = null;
		final String sql = "select * from dbo.HIST_IR where IR_ID=?";
		try {
			IR_Main irmain = new IR_Main();
			// get main IR information
			ps = conn.prepareStatement(sql);
			ps.setInt(1, irID);
			rs = ps.executeQuery();
			// please call rs.next()
			if (rs.next()) {
				irmain.IR_ID = rs.getInt("IR_ID");
				irmain.ELS_ID1 = rs.getInt("ELS_ID1");
				irmain.ELS_ID2 = rs.getInt("ELS_ID2");

				irmain.tunnel_x = rs.getDouble("Tunnel_X");
				irmain.tunnel_y = rs.getDouble("Tunnel_Y");

				irmain.ZONE_ID = rs.getByte("ZONE_ID");
				irmain.TYPE = rs.getByte("TYPE");
				irmain.START_TIME = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();

				irmain.END_TIME = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();
				irmain.ROAD_NAME = GlobalVars.ChangeNull(rs.getString("ROAD_NAME"));
				irmain.UP_POINT = rs.getFloat("UP_POINT");

				irmain.DN_POINT = rs.getFloat("DN_POINT");
				irmain.UP_LINK_ID = rs.getInt("UP_LINK_ID");
				irmain.DN_LINK_ID = rs.getInt("DN_LINK_ID");

				irmain.START_X_COOR = rs.getDouble("START_X_COOR");
				irmain.START_Y_COOR = rs.getDouble("START_Y_COOR");
				irmain.END_X_COOR = rs.getDouble("END_X_COOR");

				irmain.END_Y_COOR = rs.getDouble("END_Y_COOR");
				irmain.LOC_TYPE = rs.getByte("LOC_TYPE");
				irmain.LOC_CODE = rs.getByte("LOC_CODE");

				irmain.LANE_BLOCKAGE = GlobalVars.ChangeNull(rs.getString("LANE_BLOCKAGE"));
				irmain.CAM_ID = GlobalVars.ChangeNull(rs.getString("CAM_ID"));
				irmain.SOURCE = rs.getByte("SOURCE");

				irmain.SOURCE_OTH = GlobalVars.ChangeNull(rs.getString("SOURCE_OTH"));
				irmain.COMMENTS = GlobalVars.ChangeNull(rs.getString("COMMENTS"));
				irmain.DIR = rs.getByte("DIR");

				irmain.CAUSE = rs.getInt("CAUSE");
				irmain.LOC_DETAIL = GlobalVars.ChangeNull(rs.getString("LOC_DETAIL"));
				irmain.UP_NODE_ID = rs.getInt("UP_NODE_ID");

				irmain.DN_NODE_ID = rs.getInt("DN_NODE_ID");
				irmain.UP_NODE_DESC = GlobalVars.ChangeNull(rs.getString("UP_NODE_DESC"));
				irmain.DN_NODE_DESC = GlobalVars.ChangeNull(rs.getString("DN_NODE_DESC"));

				irmain.DIST_TO_UPNODE = rs.getInt("DIST_TO_UPNODE");
				irmain.CONGT_STATUS = rs.getByte("CONGT_STATUS");
				irmain.CONGT_START_TIME = GlobalVars.ChangeNull(rs.getTimestamp("CONGT_START_TIME")).getTime();

				irmain.CONGT_END_TIME = GlobalVars.ChangeNull(rs.getTimestamp("CONGT_END_TIME")).getTime();
				irmain.Q_END_POINT = rs.getFloat("Q_END_POINT");
				irmain.Q_END_X_COOR = rs.getDouble("Q_END_X_COOR");

				irmain.Q_END_Y_COOR = rs.getDouble("Q_END_Y_COOR");

				irmain.FAX_COMMENTS = GlobalVars.ChangeNull(rs.getString("FAX_COMMENTS"));

				irmain.DISPATCH_VRS_TIME = GlobalVars.ChangeNull(rs.getTimestamp("DISPATCH_VRS_TIME")).getTime();
				irmain.DISPATCH_LTM_TIME = GlobalVars.ChangeNull(rs.getTimestamp("DISPATCH_LTM_TIME")).getTime();

				if (irmain.DISPATCH_VRS_TIME != 0)
					irmain.DISPATCHED_VRS = true;
				if (irmain.DISPATCH_LTM_TIME != 0)
					irmain.DISPATCHED_LTM = true;

				DB_Connection.close(rs);
				DB_Connection.close(ps);

				irmain.Partner = getIRPartners(conn, irID);
				return irmain;
			} else {
				throw new SQLException("No IR Main Found For IR ID=" + irID);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
	}

	private static IR_Partner[] getIRPartners(Connection conn, int irID) throws SQLException {
		// get partner information
		List<IR_Partner> mPartnerList = new LinkedList<IR_Partner>();
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {

			ps = conn.prepareStatement("select * from dbo.HIST_PARTNER where IR_ID=?");
			ps.setInt(1, irID);
			rs = ps.executeQuery();
			while (rs.next()) {
				IR_Partner partner = new IR_Partner();

				partner.IR_ID = rs.getInt("IR_ID");
				partner.NOTIFY_DATE = GlobalVars.ChangeNull(rs.getTimestamp("NOTIFY_DATE")).getTime();
				partner.ARRI_DATE = GlobalVars.ChangeNull(rs.getTimestamp("ARRI_DATE")).getTime();

				partner.DEPART_DATE = GlobalVars.ChangeNull(rs.getTimestamp("DEPART_DATE")).getTime();
				partner.OFFICER_NAME = GlobalVars.ChangeNull(rs.getString("OFFICER_NAME"));
				partner.VEH_NUM = GlobalVars.ChangeNull(rs.getString("VEH_NUM"));

				partner.TYPE = rs.getByte("TYPE");

				mPartnerList.add(partner);
			}
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
		return mPartnerList.toArray(new IR_Partner[0]);

	}

	public static IR_UnattendedVehicle getIR_UnattendedVehicle(Connection conn, int ir_id) throws SQLException {
		ResultSet rs = null;
		PreparedStatement ps = null;
		final String query = "select * from dbo.HIST_IR_UNATTEND_VEH where IR_ID = ?";
		try {
			IR_UnattendedVehicle un = new IR_UnattendedVehicle();
			ps = conn.prepareStatement(query);
			ps.setInt(1, ir_id);
			rs = ps.executeQuery();
			if (rs.next()) {
				un.IR_ID = rs.getInt("IR_ID");
				un.START_TIME = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();
				un.TIME_OF_REMOVAL = GlobalVars.ChangeNull(rs.getTimestamp("TIME_OF_REMOVAL")).getTime();

				un.DAMAGE = GlobalVars.ChangeNull(rs.getString("DAMAGE"));
				un.DANGER_TYPE = rs.getByte("DANGER_TYPE");
				un.DANGER_TYPE_OTH = GlobalVars.ChangeNull(rs.getString("DANGER_TYPE_OTH"));

				un.VALUABLE = GlobalVars.ChangeNull(rs.getString("VALUABLE"));
				un.CL_BY_TP = rs.getByte("CL_BY_TP");
				un.CL_TP_OFFICER = GlobalVars.ChangeNull(rs.getString("CL_TP_OFFICER"));

				un.OTH = GlobalVars.ChangeNull(rs.getString("OTH"));

				// get tow
				un.irtow = getTow(conn, ir_id);
				return un;
			} else {
				throw new SQLException("No IR UnattendedVehicle Found For IR ID=" + ir_id);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
	}

	public static IR_Accident getIR_Accident(Connection conn, int ir_id) throws SQLException {
		ResultSet rs = null;
		PreparedStatement ps = null;
		final String query = "select * from dbo.HIST_IR_ACC where IR_ID = ?";
		try {
			IR_Accident mAcc = new IR_Accident();
			ps = conn.prepareStatement(query);
			ps.setInt(1, ir_id);
			rs = ps.executeQuery();
			if (rs.next()) {
				mAcc.IR_ID = rs.getInt("IR_ID");
				mAcc.START_TIME = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();
				mAcc.TIME_OF_REMOVAL = GlobalVars.ChangeNull(rs.getTimestamp("TIME_OF_REMOVAL")).getTime();

				mAcc.ACC_TYPE = rs.getByte("ACC_TYPE");
				mAcc.ACC_TYPE_OTH = GlobalVars.ChangeNull(rs.getString("ACC_TYPE_OTH"));
				mAcc.ROAD_STATE = rs.getByte("ROAD_STATE");

				mAcc.FATAL_NO = rs.getShort("FATAL_NO");
				mAcc.SERIOUS_NO = rs.getShort("SERIOUS_NO");
				mAcc.SLIGHT_NO = rs.getShort("SLIGHT_NO");

				mAcc.DAMAGE = GlobalVars.ChangeNull(rs.getString("DAMAGE"));
				mAcc.DANGER_TYPE = rs.getByte("DANGER_TYPE");
				mAcc.DANGER_TYPE_OTH = GlobalVars.ChangeNull(rs.getString("DANGER_TYPE_OTH"));

				mAcc.irtow = getTow(conn, ir_id);
				return mAcc;
			} else {
				throw new SQLException("No IR Accident Found for IR ID=" + ir_id);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
	}

	public static IR_RoadWork getIR_RoadWork(Connection conn, int ir_id) throws SQLException {
		ResultSet rs = null;
		final String query = "select * from dbo.HIST_IR_RDWK where IR_ID=?";
		PreparedStatement ps = null;
		try {
			// get road work information
			IR_RoadWork mRDWK = new IR_RoadWork();
			ps = conn.prepareStatement(query);
			ps.setInt(1, ir_id);
			rs = ps.executeQuery();
			if (rs.next()) {
				mRDWK.IR_ID = rs.getInt("IR_ID");
				mRDWK.START_TIME = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();
				mRDWK.WK_PERMIT_NO = GlobalVars.ChangeNull(rs.getString("WK_PERMIT_NO"));

				mRDWK.CONTRACT_COMPANY = GlobalVars.ChangeNull(rs.getString("CONTRACT_COMPANY"));
				mRDWK.SITE_SUPER_NAME = GlobalVars.ChangeNull(rs.getString("SITE_SUPER_NAME"));
				mRDWK.SITE_SUPER_NO = GlobalVars.ChangeNull(rs.getString("SITE_SUPER_NO"));

				mRDWK.RD_WK_TYPE = rs.getByte("RD_WK_TYPE");
				mRDWK.RD_WK_TYPE_DESC = GlobalVars.ChangeNull(rs.getString("RD_WK_TYPE_DESC"));

				// no tow
				// dy
				mRDWK.irtow = getTow(conn, ir_id);
				//
				return mRDWK;
			} else {
				throw new SQLException("No IR Roadwork Found for IR ID=" + ir_id);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
	}

	public static IR_VehicleBreakdown getIR_VehicleBreakdown(Connection conn, int ir_id) throws SQLException {
		ResultSet rs = null;
		PreparedStatement ps = null;
		final String query = "select * from dbo.HIST_IR_BREAKDOWN where IR_ID=?";
		try {
			// get vehicle breakdown information
			IR_VehicleBreakdown mBD = new IR_VehicleBreakdown();
			ps = conn.prepareStatement(query);
			ps.setInt(1, ir_id);
			rs = ps.executeQuery();

			if (rs.next()) {
				mBD.IR_ID = rs.getInt("IR_ID");
				mBD.START_TIME = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();
				mBD.TIME_OF_REMOVAL = GlobalVars.ChangeNull(rs.getTimestamp("TIME_OF_REMOVAL")).getTime();

				mBD.DAMAGE = GlobalVars.ChangeNull(rs.getString("DAMAGE"));
				mBD.DANGER_TYPE = rs.getByte("DANGER_TYPE");
				mBD.DANGER_TYPE_OTH = GlobalVars.ChangeNull(rs.getString("DANGER_TYPE_OTH"));

				mBD.BREAKDOWN_TYPE = rs.getByte("BREAKDOWN_TYPE");
				mBD.BREAKDOWN_TYPE_OTH = GlobalVars.ChangeNull(rs.getString("BREAKDOWN_TYPE_OTH"));

				mBD.irtow = getTow(conn, ir_id);
				return mBD;
			} else {
				throw new SQLException("No IR Vehicle Breakdown Found for IR ID=" + ir_id);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
	}

	public static IR_Weather getIR_Weather(Connection conn, int ir_id) throws SQLException {
		ResultSet rs = null;
		PreparedStatement ps = null;
		final String query = "select * from dbo.HIST_IR_WEATHER where IR_ID=?";
		try {
			// get weather information
			IR_Weather weather = new IR_Weather();
			ps = conn.prepareStatement(query);
			ps.setInt(1, ir_id);
			rs = ps.executeQuery();

			if (rs.next()) {
				weather.IR_ID = rs.getInt("IR_ID");
				weather.START_TIME = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();
				weather.WEATHER_EVENT = rs.getByte("WEATHER_EVENT");

				weather.WEATHER_DETAIL = rs.getByte("WEATHER_DETAIL");
				weather.OPINION = rs.getByte("OPINION");
				weather.VISIBILITY = rs.getByte("VISIBILITY");

				return weather;
			} else {
				throw new SQLException("No IR Weather Found for IR ID=" + ir_id);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
	}

	public static IR_SlowTraffic getIR_SlowTraffic(Connection conn, int ir_id) throws SQLException {
		ResultSet rs = null;
		PreparedStatement ps = null;
		final String query = "select * from dbo.HIST_IR_SLOWTRAF where IR_ID=?";

		try {
			// get slow traffic information
			IR_SlowTraffic slow = new IR_SlowTraffic();
			ps = conn.prepareStatement(query);
			ps.setInt(1, ir_id);
			rs = ps.executeQuery();

			if (rs.next()) {
				slow.IR_ID = rs.getInt("IR_ID");
				slow.START_TIME = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();
				slow.TRAFFIC_STATE = rs.getByte("TRAFFIC_STATE");

				slow.CUMU_CONGT = rs.getInt("CUMU_CONGT");
				// no tow
				return slow;
			} else {
				throw new SQLException("No IR Slow Traffic Found for IR ID=" + ir_id);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
	}

	private static IR_Tow[] getTow(Connection conn, int irID) throws SQLException {
		ResultSet rs = null;
		PreparedStatement ps = null;
		List<IR_Tow> towList = new LinkedList<IR_Tow>();
		final String query = "select * from dbo.HIST_TOW where IR_ID=?";
		try {
			ps = conn.prepareStatement(query);
			ps.setInt(1, irID);
			rs = ps.executeQuery();
			while (rs.next()) {
				IR_Tow tow = new IR_Tow();
				tow.IR_ID = rs.getInt("IR_ID");
				tow.NOTIFY_DATE = GlobalVars.ChangeNull(rs.getTimestamp("NOTIFY_DATE")).getTime();
				tow.ARRI_DATE = GlobalVars.ChangeNull(rs.getTimestamp("ARRI_DATE")).getTime();
				tow.DEPART_DATE = GlobalVars.ChangeNull(rs.getTimestamp("DEPART_DATE")).getTime();

				tow.OFFICER_NAME = GlobalVars.ChangeNull(rs.getString("OFFICER_NAME"));
				tow.TOWED_VEH_NO = GlobalVars.ChangeNull(rs.getString("TOWED_VEH_NO"));
				tow.TOWING_VEH_NO = GlobalVars.ChangeNull(rs.getString("TOWING_VEH_NO"));

				tow.TOWED_VEH_CAT = rs.getByte("TOWED_VEH_CAT");
				tow.TOWING_VEH_CAT = rs.getByte("TOWING_VEH_CAT");
				tow.TOWING_COMPANY = GlobalVars.ChangeNull(rs.getString("TOWING_COMPANY"));

				tow.TC_REPORT_NO = GlobalVars.ChangeNull(rs.getString("TC_REPORT_NO"));
				tow.CAR_PARK_NO = GlobalVars.ChangeNull(rs.getString("CAR_PARK_NO"));
				tow.TOWING_TYPE = rs.getByte("TOWING_TYPE");

				towList.add(tow);
			}
			return towList.toArray(new IR_Tow[0]);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
	}

	public static int[] getHisIRID(long start_date, long end_date) {
		// get all ir id whose incident time (start time) fall between
		// start_time and end_time
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String query = "select IR_ID from dbo.HIST_IR where START_TIME>=? and START_TIME<=?";
		int[] irID = null;
		Vector<Integer> rec = new Vector<Integer>();
		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);
			pstmt.setTimestamp(1, new Timestamp(start_date));
			pstmt.setTimestamp(2, new Timestamp(end_date));
			rs = pstmt.executeQuery();
			while (rs.next()) {
				rec.add(new Integer(rs.getInt(1)));
			}
			irID = new int[rec.size()];
			for (int i = 0; i < rec.size(); i++) {
				irID[i] = rec.elementAt(i).intValue();
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return irID;
	}

	public static int getIRIDbyELSID1(long els_id1) throws SQLException {
		final String sql = "SELECT IR_ID FROM dbo.HIST_IR WHERE ELS_ID1=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		int ret = 0;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			st.setLong(1, els_id1);
			rs = st.executeQuery();
			if (rs.next()) {
				ret = rs.getInt("IR_ID");
				return ret;
			} // if(rs.next())
			else {
				throw new SQLException("No IR ID Found for ELS ID1=" + els_id1);
			}
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	public static int getELSDI2byELSID1(long els_id1) throws SQLException {
		final String sql = "SELECT ELS_ID2 FROM dbo.HIST_IR WHERE ELS_ID1=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			st.setLong(1, els_id1);
			rs = st.executeQuery();
			if (rs.next()) {
				return rs.getInt("ELS_ID2");
			} // if(rs.next())
			else {
				throw new SQLException("No ELS ID2 Found for ELS ID1=" + els_id1);
			}
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	public static byte getLocType(int ir_id) throws SQLException {
		final String sql = "SELECT LOC_TYPE FROM dbo.HIST_IR WHERE IR_ID=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		byte ret = 0;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			st.setInt(1, ir_id);
			rs = st.executeQuery();
			if (rs.next()) {
				ret = rs.getByte("LOC_TYPE");
				return ret;
			} // if(rs.next())
			else {
				throw new SQLException("No LOC_TYPE Found for IR ID=" + ir_id);
			}
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	public static int getELSID1byIRID(int ir_id) throws SQLException {
		final String sql = "SELECT ELS_ID1 FROM dbo.HIST_IR WHERE IR_ID=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			st.setInt(1, ir_id);
			rs = st.executeQuery();
			if (rs.next()) {
				return rs.getInt("ELS_ID1");
			} // if(rs.next())
			else {
				throw new SQLException("No ELS ID1 Found for IR ID=" + ir_id);
			}
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	public static int getELSID1byIRID_ST(int ir_id) throws SQLException {
		final String sql = "SELECT ELS_ID1 FROM dbo.HIST_IR WHERE IR_ID=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			st.setInt(1, ir_id);
			rs = st.executeQuery();
			if (rs.next()) {
				return rs.getInt("ELS_ID1");
			} // if(rs.next())
			else {
				throw new SQLException("No ELS ID1 Found for IR ID=" + ir_id);
			}
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	public static void updateELSIDs(int ir_id, long els_id1, long els_id2) throws SQLException {
		final String sql = "UPDATE dbo.HIST_IR SET els_id1=?,els_id2=? WHERE ir_id=?";

		Connection con = null;
		PreparedStatement st = null;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			st.setLong(1, els_id1);
			st.setLong(2, els_id2);
			st.setInt(3, ir_id);
			st.executeUpdate();
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	// dy:
	public static void save(Connection conn, IR_Miscellaneous ir) throws SQLException {

		final String obstacle_query = "insert into dbo.HIST_IR_MISC (IR_ID,MISC_TYPE) values (?,?)";

		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement(obstacle_query);
			int i = 1;
			pstmt.setInt(i++, ir.IR_ID);
			pstmt.setByte(i++, ir.SITUATION_TYPE);

			pstmt.executeUpdate();
			save(conn, ir.irtow);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	// dy

	// public static int deleteMiscellaneous(Connection conn, int ir_id) throws
	// SQLException {
	// }

	//
	// public static int get_Miscellaneous(Connection conn, int ir_id) throws
	// SQLException {
	// }
	//
	// public static int deleteMiscellaneous(Connection conn, int ir_id) throws
	// SQLException {
	// }
	//
	// dy
	public static IR_Miscellaneous getIR_Miscellaneous(Connection conn, int ir_id) throws SQLException {
		PreparedStatement ps = null;
		ResultSet rs = null;
		final String sql = "select * from dbo.HIST_IR_MISC where IR_ID=?";
		try {
			IR_Miscellaneous mMisc = new IR_Miscellaneous();
			ps = conn.prepareStatement(sql);
			ps.setInt(1, ir_id);
			rs = ps.executeQuery();
			if (rs.next()) {
				mMisc.IR_ID = ir_id;
				mMisc.SITUATION_TYPE = rs.getByte("MISC_TYPE");
				rs.close();

				mMisc.irtow = getTow(conn, ir_id);
				return mMisc;
			} else {
				throw new SQLException("No Miscellaneous Found for IR ID=" + ir_id);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
	}

	// dy

	// added for KPE, Sep. 07, 2005, Chen Gang
	public static IR_PlantFailure getIR_PlantFailure(Connection conn, int ir_id) throws SQLException {
		ResultSet rs = null;
		PreparedStatement ps = null;
		final String query = "select IR_ID,START_TIME,FAILURE_TYPE from dbo.HIST_IR_Plant_Failure where IR_ID=?";
		try {
			// get weather information
			IR_PlantFailure pfailure = new IR_PlantFailure();
			ps = conn.prepareStatement(query);
			ps.setInt(1, ir_id);
			rs = ps.executeQuery();
			if (rs.next()) {
				pfailure.IR_ID = ir_id;
				pfailure.START_TIME = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();
				pfailure.failure_type = rs.getShort("FAILURE_TYPE");
				// no tow
				return pfailure;
			} else {
				throw new SQLException("No Record Found For IR ID=" + ir_id);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
	}

	public static void save(Connection conn, IR_PlantFailure ir) throws SQLException {
		final String weather_query = "insert into dbo.HIST_IR_Plant_Failure ("
				+ "IR_ID,START_TIME,FAILURE_TYPE) values (?,?,?)";

		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement(weather_query);
			int i = 1;
			// weather_query="insert into HIST_IR_WEATHER (IR_ID,START_TIME,"+
			// "WEATHER_EVENT,WEATHER_DETAIL,OPINION,VISIBILITY
			pstmt.setInt(i++, ir.IR_ID);
			pstmt.setTimestamp(i++, new Timestamp(ir.START_TIME));
			pstmt.setShort(i++, ir.failure_type);

			pstmt.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	// added for KPE, Sep. 07, 2005--End

	public static Integer[] getHisIRIDByPlatNum(String plat_num, long start_date, long end_date) {
		// get all ir id whose incident time (start time) fall between
		// start_time and end_time
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String query = "SELECT a.IR_ID from dbo.HIST_IR a INNER Join dbo.HIST_TOW b "
				+ "ON a.IR_ID=b.IR_ID WHERE b.TOWED_VEH_NO=? And a.START_TIME>=? and a.START_TIME<=?";

		List<Integer> list = new LinkedList<Integer>();
		try {
			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(query);

			pstmt.setString(1, plat_num);
			pstmt.setTimestamp(2, new Timestamp(start_date));
			pstmt.setTimestamp(3, new Timestamp(end_date));

			rs = pstmt.executeQuery();
			while (rs.next()) {
				list.add(new Integer(rs.getInt(1)));
			}
			return list.toArray(new Integer[0]);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return new Integer[0];
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

//	public static void main(String[] args) {
//		String propertiesFile = args[0];
//		Connection con = null;
//		try {
//			if (!Configs.loadProperties(propertiesFile)) { // properties must be
//															// loaded before
//															// doing anything
//				log.error("Load properties file " + propertiesFile + " failed");
//				System.exit(0);
//			}
//
//			// init database connection before any database operation
//			GlobalVars.initDBPools();
//			// con=DB_Connection.getOperationConnection();
//
//			getELSID1byIRID(1107);
//		} catch (Exception e) {
//			log.error(e);
//		} finally {
//			// DB_Connection.closeOpe(con);
//		}
//	}

	/**
	 * getIRIDbyELSID1_KPE_MCE
	 * 
	 * @param els_id int
	 */
	public static int getIRIDbyELSID1_KPE_MCE(int els_id1) throws SQLException {
		final String sql = "SELECT IR_ID FROM dbo.HIST_IR WHERE ROAD_NAME in ('KPE', 'MCE') and ELS_ID1=? ";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		int ret = 0;
		try {
			con = DB_Connection.getHistoryConnection();
			st = con.prepareStatement(sql);
			st.setLong(1, els_id1);
			rs = st.executeQuery();
			if (rs.next()) {
				ret = rs.getInt("IR_ID");
				return ret;
			} // if(rs.next())
			else {
				throw new SQLException("No IR ID Found for ELS ID1=" + els_id1);
			}
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	public static IR_Ex getIREx(Connection conn, int irId) throws SQLException {
		PreparedStatement ps = null, ps2 = null;
		ResultSet rs = null, rs2 = null;
		final String sql = "select * from dbo.HIST_IR where IR_ID=?";
		try {
			// get main IR information
			ps = conn.prepareStatement(sql);
			ps.setInt(1, irId);
			rs = ps.executeQuery();
			// please call rs.next()
			IR_Ex irEx = new IR_Ex();
			if (rs.next()) {
				irEx.link_ir_id = rs.getInt("DISPLAY_IR_ID");
				irEx.important = rs.getBoolean("IMPORTANT");
				if (rs.getByte("TYPE") != IR_Type_Base.TYPE_Accident)
					irEx.nbOfVehicle = 0;
				else {
					irEx.nbOfVehicle = rs.getShort("NB_OF_VEH");
				}

				irEx.maxqEndPoint = rs.getFloat("MAX_Q_LENGTH");

				DB_Connection.close(rs);
				DB_Connection.close(ps);
			} else {
				throw new SQLException("No IR Found For IR ID=" + irId);
			}
			return irEx;
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			DB_Connection.close(rs2);
			DB_Connection.close(ps2);
		}
	}

	public static Itpt_IR[] getHisSubJunctionIR(Connection conn, int irId) throws Exception {
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<Itpt_IR> list = new ArrayList<Itpt_IR>();
		final String sql = "select * from dbo.HIST_IR where DISPLAY_IR_ID=?";
		try {
			ps = conn.prepareStatement(sql);
			ps.setInt(1, irId);
			rs = ps.executeQuery();
			IR_Main irmain = new IR_Main();
			IR_Ex irEx = new IR_Ex();
			while (rs.next()) {
				irmain.IR_ID = rs.getInt("IR_ID");
				irmain.ELS_ID1 = rs.getInt("ELS_ID1");
				irmain.ELS_ID2 = rs.getInt("ELS_ID2");

				irmain.tunnel_x = rs.getDouble("Tunnel_X");
				irmain.tunnel_y = rs.getDouble("Tunnel_Y");

				irmain.ZONE_ID = rs.getByte("ZONE_ID");
				irmain.TYPE = rs.getByte("TYPE");
				irmain.START_TIME = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();

				irmain.END_TIME = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();
				irmain.ROAD_NAME = GlobalVars.ChangeNull(rs.getString("ROAD_NAME"));
				irmain.UP_POINT = rs.getFloat("UP_POINT");

				irmain.DN_POINT = rs.getFloat("DN_POINT");
				irmain.UP_LINK_ID = rs.getInt("UP_LINK_ID");
				irmain.DN_LINK_ID = rs.getInt("DN_LINK_ID");

				irmain.START_X_COOR = rs.getDouble("START_X_COOR");
				irmain.START_Y_COOR = rs.getDouble("START_Y_COOR");
				irmain.END_X_COOR = rs.getDouble("END_X_COOR");

				irmain.END_Y_COOR = rs.getDouble("END_Y_COOR");
				irmain.LOC_TYPE = rs.getByte("LOC_TYPE");
				irmain.LOC_CODE = rs.getByte("LOC_CODE");

				irmain.LANE_BLOCKAGE = GlobalVars.ChangeNull(rs.getString("LANE_BLOCKAGE"));
				irmain.CAM_ID = GlobalVars.ChangeNull(rs.getString("CAM_ID"));
				irmain.SOURCE = rs.getByte("SOURCE");

				irmain.SOURCE_OTH = GlobalVars.ChangeNull(rs.getString("SOURCE_OTH"));
				irmain.COMMENTS = GlobalVars.ChangeNull(rs.getString("COMMENTS"));
				irmain.DIR = rs.getByte("DIR");

				irmain.CAUSE = rs.getInt("CAUSE");
				irmain.LOC_DETAIL = GlobalVars.ChangeNull(rs.getString("LOC_DETAIL"));
				irmain.UP_NODE_ID = rs.getInt("UP_NODE_ID");

				irmain.DN_NODE_ID = rs.getInt("DN_NODE_ID");
				irmain.UP_NODE_DESC = GlobalVars.ChangeNull(rs.getString("UP_NODE_DESC"));
				irmain.DN_NODE_DESC = GlobalVars.ChangeNull(rs.getString("DN_NODE_DESC"));

				irmain.DIST_TO_UPNODE = rs.getInt("DIST_TO_UPNODE");
				irmain.CONGT_STATUS = rs.getByte("CONGT_STATUS");
				irmain.CONGT_START_TIME = GlobalVars.ChangeNull(rs.getTimestamp("CONGT_START_TIME")).getTime();

				irmain.CONGT_END_TIME = GlobalVars.ChangeNull(rs.getTimestamp("CONGT_END_TIME")).getTime();
				irmain.Q_END_POINT = rs.getFloat("Q_END_POINT");
				irmain.Q_END_X_COOR = rs.getDouble("Q_END_X_COOR");

				irmain.Q_END_Y_COOR = rs.getDouble("Q_END_Y_COOR");

				irmain.FAX_COMMENTS = GlobalVars.ChangeNull(rs.getString("FAX_COMMENTS"));

				irmain.DISPATCH_VRS_TIME = GlobalVars.ChangeNull(rs.getTimestamp("DISPATCH_VRS_TIME")).getTime();
				irmain.DISPATCH_LTM_TIME = GlobalVars.ChangeNull(rs.getTimestamp("DISPATCH_LTM_TIME")).getTime();

				irmain.Partner = getIRPartners(conn, irmain.IR_ID);

				if (irmain.DISPATCH_VRS_TIME != 0)
					irmain.DISPATCHED_VRS = true;
				if (irmain.DISPATCH_LTM_TIME != 0)
					irmain.DISPATCHED_LTM = true;
				irEx.link_ir_id = rs.getInt("DISPLAY_IR_ID");
				irEx.important = rs.getBoolean("IMPORTANT");
				if (rs.getByte("TYPE") != IR_Type_Base.TYPE_Accident)
					irEx.nbOfVehicle = 0;
				else {
					irEx.nbOfVehicle = rs.getShort("NB_OF_VEH");
				}

				irEx.maxqEndPoint = rs.getFloat("MAX_Q_LENGTH");

				org.omg.CORBA.Any ir_type = InitIR.readIRTypeFromHistDB(conn, irmain.TYPE, irmain.IR_ID);
				Itpt_IR ir = new Itpt_IR(irmain, ir_type, irEx.link_ir_id, irEx.important, irEx.nbOfVehicle,
						irEx.maxqEndPoint);
				list.add(ir);
			}
			DB_Connection.close(rs);
			DB_Connection.close(ps);

			return list.toArray(new Itpt_IR[0]);
		} catch (SQLException ex) {
			log.error("DB_His_IR.getHisSubJunctionIR()", ex);
			throw ex;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
	}
}
