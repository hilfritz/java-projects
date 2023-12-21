package itransport.tem.ruleengine.db;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Hashtable;

import ilog.rules.dbms.IlrDbDataSource;

public class EaJunctionDesc {
	private String roadId = "";
	private int dir = -1;
	private float refPoint = 0f;
	private String junctionName = "";
	private String junctionNameShort = "";

	public EaJunctionDesc(final String roadId, final int dir, final float refPoint, final String junctionName,
			final String junctionNameShort) {
		this.roadId = roadId;
		this.dir = dir;
		this.refPoint = refPoint;
		this.junctionName = junctionName;
		this.junctionNameShort = junctionNameShort;
	}

	public String getRoadId() {
		return roadId;
	}

	public int getDir() {
		return dir;
	}

	public float getRefPoint() {
		return refPoint;
	}

	public String getJunctionName() {
		return junctionName;
	}

	public String getJunctionNameShort() {
		return junctionNameShort;
	}

	public void setRoadId(String roadId) {
		this.roadId = roadId;
	}

	public void setDir(int dir) {
		this.dir = dir;
	}

	public void setRefPoint(float refPoint) {
		this.refPoint = refPoint;
	}

	public void setJunctionName(String junctionName) {
		this.junctionName = junctionName;
	}

	public void setJunctionNameShort(String junctionNameShort) {
		this.junctionNameShort = junctionNameShort;
	}

	public static EaJunctionDesc getJunction(final IlrDbDataSource dataSource, final String roadId, final int dir,
			final float refPoint) throws SQLException {
		Statement stmt = null;
		ResultSet resultSet = null;
		EaJunctionDesc eaInfo = null;

		String query = "SELECT e.ROAD_ID, e.DIR, e.REF_POINT, e.JCT_DESC, e.JCT_DESC_SHORT " + "FROM  EAC_JCT_DESC e"
				+ "WHERE UPPER(e.road_id) = UPPER('" + roadId + "') AND DIR = " + dir + " AND REF_POINT = " + refPoint;
		stmt = dataSource.getStatement();
		resultSet = stmt.executeQuery(query);

		while (resultSet.next()) {
			eaInfo = new EaJunctionDesc(resultSet.getString("ROAD_ID"), resultSet.getInt("DIR"), resultSet
					.getFloat("REF_POINT"), resultSet.getString("JCT_DESC"), resultSet.getString("JCT_DESC_SHORT"));
		}

		return eaInfo;

	}

	public static Hashtable getAllJunction(final IlrDbDataSource dataSource) throws SQLException {
		Statement stmt = null;
		ResultSet resultSet = null;
		EaJunctionDesc eaInfo = null;
		String roadId = "";
		String junctionName = "";
		String junctionNameShort = "";

		float refPoint = 0.0f;
		int dir = -1;

		Hashtable htable = new Hashtable();

		String query = "SELECT UPPER(e.ROAD_ID) ROAD_ID,  e.DIR, e.REF_POINT, e.JCT_DESC, e.JCT_DESC_SHORT "
				+ "FROM  EAC_JCT_DESC e, EAC_ROAD_CONFIG r WHERE e.ROAD_ID = r.ROAD_ID";
		stmt = dataSource.getStatement();
		resultSet = stmt.executeQuery(query);

		while (resultSet.next()) {
			roadId = resultSet.getString("ROAD_ID");
			dir = resultSet.getInt("DIR");
			refPoint = resultSet.getFloat("REF_POINT");
			junctionName = resultSet.getString("JCT_DESC");
			junctionNameShort = resultSet.getString("JCT_DESC_SHORT");

			eaInfo = new EaJunctionDesc(roadId, dir, refPoint, junctionName, junctionNameShort);

			htable.put(roadId + "|" + dir + "|" + refPoint, eaInfo);
		}

		return htable;

	}
}
