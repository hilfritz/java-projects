package itransport.tem.ruleengine.db;

import java.sql.SQLException;
import java.util.Hashtable;

import oracle.jdbc.OracleResultSet;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.db.DBConnect;

public class EventMsgCode {

	private static final Log LOG = LogFactory.getLog(EventMsgCode.class);

	public EventMsgCode() {
		super();
		// TODO Auto-generated constructor stub
	}

	public static Hashtable getAllEventMsgCodes() throws SQLException {
		OracleResultSet rs = null;
		String desc = "";
		String code = "";

		Hashtable eventMsgCodeTbl = new Hashtable();
		DBConnect dbLive = null;

		try {
			eventMsgCodeTbl.clear();
			String sql_string = "SELECT * FROM DBO.EVENT_MSG_CODE";

			dbLive = DBConnect.getLiveConnection();

			rs = dbLive.executeQuery(sql_string);
			while (rs.next()) {
				code = rs.getNUMBER("MSG_CODE").stringValue();
				desc = rs.getCHAR("MSG").stringValue();
				eventMsgCodeTbl.put(code, desc);
			}

			LOG.debug("initEventMsgCodesFromDatabase() DBO.EVENT_MSG_CODE, Size=" + eventMsgCodeTbl.size());
		} catch (SQLException e) {
			LOG.error("Error in initEventMsgCodesFromDatabase(). " + e.getMessage(), e);
		} finally {
			try {
				if (rs != null) {
					rs.close();
				}

				dbLive.dbClose();
			} catch (SQLException e) {
				LOG.error("Error in initEventMsgCodesFromDatabase(). " + e.getMessage(), e);
			}
		}

		return eventMsgCodeTbl;
	}

}
