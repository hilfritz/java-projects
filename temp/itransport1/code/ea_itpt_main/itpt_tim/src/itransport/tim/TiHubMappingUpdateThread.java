package itransport.tim;

/**
 * <p>Title: </p>
 * <p>Description: This class is used to check MAPPING_UPDATE table when the
 * hour and minute is up to see if there is need to reload mapping table.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import itransport.tim.db.TiHubDBAccess;
import itransport.tim.misc.TiHubCanning;
import itransport.tim.utils.TiHubConstant;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Calendar;

import org.apache.log4j.Logger;

public class TiHubMappingUpdateThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubMappingUpdateThread.class);
	
	// private int _delay;
	// private long _endTime;
	private final int mHour;
	private final int mMinute;

	public static void main(final String[] argv) {
		// Calendar cal = Calendar.getInstance();
		// long curr = cal.getTime().getTime();
		// cal.add(Calendar.DAY_OF_MONTH,1);
		// cal.set(Calendar.HOUR_OF_DAY,0);
		// cal.set(Calendar.MINUTE,0);
		// cal.set(Calendar.SECOND,0);
		// long next = cal.getTime().getTime();
		// int delay = (int)(next - curr);
		// cal = null;
		// new TiHubMappingUpdateThread(delay).start();
		new TiHubMappingUpdateThread().start();
	}

	// public TiHubMappingUpdateThread(int delay)
	// {
	// _delay = delay;
	// }
	/** constructor */
	public TiHubMappingUpdateThread() {
		this.mHour = TiHubConstant.getMappingUpdateCheckTime() / 100;
		this.mMinute = TiHubConstant.getMappingUpdateCheckTime() - (this.mHour * 100);
	}

	/** thread starts here */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	// public void run()
	// {
	// try
	// {
	// Thread.sleep(_delay);
	// }
	// catch(Exception se)
	// {
	// se.printStackTrace();
	// log.info("TiHubMappingUpdate.run "+se.toString());
	// }
	// while(true)
	// {
	// _endTime = System.currentTimeMillis()+ TiHubConstant.getMapReloadInterval()*3600000;
	// updateMapping();
	// log.info("TiHubMappingUpdate thread will sleep till "+new Date(_endTime).toString());
	// try
	// {
	// Thread.sleep(_endTime - System.currentTimeMillis());
	// }
	// catch(Exception te)
	// {
	// te.printStackTrace();
	// log.info("TiHubMappingUpdate.run "+te.toString());
	// }
	// }
	// }

	/** main process of the thread */
	public void run() {
		Calendar cal = null;
		int m_hour, m_min;
		boolean flag = true;

		while (true) {
			// sleep till the wakeup time
			// log.info("TiHubMappingUpdate thread sleep at " + Calendar.getInstance().getTime().toString());
			log.info(
					"TiHubMappingUpdate thread sleep at " + Calendar.getInstance().getTime().toString());
			// sleep 1 minutes first
			try {
				Thread.sleep(60000);
			} catch (final Exception se) {
				// se.printStackTrace();
				log.error(se);
				// log.info("TiHubMappingUpdate.run "+se.toString());
			}
			flag = true;
			while (flag) {
				try {
					// sleep one minute
					Thread.sleep(60000);
				} catch (final Exception se) {
					// se.printStackTrace();
					log.error(se);
					// log.info("TiHubMappingUpdate.run "+se.toString());
				}
				cal = Calendar.getInstance();
				m_hour = cal.get(Calendar.HOUR_OF_DAY);
				m_min = cal.get(Calendar.MINUTE);
				if ((m_hour == this.mHour) && (m_min == this.mMinute)) {
					flag = false;
				}
			}
			// check the MAPPING_UPDATE table
			updateMapping();
		}
	}

	/**
	 * check the mapping update table. re-load the mapping table if changed within one day
	 */

	private void updateMapping() {
		String query = "select TABLE_NAME from dbo.MAPPING_UPDATE where TABLE_NAME=? and UPDATE_DATE>?";
		ResultSet rs = null;
		PreparedStatement ps = null;
		Connection conn = null;
		Calendar cal = null;

		try {
			// log.info("TiHubMappingUpdate thread wakeup at " + Calendar.getInstance().getTime().toString());
			log.info(
					"TiHubMappingUpdate thread wakeup at " + Calendar.getInstance().getTime().toString());
			cal = Calendar.getInstance();
			cal.set(Calendar.DAY_OF_MONTH, -1);
			conn = TiHubDBAccess.getOpeConnecton();
			// check landmark table
			ps = conn.prepareStatement(query);
			ps.setString(1, "EWAY_LANDMARK");
			ps.setTimestamp(2, new Timestamp(cal.getTime().getTime()));
			rs = ps.executeQuery();
			if (rs.next()) {// changed landmark table
				// log.info("EWAY_LANDMARK changed");
				log.info("EWAY_LANDMARK changed");
				TiHubCanning.readLandmark();
				// log.info("EWAY_LANDMARK read finished");
				log.info("EWAY_LANDMARK read finished");
			}
			rs.close();
			ps.close();
			// check eway_layout
			ps = conn.prepareStatement(query);
			// ps.setString(1,"EWAY_LAYOUT");
			ps.setString(1, "EWAY_ENT_EXT_DESC"); // modified by Wangdy on 20041229
			ps.setTimestamp(2, new Timestamp(cal.getTime().getTime()));
			rs = ps.executeQuery();
			if (rs.next()) {// changed eway_layout table
				// log.info("EWAY_LAYOUT changed");
				// log.info("EWAY_LAYOUT changed");
				log.info("EWAY_ENT_EXT_DESC changed"); // modified by Wangdy on 20041229
				TiHubCanning.readEntranceExit();
				// log.info("EWAY_LAYOUT read finished");
				// log.info("EWAY_LAYOUT read finished");
				log.info("EWAY_ENT_EXT_DESC read finished"); // modified by Wangdy on 20041229
			}
			rs.close();
			ps.close();
			// check glide site
			ps = conn.prepareStatement(query);
			ps.setString(1, "GIS_GLIDE_SITE");
			ps.setTimestamp(2, new Timestamp(cal.getTime().getTime()));
			rs = ps.executeQuery();
			if (rs.next()) {// changed glide site table
				// log.info("GIS_GLIDE_SITE changed");
				log.info("GIS_GLIDE_SITE changed");
				TiHubCanning.readGlideSite();
				// log.info("GIS_GLIDE_SITE read finished");
				log.info("GIS_GLIDE_SITE read finished");
			}
			rs.close();
			ps.close();
			// check emas link propergate
			ps = conn.prepareStatement(query);
			ps.setString(1, "EMAS_LINK_MAPPING");
			ps.setTimestamp(2, new Timestamp(cal.getTime().getTime()));
			rs = ps.executeQuery();
			if (rs.next()) {// changed emas link mapping table
				// log.info("EMAS_LINK_MAPPING changed");
				log.info("EMAS_LINK_MAPPING changed");
				TiHubCurrTrafficInfo.getAllEmasLink();
				// log.info("EMAS_LINK_MAPPING read finished");
				log.info("EMAS_LINK_MAPPING read finished");
			}
			rs.close();
			ps.close();

			// ST 03/08/2010: added for RP147-EA
			// check ea link propagate
			ps = conn.prepareStatement(query);
			ps.setString(1, "EA_LINK_MAPPING");
			ps.setTimestamp(2, new Timestamp(cal.getTime().getTime()));
			rs = ps.executeQuery();
			if (rs.next()) {// changed ea link mapping table
				log.info("EA_LINK_MAPPING changed");
				TiHubCurrTrafficInfo.getAllEaLink();
				log.info("EA_LINK_MAPPING read finished");
			}
			rs.close();
			ps.close();

			// check corridor link
			ps = conn.prepareStatement(query);
			ps.setString(1, "CORRIDOR_LINK");
			ps.setTimestamp(2, new Timestamp(cal.getTime().getTime()));
			rs = ps.executeQuery();
			if (rs.next()) {// changed corridor link table
				// log.info("CORRIDOR_LINK changed");
				log.info("CORRIDOR_LINK changed");
				TiHubCurrTrafficInfo.getAllCorridorLink();
				// log.info("CORRIDOR_LINK read finished");
				log.info("CORRIDOR_LINK read finished");
			}
			rs.close();
			ps.close();
			// check carriageway
			ps = conn.prepareStatement(query);
			ps.setString(1, "GIS_CARRIAGEWAY");
			ps.setTimestamp(2, new Timestamp(cal.getTime().getTime()));
			rs = ps.executeQuery();
			if (rs.next()) {// changed carriageway table
				// log.info("GIS_CARRIAGEWAY changed");
				log.info("GIS_CARRIAGEWAY changed");
				TiHubReGetRoadLink.reGet();
				// log.info("GIS_CARRIAGEWAY read finished");
				log.info("GIS_CARRIAGEWAY read finished");
			}
			// check Link for KPE boundary
			ps = conn.prepareStatement(query);
			ps.setString(1, "KPE_LINK");
			ps.setTimestamp(2, new Timestamp(cal.getTime().getTime()));
			rs = ps.executeQuery();
			if (rs.next()) {// changed KPE link boundary
				log.info("KPE_LINK changed");
				TiHubFusedDataToKPEThread.init();
				log.info("KPE_LINK read finished");
			}
			rs.close();
			ps.close();
			// check Link for MCE boundary
			ps = conn.prepareStatement(query);
			ps.setString(1, "MCE_LINK");
			ps.setTimestamp(2, new Timestamp(cal.getTime().getTime()));
			rs = ps.executeQuery();
			if (rs.next()) {// changed MCE link boundary
				log.info("MCE_LINK changed");
				TiHubFusedDataToKPEThread.init();
				log.info("MCE_LINK read finished");
			}
			//
			// rs.close();
			// ps.close();
			// conn.close();
			// TiHubDBAccess.closeOPE(conn);
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("TiHubMappingUpdate.updateMapping "+e.toString());
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(ps);
			// TiHubDBAccess.close(conn);
			TiHubDBAccess.closeOPE(conn);
			query = null;
			cal = null;
		}
	}
}