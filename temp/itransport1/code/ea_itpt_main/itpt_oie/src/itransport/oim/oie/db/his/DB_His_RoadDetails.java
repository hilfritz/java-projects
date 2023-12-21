package itransport.oim.oie.db.his;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.util.Calendar;

import org.apache.log4j.Logger;

import itransport.structRoaddetail;
import itransport.utils.DB_Connection;

public class DB_His_RoadDetails {
	private static Logger log = Logger.getLogger(DB_His_RoadDetails.class);

	// Insert all records
	public static void insertRoadDetails(structRoaddetail[] roads) throws Exception {
		log.debug("Insert records into dbo.HIST_ROAD_DETAILS start");
		if (roads == null) {
			throw new IllegalArgumentException();
		}

		for (int i = 0; i < roads.length; i++) {
			insertRoadDetail(roads[i]);
		}
		log.debug("Insert records into dbo.HIST_ROAD_DETAILS end");
	}

	// Insert individual record
	public static void insertRoadDetail(structRoaddetail road) throws Exception {
		if (road == null) {
			throw new IllegalArgumentException();
		}

		// Get current Date to time stamp the retrieval time.
		long retrievalDate = Calendar.getInstance().getTimeInMillis();

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			String strQuery = "Insert into dbo.HIST_ROAD_DETAILS (" + "RD_NAM," // Road Name
					+ "RD_CD," // Road Code
					+ "RD_CATG_CD," // Location From
					+ "RD_CATG_DESC," // Location To
					+ "EXPRSWY_IND," // Estimated commencement Date
					+ "CRT_USRID_NUM," // Estimated Completion date
					+ "EXPRSWY_MAIN_RD_IND,"// Work location code
					+ "ZONE_CATG_CD," // Work location description
					+ "ZONE_CATG_DESC," // Zone Category Description
					+ "ACTIVE_IND," // Status
					+ "RETRIVL_DT" // Retrieval Date
					+ ") values (?,?,?,?,?,?,?,?,?,?,?)";

			boolean autoCommit = true;
			conn = DB_Connection.getHistoryConnection(autoCommit);
			pstmt = conn.prepareStatement(strQuery);

			int i = 1;
			pstmt.setString(i++, road.rd_nam);
			pstmt.setString(i++, road.rd_cd);
			pstmt.setString(i++, road.rd_catg_cd);
			pstmt.setString(i++, road.rd_catg_desc);
			pstmt.setString(i++, road.exprswy_ind);
			pstmt.setString(i++, road.crt_usrid_num);
			pstmt.setString(i++, road.exprswy_main_rd_ind);
			pstmt.setString(i++, road.zone_catg_cd);
			pstmt.setString(i++, road.zone_catg_desc);
			pstmt.setInt(i++, road.active_ind);
			pstmt.setTimestamp(i++, new Timestamp(retrievalDate));

			pstmt.executeUpdate();

		} catch (Exception ex) {
			log.error("Error when inserting Road Details record into DB. RD_NAM=" + road.rd_nam);
			throw ex;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}
}
