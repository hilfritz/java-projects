package itransport.oim.intf.rimsro;

import itransport.structRoaddetail;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;


import org.apache.log4j.Logger;

public class ERMSRoadDetailThread implements Runnable {

	private static Logger log = Logger
			.getLogger(ERMSRoadDetailThread.class);
	private static final int CONST_MAX_CONNECTION_TRY = 30;
	private static final int CONST_CONNECTION_FAIL_SLEEP_INTERVAL = 1 * 1000;

	private DB_Handler _roaddetail_db_agent;

	// Try Max 30 times , 1 second each.
	// This setting because there will be a new thread created every 1 minute,
	// and we dont want to have multiple object requesting at one time.

	/**
	 * Start a new Road Detail Retrieving Thread for eRMS.
	 * 
	 * @param roaddetail_db_agent
	 *            Created by Caller, but closed by ERMSRoadDetailThread
	 *            class.
	 */
	private ERMSRoadDetailThread( DB_Handler roaddetail_db_agent) 
	{
		this.set_roaddetail_db_agent(roaddetail_db_agent);
	}

	/**
	 * Start a new Road Detail Retrieving Thread for RIMSRO.
	 * (*eRMS ERMSRoadDetailThread object creation of is handled by this
	 * function.)
	 * 
	 * @param roaddetail_db_agent
	 *            Created by Caller, but closed by ERMSRoadDetailThread
	 *            class.
	 */
	public static void start(DB_Handler roaddetail_db_agent) 
	{
		new Thread( new ERMSRoadDetailThread(roaddetail_db_agent) ).start();
	}

	public void set_roaddetail_db_agent( DB_Handler roaddetail_db_agent) 
	{
		this._roaddetail_db_agent = roaddetail_db_agent;
	}

	@Override
	public void run() 
	{
		log.info("Started eRMS Road Detail Retrival Process...");
		
		// Ensure DB Connection can be established and establish it...
		boolean DBConnectionSecured = ensureDBConnection(this._roaddetail_db_agent);
		if (!DBConnectionSecured) {
			log.info("Connection cannot secured! End ERMSRoadDetailThread thread...");
			return;
		}

		try {
			structRoaddetail[] roadDetails = getRoadDetails();
			
			log.info("Road Details - Sending "+roadDetails.length+" records to OIE.");
			RIMSROInterface._intf.ERMS_Road_Details(roadDetails);
		} catch (Exception e) {
			log.error(
					"ERMSRoadDetailThread Error while retrieving information from DB.",
					e);
		} finally {
			this._roaddetail_db_agent.disconnt();
		}

		log.info("Ended Real Time Road Works Retrival Process...");
	}

	private structRoaddetail[] getRoadDetails() throws SQLException 
	{
		
		List<structRoaddetail> roaddetails = new ArrayList<structRoaddetail>();
		

		ResultSet rs;
		String strQuery = 
				"SELECT " +
					"ROAD_DETAILS.RD_NAM				AS RD_NAM, " +
					"ROAD_DETAILS.RD_CD					AS RD_CD, " +
					"ROAD_DETAILS.RD_CATG_CD			AS RD_CATG_CD, " +
					"ROAD_DETAILS.RD_CATG_DESC	 		AS RD_CATG_DESC, " +
					"ROAD_DETAILS.EXPRSWY_IND 			AS EXPRSWY_IND, " +
					"ROAD_DETAILS.CRT_USRID_NUM			AS CRT_USRID_NUM, " +
					"ROAD_DETAILS.EXPRSWY_MAIN_RD_IND 	AS EXPRSWY_MAIN_RD_IND, " +
					"ROAD_DETAILS.ZONE_CATG_CD		 	AS ZONE_CATG_CD, " +
					"ROAD_DETAILS.ZONE_CATG_DESC		AS ZONE_CATG_DESC, " +
					"ROAD_DETAILS.ACTIVE_IND		 	AS ACTIVE_IND " +
				"FROM ROAD_DETAILS "+
				"ORDER BY " +
					"ROAD_DETAILS.RD_NAM";
		log.info(strQuery);

		rs = this._roaddetail_db_agent
				.execWithStatementRelease(strQuery);
		while (rs.next()) {
			try {
				String rd_nam 				= resetNullString(rs.getString("RD_NAM"));
				String rd_cd				= resetNullString(rs.getString("RD_CD"));
				String rd_catg_cd			= resetNullString(rs.getString("RD_CATG_CD"));
				String rd_catg_desc			= resetNullString(rs.getString("RD_CATG_DESC"));
				String exprswy_ind			= resetNullString(rs.getString("EXPRSWY_IND"));				
				String crt_usrid_num		= resetNullString(rs.getString("CRT_USRID_NUM"));
				String exprswy_main_rd_ind	= resetNullString(rs.getString("EXPRSWY_MAIN_RD_IND"));
				String zone_catg_cd			= resetNullString(rs.getString("ZONE_CATG_CD"));
				String zone_catg_desc		= resetNullString(rs.getString("ZONE_CATG_DESC"));
				int active_ind				= rs.getInt("ACTIVE_IND");
				
				structRoaddetail objRoadDetail = new structRoaddetail();
				
				
				objRoadDetail.rd_nam 				= rd_nam;
				objRoadDetail.rd_cd 				= rd_cd;
				objRoadDetail.rd_catg_cd 			= rd_catg_cd;
				objRoadDetail.rd_catg_desc 			= rd_catg_desc;
				objRoadDetail.exprswy_ind 			= exprswy_ind;
				objRoadDetail.crt_usrid_num 		= crt_usrid_num;
				objRoadDetail.exprswy_main_rd_ind 	= exprswy_main_rd_ind;
				objRoadDetail.zone_catg_cd 			= zone_catg_cd;
				objRoadDetail.zone_catg_desc 		= zone_catg_desc;
				objRoadDetail.active_ind 			= active_ind;
				
				roaddetails.add(objRoadDetail);
				

			} catch (SQLException e) {
				log.error("Error while retrieving information from SQL ResultSet.");
			}
		}

		log.info("Road Details - Retrieved "+roaddetails.size()+" records from DB.");
				
		return roaddetails.toArray(new structRoaddetail[0]);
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
						"ERMSRoadDetailThread DB Connection Establish Error:  ",
						e);
			}

			// Sleep if it doesn't connect
			try {
				Thread.sleep(CONST_CONNECTION_FAIL_SLEEP_INTERVAL);
			} catch (InterruptedException e) {
				log.error("ERMSRoadDetailThread Retry Wait Error: ", e);
			}
		}

		return false;
	}
	
	//Not used locally
	/*private Timestamp getWithDefaultTimestamp(Timestamp ts){
		if(ts==null){
			ts = new Timestamp(0);
		}
		return ts;
	}*/
	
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
