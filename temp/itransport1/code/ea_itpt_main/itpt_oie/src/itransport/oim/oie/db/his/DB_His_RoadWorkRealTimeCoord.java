package itransport.oim.oie.db.his;

import java.sql.Connection;
import java.sql.PreparedStatement;

import org.apache.log4j.Logger;

import itransport.structroadworkrealcoord;
import itransport.utils.DB_Connection;

public class DB_His_RoadWorkRealTimeCoord {
	private static Logger log = Logger.getLogger(DB_His_RoadWorkRealTimeCoord.class);

	public static void insertRoadWorksRealTimeCoors(structroadworkrealcoord[] coords) throws Exception {
		if (coords == null) {
			throw new IllegalArgumentException();
		}

		for (int i = 0; i < coords.length; i++) {
			insertRoadWorksRealTimeCoor(coords[i]);
		}
	}

	public static void insertRoadWorksRealTimeCoor(structroadworkrealcoord coordinate) throws Exception {
		if (coordinate == null) {
			throw new IllegalArgumentException();
		}

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			String strQuery = "Insert into HIST_ROAD_RT_INC_COORD (" + "COORDINATE_ID," + "EVENT_LOG_SHEET,"
					+ "COORDINATE_SEQ_NO," + "X," + "Y," + "LENGTH" + ") values (?,?,?,?,?,?)";

			boolean autoCommit = true;
			conn = DB_Connection.getHistoryConnection(autoCommit);
			pstmt = conn.prepareStatement(strQuery);

			pstmt.setInt(1, Integer.parseInt(coordinate.id));
			pstmt.setInt(2, Integer.parseInt(coordinate.event_log_sheet));
			pstmt.setInt(3, Integer.parseInt(coordinate.seq));
			pstmt.setDouble(4, Double.parseDouble(coordinate.xcoord));
			pstmt.setDouble(5, Double.parseDouble(coordinate.ycoord));
			pstmt.setInt(6, Integer.parseInt(coordinate.length));
			pstmt.executeUpdate();

		} catch (Exception ex) {
			log.error("Error when retrieving Road Works Real Time record from DB");
			throw ex;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}
}
