package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import itransport.oim.oie.util.ErrorHandling;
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
 * @author not attributable
 * @version 1.0
 */
class StringArrayWrapper {
	String[] type;
	String[] desc;
}

public class DB_TSM_CPNT_Fault_Mapping {

	public static StringArrayWrapper getMapping(String cpnt_type) {
		final String sql = "SELECT a.cpnt_type,b.fault_type,b.fault_desc from dbo.tsm_cpnt_fault_mapping a inner join dbo.tsm_fault_class b on a.FAULT_TYPE=b.FAULT_TYPE where cpnt_type=?";
		List<String> listType = new LinkedList<String>();
		List<String> listDesc = new LinkedList<String>();

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			st.setString(1, cpnt_type);
			rs = st.executeQuery();
			while (rs.next()) {
				listType.add(GlobalVars.ChangeNull(rs.getString(2)));
				listDesc.add(GlobalVars.ChangeNull(rs.getString(3)));
			}
			StringArrayWrapper ret = new StringArrayWrapper();
			ret.type = listType.toArray(new String[0]);
			ret.desc = listDesc.toArray(new String[0]);
			return ret;
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
			return null;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
			DB_Connection.close(rs);
		}
	}
}
