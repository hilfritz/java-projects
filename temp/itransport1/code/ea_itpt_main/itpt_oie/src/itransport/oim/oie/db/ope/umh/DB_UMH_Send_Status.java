package itransport.oim.oie.db.ope.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.Interface_Status;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.System_ID;
import itransport.utils.DB_Connection;

public class DB_UMH_Send_Status {
	private static Logger log = Logger.getLogger(DB_UMH_Send_Status.class);
	public static void update(Interface_Status status) throws SQLException {
		String sql = "UPDATE dbo.UMH_SEND_STATUS SET SENDING_FLAG=?,DATE_UPDATED=? WHERE EXTERNAL_LINK=?";
		Connection con = null;
		PreparedStatement st = null;

		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);

			int i = 1;
			st.setLong(i++, status.status);
			st.setTimestamp(i++, new Timestamp(System.currentTimeMillis()));
			st.setString(i++, status.system_id);
			st.executeUpdate();
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
		}
	}

	public static Interface_Status[] getAll() throws SQLException {
		String sql = "SELECT EXTERNAL_LINK,SENDING_FLAG,DATE_UPDATED FROM dbo.UMH_SEND_STATUS";
		List<Interface_Status> list = new LinkedList<Interface_Status>();

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			log.info("Retrieve data from DB table: GISDBO.GIS_SYS_HEALTH_CONN");
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);

			rs = st.executeQuery();
			while (rs.next()) {
				Interface_Status status = new Interface_Status();
				status.system_id = GlobalVars.ChangeNull(rs.getString("EXTERNAL_LINK"));
				status.status = rs.getShort("SENDING_FLAG");
				list.add(status);
			} // while(rs.next())
			log.info("Successfully retrieve data from DB table: GISDBO.GIS_SYS_HEALTH_CONN");
			return list.toArray(new Interface_Status[0]);
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}
}
