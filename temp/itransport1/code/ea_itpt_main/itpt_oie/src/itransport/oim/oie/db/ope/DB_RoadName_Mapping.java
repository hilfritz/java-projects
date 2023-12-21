package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.TreeMap;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>Title: OIEngine Framework</p>
 * <p>Description: Draft of OIEngine Framework, implementation of OIEngine</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET</p>
 * @author: Wang Dong Yun
 * @version 1.0, 10 Jun 2003
 */

import itransport.utils.DB_Connection;

class RoadNameKM_MarkWrapper {
	String road_name;
	float km_mark;

	@Override
	public String toString() {
		return "Road Name=" + road_name + ",KM_Mark=" + km_mark;
	}
}

public class DB_RoadName_Mapping {
	private static Logger log = Logger.getLogger(DB_RoadName_Mapping.class);
	private static TreeMap<Integer, String> linkRoadNameMap_ = new TreeMap<Integer, String>();
	private static TreeMap<String, RoadNameKM_MarkWrapper> eqtRoadNameMap_ = new TreeMap<String, RoadNameKM_MarkWrapper>();

	public static String getRoadNameGlide(int link_id) {
		String roadName = linkRoadNameMap_.get(new Integer(link_id));
		if (roadName == null) { // not found in the array list
			roadName = getRoadNameFromDB(link_id); // get road name from db
		}
		return roadName;
	}

	private static String getRoadNameFromDB(int link_id) {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		String roadName = "RD not found for : " + link_id;
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement("select roadname from gisdbo.gis_carriageway where link_id=?");
			pstmt.setInt(1, link_id);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				roadName = GlobalVars.ChangeNull(rs.getString(1));
				linkRoadNameMap_.put(new Integer(link_id), roadName);
			} else {
				log.error("Road Name not Found for Link ID=" + link_id);
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return roadName;
	}

	public static String getRoadNameEMAS(String equip_id) {
		RoadNameKM_MarkWrapper wrapper = eqtRoadNameMap_.get(equip_id);
		if (wrapper == null) {
			log.error("Road Name not Found for Equipment ID=" + equip_id);
			return "";
		} else {
			return wrapper.road_name;
		}
	}

	public static float getKM_MarkEMAS(String equip_id) {
		RoadNameKM_MarkWrapper wrapper = eqtRoadNameMap_.get(equip_id);
		if (wrapper == null) {
			log.error("KM_Mark not Found for Equipment ID=" + equip_id);
			return 0;
		} else {
			return wrapper.km_mark;
		}
	}

	public static String getRoadNameEA(String equip_id) {

		// String eId = GlobalVars.getEquipID_EA(equip_id);

		RoadNameKM_MarkWrapper wrapper = eqtRoadNameMap_.get(equip_id);
		if (wrapper == null) {
			log.error("Road Name not Found for Equipment ID=" + equip_id);
			return "";
		} else {
			return wrapper.road_name;
		}
	}

	public static float getKM_MarkEA(String equip_id) {
		// String eId = GlobalVars.getEquipID_EA(equip_id);
		RoadNameKM_MarkWrapper wrapper = eqtRoadNameMap_.get(equip_id);
		if (wrapper == null) {
			log.error("KM_Mark not Found for Equipment ID=" + equip_id);
			return 0;
		} else {
			return wrapper.km_mark;
		}
	}

	public static boolean init() {
		final String sql1 = "select a.eqt_id, a.DST_KM, b.eway_lab from gisdbo.gis_fels_traffic_attr a, dbo.eway_config b where a.eway_code=b.eway_code";
		final String sql2 = "select a.eqt_id, a.DST_KM, b.eway_lab from gisdbo.gis_sos_attr a, dbo.eway_config b where a.eway_code=b.eway_code";
		// for Short Tunnel
		final String sql3 = "select a.eqt_id, a.DST_METER, b.eway_lab from GISDBO.GIS_ST_TUN_CAMERA a, dbo.eway_config b where a.eway_code=b.eway_code";
		final String sql4 = "select b.equip_id, decode(a.km_mark,null,0,a.km_mark), c.roadname "
				+ "from eac_km_link_mapping a, eac_equip_mapping b, gisdbo.gis_carriageway c "
				+ "where a.link_id(+) = b.link_id " + "and b.link_id = c.link_id";

		return init(sql1) && init(sql2) && init(sql3) && init(sql4);
	}

	private static boolean init(String sql) {
		log.debug("Init with sql: " + sql);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			log.info("Retrieve data from DB table: "+sql);
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				RoadNameKM_MarkWrapper wrapper = new RoadNameKM_MarkWrapper();
				wrapper.km_mark = rs.getFloat(2);
				wrapper.road_name = GlobalVars.ChangeNull(rs.getString(3));
				String temp = rs.getString(1);
				if (temp != null) {
					eqtRoadNameMap_.put(temp, wrapper);
				}
				log.debug("Equipment: " + temp + " - " + wrapper.toString());
			}
			log.info("Successfully retrieve data from DB table: "+sql);
			return true;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}

}
