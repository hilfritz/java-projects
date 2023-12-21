package itransport.oim.oie.db.his;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.structroadworkreal;
import itransport.oim.oie.intf.rims.RoadWorksRealTime;
import itransport.utils.DB_Connection;

public class DB_His_RoadWorkRealTime {
	private static Logger log = Logger.getLogger(DB_His_RoadWorkRealTime.class);

	public static boolean isExist(RoadWorksRealTime record) throws Exception {
		if (record == null || record.getRaw() == null) {
			throw new IllegalArgumentException();
		}

		boolean isExist = false;

		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			String strQuery = "SELECT COUNT(*) AS COUNT FROM HIST_ROAD_RT_INCIDENT WHERE EVENT_LOG_SHEET=?";

			conn = DB_Connection.getHistoryConnection();
			pstmt = conn.prepareStatement(strQuery);
			pstmt.setString(1, record.getID());
			rs = pstmt.executeQuery();

			if (rs.next()) {
				int count = rs.getInt("COUNT");
				isExist = count > 0;
			}
		} catch (Exception ex) {
			log.error("Error when retrieving Road Works Real Time record from DB");
			throw ex;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return isExist;
	}

	public static boolean insertRoadWorksRealTime(RoadWorksRealTime records) throws Exception {
		if (records == null || records.getRaw() == null) {
			// Safety Checking
			return false;
		}
		structroadworkreal rawData = records.getRaw();

		DB_His_RoadWorkRealTimeCoord.insertRoadWorksRealTimeCoors(rawData.coords);

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			String strQuery = "Insert into HIST_ROAD_RT_INCIDENT (" + "EVENT_LOG_SHEET," + "STATE," + "ROAD_NAME,"
					+ "SUB_TYPE," + "SUB_TYPE_DESC," + "START_TIME," + "END_TIME," + "DIR," + "WORK_PERMIT_NO,"
					+ "SVC_DEPT," + "SVC_SUPERVISOR," + "SVC_SUPERVISOR_NO," + "LANE_CLOSURE," + "COORDINATE_ID,"
					+ "COMMENTS" + ") values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

			boolean autoCommit = true;
			conn = DB_Connection.getHistoryConnection(autoCommit);
			pstmt = conn.prepareStatement(strQuery);

			int i = 1;
			pstmt.setInt(i++, Integer.parseInt(rawData.num));
			pstmt.setInt(i++, Integer.parseInt(rawData.state));
			pstmt.setString(i++, rawData.road_name);
			pstmt.setInt(i++, Integer.parseInt(rawData.subtyp));
			pstmt.setString(i++, rawData.subtyp_desc);
			pstmt.setTimestamp(i++, new Timestamp(rawData.sdt_time));
			pstmt.setTimestamp(i++, new Timestamp(rawData.edt_time));
			pstmt.setInt(i++, Integer.parseInt(rawData.dir));
			pstmt.setString(i++, rawData.wpno);
			pstmt.setString(i++, rawData.srvcdept);
			pstmt.setString(i++, rawData.sprvsrname);
			pstmt.setString(i++, rawData.sprvsrno);
			pstmt.setString(i++, rawData.ld1);
			pstmt.setInt(i++, Integer.parseInt(rawData.coordid));
			pstmt.setString(i++, rawData.comm);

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

	public static boolean insertAllRoadWorksRealTime(List<RoadWorksRealTime> insertingRecords) throws Exception {

		if (insertingRecords == null) {
			throw new IllegalArgumentException();
		}

		Iterator<RoadWorksRealTime> iter = insertingRecords.iterator();
		while (iter.hasNext()) {
			insertRoadWorksRealTime(iter.next());
		}

		return true;
	}
}
