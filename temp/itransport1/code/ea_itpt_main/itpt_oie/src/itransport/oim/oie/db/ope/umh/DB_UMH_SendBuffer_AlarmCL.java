package itransport.oim.oie.db.ope.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

import itransport.ITPT_UMH_GLAlarmClose;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: To save alarms include CTE closed alarm (system generated PMCS
 * reading alarms and system generated technical alarms), TrafficScan closed
 * alarm (system generated), TrafficScan external link recovery, TrafficScan
 * having data, J-Eyes closed alarm (system generated), J-Eyes external link
 * recovery and ST external link recovery
 * </p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 **/

public class DB_UMH_SendBuffer_AlarmCL {

	private static String seq_name = "SEND_ALARM_CLOSE_ID_SEQ";

	private static int getID() throws SQLException {
		final String sql = "SELECT dbo." + seq_name + ".nextval FROM dual";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			} else {
				throw new SQLException("Error When Create ID From Sequence=" + seq_name);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	public static int save(ITPT_UMH_GLAlarmClose item) throws SQLException {
		final String sql = "INSERT INTO dbo.UMH_SEND_BUFFER_ALARMCL(ID,WO_ID,ALARM_CLOSE_TIME) VALUES (?,?,?)";

		Connection con = null;
		PreparedStatement st = null;

		int id = getID();
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			for (int j = 0; j < item.Work_Order_ID.length; j++) {
				int i = 1;
				st.setInt(i++, id);
				st.setString(i++, item.Work_Order_ID[j]);
				st.setTimestamp(i++, new Timestamp(item.Alarm_Cose_Time));
				st.addBatch();
			}
			st.executeBatch();
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
		}
		return id;
	}

	public static ITPT_UMH_GLAlarmClose[] getAll() throws SQLException {
		final String sql = "SELECT ID,WO_ID,ALARM_CLOSE_TIME FROM dbo.UMH_SEND_BUFFER_ALARMCL";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		Map<Integer, ITPT_UMH_GLAlarmClose_Wrapper> map = new TreeMap<Integer, ITPT_UMH_GLAlarmClose_Wrapper>();
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				int id = rs.getInt("ID");
				String wo_id = GlobalVars.ChangeNull(rs.getString("WO_ID"));
				long close_time = GlobalVars.ChangeNull(rs.getTimestamp("ALARM_CLOSE_TIME")).getTime();

				Integer tempID = new Integer(id);
				ITPT_UMH_GLAlarmClose_Wrapper item = map.get(tempID);
				if (item == null) { // a new entry, add the item into map
					item = new ITPT_UMH_GLAlarmClose_Wrapper();
					item.close_time = close_time;
					item.id = id;
					item.wo_id.add(wo_id);
					map.put(tempID, item);
				} else { // an old entry found, add the wo_id into its array
					item.wo_id.add(wo_id);
				}
			}

			// change wrapper array to what we need
			ITPT_UMH_GLAlarmClose[] ret = new ITPT_UMH_GLAlarmClose[map.values().size()];
			Iterator<ITPT_UMH_GLAlarmClose_Wrapper> it = map.values().iterator();
			int i = 0;
			while (it.hasNext()) {
				ITPT_UMH_GLAlarmClose_Wrapper item = it.next();
				ret[i] = new ITPT_UMH_GLAlarmClose();
				ret[i].unique_id = item.id;
				ret[i].Alarm_Cose_Time = item.close_time;
				ret[i].Work_Order_ID = item.wo_id.toArray(new String[0]);
				i++;
			}
			return ret;
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

	public static void delete(int id) throws SQLException {
		final String sql = "DELETE FROM dbo.UMH_SEND_BUFFER_ALARMCL WHERE ID=?";
		Connection con = null;
		PreparedStatement st = null;

		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setInt(1, id);
			st.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
		}
	}

	/**
	 * updateClearTime
	 * 
	 * @param i int
	 * @param l long
	 */
	public static void updateClearTime(int unique_id, long clearTime) throws SQLException {
		final String sql = "UPDATE dbo.UMH_SEND_BUFFER_ALARMCL SET ALARM_CLOSE_TIME=? WHERE ID=?";
		Connection con = null;
		PreparedStatement st = null;

		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setTimestamp(1, new Timestamp(clearTime));
			st.setInt(2, unique_id);
			st.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
		}
	}
}
