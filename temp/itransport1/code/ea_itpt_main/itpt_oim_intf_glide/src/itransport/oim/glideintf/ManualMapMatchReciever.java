package itransport.oim.glideintf;

import java.sql.Connection;
import java.sql.PreparedStatement;

import org.apache.log4j.Logger;

import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Receives ManaulMapMatching Result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author Ravi
 * @version 1.0, 12 Jan 2004
 */

public class ManualMapMatchReciever extends MapMatching.ManualMapMatchingPOA {

	String _name = "ManualMapMatching";
	private static Logger _log = Logger.getLogger(GlideDBRegionDetails.class);

	// public void setORB(ORB orb_val) {
	// orb = orb_val;--cg
	// }

	public ManualMapMatchReciever(java.lang.String name, java.lang.String creationParameters) {
		this._name = name;
	}

	public ManualMapMatchReciever(java.lang.String name) {
		this._name = name;
	}

	public ManualMapMatchReciever() {
	}

	/**
	 * Receives and Uploads ManualMapMatch Result in to Database and Buffer
	 * 
	 * @param map
	 * @return
	 */
	@Override
	public short upLoadManualMapResult(MapMatching.ManualMapMatchStruct[] map) {
		// 1. update GLIDE_ARM_LINK table
		// 2. Call GlideDBSASI to update SASI_DET_MAPPING
		// 3. upate GlideDetLinkBuffer
		_log.info("Recieved ManualMapMatching Result: ");
		try {
			_log.info("Updating GLIDE_ARM_LINK and SASI_DET_MAPPING tables");
			for (int i = 0; i < map.length; i++) {
				// Eliminate invalid record from admin
				if (map[i].linkId > 0) {
					GlideMapMatching.updateMMMResult(map[i].siteId, map[i].armId, map[i].linkId);
					updateSASIDetMapping(map[i].siteId, map[i].detId, map[i].linkId, "PLATFORM");
					updateSASIDetMapping(map[i].siteId, map[i].detId, map[i].linkId, "FALLBACK");
					_log.info("ManualMapMatching Result:" + map[i].toString());
				}
			}
			_log.info("Updating GlideInterfaceBuffer");
			GlideInterfaceBuffer.init();
			// if everything is ok inform oiengine
			CorbaClientOIE.GO_MapMatchingDone();
		} catch (Exception e) {
			_log.error("Error in upLoadManualMapResult:", e);
			return GlobalVars.FAILED;
		}
		return GlobalVars.SUCCESS;
	}

	/**
	 * Update MapMatch Result into Database
	 * 
	 * @param siteId
	 * @param detId
	 * @param linkId
	 * @param Mode
	 */
	public static void updateSASIDetMapping(short siteId, short detId, int linkId, String Mode) {
		// only update
		String update_sasi_det_mapping = "update DBO.SASI_DET_MAPPING set LINK_ID=? where SITE_ID = ? AND DET_ID=?";
		PreparedStatement pstmt = null;
		Connection conn = null;

		try {
			conn = DB_Connection.getOperationConnection(false);
			pstmt = conn.prepareStatement(update_sasi_det_mapping);
			pstmt.setInt(1, linkId);
			pstmt.setShort(2, siteId);
			pstmt.setShort(3, detId);
			pstmt.executeUpdate();
			DB_Connection.commit(conn);
			_log.info("Updated " + Mode + " DBO.SASI_DET_MAPPING for SiteId: " + siteId + " and DetId: " + detId
					+ ", with LinkId: " + linkId);
		} catch (Exception ee) {
			_log.error("Could not Update " + Mode + "  DBO.SASI_DET_MAPPING for SiteId: " + siteId + " and DetId: "
					+ detId + ", with LinkId: " + linkId + " due to: ", ee);
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}
}
