package itransport.oim.intf.rimsro;

import itransport.structApplicationroaddetail;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;


import org.apache.log4j.Logger;

public class ERMSApplicationRoadDetailThread implements Runnable {

	private static Logger log = Logger
			.getLogger(ERMSApplicationRoadDetailThread.class);
	private static final int CONST_MAX_CONNECTION_TRY = 30;
	private static final int CONST_CONNECTION_FAIL_SLEEP_INTERVAL = 1 * 1000;

	private DB_Handler _approaddetail_db_agent;

	// Try Max 30 times , 1 second each.
	// This setting because there will be a new thread created every 1 minute,
	// and we dont want to have multiple object requesting at one time.

	/**
	 * Start a new Application Road Detail Retrieving Thread for eRMS.
	 * 
	 * @param approaddetail_db_agent
	 *            Created by Caller, but closed by ERMSApplicationRoadDetailThread
	 *            class.
	 */
	private ERMSApplicationRoadDetailThread( DB_Handler approaddetail_db_agent) 
	{
		this.set_approaddetail_db_agent(approaddetail_db_agent);
	}

	/**
	 * Start a new Application Road Detail Retrieving Thread for RIMSRO.
	 * (*eRMS ERMSApplicationRoadDetailThread object creation of is handled by this
	 * function.)
	 * 
	 * @param approaddetail_db_agent
	 *            Created by Caller, but closed by ERMSApplicationRoadDetailThread
	 *            class.
	 */
	public static void start(DB_Handler approaddetail_db_agent) 
	{
		new Thread( new ERMSApplicationRoadDetailThread(approaddetail_db_agent) ).start();
	}

	public void set_approaddetail_db_agent(	DB_Handler approaddetail_db_agent) 
	{
		this._approaddetail_db_agent = approaddetail_db_agent;
	}

	@Override
	public void run() 
	{
		log.info("Started eRMS Application Road Detail Retrival Process...");
		
		// Ensure DB Connection can be established and establish it...
		boolean DBConnectionSecured = ensureDBConnection(this._approaddetail_db_agent);
		if (!DBConnectionSecured) {
			log.info("Connection cannot secured! End ERMSApplicationRoadDetailThread thread...");
			return;
		}

		try {
			structApplicationroaddetail[] appRoadDetails = getAppRoadDetails();
			
			log.info("Application Road Details - Sending "+appRoadDetails.length+" records to OIE.");
			RIMSROInterface._intf.ERMS_Application_Road_Details(appRoadDetails);
		} catch (Exception e) {
			log.error(
					"ERMSApplicationRoadDetailThread Error while retrieving information from DB.",
					e);
		} finally {
			this._approaddetail_db_agent.disconnt();
		}

		log.info("Ended Application Road Detail Retrival Process...");
	}

	private structApplicationroaddetail[] getAppRoadDetails() throws SQLException 
	{
		
		List<structApplicationroaddetail> approaddetails = new ArrayList<structApplicationroaddetail>();
		

		ResultSet rs;
		String strQuery = 
				"SELECT " +
					"APPLICATION_ROAD_DETAILS.APP_ID_NUM 		AS APP_ID_NUM, " +
					"APPLICATION_ROAD_DETAILS.RD_NAM			AS RD_NAM, " +
					"APPLICATION_ROAD_DETAILS.RD_CD				AS RD_CD, " +
					"APPLICATION_ROAD_DETAILS.RD_LOC_FR_TXT		AS RD_LOC_FR_TXT, " +
					"APPLICATION_ROAD_DETAILS.RD_LOC_TO_TXT 	AS RD_LOC_TO_TXT, " +
					"APPLICATION_ROAD_DETAILS.EST_CMNCE_DT 		AS EST_CMNCE_DT, " +
					"APPLICATION_ROAD_DETAILS.EST_CMPL_DT		AS EST_CMPL_DT, " +
					"APPLICATION_ROAD_DETAILS.WRK_LOC_CD 		AS WRK_LOC_CD, " +
					"APPLICATION_ROAD_DETAILS.WRK_LOC_DESC_TXT 	AS WRK_LOC_DESC_TXT " +
				"FROM APPLICATION_ROAD_DETAILS "+
				"ORDER BY " +
					"APPLICATION_ROAD_DETAILS.APP_ID_NUM";
		log.info(strQuery);

		rs = this._approaddetail_db_agent
				.execWithStatementRelease(strQuery);
		while (rs.next()) {
			try {
				String app_id_num 			= resetNullString(rs.getString("APP_ID_NUM"));
				String rd_nam			 	= resetNullString(rs.getString("RD_NAM"));
				String rd_cd				= resetNullString(rs.getString("RD_CD"));
				String rd_loc_fr_txt		= resetNullString(rs.getString("RD_LOC_FR_TXT"));
				String rd_loc_to_txt		= resetNullString(rs.getString("RD_LOC_TO_TXT"));				
				long est_cmnce_dt	 		= getWithDefaultTimestamp(rs.getTimestamp("EST_CMNCE_DT")).getTime();
				long est_cmpl_dt			= getWithDefaultTimestamp(rs.getTimestamp("EST_CMPL_DT")).getTime();
				String wrk_loc_cd			= resetNullString(rs.getString("WRK_LOC_CD"));
				String wrk_loc_desc_txt		= resetNullString(rs.getString("WRK_LOC_DESC_TXT"));
				
				
				structApplicationroaddetail objAppRoadDetail = new structApplicationroaddetail();
				
				
				objAppRoadDetail.app_id_num 		= app_id_num;
				objAppRoadDetail.rd_nam 			= rd_nam;
				objAppRoadDetail.rd_cd 				= rd_cd;
				objAppRoadDetail.rd_loc_fr_txt 		= rd_loc_fr_txt;
				objAppRoadDetail.rd_loc_to_txt 		= rd_loc_to_txt;
				objAppRoadDetail.est_cmnce_dt 		= est_cmnce_dt;
				objAppRoadDetail.est_cmpl_dt 		= est_cmpl_dt;
				objAppRoadDetail.wrk_loc_cd 		= wrk_loc_cd;
				objAppRoadDetail.wrk_loc_desc_txt 	= wrk_loc_desc_txt;
				
				approaddetails.add(objAppRoadDetail);
				

			} catch (SQLException e) {
				log.error("Error while retrieving information from SQL ResultSet.");
			}
		}

		log.info("Application Road Details - Retrieved "+approaddetails.size()+" records from DB.");
				
		return approaddetails.toArray(new structApplicationroaddetail[0]);
	}

	private boolean ensureDBConnection(DB_Handler db_agent) {
		for (int i = 1; i <= CONST_MAX_CONNECTION_TRY; i++) {
			try {
				// Return if the connection is established.
				if (db_agent.connect()) {
					return true;
				}
				log.info("Fail DB Connection: " + i + " Times.");
			} catch (Exception e) {
				log.error(
						"ERMSApplicationRoadDetailThread DB Connection Establish Error:  ",
						e);
			}

			// Sleep if it doesn't connect
			try {
				Thread.sleep(CONST_CONNECTION_FAIL_SLEEP_INTERVAL);
			} catch (InterruptedException e) {
				log.error("ERMSApplicationRoadDetailThread Retry Wait Error: ", e);
			}
		}

		return false;
	}
	
	private Timestamp getWithDefaultTimestamp(Timestamp ts){
		if(ts==null){
			ts = new Timestamp(0);
		}
		return ts;
	}
	
	private String resetNullString(String str){
		return resetNullString(str, "");
	}
	
	private String resetNullString(String str, String defaultValue){
		if(str==null){
			str = defaultValue;
		}
		return str;
	}
}
