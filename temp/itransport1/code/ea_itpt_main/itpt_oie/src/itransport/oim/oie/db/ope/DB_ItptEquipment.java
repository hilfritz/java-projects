package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import org.apache.log4j.Logger;

import itransport.ItptEqtInfoStruct;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Draft of OIEngine Framework, implementation of OIEngine
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011
 * </p>
 * <p>
 * Company: Steria
 * </p>
 * 
 * @author MT
 * @version 1.0, 03 June 2011
 */

public class DB_ItptEquipment {
	private static Logger log = Logger.getLogger(DB_ItptEquipment.class);
	private static ItptEqtInfoStruct[] eqtList;

	public static ItptEqtInfoStruct[] getItptEquipmentList() {
		return eqtList;
	}

	public synchronized static void init() {

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String sql = "select * from dbo.ITPT_EQUIPMENT";
		log.info("Retrieve data from DB table: dbo.ITPT_EQUIPMENT");
		ArrayList<ItptEqtInfoStruct> list = new ArrayList<ItptEqtInfoStruct>();
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				String eCode = GlobalVars.ChangeNull(rs.getString("EQPT_CODE"));
				String eType = GlobalVars.ChangeNull(rs.getString("EQPT_TYPE"));
				String eDesc = GlobalVars.ChangeNull(rs.getString("EQUIPMENT_DESCRIPTION"));
				String eLoc = GlobalVars.ChangeNull(rs.getString("LOCATION_DESCRIPTION"));
				String eFailureClass = GlobalVars.ChangeNull(rs.getString("FAILURE_CLASS"));
				list.add(new ItptEqtInfoStruct(eCode, eType, eDesc, eLoc, eFailureClass));
			}
			log.info("Successfully retrieve data from DB table: dbo.ITPT_EQUIPMENT");
			log.debug("list size= " + list.size());
			eqtList = list.toArray(new ItptEqtInfoStruct[0]);
		} catch (SQLException e) {
			log.debug("Fatal error, ITPT_EQUIPMENT.init() failed, program exit:" + e.getMessage());
			log.error(e);
			System.exit(0);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

}
