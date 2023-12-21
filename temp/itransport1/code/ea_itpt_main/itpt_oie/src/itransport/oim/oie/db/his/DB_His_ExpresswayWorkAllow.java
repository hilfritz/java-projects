package itransport.oim.oie.db.his;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.util.Calendar;

import org.apache.log4j.Logger;

import itransport.structExpresswayworkallow;
import itransport.utils.DB_Connection;

public class DB_His_ExpresswayWorkAllow {
	private static Logger log = Logger.getLogger(DB_His_ExpresswayWorkAllow.class);

	// Insert all records
	public static void insertExpresswayWorkAllows(structExpresswayworkallow[] roads) throws Exception {
		log.debug("Insert records into dbo.HIST_EXPRSWY_WRK_ALLW start");
		if (roads == null) {
			throw new IllegalArgumentException();
		}

		for (int i = 0; i < roads.length; i++) {
			insertExpresswayWorkAllow(roads[i]);
		}
		log.debug("Insert records into dbo.HIST_EXPRSWY_WRK_ALLW end");
	}

	// Insert individual record
	public static void insertExpresswayWorkAllow(structExpresswayworkallow road) throws Exception {
		if (road == null) {
			throw new IllegalArgumentException();
		}

		// Get current Date to time stamp the retrieval time.
		long retrievalDate = Calendar.getInstance().getTimeInMillis();

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			String strQuery = "Insert into dbo.HIST_EXPRSWY_WRK_ALLW (" + "RD_NUM," // Road Number
					+ "RD_NAM," // Road Name
					+ "EXPRSWY_ALLW_NUM," // Expressway allowable sequence Number in the database table
					+ "ALLW_STR_TM," // Work start time
					+ "ALLW_END_TM," // Work End Time
					+ "DAY_WK_CD," // Day indicator code
					+ "DAY_WK_DESC," // Day indicator description
					+ "ACTIVE_IND," // Status
					+ "DEACTV_DT," // Deactivation date
					+ "EXPRSWY_DIRCTN_CD," // Expressway direction code
					+ "EXPRSWY_DIRCTN_DESC,"// Expressway direction description
					+ "TM_IND," // Time Indicator
					+ "SVC_DEPT_NUM," // Service department Number
					+ "RETRIVL_DT" // Retrieval Date
					+ ") values (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

			boolean autoCommit = true;
			conn = DB_Connection.getHistoryConnection(autoCommit);
			pstmt = conn.prepareStatement(strQuery);

			int i = 1;
			pstmt.setInt(i++, road.rd_num);
			pstmt.setString(i++, road.rd_nam);
			pstmt.setInt(i++, road.exprswy_allw_num);
			pstmt.setString(i++, road.allw_str_time);
			pstmt.setString(i++, road.allw_end_time);
			pstmt.setString(i++, road.day_wk_cd);
			pstmt.setString(i++, road.day_wk_desc);
			pstmt.setInt(i++, road.active_ind);
			pstmt.setTimestamp(i++, new Timestamp(road.deactv_dt));
			pstmt.setString(i++, road.exprswy_dirctn_cd);
			pstmt.setString(i++, road.exprswy_dirctn_desc);
			pstmt.setString(i++, road.tm_ind);
			pstmt.setInt(i++, road.svc_dept_num);
			pstmt.setTimestamp(i++, new Timestamp(retrievalDate));

			pstmt.executeUpdate();

		} catch (Exception ex) {
			log.error("Error when inserting Expressway Work Allow record into DB. RD_NAM=" + road.rd_nam);
			throw ex;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}
}
