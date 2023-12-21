package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import itransport.Eway_Ent_Ext_Desc;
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
 * @author Chen Gang, Jan. 17, 2005
 * @version 1.0
 */

public class DB_Eway_Ent_Ext_Desc {

	public static Eway_Ent_Ext_Desc[] getAll() throws SQLException {
		final String sql = "SELECT OBJ_ID,OBJ_DESC,EWAY_NAME,DIR,REF_POINT FROM dbo.EWAY_ENT_EXT_DESC ORDER BY OBJ_ID";

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		List<Eway_Ent_Ext_Desc> list = new LinkedList<Eway_Ent_Ext_Desc>();
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				Eway_Ent_Ext_Desc ret = new Eway_Ent_Ext_Desc();
				ret.obj_id = GlobalVars.ChangeNull(rs.getString("OBJ_ID"));
				ret.obj_desc = GlobalVars.ChangeNull(rs.getString("OBJ_DESC"));
				ret.eway_name = GlobalVars.ChangeNull(rs.getString("EWAY_NAME"));

				ret.dir = rs.getShort("DIR");
				ret.ref_point = rs.getFloat("REF_POINT");
				list.add(ret);
			} // while(rs.next())
			return list.toArray(new Eway_Ent_Ext_Desc[0]);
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
