package itransport.oim.oie.db.ope.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import itransport.UMH_SignalInv;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2004
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class DB_UMH_SignalInv {

	public static UMH_SignalInv[] getAll() throws SQLException {
		final String sql = "SELECT TRAFFIC_SIGNAL_ID,TEMP_ROAD_NAME,SIGNALIZATION_TYPE,SYSTEM_TYPE FROM dbo.UMH_SIGNALINV";

		List<UMH_SignalInv> list = new LinkedList<UMH_SignalInv>();

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				UMH_SignalInv ret = new UMH_SignalInv();
				ret.Traffic_Signal_ID = GlobalVars.ChangeNull(rs.getString("TRAFFIC_SIGNAL_ID"));
				ret.Temp_Road_Name = GlobalVars.ChangeNull(rs.getString("TEMP_ROAD_NAME"));
				ret.Signalization_Type = GlobalVars.ChangeNull(rs.getString("SIGNALIZATION_TYPE"));
				ret.System_Type = GlobalVars.ChangeNull(rs.getString("SYSTEM_TYPE"));
				list.add(ret);
			}
			return list.toArray(new UMH_SignalInv[0]);
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}

}
