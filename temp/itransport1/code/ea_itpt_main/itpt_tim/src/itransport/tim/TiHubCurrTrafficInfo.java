package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class stores all the current traffic information.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import itransport.EMASTrafficMeasure;
import itransport.ERPTrafficMeasure;
import itransport.FgVmsBitmap;
import itransport.JE1TrafficMeasure;
import itransport.KPEMCETrafficMeasure;
import itransport.STTrafficMeasure;
import itransport.SiteVolStruct;
import itransport.TCSTrafficMeasure;
import itransport.TSTrafficMeasure;
import itransport.ea.EAAdjustedSpeedData;
import itransport.ea.EATrafficMeasure;
import itransport.ea.FusedLinkSpeed;
import itransport.tim.db.TiHubDBAccess;
import itransport.tim.utils.TiHubConstant;

import java.math.BigDecimal;
import java.sql.Array;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.TreeMap;

import org.apache.log4j.Logger;

import ITransportKPE.TrafficData;

public class TiHubCurrTrafficInfo {
	private static final Logger log = Logger
			.getLogger(TiHubCurrTrafficInfo.class);

	/** constants definition to facilitate getting Current Traffic Data */

	public static final int ID_INDEX = 0;
	public static final int LINK_SPEED_INDEX = 1;
	public static final int LINK_VOL_INDEX = 2;
	public static final int LINK_LOS_INDEX = 3;
	public static final int LINK_OCC_INDEX = 3;
	public static final int HIST_LINK_OCC_INDEX = 4;

	public static final int EA_LINK_TYPE = 3;
	public static final int LINK_TYPE_INDEX = 3;

	/** EMAS mapping statement */
	final protected static String ROAD_LINK_QUERY = "SELECT no_of_lane, cat FROM gisdbo.GIS_CARRIAGEWAY WHERE link_id=?";
	/** TreeMap to store all the links which has traffic data */
	protected static Hashtable _linkTable = new Hashtable(35000);

	/** TreeMap to store the EMAS link propagations */
	protected static TreeMap _EmasMap = new TreeMap();

	// ST 05/08/2010: added for RP147 - EA

	// Stores all the EA links which has traffic data
	/** EA mapping statement */
	protected static Hashtable _eaLinkTable = new Hashtable(35000);

	/** TreeMap to store the EA link propagations */
	protected static TreeMap _EaMap = new TreeMap();
	// added for EA
	protected static ArrayList _EALinks = new ArrayList();
	
	/**
	 * ArrayList to store all the major corridor link ID. This information is
	 * read from the operational database.
	 */

	protected static ArrayList _CorridorLinkArray = new ArrayList(14791);
	protected static Hashtable _Web_IncidentList = new Hashtable();
	protected static Hashtable _Diss_IncidentList = new Hashtable();
	protected static Hashtable _Diss_IncidentListSync = new Hashtable();
	private static Hashtable _Web_AlarmList = new Hashtable();
	private static Hashtable _Diss_AlarmList = new Hashtable();
	private static Hashtable _Diss_VMSList = new Hashtable();

	private static HashMap<String, FgVmsBitmap> dissFgVmsList = new HashMap<String, FgVmsBitmap>();

	// ST 03/08/2010: added for RP147 - EA
	private static Hashtable dissEaVMSList = new Hashtable();
	private static Hashtable dissCMSList = new Hashtable();

	// modified by Wang Dongyun on 20050118 for KPE
	protected static ArrayList _KPELinks = new ArrayList();
	// added by Wang Dongyun for TrafficScan
	// ST august 2010: threashold changed according to requirements stated in
	// TIM FD ver. C
	// private static final double CONFIDENCE_LEVEL_1 = 0.2;
	// private static final double CONFIDENCE_LEVEL_2 = 0.4;
	// private static final double CONFIDENCE_LEVEL_3 = 0.5;
	private static final double CONFIDENCE_LEVEL_1 = 0.2;
	private static final double CONFIDENCE_LEVEL_2 = 0.5;
	private static final double CONFIDENCE_LEVEL_3 = 0.7;

	// ST 16/08/2010: added for RP147
	protected static Hashtable vmsLinkIdMapping = new Hashtable();
	protected static Hashtable glideSiteXYRoadName = new Hashtable();
	protected static Hashtable dissSimIncidentList = new Hashtable();
	private final static int MEASURE_TYPE = TiHubConstant
	.getEaMeasureTypeForFusion();
	private final static int MAINCARRIAGE_LANE_ID = 0;

	/** returns the singleton object */
	static {
		TiHubCurrTrafficInfo.init();
		// TiHubCurrTrafficInfo.getWeight();
	}

	/** get corridor link and EMAS link */
	private static void init() {
		// log.info("To initialise current traffic data obj");
		log.info("To initialise current traffic data obj");
		getAllCorridorLink();
		getAllEmasLink();
		// getAllGISCarriagewayLink();
		// ST 03/08/2010: added for RP147-EA
		// get all ea link ids
		getAllEaCarriagewayLink();
		// get ea link propagation table
		getAllEaLink();

	}

	// public static synchronized void getWeight()
	// {
	// _erp_speed_wt = TiHubConstant.getErpSpeedWeight();
	// _erp_vol_wt = TiHubConstant.getErpVolWeight();
	// _erp_occ_wt = TiHubConstant.getErpOccWeight();
	//
	// _emas_speed_wt = TiHubConstant.getEmasSpeedWeight();
	// _emas_vol_wt = TiHubConstant.getEmasVolWeight();
	// _emas_occ_wt = TiHubConstant.getEmasOccWeight();
	//
	// _jeye_speed_wt = TiHubConstant.getJeyeSpeedWeight();
	// _jeye_vol_wt = TiHubConstant.getJeyeVolWeight();
	// _jeye_occ_wt = TiHubConstant.getJeyeOccWeight();
	//
	// _ts_speed_wt = TiHubConstant.getTrafficScanSpeedWeight();
	//
	// _glide_vol_wt = TiHubConstant.getGlideVolWeight();
	// _glide_ds_wt = TiHubConstant.getGlideDSWeight();
	//
	// _speed_range = TiHubConstant.getSpeedRange();
	// _vol_range = TiHubConstant.getVolRange();
	// _occ_range = TiHubConstant.getOccRange();
	// _ds_range = TiHubConstant.getDSRange();
	// }

	/** updates current link data from EMAS data */
	public static void fuseEmasData(EMASTrafficMeasure[] traffic) {
		TiHubRoadLink road_link = null;
		ArrayList temp_vc = null;
		final int speed_range = TiHubConstant.getSpeedRange();
		final int vol_range = TiHubConstant.getVolRange();
		final int occ_range = TiHubConstant.getOccRange();
		final float speed_wt = TiHubConstant.getEmasSpeedWeight();
		final float vol_wt = TiHubConstant.getEmasVolWeight();
		final float occ_wt = TiHubConstant.getEmasOccWeight();

		// log.info("TiHubCurrTrafficInfo.fuseEmasData: " + traffic.length);
		log.info("TiHubCurrTrafficInfo.fuseEmasData: " + traffic.length);

		Connection conn = null;
		try {
			conn = TiHubDBAccess.getOpeConnecton();

			for (int i = 0; i < traffic.length; i++) {
				synchronized (_EmasMap) {
					temp_vc = (ArrayList) _EmasMap.get(new Integer(
							traffic[i].LinkId));
				}
				log.info("Traffic Link ID received : " + traffic[i].LinkId);
				if (temp_vc != null) {
					log.info("EMAS Map size =  " + temp_vc.size());
					for (int j = 0; j < temp_vc.size(); j++) {
						road_link = getRoadLink(
								((Integer) temp_vc.get(j)).intValue(), conn);
						if (road_link != null) {
							if ((traffic[i].AverageSpeed >= 0)
									&& (traffic[i].AverageSpeed <= speed_range)) {
								road_link.fuseSpeed(traffic[i].dateTime,
										speed_wt, traffic[i].AverageSpeed);
								// log.info("speed: "+traffic[i].AverageSpeed+"weight: "+emas_speed_wt_);
							}
							if ((traffic[i].FlowForAllVehicles >= 0)
									&& (traffic[i].FlowForAllVehicles <= vol_range)) {
								road_link.fuseVol(traffic[i].dateTime, vol_wt,
										traffic[i].FlowForAllVehicles);
							}
							if ((traffic[i].AverageOccupancyRate >= 0)
									&& (traffic[i].AverageOccupancyRate <= occ_range)) {
								road_link.fuseOcc(traffic[i].dateTime, occ_wt,
										traffic[i].AverageOccupancyRate);
							}
						}
					}
				} else {
					log.info("EMAS Map size =  0. No data fused.");
				}
			}
		} finally {
			TiHubDBAccess.closeOPE(conn);
			traffic = null;
		}
	}

	/** updates current link data from Short Tunnel data */
	public static void fuseSTData(STTrafficMeasure[] traffic) {
		TiHubRoadLink road_link = null;
		ArrayList temp_vc = null;
		final int speed_range = TiHubConstant.getSpeedRange();
		final int vol_range = TiHubConstant.getVolRange();
		final int occ_range = TiHubConstant.getOccRange();
		final float speed_wt = TiHubConstant.getSTSpeedWeight();
		final float vol_wt = TiHubConstant.getSTVolWeight();
		final float occ_wt = TiHubConstant.getSTOccWeight();

		log.info("TiHubCurrTrafficInfo.fuseSTData: " + traffic.length);

		Connection conn = null;
		try {
			conn = TiHubDBAccess.getOpeConnecton();

			for (int i = 0; i < traffic.length; i++) {
				if (traffic[i].laneID == -99) // carriageway
				{
					synchronized (_EmasMap) {
						temp_vc = (ArrayList) _EmasMap.get(new Integer(
								traffic[i].LinkId));
					}
					if (temp_vc != null) {
						for (int j = 0; j < temp_vc.size(); j++) {
							road_link = getRoadLink(
									((Integer) temp_vc.get(j)).intValue(), conn);
							if (road_link != null) {
								if ((traffic[i].averageSpeed >= 0)
										&& (traffic[i].averageSpeed <= speed_range)) {
									road_link.fuseSpeed(traffic[i].dateTime,
											speed_wt, traffic[i].averageSpeed);
								}
								if ((traffic[i].totalVolumn >= 0)
										&& (traffic[i].totalVolumn <= vol_range)) {
									road_link.fuseVol(traffic[i].dateTime,
											vol_wt, traffic[i].totalVolumn);
								}
								if ((traffic[i].averageOccupancy >= 0)
										&& (traffic[i].averageOccupancy <= occ_range)) {
									road_link
											.fuseOcc(traffic[i].dateTime,
													occ_wt,
													traffic[i].averageOccupancy);
								}
							}
						}
					}
				}
			}
		} finally {
			TiHubDBAccess.closeOPE(conn);
			traffic = null;
		}
	}

	// modified by Wang Dongyun on 20050118
	/** updates current link data from KPE data */
	public static void fuseKPEData(KPEMCETrafficMeasure[] traffic) {
		TiHubRoadLink road_link = null;
		ArrayList temp_vc = null;
		final int speed_range = TiHubConstant.getSpeedRange();
		final int vol_range = TiHubConstant.getVolRange();
		final int occ_range = TiHubConstant.getOccRange();
		final float speed_wt = TiHubConstant.getKPESpeedWeight();
		final float vol_wt = TiHubConstant.getKPEVolWeight();
		final float occ_wt = TiHubConstant.getKPEOccWeight();

		log.info("TiHubCurrTrafficInfo.KPEData: " + traffic.length);

		Connection conn = null;
		try {
			conn = TiHubDBAccess.getOpeConnecton();

			for (int i = 0; i < traffic.length; i++) {
				synchronized (_EmasMap) {
					temp_vc = (ArrayList) _EmasMap.get(new Integer(
							traffic[i].linkID));
				}
				if (temp_vc != null) {
					for (int j = 0; j < temp_vc.size(); j++) {
						road_link = getRoadLink(
								((Integer) temp_vc.get(j)).intValue(), conn);
						if (road_link != null) {
							if ((traffic[i].speed >= 0)
									&& (traffic[i].speed <= speed_range)) {
								road_link.fuseSpeed(traffic[i].dateTime,
										speed_wt, traffic[i].speed);
							}
							if ((traffic[i].vol >= 0)
									&& (traffic[i].vol <= vol_range)) {
								road_link.fuseVol(traffic[i].dateTime, vol_wt,
										traffic[i].vol);
							}
							if ((traffic[i].occ >= 0)
									&& (traffic[i].occ <= occ_range)) {
								road_link.fuseOcc(traffic[i].dateTime, occ_wt,
										traffic[i].occ);
							}
						}
					}
				}
			}
		} finally {
			TiHubDBAccess.closeOPE(conn);
			traffic = null;
		}
	}

	/** updates current link data from TrafScan data */
	public static void fuseTrafficScanData(TSTrafficMeasure[] traffic) {
		TiHubRoadLink road_link = null;
		final int speed_range = TiHubConstant.getSpeedRange();
		final float speed_wt = TiHubConstant.getTrafficScanSpeedWeight();

		// log.info("TiHubCurrTrafficInfo.fuseTrafficScanData: " +
		// traffic.length);
		log.info("TiHubCurrTrafficInfo.fuseTrafficScanData: " + traffic.length);

		Connection conn = null;
		try {
			conn = TiHubDBAccess.getOpeConnecton();

			for (int i = 0; i < traffic.length; i++) {
				road_link = getRoadLink(traffic[i].linkID, conn);
				if (road_link != null) {

					// ST august 2010: changed according to requirements stated
					// in TIM FD ver. C

					if ((traffic[i].averageSpeed >= 0)
							&& (traffic[i].averageSpeed <= speed_range)) {
						if ((traffic[i].averageSpeed > 50.0)
								|| ((traffic[i].averageSpeed <= 20.0) && (traffic[i].confidenceLevel > CONFIDENCE_LEVEL_3))
								|| ((traffic[i].averageSpeed > 20.0) && (traffic[i].confidenceLevel > CONFIDENCE_LEVEL_2))) {
							road_link.fuseSpeed(traffic[i].computedDate,
									speed_wt, traffic[i].averageSpeed);
						}
					}
				}
			}
		} finally {
			TiHubDBAccess.closeOPE(conn);
			traffic = null;
		}
	}

	/** updates current link data from Erp data */
	public static void fuseErpData(ERPTrafficMeasure[] traffic) {
		TiHubRoadLink road_link = null;
		final int speed_range = TiHubConstant.getSpeedRange();
		final int vol_range = TiHubConstant.getVolRange();
		final int occ_range = TiHubConstant.getOccRange();
		final float speed_wt = TiHubConstant.getErpSpeedWeight();
		final float vol_wt = TiHubConstant.getErpVolWeight();
		final float occ_wt = TiHubConstant.getErpOccWeight();

		// log.info("TiHubCurrTrafficInfo.fuseERPData: " + traffic.length);
		log.info("TiHubCurrTrafficInfo.fuseERPData: " + traffic.length);

		Connection conn = null;
		try {
			conn = TiHubDBAccess.getOpeConnecton();

			for (int i = 0; i < traffic.length; i++) {
				road_link = getRoadLink(traffic[i].LinkID, conn);
				if (road_link != null) {
					if ((traffic[i].AverageSpeed >= 0)
							&& (traffic[i].AverageSpeed <= speed_range)) {
						road_link.fuseSpeed(traffic[i].dateTime, speed_wt,
								traffic[i].AverageSpeed);
					}
					if ((traffic[i].Volume >= 0)
							&& (traffic[i].Volume <= vol_range)) {
						road_link.fuseVol(traffic[i].dateTime, vol_wt,
								traffic[i].Volume);
					}
					if ((traffic[i].Occupancy >= 0)
							&& (traffic[i].Occupancy <= occ_range)) {
						road_link.fuseOcc(traffic[i].dateTime, occ_wt,
								traffic[i].Occupancy);
					}
				}
			}
		} finally {
			TiHubDBAccess.closeOPE(conn);
			traffic = null;
		}
	}

	/** updates current link data from Jeyes data */
	public static void fuseJeyesData(JE1TrafficMeasure[] traffic) {
		TiHubRoadLink road_link = null;
		final int speed_range = TiHubConstant.getSpeedRange();
		final int vol_range = TiHubConstant.getVolRange();
		final int occ_range = TiHubConstant.getOccRange();
		final float speed_wt = TiHubConstant.getJeyeSpeedWeight();
		final float vol_wt = TiHubConstant.getJeyeVolWeight();
		final float occ_wt = TiHubConstant.getJeyeOccWeight();

		// log.info("TiHubCurrTrafficInfo.fuseJEYEData: " + traffic.length);
		log.info("TiHubCurrTrafficInfo.fuseJEYEData: " + traffic.length);

		Connection conn = null;
		try {
			conn = TiHubDBAccess.getOpeConnecton();

			for (int i = 0; i < traffic.length; i++) {
				road_link = getRoadLink(traffic[i].LinkID, conn);
				if (road_link != null) {
					if ((traffic[i].averageSpeed >= 0)
							&& (traffic[i].averageSpeed <= speed_range)) {
						road_link.fuseSpeed(traffic[i].dateTime, speed_wt,
								traffic[i].averageSpeed);
					}
					if ((traffic[i].Volume >= 0)
							&& (traffic[i].Volume <= vol_range)) {
						road_link.fuseVol(traffic[i].dateTime, vol_wt,
								traffic[i].Volume);
					}
					if ((traffic[i].Occupancy >= 0)
							&& (traffic[i].Occupancy <= occ_range)) {
						road_link.fuseOcc(traffic[i].dateTime, occ_wt,
								traffic[i].Occupancy);
					}
				}
			}
		} finally {
			TiHubDBAccess.closeOPE(conn);
			traffic = null;
		}
	}

	/** updates current Glide System Monitor data */
	/*
	 * public static void fuseGlideSMDData(long time, structSSData[] traffic) {
	 * TiHubRoadLink road_link;
	 * 
	 * log.info("TiHubCurrTraffInfo.fuseGLIDESMDData: " + traffic); for (int
	 * i=0; i<traffic.length; i++) { structLinkData[] link_struct =
	 * traffic[i].link; for (int j=0;j<link_struct.length;j++) { road_link =
	 * getRoadLink(link_struct[j].link_id); if (road_link != null) { if
	 * (link_struct[j].link_vol>=0 && link_struct[j].link_vol<=vol_range_) {
	 * road_link.fuseVol(time, glide_vol_wt_, link_struct[j].link_vol); } if
	 * (link_struct[j].link_ds>=0 && link_struct[j].link_ds<=ds_range_) {
	 * road_link.fuseVol(time, glide_ds_wt_, link_struct[j].link_ds); } } } } }
	 */

	/** updates current Glide System Monitor data */
	public static void fuseGlideDetectorData(final long time,
			SiteVolStruct[] traffic) {
		TiHubRoadLink road_link = null;
		final int vol_range = TiHubConstant.getVolRange();
		final float vol_wt = TiHubConstant.getGlideVolWeight();

		// log.info("TiHubCurrTrafficInfo.fuseGLIDEDetectorData: " +
		// traffic.length);
		// TiHubCommon.getErrorLog().write("TiHubCurrTrafficInfo.fuseGLIDEDetectorData: "
		// + traffic.length);
		// TiHubCommon.getErrorLog().write("GLIDE detector time: " + new
		// Date(time).toString());

		Connection conn = null;
		try {
			conn = TiHubDBAccess.getOpeConnecton();

			for (int i = 0; i < traffic.length; i++) {
				road_link = getRoadLink(traffic[i].linkId, conn);
				// TiHubCommon.getErrorLog().write("link_ID: " +
				// traffic[i].linkId+" link_Vol: "+traffic[i].linkVol);
				if (road_link != null) {
					if ((traffic[i].linkVol >= 0)
							&& (traffic[i].linkVol <= vol_range)) {
						road_link.fuseVol(time, vol_wt, traffic[i].linkVol);
					}
				}
			}
		} finally {
			TiHubDBAccess.closeOPE(conn);
			traffic = null;
		}
	}

	/** sets the estimated traffic data for road links */
	public static void setEstimateLinkTrafficData(final int linkId,
			final int speed, final int vol) {

		Connection conn = null;
		try {
			conn = TiHubDBAccess.getOpeConnecton();

			final TiHubRoadLink road_link = getRoadLink(linkId, conn);
			TiHubDBAccess.closeOPE(conn);

			if (road_link == null) {
				return;
			}
			road_link.setEstimateTrafficData(speed, vol);
		} finally {
			TiHubDBAccess.closeOPE(conn);
		}
	}

	/**
	 * get speed for the specified link id Wang Dongyun added on 20050114 for
	 * travel time calculation
	 */
	public static float getSpeed(final int linkId) {

		Connection conn = null;
		try {
			conn = TiHubDBAccess.getOpeConnecton();
			final TiHubRoadLink road_link = getRoadLink(linkId, conn);
			if (road_link == null) {
				return -10.0f;
			}
			final float spd = road_link.getFloatSpeed();
			return spd;
		} finally {
			TiHubDBAccess.closeOPE(conn);
		}
	}

	/** get all the corridor link ID from the operational database */
	public static void getAllCorridorLink() {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String txt = "SELECT link_id FROM dbo.CORRIDOR_LINK";
		try {
			conn = TiHubDBAccess.getOpeConnecton();
			ps = conn.prepareStatement(txt);
			ps.setQueryTimeout(300000);
			rs = ps.executeQuery(txt);
			synchronized (_CorridorLinkArray) {
				// modified by Wangdy on 20041012
				// _CorridorLinkArray = new ArrayList();
				_CorridorLinkArray.clear();

				while (rs.next()) {
					_CorridorLinkArray.add(new Integer(rs.getInt(1)));
				}
				// rs.close();
				// ps.close();
				// conn.close();
				// TiHubDBAccess.closeOPE(conn);
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubCurrTrafficInfo.getAllCorridorLink "+e.toString());
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(ps);
			// TiHubDBAccess.close(conn);
			TiHubDBAccess.closeOPE(conn);
			txt = null;
		}
	}

	/** get all the corridor link ID from the operational database */
	public static void getAllGISCarriagewayLink() {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String cat = null;
		int id = 0;
		Integer m_id = null;
		TiHubRoadLink rl = null;

		String txt = "SELECT link_id, cat, no_of_lane FROM gisdbo.GIS_CARRIAGEWAY";
		try {
			conn = TiHubDBAccess.getOpeConnecton();
			ps = conn.prepareStatement(txt);
			ps.setQueryTimeout(300000);
			rs = ps.executeQuery(txt);
			while (rs.next()) {
				id = rs.getInt(1);
				m_id = new Integer(id);
				cat = rs.getString(2);
				if ("CATA".equalsIgnoreCase(cat)) { // expressway
					rl = new TiHubRoadLink(id, rs.getInt(3), 0);
				} else {
					rl = new TiHubRoadLink(id, rs.getInt(3), 1);
				}
				_linkTable.put(m_id, rl);

			}
			log.debug("Init : the linkTable size is " + _linkTable.size());
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubCurrTrafficInfo.getAllCorridorLink "+e.toString());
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
			txt = null;
		}
	}

	/** get all the EA link ID from the operational database */
	public static void getAllEaCarriagewayLink() {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String cat = "";
		int id = 0;
		Integer m_id = null;
		TiHubRoadLink rl = null;

		String txt = "SELECT link_id, cat, no_of_lane FROM gisdbo.GIS_CARRIAGEWAY where type > -1";
		try {
			conn = TiHubDBAccess.getOpeConnecton();
			ps = conn.prepareStatement(txt);
			ps.setQueryTimeout(300000);
			rs = ps.executeQuery(txt);
			while (rs.next()) {
				id = rs.getInt(1);
				m_id = new Integer(id);
				cat = rs.getString(2);

				rl = new TiHubRoadLink(id, rs.getInt(3), 1);

				_eaLinkTable.put(m_id, rl);
			}
		} catch (final Exception e) {

			log.error(e);

		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(ps);

			try {
				if (conn != null) {
					conn.close();
				}
			} catch (final SQLException e) {
				log.error("Couldn't close GISDBO connection", e);
			}
			conn = null;
			txt = null;
		}
	}

	/**
	 * get all the corridor link ID and EMAS propagate link ID from the
	 * operational database
	 */
	public static void getAllEmasLink() {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Integer main_id = null;
		ArrayList id_list = null;
		Array arr = null;
		BigDecimal[] id_arr = null;
		String txt = "SELECT equip_link_id, emas_link FROM dbo.EMAS_LINK_MAPPING";

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			ps = conn.prepareStatement(txt);
			ps.setQueryTimeout(300000);
			rs = ps.executeQuery();
			synchronized (_EmasMap) {
				// modified by Wangdy on 20041012
				// _EmasMap = new TreeMap();
				_EmasMap.clear();

				while (rs.next()) {
					main_id = new Integer(rs.getInt(1));
					// String str = ""+main_id;
					arr = rs.getArray(2);
					id_arr = (BigDecimal[]) arr.getArray();
					id_list = new ArrayList();
					for (int i = 0; i < id_arr.length; i++) {
						id_list.add(new Integer((id_arr[i]).intValue()));
						// str += " "+((BigDecimal)id_arr[i]).intValue();
					}
					_EmasMap.put(main_id, id_list);
					// log.info(str);
				}
				// rs.close();
				// ps.close();
				// conn.close();
				// TiHubDBAccess.closeOPE(conn);
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubCurrTrafficInfo.getAllEmasLink "+e.toString());
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(ps);
			// TiHubDBAccess.close(conn);
			TiHubDBAccess.closeOPE(conn);
			arr = null;
			id_arr = null;
			txt = null;
		}
	}

	/**
	 * get all the corridor link ID and EA propagate link ID from the
	 * operational database
	 */
	public static void getAllEaLink() {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Integer main_id = null;
		ArrayList id_list = null;
		Array arr = null;
		BigDecimal[] id_arr = null;
		String txt = "SELECT equip_link_id, ea_link FROM dbo.EAC_LINK_MAPPING";

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			ps = conn.prepareStatement(txt);
			ps.setQueryTimeout(300000);
			rs = ps.executeQuery();
			synchronized (_EaMap) {

				_EaMap.clear();

				while (rs.next()) {
					main_id = new Integer(rs.getInt(1));
					arr = rs.getArray(2);
					id_arr = (BigDecimal[]) arr.getArray();
					id_list = new ArrayList();
					for (int i = 0; i < id_arr.length; i++) {
						id_list.add(new Integer((id_arr[i]).intValue()));
					}
					_EaMap.put(main_id, id_list);
				}

			}
		} catch (final Exception e) {
			log.error(e);
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(ps);
			TiHubDBAccess.closeOPE(conn);
			arr = null;
			id_arr = null;
			txt = null;
		}
	}

	/** returns a RoadLink, given its ID. */
	/**
	 * If db connection is provided as parameter, use it and do not close the
	 * connection.
	 */
	/**
	 * If db connection is not provided as parameter, create new connection and
	 * close it after using.
	 */
	private static TiHubRoadLink getRoadLink(final int id, Connection conn) {
		TiHubRoadLink rl = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String cat = null;
		boolean isSelfCreatedNewConnection = false;

		if(id != -1) {
			final Integer m_int = new Integer(id);
			// synchronized (_linkMap)
			// {
			rl = (TiHubRoadLink) _linkTable.get(m_int);
	
			if (rl == null) {
				try {
					// If no db connection is supplied, create new connection
					if (conn == null) {
						conn = TiHubDBAccess.getOpeConnecton();
						isSelfCreatedNewConnection = true;
					}
	
					ps = conn.prepareStatement(ROAD_LINK_QUERY);
					ps.setInt(1, id);
					ps.setQueryTimeout(300000);
					rs = ps.executeQuery();
					if (rs.next()) {
						cat = rs.getString(2);
						if (cat.equalsIgnoreCase("CATA")) { // expressway
							rl = new TiHubRoadLink(id, rs.getInt(1), 0);
						} else {
							rl = new TiHubRoadLink(id, rs.getInt(1), 1);
						}
	
						_linkTable.put(m_int, rl);
	
					} else {
						log.debug("Couldn't get roadLink for linkId=" + m_int);
					}
					// rs.close();
					// ps.close();
					// conn.close();
					// TiHubDBAccess.closeOPE(conn);
				} catch (final Exception e) {
					// e.printStackTrace();
					log.error(e);
					// TiHubCommon.getErrorLog().write("TiHubCurrTrafficInfo.getRoadLink "+e.toString());
				} finally {
					TiHubDBAccess.close(rs);
					TiHubDBAccess.close(ps);
					// TiHubDBAccess.close(conn);
					try {
						if (conn != null) {
							// Only close the connection if it is created here
							if (isSelfCreatedNewConnection) {
								conn.close();
							}
						}
					} catch (final SQLException e) {
						// TODO Auto-generated catch block
						log.error("Couldn't close GISDBO connection", e);
					}
					conn = null;
					cat = null;
				}
			}
			// }
		}
		
		return rl;
	}

	// modified by Wang Dongyun on 20051121 for TrafficScan
	/** returns a RoadLink, given its ID */
	// private static Hashtable getRoadLink(int[] linkArray)
	// {
	// Hashtable ht = new Hashtable();
	// TiHubRoadLink rl = null;
	// PreparedStatement ps = null;
	// ResultSet rs = null;
	// Connection conn = null;
	// String cat = null;
	//
	// try
	// {
	// conn = TiHubDBAccess.getOpeConnecton();
	// ps = conn.prepareStatement(ROAD_LINK_QUERY);
	// ps.setQueryTimeout(300000);
	// for (int i=0;i<linkArray.length;i++)
	// {
	// if ((i%1000)==0 || (i==(linkArray.length-1)))
	// {
	// log.info("" + i);
	// }
	// Integer m_int = new Integer(linkArray[i]);
	// rl = (TiHubRoadLink) _linkTable.get(m_int);
	// if (rl == null)
	// {
	// ps.setInt(1, linkArray[i]);
	// rs = ps.executeQuery();
	// if (rs.next())
	// {
	// cat = rs.getString(2);
	// if (cat.equalsIgnoreCase("CATA"))
	// { //expressway
	// rl = new TiHubRoadLink(linkArray[i], rs.getInt(1), 0);
	// }
	// else
	// {
	// rl = new TiHubRoadLink(linkArray[i], rs.getInt(1), 1);
	// }
	// rs.close();
	// _linkTable.put(m_int, rl);
	// ht.put(m_int,rl);
	// }
	// }
	// else
	// {
	// ht.put(m_int, rl);
	// }
	// }
	// }
	// catch (Exception e)
	// {
	// log.error(e);
	// }
	// finally
	// {
	// TiHubDBAccess.close(rs);
	// TiHubDBAccess.close(ps);
	// TiHubDBAccess.closeOPE(conn);
	// cat = null;
	// }
	// return ht;
	// }

	/**
	 * store results in a ArrayList, this is used for Web Server. The valid
	 * period for speed is 45 minutes (life span). If no current speed within 45
	 * minutes, the estimated data will be given. If no current and estimated
	 * data, this data won't be sent out.
	 */
	public static void getLinkDataForWeb(final ArrayList result) {
		TiHubRoadLink road_link = null;
		int[] id_value = null;
		int[] speed_value = null;
		ArrayList id_value_list = new ArrayList();
		ArrayList speed_value_list = new ArrayList();

		Enumeration enu = _linkTable.elements();
		while (enu.hasMoreElements()) {
			road_link = (TiHubRoadLink) enu.nextElement();
			if (road_link.getSpeedAndEstiLifeSpan() != 999) {
				id_value_list.add(new Integer(road_link.getLinkID()));
				// temp_val = road_link.getAllSpeed();
				speed_value_list.add(new Integer(road_link
						.getSpeedAndEstiLifeSpan()));
			}
		}
		if (id_value_list.size() != 0) {
			id_value = new int[id_value_list.size()];
			speed_value = new int[id_value_list.size()];
			for (int i = 0; i < id_value_list.size(); i++) {
				id_value[i] = ((Integer) id_value_list.get(i)).intValue();
				speed_value[i] = ((Integer) speed_value_list.get(i)).intValue();
			}
			result.add(ID_INDEX, id_value);
			result.add(LINK_SPEED_INDEX, speed_value);
		}
		road_link = null;
		id_value_list = null;
		speed_value_list = null;
		enu = null;
	}

	/**
	 * store results in a ArrayList, this is used for Dissemination Server. The
	 * valid period for speed and volume is 45 minutes (life span). If no
	 * current speed or current volume, the estimated data will be given. If no
	 * current and estimated data for speed or volume, the maximium value (99999
	 * for volume and 999 for speed) will be given. If both speed and volume no
	 * current and estimate data, this data won't be send out.
	 */
	public static void getLinkDataForDisse(final ArrayList result) {
		TiHubRoadLink road_link = null;
		int[] id_value = null;
		int[] speed_value = null;
		int[] volume_value = null;
		// ST december 2010: add link type arrayList. Dissem needs to differiate
		// expressway links from arterial road
		// links
		int[] linkType_value = null;

		ArrayList id_value_list = new ArrayList();
		ArrayList speed_value_list = new ArrayList();
		ArrayList volume_value_list = new ArrayList();

		// ST december 2010: add link type arrayList. Dissem needs to differiate
		// expressway links from arterial road
		// links
		ArrayList linkType_value_list = new ArrayList();

		Enumeration enu = _linkTable.elements();
		while (enu.hasMoreElements()) {
			road_link = (TiHubRoadLink) enu.nextElement();
			// not a EA link
			if ((TiHubRoadLink) _eaLinkTable.get(new Integer(road_link
					.getLinkID())) == null) {
				if (TiHubConstant.getEmasBlocked().equals("N")
						|| (TiHubConstant.getEmasBlocked().equals("Y") && road_link
								.getType() != 0)) {
					if ((road_link.getSpeedAndEstiLifeSpan() != 999)
							|| (road_link.getVolAndEstiLifeSpan() != 99999)) {
						id_value_list.add(new Integer(road_link.getLinkID()));
						// temp_val = road_link.getAllSpeed();
						speed_value_list.add(new Integer(road_link
								.getSpeedAndEstiLifeSpan()));
						volume_value_list.add(new Integer(road_link
								.getVolAndEstiLifeSpan()));
						linkType_value_list
								.add(new Integer(road_link.getType()));
					}
				}
			}
		}
		if (id_value_list.size() != 0) {
			id_value = new int[id_value_list.size()];
			speed_value = new int[id_value_list.size()];
			volume_value = new int[id_value_list.size()];
			linkType_value = new int[id_value_list.size()];

			for (int i = 0; i < id_value_list.size(); i++) {
				id_value[i] = ((Integer) id_value_list.get(i)).intValue();
				speed_value[i] = ((Integer) speed_value_list.get(i)).intValue();
				volume_value[i] = ((Integer) volume_value_list.get(i))
						.intValue();
				linkType_value[i] = ((Integer) linkType_value_list.get(i))
						.intValue();
			}
			result.add(ID_INDEX, id_value);
			result.add(LINK_SPEED_INDEX, speed_value);
			result.add(LINK_VOL_INDEX, volume_value);
			result.add(LINK_TYPE_INDEX, linkType_value);
		}
		road_link = null;
		id_value_list = null;
		speed_value_list = null;
		volume_value_list = null;
		linkType_value_list = null;
		enu = null;

		log.info("getLinkDataForDisse: result list size=" + result);
	}

	public static void getEaLinkDataForDisse(final ArrayList result) {
		TiHubRoadLink road_link = null;
		int[] id_value = null;
		int[] speed_value = null;
		int[] volume_value = null;

		// ST december 2010: add link type arrayList. Dissem needs to differiate
		// expressway links from arterial road
		// links
		int[] linkType_value = null;
		ArrayList id_value_list = new ArrayList();
		ArrayList speed_value_list = new ArrayList();
		ArrayList volume_value_list = new ArrayList();
		// ST december 2010: add link type arrayList. Dissem needs to differiate
		// expressway links from arterial road
		// links
		ArrayList linkType_value_list = new ArrayList();

		Enumeration enu = _linkTable.elements();

		while (enu.hasMoreElements()) {
			road_link = (TiHubRoadLink) enu.nextElement();

			// check if the link is a EA link

			if ((TiHubRoadLink) _eaLinkTable.get(new Integer(road_link
					.getLinkID())) != null) {

				if ((road_link.getSpeedAndEstiLifeSpan() != 999)
						|| (road_link.getVolAndEstiLifeSpan() != 99999)) {
					id_value_list.add(new Integer(road_link.getLinkID()));
					// temp_val = road_link.getAllSpeed();
					speed_value_list.add(new Integer(road_link
							.getSpeedAndEstiLifeSpan()));
					volume_value_list.add(new Integer(road_link
							.getVolAndEstiLifeSpan()));
					linkType_value_list.add(new Integer(EA_LINK_TYPE));
				}
			}
		}

		if (id_value_list.size() != 0) {

			id_value = new int[id_value_list.size()];
			speed_value = new int[id_value_list.size()];
			volume_value = new int[id_value_list.size()];
			linkType_value = new int[id_value_list.size()];
			for (int i = 0; i < id_value_list.size(); i++) {

				id_value[i] = ((Integer) id_value_list.get(i)).intValue();
				speed_value[i] = ((Integer) speed_value_list.get(i)).intValue();
				volume_value[i] = ((Integer) volume_value_list.get(i))
						.intValue();
				linkType_value[i] = ((Integer) linkType_value_list.get(i))
						.intValue();

				log.debug("id_value = " + id_value[i]);
				log.debug("speed_value = " + speed_value[i]);
				log.debug("volume_value = " + volume_value[i]);
				log.debug("linkType_value = " + linkType_value[i]);

			}
			result.add(ID_INDEX, id_value);
			result.add(LINK_SPEED_INDEX, speed_value);
			result.add(LINK_VOL_INDEX, volume_value);
			result.add(LINK_TYPE_INDEX, linkType_value);
		}
		road_link = null;
		id_value_list = null;
		speed_value_list = null;
		volume_value_list = null;
		linkType_value_list = null;

		enu = null;
		log.debug("getEaLinkDataForDisse. result size = " + result.size());
	}

	/**
	 * store results in a ArrayList, this is used for Telecom Server. The valid
	 * period for speed and volume is 45 minutes (life span). If no speed or
	 * volume within 45 minutes, a negetive value -10 will be given.
	 */
	// public static void getLinkDataForTelcom(ArrayList result)
	// {
	// TiHubRoadLink road_link = null;
	// int[] id_value = null;
	// int[] speed_value = null;
	// int[] volume_value = null;
	// ArrayList id_value_list = new ArrayList();
	// ArrayList speed_value_list = new ArrayList();
	// ArrayList volume_value_list = new ArrayList();
	//
	// Enumeration enu = _linkTable.elements();
	// while (enu.hasMoreElements())
	// {
	// road_link=(TiHubRoadLink)enu.nextElement();
	// if (road_link.getSpeedLifeSpan()>=0 || road_link.getVolLifeSpan()>=0)
	// {
	// id_value_list.add(new Integer(road_link.getLinkID()));
	// //temp_val = road_link.getAllSpeed();
	// speed_value_list.add(new Integer(road_link.getSpeedLifeSpan()));
	// volume_value_list.add(new Integer(road_link.getVolLifeSpan()));
	// }
	// }
	// if (id_value_list.size()!=0)
	// {
	// id_value = new int[id_value_list.size()];
	// speed_value = new int[id_value_list.size()];
	// volume_value = new int[id_value_list.size()];
	// for (int i=0;i<id_value_list.size();i++)
	// {
	// id_value[i] = ((Integer)id_value_list.get(i)).intValue();
	// speed_value[i] = ((Integer)speed_value_list.get(i)).intValue();
	// volume_value[i] = ((Integer)volume_value_list.get(i)).intValue();
	// }
	// result.add(ID_INDEX, id_value);
	// result.add(LINK_SPEED_INDEX, speed_value);
	// result.add(LINK_VOL_INDEX, volume_value);
	// }
	// road_link = null;
	// id_value_list = null;
	// speed_value_list = null;
	// volume_value_list = null;
	// enu = null;
	// }

	/**
	 * store results in a ArrayList, this is used for historcal database. The
	 * valid period for speed, volume, occ and los is 5 minutes (data fusion
	 * period). If no speed or volume or occ or los, an negetiave value -10 will
	 * be given.
	 */
	public static void getLinkDataForHist(final ArrayList result) {
		TiHubRoadLink road_link = null;
		int[] id_value = null;
		int[] speed_value = null;
		int[] volume_value = null;
		char[] los_value = null;
		int[] occ_value = null;
		int speed, vol;
		ArrayList id_value_list = new ArrayList();
		ArrayList speed_value_list = new ArrayList();
		ArrayList volume_value_list = new ArrayList();
		ArrayList los_value_list = new ArrayList();
		ArrayList occ_value_list = new ArrayList();

		Enumeration enu = _linkTable.elements();
		log.debug("Link table size for HistDB = " + _linkTable.size());
		while (enu.hasMoreElements()) {
			road_link = (TiHubRoadLink) enu.nextElement();
			speed = road_link.getIntSpeed();
			vol = road_link.getVol();
			log.debug("Link table size for HistDB. Speed = " + speed
					+ ", vol = " + vol);

			if ((speed >= 0) || (vol >= 0)) {
				id_value_list.add(new Integer(road_link.getLinkID()));
				// log.info("road link ID: "+road_link.getLinkID());
				speed_value_list.add(new Integer(speed));
				// log.info("road link speed: "+road_link.getIntSpeed());
				volume_value_list.add(new Integer(vol));
				// log.info("road link vol: "+road_link.getVol());
				los_value_list.add(new Character(road_link.getLos()));
				// log.info("road link los: "+road_link.getLos());
				occ_value_list.add(new Integer(road_link.getIntOcc()));
				// log.info("road link occ: "+road_link.getIntOcc());
			}
		}

		log.debug("Link table size for HistDB. idValueList size="
				+ id_value_list.size());
		if (id_value_list.size() != 0) {
			id_value = new int[id_value_list.size()];
			speed_value = new int[id_value_list.size()];
			volume_value = new int[id_value_list.size()];
			los_value = new char[id_value_list.size()];
			occ_value = new int[id_value_list.size()];
			for (int i = 0; i < id_value_list.size(); i++) {
				id_value[i] = ((Integer) id_value_list.get(i)).intValue();
				speed_value[i] = ((Integer) speed_value_list.get(i)).intValue();
				volume_value[i] = ((Integer) volume_value_list.get(i))
						.intValue();
				los_value[i] = ((Character) los_value_list.get(i)).charValue();
				occ_value[i] = ((Integer) occ_value_list.get(i)).intValue();
			}
			result.add(ID_INDEX, id_value);
			result.add(LINK_SPEED_INDEX, speed_value);
			result.add(LINK_VOL_INDEX, volume_value);
			result.add(LINK_LOS_INDEX, los_value);
			result.add(HIST_LINK_OCC_INDEX, occ_value);
		}
		road_link = null;
		id_value_list = null;
		speed_value_list = null;
		volume_value_list = null;
		los_value_list = null;
		occ_value_list = null;
		enu = null;

		// int count = 0;
		// for (int i=0; i<size; i++)
		// {
		// road_link = (TiHubRoadLink) iter.next();
		// id_value[count] = road_link.getLinkID();
		// speed_value[count] = road_link.getIntSpeed();
		// volume_value[count] = road_link.getVol();
		// los_value[count] = road_link.getLos();
		// occ_value[count] = road_link.getIntOcc();
		// if (speed_value[count]>=0 && volume_value[count]>=0)
		// {
		// count++;
		// }
		// }
		// result.add(SIZE_INDEX,new Integer(count));
		// result.add(ID_INDEX,id_value);
		// result.add(LINK_SPEED_INDEX,speed_value);
		// result.add(LINK_VOL_INDEX,volume_value);
		// result.add(LINK_LOS_INDEX,los_value);
		// result.add(HIST_LINK_OCC_INDEX,occ_value);
		// iter = null;
	}

	/**
	 * store results in a ArrayList, this is used for estimate traffic data. The
	 * valid period for speed and volume is 5 minutes (data fusion period). If
	 * no speed or volume, an negetiave value -10 will be given.
	 */
	public static void getLinkDataForEsti(final ArrayList result) {
		TiHubRoadLink road_link = null;
		int[] id_value = null;
		int[] speed_value = null;
		int[] volume_value = null;
		int speed, vol;
		ArrayList id_value_list = new ArrayList();
		ArrayList speed_value_list = new ArrayList();
		ArrayList volume_value_list = new ArrayList();

		Enumeration enu = _linkTable.elements();
		while (enu.hasMoreElements()) {
			road_link = (TiHubRoadLink) enu.nextElement();
			speed = road_link.getIntSpeed();
			vol = road_link.getVol();
			if ((speed >= 0) || (vol >= 0)) {
				id_value_list.add(new Integer(road_link.getLinkID()));
				// log.info("road link ID: "+road_link.getLinkID());
				speed_value_list.add(new Integer(speed));
				// log.info("road link speed: "+road_link.getIntSpeed());
				volume_value_list.add(new Integer(vol));
				// log.info("road link vol: "+road_link.getVol());
			}
		}
		if (id_value_list.size() != 0) {
			id_value = new int[id_value_list.size()];
			speed_value = new int[id_value_list.size()];
			volume_value = new int[id_value_list.size()];
			for (int i = 0; i < id_value_list.size(); i++) {
				id_value[i] = ((Integer) id_value_list.get(i)).intValue();
				speed_value[i] = ((Integer) speed_value_list.get(i)).intValue();
				volume_value[i] = ((Integer) volume_value_list.get(i))
						.intValue();
			}
			result.add(ID_INDEX, id_value);
			result.add(LINK_SPEED_INDEX, speed_value);
			result.add(LINK_VOL_INDEX, volume_value);
		}
		road_link = null;
		id_value_list = null;
		speed_value_list = null;
		volume_value_list = null;
		enu = null;
	}

	/**
	 * store results in a ArrayList, this is used for Inference Module. The
	 * result is only for corridor links. The valid period for speed, volume,
	 * occ is 5 minutes (data fusion period). If no speed or volume or occ or
	 * ds, an negetiave value -10 will be given.
	 */
	public static void getLinkDataForInf(final ArrayList result) {
		TiHubRoadLink road_link = null;
		int[] id_value = null;
		float[] speed_value = null;
		int[] volume_value = null;
		float[] occ_value = null;
		int id = 0;
		ArrayList id_value_list = new ArrayList();
		ArrayList speed_value_list = new ArrayList();
		ArrayList volume_value_list = new ArrayList();
		ArrayList occ_value_list = new ArrayList();

		Enumeration enu = _linkTable.elements();
		while (enu.hasMoreElements()) {
			road_link = (TiHubRoadLink) enu.nextElement();
			id = road_link.getLinkID();
			synchronized (_CorridorLinkArray) {
				if (_CorridorLinkArray.contains(new Integer(id))) { // major
																	// corridor
					id_value_list.add(new Integer(road_link.getLinkID()));
					speed_value_list.add(new Float(road_link.getFloatSpeed()));
					volume_value_list.add(new Integer(road_link.getVol()));
					occ_value_list.add(new Float(road_link.getFloatOcc()));
				}
			}
		}
		if (id_value_list.size() != 0) {
			id_value = new int[id_value_list.size()];
			speed_value = new float[id_value_list.size()];
			volume_value = new int[id_value_list.size()];
			occ_value = new float[id_value_list.size()];
			for (int i = 0; i < id_value_list.size(); i++) {
				id_value[i] = ((Integer) id_value_list.get(i)).intValue();
				speed_value[i] = ((Float) speed_value_list.get(i)).floatValue();
				volume_value[i] = ((Integer) volume_value_list.get(i))
						.intValue();
				occ_value[i] = ((Float) occ_value_list.get(i)).floatValue();
			}
			result.add(ID_INDEX, id_value);
			result.add(LINK_SPEED_INDEX, speed_value);
			result.add(LINK_VOL_INDEX, volume_value);
			result.add(LINK_OCC_INDEX, occ_value);
		}
		road_link = null;
		id_value_list = null;
		speed_value_list = null;
		volume_value_list = null;
		occ_value_list = null;
		enu = null;
	}

	/**
	 * store results in a ArrayList, this is used for KPE. The result is only
	 * for KPE links. The valid period for speed, volume, occ is 5 minutes (data
	 * fusion period). If no speed or volume or occ, an default value (speed is
	 * 999,vol is 99999, occ is 999) will be given.
	 */
	public static void getLinkDataForKPE(final ArrayList result) {
		TiHubRoadLink road_link = null;
		final int id = 0;
		int speed = 0, vol = 0;
		float occ = 0;
		Integer mLink = null;

		synchronized (_KPELinks) {
			for (int i = 0; i < _KPELinks.size(); i++) {
				mLink = (Integer) _KPELinks.get(i);
				if (_linkTable.containsKey(mLink)) {// fused data contains KPE
													// link
					road_link = (TiHubRoadLink) _linkTable.get(mLink);
					speed = road_link.getIntSpeed();
					// TiHubCommon.getErrorLog().write("fused link ID:"+road_link.getLinkID()+" speed:"+road_link.getIntSpeed()+" vol:"+road_link.getVol());
					if (speed < 0) {
						speed = 999;
					}
					vol = road_link.getVol();
					if (vol < 0) {
						vol = 29999;
					}
					occ = road_link.getFloatOcc();
					if (occ < 0) {
						occ = 9999;
					}
				} else {// fused data doesn't contain KPE link
					speed = 999;
					vol = 29999;
					occ = 9999;
				}
				result.add(new TrafficData((short) speed, occ,
						 999, (short) vol, (short) 29999, (short) 29999,
						(short) 29999, (short) 29999, (short) 29999, ""
								+ mLink.intValue()));
			}
		}
		road_link = null;
		mLink = null;
	}

	/**
	 * store results in a ArrayList, this is used for EA. The result is only for
	 * EA links. The valid period for speed is 5 minutes (send fused speed to ea
	 * period). If no speed, -1 will be given.
	 */
	public static void getLinkDataForEA(ArrayList result) {
		long time = System.currentTimeMillis();

		// Process each ea link from config
		for (int i = 0; i < _EALinks.size(); i++) {
			Integer linkId = (Integer) _EALinks.get(i);

			// If the link table have road link record
			if (_linkTable.containsKey(linkId)) {

				// Get the speed reading from road link record
				TiHubRoadLink road_link = (TiHubRoadLink) _linkTable
						.get(linkId);
				float speed = road_link.getFloatSpeed();

				// if no speed or unavailable, default speed for EA is -1
				if (speed < 0) {
					speed = -1;
				}
				result.add(new FusedLinkSpeed(linkId, speed, time));
			} else {

				// No speed for the EA Link ID, default to -1
				result.add(new FusedLinkSpeed(linkId, -1, time));
			}

		}
	}

	/**
	 * store results in a ArrayList, this is used for operational database. The
	 * valid period for speed, volume and los is 5 minutes (data fusion period).
	 * If no speed or volume, an estimated data will be given. If no estimated
	 * data, 999 for speed or 99999 for vol or ' ' for los will be given.
	 */
	public static void getLinkDataForCurrDB(final ArrayList result) {
		TiHubRoadLink road_link = null;
		int[] id_value = null;
		int[] speed_value = null;
		int[] volume_value = null;
		char[] los_value = null;
		int speed, vol;
		ArrayList id_value_list = new ArrayList();
		ArrayList speed_value_list = new ArrayList();
		ArrayList volume_value_list = new ArrayList();
		ArrayList los_value_list = new ArrayList();

		log.info("all the traffic data size is " + _linkTable.size());

		Enumeration enu = _linkTable.elements();
		while (enu.hasMoreElements()) {
			road_link = (TiHubRoadLink) enu.nextElement();
			speed = road_link.getSpeedCurrDBAndEsti();
			vol = road_link.getVolCurrDBAndEsti();
			// log.info("speed "+speed+" vol "+vol);
			if ((speed != 999) || (vol != 99999)) {
				id_value_list.add(new Integer(road_link.getLinkID()));
				speed_value_list.add(new Integer(speed));
				volume_value_list.add(new Integer(vol));
				los_value_list.add(new Character(road_link.getLos()));
			}
		}
		if (id_value_list.size() != 0) {
			id_value = new int[id_value_list.size()];
			speed_value = new int[id_value_list.size()];
			volume_value = new int[id_value_list.size()];
			los_value = new char[id_value_list.size()];
			for (int i = 0; i < id_value_list.size(); i++) {
				id_value[i] = ((Integer) id_value_list.get(i)).intValue();
				speed_value[i] = ((Integer) speed_value_list.get(i)).intValue();
				volume_value[i] = ((Integer) volume_value_list.get(i))
						.intValue();
				los_value[i] = ((Character) los_value_list.get(i)).charValue();
			}
			result.add(ID_INDEX, id_value);
			result.add(LINK_SPEED_INDEX, speed_value);
			result.add(LINK_VOL_INDEX, volume_value);
			result.add(LINK_LOS_INDEX, los_value);
		}
		id_value_list = null;
		speed_value_list = null;
		volume_value_list = null;
		los_value_list = null;
		enu = null;
	}

	public static Hashtable getDissSimIncidentList() {
		return dissSimIncidentList;
	}

	public static void setDissSimIncidentList(Hashtable dissSimIncidentList) {
		TiHubCurrTrafficInfo.dissSimIncidentList = dissSimIncidentList;
	}

	public static Hashtable get_Diss_IncidentList() {
		return _Diss_IncidentList;
	}

	public static void set_Diss_IncidentList(Hashtable dissIncidentList) {
		_Diss_IncidentList = dissIncidentList;
	}

	public static Hashtable get_Web_IncidentList() {
		return _Web_IncidentList;
	}

	public static void set_Web_IncidentList(Hashtable webIncidentList) {
		_Web_IncidentList = webIncidentList;
	}

	/** re-set the estimate value */
	public static void resetEstiValue() {
		TiHubRoadLink road_link = null;

		Enumeration enu = _linkTable.elements();
		while (enu.hasMoreElements()) {
			road_link = (TiHubRoadLink) enu.nextElement();
			road_link.setEstimateTrafficData(-10, -10);
		}
		enu = null;
		// road_link = null;
	}

	public static void setDissVMSList(final Hashtable _Diss_VMSList) {
		TiHubCurrTrafficInfo._Diss_VMSList = _Diss_VMSList;
	}

	public static Hashtable getDissVMSList() {
		return _Diss_VMSList;
	}

	public static void setDissFgVmsList(
			HashMap<String, FgVmsBitmap> dissFgVmsList) {
		TiHubCurrTrafficInfo.dissFgVmsList = dissFgVmsList;
	}

	public static HashMap<String, FgVmsBitmap> getDissFgVmsList() {
		return dissFgVmsList;
	}

	// ST 05/08/2010: added for RP147 - EA
	public static Hashtable getDissEaVMSList() {
		return dissEaVMSList;
	}

	// ST 05/08/2010: added for RP147 - EA
	public static Hashtable getDissCMSList() {
		return dissCMSList;
	}

	public static void setWebAlarmList(final Hashtable _Web_AlarmList) {
		TiHubCurrTrafficInfo._Web_AlarmList = _Web_AlarmList;
	}

	public static Hashtable getWebAlarmList() {
		return _Web_AlarmList;
	}

	public static void setDissAlarmList(final Hashtable _Diss_AlarmList) {
		TiHubCurrTrafficInfo._Diss_AlarmList = _Diss_AlarmList;
	}

	public static Hashtable getDissAlarmList() {
		return _Diss_AlarmList;
	}

	/** updates current link data from EA data */
	public static void fuseEaData(EATrafficMeasure[] traffic) {
		TiHubRoadLink road_link = null;
		ArrayList temp_vc = null;
		final int speed_range = TiHubConstant.getSpeedRange();
		final int vol_range = TiHubConstant.getVolRange();
		final int occ_range = TiHubConstant.getOccRange();

		final float vol_wt = TiHubConstant.getEaVolWeight();
		final float occ_wt = TiHubConstant.getEaOccWeight();
		final float speed_wt = TiHubConstant.getEaSpeedWeight();

		log.info("TiHubCurrTrafficInfo.fuseEaData: " + traffic.length);

		Connection conn = null;
		try {
			conn = TiHubDBAccess.getOpeConnecton();

			int filteredMeasureTypeCount = 0;
			int filteredLaneIDCount = 0;
			int fusedCount = 0;

			for (int i = 0; i < traffic.length; i++) {
				if (traffic[i].measureType != MEASURE_TYPE) {
					filteredMeasureTypeCount++;
				} else if (traffic[i].laneId != MAINCARRIAGE_LANE_ID) {
					filteredLaneIDCount++;
				} else {
					fusedCount++;
					// Fusion with propagation
					synchronized (_EaMap) {
						temp_vc = (ArrayList) _EaMap.get(new Integer(
								traffic[i].linkId));
					}
					log.info("\nTraffic Link ID received : "
							+ traffic[i].linkId);
					if (temp_vc != null) {
						log.info("Propagation to (" + temp_vc.size()
								+ ") links");
						for (int j = 0; j < temp_vc.size(); j++) {
							road_link = getRoadLink(
									((Integer) temp_vc.get(j)).intValue(), conn);
							if (road_link != null) {
								log.debug("Start fuseVol; Current data: link =  "
										+ road_link.getLinkID());

								// Fuse volume
								if ((traffic[i].volume >= 0)
										&& (traffic[i].volume <= vol_range)) {
									road_link.fuseVol(traffic[i].detTime,
											vol_wt, traffic[i].volume);
								}

							}
							
							// ST: fuse spot speed if EA_FUSED_SPEED_TYPE =1.
							if (TiHubConstant.getEaFusedSpeedType() == 1) {
								if (road_link != null && (traffic[i].averageSpeed >= 0)
										&& (traffic[i].averageSpeed <= speed_range)) {
									road_link.fuseSpeed(traffic[i].detTime, speed_wt,
											traffic[i].averageSpeed);
								}
							}
						}
					} else {
						log.info("The link couldn't be found in the propagation table. No data (volume) fused.");
					}
					// end fusion with propagation

					// Fuse occupancy (without propagation)
					road_link = getRoadLink(traffic[i].linkId, conn);
					if (road_link != null && (traffic[i].averageOccupancy >= 0)
							&& (traffic[i].averageOccupancy <= occ_range)) {
						log.debug("Start fuseOcc; Current data: link =  "
								+ road_link.getLinkID());
						road_link.fuseOcc(traffic[i].detTime, occ_wt,
								traffic[i].averageOccupancy);
					}
				}
			}
			log.info("EA_FUSED_TRAFFIC_MEASURE - Fused Data = " + fusedCount + "; Filtered MeasureType = "+filteredMeasureTypeCount+"; Filtered LaneID= "+filteredLaneIDCount+";");
		} finally {
			TiHubDBAccess.closeOPE(conn);
			traffic = null;
		}
	}

	/** updates current link data from EA data */
	public static void fuseEaAdjustedSpeed(EAAdjustedSpeedData[] traffic) {
		TiHubRoadLink road_link = null;
		ArrayList temp_vc = null;
		final float speed_wt = TiHubConstant.getEaSpeedWeight();
		final int speed_range = TiHubConstant.getSpeedRange();

		log.info("TiHubCurrTrafficInfo.fuseEaAdjustedSpeed: " + traffic.length);

		Connection conn = null;
		try {
			conn = TiHubDBAccess.getOpeConnecton();

			for (int i = 0; i < traffic.length; i++) {

				// ST 22/09/2010: only the measure type defined in the
				// properties file should be used for fusion
				if (traffic[i].measureType == MEASURE_TYPE) {
					synchronized (_EaMap) {
						temp_vc = (ArrayList) _EaMap.get(new Integer(
								traffic[i].linkId));
					}
					log.info("Traffic Link ID received : " + traffic[i].linkId);
					if (temp_vc != null) {
						log.info("Propagation to (" + temp_vc.size()
								+ ") links");
						for (int j = 0; j < temp_vc.size(); j++) {
							road_link = getRoadLink(
									((Integer) temp_vc.get(j)).intValue(), conn);
							if (road_link != null) {
								log.debug("Start fuseSpeed; Current data: link =  "
										+ road_link.getLinkID());

								// ST: EA speed will be fused from adjusted
								// speed
								// ST: no propagation for occupancy
								// only volume is fused from traffic measure
								// data
								if ((traffic[i].adjustedSpeed >= 0)
										&& (traffic[i].adjustedSpeed <= speed_range)) {
									road_link.fuseSpeed(traffic[i].timestamp,
											speed_wt, traffic[i].adjustedSpeed);

								}

							}
						}
					} else {
						log.info("The link couldn't be found in the propagation table =  0. No speed data fused.");
					}
				}

			}
		} finally {
			TiHubDBAccess.closeOPE(conn);
			traffic = null;
		}
	}

	public static void fuseTcsData(TCSTrafficMeasure[] tcs_list) {
		final int speed_range = TiHubConstant.getSpeedRange();
		final int vol_range = TiHubConstant.getVolRange();
		final int occ_range = TiHubConstant.getOccRange();

		final float vol_wt = TiHubConstant.getTcsVolWeight();
		final float occ_wt = TiHubConstant.getEaOccWeight();
		final float speed_wt = TiHubConstant.getEaSpeedWeight();

		log.info("TiHubCurrTrafficInfo.fuseTcsData: " + tcs_list.length);

		Connection conn = null;
		TiHubRoadLink road_link = null;

		try {
			conn = TiHubDBAccess.getOpeConnecton();

			for (int i = 0; i < tcs_list.length; i++) {
				
				if (tcs_list[i].measureType == TiHubConstant
						.getTcsMeasureTypeForFusion()) {

					road_link = getRoadLink(tcs_list[i].linkId, conn);

					if (road_link != null) {
						log.info("Start TCS fusion; Current data: link="
								+ road_link.getLinkID());

						if ((tcs_list[i].volume >= 0)
								&& (tcs_list[i].volume <= vol_range)) {
							road_link.fuseVol(tcs_list[i].dateTime, vol_wt,
									tcs_list[i].volume);
						}

						if (tcs_list[i].averageOccupancy >= 0
								&& tcs_list[i].averageOccupancy <= occ_range) {
							road_link.fuseOcc(tcs_list[i].dateTime, occ_wt,
									tcs_list[i].averageOccupancy);
						}

						if (Math.abs(tcs_list[i].averageSpeed - 0.0f) < 0.001f
							&& tcs_list[i].averageOccupancy == 0
							&& tcs_list[i].volume == 0) {
							log.debug("Skip TCS speed fusion for 0 speed, 0 vol, 0 occ link=" + road_link.getLinkID());
						} else if (tcs_list[i].averageSpeed >= 0 && tcs_list[i].averageSpeed <= speed_range) {
							road_link.fuseSpeed(tcs_list[i].dateTime, speed_wt, tcs_list[i].averageSpeed);
						}

					} else {
						log.warn("Cannot get Road Link for linkId="
								+ tcs_list[i].linkId);
					}
				}
				
			}
		} finally {
			TiHubDBAccess.closeOPE(conn);
		}
	}
}
