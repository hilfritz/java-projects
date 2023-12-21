package itransport.tim.misc;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to can incident, GELIDE technical alarm and
 * RIMS Road Opening.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang DongYun
 * @version 1.0
 */

//import java.util.*;
//import java.io.*;
import itransport.structPartialIR;
import itransport.structincident;
import itransport.structroadworkreal;
import itransport.tim.TiHubVars;
import itransport.tim.db.TiHubDBAccess;
import itransport.tim.utils.TiHubUtility;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.StringTokenizer;
import java.util.TreeMap;

import org.apache.log4j.Logger;

public class TiHubCanning {
	private static final Logger log = Logger.getLogger(TiHubCanning.class);

	public static ArrayList	_landMarks	= new ArrayList();
	public static TreeMap	_incType	= new TreeMap();
	public static TreeMap	_entExit	= new TreeMap();
	public static TreeMap	_entExitCorrId	= new TreeMap();
	public static TreeMap	_siteID		= new TreeMap();
	
	// added for EA 
	public static ArrayList	_eaLandMarks	= new ArrayList();
	
	public static HashMap<String, String> ewayMapping = new HashMap<String, String>();

	/**
	 * default constructor. It will read two expressway (CTE and AYE) reference
	 * points (cteMap1.txt, cteMap2.txt, ayeMap1.txt, ayeMap2.txt) and these two
	 * expressway landmarks (CteLandmarks.txt, AyeLandmarks.txt) It will also
	 * read a node description file.
	 **/

	/** the following method will ba called when this object first used */
	static {
		readIRType();
		readLandmark();
		readEntranceExit();
		readEaExitCorridorId();
		readGlideSite();
		
		// added for EA
		readEaLandmark();
		
		loadEwayMapping();
	}

	/** default constructor */
	public TiHubCanning() {
	}
	
	public static void loadEwayMapping() {
		Statement st = null;
		Connection conn = null;
		ResultSet rs = null;

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			if (conn == null) {
				return;
			}
			st = conn.createStatement();
			rs = st.executeQuery("SELECT EXPRESSWAY_NAME, SHORT_FORM FROM dbo.EWAY_MAPPING");
			synchronized (ewayMapping) {
				ewayMapping.clear();

				while (rs.next()) {
					String ewayName = rs.getString("EXPRESSWAY_NAME");
					String shortForm = rs.getString("SHORT_FORM");

					ewayMapping.put(ewayName, shortForm);
					log.info("EWAY_MAPPING " + ewayName + "=" + shortForm);
				}
			}
		} catch (final Exception e) {
			log.error("Error in loadEwayMapping", e);
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(st);
			TiHubDBAccess.closeOPE(conn);
		}
	}
	
	/** read expressway landmarks from i-transport operational database */
	public static void readLandmark() {
		Statement st = null;
		Connection conn = null;
		ResultSet rs = null;
		TiHubLandmarks obj = null;

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			if (conn == null) {
				return;
			}
			st = conn.createStatement();
			rs = st.executeQuery("SELECT eway_name,dir,lowerbound_km,upperbound_km,dir_desc,towards_desc,landmarks FROM dbo.EWAY_LANDMARK");
			synchronized (_landMarks) {
				// modified by Wangdy on 20041012
				// _landMarks = new ArrayList();
				_landMarks.clear();

				while (rs.next()) {
					obj = new TiHubLandmarks(	rs.getString(1),
												rs.getInt(2),
												rs.getFloat(3),
												rs.getFloat(4),
												rs.getString(5),
												rs.getString(6),
												rs.getString(7));
					_landMarks.add(obj);
				}
				// rs.close();
				// st.close();
				// TiHubDBAccess.closeOPE(conn);
			}
			log.info("landmark size: " + _landMarks.size());
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// itransport.tim.log.info("TiHubCanning.readLandmark "+e.toString());
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(st);
			TiHubDBAccess.closeOPE(conn);
			obj = null;
		}
	}
	
	/** read EA landmarks from i-transport operational database */
	public static void readEaLandmark() {
		Statement st = null;
		Connection conn = null;
		ResultSet rs = null;
		TiHubLandmarks obj = null;

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			if (conn == null) {
				return;
			}
			st = conn.createStatement();
			rs = st.executeQuery("SELECT eac_id,dir,lowerbound_km,upperbound_km,dir_desc,towards_desc,landmarks FROM dbo.EAC_LANDMARK");
			synchronized (_eaLandMarks) {
				_eaLandMarks.clear();

				while (rs.next()) {
					obj = new TiHubLandmarks(	rs.getString(1),
												rs.getInt(2),
												rs.getFloat(3),
												rs.getFloat(4),
												rs.getString(5),
												rs.getString(6),
												rs.getString(7));
					_eaLandMarks.add(obj);
				}
			}
			log.info("eaLandmark size: " + _eaLandMarks.size());
		} catch (final Exception e) {
			log.error(e);
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(st);
			TiHubDBAccess.closeOPE(conn);
			obj = null;
		}
	}

	/** read IR type from i-transport operational database */
	public static void readIRType() {
		Statement st = null;
		Connection conn = null;
		ResultSet rs = null;

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			st = conn.createStatement();
			rs = st.executeQuery("SELECT type_id,type_desc FROM dbo.IR_TYPE");
			synchronized (_incType) {
				// modified by Wangdy on 20041012
				// _incType = new TreeMap();
				_incType.clear();

				while (rs.next()) {
					_incType.put(new Integer(rs.getInt(1)), rs.getString(2));
				}

			}
		} catch (final Exception e) {
			log.error(e);
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(st);
			TiHubDBAccess.closeOPE(conn);
		}
	}

	/** read ea exit corridor id from i-transport operational database */
	public static void readEaExitCorridorId() {
		Statement st = null;
		Connection conn = null;
		ResultSet rs = null;

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			st = conn.createStatement();
			// rs =
			// st.executeQuery("select OBJ_ID,SLIP_DESC from dbo.EWAY_LAYOUT where OBJ_TYPE='ENT' or OBJ_TYPE='EXI'");
			rs = st.executeQuery("select OBJ_ID, eac_id from dbo.EAC_ENT_EXI_DESC"); // modified
	
			synchronized (_entExitCorrId) {
				
				_entExitCorrId.clear();

				while (rs.next()) {
					_entExitCorrId.put(rs.getString(1), rs.getString(2));
				}
				// rs.close();
				// st.close();
				// TiHubDBAccess.closeOPE(conn);
			}
			log.info("Ea Exit size:" + _entExitCorrId.size());
		} catch (final Exception e) {

			log.error(e);
			// itransport.tim.log.info("TiHubCanning.readEntranceExit "+e.toString());
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(st);
			TiHubDBAccess.closeOPE(conn);
		}
	}
	
	
	/** read entrance/exit information from i-transport operational database */
	public static void readEntranceExit() {
		Statement st = null;
		Connection conn = null;
		ResultSet rs = null;

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			st = conn.createStatement();
			// rs =
			// st.executeQuery("select OBJ_ID,SLIP_DESC from dbo.EWAY_LAYOUT where OBJ_TYPE='ENT' or OBJ_TYPE='EXI'");
			rs = st.executeQuery("select OBJ_ID,OBJ_DESC from dbo.EWAY_ENT_EXT_DESC"); // modified
	
			synchronized (_entExit) {
				// modified by Wangdy on 20041012
				// _entExit = new TreeMap();
				_entExit.clear();

				while (rs.next()) {
					_entExit.put(rs.getString(1), rs.getString(2));
				}
				// rs.close();
				// st.close();
				// TiHubDBAccess.closeOPE(conn);
			}
			log.info("Entrance/Exit size:" + _entExit.size());
		} catch (final Exception e) {

			log.error(e);
			// itransport.tim.log.info("TiHubCanning.readEntranceExit "+e.toString());
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(st);
			TiHubDBAccess.closeOPE(conn);
		}
	}

	/** read GLIDE site information from i-transport operational database */
	public static void readGlideSite() {
		Statement st = null;
		Connection conn = null;
		ResultSet rs = null;
		Integer siteID = null;
		String juncName = null;

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			st = conn.createStatement();
			rs = st.executeQuery("SELECT a.site_id,b.loc_desc FROM gisdbo.GIS_GLIDE_SITE a, gisdbo.GIS_INTERSECTION b WHERE a.node_id=b.node_id");
			synchronized (_siteID) {
				// modified by Wangdy on 20041012
				_siteID.clear();

				while (rs.next()) {
					// modified by CSK 11/6 for tracing
					// _siteID.put(new Integer(rs.getInt(1)),
					// getJuncName(rs.getString(2)));

					// modified by Wangdy on 20041012
					// Integer siteID = new Integer(rs.getInt(1));
					// String juncName = rs.getString(2);
					siteID = new Integer(rs.getInt(1));
					juncName = rs.getString(2);

					_siteID.put(siteID, juncName);
					// itransport.tim.log.info("Added: Site = ["+
					// siteID.intValue()+
					// "] Junction = ["+juncName+"] ");
					// end
				}
				log.info("GLIDE site size:" + _siteID.size());
				// rs.close();
				// st.close();
				// TiHubDBAccess.closeOPE(conn);
			}
		} catch (final Exception e) {
			log.error(e);
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(st);
			try {
				if (conn != null) {
					conn.close();
				}
			} catch (final SQLException e) {
				// TODO Auto-generated catch block
				log.error("GLIDE site size: couldn't close GISDBO connection);", e);
			}
			conn = null;
			siteID = null;
			juncName = null;
		}
	}

	/**
	 * Can incident
	 * 
	 * @param structPartialIR
	 *            ir -- input of the incident structure
	 * @param String
	 *            -- output of the Can message
	 **/
	public static String canMsg(final structPartialIR ir) {
		return canMsgAux(ir);
	}

	public static String canMsg(final structPartialIR[] ir) {
		return canMsgAux(ir);
	}

	/**
	 * Can road works
	 * 
	 * @param structPartialIR
	 *            ir -- input of the incident structure
	 * @param String
	 *            -- output of the Can message
	 **/
	public static String canMsg(final structroadworkreal[] ir) {
		return canMsgAux(ir);
	}
	
	/**
	 * Can incident
	 * 
	 * @param structincident
	 *            ir -- input of the incident structure
	 * @param String
	 *            -- output of the Can message
	 **/
	public static String canMsg(final structincident ir) {
		return canMsgAux(ir);
	}

	/**
	 * Can alert
	 * 
	 * @param strcutalert
	 *            alt -- input of the alert structure
	 * @param String
	 *            -- output of the Can message
	 */
	public static String canMsg(final long s_time, final long e_time, final int alarm_type, final int siteId) {
		return canMsgAux(s_time, e_time, alarm_type, siteId);
	}

	// for junction IRs
	private static String canMsgAux(final structPartialIR[] ir) {

		String congtRdNames = "";

		structPartialIR mainIr = null;
		boolean hasCongestion = false;

		long maxCongtEndTime = 0;
		// look for the main IR
		for (int i = 0; i < ir.length; i++) {
			structPartialIR theIr = ir[i];
			if (theIr.display_link_id == -1) {
				mainIr = theIr;
			}

			if (theIr.congt_status) {
				if (!hasCongestion) {
					hasCongestion = true;
				}

				if (theIr.congt_end_date > 0) {
					if (theIr.congt_end_date > maxCongtEndTime) {
						maxCongtEndTime = theIr.congt_end_date;
					}
				} else {
					congtRdNames = congtRdNames + ", " + TiHubUtility.toUpperFirstLetter(theIr.road_name);
				}
			}
		}

		// remove the initial first comma and remove repeated road names
		if (!congtRdNames.isEmpty()) {
			congtRdNames = removeRepeated(congtRdNames.substring(1).trim());
		}

		String msg = getStringDate(mainIr.sdt_date);

		if (mainIr.simulate_flag) {
			msg += " *TESTING*";
		}

		// If the IR type and sub type is allowed to canned using sub type name
		if (TiHubIrSubTypeCanning.isAllowedIrTypeSubType(mainIr.type, mainIr.type_detail)) {

			String subTypeName = TiHubIrSubTypeCanning.getIrSubTypeName(mainIr.type, mainIr.type_detail);

			// If not able to get the sub type name
			if (subTypeName == null) {
				// Canned using main type name
				msg = canIncidentMainTypeName(mainIr, msg);
			} else {
				// Use sub type name
				msg += " " + subTypeName;
			}

		} else {
			// Canned using main type name
			msg = canIncidentMainTypeName(mainIr, msg);
		}

		// 29/05: get 2 different road names for the junction name
		msg += " at " + getJuncName(mainIr.dn_node_desc, 2) + " Junction";

		// 0: incident not over; 1: incident over; 2: incident to be over
		int incidentOver = 0;

		if (mainIr.edt_date == 0) {
			incidentOver = 0;
		} else if (mainIr.edt_date > System.currentTimeMillis()) {
			incidentOver = 2;
		} else {
			incidentOver = 1;
		}

		for (int i = 0; i < ir.length; i++) {
			structPartialIR theIr = ir[i];

		}

		if (!hasCongestion) {// no congestion
			// log.info("****** NO CONGESTION");
			if (incidentOver == 0) {// incident has no end time
				// log.info("****** Incident not over");
				msg += ".";
			} else {// incident over or to be over
				// log.info("****** Incident to be over or over");
				if (incidentOver == 2) { // incident to be over in future
					msg += " to be";
				}
				if (mainIr.type == TiHubVars.ROADWORKS) { // road works
					msg += " cleared";
				} else { // others
					msg += " over";
				}
				msg += " at " + getStringDate(mainIr.edt_date) + ".";
			}
		} else {// has congestion
			// log.info("****** HAS CONGESTION");
			if (incidentOver == 0) {// incident has no end time
				if (congtRdNames.isEmpty()) {// congestion over
					//29/05: remove congestion over from msg
					//msg += ". Congestion over";
				} else {// congestion not over
					// log.info("****** Congestion is not over");
					msg += " with congestion on " + TiHubUtility.toUpperFirstLetter(congtRdNames);
				}

				msg += ".";
				
			// incident over but congestion not over: case not permitted by the GUI	
			} else if (incidentOver == 1) {// incident over
				// log.info("****** Incident over");
				if (!congtRdNames.isEmpty()) {// congestion not over
					log.info("****** Congestion not over");
					if (mainIr.type == TiHubVars.ROADWORKS) { // road works
						msg += " cleared";
					} else { // others
						msg += " over";
					}
					msg += ". Congestion on " + congtRdNames;

					msg += ".";
				} else {// congestion over
					// log.info("****** Congestion over");
					if (mainIr.type == TiHubVars.ROADWORKS) { // road works
						msg += " cleared at "+getStringDate(maxCongtEndTime);;
					} 
					msg+= getStringDate(maxCongtEndTime);
				}
			} else if ((incidentOver == 2)) {// incident over in future
				// log.info("****** Incident TO BE over");
				if (mainIr.type == TiHubVars.ROADWORKS) { // road works
					msg += " to be cleared at";
				} else { // others
					msg += " to be over at";
				}
				msg += " " + getStringDate(mainIr.edt_date);

				if (!congtRdNames.isEmpty()) {
					msg += ". Congestion on " + congtRdNames;
				}
				msg += ".";
			}
		}

		log.info(msg);

		// log.info(msg);
		return msg;
	}

	// for junction IRs
	private static String canMsgAux(final structroadworkreal[] ir) {

		String congtRdNames = "";

		structPartialIR mainIr = null;
		boolean hasCongestion = false;

		long maxCongtEndTime = 0;
		// look for the main IR
//		for (int i = 0; i < ir.length; i++) {
//			structroadworkreal theIr = ir[i];
//			if (theIr.display_link_id == -1) {
//				mainIr = theIr;
//			}
//
//			if (theIr.congt_status) {
//				if (!hasCongestion) {
//					hasCongestion = true;
//				}
//
//				if (theIr.congt_end_date > 0) {
//					if (theIr.congt_end_date > maxCongtEndTime) {
//						maxCongtEndTime = theIr.congt_end_date;
//					}
//				} else {
//					congtRdNames = congtRdNames + ", " + TiHubUtility.toUpperFirstLetter(theIr.road_name);
//				}
//			}
//		}

		// remove the initial first comma and remove repeated road names
		if (!congtRdNames.isEmpty()) {
			congtRdNames = removeRepeated(congtRdNames.substring(1).trim());
		}

		String msg = getStringDate(mainIr.sdt_date);

		if (mainIr.simulate_flag) {
			msg += " *TESTING*";
		}

		// If the IR type and sub type is allowed to canned using sub type name
		if (TiHubIrSubTypeCanning.isAllowedIrTypeSubType(mainIr.type, mainIr.type_detail)) {

			String subTypeName = TiHubIrSubTypeCanning.getIrSubTypeName(mainIr.type, mainIr.type_detail);

			// If not able to get the sub type name
			if (subTypeName == null) {
				// Canned using main type name
				msg = canIncidentMainTypeName(mainIr, msg);
			} else {
				// Use sub type name
				msg += " " + subTypeName;
			}

		} else {
			// Canned using main type name
			msg = canIncidentMainTypeName(mainIr, msg);
		}

		// 29/05: get 2 different road names for the junction name
		msg += " at " + getJuncName(mainIr.dn_node_desc, 2) + " Junction";

		// 0: incident not over; 1: incident over; 2: incident to be over
		int incidentOver = 0;

		if (mainIr.edt_date == 0) {
			incidentOver = 0;
		} else if (mainIr.edt_date > System.currentTimeMillis()) {
			incidentOver = 2;
		} else {
			incidentOver = 1;
		}
//
//		for (int i = 0; i < ir.length; i++) {
//			structPartialIR theIr = ir[i];
//
//		}

		if (!hasCongestion) {// no congestion
			// log.info("****** NO CONGESTION");
			if (incidentOver == 0) {// incident has no end time
				// log.info("****** Incident not over");
				msg += ".";
			} else {// incident over or to be over
				// log.info("****** Incident to be over or over");
				if (incidentOver == 2) { // incident to be over in future
					msg += " to be";
				}
				if (mainIr.type == TiHubVars.ROADWORKS) { // road works
					msg += " cleared";
				} else { // others
					msg += " over";
				}
				msg += " at " + getStringDate(mainIr.edt_date) + ".";
			}
		} else {// has congestion
			// log.info("****** HAS CONGESTION");
			if (incidentOver == 0) {// incident has no end time
				if (congtRdNames.isEmpty()) {// congestion over
					//29/05: remove congestion over from msg
					//msg += ". Congestion over";
				} else {// congestion not over
					// log.info("****** Congestion is not over");
					msg += " with congestion on " + TiHubUtility.toUpperFirstLetter(congtRdNames);
				}

				msg += ".";
				
			// incident over but congestion not over: case not permitted by the GUI	
			} else if (incidentOver == 1) {// incident over
				// log.info("****** Incident over");
				if (!congtRdNames.isEmpty()) {// congestion not over
					log.info("****** Congestion not over");
					if (mainIr.type == TiHubVars.ROADWORKS) { // road works
						msg += " cleared";
					} else { // others
						msg += " over";
					}
					msg += ". Congestion on " + congtRdNames;

					msg += ".";
				} else {// congestion over
					// log.info("****** Congestion over");
					if (mainIr.type == TiHubVars.ROADWORKS) { // road works
						msg += " cleared at "+getStringDate(maxCongtEndTime);;
					} 
					msg+= getStringDate(maxCongtEndTime);
				}
			} else if ((incidentOver == 2)) {// incident over in future
				// log.info("****** Incident TO BE over");
				if (mainIr.type == TiHubVars.ROADWORKS) { // road works
					msg += " to be cleared at";
				} else { // others
					msg += " to be over at";
				}
				msg += " " + getStringDate(mainIr.edt_date);

				if (!congtRdNames.isEmpty()) {
					msg += ". Congestion on " + congtRdNames;
				}
				msg += ".";
			}
		}

		log.info(msg);

		// log.info(msg);
		return msg;
	}
	
	/**
	 * Can incident
	 * 
	 * @param structPartialIR
	 *            ir -- input of the incident structure
	 * @param String
	 *            -- output of the Can message
	 **/
	private static String canMsgAux(final structPartialIR ir) {
		TiHubLandmarks landmark1 = null, landmark2 = null, landmark3 = null;
		String tempRoadName = null;
		boolean yellowBoxCNLR=false;

		boolean isEndatedNotoverCongestionNotover = ir.edt_date != 0 && ir.edt_date <= System.currentTimeMillis() &&
													ir.veri_state != 4 &&
													ir.congt_status == true &&
													ir.congt_end_date == 0;
		
		String msg = getStringDate(ir.sdt_date);

		log.info("In canMsgAux> IR:"+ir.toString());
		
		// ST 18/08/2010: added for RP147
		// Simulated IR are sent out to Dissem. Msg includes a TESTING prefix
		if (ir.simulate_flag) {
			msg += " *TESTING*";
		}

		if(isEndatedNotoverCongestionNotover) {
			msg += " Heavy Traffic";
		} else {
			// If the IR type and sub type is allowed to canned using sub type name
			if (TiHubIrSubTypeCanning.isAllowedIrTypeSubType(ir.type, ir.type_detail)) {
				String subTypeName = TiHubIrSubTypeCanning.getIrSubTypeName(ir.type, ir.type_detail);
				// If not able to get the sub type name
				if (subTypeName == null) {
					// Canned using main type name
					msg = canIncidentMainTypeName(ir, msg);
				} else {
					// Use sub type name
					msg += " " + subTypeName;
				}

			} else {
				// Canned using main type name
				msg = canIncidentMainTypeName(ir, msg);
			}
		}

		if (ir.road_name.equalsIgnoreCase("FCT") || ir.road_name.equalsIgnoreCase("WVT") || ir.road_name.equalsIgnoreCase("SGT")) {
			msg = msg + canShortTunnelMsg(ir);
			log.info("Canned message is : " + msg);
			return msg;
		}
		
		///////////////////////////////
		// open expressway or tunnel //
		///////////////////////////////		
		if ((ir.loc_type == TiHubVars.OPENEXPRESSWAY) || (ir.loc_type == TiHubVars.TUNNEL)) 
		{
			// modified by Wang Dongyun on 20090515 for the down point km can be
			// negative
			if (ir.dn_point < 0) {
				ir.dn_point = -ir.dn_point;
			}
			//
			// for KPE/MCE entrance/exit, the road name must change to i-transport
			// road name for canning message
			if ((ir.road_name.equalsIgnoreCase("KPE") || ir.road_name.equalsIgnoreCase("MCE"))
					&& (ir.loc_code != TiHubVars.CARRIAGEWAY)
					&& (ir.up_node_desc.length() > 0)) {
				// convert the road name "KPE" or "MCE" to i-transport road name
				// tempRoadName = getRoadName(ir.dir,ir.loc_code,ir.loc_detail);
				tempRoadName = ir.up_node_desc.trim();
				msg += " on " + processEWAYRoadName(tempRoadName);
				landmark1 = getLandmark(tempRoadName, ir.dir, ir.dn_point);
			} else {
				// 16/05/2012: use "in" for Tunnels (CTE or FCT); " on " for all others
				String prefix = " on ";
				if (ir.road_name.equalsIgnoreCase("TUN") || ir.road_name.equalsIgnoreCase("FCT")){
					prefix = " in ";
				}
				msg += prefix + processEWAYRoadName(ir.road_name);
				landmark1 = getLandmark(ir.road_name, ir.dir, ir.dn_point);				
			}
			if (landmark1 == null) {
				log.warn("Canned message => Cannot find ir.dn_point location in eway_landmark table for IR: " + ir.id +" ir.road_name:"+ ir.road_name + " ir.dir:" +ir.dir+ " ir.dn_point:"+ir.dn_point);
				return null;
			}
			if (ir.loc_code == TiHubVars.CARRIAGEWAY) { // main carriageway
				if (ir.up_point != ir.dn_point) // stretch incident
				{
					landmark2 = getLandmark(ir.road_name, ir.dir, ir.up_point);
					if (landmark2 == null) {
						log.warn("Canned message => Cannot find ir.up_point location in eway_landmark table for IR: " + ir.id +" ir.road_name:"+ ir.road_name + " ir.dir:" +ir.dir+ " ir.up_point:"+ir.up_point);
						return null;
					}
					if (landmark1._landmarks.equals(landmark2._landmarks))// same
																			// landmark
																			// description
					{ // same landmark description, point incident
					  // 29/05: add brackets for the DIR DESC (i.e. (towards PIE) ) 
						msg += " (" + landmark1._dirDesc + ") " + landmark1._towardsDesc + " " + landmark1._landmarks;
					} else { // different landmark
						if ((landmark1 != null) && (landmark2 != null)) {
							// msg += " " + landmark2._dirDesc + " between " +
							// landmark1._landmarks + " and " +
							// landmark2._landmarks;
							msg += " (" + landmark2._dirDesc + ") between " + landmark2._landmarks + " and "
									+ landmark1._landmarks;
						}
					}
				} else // point incident
				{
					// 29/05: add brackets for the DIR DESC (i.e. (towards PIE) ) 
					msg += " (" + landmark1._dirDesc + ") " + landmark1._towardsDesc + " " + landmark1._landmarks;
				}
			} else {// entrance or exit
				String mName = getEntExitName(ir.loc_detail);
				if (mName == null) {
					log.warn("Cannot can message for IR: " + ir.id);
					return null;
				}
				// 29/05: add brackets for the DIR DESC (i.e. (towards PIE) ) 
				msg += " (" + landmark1._dirDesc + ") at " + mName;
				if (ir.loc_code == TiHubVars.ENTRANCE) {
					msg += " Entrance";
				} else {
					msg += " Exit";
				}
				mName = null;
			}
		///////////////////////////////
		// Normal Arterial Road      //
		///////////////////////////////		
		} else if (ir.loc_type == TiHubVars.ARTERIALROAD) {
			final String rn = processARTRoadName(ir.road_name);
			msg += " on " + rn;
			if (ir.loc_code == TiHubVars.ROADLINK) {// road link incident
				final String desc1 = getNodeName(ir.up_node_desc, ir.road_name);
				final String desc2 = getNodeName(ir.dn_node_desc, ir.road_name);
				if (rn.equalsIgnoreCase(desc1) || rn.equalsIgnoreCase(desc2)) {
					msg = null;
					log.warn("Cannot can message for IR: " + ir.id);
					return msg;
				} else if (desc1.equalsIgnoreCase(desc2)){
					log.warn("Road Name=[" + rn + "]; Up_Node_Name=[" + desc1 + "]; Down_Node_Name=[" + desc2 + "]");
					// if same description for up node and down node
					// remove "after..." and only keep "towards..."
					// By ZB
					msg += " towards " + mapEway(desc2);
				} else {
					// 29/05: msg structure for normal arterial roads becomes
					// incident_type on road_name (towards down_node_roadname) after up_node_roadname
					//msg += " " + ir.dist_to_upnode + "m from " + desc1 + " Junc towards " + desc2 + " Junc";
					msg += " (towards " + mapEway(desc2) + ") after " + mapEway(desc1);
				}
			} else {// yellowbox incident
				//msg += " at " + getJuncName(ir.dn_node_desc, 2) + " Junction";
				msg += " near " + getJuncName(ir.dn_node_desc, 2) + " Junction";
			}
		///////////////////////////////
		// EMAS arterial road        //
		///////////////////////////////	
		} else if (ir.loc_type == TiHubVars.EMASARTERIAL) {// EMAS Arterial
			String rn = processARTRoadName(ir.road_name);
			
			
			String corridorId="";			
			String prefix = " on ";
			msg += prefix + rn;
			
			
			if (ir.loc_code != TiHubVars.EAJUNCTION) {// road link incident
				// 29/05: change the canned msg structure for EA
				// i.e. Acc on <rdName> (towards <landmark1>) after/bef <landmark2>
				// main carriageway, flyover or underpass: the corridor id is in the loc_detail (last 2)
				if (ir.loc_code == TiHubVars.EAMAINCORR || ir.loc_code == TiHubVars.FLYOVER || ir.loc_code == TiHubVars.UNDERPASS) { 
					// get the id of the corridor
					corridorId= ir.loc_detail.substring(ir.loc_detail.length()-2, ir.loc_detail.length());
					landmark1 = getEaLandmark(corridorId, ir.dir, ir.dn_point);
				
					if (landmark1 == null) {
							log.warn("Canned message => Cannot find ir.dn_point location in eac_landmark table for IR: " + ir.id +" corridorId:"+ corridorId + " ir.dir:" +ir.dir+ " ir.dn_point:"+ir.dn_point);
						return null;
					}
				
					if (ir.up_point != ir.dn_point) // stretch incident
					{
						landmark2 = getEaLandmark(corridorId, ir.dir, ir.up_point);
						if (landmark2 == null) {
							log.warn("Canned message => Cannot find ir.up_point location in eac_landmark table for IR: " + ir.id +" corridorId:"+ corridorId + " ir.dir:" +ir.dir+ " ir.up_point:"+ir.up_point);
							return null;
						}
						if (ir.loc_code == TiHubVars.EAMAINCORR){
							if (landmark1._landmarks.equals(landmark2._landmarks))// same
																					// landmark
																					// description
							{ // same landmark description, point incident
							  // 29/05: add brackets for the DIR DESC (i.e. (towards PIE) ) 
								if (ir.loc_code == TiHubVars.EAMAINCORR){
									msg += " (" + landmark1._dirDesc + ") " + landmark1._towardsDesc + " " + mapEway(landmark1._landmarks);
								} else {
									msg += " (" + landmark1._dirDesc + ") at "+ getEAFoUpName(ir.road_name, ir.loc_code, ir.dir, ir.dn_point);				
									 
								}
							} else { // different landmark
								if ((landmark1 != null) && (landmark2 != null)) {
										msg += " (" + landmark1._dirDesc + ") between " + mapEway(landmark2._landmarks) + " and "
												+ mapEway(landmark1._landmarks);
								}
							}
						} else {
							
								msg += " (" + landmark1._dirDesc + ") between " + mapEway(landmark2._landmarks) + " and "
								+ getEAFoUpName(ir.road_name, ir.loc_code, ir.dir, ir.dn_point);
							
						}
					} else // point incident
					{
						// 29/05: add brackets for the DIR DESC (i.e. (towards PIE) ) 
						if (ir.loc_code == TiHubVars.EAMAINCORR){
							msg += " (" + landmark1._dirDesc + ") " + landmark1._towardsDesc + " " + mapEway(landmark1._landmarks);
						} else {
							msg += " (" + landmark1._dirDesc + ") at "+ getEAFoUpName(ir.road_name, ir.loc_code, ir.dir, ir.dn_point);				
							 
						}
					}
				
				} else if (ir.loc_code == TiHubVars.SLIPROADENT || ir.loc_code == TiHubVars.SLIPROADEXI ){ // entrance or exit
									
					// same as Yellow box, except using 'near' instead of 'at' and adding "slip" road in the message
					// ex: Accident on Choa Chu Kang Slip Road near Choa Chu Kang Road/Woodlands Road Junction.
					msg = msg.replaceAll("\\bRoad\\b", "Slip Road");
					
					if (ir.loc_code == TiHubVars.SLIPROADEXI && ir.type==TiHubVars.SLOWTRAFFIC) {
						String corrId = getEaExitCorridorId(ir.loc_detail);
						landmark2 = getEaLandmark(corrId, ir.dir, ir.up_point);
						if (landmark2 == null) {
							log.warn("Canned message => Cannot find ir.up_point location in eac_landmark table for IR: " + ir.id +" corridorId:"+ corrId + " ir.dir:" +ir.dir+ " ir.up_point:"+ir.up_point);
							return null;
						}
						if (!landmark2.equals(ir.road_name))
						msg += " between "+ mapEway(getJuncName(ir.dn_node_desc, 2)) + " Junction" + " and "+mapEway(landmark2._landmarks);
					} else {
						msg +=  " near " + mapEway(getJuncName(ir.dn_node_desc, 2)) + " Junction";
					}
				} else if (ir.loc_code == TiHubVars.EACONNROAD || ir.loc_code == TiHubVars.EALEADROAD) {
					// check whether it's a road link portion or a yellow box portion
					// if type in gis carriageway
					int a=getLinkType(ir.up_link_id);
					// same as normal arterial roads
					final String rn2 = processARTRoadName(ir.road_name);
					final String desc1 = mapEway(getNodeName(ir.up_node_desc, ir.road_name));
					final String desc2 = mapEway(getNodeName(ir.dn_node_desc, ir.road_name));
					if (ir.up_point != ir.dn_point) // stretch incident
					{
						msg += " between "+ desc2 + " and "+desc1;
					} else {
					
						
						if (a==3) {
							msg +=  " near " + getJuncName(ir.dn_node_desc, 2) + " Junction";
							yellowBoxCNLR=true;
						} else {
								log.info("Road Name=[" + rn2 + "]; Up_Node_Name=[" + desc1 + "]; Down_Node_Name=[" + desc2 + "]");
								if (rn2.equalsIgnoreCase(desc2)){
									msg = null;
									log.warn("Cannot can message for IR: [" + ir.id + "] (No good directional information)");
									return msg;
								} else if (rn2.equalsIgnoreCase(desc1)){
									// 2017/02/09
									// When the desc1 is the same as the road name, 
									// do not put the "After xxxx" as it doesnt make sense also
									msg += " (towards " + desc2 + ")";
								} else {
									// 29/05: msg structure for normal arterial roads becomes
									// incident_type on road_name (towards down_node_roadname) after up_node_roadname
									msg += " (towards " + desc2 + ") after " + desc1;
								}
						}
					}
					
				}
				// end change structure for EA
				
			} else {
				// Junction incident
				msg += " on " + getJuncName(ir.road_name, 2);
				
			}
		} // End EMAS Arterial

		// NO CONGESTION
		if (!ir.congt_status) {// no congestion
					if (ir.edt_date == 0) {// inciddent has no end time
						msg += ".";
					} else {// incident over or to be over
						if (ir.edt_date > System.currentTimeMillis()) { // incident to
																		// be over in
																		// future
							msg += " to be";
						}
						if (ir.type == TiHubVars.ROADWORKS) { // road works
							msg += " cleared";
						} else { // others
							msg += " over";
						}
						msg += " at " + getStringDate(ir.edt_date) + ".";
					}
		// HAS CONGESTION	
		} else {// has congestion
					if (ir.edt_date == 0) {// incident has no end time
						if (ir.congt_end_date == 0) {// congestion not over
							msg += " with congestion";
						
						// 16/05/2012: remove "Congestion over" from the msg
		//				else {// congestion over
		//					msg += ". Congestion";
		//				}
								
							// EWAY: incident not over, congestion not over. do not repeat exit name in congestion msg if incident on exit and congestion "till exit"
							if (((ir.loc_type == TiHubVars.OPENEXPRESSWAY) || (ir.loc_type == TiHubVars.TUNNEL))
								&& ((ir.loc_code == TiHubVars.CARRIAGEWAY) || (ir.loc_code == TiHubVars.EXIT))) {
								if ((ir.road_name.equalsIgnoreCase("KPE") || ir.road_name.equalsIgnoreCase("MCE"))
										&& !ir.road_name.equalsIgnoreCase(ir.congEndLocation) && ir.congEndLocation.length() > 0) {
									landmark3 = getLandmark(ir.congEndLocation, ir.dir, ir.q_end_point);
								} else {
									landmark3 = getLandmark(ir.road_name, ir.dir, ir.q_end_point);
								}
								
								if (landmark3 == null) {
									log.warn("Canned message => Cannot find Congestion End location in eway_landmark table for IR: " + ir.id +" ir.road_name:"+ ir.road_name + " ir.dir:" +ir.dir+ " ir.q_end_point:"+ir.q_end_point);
									return null;
								}
								log.info("@@@@@@@@@ In canMsgAux -> ir:"+ir.id+" landmark3._landmarks:"+landmark3._landmarks);
								
								if(ir.loc_code == TiHubVars.EXIT && ir.loc_detail != null && ir.loc_detail.equalsIgnoreCase(getEntExitName(ir.loc_detail)))
								{
									log.warn("Canned message => Cannot find ir.loc_detail location in eway_ent_ext_desc table for IR: " + ir.id +" ir.loc_detail:"+ ir.loc_detail);
									return null;
								}								
								log.info("landmark3._landmarks&&"+landmark3._landmarks+"@@@ getEntExitName(ir.loc_detail)@@@"+getEntExitName(ir.loc_detail));
								
								if (!isSpecialLocation(ir.loc_detail,ir.dir, ir.q_end_point) && (ir.loc_code != TiHubVars.EXIT ||  (ir.loc_code == TiHubVars.EXIT && !(landmark3._landmarks.equalsIgnoreCase(getEntExitName(ir.loc_detail)+ " Exit") || landmark3._landmarks.equalsIgnoreCase(getEntExitName(ir.loc_detail)))) ))
								{
									msg += " till " + mapEway(landmark3._landmarks);
								} 	
							}
						
						
							// EA: incident not over, congestion not over.
							if (ir.loc_type == TiHubVars.EMASARTERIAL && (ir.loc_code == TiHubVars.SLIPROADEXI ||ir.loc_code == TiHubVars.EAMAINCORR || ir.loc_code == TiHubVars.FLYOVER || ir.loc_code == TiHubVars.UNDERPASS)){
								String corridorId= ir.loc_detail.substring(ir.loc_detail.length()-2, ir.loc_detail.length());
								if (ir.loc_code == TiHubVars.SLIPROADEXI){
									corridorId = getEaExitCorridorId(ir.loc_detail);
								}
								landmark3 = getEaLandmark(corridorId, ir.dir, ir.q_end_point);
								if (landmark3 == null) {
									log.warn("Canned message => Cannot find Congestion End location in eac_landmark table for IR: " + ir.id +" corridorId:"+ corridorId + " ir.dir:" +ir.dir+ " ir.q_end_point:"+ir.q_end_point);
									return null;
								}					
								
								msg += " till " + mapEway(landmark3._landmarks);
															 				
							}
						} 
						// 16/05/2012: remove "Congestion over" from the msg
		//				if (ir.congt_end_date != 0) {
		//					msg += " over";
		//				}
						msg += ".";
						
					// incident OVER	
					} else if (ir.edt_date <= System.currentTimeMillis()) {// incident
																			// over
						
						if(!isEndatedNotoverCongestionNotover) {
							if (ir.congt_end_date == 0) {// congestion not over
								if (ir.type == TiHubVars.ROADWORKS) { // road works
									msg += " cleared";
								} else { // others
									msg += " over";
								}
								msg += ". Congestion";
								
								
								// EWAY
								if (((ir.loc_type == TiHubVars.OPENEXPRESSWAY) || (ir.loc_type == TiHubVars.TUNNEL))
									&& ((ir.loc_code == TiHubVars.CARRIAGEWAY) || (ir.loc_code == TiHubVars.EXIT))) {
									
									if ((ir.road_name.equalsIgnoreCase("KPE") || ir.road_name.equalsIgnoreCase("MCE"))
											&& !ir.road_name.equalsIgnoreCase(ir.congEndLocation) && ir.congEndLocation.length() > 0) {
										
										landmark3 = getLandmark(ir.congEndLocation, ir.dir, ir.q_end_point);
									} else {
										
										landmark3 = getLandmark(ir.road_name, ir.dir, ir.q_end_point);
									}
									
									if (landmark3 == null) {
										log.warn("Canned message => Cannot find Congestion End location in eway_landmark table for IR: " + ir.id +" ir.road_name:"+ ir.road_name + " ir.dir:" +ir.dir+ " ir.q_end_point:"+ir.q_end_point);
										return null;
									}
									log.info("@@@@@@@@@ In canMsgAux -> ir:"+ir.id+" landmark3._landmarks:"+landmark3._landmarks);
									//msg += " till " + mapEway(landmark3._landmarks);
									if(ir.loc_code == TiHubVars.EXIT && ir.loc_detail != null && ir.loc_detail.equalsIgnoreCase(getEntExitName(ir.loc_detail)))
									{
										log.warn("Canned message => Cannot find ir.loc_detail location in eway_ent_ext_desc table for IR: " + ir.id +" ir.loc_detail:"+ ir.loc_detail);
										return null;
									}								
								
									if (!isSpecialLocation(ir.loc_detail,ir.dir, ir.q_end_point) && (ir.loc_code != TiHubVars.EXIT || (ir.loc_code == TiHubVars.EXIT && !(landmark3._landmarks.equalsIgnoreCase(getEntExitName(ir.loc_detail)+ " Exit") || landmark3._landmarks.equalsIgnoreCase(getEntExitName(ir.loc_detail)))) ) )
									{
										msg += " till " + mapEway(landmark3._landmarks);
									} 
									log.info("@@@@@@@@@ In canMsgAux congestion not over: after-> ir:"+ir.id+" msg:"+msg);
								}
								// EA
								if (ir.loc_type == TiHubVars.EMASARTERIAL && (ir.loc_code == TiHubVars.EAMAINCORR || ir.loc_code == TiHubVars.FLYOVER || ir.loc_code == TiHubVars.UNDERPASS)){
									String corridorId= ir.loc_detail.substring(ir.loc_detail.length()-2, ir.loc_detail.length());
									landmark3 = getEaLandmark(corridorId, ir.dir, ir.q_end_point);
									if (landmark3 == null) {
										log.warn("Canned message => Cannot find Congestion End location in eac_landmark table for IR: " + ir.id +" corridorId:"+ corridorId + " ir.dir:" +ir.dir+ " ir.q_end_point:"+ir.q_end_point);
										return null;
									}					
									
									msg += " till " + mapEway(landmark3._landmarks);
									 				
								}
								msg += ".";
							
							} else {// congestion over
			//					msg += " with congestion";
			//					if (((ir.loc_type == TiHubVars.OPENEXPRESSWAY) || (ir.loc_type == TiHubVars.TUNNEL))
			//						&& ((ir.loc_code == TiHubVars.CARRIAGEWAY) || (ir.loc_code == TiHubVars.EXIT))) {
			//						landmark3 = getLandmark(ir.road_name, ir.dir, ir.q_end_point);
			//						if (landmark3 == null) {
			//							log.info("Cannot can message for IR: " + ir.id);
			//							return null;
			//						}
			//						msg += " till " + getLandmark(ir.road_name, ir.dir, ir.q_end_point)._landmarks;
			//					}
								if (ir.type == TiHubVars.ROADWORKS) { // road works
									msg += " cleared at";
								} else { // others
									msg += " over at";
								}
								if (ir.edt_date >= ir.congt_end_date) {
									msg += " " + getStringDate(ir.edt_date) + ".";
								} else {
									msg += " " + getStringDate(ir.congt_end_date) + ".";
								}
							}
						}
						// -- End of change
			} else {// incident over in future
						if (ir.type == TiHubVars.ROADWORKS) { // road works
							msg += " to be cleared at";
						} else { // others
							msg += " to be over at";
						}
						// 16/05/2012: remove the congestion
						msg += " " + getStringDate(ir.edt_date);
						// -- end of change
			
						
						if (ir.congt_end_date == 0) {// congestion not over
							
							msg += ". Congestion";
							// EWAY
							if (((ir.loc_type == TiHubVars.OPENEXPRESSWAY) || (ir.loc_type == TiHubVars.TUNNEL))
								&& ((ir.loc_code == TiHubVars.CARRIAGEWAY) || (ir.loc_code == TiHubVars.EXIT))) {
								
								if ((ir.road_name.equalsIgnoreCase("KPE") || ir.road_name.equalsIgnoreCase("MCE"))
										&& !ir.road_name.equalsIgnoreCase(ir.congEndLocation) && ir.congEndLocation.length() > 0) {
									landmark3 = getLandmark(ir.congEndLocation, ir.dir, ir.q_end_point);
								} else {
									landmark3 = getLandmark(ir.road_name, ir.dir, ir.q_end_point);
								}
								
								if (landmark3 == null) {
									log.warn("Canned message => Cannot find Congestion End location in eway_landmark table for IR: " + ir.id +" ir.road_name:"+ ir.road_name + " ir.dir:" +ir.dir+ " ir.q_end_point:"+ir.q_end_point);
									return null;
								}
								//msg += " till " + mapEway(landmark3._landmarks);
								if(ir.loc_code == TiHubVars.EXIT && ir.loc_detail != null && ir.loc_detail.equalsIgnoreCase(getEntExitName(ir.loc_detail)))
								{
									log.warn("Canned message => Cannot find ir.loc_detail location in eway_ent_ext_desc table for IR: " + ir.id +" ir.loc_detail:"+ ir.loc_detail);
									return null;
								}								
								
								if(!isSpecialLocation(ir.loc_detail,ir.dir, ir.q_end_point) && (ir.loc_code != TiHubVars.EXIT || (ir.loc_code == TiHubVars.EXIT && !(landmark3._landmarks.equalsIgnoreCase(getEntExitName(ir.loc_detail)+ " Exit") || landmark3._landmarks.equalsIgnoreCase(getEntExitName(ir.loc_detail)))) ))
								{
									msg += " till " + mapEway(landmark3._landmarks);
								}
								
							}
							
							//EA
							if (ir.loc_type == TiHubVars.EMASARTERIAL && (ir.loc_code == TiHubVars.EAMAINCORR || ir.loc_code == TiHubVars.FLYOVER || ir.loc_code == TiHubVars.UNDERPASS)){
								String corridorId= ir.loc_detail.substring(ir.loc_detail.length()-2, ir.loc_detail.length());
								landmark3 = getEaLandmark(corridorId, ir.dir, ir.q_end_point);
								if (landmark3 == null) {
									log.warn("Canned message => Cannot find Congestion End location in eac_landmark table for IR: " + ir.id +" corridorId:"+ corridorId + " ir.dir:" +ir.dir+ " ir.q_end_point:"+ir.q_end_point);
									return null;
								}					
								msg += " till " + mapEway(landmark3._landmarks);
							}
							
						}
						
						
						
						// 16/05/2012: remove "Congestion over" from the msg
		//				if (ir.congt_end_date != 0) {
		//					msg += " over";
		//				}
						msg += ".";
			}
		}
		
		//////////////////////////////////
		// SKIP LANE or ROAD CLOSURE info
		//////////////////////////////////
		
		// If IR type/sub type not configured to skip canning of lane blockage
		if (!TiHubIrSubTypeSkipLaneCanning.isIrTypeSubTypeSkipLaneCanning(ir.type, ir.type_detail)) {
			// modified by Wang Dongyun on 12/10/2006 as requested by LTA to
			// display lane message.
			// open expressway or tunnel
			if ((ir.loc_type == TiHubVars.OPENEXPRESSWAY) || (ir.loc_type == TiHubVars.TUNNEL))
			{
				// incident not over or to be over
				if ((ir.edt_date == 0) || (ir.edt_date > System.currentTimeMillis())) {
					if (ir.time_of_removal == 0) {
						if (checkLane(ir.lane_blockage)) {
							// 16/05/2012: check if all lanes are affected. If yes => ROAD CLOSED msg
							if (isAllLanesBlocked(ir.lane_blockage, TiHubVars.OPENEXPRESSWAY, ir.type)) {
								if ((ir.loc_code == TiHubVars.ENTRANCE) || (ir.loc_code == TiHubVars.EXIT)) {
									String mName = getEntExitName(ir.loc_detail);
									
									msg += " " + mName;
									if (ir.loc_code == TiHubVars.ENTRANCE) {
										msg += " Entrance closed.";
									} else {
										msg += " Exit closed.";
									}
								} else {
									msg += " "+ processEWAYRoadName(ir.road_name) + " closed";
									if (!ir.road_name.equalsIgnoreCase("TUN") && !ir.road_name.equalsIgnoreCase("FCT")){
										if (landmark2 != null)
											msg += " between " + landmark2._landmarks + " and " + landmark1._landmarks ;
										else 
											msg += " " + landmark1._towardsDesc + " "+ landmark1._landmarks;
									
									} else {
										log.info("Debug: Tunnel incident. Checking for Closed msg");
									// TUNNEL
										// if accident, veh breakdown or unattended veh, check if it's a fire case. 
										// if not fire case, specify "TUN closed after landmarks"
										// if fire case, entire tunnel is closed => "TUN closed"
										log.info("Debug: Tunnel incident, type="+ir.type);
										log.info("Debug: Tunnel incident, isFire="+isFireCase(ir.id, ir.type_detail));
										if ((ir.type != TiHubVars.ACCIDENT && ir.type != TiHubVars.VEHICLEBREAKDOWN && ir.type!= TiHubVars.UNATTENDEDVEHICLE)
											|| !isFireCase(ir.id, ir.type_detail)) {
											if (landmark2 != null)
												msg += " after " + landmark2._landmarks ;
											else 
												msg += " " + landmark1._towardsDesc + " "+ landmark1._landmarks;
										} 
									}
									msg += ".";	
								}
							} else if (ir.type != TiHubVars.ROADCLOSURE) {
								if (!(ir.loc_code == TiHubVars.ENTRANCE) && !(ir.loc_code == TiHubVars.EXIT)) {
									msg += " Avoid " + convertLane(ir.lane_blockage) + ".";
								}
							}
						}
					}
				}
			}
			// EA
			// road closure
			if (ir.loc_type == TiHubVars.EMASARTERIAL && 
				ir.loc_code != TiHubVars.EACONNROAD && ir.loc_code != TiHubVars.EALEADROAD &&
				ir.loc_code != TiHubVars.SLIPROADENT && ir.loc_code != TiHubVars.SLIPROADEXI) {
				// incident not over or to be over
				if ((ir.edt_date == 0) || (ir.edt_date > System.currentTimeMillis())) {
					if (ir.time_of_removal == 0) {
						if (checkLane(ir.lane_blockage)) {
							// 16/05/2012: check if all lanes are affected. If yes => ROAD CLOSED msg
							if (isAllLanesBlocked(ir.lane_blockage,TiHubVars.EMASARTERIAL, ir.type)) {
								String rn = processARTRoadName(ir.road_name);
								if (ir.loc_code == TiHubVars.FLYOVER || ir.loc_code == TiHubVars.UNDERPASS){
									rn=getEAFoUpName(ir.road_name, ir.loc_code, ir.dir, ir.up_point);	
									msg += " "+ rn + " closed";
								} else {
									msg += " "+ rn + " closed";
									if (landmark2 != null)
										msg += " after " + mapEway(landmark2._landmarks);
									else 
										msg += " " + landmark1._towardsDesc + " "+ mapEway(landmark1._landmarks);
								}
									 
									msg += ".";	
								
							} else if (ir.type != TiHubVars.ROADCLOSURE) {
									String avoidLn=convertEaLane(ir.lane_blockage);
									if (avoidLn.length()>0) {
										msg += " Avoid " + avoidLn + ".";
									}
								
							}
						}
					}
				}
			}
			// Arterial Roads
			// No road closure msg for slip road entrance/exit
			// No avoid right/left lane message for slip road entrance/exit
			if ((ir.loc_type == TiHubVars.ARTERIALROAD && ir.loc_code == TiHubVars.ROADLINK) ||
				(ir.loc_type == TiHubVars.EMASARTERIAL && !yellowBoxCNLR && (ir.loc_code == TiHubVars.EACONNROAD || ir.loc_code == TiHubVars.EALEADROAD)) )
			{
				// incident not over or to be over
				if ((ir.edt_date == 0) || (ir.edt_date > System.currentTimeMillis())) {
					if (ir.time_of_removal == 0) {
						if (checkLane(ir.lane_blockage)) {
							// 16/05/2012: check if all lanes are affected. If yes => ROAD CLOSED msg
							if (isAllLanesBlocked(ir.lane_blockage, TiHubVars.ARTERIALROAD, ir.type)) {								
									msg +=" "+ processARTRoadName(ir.road_name) + " closed after "+mapEway(getNodeName(ir.up_node_desc, ir.road_name))+".";
							} else if (ir.type != TiHubVars.ROADCLOSURE) {
								
									String avoidLn=convertEaLane(ir.lane_blockage);
									if (avoidLn.length()>0) {
										msg += " Avoid " + avoidLn + ".";
									}
								
							}
						}
					}
				}
			}
		}

		log.info("Canned message is : "+msg);
		//log.info(msg);
		landmark1 = null;
		landmark2 = null;
		landmark3 = null;
		return msg;
	}


	/**
	 * Can incident
	 * 
	 * @param structicnident
	 *            ir -- input of the incident structure, for RIMS road opening.
	 * @param String
	 *            -- output of the Can message
	 **/
	private static String canMsgAux(final structincident ir) {

		final int s_yr = ir.sdt_date / 10000;
		final int s_mth = (ir.sdt_date - s_yr * 10000) / 100;
		final int s_date = (ir.sdt_date - s_yr * 10000 - s_mth * 100);
		final int e_yr = (ir.edt_date / 10000);
		final int e_mth = (ir.edt_date - e_yr * 10000) / 100;
		final int e_date = (ir.edt_date - e_yr * 10000 - e_mth * 100);
		String msg = "(" + s_date + "/" + s_mth + "/" + s_yr + "--" + e_date + "/" + e_mth + "/" + e_yr + ")";
		msg += " " + ir.typ + " along " + processARTRoadName(ir.road_name.trim()) + ".";
		return msg;
	}

	/**
	 * Can alert
	 * 
	 * @param strcutGlideAlarm
	 *            -- input of the glide technical alarm structure
	 * @param String
	 *            -- output of the Can message
	 **/
	private static String canMsgAux(final long s_time, final long e_time, final int alarm_type, final int siteId) {
		String str = null;
		String msg = getStringDate(s_time);
		if (alarm_type == TiHubVars.BLACKOUT) {
			msg += " Black Out";
		} else if (alarm_type == TiHubVars.FLASHINGYELLOW) {
			msg += " Flashing Yellow";
		}
		msg += " at";
		synchronized (_siteID) {
			str = (String) _siteID.get(new Integer(siteId));
		}
		if (str != null) {
			str = getJuncName(str);
			msg += " " + str + " Junction";
		} else {
			msg += " " + siteId;

			// added by CSK 11/6 for tracing
			log.warn("Unable to get street name from SiteID[" + siteId
											+ "]. Use direct number instead.");
			// end
		}
		if (e_time != 0) {// alarm over
			msg += " over at " + getStringDate(e_time);
		}
		msg += ".";
		str = null;
		// log.info(msg);
		return msg;
	}

	/** convert time to string format "(D/M)H:MM */
	private static String getStringDate(final long time) {
		String str = null;
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date(time));
		final int mth = cal.get(Calendar.MONTH) + 1;
		final int date = cal.get(Calendar.DAY_OF_MONTH);
		final int hour = cal.get(Calendar.HOUR_OF_DAY);
		final int minute = cal.get(Calendar.MINUTE);
		if (minute < 10) {
			str = "(" + date + "/" + mth + ")" + hour + ":0" + minute;
		} else {
			str = "(" + date + "/" + mth + ")" + hour + ":" + minute;
		}
		cal = null;
		return str;
	}

	/** get landmarks based on the road name, direction and kilo-meter mark */
	private static TiHubLandmarks getLandmark(String roadName, final int dir, final float point) {
		TiHubLandmarks temp = null;
		boolean found = false;

		if (roadName.equalsIgnoreCase("TUN")) {
			roadName = "CTE";
		}
		synchronized (_landMarks) {
			for (int i = 0; i < _landMarks.size(); i++) {
				temp = (TiHubLandmarks) _landMarks.get(i);
				if (temp == null) {
					return null;
				}
				if ((roadName.equals(temp._expName)) && (temp._dir == dir) && (point >= temp._lowerBoundKM)
					&& (point <= temp._upperBoundKM)) {
					found = true;					
					break;
				}
			}
			if(!found)
			{
				temp=null;
			}
		}
		return temp;
	}
	
	/** get EA landmarks based on the road name, direction and kilo-meter mark */
	private static TiHubLandmarks getEaLandmark(String roadName, final int dir, final float point) {
		TiHubLandmarks temp = null;
		boolean found = false;

		synchronized (_eaLandMarks) {
			for (int i = 0; i < _eaLandMarks.size(); i++) {
				temp = (TiHubLandmarks) _eaLandMarks.get(i);
				if (temp == null) {
					return null;
				}
				if ((roadName.equals(temp._expName)) && (temp._dir == dir) && (point >= temp._lowerBoundKM)
					&& (point <= temp._upperBoundKM)) {
					found = true;
					break;
				}
			}
			if(!found)
			{
				temp=null;
			}
		}
		return temp;
	}

	/** get entrance/exit name based on the entracne/exit code */
	private static String getEntExitName(final String entExitCode) {
		String str = null;

		synchronized (_entExit) {
			str = (String) _entExit.get(entExitCode);
		}
		if (str == null) {
			str = entExitCode;
		}
		return str;
	}
	
	/** get ea exit associated corridor id */
	private static String getEaExitCorridorId(final String exitCode) {
		String str = null;

		synchronized (_entExitCorrId) {
			str = (String) _entExitCorrId.get(exitCode);
		}
		if (str == null) {
			str = exitCode;
		}
		return str;
	}

	/** convert "TUN" to "CTE Tunnel" */
	private static String processEWAYRoadName(final String rd) {
		String rdName = rd;
		if (rd.equalsIgnoreCase("TUN")) {
			rdName = "CTE Tunnel";
		} else if (rd.equalsIgnoreCase("FCT")) {
			rdName = "Fort Canning Tunnel";
		} 
		return rdName;
	}

	/**
	 * convert first character of the road name to upper case, the rest to lower
	 * case
	 */
	private static String processARTRoadName(final String rd) {
		String rName = "";
		String temp = null;
		if (rd.startsWith("CTE") || rd.startsWith("PIE") || rd.startsWith("BKE") || rd.startsWith("AYE")
			|| rd.startsWith("ECP") || rd.startsWith("KJE") || rd.startsWith("SLE") || rd.startsWith("TPE")
			|| rd.startsWith("KPE") || rd.startsWith("MCE")) {
			return rd;
		}
		StringTokenizer st = new StringTokenizer(rd, " ");
		try {
			while (st.hasMoreTokens()) {
				temp = st.nextToken();
				rName += temp.substring(0, 1).toUpperCase() + temp.substring(1).toLowerCase() + " ";
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// itransport.tim.log.info("TiHubCanning.processARTRoadName "+e.toString());
		} finally {
			temp = null;
			st = null;
		}
		return rName.substring(0, rName.length() - 1);// remove the last space
	}

	/** get the correct junction name by ignore duplicated road name */
	private static String getJuncName(final String name) {
			return getJuncName(name, 99);
	}
	
	/** get the correct junction name by ignore duplicated road name */
	private static String getJuncName(final String name, final int noOfRdNames) {
	
		String rName = "";
		String str = null;
		TreeMap temp = new TreeMap();
		StringTokenizer st = null;
		Iterator iter = null;
		int cnt=0;
		
		try {
			if (name.indexOf("/") != 0) { // junction name has "/"
				st = new StringTokenizer(name, "/");
				while (st.hasMoreElements()) {
					str = st.nextToken();
					if ((str != null) && !str.trim().equals("")) {
						temp.put(str, new Integer(1));
					}
				}
			} else { // junction name has not "/"
				temp.put(name, new Integer(1));
			}
			iter = temp.keySet().iterator();
			while (iter.hasNext() && cnt<noOfRdNames) {
				rName += mapEway(processARTRoadName((String) iter.next())) + "/";
				cnt=cnt+1;
			}
		} catch (final Exception e) {

			log.error("TiHubCanning.getJuncName (" + name + ") ", e);
			// modified by CSK 11/6/04 for tracing
			// itransport.tim.log.info("TiHubCanning.getJuncName "+e.toString());
			// end
		} finally {
			str = null;
			temp = null;
			st = null;
			iter = null;
		}
		return rName.substring(0, rName.length() - 1);// remove the last "/"
	}

	
	/** get one rd name of the junction name. ignore duplicated road name and should be different from actual rd name */
	private static String getNodeName(final String jctName, final String roadName) {
		String rName = "";
		String str = null;
		TreeMap temp = new TreeMap();
		StringTokenizer st = null;
		Iterator iter = null;
		String jctNameLower=jctName.toLowerCase();
		String roadNameLower=roadName.toLowerCase();

		try {
			if (jctNameLower.indexOf("/") != 0) { // junction name has "/"
				st = new StringTokenizer(jctNameLower, "/");
				while (st.hasMoreElements()) {
					str = st.nextToken();
					if ((str != null) && !str.trim().equals("") && !str.equalsIgnoreCase(roadNameLower)) {
						return TiHubUtility.toUpperFirstLetter(str);
					}
				}
			} else { // junction name has not "/"
				if ( !jctNameLower.trim().equals("") && !jctNameLower.equalsIgnoreCase(roadNameLower)) {
					return TiHubUtility.toUpperFirstLetter(jctNameLower);
				}
			}
			
		} catch (final Exception e) {

			log.error("TiHubCanning.getJuncName (" + jctName + ") ", e);
			// modified by CSK 11/6/04 for tracing
			// itransport.tim.log.info("TiHubCanning.getJuncName "+e.toString());
			// end
		} finally {
			str = null;
			temp = null;
			st = null;
			iter = null;
		}
		
		return TiHubUtility.toUpperFirstLetter(roadNameLower);
	}
	/**
	 * get road name based on direction, location code and location detail for
	 * KPE_MCE_ITPT_ENTEXT_MAPPING table
	 */
	private static String getRoadName(final int dir, final int locCode, final String locDetail) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String roadName = locDetail;

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			if (conn != null) {
				ps = conn.prepareStatement("select ITPT_ROAD_NAME from dbo.KPE_MCE_ITPT_ENTEXT_MAPPING where ITPT_DIR=? and ITPT_LOC_CODE=? and ITPT_LOC_DETAIL=?");
				ps.setInt(1, dir);
				ps.setInt(2, locCode);
				ps.setString(3, locDetail);
				rs = ps.executeQuery();
				if (rs.next()) {
					roadName = rs.getString(1);
				}
			}
		} catch (final Exception e) {
			log.error(e);
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(ps);
			TiHubDBAccess.closeOPE(conn);
		}
		return roadName;
	}

	// can short tunnel message (WVT, FCT, SGT)
	private static String canShortTunnelMsg(final structPartialIR ir) {
		String msg = null;

		msg = " in " + getShortTunnelName(ir.road_name);
		if (ir.type == 8 && ir.road_name.equals("SGT")) {
			return msg + "."; //Heavy Traffic in Sentosa Gateway Tunnel.
		}

		// Direction for WVT
		if (ir.road_name.equals("WVT")) {
			if (ir.dir == 1) {
				msg += " (towards Upper Serangoon)";
			} else if (ir.dir == 2) {
				msg += " (towards City)";
			} else {
				// Don't generate direction if not 1 or 2
				log.warn("Unsupported direction for WVT IR: " + ir.id
						+ ", dir: " + ir.dir);
			}

			if ("wsvtn_MAC".equalsIgnoreCase(ir.loc_detail)) {
				msg += " at MacPherson Rd Entrance";
			}
		} else if (ir.road_name.equals("SGT")) {

			if ("sgttn_SGL".equalsIgnoreCase(ir.loc_detail)) {
				msg += " at Lower Delta exit"; // Event in Sentosa Gateway
												// Tunnel at Lower Delta exit
			} else if ("sgttn_SGK".equalsIgnoreCase(ir.loc_detail)) {
				msg += " at Keppel exit"; // Event in Sentosa Gateway Tunnel at
											// Keppel exit
			}

		}

		if (!ir.congt_status) {// no congestion
			if (ir.road_name.equals("SGT")) {// inciddent has no end time
				msg += "."; // Event in Sentosa Gateway Tunnel. Event in Sentosa
							// Gateway Tunnel at Lower Delta exit.
			} else if (ir.edt_date == 0) {// inciddent has no end time
				msg += ".";
			} else {// incident over or to be over
				if (ir.edt_date > System.currentTimeMillis()) { // incident to
																// be over in
																// future
					msg += " to be";
				}
				if (ir.type == TiHubVars.ROADWORKS) { // road works
					msg += " cleared";
				} else { // others
					msg += " over";
				}
				msg += " at " + getStringDate(ir.edt_date) + ".";
			}
		} else {// has congestion
			if (ir.road_name.equals("SGT")) {
				if(ir.edt_date != 0 && ir.congt_end_date == 0){ // incident has end time and congestion not over
					msg = " in Sentosa Gateway Tunnel"; // Heavy Traffic in Sentosa Gateway Tunnel
				}
				else if (ir.congt_end_date == 0) { // congestion not over
					msg += " with congestion";
				}
				msg += ".";// Event in Sentosa Gateway Tunnel with
							// congestion./Event in Sentosa Gateway Tunnel at
							// Lower Delta exit with congestion.
			} else if (ir.edt_date == 0) {// incident has no end time
				if (ir.congt_end_date == 0) { // congestion not over
					msg += " with congestion";
				}
				msg += ".";
			} else if (ir.edt_date <= System.currentTimeMillis()) {// incident
																	// over
				if (ir.congt_end_date == 0) {// congestion not over
					if (ir.type == TiHubVars.ROADWORKS) { // road works
						msg += " cleared";
					} else { // others
						msg += " over";
					}
					// 17/05/12 When incident is over and congestion not over =>
					// cong msg
					msg += ". Congestion.";

					// 17/05/12 remove the date info when there is congestion
					// msg += getStringDate(ir.edt_date) + ".";
				} else {// congestion over
				// msg += " with congestion";
					if (ir.type == TiHubVars.ROADWORKS) { // road works
						msg += " cleared at";
					} else { // others
						msg += " over at";
					}
					if (ir.edt_date >= ir.congt_end_date) {
						msg += " " + getStringDate(ir.edt_date) + ".";
					} else {
						msg += " " + getStringDate(ir.congt_end_date) + ".";
					}
				}
			} else {// incident over in future
				if (ir.congt_end_date == 0) {
					msg += " with congestion";
				}
				if (ir.type == TiHubVars.ROADWORKS) { // road works
					msg += " to be cleared at";
				} else { // others
					msg += " to be over at";
				}
				msg += " " + getStringDate(ir.edt_date) + ".";
			}
		}

		// If IR type/sub type not configured to skip canning of lane blockage
		if (!TiHubIrSubTypeSkipLaneCanning.isIrTypeSubTypeSkipLaneCanning(
				ir.type, ir.type_detail)) {

			if ((ir.edt_date == 0)
					|| (ir.edt_date > System.currentTimeMillis())) {
				if (ir.time_of_removal == 0) {
					if (checkLane(ir.lane_blockage)) {
						// 16/05/2012: check if all lanes are affected. If yes
						// => Road CLOSED msg
						if (isAllLanesBlocked(ir.lane_blockage,TiHubVars.TUNNEL, ir.type)) {

							if ("sgttn_SGK".equalsIgnoreCase(ir.loc_detail)) {
								msg += " Keppel exit closed."; // Event in
																// Sentosa
																// Gateway
																// Tunnel at
																// Keppel exit.
																// Keppel exit
																// closed.
							} else if ("sgttn_SGL".equalsIgnoreCase(ir.loc_detail)) {
								msg += " Lower Delta exit closed."; // Event in
																	// Sentosa
																	// Gateway
																	// Tunnel at
																	// Lower
																	// Delta
																	// exit.
																	// Lower
																	// Delta
																	// exit
																	// closed.
							} else if ("wsvtn_MAC".equalsIgnoreCase(ir.loc_detail)) {
								msg += " MacPherson Rd Entrance closed.";
							} else {
								msg += " " + getShortTunnelName(ir.road_name)
										+ " closed.";
							}
						} else if (ir.type != TiHubVars.ROADCLOSURE) {
							msg += " Avoid " + convertLane(ir.lane_blockage)
									+ ".";
						}
					}
				}
			}
		}
		return msg;
	}
	

	// get the full short tunnel name
	private static String getShortTunnelName(final String road_name) {
		String roadName = null;

		if (road_name.equalsIgnoreCase("FCT")) {
			roadName = "Fort Canning Tunnel";
		} else if (road_name.equalsIgnoreCase("WVT")) {
			roadName = "Woodsville Tunnel";
		} else if (road_name.equalsIgnoreCase("SGT")) {
			roadName = "Sentosa Gateway Tunnel";
		}
		return roadName;
	}

	// convert the lane blocakge to lane number
	private static String convertLane(final String laneBlockage) {
		String laneStr = "lane ";
		String lenChar = null;

		
		for (int i = 1; i < 8; i++) {
			lenChar = laneBlockage.substring(laneBlockage.length() - i, laneBlockage.length() - i + 1);
			if (lenChar.equalsIgnoreCase("2") || lenChar.equalsIgnoreCase("3") || lenChar.equalsIgnoreCase("4")) {
				laneStr += i + ", ";
			}
		}
		laneStr = laneStr.substring(0, laneStr.length() - 2); // remove the last
																// ", "
		if (laneStr.length() > 6) {
			laneStr = laneStr.substring(0, 4) + "s" + laneStr.substring(4);
			laneStr = laneStr.substring(0, laneStr.length() - 3) + " and " + laneStr.substring(laneStr.length() - 1);
		}

		return laneStr;
	}
	
	// convert the lane blocakge to left/right lane for EA
	// if more than 1 lane affected, do not propose message
	private static String convertEaLane (final String laneBlockage) {
		
		String laneStr="";
		int code=-1;

		String subLaneBlockage = laneBlockage.substring(laneBlockage.length() - 6, laneBlockage.length());
		int indx9 = subLaneBlockage.lastIndexOf("9")+1;
		if (indx9!=-1) 		
		subLaneBlockage = subLaneBlockage.substring(indx9, subLaneBlockage.length());
		log.info(subLaneBlockage);
		
		for (int i=0; i<subLaneBlockage.length(); i++){
			if (!subLaneBlockage.substring(i, i+1).equals("1")){
				log.info("Debug: lane "+ i + " is affected");
				if (i==0){
					log.info("Debug: left lane affected");
					code = 0;
				}else
				if (i==subLaneBlockage.length()-1 && code==-1){
					log.info("Debug: right lane affected");
					code= 3;
				}
				else {
					log.info("Debug: multi lanes affected");
					code=2; // more than 1 lane affected. do not provide lane info
				}
				
				
				
			}
		}
		if (code ==0) return "left lane";
		if (code == 3) return "right lane";
		
		return laneStr;
	}


	// check if main lane is blocked
	private static boolean checkLane(final String laneBlockage) {
		
		boolean flag = false;
		String lenChar = null;

		for (int i = 1; i < 8; i++) {
			lenChar = laneBlockage.substring(laneBlockage.length() - i, laneBlockage.length() - i + 1);
			
			if (lenChar.equalsIgnoreCase("2") || lenChar.equalsIgnoreCase("3") || lenChar.equalsIgnoreCase("4")) {
				flag = true;
				break;
			}
		}

		return flag;
	}
	
	private static boolean isAllLanesBlocked(final String laneBlockage,
			final int locType, final byte irType) {
		boolean allLanesBlocked = false;
		int totalNoOfLanes = 0;
		int affNoOfLanes = 0;

		String lenChar = null;
		int laneBlockSize = 0;

		if (irType != TiHubVars.ROADCLOSURE) {
			
			if (locType != TiHubVars.ARTERIALROAD) {
				laneBlockSize = 10;
			} else {
				laneBlockSize = 8;
			}
			for (int i = 1; i < laneBlockSize; i++) {
				lenChar = laneBlockage.substring(laneBlockage.length() - i,
						laneBlockage.length() - i + 1);
				if (lenChar.equalsIgnoreCase("1") || lenChar.equalsIgnoreCase("2") || lenChar.equalsIgnoreCase("3")	|| lenChar.equalsIgnoreCase("4")) {
					totalNoOfLanes = totalNoOfLanes + 1;
					if (!lenChar.equalsIgnoreCase("1") && !lenChar.equalsIgnoreCase("4")) {
						affNoOfLanes = affNoOfLanes + 1;
					}
				}
			}
			log.info("Total No of lanes: " + totalNoOfLanes);
			log.info("No of lanes affected: " + affNoOfLanes);
			if (totalNoOfLanes == affNoOfLanes) {
				allLanesBlocked = true;
			}
			
		}

		return allLanesBlocked;

	}

	private static String removeRepeated(String theMessage) {
		StringTokenizer strTok = new StringTokenizer(theMessage, ",");
		String str = "";
		int cnt = strTok.countTokens();
		Hashtable hshm = new Hashtable();

		for (int i = 0; i < cnt; i++) {
			String value = ((String) strTok.nextElement()).trim();
			hshm.put(value, value);
		}

		Iterator iter = hshm.keySet().iterator();

		while (iter.hasNext()) {
			str = str + ", " + iter.next();
		}

		return str.substring(2);
	}

	private static String canIncidentMainTypeName(final structPartialIR ir, String msg) {
		synchronized (_incType) {
			if (ir.type == 14) {
				msg += " " + "Stationary Vehicle";
			} else if (ir.type == 1) {
				msg += " " + "Roadworks";
			} else if (ir.type == 7) {
				msg += " " + "Road Closure";
			} else if (ir.type == 4) { // Weather
				msg += " Bad";
				msg += " " + _incType.get(new Integer(ir.type));
			} else {
				msg += " " + _incType.get(new Integer(ir.type));
			}
		}
		return msg;
	}
	
	private static boolean isFireCase (int irId, byte irType) {
		boolean isFire = false;
		PreparedStatement pstmt = null;
		Connection conn = null;
		ResultSet rs = null;
		TiHubLandmarks obj = null;
		String irAccQuery = "SELECT DANGER_TYPE_DESC FROM dbo.IR_ACC a, dbo.IR_DANGER_TYPE d WHERE a.danger_type = d.danger_type_id and IR_ID=?";
		String irBrkDnQuery = "SELECT DANGER_TYPE_DESC  FROM dbo.IR_BREAKDOWN a, dbo.IR_DANGER_TYPE d WHERE a.danger_type = d.danger_type_id and IR_ID=?";
		String irUnVehQuery = "SELECT DANGER_TYPE_DESC  FROM dbo.IR_UNATTEND_VEH a, dbo.IR_DANGER_TYPE d WHERE a.danger_type = d.danger_type_id and IR_ID=?";
		String query ="";

		try {
			
			if (irType ==TiHubVars.ACCIDENT){
			//Accident
				query=irAccQuery;
			} else if (irType==TiHubVars.VEHICLEBREAKDOWN){
			// vehicle breakdown
				query=irBrkDnQuery;
			} else if (irType==TiHubVars.UNATTENDEDVEHICLE){
			// unattended vehicle	
				query= irUnVehQuery;
			} else {
				return false;
			}
				
			
			conn = TiHubDBAccess.getOpeConnecton();
			if (conn == null) {
				return false;
			}
		
			log.info("Debug: query to find danger type="+query + " , irId="+irId);
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, irId);
			rs = pstmt.executeQuery();
						
			while (rs.next()) {
				
					String fire = rs.getString(1).toUpperCase();
					log.info("Debug: danger type="+fire);
					if (fire.indexOf("FIRE") > -1) {
						return true;
					}
			}
			
		} catch (final Exception e) {
			log.error(e);
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(pstmt);
			TiHubDBAccess.closeOPE(conn);
		}
		
		
		return isFire;
	}
	
	
	private static String getEAFoUpName(String rdName, int locCode, byte dir, float kmMark){
		String name=rdName;
		String rdType="";
		Statement st = null;
		Connection conn = null;
		ResultSet rs = null;
		

		try {
			if (locCode == TiHubVars.FLYOVER){
				rdType="FO"; // FlyOver
			} else if (locCode == TiHubVars.UNDERPASS){
				rdType="UP"; //UnderPass
			} else {
				log.warn("FO/UP Loc Code ("+locCode+"). Name cannot be found.");
				return name;
			}
			conn = TiHubDBAccess.getOpeConnecton();
			if (conn == null) {
				return name;
			}
			st = conn.createStatement();
			String query="SELECT short_name FROM dbo.EAC_ROAD_CONFIG where upper(road_name)='"+rdName.toUpperCase()+"' and dir="+dir+" and "+kmMark +" between start_km and end_km and road_type='"+rdType+"'";
			log.debug(query);
			rs = st.executeQuery(query);

			while (rs.next()) {
				name = rs.getString("short_name");
				if (rdType.equals("FO")){
					name = name.replace("F/O", "Flyover");
				} else if (rdType.equals("UP")) {
					name = name.replace("U/P", "Underpass");
					
				}
				log.debug("FO/UP name found: " + name);
			}
			
			
		} catch (final Exception e) {
			log.error(e);
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(st);
			TiHubDBAccess.closeOPE(conn);
		}
			
		return name;
	}
	
	
	private static int getLinkType(int linkId){
		
		Statement st = null;
		Connection conn = null;
		ResultSet rs = null;
		int type=-1;

		try {
			
			conn = TiHubDBAccess.getOpeConnecton();
			
			st = conn.createStatement();
			String query="SELECT a.type FROM gisdbo.GIS_CARRIAGEWAY a WHERE a.LINK_ID="+linkId;
			
			log.debug(query);
			rs = st.executeQuery(query);

			while (rs.next()) {
				type = rs.getInt("type");
				log.debug("Type of link ID " + linkId +" is " + type);
			}
			
			
		} catch (final Exception e) {
			log.error(e);
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(st);
			TiHubDBAccess.closeOPE(conn);
		}
			
		return type;
	}
	
	private static String mapEway(String name) {
		if(ewayMapping.containsKey(name)) {
			return ewayMapping.get(name);
		} else {
			return name;
		}
	}
	
	/** is special location */
	private static boolean isSpecialLocation(final String locDetail,
			final int dir, final float point) {
		log.info("isSpecialLocation:"+locDetail+"@@"+dir+"@@"+point);
		if (("ccexi_pieairport".equalsIgnoreCase(locDetail) || "ccexi_pieeecpe"
				.equalsIgnoreCase(locDetail)) && dir == 2 && point <= 0.6) {
			return true;
		}
		return false;
	}
}