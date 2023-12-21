package itransport.oim.oie.db.ope.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import itransport.UMH_Contractor;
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

public class DB_UMH_Contractor {

	public static UMH_Contractor[] getAll() throws SQLException {
		final String sql = "SELECT CONTRACTOR_ID,COMPANY_NAME,TEL_NUMBER,FAX_NUMBER FROM dbo.UMH_CONTRACTOR";

		List<UMH_Contractor> list = new LinkedList<UMH_Contractor>();
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				UMH_Contractor ret = new UMH_Contractor();
				ret.Contractor_ID = GlobalVars.ChangeNull(rs.getString("CONTRACTOR_ID"));
				ret.Company_Name = GlobalVars.ChangeNull(rs.getString("COMPANY_NAME"));
				ret.Tel_No = GlobalVars.ChangeNull(rs.getString("TEL_NUMBER"));
				ret.Fax_No = GlobalVars.ChangeNull(rs.getString("FAX_NUMBER"));
				list.add(ret);
			}
			return list.toArray(new UMH_Contractor[0]);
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
