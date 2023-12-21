package itransport.oim.intf.rimsro;

import itransport.structMaintainroadrestriction;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;


import org.apache.log4j.Logger;

public class ERMSMaintainRoadRestrictionThread implements Runnable {

	private static Logger log = Logger
			.getLogger(ERMSMaintainRoadRestrictionThread.class);
	private static final int CONST_MAX_CONNECTION_TRY = 30;
	private static final int CONST_CONNECTION_FAIL_SLEEP_INTERVAL = 1 * 1000;

	private DB_Handler _maintainroadrestriction_db_agent;

	// Try Max 30 times , 1 second each.
	// This setting because there will be a new thread created every 1 minute,
	// and we dont want to have multiple object requesting at one time.

	/**
	 * Start a new Maintain Road Restriction Retrieving Thread for eRMS.
	 * 
	 * @param maintainroadrestriction_db_agent
	 *            Created by Caller, but closed by ERMSMaintainRoadRestrictionThread
	 *            class.
	 */
	private ERMSMaintainRoadRestrictionThread( DB_Handler maintainroadrestriction_db_agent) 
	{
		this.set_maintainroadrestriction_db_agent(maintainroadrestriction_db_agent);
	}

	/**
	 * Start a new Maintain Road Restriction Retrieving Thread for RIMSRO.
	 * (*eRMS ERMSMaintainRoadRestrictionThread object creation of is handled by this
	 * function.)
	 * 
	 * @param maintainroadrestriction_db_agent
	 *            Created by Caller, but closed by ERMSMaintainRoadRestrictionThread
	 *            class.
	 */
	public static void start(DB_Handler maintainroadrestriction_db_agent) 
	{
		new Thread( new ERMSMaintainRoadRestrictionThread(maintainroadrestriction_db_agent) ).start();
	}

	public void set_maintainroadrestriction_db_agent( DB_Handler maintainroadrestriction_db_agent) 
	{
		this._maintainroadrestriction_db_agent = maintainroadrestriction_db_agent;
	}

	@Override
	public void run() 
	{
		log.info("Started eRMS Maintain Road Restriction Retrival Process...");
		
		// Ensure DB Connection can be established and establish it...
		boolean DBConnectionSecured = ensureDBConnection(this._maintainroadrestriction_db_agent);
		if (!DBConnectionSecured) {
			log.info("Connection cannot secured! End ERMSMaintainRoadRestrictionThread thread...");
			return;
		}

		try {
			structMaintainroadrestriction[] roadDetails = getMaintainRoadRestrictions();
			
			log.info("Maintain Road Restriction - Sending "+roadDetails.length+" records to OIE.");
			RIMSROInterface._intf.ERMS_Maintain_Road_Restriction(roadDetails);
		} catch (Exception e) {
			log.error(
					"ERMSMaintainRoadRestrictionThread Error while retrieving information from DB.",
					e);
		} finally {
			this._maintainroadrestriction_db_agent.disconnt();
		}

		log.info("Ended Maintain Road Restriction Retrival Process...");
	}

	private structMaintainroadrestriction[] getMaintainRoadRestrictions() throws SQLException 
	{
		
		List<structMaintainroadrestriction> roaddetails = new ArrayList<structMaintainroadrestriction>();
		

		ResultSet rs;
		String strQuery = 
				"SELECT " +
					"MAINTAIN_ROAD_RESTRICTION.RD_NAM				AS RD_NAM, " +
					"MAINTAIN_ROAD_RESTRICTION.RD_LOC_TXT			AS RD_LOC_TXT, " +
					"MAINTAIN_ROAD_RESTRICTION.RSTRICT_FR_DT		AS RSTRICT_FR_DT, " +
					"MAINTAIN_ROAD_RESTRICTION.RSTRICT_TO_DT	 	AS RSTRICT_TO_DT, " +
					"MAINTAIN_ROAD_RESTRICTION.ACTIVE_IND		 	AS ACTIVE_IND " +
				"FROM MAINTAIN_ROAD_RESTRICTION "+
				"ORDER BY " +
					"MAINTAIN_ROAD_RESTRICTION.RD_NAM";
		log.info(strQuery);

		rs = this._maintainroadrestriction_db_agent
				.execWithStatementRelease(strQuery);
		while (rs.next()) {
			try {
				String rd_nam 				= resetNullString(rs.getString("RD_NAM"));
				String rd_loc_txt			= resetNullString(rs.getString("RD_LOC_TXT"));
				long rstrict_fr_dt			= getWithDefaultTimestamp(rs.getTimestamp("RSTRICT_FR_DT")).getTime();
				long rstrict_to_dt			= getWithDefaultTimestamp(rs.getTimestamp("RSTRICT_TO_DT")).getTime();
				int active_ind				= rs.getInt("ACTIVE_IND");
				
				structMaintainroadrestriction objRoadDetail = new structMaintainroadrestriction();
				
				
				objRoadDetail.rd_nam 				= rd_nam;
				objRoadDetail.rd_loc_txt 			= rd_loc_txt;
				objRoadDetail.rstrict_fr_dt 		= rstrict_fr_dt;
				objRoadDetail.rstrict_to_dt 		= rstrict_to_dt;
				objRoadDetail.active_ind 			= active_ind;
				
				roaddetails.add(objRoadDetail);
				

			} catch (SQLException e) {
				log.error("Error while retrieving information from SQL ResultSet.");
			}
		}

		log.info("Maintain Road Restriction - Retrieved "+roaddetails.size()+" records from DB.");
				
		return roaddetails.toArray(new structMaintainroadrestriction[0]);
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
						"ERMSMaintainRoadRestrictionThread DB Connection Establish Error:  ",
						e);
			}

			// Sleep if it doesn't connect
			try {
				Thread.sleep(CONST_CONNECTION_FAIL_SLEEP_INTERVAL);
			} catch (InterruptedException e) {
				log.error("ERMSMaintainRoadRestrictionThread Retry Wait Error: ", e);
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
