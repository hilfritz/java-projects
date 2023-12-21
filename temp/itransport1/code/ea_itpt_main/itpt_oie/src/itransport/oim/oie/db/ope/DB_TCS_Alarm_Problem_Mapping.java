package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.ErrorHandling;
import itransport.utils.DB_Connection;

public class DB_TCS_Alarm_Problem_Mapping {
	private static Logger log = Logger.getLogger(DB_TCS_Alarm_Problem_Mapping.class);
	private static Map<String, String> buffer = new HashMap<String, String>();

	public static void init() {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		String query = "select CLASS_ID, ALARM_CODE, PROBLEM_CODE from dbo.TCS_ALARM_PROBLEM";

		try {
			log.info("DB_TCS_Alarm_Problem_Mapping.init Start");

			conn = DB_Connection.getOperationConnection();
			stmt = conn.createStatement();
			rs = stmt.executeQuery(query);

			while (rs.next()) {
				buffer.put(rs.getString("CLASS_ID") + ":" + rs.getString("ALARM_CODE"), rs.getString("PROBLEM_CODE"));
			}

			log.info("DB_TCS_Alarm_Problem_Mapping.init End, buffer.size=" + buffer.size());
		} catch (Exception ex) {
			ErrorHandling.DBError(ex);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(stmt);
			DB_Connection.close(conn);
		}
	}

	public static String getProblemCode(String classId, String alarmCode) throws Exception {
		String problemCode = buffer.get(classId + ":" + alarmCode);

		if (problemCode == null) {
			log.warn("Cannot find Problem Code for classId=" + classId + ", alarmCode=" + alarmCode);
			throw new Exception("Cannot find Problem Code for classId=" + classId + ", alarmCode=" + alarmCode);
		}

		return problemCode;
	}
}
