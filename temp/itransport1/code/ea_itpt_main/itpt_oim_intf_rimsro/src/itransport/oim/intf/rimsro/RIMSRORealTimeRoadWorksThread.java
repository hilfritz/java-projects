package itransport.oim.intf.rimsro;

import itransport.structroadworkreal;
import itransport.structroadworkrealcoord;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import org.apache.log4j.Logger;

public class RIMSRORealTimeRoadWorksThread implements Runnable {

	private static Logger log = Logger
			.getLogger(RIMSRORealTimeRoadWorksThread.class);
	private static final int CONST_MAX_CONNECTION_TRY = 30;
	private static final int CONST_CONNECTION_FAIL_SLEEP_INTERVAL = 1 * 1000;

	private DB_Handler _realtimeroadworks_db_agent;
	private long _pastDataDayLength;
	private boolean retrieveViaStartTime = false; 
	private long closePastDataDayLength;
	
	// Try Max 30 times , 1 second each.
	// This setting because there will be a new thread created every 1 minute,
	// and we dont want to have multiple object requesting at one time.

	/**
	 * Start a new Real Time Road Works Retrieving Thread for RIMSRO.
	 * 
	 * @param realtimeroadworks_db_agent
	 *            Created by Caller, but closed by RIMSRORealTimeRoadWorksThread
	 *            class.
	 * @param realtimeroadworks_coords_db_agent
	 *            Created by Caller, but closed by RIMSRORealTimeRoadWorksThread
	 *            class.
	 */
	private RIMSRORealTimeRoadWorksThread(
			DB_Handler realtimeroadworks_db_agent,
			long pastDataDayLength,
			boolean _realtimeroadworks_pastDataDayLength,
			long _realtimeroadworks_closePastDataDayLength
			) {
		this.set_realtimeroadworks_db_agent(realtimeroadworks_db_agent);
		this.set_pastDataDayLength(pastDataDayLength);
		this.set_retrieveViaStartTime(_realtimeroadworks_pastDataDayLength);
		this.set_closePastDataDayLength(_realtimeroadworks_closePastDataDayLength);
	}

	/**
	 * Start a new Real Time Road Works Retrieving Thread for RIMSRO.
	 * (*RIMSRORealTimeRoadWorksThread object creation of is handled by this
	 * function.)
	 * 
	 * @param realtimeroadworks_db_agent
	 *            Created by Caller, but closed by RIMSRORealTimeRoadWorksThread
	 *            class.
	 * @param realtimeroadworks_coords_db_agent
	 *            Created by Caller, but closed by RIMSRORealTimeRoadWorksThread
	 *            class.
	 */
	public static void start(DB_Handler realtimeroadworks_db_agent,
			long pastDataDayLength, boolean _realtimeroadworks_pastDataDayLength, long _realtimeroadworks_closePastDataDayLength) {
		Thread.UncaughtExceptionHandler h = new Thread.UncaughtExceptionHandler() {
		    @Override
		    public void uncaughtException(Thread th, Throwable ex) {
		    	log.error(ex);
		    }
		};
		
		Thread thread = new Thread(new RIMSRORealTimeRoadWorksThread(
				realtimeroadworks_db_agent, pastDataDayLength, _realtimeroadworks_pastDataDayLength, _realtimeroadworks_closePastDataDayLength))
				;
		thread.setUncaughtExceptionHandler(h);
		thread.start();
	}
	
	public void set_realtimeroadworks_db_agent(
			DB_Handler _realtimeroadworks_db_agent) {
		this._realtimeroadworks_db_agent = _realtimeroadworks_db_agent;
	}

	public void set_pastDataDayLength(long _pastDataDayLength) {
		this._pastDataDayLength = _pastDataDayLength;
	}
	public void set_retrieveViaStartTime(boolean value) {
		this.retrieveViaStartTime = value;
	}
	
	public void set_closePastDataDayLength(long closePastDataDayLength) {
		this.closePastDataDayLength = closePastDataDayLength;
	}
	

	@Override
	public void run() {
		log.info("Started Real Time Road Works Retrival Process...");
		
		// Ensure DB Connection can be established and establish it...
		boolean DBConnectionSecured = ensureDBConnection(this._realtimeroadworks_db_agent);
		if (!DBConnectionSecured) {
			log.info("Connection cannot secured! End RIMSRORealTimeRoadWorksThread thread...");
			return;
		}

		
		try {
			structroadworkreal[] allRoadWorks = getAllRealTimeRoadWorks();
			log.info("Real Time Road Works - Sending "+allRoadWorks.length+" records to OIE.");
			RIMSROInterface._intf.RIMSRO_Road_Work_Real_Time(allRoadWorks);
		} catch (Exception e) {
			log.error(
					"RIMSRORealTimeRoadWorksThread Error while retrieving information from DB.",
					e);
		} finally {
			this._realtimeroadworks_db_agent.disconnt();
		}

		log.info("Ended Real Time Road Works Retrival Process...");
	}	

	private structroadworkreal[] getAllRealTimeRoadWorks()
			throws SQLException {
		if (closePastDataDayLength>0) {
			//log.info("Close past data enbled. "+closePastDataDayLength);
			// Get Start & End Date
			Calendar cal = Calendar.getInstance();
			cal.add(Calendar.DAY_OF_MONTH,(int) (closePastDataDayLength*-1));
			
			final String FORMAT = "YYYY-MM-DD HH24:MI:SS";
			final String sDate = new Timestamp(cal.getTime().getTime()).toString().substring(0,19); 
			final String TODATE = "to_date('" +sDate+"','"+FORMAT+"')";
			log.info("Real Time Road Works: Overdue past data day: "+closePastDataDayLength+" ");
			log.info("Real Time Road Works: Overdue past data date: "+TODATE+" ");
			/*
			log.info("Close 2: "+sDate);
			StringBuilder sb = new StringBuilder();
			sb.append("select * from ROAD_REAL_TIME_INCIDENT ");
			List<String> criterias = new ArrayList<String>();
			criterias.add("START_TIME < to_date('" +sDate+"','"+FORMAT+"')");
			criterias.add("END_TIME IS NULL");
			criterias.add("STATE = 0");	
			if(!criterias.isEmpty()){
				sb.append(" where ");
			}
			Iterator<String> itera = criterias.iterator();
			while(itera.hasNext()){
				sb.append(itera.next() + " ");				
				if(itera.hasNext()){
					sb.append(" AND ");
				}
			}
			sb.append(" order by START_TIME ASC");
			String queryStr = sb.toString();
			
			log.info("Close SQL query: " + queryStr);
			log.info("Close Critiria => " + criterias.toString());
			int count = 0;
			try {
				ResultSet  rs = this._realtimeroadworks_db_agent.execWithStatementRelease(queryStr);
				while (rs.next())
				{	
					count++;
				}
			} catch (Exception e) {
				log.error("Close Error: ", e);
			}
			log.info("Close totalcount: "+count);
			*/
			
			StringBuilder sb = new StringBuilder();
			sb.append("UPDATE ROAD_REAL_TIME_INCIDENT ");
			sb.append("SET STATE = 4,");
			sb.append("END_TIME = "+TODATE+" ");
			List<String> where = new ArrayList<String>();
			where.add("START_TIME < "+TODATE);
			where.add("STATE <> 4");	
			where.add("END_TIME IS NULL");
			if(!where.isEmpty()){
				sb.append(" WHERE ");
			}
			Iterator<String> whereIter = where.iterator();
			while(whereIter.hasNext()){
				sb.append(whereIter.next() + " ");				
				if(whereIter.hasNext()){
					sb.append(" AND ");
				}
			}
			String updateQuery = sb.toString();
			try {
				int rs = this._realtimeroadworks_db_agent.execUpdate(updateQuery);
				log.info("Real Time Road Works: Closed records count:"+rs);
			} catch (Exception e) {
				log.error("Real Time Road Works: Force Close Error: ", e);
			}			
			
		}else {
			log.info("Real Time Road Works: Force Closed not true");
		}
		
		HashMap<String, structroadworkreal> roadWorks = new HashMap<String, structroadworkreal>();
		HashMap<String, Queue<structroadworkrealcoord>> roadWorksCoords = new HashMap<String, Queue<structroadworkrealcoord>>();

		ResultSet rs;
		String strQuery = 
				"SELECT " +
					"ROAD_REAL_TIME_INCIDENT.EVENT_LOG_SHEET 			AS EVENT_LOG_SHEET, " +
					"ROAD_REAL_TIME_INCIDENT.STATE 						AS STATE, " +
					"ROAD_REAL_TIME_INCIDENT.ROAD_NAME 					AS ROAD_NAME, " +
					"ROAD_REAL_TIME_INCIDENT.SUB_TYPE 					AS SUB_TYPE, " +
					"ROAD_REAL_TIME_INCIDENT.SUB_TYPE_DESC				AS SUB_TYPE_DESC, " +
					"ROAD_REAL_TIME_INCIDENT.START_TIME 				AS START_TIME, " +
					"ROAD_REAL_TIME_INCIDENT.END_TIME 					AS END_TIME, " +
					"ROAD_REAL_TIME_INCIDENT.DIR 						AS DIR, " +
					"ROAD_REAL_TIME_INCIDENT.WORK_PERMIT_NO 			AS WORK_PERMIT_NO, " +
					"ROAD_REAL_TIME_INCIDENT.SVC_DEPT 					AS SVC_DEPT, " +
					"ROAD_REAL_TIME_INCIDENT.SVC_SUPERVISOR 			AS SVC_SUPERVISOR, " +
					"ROAD_REAL_TIME_INCIDENT.SVC_SUPERVISOR_NO 			AS SVC_SUPERVISOR_NO, " +
					"ROAD_REAL_TIME_INCIDENT.LANE_CLOSURE 				AS LANE_CLOSURE, " +
					"ROAD_REAL_TIME_INCIDENT.COORDINATE_ID 				AS COORDINATE_ID, " +
					"ROAD_REAL_TIME_INCIDENT.COMMENTS 					AS COMMENTS, " +
					"ROAD_REAL_TIME_INCIDENT_COORD.COORDINATE_SEQ_NO 	AS COORDINATE_SEQ_NO, " +
					"ROAD_REAL_TIME_INCIDENT_COORD.X 					AS X, " +
					"ROAD_REAL_TIME_INCIDENT_COORD.Y 					AS Y, " +
					"ROAD_REAL_TIME_INCIDENT_COORD.LENGTH 				AS LENGTH " +
				"FROM ROAD_REAL_TIME_INCIDENT " +
				"JOIN ROAD_REAL_TIME_INCIDENT_COORD ON " +
					"ROAD_REAL_TIME_INCIDENT.EVENT_LOG_SHEET=ROAD_REAL_TIME_INCIDENT_COORD.EVENT_LOG_SHEET AND " +
					"ROAD_REAL_TIME_INCIDENT.COORDINATE_ID=ROAD_REAL_TIME_INCIDENT_COORD.COORDINATE_ID " +
				"WHERE END_TIME IS NULL OR END_TIME > SYSDATE-" + _pastDataDayLength + " " +
				"ORDER BY " +
					"ROAD_REAL_TIME_INCIDENT.EVENT_LOG_SHEET, " +
					"ROAD_REAL_TIME_INCIDENT_COORD.COORDINATE_SEQ_NO";
		
		if (retrieveViaStartTime) {
			log.info("Real Time Road Works - Retrieving via start time. Query updated. ");
			strQuery = 
					"SELECT " +
						"ROAD_REAL_TIME_INCIDENT.EVENT_LOG_SHEET 			AS EVENT_LOG_SHEET, " +
						"ROAD_REAL_TIME_INCIDENT.STATE 						AS STATE, " +
						"ROAD_REAL_TIME_INCIDENT.ROAD_NAME 					AS ROAD_NAME, " +
						"ROAD_REAL_TIME_INCIDENT.SUB_TYPE 					AS SUB_TYPE, " +
						"ROAD_REAL_TIME_INCIDENT.SUB_TYPE_DESC				AS SUB_TYPE_DESC, " +
						"ROAD_REAL_TIME_INCIDENT.START_TIME 				AS START_TIME, " +
						"ROAD_REAL_TIME_INCIDENT.END_TIME 					AS END_TIME, " +
						"ROAD_REAL_TIME_INCIDENT.DIR 						AS DIR, " +
						"ROAD_REAL_TIME_INCIDENT.WORK_PERMIT_NO 			AS WORK_PERMIT_NO, " +
						"ROAD_REAL_TIME_INCIDENT.SVC_DEPT 					AS SVC_DEPT, " +
						"ROAD_REAL_TIME_INCIDENT.SVC_SUPERVISOR 			AS SVC_SUPERVISOR, " +
						"ROAD_REAL_TIME_INCIDENT.SVC_SUPERVISOR_NO 			AS SVC_SUPERVISOR_NO, " +
						"ROAD_REAL_TIME_INCIDENT.LANE_CLOSURE 				AS LANE_CLOSURE, " +
						"ROAD_REAL_TIME_INCIDENT.COORDINATE_ID 				AS COORDINATE_ID, " +
						"ROAD_REAL_TIME_INCIDENT.COMMENTS 					AS COMMENTS, " +
						"ROAD_REAL_TIME_INCIDENT_COORD.COORDINATE_SEQ_NO 	AS COORDINATE_SEQ_NO, " +
						"ROAD_REAL_TIME_INCIDENT_COORD.X 					AS X, " +
						"ROAD_REAL_TIME_INCIDENT_COORD.Y 					AS Y, " +
						"ROAD_REAL_TIME_INCIDENT_COORD.LENGTH 				AS LENGTH " +
					"FROM ROAD_REAL_TIME_INCIDENT " +
					"JOIN ROAD_REAL_TIME_INCIDENT_COORD ON " +
						"ROAD_REAL_TIME_INCIDENT.EVENT_LOG_SHEET=ROAD_REAL_TIME_INCIDENT_COORD.EVENT_LOG_SHEET AND " +
						"ROAD_REAL_TIME_INCIDENT.COORDINATE_ID=ROAD_REAL_TIME_INCIDENT_COORD.COORDINATE_ID " +
					"WHERE START_TIME > SYSDATE-" + _pastDataDayLength + " " +
					"ORDER BY " +
						"ROAD_REAL_TIME_INCIDENT.EVENT_LOG_SHEET, " +
						"ROAD_REAL_TIME_INCIDENT_COORD.COORDINATE_SEQ_NO";
		}
		
		log.info(strQuery);

		rs = this._realtimeroadworks_db_agent
				.execWithStatementRelease(strQuery);
		while (rs.next()) {
			try {
				String event_log 			= resetNullString(rs.getString("EVENT_LOG_SHEET"));
				String type 				= "Road Work";
				String state 				= resetNullString(rs.getString("STATE"));
				String road_name 			= resetNullString(rs.getString("ROAD_NAME"));
				String sub_type 			= resetNullString(rs.getString("SUB_TYPE"));
				String sub_type_desc		= resetNullString(rs.getString("SUB_TYPE_DESC"));
				long start_time 			= getWithDefaultTimestamp(rs.getTimestamp("START_TIME")).getTime();
				long end_time 				= getWithDefaultTimestamp(rs.getTimestamp("END_TIME")).getTime();
				String dir 					= resetNullString(rs.getString("DIR"), "-1");
				String work_permit_no		= resetNullString(rs.getString("WORK_PERMIT_NO"));
				String svc_dept 			= resetNullString(rs.getString("SVC_DEPT"));
				String supervisor_name 		= resetNullString(rs.getString("SVC_SUPERVISOR"));
				String supervisor_no 		= resetNullString(rs.getString("SVC_SUPERVISOR_NO"));
				String lane_closure 		= resetNullString(rs.getString("LANE_CLOSURE"));
				String coordinate_id 		= resetNullString(rs.getString("COORDINATE_ID"));
				String comments 			= resetNullString(rs.getString("COMMENTS"));
				String coordinate_seq_no	= resetNullString(rs.getString("COORDINATE_SEQ_NO"));
				String x 					= resetNullString(rs.getString("X"));
				String y 					= resetNullString(rs.getString("Y"));
				String length 				= resetNullString(rs.getString("LENGTH"));

				structroadworkreal objRoadWorkRealTime = new structroadworkreal();
				structroadworkrealcoord objRoadWorkRealTimeCoord = new structroadworkrealcoord();
				
				objRoadWorkRealTime.num 		= event_log;
				objRoadWorkRealTime.typ 		= type;
				objRoadWorkRealTime.state 		= state;
				objRoadWorkRealTime.road_name 	= road_name;
				objRoadWorkRealTime.subtyp 		= sub_type;
				objRoadWorkRealTime.subtyp_desc	= sub_type_desc;
				objRoadWorkRealTime.sdt_time 	= start_time;
				objRoadWorkRealTime.edt_time 	= end_time;
				objRoadWorkRealTime.dir 		= dir;
				objRoadWorkRealTime.wpno 		= work_permit_no;
				objRoadWorkRealTime.srvcdept 	= svc_dept;
				objRoadWorkRealTime.sprvsrname 	= supervisor_name;
				objRoadWorkRealTime.sprvsrno 	= supervisor_no;
				objRoadWorkRealTime.ld1 		= lane_closure;
				objRoadWorkRealTime.coordid 	= coordinate_id;
				objRoadWorkRealTime.comm 		= comments;

				objRoadWorkRealTimeCoord.id 				= coordinate_id;
				objRoadWorkRealTimeCoord.event_log_sheet 	= event_log;
				objRoadWorkRealTimeCoord.seq 				= coordinate_seq_no;
				objRoadWorkRealTimeCoord.xcoord 			= x;
				objRoadWorkRealTimeCoord.ycoord 			= y;
				objRoadWorkRealTimeCoord.length 			= length;
				
				// Prepare Real Time Road Works Incident
				String roadWorksKey = getRoadWorksKey(objRoadWorkRealTime);
				boolean isFirstAttempt = !roadWorks.containsKey(roadWorksKey);
				if(isFirstAttempt){
					roadWorks.put(roadWorksKey, objRoadWorkRealTime);
				}
				
				// Prepare Real Time Road Works Coords
				Queue<structroadworkrealcoord> coords = roadWorksCoords.get(roadWorksKey);
				isFirstAttempt = coords==null;
				if(isFirstAttempt){
					coords = new LinkedList<structroadworkrealcoord>();
				}
				coords.add(objRoadWorkRealTimeCoord);
				roadWorksCoords.put(roadWorksKey, coords);
			} catch (SQLException e) {
				log.error("Error while retrieving information from SQL ResultSet.");
			}
		}

		log.info("Real Time Road Works - Retrieved "+roadWorks.size()+" RTRW records from DB.");
		log.info("Real Time Road Works - Retrieved "+roadWorksCoords.size()+" RTRW Coord records from DB.");
		
		Iterator<String> iter = roadWorks.keySet().iterator();
		while(iter.hasNext()){
			String key = iter.next();
			structroadworkreal objRoadWorkRealTime = roadWorks.get(key);
			Queue<structroadworkrealcoord> objRoadWorkRealTimeCoords = roadWorksCoords.get(key);
			
			boolean failedDataIntegrity = objRoadWorkRealTime==null || objRoadWorkRealTimeCoords==null;
			if(failedDataIntegrity){
				continue;
			}
			
			objRoadWorkRealTime.coords = objRoadWorkRealTimeCoords.toArray(new structroadworkrealcoord[0]);
		}
		return roadWorks.values().toArray(new structroadworkreal[0]);
	}

	private String getRoadWorksKey(structroadworkreal roadWorkRealTime) {
		return roadWorkRealTime.num+"|"+roadWorkRealTime.coordid;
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
						"RIMSRORealTimeRoadWorksThread DB Connection Establish Error:  ",
						e);
			}

			// Sleep if it doesn't connect
			try {
				Thread.sleep(CONST_CONNECTION_FAIL_SLEEP_INTERVAL);
			} catch (InterruptedException e) {
				log.error("RIMSRORealTimeRoadWorksThread Retry Wait Error: ", e);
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
