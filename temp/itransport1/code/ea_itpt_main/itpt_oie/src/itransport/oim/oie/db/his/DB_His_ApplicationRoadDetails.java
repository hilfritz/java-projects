package itransport.oim.oie.db.his;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.util.Calendar;

import org.apache.log4j.Logger;

import itransport.structApplicationroaddetail;
import itransport.utils.DB_Connection;

public class DB_His_ApplicationRoadDetails {
	private static Logger log = Logger.getLogger(DB_His_ApplicationRoadDetails.class);

	// Insert all records
	public static void insertApplicationRoadDetails(structApplicationroaddetail[] applications) throws Exception {
		log.debug("Insert records into dbo.HIST_APPLICATION_ROAD_DETAILS start");
		if (applications == null) {
			throw new IllegalArgumentException();
		}

		for (int i = 0; i < applications.length; i++) {
			insertApplicationRoadDetail(applications[i]);
		}
		log.debug("Insert records into dbo.HIST_APPLICATION_ROAD_DETAILS end");
	}

	// Insert individual record
	public static void insertApplicationRoadDetail(structApplicationroaddetail application) throws Exception {
		if (application == null) {
			throw new IllegalArgumentException();
		}

		// Get current Date to time stamp the retrieval time.
		long retrievalDate = Calendar.getInstance().getTimeInMillis();

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			String strQuery = "Insert into dbo.HIST_APPLICATION_ROAD_DETAILS (" + "APP_ID_NUM," // Application ID
					+ "RD_NAM," // Road Name
					+ "RD_CD," // eRMS Road Code
					+ "RD_LOC_FR_TXT," // Location From
					+ "RD_LOC_TO_TXT," // Location To
					+ "EST_CMNCE_DT," // Estimated commencement Date
					+ "EST_CMPL_DT," // Estimated Completion date
					+ "WRK_LOC_CD," // Work location code
					+ "WRK_LOC_DESC_TXT," // Work location description
					+ "RETRIVL_DT" // Retrieval Date
					+ ") values (?,?,?,?,?,?,?,?,?,?)";

			boolean autoCommit = true;
			conn = DB_Connection.getHistoryConnection(autoCommit);
			pstmt = conn.prepareStatement(strQuery);

			int i = 1;
			pstmt.setString(i++, application.app_id_num);
			pstmt.setString(i++, application.rd_nam);
			pstmt.setString(i++, application.rd_cd);
			pstmt.setString(i++, application.rd_loc_fr_txt);
			pstmt.setString(i++, application.rd_loc_to_txt);
			pstmt.setTimestamp(i++, new Timestamp(application.est_cmnce_dt));
			pstmt.setTimestamp(i++, new Timestamp(application.est_cmpl_dt));
			pstmt.setString(i++, application.wrk_loc_cd);
			pstmt.setString(i++, application.wrk_loc_desc_txt);
			pstmt.setTimestamp(i++, new Timestamp(retrievalDate));

			pstmt.executeUpdate();

		} catch (Exception ex) {
			log.error("Error when inserting Applicaion Road Details record into DB. APP_ID_NUM="
					+ application.app_id_num);
			throw ex;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}
}
