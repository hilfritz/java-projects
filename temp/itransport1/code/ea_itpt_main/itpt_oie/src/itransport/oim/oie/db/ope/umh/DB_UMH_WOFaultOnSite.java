package itransport.oim.oie.db.ope.umh;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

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

public class DB_UMH_WOFaultOnSite {
	public DB_UMH_WOFaultOnSite() {
	}

	public static FAULT_ON_SITE_Item[] getAll() throws SQLException {
		final String sql = "SELECT FAULT_ON_SITE,FAULT_ON_SITE_DESC FROM dbo.UMH_WO_FAULT_ON_SITE";

		FAULT_ON_SITE_Item ret = null;
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<FAULT_ON_SITE_Item> list = new LinkedList<FAULT_ON_SITE_Item>();
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				ret = new FAULT_ON_SITE_Item();
				ret._fault_on_site = rs.getLong(1);
				ret._falut_on_site_desc = GlobalVars.ChangeNull(rs.getString(2));
				list.add(ret);
			} // if(rs.next())
			return list.toArray(new FAULT_ON_SITE_Item[0]);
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

class FAULT_ON_SITE_Item {
	long _fault_on_site;
	String _falut_on_site_desc;
}
