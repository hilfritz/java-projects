package itransport.oim.oie.db.his;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.TreeSet;

import org.apache.log4j.Logger;

import itransport.EMJetFanList;
import itransport.oim.oie.db.ope.DB_EAC_Sys_Health_Mapping;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

public class DB_His_Emas_Pmcs_Rt_Attr {
	private static Logger log = Logger.getLogger(DB_His_Emas_Pmcs_Rt_Attr.class);
	private static final HashMap<String, String> PMCS_MEASURE_ATTR_TYPE = new HashMap<String, String>();
	private static final HashMap<String, Integer> JET_FAN_THRESHOLD = new HashMap<String, Integer>();
	private static final TreeSet<String> JET_FAN_LIST = new TreeSet<String>();

	public static void init() {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		String query = "select CLASS_ID, ATTR from dbo.EMAS_PMCS_CLASS_ATTR where ATTR like 'me%'";
		log.info("Retrieve data from DB table: dbo.EMAS_PMCS_CLASS_ATTR");
		try {
			conn = DB_Connection.getOperationConnection();
			stmt = conn.createStatement();
			rs = stmt.executeQuery(query);

			while (rs.next()) {
				PMCS_MEASURE_ATTR_TYPE.put(rs.getString("CLASS_ID"), rs.getString("ATTR"));
			}
			log.info("Successfully retrieve data from DB table: dbo.EMAS_PMCS_CLASS_ATTR");
		} catch (Exception ex) {
			ErrorHandling.DBError(ex);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(stmt);
			DB_Connection.close(conn);
		}
	}

	public static void insert_HIST_EMAS_PMCS_RT_ATTR(java.lang.String[] eqtID, java.lang.String[] attrType,
			java.lang.String[] attrValue, long[] detectDate) {
		Connection conn = null;
		PreparedStatement ps = null;
		String query = "insert into dbo.HIST_EMAS_PMCS_RT_ATTR (DATE_TIME,EQUIP_ID,ATTR,VAL) values (?,?,?,?)";

		try {
			conn = DB_Connection.getHistoryConnection();
			ps = conn.prepareStatement(query);

			for (int i = 0; i < eqtID.length; i++) {

				if (eqtID[i].startsWith("ax")) {
					ps.setTimestamp(1, new Timestamp(detectDate[i]));
					ps.setString(2, eqtID[i]);
					ps.setString(3, attrType[i]);
					ps.setString(4, attrValue[i]);

					ps.addBatch();
				}
			}
			ps.executeBatch();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	public static void handlePmcsMeasure(long[] detectDate, String[] eqtID, float[] measure) {
		Connection conn = null;
		PreparedStatement ps = null;
		String query = "insert into dbo.HIST_EMAS_PMCS_RT_ATTR (DATE_TIME,EQUIP_ID,ATTR,VAL) values (?,?,?,?)";

		try {
			conn = DB_Connection.getHistoryConnection();
			ps = conn.prepareStatement(query);

			for (int i = 0; i < eqtID.length; i++) {

				String attrType = PMCS_MEASURE_ATTR_TYPE.get(GlobalVars.getClassID(eqtID[i]));

				if (eqtID[i].startsWith("ax") && attrType != null) {
					ps.setTimestamp(1, new Timestamp(detectDate[i]));
					ps.setString(2, eqtID[i]);
					ps.setString(3, attrType);
					ps.setString(4, Float.toString(measure[i]));

					ps.addBatch();
				}
			}
			ps.executeBatch();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	public static int getJetFanThreshold(String eqtId) {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		int getThresholdValue = 0;
		String query = "SELECT EQT_ID, THRESHOLD_VALUE FROM dbo.EMAS_JET_FAN_THRESHOLD_ATTR WHERE EQT_ID='" + eqtId
				+ "'";

		try {
			conn = DB_Connection.getOperationConnection();
			stmt = conn.createStatement();
			rs = stmt.executeQuery(query);

			while (rs.next()) {
				getThresholdValue = rs.getInt("THRESHOLD_VALUE");
			}
		} catch (Exception ex) {
			ErrorHandling.DBError(ex);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(stmt);
			DB_Connection.close(conn);
		}
		return getThresholdValue;
	}

	public static void checkJetFanThreshold(String eqtId) {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		String query = "SELECT EQT_ID, THRESHOLD_VALUE, TIMER_VALUE FROM dbo.EMAS_JET_FAN_THRESHOLD_ATTR WHERE EQT_ID='"
				+ eqtId + "'";

		try {
			conn = DB_Connection.getOperationConnection();
			stmt = conn.createStatement();
			rs = stmt.executeQuery(query);

			while (rs.next()) {
				String EQT_ID = rs.getString("EQT_ID");
				JET_FAN_LIST.add(EQT_ID);
			}
		} catch (Exception ex) {
			ErrorHandling.DBError(ex);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(stmt);
			DB_Connection.close(conn);
		}
	}

	public static void removeEqtIDFromLocalBuffer(String EQT_ID) {
		JET_FAN_LIST.remove(EQT_ID);
	}

	public static EMJetFanList[] getJetFanList() {
		List<EMJetFanList> resultingList = new LinkedList<EMJetFanList>();
		try {
			Iterator<String> iter = JET_FAN_LIST.iterator();
			while (iter.hasNext()) {
				String currEqtID = iter.next();
				int currThresholdMax = JET_FAN_THRESHOLD.get(currEqtID);

				EMJetFanList currJetFanMessage = new EMJetFanList();
				currJetFanMessage.equipId = currEqtID;
				currJetFanMessage.thresholdMax = currThresholdMax;

				resultingList.add(currJetFanMessage);
			}
		} catch (Exception ex) {
			ErrorHandling.DBError(ex);
		}
		return resultingList.toArray(new itransport.EMJetFanList[0]);
	}

	public static void setJetFanThreshold(String arg0, int arg1) {
		JET_FAN_THRESHOLD.put(arg0, arg1);
	}

	public static int getJetFanThresholdValue(String arg0) {
		return JET_FAN_THRESHOLD.get(arg0);
	}

	public static boolean hasJetFanToBroadCast() {
		return !JET_FAN_LIST.isEmpty();
	}

	public static String getFirstJetfanID() {
		return JET_FAN_LIST.first();
	}

	public static int getNumberOfJetFanToBroadCase() {
		return JET_FAN_LIST.size();
	}
}
