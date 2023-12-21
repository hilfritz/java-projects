package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import itransport.JEyeEquipment;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

public class DB_JEyes_Equipment {

	public static void save(JEyeEquipment eqt) throws SQLException {
		String sql = "INSERT INTO dbo.JEYES_EQUIPMENT(EQPT_CODE,EQPT_TYP,EQUIPMENT_DESCRIPTION,LOCATION_CODE,LOCATION_DESCRIPTION) VALUES (?,?,?,?,?)";
		Connection con = null;
		PreparedStatement st = null;

		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			int i = 1;
			st.setString(i++, eqt.eqt_code);
			st.setString(i++, eqt.eqt_type);
			st.setString(i++, eqt.loc_desc);
			st.setString(i++, eqt.loc_code);
			st.setString(i++, eqt.loc_desc);
			st.executeUpdate();
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(con);
			DB_Connection.close(st);
		}
	}

	public static JEyeEquipment[] getAll() throws SQLException {
		String sql = "SELECT EQPT_CODE,EQPT_TYP,EQUIPMENT_DESCRIPTION,LOCATION_CODE,LOCATION_DESCRIPTION FROM dbo.JEYES_EQUIPMENT Order by EQPT_TYP";
		List<JEyeEquipment> list = new LinkedList<JEyeEquipment>();

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);

			rs = st.executeQuery();
			while (rs.next()) {
				JEyeEquipment eqt = new JEyeEquipment();
				eqt.eqt_code = GlobalVars.ChangeNull(rs.getString("EQPT_CODE"));
				eqt.eqt_type = GlobalVars.ChangeNull(rs.getString("EQPT_TYP"));
				eqt.desc = GlobalVars.ChangeNull(rs.getString("EQUIPMENT_DESCRIPTION"));
				eqt.loc_code = GlobalVars.ChangeNull(rs.getString("LOCATION_CODE"));
				eqt.loc_desc = GlobalVars.ChangeNull(rs.getString("LOCATION_DESCRIPTION"));

				list.add(eqt);
			} // while(rs.next())
			return list.toArray(new JEyeEquipment[0]);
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
