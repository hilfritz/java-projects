package itransport.oim.intf.rimsro;

import itransport.structExpresswayworkallow;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;


import org.apache.log4j.Logger;

public class ERMSExpresswayWorkAllowThread implements Runnable {

	private static Logger log = Logger
			.getLogger(ERMSExpresswayWorkAllowThread.class);
	private static final int CONST_MAX_CONNECTION_TRY = 30;
	private static final int CONST_CONNECTION_FAIL_SLEEP_INTERVAL = 1 * 1000;

	private DB_Handler _expresswayworkallow_db_agent;

	// Try Max 30 times , 1 second each.
	// This setting because there will be a new thread created every 1 minute,
	// and we dont want to have multiple object requesting at one time.

	/**
	 * Start a new Expressway Work Allow Retrieving Thread for eRMS.
	 * 
	 * @param expresswayworkallow_db_agent
	 *            Created by Caller, but closed by ERMSExpresswayWorkAllowThread
	 *            class.
	 */
	private ERMSExpresswayWorkAllowThread( DB_Handler expresswayworkallow_db_agent) 
	{
		this.set_expresswayworkallow_db_agent(expresswayworkallow_db_agent);
	}

	/**
	 * Start a new Road Detail Retrieving Thread for RIMSRO.
	 * (*eRMS ERMSExpresswayWorkAllowThread object creation of is handled by this
	 * function.)
	 * 
	 * @param roaddetail_db_agent
	 *            Created by Caller, but closed by ERMSExpresswayWorkAllowThread
	 *            class.
	 */
	public static void start(DB_Handler expresswayworkallow_db_agent) 
	{
		new Thread( new ERMSExpresswayWorkAllowThread(expresswayworkallow_db_agent) ).start();
	}

	public void set_expresswayworkallow_db_agent( DB_Handler expresswayworkallow_db_agent) 
	{
		this._expresswayworkallow_db_agent = expresswayworkallow_db_agent;
	}

	@Override
	public void run() 
	{
		log.info("Started eRMS Expressway Work Allow Retrival Process...");
		
		// Ensure DB Connection can be established and establish it...
		boolean DBConnectionSecured = ensureDBConnection(this._expresswayworkallow_db_agent);
		if (!DBConnectionSecured) {
			log.info("Connection cannot secured! End ERMSExpresswayWorkAllowThread thread...");
			return;
		}

		try {
			structExpresswayworkallow[] roadDetails = getExpresswayWorkAllows();
			
			log.info("Expressway Work Allow - Sending "+roadDetails.length+" records to OIE.");
			RIMSROInterface._intf.ERMS_Expressway_Work_Allow(roadDetails);
		} catch (Exception e) {
			log.error(
					"ERMSExpresswayWorkAllowThread Error while retrieving information from DB.",
					e);
		} finally {
			this._expresswayworkallow_db_agent.disconnt();
		}

		log.info("Ended Expressway Work Allow Retrival Process...");
	}

	private structExpresswayworkallow[] getExpresswayWorkAllows() throws SQLException 
	{
		
		List<structExpresswayworkallow> roaddetails = new ArrayList<structExpresswayworkallow>();
		

		ResultSet rs;
		String strQuery = 
				"SELECT " +
					"EXPRSWY_WRK_ALLW.RD_NUM				AS RD_NUM, " +
					"EXPRSWY_WRK_ALLW.RD_NAM				AS RD_NAM, " +
					"EXPRSWY_WRK_ALLW.EXPRSWY_ALLW_NUM		AS EXPRSWY_ALLW_NUM, " +
					"EXPRSWY_WRK_ALLW.ALLW_STR_TM			AS ALLW_STR_TM, " +
					"EXPRSWY_WRK_ALLW.ALLW_END_TM	 		AS ALLW_END_TM, " +
					"EXPRSWY_WRK_ALLW.DAY_WK_CD				AS DAY_WK_CD, " +
					"EXPRSWY_WRK_ALLW.DAY_WK_DESC			AS DAY_WK_DESC, " +
					"EXPRSWY_WRK_ALLW.ACTIVE_IND		 	AS ACTIVE_IND, " +					
					"EXPRSWY_WRK_ALLW.DEACTV_DT 			AS DEACTV_DT, " +
					"EXPRSWY_WRK_ALLW.EXPRSWY_DIRCTN_CD		AS EXPRSWY_DIRCTN_CD, " +
					"EXPRSWY_WRK_ALLW.EXPRSWY_DIRCTN_DESC	AS EXPRSWY_DIRCTN_DESC, " +
					"EXPRSWY_WRK_ALLW.TM_IND		 		AS TM_IND, " +
					"EXPRSWY_WRK_ALLW.SVC_DEPT_NUM		 	AS SVC_DEPT_NUM " +
				"FROM EXPRSWY_WRK_ALLW "+
				"ORDER BY " +
					"EXPRSWY_WRK_ALLW.RD_NAM";
		log.info(strQuery);

		rs = this._expresswayworkallow_db_agent
				.execWithStatementRelease(strQuery);
		while (rs.next()) {
			try {
				int rd_num 					= rs.getInt("RD_NUM");
				String rd_nam				= resetNullString(rs.getString("RD_NAM"));
				int exprswy_allw_num 		= rs.getInt("EXPRSWY_ALLW_NUM");
				String allw_str_time		= resetNullString(rs.getString("ALLW_STR_TM"));
				String allw_end_time		= resetNullString(rs.getString("ALLW_END_TM"));
				String day_wk_cd			= resetNullString(rs.getString("DAY_WK_CD"));				
				String day_wk_desc			= resetNullString(rs.getString("DAY_WK_DESC"));
				int active_ind				= rs.getInt("ACTIVE_IND");
				long deactv_dt				= getWithDefaultTimestamp(rs.getTimestamp("DEACTV_DT")).getTime();
				String exprswy_dirctn_cd	= resetNullString(rs.getString("EXPRSWY_DIRCTN_CD"));
				String exprswy_dirctn_desc	= resetNullString(rs.getString("EXPRSWY_DIRCTN_DESC"));
				String tm_ind				= resetNullString(rs.getString("TM_IND"));
				int svc_dept_num			= rs.getInt("SVC_DEPT_NUM");
				
				structExpresswayworkallow objRoadDetail = new structExpresswayworkallow();
				
				
				objRoadDetail.rd_num 				= rd_num;
				objRoadDetail.rd_nam 				= rd_nam;
				objRoadDetail.exprswy_allw_num 		= exprswy_allw_num;
				objRoadDetail.allw_str_time 		= allw_str_time;
				objRoadDetail.allw_end_time 		= allw_end_time;
				objRoadDetail.day_wk_cd 			= day_wk_cd;
				objRoadDetail.day_wk_desc 			= day_wk_desc;
				objRoadDetail.active_ind 			= active_ind;
				objRoadDetail.deactv_dt 			= deactv_dt;
				objRoadDetail.exprswy_dirctn_cd 	= exprswy_dirctn_cd;
				objRoadDetail.exprswy_dirctn_desc 	= exprswy_dirctn_desc;
				objRoadDetail.tm_ind 				= tm_ind;
				objRoadDetail.svc_dept_num 			= svc_dept_num;
				
				roaddetails.add(objRoadDetail);
				

			} catch (SQLException e) {
				log.error("Error while retrieving information from SQL ResultSet.");
			}
		}

		log.info("Expressway Work Allow - Retrieved "+roaddetails.size()+" records from DB.");
				
		return roaddetails.toArray(new structExpresswayworkallow[0]);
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
						"ERMSExpresswayWorkAllowThread DB Connection Establish Error:  ",
						e);
			}

			// Sleep if it doesn't connect
			try {
				Thread.sleep(CONST_CONNECTION_FAIL_SLEEP_INTERVAL);
			} catch (InterruptedException e) {
				log.error("ERMSExpresswayWorkAllowThread Retry Wait Error: ", e);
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
