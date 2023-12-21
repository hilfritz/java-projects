package itransport.tim;

/**
 * <p>Title: </p>
 * <p>Description: This class is used to get all the current road link from GIS_CARRIAGEWAY
 * every day at 3am.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Enumeration;

import org.apache.log4j.Logger;

import itransport.tim.common.TiHubCommon;
import itransport.tim.db.TiHubDBAccess;

public class TiHubReGetRoadLink {
	private static final Logger log = Logger.getLogger(TiHubReGetRoadLink.class);
	
	// private static String query = "select NO_OF_LANE from gisdbo.GIS_CARRIAGEWAY where LINK_ID=?";

	/** re-get the number of lanes from i-transport operational database */
	public static void reGet() {
		final String query = "select NO_OF_LANE from gisdbo.GIS_CARRIAGEWAY where LINK_ID=?";
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Integer linkID = null;
		TiHubRoadLink link = null;
		Enumeration enu = null;
		try {
			conn = TiHubDBAccess.getOpeConnecton();
			ps = conn.prepareStatement(query);

			enu = TiHubCurrTrafficInfo._linkTable.keys();
			while (enu.hasMoreElements()) {
				linkID = (Integer) enu.nextElement();
				ps.setInt(1, linkID.intValue());
				rs = ps.executeQuery();
				if (rs.next()) { // has this link ID
					link = (TiHubRoadLink) TiHubCurrTrafficInfo._linkTable.get(linkID);
					if (link.getNoLane() != rs.getInt(1)) {
						link.setNoLane(rs.getInt(1));
						TiHubCurrTrafficInfo._linkTable.put(linkID, link);
					}
				} else { // link id is not valid any more
					TiHubCurrTrafficInfo._linkTable.remove(linkID);
				}
				rs.close();
			}// end of while
			// ps.close();
			// conn.close();
			// TiHubDBAccess.closeOPE(conn);
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubReGetRoadLink.reGet "+e.toString());
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(ps);
			// TiHubDBAccess.close(conn);
			try {
				if (conn != null) {
					conn.close();
				}
			} catch (final SQLException e) {
				// TODO Auto-generated catch block
				log.error("Couldn't close GISDBO connection", e);
			}
			conn = null;
			enu = null;
			link = null;
		}
	}
}