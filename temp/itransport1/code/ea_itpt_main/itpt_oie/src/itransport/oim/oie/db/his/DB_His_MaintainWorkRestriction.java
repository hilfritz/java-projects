package itransport.oim.oie.db.his;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.util.Calendar;

import org.apache.log4j.Logger;

import itransport.structMaintainroadrestriction;
import itransport.utils.DB_Connection;

public class DB_His_MaintainWorkRestriction {
	private static Logger log = Logger.getLogger(DB_His_MaintainWorkRestriction.class);

	// Insert all records
	public static void insertMaintainWorkRestrictions(structMaintainroadrestriction[] roads) throws Exception {
		log.debug("Insert records into dbo.HIST_MAINTAIN_ROAD_RESTRICTION start");
		if (roads == null) {
			throw new IllegalArgumentException();
		}

		for (int i = 0; i < roads.length; i++) {
			insertMaintainWorkRestriction(roads[i]);
		}
		log.debug("Insert records into dbo.HIST_MAINTAIN_ROAD_RESTRICTION end");
	}

	// Insert individual record
	public static void insertMaintainWorkRestriction(structMaintainroadrestriction road) throws Exception {
		if (road == null) {
			throw new IllegalArgumentException();
		}

		// Get current Date to time stamp the retrieval time.
		long retrievalDate = Calendar.getInstance().getTimeInMillis();

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			String strQuery = "Insert into dbo.HIST_MAINTAIN_ROAD_RESTRICTION (" + "RD_NAM," // Road Name
					+ "RD_LOC_TXT," // Location description
					+ "RSTRICT_FR_DT," // Restriction from date
					+ "RSTRICT_TO_DT," // Restriction to date
					+ "ACTIVE_IND," // Status
					+ "RETRIVL_DT" // Retrieval Date
					+ ") values (?,?,?,?,?,?)";

			boolean autoCommit = true;
			conn = DB_Connection.getHistoryConnection(autoCommit);
			pstmt = conn.prepareStatement(strQuery);

			int i = 1;
			pstmt.setString(i++, road.rd_nam);
			pstmt.setString(i++, road.rd_loc_txt);
			pstmt.setTimestamp(i++, new Timestamp(road.rstrict_fr_dt));
			pstmt.setTimestamp(i++, new Timestamp(road.rstrict_to_dt));
			pstmt.setInt(i++, road.active_ind);
			pstmt.setTimestamp(i++, new Timestamp(retrievalDate));

			pstmt.executeUpdate();

		} catch (Exception ex) {
			log.error("Error when inserting Maintain Work Restriction record into DB. RD_NAM=" + road.rd_nam);
			throw ex;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}
}
