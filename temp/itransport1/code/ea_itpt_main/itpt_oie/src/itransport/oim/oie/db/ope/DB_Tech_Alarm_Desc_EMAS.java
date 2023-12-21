package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import itransport.EmasTechAlarmDescStruct;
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

public class DB_Tech_Alarm_Desc_EMAS {
	public static EmasTechAlarmDescStruct[] getAll() throws SQLException {
		final String sql = "SELECT EQT_TYPE,ALARM_CODE,ALARM_DESC FROM dbo.EMAS_TECH_ALARM_DESC";
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<EmasTechAlarmDescStruct> list = new LinkedList<EmasTechAlarmDescStruct>();
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				EmasTechAlarmDescStruct ret = new EmasTechAlarmDescStruct();
				ret.EQT_TYPE = GlobalVars.ChangeNull(rs.getString("EQT_TYPE"));
				ret.ALARM_CODE = GlobalVars.ChangeNull(rs.getString("ALARM_CODE"));
				ret.ALARM_DESC = GlobalVars.ChangeNull(rs.getString("ALARM_DESC"));
				list.add(ret);
			} // while(rs.next())
			return list.toArray(new EmasTechAlarmDescStruct[0]);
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
