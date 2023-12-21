package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import itransport.GlideTechAlarmDescStruct;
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
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class DB_Tech_Alarm_Desc_GLIDE {
	public static GlideTechAlarmDescStruct[] getAll() throws SQLException {
		final String sql = "SELECT ALARM_CODE,ALARM_MNEMONIC,ALARM_DESC FROM dbo.GLIDE_TECH_ALARM_DESC";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<GlideTechAlarmDescStruct> list = new LinkedList<GlideTechAlarmDescStruct>();
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				GlideTechAlarmDescStruct ret = new GlideTechAlarmDescStruct();
				ret.ALARM_CODE = rs.getShort("ALARM_CODE");
				ret.ALARM_MNEMONIC = GlobalVars.ChangeNull(rs.getString("ALARM_MNEMONIC"));
				ret.ALARM_DESC = GlobalVars.ChangeNull(rs.getString("ALARM_DESC"));
				list.add(ret);
			} // while(rs.next())
			return list.toArray(new GlideTechAlarmDescStruct[0]);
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
