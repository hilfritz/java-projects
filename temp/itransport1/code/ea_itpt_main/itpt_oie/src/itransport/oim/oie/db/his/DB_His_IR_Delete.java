package itransport.oim.oie.db.his;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

public class DB_His_IR_Delete {

	private static final Logger LOG = Logger.getLogger(DB_His_IR_Delete.class);
	private static final ArrayList<String> historicalDelIrTableNames = new ArrayList<String>();
	private static final ArrayList<String> historicalIrTableNames = new ArrayList<String>();

	static {
		historicalIrTableNames.add("dbo.HIST_IR_CONGESTION_LEN");
		historicalIrTableNames.add("dbo.HIST_PARTNER");
		historicalIrTableNames.add("dbo.HIST_IR_ACC");
		historicalIrTableNames.add("dbo.HIST_TOW");
		historicalIrTableNames.add("dbo.HIST_IR_RDWK");
		historicalIrTableNames.add("dbo.HIST_IR_UNATTEND_VEH");
		historicalIrTableNames.add("dbo.HIST_IR_BREAKDOWN");
		historicalIrTableNames.add("dbo.HIST_IR_OBSTACLE");
		historicalIrTableNames.add("dbo.HIST_IR_SLOWTRAF");
		historicalIrTableNames.add("dbo.HIST_IR_WEATHER");
		historicalIrTableNames.add("dbo.HIST_IR_PLANT_FAILURE");
		historicalIrTableNames.add("dbo.HIST_IR_CMD_LOG");
		historicalIrTableNames.add("dbo.HIST_IR_MISC");
		historicalIrTableNames.add("dbo.HIST_IR");

		historicalDelIrTableNames.add("dbo.HIST_DELETED_IR_CONGESTION_LEN");
		historicalDelIrTableNames.add("dbo.HIST_DELETED_PARTNER");
		historicalDelIrTableNames.add("dbo.HIST_DELETED_IR_ACC");
		historicalDelIrTableNames.add("dbo.HIST_DELETED_TOW");
		historicalDelIrTableNames.add("dbo.HIST_DELETED_IR_RDWK");
		historicalDelIrTableNames.add("dbo.HIST_DELETED_IR_UNATTEND_VEH");
		historicalDelIrTableNames.add("dbo.HIST_DELETED_IR_BREAKDOWN");
		historicalDelIrTableNames.add("dbo.HIST_DELETED_IR_OBSTACLE");
		historicalDelIrTableNames.add("dbo.HIST_DELETED_IR_SLOWTRAF");
		historicalDelIrTableNames.add("dbo.HIST_DELETED_IR_WEATHER");
		historicalDelIrTableNames.add("dbo.HIST_DELETED_IR_PLANT_FAILURE");
		historicalDelIrTableNames.add("dbo.HIST_DELETED_IR_CMD_LOG");
		historicalDelIrTableNames.add("dbo.HIST_DELETED_IR_MISC");
		historicalDelIrTableNames.add("dbo.HIST_DELETED_IR");
	}

	public static int deletedIr(int irId) {
		Connection conn = null;
		PreparedStatement ps = null;

		String sqlCopyTemplate = "INSERT INTO %HIST_TABLE_TO% SELECT * FROM %HIST_DELETED_TABLE_FROM% WHERE IR_ID IN ";
		String sqlDeleteTemplate = "DELETE FROM %HIST_DELETED_TABLE_FROM% WHERE IR_ID IN ";
		try {
			conn = DB_Connection.getHistoryConnection(false);
			conn.setAutoCommit(false);

			String relatedIrs = getRelatedIRsAsString(conn, irId);
			LOG.debug("relatedIrs=" + relatedIrs);
			sqlCopyTemplate += "(" + relatedIrs + ")";
			sqlDeleteTemplate += "(" + relatedIrs + ")";

			for (int i = 0; i < historicalIrTableNames.size(); i++) {
				String sqlCopyQuery = sqlCopyTemplate.replace("%HIST_TABLE_TO%", historicalDelIrTableNames.get(i))
						.replace("%HIST_DELETED_TABLE_FROM%", historicalIrTableNames.get(i));
				ps = conn.prepareStatement(sqlCopyQuery);
				int copyCount = ps.executeUpdate();
				ps.close();
				LOG.debug("Copied " + copyCount + " records from " + historicalIrTableNames.get(i) + " to "
						+ historicalDelIrTableNames.get(i));

				String sqlDeleteQuery = sqlDeleteTemplate.replace("%HIST_DELETED_TABLE_FROM%",
						historicalIrTableNames.get(i));
				ps = conn.prepareStatement(sqlDeleteQuery);
				int deleteCount = ps.executeUpdate();
				LOG.debug("Deleted " + deleteCount + " records from " + historicalIrTableNames.get(i));
				ps.close();
			}

			conn.commit();
			return GlobalVars.RETURN_SUCCESS;
		} catch (Exception e) {
			LOG.error("Error in deletedIrL irId=" + irId, e);
			DB_Connection.rollback(conn);
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
		return GlobalVars.RETURN_FAILED;
	}

	private static String getRelatedIRsAsString(Connection conn, int irId) throws SQLException {
		String sqlQuery = "SELECT IR_ID FROM dbo.HIST_IR WHERE DISPLAY_IR_ID = ?";
		PreparedStatement psmt = conn.prepareStatement(sqlQuery);
		psmt.setInt(1, irId);
		ResultSet rs = psmt.executeQuery();

		String result = String.valueOf(irId);
		while (rs.next()) {
			result += "," + rs.getInt("IR_ID");
		}

		return result;
	}

}
