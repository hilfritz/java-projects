package itransport.tem.utils;

// TODO: need esri GIS functions
/*import com.esri.sde.sdk.client.SDEPoint;
 import com.esri.sde.sdk.client.SeColumnDefinition;
 import com.esri.sde.sdk.client.SeException;
 import com.esri.sde.sdk.client.SeLayer;
 import com.esri.sde.sdk.client.SeQuery;
 import com.esri.sde.sdk.client.SeRow;
 import com.esri.sde.sdk.client.SeShape;*/
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class GeoLaneInfo {
	private static final Log LOG = LogFactory.getLog(GeoLaneInfo.class);

	// TODO: need esri GIS functions
	// private SeLayer ewayLyr = null;
	// private SeLayer linkLyr = null;
	private final String roadName;
	private final String locDetail;
	private final int dir;
	private final double kmValue;
	private final int laneNum = 1;
	private final double startKM = 0.0D;
	private final double endKM = 0.0D;

	private final double kmDelta = 10.0D;
	private final GeoDBConnStructure geoDBConn;

	public GeoLaneInfo(final String roadName, final String locDetail, final int dir, final double kmValue,
			final GeoDBConnStructure geoDBConn) {
		this.roadName = roadName;
		this.locDetail = locDetail;
		this.dir = dir;
		this.kmValue = (kmValue * 1000.0D);
		this.geoDBConn = geoDBConn;
		LOG.trace(new StringBuffer("LocInfo: rd=").append(roadName).append(" locdet=").append(locDetail)
				.append(" dir=").append(dir).append(" km=").append(kmValue));
	}

	// ERROR //
	// TODO: need esri GIS functions
	/*
	 * private SeQuery getQuery(String lyrtblName, String whereClause) { return null; // Byte code: // 0: aconst_null //
	 * 1: astore_3 // 2: new 32 com/esri/sde/sdk/client/SeSqlConstruct // 5: dup // 6: aload_1 // 7: aload_2 // 8:
	 * invokespecial 33 com/esri/sde/sdk/client/SeSqlConstruct:<init> (Ljava/lang/String;Ljava/lang/String;)V // 11:
	 * astore 4 // 13: new 34 com/esri/sde/sdk/client/SeTable // 16: dup // 17: aload_0 // 18: getfield 16
	 * itransport/ifm/utils/GeoLaneInfo:geoDBConn Litransport/ifm/utils/GeoDBConnStructure; // 21: getfield 35
	 * itransport/ifm/utils/GeoDBConnStructure:arcSDEConn Lcom/esri/sde/sdk/client/SeConnection; // 24: aload_1 // 25:
	 * invokespecial 36 com/esri/sde/sdk/client/SeTable:<init>
	 * (Lcom/esri/sde/sdk/client/SeConnection;Ljava/lang/String;)V // 28: astore 5 // 30: aload 5 // 32: invokevirtual
	 * 38 com/esri/sde/sdk/client/SeTable:describe ()[Lcom/esri/sde/sdk/client/SeColumnDefinition; // 35: astore 6 //
	 * 37: aload 6 // 39: arraylength // 40: anewarray 40 java/lang/String // 43: astore 7 // 45: iconst_0 // 46: istore
	 * 8 // 48: iload 8 // 50: aload 7 // 52: arraylength // 53: if_icmpge +22 -> 75 // 56: aload 7 // 58: iload 8 //
	 * 60: aload 6 // 62: iload 8 // 64: aaload // 65: invokevirtual 41
	 * com/esri/sde/sdk/client/SeColumnDefinition:getName ()Ljava/lang/String; // 68: aastore // 69: iinc 8 1 // 72:
	 * goto -24 -> 48 // 75: new 31 com/esri/sde/sdk/client/SeQuery // 78: dup // 79: aload_0 // 80: getfield 16
	 * itransport/ifm/utils/GeoLaneInfo:geoDBConn Litransport/ifm/utils/GeoDBConnStructure; // 83: getfield 35
	 * itransport/ifm/utils/GeoDBConnStructure:arcSDEConn Lcom/esri/sde/sdk/client/SeConnection; // 86: aload 7 // 88:
	 * aload 4 // 90: invokespecial 42 com/esri/sde/sdk/client/SeQuery:<init> (Lcom/esri/sde
	 * /sdk/client/SeConnection;[Ljava/lang/String;Lcom/esri/sde/sdk /client/SeSqlConstruct;)V // 93: astore_3 // 94:
	 * aload_3 // 95: invokevirtual 43 com/esri/sde/sdk/client/SeQuery:prepareQuery ()V // 98: aload_3 // 99:
	 * invokevirtual 44 com/esri/sde/sdk/client/SeQuery:execute ()V // 102: aconst_null // 103: astore 4 // 105:
	 * aconst_null // 106: astore 5 // 108: iconst_0 // 109: istore 8 // 111: iload 8 // 113: aload 7 // 115:
	 * arraylength // 116: if_icmpge +15 -> 131 // 119: aload 7 // 121: iload 8 // 123: aconst_null // 124: aastore //
	 * 125: iinc 8 1 // 128: goto -17 -> 111 // 131: jsr +27 -> 158 // 134: goto +0 -> 134 // 137: astore 4 // 139:
	 * aload 4 // 141: invokevirtual 46 com/esri/sde/sdk/client/SeException:printStackTrace ()V // 144: jsr +14 -> 158
	 * // 147: goto +0 -> 147 // 150: astore 9 // 152: jsr +6 -> 158 // 155: aload 9 // 157: athrow // 158: astore 10 //
	 * 160: aload_3 // 161: areturn // // Exception table: // from to target type // 2 131 137
	 * com/esri/sde/sdk/client/SeException // 2 150 150 finally } // ERROR //
	 * 
	 * }
	 */

	// TODO: need esri GIS functions
	/*
	 * private SeQuery getSpatialQuery(SeLayer lyr, SeShape priShape, int method, String lyrtblName) { return null; //
	 * Byte code: // 0: aconst_null // 1: astore 5 // 3: aload_1 // 4: invokevirtual 47
	 * com/esri/sde/sdk/client/SeLayer:getSpatialColumn ()Ljava/lang/String; // 7: astore 6 // 9: aconst_null // 10:
	 * astore 7 // 12: new 48 com/esri/sde/sdk/client/SeShapeFilter // 15: dup // 16: aload 4 // 18: aload 6 // 20:
	 * aload_2 // 21: iload_3 // 22: invokespecial 49 com/esri/sde/sdk/client/SeShapeFilter:<init>
	 * (Ljava/lang/String;Ljava/lang/String;Lcom/esri/sde/sdk/client/SeShape;I)V // 25: astore 7 // 27: iconst_1 // 28:
	 * anewarray 48 com/esri/sde/sdk/client/SeShapeFilter // 31: astore 8 // 33: aload 8 // 35: iconst_0 // 36: aload 7
	 * // 38: aastore // 39: new 34 com/esri/sde/sdk/client/SeTable // 42: dup // 43: aload_0 // 44: getfield 16
	 * itransport/ifm/utils/GeoLaneInfo:geoDBConn Litransport/ifm/utils/GeoDBConnStructure; // 47: getfield 35
	 * itransport/ifm/utils/GeoDBConnStructure:arcSDEConn Lcom/esri/sde/sdk/client/SeConnection; // 50: aload 4 // 52:
	 * invokespecial 36 com/esri/sde/sdk/client/SeTable:<init>
	 * (Lcom/esri/sde/sdk/client/SeConnection;Ljava/lang/String;)V // 55: astore 9 // 57: aload 9 // 59: invokevirtual
	 * 38 com/esri/sde/sdk/client/SeTable:describe ()[Lcom/esri/sde/sdk/client/SeColumnDefinition; // 62: astore 10 //
	 * 64: aload 10 // 66: arraylength // 67: anewarray 40 java/lang/String // 70: astore 11 // 72: iconst_0 // 73:
	 * istore 12 // 75: iload 12 // 77: aload 11 // 79: arraylength // 80: if_icmpge +22 -> 102 // 83: aload 11 // 85:
	 * iload 12 // 87: aload 10 // 89: iload 12 // 91: aaload // 92: invokevirtual 41
	 * com/esri/sde/sdk/client/SeColumnDefinition:getName ()Ljava/lang/String; // 95: aastore // 96: iinc 12 1 // 99:
	 * goto -24 -> 75 // 102: new 32 com/esri/sde/sdk/client/SeSqlConstruct // 105: dup // 106: aload 4 // 108:
	 * invokespecial 51 com/esri/sde/sdk/client/SeSqlConstruct:<init> (Ljava/lang/String;)V // 111: astore 12 // 113:
	 * new 31 com/esri/sde/sdk/client/SeQuery // 116: dup // 117: aload_0 // 118: getfield 16
	 * itransport/ifm/utils/GeoLaneInfo:geoDBConn Litransport/ifm/utils/GeoDBConnStructure; // 121: getfield 35
	 * itransport/ifm/utils/GeoDBConnStructure:arcSDEConn Lcom/esri/sde/sdk/client/SeConnection; // 124: aload 11 //
	 * 126: aload 12 // 128: invokespecial 42 com/esri/sde/sdk/client/SeQuery:<init> (Lcom/esri
	 * /sde/sdk/client/SeConnection;[Ljava/lang/String;Lcom/esri/sde/sdk /client/SeSqlConstruct;)V // 131: astore 5 //
	 * 133: aload 5 // 135: invokevirtual 43 com/esri/sde/sdk/client/SeQuery:prepareQuery ()V // 138: aload 5 // 140:
	 * iconst_3 // 141: iconst_0 // 142: aload 8 // 144: invokevirtual 52
	 * com/esri/sde/sdk/client/SeQuery:setSpatialConstraints (SZ[Lcom/esri/sde/sdk/client/SeFilter;)V // 147: aload 5 //
	 * 149: invokevirtual 44 com/esri/sde/sdk/client/SeQuery:execute ()V // 152: aconst_null // 153: astore 6 // 155:
	 * aconst_null // 156: astore 7 // 158: aload 8 // 160: iconst_0 // 161: aconst_null // 162: aastore // 163:
	 * aconst_null // 164: astore 9 // 166: iconst_0 // 167: istore 13 // 169: iload 13 // 171: aload 11 // 173:
	 * arraylength // 174: if_icmpge +15 -> 189 // 177: aload 11 // 179: iload 13 // 181: aconst_null // 182: aastore //
	 * 183: iinc 13 1 // 186: goto -17 -> 169 // 189: aconst_null // 190: astore 12 // 192: jsr +27 -> 219 // 195: goto
	 * +0 -> 195 // 198: astore 6 // 200: aload 6 // 202: invokevirtual 46
	 * com/esri/sde/sdk/client/SeException:printStackTrace ()V // 205: jsr +14 -> 219 // 208: goto +0 -> 208 // 211:
	 * astore 14 // 213: jsr +6 -> 219 // 216: aload 14 // 218: athrow // 219: astore 15 // 221: aload 5 // 223: areturn
	 * // // Exception table: // from to target type // 3 192 198 com/esri/sde/sdk/client/SeException // 3 211 211
	 * finally } }
	 */

	// private double distValue(final double x1, final double y1, final double
	// x2, final double y2) {
	// final double dist = Math.sqrt((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 -
	// y2));
	// return dist;
	// }

	// private String getWhereClause() {
	// final String whereClause = String.valueOf(String.valueOf(new
	// StringBuffer("ROADNAME = '").append(this.roadName)
	// .append("' AND LOC_DETAIL = '").append(this.locDetail).append("'")));
	// return whereClause;
	// }

	// TODO: need esri GIS functions
	/*
	 * private SDEPoint[] getPoints(SeShape lineShape) throws Exception { SDEPoint[] arrayOfSDEPoint; try { ArrayList
	 * list = lineShape.getAllPoints(1, false); return ((SDEPoint[])list.get(0)); } catch (SeException se) { s
	 * arrayOfSDEPoint = null; } return arrayOfSDEPoint; }
	 */

	// TODO: need esri GIS functions
	public void calculateStartEndKmMarks() {
		/*
		 * SeShape spVal; SDEPoint[] shpPoints; try { log.test("utils", "GeoLaneInfo",
		 * "Retrieving from GISDBO.GIS_EXPRESSWAY & GISDBO.GIS_CARRIAGEWAY"); this.ewayLyr = new
		 * SeLayer(this.geoDBConn.arcSDEConn, "GISDBO.GIS_EXPRESSWAY", "SHAPE"); this.linkLyr = new
		 * SeLayer(this.geoDBConn.arcSDEConn, "GISDBO.GIS_CARRIAGEWAY", "SHAPE");
		 * 
		 * if (this.roadName.equalsIgnoreCase("TUN")) this.roadName = "CTE"; SeQuery query =
		 * getQuery("GISDBO.".concat(String.valueOf(String.valueOf (this.ewayLyr.getName()))), getWhereClause());
		 * 
		 * SeRow row = null; SeColumnDefinition colDef = new SeColumnDefinition(); row = query.fetch(); if (row == null)
		 * { log.error("utils", "GeoLaneInfo", "No Row Selected, cannot find geo info"); return; }
		 * 
		 * while (row != null) { for (int i = 0; i < row.getNumColumns(); ++i) { colDef = row.getColumnDef(i); int type
		 * = colDef.getType(); if ((type != 8) || (row.getIndicator((short)i) == 1)) continue; spVal = row.getShape(i);
		 * spVal.setCoordRef(this.ewayLyr.getCoordRef()); shpPoints = getPoints(spVal); this.startKM =
		 * shpPoints[0].getM(); this.endKM = shpPoints[(shpPoints.length - 1)].getM(); log.test("utils", "GeoLaneInfo",
		 * String.valueOf(String.valueOf(new StringBuffer
		 * ("calculateStartEndKmMarks(): Start=").append(this.startKM).append
		 * (" Round to=").append(Math.round(this.startKM / 10) / 100.0D)))); log.test("utils", "GeoLaneInfo",
		 * String.valueOf(String.valueOf(new StringBuffer ("calculateStartEndKmMarks(): End=").append(this.endKM).append
		 * (" Round to=" ).append(Math.round(this.endKM / 10) / 100.0D)))); }
		 * 
		 * spVal = null; row = query.fetch(); } query.close();
		 * 
		 * colDef = null; row = null; query = null; this.ewayLyr = null; this.linkLyr = null; } catch (Exception e) { }
		 */
	}

	public void calculateGeoInfo() {
		// TODO: need esri GIS functions
		/*
		 * SeShape spVal; SeShape[] pnts = null; SeShape[] pnts1; SeShape[] lines; double[][][] pntCoor; SeShape[]
		 * endPnt; SDEPoint[] shpPoints; SeQuery spatialQuery; int jump = 0;
		 * 
		 * try { log.test("utils", "GeoLaneInfo", "Retrieving from GISDBO.GIS_EXPRESSWAY & GISDBO.GIS_CARRIAGEWAY");
		 * this.ewayLyr = new SeLayer(this.geoDBConn.arcSDEConn, "GISDBO.GIS_EXPRESSWAY", "SHAPE"); this.linkLyr = new
		 * SeLayer(this.geoDBConn.arcSDEConn, "GISDBO.GIS_CARRIAGEWAY", "SHAPE");
		 * 
		 * if (this.roadName.equalsIgnoreCase("TUN")) this.roadName = "CTE";
		 * 
		 * SeQuery query = getQuery("GISDBO.".concat(String.valueOf(String.valueOf (this.ewayLyr.getName()))),
		 * getWhereClause());
		 * 
		 * SeRow row = null; SeColumnDefinition colDef = new SeColumnDefinition(); row = query.fetch(); if (row == null)
		 * { log.error("utils", "GeoLaneInfo", "No Row Selected, cannot find geo info"); return; }
		 * 
		 * SeShape linkShapes = new SeShape(); Integer linkIDs = new Integer(0);
		 * 
		 * int linkID = 0; boolean selected = false;
		 * 
		 * SeRow spatialRow = null;
		 * 
		 * while (row != null) { for (int i = 0; i < row.getNumColumns(); ++i) { colDef = row.getColumnDef(i); int type
		 * = colDef.getType(); if ((type != 8) || (row.getIndicator((short)i) == 1)) continue; spVal = row.getShape(i);
		 * spVal.setCoordRef(this.ewayLyr.getCoordRef()); shpPoints = getPoints(spVal); this.startKM =
		 * shpPoints[0].getM(); this.endKM = shpPoints[(shpPoints.length - 1)].getM(); log.test("utils", "GeoLaneInfo",
		 * String.valueOf(String.valueOf(new StringBuffer ("SelectStart=").append(this.startKM).append(" Round to=")
		 * .append(Math.round(this.startKM / 10) / 100.0D)))); log.test("utils", "GeoLaneInfo",
		 * String.valueOf(String.valueOf(new StringBuffer("SelectEnd=" ).append(this.endKM).append(" Round to=").append
		 * (Math.round(this.endKM / 10) / 100.0D)))); try { if ((this.kmValue < this.startKM) && (this.kmValue <
		 * this.endKM)) if (this.startKM < this.endKM) this.kmValue = (this.startKM + this.kmDelta); else this.kmValue =
		 * (this.endKM + this.kmDelta); else if ((this.kmValue > this.startKM) && (this.kmValue > this.endKM)) { if
		 * (this.startKM > this.endKM) this.kmValue = (this.startKM - this.kmDelta); else { this.kmValue = (this.endKM -
		 * this.kmDelta); } } log.test("utils", "GeoLaneInfo",
		 * "In Try : ".concat(String.valueOf(String.valueOf(this.kmValue)))); pnts = spVal.findAlong(this.kmValue);
		 * pntCoor = pnts[0].getAllCoords(); log.test("utils", "GeoLaneInfo", String.valueOf(String.valueOf(new
		 * StringBuffer("Located Point @ ").append (pntCoor[0][0][0]).append(", ").append(pntCoor[0][0][1]))));
		 * pnts[0].setCoordRef(this.ewayLyr.getCoordRef()); } catch (NullPointerException nullPntE) { log.error("utils",
		 * "GeoLaneInfo", "This expressway feature is not suitable, try another one!"); //break label1283; jump = 1; }
		 * 
		 * if (jump ==0) { double refLineLen = 500.0D;
		 * 
		 * if (this.dir == 1) { if (this.startKM < this.endKM) { if (this.startKM < this.kmValue - refLineLen) {
		 * refLineLen = Math.abs(this.startKM - this.kmValue); } } else if (this.endKM < this.kmValue - refLineLen) {
		 * refLineLen = Math.abs(this.endKM - this.kmValue); }
		 * 
		 * } else if (this.startKM > this.endKM) { if (this.startKM < this.kmValue + refLineLen) { refLineLen =
		 * Math.abs(this.startKM - this.kmValue); } } else if (this.endKM < this.kmValue + refLineLen) { refLineLen =
		 * Math.abs(this.endKM - this.kmValue); }
		 * 
		 * if (this.dir == 1) lines = spVal.findBetween(this.kmValue - refLineLen, this.kmValue); else { lines =
		 * spVal.findBetween(this.kmValue + refLineLen, this.kmValue); }
		 * 
		 * SeShape pntBuffer = pnts[0].generateBuffer(1.0D, 10000); pntBuffer.setCoordRef(this.linkLyr.getCoordRef());
		 * 
		 * String linkName = "GISDBO.".concat(String.valueOf(String.valueOf(this. linkLyr.getName())));
		 * 
		 * spatialQuery = getSpatialQuery(this.linkLyr, pntBuffer, 3, linkName);
		 * 
		 * spatialRow = null; spatialRow = spatialQuery.fetch(); colDef = new SeColumnDefinition();
		 * 
		 * while (spatialRow != null) { for (int j = 0; j < spatialRow.getNumColumns(); ++j) { colDef =
		 * spatialRow.getColumnDef(j); if (colDef.getName().equals("LINK_ID")) { linkIDs = spatialRow.getInteger(j);
		 * log.test("utils", "GeoLaneInfo", "Get linkid=" .concat(String.valueOf(String.valueOf(linkIDs.intValue()))));
		 * break; } } for (int j = 0; j < spatialRow.getNumColumns(); ++j) { colDef = spatialRow.getColumnDef(j); type =
		 * colDef.getType(); if ((type != 8) || (spatialRow.getIndicator((short)j) == 1)) continue; linkShapes =
		 * spatialRow.getShape(j); break; }
		 * 
		 * endPnt = linkShapes.findAlong(0.0D); if (endPnt != null) endPnt[0].setCoordRef(this.ewayLyr.getCoordRef());
		 * 
		 * linkID = 0; ArrayList linkResult = isContaining(lines[0], endPnt[0]); if (linkResult.size() > 0) { linkID =
		 * linkIDs.intValue(); for (int j = 0; j < spatialRow.getNumColumns(); ++j) { colDef =
		 * spatialRow.getColumnDef(j); if (colDef.getName().equals("NO_OF_LANE")) { this.laneNum =
		 * spatialRow.getShort(j).intValue(); log.debug("utils", "GeoLaneInfo", String.valueOf(String.valueOf(new
		 * StringBuffer("Get num of lane=").append (this.laneNum).append(" for link=").append(linkID))));
		 * 
		 * } }
		 * 
		 * }
		 * 
		 * spatialRow = spatialQuery.fetch();
		 * 
		 * pntBuffer = null; }
		 * 
		 * spatialQuery.close();
		 * 
		 * endPnt = null; colDef = null; spatialRow = null;
		 * 
		 * jump=1;
		 * 
		 * if (linkID == 0) break; selected = true; break; } } // label1283: if (jump == 1) { if (selected) break; spVal
		 * = null; pnts = null; pnts1 = null; pntCoor = null; lines = null; row = query.fetch(); } query.close();
		 * 
		 * colDef = null; row = null; query = null; this.ewayLyr = null; this.linkLyr = null; } } catch (SeException se)
		 * { log.error("utils", "GeoLaneInfo", se.getMessage()); s } catch (Exception e) { log.error("utils",
		 * "GeoLaneInfo", e.getMessage()); }
		 */

	}

	// TODO: need esri GIS functions
	/*
	 * private ArrayList isContaining(SeShape lineIn, SeShape pntIn) { double[][][] pntPntCoords; ArrayList resultList =
	 * new ArrayList(); try { SDEPoint[] shpPoints = getPoints(lineIn); pntPntCoords = pntIn.getAllCoords(); for (int i
	 * = 0; i < shpPoints.length; ++i) { if (distValue(pntPntCoords[0][0][0], pntPntCoords[0][0][1],
	 * shpPoints[i].getX(), shpPoints[i].getY()) < 0.01D) { resultList.add(new Double(shpPoints[i].getM()));
	 * pntPntCoords = null; return resultList; } } //return resultList; } catch (SeException se) { s //pntPntCoords =
	 * resultList; } catch (Exception e) { // TODO Auto-generated catch block } //return pntPntCoords; return
	 * resultList; }
	 */

	public final double getStartKM() {
		if (this.startKM < this.endKM) {
			return (Math.ceil(this.startKM / 10) / 100);
		}
		return (Math.floor(this.startKM / 10) / 100);
	}

	public final double getEndKM() {
		if (this.endKM < this.startKM) {
			return (Math.ceil(this.endKM / 10) / 100);
		}
		return (Math.floor(this.endKM / 10) / 100);
	}

	public final int getLaneNum() {
		if (this.laneNum <= 1) {
			return 1;
		}
		if (this.laneNum >= 2) {
			return 2;
		}

		return this.laneNum;
	}
}