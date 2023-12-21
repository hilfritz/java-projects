package itransport.oim.glideintf;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Enumeration;
import java.util.Hashtable;

import org.apache.log4j.Logger;

import SCATS.SiteSSStruct;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Gets SiteInventory data from Scats and saves in to Database
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author Ravi
 * @version 1.0, 23 Jun 2003
 */

public class GlideDBSiteInventory {

	// private static Hashtable _regionDetails;--cg
	private static Logger _log = Logger.getLogger(GlideDBSiteInventory.class);

	public GlideDBSiteInventory() {
	}

	/**
	 * Initialises GlideDBSiteInventory class
	 */
	public static void init() {
		Connection _conn = null;
		try {
			_conn = DB_Connection.getOperationConnection(false);
			updateSiteInventoryDetails(_conn);

			// Mar. 02, 2005, To update table gis_glide_site, Chen Gang
			// this table used to be updated by TSM, but it will be removed after UMH put
			// into use
			updateGIS_GLIDE_Site(_conn);

			DB_Connection.commit(_conn);
		} catch (Exception e) {
			_log.error(e);
		} finally {
			DB_Connection.close(_conn);
		}
	}

	/**
	 * Updates site inventory details of all regions
	 */
	public static void updateSiteInventoryDetails(Connection _conn) {

		Hashtable<String, SCATS.SiteSSStruct[]> _regionDetails = GlideDBRegionDetails.getRegionDetails();
		Enumeration<String> enume = _regionDetails.keys();
		while (enume.hasMoreElements()) {
			String region = enume.nextElement();
			handleRegionSiteInventory(_conn, _regionDetails, region);
		}
	}

	/**
	 * Handles site inventory details of specific region
	 * 
	 * @param region
	 */
	public static void handleRegionSiteInventory(Connection _conn,
			Hashtable<String, SCATS.SiteSSStruct[]> _regionDetails, String region) {

		SiteSSStruct[] regionSites = _regionDetails.get(region);
		if (regionSites != null) {
			for (int i = 0; i < regionSites.length; i++) {
				int siteId = regionSites[i].siteId;
				processSiteInventory(_conn, region, siteId);
			}
		}
	}

	public static void processSiteInventory(Connection _conn, String region, int siteId) {
		// If the connection is down during weekly config, stop calling functions
		if (!CorbaClientScats.isReady()) {
			return;
		}

		SCATS.SiteInventStructHolder data = new SCATS.SiteInventStructHolder();
		int inv = CorbaClientScats.getSiteInventoryData(siteId, data);
		if (inv == GlobalVars.SUCCESS) {
			saveSiteInventoryData(_conn, siteId, data);
		}

	}

	/**
	 * Saves site inventory details into database
	 * 
	 * @param siteId
	 * @param data
	 */
	public static void saveSiteInventoryData(Connection _conn, int siteId, SCATS.SiteInventStructHolder data) {
		final String insert_site_inventory = "insert into DBO.SITE_INVENTORY (SITE_ID,CTRL_BOX_NO,TELE_LINE_NO,CTRL_TYPE) VALUES (?,?,?,?)";
		final String update_site_inventory = "update DBO.SITE_INVENTORY set CTRL_BOX_NO = ?, "
				+ "TELE_LINE_NO = ?, CTRL_TYPE=?  where SITE_ID = ?";

		PreparedStatement pstmt = null;
		PreparedStatement pstmt1 = null;
		String str = "Updated";
		int result = 0;
		String mapRef = data.value.mapRef;
		String lineId = data.value.lineId;
		String contrType = (data.value.controllerType).trim();
		// There can be null values from VAX (operator never enter values, make sure
		// operation still is valid)
		if (mapRef == null) {
			mapRef = "";
		}
		if (lineId == null) {
			lineId = "";
		}
		if (contrType == null) {
			contrType = "";

		}
		try {
			pstmt = _conn.prepareStatement(update_site_inventory);
			pstmt1 = _conn.prepareStatement(insert_site_inventory);

			pstmt.setString(1, mapRef);
			pstmt.setString(2, lineId);
			pstmt.setString(3, contrType);
			pstmt.setInt(4, siteId);
			result = pstmt.executeUpdate();
			if (result < 1) {
				pstmt1.setInt(1, siteId);
				pstmt1.setString(2, mapRef);
				pstmt1.setString(3, lineId);
				pstmt1.setString(4, contrType);
				pstmt1.executeUpdate();
				str = "Inserted";
			}
			_log.info(str + " SiteId: " + siteId + ", MapRef: " + mapRef + ", LineId: " + lineId + ", ContrType: "
					+ contrType + " in to DBO.SITE_INVENTORY");
		} catch (Exception ee) {
			_log.error(str + " Failed for SiteId: " + siteId + ", MapRef: " + mapRef + ", LineId: " + lineId
					+ ", ContrType: " + contrType, ee);
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(pstmt1);
		}
	}

	private static ResultSet getSite_CtrlBoxPairs(Connection _conn) throws SQLException {
		final String sql = "SELECT SITE_ID,CTRL_BOX_NO FROM DBO.SITE_INVENTORY";
		PreparedStatement ps = null;
		try {
			ps = _conn.prepareStatement(sql);
			return ps.executeQuery();
		} catch (SQLException e) {
			throw e;
		}
	}

	public static void updateGIS_GLIDE_Site(Connection _conn) {
		// final String sql ="UPDATE GISDBO.GIS_GLIDE_SITE set CTRL_BOX_NO = ? WHERE
		// SITE_ID = ?";
		final String sql = "UPDATE GISDBO.GIS_GLIDE_SITE set CTRLBOX_ID = ? WHERE SITE_ID = ?";
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			rs = getSite_CtrlBoxPairs(_conn);
			ps = _conn.prepareStatement(sql);
			while (rs.next()) {
				int site_id = rs.getInt(1);
				String box = rs.getString(2);
				if (box != null) {
					ps.setString(1, box);
					ps.setInt(2, site_id);
					ps.addBatch();
				} else {
					_log.info("updateGIS_GLIDE_Site(), Update Skipped For Box=" + box + ", Site ID=" + site_id);
				}
			}
			ps.executeBatch();
		} catch (Exception e) {
			_log.error(e);
		} finally {
			if (rs != null)
				DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
	}

}
