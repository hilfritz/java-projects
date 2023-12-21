package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.LinkedList;
import java.util.List;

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
import itransport.oim.oie.ip.IPHandling;
import itransport.oim.oie.ir.IR_Ex;
import itransport.oim.oie.ir.IR_Type_Base;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Draft of OIEngine Framework, implementation of OIEngine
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
 *          version 6.18 add FAX_COMMENTS
 * 
 *          History
 * 
 *          ID Date Remarks 900300 29 April 2015 For saving of congestion 900300
 *          7 May 2015 Additional recording of the congestion (start_time and
 *          end_time)
 */

public class DB_IR {
	private static Logger log = Logger.getLogger(DB_IR.class);

	// save main IR record
	public static int save(Connection conn, IR_Main irmain) throws SQLException {
		final String sql =
				// "insert into dbo.IR(IR_ID) values (?)";
				"insert into dbo.IR (" + "IR_ID,ELS_ID1,ELS_ID2," + "Tunnel_X,Tunnel_Y," + "TEM_AP_STATUS,ZONE_ID,TYPE,"
						+ "START_TIME,ROAD_NAME,UP_POINT," + "DN_POINT,UP_LINK_ID,DN_LINK_ID,"
						+ "DIST_TO_LINK_UPNODE,START_X_COOR,START_Y_COOR," + "END_X_COOR,END_Y_COOR,LOC_TYPE,"
						+ "LOC_CODE,VERI_STATE,LANE_BLOCKAGE," + "CAM_ID,SOURCE,SOURCE_OTH," + "COMMENTS,END_TIME,DIR,"
						+ "CAUSE,LOC_DETAIL,UP_NODE_ID," + "DN_NODE_ID,UP_NODE_DESC,DN_NODE_DESC,"
						+ "UP_NODE_SITE_ID,DN_NODE_SITE_ID,DIST_TO_UPNODE,"
						+ "CONGT_STATUS,CONGT_START_TIME,CONGT_END_TIME,"
						+ "Q_END_POINT,Q_END_X_COOR,Q_END_Y_COOR,FAX_COMMENTS,DISPATCH_VRS_TIME,DISPATCH_LTM_TIME) values (?,?,?, ?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, "
						+ "?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,? ,?,?,?)";

		int ir_id = 0;
		PreparedStatement pstmt = null;
		PreparedStatement pstmt2 = null;
		ResultSet rs = null;
		try {
			if (irmain.IR_ID == 0) { // new incident
				pstmt2 = conn.prepareStatement("select dbo.IR_ID_SEQ.nextval from dual");
				rs = pstmt2.executeQuery();
				rs.next();
				ir_id = rs.getInt(1);
			} else {
				ir_id = irmain.IR_ID;
			}
			pstmt = conn.prepareStatement(sql);
			int i = 1;
			// IR_ID,ELS_ID1,ELS_ID2,IFM_AP_STATUS,"+
			// "ZONE_ID,TYPE,START_TIME,ROAD_NAME,UP_POINT,DN_POINT,UP_LINK_ID,DN_LINK_ID,DIST_TO_LINK_UPNODE,"+
			// "START_X_COOR,START_Y_COOR,END_X_COOR,END_Y_COOR,LOC_TYPE,LOC_CODE,VERI_STATE,LANE_BLOCKAGE,"+
			// "CAM_ID,SOURCE,SOURCE_OTH,COMMENTS,END_TIME,DIR,CAUSE,LOC_DETAIL,UP_NODE_ID,DN_NODE_ID,"+
			// "UP_NODE_DESC,DN_NODE_DESC,UP_NODE_SITE_ID,DN_NODE_SITE_ID,DIST_TO_UPNODE,CONGT_STATUS,"+
			// "CONGT_START_TIME,Q_END_POINT,Q_END_X_COOR,Q_END_Y_COOR
			pstmt.setInt(i++, ir_id);
			pstmt.setInt(i++, irmain.ELS_ID1);
			pstmt.setInt(i++, irmain.ELS_ID2);

			pstmt.setDouble(i++, irmain.tunnel_x);
			pstmt.setDouble(i++, irmain.tunnel_y);

			pstmt.setByte(i++, irmain.TEM_AP_STATUS);
			pstmt.setByte(i++, irmain.ZONE_ID);
			pstmt.setByte(i++, irmain.TYPE);

			pstmt.setTimestamp(i++, new Timestamp(irmain.START_TIME));
			pstmt.setString(i++, irmain.ROAD_NAME);
			pstmt.setFloat(i++, irmain.UP_POINT);

			pstmt.setFloat(i++, irmain.DN_POINT);
			pstmt.setInt(i++, irmain.UP_LINK_ID);
			pstmt.setInt(i++, irmain.DN_LINK_ID);

			pstmt.setFloat(i++, irmain.DIST_TO_LINK_UPNODE);
			pstmt.setDouble(i++, irmain.START_X_COOR);
			pstmt.setDouble(i++, irmain.START_Y_COOR);

			pstmt.setDouble(i++, irmain.END_X_COOR);
			pstmt.setDouble(i++, irmain.END_Y_COOR);
			pstmt.setByte(i++, irmain.LOC_TYPE);

			pstmt.setByte(i++, irmain.LOC_CODE);
			pstmt.setByte(i++, irmain.VERI_STATE);
			pstmt.setString(i++, irmain.LANE_BLOCKAGE);

			pstmt.setString(i++, irmain.CAM_ID);
			pstmt.setByte(i++, irmain.SOURCE);
			pstmt.setString(i++, irmain.SOURCE_OTH);

			pstmt.setString(i++, irmain.COMMENTS);
			pstmt.setTimestamp(i++, new Timestamp(irmain.END_TIME));
			pstmt.setByte(i++, irmain.DIR);

			pstmt.setInt(i++, irmain.CAUSE);
			pstmt.setString(i++, irmain.LOC_DETAIL);
			pstmt.setInt(i++, irmain.UP_NODE_ID);

			pstmt.setInt(i++, irmain.DN_NODE_ID);
			pstmt.setString(i++, irmain.UP_NODE_DESC);
			pstmt.setString(i++, irmain.DN_NODE_DESC);

			pstmt.setInt(i++, irmain.UP_NODE_SITE_ID);
			pstmt.setInt(i++, irmain.DN_NODE_SITE_ID);
			pstmt.setInt(i++, irmain.DIST_TO_UPNODE);

			pstmt.setByte(i++, irmain.CONGT_STATUS);
			pstmt.setTimestamp(i++, new Timestamp(irmain.CONGT_START_TIME));
			pstmt.setTimestamp(i++, new Timestamp(irmain.CONGT_END_TIME));

			pstmt.setFloat(i++, irmain.Q_END_POINT);
			pstmt.setDouble(i++, irmain.Q_END_X_COOR);
			pstmt.setDouble(i++, irmain.Q_END_Y_COOR);

			pstmt.setString(i++, irmain.FAX_COMMENTS);

			pstmt.setTimestamp(i++, new Timestamp(irmain.DISPATCH_VRS_TIME));
			pstmt.setTimestamp(i++, new Timestamp(irmain.DISPATCH_LTM_TIME));

			pstmt.executeUpdate();
			save(conn, irmain.Partner, ir_id);

			return ir_id;
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt2);
			DB_Connection.close(pstmt);
		}
	}

	public static int save(Connection conn, IR_Main irmain, IR_Ex irex) throws SQLException {
		final String sql =
				// "insert into dbo.IR(IR_ID) values (?)";
				"insert into dbo.IR (" + "IR_ID,ELS_ID1,ELS_ID2," // 3
						+ "Tunnel_X,Tunnel_Y," // 2
						+ "TEM_AP_STATUS,ZONE_ID,TYPE," // 3
						+ "START_TIME,ROAD_NAME,UP_POINT," // 3
						+ "DN_POINT,UP_LINK_ID,DN_LINK_ID," // 3
						+ "DIST_TO_LINK_UPNODE,START_X_COOR,START_Y_COOR," // 3
						+ "END_X_COOR,END_Y_COOR,LOC_TYPE," // 3
						+ "LOC_CODE,VERI_STATE,LANE_BLOCKAGE,"// 3
						+ "CAM_ID,SOURCE,SOURCE_OTH,"// 3
						+ "COMMENTS,END_TIME,DIR,"// 3
						+ "CAUSE,LOC_DETAIL,UP_NODE_ID,"// 3
						+ "DN_NODE_ID,UP_NODE_DESC,DN_NODE_DESC,"// 3
						+ "UP_NODE_SITE_ID,DN_NODE_SITE_ID,DIST_TO_UPNODE,"// 3
						+ "CONGT_STATUS,CONGT_START_TIME,CONGT_END_TIME,"// 3
						+ "Q_END_POINT,Q_END_X_COOR,Q_END_Y_COOR,FAX_COMMENTS,DISPATCH_VRS_TIME,DISPATCH_LTM_TIME,DISPLAY_IR_ID,NB_OF_VEH,IMPORTANT,MAX_Q_LENGTH)"// 9
						+ "values (?,?,?, ?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, "
						+ "?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,?, ?,?,? ,?,?,?,?,?,?,?)";

		int ir_id = 0;
		PreparedStatement pstmt = null;
		PreparedStatement pstmt2 = null;
		ResultSet rs = null;
		try {
			if (irmain.IR_ID == 0) { // new incident
				pstmt2 = conn.prepareStatement("select dbo.IR_ID_SEQ.nextval from dual");
				rs = pstmt2.executeQuery();
				rs.next();
				ir_id = rs.getInt(1);
			} else {
				ir_id = irmain.IR_ID;
			}
			pstmt = conn.prepareStatement(sql);
			int i = 1;
			// IR_ID,ELS_ID1,ELS_ID2,IFM_AP_STATUS,"+
			// "ZONE_ID,TYPE,START_TIME,ROAD_NAME,UP_POINT,DN_POINT,UP_LINK_ID,DN_LINK_ID,DIST_TO_LINK_UPNODE,"+
			// "START_X_COOR,START_Y_COOR,END_X_COOR,END_Y_COOR,LOC_TYPE,LOC_CODE,VERI_STATE,LANE_BLOCKAGE,"+
			// "CAM_ID,SOURCE,SOURCE_OTH,COMMENTS,END_TIME,DIR,CAUSE,LOC_DETAIL,UP_NODE_ID,DN_NODE_ID,"+
			// "UP_NODE_DESC,DN_NODE_DESC,UP_NODE_SITE_ID,DN_NODE_SITE_ID,DIST_TO_UPNODE,CONGT_STATUS,"+
			// "CONGT_START_TIME,Q_END_POINT,Q_END_X_COOR,Q_END_Y_COOR
			pstmt.setInt(i++, ir_id);
			pstmt.setInt(i++, irmain.ELS_ID1);
			pstmt.setInt(i++, irmain.ELS_ID2);

			pstmt.setDouble(i++, irmain.tunnel_x);
			pstmt.setDouble(i++, irmain.tunnel_y);

			pstmt.setByte(i++, irmain.TEM_AP_STATUS);
			pstmt.setByte(i++, irmain.ZONE_ID);
			pstmt.setByte(i++, irmain.TYPE);

			pstmt.setTimestamp(i++, new Timestamp(irmain.START_TIME));
			pstmt.setString(i++, irmain.ROAD_NAME);
			pstmt.setFloat(i++, irmain.UP_POINT);

			pstmt.setFloat(i++, irmain.DN_POINT);
			pstmt.setInt(i++, irmain.UP_LINK_ID);
			pstmt.setInt(i++, irmain.DN_LINK_ID);

			pstmt.setFloat(i++, irmain.DIST_TO_LINK_UPNODE);
			pstmt.setDouble(i++, irmain.START_X_COOR);
			pstmt.setDouble(i++, irmain.START_Y_COOR);

			pstmt.setDouble(i++, irmain.END_X_COOR);
			pstmt.setDouble(i++, irmain.END_Y_COOR);
			pstmt.setByte(i++, irmain.LOC_TYPE);

			pstmt.setByte(i++, irmain.LOC_CODE);
			pstmt.setByte(i++, irmain.VERI_STATE);
			pstmt.setString(i++, irmain.LANE_BLOCKAGE);

			pstmt.setString(i++, irmain.CAM_ID);
			pstmt.setByte(i++, irmain.SOURCE);
			pstmt.setString(i++, irmain.SOURCE_OTH);

			pstmt.setString(i++, irmain.COMMENTS);
			pstmt.setTimestamp(i++, new Timestamp(irmain.END_TIME));
			pstmt.setByte(i++, irmain.DIR);

			pstmt.setInt(i++, irmain.CAUSE);
			pstmt.setString(i++, irmain.LOC_DETAIL);
			pstmt.setInt(i++, irmain.UP_NODE_ID);

			pstmt.setInt(i++, irmain.DN_NODE_ID);
			pstmt.setString(i++, irmain.UP_NODE_DESC);
			pstmt.setString(i++, irmain.DN_NODE_DESC);

			pstmt.setInt(i++, irmain.UP_NODE_SITE_ID);
			pstmt.setInt(i++, irmain.DN_NODE_SITE_ID);
			pstmt.setInt(i++, irmain.DIST_TO_UPNODE);

			pstmt.setByte(i++, irmain.CONGT_STATUS);
			pstmt.setTimestamp(i++, new Timestamp(irmain.CONGT_START_TIME));
			pstmt.setTimestamp(i++, new Timestamp(irmain.CONGT_END_TIME));

			pstmt.setFloat(i++, irmain.Q_END_POINT);
			pstmt.setDouble(i++, irmain.Q_END_X_COOR);
			pstmt.setDouble(i++, irmain.Q_END_Y_COOR);

			pstmt.setString(i++, irmain.FAX_COMMENTS);

			pstmt.setTimestamp(i++, new Timestamp(irmain.DISPATCH_VRS_TIME));
			pstmt.setTimestamp(i++, new Timestamp(irmain.DISPATCH_LTM_TIME));

			pstmt.setInt(i++, irex.link_ir_id);
			pstmt.setInt(i++, irex.nbOfVehicle);
			pstmt.setBoolean(i++, irex.important);
			pstmt.setFloat(i++, irex.maxqEndPoint);

			pstmt.executeUpdate();
			save(conn, irmain.Partner, ir_id);

			if (irmain.CONGT_STATUS == 1) {
				saveCongestionLengthChanges(conn, ir_id, irmain.CONGT_START_TIME, irmain.CONGT_END_TIME,
						irmain.UP_POINT, irmain.Q_END_POINT);
			}

			return ir_id;
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt2);
			DB_Connection.close(pstmt);
		}
	}

	// 900300: Added to save the congestion length changes
	private static void saveCongestionLengthChanges(Connection conn, int ir_id, long start_time, long end_time,
			float up_point, float q_end_point) throws SQLException {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {

			/*
			 * Removed as there is no need to compute for the length
			 * 
			 * float congestionLength = Math.abs((up_point - q_end_point)); pstmt = conn.
			 * prepareStatement("SELECT LENGTH FROM (SELECT LENGTH FROM DBO.IR_CONGESTION_LEN WHERE IR_ID = ? ORDER BY DATE_TIME DESC) WHERE ROWNUM = 1"
			 * ); pstmt.setInt(1, ir_id); rs = pstmt.executeQuery();
			 * 
			 * if(rs.next()) { float congestionLengthInDB = rs.getFloat("LENGTH");
			 * if(Math.abs(congestionLength - congestionLengthInDB) < 0.0001) { return; }
			 * 
			 * DB_Connection.close(rs); DB_Connection.close(pstmt);
			 * 
			 * }
			 */

			boolean haveChanges = checkIRCongestionChanges(conn, ir_id, start_time, end_time, up_point, q_end_point);
			if (haveChanges) {
				pstmt = conn.prepareStatement(
						"INSERT INTO DBO.IR_CONGESTION_LEN (IR_ID,DATE_TIME,START_TIME,END_TIME,START_POINT,END_POINT) VALUES (?,?,?,?,?,?)");
				pstmt.setInt(1, ir_id);
				pstmt.setTimestamp(2, new Timestamp(System.currentTimeMillis()));
				pstmt.setTimestamp(3, new Timestamp(start_time));
				pstmt.setTimestamp(4, new Timestamp(end_time));
				pstmt.setFloat(5, up_point);// changed the congestion length to start_point
				pstmt.setFloat(6, q_end_point);// changed the congestion length to start_point
				pstmt.executeUpdate();
			}

		} catch (SQLException ex) {
			throw ex;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
		}

	}

	private static boolean checkIRCongestionChanges(Connection conn, int ir_id, long start_time, long end_time,
			float up_point, float q_end_point) {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean result = true;
		try {
			pstmt = conn.prepareStatement("SELECT COUNT(*) FROM DBO.IR_CONGESTION_LEN WHERE " + "IR_ID=? AND "
					+ "START_TIME=? AND " + "END_TIME=? AND " + "START_POINT=? AND " + "END_POINT=? AND "
					+ "DATE_TIME = (SELECT NVL(MAX(DATE_TIME),SYSDATE) AS DATE_TIME FROM DBO.IR_CONGESTION_LEN WHERE "
					+ "IR_ID=?)");

			pstmt.setInt(1, ir_id);
			pstmt.setTimestamp(2, new Timestamp(start_time));
			pstmt.setTimestamp(3, new Timestamp(end_time));
			pstmt.setFloat(4, up_point);// changed the congestion length to start_point
			pstmt.setFloat(5, q_end_point);// changed the congestion length to start_point
			pstmt.setInt(6, ir_id);

			rs = pstmt.executeQuery();
			if (rs.next()) {
				int count = rs.getInt(1);
				log.debug("Found " + count + " records for IR_ID(" + ir_id + ") when checking IR CongestionChanges");
				result = count == 0;
			}
		} catch (SQLException e) {
			log.error("Error encountered when checking congestion length indicator records.", e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
		}
		return result;
	}

	// set all IFM status from in progress to time out
	public static void setIFM_Status() {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			conn = DB_Connection.getOperationConnection();
			final String sql = "UPDATE dbo.IR SET TEM_AP_STATUS=? WHERE TEM_AP_STATUS=?";
			ps = conn.prepareStatement(sql);
			ps.setByte(1, IPHandling.IP_TIME_OUT);
			ps.setByte(2, IPHandling.IP_REQUEST_IN_PROGRESS);
			ps.executeUpdate();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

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

		try {
			IR_Main irmain = new IR_Main();
			// get main IR information
			ps = conn.prepareStatement("select * from dbo.IR where IR_ID=?");
			ps.setInt(1, irID);
			rs = ps.executeQuery();
			// please call rs.next()

			if (rs.next()) {
				irmain.IR_ID = rs.getInt("IR_ID");
				irmain.ELS_ID1 = rs.getInt("ELS_ID1");
				irmain.ELS_ID2 = rs.getInt("ELS_ID2");

				irmain.tunnel_x = rs.getDouble("Tunnel_X");
				irmain.tunnel_y = rs.getDouble("Tunnel_Y");

				irmain.TEM_AP_STATUS = rs.getByte("TEM_AP_STATUS");
				irmain.ZONE_ID = rs.getByte("ZONE_ID");
				irmain.TYPE = rs.getByte("TYPE");

				irmain.START_TIME = GlobalVars.ChangeNull(rs.getTimestamp("START_TIME")).getTime();
				irmain.ROAD_NAME = GlobalVars.ChangeNull(rs.getString("ROAD_NAME"));
				irmain.UP_POINT = rs.getFloat("UP_POINT");

				irmain.DN_POINT = rs.getFloat("DN_POINT");
				irmain.UP_LINK_ID = rs.getInt("UP_LINK_ID");
				irmain.DN_LINK_ID = rs.getInt("DN_LINK_ID");

				irmain.DIST_TO_UPNODE = rs.getInt("DIST_TO_UPNODE");
				irmain.START_X_COOR = rs.getDouble("START_X_COOR");
				irmain.START_Y_COOR = rs.getDouble("START_Y_COOR");

				irmain.END_X_COOR = rs.getDouble("END_X_COOR");
				irmain.END_Y_COOR = rs.getDouble("END_Y_COOR");
				irmain.LOC_TYPE = rs.getByte("LOC_TYPE");

				irmain.LOC_CODE = rs.getByte("LOC_CODE");
				irmain.VERI_STATE = rs.getByte("VERI_STATE");
				irmain.LANE_BLOCKAGE = GlobalVars.ChangeNull(rs.getString("LANE_BLOCKAGE"));

				irmain.CAM_ID = GlobalVars.ChangeNull(rs.getString("CAM_ID"));
				irmain.SOURCE = rs.getByte("SOURCE");
				irmain.SOURCE_OTH = GlobalVars.ChangeNull(rs.getString("SOURCE_OTH"));

				irmain.COMMENTS = GlobalVars.ChangeNull(rs.getString("COMMENTS"));
				irmain.END_TIME = GlobalVars.ChangeNull(rs.getTimestamp("END_TIME")).getTime();
				irmain.DIR = rs.getByte("DIR");

				irmain.CAUSE = rs.getInt("CAUSE");
				irmain.LOC_DETAIL = GlobalVars.ChangeNull(rs.getString("LOC_DETAIL"));
				irmain.UP_NODE_ID = rs.getInt("UP_NODE_ID");

				irmain.DN_NODE_ID = rs.getInt("DN_NODE_ID");
				irmain.UP_NODE_DESC = GlobalVars.ChangeNull(rs.getString("UP_NODE_DESC"));
				irmain.DN_NODE_DESC = GlobalVars.ChangeNull(rs.getString("DN_NODE_DESC"));

				irmain.UP_NODE_SITE_ID = rs.getInt("UP_NODE_SITE_ID");
				irmain.DN_NODE_SITE_ID = rs.getInt("DN_NODE_SITE_ID");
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

				// get partner information
				List<IR_Partner> mPartnerList = new LinkedList<IR_Partner>();
				ps = conn.prepareStatement("select * from dbo.IR_PARTNER where IR_ID=?");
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
				irmain.Partner = mPartnerList.toArray(new IR_Partner[0]);
				return irmain;
			} else {
				throw new SQLException("IR Not Found for IR ID=" + irID);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
	}

	/**
	 * 
	 * @param conn
	 * @param irID
	 * @return
	 * @throws SQLException
	 * 
	 *                      version 6.18 add FAX_COMMENTS
	 */
	public static IR_Ex getIREx(Connection conn, int irID) throws SQLException {
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			IR_Ex irex = new IR_Ex();
			// get main IR information
			ps = conn.prepareStatement("select * from dbo.IR where IR_ID=?");
			ps.setInt(1, irID);
			rs = ps.executeQuery();
			// please call rs.next()

			if (rs.next()) {
				irex.important = rs.getBoolean("IMPORTANT");
				irex.link_ir_id = rs.getInt("DISPLAY_IR_ID");
				byte type = rs.getByte("TYPE");
				if (type == IR_Type_Base.TYPE_Accident) {
					irex.nbOfVehicle = rs.getShort("NB_OF_VEH");
					// ps2 =
					// conn.prepareStatement("select * from dbo.IR_ACC where IR_ID = ?");
					// ps2.setInt(1, irID);
					// rs2 = ps2.executeQuery();
					// if (rs2.next())
					// irex.nbOfVehicle = rs2.getShort("NB_OF_VEH");
					// else
					// irex.nbOfVehicle = 0;
				} else
					irex.nbOfVehicle = 0;

				irex.maxqEndPoint = rs.getFloat("MAX_Q_LENGTH");

				return irex;
			} else {
				throw new SQLException("IR Not Found for IR ID=" + irID);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
	}

	// delete IR and so all its dependent records (cascade delete in database)
	public static void delete(int ir_id) throws SQLException {
		log.debug("DB_IR.delete() Start For IR ID=" + ir_id);
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement("delete from dbo.IR where IR_ID=?");
			pstmt.setInt(1, ir_id);
			pstmt.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_IR.delete() End For IR ID=" + ir_id);
	}

	public static void deleteAll() {
		log.debug("DB_IR.deleteAll() Start");
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement("delete from dbo.IR");
			pstmt.executeUpdate();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		log.debug("DB_IR.deleteAll() End");
	}

	// save accident to operational database
	public static int save(Connection conn, IR_Accident ir) throws SQLException {
		final String op_acc_query = "insert into dbo.IR_ACC (" + "IR_ID,TIME_OF_REMOVAL,ACC_TYPE,"
				+ "ACC_TYPE_OTH,ROAD_STATE,FATAL_NO," + "SERIOUS_NO,SLIGHT_NO,DAMAGE," + "DANGER_TYPE,DANGER_TYPE_OTH) "
				+ "values (?,?,?, ?,?,?, ?,?,?, ?,?)";

		PreparedStatement pstmt = null;
		int ir_id = ir.IR_ID;
		try {
			// insert into table IR_ACC
			pstmt = conn.prepareStatement(op_acc_query);
			int i = 1;
			// IR_ID,TIME_OF_REMOVAL,ACC_TYPE,"+
			// "ACC_TYPE_OTH,ROAD_STATE,FATAL_NO,SERIOUS_NO,SLIGHT_NO,DAMAGE,DANGER_TYPE,DANGER_TYPE_OTH
			pstmt.setInt(i++, ir_id);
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
			saveTow(conn, ir.irtow, ir_id);
			return ir_id;
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	public static int save(Connection conn, IR_Accident ir, short nbOfVeh) throws SQLException {
		final String op_acc_query = "insert into dbo.IR_ACC (" + "IR_ID,TIME_OF_REMOVAL,ACC_TYPE,"
				+ "ACC_TYPE_OTH,ROAD_STATE,FATAL_NO," + "SERIOUS_NO,SLIGHT_NO,DAMAGE," + "DANGER_TYPE,DANGER_TYPE_OTH) "
				+ "values (?,?,?, ?,?,?, ?,?,?, ?,?)";

		PreparedStatement pstmt = null;
		int ir_id = ir.IR_ID;
		try {
			// insert into table IR_ACC
			pstmt = conn.prepareStatement(op_acc_query);
			int i = 1;
			// IR_ID,TIME_OF_REMOVAL,ACC_TYPE,"+
			// "ACC_TYPE_OTH,ROAD_STATE,FATAL_NO,SERIOUS_NO,SLIGHT_NO,DAMAGE,DANGER_TYPE,DANGER_TYPE_OTH
			pstmt.setInt(i++, ir_id);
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
			saveTow(conn, ir.irtow, ir_id);
			return ir_id;
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	public static IR_Accident getIR_Accident(Connection conn, int ir_id) throws SQLException {
		ResultSet rs = null;
		PreparedStatement ps = null;
		final String query = "select * from dbo.IR_ACC where IR_ID = ?";
		try {
			IR_Accident mAcc = new IR_Accident();
			ps = conn.prepareStatement(query);
			ps.setInt(1, ir_id);
			rs = ps.executeQuery();
			if (rs.next()) {
				mAcc.IR_ID = rs.getInt("IR_ID");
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

				// get ir tow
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

	public static void deleteAcc(Connection conn, int ir_id) throws SQLException {
		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement("delete from dbo.IR_Acc where IR_ID=?");
			pstmt.setInt(1, ir_id);
			pstmt.executeUpdate();
			deleteTow(conn, ir_id);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	private static void save(Connection conn, IR_Partner[] partner, int id) throws SQLException {
		final String sql = "insert into dbo.IR_PARTNER (" + "IR_ID,NOTIFY_DATE,ARRI_DATE,"
				+ "DEPART_DATE,OFFICER_NAME,VEH_NUM," + "TYPE) values (?,?,?, ?,?,?, ?)";

		PreparedStatement pstmt = null;
		try {
			// insert into IR_PARTNER
			pstmt = conn.prepareStatement(sql);
			for (int k = 0; k < partner.length; k++) {
				int i = 1;
				// IR_ID,NOTIFY_DATE,"+
				// "ARRI_DATE,DEPART_DATE,OFFICER_NAME,VEH_NUM,TYPE
				pstmt.setInt(i++, id);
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

	private static void deletePartner(Connection conn, int ir_id) throws SQLException {
		final String sql = "delete from dbo.IR_PARTNER where IR_ID=?";
		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, ir_id);
			pstmt.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	private static void saveTow(Connection conn, IR_Tow[] tow, int id) throws SQLException {
		final String op_tow_query = "insert into dbo.IR_TOW (" + "IR_ID,NOTIFY_DATE,ARRI_DATE,"
				+ "DEPART_DATE,OFFICER_NAME,TOWED_VEH_NO," + "TOWING_VEH_NO,TOWED_VEH_CAT,TOWING_VEH_CAT,"
				+ "TOWING_COMPANY,TC_REPORT_NO,CAR_PARK_NO," + "TOWING_TYPE) values (?,?,?, ?,?,?, ?,?,?, ?,?,?, ?)";

		PreparedStatement pstmt = null;
		try {
			// insert into IR_TOW
			pstmt = conn.prepareStatement(op_tow_query);
			for (int k = 0; k < tow.length; k++) {
				int i = 1;
				// IR_ID,NOTIFY_DATE,ARRI_DATE,"+
				// "DEPART_DATE,OFFICER_NAME,TOWED_VEH_NO,TOWING_VEH_NO,TOWED_VEH_CAT,TOWING_VEH_CAT,"+
				// "TOWING_COMPANY,TC_REPORT_NO,CAR_PARK_NO,TOWING_TYPE
				pstmt.setInt(i++, id);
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

	private static IR_Tow[] getTow(Connection conn, int irID) throws SQLException {
		ResultSet rs = null;
		PreparedStatement ps = null;
		List<IR_Tow> towList = new LinkedList<IR_Tow>();
		final String query = "select * from dbo.IR_TOW where IR_ID=?";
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

	public static void deleteTow(Connection conn, int ir_id) throws SQLException {
		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement("delete from dbo.IR_Tow where IR_ID=?");
			pstmt.setInt(1, ir_id);
			pstmt.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	// dy
	public static int save(Connection conn, IR_Miscellaneous ir) throws SQLException {

		final String op_obstacle_query = "insert into dbo.IR_MISC (IR_ID,MISC_TYPE) values (?,?)";

		PreparedStatement pstmt = null;
		int ir_id = ir.IR_ID;
		try {
			pstmt = conn.prepareStatement(op_obstacle_query);
			int i = 1;
			pstmt.setInt(i++, ir_id);
			pstmt.setByte(i++, ir.SITUATION_TYPE);

			pstmt.executeUpdate();
			saveTow(conn, ir.irtow, ir_id);
			return ir_id;
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	// dy

	// save road work to operational database
	public static int save(Connection conn, IR_RoadWork ir) throws SQLException {

		final String op_roadwork_query = "insert into dbo.IR_RDWK (" + "IR_ID,WK_PERMIT_NO,CONTRACT_COMPANY,"
				+ "SITE_SUPER_NAME,SITE_SUPER_NO,RD_WK_TYPE," + "RD_WK_TYPE_DESC) " + "values (?,?,?, ?,?,?, ?)";

		PreparedStatement pstmt = null;
		int ir_id = ir.IR_ID;
		try {
			pstmt = conn.prepareStatement(op_roadwork_query);
			int i = 1;
			// IR_ID,WK_PERMIT_NO,CONTRACT_COMPANY,"+
			// "SITE_SUPER_NAME,SITE_SUPER_NO,RD_WK_TYPE,RD_WK_TYPE_DESC
			pstmt.setInt(i++, ir_id);
			pstmt.setString(i++, ir.WK_PERMIT_NO);
			pstmt.setString(i++, ir.CONTRACT_COMPANY);

			pstmt.setString(i++, ir.SITE_SUPER_NAME);
			pstmt.setString(i++, ir.SITE_SUPER_NO);
			pstmt.setByte(i++, ir.RD_WK_TYPE);

			pstmt.setString(i++, ir.RD_WK_TYPE_DESC);

			pstmt.executeUpdate();
			// no ir tow for road work
			// dy: to save ir tow
			saveTow(conn, ir.irtow, ir_id);
			// dy
			return ir_id;
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	// dy
	public static IR_Miscellaneous getIR_Miscellaneous(Connection conn, int ir_Id) throws SQLException {
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			IR_Miscellaneous mMisc = new IR_Miscellaneous();
			// get obstacle information
			ps = conn.prepareStatement("select * from dbo.IR_MISC where IR_ID=?");
			ps.setInt(1, ir_Id);
			rs = ps.executeQuery();
			if (rs.next()) {

				mMisc.IR_ID = ir_Id;
				mMisc.SITUATION_TYPE = rs.getByte("MISC_TYPE");
				rs.close();

				// get tow
				mMisc.irtow = getTow(conn, ir_Id);
				return mMisc;
			} else {
				throw new SQLException("No Record Found For IR ID=" + ir_Id);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
	}

	// dy

	public static IR_RoadWork getIR_RoadWork(Connection conn, int ir_id) throws SQLException {
		ResultSet rs = null;
		final String query = "select * from dbo.IR_RDWK where IR_ID=?";
		PreparedStatement ps = null;
		try {
			// get road work information
			IR_RoadWork mRDWK = new IR_RoadWork();
			ps = conn.prepareStatement(query);
			ps.setInt(1, ir_id);
			rs = ps.executeQuery();
			if (rs.next()) {
				mRDWK.IR_ID = rs.getInt("IR_ID");
				mRDWK.WK_PERMIT_NO = GlobalVars.ChangeNull(rs.getString("WK_PERMIT_NO"));
				mRDWK.CONTRACT_COMPANY = GlobalVars.ChangeNull(rs.getString("CONTRACT_COMPANY"));

				mRDWK.SITE_SUPER_NAME = GlobalVars.ChangeNull(rs.getString("SITE_SUPER_NAME"));
				mRDWK.SITE_SUPER_NO = GlobalVars.ChangeNull(rs.getString("SITE_SUPER_NO"));
				mRDWK.RD_WK_TYPE = rs.getByte("RD_WK_TYPE");

				mRDWK.RD_WK_TYPE_DESC = GlobalVars.ChangeNull(rs.getString("RD_WK_TYPE_DESC"));
				// no tow
				// dy: to get ir tow
				mRDWK.irtow = getTow(conn, ir_id);
				// dy
				return mRDWK;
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

	// dy
	public static void deleteMiscellaneous(Connection conn, int ir_id) throws SQLException {
		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement("delete from dbo.IR_MISC where IR_ID=?");
			pstmt.setInt(1, ir_id);
			pstmt.executeUpdate();
			deleteTow(conn, ir_id);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	// dy

	public static void deleteRoadwork(Connection conn, int ir_id) throws SQLException {
		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement("delete from dbo.IR_Rdwk where IR_ID=?");
			pstmt.setInt(1, ir_id);
			pstmt.executeUpdate();
			// no ir tow for road work
			// dy
			deleteTow(conn, ir_id);
			// dy
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	// dy:
	// public static int save(Connection conn, IR_Miscellaneous ir) throws
	// SQLException {
	// }
	//
	// public static int deleteMiscellaneous(Connection conn, int ir_id) throws
	// SQLException {
	// }
	//
	// public static int get_Miscellaneous(Connection conn, int ir_id) throws
	// SQLException {
	// }

	// save unattened vehicle to operational database
	public static int save(Connection conn, IR_UnattendedVehicle ir) throws SQLException {

		final String op_un_attended_veh_query = "insert into dbo.IR_UNATTEND_VEH (" + "IR_ID,TIME_OF_REMOVAL,DAMAGE,"
				+ "DANGER_TYPE,DANGER_TYPE_OTH,VALUABLE," + "CL_BY_TP,CL_TP_OFFICER,OTH) "
				+ "values (?,?,?, ?,?,?, ?,?,?)";

		PreparedStatement pstmt = null;
		int ir_id = ir.IR_ID;
		try {
			pstmt = conn.prepareStatement(op_un_attended_veh_query);
			int i = 1;
			// IR_ID,"+
			// "TIME_OF_REMOVAL,DAMAGE,DANGER_TYPE,DANGER_TYPE_OTH,VALUABLE,CL_BY_TP,CL_TP_OFFICER,OTH
			pstmt.setInt(i++, ir_id);
			pstmt.setTimestamp(i++, new Timestamp(ir.TIME_OF_REMOVAL));
			pstmt.setString(i++, ir.DAMAGE);

			pstmt.setByte(i++, ir.DANGER_TYPE);
			pstmt.setString(i++, ir.DANGER_TYPE_OTH);
			pstmt.setString(i++, ir.VALUABLE);

			pstmt.setByte(i++, ir.CL_BY_TP);
			pstmt.setString(i++, ir.CL_TP_OFFICER);
			pstmt.setString(i++, ir.OTH);

			pstmt.executeUpdate();
			saveTow(conn, ir.irtow, ir_id);
			return ir_id;
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	public static IR_UnattendedVehicle getIR_UnattendedVehicle(Connection conn, int ir_id) throws SQLException {
		ResultSet rs = null;
		PreparedStatement ps = null;
		final String query = "select * from dbo.IR_UNATTEND_VEH where IR_ID = ?";
		try {
			IR_UnattendedVehicle un = new IR_UnattendedVehicle();
			ps = conn.prepareStatement(query);
			ps.setInt(1, ir_id);
			rs = ps.executeQuery();
			if (rs.next()) {
				un.IR_ID = rs.getInt("IR_ID");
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
				throw new SQLException("No Record Found For IR ID=" + ir_id);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
	}

	public static void deleteUnattendVehicle(Connection conn, int ir_id) throws SQLException {
		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement("delete from dbo.IR_Unattend_Veh where IR_ID=?");
			pstmt.setInt(1, ir_id);
			pstmt.executeUpdate();
			deleteTow(conn, ir_id);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	// store vehicle breakdown to operational database
	public static int save(Connection conn, IR_VehicleBreakdown ir) throws SQLException {
		final String op_breakdown_query = "insert into dbo.IR_BREAKDOWN (" + "IR_ID,TIME_OF_REMOVAL,DAMAGE,"
				+ "DANGER_TYPE,DANGER_TYPE_OTH,BREAKDOWN_TYPE," + "BREAKDOWN_TYPE_OTH) values (?,?,?, ?,?,?, ?)";

		PreparedStatement pstmt = null;
		int ir_id = ir.IR_ID;
		try {
			pstmt = conn.prepareStatement(op_breakdown_query);
			int i = 1;
			// breakdown_query="insert into IR_BREAKDOWN (IR_ID,START_TIME,"+
			// "TIME_OF_REMOVAL,DAMAGE,DANGER_TYPE,DANGER_TYPE_OTH,BREAKDOWN_TYPE,BREAKDOWN_TYPE_OTH
			pstmt.setInt(i++, ir_id);
			pstmt.setTimestamp(i++, new Timestamp(ir.TIME_OF_REMOVAL));
			pstmt.setString(i++, ir.DAMAGE);

			pstmt.setByte(i++, ir.DANGER_TYPE);
			pstmt.setString(i++, ir.DANGER_TYPE_OTH);
			pstmt.setByte(i++, ir.BREAKDOWN_TYPE);

			pstmt.setString(i++, ir.BREAKDOWN_TYPE_OTH);

			pstmt.executeUpdate();
			saveTow(conn, ir.irtow, ir_id);
			return ir_id;
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	public static IR_VehicleBreakdown getIR_VehicleBreakdown(Connection conn, int ir_id) throws SQLException {
		ResultSet rs = null;
		PreparedStatement ps = null;
		final String query = "select * from dbo.IR_BREAKDOWN where IR_ID=?";
		try {
			// get vehicle breakdown information
			IR_VehicleBreakdown mBD = new IR_VehicleBreakdown();
			ps = conn.prepareStatement(query);
			ps.setInt(1, ir_id);
			rs = ps.executeQuery();
			if (rs.next()) {
				mBD.IR_ID = rs.getInt("IR_ID");
				mBD.TIME_OF_REMOVAL = GlobalVars.ChangeNull(rs.getTimestamp("TIME_OF_REMOVAL")).getTime();
				mBD.DAMAGE = GlobalVars.ChangeNull(rs.getString("DAMAGE"));

				mBD.DANGER_TYPE = rs.getByte("DANGER_TYPE");
				mBD.DANGER_TYPE_OTH = GlobalVars.ChangeNull(rs.getString("DANGER_TYPE_OTH"));
				mBD.BREAKDOWN_TYPE = rs.getByte("BREAKDOWN_TYPE");

				mBD.BREAKDOWN_TYPE_OTH = GlobalVars.ChangeNull(rs.getString("BREAKDOWN_TYPE_OTH"));

				// get tow
				mBD.irtow = getTow(conn, ir_id);
				return mBD;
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

	public static void deleteBreakdown(Connection conn, int ir_id) throws SQLException {
		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement("delete from dbo.IR_Breakdown where IR_ID=?");
			pstmt.setInt(1, ir_id);
			pstmt.executeUpdate();
			deleteTow(conn, ir_id);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	// save obstacle to operational database
	public static int save(Connection conn, IR_Obstacle ir) throws SQLException {
		final String op_obstacle_query = "insert into dbo.IR_OBSTACLE (" + "IR_ID,TIME_OF_REMOVAL,OBSTACLE_TYPE,"
				+ "OBSTACLE_TYPE_OTH) values (?,?,?, ?)";

		PreparedStatement pstmt = null;
		int ir_id = ir.IR_ID;
		try {
			pstmt = conn.prepareStatement(op_obstacle_query);
			int i = 1;
			// IR_ID,TIME_OF_REMOVAL,"+
			// "OBSTACLE_TYPE,OBSTACLE_TYPE_OTH

			pstmt.setInt(i++, ir_id);
			pstmt.setTimestamp(i++, new Timestamp(ir.TIME_OF_REMOVAL));
			pstmt.setShort(i++, ir.OBSTACLE_TYPE);

			pstmt.setString(i++, ir.OBSTACLE_TYPE_OTH);

			pstmt.executeUpdate();
			saveTow(conn, ir.irtow, ir_id);
			return ir_id;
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
		try {
			IR_Obstacle obs = new IR_Obstacle();
			// get obstacle information
			ps = conn.prepareStatement("select * from dbo.IR_Obstacle where IR_ID=?");
			ps.setInt(1, ir_id);
			rs = ps.executeQuery();
			if (rs.next()) {

				obs.IR_ID = ir_id;
				obs.TIME_OF_REMOVAL = GlobalVars.ChangeNull(rs.getTimestamp("TIME_OF_REMOVAL")).getTime();
				obs.OBSTACLE_TYPE = rs.getShort("OBSTACLE_TYPE");

				obs.OBSTACLE_TYPE_OTH = GlobalVars.ChangeNull(rs.getString("OBSTACLE_TYPE_OTH"));
				rs.close();

				// get tow
				obs.irtow = getTow(conn, ir_id);
				return obs;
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

	public static void deleteObstacle(Connection conn, int ir_id) throws SQLException {
		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement("delete from dbo.IR_Obstacle where IR_ID=?");
			pstmt.setInt(1, ir_id);
			pstmt.executeUpdate();
			deleteTow(conn, ir_id);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	// save slow traffic to operational database
	public static int save(Connection conn, IR_SlowTraffic ir) throws SQLException {
		final String op_slowtraffic_query = "insert into dbo.IR_SLOWTRAF ("
				+ "IR_ID,TRAFFIC_STATE, CUMU_CONGT) values (?,?,?)";

		PreparedStatement pstmt = null;
		int ir_id = ir.IR_ID;
		try {
			pstmt = conn.prepareStatement(op_slowtraffic_query);
			int i = 1;
			// IR_ID,TRAFFIC_STATE,"+
			// "CUMU_CONGT
			pstmt.setInt(i++, ir_id);
			pstmt.setByte(i++, ir.TRAFFIC_STATE);
			pstmt.setInt(i++, ir.CUMU_CONGT);

			pstmt.executeUpdate();
			// no ir tow
			return ir_id;
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	public static IR_SlowTraffic getIR_SlowTraffic(Connection conn, int ir_id) throws SQLException {
		ResultSet rs = null;
		PreparedStatement ps = null;
		final String query = "select * from dbo.IR_SLOWTRAF where IR_ID=?";

		try {
			// get slow traffic information
			IR_SlowTraffic slow = new IR_SlowTraffic();
			ps = conn.prepareStatement(query);
			ps.setInt(1, ir_id);
			rs = ps.executeQuery();
			if (rs.next()) {
				slow.IR_ID = rs.getInt("IR_ID");
				slow.TRAFFIC_STATE = rs.getByte("TRAFFIC_STATE");
				slow.CUMU_CONGT = rs.getInt("CUMU_CONGT");
				// no tow
				return slow;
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

	public static void deleteSlowTraffic(Connection conn, int ir_id) throws SQLException {
		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement("delete from dbo.IR_SlowTraf where IR_ID=?");
			pstmt.setInt(1, ir_id);
			pstmt.executeUpdate();
			// no ir tow
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	// save weather to operational database
	public static int save(Connection conn, IR_Weather ir) throws SQLException {
		final String op_weather_query = "insert into dbo.IR_WEATHER (" + "IR_ID,WEATHER_EVENT,WEATHER_DETAIL,"
				+ "OPINION,VISIBILITY) values (?,?,?, ?,?)";

		PreparedStatement pstmt = null;
		int ir_id = ir.IR_ID;
		try {
			pstmt = conn.prepareStatement(op_weather_query);
			int i = 1;
			// IR_ID,WEATHER_EVENT,"+
			// "WEATHER_DETAIL,OPINION,VISIBILITY
			pstmt.setInt(i++, ir_id);
			pstmt.setByte(i++, ir.WEATHER_EVENT);
			pstmt.setByte(i++, ir.WEATHER_DETAIL);

			pstmt.setByte(i++, ir.OPINION);
			pstmt.setByte(i++, ir.VISIBILITY);

			pstmt.executeUpdate();
			// no ir tow
			return ir_id;
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	public static IR_Weather getIR_Weather(Connection conn, int ir_id) throws SQLException {
		ResultSet rs = null;
		PreparedStatement ps = null;
		final String query = "select * from dbo.IR_WEATHER where IR_ID=?";
		try {
			// get weather information
			IR_Weather weather = new IR_Weather();
			ps = conn.prepareStatement(query);
			ps.setInt(1, ir_id);
			rs = ps.executeQuery();
			if (rs.next()) {
				weather.IR_ID = rs.getInt("IR_ID");
				weather.WEATHER_EVENT = rs.getByte("WEATHER_EVENT");
				weather.WEATHER_DETAIL = rs.getByte("WEATHER_DETAIL");

				weather.OPINION = rs.getByte("OPINION");
				weather.VISIBILITY = rs.getByte("VISIBILITY");
				// no tow
				return weather;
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

	public static void deleteWeather(Connection conn, int ir_id) throws SQLException {
		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement("delete from dbo.IR_Weather where IR_ID=?");
			pstmt.setInt(1, ir_id);
			pstmt.executeUpdate();
			// no ir tow
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	public static int getIRIDbyELSID1(long els_id1) throws SQLException {
		final String sql = "SELECT IR_ID FROM dbo.IR WHERE ELS_ID1=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setLong(1, els_id1);
			rs = st.executeQuery();
			if (rs.next()) {
				return rs.getInt("IR_ID");
			} else {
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

	public static int[] getAllIRID() {
		// get all ir id from current db
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String query = "select IR_ID from dbo.IR";
		List<Integer> list = new LinkedList<Integer>();
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				list.add(new Integer(rs.getInt(1)));
			}
			int[] irIDs = new int[list.size()];
			for (int i = 0; i < irIDs.length; i++) {
				Integer temp = list.remove(0);
				irIDs[i] = temp.intValue();
			}
			return irIDs;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return new int[0];
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static long getELSID1byIRID(int ir_id) throws SQLException {
		final String sql = "SELECT ELS_ID1 FROM dbo.IR WHERE IR_ID=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setInt(1, ir_id);
			rs = st.executeQuery();
			if (rs.next()) {
				return rs.getLong("ELS_ID1");
			} else {
				throw new SQLException("No ELS ID1 Found for ID=" + ir_id);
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

	public static long getELSID1byIRID_ST(int ir_id) throws SQLException {
		final String sql = "SELECT ELS_ID1 FROM dbo.IR WHERE IR_ID=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setInt(1, ir_id);
			rs = st.executeQuery();
			if (rs.next()) {
				return rs.getLong("ELS_ID1");
			} else {
				throw new SQLException("No ELS ID1 Found for ID=" + ir_id);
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
		final String sql = "UPDATE dbo.IR SET els_id1=?,els_id2=? WHERE ir_id=?";

		Connection con = null;
		PreparedStatement st = null;
		try {
			con = DB_Connection.getOperationConnection();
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

	public static void updateIFM_Status(int ir_id, byte ifm_status) throws SQLException {
		final String sql = "UPDATE dbo.IR SET TEM_AP_STATUS=? WHERE ir_id=?";

		Connection con = null;
		PreparedStatement st = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setByte(1, ifm_status);
			st.setInt(2, ir_id);
			st.executeUpdate();
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	public static void updateCauseIRD(int ir_id, int cause_ir) {
		final String sql = "UPDATE dbo.IR SET CAUSE=? WHERE ir_id=?";

		Connection con = null;
		PreparedStatement st = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setInt(1, cause_ir);
			st.setInt(2, ir_id);
			st.executeUpdate();
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	public static boolean exists(int ir_id) throws SQLException {
		// see if the ir_id exists in the table
		final String sql = "SELECT IR_ID FROM dbo.IR WHERE IR_ID=?";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setInt(1, ir_id);
			rs = st.executeQuery();
			if (rs.next()) {
				return true; // yes, there is one record for this ir id
			} else {
				return false;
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

	/**
	 * 
	 * @param con
	 * @param ir_main
	 * @throws SQLException
	 * 
	 *                      version 6.18 add FAX_COMMENTS
	 */
	public static void updateIRMain(Connection con, IR_Main ir_main) throws SQLException {
		// final String sql = "update dbo.IR " +
		// //"IR_ID,"//not change
		// "set ELS_ID1=?,ELS_ID2=?,IFM_AP_STATUS=?," +
		// //"set ZONE_ID=?,"//not change
		// "TYPE=?,START_TIME=?,ROAD_NAME=?," +
		// //"UP_POINT,DN_POINT,UP_LINK_ID,DN_LINK_ID,DIST_TO_LINK_UPNODE,"
		// +//not change
		// //"START_X_COOR,START_Y_COOR,END_X_COOR,END_Y_COOR,"//not change
		// "LOC_TYPE=?,LOC_CODE=?,VERI_STATE=?,LANE_BLOCKAGE=?," +
		// "CAM_ID=?,SOURCE=?,SOURCE_OTH=?,COMMENTS=?,"+
		// "END_TIME=?,DIR=?,CAUSE=?,LOC_DETAIL=?," +
		// //"UP_NODE_ID,DN_NODE_ID,UP_NODE_DESC,DN_NODE_DESC,UP_NODE_SITE_ID,DN_NODE_SITE_ID,DIST_TO_UPNODE,"+
		// "CONGT_STATUS=?,CONGT_START_TIME=?,Q_END_POINT=? where IR_ID=?";
		// //"Q_END_X_COOR,Q_END_Y_COOR)

		final String sql = "update dbo.IR " + "set ELS_ID1=?,  ELS_ID2=?," + "Tunnel_X=?,Tunnel_Y=?,"
				+ " TEM_AP_STATUS=?, ZONE_ID=?, TYPE=?," + // "IR_ID not change
				" START_TIME=?, ROAD_NAME=?, UP_POINT=?," + " DN_POINT=?, UP_LINK_ID=?, DN_LINK_ID=?,"
				+ " DIST_TO_LINK_UPNODE=?, START_X_COOR=?, START_Y_COOR=?," + " END_X_COOR=?, END_Y_COOR=?, LOC_TYPE=?,"
				+ " LOC_CODE=?, VERI_STATE=?, LANE_BLOCKAGE=?," + " CAM_ID=?, SOURCE=?, SOURCE_OTH=?,"
				+ " COMMENTS=?, END_TIME=?, DIR=?," + " CAUSE=?, LOC_DETAIL=?, UP_NODE_ID=?,"
				+ " DN_NODE_ID=?, UP_NODE_DESC=?, DN_NODE_DESC=?,"
				+ " UP_NODE_SITE_ID=?, DN_NODE_SITE_ID=?, DIST_TO_UPNODE=?,"
				+ " CONGT_STATUS=?, CONGT_START_TIME=?, CONGT_END_TIME=?,"
				+ " Q_END_POINT=?, Q_END_X_COOR=?, Q_END_Y_COOR=?, FAX_COMMENTS=?, DISPATCH_VRS_TIME=?, DISPATCH_LTM_TIME=? "
				+ "where IR_ID=?";

		PreparedStatement st = null;
		int i = 1;
		try {
			st = con.prepareStatement(sql);

			st.setInt(i++, ir_main.ELS_ID1);
			st.setInt(i++, ir_main.ELS_ID2);

			st.setDouble(i++, ir_main.tunnel_x);
			st.setDouble(i++, ir_main.tunnel_y);

			st.setByte(i++, ir_main.TEM_AP_STATUS);
			st.setByte(i++, ir_main.ZONE_ID);
			st.setByte(i++, ir_main.TYPE);

			st.setTimestamp(i++, new Timestamp(ir_main.START_TIME));
			st.setString(i++, ir_main.ROAD_NAME);
			st.setFloat(i++, ir_main.UP_POINT);

			st.setFloat(i++, ir_main.DN_POINT);
			st.setInt(i++, ir_main.UP_LINK_ID);
			st.setInt(i++, ir_main.DN_LINK_ID);

			st.setFloat(i++, ir_main.DIST_TO_LINK_UPNODE);
			st.setDouble(i++, ir_main.START_X_COOR);
			st.setDouble(i++, ir_main.START_Y_COOR);

			st.setDouble(i++, ir_main.END_X_COOR);
			st.setDouble(i++, ir_main.END_Y_COOR);
			st.setByte(i++, ir_main.LOC_TYPE);

			st.setByte(i++, ir_main.LOC_CODE);
			st.setByte(i++, ir_main.VERI_STATE);
			st.setString(i++, ir_main.LANE_BLOCKAGE);

			st.setString(i++, ir_main.CAM_ID);
			st.setByte(i++, ir_main.SOURCE);
			st.setString(i++, ir_main.SOURCE_OTH);

			st.setString(i++, ir_main.COMMENTS);
			st.setTimestamp(i++, new Timestamp(ir_main.END_TIME));
			st.setByte(i++, ir_main.DIR);

			st.setInt(i++, ir_main.CAUSE);
			st.setString(i++, ir_main.LOC_DETAIL);
			st.setInt(i++, ir_main.UP_NODE_ID);

			st.setInt(i++, ir_main.DN_NODE_ID);
			st.setString(i++, ir_main.UP_NODE_DESC);
			st.setString(i++, ir_main.DN_NODE_DESC);

			st.setInt(i++, ir_main.UP_NODE_SITE_ID);
			st.setInt(i++, ir_main.DN_NODE_SITE_ID);
			st.setInt(i++, ir_main.DIST_TO_UPNODE);

			st.setByte(i++, ir_main.CONGT_STATUS);
			st.setTimestamp(i++, new Timestamp(ir_main.CONGT_START_TIME));
			st.setTimestamp(i++, new Timestamp(ir_main.CONGT_END_TIME));

			st.setFloat(i++, ir_main.Q_END_POINT);
			st.setDouble(i++, ir_main.Q_END_X_COOR);
			st.setDouble(i++, ir_main.Q_END_Y_COOR);

			st.setString(i++, ir_main.FAX_COMMENTS);

			st.setTimestamp(i++, new Timestamp(ir_main.DISPATCH_VRS_TIME));
			st.setTimestamp(i++, new Timestamp(ir_main.DISPATCH_LTM_TIME));

			st.setInt(i++, ir_main.IR_ID);

			st.executeUpdate();
			// added by wangdy to display more message for update
			log.debug("DB_IR.updateIRMain(), IR_ID=" + ir_main.IR_ID + " and ELS_ID1=" + ir_main.ELS_ID1 + " updated");
			//
			// delete partners first
			deletePartner(con, ir_main.IR_ID);
			// then save new partners
			save(con, ir_main.Partner, ir_main.IR_ID);

			if (ir_main.CONGT_STATUS == 1) {
				saveCongestionLengthChanges(con, ir_main.IR_ID, ir_main.CONGT_START_TIME, ir_main.CONGT_END_TIME,
						ir_main.UP_POINT, ir_main.Q_END_POINT);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(st);
		}
	}

	public static int generateNewIRNumber() throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String sql = "SELECT dbo.IR_ID_SEQ.nextval FROM dual";
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			} else {
				throw new SQLException("Generate IR ID Failed, Database Failure");
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	public static int generateSimulateIRNumber() throws SQLException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		final String sql = "SELECT dbo.IR_SIM_ID_SEQ.nextval FROM dual";
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			} else {
				throw new SQLException("Generate Simulate IR ID Failed, Database Failure");
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	// added for KPE, Sep. 05, 2005, Chen Gang
	public static void deletePlantFailure(Connection conn, int ir_id) throws SQLException {
		PreparedStatement pstmt = null;
		try {
			pstmt = conn.prepareStatement("delete from dbo.IR_Plant_Failure where IR_ID=?");
			pstmt.setInt(1, ir_id);
			pstmt.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	public static int save(Connection conn, IR_PlantFailure ir) throws SQLException {
		final String op_weather_query = "insert into dbo.IR_Plant_Failure (IR_ID,FAILURE_TYPE) values (?,?)";

		PreparedStatement pstmt = null;

		try {
			pstmt = conn.prepareStatement(op_weather_query);
			int i = 1;

			pstmt.setInt(i++, ir.IR_ID);
			pstmt.setShort(i++, ir.failure_type);

			pstmt.executeUpdate();
			// no ir tow
			return ir.IR_ID;
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	public static IR_PlantFailure getIR_PlantFailure(Connection conn, int ir_id) throws SQLException {
		ResultSet rs = null;
		PreparedStatement ps = null;
		final String query = "select FAILURE_TYPE from dbo.IR_Plant_Failure where IR_ID=?";
		try {
			// get weather information
			IR_PlantFailure pfailure = new IR_PlantFailure();
			ps = conn.prepareStatement(query);
			ps.setInt(1, ir_id);
			rs = ps.executeQuery();
			if (rs.next()) {
				pfailure.IR_ID = ir_id;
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

	public static void updateIREx(Connection conn, int irId, IR_Ex irex) throws SQLException {
		final String sql = "update dbo.IR " + "set DISPLAY_IR_ID=?,  NB_OF_VEH=?, IMPORTANT=?, MAX_Q_LENGTH=?"
				+ "where IR_ID=?";
		PreparedStatement st = null;
		int i = 1;
		try {
			st = conn.prepareStatement(sql);
			st.setInt(i++, irex.link_ir_id);
			st.setShort(i++, irex.nbOfVehicle);
			st.setBoolean(i++, irex.important);
			st.setFloat(i++, irex.maxqEndPoint);
			st.setInt(i++, irId);

			st.executeUpdate();
		} catch (SQLException ex) {
			throw ex;
		} finally {
			DB_Connection.close(st);
		}
	}
}
