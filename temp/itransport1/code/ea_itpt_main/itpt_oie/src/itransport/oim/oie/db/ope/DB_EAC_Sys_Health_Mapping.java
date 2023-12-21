package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.ErrorHandling;
import itransport.utils.DB_Connection;

public class DB_EAC_Sys_Health_Mapping {

	private static Logger log = Logger.getLogger(DB_EAC_Sys_Health_Mapping.class);

	private static Map<String, String> _map = new HashMap<String, String>();

	public synchronized static Set<Entry<String, String>> getConnId() {
		return _map.entrySet();
	}

	public synchronized static String getConnId(String eqpt_code) {
		log.debug("DB_EAC_Sys_Health_Mapping.getConnId=" + eqpt_code + ", _map=" + _map.size());

		String conn_id = _map.get(eqpt_code);
		if (conn_id != null) {
			log.debug("DB_EAC_Sys_Health_Mapping.getConnId. connId=" + conn_id);
			return conn_id;
		}
		log.debug("DB_EAC_Sys_Health_Mapping.getConnId is null");
		return null;
	}

	public synchronized static void init() {
		Connection conn = null;
		final String sql = "SELECT EQPT_CODE,CONN_ID from dbo.EAC_SYS_HEALTH_MAPPING";
		PreparedStatement pst = null;
		ResultSet rs = null;

		try {
			log.info("Retrieve data from DB table: dbo.EAC_SYS_HEALTH_MAPPING");
			conn = DB_Connection.getOperationConnection();
			pst = conn.prepareStatement(sql);
			rs = pst.executeQuery();
			// synchronized(_site_box){
			_map.clear();

			while (rs.next()) {
				String eqpt_code = rs.getString("EQPT_CODE");
				String conn_id = rs.getString("CONN_ID");
				_map.put(eqpt_code, conn_id);
			}
			log.info("Successfully retrieve data from DB table: dbo.EAC_SYS_HEALTH_MAPPING");
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
			DB_Connection.close(conn);
		}
	}
}
