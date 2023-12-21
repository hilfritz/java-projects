package itransport.oim.oie.intf.ea;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.ErrorHandling;
import itransport.utils.DB_Connection;

class EAC_ROAD_CONFIG_Data {
	String roadName;
	int dir;
	String eacId;
	float start_km;
	float end_km;

	public EAC_ROAD_CONFIG_Data(String roadName, int dir, String eacId, float start_km, float end_km) {
		this.roadName = roadName;
		this.dir = dir;
		this.eacId = eacId;
		this.start_km = start_km;
		this.end_km = end_km;
	}

}

public class EAC_ROAD_CONFIG {
	private static Logger log = Logger.getLogger(EAC_ROAD_CONFIG.class);
	private static Vector<EAC_ROAD_CONFIG_Data> _vtr = new Vector<EAC_ROAD_CONFIG_Data>();
	private static EAC_ROAD_CONFIG_Data[] list;

	public synchronized static int getCorridorId(String roadName, short dir, float km_mark) {
		for (EAC_ROAD_CONFIG_Data data : list) {
			if (roadName.equalsIgnoreCase(data.roadName) && dir == data.dir) {
				if (km_mark > data.start_km && km_mark < data.end_km) {
					return Integer.parseInt(data.eacId);
				}
			}
		}

		return -1;

	}

	public synchronized static int getListSize() {
		return list.length;
	}

	public synchronized static void init() {
		Connection conn = null;
		final String sql = "SELECT * from dbo.EAC_ROAD_CONFIG where ROAD_TYPE = 'EAC'";
		PreparedStatement pst = null;
		ResultSet rs = null;
		log.info("Retrieve data from DB table: dbo.EAC_ROAD_CONFIG");
		try {
			conn = DB_Connection.getOperationConnection();
			pst = conn.prepareStatement(sql);
			rs = pst.executeQuery();

			_vtr.clear();
			while (rs.next()) {
				String roadName = rs.getString("ROAD_NAME");
				int dir = rs.getInt("DIR");
				String eacId = rs.getString("EAC_ID");
				float start_km = rs.getFloat("START_KM");
				float end_km = rs.getFloat("END_KM");

				log.debug("RoadId= " + roadName + ",dir= " + dir + ", eacId= " + eacId + ", start_km=" + start_km
						+ ",end_km= " + end_km);

				EAC_ROAD_CONFIG_Data data = new EAC_ROAD_CONFIG_Data(roadName, dir, eacId, start_km, end_km);
				_vtr.add(data);
			}

			if (_vtr.size() > 0) {
				list = _vtr.toArray(new EAC_ROAD_CONFIG_Data[0]);
			} else {
				list = new EAC_ROAD_CONFIG_Data[0];
			}
			log.info("Successfully retrieve data from DB table: dbo.EAC_ROAD_CONFIG");
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
			DB_Connection.close(conn);
		}
	}

}
