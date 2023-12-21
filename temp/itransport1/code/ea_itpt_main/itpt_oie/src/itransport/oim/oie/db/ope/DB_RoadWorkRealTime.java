package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.structroadworkreal;
import itransport.structroadworkrealcoord;
import itransport.oim.oie.intf.rims.RoadWorksRealTime;
import itransport.utils.DB_Connection;

public class DB_RoadWorkRealTime {
	private static Logger log = Logger.getLogger(DB_RoadWorkRealTime.class);
	private static final int CONST_MAX_NUMBER_OF_LANES = 8;
	private static final char CONST_NO_LANES = '9';
	private static final char CONST_NO_BLOCK_LANES = '1';

	public static List<RoadWorksRealTime> getAllRecordedRoadWorks() throws Exception {
		List<RoadWorksRealTime> resultList = new LinkedList<RoadWorksRealTime>();

		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			String strQuery = "select * from road_real_time_incident";

			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(strQuery);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				int event_log = rs.getInt("EVENT_LOG_SHEET");
				String state = resetNullString(rs.getString("STATE"));
				String road_name = resetNullString(rs.getString("ROAD_NAME"));
				String sub_type = resetNullString(rs.getString("SUB_TYPE"));
				String sub_type_desc = resetNullString(rs.getString("SUB_TYPE_DESC"));
				long start_time = resetNullTimestamp(rs.getTimestamp("START_TIME")).getTime();
				long end_time = resetNullTimestamp(rs.getTimestamp("END_TIME")).getTime();
				String dir = resetNullString(rs.getString("DIR"));
				String work_permit_no = resetNullString(rs.getString("WORK_PERMIT_NO"));
				String svc_dept = resetNullString(rs.getString("SVC_DEPT"));
				String supervisor_name = resetNullString(rs.getString("SVC_SUPERVISOR"));
				String supervisor_no = resetNullString(rs.getString("SVC_SUPERVISOR_NO"));
				String lane_closure = resetNullString(rs.getString("LANE_CLOSURE"));
				int coordinate_id = rs.getInt("COORDINATE_ID");
				String comments = resetNullString(rs.getString("COMMENTS"));

				List<structroadworkrealcoord> coorList = DB_RoadWorkRealTimeCoord.getRelatedCoordinate(event_log,
						coordinate_id);
				structroadworkrealcoord[] coords = new structroadworkrealcoord[coorList.size()];
				coords = coorList.toArray(coords);

				structroadworkreal objRoadWorkRealTime = new structroadworkreal();
				objRoadWorkRealTime.num = String.valueOf(event_log);
				objRoadWorkRealTime.typ = "Road Work";
				objRoadWorkRealTime.state = state;
				objRoadWorkRealTime.road_name = road_name;
				objRoadWorkRealTime.subtyp = sub_type;
				objRoadWorkRealTime.subtyp_desc = sub_type_desc;
				objRoadWorkRealTime.sdt_time = start_time;
				objRoadWorkRealTime.edt_time = end_time;
				objRoadWorkRealTime.dir = dir;
				objRoadWorkRealTime.wpno = work_permit_no;
				objRoadWorkRealTime.srvcdept = svc_dept;
				objRoadWorkRealTime.sprvsrname = supervisor_name;
				objRoadWorkRealTime.sprvsrno = supervisor_no;
				objRoadWorkRealTime.ld1 = lane_closure;
				objRoadWorkRealTime.comm = comments;
				objRoadWorkRealTime.coordid = String.valueOf(coordinate_id);
				objRoadWorkRealTime.coords = coords;

				RoadWorksRealTime currRecord = new RoadWorksRealTime(objRoadWorkRealTime);
				resultList.add(currRecord);
			}
		} catch (Exception ex) {
			log.error("Error when retrieving Road Works Real Time record from DB", ex);
			throw ex;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return resultList;
	}

	public static boolean truncateRoadWorksRealTimeRecords() throws Exception {

		DB_RoadWorkRealTimeCoord.truncateRoadWorksRealTimeCoors();

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			String strQuery = "DELETE FROM ROAD_REAL_TIME_INCIDENT";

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

	public static boolean insertRoadWorksRealTime(RoadWorksRealTime records) throws Exception {
		if (records == null || records.getRaw() == null) {
			// Safety Checking
			return false;
		}
		structroadworkreal rawData = records.getRaw();

		DB_RoadWorkRealTimeCoord.insertRoadWorksRealTimeCoors(rawData.coords);

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			String strQuery = "Insert into ROAD_REAL_TIME_INCIDENT (" + "EVENT_LOG_SHEET," + "STATE," + "ROAD_NAME,"
					+ "SUB_TYPE," + "SUB_TYPE_DESC," + "START_TIME," + "END_TIME," + "DIR," + "WORK_PERMIT_NO,"
					+ "SVC_DEPT," + "SVC_SUPERVISOR," + "SVC_SUPERVISOR_NO," + "LANE_CLOSURE," + "COORDINATE_ID,"
					+ "COMMENTS" + ") values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

			boolean autoCommit = true;
			conn = DB_Connection.getOperationConnection(autoCommit);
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

	private static Timestamp resetNullTimestamp(Timestamp ts) {
		if (ts == null) {
			ts = new Timestamp(0);
		}
		return ts;
	}

	private static String resetNullString(String str) {
		if (str == null) {
			str = "";
		}
		return str;
	}

	public static List<RoadWorksRealTime> retrieveDescriptiveDirection(List<RoadWorksRealTime> originalList) {
		Iterator<RoadWorksRealTime> iter = originalList.iterator();
		while (iter.hasNext()) {
			RoadWorksRealTime currentRWRT = iter.next();
			structroadworkreal currentRAW = currentRWRT.getRaw();

			String roadName = currentRAW.road_name;
			String numericDir = currentRAW.dir;
			String descriptiveDirection;
			int dir = -1;
			try {
				dir = Integer.parseInt(numericDir);
				descriptiveDirection = getDescriptiveDirection(roadName, dir);
			} catch (Exception e) {
				descriptiveDirection = "";
			}

			currentRAW.dir = resetNullString(descriptiveDirection);
		}
		return originalList;
	}

	private static String getDescriptiveDirection(String roadName, int dir) throws Exception {
		String result = "";
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			String strQuery = "select DIR_DESC from DBO.IR_DIR where DIR_ID=? and UPPER(EWAY_NAME)=UPPER(?)";

			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(strQuery);
			pstmt.setInt(1, dir);
			pstmt.setString(2, roadName);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				result = resetNullString(rs.getString("DIR_DESC"));
			}
		} catch (Exception ex) {
			log.error("Error when retrieving Road Works Real Time Descriptive Direction Name from DB", ex);
			throw ex;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return result;
	}

	public static List<RoadWorksRealTime> translateLaneClosureToReadableFormat(List<RoadWorksRealTime> originalList) {
		Iterator<RoadWorksRealTime> iter = originalList.iterator();
		while (iter.hasNext()) {
			RoadWorksRealTime currentRWRT = iter.next();
			structroadworkreal currentRAW = currentRWRT.getRaw();

			String laneClosure = currentRAW.ld1;
			String readablelaneClosure = "";
			for (int i = 0; i < laneClosure.length() && i < CONST_MAX_NUMBER_OF_LANES; i++) {
				char currLaneClosure = laneClosure.charAt(i);
				boolean laneBlocked = currLaneClosure != CONST_NO_LANES && currLaneClosure != CONST_NO_BLOCK_LANES;
				if (laneBlocked) {
					// Key in Separator
					boolean notFirst = !readablelaneClosure.equals("");
					if (notFirst) {
						readablelaneClosure += ",";
					}

					// Key in Lanes Number
					boolean isShoulder = i == 0;
					if (isShoulder) {
						readablelaneClosure += "SH";
					} else {
						int MaxLanes = laneClosure.length() > CONST_MAX_NUMBER_OF_LANES ? CONST_MAX_NUMBER_OF_LANES
								: laneClosure.length();
						readablelaneClosure += Integer.toString(MaxLanes - i);
					}
				}
			}

			currentRAW.ld1 = resetNullString(readablelaneClosure);
		}
		return originalList;
	}
}
