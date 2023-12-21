package itransport.oim.intf.kpe.GeoInfo;

/** GeoInfo.java
 ** v1.0 Created  on 2003_12_16, 4:26
 ** v1.1 Modified on 2004_02_24, 11:00 // findLong cannot be used in subroutine!!!
 **
 ** To provide geo-infomation for IR
 ** input parameters:
 **       ROAD_NAME, LOC_DETAIL, DIR,
 **       UP_POINT,
 **       DN_POINT,
 **       CONGT_STATUS, //if = 1, there is a congestion
 **       Q_END_POINT,
 ** Output parameters:
 **       UP_LINK_ID, DIST_TO_LINK_UPNODE,
 **	  START_X_COOR, START_Y_COOR,
 **       DN_LINK_ID,
 **       END_X_COOR, END_Y_COOR,
 **       Q_END_X_COOR,
 **       Q_END_Y_COOR,
 **       ZONE_ID
 ** v1.2 Modified on 2004_03_10, 15:00 // to provide zone id info for IR
 ** v1.2 Modified on 2004_03_16, 11:00 // to convert tunnel IR XY @ open eway
 **
 *
 *  v1.3 Modified by Yang Xiaobo march 2006
 *   the differdence between a computed or measured GIS KM value and a true
 *   or theorerically correct KM value can be +- 10 meter
 *
 *  v1.4 Modified by Zhang li / Yang xiaobo   28/09/2008
 *  modify for Link direction is different from traffic direction
 *
 */

/**
 ** @author  Xu Yongwei
 ** @1.2
 */

import itransport.IR_Main;

import java.util.ArrayList;

import org.apache.log4j.Logger;

import com.esri.sde.sdk.client.SDEPoint;
import com.esri.sde.sdk.client.SeColumnDefinition;
import com.esri.sde.sdk.client.SeConnection;
import com.esri.sde.sdk.client.SeException;
import com.esri.sde.sdk.client.SeFilter;
import com.esri.sde.sdk.client.SeLayer;
import com.esri.sde.sdk.client.SeQuery;
import com.esri.sde.sdk.client.SeRow;
import com.esri.sde.sdk.client.SeShape;
import com.esri.sde.sdk.client.SeShapeFilter;
import com.esri.sde.sdk.client.SeSqlConstruct;
import com.esri.sde.sdk.client.SeTable;

public class GeoInfo {

	private final static Logger log = Logger.getLogger(GeoInfo.class);

	private SeConnection arcSDEConn = null;

	private SeLayer ewayLyr = null;
	private SeLayer linkLyr = null;
	private SeLayer zoneLyr = null;

	private SeQuery mainQuery = null;
	private SeQuery spatialQuery = null;

	private final String ipAddr;
	private final int serviceNo;
	private final String geoUserID;
	private final String geoPasswd;

	public GeoInfo(String ipAddr, int serviceNo, String geoUserID,
			String geoPasswd) {

		this.ipAddr = ipAddr;
		this.serviceNo = serviceNo;
		this.geoUserID = geoUserID;
		this.geoPasswd = geoPasswd;
	}

	public void calculateGeoInfo(IR_Main irMain) {
		try {
			connect();

			// GetInformation for DN_POINT
			log.info("IR start point ...");

			calculateGeoInfo(irMain, irMain.ROAD_NAME, irMain.LOC_DETAIL,
					irMain.DN_POINT,
					Integer.parseInt(Byte.toString(irMain.DIR)), 1);
			// GetInformation for UP_POINT
			if (irMain.UP_POINT != irMain.DN_POINT) {
				log.info("IR end point ... (" + irMain.UP_POINT + ","
						+ irMain.DN_POINT);
				calculateGeoInfo(irMain, irMain.ROAD_NAME, irMain.LOC_DETAIL,
						irMain.UP_POINT,
						Integer.parseInt(Byte.toString(irMain.DIR)), 2);
			} else {
				irMain.DN_LINK_ID = irMain.UP_LINK_ID; /* ver 6.0 */
				irMain.END_X_COOR = irMain.START_X_COOR;
				irMain.END_Y_COOR = irMain.START_X_COOR;
			}
			// GetInformation for Q_END_POINT
			if (Integer.parseInt(Byte.toString(irMain.CONGT_STATUS)) == 1) {
				log.info("IR Q end point ...");

				if (irMain.congEndLocation.length() > 0) {
					// fix KPE/MCE canning message problem - 20181025-start
					// refer to email: RE: Canning Message (Vehicle breakdown on
					// MCE (towards ECP) at ECP (Changi) Exit with congestion
					// till Dairy Farm Rd Exit)
					if ("KPE_EXI".equalsIgnoreCase(irMain.congEndLocation)
							|| "KPE_ENT"
									.equalsIgnoreCase(irMain.congEndLocation)
							|| "KPE_MAIN"
									.equalsIgnoreCase(irMain.congEndLocation)) {
						calculateGeoInfo(irMain, "KPE", irMain.LOC_DETAIL,
								irMain.Q_END_POINT,
								Integer.parseInt(Byte.toString(irMain.DIR)), 3);
					} else if ("MCE_EXI"
							.equalsIgnoreCase(irMain.congEndLocation)
							|| "MCE_ENT"
									.equalsIgnoreCase(irMain.congEndLocation)
							|| "MCE_MAIN"
									.equalsIgnoreCase(irMain.congEndLocation)) {
						calculateGeoInfo(irMain, "MCE", irMain.LOC_DETAIL,
								irMain.Q_END_POINT,
								Integer.parseInt(Byte.toString(irMain.DIR)), 3);
					} else {
						calculateGeoInfo(irMain, irMain.congEndLocation,
								irMain.LOC_DETAIL, irMain.Q_END_POINT,
								Integer.parseInt(Byte.toString(irMain.DIR)), 3);
					}
					// fix KPE/MCE canning message problem - 20181025-end
				} else {
					calculateGeoInfo(irMain, irMain.ROAD_NAME,
							irMain.LOC_DETAIL, irMain.Q_END_POINT,
							Integer.parseInt(Byte.toString(irMain.DIR)), 3);
				}
			} else {
				irMain.Q_END_X_COOR = 0.0;
				irMain.Q_END_Y_COOR = 0.0;
			}
		} catch (Throwable e) {
			log.error("GEOInfo Exception:", e);
		} finally {
			closeQuery(mainQuery);
			closeQuery(spatialQuery);
			disconnect();
		}
	}

	private void connect() {
		try {
			/* Connect to ArcSDE server */
			log.info("Connecting to Server " + this.ipAddr);
			arcSDEConn = new SeConnection(this.ipAddr, this.serviceNo, "none",
					this.geoUserID, this.geoPasswd);
			arcSDEConn.setConcurrency(SeConnection.SE_UNPROTECTED_POLICY);
			log.info("Connection is establised.");
		} catch (com.esri.sde.sdk.client.SeException see) {
			log.error("GEOInfo Exception: " + see.getSeError().getErrDesc());
			log.error(see.getSeError().getSdeError() + "-"
					+ see.getSeError().getSdeErrMsg());
			log.error(see.getSeError().getExtError() + "-"
					+ see.getSeError().getExtErrMsg());
			disconnect();
		}
	}

	private void closeQuery(SeQuery q) {
		try {
			if (q != null) {
				q.close();
			}
		} catch (SeException see) {
			log.error("GEOInfo Exception: " + see.getSeError().getErrDesc());
			log.error(see.getSeError().getSdeError() + "-"
					+ see.getSeError().getSdeErrMsg());
			log.error(see.getSeError().getExtError() + "-"
					+ see.getSeError().getExtErrMsg());
		}
	}

	private void disconnect() {
		try {
			if (arcSDEConn != null) {
				arcSDEConn.close();
				log.info("Connection Closed.");
			}
		} catch (com.esri.sde.sdk.client.SeException see) {
			log.error("GEOInfo Exception: " + see.getSeError().getErrDesc());
			log.error(see.getSeError().getSdeError() + "-"
					+ see.getSeError().getSdeErrMsg());
			log.error(see.getSeError().getExtError() + "-"
					+ see.getSeError().getExtErrMsg());
		}
	}

	private void execNewMainQuery(String lyrtblName, String whereClause) {
		closeQuery(mainQuery);
		try {
			SeSqlConstruct sqlConstruct = new SeSqlConstruct(lyrtblName,
					whereClause);

			SeTable table1 = new SeTable(arcSDEConn, lyrtblName);
			SeColumnDefinition[] tableDef = table1.describe();
			String[] cols = new String[tableDef.length];
			for (int i = 0; i < cols.length; i++) {
				cols[i] = tableDef[i].getName();
			}

			mainQuery = new SeQuery(arcSDEConn, cols, sqlConstruct);
			mainQuery.prepareQuery();
			mainQuery.execute();

		} catch (com.esri.sde.sdk.client.SeException see) {
			log.error("GEOInfo Exception: " + see.getSeError().getErrDesc());
			log.error(see.getSeError().getSdeError() + "-"
					+ see.getSeError().getSdeErrMsg());
			log.error(see.getSeError().getExtError() + "-"
					+ see.getSeError().getExtErrMsg());
			mainQuery = null;
		}
	}

	private void execNewSpatialQuery(SeLayer lyr, SeShape priShape, int method,
			String lyrtblName) {

		closeQuery(spatialQuery);
		try {
			String spatialCol = lyr.getSpatialColumn();
			SeShapeFilter filter = null;

			filter = new SeShapeFilter(lyrtblName, spatialCol, priShape, method);
			SeShapeFilter[] filters = new SeShapeFilter[1];
			filters[0] = filter;

			SeTable table1 = new SeTable(arcSDEConn, lyrtblName);
			SeColumnDefinition[] tableDef = table1.describe();
			String[] cols = new String[tableDef.length];
			for (int i = 0; i < cols.length; i++) {
				cols[i] = tableDef[i].getName();
			}
			SeSqlConstruct sqlConstruct = new SeSqlConstruct(lyrtblName);
			spatialQuery = new SeQuery(arcSDEConn, cols, sqlConstruct);
			spatialQuery.prepareQuery();
			spatialQuery.setSpatialConstraints(SeQuery.SE_OPTIMIZE, false,
					filters);
			spatialQuery.execute();
			log.info("query =" + spatialQuery.toString());

		} catch (com.esri.sde.sdk.client.SeException see) {
			log.error("GEOInfo Exception: " + see.getSeError().getErrDesc());
			log.error(see.getSeError().getSdeError() + "-"
					+ see.getSeError().getSdeErrMsg());
			log.error(see.getSeError().getExtError() + "-"
					+ see.getSeError().getExtErrMsg());
			spatialQuery = null;
		}
	}

	private double distValue(double x1, double y1, double x2, double y2) {
		double dist;
		dist = java.lang.Math.sqrt((x1 - x2) * (x1 - x2) + (y1 - y2)
				* (y1 - y2));
		return dist;
	}

	// fix KPE/MCE Coord calculation problem for end point & Q end point -
	// 20181025-start
	private String getWhereClause(int pntType, String locDetail,
			String roadName, String congEndLocation) {
		String whereClause;
		if (pntType == 1
				|| pntType == 2
				|| (!"KPE_MAIN".equalsIgnoreCase(congEndLocation) && !"MCE_MAIN"
						.equalsIgnoreCase(congEndLocation))) {
			if (locDetail.length() == 0)
				whereClause = "ROADNAME = '" + roadName
						+ "' AND (LOC_DETAIL =' ' Or LOC_DETAIL IS NULL)";
			else
				whereClause = "ROADNAME = '" + roadName
						+ "' AND LOC_DETAIL = '" + locDetail + "'";
		} else {
			// whereClause = "ROADNAME = '" + roadName +
			// "' AND ROADCODE ='main'";
			whereClause = "ROADNAME = '" + roadName + "' AND CAT IS NULL"; // pntType
																			// ==
																			// 3
																			// (Q
																			// End
																			// point)
																			// and
																			// congEndLocation
																			// =
																			// KPE_MAIN
																			// /
																			// MCE_MAIN
		}
		return whereClause;
	}

	// fix KPE/MCE Coord calculation problem for end point & Q end point -
	// 20181025-end

	private void updateXYCoor(IR_Main irMain, int pntType, double[][][] pntCoor) {
		switch (pntType) {
		case 1:
			irMain.START_X_COOR = pntCoor[0][0][0];
			irMain.START_Y_COOR = pntCoor[0][0][1];
			break;
		case 2:
			irMain.END_X_COOR = pntCoor[0][0][0];
			irMain.END_Y_COOR = pntCoor[0][0][1];
			break;
		case 3:
			irMain.Q_END_X_COOR = pntCoor[0][0][0];
			irMain.Q_END_Y_COOR = pntCoor[0][0][1];
			break;
		}
	}

	private void updateLinkID(IR_Main irMain, int pntType, int linkID) {
		switch (pntType) {
		case 1:
			irMain.UP_LINK_ID = linkID;
			break;
		case 2:
			irMain.DN_LINK_ID = linkID;
			break;
		}
	}

	private void updateDistToUpLink(IR_Main irMain, int pntType, double dist) {
		if (pntType == 1)
			irMain.DIST_TO_LINK_UPNODE = (float) dist;
	}

	private SDEPoint[] getPoints(SeShape lineShape) {
		try {
			@SuppressWarnings("rawtypes")
			ArrayList list = lineShape.getAllPoints(SeShape.TURN_LEFT, false);
			return (SDEPoint[]) list.get(0);
		} catch (SeException see) {
			log.error("GEOInfo Exception: " + see.getSeError().getErrDesc());
			log.error(see.getSeError().getSdeError() + "-"
					+ see.getSeError().getSdeErrMsg());
			log.error(see.getSeError().getExtError() + "-"
					+ see.getSeError().getExtErrMsg());
			return null;
		}
	}

	private void calculateGeoInfo(IR_Main irMain, String roadName,
			String locDetail, double kilometer, int direction, int pntType) {
		try {
			log.info("calculateGeoInfo(" + roadName + "," + locDetail + ","
					+ kilometer + "," + direction + "," + pntType + ")");

			// log.info("--> Retrieving expressway layer/carriageway layer...");
			ewayLyr = new SeLayer(arcSDEConn, "GISDBO.GIS_EXPRESSWAY", "SHAPE");
			linkLyr = new SeLayer(arcSDEConn, "GISDBO.GIS_CARRIAGEWAY", "SHAPE");
			zoneLyr = new SeLayer(arcSDEConn, "GISDBO.GIS_ZONE_BOUNDARY",
					"SHAPE");

			// There are multiple expressway features for main carriageway
			// for IR start point, wil get its info from

			// Added to convert tunnel IR xy @ open eway on 16/Mar/2004
			if (roadName.equalsIgnoreCase("TUN"))
				roadName = "CTE";
			// fix KPE/MCE Coord calculation problem for end point & Q end point
			// - 20181025-start
			
			log.info("Table = " + "GISDBO." + ewayLyr.getName());
			log.info("Where clause = "
					+ getWhereClause(pntType, locDetail, roadName,
							irMain.congEndLocation));
			execNewMainQuery(
					"GISDBO." + ewayLyr.getName(),
					getWhereClause(pntType, locDetail, roadName,
							irMain.congEndLocation));
			// fix KPE/MCE Coord calculation problem for end point & Q end point
			// - 20181025-end

			SeRow row = null;
			SeColumnDefinition colDef = new SeColumnDefinition();
			row = mainQuery.fetch();
			if (row == null) {
				log.info("--> No Row Selected");
				return;
			}

			SeShape spVal;
			SeShape[] pnts;
			SeShape[] lines;
			double[][][] pntCoor;
			SeShape linkShapes = new SeShape();
			Integer linkIDs = new Integer(0);
			SeShape[] endPnt;

			SDEPoint[] shpPoints;

			int linkID = 0;
			boolean selected = false;

			SeRow spatialRow = null;

			// For each selected expressway feature, check
			while (row != null) {
				for (int i = 0; i < row.getNumColumns(); i++) {
					colDef = row.getColumnDef(i);
					int type = colDef.getType();
					if (type == SeColumnDefinition.TYPE_SHAPE)
						if (row.getIndicator((short) i) != SeRow.SE_IS_NULL_VALUE) {
							spVal = row.getShape(i);
							spVal.setCoordRef(ewayLyr.getCoordRef());
							shpPoints = getPoints(spVal);

							// ??? inputed km is on vertex of eway
							// locate IR start pnt / end pnt / Q end pnt
							try {

								pnts = spVal.findAlong(kilometer * 1000.0);

								if (pnts != null)
									log.info("pnts is:" + pnts.toString());
								else
									log.info("pnts is null, try again, kilometer is:"
											+ kilometer);

								// //////////////////////// Yang Xiaobo march
								// 2006 ///////////////
								double orginalKilometer = kilometer;
								int iKM;
								if (pnts == null) {
									iKM = 1;
									while (pnts == null && iKM <= 10) {
										// log.info("KM Minus" + kilometer);
										kilometer = (kilometer - 0.001);
										pnts = spVal
												.findAlong(kilometer * 1000.0);
										iKM++;
									}
								}

								if (pnts == null) {
									iKM = 1;
									kilometer = orginalKilometer;
									while (pnts == null && iKM <= 10) {
										// log.info("KM Plus" + kilometer);
										kilometer = (kilometer + 0.001);
										pnts = spVal
												.findAlong(kilometer * 1000.0);
										iKM++;
									}
								}
								// //////////////////////////////////////////////
								if (pnts != null)
									log.info("pnts is:" + pnts.toString()
											+ " kilometer is:" + kilometer);
								else
									log.info("pnts is null ! "
											+ " kilometer is:" + kilometer);

								pntCoor = pnts[0].getAllCoords();
								log.info("--> Located Point @ "
										+ pntCoor[0][0][0] + ", "
										+ pntCoor[0][0][1]);
								updateXYCoor(irMain, pntType, pntCoor);
								// Get Zone Info for Start Pnt
								if (pntType == 1) {
									if (roadName.equalsIgnoreCase("TUN"))
										irMain.ZONE_ID = 0; // for TUN IR, the
															// default zone id
															// is 0
									else {
										irMain.ZONE_ID = -1;
										pnts[0].setCoordRef(zoneLyr
												.getCoordRef());
										execNewSpatialQuery(zoneLyr, pnts[0],
												SeFilter.METHOD_PC, "GISDBO."
														+ zoneLyr.getName());
										spatialRow = spatialQuery.fetch();

										if (spatialRow == null)
											log.info("Get Zone Info for Start Pnt, spatialQuery is null !");

										while (spatialRow != null) {
											colDef = new SeColumnDefinition();
											Short zoneID = new Short("-1");
											for (int j = 0; j < spatialRow
													.getNumColumns(); j++) {
												colDef = spatialRow
														.getColumnDef(j);
												if (colDef.getName().equals(
														"ZONE_ID")) {
													zoneID = spatialRow
															.getShort(j); // Selected
																			// Zone
																			// ID
													irMain.ZONE_ID = zoneID
															.byteValue();
													if (irMain.ZONE_ID == 10) // Filter
																				// out
																				// KPE
																				// zone
																				// id
																				// at
																				// the
																				// Phase
																				// I
														irMain.ZONE_ID = -1;
													break;
												}
											}
											if (irMain.ZONE_ID > -1)
												break;
											spatialRow = spatialQuery.fetch();
										}
										spatialQuery.close();
									}
								}
								pnts[0].setCoordRef(ewayLyr.getCoordRef());
							} catch (NullPointerException nullPntE) {
								log.error(
										"This expressway feature is not suitable, try another one!",
										nullPntE);
								break;
							}

							// Select link with located point
							log.info("--> Selecting linkID...");
							// get the line from expressway obj point, which km
							// is smaller than the one's, to the
							// requested point
							// construct line from located point to 500 meters
							// on traffic direction using expressway
							// feature
							double refLineLen = 500.0; // the maximum length of
														// carriageway link is
														// 200 meter, because
														// expressway is
														// calibrated by special
														// points, it is not syn
														// with
														// carriageway link, so
														// increase buffer for
														// refLineLen;
							double startPntM = shpPoints[0].getM();
							double endPntM = shpPoints[shpPoints.length - 1]
									.getM();

							log.info("start pnt m=" + startPntM + " end pnt m="
									+ endPntM);
							if (direction == 1) { // look for a smaller km
								if (startPntM < endPntM) { // start point km is
															// smaller
									if (startPntM < ((kilometer * 1000.0) - refLineLen)) // distance
																							// to
																							// start
																							// point
																							// is
																							// less
																							// than
																							// 500
																							// meters
										refLineLen = java.lang.Math
												.abs(startPntM - kilometer
														* 1000.0);
								} else {// end point km is smaller
									if (endPntM < ((kilometer * 1000.0) - refLineLen)) // distance
																						// to
																						// start
																						// point
																						// is
																						// less
																						// than
																						// 500
																						// meters
										refLineLen = java.lang.Math.abs(endPntM
												- kilometer * 1000.0);
								}
							} else { // look for a bigger km
								if (startPntM > endPntM) { // start point km is
															// bigger
									if (startPntM < ((kilometer * 1000.0) + refLineLen)) // distance
																							// to
																							// start
																							// point
																							// is
																							// less
																							// than
																							// 500
																							// meters
										refLineLen = java.lang.Math
												.abs(startPntM - kilometer
														* 1000.0);
								} else {// end point km is smaller
									if (endPntM < ((kilometer * 1000.0) + refLineLen)) // distance
																						// to
																						// start
																						// point
																						// is
																						// less
																						// than
																						// 500
																						// meters
										refLineLen = java.lang.Math.abs(endPntM
												- kilometer * 1000.0);
								}
							}
							log.info("start km=" + startPntM + " end km="
									+ endPntM);

							log.info("reflinelen = " + refLineLen);
							if (direction == 1)
								lines = spVal.findBetween(kilometer * 1000.0
										- refLineLen, kilometer * 1000.0);
							else
								lines = spVal.findBetween(kilometer * 1000.0
										+ refLineLen, kilometer * 1000.0);

							// get the links which intersect with the buffer of
							// located point

							SeShape pntBuffer = pnts[0].generateBuffer(1.0,
									10000);
							pntBuffer.setCoordRef(linkLyr.getCoordRef());

							// Get All the intersected carriageway link for the
							// calculated point
							String linkName = "GISDBO." + linkLyr.getName();
							//
							log.info("direction:" + direction + " linkLyr:"
									+ linkLyr + " pntBuffer:"
									+ pntBuffer.toString() + " linkName:"
									+ linkName);
							execNewSpatialQuery(linkLyr, pntBuffer,
									SeFilter.METHOD_LCROSS, linkName);

							if (spatialQuery == null)
								log.info("spatialQuery is null !");

							spatialRow = null;
							spatialRow = spatialQuery.fetch();
							colDef = new SeColumnDefinition();

							// ////////////////////////////////////////

							if (spatialRow == null) {
								log.info("spatialRow is null !");

								int iCtrl = 1;
								int iLen = 1;
								while (spatialRow == null && iCtrl <= 20) {
									iLen = iLen + 1;
									log.info("adjust function parameter: pnts[0].generateBuffer("
											+ iLen + "), 10000)");

									// ////////////////////////////
									pntBuffer = pnts[0].generateBuffer(iLen,
											10000);
									pntBuffer
											.setCoordRef(linkLyr.getCoordRef());

									// Get All the intersected carriageway link
									// for the calculated point
									linkName = "GISDBO." + linkLyr.getName();
									execNewSpatialQuery(linkLyr, pntBuffer,
											SeFilter.METHOD_LCROSS, linkName);

									if (spatialQuery == null)
										log.info("spatialQuery is null !");

									spatialRow = null;
									spatialRow = spatialQuery.fetch();
									colDef = new SeColumnDefinition();
									// /////////////////////////////////////////////////////////////////

									iCtrl++;
								}

							}

							// Check each fetched link, if its from point is on
							// the constructed line, it is the one
							while (spatialRow != null) {
								for (int j = 0; j < spatialRow.getNumColumns(); j++) {
									colDef = spatialRow.getColumnDef(j);
									if (colDef.getName().equals("LINK_ID")) {
										linkIDs = spatialRow.getInteger(j); // Selected
																			// Link
																			// ID
										break;
									}
								}
								for (int j = 0; j < spatialRow.getNumColumns(); j++) {
									colDef = spatialRow.getColumnDef(j);
									type = colDef.getType();
									if (type == SeColumnDefinition.TYPE_SHAPE) {
										if (spatialRow.getIndicator((short) j) != SeRow.SE_IS_NULL_VALUE)
											linkShapes = spatialRow.getShape(j);
										break;
									}
								}
								// endPnt = linkShapes.findAlong(0.0);

								// 28/09/2008 modify for Link direction is
								// different from traffic direction

								log.info("linkIDs:" + linkIDs.toString());

								if (linkIDs.intValue() % 4 == 1) {
									// Link direction is reverse traffic
									// direction
									log.info("Link direction is reverse traffic direction");
									endPnt = linkShapes.findAlong(linkShapes
											.getLength());

									int iControl = 1;
									double iLength = linkShapes.getLength();
									while (endPnt == null && iControl <= 10) {
										log.info("linkShapes.getLength()"
												+ iLength);
										iLength = iLength - 0.001;
										endPnt = spVal.findAlong(linkShapes
												.getLength() - 0.001);
										iControl++;
									}
								} else {
									// Link direction is same with traffic
									// direction
									endPnt = linkShapes.findAlong(0.0);
								}

								// ----------
								if (endPnt != null)
									endPnt[0]
											.setCoordRef(ewayLyr.getCoordRef());
								else {
									log.info("endPnt is null !");
								}

								linkID = 0;

								if (lines == null)
									log.info("lines is null");

								ArrayList<Double> linkResult = isContaining(
										lines[0], endPnt[0]);
								if (linkResult.size() > 0) {
									linkID = linkIDs.intValue();
									log.info("--> " + linkID + " is selected.");
									updateLinkID(irMain, pntType, linkID);
									updateDistToUpLink(irMain, pntType,
											java.lang.Math.abs((linkResult
													.get(0)).doubleValue()
													- kilometer * 1000.0));

									break;
								} // end of selected linkID

								spatialRow = spatialQuery.fetch();
							}
							spatialQuery.close();
							if (linkID == 0)
								break;
							selected = true;
							break;
						} // end of if
				} // end of first for
				if (selected)
					break;
				row = mainQuery.fetch();
			} // end of first while
			mainQuery.close();
		} catch (com.esri.sde.sdk.client.SeException see) {
			log.error("GEOInfo Exception: " + see.getSeError().getErrDesc());
			log.error(see.getSeError().getSdeError() + "-"
					+ see.getSeError().getSdeErrMsg());
			log.error(see.getSeError().getExtError() + "-"
					+ see.getSeError().getExtErrMsg());
		} catch (Exception eee) {
			log.error("GEOInfo Exception calculateGeoInfo():", eee);
		}

	}

	private ArrayList<Double> isContaining(SeShape lineIn, SeShape pntIn) {
		ArrayList<Double> resultList = new ArrayList<Double>();
		try {
			SDEPoint[] shpPoints = getPoints(lineIn);
			double[][][] pntPntCoords = pntIn.getAllCoords();
			for (int i = 0; i < shpPoints.length; i++) {
				//
				// if (distValue(pntPntCoords[0][0][0], pntPntCoords[0][0][1],
				// shpPoints[i].getX(), shpPoints[i].getY())
				// < 0.01)
				if (distValue(pntPntCoords[0][0][0], pntPntCoords[0][0][1],
						shpPoints[i].getX(), shpPoints[i].getY()) < 0.01) {
					log.info("GEOInfo isContaining(): done");
					resultList.add(new Double(shpPoints[i].getM()));
					pntPntCoords = null;
					return resultList;
				}
			}
			return resultList;
		} catch (com.esri.sde.sdk.client.SeException see) {
			log.error("GEOInfo Exception: " + see.getSeError().getErrDesc());
			log.error(see.getSeError().getSdeError() + "-"
					+ see.getSeError().getSdeErrMsg());
			log.error(see.getSeError().getExtError() + "-"
					+ see.getSeError().getExtErrMsg());
			return resultList;
		}
	}

}
