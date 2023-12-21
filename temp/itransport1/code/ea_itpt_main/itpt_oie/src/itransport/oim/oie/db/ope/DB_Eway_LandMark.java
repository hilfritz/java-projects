package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import itransport.IR_Main;
import itransport.oim.oie.ir.IR_Item;
import itransport.oim.oie.util.ErrorHandling;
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

public class DB_Eway_LandMark {
	private static String UN_KNOWN = "Unknown";

	public static String[] readLankMark(IR_Main irmain) {
		String mark1;
		if (irmain.LOC_TYPE == IR_Item.LOC_TYPE_TUNNEL || irmain.LOC_TYPE == IR_Item.LOC_TYPE_EXP) {
			if (irmain.LOC_CODE == IR_Item.LOC_CODE_ENTRANCE) {
				mark1 = DB_IR_Entrance.getEntranceName(irmain.LOC_DETAIL);
			} else if (irmain.LOC_CODE == IR_Item.LOC_CODE_EXIT) {
				mark1 = DB_IR_Entrance.getExitName(irmain.LOC_DETAIL);
			} else { // main carriage way
				mark1 = readLankMark(irmain.ROAD_NAME, irmain.DIR, irmain.DN_POINT);
			}
		} else {
			mark1 = irmain.ROAD_NAME;
		}
		String mark2;
		if (irmain.CONGT_STATUS == 0) {
			mark2 = UN_KNOWN;
		} else {
			mark2 = readLankMark(irmain.ROAD_NAME, irmain.DIR, irmain.Q_END_POINT);
		}
		return new String[] { mark1, mark2 };
	}

	private static String readLankMark(String eway_name, byte dir, float km_mark) {
		final String sql = "SELECT eway_name,dir,lowerbound_km, " + "upperbound_km,dir_desc,towards_desc, "
				+ " landmarks FROM dbo.EWAY_LANDMARK WHERE eway_name=? AND dir=? "
				+ "AND lowerbound_km<=? AND upperbound_km>=?";
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			int i = 1;
			pstmt.setString(i++, eway_name);
			pstmt.setByte(i++, dir);
			pstmt.setFloat(i++, km_mark);
			pstmt.setFloat(i++, km_mark);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				return rs.getString(7);
			} else {
				throw new SQLException("No Landmark Found");
			}
		} catch (SQLException se) {
			ErrorHandling.DBError(se);
			return UN_KNOWN;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}
}
