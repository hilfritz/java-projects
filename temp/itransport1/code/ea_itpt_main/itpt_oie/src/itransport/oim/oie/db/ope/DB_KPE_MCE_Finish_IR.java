package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.LinkedList;
import java.util.List;

import itransport.oim.oie.intf.kpe.KPE_MCE_Finished_Info;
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
 * @author Chen Gang
 * @version 1.0
 */

public class DB_KPE_MCE_Finish_IR {

	/**
	 * getAll
	 * 
	 * @return KPE_MCE_Finished_Info[]
	 */
	public static KPE_MCE_Finished_Info[] getAll() {
		List<KPE_MCE_Finished_Info> list = new LinkedList<KPE_MCE_Finished_Info>();
		PreparedStatement ps = null;
		ResultSet rs = null;
		Connection conn = null;
		final String sql = "SELECT IR_ID,KPE_ID,FINISH_DATE FROM dbo.KPE_MCE_Finish_IR";

		try {
			conn = DB_Connection.getOperationConnection();
			ps = conn.prepareStatement(sql);
			rs = ps.executeQuery();
			while (rs.next()) {
				KPE_MCE_Finished_Info info = new KPE_MCE_Finished_Info();
				info.ir_id = rs.getInt("IR_ID");
				info.els_id = rs.getInt("KPE_ID");
				info.finished_time = GlobalVars.ChangeNull(rs.getTimestamp("FINISH_DATE")).getTime();
				list.add(info);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
		return list.toArray(new KPE_MCE_Finished_Info[0]);
	}

	/**
	 * save
	 * 
	 * @param info KPE_MCE_Finished_Info
	 */
	public static void save(KPE_MCE_Finished_Info info) {
		PreparedStatement ps = null;
		Connection conn = null;
		final String sql = "INSERT INTO dbo.KPE_MCE_Finish_IR(IR_ID,KPE_ID,FINISH_DATE) VALUES(?,?,?)";

		try {
			conn = DB_Connection.getOperationConnection();
			ps = conn.prepareStatement(sql);

			ps.setInt(1, info.ir_id);
			ps.setInt(2, info.els_id);
			ps.setTimestamp(3, new Timestamp(info.finished_time));
			ps.execute();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	/**
	 * remove
	 * 
	 * @param info KPE_Finished_Info
	 */
	public static void remove(KPE_MCE_Finished_Info info) {
		PreparedStatement ps = null;
		Connection conn = null;
		final String sql = "DELETE FROM dbo.KPE_MCE_Finish_IR WHERE KPE_ID=?";

		try {
			conn = DB_Connection.getOperationConnection();
			ps = conn.prepareStatement(sql);
			ps.setInt(1, info.els_id);
			ps.execute();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}
}
