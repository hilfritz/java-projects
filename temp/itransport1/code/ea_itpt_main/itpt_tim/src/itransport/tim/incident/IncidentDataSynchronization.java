package itransport.tim.incident;

import itransport.DisseIncidentListHolder;
import itransport.StringListHolder;
import itransport.structDisseIncident;
import itransport.tim.TimIncidentSync;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.db.TiHubDBAccess;
import itransport.tim.utils.TiHubConstant;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.apache.log4j.Logger;

public class IncidentDataSynchronization implements Runnable {
	private static final Logger log = Logger
			.getLogger(IncidentDataSynchronization.class);

	@Override
	public void run() {
		// TODO Auto-generated method stub
		sleep(TiHubConstant.getPUB_CCTV_SYNC_INTERVAL() * 60 * 1000);
		while (true) {
			try {
				log.info("Thread for Incident Synchronization wakeup");

				StringListHolder records = new StringListHolder();
				records.value = new String[0];
				boolean result = getDataFromDissem(records)
						&& syncData(records);
				if (result) {
					log.info("Incident Synchronization successed.");
				} else {
					log.warn("Incident Synchronization failed this round. Will retry again after "
							+ TiHubConstant.getPUB_CCTV_SYNC_INTERVAL()
							+ " minutes.");
				}

				sleep(TiHubConstant.getPUB_CCTV_SYNC_INTERVAL() * 60 * 1000);
			} catch (Exception e) {
				log.error(
						"Error during synchronizing of Incident data",
						e);
			}
		}
	}

	private boolean getDataFromDissem(StringListHolder records) {
		boolean corbaResult = true;
		if (TiHubCommonCorba.getDISSServer() != null) {
			try {
				log.info("start DD_GetDissemFullIRList");
				corbaResult = TiHubCommonCorba.getDISSServer()
						.DD_GetDissemFullIRList(records);
				log.info("end DD_GetPubCCTVInfo: corbaResult=" + corbaResult);
			} catch (Exception ex) {
				log.error(
						"Error in IncidentDataSynchronization.getDataFromDissem",
						ex);
				TiHubCommonCorba.setDISSServer(null);
				corbaResult = false;
			}
		} else {
			log.info("Unable to call DD_GetDissemFullIRList, CORBA Down");
			corbaResult = false;
		}
		return corbaResult;
	}

	private boolean syncData(StringListHolder records) {
		for (int i = 0; i < records.value.length; i++) {
			structDisseIncident ir = checkHistDB(records.value[i]);
			if (ir != null) {
				log.info("To Update Ir :" + ir.id);
				TimIncidentSync incidentSync = new TimIncidentSync();
				incidentSync.sendSyncData(ir);
			}
		}
		return true;
	}

	private structDisseIncident checkHistDB(String records) {
		log.info("To Update Ir :" + records);
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		structDisseIncident irmain = new structDisseIncident();
		try {
			conn = TiHubDBAccess.getHistConnection();

			if (records != null) {
				psmt = conn
						.prepareStatement("SELECT * FROM dbo.HIST_IR WHERE IR_ID=? and END_TIME IS NOT NULL");

				psmt.setInt(1, Integer.parseInt(records));
				rs = psmt.executeQuery();
				if (rs.next()) {
					irmain.id = rs.getInt("IR_ID");

					irmain.tunnel_x = rs.getDouble("Tunnel_X");
					irmain.tunnel_y = rs.getDouble("Tunnel_Y");

					irmain.zone_id = rs.getByte("ZONE_ID");
					irmain.type = rs.getByte("TYPE");
					irmain.sdt_date = ChangeNull(rs.getTimestamp("START_TIME"))
							.getTime();

					irmain.edt_date = ChangeNull(rs.getTimestamp("END_TIME"))
							.getTime();
					irmain.road_name = ChangeNull(rs.getString("ROAD_NAME"));
					irmain.up_point = rs.getFloat("UP_POINT");

					irmain.dn_point = rs.getFloat("DN_POINT");
					irmain.up_link_id = rs.getInt("UP_LINK_ID");
					irmain.dn_link_id = rs.getInt("DN_LINK_ID");

					irmain.start_x_coor = rs.getDouble("START_X_COOR");
					irmain.start_y_coor = rs.getDouble("START_Y_COOR");
					irmain.end_x_coor = rs.getDouble("END_X_COOR");

					irmain.end_y_coor = rs.getDouble("END_Y_COOR");
					irmain.loc_type = rs.getByte("LOC_TYPE");
					irmain.loc_code = rs.getByte("LOC_CODE");

					irmain.lane_blockage = ChangeNull(rs
							.getString("LANE_BLOCKAGE"));
					irmain.cam_id = ChangeNull(rs.getString("CAM_ID"));
					irmain.source = rs.getByte("SOURCE");

					irmain.other_source = ChangeNull(rs.getString("SOURCE_OTH"));
					irmain.comments = ChangeNull(rs.getString("COMMENTS"));
					irmain.dir = rs.getByte("DIR");

					irmain.cause = rs.getInt("CAUSE");
					irmain.loc_detail = ChangeNull(rs.getString("LOC_DETAIL"));
					irmain.up_node_id = rs.getInt("UP_NODE_ID");

					irmain.dn_node_id = rs.getInt("DN_NODE_ID");
					irmain.up_node_desc = ChangeNull(rs
							.getString("UP_NODE_DESC"));
					irmain.dn_node_desc = ChangeNull(rs
							.getString("DN_NODE_DESC"));

					irmain.dist_to_upnode = rs.getInt("DIST_TO_UPNODE");
					irmain.congt_status = rs.getByte("CONGT_STATUS") == 1 ? true
							: false;
					irmain.congt_sdt_date = ChangeNull(
							rs.getTimestamp("CONGT_START_TIME")).getTime();

					irmain.congt_edt_date = ChangeNull(
							rs.getTimestamp("CONGT_END_TIME")).getTime();
					irmain.q_end_point = rs.getFloat("Q_END_POINT");
					irmain.q_end_x_coor = rs.getDouble("Q_END_X_COOR");

					irmain.q_end_y_coor = rs.getDouble("Q_END_Y_COOR");
					irmain.veri_state = (byte) rs.getInt("VERI_STATE");
					irmain.fax_comments = ChangeNull(rs
							.getString("FAX_COMMENTS"));

					irmain.dispatch_vrs = ChangeNull(
							rs.getTimestamp("DISPATCH_VRS_TIME")).getTime();
					irmain.dispatch_ltm = ChangeNull(
							rs.getTimestamp("DISPATCH_LTM_TIME")).getTime();
					irmain.important = rs.getBoolean("IMPORTANT") == true ? 0
							: 1;
					if (rs.getByte("TYPE") != 0)
						irmain.nb_of_veh = 0;
					else {
						irmain.nb_of_veh = rs.getShort("NB_OF_VEH");
					}
					irmain.max_q_length=0;
					irmain.up_site_id=0;
					irmain.dn_site_id=0;
					irmain.dist_to_link_upnode =0;
					irmain.display_link_id = 0;
					irmain.slight_no=0;
					irmain.fatal_no=0;
					irmain.serious_no=0;
					irmain.type_detail=0;
					irmain.time_of_removal=0;
					
				}
				log.info("Select " + records
						+ " from hist ir and end date is not null");
			} else {
				log.info("No records from hist ir ");
			}
		} catch (Exception ex) {
			log.error("Error in IncidentDataSynchronization.checkHistDB", ex);

			try {
				conn.rollback();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(psmt);
			TiHubDBAccess.closeHIS(conn);
		}

		return irmain;
	}

	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	private void sleep(long milliseconds) {
		try {
			Thread.sleep(milliseconds);
		} catch (Exception ex) {
			log.error(ex);
		}
	}

	private java.sql.Timestamp ChangeNull(java.sql.Timestamp value) {
		return value == null ? new java.sql.Timestamp(0L) : value;
	}

	public static String ChangeNull(String value) {
		return value == null ? "" : value;
	}
}
