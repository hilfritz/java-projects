package itransport.oim.glideintf;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.StringTokenizer;
import java.util.Vector;

import org.apache.log4j.Logger;

import SCATS.SiteLayoutArmStructSeqHolder;
import SCATS.SiteLayoutStreetStructSeqHolder;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: GlideInterface
 * </p>
 * <p>
 * Description: Carry out Matching between Arm and LinkId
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

public class GlideMapMatching {

	private static short _siteId;
	private static boolean _nodeIdExist;
	private static int _nodeId;
	private static Logger _log = Logger.getLogger(GlideMapMatching.class);

	private static Vector<String> _matchingVector;
	private static GlideRoadNameAbbreviator abbreviator;

	private static double _gisGlideSiteX;
	private static double _gisGlideSiteY;
	private static String _updateGisGlideSite = "update GISDBO.GIS_GLIDE_SITE set X=?, Y = ? where SITE_ID = ?";

	public GlideMapMatching() {
	}

	/**
	 * Initialising GlideMapMatching class
	 */
	public static void init() {
		Connection _gisconn = null;
		Connection _opeconn = null;
//		Connection _fbconn=null;

		try {
			_opeconn = DB_Connection.getOperationConnection(false);
			_gisconn = DB_Connection.getOperationConnection(false);
//			_fbconn = DB_Connection.getFallbackConnection(false);

			// instantiate the RoadName Abbreviator
			abbreviator = new GlideRoadNameAbbreviator(Configs.getAbbreviatorLocation());

			doMapMatch(_opeconn, _gisconn, null);

			DB_Connection.commit(_gisconn);
			DB_Connection.commit(_opeconn);
//			DB_Connection.commit(_fbconn);

		} catch (Exception e) {
			_log.error(e);
		} finally {
			DB_Connection.close(_gisconn);
			DB_Connection.close(_opeconn);
//			DB_Connection.close(_fbconn);

		}
	}

	/**
	 * Begins MapMatching Procedure
	 */
	public static void doMapMatch(Connection _opeconn, Connection _gisconn, Connection _fbconn) {
		// get the siteid and its corresponding X,Y coordinates
		Hashtable<Integer, String> _siteIdXYCoordTable = GlideDBSiteLayout.getSiteIdXYTable();
		// get the siteid and its corresponding streetindex,street names
		Hashtable<Integer, SiteLayoutStreetStructSeqHolder> _streetIndexNameTable = GlideDBSiteLayout
				.getStreetIndexNameTable();
		// get the siteid and its corresponding Layout Arm Details
		Hashtable<Integer, SiteLayoutArmStructSeqHolder> _siteLayoutArmTable = GlideDBSiteLayout
				.getSiteLayoutArmTable();

		// Begin with xy coordinates, site_id will be same for all operations
		_log.info("GlideMapMatching: Initiaising doMapMatch()");
		Enumeration<Integer> enume = _siteIdXYCoordTable.keys();
		while (enume.hasMoreElements()) {
			// site by site
			String site_id = enume.nextElement().toString();
			String xyCoord = _siteIdXYCoordTable.get(new Integer(site_id));
			_siteId = (short) Integer.parseInt(site_id);
			// tokenise the string to get X,Y
			StringTokenizer token = new StringTokenizer(xyCoord, "_");
			double x_coord = Double.parseDouble(token.nextToken());
			double y_coord = Double.parseDouble(token.nextToken());
			// call for processing to get the NodeId for each siteId
			_nodeId = processNodeId(_opeconn, _gisconn, _siteId, x_coord, y_coord);
			if (_nodeId != 0) {
				// Carry out the MapMatching
				try {
					processMapMatching(_opeconn, _gisconn, _fbconn, _streetIndexNameTable, _siteLayoutArmTable, _siteId,
							_nodeId);
				} catch (Exception e) {
					_log.error(e);
				}
			}
		}
	}

	/**
	 * Returns NodeId for corresponding siteId and X&Y coordinates
	 * 
	 * @param siteId
	 * @param xcoord
	 * @param ycoord
	 * @return
	 */
	public static int processNodeId(Connection _opeconn, Connection _gisconn, short siteId, double xcoord,
			double ycoord) {
		_log.info("GlideMapMatching: MapMatching at SiteId: " + siteId);
		int nodeId = 0;
		try {
			// get the nodeId for the given siteId
			nodeId = getNodeID(_gisconn, siteId);
			if (nodeId != 0) {
				_nodeIdExist = true;
				String xquery = "select X from GISDBO.GIS_INTERSECTION where NODE_ID='" + nodeId + "'";
				String yquery = "select Y from GISDBO.GIS_INTERSECTION where NODE_ID='" + nodeId + "'";
				int scatsX = (int) xcoord / 100;
				int scatsY = (int) ycoord / 100;
				double gisIntX = getGISCoordinate(_gisconn, nodeId, xquery, "X");
				double gisIntY = getGISCoordinate(_gisconn, nodeId, yquery, "Y");
				_log.info("GlideMapMatching: ScatsX: " + xcoord + " ScatsY: " + ycoord);
				_log.info("GlideMapMatching: GisIntX: " + gisIntX + " GisIntY: " + gisIntY);

				if ((int) gisIntX != scatsX || (int) gisIntY != scatsY) {
					_log.info("GlideMapMatching: ScatsXY & GisIntXY Not Matched,Processing For NodeId with ScatsXY");
					nodeId = processNodeIdWithScatsXY(_opeconn, _gisconn, xcoord, ycoord, _nodeIdExist);
				} else {
					_log.info("GlideMapMatching: ScatsXY and GisIntXY Matched");
					_log.info("GlideMapMatching: GisGlideX: " + _gisGlideSiteX + " GisGlideY: " + _gisGlideSiteY);
					// if both scats x,y and gis_intersection x,y are same write them into
					// gis_glide_site (new requirement ..SJ on 26/05/04)
					if (gisIntX != _gisGlideSiteX || gisIntY != _gisGlideSiteY) {
						_log.info("GlideMapMatching: GisGlideXY and GisIntXY Does Not Match...UPdating GIS_GLIDE_SITE");
						// if glidesite and intesection x,y are not same update glidesite with
						// intersection x,y
						updateGlideSiteWithIntXY(_gisconn, siteId, gisIntX, gisIntY);
					}
				}
			} else {
				_nodeIdExist = false;
				_log.warn("GlideMapMatching: NodeId does not exist for SiteId: " + _siteId
						+ "Ignore.......GIS Admin will Add");
				// Donot Add NodeId, as this will be done by GIS Administrator--SJ(25/08/04)
				// version 6.4 Uncommented on 03/10/2006. According to LTA, GLIDE people
				// sometimes change
				// site ID without location change, so interface should handle it.
				nodeId = processNodeIdWithScatsXY(_opeconn, _gisconn, xcoord, ycoord, _nodeIdExist);
			}
		} catch (Exception e) {
			_log.error(e);
		}
		return nodeId;
	}

	/**
	 * Returns NodeId for specified siteId
	 * 
	 * @param siteId
	 * @return
	 */
	public static int getNodeID(Connection _gisconn, short siteId) {

		_gisGlideSiteX = 0.0d;
		_gisGlideSiteY = 0.0d;
		int nodeId = 0;
		Statement stmt = null;
		ResultSet rs = null;
		String query = "";
		try {
			stmt = _gisconn.createStatement();
			query = "select NODE_ID,X,Y from GISDBO.GIS_GLIDE_SITE where SITE_ID = '" + siteId + "'";
			rs = stmt.executeQuery(query);
			if (rs.next()) {
				nodeId = rs.getInt("NODE_ID");
				_gisGlideSiteX = rs.getDouble("X");
				_gisGlideSiteY = rs.getDouble("Y");
			}
		} catch (Exception e) {
			_log.error(e);
		} finally {
			DB_Connection.close(stmt);
			DB_Connection.close(rs);
		}
		return nodeId;
	}

	/**
	 * Returns X/Y coordinates for specified nodeId
	 * 
	 * @param nodeId
	 * @param query
	 * @param type
	 * @return
	 */
	public static double getGISCoordinate(Connection _gisconn, int nodeId, String query, String type) {

		double coord = 0.0d;
		Statement stmt = null;
		ResultSet rs = null;
		try {
			stmt = _gisconn.createStatement();
			rs = stmt.executeQuery(query);
			if (rs.next()) {
				coord = rs.getDouble(type);
			}
		} catch (Exception e) {
			_log.error(e);
		} finally {
			DB_Connection.close(stmt);
			DB_Connection.close(rs);
		}

		return coord;
	}

	/**
	 * Proces for nodeId to be replaced or added in to GIS_GLIDE_SITE table
	 * 
	 * @param xcd
	 * @param ycd
	 * @param exist
	 * @return
	 */
	public static int processNodeIdWithScatsXY(Connection _opeconn, Connection _gisconn, double xcd, double ycd,
			boolean exist) {

		int nodeId = 0;
		nodeId = getNodeIDWithScatsXY(_gisconn, xcd, ycd);
		if (nodeId != 0) {
			if (exist) {
				// if nodeId is existing for this siteId, then replace the nodeId with
				// new value obtained from Scats XY in GIS_GLIDE_SITE table
				replaceNodeID(_gisconn, nodeId, _siteId);
				_log.info("GlideMapMatching: NodeId Replaced For SiteId: " + _siteId);
			} else {
				// version 6.5
				// (2006-11-01. WSJ)(For case: Site ID change, Location no change)
				// if nodeId is not existing for this siteId, then replace the siteId with
				// new siteId
				replaceSiteID(_gisconn, nodeId, _siteId);
				_log.info("GlideMapMatching: SiteId Replaced For NodeId: " + nodeId);

			}
		} else {
			writeToErrorLog(_opeconn, "GlideMapMatching: NodeId is does not Exist For SiteId: " + _siteId
					+ " and for Scats xcoord: " + xcd + " and ycoord: " + ycd);
			_log.error("GlideMapMatching: No NodeId, Written To MAPPING_ERROR_LOG ");
		}
		return nodeId;
	}

	/**
	 * Returns nodeId for corresponding Scats X&Y coordinates
	 * 
	 * @param xcd
	 * @param ycd
	 * @return
	 */
	public static int getNodeIDWithScatsXY(Connection _gisconn, double xcd, double ycd) {
		String sql = "select NODE_ID from GISDBO.GIS_INTERSECTION where X = ? and Y=?";
		PreparedStatement pst = null;
		ResultSet rs = null;
		int nodeId = 0;
		try {
			pst = _gisconn.prepareStatement(sql);
			pst.setDouble(1, xcd);
			pst.setDouble(2, ycd);

			rs = pst.executeQuery();
			if (rs.next()) {
				nodeId = rs.getInt("NODE_ID");
			} else {
				nodeId = 0;
			}
		} catch (Exception e) {
			_log.error(e);
		} finally {
			DB_Connection.close(pst);
			DB_Connection.close(rs);
		}
		return nodeId;
	}

	/**
	 * Replace the Existing NodeId with New NodeId obtained from Scats X&Y
	 * coordinates
	 * 
	 * @param nid
	 * @param sid
	 */
	public static void replaceNodeID(Connection _gisconn, int nid, short sid) {

		Statement stmt = null;
		String query = "";
		try {
			stmt = _gisconn.createStatement();
			query = "update GISDBO.GIS_GLIDE_SITE set " + "NODE_ID = '" + nid + "' where SITE_ID = '" + sid + "'";
			stmt.executeUpdate(query);
		} catch (Exception e) {
			_log.error(e);
		} finally {
			DB_Connection.close(stmt);
		}
	}

	/**
	 * (2006-11-01. WSJ) version 6.5 Replace the Existing SiteId with New SiteId
	 * 
	 * @param nid
	 * @param sid
	 */
	public static void replaceSiteID(Connection _gisconn, int nid, short sid) {

		Statement stmt = null;
		String query = "";
		try {
			stmt = _gisconn.createStatement();
			query = "update GISDBO.GIS_GLIDE_SITE set " + "SITE_ID = '" + sid + "' where NODE_ID = '" + nid + "'";
			stmt.executeUpdate(query);
		} catch (Exception e) {
			_log.error(e);
		} finally {
			DB_Connection.close(stmt);
		}
	}

	/**
	 * Add new nodeId for corresponding siteId in to the table--will be added by GIS
	 * Adminsitrator
	 * 
	 * @param node
	 * @param site
	 */
	/*
	 * public static void addNodeIdSiteId(int node, short site) { PreparedStatement
	 * pstmt = null; String query =
	 * "insert into GISDBO.GIS_GLIDE_SITE values(?,?,?,?,?,?)"; try { pstmt =
	 * _gisconn.prepareStatement(query); int i = 1; pstmt.setInt(i++, 9999);
	 * pstmt.setInt(i++, node); pstmt.setInt(i++, site); pstmt.setInt(i++, 9999);
	 * pstmt.setString(i++, ""); pstmt.setString(i++, ""); pstmt.executeUpdate(); }
	 * catch (Exception e) { log.error(e); } finally {
	 * GlideDBConnector.close(pstmt); } }
	 */
	/**
	 * Updates GIS_GLIDE_SITE table with GIS_INTERSECTION X,Y Coordinates
	 * 
	 * @param siteId
	 * @param intX
	 * @param intY
	 */
	public static void updateGlideSiteWithIntXY(Connection _gisconn, short siteId, double intX, double intY) {

		PreparedStatement pstmt = null;
		try {
			pstmt = _gisconn.prepareStatement(_updateGisGlideSite);
			pstmt.setDouble(1, intX);
			pstmt.setDouble(2, intY);
			pstmt.setShort(3, siteId);
			pstmt.executeUpdate();
			_log.info("GlideMapMatching: Updated GISDBO.GIS_GLIDE_SITE with X: " + intX + " and Y: " + intY);
		} catch (Exception e) {
			_log.error("GlideMapMatching.updateGlideSiteWithIntXY():", e);
		} finally {
			DB_Connection.close(pstmt);
		}

	}

	/**
	 * If NodeId does not exist for siteId and Scats X&Y, write in to the table
	 * 
	 * @param str
	 */
	public static void writeToErrorLog(Connection _opeconn, String str) {

		java.util.Date currentTime = new java.util.Date();
		PreparedStatement pstmt = null;
		String error_query = "insert into DBO.MAPPING_ERROR_LOG (ERR_MSG,DATE_TIME) VALUES (?,?)";
		try {
			pstmt = _opeconn.prepareStatement(error_query);
			int i = 1;
			pstmt.setString(i++, str);
			pstmt.setTimestamp(i++, new Timestamp(currentTime.getTime()));
			pstmt.executeUpdate();
		} catch (Exception ee) {
			_log.error(ee);
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	// End of NodeId Processing

	/**
	 * Starts Processing MapMatching once nodeId is found
	 * 
	 * @param siteId
	 * @param nodeId
	 */
	public static void processMapMatching(Connection _opeconn, Connection _gisconn, Connection _fbconn,
			Hashtable<Integer, SCATS.SiteLayoutStreetStructSeqHolder> _streetIndexNameTable,
			Hashtable<Integer, SCATS.SiteLayoutArmStructSeqHolder> _siteLayoutArmTable, short siteId, int nodeId) {

		try {
			processInComingLinkId(_gisconn, _nodeId);
		} catch (Exception e) {
			_log.error(e);
		}

		// get the street index and street name
		Hashtable<String, String> _streetTable = new Hashtable<String, String>();
		SCATS.SiteLayoutStreetStructSeqHolder streets = _streetIndexNameTable.get(new Integer(siteId));
		for (int i = 0; i < streets.value.length; i++) {
			_streetTable.put(String.valueOf(streets.value[i].index), streets.value[i].streetName);
		}

		// get Site layout arms
		SCATS.SiteLayoutArmStructSeqHolder arms = _siteLayoutArmTable.get(new Integer(siteId));

		for (int i = 0; i < arms.value.length; i++) {
			short armNo = arms.value[i].armNo;
			short angle = arms.value[i].angle;
			short streetIdx = arms.value[i].streetIdx;
			short offset = arms.value[i].offset;

			// ( proposed by SJ..14/01/04), 1.If for a site the arm does not exists
			// before, map the arm to link. 2. If for a site & arm, Angle is changed
			// map the arm to link (using SITE_ARM_CONFIG). This is to avoid over writing
			// of manual matching and redoing of map matching of those already exists
			String streetName = _streetTable.get(String.valueOf(streetIdx));

			if ((offset == 0)) {
				if (streetName == null) {
					_log.warn("GlideMapMatching: StreetName Null From SCATS For Site:" + _siteId + " Arm:" + armNo);
				} else {
					if (!GlideInterfaceBuffer.isSiteArmExists(siteId + "_" + armNo)
							|| GlideInterfaceBuffer.isAngleChanged(siteId + "_" + armNo, angle)) {
						_log.info("GlideMapMatching: MapMatching For ArmNo: " + armNo + " Site ID: " + siteId
								+ " Angle: " + angle + " StreetName: " + streetName);
						checkForMatch(_opeconn, _fbconn, armNo, streetName, angle, offset);
					} else {
						_log.info("GlideMapMatching: MapMatching Exists For ArmNo: " + armNo + " Site ID: " + siteId
								+ " and Angle: " + angle);
					}
				}
			}
		} // for

		// A separate process for offset>0?, we already have incoming
		// linkid and its road name,angle from gis_carriageway, it is needed only
		// if the offset from SCATS>length from GIS_CARRIAGWAY, It is very rare
		// (observation from scats picture)let this matching carry out manually,
		// any how keep an option if needed in future
		// process for offset>0, by this all arms with offset=0, might have matched

		for (int i = 0; i < arms.value.length; i++) {

			short armNo = arms.value[i].armNo;
			short angle = arms.value[i].angle;
			short streetIdx = arms.value[i].streetIdx;
			short offset = arms.value[i].offset;
			String street_name = _streetTable.get(String.valueOf(streetIdx));
			if ((offset > 0)) {
				if (street_name == null) {
					_log.warn("GlideMapMatching: StreetName Null From SCATS For Site:" + _siteId + " Arm:" + armNo);
				} else {
					if (!GlideInterfaceBuffer.isSiteArmExists(siteId + "_" + armNo)
							|| GlideInterfaceBuffer.isAngleChanged(siteId + "_" + armNo, angle)) {
						_log.info("GlideMapMatching: MapMatching For ArmNo: " + armNo + " Site ID: " + siteId
								+ " Angle: " + angle + " StreetName: " + street_name);
						checkForMatch(_opeconn, _fbconn, armNo, street_name, angle, offset);
					} else {
						_log.info("GlideMapMatching: MapMatching Exists For ArmNo: " + armNo + " Site ID: " + siteId
								+ " and Angle: " + angle);
					}
				}
			}
		} // for
	}

	/**
	 * process For IncomingLinkId
	 * 
	 * @param nodeId
	 */
	public static void processInComingLinkId(Connection _gisconn, int nodeId) {

		_matchingVector = new Vector<String>();
		String query1 = "SELECT LINK_ID,ROADNAME,TNODE from GISDBO.GIS_CARRIAGEWAY where FNODE=?";
		String query2 = "SELECT LINK_ID,ROADNAME,FNODE from GISDBO.GIS_CARRIAGEWAY where TNODE=?";
		// get Incoming LinkId for FNODE
		try {
			bufferInComingLinkId(_gisconn, nodeId, query1, "TNODE", 1);
		} catch (Exception e) {
			_log.error("processInComingLinkId: ", e);
		}
		// get Incoming LinkId for TNODE
		try {
			bufferInComingLinkId(_gisconn, nodeId, query2, "FNODE", 0);
		} catch (Exception e) {
			_log.error("processInComingLinkId: ", e);
		}
	}

	/**
	 * Gets Incoming Link Id based on FNODE & TNODE and updates buffer
	 * 
	 * @param nodeId
	 * @param query
	 * @param ftnode
	 * @param value
	 */
	public static void bufferInComingLinkId(Connection _gisconn, int nodeId, String query, String ftnode, int value) {

		int linkId = 0;
		String roadName = "";
		String parsedName = "";
		int node = 0;
		int angle = 0;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			pstmt = _gisconn.prepareStatement(query);
			pstmt.setInt(1, nodeId);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				linkId = rs.getInt("LINK_ID");
				// If LinkId is odd for FNODE, it is a incoming LinkId & If LinkId is
				// even for TNODE, it is a incoming LinkId
				if (linkId % 2 == value) {
					roadName = rs.getString("ROADNAME");
					// get parsed name
					parsedName = abbreviator.abbreviate(roadName);
					node = rs.getInt(ftnode);
					// get angle
					angle = getAngle(_gisconn, nodeId, node);

					String matching = parsedName + "_" + angle + "_" + linkId;
					_matchingVector.addElement(matching);
					_log.info("GlideMapMatching: IncomingLinkId:" + linkId + ", RoadName:" + roadName + "," + ftnode
							+ ": " + node + " For Node: " + nodeId);
				}
			}
		} catch (Exception e) {
			_log.error("bufferInComingLinkId: ", e);
		} finally {
			DB_Connection.close(pstmt);
		}
	}

	/**
	 * Gets Angle based on nodeId and F/T Node
	 * 
	 * @param nodeId
	 * @param node
	 * @return
	 */
	public static int getAngle(Connection _gisconn, int nodeId, int node) {

		Vector<String> nodeIdVect = null;
		Vector<String> nodeVect = null;

		nodeIdVect = getXY(_gisconn, nodeId);
		double x1 = Double.parseDouble(nodeIdVect.elementAt(0));
		double y1 = Double.parseDouble(nodeIdVect.elementAt(1));

		nodeVect = getXY(_gisconn, node);
		double x2 = Double.parseDouble(nodeVect.elementAt(0));
		double y2 = Double.parseDouble(nodeVect.elementAt(1));

		double digit = (Math.abs(y1 - y2)) / (Math.abs(x1 - x2));
		double angleValue = Math.atan(digit);
		double angle = Math.toDegrees(angleValue);

		if (x1 > x2) {
			// angle range is 0to90 or 270to360, For 270to360;
			if (y1 > y2) {
				// angle is 270to360
				angle = 360 - angle;
			}
		} else {
			// angle range is 90to270
			if (y1 > y2) {
				// angle is 180to270
				angle = 180 + angle;
			} else {
				// angle is between 90to180
				angle = 180 - angle;
			}
		}
		return (int) angle;
	}

	/**
	 * Returns XY for a givent NodeId
	 * 
	 * @param nodeId
	 * @return
	 */
	public static Vector<String> getXY(Connection _gisconn, int nodeId) {

		Vector<String> tempVect = new Vector<String>();
		Statement stmt = null;
		ResultSet rs = null;
		String query = "select X,Y from GISDBO.GIS_INTERSECTION where NODE_ID=" + nodeId;
		try {
			stmt = _gisconn.createStatement();
			rs = stmt.executeQuery(query);
			if (rs.next()) {
				double x = rs.getDouble("X");
				double y = rs.getDouble("Y");
				tempVect.addElement(String.valueOf(x));
				tempVect.addElement(String.valueOf(y));
			}
		} catch (Exception e) {
			_log.error("GlideMapMatching.getXY(): ", e);
		} finally {
			DB_Connection.close(stmt);
		}

		return tempVect;
	}

	/**
	 * Checks For Matching, calls for saving in to database if street name and angle
	 * is matched
	 *
	 * Yang xiaobo modified 01/05/2006
	 *
	 * @param armNo
	 * @param stName
	 * @param angle
	 * @param offset
	 */
	public static void checkForMatch(Connection _opeconn, Connection _fbconn, short armNo, String stName, short angle,
			short offset) {
		// loop through all for matching string,the linkId which is matched already,
		// should be removed for next arm matching
		boolean matched = false;
		int record = 0;

		/// yang xiaobo/////////////////////
		stName = abbreviator.abbreviate(stName);
		//////////////////////////////////////////////////////

		for (int i = 0; i < _matchingVector.size(); i++) {
			String match = _matchingVector.elementAt(i);
			StringTokenizer str = new StringTokenizer(match, "_");
			String street = str.nextToken();
			if (stName != null) {
				// compare the road name and street name
				if ((stName.trim()).equalsIgnoreCase(street)) {
					// need to check for angle
					int dataBaseAngle = Integer.parseInt(str.nextToken());
					// calculate difference in angle between database and scats
					double angleDiff = Math.abs(dataBaseAngle - angle);
					// allow for 20 degress descripency (by SJ)
					if (angleDiff <= 20 || angleDiff >= 340) {
						int linkId = Integer.parseInt(str.nextToken());
						_log.info("GlideMapMatching: Perfect Match, Scats StreetName:" + stName + ",GISDB StreetName:"
								+ street + ", Scats Angle:" + angle + ",GISDB Angle:" + dataBaseAngle + " For Arm:"
								+ armNo);
						saveToGlideArmLink(_opeconn, _fbconn, _siteId, armNo, linkId);
						record = i;
						matched = true;
						// already matched no need to go to another loop
						break;
					} else {
						_log.info("GlideMapMatching: StreetName Match, Street Name From Scats: " + stName
								+ ",Paresd StreetName From GISDB: " + street + " For Arm:" + armNo);
						_log.warn("GlideMapMatching: Angle Does Not Match, Angle From Scats: " + angle
								+ ",Angle From GISDB: " + dataBaseAngle + " For Arm:" + armNo);
					}
				} else {
					_log.warn("GlideMapMatching: Street Name Does not Match, StreetName From Scats: " + stName
							+ ",Paresd StreetName From GISDB: " + street);
				}
			}
		} // for
			// if matched remove that link_id from the vector
		if (matched) {
			_matchingVector.removeElementAt(record);
		} else {
			_log.warn("GlideMapMatching: No Matching For SiteId: " + _siteId + " StreetName: " + stName + " Angle:"
					+ angle + " and Arm:" + armNo);
		}
	}

	public static void saveToGlideArmLink(Connection _opeconn, Connection _fbconn, short site_id, short arm_no,
			int link_id) {
		// save both in platform and fallback database
		try {
			saveToGlideArmLink(site_id, arm_no, link_id, _opeconn);
		} catch (Exception e) {
			_log.error(e);
		}
//		try {
//			saveToGlideArmLink(site_id, arm_no, link_id, _fbconn);
//		}
//		catch (Exception e) {
//			_log.error(e);
//		}
	}

	/**
	 * Save MapMatching Result in to Database
	 * 
	 * @param site_id
	 * @param arm_no
	 * @param link_id
	 * @param conn
	 */
	public static void saveToGlideArmLink(short site_id, short arm_no, int link_id, Connection conn) {
		String insert = "insert into DBO.GLIDE_ARM_LINK (SITE_ID,ARM_ID,UPDATE_DATE," + "LINK_ID) VALUES (?,?,?,?)";
		String update = "update DBO.GLIDE_ARM_LINK set LINK_ID = ?,UPDATE_DATE = ? where SITE_ID=? AND ARM_ID=?";
		// "update DBO.GLIDE_ARM_LINK set SITE_ID = ?, ARM_ID = ?, UPDATE_DATE = ? where
		// LINK_ID=?";

		PreparedStatement pstmt = null;
		PreparedStatement pstmt1 = null;
		int result = 0;
		String str = "Updated";
		try {
			pstmt = conn.prepareStatement(update);
			pstmt1 = conn.prepareStatement(insert);
			pstmt.setInt(1, link_id);
			pstmt.setDate(2, new java.sql.Date(System.currentTimeMillis()));
			pstmt.setShort(3, site_id);
			pstmt.setShort(4, arm_no);
			result = pstmt.executeUpdate();
			if (result < 1) {
				pstmt1.setShort(1, site_id);
				pstmt1.setShort(2, arm_no);
				pstmt1.setDate(3, new java.sql.Date(System.currentTimeMillis()));
				pstmt1.setInt(4, link_id);
				pstmt1.executeUpdate();
				str = "Inserted";
			}
			_log.info("GlideMapMatching: " + str + " DBO.GLIDE_ARM_LINK with SiteId: " + site_id + ", ArmId: " + arm_no
					+ ", LinkId: " + link_id);
		} catch (Exception ee) {
			_log.error("GlideMapMatching: Could not Save GlideArmLinkDetails", ee);
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(pstmt1);
		}
	}

	/**
	 * Updates ManualMapMatching Result in to database
	 */
	public static void updateMMMResult(short siteId, short armId, int linkId) throws SQLException {
		// open and close connections for each result update
		Connection _opeconn = null;
//		Connection _fbconn = null;
		try {
			_opeconn = DB_Connection.getOperationConnection(false);
//			_fbconn = DB_Connection.getFallbackConnection(false);

			saveToGlideArmLink(_opeconn, null, siteId, armId, linkId);
			DB_Connection.commit(_opeconn);
//			DB_Connection.commit(_fbconn);
		} finally {
			DB_Connection.close(_opeconn);
//			DB_Connection.close(_fbconn);

		}

	}

}
