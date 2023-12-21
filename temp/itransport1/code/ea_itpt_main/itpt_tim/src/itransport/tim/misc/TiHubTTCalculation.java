package itransport.tim.misc;

/**
 * <p>Title: </p>
 * <p>Description: This class is used to calculate travel time for KPE.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Wang DongYun
 * @version 1.0
 */

import itransport.ea.EATravelTimeData;
import itransport.tim.TiHubCurrTrafficInfo;
import itransport.tim.db.TiHubDBAccess;
import itransport.tim.utils.TiHubConstant;

import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.log4j.Logger;

import ITransportKPE.TravelTimeData;

public class TiHubTTCalculation {
	private static final Logger log = Logger.getLogger(TiHubTTCalculation.class);
	
	public static Hashtable _TTLinks = new Hashtable();
	public static ArrayList _TravelTime = new ArrayList();

	// ST 11/08/2010: added for RP147-EA
	public static Hashtable eaTTLinks = new Hashtable();
	public static Hashtable eaOdIdDesc = new Hashtable();
	public static Hashtable<String, EATravelTimeData> eaTravelTime = new Hashtable<String, EATravelTimeData>();
	public static ArrayList travelTimeFromEA = new ArrayList();

	/** default constructor */
	public TiHubTTCalculation() {
	}

	/** get all the link ID based on the extrance/exit pair */
	public static void init() {
		// link direction follows the travelling direction, and link kilometer mark is
		// the link starting point.
		final String str_refpoint = "SELECT eway_name,dir,ref_point FROM dbo.EWAY_ENT_EXT_DESC WHERE obj_id=?";
		final String str_link_dir1 = "SELECT link_id,km_mark from dbo.EWAY_KM_LINK_MAPPING WHERE eway_name=? and dir=1 and km_mark>=? and km_mark<? order by km_mark";
		final String str_link_dir2 = "SELECT link_id,km_mark from dbo.EWAY_KM_LINK_MAPPING WHERE eway_name=? and dir=2 and km_mark>? and km_mark<=? order by km_mark desc";
		PreparedStatement ps = null, ps1 = null;
		Connection conn = null;
		ResultSet rs = null, rs_refpoint = null, rs_link = null;
		float start_point = 0.0f, end_point = 0.0f, temp_len1 = 0.0f, temp_len2 = 0.0f, temp_len = 0.0f, seg_len = 0.0f;
		int linkid = 0;
		String ename = null, ent_name = null, pre_ent_name = null, ext_name = null, continue_flag = null;
		int dir = 0;
		Hashtable ht_link = new Hashtable();

		try {
			log.info("Start loading KPE travel time entrance/exit file");
			// read KPE travel time configuration file
			readTTConfig();
			conn = TiHubDBAccess.getOpeConnecton();
			if (conn == null) {
				return;
			}
			ps = conn
					.prepareStatement("SELECT ent_name,ext_name,continue_flag FROM dbo.KPE_MCE_TT_ENT_EXT order by seq_no");
			rs = ps.executeQuery();
			synchronized (_TTLinks) {
				_TTLinks.clear();
				while (rs.next()) { // retrieve all entrance/exit pair for KPE travel time calculation
					ent_name = rs.getString(1);
					ext_name = rs.getString(2);
					continue_flag = rs.getString(3);
					if (continue_flag.equalsIgnoreCase("Y") && (pre_ent_name == null)) {
						pre_ent_name = ent_name;
					}

					// get the entrance informaiton
					ps1 = conn.prepareStatement(str_refpoint);
					ps1.setString(1, ent_name);
					rs_refpoint = ps1.executeQuery();
					if (rs_refpoint.next()) {
						ename = rs_refpoint.getString(1);
						dir = rs_refpoint.getInt(2);
						start_point = rs_refpoint.getFloat(3);
					} else {
						log.warn("Cannot found entrance name in EWAY_ENT_EXT_DESC: " + ent_name);
						continue;
					}
					rs_refpoint.close();
					ps1.close();
					// get the exit informaiton
					ps1 = conn.prepareStatement(str_refpoint);
					ps1.setString(1, ext_name);
					rs_refpoint = ps1.executeQuery();
					if (rs_refpoint.next()) {
						end_point = rs_refpoint.getFloat(3);
					} else {
						log.warn("Cannot found exit name in EWAY_ENT_EXT_DESC: " + ext_name);
						continue;
					}
					rs_refpoint.close();
					ps1.close();
					// get the link ID and length between start point and end point
					if (dir == 1) {
						ps1 = conn.prepareStatement(str_link_dir1);
						ps1.setString(1, ename);
						ps1.setFloat(2, start_point);
						ps1.setFloat(3, end_point);
						rs_link = ps1.executeQuery();
						rs_link.next();
						linkid = rs_link.getInt(1);
						temp_len1 = rs_link.getFloat(2);
						while (rs_link.next()) {
							temp_len2 = rs_link.getFloat(2);
							temp_len = temp_len2 - temp_len1;
							ht_link.put(new Integer(linkid), new Float(temp_len));
							seg_len += temp_len;
							linkid = rs_link.getInt(1);
							temp_len1 = temp_len2;
						}
						temp_len = end_point - temp_len1;
						ht_link.put(new Integer(linkid), new Float(temp_len));
						seg_len += temp_len;
					} else { // dir=2
						ps1 = conn.prepareStatement(str_link_dir2);
						ps1.setString(1, ename);
						ps1.setFloat(2, end_point);
						ps1.setFloat(3, start_point);
						rs_link = ps1.executeQuery();
						rs_link.next();
						linkid = rs_link.getInt(1);
						temp_len2 = rs_link.getFloat(2);
						while (rs_link.next()) {
							temp_len1 = rs_link.getFloat(2);
							temp_len = temp_len2 - temp_len1;
							ht_link.put(new Integer(linkid), new Float(temp_len));
							seg_len += temp_len;
							linkid = rs_link.getInt(1);
							temp_len2 = temp_len1;
						}
						temp_len = temp_len2 - end_point;
						ht_link.put(new Integer(linkid), new Float(temp_len));
						seg_len += temp_len;
					}
					rs_link.close();
					ps1.close();
					if (continue_flag.equalsIgnoreCase("N")) {
						if (pre_ent_name != null) {
							ent_name = pre_ent_name;
						}
						_TTLinks.put(ent_name + "," + ext_name + "," + seg_len, ht_link);
						log.info(ent_name + "," + ext_name + "," + seg_len);
						final Enumeration enu = ht_link.keys();
						while (enu.hasMoreElements()) {
							final Integer mid = (Integer) enu.nextElement();
							final Float mlen = (Float) ht_link.get(mid);
							log.info("" + mid.intValue() + ":" + mlen.floatValue());
						}
						ht_link = new Hashtable();
						seg_len = 0.0f;
						// pre_ent_name=ent_name;
					}
				}
			}
			log.info("end loading KPE travel time entrance/exit file");
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// itransport.tim.TiHubCommon.getErrorLog().write("TiHubCanning.readLandmark "+e.toString());
		} finally {
			TiHubDBAccess.close(rs_refpoint);
			TiHubDBAccess.close(rs_link);
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(ps);
			TiHubDBAccess.close(ps1);
			TiHubDBAccess.closeOPE(conn);
		}
	}

	public static void initForEa() {
		// link direction follows the travelling direction, and link kilometer mark is
		// the link starting point.
		final String strRefPoint = "SELECT distinct tt.ea_odid, tt.origin origin_id, tt.destination dest_id, tt.origin_link_id, tt.destination_link_id, oriInters.loc_desc origin_name,desInters.loc_desc destination_name FROM dbo.EAC_TT_OD tt,gisdbo.gis_glide_site oriSite,gisdbo.gis_glide_site desSite,gisdbo.gis_intersection oriInters,gisdbo.gis_intersection desInters WHERE tt.origin = oriSite.site_id and oriSite.node_id = oriInters.node_id and tt.destination = desSite.site_id and desSite.node_id = desInters.node_id order by EA_ODID";
		// final String strLinksDir1 =
		// "SELECT link_id, km_mark from dbo.EAC_KM_LINK_MAPPING WHERE eac_id=? and dir=1 and km_mark>=? and km_mark<? order by km_mark asc";
		// final String strLinksDir2 =
		// "SELECT link_id, km_mark from dbo.EAC_KM_LINK_MAPPING WHERE eac_id=? and dir=2 and km_mark>? and km_mark<=? order by km_mark desc";
		PreparedStatement ps = null, ps1 = null;
		Connection conn = null;
		ResultSet rs = null, rsLink = null;
		float tempLen1 = 0.0f, tempLen2 = 0.0f, tempLen = 0.0f, segLen = 0.0f;
		int linkId = 0, segmentDir = 0, originLinkId = 0, destinationLinkId = 0;
		int odId = -1;
		String eacId = null, origName = null, destName = null;
		Hashtable htLinks = new Hashtable();
		float originKmMark = 0.0f, destKmMark = 0.0f;

		try {
			log.info("Start loading EA travel time origin-destination");
			// read EA travel time configuration file

			conn = TiHubDBAccess.getOpeConnecton();
			if (conn == null) {
				return;
			}
			ps = conn.prepareStatement(strRefPoint);
			rs = ps.executeQuery();

			eaTTLinks.clear();
			eaOdIdDesc.clear();
			while (rs.next()) { // retrieve all entrance/exit pair for KPE travel time calculation
				origName = removeDuplicatedRoadName(rs.getString("origin_name"));
				destName = removeDuplicatedRoadName(rs.getString("destination_name"));
				// originKmMark = rs.getFloat("origin_ref_pt");
				// destKmMark = rs.getFloat("dest_ref_pt");
				// eacId = rs.getString("eac_id");
				odId = rs.getInt("ea_odid");
				originLinkId = rs.getInt("origin_link_id");
				destinationLinkId = rs.getInt("destination_link_id");

				eaOdIdDesc.put(new Integer(odId), new EaTravelTimeObject(odId, origName, destName, originLinkId,
						destinationLinkId));

				// ST 08/10/2010: remove comment if need ea travel time computed by itransport

				// if (originKmMark < destKmMark) {
				// segmentDir = 1;
				// } else {
				// segmentDir = 2;
				// }
				// // get the segment information
				//
				// // get the links ID and length between origin point and destination point
				// if (segmentDir == 1) {
				// ps1 = conn.prepareStatement(strLinksDir1);
				// ps1.setString(1, eacId);
				// ps1.setFloat(2, originKmMark);
				// ps1.setFloat(3, destKmMark);
				// rsLink = ps1.executeQuery();
				// rsLink.next();
				// linkId = rsLink.getInt(1);
				// tempLen1 = rsLink.getFloat(2);
				// while (rsLink.next()) {
				// tempLen2 = rsLink.getFloat(2);
				// tempLen = tempLen2 - tempLen1;
				// htLinks.put(new Integer(linkId), new Float(tempLen));
				// segLen += tempLen;
				// linkId = rsLink.getInt(1);
				// tempLen1 = tempLen2;
				// }
				// tempLen = destKmMark - tempLen1;
				// htLinks.put(new Integer(linkId), new Float(tempLen));
				// segLen += tempLen;
				// } else { // dir=2
				// ps1 = conn.prepareStatement(strLinksDir2);
				// ps1.setString(1, eacId);
				// ps1.setFloat(2, destKmMark);
				// ps1.setFloat(3, originKmMark);
				// rsLink = ps1.executeQuery();
				// rsLink.next();
				// linkId = rsLink.getInt(1);
				// tempLen2 = rsLink.getFloat(2);
				// while (rsLink.next()) {
				// tempLen1 = rsLink.getFloat(2);
				// tempLen = tempLen2 - tempLen1;
				// htLinks.put(new Integer(linkId), new Float(tempLen));
				// segLen += tempLen;
				// linkId = rsLink.getInt(1);
				// tempLen2 = tempLen1;
				// }
				// tempLen = tempLen2 - destKmMark;
				// htLinks.put(new Integer(linkId), new Float(tempLen));
				// segLen += tempLen;
				// }
				// rsLink.close();
				// ps1.close();
				//
				// eaTTLinks.put(origName + "," + destName + "," + segLen, htLinks);
				// TiHubCommon.getErrorLog().write(origName + "," + destName + "," + segLen);
				// final Enumeration enu = htLinks.keys();
				// while (enu.hasMoreElements()) {
				// final Integer mid = (Integer) enu.nextElement();
				// final Float mlen = (Float) htLinks.get(mid);
				// TiHubCommon.getErrorLog().write("" + mid.intValue() + ":" + mlen.floatValue());
				// }
				// htLinks = new Hashtable();
				// segLen = 0.0f;
				//

			}

			log.info("End loading EA travel time OD definition");
		} catch (final Exception e) {
			log.error(e);
		} finally {
			TiHubDBAccess.close(rsLink);
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(ps);
			TiHubDBAccess.close(ps1);
			TiHubDBAccess.closeOPE(conn);
		}

	}

	/**
	 * read the KPE travel time configuration based on the file name in the property file, and write the entracne/exit
	 * pair into i-transport operatioanl database
	 */
	private static void readTTConfig() {
		Connection conn = null;
		BufferedReader br = null;
		String inline = null;
		PreparedStatement ps = null;
		int index = 0, index1 = 0, mCount = 0;

		try {
			// truncate KPE_MCE_TT_ENT_EXT table first
			conn = conn = TiHubDBAccess.getOpeConnecton();
			ps = conn.prepareStatement("truncate table dbo.KPE_MCE_TT_ENT_EXT");
			ps.executeUpdate();
			// read KPE travel time configuration from file and write into table
			br = new BufferedReader(new FileReader(TiHubConstant.getTTConfigFileName()));
			// ps = conn.prepareStatement("insert into dbo.KPE_TT_ENT_EXT (ENT_NAME,EXT_NAME) values (?,?)");
			ps = conn
					.prepareStatement("insert into dbo.KPE_MCE_TT_ENT_EXT (ENT_NAME,EXT_NAME,SEQ_NO,CONTINUE_FLAG) values (?,?,?,?)");
			inline = br.readLine();
			while ((inline != null) && (inline.length() > 1)) {
				index = inline.indexOf(",");
				// ps.setString(1,inline.substring(0,index));
				// ps.setString(2,inline.substring(index+1));
				ps.setString(1, inline.substring(0, index));
				index1 = inline.indexOf(",", index + 1);
				ps.setString(2, inline.substring(index + 1, index1));
				ps.setInt(3, mCount++);
				ps.setString(4, inline.substring(index1 + 1));
				ps.executeUpdate();
				inline = br.readLine();
			}
			conn.commit();
			br.close();
		} catch (final Exception e) {
			log.error(e);
		} finally {
			TiHubDBAccess.close(ps);
			TiHubDBAccess.closeOPE(conn);
			br = null;
		}
	}

	/** calculate the trave time based on the entrnace/exti */
	private static int calculateTT(final String ent_name, final String ext_name, final float seg_length) {
		float tt = -0.0f, speed = 0.0f, speed_len = 0.0f, temp_len = 0.0f;
		Enumeration enu = null;
		Integer link_id = null;
		int int_tt = -1;
		int noSpeedLinkCount = 0;

		try {
			final Hashtable ht = (Hashtable) (_TTLinks.get(ent_name + "," + ext_name + "," + seg_length));
			enu = ht.keys();
			while (enu.hasMoreElements()) {
				link_id = (Integer) enu.nextElement();
				speed = TiHubCurrTrafficInfo.getSpeed(link_id.intValue());
				// itransport.tim.TiHubCommon.getErrorLog().write("in TT link id:"+link_id.intValue()+" speed:"+speed);
				if (speed > 0.1) {
					temp_len = ((Float) ht.get(link_id)).floatValue();
					tt += temp_len / speed;
					speed_len += temp_len;
				} else {
					noSpeedLinkCount++;
					if (noSpeedLinkCount > TiHubConstant.getKPENoSpeedLinkNum()) {
						break;
					}
				}
			}
			if (noSpeedLinkCount > TiHubConstant.getKPENoSpeedLinkNum()) {
				int_tt = -1;
			} else {
				if (speed_len > 0.1f) {
					tt = (tt / speed_len) * seg_length * 60; // convert to minutes
					log.info("tt:" + tt);
					int_tt = (int) (tt + 1);
					if (int_tt >= TiHubConstant.getTTRange()) {
						int_tt = -1;
					}
				} else {
					int_tt = -1;
				}
			}
			log.info(
					"Ent name:" + ent_name + " Ext name:" + ext_name + " Seg len:" + seg_length + " TT:" + int_tt);
		} catch (final Exception e) {
			log.error(e);
		}
		return int_tt;
	}

	/** calculate the travel time for EA */
	private static int calculateEaTravelTime(final String originName, final String destName, final float segLength) {
		float tt = -0.0f, speed = 0.0f, speedLen = 0.0f, tempLen = 0.0f;
		Enumeration enu = null;
		Integer linkId = null;
		int intTT = -1;
		int noSpeedLinkCount = 0;

		try {
			final Hashtable ht = (Hashtable) (eaTTLinks.get(originName + "," + destName + "," + segLength));
			enu = ht.keys();
			while (enu.hasMoreElements()) {
				linkId = (Integer) enu.nextElement();
				speed = TiHubCurrTrafficInfo.getSpeed(linkId.intValue());

				if (speed > 0.1) {
					tempLen = ((Float) ht.get(linkId)).floatValue();
					tt += tempLen / speed;
					speedLen += tempLen;
				} else {
					noSpeedLinkCount++;
					if (noSpeedLinkCount > TiHubConstant.getEaNoSpeedLinkNum()) {
						break;
					}
				}
			}
			if (noSpeedLinkCount > TiHubConstant.getEaNoSpeedLinkNum()) {
				intTT = -1;
			} else {
				if (speedLen > 0.1f) {
					tt = ((tt / speedLen) * segLength * 60) + TiHubConstant.getEaTravelTimeExtraDelay(); // convert to
					// minutes
					log.info("itpt calculation of EA Travel Time is:" + tt);
					intTT = (int) (tt + 1);
					if (intTT >= TiHubConstant.getTTRange()) {
						intTT = -1;
					}
				} else {
					intTT = -1;
				}
			}
			log.info(
					"Origin:" + originName + " Destination:" + destName + " Segment length:" + segLength
							+ " Travel Time:" + intTT);
		} catch (final Exception e) {
			log.error(e);
		}
		return intTT;
	}

	/** calculate all the travel time (KPE) */
	public static void calculateAllTT() {
		String temp_key, ent_name, ext_name;
		int index1 = 0, index2 = 0;
		ArrayList m_travel_time = new ArrayList();
		float seg_len = 0.0f;

		try {
			final Enumeration enu = _TTLinks.keys();
			while (enu.hasMoreElements()) {
				temp_key = (String) enu.nextElement();
				index1 = temp_key.indexOf(",");
				ent_name = temp_key.substring(0, index1);
				index2 = temp_key.indexOf(",", index1 + 1);
				ext_name = temp_key.substring(index1 + 1, index2);
				seg_len = Float.parseFloat(temp_key.substring(index2 + 1));
				m_travel_time.add(new TravelTimeData(ent_name, ext_name, (short) TiHubTTCalculation.calculateTT(
						ent_name, ext_name, seg_len)));
			}
			synchronized (_TravelTime) {
				_TravelTime.clear();
				for (int i = 0; i < m_travel_time.size(); i++) {
					_TravelTime.add(m_travel_time.get(i));
				}
			}
		} catch (final Exception e) {
			log.error(e);
		} finally {
			m_travel_time = null;
		}
	}

	/** calculate the travel time for EA */
	public static void calculateEaTT() {
		String tempKey, origin, destination;
		int index1 = 0, index2 = 0, originLinkId = 0, destinationLinkId = 0;
		Hashtable<String, EATravelTimeData> travelTime = new Hashtable<String, EATravelTimeData>();
		float segLength = 0.0f;
		Hashtable links = null;

		try {
			final Enumeration enu = eaTTLinks.keys();
			while (enu.hasMoreElements()) {
				tempKey = (String) enu.nextElement();
				links = (Hashtable) eaTTLinks.get(tempKey);
				originLinkId = ((Integer) getKeyElement(links, 0)).intValue();
				destinationLinkId = ((Integer) getKeyElement(links, links.size() - 1)).intValue();
				index1 = tempKey.indexOf(",");
				origin = tempKey.substring(0, index1);
				index2 = tempKey.indexOf(",", index1 + 1);
				destination = tempKey.substring(index1 + 1, index2);
				segLength = Float.parseFloat(tempKey.substring(index2 + 1));
				log.info("Ea travel time. Origin=" + origin + "; Destination=" + destination);
				travelTime.put((origin + "," + destination + "," + segLength), new EATravelTimeData(origin, originLinkId, destination, destinationLinkId,
						(short) TiHubTTCalculation.calculateEaTravelTime(origin, destination, segLength)));
			}
			
			synchronized (eaTravelTime) {

				Iterator<Map.Entry<String, EATravelTimeData>> it = travelTime.entrySet().iterator();

				while (it.hasNext()) {
					Entry<String, EATravelTimeData> entry = it.next();
					eaTravelTime.put(entry.getKey(), entry.getValue());
				}
			}
		} catch (final Exception e) {
			log.error(e);
		} finally {
			travelTime = null;
		}
	}

	private static Object getKeyElement(Hashtable htable, int position) {
		Enumeration enumer = htable.keys();
		int indx = 0;
		Object obj = null;

		while (enumer.hasMoreElements()) {
			obj = enumer.nextElement();
			if (indx == position) {
				break;
			}
			indx = indx + 1;
		}

		return obj;

	}

	public static void convertEaTTForDissem() {

		String originDestination = "";
		String origin = "";
		String destination = "";
		EaTravelTimeObject eaTravelTimeObj = null;

		try {
			synchronized (travelTimeFromEA) {
				if (!travelTimeFromEA.isEmpty()) {
					for (int i = 0; i < travelTimeFromEA.size(); i++) {
						itransport.ea.TravelTime[] ttlist = (itransport.ea.TravelTime[]) travelTimeFromEA.remove(i);

						synchronized (eaTravelTime) {
							for (int indx = 0; indx < ttlist.length; indx++) {
								itransport.ea.TravelTime eaTT = ttlist[indx];
								// find the origin and destination name of the odid
								log.info("EA ODID " + eaTT.ODID);
								eaTravelTimeObj = (EaTravelTimeObject) eaOdIdDesc.get(new Integer(eaTT.ODID));

								// populate the eaTravelTime table
								if (eaTT.measureType == TiHubConstant.getEaTTDataType()) {
									eaTravelTime.put(""+eaTT.ODID, new EATravelTimeData(eaTravelTimeObj.getOriginName(),
											eaTravelTimeObj.getOriginLinkId(), eaTravelTimeObj.getDestinationName(),
											eaTravelTimeObj.getDestinationLinkId(), (short) eaTT.travelTimeValue));
								}

							}
						}
					}
				}
			}
		} catch (NullPointerException exc) {
			log.error("EA ODID not found in the database", exc);
		}

	}
	
	/**
	 * Remove Duplicated Road Name for Junction Name<br>
	 * Example: Woodlands Road/Bukit Timah Road/Woodlands Road -> Woodlands
	 * Road/Bukit Timah Road
	 * 
	 * @param junctionName
	 * @return
	 */
	private static String removeDuplicatedRoadName(String junctionName) {

		// If roadname is junction name
		if (junctionName != null && junctionName.contains("/")) {
			String[] roadNames = junctionName.split("/");

			LinkedHashMap roadnameHashMap = new LinkedHashMap();

			for (int i = 0; i < roadNames.length; i++) {
				String roadName = roadNames[i];

				// Current road is not duplicated
				if (!roadnameHashMap.containsKey(roadName)) {
					roadnameHashMap.put(roadName, roadName);
				}
			}

			// Construct back the Junction Name with the unique Road Name
			junctionName = "";
			Iterator roadNameKeys = roadnameHashMap.keySet().iterator();
			while (roadNameKeys.hasNext()) {
				junctionName += roadNameKeys.next() + "/";
			}

			// Remove the tailing "/"
			junctionName = junctionName.substring(0, junctionName.length() - 1);
		}
		return junctionName;
	}

}
