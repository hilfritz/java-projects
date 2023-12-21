package itransport.oim.oie.db.ope;

/**
 * <p>
 * Title: DB_RoadWorkRealTimeCoord
 * </p>
 * <p>
 * Description: DB Functions for inserting and querying
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015
 * </p>
 * <p>
 * Company: Steria Asia
 * </p>
 * 
 * @author Tian He
 * @version 1.0, 10 Jun 2015
 * 
 * History
 * 
 * 	    ID				Date					Remarks
 * 	  	1	  		10 Jun 2015	   Initialization
 */
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.structroadworkrealcoord;
import itransport.utils.DB_Connection;

public class DB_RoadWorkRealTimeCoord {
	private static Logger log = Logger.getLogger(DB_RoadWorkRealTimeCoord.class);

	public static List<structroadworkrealcoord> getRelatedCoordinate(int roadWorksID, int coordinateID)
			throws Exception {
		List<structroadworkrealcoord> resultList = new LinkedList<structroadworkrealcoord>();

		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			String strQuery = "SELECT * FROM ROAD_REAL_TIME_INCIDENT_COORD WHERE " + "EVENT_LOG_SHEET=? AND "
					+ "COORDINATE_ID=? " + "ORDER BY COORDINATE_SEQ_NO ASC";

			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(strQuery);
			int i = 1;
			pstmt.setInt(i++, roadWorksID);
			pstmt.setInt(i++, coordinateID);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				structroadworkrealcoord objRoadWorkRealTimeCoord = new structroadworkrealcoord();
				objRoadWorkRealTimeCoord.id = resetNullString(rs.getString("COORDINATE_ID"));
				objRoadWorkRealTimeCoord.event_log_sheet = resetNullString(rs.getString("EVENT_LOG_SHEET"));
				objRoadWorkRealTimeCoord.seq = resetNullString(rs.getString("COORDINATE_SEQ_NO"));
				objRoadWorkRealTimeCoord.xcoord = resetNullString(rs.getString("X"));
				objRoadWorkRealTimeCoord.ycoord = resetNullString(rs.getString("Y"));
				objRoadWorkRealTimeCoord.length = resetNullString(rs.getString("LENGTH"));
				resultList.add(objRoadWorkRealTimeCoord);
			}

		} catch (Exception ex) {
			log.error("Error when retrieving Road Works Real Time Coordinate record from DB for ");
			throw ex;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return resultList;
	}

	public static boolean truncateRoadWorksRealTimeCoors() throws Exception {
		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			String strQuery = "DELETE FROM ROAD_REAL_TIME_INCIDENT_COORD";

			boolean autoCommit = true;
			conn = DB_Connection.getOperationConnection(autoCommit);
			pstmt = conn.prepareStatement(strQuery);
			pstmt.executeUpdate();

		} catch (Exception ex) {
			log.error("Error when retrieving Road Works Real Time record from DB");
			throw ex;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return true;
	}

	/**
	 * @title insertRoadWorksRealTimeCoors
	 * @description
	 * @param coords
	 * @return
	 * @throws Exception
	 */
	public static void insertRoadWorksRealTimeCoors(structroadworkrealcoord[] coords) throws Exception {
		if (coords == null) {
			throw new IllegalArgumentException();
		}

		for (int i = 0; i < coords.length; i++) {
			insertRoadWorksRealTimeCoor(coords[i]);
		}
	}

	/**
	 * @title insertRoadWorksRealTimeCoor
	 * @description Inserting the information for the real time road works
	 *              coordinates
	 * @param coordinate
	 * @return process status
	 * @throws Exception
	 */
	public static void insertRoadWorksRealTimeCoor(structroadworkrealcoord coordinate) throws Exception {
		if (coordinate == null) {
			throw new IllegalArgumentException();
		}

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			String strQuery = "Insert into ROAD_REAL_TIME_INCIDENT_COORD (" + "COORDINATE_ID," + "EVENT_LOG_SHEET,"
					+ "COORDINATE_SEQ_NO," + "X," + "Y," + "LENGTH" + ") values (?,?,?,?,?,?)";

			boolean autoCommit = true;
			conn = DB_Connection.getOperationConnection(autoCommit);
			pstmt = conn.prepareStatement(strQuery);

			pstmt.setInt(1, Integer.parseInt(coordinate.id));
			pstmt.setInt(2, Integer.parseInt(coordinate.event_log_sheet));
			pstmt.setInt(3, Integer.parseInt(coordinate.seq));
			pstmt.setDouble(4, Double.parseDouble(coordinate.xcoord));
			pstmt.setDouble(5, Double.parseDouble(coordinate.ycoord));
			pstmt.setInt(6, Integer.parseInt(coordinate.length));
			pstmt.executeUpdate();

		} catch (Exception ex) {
			log.error("Error when inserting Road Works Real Time record from DB");
			throw ex;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

	private static String resetNullString(String str) {
		if (str == null) {
			str = "";
		}
		return str;
	}
}
