package itransport.tem.utils;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.StringTokenizer;
import java.util.Vector;

import oracle.jdbc.OraclePreparedStatement;
import oracle.jdbc.OracleResultSet;
import oracle.sql.CHAR;
import oracle.sql.CharacterSet;
import oracle.sql.NUMBER;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.constants.EquipmentType;
import itransport.tem.constants.ExpresswayName;
import itransport.tem.db.DBConnect;
import itransport.tem.ime.TEMException;
import itransport.tem.ruleengine.db.ARObject;
import itransport.tem.ruleengine.db.ArtLayout;
import itransport.tem.ruleengine.db.EaJunctionDesc;
import itransport.tem.ruleengine.db.EaRoadConfig;
import itransport.tem.ruleengine.db.EwayObject;
import itransport.tem.ruleengine.emas.EwayInfo;

public final class DataConfig {
	private static final Log LOG = LogFactory.getLog(DataConfig.class);
	private static DataConfig dataConfig;

	public static final int LOC_TYPE_OPEN_EWAY = 0;
	public static final int LOC_TYPE_TUNNEL = 1;
	public static final int LOC_TYPE_ARTERIAL = 2;
	// STAN
	public static final int LOC_TYPE_EA = 3;
	public static final int LOC_CODE_EA_MAIN_CARRIAGEWAY = 0;
	public static final int LOC_CODE_EA_CN = 1;
	public static final int LOC_CODE_EA_LR = 2;
	public static final int LOC_CODE_EA_EXI = 5;
	public static final int LOC_CODE_EA_ENT = 4;
	private static final String[] LUS_PIC_CODE = { "Green Down Arrow", "Red Cross", "Amber Cross", "Undefined" };

	private static final String[] SQL_MAIN_QUERY = {
			"SELECT * FROM DBO.EWAY_CONFIG ORDER BY EWAY_LAB",
			"SELECT * FROM DBO.IR_TYPE WHERE lower(TYPE_DESC) NOT LIKE '%remove%' ORDER BY TYPE_DESC",
			"SELECT * FROM DBO.IR_LOC_TYPE",
			"SELECT * FROM DBO.IR_LOC_CODE",
			"SELECT * FROM DBO.IR_ACCIDENT_TYPE ORDER BY DISP_SEQ",
			"SELECT * FROM DBO.IR_RDWK_TYPE ORDER BY DISP_SEQ",
			"SELECT * FROM DBO.IR_BREAKDOWN_TYPE ORDER BY DISP_SEQ",
			"SELECT * FROM DBO.IR_OBSTACLE_TYPE ORDER BY DISP_SEQ",
			"SELECT * FROM DBO.IR_WEATHER_EVENT ORDER BY DISP_SEQ",
			"SELECT * FROM DBO.IR_LANE_BLOCKAGE",
			"SELECT * FROM DBO.PIC_CODE",
			"SELECT * FROM DBO.EWAY_LAYOUT ORDER BY OBJ_ID",
			"SELECT * FROM DBO.IR_VERI_STATE WHERE lower(VERI_STATE_DESC) NOT IN('notified','anticipated')",
			"SELECT DISTINCT(ROADNAME) FROM GISDBO.GIS_CARRIAGEWAY WHERE NOT(GISDBO.GIS_CARRIAGEWAY.CAT='CATA') AND GISDBO.GIS_CARRIAGEWAY.LINK_ID IN (SELECT DBO.CORRIDOR_LINK.LINK_ID FROM DBO.CORRIDOR_LINK)",
			"SELECT 0 AS MODEL_ID, 0 AS EWAY_FLAG, '' AS MODEL_DESC FROM DUAL",
			"SELECT 'DL' AS SYS_ID, 'A' AS CTRL_TYPE, 'A' AS COMMAND_DESC FROM DUAL",
			"SELECT * FROM DBO.IR_VISIBILITY ORDER BY DISP_SEQ" };

	private static final String[] SQL_EWAY_QUERY = { "SELECT * FROM DBO.IR_DIR WHERE EWAY_NAME=",
			"SELECT * FROM DBO.EWAY_LAYOUT WHERE ROAD_NAME=",
			"SELECT * FROM DBO.EWAY_KM_LINK_MAPPING WHERE DIR=1 AND EWAY_NAME=",
			"SELECT * FROM DBO.EWAY_KM_LINK_MAPPING WHERE DIR=2 AND EWAY_NAME=" };

	private final Hashtable irTypeTable = new Hashtable();
	private final Hashtable locTypeTable = new Hashtable();
	private final Hashtable locTypeCodeTable = new Hashtable();
	private final Hashtable accTypeTable = new Hashtable();
	private final Hashtable rdwkTable = new Hashtable();
	private final Hashtable breakdnTable = new Hashtable();
	private final Hashtable obstacleTable = new Hashtable();
	private final Hashtable weatherTable = new Hashtable();
	private final Hashtable laneBlockageTable = new Hashtable();
	private final Hashtable vmsPicCodeTable = new Hashtable();
	private final Hashtable emasEqpInfo = new Hashtable();
	private final Hashtable eaEqtInfo = new Hashtable();
	private final Hashtable veriStateTable = new Hashtable();
	private final Hashtable arterialCorridorTable = new Hashtable();
	private static Hashtable testAidModelTable = new Hashtable();
	private static Hashtable liveAidModelTable = new Hashtable();
	private static Vector ewayinfoVtr = new Vector();
	private final Hashtable emasEqtCtrlTypeTable = new Hashtable();
	private final Hashtable glideEqtCtrlTypeTable = new Hashtable();
	private final Hashtable visibilityTable = new Hashtable();

	// ST 11/08/2010: added for RP147-EA
	private static Hashtable eaRoadConfig = new Hashtable();
	private static Hashtable eaJunctions = new Hashtable();
	private static Hashtable eaEntExi = new Hashtable();

	// WangDa added to fix bug
	private static Hashtable eaRoadConfigWithEacId = new Hashtable();
	
	// Added by Tian He (2015/07/06)
	// To help in differentiating special case EA road name. (Due to direction/same road name)
	public static final Vector specialCaseRoadName = new Vector();
	
	//Added by Su (2017/02/16)
	// To help in differentiating special case EA road name. (Due to originame and dirname can be different for each direction)
	public static final Vector specialCaseRoadNameEachDir = new Vector();

	private void initSpecialCaseEARoadName(){
		specialCaseRoadName.clear();
		specialCaseRoadName.add("CLEMENTI AVENUE 6".toUpperCase());
		specialCaseRoadName.add("NORTH BUONA VISTA ROAD".toUpperCase());
		specialCaseRoadName.add("CLEMENTI ROAD".toUpperCase());
		specialCaseRoadName.add("JURONG TOWN HALL ROAD".toUpperCase());
		specialCaseRoadName.add("SIGLAP ROAD".toUpperCase());
		//Added by Su 20170116 IR804879
		specialCaseRoadName.add("CORPORATION ROAD");	
		specialCaseRoadName.add("BUKIT TIMAH ROAD");		
		
		//Added by Su (2017/02/16)
		specialCaseRoadNameEachDir.clear();
		specialCaseRoadNameEachDir.add("TUAS VIADUCT");
		specialCaseRoadNameEachDir.add("LORONG 6 TOA PAYOH");
	}
	
	public static String getSpecialCaseKey(String roadId, String roadType, String dir, String roadName){
		String key = getEACRoadConfigRoadIDKey(roadId, roadType, dir,roadName);
		LOG.info("Special Case Key ="+key);
		return key;
	}
	
	public static String getEACRoadConfigRoadIDKey(String roadId, String roadType, String dir, String roadName){
		//String key = roadId + "|" + dir + "|" + roadType;
		//Added by Su 20170116 IR804879
		String key = roadId + "|" + dir + "|" + roadType + "|" + roadName;
		return key;
	}

	private DataConfig() {
		initSpecialCaseEARoadName();
		if (TEMPpty.DB_ACTIVATED) {
			retrieveTableValues();
		}
	}

	/**
	 * Get EAC road configuration with EAC ID
	 * 
	 * @author WangDa
	 * @return
	 */
	public Hashtable getEaRoadConfigWithEacId() {
		return eaRoadConfigWithEacId;
	}

	/**
	 * Set EAC road configuration with EAC ID
	 * 
	 * @author WangDa
	 * @param eaRoadConfigWithEacId
	 */
	public static void setEaRoadConfigWithEacId(Hashtable eaRoadConfigWithEacId) {
		DataConfig.eaRoadConfigWithEacId = eaRoadConfigWithEacId;
	}

	public static synchronized DataConfig getDataConfig() {
		if (dataConfig == null) {
			dataConfig = new DataConfig();
		}
		return dataConfig;
	}

	public void setEaDataConfig() {
		if (eaRoadConfig.isEmpty()) {
			eaRoadConfig = retrieveEaRoadDirectionValues();
		}

		// WangDa added to fix bug
		if (eaRoadConfigWithEacId.isEmpty()) {
			eaRoadConfigWithEacId = retrieveEaRoadDirectionValuesWithEacId();
		}
	}

	public void setEaJunctions() {
		if (eaJunctions.isEmpty()) {
			eaJunctions = retrieveEaJunctions();
		}
	}

	public void setEaEntExi() {
		if (eaEntExi.isEmpty()) {
			eaEntExi = retrieveEaEntExiValues();
		}
	}

	public static synchronized void reloadDataConfig() {
		dataConfig = null;
		dataConfig = new DataConfig();
	}

	private Hashtable retrieveEaRoadDirectionValues() {
		DBConnect dbconnLive = null;
		String sqlStr = "";
		OracleResultSet resultSet = null;

		Hashtable htble = new Hashtable();

		try {
			dbconnLive = establishLiveConnection();

			// YL - 2011/05/27 for the changing of message
			// sqlStr =
			// "SELECT EAC_ID, ROAD_ID, UPPER(ROAD_NAME) ROAD_NAME, UPPER(SHORT_NAME) SHORT_NAME, START_KM, END_KM, DIR, UPPER (DIR_NAME) DIR_NAME, ORIGIN_NAME, ROAD_TYPE FROM DBO.EAC_ROAD_CONFIG";display
			sqlStr = "SELECT EAC_ID, ROAD_ID, UPPER(ROAD_NAME) ROAD_NAME, UPPER(SHORT_NAME) SHORT_NAME, START_KM, END_KM, DIR, DIR_NAME, ORIGIN_NAME, ROAD_TYPE FROM DBO.EAC_ROAD_CONFIG";

			resultSet = dbconnLive.executeQuery(sqlStr);

			while (resultSet.next()) {

				EaRoadConfig eaRdConf = new EaRoadConfig(resultSet.getString("EAC_ID"), resultSet.getString("ROAD_ID"),
						resultSet.getString("ROAD_NAME"), resultSet.getString("SHORT_NAME"),
						resultSet.getFloat("START_KM"), resultSet.getFloat("END_KM"), resultSet.getInt("DIR"),
						resultSet.getString("DIR_NAME"), resultSet.getString("ORIGIN_NAME"),
						resultSet.getString("ROAD_TYPE"));

				htble.put(eaRdConf.getRoadName() + "|" + eaRdConf.getDir() + "|" + eaRdConf.getRoadType(), eaRdConf);
				// suppose it should cater for EAC corridor id also
				// for "Ang Mo Kio Avenue 1" it exists in both EAC 52 and 53
				htble.put(eaRdConf.getRoadName() + "|" + eaRdConf.getDir() + "|" + eaRdConf.getRoadType() + "|"
						+ eaRdConf.getEacId(), eaRdConf);
				
				htble.put(getEACRoadConfigRoadIDKey(eaRdConf.getRoadId(), eaRdConf.getRoadType(), String.valueOf(eaRdConf.getDir()),eaRdConf.getRoadName()), eaRdConf);	

				if(specialCaseRoadName.contains(eaRdConf.getRoadName().toUpperCase())){
					htble.put(getSpecialCaseKey(eaRdConf.getRoadId(), eaRdConf.getRoadType(), String.valueOf(1),eaRdConf.getRoadName()), eaRdConf);
					htble.put(getSpecialCaseKey(eaRdConf.getRoadId(), eaRdConf.getRoadType(), String.valueOf(2),eaRdConf.getRoadName() ), eaRdConf);
				}else if(specialCaseRoadNameEachDir.contains(eaRdConf.getRoadName().toUpperCase())){
					htble.put(getSpecialCaseKey(eaRdConf.getRoadId(), eaRdConf.getRoadType(), String.valueOf(eaRdConf.getDir()),eaRdConf.getRoadName()), eaRdConf);					
				}
			}

		} catch (final SQLException sqle) {
			LOG.error("SQLException in DataConfig.getNodeIDAndDesc(): " + sqle.getMessage());
		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
				endLiveConnection(dbconnLive);
			} catch (final SQLException sqle) {
				LOG.error("SQLException in DataConfig.getNodeIDAndDesc(): " + sqle.getMessage());
			}
		}

		return htble;
	}

	/**
	 * Retrieve EA Road Direction Values
	 * 
	 * @author WangDa
	 * @return
	 */

	private Hashtable retrieveEaRoadDirectionValuesWithEacId() {
		DBConnect dbconnLive = null;
		String sqlStr = "";
		OracleResultSet resultSet = null;

		Hashtable htble = new Hashtable();

		try {
			dbconnLive = establishLiveConnection();
			sqlStr = "SELECT EAC_ID, ROAD_ID, UPPER(ROAD_NAME) ROAD_NAME, UPPER(SHORT_NAME) SHORT_NAME, START_KM, END_KM, DIR, DIR_NAME, ORIGIN_NAME, ROAD_TYPE FROM DBO.EAC_ROAD_CONFIG";
			resultSet = dbconnLive.executeQuery(sqlStr);

			while (resultSet.next()) {
				EaRoadConfig eaRdConf = new EaRoadConfig(resultSet.getString("EAC_ID"), resultSet.getString("ROAD_ID"),
						resultSet.getString("ROAD_NAME"), resultSet.getString("SHORT_NAME"),
						resultSet.getFloat("START_KM"), resultSet.getFloat("END_KM"), resultSet.getInt("DIR"),
						resultSet.getString("DIR_NAME"), resultSet.getString("ORIGIN_NAME"),
						resultSet.getString("ROAD_TYPE"));

				htble.put(eaRdConf.getRoadName() + "|" + eaRdConf.getDir() + "|" + eaRdConf.getRoadType() + "|"
						+ eaRdConf.getEacId(), eaRdConf);

			}

		} catch (final SQLException sqle) {
			LOG.error("SQLException in DataConfig.retrieveEaRoadDirectionValuesWithEacId(): " + sqle.getMessage());
		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
				endLiveConnection(dbconnLive);
			} catch (final SQLException sqle) {
				LOG.error("SQLException in DataConfig.retrieveEaRoadDirectionValuesWithEacId(): " + sqle.getMessage());
			}
		}

		return htble;
	}

	private Hashtable retrieveEaEntExiValues() {
		DBConnect dbconnLive = null;
		String sqlStr = "";
		OracleResultSet resultSet = null;

		Hashtable htble = new Hashtable();

		try {
			dbconnLive = establishLiveConnection();

			sqlStr = "SELECT OBJ_ID, TYPE, EAC_ID, REF_POINT, DIR, SLIP_DESC, SLIP_DESC_DIR FROM dbo.EAC_ENT_EXI_DESC";
			resultSet = dbconnLive.executeQuery(sqlStr);

			while (resultSet.next()) {
				htble.put(resultSet.getString("OBJ_ID"), new Float(resultSet.getFloat("REF_POINT")));
			}

		} catch (final SQLException sqle) {
			LOG.error("SQLException in DataConfig.getEacEntExiDesc(): " + sqle.getMessage());
		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
				endLiveConnection(dbconnLive);
			} catch (final SQLException sqle) {
				LOG.error("SQLException in DataConfig.getNodeIDAndDesc(): " + sqle.getMessage());
			}
		}

		return htble;
	}

	private Hashtable retrieveEaJunctions() {
		DBConnect dbconnLive = null;
		String sqlStr = "";
		OracleResultSet resultSet = null;
		EaJunctionDesc eaInfo = null;
		String roadId = "";
		String junctionName = "";
		String junctionNameShort = "";
		String roadName = "";
		float refPoint = 0.0f;
		int dir = -1;
		Hashtable htble = new Hashtable();

		try {
			dbconnLive = establishLiveConnection();

			sqlStr = "SELECT UPPER(e.ROAD_ID) ROAD_ID, UPPER(r.ROAD_NAME) ROAD_NAME, e.DIR, e.REF_POINT, e.JCT_DESC, e.JCT_DESC_SHORT FROM dbo.EAC_JCT_DESC e, dbo.EAC_ROAD_CONFIG r WHERE e.ROAD_ID = r.ROAD_ID";
			resultSet = dbconnLive.executeQuery(sqlStr);

			while (resultSet.next()) {

				roadId = resultSet.getString("ROAD_ID");
				dir = resultSet.getInt("DIR");

				roadName = resultSet.getString("ROAD_NAME");
				refPoint = resultSet.getFloat("REF_POINT");
				junctionName = resultSet.getString("JCT_DESC");
				junctionNameShort = resultSet.getString("JCT_DESC_SHORT");

				eaInfo = new EaJunctionDesc(roadId, dir, refPoint, junctionName, junctionNameShort);

				htble.put(roadName + "|" + dir + "|" + refPoint, eaInfo);
			}

		} catch (final SQLException sqle) {
			LOG.error("SQLException in DataConfig.retrieveEaJunctions(): " + sqle.getMessage());
		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
				endLiveConnection(dbconnLive);
			} catch (final SQLException sqle) {
				LOG.error("SQLException in DataConfig.retrieveEaJunctions(): " + sqle.getMessage());
			}
		}

		return htble;
	}

	public void getNodeIDAndDesc(final String rdname, final Vector vtrNodeID, final Vector vtrNodeDesc) {
		OracleResultSet resultSet = null;
		OracleResultSet rs2 = null;
		String sqlStr = "";
		String sqlStr2 = "";

		String nodeid = "";
		String nodedesc = "";
		int ctrRd = 0;
		int numRds = 0;
		int ctrSite = 0;
		boolean isValidInt = true;
		DBConnect dbconnLive = null;
		try {
			dbconnLive = establishLiveConnection();

			sqlStr = "SELECT NODE_ID, LOC_DESC from GISDBO.GIS_INTERSECTION WHERE LOC_DESC LIKE '%"
					+ rdname.toUpperCase() + "%'  AND LOC_DESC LIKE '%/%' ORDER BY X ASC";
			resultSet = dbconnLive.executeQuery(sqlStr);

			while (resultSet.next()) {
				nodeid = resultSet.getNUMBER("NODE_ID").stringValue().trim();
				nodedesc = resultSet.getCHAR("LOC_DESC").stringValue().trim();
				if (!(vtrNodeID.contains(nodeid))) {
					vtrNodeID.addElement(nodeid);
				}

				vtrNodeDesc.addElement(nodedesc);
			}

			final StringBuffer strBuf = new StringBuffer(80);
			for (int i = 0; i < vtrNodeID.size(); ++i) {
				nodeid = (String) vtrNodeID.elementAt(i);
				nodedesc = (String) vtrNodeDesc.elementAt(i);
				sqlStr2 = String.valueOf(strBuf.append("SELECT COUNT(1) from GISDBO.GIS_GLIDE_SITE WHERE NODE_ID=")
						.append(nodeid));
				rs2 = dbconnLive.executeQuery(sqlStr2);
				while (rs2.next()) {
					ctrSite = rs2.getNUMBER("COUNT(1)").intValue();
				}

				if (ctrSite <= 0) {
					final StringTokenizer tkComma = new StringTokenizer(nodedesc.trim(), ",");
					while ((tkComma.hasMoreTokens()) && (isValidInt)) {
						final StringTokenizer tkSlash = new StringTokenizer(tkComma.nextToken().trim(), "/");
						numRds = tkSlash.countTokens();
						while (tkSlash.hasMoreTokens()) {
							if (tkSlash.nextToken().equalsIgnoreCase(rdname)) {
								++ctrRd;
							}
						}
						if (ctrRd == numRds) {
							isValidInt = false;
						}

					}

				}

				if (!isValidInt) {
					vtrNodeID.removeElementAt(i);
					vtrNodeDesc.removeElementAt(i);

					i -= 1;
				}

				ctrRd = 0;
				isValidInt = true;
			}

		} catch (final SQLException sqle) {
			LOG.error("SQLException in DataConfig.getNodeIDAndDesc(): " + sqle.getMessage());
		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
				if (rs2 != null) {
					rs2.close();
				}
				endLiveConnection(dbconnLive);
			} catch (final SQLException sqle) {
				LOG.error("SQLException in DataConfig.getNodeIDAndDesc(): " + sqle.getMessage());
			}
		}
	}

	public String getEqtRoadName(String eqtID) {
		String type = "";
		String roadname = "";
		if (emasEqpInfo.containsKey(eqtID)) {
			Vector vtr = (Vector) emasEqpInfo.get(eqtID);
			String desc = (String) vtr.firstElement();
			StringTokenizer strTok = new StringTokenizer(desc, "|");
			type = strTok.nextToken();
			roadname = strTok.nextToken();
		}
		LOG.trace(new StringBuffer("getEqtRoadName(): Eqtid=").append(eqtID).append(" EqtRoadName=").append(roadname));
		return roadname;
	}

	public void insertOrUpdateEwayLayoutIntoDB(final Vector vectObj, final int sqlstatus) throws TEMException {
		String sqlcount = "";
		String sqlPrepared = "";
		OracleResultSet resultSet = null;
		OraclePreparedStatement prepStmt = null;
		int count = 0;
		final CharacterSet characterSet = CharacterSet.make(1);
		final String[] modelType = new String[vectObj.size()];
		final String[] modelID = new String[vectObj.size()];
		final String[] actionType = new String[vectObj.size()];
		final String[] actionDesc = new String[vectObj.size()];
		DBConnect dbconnLive = null;

		try {
			dbconnLive = establishLiveConnection();

			final StringBuffer strBuf = new StringBuffer(200);
			for (int i = 0; i < vectObj.size(); ++i) {
				final EwayObject obj = (EwayObject) vectObj.elementAt(i);
				modelType[i] = "EWAY";
				modelID[i] = String.valueOf(obj.getObjID());

				sqlcount = String.valueOf(strBuf.append("SELECT COUNT(1) FROM DBO.EWAY_LAYOUT WHERE DIR=")
						.append(obj.getDir()).append(" AND OBJ_ID='").append(obj.getObjID()).append("'"));
				resultSet = dbconnLive.executeQuery(sqlcount);

				while (resultSet.next()) {
					count = resultSet.getNUMBER("COUNT(1)").intValue();
				}

				if (count <= 0) {
					sqlPrepared = "INSERT INTO DBO.EWAY_LAYOUT ( OBJ_TYPE, ROAD_NAME, REF_POINT, ROUTE_ID, ASSO_EWAY, ASSO_ENT, INHIBITION, SLIP_DESC, DIR, OBJ_ID) VALUES(? ,? ,? ,? ,? ,? ,? ,? ,? ,? )";
					LOG.debug("Inserting into DBO.EWAY_LAYOUT: " + sqlPrepared);
					if (sqlstatus == 50) {
						actionType[i] = "SAV_EWYOBJ";
					} else {
						actionType[i] = "NEW_EWYOBJ";
					}
				} else {
					sqlPrepared = "UPDATE DBO.EWAY_LAYOUT SET  OBJ_TYPE = ?, ROAD_NAME = ?, REF_POINT = ?, ROUTE_ID = ?, ASSO_EWAY = ?, ASSO_ENT = ?, INHIBITION = ?, SLIP_DESC = ? WHERE DIR=? AND OBJ_ID = ?";

					LOG.debug("Updating DBO.EWAY_LAYOUT:" + sqlPrepared);
					if (sqlstatus == 60) {
						actionType[i] = "NEW_EWYOBJ";
					} else {
						actionType[i] = "SAV_EWYOBJ";
					}
				}

				prepStmt = (OraclePreparedStatement) dbconnLive.getConnection().prepareStatement(sqlPrepared);

				int columnCount = 1;
				prepStmt.setCHAR(columnCount, new CHAR(obj.getObjType(), characterSet));
				prepStmt.setCHAR(++columnCount, new CHAR(obj.getRoadName(), characterSet));
				prepStmt.setNUMBER(++columnCount, new NUMBER(obj.getRefPoint()));
				if (obj.getRouteID() == null) {
					prepStmt.setCHAR(++columnCount, new CHAR(" ", characterSet));
				} else {
					prepStmt.setCHAR(++columnCount, new CHAR(obj.getRouteID(), characterSet));
				}
				if (obj.getAssoEway() == null) {
					prepStmt.setCHAR(++columnCount, new CHAR(" ", characterSet));
				} else {
					prepStmt.setCHAR(++columnCount, new CHAR(obj.getAssoEway(), characterSet));
				}
				if (obj.getAssoEnt() == null) {
					prepStmt.setCHAR(++columnCount, new CHAR(" ", characterSet));
				} else {
					prepStmt.setCHAR(++columnCount, new CHAR(obj.getAssoEnt(), characterSet));
				}
				prepStmt.setNUMBER(++columnCount, new NUMBER(obj.getInhibition()));
				if (obj.getSlipDesc() == null) {
					prepStmt.setCHAR(++columnCount, new CHAR(" ", characterSet));
				} else {
					prepStmt.setCHAR(++columnCount, new CHAR(obj.getSlipDesc(), characterSet));
				}
				prepStmt.setNUMBER(++columnCount, new NUMBER(obj.getDir()));
				prepStmt.setCHAR(++columnCount, new CHAR(obj.getObjID(), characterSet));
				final StringBuffer strBuffer = new StringBuffer(200);
				strBuffer.append("Type=").append(obj.getObjType()).append(",Rd=").append(obj.getRoadName())
						.append(",dir=").append(obj.getDir()).append(",km=").append(obj.getRefPoint()).append(",ID=")
						.append(obj.getRouteID()).append(",AEway=").append(obj.getAssoEway()).append(",AEnt=")
						.append(obj.getAssoEnt()).append(",Inh=").append(obj.getInhibition()).append(",desc=")
						.append(obj.getSlipDesc());
				actionDesc[i] = strBuffer.toString();

				prepStmt.execute();
			}
		} catch (final SQLException sqle) {
			throw new TEMException("Error connecting to database:" + sqle.getMessage());
		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
				if (prepStmt != null) {
					prepStmt.close();
				}
				endLiveConnection(dbconnLive);
			} catch (final SQLException sqle) {
				LOG.error("Exception in DataConfig.insertOrUpdateEwayLayoutIntoDB(): " + sqle.getMessage());
			}
		}
	}

	public void insertOrUpdateArtLayoutIntoDB(final Vector vectObj, final int sqlstatus) throws TEMException {
		String sqlcount = "";
		String sqlPrepared = "";
		OracleResultSet resultSet = null;
		OraclePreparedStatement prepStmt = null;
		int count = 0;
		final CharacterSet characterSet = CharacterSet.make(1);
		final String[] modelType = new String[vectObj.size()];
		final String[] modelID = new String[vectObj.size()];
		final String[] actionType = new String[vectObj.size()];
		final String[] actionDesc = new String[vectObj.size()];
		DBConnect dbconnLive = null;

		try {
			dbconnLive = establishLiveConnection();
			final StringBuffer strBuf = new StringBuffer();
			for (int i = 0; i < vectObj.size(); ++i) {
				final ArtLayout obj = (ArtLayout) vectObj.elementAt(i);
				modelType[i] = "ARTERIAL";
				modelID[i] = String.valueOf(obj.getIncidentLocID());

				sqlcount = String.valueOf(strBuf.append("SELECT COUNT(1) FROM DBO.ART_LAYOUT WHERE S_NODE=")
						.append(obj.getStartNode()).append(" AND E_NODE = ").append(obj.getEndNode())
						.append(" AND INC_LOC_ID=").append(obj.getIncidentLocID()));
				resultSet = dbconnLive.executeQuery(sqlcount);
				while (resultSet.next()) {
					count = resultSet.getNUMBER("COUNT(1)").intValue();
				}

				if (count <= 0) {
					sqlPrepared = "INSERT INTO DBO.ART_LAYOUT ( ROAD_NAME, ROUTE_LIST, S_NODE, E_NODE, INC_LOC_ID) VALUES(? ,? ,? ,? ,? )";
					LOG.debug("Inserting into DBO.ART_LAYOUT:" + sqlPrepared);
					if (sqlstatus == 50) {
						actionType[i] = "SAV_ARTOBJ";
					} else {
						actionType[i] = "NEW_ARTOBJ";
					}
				} else {
					sqlPrepared = "UPDATE DBO.ART_LAYOUT SET ROAD_NAME = ?, ROUTE_LIST = ? WHERE S_NODE=? AND E_NODE = ? AND INC_LOC_ID=?";
					LOG.debug("Updating DBO.ART_LAYOUT:" + sqlPrepared);
					if (sqlstatus == 60) {
						actionType[i] = "NEW_ARTOBJ";
					} else {
						actionType[i] = "SAV_ARTOBJ";
					}
				}

				prepStmt = (OraclePreparedStatement) dbconnLive.getConnection().prepareStatement(sqlPrepared);

				int columnCount = 1;
				prepStmt.setCHAR(columnCount, new CHAR(obj.getRoadName(), characterSet));
				prepStmt.setCHAR(++columnCount, new CHAR(obj.getRouteList(), characterSet));
				prepStmt.setNUMBER(++columnCount, new NUMBER(obj.getStartNode()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(obj.getEndNode()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(obj.getIncidentLocID()));
				final StringBuffer sb = new StringBuffer(50);
				sb.append("Rd=").append(obj.getRoadName());
				sb.append(",Route=").append(obj.getRouteList());
				sb.append(",SNode=").append(obj.getStartNode());
				sb.append(",ENode=").append(obj.getEndNode());
				actionDesc[i] = sb.toString();
				prepStmt.execute();
			}

		} catch (final SQLException sqle) {
			throw new TEMException("Error connecting to database:" + sqle.getMessage());
		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
				if (prepStmt != null) {
					prepStmt.close();
				}
				endLiveConnection(dbconnLive);
			} catch (final SQLException sqle) {
				LOG.error("SQLException in DataConfig.insertOrUpdateArtLayoutIntoDB(): " + sqle.getMessage());
			}
		}
	}

	public void insertOrUpdateRouteObjectIntoDB(final Vector vectObj, final int sqlstatus) throws TEMException {
		String sqlcount = "";
		String sqlPrepared = "";
		OracleResultSet resultSet = null;
		OraclePreparedStatement prepStmt = null;
		int count = 0;
		final CharacterSet characterSet = CharacterSet.make(1);
		final String[] modelType = new String[vectObj.size()];
		final String[] modelID = new String[vectObj.size()];
		final String[] actionType = new String[vectObj.size()];
		final String[] actionDesc = new String[vectObj.size()];
		DBConnect dbconnLive = null;

		try {
			dbconnLive = establishLiveConnection();

			final StringBuffer strBuf = new StringBuffer(120);
			for (int i = 0; i < vectObj.size(); ++i) {
				final ARObject obj = (ARObject) vectObj.elementAt(i);
				modelType[i] = "ROUTE";
				modelID[i] = String.valueOf(obj.getRouteID());

				sqlcount = String.valueOf(strBuf.append("SELECT COUNT(1) FROM DBO.ROUTE WHERE ROUTE_ID=")
						.append(obj.getRouteID()).append(" AND SEQ_ID =").append(obj.getSeqID()));
				resultSet = dbconnLive.executeQuery(sqlcount);
				while (resultSet.next()) {
					count = resultSet.getNUMBER("COUNT(1)").intValue();
				}

				if (count <= 0) {
					sqlPrepared = "INSERT INTO DBO.ROUTE (TRAVEL_TIME, REGION_NAME, SS_ID, SITE_ID, CI_FLAG, SA_ID, PHASE_ID, ROUTE_ID, SEQ_ID)"
							+ " VALUES(? ,? ,? ,? ,? ,? ,? ,? ,? )";
					LOG.debug("Inserting into DBO.ROUTE:" + sqlPrepared);
					if (sqlstatus == 50) {
						actionType[i] = "SAV_ROUOBJ";
					} else {
						actionType[i] = "NEW_ROUOBJ";
					}
				} else {
					sqlPrepared = "UPDATE DBO.ROUTE SET TRAVEL_TIME = ?, REGION_NAME = ?, SS_ID = ?, SITE_ID = ?, CI_FLAG = ?, SA_ID = ?, PHASE_ID= ?"
							+ " WHERE ROUTE_ID=? AND SEQ_ID = ?";

					LOG.debug("Updating DBO.ROUTE:" + sqlPrepared);
					if (sqlstatus == 60) {
						actionType[i] = "NEW_ROUOBJ";
					} else {
						actionType[i] = "SAV_ROUOBJ";
					}
				}

				prepStmt = (OraclePreparedStatement) dbconnLive.getConnection().prepareStatement(sqlPrepared);

				int columnCount = 1;
				prepStmt.setNUMBER(columnCount, new NUMBER(obj.getTravelTime()));
				prepStmt.setCHAR(++columnCount, new CHAR(obj.getRegionName(), characterSet));
				prepStmt.setNUMBER(++columnCount, new NUMBER(obj.getSsID()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(obj.getSiteID()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(obj.getCiFlag()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(obj.getSaID()));
				prepStmt.setCHAR(++columnCount, new CHAR(obj.getPhaseID(), characterSet));
				prepStmt.setNUMBER(++columnCount, new NUMBER(obj.getRouteID()));
				prepStmt.setNUMBER(++columnCount, new NUMBER(obj.getSeqID()));
				actionDesc[i] = "Route=" + obj.getRouteID() + ",Seq=" + obj.getSeqID() + ",Time=" + obj.getTravelTime()
						+ ",Region=" + obj.getRegionName() + ",SS=" + obj.getSsID() + ",Site=" + obj.getSiteID()
						+ ",CI=" + obj.getCiFlag() + ",SA=" + obj.getSaID() + ",Phase=" + obj.getPhaseID();
				prepStmt.execute();
			}

		} catch (final SQLException sqle) {
			throw new TEMException("Error connecting to database:" + sqle.getMessage());
		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
				if (prepStmt != null) {
					prepStmt.close();
				}
				endLiveConnection(dbconnLive);
			} catch (final SQLException sqle) {
				LOG.error("SQLException in DataConfig.insertOrUpdateRouteObjectIntoDB(): " + sqle.getMessage());

			}
		}
	}

	public void deleteRouteObjectFromDB(final Vector vectObj, final int sqlstatus) throws TEMException {
		String routeid = "";
		String seqid = "";
		String sqlDelete = "";
		final String[] modelType = new String[vectObj.size()];
		final String[] modelID = new String[vectObj.size()];
		final String[] actionType = new String[vectObj.size()];
		final String[] actionDesc = new String[vectObj.size()];
		DBConnect dbconnLive = null;

		try {
			dbconnLive = establishLiveConnection();

			sqlDelete = "DELETE FROM DBO.ROUTE WHERE ";
			for (int i = 0; i < vectObj.size(); ++i) {
				final StringTokenizer tkKey = new StringTokenizer((String) vectObj.elementAt(i), "|");
				routeid = tkKey.nextToken();
				seqid = tkKey.nextToken();
				sqlDelete = sqlDelete + "(ROUTE_ID=" + routeid + " AND ";
				sqlDelete = sqlDelete + "SEQ_ID=" + seqid + ") OR ";
				modelType[i] = "ROUTE";
				modelID[i] = routeid;
				actionType[i] = "DEL_ROUOBJ";
				actionDesc[i] = String.valueOf(new StringBuffer("RouteID=").append(routeid).append(",SeqID=")
						.append(seqid));
			}
			sqlDelete = sqlDelete.substring(0, sqlDelete.length() - 4);
			LOG.debug("Deleting from DBO.ROUTE:" + sqlDelete);

			dbconnLive.executeUpdate(sqlDelete);

		} catch (final SQLException sqle) {
			throw new TEMException("Error connecting to database:" + sqle.getMessage());
		} finally {
			try {
				endLiveConnection(dbconnLive);
			} catch (final SQLException sqle) {
				LOG.error("SQLException in DataConfig.deleteRouteObjectFromDB(): " + sqle.getMessage());

			}
		}
	}

	public void deleteMsgCodeDescFromDB(final Vector vectObj, final int sqlstatus) throws TEMException {
		final String[] modelType = new String[vectObj.size()];
		final String[] modelID = new String[vectObj.size()];
		final String[] actionType = new String[vectObj.size()];
		final String[] actionDesc = new String[vectObj.size()];
		DBConnect dbconnLive = null;

		try {
			dbconnLive = establishLiveConnection();
			String sqlPrepared = "";
			sqlPrepared = "DELETE FROM DBO.EVENT_MSG_CODE WHERE MSG_CODE IN(";
			for (int i = 0; i < vectObj.size(); ++i) {
				final String key_Code = (String) vectObj.elementAt(i);
				sqlPrepared = sqlPrepared + key_Code + ", ";

				modelType[i] = "MSG_CODE";
				modelID[i] = key_Code;
				actionType[i] = "DEL_MSGCOD";
				actionDesc[i] = String.valueOf(new StringBuffer("CodeID=").append(key_Code));
			}
			sqlPrepared = sqlPrepared.substring(0, sqlPrepared.length() - 2);
			sqlPrepared = sqlPrepared + ")";
			LOG.debug("Deleting from DBO.EVENT_MSG_CODE:" + sqlPrepared);

			dbconnLive.executeUpdate(sqlPrepared);

		} catch (final SQLException sqle) {
			throw new TEMException("Error connecting to database:" + sqle.getMessage());
		} finally {
			try {
				endLiveConnection(dbconnLive);
			} catch (final SQLException sqle) {
				LOG.error("SQLException in DataConfig.deleteMsgCodeDescFromDB(): " + sqle.getMessage());
			}
		}
	}

	private void retrieveTableValues() {
		OracleResultSet resultSet = null;
		String code = "";
		String desc = "";
		String sqlStr = "";
		DBConnect dbconnLive = null;
		DBConnect dbconnHist = null;

		try {
			LOG.debug("DataConfig: Retrieving configuration data...");

			dbconnLive = establishLiveConnection();
			// dbconnHist = establishHistConnection();

			for (int i = 0; i < SQL_MAIN_QUERY.length; ++i) {
				sqlStr = SQL_MAIN_QUERY[i];
				resultSet = dbconnLive.executeQuery(sqlStr);

				// if (i == 13) {
				// resultSet = dbconnHist.executeQuery(sqlStr);
				// } else {
				// resultSet = dbconnLive.executeQuery(sqlStr);
				// }

				int cnt = 0;
				while (resultSet.next()) {
					int icode;
					switch (i) {
						case 0:
							final EwayInfo ewayinfo = new EwayInfo(resultSet.getCHAR("EWAY_LAB").stringValue().trim(),
									Float.parseFloat(resultSet.getNUMBER("EWAY_ERP").stringValue().trim()),
									Float.parseFloat(resultSet.getNUMBER("EWAY_SRP").stringValue().trim()));

							if ((!(ewayinfo.getName().equals("FCT"))) && (!(ewayinfo.getName().equals("KPE")))
									&& (!(ewayinfo.getName().equals("AYE"))) && (!(ewayinfo.getName().equals("BKE")))
									&& (!(ewayinfo.getName().equals("CTE"))) && (!(ewayinfo.getName().equals("ECP")))
									&& (!(ewayinfo.getName().equals("KJE"))) && (!(ewayinfo.getName().equals("PIE")))
									&& (!(ewayinfo.getName().equals("SLE"))) && (!(ewayinfo.getName().equals("TPE")))
									&& (!(ewayinfo.getName().equals("TUN"))) && (!(ewayinfo.getName().equals("MCE")))
									&& (!(ewayinfo.getName().equals("WVT"))) && (!(ewayinfo.getName().equals("SGT")))) { // YaoLi add "MCE" and "WVT", Tian add "SGT"
								throw new Exception(String.valueOf(new StringBuffer(
										"QUERY_EWAY_CONFIG_: Unknown eway name=").append(ewayinfo.getName()).append(
										". Please check DB for change or additions.")));
							}

							if (ewayinfo.getName().equalsIgnoreCase("TUN")) {
								ewayinfo.setIsTunnel(Boolean.TRUE);
							}

							ewayinfoVtr.addElement(ewayinfo);
						break;
						case 1:
							code = resultSet.getNUMBER("TYPE_ID").stringValue().trim();
							desc = resultSet.getCHAR("TYPE_DESC").stringValue().trim();
							icode = Integer.parseInt(code);

							if ((icode != 0) && (icode != 1) && (icode != 3) && (icode != 4) && (icode != 5)
									&& (icode != 7) && (icode != 8) && (icode != 9) && (icode != 11) && (icode != 14)
									&& (icode != 15) // added
									&& (icode != 16) // added
									&& (icode != 17) // added
							) {
								throw new Exception("QUERY_IR_TYPE: Unknown irtype=" + code
										+ ". Please check DB for change or additions");
							}
							this.irTypeTable.put(code, desc);
						break;
						case 2:
							code = resultSet.getNUMBER("LOC_TYPE_ID").stringValue().trim();
							desc = resultSet.getCHAR("LOC_TYPE_DESC").stringValue().trim();
							icode = Integer.parseInt(code);

							// STAN: added data integrity test for EA
							if ((icode != LOC_TYPE_OPEN_EWAY) && (icode != LOC_TYPE_TUNNEL)
									&& (icode != LOC_TYPE_ARTERIAL) && (icode != LOC_TYPE_EA)) {
								throw new Exception("QUERY_IR_LOC_TYPE: Unknown loctype=" + code
										+ ". Please check DB for change or additions.");
							}
							this.locTypeTable.put(code, desc);
						break;
						case 3:
							desc = resultSet.getCHAR("LOC_CODE_DESC").stringValue().trim();

							code = resultSet.getNUMBER("LOC_TYPE_ID").stringValue().trim()
									+ resultSet.getNUMBER("LOC_CODE_ID").stringValue().trim();

							this.locTypeCodeTable.put(code, desc);
						break;
						case 4:
							code = resultSet.getNUMBER("ACC_TYPE_ID").stringValue().trim();
							desc = resultSet.getCHAR("ACC_TYPE_DESC").stringValue().trim();
							this.accTypeTable.put(code, desc);
						break;
						case 5:
							code = resultSet.getNUMBER("RDWK_TYPE_ID").stringValue().trim();
							desc = resultSet.getCHAR("RDWK_TYPE_DESC").stringValue().trim();
							this.rdwkTable.put(code, desc);
						break;
						case 6:
							code = resultSet.getNUMBER("BREAKDOWN_TYPE_ID").stringValue().trim();
							desc = resultSet.getCHAR("BREAKDOWN_TYPE_DESC").stringValue().trim();
							this.breakdnTable.put(code, desc);
						break;
						case 7:
							code = resultSet.getNUMBER("OBSTACLE_TYPE_ID").stringValue().trim();
							desc = resultSet.getCHAR("OBSTACLE_TYPE_DESC").stringValue().trim();
							this.obstacleTable.put(code, desc);
						break;
						case 8:
							code = resultSet.getNUMBER("WEATHER_EVENT_ID").stringValue().trim();
							desc = resultSet.getCHAR("WEATHER_EVENT_DESC").stringValue().trim();
							this.weatherTable.put(code, desc);
						break;
						case 9:
							code = resultSet.getCHAR("LANE_BLOCKAGE_ID").stringValue().trim();
							desc = resultSet.getCHAR("LANE_BLOCKAGE_DESC").stringValue().trim();
							if ((!(code.equals("1"))) && (!(code.equals("2"))) && (!(code.equals("3")))
									&& (!(code.equals("4"))) && (!(code.equals("9")))) {
								throw new Exception("QUERY_IR_LANE_BLOCKAGE: Unknown laneblk=" + code
										+ ". Please check DB for change or additions.");
							}
							this.laneBlockageTable.put(code, desc);
						break;
						case 10:
							code = resultSet.getNUMBER("CODE_ID").stringValue().trim();
							desc = resultSet.getCHAR("CODE_DESC").stringValue().trim();
							this.vmsPicCodeTable.put(code, desc);
						break;
						case 11:
							final String objType = resultSet.getCHAR("OBJ_TYPE").stringValue().trim();
							final String rdName = resultSet.getCHAR("ROAD_NAME").stringValue().trim();
							final String dir = resultSet.getNUMBER("DIR").stringValue().trim();
							final String refPt = resultSet.getNUMBER("REF_POINT").stringValue().trim();
							String assoEnt = "";
							if (resultSet.getCHAR("ASSO_ENT") != null) {
								assoEnt = resultSet.getCHAR("ASSO_ENT").stringValue().trim();
							}
							String assoEway = "";
							if (resultSet.getCHAR("ASSO_EWAY") != null) {
								assoEway = resultSet.getCHAR("ASSO_EWAY").stringValue().trim();
							}
							code = resultSet.getCHAR("OBJ_ID").stringValue().trim();

							desc = String.valueOf(new StringBuffer(objType).append("|").append(rdName).append("|")
									.append(dir).append("|").append(refPt).append("|").append(assoEnt).append("|")
									.append(assoEway));

							if ((objType.equals("ENT")) || (objType.equals("EXI"))) {
								continue;
							}
							if (!(this.emasEqpInfo.containsKey(code))) {
								final Vector vtrEqpInfo = new Vector();
								vtrEqpInfo.addElement(desc);
								this.emasEqpInfo.put(code, vtrEqpInfo);
							}

							final Vector vtrEqpInfo = (Vector) this.emasEqpInfo.get(code);
							vtrEqpInfo.addElement(desc);
							this.emasEqpInfo.put(code, vtrEqpInfo);
						break;

						case 12:
							code = resultSet.getNUMBER("VERI_STATE_ID").stringValue().trim();
							desc = resultSet.getCHAR("VERI_STATE_DESC").stringValue().trim();
							icode = Integer.parseInt(code);
							if ((icode != 1) && (icode != 3) && (icode != 4)) {
								throw new Exception("QUERY_IR_VERIFY_STATUS: Unknown veristate=" + code
										+ ". Please check DB for change or additions.");
							}
							if (icode == 9) {
								throw new Exception("QUERY_IR_VERIFY_STATUS: veristate=" + code
										+ " conflict with TEM internal value= 9"
										+ " for VERIFY_STATE_FINISH. Please change codes.");
							}
							this.veriStateTable.put(code, desc);
						break;

						case 13:
							++cnt;
							code = String.valueOf(cnt);
							desc = resultSet.getCHAR(1).stringValue().trim();
							this.arterialCorridorTable.put(code, desc);
						break;

						case 14:
							code = resultSet.getNUMBER("MODEL_ID").stringValue().trim();
							final CHAR modeldesc2 = resultSet.getCHAR("MODEL_DESC");
							final String ewayFlag2 = resultSet.getNUMBER("EWAY_FLAG").stringValue().trim();
							if (modeldesc2 == null) {
								desc = " |" + ewayFlag2;
							} else {
								desc = modeldesc2.stringValue().trim() + "|" + ewayFlag2;
							}
							liveAidModelTable.put(code, desc);
						break;

						case 15:
							final String sysid = resultSet.getCHAR("SYS_ID").stringValue().trim();
							code = resultSet.getCHAR("CTRL_TYPE").stringValue().trim();
							desc = resultSet.getCHAR("COMMAND_DESC").stringValue().trim();

							if (sysid.equals("EMAS") || sysid.equals("EM")) {
								if (!TEMPpty.disabledExistingVMS && EquipmentType.TID.equalsIgnoreCase(code)
										|| !TEMPpty.disabledExistingVMS && EquipmentType.TTD.equalsIgnoreCase(code)
										|| !TEMPpty.disabledExistingVMS && EquipmentType.TSD.equalsIgnoreCase(code)
										|| !TEMPpty.disabledExistingVMS && EquipmentType.TMD.equalsIgnoreCase(code)
										|| !TEMPpty.disabledExistingVMS && EquipmentType.TED.equalsIgnoreCase(code)
										|| EquipmentType.LUS.equalsIgnoreCase(code)
										|| EquipmentType.TIP.equalsIgnoreCase(code)
										|| EquipmentType.TTP.equalsIgnoreCase(code)
										|| EquipmentType.TEP.equalsIgnoreCase(code)
										|| EquipmentType.TSP.equalsIgnoreCase(code)) {

									this.emasEqtCtrlTypeTable.put(code, desc);
								} else {
									throw new Exception("QUERY_IP_CTRTYPE: unknown ctrl type=".concat(String
											.valueOf(String.valueOf(code))));
								}
							} else if (sysid.equals("GL")) {
								if ((code.equals("CL")) || (code.equals("SP")) || (code.equals("LP"))
										|| (code.equals("OP")) || (code.equals("APS")) || (code.equals("GWR"))
										|| (code.equals("AL")) || (code.equals("DIVERSIONPLAN"))) {
									this.glideEqtCtrlTypeTable.put(code, desc);
								} else {
									throw new Exception("QUERY_IP_CTRTYPE: unknown ctrl type=".concat(String
											.valueOf(String.valueOf(code))));
								}
							} else if (sysid.equals("IT")) {
								if (!code.equals("FAX") && !code.equals("PAGE") && !code.equals("PHONE")) {
									throw new Exception("QUERY_IP_CTRTYPE: unknown ctrl type=".concat(String
											.valueOf(String.valueOf(code))));
								}
							} else if (sysid.equals("DL")) {
								continue;
							} else {
								throw new Exception("QUERY_IP_CTRTYPE: unknown sys id " + sysid);
							}
						break;

						case 16:
							code = resultSet.getNUMBER("VISIBILITY_ID").stringValue().trim();
							desc = resultSet.getCHAR("VISIBILITY_DESC").stringValue().trim();
							this.visibilityTable.put(code, desc);
							continue;
					}
				}
			}

			EwayInfo ewayTun = new EwayInfo();
			for (int i = 0; i < ewayinfoVtr.size(); ++i) {
				ewayTun = (EwayInfo) ewayinfoVtr.elementAt(i);
				if (ewayTun.getName().equals("TUN")) {
					break;
				}
			}

			for (int queryStr = 0; queryStr < SQL_EWAY_QUERY.length; ++queryStr) {

				final Iterator iter = ewayinfoVtr.iterator();

				while (iter.hasNext()) {
					final EwayInfo eway = (EwayInfo) iter.next();

					sqlStr = SQL_EWAY_QUERY[queryStr];

					sqlStr = sqlStr + "'" + eway.getName() + "'";

					if (queryStr == 2) {
						sqlStr = sqlStr + " ORDER BY KM_MARK DESC";
					} else if (queryStr == 3) {
						sqlStr = sqlStr + " ORDER BY KM_MARK ASC";
					}

					resultSet = dbconnLive.executeQuery(sqlStr);

					while (resultSet.next()) {
						float kilometer;
						int numlanes;

						switch (queryStr) {
							case 0:
								final String dir_id = resultSet.getNUMBER("DIR_ID").stringValue().trim();
								final String dir_desc = resultSet.getCHAR("DIR_DESC").stringValue().trim();
								eway.getDirDesc().put(dir_id, dir_desc);
							break;

							case 1:
								// LOG.debug("case 1_Executed the following sql string: " + sqlStr);
								final int dir = resultSet.getNUMBER("DIR").intValue();
								code = resultSet.getCHAR("OBJ_ID").stringValue().trim();
								final String type = resultSet.getCHAR("OBJ_TYPE").stringValue().trim();
								String slipdesc = resultSet.getCHAR("SLIP_DESC").stringValue().trim();
								final float ref = resultSet.getNUMBER("REF_POINT").floatValue();

								if (slipdesc == null) {
									slipdesc = "No slip desc";
								}

								if (type.equals("EXI")) {
									eway.setEwayEntExiIntoTbl(1, code, slipdesc, dir, ref);
								} else if (type.equals("ENT")) {
									eway.setEwayEntExiIntoTbl(2, code, slipdesc, dir, ref);
								}

							break;
							case 2:

								// LOG.debug("case 2_Executed the following sql string: " + sqlStr);
								kilometer = resultSet.getNUMBER("KM_MARK").floatValue();
								numlanes = resultSet.getNUMBER("NO_OF_LANE").intValue();

								eway.setLanenumDirInVtr(1, kilometer, numlanes);

								if ((!(eway.getName().equals("CTE")))
										|| (kilometer < Float.parseFloat(getMinMaxKmList("CTE", Boolean.TRUE)[0]))
										|| (kilometer > Float.parseFloat(getMinMaxKmList("CTE", Boolean.TRUE)[1]))) {
									continue;
								}
								ewayTun.setLanenumDirInVtr(1, kilometer, numlanes);

							break;

							case 3:
								// LOG.debug("case 3_Executed the following sql string: " + sqlStr);
								kilometer = resultSet.getNUMBER("KM_MARK").floatValue();
								numlanes = resultSet.getNUMBER("NO_OF_LANE").intValue();

								eway.setLanenumDirInVtr(2, kilometer, numlanes);

								if ((!(eway.getName().equals("CTE")))
										|| (kilometer < Float.parseFloat(getMinMaxKmList("CTE", Boolean.TRUE)[0]))
										|| (kilometer > Float.parseFloat(getMinMaxKmList("CTE", Boolean.TRUE)[1]))) {
									continue;
								}

								ewayTun.setLanenumDirInVtr(2, kilometer, numlanes);
							break;
						}

					}

				}

			}
			// ST 03/09/2010: added for RP147-EA
			setEaDataConfig();
			setEaJunctions();
			setEaEntExi();
		} catch (final Exception e) {
			LOG.error("Exception in DataConfig.retrieveTableValues(): sqlStr = " + sqlStr);
			LOG.error("Exception in DataConfig.retrieveTableValues(): " + e.getMessage(), e);

		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
				endLiveConnection(dbconnLive);
				endHistConnection(dbconnHist);
			} catch (final SQLException sqle) {
				LOG.error("Error closing connection:" + sqle.getMessage());
			}
		}

	}

	public String[] getEmptyList() {
		final String[] emptyStrArray = { "" };
		return emptyStrArray;
	}

	private String[] getAllCodes(final Hashtable table) {
		final String[] code = new String[table.size()];
		int index = 0;

		final Enumeration enumeration = table.keys();
		while (enumeration.hasMoreElements()) {
			code[index] = ((String) enumeration.nextElement());
			++index;
		}
		return code;
	}

	public String[] getAllCodes(final int list) {
		String[] retCode = getEmptyList();

		final Hashtable tempTable = getTable(list);
		if (tempTable != null) {
			int index = 0;

			retCode = new String[tempTable.size()];
			final Enumeration enumeration = tempTable.keys();

			while (enumeration.hasMoreElements()) {
				retCode[index] = ((String) enumeration.nextElement());
				++index;
			}

			return retCode;

		}

		LOG.error("DataConfig.getAllCodes(): no list found for list num: " + list);

		return retCode;
	}

	public String[] getAllDesc(final Hashtable table) {
		String[] retDesc = getEmptyList();

		if (table == null) {
			LOG.error("DataConfig.getAllDesc(): Table is null");

		} else {
			retDesc = getAllDescFromTable(table);
		}

		return retDesc;
	}

	public String[] getAllDesc(final int list) {
		String[] retDesc = getEmptyList();

		final Hashtable tempTable = getTable(list);

		if (tempTable == null) {
			LOG.error("DataConfig.getAllDesc(): Error with list num=" + list + ", No such list.");

		} else {
			retDesc = getAllDescFromTable(tempTable);
		}

		return retDesc;
	}

	private String[] getAllDescFromTable(final Hashtable table) {

		final String[] retDesc = new String[table.size()];

		final ArrayList arrList = new ArrayList(table.values());
		Collections.sort(arrList);
		for (int i = 0; i < arrList.size(); ++i) {
			retDesc[i] = ((String) arrList.get(i));
		}

		return retDesc;
	}

	public String[] getEwayDirDescList(final String eway) {
		EwayInfo ewayinfo;
		final Iterator iterator = ewayinfoVtr.iterator();
		do {
			if (!(iterator.hasNext())) {
				return getEmptyList();
			}
			ewayinfo = (EwayInfo) iterator.next();
		} while (!(ewayinfo.getName().equalsIgnoreCase(eway)));
		final Hashtable temptable = ewayinfo.getDirDesc();
		final Enumeration enum1 = temptable.elements();
		final String[] retStr = new String[temptable.size()];
		int index = 0;
		while (enum1.hasMoreElements()) {
			retStr[index] = ((String) enum1.nextElement());
			++index;
		}
		return retStr;

	}

	public String getCode(final String condition, final Hashtable hashTable) {
		String retCode = "";

		if (hashTable == null) {
			LOG.error("DataConfig.getCode(): Table is empty. ");

		} else {
			if (hashTable.containsValue(condition)) {
				String key;
				String obj;
				final Enumeration enumeration = hashTable.keys();
				do {
					if (!(enumeration.hasMoreElements())) {
						return retCode;
					}
					key = (String) enumeration.nextElement();
					obj = (String) hashTable.get(key);
				} while (!(condition.equals(obj)));
				retCode = key;
			} else {
				LOG.error("DataConfig.getCode(): Condition " + condition + " not found in table: "
						+ hashTable.toString());
			}
		}

		return retCode;
	}

	public String getCode(final String condition, final int list) {
		String retCode = "";

		final Hashtable tempTable = getTable(list);
		if (tempTable == null) {
			LOG.error("DataConfig.getCode(): Condition=" + condition + " Error with list num=" + list
					+ ", No such list.");

		} else {
			String key;
			String obj;
			final Enumeration enumeration = tempTable.keys();
			do {
				if (!(enumeration.hasMoreElements())) {
					return retCode;
				}
				key = (String) enumeration.nextElement();
				obj = (String) tempTable.get(key);
			} while (!(condition.equals(obj)));
			retCode = key;
		}
		return retCode;
	}

	/**
	 * Get reference point/slip road from exit name
	 * 
	 * @param code
	 *            - the exit name
	 * @param table
	 *            - the exit list
	 * @return
	 */
	public String getDesc(final String code, final Hashtable table) {
		String retDesc = "";

		if (table == null) {
			LOG.error("DataConfig.getDesc(): Table is empty for code=" + code);
		} else {
			if (table.containsKey(code.trim())) {
				retDesc = (String) table.get(code.trim());
			} else {
				LOG.error("DataConfig.getDesc(): Code= " + code + " not found in table");
			}
		}

		return retDesc;
	}

	public String getDesc(final String code, final int list) {
		String retStr = "";

		final Hashtable tempTable = getTable(list);
		if (tempTable == null) {
			LOG.error("DataConfig.getDesc(): Code=" + code + " Error with list num=" + list + ", No such list.");

		} else {
			if (tempTable.containsKey(code)) {
				retStr = (String) tempTable.get(code);
			} else {
				LOG.error("DataConfig.getDesc(): Code=" + code + " not found in list " + list);
			}
		}
		return retStr;
	}

	public int getCodeMax(final int table) {
		final Hashtable temptable = getTable(table);
		int max = 0;
		int key = 0;

		if (temptable == null) {
			LOG.error("DataConfig.getCodeMax(): No such table (null table).");
		} else {
			final Enumeration enumeration = temptable.keys();
			while (enumeration.hasMoreElements()) {
				key = Integer.parseInt((String) enumeration.nextElement());
				if (key > max) {
					max = key;
				}
			}
		}

		return max;
	}

	public int getCodeMin(final int table) {
		final Hashtable temptable = getTable(table);
		int min = 0;
		int key = 0;
		if (temptable == null) {
			LOG.error("DataConfig.getCodeMin(): Error with list num=" + table + ", No such list.");
		} else {
			final Enumeration enumeration = temptable.keys();
			while (enumeration.hasMoreElements()) {
				key = Integer.parseInt((String) enumeration.nextElement());
				if (key < min) {
					min = key;
				}
			}
		}

		return min;
	}

	public Hashtable getTable(final int tablenum) {
		String typeCode;
		int cpt;
		Vector vtrDesc;
		EwayInfo ewayinfo;
		int count2;
		Hashtable tempHashtable = null;

		String key = "";
		String desc = "";
		try {
			Enumeration enum1;
			Iterator iterator;
			int count1;
			switch (tablenum) {
				case 1:
					tempHashtable = this.irTypeTable;
				break;
				case 2:
					tempHashtable = this.accTypeTable;
				break;
				case 3:
					tempHashtable = this.obstacleTable;
				break;
				case 5:
					tempHashtable = this.breakdnTable;
				break;
				case 4:
					tempHashtable = this.rdwkTable;
				break;
				case 6:
					tempHashtable = this.weatherTable;
				break;
				case 31:
					tempHashtable = new Hashtable();
					tempHashtable.putAll(this.emasEqtCtrlTypeTable);
					tempHashtable.putAll(this.glideEqtCtrlTypeTable);

				break;
				case 29:
					tempHashtable = this.emasEqtCtrlTypeTable;

				break;
				case 30:
					tempHashtable = this.glideEqtCtrlTypeTable;

				break;
				case 7:
					tempHashtable = this.locTypeTable;
				break;
				case 17:
					tempHashtable = new Hashtable();
					enum1 = this.locTypeCodeTable.keys();
					while (enum1.hasMoreElements()) {
						typeCode = (String) enum1.nextElement();
						key = typeCode.substring(1, 2);
						String typeId = typeCode.substring(0, 1);

						if (Integer.parseInt(typeId) != 3) {
							if (Integer.parseInt(key) == 0) {
								desc = "Main";
							} else if (Integer.parseInt(key) == 1) {
								desc = "Exit";
							} else if (Integer.parseInt(key) == 2) {
								desc = "Entrance";
							} else {
								throw new Exception("Location code values inconsistent with DB");
							}
						} else {
							if (Integer.parseInt(key) == 0) {
								desc = "Main Corridor ";
							} else if (Integer.parseInt(key) == 1) {
								desc = "Connecting road";
							} else if (Integer.parseInt(key) == 2) {
								desc = "Leading road";
							} else if (Integer.parseInt(key) == 3) {
								desc = "Junction";
							} else if (Integer.parseInt(key) == 4) {
								desc = "Slip road entrance";

							} else if (Integer.parseInt(key) == 5) {
								desc = "Slip road exit";
							} else if (Integer.parseInt(key) == 6) {
								desc = "Direct Exit to Eway";
							} else if (Integer.parseInt(key) == 7) {
								desc = "Fly Over";
							} else if (Integer.parseInt(key) == 8) {
								desc = "Underpass";
							} else {
								throw new Exception("Location code values inconsistent with DB");
							}
						}

						tempHashtable.put(key, desc);
					}

				break;
				case 8:
					tempHashtable = this.locTypeCodeTable;
				break;
				case 9:
					tempHashtable = this.laneBlockageTable;
				break;
				case 10:
					tempHashtable = this.vmsPicCodeTable;
				break;
				case 25:
					tempHashtable = new Hashtable();
					for (cpt = 0; cpt < LUS_PIC_CODE.length; ++cpt) {
						key = Integer.toString(cpt);
						desc = LUS_PIC_CODE[cpt];
						tempHashtable.put(key, desc);
					}

				break;
				case 16:
					tempHashtable = new Hashtable();
					enum1 = this.emasEqpInfo.keys();
					while (enum1.hasMoreElements()) {
						key = (String) enum1.nextElement();
						vtrDesc = (Vector) this.emasEqpInfo.get(key);
						desc = (String) vtrDesc.firstElement();
						if (desc.startsWith("LUS")) {
							tempHashtable.put(key, desc);
						}
					}

				break;

				case 28:
					tempHashtable = new Hashtable();
					tempHashtable.put("EM", "EMAS");
					tempHashtable.put("GL", "GLIDE");

				break;
				case 12:
					tempHashtable = this.veriStateTable;

					tempHashtable.put(String.valueOf(9), "Finish");
				break;
				case 14:
					tempHashtable = testAidModelTable;
				break;
				case 15:
					tempHashtable = liveAidModelTable;
				break;
				case 19:
					count1 = 1;
					tempHashtable = new Hashtable();
					iterator = ewayinfoVtr.iterator();
					while (iterator.hasNext()) {
						ewayinfo = (EwayInfo) iterator.next();
						if (ewayinfo.getIsTunnel().equals(Boolean.FALSE)) {
							key = String.valueOf(count1);
						}

						desc = ewayinfo.getName();
						tempHashtable.put(key, desc);
						++count1;
					}
				break;
				case 20:
					count2 = 1;
					tempHashtable = new Hashtable();
					iterator = ewayinfoVtr.iterator();
					while (iterator.hasNext()) {
						ewayinfo = (EwayInfo) iterator.next();
						if (ewayinfo.getIsTunnel().equals(Boolean.TRUE)) {
							key = String.valueOf(count2);
						}
						desc = ewayinfo.getName();
						tempHashtable.put(key, desc);
						++count2;
					}
				break;
				case 13:
					tempHashtable = this.arterialCorridorTable;
				break;
				case 21:
					tempHashtable = new Hashtable();
					iterator = ewayinfoVtr.iterator();
					while (iterator.hasNext()) {
						ewayinfo = (EwayInfo) iterator.next();

						tempHashtable.putAll(ewayinfo.getSlipdescTblForEntExi(2, 1));
						tempHashtable.putAll(ewayinfo.getSlipdescTblForEntExi(2, 2));
					}

				break;
				case 22:
					tempHashtable = new Hashtable();
					iterator = ewayinfoVtr.iterator();
					while (iterator.hasNext()) {
						ewayinfo = (EwayInfo) iterator.next();

						tempHashtable.putAll(ewayinfo.getSlipdescTblForEntExi(1, 1));
						tempHashtable.putAll(ewayinfo.getSlipdescTblForEntExi(1, 2));
					}

				break;
				case 23:
					tempHashtable = new Hashtable();
					iterator = ewayinfoVtr.iterator();
					while (iterator.hasNext()) {
						ewayinfo = (EwayInfo) iterator.next();

						tempHashtable.putAll(ewayinfo.getRefPtTblForEntExi(2, 1));
						tempHashtable.putAll(ewayinfo.getRefPtTblForEntExi(2, 2));
					}
				break;
				case 24:
					tempHashtable = new Hashtable();
					iterator = ewayinfoVtr.iterator();
					while (iterator.hasNext()) {
						ewayinfo = (EwayInfo) iterator.next();

						tempHashtable.putAll(ewayinfo.getRefPtTblForEntExi(1, 1));
						tempHashtable.putAll(ewayinfo.getRefPtTblForEntExi(1, 2));
					}
				break;
				case 18:
					tempHashtable = new Hashtable();
					tempHashtable.put(String.valueOf(1), "FNode to TNode");
					tempHashtable.put(String.valueOf(2), "TNode to FNode");
				break;
				case 26:
					tempHashtable = new Hashtable();
					tempHashtable.put(String.valueOf(0), "Arterial");
					tempHashtable.put(String.valueOf(1), "Expressway");
				break;
				case 27:
					tempHashtable = new Hashtable();

					tempHashtable.put(String.valueOf(0), "Linear Scaling");
					tempHashtable.put(String.valueOf(1), "Normalise By Maximum");
				break;
				case 32:
					tempHashtable = this.visibilityTable;
				break;
				case 11:
				default:
					LOG.warn("Unknown hashtable type");
			}
		} catch (final Exception e) {
			LOG.error("DataConfig.getTable(): Error with list num=" + tablenum + ": " + e.getMessage(), e);
		}
		return tempHashtable;
	}

	public Hashtable getEwayEntExiSlipdesc(final String eway, final int dir, final int entexi, final Boolean isTunnel)
			throws TEMException {

		final EwayInfo ewayinfo = getEwayInfo(eway, isTunnel);

		final Hashtable tblSlip = ewayinfo.getSlipdescTblForEntExi(entexi, dir);

		return tblSlip;

	}

	public Hashtable getEwayDirDescTable(final String eway, final Boolean isTunnel) throws TEMException {

		final EwayInfo ewayinfo = getEwayInfo(eway, isTunnel);
		return ewayinfo.getDirDesc();

	}

	private DBConnect establishHistConnection() throws SQLException {
		DBConnect dbconnectHist = null;
		try {
			LOG.trace("Establishing Hist Connection");
			dbconnectHist = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLHist, TEMPpty.dbUserHist,
					TEMPpty.dbPasswordHist);
		} catch (final SQLException e) {
			LOG.error("Exception in DataConfig.establishHistConnection(): " + e.getMessage(), e);
			throw e;
		}
		return dbconnectHist;
	}

	private void endHistConnection(final DBConnect dbconnectHist) throws SQLException {
		try {
			LOG.trace("Ending Hist Connection");
			if (dbconnectHist == null) {
				return;
			}
			dbconnectHist.dbClose();
		} catch (final SQLException e) {
			LOG.error("Exception in DataConfig.endHistConnection(): " + e.getMessage(), e);
			throw e;
		}
	}

	private DBConnect establishLiveConnection() throws SQLException {
		DBConnect dbconnectLive = null;
		try {
			LOG.trace("Establishing Live Connection");
			dbconnectLive = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLLive, TEMPpty.dbUserLive,
					TEMPpty.dbPasswordLive);
		} catch (final SQLException e) {
			LOG.error("Exception in DataConfig.establishLiveConnection(): " + e.getMessage(), e);
			throw e;
		}
		return dbconnectLive;
	}

	private void endLiveConnection(final DBConnect dbconnectLive) throws SQLException {
		try {
			LOG.trace("Ending Live Connection");
			if (dbconnectLive == null) {
				return;
			}
			dbconnectLive.dbClose();
		} catch (final SQLException e) {
			LOG.error("Exception in DataConfig.endLiveConnection(): " + e.getMessage(), e);
			throw e;
		}
	}

	public String getEntExiKmMark(final String rdName, final int locType, final int locCode, final String locDetail,
			final int dir, final Boolean isTunnel) throws TEMException {

		final EwayInfo eway = getEwayInfo(rdName, isTunnel);

		if ((locType == LOC_TYPE_OPEN_EWAY) || (locType == LOC_TYPE_TUNNEL)) {
			String ref;

			if (locCode == 2) {
				ref = this.getDesc(locDetail.trim(), eway.getRefPtTblForEntExi(2, dir));
				return ref;
			}
			if (locCode == 1) {
				ref = this.getDesc(locDetail.trim(), eway.getRefPtTblForEntExi(1, dir));
				return ref;
			}
		}
		throw new TEMException(String.valueOf(new StringBuffer(
				"getEntExiKmMark(): Unable to retrieve the Km mark for: \nrdName: ").append(rdName).append("\n")
				.append("locType: ").append(locType).append("\n").append("locCode: ").append(locCode).append("\n")
				.append("locDetail: ").append(locDetail).append("\n").append("dir: ").append(dir).append("\n")
				.append("isTunnel: ").append(isTunnel).append("\n")));
	}

	private EwayInfo getEwayInfo(final String eway, final Boolean isTunnel) throws TEMException {

		final Iterator iter = ewayinfoVtr.iterator();
		EwayInfo ewayInfo;

		while (iter.hasNext()) {
			ewayInfo = (EwayInfo) iter.next();

			if (isTunnel.equals(Boolean.TRUE) && ExpresswayName.CTE.equals(eway)) {
				if (ExpresswayName.TUN.equals(ewayInfo.getName())) {
					return ewayInfo;
				}
			} else if (ewayInfo.getName().equals(eway)) {
				return ewayInfo;
			}
		}

		throw new TEMException("DataConfig.getEwayInfo(): Condition: " + eway + " , isTunnel? " + isTunnel
				+ " not found");

	}

	public int getCodeMaxForTypeDetail() {
		final int[] list = { 2, 4, 5, 6, 3 };

		int max = 0;
		int value = 0;

		for (int i = 0; i < list.length; ++i) {
			final Hashtable temptable = getTable(list[i]);
			final Enumeration enum1 = temptable.keys();
			while (enum1.hasMoreElements()) {
				try {
					value = Integer.parseInt((String) enum1.nextElement());
				} catch (final NumberFormatException nfe) {
					LOG.error("DataConfig.getCodeMaxForTypeDetail(): NumberFormatException " + nfe.getMessage(), nfe);
				}
				if (value > max) {
					max = value;
				}
			}
		}
		return max;
	}

	public String[] getEntExiCodeList(final String eway, final int dir, final int entexi, final Boolean isTunnel)
			throws TEMException {

		final Hashtable temptable = getEwayEntExiSlipdesc(eway, dir, entexi, isTunnel);
		return this.getAllCodes(temptable);

	}

	public String[] getEntExiNameList(final String eway, final int dir, final int entexi, final Boolean isTunnel)
			throws TEMException {

		final Hashtable temptable = getEwayEntExiSlipdesc(eway, dir, entexi, isTunnel);
		return this.getAllDesc(temptable);

	}

	public String[] getMinMaxKmList(final String eway, final Boolean isTunnel) throws TEMException {

		final EwayInfo ewayinfo = getEwayInfo(eway, isTunnel);
		final String[] retFloat = { "", "" };

		retFloat[0] = Float.toString(ewayinfo.getMinKm());
		retFloat[1] = Float.toString(ewayinfo.getMaxKM());

		return retFloat;

	}

	public String getEwayExiEntNumLanesInStr(final String eway, final String locdet, final Boolean isTunnel,
			final int dir, final float dnKmMark) throws Exception {
		String laneblock = "";
		int numlanes = 0;

		for (int i = 0; i < TEMPpty.laneBlockageSize; ++i) {
			laneblock = laneblock + "9";
		}
		final GeoDBConnStructure geoDBConn = new GeoDBConnStructure(TEMPpty.dbGISIPAddr, TEMPpty.dbGISServiceNo,
				TEMPpty.dbGISUserID, TEMPpty.dbGISPasswd, TEMPpty.dbGISIPAddr2, TEMPpty.dbGISServiceNo2,
				TEMPpty.dbGISUserID2, TEMPpty.dbGISPasswd2);

		geoDBConn.connect();
		final GeoLaneInfo geoInfo = new GeoLaneInfo(eway, locdet, dir, dnKmMark, geoDBConn);
		geoInfo.calculateGeoInfo();
		numlanes = geoInfo.getLaneNum();
		geoDBConn.disconnect();

		laneblock = laneblock.substring(0, laneblock.length() - numlanes);
		for (int k = 0; k < numlanes; ++k) {
			laneblock = laneblock + "1";
		}
		LOG.debug(String.valueOf(new StringBuffer("getEwayExiEntNumLanesInStr(): Eway=").append(eway).append(" dir=")
				.append(dir).append(" locdet=").append(locdet).append(" km=").append(dnKmMark).append(" numlanes=")
				.append(numlanes).append(" str=").append(laneblock)));
		return laneblock;
	}

	public String[] getMinMaxEwayExitEntKmList(final String eway, final String locdet, final int dir,
			final float dnKmMark) throws Exception {
		final String[] kmMinMax = { "", "" };
		double startkm = TEMPpty.notAppKm;
		double endkm = TEMPpty.notAppKm;

		final GeoDBConnStructure geoDBConn = new GeoDBConnStructure(TEMPpty.dbGISIPAddr, TEMPpty.dbGISServiceNo,
				TEMPpty.dbGISUserID, TEMPpty.dbGISPasswd, TEMPpty.dbGISIPAddr2, TEMPpty.dbGISServiceNo2,
				TEMPpty.dbGISUserID2, TEMPpty.dbGISPasswd2);

		geoDBConn.connect();
		final GeoLaneInfo geoInfo = new GeoLaneInfo(eway, locdet, dir, dnKmMark, geoDBConn);
		geoInfo.calculateStartEndKmMarks();
		startkm = geoInfo.getStartKM();
		endkm = geoInfo.getEndKM();

		if (startkm <= endkm) {
			kmMinMax[0] = String.valueOf(startkm);
			kmMinMax[1] = String.valueOf(endkm);
		} else {
			kmMinMax[0] = String.valueOf(endkm);
			kmMinMax[1] = String.valueOf(startkm);
		}
		geoDBConn.disconnect();
		LOG.debug(String.valueOf(new StringBuffer("getMinMaxEwayExitEntKmList(): Eway=").append(eway).append(" dir=")
				.append(dir).append(" LocDet=").append(locdet).append(" Min=").append(kmMinMax[0]).append(" Max=")
				.append(kmMinMax[1])));
		return kmMinMax;
	}

	public String getArtNumLanesInStr() throws TEMException {
		String laneblock = "";

		for (int i = 0; i < TEMPpty.laneBlockageSize; ++i) {
			laneblock = laneblock + "1";
		}
		LOG.trace("getArtNumLanesInStr(): laneblock=" + laneblock);
		return laneblock;
	}

	public String getEwayMainNumLanesInStr(final String eway, final Boolean isTunnel, final int dir,
			final float dnKmMark) throws TEMException {
		Vector vtrKmLane = new Vector();
		String laneblock = "";
		int numlanes = 0;
		float giskm = 0.0F;
		try {
			for (int i = 0; i < TEMPpty.laneBlockageSize; ++i) {
				if (i == 0) {
					laneblock = laneblock + "1";
				} else {
					laneblock = laneblock + "9";
				}
			}

			final EwayInfo ewayinfo = getEwayInfo(eway, isTunnel);
			if (dir == 1) {
				vtrKmLane = ewayinfo.getVtrLanenumDir1();
			} else if (dir == 2) {
				vtrKmLane = ewayinfo.getVtrLanenumDir2();
			}

			final StringTokenizer tk1 = new StringTokenizer((String) vtrKmLane.firstElement(), "|");
			tk1.nextToken();
			numlanes = Integer.parseInt(tk1.nextToken());

			for (int j = 0; j < vtrKmLane.size(); ++j) {
				final StringTokenizer tk2 = new StringTokenizer((String) vtrKmLane.elementAt(j), "|");
				giskm = Float.parseFloat(tk2.nextToken());
				if (dir == 1) {
					if (dnKmMark < giskm) {
						continue;
					}
					numlanes = Integer.parseInt(tk2.nextToken());
					break;
				}

				if ((dir != 2) || (dnKmMark > giskm)) {
					continue;
				}
				numlanes = Integer.parseInt(tk2.nextToken());
				break;
			}

			laneblock = laneblock.substring(0, laneblock.length() - numlanes);
			for (int k = 0; k < numlanes; ++k) {
				laneblock = laneblock + "1";
			}
			LOG.trace(String.valueOf(new StringBuffer("getEwayMainNumLanesInStr(): Eway=").append(eway).append(" dir=")
					.append(dir).append(" km=").append(dnKmMark).append(" numlanes=").append(numlanes).append(" str=")
					.append(laneblock)));
			return laneblock;
		} catch (final TEMException teme) {
			throw teme;
		}
	}

	public int getEwayNumLanes(final String eway, final Boolean isTunnel, final int dir, final float kmMark)
			throws TEMException {
		Vector vtrKmLane = new Vector();
		int numlanes = 0;
		float giskm = 0.0F;
		try {
			final EwayInfo ewayinfo = getEwayInfo(eway, isTunnel);
			if (dir == 1) {
				vtrKmLane = ewayinfo.getVtrLanenumDir1();
			} else if (dir == 2) {
				vtrKmLane = ewayinfo.getVtrLanenumDir2();
			}

			final StringTokenizer tk1 = new StringTokenizer((String) vtrKmLane.firstElement(), "|");
			tk1.nextToken();
			numlanes = Integer.parseInt(tk1.nextToken());

			for (int j = 0; j < vtrKmLane.size(); ++j) {
				final StringTokenizer tk2 = new StringTokenizer((String) vtrKmLane.elementAt(j), "|");
				giskm = Float.parseFloat(tk2.nextToken());
				if (dir == 1) {
					if (kmMark < giskm) {
						continue;
					}
					numlanes = Integer.parseInt(tk2.nextToken());
					break;
				}

				if ((dir != 2) || (kmMark > giskm)) {
					continue;
				}
				numlanes = Integer.parseInt(tk2.nextToken());
				break;
			}

			return numlanes;
		} catch (final TEMException teme) {
			throw teme;
		}
	}

	public boolean isLUSorTEDOnMainEway(final String eqtID) {
		final Vector vtr = (Vector) this.emasEqpInfo.get(eqtID);
		String desc = null;
		int count = 0;

		if (vtr != null) {
			desc = (String) vtr.firstElement();
			final StringTokenizer token = new StringTokenizer(desc, "|");

			count = token.countTokens();
		}

		return (count > 4);
	}

	public boolean isATunnel(final String ewayName) {
		boolean isTunnel = false;
		if (ewayName.equals("TUN")) {
			isTunnel = true;
		}
		return isTunnel;
	}

	public String[] getEMASEqtIDList(final String eqtType) {
		final Enumeration enum1 = this.emasEqpInfo.keys();
		final ArrayList arrList = new ArrayList();

		while (enum1.hasMoreElements()) {
			final String key = (String) enum1.nextElement();

			final Vector vtrObj = (Vector) this.emasEqpInfo.get(key);
			final String obj = (String) vtrObj.firstElement();

			if (obj.toUpperCase().startsWith(eqtType)) {
				arrList.add(key);
			}

		}

		Collections.sort(arrList);
		final String[] retStr = new String[arrList.size()];
		for (int i = 0; i < arrList.size(); ++i) {
			retStr[i] = ((String) arrList.get(i));
		}
		return retStr;
	}

	public String getEMASEqtCtrType(final String eqtID) {
		String type = "";
		if (this.emasEqpInfo.containsKey(eqtID)) {
			final Vector vtr = (Vector) this.emasEqpInfo.get(eqtID);
			final String desc = (String) vtr.firstElement();
			final StringTokenizer strTok = new StringTokenizer(desc, "|");
			type = strTok.nextToken();
		}
		LOG.debug("DataConfig.getEMASEqtCtrType(): EqtID=" + eqtID + " EqtCtrType=" + type);
		return type;
	}

	public String getEaEqtCtrType(final String eqtId) {
		String eaEqtCtrType = "";
		DBConnect dbconnLive = null;
		ResultSet result = null;

		try {
			if (this.eaEqtInfo.isEmpty()) {
				final String query = "SELECT OBJ_ID, OBJ_TYPE FROM EAC_OBJECT_LAYOUT ";
				String objId = "";
				String objType = "";
				dbconnLive = establishLiveConnection();
				result = dbconnLive.executeQuery(query);

				while (result.next()) {
					objId = result.getString("OBJ_ID");
					objType = result.getString("OBJ_TYPE");
					this.eaEqtInfo.put(objId, objType);
				}
			}
		} catch (SQLException sqlExc) {
			LOG.error("Exception in DataConfig.getEaEqtCtrType(): EqtId =" + eqtId);
		} finally {
			try {
				if (result != null) {
					result.close();
				}

				if (dbconnLive != null) {
					endLiveConnection(dbconnLive);
				}

			} catch (final SQLException sqle) {
				LOG.error("Error closing connection:" + sqle.getMessage());
			}
		}

		if (this.eaEqtInfo.containsKey(eqtId)) { // containsKey
			eaEqtCtrType = (String) this.eaEqtInfo.get(eqtId);
		}

		LOG.debug("DataConfig.getEaEqtCtrType(): EqtId=" + eqtId + " EqtCtrType=" + eaEqtCtrType);
		return eaEqtCtrType;
	}

	public Vector getEMASEqtInfo(final String eqtID) {
		Vector vtr = new Vector();
		// LOG.trace("Getting EqtID=" + eqtID + " from DataConfig.getEMASEqtInfo(): ");
		if (this.emasEqpInfo.containsKey(eqtID)) {
			vtr = (Vector) this.emasEqpInfo.get(eqtID);
		}
		// LOG.trace("DataConfig.getEMASEqtInfo(): EqtID=" + eqtID);
		return vtr;
	}

	public String getTypeDetail(final int type, final int type_detail) {
		int list_num = -1;
		String detail_desc = "";
		final String main_typedesc = dataConfig.getDesc(String.valueOf(type), 1);

		if (main_typedesc.equalsIgnoreCase("Accident")) {
			list_num = 2;
		} else if (main_typedesc.equalsIgnoreCase("Obstacle")) {
			list_num = 3;
		} else if (main_typedesc.equalsIgnoreCase("Roadwork")) {
			list_num = 4;
		} else if (main_typedesc.equalsIgnoreCase("Vehicle breakdown")) {
			list_num = 5;
		} else if (main_typedesc.equalsIgnoreCase("Weather")) {
			list_num = 6;
		} else {
			LOG.debug("No type detail found for type=" + type + " or type desc=" + main_typedesc);
		}
		if (list_num >= 0) {
			detail_desc = this.getDesc(String.valueOf(type_detail), list_num);
		}

		return detail_desc;
	}

	public String[] getFactsEwayDirList() {
		final String[] DIRARR = { String.valueOf(1), String.valueOf(2) };

		return DIRARR;
	}

	public String[] getFactsEwayObjTypeList() {
		final String[] TYPEARR = { "TID", "TTD", "TSD", "TED", "TMD", "LUS", "ENT", "EXI" };
		return TYPEARR;
	}

	public String[] getFactsEwayInhibitList() {
		final String[] INH = { "0", "1" };
		return INH;
	}

	public String[] getFactsRouteCIList() {
		final String[] ciList = { "0", "1" };
		return ciList;
	}

	public String[] getFactsRoutePhaseList() {
		final String[] PHASE = { "A", "B", "C", "D", "E", "F", "G" };
		return PHASE;
	}

	public Hashtable getEaRoadConfig() {
		return eaRoadConfig;
	}

	public Hashtable getEaEntExiDesc() {
		return eaEntExi;
	}

	public void setEaRoadConfig(Hashtable eaRoadConfig) {
		DataConfig.eaRoadConfig = eaRoadConfig;
	}

	public Hashtable getEaJunctions() {
		return eaJunctions;
	}

	public void setEaJunctions(Hashtable eaJunctions) {
		DataConfig.eaJunctions = eaJunctions;
	}

	public static String getDBDefinedRoadName(String roadName) {
		String newRdName = roadName;

		// combine the road name when a CN contains 2 different road names
		if (roadName.toUpperCase().equals("LOWER DELTA ROAD")) {
			newRdName = "KAMPONG BAHRU ROAD";
		}

		if (roadName.toUpperCase().equals("PATERSON ROAD")) {

			newRdName = "PATERSON HILL";

		}

		return newRdName;
	}

}