package itransport.tem.ruleengine.db;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import ilog.rules.dbms.IlrDbDataSource;

public class EaObjectInfo {
	private String objectId = "";
	private String objectName = "";
	private String dirName = "";
	private String originName = "";
	private String objectShortName = "";
	private String objectLocationId = "";
	private float refPoint = 0f;
	private float startKm = 0f;
	private float endKm = 0f;

	public EaObjectInfo(final String objLocationId, final String objId, final String objName, final float refPoint,
			final String shortName, final String dirName, final String originName, final float startKm,
			final float endKm) {
		this.objectLocationId = objLocationId;
		this.objectId = objId;
		this.objectName = objName;
		this.refPoint = refPoint;
		this.objectShortName = shortName;
		this.dirName = dirName;
		this.originName = originName;
		this.startKm = startKm;
		this.endKm = endKm;
	}

	public String getObjectId() {
		return objectId;
	}

	public String getObjectName() {
		return objectName;
	}

	public String getDirName() {
		return dirName;
	}

	public String getOriginName() {
		return originName;
	}

	public String getObjectShortName() {
		return objectShortName;
	}

	public String getObjectLocationId() {
		return objectLocationId;
	}

	public float getRefPoint() {
		return refPoint;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	public void setObjectName(String objectName) {
		this.objectName = objectName;
	}

	public void setDirName(String dirName) {
		this.dirName = dirName;
	}

	public void setOriginName(String originName) {
		this.originName = originName;
	}

	public void setObjectShortName(String objectShortName) {
		this.objectShortName = objectShortName;
	}

	public void setObjectLocationId(String objectLocationId) {
		this.objectLocationId = objectLocationId;
	}

	public void setRefPoint(float refPoint) {
		this.refPoint = refPoint;
	}

	public float getStartKm() {
		return startKm;
	}

	public float getEndKm() {
		return endKm;
	}

	public void setStartKm(float startKm) {
		this.startKm = startKm;
	}

	public void setEndKm(float endKm) {
		this.endKm = endKm;
	}

	public static EaObjectInfo getObjectByAssocRefPoint(final IlrDbDataSource dataSource, final String assocRefPoint)
			throws SQLException {
		Statement stmt = null;
		ResultSet resultSet = null;
		EaObjectInfo eaInfo = null;
		String query = "SELECT e.OBJ_LOCATION_ID, e.OBJ_ID, e.OBJ_NAME, e.REF_POINT, e.OBJ_SHORT_NAME, r.DIR_NAME, r.ORIGIN_NAME, r.START_KM, r.END_KM "
				+ "FROM  eac_object_layout e, eac_road_config r "
				+ "WHERE e.obj_id = r.road_id AND assoc_ref_point like '%" + assocRefPoint + "%'";
		stmt = dataSource.getStatement();
		resultSet = stmt.executeQuery(query);

		while (resultSet.next()) {
			eaInfo = new EaObjectInfo(resultSet.getString("OBJ_LOCATION_ID"), resultSet.getString("OBJ_ID"), resultSet
					.getString("OBJ_NAME"), resultSet.getFloat("REF_POINT"), resultSet.getString("OBJ_SHORT_NAME"),
					resultSet.getString("DIR_NAME"), resultSet.getString("ORIGIN_NAME"),
					resultSet.getFloat("START_KM"), resultSet.getFloat("END_KM"));
		}

		return eaInfo;

	}

}
