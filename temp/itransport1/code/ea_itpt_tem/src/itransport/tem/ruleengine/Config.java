package itransport.tem.ruleengine;

import java.lang.reflect.Field;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import oracle.jdbc.OracleResultSet;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.WordUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import ilog.rules.dbms.IlrDbDataSource;
import ilog.rules.engine.IlrRuleset;
import itransport.tem.common.Action;
import itransport.tem.common.AdjoiningEACRecord;
import itransport.tem.common.TEMEvent;
import itransport.tem.common.emas.EMASTemplate;
import itransport.tem.constants.EquipmentType;
import itransport.tem.constants.EventType;
import itransport.tem.constants.ExpresswayName;
import itransport.tem.constants.LocationCode;
import itransport.tem.constants.LocationType;
import itransport.tem.constants.PicSize;
import itransport.tem.db.DBConnect;
import itransport.tem.ime.TEMException;
import itransport.tem.ruleengine.db.DbSource;
import itransport.tem.ruleengine.db.EaJunctionDesc;
import itransport.tem.ruleengine.db.EaObject;
import itransport.tem.ruleengine.db.EaObjectSelection;
import itransport.tem.ruleengine.db.EaRoadConfig;
import itransport.tem.ruleengine.db.EaRoadConfigSelection;
import itransport.tem.ruleengine.db.EwayObject;
import itransport.tem.ruleengine.db.EwayObjectSelection;
import itransport.tem.ruleengine.db.PicCode;
import itransport.tem.ruleengine.db.PicCodeSelection;
import itransport.tem.ruleengine.emas.LUSSignDetail;
import itransport.tem.ruleengine.emas.TEDSignDetail;
import itransport.tem.ruleengine.emas.VMSMsgProcessor;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;
import itransport.tem.utils.VMSTemplateConfig;
import itransport.utils.StringUtil;

public class Config {
	private static final Log LOG = LogFactory.getLog(Config.class);

	private static DataConfig dataConfig = DataConfig.getDataConfig();
	private static VMSTemplateConfig vmsTemplateConfig = VMSTemplateConfig.getVmsTemplateConfig();

	public final static int[][] MUL_EVENT_SET = { { 29, 79 } };

	public static final String TMD_GROUP = "antmd_vs25,antmd_vs30|antmd_vs55,antmd_vs50|antmd_vs10,antmd_vs15|antmd_vs80";
	// EMAS Enhancement
	// public static final String TIP_GROUP =
	// "abted_vs31,abted_vs32,abted_vs33,antmd_vs30|abted_vs21,abted_vs22,abted_vs23,abted_vs24,antmd_vs15|abted_vs81,abted_vs82,abted_vs83,antmd_vs80|abted_vs61,abted_vs62,abted_vs63,antmd_vs55";
	public static final String TIP_GROUP = "tbtip_711003,tatip_711005|tbtip_711009,tatip_711011|tbtip_711010,tatip_711008|tbtip_711006,tatip_711004|tatip_711007,atip_711005|tatip_711004,tatip_711002|tatip_711013,tatip_711011|tatip_711008";

	public static final String TUNNEL_NAME_CS = "CHIN SWEE TUNNEL";
	public static final String TUNNEL_NAME_KJ = "KG JAVA TUNNEL";

	public static String ewayNameArray[] = { ExpresswayName.AYE, ExpresswayName.BKE, ExpresswayName.CTE,
			ExpresswayName.ECP, ExpresswayName.KJE, ExpresswayName.KPE, ExpresswayName.PIE, ExpresswayName.SLE,
			ExpresswayName.TPE };

	private IlrDbDataSource dbSource;
	private int numOfLane = 0;
	private Vector pictogramList;
	// public Hashtable irTypeTable = new Hashtable();
	// public Hashtable roadworkSubtypeTable = new Hashtable();
	// public Hashtable obstacleSubtypeTable = new Hashtable();

	private TEMEventDetail dnStreamIR = null;
	private float queue;
	private int tidCount;
	private int exitCount;
	private int adjTIDCount;
	private int adjExitCount;
	private int tidCount2;
	private int exitCount2;
	private int adjTIDCount2;
	private int adjExitCount2;
	private float alertZoneLength;
	private float alertZoneLengthExit;
	private float massiveJamLength;
	private float lastObjectRefPoint = 99999.0F;
	private String exitA = "NULL";
	private String exitB = "NULL";
	private String exitD = "NULL";
	private String exitA2 = "NULL";
	private String exitB2 = "NULL";
	private String exitD2 = "NULL";

	// YL added for EA full graphic
	private String exitLD = "";
	private String exitLU = "";
	private String exitRD = "";
	private String exitRU = "";
	private String exitLD2 = "";
	private String exitLU2 = "";
	private String exitRD2 = "";
	private String exitRU2 = "";

	private String exitLULine1 = "";
	private String exitLULine2 = "";
	private String exitRULine1 = "";
	private String exitRULine2 = "";

	private String exitBLine1 = "";
	private String exitBLine2 = "";

	private String eventRoadName = "";
	private String eventRoadNameLine1 = "";
	private String eventRoadNameLine2 = "";

	private String eventRoadNameEvent2 = "";
	private String eventRoadNameLine1Event2 = "";
	private String eventRoadNameLine2Event2 = "";

	private String multiExit1 = "";
	private String multiExit2 = "";

	private float multiExit2km = 0.0F;

	private String multiFoUpAtGrade = "";
	private int isMultiFoUpAtGrade = 0;
	private float multiFoUpAtGradeQLength = 0.0F;

	private int isOrrSpecialLoc = 0;
	private int isNotActivatedVms = 0;

	private String refRoadDir = "";

	private String refRoadLine = ""; // for RVMS
	private String refRoadLine1 = ""; // for RVMS
	private String refRoadLine2 = ""; // for RVMS

	private String refRoadJamTo = "";
	private String refRoadJamToLine1 = ""; // for RVMS
	private String refRoadJamToLine2 = ""; // for RVMS

	private String refRoadAftLine = ""; // for RVMS
	private String refRoadAftLine1 = ""; // for RVMS
	private String refRoadAftLine2 = ""; // for RVMS

	// for multiple events event No. 2

	private String refRoadLineEvent2 = "";
	private String refRoadLine1Event2 = "";
	private String refRoadLine2Event2 = "";

	private String refRoadJamToEvent2 = "";
	private String refRoadJamToLine1Event2 = "";
	private String refRoadJamToLine2Event2 = "";

	private String refRoadAftLineEvent2 = "";
	private String refRoadAftLine1Event2 = "";
	private String refRoadAftLine2Event2 = "";

	private String refRoadDirEvent2 = "";

	private String refRoadDirMultipleIr = "";

	private String leftRefRoadForCvms = ""; // for CVMS
	private String rightRefRoadForCvms = ""; // for CVMS

	private String refRoadNameForCnLr = "";

	private String refRoadNameForCnLrLine1 = "";
	private String refRoadNameForCnLrLine2 = "";

	private String upRefRoadNameForCnLr = "";
	private float upRefRoadNameForCnLrKm = 0.0F;
	private float CnLrAvmsKm = 0.0F;

	private int isAtGradeRoad = 0;

	private int noOfRefForAG = 0; // number of reference road name displayed on
	// the VMS
	// either 1 or 2, for AVMS in Alert Zone and
	// Guide Zone (no jam)

	private String eaDisplayType = ""; // to decide text display or full graphic
	// display

	private float exitLDkm = 0.0F;
	private float exitLUkm = 0.0F;
	private float exitRDkm = 0.0F;
	private float exitRUkm = 0.0F;

	private float exitLD2km = 0.0F;
	private float exitLU2km = 0.0F;
	private float exitRD2km = 0.0F;
	private float exitRU2km = 0.0F;

	private int stickPicCode = 0;
	private int eventPicCode = 0;
	private int laneMergePicCode = 0;

	private String locDesc = "";

	private int isNoLaneIsBlocked = 0;
	private int isNoLaneIsBlockedEvent2 = 0;

	// end of YL adding

	private static String exitD1 = "NULL";
	private String adjEwayExitD = "NULL";
	private float exitARef = 0.0F;
	private float exitBRef = 0.0F;
	private float exitDRef = 0.0F;
	private float exitARef2 = 0.0F;
	private float exitBRef2 = 0.0F;
	private float exitDRef2 = 0.0F;
	private static float exitD1Ref = 0.0F;

	private String exitALoc = "";
	private String exitAObj = "";
	private String exitBObj = "";
	private String exitDObj = "";
	private String exitA2Obj = "";
	private String exitB2Obj = "";
	private String exitD2Obj = "";

	private float lastExitReferenceKm;
	private float affectedTSDRange = 0.0F;
	private float affectedTSDRange2 = 0.0F;
	private float dnDistOfAt = 0.0F;
	private float upDistOfAt = 0.0F;
	private String[] eventATorAFTInfoArray = { "", "" };
	private final String[] eventUpToInfoArray = { "", "" };

	private float endPointOfAlertZone = -1.0F;
	private float endPointOfAlertZone2 = -1.0F;

	private float lusRedZoneLength = 0.0F;
	private float lusWarningZoneLength = 0.0F;
	private float firstLUSRefPoint = 0.0F;
	private final float[] firstLUSRefPointArray = new float[3];
	private float lusRangeWhenShoulder = 0.0F;

	// added by YaoLi for WVT Tunnel
	private float lusWsvRedZoneLength = 0.0F;
	private float lusWsvWarningZoneLength = 0.0F;
	// end of adding

	private int expandRedAmberLUSFlag = -1;

	public static float kjTunnelMax = -99.0F;
	public static float kjTunnelMin = -99.0F;
	public static float csTunnelMax = -99.0F;
	public static float csTunnelMin = -99.0F;
	private int redZoneLUSNum;
	private int clLimMax = 0;
	private int clLimMin = 0;
	private int spLimMax = 0;
	private float deltaCycleLength;
	private int deltaSPValue;
	private int deltaSPValueNonCI;
	private int minSPforStretchPhase;
	private int minSPforOtherPhases;
	private Hashtable lockStatusTable = new Hashtable();
	private TEMEvent mainEwayTEMEvent;
	private float queueOnMainEway;
	private int flagOfFirstTIDBefA = -1;
	private float flagOfIRnearExitToAdjEway = 0;
	private int countForTMDPairing = 0;
	private String event1ATorAFTInfoArray[] = { "", "", "" };
	private String event2ATorAFTInfoArray[] = { "", "", "" };
	private int flagOfAffectingKPE = 0;

	private String colorString = "";
	private static final String EA_LINE_DELIMITER = TEMPpty.msgLineDelimiter;
	public static final String congEndPt = "13";

	private int linkingScenarioNo = 0;

	// ST december: added for RP147-EA
	private float eaMassiveJamLength;

	private boolean tipInBetween = false;
	
	// Added by Su @20170202 IT/16/10000556 to get correct getMergePicCode
	private String event1LaneBlockage = ""; 
	private String event2LaneBlockage = "";

	private final VMSMsgProcessor vmsMsgProcessor = new VMSMsgProcessor();

	public Config() {

		try {
			kjTunnelMax = Float.parseFloat(dataConfig.getEntExiKmMark(ExpresswayName.TUN, DataConfig.LOC_TYPE_TUNNEL,
					1, "kbexi_tunnkgjava", 1, Boolean.TRUE));

			kjTunnelMin = Float.parseFloat(dataConfig.getEntExiKmMark(ExpresswayName.TUN, DataConfig.LOC_TYPE_TUNNEL,
					1, "kbexi_tunskgjava", 2, Boolean.TRUE));

			csTunnelMax = Float.parseFloat(dataConfig.getEntExiKmMark(ExpresswayName.TUN, DataConfig.LOC_TYPE_TUNNEL,
					1, "kbexi_tunnchinswee", 1, Boolean.TRUE));

			csTunnelMin = Float.parseFloat(dataConfig.getEntExiKmMark(ExpresswayName.TUN, DataConfig.LOC_TYPE_TUNNEL,
					1, "kbexi_tunschinswee", 2, Boolean.TRUE));
		} catch (final TEMException ex) {
			LOG.error("TEMException in Config(): " + ex.getMessage(), ex);
		} catch (final NumberFormatException ex) {
			LOG.error("NumberFormatException in Config(): " + ex.getMessage(), ex);
		}
	}

	public static final Vector getTMDList() {
		final Vector output = new Vector();
		final StringTokenizer st1 = new StringTokenizer(TMD_GROUP, "|");
		while (st1.hasMoreElements()) {
			final String oneGroup = st1.nextToken();
			final StringTokenizer st2 = new StringTokenizer(oneGroup, ",");
			while (st2.hasMoreElements()) {
				output.add(st2.nextElement());
			}
		}
		return output;
	}

	public final void ewayInitialize() {
		try {
			vmsMsgProcessor.initialize();

			if (this.dbSource == null) {
				this.dbSource = new DbSource().getDbSource();
			} else if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}

			// this.irTypeTable = IRType.loadObjectTable(this.dbSource, new IRTypeSelection(), true);

			// this.roadworkSubtypeTable = RoadworkType.loadObjectTable(this.dbSource, new RoadworkTypeSelection(),
			// true);

			// this.obstacleSubtypeTable = ObstacleType.loadObjectTable(this.dbSource, new ObstacleTypeSelection(),
			// true);

			this.pictogramList = new Vector();
			this.pictogramList = PicCode.loadObjects(this.dbSource, new PicCodeSelection(), true);
			LOG.debug("ewayInitialize. Pictogram list count=" + this.pictogramList.size());
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				this.dbSource.disconnect();
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
	}

	public final IlrRuleset getRuleset(final String fileName) {
		final IlrRuleset ruleset = new IlrRuleset();
		final boolean parsed = ruleset.parseFileName(fileName);
		if (!(parsed)) {
			LOG.error("Parsing not OK. \nRuleEngine program terminates."
					+ "\nPlease inform Knowledge Engineers to check the rulesets");

		}

		return ruleset;
	}

	public final int isTotalClosure(final TEMEvent event) {

		int out = -1;
		char[] laneBlock = new char[11];
		laneBlock = event.getLaneBlockage().toCharArray();

		// Main carriageway
		if (event.getLocCode() == LocationCode.EWAY_MAIN_CARRIAGEWAY
				|| event.getLocType() == LocationType.EMAS_ARTERIAL) {
			// Lane 4-10 blocked
			if ((laneBlock[4] != '1') && (laneBlock[5] != '1') && (laneBlock[6] != '1')
					&& (laneBlock[7] != '1') && (laneBlock[8] != '1')
					&& (laneBlock[9] != '1') && (laneBlock[10] != '1')) {

				out = 1;
			} else {
				out = 0;
			}

		} else if ((((event.getLocCode() == 1) || (event.getLocCode() == 2)))
				&& (this.isTunnelGISRange(event.getDnPointKm()) == 1)) {

			if ((laneBlock[9] != '1') && (laneBlock[9] != '9') && (laneBlock[10] != '1')) {
				out = 1;
			} else {
				out = 0;
			}

		} else if ((((event.getLocCode() == 1) || (event.getLocCode() == 2)))
				&& (this.isTunnelGISRange(event.getDnPointKm()) == 0)) {

			if (laneBlock[10] == '2') {
				out = 0;
			} else if (laneBlock[10] == '3') {
				out = 1;
			}
		}

		return out;
	}

	public final int getClosureStatus(final TEMEventDetail event) {
		int out = -1;
		char[] laneBlock = new char[11];
		laneBlock = event.getLaneBlockage().toCharArray();
		int eventNo = event.getMultiEventType();
		
		boolean moveToShoulder = false;
		if ((((event.getType() == EventType.ACCIDENT) || (event.getType() == EventType.OBSTACLE)))
				&& (event.getWreckageRemovalTime() > 0)) {
			// Accident or Obstacle
			moveToShoulder = true;
		}

		// STAN: add condition on EA
		if (event.getLocType() != LocationType.ARTERIAL_ROAD) {
			// Tunnel or open Expressway

			if (event.getLocType() == LocationType.EMAS_ARTERIAL) {
				// EA to distinguish a junction IR and normal linked IR

				if (event.getLocCode() == LocationCode.EA_MAIN_CORRIDOR
						|| event.getLocCode() == LocationCode.EA_CONNECTING_ROAD
						|| event.getLocCode() == LocationCode.EA_LEADING_ROAD
						|| event.getLocCode() == LocationCode.EA_JUNCTION) {

					// Main carriageway
					if ((laneBlock[4] != '2') && (laneBlock[5] != '2') && (laneBlock[6] != '2')
							&& (laneBlock[7] != '2') && (laneBlock[8] != '2')
							&& (laneBlock[9] != '2') && (laneBlock[10] != '2')) {

						if (eventNo != 2) {
							this.setIsNoLaneIsBlocked(event, 1);
						} else {
							this.setIsNoLaneIsBlockedEvent2(event, 1);
						}
					}
				}
			}

			if (event.getType() == 56) {
				out = 0;
			}
			
			// Tian He added for SGT
			if(event.getRoadName().equalsIgnoreCase("SGT")){
				if(event.getLocDetail().equalsIgnoreCase("sgttn_sgw")){
					if ((laneBlock[9] != '1') && (laneBlock[10] != '1')) {
						out = 1;
					} else {
						out = 0;
					}
				}else if(event.getLocDetail().equalsIgnoreCase("sgttn_sgl")){
					if (laneBlock[10] != '1') {
						out = 1;
					} else {
						out = 0;
					}
				}else if(event.getLocDetail().equalsIgnoreCase("sgttn_sgk")){
					if (laneBlock[10] != '1') {
						out = 1;
					} else {
						out = 0;
					}
				}else{
					out = 0;
				}
			}
			// YL added for WVT
			else if (event.getRoadName().equals(ExpresswayName.WVT)) {
				if ((laneBlock[9] != '1') && (laneBlock[10] != '1') && !moveToShoulder) {
					out = 1;
				} else {
					out = 0;
				}
			} else if (event.getLocCode() == LocationCode.EA_MAIN_CORRIDOR
					|| event.getLocCode() == LocationCode.EA_CONNECTING_ROAD
					|| event.getLocCode() == LocationCode.EA_LEADING_ROAD
					|| event.getLocCode() == LocationCode.EA_JUNCTION) {

				// Main carriageway
				if ((laneBlock[4] != '1') &&  (laneBlock[5] != '1') && (laneBlock[6] != '1')
						&& (laneBlock[7] != '1') && (laneBlock[8] != '1')
						&& (laneBlock[9] != '1') && (laneBlock[10] != '1')) {
					out = 1;
				} else {
					out = 0;
				}
			}

			// YL Debug for Flyover and Underpass on EA
			else if ((event.getLocType() == LocationType.EMAS_ARTERIAL)
					&& ((event.getLocCode() == LocationCode.EA_FLY_OVER) || (event.getLocCode() == LocationCode.EA_UNDERPASS))) {
				if ((laneBlock[8] != '1') && (laneBlock[9] != '1') && (laneBlock[10] != '1')) {
					out = 1;
				} else {
					out = 0;
				}
			}

			else if ((laneBlock[9] != '9') && (laneBlock[10] != '9')) {
				// Entrance of Exit
				if ((laneBlock[9] != '1') && (laneBlock[10] != '1')) {
					// Blocked or unused
					out = 1;
				} else {
					out = 0;
				}

			} else if ((laneBlock[9] == '2') || (laneBlock[10] == '2') || (laneBlock[9] == '3')
					|| (laneBlock[10] == '3')) {
				// Lane 9-10 closed
				out = 1;
			} else {
				out = 0;
			}
		}

		return out;
	}

	public final void setTIPInBetween(final TEMEventDetail event1, final TEMEventDetail event2) {
		this.tipInBetween = false;

		if (!event1.getRoadName().equals(event2.getRoadName()) || event1.getDir() != event2.getDir()) {
			LOG.debug("setTIPInBetween::Event1(IrId=" + event1.getIrId() + " Road=" + event1.getRoadName()
					+ " Direction=" + event1.getDir() + ") Event2(IrId=" + event2.getIrId() + " Road="
					+ event2.getRoadName() + " Direction=" + event2.getDir() + ")");
		}

		String roadName = event1.getRoadName();
		int dir = event1.getDir();
		String objType = "TIP";
		float minValue = Math.min(event1.getDnPointKm(), event2.getDnPointKm());
		float maxValue = Math.max(event1.getDnPointKm(), event2.getDnPointKm());
		DBConnect dbLive = null;
		OracleResultSet rs = null;
		String sql_string = "";

		try {
			dbLive = DBConnect.getLiveConnection();
			sql_string = "SELECT COUNT(*) COUNT FROM EWAY_LAYOUT WHERE REF_POINT BETWEEN " + minValue + " AND "
					+ maxValue + " AND DIR = " + dir + " AND ROAD_NAME = '" + roadName + "' AND OBJ_TYPE = '" + objType
					+ "'";
			LOG.debug("setTIPInBetween::Query=" + sql_string);
			rs = dbLive.executeQuery(sql_string);
			if (rs.next()) {
				int count = rs.getInt(1);
				LOG.debug("setTIPInBetween::" + count + " " + objType + " on " + roadName + " between " + minValue
						+ " and " + maxValue);

				if (count > 0) {
					this.tipInBetween = true;
				}
			}
		} catch (SQLException e) {
			LOG.error("SQLException on setTIPInBetween " + e.getMessage(), e);
		} catch (Exception e) {
			LOG.error("Exception on setTIPInBetween::" + e.getMessage(), e);
		} finally {
			try {
				if (rs != null) {
					rs.close();
				}
				dbLive.dbClose();
			} catch (SQLException e) {
				LOG.error("setTIPInBetween::Failed to close DB connection.");
			}
		}
	}

	public final boolean hasTIPInBetween() {
		return this.tipInBetween;
	}

	public final int isTotalClosureOnMainCarrageway(final char[] laneBlockageInfo) {
		int out = -1;

		if ((laneBlockageInfo[4] != '1') && (laneBlockageInfo[5] != '1') && (laneBlockageInfo[6] != '1')
				&& (laneBlockageInfo[7] != '1') && (laneBlockageInfo[8] != '1')
				&& (laneBlockageInfo[9] != '1') && (laneBlockageInfo[10] != '1')) {
			out = 1;
		} else {
			out = 0;
		}

		return out;
	}
	
	public static final int isOnlyOnShoulder(final TEMEvent event) {
		char[] laneBlock = new char[11];
		laneBlock = event.getLaneBlockage().toCharArray();

		boolean moveToShoulder = false;
		boolean isShoulderBlocked;
		boolean isOtherLanesAllNotBlocked = true;

		if ((((event.getType() == EventType.ACCIDENT) || (event.getType() == EventType.OBSTACLE)))
				&& (event.getWreckageRemovalTime() > 0)) {
			// Accident or Obstacle
			moveToShoulder = true;
		}
		
		// check if shoulder is blocked
		if (laneBlock[0] == '1' || laneBlock[0] == '9') {
			isShoulderBlocked = false;
		} else {
			isShoulderBlocked = true;
		}
		
		// check if all other lanes are not blocked
		for (int i=1; i<laneBlock.length;i++) {
			boolean isLaneBlocked = laneBlock[i] != '1' && laneBlock[i] != '9';
			if (isLaneBlocked) {
				isOtherLanesAllNotBlocked = false;
				break;
			}
		}
		
		if ((isShoulderBlocked && isOtherLanesAllNotBlocked) || moveToShoulder) {
			return 1;
		} else {
			return 0;
		}
	}
	public static final int isOnShoulder(final TEMEvent event) {
		char[] laneBlock = new char[11];
		laneBlock = event.getLaneBlockage().toCharArray();

		boolean timeToShoulder = false;

		if ((((event.getType() == EventType.ACCIDENT) || (event.getType() == EventType.OBSTACLE)))
				&& (event.getWreckageRemovalTime() > 0)) {
			// Accident or Obstacle
			timeToShoulder = true;
		}

		if ((laneBlock[0] == '1' || laneBlock[0] == '9') && !timeToShoulder) {
			return 0;
		} else {
			return 1;
		}
	}	
	
	public final int moveToShoulder(final TEMEvent event) {
		if ((((event.getType() == EventType.ACCIDENT) || (event.getType() == EventType.OBSTACLE)))
				&& (event.getWreckageRemovalTime() > 0)) {
			// Accident or Obstacle
			return 1;
		} else {
			return 0;
		}
	}

	public final int getTotalNumberOfLane(final TEMEvent event) {
		String temp = "not found";
		temp = event.getLaneBlockage().substring(4, 11);

		final char[] tempChar = temp.toCharArray();
		int nbLanes = 0;

		for (int i = 0; i < tempChar.length; ++i) {
			if (tempChar[i] != '9') {
				++nbLanes;
			}
		}
		return nbLanes;
	}
	
	// Added by Su @20170202 IT/16/10000556 to get correct getMergePicCode
	public final int getTotalNumberOfLane(final String laneBlockage) {
		String temp = "not found";
		temp = laneBlockage.substring(4, 11);

		final char[] tempChar = temp.toCharArray();
		int nbLanes = 0;

		for (int i = 0; i < tempChar.length; ++i) {
			if (tempChar[i] != '9') {
				++nbLanes;
			}
		}
		return nbLanes;
	}

	public final int atAftReferencedExitIsEway() {
		boolean out = false;
		final String ataftReferencedExit = getReferedAtAftExit();

		for (int i = 0; i < ewayNameArray.length; ++i) {
			if (ataftReferencedExit.startsWith(ewayNameArray[i])) {
				out = true;
			}
		}

		if (out) {
			return 1;
		} else {
			return 0;
		}
	}

	public final float getAlertZoneLength(final TEMEventDetail event) {
		float out = -1.0F;

		if ((event.getLocType() == LocationType.EXPRESSWAY) || (event.getLocType() == LocationType.TUNNEL)) {
			// Open expressway or tunnel

			if (event.getLocCode() == 0) {
				// Main carriageway
				if (event.getType() == EventType.ROAD_BLOCK) {
					// Road block
					out = 0.0F;
				} else {
					out = TEMPpty.alertZoneLengthMainWay;
				}
			} else if (event.getLocCode() == 1) {// Exit
				if (event.getType() == EventType.ROAD_BLOCK) {// Road block
					out = 0.0F;
				} else if (event.getQLength() < 1.0E-004F) {
					out = getAlertZoneLengthExit();
				} else {
					out = TEMPpty.alertZoneLengthMainWay;
				}
			}
		}

		return out;
	}

	public final void setEndPointOfAlertZone(final TEMEventDetail event1, final TEMEventDetail event2) {
		int dir = -99;
		final int dir1 = event1.getDir();
		final int dir2 = event2.getDir();

		if (dir1 != dir2) {
			LOG.debug("two events with different directions are linked and cause problem");
		} else {
			dir = dir1;
		}

		final float dnPoint1 = event1.getDnPointKm();
		final float dnPoint2 = event2.getDnPointKm();
		final float azl_1 = this.getAlertZoneLength(event1);
		final float azl_2 = this.getAlertZoneLength(event2);

		if (dir == 1) {
			this.endPointOfAlertZone = Math.min(dnPoint1 - azl_1, dnPoint2 - azl_2);
		} else {
			this.endPointOfAlertZone = Math.max(dnPoint1 + azl_1, dnPoint2 + azl_2);
		}
	}

	public final void setEndPointOfAlertZone(final TEMEventDetail evnt) {
		final int dir = evnt.getDir();
		final float dnPoint = evnt.getDnPointKm();

		if (dir == 1) {
			this.endPointOfAlertZone = (dnPoint - this.getAlertZoneLength(evnt));
		} else {
			this.endPointOfAlertZone = (dnPoint + this.getAlertZoneLength(evnt));
		}
	}

	public final void setEndPointOfAlertZone(final Vector eventVec) {
		if (eventVec.size() != 0) {
			if (eventVec.size() == 1) {
				final TEMEventDetail evnt = (TEMEventDetail) eventVec.elementAt(0);

				setEndPointOfAlertZone(evnt);
			} else {
				if (eventVec.size() != 2) {
					return;
				}

				final TEMEventDetail evt1 = (TEMEventDetail) eventVec.elementAt(0);
				final TEMEventDetail evt2 = (TEMEventDetail) eventVec.elementAt(1);

				setEndPointOfAlertZone(evt1, evt2);
			}
		}
	}

	public final float getEndPointOfAlertZone() {
		return this.endPointOfAlertZone;
	}

	public final float getEndPointOfAlertZone2() {
		return this.endPointOfAlertZone2;
	}

	public final String getJamString(final float qLength) {
		String out = "";

		if (qLength <= TEMPpty.alertZoneLengthMainCarriage) {
			out = "HEAVY TRAFFIC";
		} else if ((qLength <= TEMPpty.massJamLength) && (qLength > TEMPpty.alertZoneLengthMainCarriage)) {
			out = "JAM";
		} else if (qLength > TEMPpty.massJamLength) {
			out = "MASSIVE JAM";
		}
		return out;

	}

	public final float getQueue() {
		return this.queue;
	}

	public final int getTIDCount() {
		return this.tidCount;
	}

	public final int getTIDCount2() {
		return this.tidCount2;
	}

	public final int getExitCount() {
		return this.exitCount;
	}

	public final int getExitCount2() {
		return this.exitCount2;
	}

	public final float getAlertZoneLength() {
		return this.alertZoneLength;
	}

	public final float getAlertZoneLengthExit() {
		return this.alertZoneLengthExit;
	}

	public final void setAlertZoneLengthExit(final float AZLExit) {
		this.alertZoneLengthExit = AZLExit;
	}

	public final int getAdjTIDCount() {
		return this.adjTIDCount;
	}

	public final int getAdjTIDCount2() {
		return this.adjTIDCount2;
	}

	public final int getAdjExitCount() {
		return this.adjExitCount;
	}

	public final int getAdjExitCount2() {
		return this.adjExitCount2;
	}

	public final void setCount(final int TIDCount, final int exitCount, final int adjTIDCount, final int adjExitCount) {
		this.tidCount = TIDCount;
		this.exitCount = exitCount;
		this.adjTIDCount = adjTIDCount;
		this.adjExitCount = adjExitCount;
	}

	public final void setCount2(final int TIDCount, final int exitCount, final int adjTIDCount, final int adjExitCount) {
		this.tidCount2 = TIDCount;
		this.exitCount2 = exitCount;
		this.adjTIDCount2 = adjTIDCount;
		this.adjExitCount2 = adjExitCount;
	}

	public final void setAlertZoneLength(final float _AlertZoneLength) {
		this.alertZoneLength = _AlertZoneLength;
	}

	public final void setFinalAlertZoneLength(final TEMEventDetail event) {
		if ((event.getLocType() == LocationType.EXPRESSWAY) || (event.getLocType() == LocationType.TUNNEL)) {
			// Open Expressway or Tunnel
			if (event.getLocCode() == 0) {
				// Main Carriage way
				if (event.getType() == EventType.HEAVY_TRAFFIC) {
					// Slow traffic
					setAlertZoneLength(0.0F);
				} else {
					setAlertZoneLength(TEMPpty.alertZoneLengthMainCarriage);
				}
			} else if (event.getLocCode() == 1) {
				// Exit
				if (event.getType() == EventType.HEAVY_TRAFFIC) {
					// Slow traffic
					setAlertZoneLength(0.0F);
				} else if (event.getQLength() < 1.0E-004F) {
					setAlertZoneLength(TEMPpty.alertZoneLengthExit);
				} else {
					setAlertZoneLength(TEMPpty.alertZoneLengthMainCarriage);
				}
			}
		}
	}

	public final void setMassiveJamLength(final float _MassiveJamLength) {
		this.massiveJamLength = _MassiveJamLength;
	}

	public final void setLastObjectRefPoint(final float _LastObjectRef_point) {
		this.lastObjectRefPoint = _LastObjectRef_point;
	}

	public final void setQueue(final int _Dir, final float _Ref_point, final float _Congt_end_point) {
		if (_Dir == 1) {
			this.queue = (_Ref_point - _Congt_end_point);
		} else {
			this.queue = (_Congt_end_point - _Ref_point);
		}
	}

	public final float getMassiveJamLength() {
		return this.massiveJamLength;
	}

	public void setEaMassiveJamLength(float eaMassiveJamLength) {
		this.eaMassiveJamLength = eaMassiveJamLength;
	}

	public float getEaMassiveJamLength() {
		return eaMassiveJamLength;
	}

	public final float getLastObjectRefPoint() {
		return this.lastObjectRefPoint;
	}

	public final void setQueue(final float _Queue) {
		this.queue = _Queue;
	}

	public final float getDnDistOfAt() {
		return this.dnDistOfAt;
	}

	public final void setDnDistOfAt(final float dnDistOfAt) {
		this.dnDistOfAt = dnDistOfAt;
	}

	public final float getUpDistOfAt() {
		return this.upDistOfAt;
	}

	public final void setUpDistOfAt(final float upDistOfAt) {
		this.upDistOfAt = upDistOfAt;
	}

	public final String getExitWithoutDirection(final String exitName) {
		final char[] ch = exitName.toCharArray();
		final StringBuffer out = new StringBuffer(ch.length);
		for (int i = 0; (i < ch.length) && (ch[i] != '('); ++i) {
			out.append(ch[i]);
		}

		return out.toString();
	}

	public final String getEventType(final int k) {
		// String result = null;
		// try {
		// result = this.irTypeTable.get(new Integer(k)).toString().toUpperCase();
		// } catch (final Exception e) {
		// LOG.error("getEventType(): " + e.getMessage(), e);
		// }
		// return result;

		return vmsMsgProcessor.getEventType(k);
	}

	/**
	 * Formatted the event type description to be in short form due due to the line length constraint.
	 * 
	 * @return the short form event type description
	 */
	public final String getEventTypeDetailEE(final int k, final int m) {
		String result = this.getEventTypeDetail(k, m);

		if ("Unattended Vehicle".equalsIgnoreCase(result) || "Vehicle breakdown".equalsIgnoreCase(result)) {
			result = "VEH BREAKDOWN";
		}

		result = WordUtils.capitalizeFully(result);
		return result;
	}

	public final String getEventTypeDetail(final int k, final int m) {
		return vmsMsgProcessor.getEventTypeDetail(k, m);
	}

	// public final String getEventTypeDetail(final int k, final int m) {
	// String type = "";
	//
	// if (k == 1) {
	// if (m < 0) {
	// type = "";
	// } else if (this.roadworkSubtypeTable.containsKey(new Integer(m))) {
	// type = this.roadworkSubtypeTable.get(new Integer(m)).toString().toUpperCase();
	// }
	//
	// } else if (k == 5) {
	// if (m < 0) {
	// type = "";
	// } else if (this.obstacleSubtypeTable.containsKey(new Integer(m))) {
	// type = this.obstacleSubtypeTable.get(new Integer(m)).toString().toUpperCase();
	// }
	//
	// } else {
	// type = getEventType(k);
	// }
	//
	// return getTypeForVMSDisplay(k, type);
	// }

	public final String getTypeForVMSDisplay(final int k, final String rawType) {
		// String result = rawType;
		//
		// if (k == 1) {
		// if ("LANE MARKING".equalsIgnoreCase(rawType)) {
		// result = "ROAD WORKS";
		// } else if ("MAINTENANCE WORK".equalsIgnoreCase(rawType)) {
		// result = "WORKS";
		// } else if ("OTHERS".equalsIgnoreCase(rawType)) {
		// result = "ROAD WORKS";
		// } else if ("REPAIR WORKS".equalsIgnoreCase(rawType)) {
		// result = "WORKS";
		// } else if ("".equalsIgnoreCase(rawType.trim())) {
		// result = "ROAD WORKS";
		// }
		//
		// } else if (k == 5) {
		// if ("OTHERS".equalsIgnoreCase(rawType)) {
		// result = "OBJECT";
		// } else if ("".equalsIgnoreCase(rawType.trim())) {
		// result = "OBJECT";
		// }
		// }
		//
		// return result;

		return vmsMsgProcessor.getTypeForVMSDisplay(k, rawType);
	}

	public final String getEwayDirEE(final int dir, final String road_name) {
		return capitalizeEEExitName(getEwayDir(dir, road_name));
	}

	public final String getEwayDir(final int dir, final String road_name) {
		String ewayDir = "not defined";

		if (ExpresswayName.PIE.equals(road_name.trim())) {
			if (dir == 1) {
				ewayDir = "TUAS";
			} else if (dir == 2) {
				ewayDir = "CHANGI";
			}
		}

		if ((ExpresswayName.CTE.equals(road_name.trim()) || ExpresswayName.TUN.equals(road_name.trim()))) {
			if (dir == 1) {
				ewayDir = ExpresswayName.SLE;
			} else if (dir == 2) {
				ewayDir = ExpresswayName.AYE;
			}
		}

		if (ExpresswayName.AYE.equals(road_name.trim())) {
			if (dir == 1) {
				ewayDir = "TUAS";
			} else if (dir == 2) {
				// changed previously was 'ECP'
				ewayDir = ExpresswayName.MCE;
			}
		}

		if (ExpresswayName.BKE.equals(road_name.trim())) {
			if (dir == 1) {
				ewayDir = "W'LANDS";
			} else if (dir == 2) {
				ewayDir = ExpresswayName.PIE;
			}
		}

		if (ExpresswayName.ECP.equals(road_name.trim())) {
			if (dir == 1) {
				// changed previously was 'AYE'
				ewayDir = "CITY";
			} else if (dir == 2) {
				ewayDir = "CHANGI";
			}
		}

		if (ExpresswayName.KJE.equals(road_name.trim())) {
			if (dir == 1) {
				ewayDir = ExpresswayName.PIE;
			} else if (dir == 2) {
				ewayDir = ExpresswayName.BKE;
			}
		}

		if (ExpresswayName.SLE.equals(road_name.trim())) {
			if (dir == 1) {
				ewayDir = ExpresswayName.BKE;
			} else if (dir == 2) {
				ewayDir = ExpresswayName.CTE;
			}
		}

		if (ExpresswayName.TPE.equals(road_name.trim())) {
			if (dir == 1) {
				ewayDir = ExpresswayName.SLE;
			} else if (dir == 2) {
				ewayDir = ExpresswayName.PIE;
			}
		}

		if (ExpresswayName.KPE.equals(road_name.trim())) {
			if (dir == 1) {
				ewayDir = ExpresswayName.TPE;
			} else if (dir == 2) {
				ewayDir = ExpresswayName.ECP;
			}
		}

		if (ExpresswayName.MCE.equals(road_name.trim())) {
			if (dir == 1) {
				ewayDir = ExpresswayName.ECP;
			} else if (dir == 2) {
				ewayDir = ExpresswayName.AYE;
			}
		}

		return ewayDir;
	}

	public final String getEaDirEE(final int dir, final String roadName) {
		return capitalizeEEExitName(getEaDir(dir, roadName));
	}

	public final String getEaDir(final int dir, final String roadName) {
		// YL - added final TEMEventDetail event to get event loc info
		String eaDir = null;
		String key = StringUtils.upperCase(roadName) + "|" + dir + "|" + locDesc;

		// LOG.trace("yl2222_key====" + key);

		EaRoadConfig eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfig().get(key);
		if (eaRdConf != null) {
			eaDir = eaRdConf.getDirName();
		}
		if(eaDir==null){
			eaRdConf = ((EaRoadConfig) dataConfig.getEaRoadConfigWithEacId().get(StringUtils.upperCase(roadName) + "|" + dir + "|EAC"));
			if (eaRdConf != null) {
				eaDir = eaRdConf.getDirName();
			}
		}
		if(eaDir==null){
			eaRdConf = ((EaRoadConfig) dataConfig.getEaRoadConfigWithEacId().get(StringUtils.upperCase(roadName) + "|" + dir + "|FO"));
			if (eaRdConf != null) {
				eaDir = eaRdConf.getDirName();
			}
		}
		if(eaDir==null){
			eaRdConf = ((EaRoadConfig) dataConfig.getEaRoadConfigWithEacId().get(StringUtils.upperCase(roadName) + "|" + dir + "|UP"));
			if (eaRdConf != null) {
				eaDir = eaRdConf.getDirName();
			}
		}
		if(eaDir==null){
			eaDir = "";
		}
		return eaDir;
	}

	// WangDa modified to fix Lornie Road bug
	public final String getEaDir(final int dir, final String roadName, final String eacId) {
		String eaDir = null;
		String key = StringUtils.upperCase(roadName) + "|" + dir + "|" + locDesc + "|" + eacId;

		// LOG.trace("yl2222_key====" + key);
		EaRoadConfig eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfigWithEacId().get(key);
		
		// by Tian He on 2014/09/15
		//    	added because the EaDir is no longer fixed for dynamically changing proposing location. 
		//    	(Mainly because of CN RVNS/CVMS will propose Heavy Traffic location based on the connecting road name
		// 		not the incident location)
		// 		Since the location might be different from IR ID, if incident on UP/FO, the direction name might 
		// 		not be successfully fetching if we only use the IR locDesc...
		// 		Added this condition here to tried to work around this issue...
		if(eaRdConf==null && (locDesc.equalsIgnoreCase("UP") || locDesc.equalsIgnoreCase("FO")))
		{
			String EACkey = StringUtils.upperCase(roadName) + "|" + dir + "|EAC|" + eacId;
			eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfigWithEacId().get(EACkey);
		}
		if(eaRdConf==null && (locDesc.equalsIgnoreCase("EAC")))
		{
			if(eaRdConf==null)
			{
				String FOkey = StringUtils.upperCase(roadName) + "|" + dir + "|FO|" + eacId;
				eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfigWithEacId().get(FOkey);
			}
			if(eaRdConf==null)
			{
				String UPkey = StringUtils.upperCase(roadName) + "|" + dir + "|UP|" + eacId;
				eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfigWithEacId().get(UPkey);
			}
		}
		
		if (eaRdConf != null) {
			eaDir = eaRdConf.getDirName();
		}
		if(eaDir==null){
			eaRdConf = ((EaRoadConfig) dataConfig.getEaRoadConfigWithEacId().get(StringUtils.upperCase(roadName) + "|" + dir + "|EAC|" + eacId));
			if (eaRdConf != null) {
				eaDir = eaRdConf.getDirName();
			}
		}
		if(eaDir==null){
			eaRdConf = ((EaRoadConfig) dataConfig.getEaRoadConfigWithEacId().get(StringUtils.upperCase(roadName) + "|" + dir + "|FO|" + eacId));
			if (eaRdConf != null) {
				eaDir = eaRdConf.getDirName();
			}
		}
		if(eaDir==null){
			eaRdConf = ((EaRoadConfig) dataConfig.getEaRoadConfigWithEacId().get(StringUtils.upperCase(roadName) + "|" + dir + "|UP|" + eacId));
			if (eaRdConf != null) {
				eaDir = eaRdConf.getDirName();
			}
		}
		if(eaDir==null){
			eaDir = getEaDir(dir, roadName);
		}
		if(eaDir==null){
			eaDir = "";
		}
		
		LOG.trace("The direction name of "+roadName+" @ EAC_"+eacId+"km (dir="+dir+") is " + eaDir);

		return eaDir;
	}

	public final String getEaJunctionNameShort(final String roadName, final int dir, final float refPoint) {
		String jctName = null;
		String key = StringUtils.upperCase(roadName) + "|" + dir + "|" + refPoint;
		EaJunctionDesc eaJct = (EaJunctionDesc) dataConfig.getEaJunctions().get(key);
		if (eaJct != null) {
			jctName = eaJct.getJunctionNameShort();
		}
		return jctName;
	}

	public int getPicCode(String eqtID, TEMEventDetail event) {
		return EwayObject.getPicCode(eqtID, event);
	}

	public int getAdjEwayPicCode(String eqtID, TEMEventDetail event) {
		return EwayObject.getAdjEwayPicCode(eqtID, event);
	}

	public final int getPicCodeID(final int totalLaneNumber, final int[] problemLane) {
		int picCodeID = 999;

		String laneStatus = "";

		final String[] desc = new String[totalLaneNumber];
		for (int i = 0; i < totalLaneNumber; ++i) {
			desc[i] = "A";
		}

		for (int j = 0; j < problemLane.length; ++j) {
			if (problemLane[j] != 0) {
				desc[(totalLaneNumber - problemLane[j])] = "R";
			}
		}

		for (int i = 0; i < totalLaneNumber; ++i) {
			laneStatus = laneStatus + desc[i];
		}

		// YL
		// LOG.trace("yl0000_laneStatus= " + laneStatus);

		if (laneStatus.equals("AARAA")) {
			picCodeID = 24;
		}
		if (laneStatus.equals("RAA")) {
			picCodeID = 10;
		}
		if (laneStatus.equals("RAAA")) {
			picCodeID = 11;
		}
		if (laneStatus.equals("AAR")) {
			picCodeID = 12;
		}
		if (laneStatus.equals("AAAR")) {
			picCodeID = 13;
		}
		if (laneStatus.equals("RRA")) {
			picCodeID = 14;
		}
		if (laneStatus.equals("RRAA")) {
			picCodeID = 15;
		}
		if (laneStatus.equals("ARR")) {
			picCodeID = 16;
		}
		if (laneStatus.equals("AARR")) {
			picCodeID = 17;
		}
		if (laneStatus.equals("RRRA")) {
			picCodeID = 18;
		}
		if (laneStatus.equals("ARRR")) {
			picCodeID = 19;
		}
		if (laneStatus.equals("RAAAA")) {
			picCodeID = 22;
		}
		if (laneStatus.equals("ARAAA")) {
			picCodeID = 23;
		}
		if (laneStatus.equals("AAARA")) {
			picCodeID = 25;
		}
		if (laneStatus.equals("AAAAR")) {
			picCodeID = 26;
		}
		if (laneStatus.equals("AARRA")) {
			picCodeID = 27;
		}
		if (laneStatus.equals("AARRR")) {
			picCodeID = 38;
		}
		if (laneStatus.equals("RRAR")) {
			picCodeID = 45;
		}
		if (laneStatus.equals("RARR")) {
			picCodeID = 46;
		}
		if (laneStatus.equals("RARA")) {
			picCodeID = 47;
		}
		if (laneStatus.equals("RAR")) {
			picCodeID = 48;
		}
		if (laneStatus.equals("RAAR")) {
			picCodeID = 49;
		}
		if (laneStatus.equals("AARA")) {
			picCodeID = 50;
		}
		if (laneStatus.equals("ARA")) {
			picCodeID = 51;
		}
		if (laneStatus.equals("ARAA")) {
			picCodeID = 52;
		}
		if (laneStatus.equals("ARAR")) {
			picCodeID = 53;
		}
		if (laneStatus.equals("ARRA")) {
			picCodeID = 54;
		}

		for (int i = 0; i < this.pictogramList.size(); ++i) {
			if (!(((PicCode) this.pictogramList.elementAt(i)).getCodeDesc().equals(laneStatus))) {
				continue;
			}
			picCodeID = ((PicCode) this.pictogramList.elementAt(i)).getCodeID();
		}

		return picCodeID;
	}

	public final int getMergePicCode(final int totalLaneNumber, final int[] problemLane, final int eventTypeCode,
			final int eventSubTypeCode, final int forDifferentEventTypes, final String systemId, final String picSize) {
		// LOG.debug("getMergePicCode. LaneNumber - [" + totalLaneNumber + "], ProbLane Count - [" + problemLane.length
		// + "], EventTypeCode - [" + eventTypeCode + "], SubTypeCode - [" + eventSubTypeCode
		// + "], DiffEventType -[" + forDifferentEventTypes + "], SystemId - [" + systemId + "], PicSize - ["
		// + picSize + "]");
		return getMergePicCode(totalLaneNumber, problemLane, eventTypeCode, eventSubTypeCode, forDifferentEventTypes,
				systemId, picSize, null);
	}

	public final int getMergePicCode(final int totalLaneNumber, final int[] problemLane, final int eventTypeCode,
			final int eventSubTypeCode, final int forDifferentEventTypes, final String systemId, final String picSize,
			final String eqptType) {
		int picCodeID = 999;
		String laneStatus = "";

		final String[] desc = new String[totalLaneNumber];
		for (int i = 0; i < totalLaneNumber; ++i) {
			desc[i] = "A";
		}

		for (int j = 0; j < problemLane.length; ++j) {
			if (problemLane[j] != 0) {
				desc[(totalLaneNumber - problemLane[j])] = "R";
			}
		}

		for (int i = 0; i < totalLaneNumber; ++i) {
			laneStatus = laneStatus + desc[i];
		}

		// LOG.debug("getMergePicCode. LaneNumber - [" + totalLaneNumber + "], ProbLane Count - [" + problemLane.length
		// + "], EventTypeCode - [" + eventTypeCode + "], SubTypeCode - [" + eventSubTypeCode
		// + "], DiffEventType - [" + forDifferentEventTypes + "], SystemId - [" + systemId + "], PicSize - ["
		// + picSize + "], EqtType - [" + eqptType + "], LanStatus - [" + laneStatus + "]");

		if (laneStatus.equals("AR") && systemId.equalsIgnoreCase("EA")) {
			picCodeID = 534; // EA
		}

		if (laneStatus.equals("RA") && systemId.equalsIgnoreCase("EA")) {
			picCodeID = 535; // EA
		}

		if (laneStatus.equals("AARAA")) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 24;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 563;
			}
		}

		if (laneStatus.equals("RAA")) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 10;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 547;
			}
		}

		if (laneStatus.equals("RAAA")) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 11;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 555;
			}
		}

		if (laneStatus.equals("AAR")) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 12;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 542;
				// LOG.trace("picCodeID---" + picCodeID);
			}
		}

		if (laneStatus.equals("AAAR")) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 13;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 548;
			}
		}

		if (laneStatus.equals("RRA")) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 14;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 546;
			}
		}

		if (laneStatus.equals("RRAA")) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 15;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 554;
			}
		}

		if (laneStatus.equals("ARR")) {

			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 16;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 543;
			}
		}

		if (laneStatus.equals("AARR")) {

			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 17;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 549;
			}
		}

		if (laneStatus.equals("RRRA")) {

			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 18;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 553;
			}
		}

		if (laneStatus.equals("ARRR")) {

			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 19;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 550;
			}
		}

		if (laneStatus.equals("RAAAA")) {

			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 22;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 565;
			}
		}

		if (laneStatus.equals("ARAAA")) {

			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 23;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 564;
			}
		}

		if (laneStatus.equals("AAARA")) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 25;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 562;
			}
		}

		if (laneStatus.equals("AAAAR")) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 26;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 561;
			}
		}

		if (laneStatus.equals("AARRA")) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 27;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 566;
			}
		}

		if (laneStatus.equals("AARRR")) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 38;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 567;
			}
		}

		if (laneStatus.equals("RRAR")) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 45;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 552;
			}
		}

		if (laneStatus.equals("RARR")) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 46;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 551;
			}
		}

		if (laneStatus.equals("RARA")) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 47;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 556;
			}
		}

		if (laneStatus.equals("RAR")) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 48;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 544;
			}
		}

		if (laneStatus.equals("RAAR")) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 49;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 557;
			}
		}

		if (laneStatus.equals("AARA")) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 50;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 558;
			}
		}

		if (laneStatus.equals("ARA")) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 51;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 545;
			}
		}

		if (laneStatus.equals("ARAA")) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 52;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 559;
			}
		}

		if (laneStatus.equals("ARAR")) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 53;
			}
			if (systemId.equalsIgnoreCase("EA")) {

			}
		}

		if (laneStatus.equals("ARRA")) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 54;
			}
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 560;
			}
		}

		if (laneStatus.equals("AAARR")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 568;
			}
		}

		if (laneStatus.equals("ARRRR")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 569;
			}
		}

		if (laneStatus.equals("ARRAA")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 570;
			}
		}

		if (laneStatus.equals("ARRRA")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 571;
			}
		}

		if (laneStatus.equals("ARRAR")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 572;
			}
		}

		if (laneStatus.equals("ARAAR")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 573;
			}
		}

		if (laneStatus.equals("RAAAR")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 574;
			}
		}

		if (laneStatus.equals("RARAA")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 575;
			}
		}

		if (laneStatus.equals("RARRA")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 576;
			}
		}

		if (laneStatus.equals("RAARR")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 577;
			}
		}

		if (laneStatus.equals("RAARA")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 578;
			}
		}

		if (laneStatus.equals("RARAR")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 579;
			}
		}

		if (laneStatus.equals("AARAR")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 580;
			}
		}

		if (laneStatus.equals("RARRR")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 581;
			}
		}

		if (laneStatus.equals("RRARR")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 582;
			}
		}

		if (laneStatus.equals("RRRAR")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 583;
			}
		}

		if (laneStatus.equals("RRRRA")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 584;
			}
		}

		if (laneStatus.equals("RARAR")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 585;
			}
		}

		if (laneStatus.equals("ARARR")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 586;
			}
		}

		if (laneStatus.equals("RRAAA")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 587;
			}
		}

		if (laneStatus.equals("RRAAR")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 588;
			}
		}

		if (laneStatus.equals("RRARA")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 589;
			}
		}

		if (laneStatus.equals("RRRAA")) {
			if (systemId.equalsIgnoreCase("EA")) {
				picCodeID = 590;
			}
		}

		if (laneStatus.equals("AAAAAR")) {
			picCodeID = 591;
		}

		if (laneStatus.equals("AAAARA")) {
			picCodeID = 592;
		}

		if (laneStatus.equals("AAAARR")) {
			picCodeID = 593;
		}

		if (laneStatus.equals("AAARAA")) {
			picCodeID = 594;
		}

		if (laneStatus.equals("AAARRA")) {
			picCodeID = 595;
		}

		if (laneStatus.equals("AAARRR")) {
			picCodeID = 596;
		}

		if (laneStatus.equals("AARAAA")) {
			picCodeID = 597;
		}

		if (laneStatus.equals("AARARR")) {
			picCodeID = 598;
		}

		if (laneStatus.equals("AARRAA")) {
			picCodeID = 599;
		}

		if (laneStatus.equals("AARRAR")) {
			picCodeID = 600;
		}

		if (laneStatus.equals("AARRRA")) {
			picCodeID = 601;
		}

		if (laneStatus.equals("AARRRR")) {
			picCodeID = 602;
		}

		if (laneStatus.equals("ARAAAA")) {
			picCodeID = 603;
		}

		if (laneStatus.equals("ARAAAR")) {
			picCodeID = 604;
		}

		if (laneStatus.equals("ARAARA")) {
			picCodeID = 605;
		}

		if (laneStatus.equals("ARAARR")) {
			picCodeID = 606;
		}

		if (laneStatus.equals("ARARAA")) {
			picCodeID = 607;
		}

		if (laneStatus.equals("ARARAR")) {
			picCodeID = 608;
		}

		if (laneStatus.equals("ARARRA")) {
			picCodeID = 609;
		}

		if (laneStatus.equals("ARARRR")) {
			picCodeID = 610;
		}

		if (laneStatus.equals("ARRAAA")) {
			picCodeID = 611;
		}

		if (laneStatus.equals("ARRAAR")) {
			picCodeID = 612;
		}

		if (laneStatus.equals("ARRARA")) {
			picCodeID = 613;
		}

		if (laneStatus.equals("ARRARR")) {
			picCodeID = 614;
		}

		if (laneStatus.equals("ARRRAA")) {
			picCodeID = 615;
		}

		if (laneStatus.equals("ARRRAR")) {
			picCodeID = 616;
		}

		if (laneStatus.equals("ARRRRA")) {
			picCodeID = 617;
		}

		if (laneStatus.equals("ARRRRR")) {
			picCodeID = 618;
		}

		if (laneStatus.equals("RAAAAA")) {
			picCodeID = 619;
		}

		if (laneStatus.equals("RAAAAR")) {
			picCodeID = 620;
		}

		if (laneStatus.equals("RAAARA")) {
			picCodeID = 621;
		}

		if (laneStatus.equals("RAAARR")) {
			picCodeID = 622;
		}

		if (laneStatus.equals("RAARAA")) {
			picCodeID = 623;
		}

		if (laneStatus.equals("RAARRA")) {
			picCodeID = 624;
		}

		if (laneStatus.equals("RAARRR")) {
			picCodeID = 625;
		}

		if (laneStatus.equals("RARAAA")) {
			picCodeID = 626;
		}

		if (laneStatus.equals("RARAAR")) {
			picCodeID = 627;
		}

		if (laneStatus.equals("RARARA")) {
			picCodeID = 628;
		}

		if (laneStatus.equals("RARARR")) {
			picCodeID = 629;
		}

		if (laneStatus.equals("RARRAR")) {
			picCodeID = 630;
		}

		if (laneStatus.equals("RARRRA")) {
			picCodeID = 631;
		}

		if (laneStatus.equals("RARRRR")) {
			picCodeID = 632;
		}

		if (laneStatus.equals("RRAAAA")) {
			picCodeID = 633;
		}

		if (laneStatus.equals("RRAAAR")) {
			picCodeID = 634;
		}

		if (laneStatus.equals("RRAARA")) {
			picCodeID = 635;
		}

		if (laneStatus.equals("RRAARR")) {
			picCodeID = 636;
		}

		if (laneStatus.equals("RRARAA")) {
			picCodeID = 637;
		}

		if (laneStatus.equals("RRARAR")) {
			picCodeID = 638;
		}

		if (laneStatus.equals("RRARRA")) {
			picCodeID = 639;
		}

		if (laneStatus.equals("RRARRR")) {
			picCodeID = 640;
		}

		if (laneStatus.equals("RRRAAA")) {
			picCodeID = 641;
		}

		if (laneStatus.equals("RRRAAR")) {
			picCodeID = 642;
		}

		if (laneStatus.equals("RRRARA")) {
			picCodeID = 643;
		}

		if (laneStatus.equals("RRRARR")) {
			picCodeID = 644;
		}

		if (laneStatus.equals("RRRRAA")) {
			picCodeID = 645;
		}

		if (laneStatus.equals("RRRRAR")) {
			picCodeID = 646;
		}

		if (laneStatus.equals("RRRRRA")) {
			picCodeID = 647;
		}

		if (laneStatus.equals("AAARAR")) {
			picCodeID = 648;
		}

		if (laneStatus.equals("AARAAR")) {
			picCodeID = 649;
		}

		if (laneStatus.equals("AARARA")) {
			picCodeID = 650;
		}

		if (laneStatus.equals("RARRAA")) {
			picCodeID = 651;
		}

		// 28-March-2011: change logic, only use big pictogram for EA events
		// (Jenny)
		if (forDifferentEventTypes == 1) {
			if (systemId.equalsIgnoreCase("EMAS") || systemId.equalsIgnoreCase("EM")) {
				picCodeID = 4;
			} else {
				// if (picSize.equals("S")) {
				// picCodeID = 109;
				// } else {
				picCodeID = 509;
				// }
			}
		} else {

			// String laneStatus = "";
			// final String[] desc = new String[totalLaneNumber];

			// for (int i = 0; i < totalLaneNumber; ++i) {
			// desc[i] = "A";
			// }
			//
			// for (int j = 0; j < problemLane.length; ++j) {
			// if (problemLane[j] != 0) {
			// desc[(totalLaneNumber - problemLane[j])] = "R";
			// }
			// }
			//
			// for (int i = 0; i < totalLaneNumber; ++i) {
			// laneStatus = laneStatus + desc[i];
			// }

			PicCode picCode = null;
			for (int i = 0; i < this.pictogramList.size(); ++i) {
				picCode = (PicCode) this.pictogramList.elementAt(i);

				if (!picCode.getSystemId().equals(systemId)
						|| (!picCode.getCodeDesc().equals(laneStatus) && eqptType == null)
						|| (!StringUtils.isEmpty(eqptType) && !StringUtils.isEmpty(picCode.getEquipType()) && picCode
								.getEquipType().trim().indexOf(eqptType) == -1)) {
					continue;
				}

				if (picCode.getSystemId().equals("EMAS")
						|| (picCode.getSystemId().equals("EA") && picCode.getCodeID() > 500)) {

					String longLaneStatusDesc = laneStatus;
					if (EquipmentType.TIP.equalsIgnoreCase(eqptType) || EquipmentType.TEP.equalsIgnoreCase(eqptType)
							|| EquipmentType.TTP.equalsIgnoreCase(eqptType)
							|| EquipmentType.TSP.equalsIgnoreCase(eqptType)) {
						longLaneStatusDesc = "Lane Reduction " + laneStatus;
					}

					// Handle for EA, Existing EMAS and EMAS Enhancement
					if (eqptType == null
							|| isEEPicCodeWithinRanges(picCode.getCodeID(), picCode.getCodeDesc(), longLaneStatusDesc,
									picSize, null)) {
						picCodeID = ((PicCode) this.pictogramList.elementAt(i)).getCodeID();
					}
				}
			}

			if (picCodeID == 999) {
				LOG.warn("getMergePicCode. Cannot find the pictogram for lane merge, use blank pictogram instead.");
				if (eqptType != null) {
					picCodeID = getBlankPicCode(systemId, picSize, eqptType);
				} else {
					picCodeID = getEventTypePicCode(eventTypeCode, eventSubTypeCode, systemId, picSize);
				}
			}
		}

		return picCodeID;
	}

	public final int getBlankPicCode(final String systemId, final String picSize, final String eqptType) {
		final String BLANK_CODE_DESC = "Blank";
		PicCode picCode = null;
		int picCodeID = 0;
		for (int i = 0; i < this.pictogramList.size(); ++i) {
			picCode = (PicCode) this.pictogramList.elementAt(i);
			if (!picCode.getSystemId().equals(systemId)
					|| (!picCode.getCodeDesc().equals(BLANK_CODE_DESC) && eqptType == null)
					|| (!StringUtils.isEmpty(eqptType) && !StringUtils.isEmpty(picCode.getEquipType()) && picCode
							.getEquipType().trim().indexOf(eqptType) == -1)) {
				continue;
			}

			if (picCode.getSystemId().equals("EMAS")
					|| (picCode.getSystemId().equals("EA") && picCode.getCodeID() > 500)) {
				if (eqptType == null
						|| isEEPicCodeWithinRanges(picCode.getCodeID(), picCode.getCodeDesc(), BLANK_CODE_DESC,
								picSize, null)) {
					picCodeID = ((PicCode) this.pictogramList.elementAt(i)).getCodeID();
				}
			}
		}

		return picCodeID;
	}

	public final int getEventTypePicCode(final int eventTypeCode, final int eventSubTypeCode, final String systemId,
			final String picSize) {
		return getEventTypePicCode(eventTypeCode, eventSubTypeCode, systemId, picSize, null);
	}

	public final int getEventTypePicCode(final int eventTypeCode, final int eventSubTypeCode, final String systemId,
			final String picSize, final String eqptType) {
		// systemId = EM or EA
		// picSize = S (small) or B (big), applicable for EA pictograms only
		// + "], System - [" + systemId + "], PicSize - [" + picSize + "], EqtType - [" + eqptType + "].");

		// LOG.debug("getEventTypePicCode. TypeCode - [" + eventTypeCode + "], SubTypeCode - [" + eventSubTypeCode
		String eventTypeDesc = "";
		int temp = 0;
		if ("EMAS".equalsIgnoreCase(systemId) || "EM".equalsIgnoreCase(systemId)) {
			temp = 4; // danger

			if (eventTypeCode == EventType.ACCIDENT) {
				temp = 6; // accident
				eventTypeDesc = EventType.ACCIDENT_DESC;
			} else if (eventTypeCode == EventType.VEHICLE_BREAKDOWN) {
				temp = 41; // vehicle breakdown
				eventTypeDesc = EventType.VEHICLE_BREAKDOWN_DESC;
			} else if (eventTypeCode == EventType.HEAVY_TRAFFIC) {
				temp = 5; // traffic jam
				eventTypeDesc = EventType.TRAFFIC_JAM_DESC;
			} else if (eventTypeCode == EventType.ROADWORK) {
				if ((eventSubTypeCode == EventType.ACCIDENT) || (eventSubTypeCode == EventType.ROADWORK)
						|| (eventSubTypeCode == EventType.WEATHER)) {
					temp = 4; // Danger
					eventTypeDesc = EventType.DANGER_DESC;
				} else {
					temp = 7; // roadworks
					eventTypeDesc = EventType.ROADWORK_DESC;
				}
			} else {
				temp = 4; // Danger
				eventTypeDesc = EventType.DANGER_DESC;
			}

			if (eqptType != null) {
				// Equipment type is specified for EMAS Enhancement Full Graphic VMS
				temp = getLanePicCode(eventTypeDesc, systemId, picSize, eqptType);
			}

			// LOG.debug("EMAS/EA getEventTypePicCode picCode[" + picSize + "] eqptType[" + eqptType + "] =" + temp);
		}

		if ("EA".equalsIgnoreCase(systemId)) {
			temp = 509; // danger (B)
			// 28-Mar-2011: change logic, only use big pictograms for EA
			// Incident (Jenny)
			if (eventTypeCode == EventType.ACCIDENT) {
				temp = 511; // accident (30x30)
			} else if (eventTypeCode == EventType.VEHICLE_BREAKDOWN) {
				temp = 523; // veh brkdown (30x30)
			} else if (eventTypeCode == EventType.HEAVY_TRAFFIC) {
				temp = 510; // traffic jam (30x30)
			} else if (eventTypeCode == EventType.ROADWORK) {
				if ((eventSubTypeCode == EventType.ACCIDENT) || (eventSubTypeCode == EventType.ROADWORK)
						|| (eventSubTypeCode == EventType.WEATHER)) {
					temp = 509; // danger (30x30)
				} else {
					temp = 512; // road works (20x30)
				}
			} else {
				temp = 509; // danger (30x30)
			}
		}

		return temp;
	}

	/*
	 * Get lane picto code
	 */
	public final int getLanePicCode(final String eventTypeDesc, final String systemId, final String picSize,
			final String eqptType) {
		// LOG.debug("getLanePicCode. TypeDesc - [" + eventTypeDesc + "], SystemId - [" + systemId + "], PicSize - ["
		// + picSize + "], EqtType - [" + eqptType + "], Pictogram list count - [" + this.pictogramList.size()
		// + "].");

		int temp = 0;
		for (int i = 0; i < this.pictogramList.size(); ++i) {
			final PicCode picCode = (PicCode) this.pictogramList.elementAt(i);

			if (!picCode.getSystemId().equals(systemId)) {
				// LOG.debug("CodeId - [" + picCode.getCodeID() + "], SystemId - [" + picCode.getSystemId() + "].");
				continue;
			} else if (StringUtils.isEmpty(eqptType)) {
				// LOG.debug("CodeId - [" + picCode.getCodeID() + "], Empty Type - [" + eqptType + "].");
				continue;
			} else if (!StringUtils.isEmpty(picCode.getEquipType())
					&& picCode.getEquipType().trim().indexOf(eqptType) == -1) {
				// LOG.debug("CodeId - [" + picCode.getCodeID() + "], EqtType - [" + picCode.getEquipType() + "].");
				continue;
			} else if (!isEEPicCodeWithinRanges(picCode.getCodeID(), picCode.getCodeDesc(), eventTypeDesc, picSize,
					null)) {
				continue;
			}

			temp = ((PicCode) this.pictogramList.elementAt(i)).getCodeID();
			break;
		}

		// if still couldn't find
		if (temp <= 0) {
			LOG.debug("getLanePicCode:temp is 0, need to set to blank picto picSize=" + picSize);

			int[] ranges = getEEPicCodeRanges(picSize, null);

			// the first should be blank picto
			if (ranges != null) {
				temp = ranges[0];
			}
		}

		// LOG.debug("getLanePicCode:temp = " + temp);
		return temp;
	}

	/**
	 * To check whether the picto code is within the ranges
	 * 
	 * @return return true if the picto code is within the EE ranges
	 */
	private boolean isEEPicCodeWithinRanges(int picCodeID, String picCodeDesc, String eventTypeDesc, String picSize,
			String roadName) {
		if (!picCodeDesc.equalsIgnoreCase(eventTypeDesc)) {
			// LOG.debug("CodeId - [" + picCodeID + "], CodeDesc - [" + picCodeDesc + "], EventType - [" + eventTypeDesc
			// + "].");
			return false;
		}

		int[] ranges = getEEPicCodeRanges(picSize, roadName);
		if (picCodeID < ranges[0] || picCodeID > ranges[1]) {
			// LOG.debug("CodeId - [" + picCodeID + "], Ranges = " + ranges[0] + " - " + ranges[1]);
			return false;
		}

		return true;
	}

	/**
	 * Retrieve EMAS Enhancement Picture Code ranges
	 * 
	 * @param systemID
	 *            - the system ID
	 * @param codeDesc
	 *            - the pic code description
	 * @param picSize
	 *            - the pic size
	 * @param roadName
	 *            - the road name
	 * @return the picto code ranges
	 */
	private int[] getEEPicCodeRanges(String picSize, String roadName) {

		// Existing EMAS TID
		// if (PicSize.SIZE_60x60.equalsIgnoreCase(picSize)) {
		// return new int[] { 1, 100 };
		// }

		// Existing EA AVMS and EMAS TTP
		if (PicSize.SIZE_20x30.equalsIgnoreCase(picSize)) {
			return new int[] { 101, 300, 1 };
		}

		// Existing EA AVMS and EMAS TTP
		if (PicSize.SIZE_64x20.equalsIgnoreCase(picSize)) {
			return new int[] { 301, 400, 1 };
		}

		// Existing EA AVMS and EMAS TTP
		if (PicSize.SIZE_40x20.equalsIgnoreCase(picSize)) {
			return new int[] { 401, 500, 1 };
		}

		// Existing EA AVMS and EMAS TTP
		if (PicSize.SIZE_30x30.equalsIgnoreCase(picSize)) {
			return new int[] { 501, 700, 1 };
		}

		// Existing EA AVMS / EMAS TTP
		if (PicSize.SIZE_64x128.equalsIgnoreCase(picSize)) {
			return new int[] { 801, 840, 1 };
		}

		// EMAS TIP
		if (PicSize.SIZE_82x280.equalsIgnoreCase(picSize)) {
			return new int[] { 841, 860, 1 };
		}

		// EMAS TEP
		if (PicSize.SIZE_88x288.equalsIgnoreCase(picSize)) {
			return new int[] { 861, 880, 1 };
		}

		// EMAS TIP
		if (PicSize.SIZE_32x64.equalsIgnoreCase(picSize)) {
			return new int[] { 881, 900, 0 };
		}

		// Existing EA AVMS
		if (PicSize.SIZE_40x192.equalsIgnoreCase(picSize)) {
			return new int[] { 901, 921, 1 };
		}

		// EMAS Enchancement
		if (PicSize.SIZE_3x30.equalsIgnoreCase(picSize)) {
			return new int[] { 971, 971, 0 };
		}

		// EMAS TIP and TEP
		if (PicSize.SIZE_4x60.equalsIgnoreCase(picSize)) {
			return new int[] { 972, 975, 0 };
		}

		// EMAS TIP and TEP
		if (PicSize.SIZE_1x128.equalsIgnoreCase(picSize)) {
			return new int[] { 976, 980, 0 };
		}

		// EMAS TTP
		if (PicSize.SIZE_9x7.equalsIgnoreCase(picSize)) {
			return new int[] { 981, 990 };
		}

		// Existing EA AVMS and EMAS TTP
		// if (PicSize.SIZE_2x30.equalsIgnoreCase(picSize) || PicSize.SIZE_3x30.equalsIgnoreCase(picSize)) {
		// return new int[] { 991, 1000 };
		// }

		// EMAS TSP
		if (PicSize.SIZE_48x48.equalsIgnoreCase(picSize)) {
			return new int[] { 1001, 1200 };
		}

		// EMAS TIP
		if (PicSize.SIZE_40x40.equalsIgnoreCase(picSize)) {
			return new int[] { 1201, 1400 };
		}

		// EMAS TIP and TEP
		if (PicSize.SIZE_60x60.equalsIgnoreCase(picSize)) {
			return new int[] { 1401, 1600 };
		}

		// EMAS TIP
		if (PicSize.SIZE_82x20.equalsIgnoreCase(picSize)) {
			return new int[] { 1601, 1700 };
		}

		// EMAS TEP (CTE Tunnel)
		if (ExpresswayName.CTE.equalsIgnoreCase(roadName)
				&& (PicSize.SIZE_40x40.equalsIgnoreCase(picSize) || PicSize.SIZE_60x60.equalsIgnoreCase(picSize))) {
			return new int[] { 1701, 1710 };
		}

		return null;
	}

	public final int isExitEntTotalClosure(final TEMEvent event) {
		final String temp = event.getLaneBlockage().substring(10, 11);
		if ((temp.equals("3")) || (temp.equals("4"))) {
			return 1;
		}

		return 0;
	}

	public final int statusOfExitEnt(final TEMEvent event) {
		final String temp = event.getLaneBlockage().substring(10, 11);
		return Integer.parseInt(temp);
	}

	/**
	 * TO capitalize exit name
	 * 
	 * @param exitName
	 *            - the exit name
	 * @return the capitalized exit name
	 */
	private final String capitalizeEEExitName(final String exitName) {
		final Pattern regexPattern = Pattern.compile("([\\w ']*)\\(([\\w ']*)\\)", Pattern.CASE_INSENSITIVE);

		String output = WordUtils.capitalizeFully(exitName, new char[] { '(', ' ', '.' });

		final Matcher m = regexPattern.matcher(output);
		if (m.find()) {
			Field[] fields = ExpresswayName.class.getDeclaredFields();
			for (int i = 0; i < fields.length; i++) {
				if (ExpresswayName.TUN.equals(fields[i].getName())) {
					continue;
				}

				if (fields[i].getName().equalsIgnoreCase(m.group(1).trim())) {
					output = output.replace(m.group(1), m.group(1).toUpperCase());
				}
				if (fields[i].getName().equalsIgnoreCase(m.group(2).trim())) {
					output = output.replace(m.group(2), m.group(2).toUpperCase());
				}
			}
		}
		else {
			Field[] fields = ExpresswayName.class.getDeclaredFields();
			for (int i = 0; i < fields.length; i++) {
				if (ExpresswayName.TUN.equals(fields[i].getName())) {
					continue;
				}

				if (fields[i].getName().equalsIgnoreCase(output)) {
					output = output.toUpperCase();
				}
			}
		}

		return output;
	}

	public final String getExitA() {
		return this.exitA;
	}

	public final void setExitA_Capitalize() {
		this.exitA = capitalizeEEExitName(this.exitA);
	}

	public final void setExitA(final String exitA) {
		this.exitA = exitA;
	}

	public final String getExitB() {
		return this.exitB;
	}

	public final void setExitB_Capitalize() {
		this.exitB = capitalizeEEExitName(this.exitB);
	}

	public final void setExitB(final String exitB) {
		this.exitB = exitB;
	}

	public final String getEventRoadName() {
		return this.eventRoadName;
	}

	public final void setEventRoadName(final String eventRoadName) {
		this.eventRoadName = eventRoadName;
	}

	public final String getEventRoadNameEvent2() {
		return this.eventRoadNameEvent2;
	}

	public final void setEventRoadNameEvent2(final String eventRoadNameEvent2) {
		this.eventRoadNameEvent2 = eventRoadNameEvent2;
	}

	public final String getEventRoadNameLine1() {
		return this.eventRoadNameLine1;
	}

	public final void setEventRoadNameLine1(final String eventRoadNameLine1) {
		this.eventRoadNameLine1 = eventRoadNameLine1;
	}

	public final String getEventRoadNameLine2() {
		return this.eventRoadNameLine2;
	}

	public final void setEventRoadNameLine2(final String eventRoadNameLine2) {
		this.eventRoadNameLine2 = eventRoadNameLine2;
	}

	public final String getEventRoadNameLine1Event2() {
		return this.eventRoadNameLine1Event2;
	}

	public final void setEventRoadNameLine1Event2(final String eventRoadNameLine1Event2) {
		this.eventRoadNameLine1Event2 = eventRoadNameLine1Event2;
	}

	public final String getEventRoadNameLine2Event2() {
		return this.eventRoadNameLine2Event2;
	}

	public final void setEventRoadNameLine2Event2(final String eventRoadNameLine2Event2) {
		this.eventRoadNameLine2Event2 = eventRoadNameLine2Event2;
	}

	public final String getExitBLine1() {
		return this.exitBLine1;
	}

	public final void setExitBLine1(final String exitBLine1) {
		this.exitBLine1 = exitBLine1;
	}

	public final String getExitBLine2() {
		return this.exitBLine2;
	}

	public final void setExitBLine2(final String exitBLine2) {
		this.exitBLine2 = exitBLine2;
	}

	// YL added for EA full graphic
	public final float getExitLDkm(final TEMEvent event) { // Left Downstream
		return this.exitLDkm;
	}

	public final void setExitLDkm(final TEMEvent event, final float exitLDkm) {
		this.exitLDkm = exitLDkm;
	}

	public final float getExitLUkm(final TEMEvent event) { // Left Upstream
		return this.exitLUkm;
	}

	public final void setExitLUkm(final TEMEvent event, final float exitLUkm) {
		this.exitLUkm = exitLUkm;
	}

	public final float getExitRDkm(final TEMEvent event) { // Right Downstream
		return this.exitRDkm;
	}

	public final void setExitRDkm(final TEMEvent event, final float exitRDkm) {
		this.exitRDkm = exitRDkm;
	}

	public final float getExitRUkm(final TEMEvent event) { // Right Upstream
		return this.exitRUkm;
	}

	public final void setExitRUkm(final TEMEvent event, final float exitRUkm) {
		this.exitRUkm = exitRUkm;
	}

	public final String getExitLD(final TEMEvent event) { // Left Downstream
		return this.exitLD;
	}

	public final void setExitLD(final TEMEvent event, final String exitLD) {
		this.exitLD = exitLD;
	}

	public final String getExitLU(final TEMEvent event) { // Left Upstream
		return this.exitLU;
	}

	public final void setExitLU(final TEMEvent event, final String exitLU) {
		this.exitLU = exitLU;
	}

	public final String getExitRD(final TEMEvent event) { // Right Downstream
		return this.exitRD;
	}

	public final void setExitRD(final TEMEvent event, final String exitRD) {
		this.exitRD = exitRD;
	}

	public final String getExitRU(final TEMEvent event) { // Right Upstream
		return this.exitRU;
	}

	public final void setExitRU(final TEMEvent event, final String exitRU) {
		this.exitRU = exitRU;
	}

	public final float getExitLD2km(final TEMEvent event) { // Left Downstream
		return this.exitLD2km;
	}

	public final void setExitLD2km(final TEMEvent event, final float exitLD2km) {
		this.exitLD2km = exitLD2km;
	}

	public final float getExitLU2km(final TEMEvent event) { // Left Upstream
		return this.exitLU2km;
	}

	public final void setExitLU2km(final TEMEvent event, final float exitLU2km) {
		this.exitLU2km = exitLU2km;
	}

	public final float getExitRD2km(final TEMEvent event) { // Right Downstream
		return this.exitRD2km;
	}

	public final void setExitRD2km(final TEMEvent event, final float exitRD2km) {
		this.exitRD2km = exitRD2km;
	}

	public final float getExitRU2km(final TEMEvent event) { // Right Upstream
		return this.exitRU2km;
	}

	public final void setExitRU2km(final TEMEvent event, final float exitRU2km) {
		this.exitRU2km = exitRU2km;
	}

	public final String getExitLD2(final TEMEvent event) { // Left Downstream
		return this.exitLD2;
	}

	public final void setExitLD2(final TEMEvent event, final String exitLD2) {
		this.exitLD2 = exitLD2;
	}

	public final String getExitLU2(final TEMEvent event) { // Left Upstream
		return this.exitLU2;
	}

	public final void setExitLU2(final TEMEvent event, final String exitLU2) {
		this.exitLU2 = exitLU2;
	}

	public final String getExitRD2(final TEMEvent event) { // Right Downstream
		return this.exitRD2;
	}

	public final void setExitRD2(final TEMEvent event, final String exitRD2) {
		this.exitRD2 = exitRD2;
	}

	public final String getExitRU2(final TEMEvent event) { // Right Upstream
		return this.exitRU2;
	}

	public final void setExitRU2(final TEMEvent event, final String exitRU2) {
		this.exitRU2 = exitRU2;
	}

	public final String getExitRULine1(final TEMEvent event) { // Left Upstream
		return this.exitRULine1;
	}

	public final void setExitRULine1(final TEMEvent event, final String exitRULine1) {
		this.exitRULine1 = exitRULine1;
	}

	public final String getExitRULine2(final TEMEvent event) { // Left Upstream
		return this.exitRULine2;
	}

	public final void setExitRULine2(final TEMEvent event, final String exitRULine2) {
		this.exitRU = exitRULine2;
	}

	public final String getExitLULine1(final TEMEvent event) { // Left Upstream
		return this.exitLULine1;
	}

	public final void setExitLULine1(final TEMEvent event, final String exitLULine1) {
		this.exitLU = exitLULine1;
	}

	public final String getExitLULine2(final TEMEvent event) { // Left Upstream
		return this.exitLULine2;
	}

	public final void setExitLULine2(final TEMEvent event, final String exitLULine2) {
		this.exitLU = exitLULine2;
	}

	public final String getMultiExit1() {
		return this.multiExit1;
	}

	public final void setMultiExit1(final String multiExit1) {
		this.multiExit1 = multiExit1;
	}

	public final String getMultiExit2() {
		return this.multiExit2;
	}

	public final void setMultiExit2(final String multiExit2) {
		this.multiExit2 = multiExit2;
	}

	public final float getMultiExit2km() {
		return this.multiExit2km;
	}

	public final void setMultiExit2km(final float multiExit2km) {
		this.multiExit2km = multiExit2km;
	}

	public final void setIsOrrSpecialLoc(final int isOrrSpecialLoc) {
		this.isOrrSpecialLoc = isOrrSpecialLoc;
	}

	public final int getIsOrrSpecialLoc() {
		return this.isOrrSpecialLoc;
	}

	public final void setIsNotActivatedVms(final int isNotActivatedVms) {
		this.isNotActivatedVms = isNotActivatedVms;
	}

	public final int getIsNotActivatedVms() {
		return this.isNotActivatedVms;
	}

	public final void setMultiFoUpAtGrade(final String multiFoUpAtGrade) {
		this.multiFoUpAtGrade = multiFoUpAtGrade;
	}

	public final String getMultiFoUpAtGrade() {
		return this.multiFoUpAtGrade;
	}

	public final void setMultiFoUpAtGradeQLength(final float multiFoUpAtGradeQLength) {
		this.multiFoUpAtGradeQLength = multiFoUpAtGradeQLength;
	}

	public final float getMultiFoUpAtGradeQLength() {
		return this.multiFoUpAtGradeQLength;
	}

	public final void setIsMultiFoUpAtGrade(final int isMultiFoUpAtGrade) {
		this.isMultiFoUpAtGrade = isMultiFoUpAtGrade;
	}

	public final int getIsMultiFoUpAtGrade() {
		return this.isMultiFoUpAtGrade;
	}

	public final String getRefRoadNameForCnLr(final TEMEvent event) {
		return this.refRoadNameForCnLr;
	}

	public final void setRefRoadNameForCnLr(final TEMEvent event, final String refRoadNameForCnLr) {
		this.refRoadNameForCnLr = refRoadNameForCnLr;
	}

	public final String getRefRoadNameForCnLrLine1(final TEMEvent event) {
		return this.refRoadNameForCnLrLine1;
	}

	public final void setRefRoadNameForCnLrLine1(final TEMEvent event, final String refRoadNameForCnLrLine1) {
		this.refRoadNameForCnLrLine1 = refRoadNameForCnLrLine1;
	}

	public final String getRefRoadNameForCnLrLine2(final TEMEvent event) {
		return this.refRoadNameForCnLrLine2;
	}

	public final void setRefRoadNameForCnLrLine2(final TEMEvent event, final String refRoadNameForCnLrLine2) {
		this.refRoadNameForCnLrLine2 = refRoadNameForCnLrLine2;
	}

	public final String getUpRefRoadNameForCnLr(final TEMEvent event) {
		return this.upRefRoadNameForCnLr;
	}

	public final void setUpRefRoadNameForCnLr(final TEMEvent event, final String upRefRoadNameForCnLr) {
		this.upRefRoadNameForCnLr = upRefRoadNameForCnLr;
	}

	public final float getUpRefRoadNameForCnLrKm(final TEMEvent event) { // Left
		// Downstream
		return this.upRefRoadNameForCnLrKm;
	}

	public final void setUpRefRoadNameForCnLrKm(final TEMEvent event, final float upRefRoadNameForCnLrKm) {
		this.upRefRoadNameForCnLrKm = upRefRoadNameForCnLrKm;
	}

	public final float getCnLrAvmsKm(final TEMEvent event) {
		return this.CnLrAvmsKm;
	}

	public final void setCnLrAvmsKm(final TEMEvent event, final float CnLrAvmsKm) {
		this.CnLrAvmsKm = CnLrAvmsKm;
	}

	public final String getEaDisplayType() {
		return this.eaDisplayType;
	}

	public final void setEaDisplayType(final String eaDisplayType) {
		this.eaDisplayType = eaDisplayType;
	}

	public final String getLeftRefRoadForCvms(final TEMEvent event) { // Left
		// Upstream
		return this.leftRefRoadForCvms;
	}

	public final void setLeftRefRoadForCvms(final TEMEvent event, final String leftRefRoadForCvms) {
		this.leftRefRoadForCvms = leftRefRoadForCvms;
	}

	public final String getRightRefRoadForCvms(final TEMEvent event) { // Left
		// Upstream
		return this.rightRefRoadForCvms;
	}

	public final void setRightRefRoadForCvms(final TEMEvent event, final String rightRefRoadForCvms) {
		this.rightRefRoadForCvms = rightRefRoadForCvms;
	}

	public final int getStickPicCode() {
		return this.stickPicCode;
	}

	public final void setStickPicCode(final int stickPicCode) {
		this.stickPicCode = stickPicCode;

	}

	public final int getIsNoLaneIsBlocked(final TEMEventDetail event) {
		return this.isNoLaneIsBlocked;
	}

	public final void setIsNoLaneIsBlocked(final TEMEventDetail event, final int isNoLaneIsBlocked) {
		this.isNoLaneIsBlocked = isNoLaneIsBlocked;
	}

	public final int getIsNoLaneIsBlockedEvent2(final TEMEventDetail event) {
		return this.isNoLaneIsBlockedEvent2;
	}

	public final void setIsNoLaneIsBlockedEvent2(final TEMEventDetail event, final int isNoLaneIsBlockedEvent2) {
		this.isNoLaneIsBlockedEvent2 = isNoLaneIsBlockedEvent2;
	}

	public final int getIsAtGradeRoad(final TEMEvent event) {
		return this.isAtGradeRoad;
	}

	public final void setIsAtGradeRoad(final TEMEvent event, final int isAtGradeRoad) {
		this.isAtGradeRoad = isAtGradeRoad;
	}

	public final int getEventPicCode(TEMEventDetail event) {

		// 30 * 30
		int eventPicCode = 999;

		if (event.getType() == EventType.ACCIDENT) {
			eventPicCode = 511; // Accident pic code
		}

		if (event.getType() == EventType.ROADWORK) {
			eventPicCode = 1; // Road works pic code
		}

		if (event.getType() == EventType.VEHICLE_BREAKDOWN) {
			eventPicCode = 3; // Vehicle breakdown pic code
		}

		if (event.getType() == EventType.OBSTACLE) {
			eventPicCode = 5; // Obstacle pic code
		}

		if (event.getType() == EventType.HEAVY_TRAFFIC) {
			eventPicCode = 8; // Heavy traffic pic code
		}

		return eventPicCode;

	}

	// lane merge pic code already calculated in the existing code
	// public final int getLaneMergePicCode() {
	// return this.laneMergePicCode;
	// }
	//
	// public final void setLaneMergePicCode(final int laneMergePicCode) {
	// this.laneMergePicCode = laneMergePicCode;
	// }

	public final String getRefRoadDirEvent2() { // Right Upstream
		return this.refRoadDirEvent2;
	}

	public final void setRefRoadDirEvent2(final String refRoadDirEvent2) {
		this.refRoadDirEvent2 = refRoadDirEvent2;
	}

	public final String getRefRoadDirMultipleIr() { // Right Upstream
		return this.refRoadDirMultipleIr;
	}

	public final void setRefRoadDirMultipleIr(final String refRoadDirMultipleIr) {
		this.refRoadDirMultipleIr = refRoadDirMultipleIr;
	}

	public final String getRefRoadAftLine(TEMEventDetail event) {
		return this.refRoadAftLine;
	}

	public final void setRefRoadAftLine(TEMEventDetail event, final String refRoadAftLine) {
		this.refRoadAftLine = refRoadAftLine;
	}

	public final String getRefRoadAftLine1(TEMEventDetail event) {
		return this.refRoadAftLine1;
	}

	public final void setRefRoadAftLine1(TEMEventDetail event, final String refRoadAftLine1) {
		this.refRoadAftLine1 = refRoadAftLine1;
	}

	public final String getRefRoadAftLine2(TEMEventDetail event) {
		return this.refRoadAftLine2;
	}

	public final void setRefRoadAftLine2(TEMEventDetail event, final String refRoadAftLine2) {
		this.refRoadAftLine2 = refRoadAftLine2;
	}

	public final String getRefRoadLine(TEMEventDetail event) { // Right Upstream
		return this.refRoadLine;
	}

	public final void setRefRoadLine(TEMEventDetail event, final String refRoadLine) {
		this.refRoadLine = refRoadLine;
	}

	public final String getRefRoadLine1(TEMEventDetail event) { // Right
		// Upstream
		return this.refRoadLine1;
	}

	public final void setRefRoadLine1(TEMEventDetail event, final String refRoadLine1) {
		this.refRoadLine1 = refRoadLine1;
	}

	public final String getRefRoadLine2(TEMEventDetail event) { // Right
		// Upstream
		return this.refRoadLine2;
	}

	public final void setRefRoadLine2(TEMEventDetail event, final String refRoadLine2) {
		this.refRoadLine2 = refRoadLine2;
	}

	public final String getRefRoadJamTo(TEMEventDetail event) { // Right
		// Upstream
		return this.refRoadJamTo;
	}

	public final void setRefRoadJamTo(TEMEventDetail event, final String refRoadJamTo) {
		this.refRoadJamTo = refRoadJamTo;
	}

	public final String getRefRoadJamToLine1(TEMEventDetail event) { // Right
		// Upstream
		return this.refRoadJamToLine1;
	}

	public final void setRefRoadJamToLine1(TEMEventDetail event, final String refRoadJamToLine1) {
		this.refRoadJamToLine1 = refRoadJamToLine1;
	}

	public final String getRefRoadJamToLine2(TEMEventDetail event) { // Right
		// Upstream
		return this.refRoadJamToLine2;
	}

	public final void setRefRoadJamToLine2(TEMEventDetail event, final String refRoadJamToLine2) {
		this.refRoadJamToLine2 = refRoadJamToLine2;
	}

	public final String getRefRoadAftLineEvent2(TEMEventDetail event) {
		return this.refRoadAftLineEvent2;
	}

	public final void setRefRoadAftLineEvent2(TEMEventDetail event, final String refRoadAftLineEvent2) {
		this.refRoadAftLineEvent2 = refRoadAftLineEvent2;
	}

	public final String getRefRoadAftLine1Event2(TEMEventDetail event) {
		return this.refRoadAftLine1Event2;
	}

	public final void setRefRoadAftLine1Event2(TEMEventDetail event, final String refRoadAftLine1Event2) {
		this.refRoadAftLine1Event2 = refRoadAftLine1Event2;
	}

	public final String getRefRoadAftLine2Event2(TEMEventDetail event) {
		return this.refRoadAftLine2Event2;
	}

	public final void setRefRoadAftLine2Event2(TEMEventDetail event, final String refRoadAftLine2Event2) {
		this.refRoadAftLine2Event2 = refRoadAftLine2Event2;
	}

	public final String getRefRoadLineEvent2(TEMEventDetail event) { // Right
		// Upstream
		return this.refRoadLineEvent2;
	}

	public final void setRefRoadLineEvent2(TEMEventDetail event, final String refRoadLineEvent2) {
		this.refRoadLineEvent2 = refRoadLineEvent2;
	}

	public final String getRefRoadLine1Event2(TEMEventDetail event) { // Right
		// Upstream
		return this.refRoadLine1Event2;
	}

	public final void setRefRoadLine1Event2(TEMEventDetail event, final String refRoadLine1Event2) {
		this.refRoadLine1Event2 = refRoadLine1Event2;
	}

	public final String getRefRoadLine2Event2(TEMEventDetail event) { // Right
		// Upstream
		return this.refRoadLine2Event2;
	}

	public final void setRefRoadLine2Event2(TEMEventDetail event, final String refRoadLine2Event2) {
		this.refRoadLine2Event2 = refRoadLine2Event2;
	}

	public final String getRefRoadJamToEvent2(TEMEventDetail event) { // Right
		// Upstream
		return this.refRoadJamToEvent2;
	}

	public final void setRefRoadJamToEvent2(TEMEventDetail event, final String refRoadJamToEvent2) {
		this.refRoadJamToEvent2 = refRoadJamToEvent2;
	}

	public final String getRefRoadJamToLine1Event2(TEMEventDetail event) { // Right
		// Upstream
		return this.refRoadJamToLine1Event2;
	}

	public final void setRefRoadJamToLine1Event2(TEMEventDetail event, final String refRoadJamToLine1Event2) {
		this.refRoadJamToLine1Event2 = refRoadJamToLine1Event2;
	}

	public final String getRefRoadJamToLine2Event2(TEMEventDetail event) { // Right
		// Upstream
		return this.refRoadJamToLine2Event2;
	}

	public final void setRefRoadJamToLine2Event2(TEMEventDetail event, final String refRoadJamToLine2Event2) {
		this.refRoadJamToLine2Event2 = refRoadJamToLine2Event2;
	}

	public final String getRefRoadDir() { // Right Upstream
		return this.refRoadDir;
	}

	public final void setRefRoadDir(final String refRoadDir) {
		this.refRoadDir = refRoadDir;
	}

	// end of YL adding for EA full graphic

	public final String getExitD() {
		return this.exitD;
	}

	public final void setExitD_Capitalize() {
		this.exitD = capitalizeEEExitName(this.exitD);
	}

	public final void setExitD(final String exitD) {
		this.exitD = exitD;
	}

	public final String getExitDObj() {
		return this.exitDObj;
	}

	public final String getExitD2Obj() {
		return this.exitD2Obj;
	}

	public final String getExitD1() {
		return exitD1;
	}

	public final static void setExitD1(final String exitD1) {
		Config.exitD1 = exitD1;
	}

	public final float getExitD1Ref() {
		return exitD1Ref;
	}

	public final static void setExitD1Ref(final float exitD1ref) {
		exitD1Ref = exitD1ref;
	}

	public final String getAdjEwayExitD() {
		return this.adjEwayExitD;
	}

	public final String getExitALoc() {
		return this.exitALoc;
	}

	public final String getExitAObj() {
		return this.exitAObj;
	}

	public final String getExitA2Obj() {
		return this.exitA2Obj;
	}

	public final float getLUSRedZoneLength() {
		return this.lusRedZoneLength;
	}

	public final float getLUSWarningZoneLength() {
		return this.lusWarningZoneLength;
	}

	public final float getFirstLUSRefPoint() {
		return this.firstLUSRefPoint;
	}

	public final int getNumOfLane() {
		return this.numOfLane;
	}

	public final float getAffectedTSDRange() {
		return this.affectedTSDRange;
	}

	public final float getAffectedTSDRange2() {
		return this.affectedTSDRange2;
	}

	public final float getLUSRangeWhenShoulder() {
		return this.lusRangeWhenShoulder;
	}

	// added by YaoLi for WVT Tunnel
	public final float getLUSWsvRedZoneLength() {
		return this.lusWsvRedZoneLength;
	}

	public final float getLUSWsvWarningZoneLength() {
		return this.lusWsvWarningZoneLength;
	}

	// end of adding
	// Added by Su @20170202 IT/16/10000556 to get correct getMergePicCode
	public String getEvent1LaneBlockage() {
		return event1LaneBlockage;
	}

	public void setEvent1LaneBlockage(String event1LaneBlockage) {
		this.event1LaneBlockage = event1LaneBlockage;
	}

	public String getEvent2LaneBlockage() {
		return event2LaneBlockage;
	}

	public void setEvent2LaneBlockage(String event2LaneBlockage) {
		this.event2LaneBlockage = event2LaneBlockage;
	}

	public final int getLane(final TEMEvent event) {
		int l = 999;

		if ((!(new String(event.getLaneBlockage()).substring(4, 5).equals("1")))
				&& (!(new String(event.getLaneBlockage()).substring(4, 5).equals("9")))) {
			l = 7;
		}

		for (int i = 5; i <= 10; ++i) {
			if (new String(event.getLaneBlockage()).substring(i, i + 1).equals("1")) {
				continue;
			}
			l = 11 - i;
		}

		return l;
	}

	public static final int[] getProblemLane(final TEMEvent event) {
		StringBuffer laneInfo = new StringBuffer();

		char[] c = new char[11];
		c = event.getLaneBlockage().toCharArray();

		if ((c[0] != '1') && (c[0] != '9')) {
			laneInfo = laneInfo.append("0");
		}

		for (int i = 10; i >= 4; --i) {
			if ((c[i] == '1') || (c[i] == '9')) {
				continue;
			}
			laneInfo = laneInfo.append(String.valueOf(11 - i));
		}

		final int[] problemLaneInfo = new int[laneInfo.length()];

		for (int i = 0; i < laneInfo.length(); ++i) {
			problemLaneInfo[i] = Integer.parseInt(String.valueOf(laneInfo.charAt(i)));
		}

		return problemLaneInfo;
	}
	
	// Added by Su @20170202 IT/16/10000556 to get correct getMergePicCode
	public static final int[] getProblemLane(final String laneBlockage) {
		StringBuffer laneInfo = new StringBuffer();

		char[] c = new char[11];
		c = laneBlockage.toCharArray();

		if ((c[0] != '1') && (c[0] != '9')) {
			laneInfo = laneInfo.append("0");
		}

		for (int i = 10; i >= 4; --i) {
			if ((c[i] == '1') || (c[i] == '9')) {
				continue;
			}
			laneInfo = laneInfo.append(String.valueOf(11 - i));
		}

		final int[] problemLaneInfo = new int[laneInfo.length()];

		for (int i = 0; i < laneInfo.length(); ++i) {
			problemLaneInfo[i] = Integer.parseInt(String.valueOf(laneInfo.charAt(i)));
		}

		return problemLaneInfo;
	}

	public final char[] getMergedIRLaneBlockageInfo(final TEMEventDetail event1, final TEMEventDetail event2) {
		final int totalNumberOfLaneEvent1 = event1.getTotalNumberOfLane();
		final int totalNumberOfLaneEvent2 = event2.getTotalNumberOfLane();

		char[] moreLaneChar = event1.getLaneBlockage().toCharArray();
		char[] lessLaneChar = event2.getLaneBlockage().toCharArray();

		if (totalNumberOfLaneEvent1 < totalNumberOfLaneEvent2) {
			moreLaneChar = event2.getLaneBlockage().toCharArray();
			lessLaneChar = event1.getLaneBlockage().toCharArray();
		}
		final char[] newLanInfo = moreLaneChar;

		for (int i = 0; i < moreLaneChar.length; ++i) {
			if (moreLaneChar[i] != '9') {
				if (moreLaneChar[i] != '1') {
					newLanInfo[i] = moreLaneChar[i];
				} else if ((lessLaneChar[i] != '1') && (lessLaneChar[i] != '9')) {
					newLanInfo[i] = lessLaneChar[i];
				}
			}
		}

		// LOG.trace("totalNumberOfLaneEvent1= " + totalNumberOfLaneEvent1);
		// LOG.trace("totalNumberOfLaneEvent2= " + totalNumberOfLaneEvent2);
		// LOG.trace("newLanInfo= " + newLanInfo);

		return newLanInfo;
	}

	// Code duplicated from getProblemLane()
	public final int[] getMergedIRProblemLaneInfo(final char[] laneBlockageInfo) {
		StringBuffer laneInfo = new StringBuffer();

		if ((laneBlockageInfo[0] != '1') && (laneBlockageInfo[0] != '9')) {
			laneInfo = laneInfo.append("0");
		}

		for (int i = 10; i >= 4; --i) {
			if ((laneBlockageInfo[i] == '1') || (laneBlockageInfo[i] == '9')) {
				continue;
			}
			laneInfo = laneInfo.append(String.valueOf(11 - i));
		}

		final int[] problemLaneInfo = new int[laneInfo.length()];

		for (int i = 0; i < laneInfo.length(); ++i) {
			problemLaneInfo[i] = Integer.parseInt(String.valueOf(laneInfo.charAt(i)));
		}
		return problemLaneInfo;
	}

	public final String getProblemLanesText(final int[] lanes) {
		String laneInfo = null;
		if (lanes == null || lanes.length == 0) {
			LOG.trace("problem lane info not found");
			return "NULL";
		}

		laneInfo = String.valueOf(lanes[0]);

		if (lanes[0] != 0) {
			for (int i = 1; i < lanes.length; ++i) {
				// if (i >= lanes.length) break label155;
				laneInfo = String.valueOf(new StringBuffer(laneInfo).append(" ").append(lanes[i]));
			}
		} else {
			String laneInfoLane = "";
			for (int i = 1; i < lanes.length; ++i) {
				laneInfoLane = String.valueOf(new StringBuffer(laneInfoLane).append(" ").append(lanes[i]));
			}
			laneInfo = String.valueOf(laneInfoLane).concat("&SH");
			laneInfo = laneInfo.substring(1, laneInfo.length());
		}

		return laneInfo;
	}

	public final boolean isWithinAtAftRange(final float ref, final float exitRef, final int dir, final float dnRange,
			final float upRange) {
		boolean out = false;
		if (dir == 1) {
			if ((ref <= exitRef + dnRange) && (ref >= exitRef - upRange)) {
				out = true;
			}

		} else if ((ref >= exitRef - dnRange) && (ref <= exitRef + upRange)) {
			out = true;
		}

		return out;
	}

	public final void setExitAtAftUptoInfo(final TEMEventDetail event, final float dnRange, final float upRange) {
		LOG.debug("Entering setExitAtAftUptoInfo. irid=" + event.getIrId());

		Vector allExitList = new Vector();
		int dir = 0;
		float dnPointKm = (float) -99.00;
		String roadName = null;

		try {
			dir = event.getDir();
			dnPointKm = event.getDnPointKm();
			roadName = event.getRoadName();
		} catch (final Exception e) {
			LOG.debug("Event can't be read: " + e.getMessage(), e);
		}

		String problemEwayRange[] = null;

		try {
			if (ExpresswayName.TUN.equalsIgnoreCase(roadName)) {
				problemEwayRange = dataConfig.getMinMaxKmList(ExpresswayName.CTE, Boolean.FALSE);
			} else {
				problemEwayRange = dataConfig.getMinMaxKmList(roadName, Boolean.FALSE);
			}
		} catch (final TEMException temEx) {
			LOG.error("Exception caught: " + temEx.getMessage(), temEx);
		}

		final float maxProblemEwayKm = new Float(problemEwayRange[1]).floatValue();
		final float minProblemEwayKm = new Float(problemEwayRange[0]).floatValue();
		boolean getAtAftExitMessage = false;
		boolean getAftQendExitMessage = false;
		boolean getUptoExitMessage = false;
		boolean getExitBBeforEventLoc = false;
		this.dbSource = (new DbSource()).getDbSource();
		float QEndKm = event.getEwayCongtEndPointKm();

		if (event.getCongtStatus() == 0) {
			QEndKm = event.getDnPointKm();
		}

		try {
			allExitList = EwayObject.getAllExits(this.dbSource, new EwayObjectSelection(), true, dir, roadName);
			// Suharman 08/11/2013
			// Downgraded ECP
			// final String ECPRange[] = dataConfig.getMinMaxKmList(ExpresswayName.ECP, Boolean.FALSE);
			// final float maxECPKm = (new Float(ECPRange[1])).floatValue();

			final String MCERange[] = dataConfig.getMinMaxKmList(ExpresswayName.MCE, Boolean.FALSE);
			final float maxMCEKm = (new Float(MCERange[1])).floatValue();

			LOG.debug("setExitAtAftUptoInfo::dir = " + dir + ", allExitList.size = " + allExitList.size());

			Vector tempObjects = new Vector();

			// Suharman 08/11/2013
			// TODO: For MCE this portion need to be take out since some part of ECP expressway will be downgraded that
			// linked to AYE expressway
			/*
			 * if ((dir == 2) && ExpresswayName.ECP.equals(roadName)) { tempObjects = EwayObject.getObjs(this.dbSource,
			 * new EwayObjectSelection(), true, 2, ExpresswayName.AYE, "EXI");
			 * 
			 * for (int i = 0; i < tempObjects.size(); i++) { final float tempRefKm = ((EwayObject)
			 * tempObjects.elementAt(i)).getRefPoint(); ((EwayObject) tempObjects.elementAt(i)).setRefPoint(tempRefKm +
			 * maxECPKm); allExitList.addElement(tempObjects.elementAt(i)); }
			 * 
			 * } else if ((event.getDir() == 1) && ExpresswayName.AYE.equals(event.getRoadName())) { tempObjects =
			 * EwayObject.getObjs(this.dbSource, new EwayObjectSelection(), true, 1, ExpresswayName.ECP, "EXI");
			 * 
			 * for (int i = 0; i < tempObjects.size(); i++) { final float tempRefKm = ((EwayObject)
			 * tempObjects.elementAt(i)).getRefPoint(); ((EwayObject) tempObjects.elementAt(i)).setRefPoint(tempRefKm -
			 * maxECPKm); allExitList.addElement(tempObjects.elementAt(i)); }
			 * 
			 * }
			 */

			// MCE incident affecting AYE expressway
			if (ExpresswayName.MCE.equals(roadName)) {
				if (dir == 1) {
					tempObjects = EwayObject.getObjs(this.dbSource, new EwayObjectSelection(), true, 2,
							ExpresswayName.AYE, "EXI");
					for (int i = 0; i < tempObjects.size(); i++) {
						final float tempRefKm = ((EwayObject) tempObjects.elementAt(i)).getRefPoint();
						final int sign = event.getDir() * 2 - 3;

						((EwayObject) tempObjects.elementAt(i)).setRefPoint((tempRefKm + maxMCEKm) * sign);
						allExitList.addElement(tempObjects.elementAt(i));
					}
				}
			}

			float tempRefPoint = 0.0F;
			float lastExitRefKm = 0.0F;
			int i = 0;

			for (i = 0; i < allExitList.size(); i++) {
				tempRefPoint = ((EwayObject) allExitList.elementAt(i)).getRefPoint();

				if (i == 0) {
					lastExitRefKm = tempRefPoint;
				}

				if ((dir == 1) && (tempRefPoint > lastExitRefKm)) {
					lastExitRefKm = tempRefPoint;
					continue;
				}

				if ((dir == 2) && (tempRefPoint < lastExitRefKm)) {
					lastExitRefKm = tempRefPoint;
				}
			}

			setLastExitReferenceKm(lastExitRefKm);

			i = 0;
			do {
				if ((getUptoExitMessage && getAtAftExitMessage && getAftQendExitMessage) || (i >= allExitList.size())) {
					break;
				}

				final float ref = ((EwayObject) allExitList.elementAt(i)).getRefPoint();
				final int inhibition = ((EwayObject) allExitList.elementAt(i)).getInhibition();
				final String exitName = ((EwayObject) allExitList.elementAt(i)).getSlipDesc();
				final String objID = ((EwayObject) allExitList.elementAt(i)).getObjID();
				float dnPointKmDnIR = -99F;

				if (event.getDnPointKmOfDnEvent() > 0.0F) {
					dnPointKmDnIR = event.getDnPointKmOfDnEvent();
				} else {
					dnPointKmDnIR = dnPointKm;
				}

				LOG.debug("setExitAtAftUptoInfo::ref[" + ref + "] exitName[" + exitName + "] objID[" + objID
						+ "] dnPointKmOfDnEvent[" + event.getDnPointKmOfDnEvent() + "] dnPointKm[" + dnPointKm
						+ "] dnPointKmDnIR[" + dnPointKmDnIR + "] QEndKm=[" + QEndKm + "] inhibition[" + inhibition
						+ "] i[" + i + "]");

				if (inhibition == 0) {
					if (dir == 1) {
						if (ref >= dnPointKmDnIR) {
							getEventUpToInfoArray()[0] = "TO";
							getEventUpToInfoArray()[1] = exitName;
							this.exitARef = ref;
							this.exitAObj = objID;
						}
					} else if (ref <= dnPointKmDnIR) {
						getEventUpToInfoArray()[0] = "TO";
						getEventUpToInfoArray()[1] = exitName;
						this.exitARef = ref;
						this.exitAObj = objID;
					}
				}

				if (!getExitBBeforEventLoc && (inhibition == 0)) {
					if (dir == 1) {
						if (ref < dnPointKm) {
							this.exitB = exitName;
							this.exitBRef = ref;
							this.exitBObj = objID;
							getExitBBeforEventLoc = true;
						}
					} else if (ref > dnPointKm) {
						this.exitB = exitName;
						this.exitBRef = ref;
						this.exitBObj = objID;
						getExitBBeforEventLoc = true;
					}
				}

				if (!getAtAftExitMessage || (event.getLocCode() == 1)) {
					if (event.getLocCode() == 1) {
						if (objID.equals(event.getLocDetail().trim())) {
							this.exitALoc = exitName;
							this.exitARef = ref;
							this.exitA = exitName;
							this.eventATorAFTInfoArray[0] = "AT";
							this.eventATorAFTInfoArray[1] = exitName;
							// set the exit name only if the exit is not
							// inhibited
							if (inhibition == 0) {
								getEventUpToInfoArray()[0] = "TO";
								getEventUpToInfoArray()[1] = exitName;
								this.exitAObj = objID;
							}
							getAtAftExitMessage = true;
						}
					} else {
						float dnPointKmUpIR = -99F;
						if (event.getDnPointKmOfUpEvent() > 0.0F) {
							dnPointKmUpIR = event.getDnPointKmOfUpEvent();
						} else {
							dnPointKmUpIR = dnPointKm;
						}

						final boolean withinAtAftRange = isWithinAtAftRange(dnPointKmUpIR, ref, dir, dnRange, upRange);
						LOG.debug("withinAtAftRange = " + withinAtAftRange);
						if (inhibition == 0) {
							if (withinAtAftRange) {
								this.eventATorAFTInfoArray[0] = "AT";
								this.eventATorAFTInfoArray[1] = exitName;
								getAtAftExitMessage = true;
							} else if (dir == 1) {
								if (ref < dnPointKmUpIR) {
									this.eventATorAFTInfoArray[0] = "AFT";
									this.eventATorAFTInfoArray[1] = exitName;
									getAtAftExitMessage = true;
								}
							} else if (ref > dnPointKmUpIR) {
								this.eventATorAFTInfoArray[0] = "AFT";
								this.eventATorAFTInfoArray[1] = exitName;
								getAtAftExitMessage = true;
							}
						}
					}
				}

				if (inhibition == 0) {
					if (dir == 1) {
						// Entao 21 Feb 2014
						// Definition of location and short form in VMS messages (RP147_Knowledge Base Requirement
						// Specification v7.7_submitted.doc Appendix B)
						// ExitA: Nearest exit downstream or at event location
						// ExitB: Nearest exit upstream of (excluding at) event location
						// ExitD: Nearest exit upstream of (excluding at) tail end of congestion (or event location)
						//
						// In the case where the queue end is at the same KM mark as the last reference road of the
						// Eway,
						// the scenario should be specially handled.
						if (ref < QEndKm) {
							this.exitD = exitName;
							this.exitDRef = ref;
							this.exitDObj = objID;
							getAftQendExitMessage = true;
							getUptoExitMessage = true;
						}
					} else if (ref > QEndKm) {
						this.exitD = exitName;
						this.exitDRef = ref;
						this.exitDObj = objID;
						getAftQendExitMessage = true;
						getUptoExitMessage = true;
					}
				}

				i++;
				if (i == allExitList.size()) {
					getAftQendExitMessage = true;
					getUptoExitMessage = true;
					getAtAftExitMessage = true;
				}

				LOG.debug("getAftQendExitMessage[" + getAftQendExitMessage + "], getExitBBeforEventLoc["
						+ getExitBBeforEventLoc + "], getUptoExitMessage[" + getUptoExitMessage
						+ "], getAtAftExitMessage[" + getAtAftExitMessage + "]");
				
				
			} while (true);

			if (this.exitALoc.equals("") || this.exitALoc.equals("null") || (this.exitALoc == null)) {
				this.exitALoc = "NULL";
			}

			if (this.eventUpToInfoArray[1].equals("") || this.eventUpToInfoArray[1].equals("null")
					|| (this.eventUpToInfoArray[1] == null)) {
				this.eventUpToInfoArray[1] = "NULL";
			}

			if (this.eventATorAFTInfoArray[1].equals("") || "null".equalsIgnoreCase(this.eventATorAFTInfoArray[1])
					|| (this.eventATorAFTInfoArray[1] == null)) {
				this.eventATorAFTInfoArray[1] = "NULL";
			}

			if (this.exitD.equals("") || "null".equalsIgnoreCase(this.exitD) || (this.exitD == null)) {
				this.exitD = "???";

				if (dir == 1) {
					this.exitDRef = minProblemEwayKm - 0.05F;
				} else {
					this.exitDRef = maxProblemEwayKm + 0.05F;
				}

				// Suharman 08 Nov 2013
				// Special case for MCE direction towards AYE(TUAS) = 2, to get the latest exit
				if (dir == 2 && ExpresswayName.MCE.equals(roadName)) {
					this.exitD = ((EwayObject) allExitList.elementAt(allExitList.size() - 1)).getSlipDesc();
				}
			}

			if (this.exitB.equals("") || "null".equalsIgnoreCase(this.exitB) || (this.exitB == null)) {
				this.exitB = "NULL";

				if (dir == 1) {
					this.exitBRef = minProblemEwayKm - 0.05F;
				} else {
					this.exitBRef = maxProblemEwayKm + 0.05F;
				}
			}

			if (event.getLocCode() == 1) {
				this.exitA = this.eventATorAFTInfoArray[1];
			} else {
				this.exitA = this.getEventUpToInfoArray()[1];
			}

			LOG.debug("EventUpTo[" + getEventUpToInfoArray()[1] + "] eventATorAFT[" + this.eventATorAFTInfoArray[1]
					+ "] exitA[" + exitA + "], exitB[" + exitB + "], exitD[" + exitD + "]");
		} catch (final Exception e) {
			LOG.debug("Exception caught on setExitAtUpToInfo()=" + e.toString());
		} finally {
			try {
				this.dbSource.disconnect();
			} catch (final Exception e) {
				LOG.debug("Exception caught on setExitAtUpToInfo()= " + e.toString(), e);
			}
		}
	}

	public final void setExitAtAftUptoInfo2(final TEMEventDetail event, final float dnRange, final float upRange) {
		Vector allExitList = new Vector();
		int dir = 0;
		float dnPointKm = (float) -99.00;
		String roadName = null;

		try {
			dir = event.getDir();
			dnPointKm = event.getDnPointKm();
			roadName = event.getRoadName();
		} catch (final Exception e) {
			LOG.trace("Event can't be read: " + e.toString());
		}

		String problemEwayRange[] = null;
		try {
			if (ExpresswayName.TUN.equalsIgnoreCase(roadName)) {
				problemEwayRange = dataConfig.getMinMaxKmList(ExpresswayName.CTE, Boolean.FALSE);
			} else {
				problemEwayRange = dataConfig.getMinMaxKmList(roadName, Boolean.FALSE);
			}
		} catch (final TEMException temEx) {
			LOG.error("Exception caught: " + temEx.getMessage(), temEx);
		}

		final float maxProblemEwayKm = new Float(problemEwayRange[1]).floatValue();
		final float minProblemEwayKm = new Float(problemEwayRange[0]).floatValue();
		boolean getAtAftExitMessage = false;
		boolean getAftQendExitMessage = false;
		boolean getUptoExitMessage = false;
		boolean getExitBBeforEventLoc = false;
		this.dbSource = (new DbSource()).getDbSource();
		float QEndKm = event.getEwayCongtEndPointKm();

		if (event.getCongtStatus() == 0) {
			QEndKm = event.getDnPointKm();
		}

		try {
			allExitList = EwayObject.getAllExits(this.dbSource, new EwayObjectSelection(), true, dir, roadName);
			final String ECPRange[] = dataConfig.getMinMaxKmList(ExpresswayName.ECP, Boolean.FALSE);
			final float maxECPKm = (new Float(ECPRange[1])).floatValue();

			Vector tempObjects = new Vector();

			if ((dir == 2) && ExpresswayName.ECP.equals(roadName)) {
				tempObjects = EwayObject.getObjs(this.dbSource, new EwayObjectSelection(), true, 2, ExpresswayName.AYE,
						"EXI");

				for (int i = 0; i < tempObjects.size(); i++) {
					final float tempRefKm = ((EwayObject) tempObjects.elementAt(i)).getRefPoint();

					((EwayObject) tempObjects.elementAt(i)).setRefPoint(tempRefKm + maxECPKm);

					allExitList.addElement(tempObjects.elementAt(i));
				}

			} else if ((event.getDir() == 1) && ExpresswayName.AYE.equals(event.getRoadName())) {
				tempObjects = EwayObject.getObjs(this.dbSource, new EwayObjectSelection(), true, 1, ExpresswayName.ECP,
						"EXI");

				for (int i = 0; i < tempObjects.size(); i++) {
					final float tempRefKm = ((EwayObject) tempObjects.elementAt(i)).getRefPoint();
					((EwayObject) tempObjects.elementAt(i)).setRefPoint(tempRefKm - maxECPKm);
					allExitList.addElement(tempObjects.elementAt(i));
				}

			}
			float tempRefPoint = 0.0F;
			float lastExitRefKm = 0.0F;
			int i;

			for (i = 0; i < allExitList.size(); i++) {
				tempRefPoint = ((EwayObject) allExitList.elementAt(i)).getRefPoint();
				if (i == 0) {
					lastExitRefKm = tempRefPoint;
				}

				if ((dir == 1) && (tempRefPoint > lastExitRefKm)) {
					lastExitRefKm = tempRefPoint;
					continue;
				}

				if ((dir == 2) && (tempRefPoint < lastExitRefKm)) {
					lastExitRefKm = tempRefPoint;
				}
			}

			setLastExitReferenceKm(lastExitRefKm);
			i = 0;
			do {
				if ((getUptoExitMessage && getAtAftExitMessage && getAftQendExitMessage) || (i >= allExitList.size())) {
					break;
				}

				final float ref = ((EwayObject) allExitList.elementAt(i)).getRefPoint();
				final int inhibition = ((EwayObject) allExitList.elementAt(i)).getInhibition();
				final String exitName = ((EwayObject) allExitList.elementAt(i)).getSlipDesc();
				final String objID = ((EwayObject) allExitList.elementAt(i)).getObjID();
				float dnPointKmDnIR = -99F;

				if (event.getDnPointKmOfDnEvent() > 0.0F) {
					dnPointKmDnIR = event.getDnPointKmOfDnEvent();
				} else {
					dnPointKmDnIR = dnPointKm;
				}

				if (inhibition == 0) {
					if (dir == 1) {
						if (ref >= dnPointKmDnIR) {
							getEventUpToInfoArray()[0] = "TO";
							getEventUpToInfoArray()[1] = exitName;
							this.exitARef2 = ref;
						}
					} else if (ref <= dnPointKmDnIR) {
						getEventUpToInfoArray()[0] = "TO";
						getEventUpToInfoArray()[1] = exitName;
						this.exitARef2 = ref;
					}
				}

				if (!getExitBBeforEventLoc && (inhibition == 0)) {
					if (dir == 1) {
						if (ref < dnPointKm) {
							this.exitB2 = exitName;
							this.exitBRef2 = ref;
							getExitBBeforEventLoc = true;
						}
					} else if (ref >= dnPointKm) {
						this.exitB2 = exitName;
						this.exitBRef2 = ref;
						getExitBBeforEventLoc = true;
					}
				}

				if (!getAtAftExitMessage || (event.getLocCode() == 1)) {
					if (event.getLocCode() == 1) {
						if (objID.equals(event.getLocDetail())) {
							this.exitALoc = exitName;
							this.exitARef2 = ref;
							this.exitA2 = exitName;
							this.eventATorAFTInfoArray[0] = "AT";
							this.eventATorAFTInfoArray[1] = exitName;
							// set the exit name only if the exit is not
							// inhibited
							if (inhibition == 0) {
								getEventUpToInfoArray()[0] = "TO";
								getEventUpToInfoArray()[1] = exitName;
							}
							getAtAftExitMessage = true;

						}
					} else {
						float dnPointKmUpIR = -99F;
						if (event.getDnPointKmOfUpEvent() > 0.0F) {
							dnPointKmUpIR = event.getDnPointKmOfUpEvent();
						} else {
							dnPointKmUpIR = dnPointKm;
						}

						final boolean withinAtAftRange = isWithinAtAftRange(dnPointKmUpIR, ref, dir, dnRange, upRange);
						if (inhibition == 0) {
							if (withinAtAftRange) {
								this.eventATorAFTInfoArray[0] = "AT";
								this.eventATorAFTInfoArray[1] = exitName;
								getAtAftExitMessage = true;
							} else if (dir == 1) {
								if (ref < dnPointKmUpIR) {
									this.eventATorAFTInfoArray[0] = "AFT";
									this.eventATorAFTInfoArray[1] = exitName;
									getAtAftExitMessage = true;
								}
							} else if (ref > dnPointKmUpIR) {
								this.eventATorAFTInfoArray[0] = "AFT";
								this.eventATorAFTInfoArray[1] = exitName;
								getAtAftExitMessage = true;
							}
						}
					}
				}

				if (inhibition == 0) {
					if (dir == 1) {
						if (ref < QEndKm) {
							this.exitD2 = exitName;
							this.exitDRef2 = ref;
							this.exitD2Obj = objID;
							getAftQendExitMessage = true;
							getUptoExitMessage = true;
						}
					} else if (ref > QEndKm) {
						this.exitD2 = exitName;
						this.exitDRef2 = ref;
						this.exitD2Obj = objID;
						getAftQendExitMessage = true;
						getUptoExitMessage = true;
					}
				}

				i++;
				if (i == allExitList.size()) {
					getAftQendExitMessage = true;
					getUptoExitMessage = true;
					getAtAftExitMessage = true;
				}
			} while (true);

			if (this.exitALoc.equals("") || this.exitALoc.equals("null") || (this.exitALoc == null)) {
				this.exitALoc = "NULL";
			}

			if (this.eventUpToInfoArray[1].equals("") || this.eventUpToInfoArray[1].equals("null")
					|| (this.eventUpToInfoArray[1] == null)) {
				this.eventUpToInfoArray[1] = "NULL";
			}

			if (this.eventATorAFTInfoArray[1].equals("") || this.eventATorAFTInfoArray[1].equals("null")
					|| this.eventATorAFTInfoArray[1].equals("NULL") || (this.eventATorAFTInfoArray[1] == null)) {
				this.eventATorAFTInfoArray[1] = "NULL";
			}

			if (this.exitD2.equals("") || this.exitD2.equals("null") || this.exitD2.equals("NULL")
					|| (this.exitD2 == null)) {
				this.exitD2 = "???";
				if (dir == 1) {
					this.exitDRef2 = minProblemEwayKm - 0.05F;
				} else {
					this.exitDRef2 = maxProblemEwayKm + 0.05F;
				}
			}

			if (this.exitB2.equals("") || this.exitB2.equals("null") || this.exitB2.equals("NULL")
					|| (this.exitB2 == null)) {
				this.exitB2 = "NULL";
				if (dir == 1) {
					this.exitBRef2 = minProblemEwayKm - 0.05F;
				} else {
					this.exitBRef2 = maxProblemEwayKm + 0.05F;
				}
			}
			this.exitA2 = this.eventUpToInfoArray[1];
		} catch (final Exception e) {
			LOG.trace("Config " + e.toString());
		} finally {
			try {
				this.dbSource.disconnect();

			} catch (final Exception e) {
				LOG.trace("Config " + e.toString(), e);
			}
		}
	}

	public final void setExitABCD(final TEMEventDetail e1, final TEMEventDetail e2, final float dnRange,
			final float upRange) {

		String[] tempAtAftInfo = { "", "" };
		final String roadName1 = e1.getRoadName();
		final String roadName2 = e2.getRoadName();

		if (roadName1.equals(roadName2)) {
			final EventProcessor ep = new EventProcessor(e1, e2);

			setExitAtAftUptoInfo(ep.getUpStreamEvent(), dnRange, upRange);

			tempAtAftInfo = this.eventATorAFTInfoArray;

			setExitAtAftUptoInfo(ep.getDnStreamEvent(), dnRange, upRange);

			this.eventATorAFTInfoArray = tempAtAftInfo;
		} else {
			setExitAtAftUptoInfo(e2, dnRange, upRange);
			final String tempAdjExitD = this.exitD;
			setExitAtAftUptoInfo(e2, dnRange, upRange);
			this.adjEwayExitD = tempAdjExitD;
		}
	}

	public void setEaExitABD(final TEMEventDetail event, final int eventNo) {
		LOG.debug("Entering setEaExitABD");

		EaObject eaObj = null;
		String exitName = "";
		float exitRefPt = 0.0f;
		float evtDnRefPt = 0.0f;
		float evtUpRefPt = 0.0f;

		// YL added for EA full graphic
		String leftUpStreamRefName = "";
		String leftDnStreamRefName = "";
		String rightUpStreamRefName = "";
		String rightDnStreamRefName = "";
		String leftUpStreamExitName = "";
		String rightUpStreamExitName = "";

		float leftUpStreamRefKm = 0.0F;
		float leftDnStreamRefKm = 0.0F;
		float rightUpStreamRefKm = 0.0F;
		float rightDnStreamRefKm = 0.0F;
		float leftUpStreamExitKm = 0.0F;
		float rightUpStreamExitKm = 0.0F;

		try {
			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}

			LOG.debug("LocCode[" + event.getLocCode() + "], Dir[" + event.getDir() + "], RoadName["
					+ event.getRoadName() + "], EaId[" + event.getEaId() + "]");

			if (event.getLocCode() == LocationCode.EA_CONNECTING_ROAD
					|| event.getLocCode() == LocationCode.EA_LEADING_ROAD) {
				// CN/LR

				if (event.getDir() == 1) {

					// CN/LR also use full graphic display
					// step 1: from EAC_ROAD_CONFIG get the km of the CN/LR on
					// the EAC
					// step 2: get the Road name on EAC in Step 1 (road name 1)
					// step 3: get the reference road name of the leading road
					// (road name 2)
					// step 4: compare the km of road name 1 & road name 2

					DBConnect dbLive = DBConnect.getLiveConnection();

					OracleResultSet rs = null;
					OracleResultSet rs1a = null;
					OracleResultSet rs1b = null;
					OracleResultSet rs1c = null;
					OracleResultSet rs2 = null;
					OracleResultSet rs3 = null;
					OracleResultSet rs4 = null;

					try {

						String eventRoadName = event.getRoadName();
						String eventEacId = event.getEaId();
						String roadID = event.getLocDetail();
						
						String RoadType = event.getLocCode() == LocationCode.EA_CONNECTING_ROAD? "CN" : "LR";

						String sql_string;
						boolean isUniqueRoadName = EaObject
								.isUniqueCNLRRoadName(dbLive,
										eventRoadName.toUpperCase());
						if (isUniqueRoadName) {
							sql_string = "SELECT ROAD_ID,DIR FROM EAC_ROAD_CONFIG"
									+ " WHERE UPPER(ROAD_NAME) = '"
									+ eventRoadName.toUpperCase()
									+ "' AND EAC_ID = '"
									+ eventEacId
									+ "' AND ROAD_TYPE IN ('" + RoadType + "')";
						} else {
							sql_string = "SELECT ROAD_ID,DIR FROM EAC_ROAD_CONFIG"
									+ " WHERE UPPER(ROAD_NAME) = '"
									+ eventRoadName.toUpperCase()
									+ "' AND EAC_ID = '"
									+ eventEacId
									+ "' AND ROAD_TYPE IN ('"
									+ RoadType
									+ "')"
									+ " AND ROAD_ID = '" + roadID + "'";
						}

						LOG.trace("yl2222_getCnLrName= " + sql_string);

						rs = dbLive.executeQuery(sql_string);
						

						String getCnLrName = "";
						int getCnLrDir = 0;

						if (rs.next()) {
							getCnLrName = rs.getString(1);
							getCnLrDir = rs.getInt(2);
						}

						try {
							if (rs != null) {
								rs.close();
							}
						} catch (SQLException e) {
							LOG.error("Error in closing ResultSet rs", e);
							e.printStackTrace();
						}

						LOG.trace("yl2222_getCnLrName= " + getCnLrName);
						LOG.trace("yl2222_getCnLrDir= " + getCnLrDir);

						String sql_string1a = "SELECT COUNT(*) FROM EAC_OBJECT_LAYOUT " + "WHERE OBJ_LOCATION_ID = '"
								+ getCnLrName + "'" + " AND OBJ_TYPE IN ('RVMS','CVMS')";

						LOG.trace("yl2222_sql_string1a= " + sql_string1a);

						rs1a = dbLive.executeQuery(sql_string1a);

						int getCnLrAvmsNo = 0;
						if (rs1a.next()) {
							getCnLrAvmsNo = rs1a.getInt(1);
						}

						try {
							if (rs1a != null) {
								rs1a.close();
							}
						} catch (SQLException e) {
							LOG.error("Error in closing ResultSet rs1a", e);
							e.printStackTrace();
						}

						LOG.trace("yl2222_getCnLrAvmsNo= " + getCnLrAvmsNo);

						if (getCnLrAvmsNo > 0) {
							String sql_string1b = "SELECT OBJ_ID, REF_POINT FROM EAC_OBJECT_LAYOUT "
									+ "WHERE OBJ_LOCATION_ID = '" + getCnLrName + "'"
									+ " AND OBJ_TYPE IN ('RVMS','CVMS')";

							LOG.trace("yl2222_getCnLrAvmsId_sql= " + sql_string1b);

							rs1b = dbLive.executeQuery(sql_string1b);

							String getCnLrAvmsId = "";
							float getCnLrAvmsKm = 0;

							if (rs1b.next()) {
								getCnLrAvmsId = rs1b.getString(1);
								getCnLrAvmsKm = rs1b.getFloat(2);
							}

							try {
								if (rs1b != null) {
									rs1b.close();
								}
							} catch (SQLException e) {
								LOG.error("Error in closing ResultSet rs1b", e);
								e.printStackTrace();
							}

							LOG.trace("yl2222_getCnLrAvmsId= " + getCnLrAvmsId);
							LOG.trace("yl2222_getCnLrAvmsKm= " + getCnLrAvmsKm);
							// the km of CN/LR on EAC

							this.setCnLrAvmsKm(event, getCnLrAvmsKm);

							String sql_string1c = "SELECT PRIORITY_DIR FROM EAC_OBJECT_LAYOUT " + "WHERE OBJ_ID = '"
									+ getCnLrName + "'";

							LOG.trace("yl2222_getCnLrDir_sql= " + sql_string1c);

							rs1c = dbLive.executeQuery(sql_string1c);
							int getCnLrDirOnEac = 0;

							if (rs1c.next()) {
								getCnLrDirOnEac = rs1c.getInt(1);
							}

							try {
								if (rs1c != null) {
									rs1c.close();
								}
							} catch (SQLException e) {
								LOG.error("Error in closing ResultSet rs1c", e);
								e.printStackTrace();
							}

							this.setCnLrAvmsKm(event, getCnLrAvmsKm);

							String sql_string2 = "SELECT REF_POINT FROM EAC_OBJECT_LAYOUT " + "WHERE OBJ_ID = '"
									+ getCnLrName + "'" + " AND OBJ_TYPE IN ('CN','LR')";

							LOG.trace("yl2222_getCnLrKm_sql= " + sql_string2);

							rs2 = dbLive.executeQuery(sql_string2);

							float getCnLrKm = 0;
							if (rs2.next()) {
								getCnLrKm = rs2.getFloat(1);
							}

							try {
								if (rs2 != null) {
									rs2.close();
								}
							} catch (SQLException e) {
								LOG.error("Error in closing ResultSet rs2", e);
								e.printStackTrace();
							}

							LOG.trace("yl2222_getCnLrKm= " + getCnLrKm);

							// the km of CN/LR on EAC

							if (getCnLrDirOnEac == 0 || getCnLrDirOnEac == 1) {

								String sql_string3 = "SELECT SHORT_NAME FROM EAC_ROAD_CONFIG WHERE EAC_ID = '"
										+ eventEacId + "' AND ROAD_TYPE = 'EAC' AND DIR = " + getCnLrDir
										+ " AND START_KM <= " + getCnLrKm + " AND END_KM > " + getCnLrKm;

								LOG.trace("yl2222_getCnLrEacRoadName= " + sql_string3);

								rs3 = dbLive.executeQuery(sql_string3);

								String CnLrEacRoadName = "";

								if (rs3.next()) {
									CnLrEacRoadName = rs3.getString(1);
								}

								try {
									if (rs3 != null) {
										rs3.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rs3", e);
									e.printStackTrace();
								}

								LOG.trace("yl1111_CnLrEacRoadName= " + CnLrEacRoadName);
								this.setRefRoadNameForCnLr(event, CnLrEacRoadName);

								int CnLrEacRoadNameLength = CnLrEacRoadName.length();

								// reference road name length <=10, display the road name on 1 line
								if (CnLrEacRoadNameLength <= TEMPpty.eaRvmsCharMax_FG) {
									this.setRefRoadNameForCnLrLine1(event, CnLrEacRoadName);
									this.setRefRoadNameForCnLrLine2(event, "");

								} else {
									// reference road name length > 10, display the road name on 2 lines
									String name1Part1 = "";
									String name1Part2 = "";

									Vector roadName2Lines = splitEACRoadName2Lines(CnLrEacRoadName, TEMPpty.eaRvmsCharMax_FG);
									name1Part1 = (String) roadName2Lines.get(0);
									name1Part2 = (String) roadName2Lines.get(1);

									/*
									// separate the name by space
									String[] a1 = CnLrEacRoadName.split("\\ ");

									int length10 = a1[0].length();
									int length11 = a1[1].length();

									if ((length10 + length11 + 1) > TEMPpty.eaRvmsCharMax_FG) {
										name1Part1 = CnLrEacRoadName.substring(0, length10);
										name1Part2 = CnLrEacRoadName.substring(length10 + 1);
									} else {
										int length12 = a1[2].length();

										if ((length10 + length11 + length12 + 2) > TEMPpty.eaRvmsCharMax_FG) {
											name1Part1 = CnLrEacRoadName.substring(0, length10 + length11 + 1);
											name1Part2 = CnLrEacRoadName.substring(length10 + length11 + 2);
										} else {
											// int length13 = a1[3].length();
											name1Part1 = CnLrEacRoadName.substring(0, length10 + length11 + length12
													+ 2);
											name1Part2 = CnLrEacRoadName.substring(length10 + length11 + length12 + 3);
										}
									}
									*/

									this.setRefRoadNameForCnLrLine1(event, name1Part1);
									this.setRefRoadNameForCnLrLine2(event, name1Part2);
								}
							}

							else {

								String sql_string3 = "SELECT SHORT_NAME FROM EAC_ROAD_CONFIG WHERE EAC_ID = '"
										+ eventEacId + "' AND ROAD_TYPE = 'EAC' AND DIR = " + getCnLrDir
										+ " AND START_KM  <= " // WangDa modified to fix bug
										+ getCnLrKm + " ORDER BY END_KM DESC";

								LOG.trace("yl2222_getCnLrEacRoadName= " + sql_string3);

								rs3 = dbLive.executeQuery(sql_string3);

								String CnLrEacRoadName = "";
								if (rs3.next()) {
									CnLrEacRoadName = rs3.getString(1);
								}

								try {
									if (rs3 != null) {
										rs3.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rs3", e);
									e.printStackTrace();
								}

								LOG.trace("yl2222_CnLrEacRoadName= " + CnLrEacRoadName);
								this.setRefRoadNameForCnLr(event, CnLrEacRoadName);

								int CnLrEacRoadNameLength = CnLrEacRoadName.length();

								// reference road name length <=10, display the road name on 1 line
								if (CnLrEacRoadNameLength <= TEMPpty.eaRvmsCharMax_FG) {
									this.setRefRoadNameForCnLrLine1(event, CnLrEacRoadName);
									this.setRefRoadNameForCnLrLine2(event, "");

								} else {
									// reference road name length >10, display the road name on 2 lines
									String name1Part1 = "";
									String name1Part2 = "";

									Vector roadName2Lines = splitEACRoadName2Lines(CnLrEacRoadName, TEMPpty.eaRvmsCharMax_FG);
									name1Part1 = (String) roadName2Lines.get(0);
									name1Part2 = (String) roadName2Lines.get(1);

									this.setRefRoadNameForCnLrLine1(event, name1Part1);
									this.setRefRoadNameForCnLrLine2(event, name1Part2);
								}

							}

						}
					} catch (SQLException e) {
						LOG.error("Error in getRefRoadDirFromDatabase(). " + e.getMessage(), e);
					} finally {
						try {
							if (rs != null) {
								rs.close();
							}
							if (rs1a != null) {
								rs1a.close();
							}
							if (rs1b != null) {
								rs1b.close();
							}
							if (rs1c != null) {
								rs1c.close();
							}
							if (rs2 != null) {
								rs2.close();
							}
							if (rs3 != null) {
								rs3.close();
							}
							if (rs4 != null) {
								rs4.close();
							}
							dbLive.dbClose();
						} catch (SQLException e) {
							LOG.error("Error in initEventMsgCodesFromDatabase(). " + e.getMessage(), e);
						}
					}
				}

				else if (event.getDir() == 2) {

					// CN/LR also use full graphic display
					// step 1: from EAC_ROAD_CONFIG get the km of the CN/LR on the EAC
					// step 2: get the Road name on EAC in Step 1 (road name 1)
					// step 3: get the reference road name of the leading road (road name 2)
					// step 4: compare the km of road name 1 & road name 2

					DBConnect dbLive = DBConnect.getLiveConnection();

					OracleResultSet rs = null;
					OracleResultSet rs1a = null;
					OracleResultSet rs1b = null;
					OracleResultSet rs1c = null; // WangDa added to fix bug
					OracleResultSet rs2 = null;
					OracleResultSet rs3 = null;
					OracleResultSet rs4 = null;

					String eventRoadName = event.getRoadName();
					String eventEacId = event.getEaId();
					String roadID = event.getLocDetail();

					try {
						String sql_string;
						boolean isUniqueRoadName = EaObject
								.isUniqueCNLRRoadName(dbLive,
										eventRoadName.toUpperCase());
						if (isUniqueRoadName) {
							sql_string = "SELECT ROAD_ID,DIR FROM EAC_ROAD_CONFIG"
									+ " WHERE UPPER(ROAD_NAME) = '"
									+ eventRoadName.toUpperCase()
									+ "' AND EAC_ID = '"
									+ eventEacId
									+ "' AND ROAD_TYPE IN ('CN','LR')";
						} else {
							sql_string = "SELECT ROAD_ID,DIR FROM EAC_ROAD_CONFIG"
									+ " WHERE UPPER(ROAD_NAME) = '"
									+ eventRoadName.toUpperCase()
									+ "' AND EAC_ID = '"
									+ eventEacId
									+ "' AND ROAD_TYPE IN ('CN','LR')"
									+ " AND ROAD_ID = '" + roadID + "'";
						}

						LOG.trace("yl2222_getCnLrName= " + sql_string);

						rs = dbLive.executeQuery(sql_string);

						String getCnLrName = "";
						int getCnLrDir = 0;

						if (rs.next()) {
							getCnLrName = rs.getString(1);
							getCnLrDir = rs.getInt(2);
						}

						try {
							if (rs != null) {
								rs.close();
							}
						} catch (SQLException e) {
							LOG.error("Error in closing ResultSet rs", e);
							e.printStackTrace();
						}

						LOG.trace("yl2222_getCnLrName= " + getCnLrName);
						LOG.trace("yl2222_getCnLrDir= " + getCnLrDir);

						String sql_string1a = "SELECT COUNT(*) FROM EAC_OBJECT_LAYOUT " + "WHERE OBJ_LOCATION_ID = '"
								+ getCnLrName + "'" + " AND OBJ_TYPE IN ('RVMS','CVMS')";

						LOG.trace("yl2222_sql_string1a= " + sql_string1a);

						rs1a = dbLive.executeQuery(sql_string1a);

						int getCnLrAvmsNo = 0;
						if (rs1a.next()) {
							getCnLrAvmsNo = rs1a.getInt(1);
						}

						try {
							if (rs1a != null) {
								rs1a.close();
							}
						} catch (SQLException e) {
							LOG.error("Error in closing ResultSet rs1a", e);
							e.printStackTrace();
						}

						LOG.trace("yl2222_getCnLrAvmsNo= " + getCnLrAvmsNo);
						if (getCnLrAvmsNo > 0) {
							String sql_string1b = "SELECT OBJ_ID, REF_POINT FROM EAC_OBJECT_LAYOUT "
									+ "WHERE OBJ_LOCATION_ID = '" + getCnLrName + "'"
									+ " AND OBJ_TYPE IN ('RVMS','CVMS')";

							LOG.trace("yl2222_getCnLrAvmsId_sql= " + sql_string1b);

							rs1b = dbLive.executeQuery(sql_string1b);

							String getCnLrAvmsId = "";
							float getCnLrAvmsKm = 0;

							if (rs1b.next()) {
								getCnLrAvmsId = rs1b.getString(1);
								getCnLrAvmsKm = rs1b.getFloat(2);
							}

							try {
								if (rs1b != null) {
									rs1b.close();
								}
							} catch (SQLException e) {
								LOG.error("Error in closing ResultSet rs1b", e);
								e.printStackTrace();
							}

							LOG.trace("yl2222_getCnLrAvmsId= " + getCnLrAvmsId);
							LOG.trace("yl2222_getCnLrAvmsKm= " + getCnLrAvmsKm);

							// the km of CN/LR on EAC

							// WangDa added to fix bug
							String sql_string1c = "SELECT PRIORITY_DIR FROM EAC_OBJECT_LAYOUT " + "WHERE OBJ_ID = '"
									+ getCnLrName + "'";

							LOG.trace("yl2222_getCnLrDir_sql= " + sql_string1c);

							rs1c = dbLive.executeQuery(sql_string1c);

							int getCnLrDirOnEac = 0;
							if (rs1c.next()) {
								getCnLrDirOnEac = rs1c.getInt(1);
							}

							try {
								if (rs1c != null) {
									rs1c.close();
								}
							} catch (SQLException e) {
								LOG.error("Error in closing ResultSet rs1c", e);
								e.printStackTrace();
							}

							this.setCnLrAvmsKm(event, getCnLrAvmsKm);

							// Added OBJ_LOCATION_ID condition by Tian He on 24/09/2014.
							// When we Find the ref-point, there is a case that we might get wrong result because CN connnecting EAC-to-EAC
							// (We might get another EAC instead of targeted EAC).
							String sql_string2 = "SELECT REF_POINT FROM EAC_OBJECT_LAYOUT " + "WHERE OBJ_ID = '"
									+ getCnLrName + "'" + " AND OBJ_TYPE IN ('CN','LR') AND OBJ_LOCATION_ID = '" + eventEacId + "'";

							LOG.trace("yl2222_getCnLrKm_sql= " + sql_string2);

							rs2 = dbLive.executeQuery(sql_string2);

							float getCnLrKm = 0;
							if (rs2.next()) {
								getCnLrKm = rs2.getFloat(1);
							}

							LOG.trace("yl2222_getCnLrKm= " + getCnLrKm);

							try {
								if (rs2 != null) {
									rs2.close();
								}
							} catch (SQLException e) {
								LOG.error("Error in closing ResultSet rs2", e);
								e.printStackTrace();
							}

							// the km of CN/LR on EAC
							if (getCnLrDirOnEac == 1) { // WangDa added to fix bug
								String sql_string3 = "SELECT SHORT_NAME FROM EAC_ROAD_CONFIG WHERE EAC_ID = '"
										+ eventEacId + "' AND ROAD_TYPE = 'EAC' AND DIR = " + getCnLrDir
										+ " AND START_KM <= " + getCnLrKm + " AND END_KM > " + getCnLrKm;

								LOG.trace("yl2222_getCnLrEacRoadName= " + sql_string3);

								rs3 = dbLive.executeQuery(sql_string3);

								String CnLrEacRoadName = "";
								if (rs3.next()) {
									CnLrEacRoadName = rs3.getString(1);
								}

								try {
									if (rs3 != null) {
										rs3.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rs3", e);
									e.printStackTrace();
								}

								LOG.trace("yl2222_CnLrEacRoadName= " + CnLrEacRoadName);
								this.setRefRoadNameForCnLr(event, CnLrEacRoadName);

								int CnLrEacRoadNameLength = CnLrEacRoadName.length();

								// reference road name length <=10, display the road name on 1 line
								if (CnLrEacRoadNameLength <= TEMPpty.eaRvmsCharMax_FG) {
									this.setRefRoadNameForCnLrLine1(event, CnLrEacRoadName);
									this.setRefRoadNameForCnLrLine2(event, "");

								} else {
									// reference road name length >10, display the road name on 2 lines
									String name1Part1 = "";
									String name1Part2 = "";

									Vector roadName2Lines = splitEACRoadName2Lines(CnLrEacRoadName, TEMPpty.eaRvmsCharMax_FG);
									name1Part1 = (String) roadName2Lines.get(0);
									name1Part2 = (String) roadName2Lines.get(1);

									this.setRefRoadNameForCnLrLine1(event, name1Part1);
									this.setRefRoadNameForCnLrLine2(event, name1Part2);
								}
							} else {
								String sql_string3 = "SELECT SHORT_NAME FROM EAC_ROAD_CONFIG WHERE EAC_ID = '"
										+ eventEacId + "' AND ROAD_TYPE = 'EAC' AND DIR = " + getCnLrDir
										+ " AND START_KM  < " // WangDa modified to fix bug
										+ getCnLrKm + " ORDER BY END_KM DESC";

								LOG.trace("yl2222_getCnLrEacRoadName= " + sql_string3);

								rs3 = dbLive.executeQuery(sql_string3);

								String CnLrEacRoadName = "";
								if (rs3.next()) {
									CnLrEacRoadName = rs3.getString(1);
								}

								try {
									if (rs3 != null) {
										rs3.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rs3", e);
									e.printStackTrace();
								}

								LOG.trace("yl2222_CnLrEacRoadName= " + CnLrEacRoadName);
								this.setRefRoadNameForCnLr(event, CnLrEacRoadName);

								int CnLrEacRoadNameLength = CnLrEacRoadName.length();

								// reference road name length <=10, display the road name on 1 line
								if (CnLrEacRoadNameLength <= TEMPpty.eaRvmsCharMax_FG) {
									this.setRefRoadNameForCnLrLine1(event, CnLrEacRoadName);
									this.setRefRoadNameForCnLrLine2(event, "");

								} else {
									// reference road name length >10, display the road name on 2 lines
									String name1Part1 = "";
									String name1Part2 = "";

									Vector roadName2Lines = splitEACRoadName2Lines(CnLrEacRoadName, TEMPpty.eaRvmsCharMax_FG);
									name1Part1 = (String) roadName2Lines.get(0);
									name1Part2 = (String) roadName2Lines.get(1);

									this.setRefRoadNameForCnLrLine1(event, name1Part1);
									this.setRefRoadNameForCnLrLine2(event, name1Part2);
								}
							}

							// String sql_string4 =
							// "SELECT OBJ_SHORT_NAME FROM EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
							// + getCnLrName +
							// "' AND OBJ_TYPE IN ('CN', 'LR') AND REF_POINT >= "
							// + event.getDnPointKm()
							// + " ORDER BY REF_POINT ASC";
							//
							//
							// LOG.trace("yl2222_getCnLrEacDnRefName= " + sql_string4);
							//
							//
							// rs4 = dbLive.executeQuery(sql_string4);
							// rs4.next();
							//
							// String CnLrEacDnRefName = rs4.getString(1);
							//
							// LOG.trace("yl2222_CnLrEacDnRefName= " + CnLrEacDnRefName);
							//
							// this.setUpRefRoadNameForCnLr(event, CnLrEacDnRefName);

						}
					} catch (SQLException e) {
						LOG.error("Error in getRefRoadDirFromDatabase(). " + e.getMessage(), e);
					} finally {
						try {
							if (rs != null) {
								rs.close();
							}
							if (rs1a != null) {
								rs1a.close();
							}
							if (rs1b != null) {
								rs1b.close();
							}
							if (rs1c != null) {
								rs1c.close();
							}
							if (rs2 != null) {
								rs2.close();
							}
							if (rs3 != null) {
								rs3.close();
							}
							if (rs4 != null) {
								rs4.close();
							}
							dbLive.dbClose();
						} catch (SQLException e) {
							LOG.error("Error in initEventMsgCodesFromDatabase(). " + e.getMessage(), e);
						}
					}
				}

			} // end of CN/LR
			
			if(isAtGradeRoadForFOUP(event.getEaId(), event.getDir(), event.getLocCode(), event.getDnPointKm())){
				this.setIsAtGradeRoad(event, 1);
			}

			// Removed by Tian He @ 01/11/2016 because the hardcoded way causing all the unconfigured At-grade road not proposing correctly.
//			if (event.getEaId().equals("50")) {
//				if (((event.getDnPointKm() >= 1.31 && event.getDnPointKm() <= 1.91)
//						|| (event.getDnPointKm() >= 3.2 && event.getDnPointKm() <= 3.77)
//						|| ((event.getDnPointKm() >= 4.51 && event.getDnPointKm() <= 5.18) && event.getDir() == 2) || ((event
//						.getDnPointKm() >= 4.52 && event.getDnPointKm() <= 5.31) && event.getDir() == 1))
//						&& "eac_50".equals(event.getLocDetail()) && event.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {
//
//					this.setIsAtGradeRoad(event, 1);
//				}
//			}
//
//			if (event.getEaId().equals("51")) {
//				if (((event.getDnPointKm() >= 7.79 && event.getDnPointKm() <= 8.49)
//						|| (event.getDnPointKm() >= 9 && event.getDnPointKm() <= 9.58)
//						|| (event.getDnPointKm() >= 15.46 && event.getDnPointKm() <= 16.39) || (event.getDnPointKm() >= 17.62 && event
//						.getDnPointKm() <= 18.12)) && event.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {
//					this.setIsAtGradeRoad(event, 1);
//				}
//			}

			// if (event.getEaId().equals("52")){
			// if ((event.getDnPointKm()>=4.62 && event.getDnPointKm()<=6.57)
			// && event.getLocCode()==0){
			// this.setIsAtGradeRoad(event, 1);
			// }
			// }
			//
			// if (event.getEaId().equals("56")){
			// if ((event.getDnPointKm()>=2.03 && event.getDnPointKm()<=7.21)
			// && event.getLocCode()==0){
			// this.setIsAtGradeRoad(event, 1);
			// }
			// }

			EaRoadConfig eaRdConf = EaRoadConfig.getRoadConfig(this.dbSource, new EaRoadConfigSelection(), true,
					event.getDir(), event);
			// YL added event.getDnPointKm() for Bukit Timah Road/ Dunearn Road F/O multiple results

			if (event.getLocCode() == LocationCode.EA_FLY_OVER) {
				locDesc = "FO";
			} else if (event.getLocCode() == LocationCode.EA_UNDERPASS) {
				locDesc = "UP";
			} else {
				locDesc = "EAC";
			}

			if (event.getLocCode() == LocationCode.EA_FLY_OVER || event.getLocCode() == LocationCode.EA_UNDERPASS) {
				if (event.getDir() == 1) {
					evtDnRefPt = eaRdConf.getEndKm();
					evtUpRefPt = eaRdConf.getStartKm();
				} else {
					evtDnRefPt = eaRdConf.getStartKm();
					evtUpRefPt = eaRdConf.getEndKm();
				}
			} else {
				evtDnRefPt = event.getDnPointKm();
				evtUpRefPt = event.getDnPointKm();
			}

			LOG.debug("eventNo=" + eventNo);

			eaObj = EaObject.getFirstDnExit(this.dbSource, new EaObjectSelection(), true, evtDnRefPt, event.getDir(),
					event.getEaId());

			if (eaObj == null) {
				if (eventNo == 1) {
					this.setExitA("");
					this.setExitARef(-1);
				} else {
					this.setExitA2("");
					this.setExitARef2(-1);
				}
			} else {
				exitName = eaObj.getObjectShortName();
				exitRefPt = eaObj.getRefPoint();

				// ST 28/09/2010: special cases, the cn/lr road name is not used for ref location
				exitName = checkSpecialRefLoc(exitName, event);

				DBConnect dbLive = DBConnect.getLiveConnection();

				PreparedStatement pstmt = null;
				PreparedStatement pstmt1 = null;
				PreparedStatement pstmt2 = null;
				PreparedStatement pstmt3 = null;
				PreparedStatement pstmt4 = null;
				PreparedStatement pstmt2a = null;
				PreparedStatement pstmt2b = null;
				PreparedStatement pstmt1c = null;
				PreparedStatement pstmtA = null;
				PreparedStatement pstmtB = null;

				OracleResultSet rs = null;
				OracleResultSet rs1 = null;
				OracleResultSet rs1c = null;
				OracleResultSet rs2 = null;
				OracleResultSet rs2a = null;
				OracleResultSet rs2b = null;
				OracleResultSet rs2c = null;
				OracleResultSet rs3 = null;
				OracleResultSet rs4 = null;

				OracleResultSet rsA = null;
				OracleResultSet rsB = null;
				OracleResultSet rsC = null;
				OracleResultSet rsD = null;

				float refNameAft = event.getEwayCongtEndPointKm();
				// LOG.trace("refNameAft= " + refNameAft);

				String eacId = event.getEaId();
				float dnPoint = event.getDnPointKm();
				String kmSign = "";

				// special handling for ORR Hougang Ave 3 case

				if ((event.getEaId().equals("51") && event.getDir() == 1 && event.getDnPointKm() >= 5.62)
						|| (event.getEaId().equals("51") && event.getDir() == 2 && event.getDnPointKm() <= 5.62)) {
					this.setIsOrrSpecialLoc(1);
				}

				if ((event.getEaId().equals("51") && event.getLocCode() == LocationCode.EA_FLY_OVER
						&& event.getDnPointKm() >= 15.46 && event.getDnPointKm() <= 16.39)
						|| (event.getEaId().equals("51") && event.getLocCode() == LocationCode.EA_UNDERPASS
								&& event.getDnPointKm() >= 7.79 && event.getDnPointKm() <= 8.49)
						|| (event.getEaId().equals("50")
								&& event.getLocCode() == LocationCode.EA_UNDERPASS
								&& ((event.getDnPointKm() >= 4.51 && event.getDnPointKm() <= 5.18) && event.getDir() == 2) || (event
								.getDnPointKm() >= 4.52 && event.getDnPointKm() <= 5.31) && event.getDir() == 1)
						|| (event.getEaId().equals("52") && event.getLocCode() == LocationCode.EA_FLY_OVER
								&& event.getDnPointKm() >= 4.62 && event.getDnPointKm() <= 6.57)) {
					// if the IR happens on Flyover/Underpass, the intersected EAC vms will not be triggered
					this.setIsNotActivatedVms(1);
				}

				String roadName = event.getShortRoadName();

				int roadNameLength = roadName.length();

				// reference road name length <=10, display the road name on 1 line
				if (roadNameLength <= TEMPpty.eaRvmsCharMax_FG) {
					if (eventNo != 2) {
						this.setEventRoadName(roadName);
						this.setEventRoadNameLine1(roadName);
						this.setEventRoadNameLine2("");
					} else {
						this.setEventRoadNameEvent2(roadName);
						this.setEventRoadNameLine1Event2(roadName);
						this.setEventRoadNameLine2Event2("");
					}

				} else {
					// reference road name length >10, display the road name on 2 lines
					String name1Part1 = "";
					String name1Part2 = "";

					Vector roadName2Lines = splitEACRoadName2Lines(roadName, TEMPpty.eaRvmsCharMax_FG);
					name1Part1 = (String) roadName2Lines.get(0);
					name1Part2 = (String) roadName2Lines.get(1);

					if (eventNo != 2) {
						this.setEventRoadName(roadName);
						this.setEventRoadNameLine1(name1Part1);
						this.setEventRoadNameLine2(name1Part2);
					} else {
						this.setEventRoadNameEvent2(roadName);
						this.setEventRoadNameLine1Event2(name1Part1);
						this.setEventRoadNameLine2Event2(name1Part2);
					}
				}

				if (event.getDir() == 1) {

					if ((event.getLocCode() == LocationCode.EA_MAIN_CORRIDOR
							|| event.getLocCode() == LocationCode.EA_JUNCTION
							|| event.getLocCode() == LocationCode.EA_FLY_OVER || event.getLocCode() == LocationCode.EA_UNDERPASS)) {

						// to define those location that the upstream reference road is on the left,
						// but cannot find the downstream reference road on the left
						// if (event.getDnPointKm()>= 3.32 &&
						// event.getDnPointKm() < 4.23
						// && event.getLocDetail().equals("eac_56")&&
						// event.getDir()==1){
						// specialRightRefLoc = 1;
						// }
						//
						// if (event.getDnPointKm()>= 1.42 &&
						// event.getDnPointKm() < 1.82
						// && event.getLocDetail().equals("eac_52")&&
						// event.getDir()==2){
						// specialRightRefLoc = 1;
						// }

						try {

							// Step 1 - calculate the first reference point at the upstream of the incident
							// Step 2 - get the direction of the reference point in Step 1
							// Step 3 - if the IR DIR is 1, the direction got in Step 2 is 1 or 0, use the left hand
							// side road as ref roads
							// if the IR DIR is 1, the direction got in Step 2 is 2, use the right hand side road as ref
							// roads

							String sql_string = "";
							if (event.getType() == EventType.HEAVY_TRAFFIC) {
								sql_string = "SELECT PRIORITY_DIR FROM EAC_OBJECT_LAYOUT " + "WHERE OBJ_LOCATION_ID = "
										+ eacId + " AND REF_POINT =(SELECT MIN(REF_POINT) "
										+ "FROM DBO.EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '" + eacId + "' "
										+ "AND OBJ_TYPE = 'REFPT' AND DIR = 1 AND REF_POINT >=" + event.getDnPointKm()
										+ ") " + "AND OBJ_TYPE = 'REFPT' AND DIR = 1 ORDER BY PRIORITY_DIR";

							} else {
								sql_string = "SELECT PRIORITY_DIR FROM EAC_OBJECT_LAYOUT " + "WHERE OBJ_LOCATION_ID = "
										+ eacId + " AND REF_POINT =(SELECT MAX(REF_POINT) "
										+ "FROM DBO.EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '" + eacId + "' "
										+ "AND OBJ_TYPE = 'REFPT' AND DIR = 1 AND REF_POINT <=" + event.getUpPointKm()
										+ ") " + "AND OBJ_TYPE = 'REFPT' AND DIR = 1 ORDER BY PRIORITY_DIR";

							}
							pstmt = dbLive.prepareStatement(sql_string);

							// LOG.trace("config_getRefRoadDir_sql= " + sql_string);

							rs = dbLive.executeQueryPStmt(pstmt);

							int getDirValue = 0;
							if (rs.next()) {
								getDirValue = rs.getInt(1);
							}

							try {
								if (rs != null) {
									rs.close();
								}
							} catch (SQLException e) {
								LOG.error("Error in closing ResultSet rs", e);
								e.printStackTrace();
							}

							// LOG.trace("config_getDirValue= " + getDirValue);

							// if (getDirValue == 1 && specialRightRefLoc == 0){
							// // use left hand side road as ref road
							if (getDirValue == 1) {
								// use left hand side road as ref road
								if (eventNo != 2) {
									this.setRefRoadDir("LEFT");
								} else if (eventNo == 2) {
									this.setRefRoadDirEvent2("LEFT");
								}

								String sql_string1 = "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT "
										+ "WHERE OBJ_LOCATION_ID = '" + eacId + "' AND REF_POINT <"
										+ event.getUpPointKm()
										+ " AND DIR = 1 AND PRIORITY_DIR = 1 AND OBJ_TYPE = 'REFPT' "
										+ "ORDER BY REF_POINT DESC";

								// LOG.trace("config_Dir1_leftRefRoad_Up_sql= " + sql_string1);

								pstmt1 = dbLive.prepareStatement(sql_string1);

								rs1 = dbLive.executeQueryPStmt(pstmt1);
								if (rs1.next()) {
									// get the reference road name upstream of the incident
									leftUpStreamRefName = rs1.getString(1);

									// LOG.trace("config_Dir1_leftUpStreamRefName= " + leftUpStreamRefName);

									leftUpStreamRefKm = rs1.getFloat(2);
									// LOG.trace("config_Dir1_getUpLeftRefName1= " + leftUpStreamRefName);
									// LOG.trace("config_Dir1_getUpLeftRefKm1= " + leftUpStreamRefKm);
								}

								try {
									if (rs1 != null) {
										rs1.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rs1", e);
									e.printStackTrace();
								}

								this.setRefRoadLine(event, leftUpStreamRefName);

								// determine whether the reference road name be displayed on 1 line or 2
								int refRoad1Length = leftUpStreamRefName.length();

								// reference road name length <=10, display the road name on 1 line
								if (refRoad1Length <= TEMPpty.eaRvmsCharMax_FG) {
									this.setRefRoadLine1(event, leftUpStreamRefName);
									this.setRefRoadLine2(event, "");
								} else {
									// reference road name length >10, display the road name on 2 lines
									String name1Part1 = "";
									String name1Part2 = "";

									Vector roadName2Lines = splitEACRoadName2Lines(leftUpStreamRefName, TEMPpty.eaRvmsCharMax_FG);
									name1Part1 = (String) roadName2Lines.get(0);
									name1Part2 = (String) roadName2Lines.get(1);

									this.setRefRoadLine1(event, name1Part1);
									this.setRefRoadLine2(event, name1Part2);
								}

								String sql_stringA = "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT "
										+ "WHERE OBJ_LOCATION_ID = '" + eacId + "' AND REF_POINT >="
										+ event.getDnPointKm() + " AND DIR = 1 AND OBJ_TYPE = 'REFPT' "
										+ "ORDER BY REF_POINT, PRIORITY_DIR";

								// LOG.trace("config_Dir1_leftRefRoad_JamTo_sql= " + sql_stringA);

								pstmtA = dbLive.prepareStatement(sql_stringA);

								rsA = dbLive.executeQueryPStmt(pstmtA);
								if (rsA.next()) {
									// get the reference road name upstream of the incident
									refRoadJamTo = rsA.getString(1);
									// LOG.trace("config_Dir1_leftRefName__JamTo= " + refRoadJamToLine1);

									// leftUpStreamRefKm = rs1.getFloat(2);
									// LOG.trace("config_Dir1_getUpLeftRefName1= " + leftUpStreamRefName);
									// LOG.trace("config_Dir1_getUpLeftRefKm1= " + leftUpStreamRefKm);
								}

								try {
									if (rsA != null) {
										rsA.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rsA", e);
									e.printStackTrace();
								}

								if (eventNo != 2) {
									this.setRefRoadJamTo(event, refRoadJamTo);
								} else {
									this.setRefRoadJamToEvent2(event, refRoadJamTo);
								}

								// determine whether the reference road name be displayed on 1 line or 2
								int refRoadJamToLength = refRoadJamTo.length();

								// reference road name length <=10, display the road name on 1 line
								if (refRoadJamToLength <= TEMPpty.eaRvmsCharMax_FG) {
									if (eventNo != 2) {
										this.setRefRoadJamToLine1(event, refRoadJamTo);
										this.setRefRoadJamToLine2(event, "");
									} else {
										this.setRefRoadJamToLine1Event2(event, refRoadJamToEvent2);
										this.setRefRoadJamToLine2Event2(event, "");
									}

								} else {
									// reference road name length >10, display the road name on 2 lines
									String name1Part1 = "";
									String name1Part2 = "";

									Vector roadName2Lines = splitEACRoadName2Lines(refRoadJamTo, TEMPpty.eaRvmsCharMax_FG);
									name1Part1 = (String) roadName2Lines.get(0);
									name1Part2 = (String) roadName2Lines.get(1);

									if (eventNo != 2) {
										this.setRefRoadJamToLine1(event, name1Part1);
										this.setRefRoadJamToLine2(event, name1Part2);
									} else {
										this.setRefRoadJamToLine1Event2(event, name1Part1);
										this.setRefRoadJamToLine2Event2(event, name1Part2);
									}
								}

								String sql_string2 = "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT"
										+ " WHERE OBJ_LOCATION_ID = " + eacId + " AND REF_POINT >= "
										+ event.getDnPointKm() + " AND DIR = 1 AND PRIORITY_DIR = 1 "
										+ "AND OBJ_TYPE = 'REFPT' ORDER BY REF_POINT";

								// LOG.trace("config_Dir1_leftRefRoad_Dn_sql= " + sql_string2);

								pstmt2 = dbLive.prepareStatement(sql_string2);
								rs2 = dbLive.executeQueryPStmt(pstmt2);
								if (rs2.next()) {
									// get the reference road name downstream of the incident

									leftDnStreamRefName = rs2.getString(1);
									leftDnStreamRefKm = rs2.getFloat(2);
								}
								// LOG.trace("config_Dir1_getDnRefName= " + leftDnStreamRefName);
								// LOG.trace("config_Dir1_getDnRefKm= " + leftDnStreamRefKm);

								// determine whether the reference road name be
								// displayed on 1 line or 2
								// int refRoad2Length =
								// leftDnStreamRefName.length();
								//
								// if (refRoad2Length<=
								// TEMPpty.eaRvmsCharMax_FG) // reference road
								// name length <=10, display the road name on 1
								// line
								// {
								// this.setRefRoadLine1(event,
								// leftDnStreamRefName);
								// this.setRefRoadLine2(event, "");
								//
								// }else { // reference road name length >10,
								// display the road name on 2 lines
								// String[] a2 =
								// leftDnStreamRefName.split("\\ "); // separate
								// the name by space
								//
								// String name2Part1 = "";
								// String name2Part2 = "";
								//
								// int length20 = a2[0].length();
								// int length21 = a2[1].length();
								//
								// LOG.trace("yl000000_length[0]= " + length20);
								// LOG.trace("yl000000_length[1]= " + length21);
								//
								// if
								// ((length20+length21+1)>TEMPpty.eaRvmsCharMax_FG){
								// name2Part1 = leftDnStreamRefName.substring(0,
								// length20);
								// name2Part2 =
								// leftDnStreamRefName.substring(length20+1);
								//
								// LOG.trace("yl000_namePart1= " + name2Part1);
								// LOG.trace("yl000_namePart2= " + name2Part2);
								// } else{
								// int length22 = a2[2].length();
								// LOG.trace("yl000000_length[2]= " + length22);
								//
								// if
								// ((length20+length21+length22+2)>TEMPpty.eaRvmsCharMax_FG){
								// name2Part1 = leftDnStreamRefName.substring(0,
								// length20+length21+1);
								// name2Part2 =
								// leftDnStreamRefName.substring(length20+length21+2);
								//
								// LOG.trace("yl111_namePart1= " + name2Part1);
								// LOG.trace("yl111_namePart2= " + name2Part2);
								//
								//
								//
								// LOG.trace("part1= " + this.refRoadLine1);
								//
								// }else{
								// int length23 = a2[3].length();
								// LOG.trace("yl000000_length[3]= " + length23);
								//
								// name2Part1 = leftDnStreamRefName.substring(0,
								// length20+length21+ length22+ 2);
								// name2Part2 =
								// leftDnStreamRefName.substring(length20+length21+
								// length22+ 3);
								//
								// LOG.trace("yl222_namePart1= " + name2Part1);
								// LOG.trace("yl222_namePart2= " + name2Part2);
								//
								// }
								// }
								//
								// this.setRefRoadLine1(event, name2Part1);
								// this.setRefRoadLine2(event, name2Part2);
								//
								//
								// }

								try {
									if (rs2 != null) {
										rs2.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rs2", e);
									e.printStackTrace();
								}

								String sql_string2a = "SELECT OBJ_SHORT_NAME,REF_POINT, PRIORITY_DIR FROM EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
										+ eacId
										+ "' AND REF_POINT <= "
										+ event.getEwayCongtEndPointKm()
										+ " AND OBJ_TYPE = 'REFPT' AND DIR = 1 "
										+ " ORDER BY REF_POINT DESC, PRIORITY_DIR";

								// LOG.trace("config_Dir1_leftRefRoadAft_sql= " + sql_string2a);

								pstmt2a = dbLive.prepareStatement(sql_string2a);
								rs2a = dbLive.executeQueryPStmt(pstmt2a);
								if (rs2a.next()) {
									// get the reference road name downstream of the incident
									leftUpStreamExitName = rs2a.getString(1);
									leftUpStreamExitKm = rs2a.getFloat(2);
								}

								try {
									if (rs2a != null) {
										rs2a.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rs2a", e);
									e.printStackTrace();
								}

								// LOG.trace("yl000000_getFirstLeftExitName2= " + leftUpStreamExitName);
								// LOG.trace("yl000000_getFirstLeftExitKm2= " +/ leftUpStreamExitKm);

								this.setLeftRefRoadForCvms(event, leftUpStreamExitName);

								if (eventNo != 2) {
									this.setRefRoadAftLine(event, leftUpStreamExitName);
								} else {
									this.setRefRoadAftLineEvent2(event, leftUpStreamExitName);
								}

								// LOG.trace("AA_this.refRoadAftLine= " + this.refRoadAftLine);

								int refRoadAftLength = leftUpStreamExitName.length();

								// reference road name length <=10, display the road name on 1 line
								if (refRoadAftLength <= TEMPpty.eaRvmsCharMax_FG) {
									if (eventNo != 2) {
										this.setRefRoadAftLine1(event, leftUpStreamExitName);
										this.setRefRoadAftLine2(event, "");
									} else {
										this.setRefRoadAftLine1Event2(event, leftUpStreamExitName);
										this.setRefRoadAftLine2Event2(event, "");
									}

								} else {
									// reference road name length >10, display the road name on 2 lines
									// separate the name by space
									String[] aft = leftUpStreamExitName.split("\\ ");

									String nameAftPart1 = "";
									String nameAftPart2 = "";

									// Fixed Wrong Logic
									int lengtha0 = (aft.length > 0) ? aft[0].length() : 0;
									int lengtha1 = (aft.length > 1) ? aft[1].length() : 0;

									LOG.trace("yl000000_length[0]= " + lengtha0);
									LOG.trace("yl000000_length[1]= " + lengtha1);

									if ((lengtha0 + lengtha1 + 1) > TEMPpty.eaRvmsCharMax_FG) {
										// nameAftPart1 = leftUpStreamExitName.substring(0, lengtha0);
										// nameAftPart2 = leftUpStreamExitName.substring(lengtha0 + 1);

										nameAftPart1 = leftUpStreamExitName.substring(0, TEMPpty.eaRvmsCharMax_FG);
										nameAftPart2 = leftUpStreamExitName.substring(TEMPpty.eaRvmsCharMax_FG + 1);

										LOG.trace("yl000_namePart1= " + nameAftPart1);
										LOG.trace("yl000_namePart2= " + nameAftPart2);
									} else {
										int lengtha2 = aft[2].length();

										if ((lengtha0 + lengtha1 + lengtha2 + 2) > TEMPpty.eaRvmsCharMax_FG) {
											nameAftPart1 = leftUpStreamExitName.substring(0, lengtha0 + lengtha1 + 1);
											nameAftPart2 = leftUpStreamExitName.substring(lengtha0 + lengtha1 + 2);

											LOG.trace("yl111_nameAftPart1= " + nameAftPart1);
											LOG.trace("yl111_nameAftPart2= " + nameAftPart2);

										} else {
											int lengtha3 = aft[3].length();
											LOG.trace("yl000000_length[3]= " + lengtha3);

											nameAftPart1 = leftUpStreamExitName.substring(0, lengtha0 + lengtha1
													+ lengtha2 + 2);
											nameAftPart2 = leftUpStreamExitName.substring(lengtha0 + lengtha1
													+ lengtha2 + 3);
										}
									}

									if (eventNo != 2) {
										this.setRefRoadAftLine1(event, nameAftPart1);
										this.setRefRoadAftLine2(event, nameAftPart2);
									} else {
										this.setRefRoadAftLine1Event2(event, nameAftPart1);
										this.setRefRoadAftLine2Event2(event, nameAftPart2);
									}
								}
							} else {
								// use right hand side roads as reference roads DIR =1 and getDirValue == 2

								if (eventNo != 2) {
									this.setRefRoadDir("RIGHT");

								} else if (eventNo == 2) {
									this.setRefRoadDirEvent2("RIGHT");

								}

								// use left reference road name for jam to information

								// String sql_string1c =
								// "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
								// + eacId
								// +
								// "' AND REF_POINT = (SELECT MAX(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
								// + eacId
								// + "' AND REF_POINT < " + event.getDnPointKm()
								// +
								// " AND OBJ_TYPE IN ('CN','LR','REFPT') AND PRIORITY_DIR IN (0,1)) ORDER BY REF_POINT DESC";

								String sql_string1c = "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT"
										+ " WHERE OBJ_LOCATION_ID =" + eacId + " AND REF_POINT <"
										+ event.getUpPointKm() + " AND DIR = 1 AND PRIORITY_DIR = 2 "
										+ "ORDER BY REF_POINT DESC";

								LOG.trace("config_Dir1_rightUpRefRoad_sql= " + sql_string1c);

								pstmt1c = dbLive.prepareStatement(sql_string1c);
								rs1c = dbLive.executeQueryPStmt(pstmt1c);
								if (rs1c.next()) {

									// get the reference road name upstream of the incident
									rightUpStreamRefName = rs1c.getString(1);

									LOG.trace("config_Dir1_rightUpRefName= " + rightUpStreamRefName);

									rightUpStreamRefKm = rs1c.getFloat(2);
									LOG.trace("config_Dir1_getRightUpRefName= " + rightUpStreamRefName);
								}

								try {
									if (rs1c != null) {
										rs1c.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rs1c", e);
									e.printStackTrace();
								}

								if (eventNo != 2) {
									// Changed from "rightUpStreamExitName" to "rightUpStreamRefName" because "rightUpStreamExitName" is never set
									// Added here because it should be update after it is find out...
									// 							by Tian He (2014/09/24)
									this.setExitRU(event, rightUpStreamRefName);
								} else {
									this.setExitRU2(event, rightUpStreamRefName);

								}

								// String sql_string3 =
								// "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
								// + eacId
								// +
								// "' AND REF_POINT = (SELECT MAX(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
								// + eacId
								// + "' AND REF_POINT < " + dnPoint +
								// " AND OBJ_TYPE IN ('CN','LR','REFPT')) AND PRIORITY_DIR = 2 ORDER BY REF_POINT DESC";

								String sql_string3 = "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT"
										+ " WHERE OBJ_LOCATION_ID = " + eacId + "  AND REF_POINT >="
										+ event.getDnPointKm() + " AND DIR = 1 AND PRIORITY_DIR = 2 "
										+ "ORDER BY REF_POINT";

								LOG.trace("config_Dir1_rightDnRefRoad_sql= " + sql_string3);
								pstmt3 = dbLive.prepareStatement(sql_string3);
								rs3 = dbLive.executeQueryPStmt(pstmt3);

								if (rs3.next()) {
									// get the right hand side reference
									// road name upstream of the incident
									rightDnStreamRefName = rs3.getString(1);
									rightDnStreamRefKm = rs3.getFloat(2);
									LOG.trace("config_Dir1_rightDnRefRoadName= " + rightDnStreamRefName);
									// LOG.trace("yl000000_getUpRightRefName= " + rightDnStreamRefKm);
								}

								try {
									if (rs3 != null) {
										rs3.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rs3", e);
									e.printStackTrace();
								}

								if (eventNo != 2) {
									// Changed from "rightUpStreamExitName" to "rightUpStreamRefName" because "rightUpStreamExitName" is never set
									// Changed to DnStream info, because down stream exit information is retrieved but never stored. 
									//		The original up stream information is moved to up stream session above already. 
									// 							by Tian He (2014/09/24)
									this.setExitRD(event, rightDnStreamRefName);
								} else {
									this.setExitRD2(event, rightDnStreamRefName);

								}

								// determine whether the reference road name be
								// displayed on 1 line or 2
								// int refRoad3Length =
								// rightUpStreamRefName.length();
								//
								// if (refRoad3Length<=
								// TEMPpty.eaRvmsCharMax_FG) // reference road
								// name length <=10, display the road name on 1
								// line
								// {
								// this.setRefRoadLine1(event,
								// rightUpStreamRefName);
								// this.setRefRoadLine2(event, "");
								//
								//
								// }else { // reference road name length >10,
								// display the road name on 2 lines
								//
								// String[] a3 =
								// rightUpStreamRefName.split("\\ "); //
								// separate the name by space
								//
								// String name3Part1 = "";
								// String name3Part2 = "";
								//
								// int length30 = a3[0].length();
								// int length31 = a3[1].length();
								//
								// if
								// ((length30+length31+1)>TEMPpty.eaRvmsCharMax_FG){
								// name3Part1 =
								// rightUpStreamRefName.substring(0, length30);
								// name3Part2 =
								// rightUpStreamRefName.substring(length30+1);
								// } else{
								// int length32 = a3[2].length();
								// if
								// ((length30+length31+length32+2)>TEMPpty.eaRvmsCharMax_FG){
								// name3Part1 =
								// rightUpStreamRefName.substring(0,
								// length30+length31+1);
								// name3Part2 =
								// rightUpStreamRefName.substring(length30+length31+2);
								// }else{
								// // int length33 = a3[3].length();
								//
								// name3Part1 =
								// rightUpStreamRefName.substring(0,
								// length30+length31+ length32+ 2);
								// name3Part2 =
								// rightUpStreamRefName.substring(length30+length31+
								// length32+ 3);
								// }
								// }
								// this.setRefRoadLine1(event, name3Part1);
								// this.setRefRoadLine2(event, name3Part2);
								// }

								// get jam to ref road name
								String sql_string4 = "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT "
										+ "WHERE OBJ_LOCATION_ID = '" + eacId + "' AND REF_POINT < "
										+ event.getUpPointKm()
										+ " AND OBJ_TYPE = 'REFPT' AND DIR = 1 AND PRIORITY_DIR = 2 "
										+ "ORDER BY REF_POINT DESC";

								pstmt4 = dbLive.prepareStatement(sql_string4);
								rs4 = dbLive.executeQueryPStmt(pstmt4);
								if (rs4.next()) {
									leftUpStreamRefName = rs4.getString(1);
									leftUpStreamRefKm = rs4.getFloat(2);
								}

								try {
									if (rs4 != null) {
										rs4.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rs4", e);
									e.printStackTrace();
								}

								if (eventNo != 2) {
									this.setRefRoadLine(event, leftUpStreamRefName);
								} else {
									this.setRefRoadLineEvent2(event, leftUpStreamRefName);
								}

								// LOG.trace("yl000000_leftUpStreamRefName= " +
								// leftUpStreamRefName);
								// LOG.trace("yl000000_leftUpStreamRefKm= " +
								// leftUpStreamRefKm);
								//

								// determine whether the reference road name be
								// displayed on 1 line or 2
								int refRoad1Length = leftUpStreamRefName.length();

								LOG.trace("config_Dir1111_getLeftUpRefName= " + leftUpStreamRefName);

								// reference road name length <=10, display the road name on 1 line
								if (refRoad1Length <= TEMPpty.eaRvmsCharMax_FG) {
									if (eventNo != 2) {
										this.setRefRoadLine1(event, leftUpStreamRefName);
										this.setRefRoadLine2(event, "");
									} else {
										this.setRefRoadLine1Event2(event, leftUpStreamRefName);
										this.setRefRoadLine2Event2(event, "");
									}

								} else {
									// reference road name length >10, display the road name on 2 lines
									String name1Part1 = "";
									String name1Part2 = "";

									Vector roadName2Lines = splitEACRoadName2Lines(leftUpStreamRefName, TEMPpty.eaRvmsCharMax_FG);
									name1Part1 = (String) roadName2Lines.get(0);
									name1Part2 = (String) roadName2Lines.get(1);
									
									if (eventNo != 2) {
										this.setRefRoadLine1(event, name1Part1);
										this.setRefRoadLine2(event, name1Part2);
									} else {
										this.setRefRoadLine1Event2(event, name1Part1);
										this.setRefRoadLine2Event2(event, name1Part2);
									}
								}

								String sql_stringB = "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT "
										+ "WHERE OBJ_LOCATION_ID = '" + eacId + "' AND REF_POINT >= "
										+ event.getDnPointKm() + " AND OBJ_TYPE = 'REFPT' AND DIR = 1 "
										+ "ORDER BY REF_POINT, PRIORITY_DIR";

								pstmtB = dbLive.prepareStatement(sql_stringB);
								rsB = dbLive.executeQueryPStmt(pstmtB);
								if (rsB.next()) {
									// get the right hand side reference road name downstream of the incident

									refRoadJamTo = rsB.getString(1);
									// leftUpStreamRefKm = rsB.getFloat(2);
								}

								try {
									if (rsB != null) {
										rsB.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rsB", e);
									e.printStackTrace();
								}

								if (eventNo != 2) {
									this.setRefRoadJamTo(event, refRoadJamTo);
								} else {
									this.setRefRoadJamToEvent2(event, refRoadJamTo);

								}

								// determine whether the reference road name be displayed on 1 line or 2
								int refRoadJamToLength = refRoadJamTo.length();

								// LOG.trace("config_Dir1111_getLeftUpRefName= " + leftUpStreamRefName);

								// reference road name length <=10, display the road name on 1 line
								if (refRoadJamToLength <= TEMPpty.eaRvmsCharMax_FG) {
									if (eventNo != 2) {
										this.setRefRoadJamToLine1(event, refRoadJamTo);
										this.setRefRoadJamToLine2(event, "");
									} else {
										this.setRefRoadJamToLine1Event2(event, refRoadJamTo);
										this.setRefRoadJamToLine2Event2(event, "");

									}

								} else {
									// reference road name length >10, display the road name on 2 lines
									String name1Part1 = "";
									String name1Part2 = "";

									Vector roadName2Lines = splitEACRoadName2Lines(refRoadJamTo, TEMPpty.eaRvmsCharMax_FG);
									name1Part1 = (String) roadName2Lines.get(0);
									name1Part2 = (String) roadName2Lines.get(1);
									
									if (eventNo != 2) {
										this.setRefRoadJamToLine1(event, name1Part1);
										this.setRefRoadJamToLine2(event, name1Part2);
									} else {
										this.setRefRoadJamToLine1Event2(event, name1Part1);
										this.setRefRoadJamToLine2Event2(event, name1Part2);
									}
								}

								String sql_string2b = "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
										+ eacId
										+ "' AND REF_POINT <= "
										+ event.getEwayCongtEndPointKm()
										+ " AND OBJ_TYPE = 'REFPT' AND DIR = 1 "
										+ " ORDER BY REF_POINT DESC, PRIORITY_DIR";

								LOG.trace("config_Dir1_getJamAftRefRoad_sql= " + sql_string2b);

								pstmt2b = dbLive.prepareStatement(sql_string2b);

								rs2b = dbLive.executeQueryPStmt(pstmt2b);

								if (rs2b.next()) {
									// get the reference road name downstream of the incident
									leftUpStreamExitName = rs2b.getString(1);
									leftUpStreamExitKm = rs2b.getFloat(2);
									LOG.trace("yl000000_getFirstLeftExitName2= " + leftUpStreamExitName);
									LOG.trace("yl000000_getFirstLeftExitKm2= " + leftUpStreamExitKm);
								}

								this.setLeftRefRoadForCvms(event, leftUpStreamExitName);

								try {
									if (rs2b != null) {
										rs2b.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rs2b", e);
									e.printStackTrace();
								}

								if (eventNo != 2) {
									this.setRefRoadAftLine(event, leftUpStreamExitName);
								} else {
									this.setRefRoadAftLineEvent2(event, leftUpStreamExitName);
								}

								int refRoadAftLength = leftUpStreamExitName.length();

								// reference road name length <=10, display the road name on 1 line
								if (refRoadAftLength <= TEMPpty.eaRvmsCharMax_FG) {
									if (eventNo != 2) {
										this.setRefRoadAftLine1(event, leftUpStreamExitName);
									} else {
										this.setRefRoadAftLine1Event2(event, leftUpStreamExitName);
									}
								} else {
									// reference road name length >10, display the road name on 2 lines
									// separate the name by space
									String[] aft = leftUpStreamExitName.split("\\ ");

									String nameAftPart1 = "";
									String nameAftPart2 = "";

									int lengtha0 = aft[0].length();
									int lengtha1 = aft[1].length();

									LOG.trace("yl000000_length[0]= " + lengtha0);
									LOG.trace("yl000000_length[1]= " + lengtha1);

									if ((lengtha0 + lengtha1 + 1) > TEMPpty.eaRvmsCharMax_FG) {
										nameAftPart1 = leftUpStreamExitName.substring(0, lengtha0);
										nameAftPart2 = leftUpStreamExitName.substring(lengtha0 + 1);

										LOG.trace("yl000_namePart1= " + nameAftPart1);
										LOG.trace("yl000_namePart2= " + nameAftPart2);
									} else {
										int lengtha2 = aft[2].length();

										if ((lengtha0 + lengtha1 + lengtha2 + 2) > TEMPpty.eaRvmsCharMax_FG) {
											nameAftPart1 = leftUpStreamExitName.substring(0, lengtha0 + lengtha1 + 1);
											nameAftPart2 = leftUpStreamExitName.substring(lengtha0 + lengtha1 + 2);

											LOG.trace("yl111_nameAftPart1= " + nameAftPart1);
											LOG.trace("yl111_nameAftPart2= " + nameAftPart2);

										} else {
											int lengtha3 = aft[3].length();
											LOG.trace("yl000000_length[3]= " + lengtha3);

											nameAftPart1 = leftUpStreamExitName.substring(0, lengtha0 + lengtha1
													+ lengtha2 + 2);
											nameAftPart2 = leftUpStreamExitName.substring(lengtha0 + lengtha1
													+ lengtha2 + 3);
										}
									}

									if (eventNo != 2) {
										this.setRefRoadAftLine1(event, nameAftPart1);
										this.setRefRoadAftLine2(event, nameAftPart2);
									} else {
										this.setRefRoadAftLine1Event2(event, nameAftPart1);
										this.setRefRoadAftLine2Event2(event, nameAftPart2);
									}
								}
							}
						} catch (SQLException e) {
							LOG.error("Error in getRefRoadDirFromDatabase(). " + e.getMessage(), e);
						} finally {
							try {
								if (pstmt != null) {
									pstmt.close();
								}
								if (pstmt1 != null) {
									pstmt1.close();
								}
								if (pstmt2 != null) {
									pstmt2.close();
								}
								if (pstmt3 != null) {
									pstmt3.close();
								}
								if (pstmt4 != null) {
									pstmt4.close();
								}
								if (pstmt2a != null) {
									pstmt2a.close();
								}
								if (pstmt2b != null) {
									pstmt2b.close();
								}
								if (pstmt1c != null) {
									pstmt1c.close();
								}
								if (pstmtA != null) {
									pstmtA.close();
								}
								if (pstmtB != null) {
									pstmtB.close();
								}
								if (rs != null) {
									rs.close();
								}
								if (rs1 != null) {
									rs1.close();
								}
								if (rs1c != null) {
									rs1c.close();
								}
								if (rs2 != null) {
									rs2.close();
								}
								if (rs2a != null) {
									rs2a.close();
								}
								if (rs2b != null) {
									rs2b.close();
								}
								if (rs2c != null) {
									rs2c.close();
								}
								if (rs3 != null) {
									rs3.close();
								}
								if (rs4 != null) {
									rs4.close();
								}
								if (rsA != null) {
									rsA.close();
								}
								if (rsB != null) {
									rsB.close();
								}
								if (rsC != null) {
									rsC.close();
								}
								if (rsD != null) {
									rsD.close();
								}
								dbLive.dbClose();
							} catch (SQLException e) {
								LOG.error("Error in initEventMsgCodesFromDatabase(). " + e.getMessage(), e);
							}

						}
					}
				} // end of event dir =1

				// ----------------------- between dir 1 and dir 2
				// ---------------------

				// event dir =2

				else if (event.getDir() == 2) {

					if (event.getLocCode() == LocationCode.EA_MAIN_CORRIDOR
							|| (event.getLocCode() == LocationCode.EA_JUNCTION && event.getLocType() == LocationType.EMAS_ARTERIAL)
							|| event.getLocCode() == LocationCode.EA_FLY_OVER
							|| event.getLocCode() == LocationCode.EA_UNDERPASS) {
						try {

							// Step 1 - calculate the first reference point at
							// the upstream of the incident
							// Step 2 - get the direction of the reference point
							// in Step 1
							// Step 3 - the IR DIR is 2, if the direction got in
							// Step 2 is 2 or 0,
							// use the left hand side road as ref roads
							// if the direction got in Step 2 is 1,
							// use the right hand side road as ref roads

							// String sql_string0 =
							// "SELECT COUNT(*) FROM EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
							// + eacId
							// +
							// "' AND REF_POINT = (SELECT MIN(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
							// + eacId
							// +
							// "' AND OBJ_TYPE IN ('CN','LR','REFPT') AND REF_POINT > "
							// + dnPoint + ")";
							//
							// LOG.trace("yl0000000_dir2_refRoadDir_sql_string0= "
							// + sql_string0);

							String sql_string = "";

							if (event.getType() == EventType.HEAVY_TRAFFIC) {
								sql_string = "SELECT PRIORITY_DIR FROM EAC_OBJECT_LAYOUT " + "WHERE OBJ_LOCATION_ID = "
										+ eacId + " AND REF_POINT =(SELECT MAX(REF_POINT) "
										+ "FROM DBO.EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '" + eacId + "' "
										+ "AND OBJ_TYPE = 'REFPT' AND DIR = 2 AND REF_POINT <=" + event.getDnPointKm()
										+ " AND PRIORITY_DIR=" + eaObj.getPriorityDirection()
										+ ") " + "AND OBJ_TYPE = 'REFPT' AND DIR = 2 ORDER BY PRIORITY_DIR DESC";
							} else {

								sql_string = "SELECT PRIORITY_DIR FROM EAC_OBJECT_LAYOUT " + "WHERE OBJ_LOCATION_ID = "
										+ eacId + " AND REF_POINT =(SELECT MIN(REF_POINT) "
										+ "FROM DBO.EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '" + eacId + "' "
										+ "AND OBJ_TYPE = 'REFPT' AND DIR = 2 AND REF_POINT >=" + event.getUpPointKm()
										+ " AND PRIORITY_DIR=" + eaObj.getPriorityDirection() 
										+ ") " + "AND OBJ_TYPE = 'REFPT' AND DIR = 2  ORDER BY PRIORITY_DIR DESC";

							}
							LOG.trace("config_dir2_getRefRoadDir_sql= " + sql_string);

							// dbLive = DBConnect.getLiveConnection();
							pstmt = dbLive.prepareStatement(sql_string);
							eaObj.getPriorityDirection();
							rs = dbLive.executeQueryPStmt(pstmt);

							int getDirValue = 0;
							if (rs.next()) {
								getDirValue = rs.getInt(1);
								LOG.trace("config_dir2_getDirValue= " + getDirValue);
							}

							try {
								if (rs != null) {
									rs.close();
								}
							} catch (SQLException e) {
								LOG.error("Error in closing ResultSet rs", e);
								e.printStackTrace();
							}

							// if (getDirValue == 2 && specialRightRefLoc == 0){
							// // use left hand side road as ref road

							if (getDirValue == 2) { // use left hand side road
								// as ref road

								if (eventNo != 2) {
									this.setRefRoadDir("LEFT");
								} else if (eventNo == 2) {
									this.setRefRoadDirEvent2("LEFT");
								}

								String sql_string1 = "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT "
										+ "WHERE OBJ_LOCATION_ID = '" + eacId + "' AND REF_POINT > "
										+ event.getUpPointKm() + " AND DIR = 2 AND PRIORITY_DIR = 2 "
										+ "AND OBJ_TYPE = 'REFPT' ORDER BY REF_POINT";

								LOG.trace("config_dir2_leftUpRefRoad_sql_1= " + sql_string1);

								rs1 = dbLive.executeQuery(sql_string1);
								if (rs1.next()) {
									// get the reference road name

									// upstream of the incident
									leftUpStreamRefName = rs1.getString(1);
									leftUpStreamRefKm = rs1.getFloat(2);
									LOG.trace("config_dir2_getLeftUpRefName= " + leftUpStreamRefName);
									LOG.trace("config_dir2_getLeftUpRefKm= " + leftUpStreamRefKm);
								}

								// resultset
								try {
									if (rs1 != null) {
										rs1.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rs1", e);
									e.printStackTrace();
								}

								if (eventNo != 2) {
									this.setRefRoadLine(event, leftUpStreamRefName);
								} else {
									this.setRefRoadLineEvent2(event, leftUpStreamRefName);

								}

								// determine whether the reference road name be
								// displayed on 1 line or 2
								int refRoad1Length = leftUpStreamRefName.length();

								// reference road name length <=10, display the road name on 1 line
								if (refRoad1Length <= TEMPpty.eaRvmsCharMax_FG) {
									if (eventNo != 2) {
										this.setRefRoadLine1(event, leftUpStreamRefName);
										this.setRefRoadLine2(event, "");
									} else {
										this.setRefRoadLine1Event2(event, leftUpStreamRefName);
										this.setRefRoadLine2Event2(event, "");
									}

								} else {
									// reference road name length >10, display the road name on 2 lines
									String name1Part1 = "";
									String name1Part2 = "";

									Vector roadName2Lines = splitEACRoadName2Lines(leftUpStreamRefName, TEMPpty.eaRvmsCharMax_FG);
									name1Part1 = (String) roadName2Lines.get(0);
									name1Part2 = (String) roadName2Lines.get(1);

									if (eventNo != 2) {
										this.setRefRoadLine1(event, name1Part1);
										this.setRefRoadLine2(event, name1Part2);
									} else {
										this.setRefRoadLine1Event2(event, name1Part1);
										this.setRefRoadLine2Event2(event, name1Part2);

									}

								}

								String sql_stringC = "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT "
										+ "WHERE OBJ_LOCATION_ID = '" + eacId + "' AND REF_POINT < "
										+ event.getDnPointKm() + " AND DIR = 2 AND OBJ_TYPE = 'REFPT' "
										+ "ORDER BY REF_POINT DESC, PRIORITY_DIR DESC";

								LOG.trace("config_dir2_leftUpRefRoad_sql= " + sql_stringC);

								rsC = dbLive.executeQuery(sql_stringC);
								if (rsC.next()) { // get the reference road name
									// upstream of the incident

									LOG.trace("refRoadJamTo= ");

									refRoadJamTo = rsC.getString(1);

									LOG.trace("refRoadJamTo= " + refRoadJamTo);

									// leftUpStreamRefKm = rsC.getFloat(2);
									// LOG.trace("config_dir2_getLeftUpRefName= "
									// + leftUpStreamRefName);
									// LOG.trace("config_dir2_getLeftUpRefKm= "
									// + leftUpStreamRefKm);
								}

								try {
									if (rsC != null) {
										rsC.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rsC", e);
									e.printStackTrace();
								}

								if (eventNo != 2) {
									this.setRefRoadJamTo(event, refRoadJamTo);
								} else {
									this.setRefRoadJamToEvent2(event, refRoadJamTo);
								}

								// determine whether the reference road name be
								// displayed on 1 line or 2
								int refRoadJamToLength = refRoadJamTo.length();

								// reference road name length <=10, display the road name on 1 line
								if (refRoadJamToLength <= TEMPpty.eaRvmsCharMax_FG) {
									if (eventNo != 2) {
										this.setRefRoadJamToLine1(event, refRoadJamTo);
										this.setRefRoadJamToLine2(event, "");
									} else {
										this.setRefRoadJamToLine1Event2(event, refRoadJamTo);
										this.setRefRoadJamToLine2Event2(event, "");
									}

								} else {
									// reference road name length >10, display the road name on 2 lines
									String name1Part1 = "";
									String name1Part2 = "";

									Vector roadName2Lines = splitEACRoadName2Lines(refRoadJamTo, TEMPpty.eaRvmsCharMax_FG);
									name1Part1 = (String) roadName2Lines.get(0);
									name1Part2 = (String) roadName2Lines.get(1);
									
									if (eventNo != 2) {
										this.setRefRoadJamToLine1(event, name1Part1);
										this.setRefRoadJamToLine2(event, name1Part2);
									} else {
										this.setRefRoadJamToLine1Event2(event, name1Part1);
										this.setRefRoadJamToLine2Event2(event, name1Part2);
									}

								}

								// String sql_string2 =
								// "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
								// + eacId
								// +
								// "' AND REF_POINT = (SELECT MAX(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
								// + eacId
								// + "' AND REF_POINT < " + dnPoint +
								// " AND OBJ_TYPE IN ('CN','LR','REFPT') AND PRIORITY_DIR IN (0,2)) ORDER BY REF_POINT DESC";

								String sql_string2 = "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT"
										+ " WHERE OBJ_LOCATION_ID = " + eacId + " AND REF_POINT <= "
										+ event.getDnPointKm() + " AND DIR = 2 AND PRIORITY_DIR = 2 "
										+ "AND OBJ_TYPE = 'REFPT' ORDER BY REF_POINT DESC";

								LOG.trace("config_dir2_getLeftDnRefRoad_sql= " + sql_string2);

								rs2 = dbLive.executeQuery(sql_string2);
								if (rs2.next()) { // get the reference road name downstream of the incident
									leftDnStreamRefName = rs2.getString(1);
									leftDnStreamRefKm = rs2.getFloat(2);

									LOG.trace("config_dir2_getLeftDnRefName= " + leftDnStreamRefName);
									LOG.trace("config_dir2_getLeftDnRefKm= " + leftDnStreamRefKm);
								}

								// int refRoad2Length =
								// leftDnStreamRefName.length();
								//
								// if (refRoad2Length<=
								// TEMPpty.eaRvmsCharMax_FG) // reference road
								// name length <=10, display the road name on 1
								// line
								// {
								// this.setRefRoadLine1(event,
								// leftDnStreamRefName);
								// this.setRefRoadLine2(event, "");
								//
								// }else { // reference road name length >10,
								// display the road name on 2 lines
								// String[] a2 =
								// leftDnStreamRefName.split("\\ "); // separate
								// the name by space
								//
								// String name2Part1 = "";
								// String name2Part2 = "";
								//
								// int length20 = a2[0].length();
								// int length21 = a2[1].length();
								//
								// LOG.trace("yl000000_length[0]= " + length20);
								// LOG.trace("yl000000_length[1]= " + length21);
								//
								// if
								// ((length20+length21+1)>TEMPpty.eaRvmsCharMax_FG){
								// name2Part1 = leftDnStreamRefName.substring(0,
								// length20);
								// name2Part2 =
								// leftDnStreamRefName.substring(length20+1);
								//
								// LOG.trace("yl000_namePart1= " + name2Part1);
								// LOG.trace("yl000_namePart2= " + name2Part2);
								// } else{
								// int length22 = a2[2].length();
								// LOG.trace("yl000000_length[2]= " + length22);
								//
								// if
								// ((length20+length21+length22+2)>TEMPpty.eaRvmsCharMax_FG){
								// name2Part1 = leftDnStreamRefName.substring(0,
								// length20+length21+1);
								// name2Part2 =
								// leftDnStreamRefName.substring(length20+length21+2);
								//
								// LOG.trace("yl111_namePart1= " + name2Part1);
								// LOG.trace("yl111_namePart2= " + name2Part2);
								//
								//
								//
								// LOG.trace("part1= " + this.refRoadLine1);
								//
								// }else{
								// int length23 = a2[3].length();
								// LOG.trace("yl000000_length[3]= " + length23);
								//
								// name2Part1 = leftDnStreamRefName.substring(0,
								// length20+length21+ length22+ 2);
								// name2Part2 =
								// leftDnStreamRefName.substring(length20+length21+
								// length22+ 3);
								//
								// LOG.trace("yl222_namePart1= " + name2Part1);
								// LOG.trace("yl222_namePart2= " + name2Part2);
								//
								// }
								// }
								//
								// this.setRefRoadLine1(event, name2Part1);
								// this.setRefRoadLine2(event, name2Part2);
								//
								//
								// }

								try {
									if (rs2 != null) {
										rs2.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rs2", e);
									e.printStackTrace();
								}

								String sql_string2a = "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
										+ eacId
										+ "' AND REF_POINT >= "
										+ event.getEwayCongtEndPointKm()
										+ " AND OBJ_TYPE = 'REFPT' AND DIR = 2 "
										+ " ORDER BY REF_POINT, PRIORITY_DIR DESC";

								LOG.trace("config_getLeftJamAftRefRoad_sql= " + sql_string2a);

								rs2a = dbLive.executeQuery(sql_string2a);
								if (rs2a.next()) {
									// get the reference road name
									// downstream of the incident

									leftUpStreamExitName = rs2a.getString(1);
									leftUpStreamExitKm = rs2a.getFloat(2);
									LOG.trace("config_getLeftJamAftRefRoadName= " + leftUpStreamExitName);
									LOG.trace("yl000000_getLeftJamAftRefRoadKm= " + leftUpStreamExitKm);
								}

								try {
									if (rs2a != null) {
										rs2a.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rs2a", e);
									e.printStackTrace();
								}

								if (eventNo != 2) {
									this.setRefRoadAftLine(event, leftUpStreamExitName);
								} else {
									this.setRefRoadAftLineEvent2(event, leftUpStreamExitName);
								}

								int refRoadAftLength = leftUpStreamExitName.length();

								// reference road name length <=10, display the road name on 1 line
								if (refRoadAftLength <= TEMPpty.eaRvmsCharMax_FG) {
									if (eventNo != 2) {
										this.setRefRoadAftLine1(event, leftUpStreamExitName);
										this.setRefRoadAftLine2(event, "");
									} else {
										this.setRefRoadAftLine1Event2(event, leftUpStreamExitName);
										this.setRefRoadAftLine2Event2(event, "");
									}
								} else {
									// reference road name length >10, display the road name on 2 lines
									// separate the name by space
									String[] aft = leftUpStreamExitName.split("\\ ");

									String nameAftPart1 = "";
									String nameAftPart2 = "";

									int lengtha0 = aft[0].length();
									int lengtha1 = aft[1].length();

									LOG.trace("yl000000_length[0]= " + lengtha0);
									LOG.trace("yl000000_length[1]= " + lengtha1);

									if ((lengtha0 + lengtha1 + 1) > TEMPpty.eaRvmsCharMax_FG) {
										nameAftPart1 = leftUpStreamExitName.substring(0, lengtha0);
										nameAftPart2 = leftUpStreamExitName.substring(lengtha0 + 1);

										LOG.trace("yl000_namePart1= " + nameAftPart1);
										LOG.trace("yl000_namePart2= " + nameAftPart2);
									} else {
										int lengtha2 = aft[2].length();

										if ((lengtha0 + lengtha1 + lengtha2 + 2) > TEMPpty.eaRvmsCharMax_FG) {
											nameAftPart1 = leftUpStreamExitName.substring(0, lengtha0 + lengtha1 + 1);
											nameAftPart2 = leftUpStreamExitName.substring(lengtha0 + lengtha1 + 2);

											LOG.trace("yl111_nameAftPart1= " + nameAftPart1);
											LOG.trace("yl111_nameAftPart2= " + nameAftPart2);

										} else {
											int lengtha3 = aft[3].length();
											LOG.trace("yl000000_length[3]= " + lengtha3);

											nameAftPart1 = leftUpStreamExitName.substring(0, lengtha0 + lengtha1
													+ lengtha2 + 2);
											nameAftPart2 = leftUpStreamExitName.substring(lengtha0 + lengtha1
													+ lengtha2 + 3);

										}
									}
									if (eventNo != 2) {
										this.setRefRoadAftLine1(event, nameAftPart1);
										this.setRefRoadAftLine2(event, nameAftPart2);
									} else {
										this.setRefRoadAftLine1Event2(event, nameAftPart1);
										this.setRefRoadAftLine2Event2(event, nameAftPart2);
									}

								}
							}

							else {
								// use right hand side roads as reference roads (IR on DIR 2, ref roads DIR 1)
								if (eventNo != 2) {
									this.setRefRoadDir("RIGHT");
								} else if (eventNo == 2) {
									this.setRefRoadDirEvent2("RIGHT");
								}

								// String sql_string2c =
								// "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
								// + eacId
								// +
								// "' AND REF_POINT = (SELECT MIN(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
								// + eacId
								// + "' AND REF_POINT > " + dnPoint +
								// " AND OBJ_TYPE IN ('CN','LR','REFPT') AND PRIORITY_DIR IN (0,2)) ORDER BY REF_POINT DESC";

								String sql_string2c = "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT"
										+ " WHERE OBJ_LOCATION_ID ='" + eacId + "' AND REF_POINT >"
										+ event.getUpPointKm() + " AND DIR = 2 AND OBJ_TYPE IN ('CN','LR','REFPT') " + "ORDER BY REF_POINT";

								LOG.trace("config_dir2_getJamToLeftUpRefRoad_sql= " + sql_string2c);

								rs2c = dbLive.executeQuery(sql_string2c);
								if (rs2c.next()) {
									// get the reference road name upstream of the incident

									leftUpStreamRefName = rs2c.getString(1);
									leftUpStreamRefKm = rs2c.getFloat(2);
									LOG.trace("config_getJamToRefName= " + rightUpStreamRefName);
									LOG.trace("config_getJamToRefKm= " + rightUpStreamRefKm);
								}

								try {
									if (rs2c != null) {
										rs2c.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rs2c", e);
									e.printStackTrace();
								}

								if (eventNo != 2) {
									LOG.trace("evntNo != 2");
									this.setRefRoadLine(event, rightUpStreamRefName);

								} else {
									this.setRefRoadLineEvent2(event, rightUpStreamRefName);
								}

								// determine whether the reference road name be displayed on 1 line or 2
								int refRoad1Length = rightUpStreamRefName.length();

								LOG.trace("yl000000_dir2_refRoad1Length= " + refRoad1Length);

								// reference road name length <=10, display the road name on 1 line
								if (refRoad1Length <= TEMPpty.eaRvmsCharMax_FG) {
									if (eventNo != 2) {
										this.setRefRoadLine1(event, rightUpStreamRefName);
										this.setRefRoadLine2(event, "");
									} else {
										this.setRefRoadLine1Event2(event, rightUpStreamRefName);
										this.setRefRoadLine2Event2(event, "");
									}

								} else {
									// reference road name length >10, display the road name on 2 lines

									String name0Part1 = "";
									String name0Part2 = "";

									String[] a1 = rightUpStreamRefName.split("\\ "); // separate the name
									// by space

									LOG.trace("a1= " + a1);

									int length10 = a1[0].length();
									int length11 = a1[1].length();

									if ((length10 + length11 + 1) > TEMPpty.eaRvmsCharMax_FG) {

										name0Part1 = rightUpStreamRefName.substring(0, length10);
										name0Part2 = rightUpStreamRefName.substring(length10 + 1);
									} else {

										int length12 = a1[2].length();

										if ((length10 + length11 + length12 + 2) > TEMPpty.eaRvmsCharMax_FG) {

											name0Part1 = rightUpStreamRefName.substring(0, length10 + length11 + 1);
											name0Part2 = rightUpStreamRefName.substring(length10 + length11 + 2);

										} else {

											// int length13 = a1[3].length();
											name0Part1 = rightUpStreamRefName.substring(0, length10 + length11
													+ length12 + 2);
											name0Part2 = rightUpStreamRefName.substring(length10 + length11 + length12
													+ 3);
										}
									}

									if (eventNo != 2) {
										this.setRefRoadLine1(event, name0Part1);
										this.setRefRoadLine2(event, name0Part2);
									} else {
										this.setRefRoadLine1Event2(event, name0Part1);
										this.setRefRoadLine2Event2(event, name0Part2);
									}

									// LOG.trace("this.refRoadLine1= " + this.refRoadLine1);
									// LOG.trace("this.refRoadLine2= " + this.refRoadLine2);
								}

								String sql_stringD = "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT"
										+ " WHERE OBJ_LOCATION_ID ='"
										+ eacId
										+ "' AND REF_POINT <="
										+ event.getDnPointKm()
										+ " AND DIR = 2 AND OBJ_TYPE = 'REFPT' ORDER BY REF_POINT DESC, PRIORITY_DIR DESC";

								LOG.trace("config_dir2_getJamToLeftUpRefRoad_sql= " + sql_string2c);

								rsD = dbLive.executeQuery(sql_stringD);
								if (rsD.next()) { // get the reference road name upstream of the incident
									refRoadJamTo = rsD.getString(1);

									// leftUpStreamRefKm = rs2c.getFloat(2);
								}
								LOG.trace("config_getJamToRefName= " + rightUpStreamRefName);
								LOG.trace("config_getJamToRefKm= " + rightUpStreamRefKm);

								try {
									if (rsD != null) {
										rsD.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rsD", e);
									e.printStackTrace();
								}

								if (eventNo != 2) {
									this.setRefRoadJamTo(event, refRoadJamTo);
								} else {
									this.setRefRoadJamToEvent2(event, refRoadJamTo);
								}

								// determine whether the reference road name be displayed on 1 line or 2
								int refRoadJamToLength = refRoadJamTo.length();

								// LOG.trace("yl000000_dir2_refRoad1Length= " + refRoad1Length);

								// reference road name length <=10, display the road name on 1 line
								if (refRoadJamToLength <= TEMPpty.eaRvmsCharMax_FG) {
									if (eventNo != 2) {
										this.setRefRoadJamToLine1(event, refRoadJamTo);
										this.setRefRoadJamToLine2(event, "");
									} else {
										this.setRefRoadJamToLine1Event2(event, refRoadJamTo);
										this.setRefRoadJamToLine2Event2(event, "");
									}

								} else {

									// reference road name length >10, display the road name on 2 lines
									String name1Part1 = "";
									String name1Part2 = "";

									Vector roadName2Lines = splitEACRoadName2Lines(refRoadJamTo, TEMPpty.eaRvmsCharMax_FG);
									name1Part1 = (String) roadName2Lines.get(0);
									name1Part2 = (String) roadName2Lines.get(1);
									
									if (eventNo != 2) {
										this.setRefRoadJamToLine1(event, name1Part1);
										this.setRefRoadJamToLine2(event, name1Part2);
									} else {
										this.setRefRoadJamToLine1Event2(event, name1Part1);
										this.setRefRoadJamToLine2Event2(event, name1Part2);
									}
								}

								String sql_string3 = "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT"
										+ " WHERE OBJ_LOCATION_ID = '" + eacId + "' AND REF_POINT >"
										+ event.getUpPointKm() + " AND DIR = 2 AND PRIORITY_DIR = 1 "
										+ "ORDER BY REF_POINT";

								// String sql_string3 =
								// "SELECT OBJ_SHORT_NAME FROM EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
								// + eacId
								// +
								// "' AND REF_POINT = (SELECT MAX(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '50' "
								// +
								// "AND REF_POINT < " + dnPoint +
								// " AND OBJ_TYPE IN ('CN','LR','REFPT') AND PRIORITY_DIR in (0,1)) "
								// +
								// "AND PRIORITY_DIR in (0,1) ORDER BY REF_POINT";

								LOG.trace("config_dir2_rightUpRefRoad_sql= " + sql_string3);

								rs3 = dbLive.executeQuery(sql_string3);
								if (rs3.next()) {
									// get the right hand side reference

									// road name upstream of the incident
									rightUpStreamRefName = rs3.getString(1);
									LOG.trace("config_dir2_getRightUpRefName= " + rightUpStreamRefName);
								}

								// determine whether the reference road name be
								// displayed on 1 line or 2
								// int refRoad3Length =
								// rightDnStreamRefName.length();
								// LOG.trace("ylaaaaaaa ");
								//
								//
								// if (refRoad3Length<=
								// TEMPpty.eaRvmsCharMax_FG) // reference road
								// name length <=10, display the road name on 1
								// line
								// {
								// this.setRefRoadLine1(event,
								// rightDnStreamRefName);
								// this.setRefRoadLine2(event, "");
								//
								//
								// }else { // reference road name length >10,
								// display the road name on 2 lines
								//
								// String[] a3 =
								// rightDnStreamRefName.split("\\ "); //
								// separate the name by space
								//
								// String name3Part1 = "";
								// String name3Part2 = "";
								//
								// int length30 = a3[0].length();
								// int length31 = a3[1].length();
								//
								// if
								// ((length30+length31+1)>TEMPpty.eaRvmsCharMax_FG){
								// name3Part1 =
								// rightDnStreamRefName.substring(0, length30);
								// name3Part2 =
								// rightDnStreamRefName.substring(length30+1);
								// } else{
								// int length32 = a3[2].length();
								// if
								// ((length30+length31+length32+2)>TEMPpty.eaRvmsCharMax_FG){
								// name3Part1 =
								// rightDnStreamRefName.substring(0,
								// length30+length31+1);
								// name3Part2 =
								// rightDnStreamRefName.substring(length30+length31+2);
								// }else{
								// // int length33 = a3[3].length();
								//
								// name3Part1 =
								// rightDnStreamRefName.substring(0,
								// length30+length31+ length32+ 2);
								// name3Part2 =
								// rightDnStreamRefName.substring(length30+length31+
								// length32+ 3);
								// }
								// }
								// this.setRefRoadLine1(event, name3Part1);
								// this.setRefRoadLine2(event, name3Part2);
								// }

								// use left hand side reference road for TO and
								// AFT

								// String sql_string4 =
								// "SELECT OBJ_SHORT_NAME FROM EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
								// + eacId
								// +
								// "' AND REF_POINT > (SELECT MAX(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
								// + eacId
								// + "' AND REF_POINT <" + dnPoint +
								// " ) AND OBJ_TYPE IN ('CN','LR','REFPT') AND PRIORITY_DIR IN(0,1) ORDER BY REF_POINT ASC";

								try {
									if (rs3 != null) {
										rs3.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rs3", e);
									e.printStackTrace();
								}

								String sql_string4 = "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT"
										+ " WHERE OBJ_LOCATION_ID = '" + eacId + "' AND REF_POINT <= "
										+ event.getDnPointKm() + " AND DIR = 2 AND PRIORITY_DIR = 1 "
										+ "ORDER BY REF_POINT DESC";

								LOG.trace("config_dir2_getRightDnRefRoad_sql= " + sql_string4);

								rs4 = dbLive.executeQuery(sql_string4);
								if (rs4.next()) {

									// get the right hand side reference road name downstream of the incident

									rightDnStreamRefName = rs4.getString(1);

									LOG.trace("config_dir2_getRightDnRefName= " + rightDnStreamRefName);
								}

								// use left hand side reference road name for TO and AFT

								try {
									if (rs4 != null) {
										rs4.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rs4", e);
									e.printStackTrace();
								}

								String sql_string2a = "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT"
										+ " WHERE OBJ_LOCATION_ID = '" + eacId + "' AND REF_POINT >="
										+ event.getEwayCongtEndPointKm() + " AND DIR = 2 AND OBJ_TYPE = 'REFPT' "
										+ "ORDER BY REF_POINT, PRIORITY_DIR DESC";

								LOG.trace("config_dir2_getLeftJamAftRefRoad_sql= " + sql_string2a);

								rs2a = dbLive.executeQuery(sql_string2a);
								if (rs2a.next()) {

									// get the reference road name downstream of the incident

									leftUpStreamExitName = rs2a.getString(1);
									leftUpStreamExitKm = rs2a.getFloat(2);
									LOG.trace("config_dir2_getLeftJamAftRefRoad= " + leftUpStreamExitName);
									LOG.trace("config_dir2_getLeftJamAftRefRoadKm= " + leftUpStreamExitKm);
								}

								try {
									if (rs2a != null) {
										rs2a.close();
									}
								} catch (SQLException e) {
									LOG.error("Error in closing ResultSet rs2a", e);
									e.printStackTrace();
								}

								if (eventNo != 2) {
									this.setRefRoadAftLine(event, leftUpStreamExitName);
								} else {
									this.setRefRoadAftLineEvent2(event, leftUpStreamExitName);
								}

								int refRoadAftLength = leftUpStreamExitName.length();

								// reference road name length <=10, display the road name on 1 line
								if (refRoadAftLength <= TEMPpty.eaRvmsCharMax_FG) {
									if (eventNo != 2) {
										this.setRefRoadAftLine1(event, leftUpStreamExitName);
										this.setRefRoadAftLine2(event, "");
									} else {
										this.setRefRoadAftLine1Event2(event, leftUpStreamExitName);
										this.setRefRoadAftLine2Event2(event, "");
									}

								} else {
									// reference road name length >10, display the road name on 2 lines

									// separate the name by space
									String[] aft = leftUpStreamExitName.split("\\ ");

									String nameAftPart1 = "";
									String nameAftPart2 = "";

									int lengtha0 = aft[0].length();
									int lengtha1 = aft[1].length();

									// LOG.trace("yl000000_length[0]= " + lengtha0);
									// LOG.trace("yl000000_length[1]= " + lengtha1);

									if ((lengtha0 + lengtha1 + 1) > TEMPpty.eaRvmsCharMax_FG) {
										nameAftPart1 = leftUpStreamExitName.substring(0, lengtha0);
										nameAftPart2 = leftUpStreamExitName.substring(lengtha0 + 1);

										// LOG.trace("yl000_namePart1= " + nameAftPart1);
										// LOG.trace("yl000_namePart2= " + nameAftPart2);

									} else {
										int lengtha2 = aft[2].length();

										if ((lengtha0 + lengtha1 + lengtha2 + 2) > TEMPpty.eaRvmsCharMax_FG) {
											nameAftPart1 = leftUpStreamExitName.substring(0, lengtha0 + lengtha1 + 1);
											nameAftPart2 = leftUpStreamExitName.substring(lengtha0 + lengtha1 + 2);
											// LOG.trace("yl111_nameAftPart1= " + nameAftPart1);
											// LOG.trace("yl111_nameAftPart2= " + nameAftPart2);
										} else {
											int lengtha3 = aft[3].length();
											// LOG.trace("yl000000_length[3]= " + lengtha3);

											nameAftPart1 = leftUpStreamExitName.substring(0, lengtha0 + lengtha1
													+ lengtha2 + 2);
											nameAftPart2 = leftUpStreamExitName.substring(lengtha0 + lengtha1
													+ lengtha2 + 3);
										}
									}

									if (eventNo != 2) {
										this.setRefRoadAftLine1(event, nameAftPart1);
										this.setRefRoadAftLine2(event, nameAftPart2);
									} else {
										this.setRefRoadAftLine1Event2(event, nameAftPart1);
										this.setRefRoadAftLine2Event2(event, nameAftPart2);
									}

								}

							}

						} catch (SQLException e) {
							LOG.error("Error in getRefRoadDirFromDatabase(). " + e.getMessage(), e);
						} finally {
							try {
								if (rs != null) {
									rs.close();
								}
								if (rs1 != null) {
									rs1.close();
								}
								if (rs2 != null) {
									rs2.close();
								}
								if (rs2a != null) {
									rs2a.close();
								}
								if (rs3 != null) {
									rs3.close();
								}
								if (rs4 != null) {
									rs4.close();
								}
								if (rsC != null) {
									rsC.close();
								}
								if (rsD != null) {
									rsD.close();
								}
								dbLive.dbClose();
							} catch (SQLException e) {
								LOG.error("Error in initEventMsgCodesFromDatabase(). " + e.getMessage(), e);
							}
						}
					}
					// end of event dir =2

					if (eventNo == 1) {
						this.setExitA(exitName);
						this.setExitARef(exitRefPt);
					} else {
						this.setExitA2(exitName);
						this.setExitARef2(exitRefPt);
					}
				}
			}

			eaObj = EaObject.getFirstUpExit(this.dbSource, new EaObjectSelection(), true, evtUpRefPt, event.getDir(),
					event.getEaId());

			// ST 28/09/2010: special cases, the cn/lr road name is not used for ref location
			exitName = checkSpecialRefLoc(exitName, event);
			if (eaObj == null) {
				if (eventNo == 1) {
					this.setExitB("");
					this.setExitBRef(-1);
				} else {
					this.setExitB2("");
					this.setExitBRef2(-1);
				}
			} else {
				exitName = eaObj.getObjectShortName();
				exitRefPt = eaObj.getRefPoint();
				// ST 28/09/2010: special cases, the cn/lr road name is not used for ref location
				exitName = checkSpecialRefLoc(exitName, event);
				if (eventNo != 2) {
					this.setExitB(exitName);
					this.setExitBRef(exitRefPt);

					this.setExitLD(event, leftDnStreamRefName);
					this.setExitLU(event, leftUpStreamRefName);
					this.setExitLDkm(event, leftDnStreamRefKm);
					this.setExitLUkm(event, leftUpStreamRefKm);

					this.setExitRD(event, rightDnStreamRefName);
					this.setExitRU(event, rightUpStreamRefName);
					this.setExitRDkm(event, rightDnStreamRefKm);
					this.setExitRUkm(event, rightUpStreamRefKm);

					// LOG.trace("leftDnStreamRefName= " + leftDnStreamRefName);
					// LOG.trace("leftUpStreamRefName= " + leftUpStreamRefName);
					// LOG.trace("rightDnStreamRefName= " +
					// rightDnStreamRefName);
					// LOG.trace("rightUpStreamRefName= " +
					// rightUpStreamRefName);

					// reference road name length >10, display the road name on
					// 2 lines
					// String[] aft = leftUpStreamRefName.split("\\ "); //
					// separate the name by space
					//
					// LOG.trace("yl000000_aft= " + aft);
					//
					//
					// String nameToPart1 = "";
					// String nameToPart2 = "";
					//
					// int lengtha0 = aft[0].length();
					// int lengtha1 = aft[1].length();
					//
					// LOG.trace("yl000000_length[0]= " + lengtha0);
					// LOG.trace("yl000000_length[1]= " + lengtha1);
					//
					// if ((lengtha0+lengtha1+1)>TEMPpty.eaRvmsCharMax_FG){
					// nameToPart1 = leftUpStreamRefName.substring(0, lengtha0);
					// nameToPart2 = leftUpStreamRefName.substring(lengtha0+1);
					//
					// LOG.trace("yl000_namePart1= " + nameToPart1);
					// LOG.trace("yl000_namePart2= " + nameToPart2);
					// } else{
					// int lengtha2 = aft[2].length();
					//
					// if
					// ((lengtha0+lengtha1+lengtha2+2)>TEMPpty.eaRvmsCharMax_FG){
					// nameToPart1 = leftUpStreamRefName.substring(0,
					// lengtha0+lengtha1+1);
					// nameToPart2 =
					// leftUpStreamRefName.substring(lengtha0+lengtha1+2);
					//
					// LOG.trace("yl111_nameAftPart1= " + nameToPart1);
					// LOG.trace("yl111_nameAftPart2= " + nameToPart2);
					//
					// }else{
					// int lengtha3 = aft[3].length();
					// LOG.trace("yl000000_length[3]= " + lengtha3);
					//
					// nameToPart1 = leftUpStreamRefName.substring(0,
					// lengtha0+lengtha1+ lengtha2+ 2);
					// nameToPart2 =
					// leftUpStreamRefName.substring(lengtha0+lengtha1+
					// lengtha2+ 3);
					//
					// }
					// }
					//
					// this.setExitLULine1(event, nameToPart1);
					// this.setExitLULine1(event, nameToPart2);

				} else {
					this.setExitB2(exitName);
					this.setExitBRef2(exitRefPt);

					this.setExitLD2(event, leftDnStreamRefName);
					this.setExitLU2(event, leftUpStreamRefName);
					this.setExitLD2km(event, leftDnStreamRefKm);
					this.setExitLU2km(event, leftUpStreamRefKm);

					this.setExitRD2(event, rightDnStreamRefName);
					this.setExitRU2(event, rightUpStreamRefName);
					this.setExitRD2km(event, rightDnStreamRefKm);
					this.setExitRU2km(event, rightUpStreamRefKm);

					// LOG.trace("eventNo2_leftDnStreamRefName= " + leftDnStreamRefName);
					// LOG.trace("eventNo2_leftUpStreamRefName= " + leftUpStreamRefName);
					// LOG.trace("eventNo2_rightDnStreamRefName= " + rightDnStreamRefName);
					// LOG.trace("eventNo2_rightUpStreamRefName= " + rightUpStreamRefName);
				}
			}

			if (event.getCongtStatus() == 1 && event.getEwayCongtEndPointKm() > 0) {

				float congtEndPt = 0.0f;

				if (event.getLocCode() == LocationCode.EA_FLY_OVER || event.getLocCode() == LocationCode.EA_UNDERPASS) {
					if (event.getDir() == 1) {
						if (event.getEwayCongtEndPointKm() < eaRdConf.getStartKm()) {
							congtEndPt = event.getEwayCongtEndPointKm();
						} else {
							congtEndPt = eaRdConf.getStartKm();
						}

					} else {
						if (event.getEwayCongtEndPointKm() < eaRdConf.getEndKm()) {
							congtEndPt = eaRdConf.getEndKm();
						} else {
							congtEndPt = event.getEwayCongtEndPointKm();
						}
					}
				} else {
					congtEndPt = event.getEwayCongtEndPointKm();
				}

				eaObj = EaObject.getFirstUpExit(this.dbSource, new EaObjectSelection(), true, congtEndPt,
						event.getDir(), event.getEaId());

				if (eaObj == null) {
					if (eventNo == 1) {
						this.setExitD("");
						this.setExitDRef(-1);
					} else {
						this.setExitD2("");
						this.setExitDRef2(-1);
					}
				} else {

					exitName = eaObj.getObjectShortName();

					exitRefPt = eaObj.getRefPoint();
					// ST 28/09/2010: special cases, the cn/lr road name is not
					// used for ref location
					exitName = checkSpecialRefLoc(exitName, event);

					if (eventNo == 1) {
						this.setExitD(exitName);
						this.setExitDRef(exitRefPt);
					} else {
						this.setExitD2(exitName);
						this.setExitDRef2(exitRefPt);
					}
				}
			} else {
				// if no congestion, exit D = exit B
				if (eventNo == 1) {
					this.setExitD(this.getExitB());
					this.setExitDRef(this.getExitBRef());
					this.exitDObj = this.getExitBObj();
				} else {
					this.setExitD2(this.getExitB());
					this.setExitDRef2(this.getExitBRef());
					this.exitD2Obj = this.getExitBObj();
				}
			}

			LOG.debug("exitA[" + this.exitA + "], exitA2[" + this.exitA2 + "], exitB[" + exitB + "], exitB2[" + exitB2
					+ "], exitD[" + exitD + "], exitD2[" + exitD2 + "]");
		} catch (SQLException e) {
			LOG.error("Exception caught when setting exits A, B, D for EA IR: " + e.toString());
		}

	}

	// To determine whether a particular location is at-grade road of
	// Flyover/Underpass
	private boolean isAtGradeRoadForFOUP(String eaId, int dir,
			int locCode, float dnPointKm) {
		boolean isAtGradeRoad = false;
		
		// Input arguments checking.
		if (eaId == null) {
			return isAtGradeRoad;
		}

		// At-grade road must be main-carriageway
		if (locCode != LocationCode.EA_MAIN_CORRIDOR) {
			return isAtGradeRoad;
		}

		// Check the eaId is valid
		if (!StringUtils.isNumeric(eaId)) {
			// By the time of implementation, EAC ID must be 50-59, it is
			// invalid if it is not a number
			return isAtGradeRoad;
		}

		// Check DB for the structure whether there are any FO/UP
		DBConnect dbLive = null;
		ResultSet rs = null;
		try {
			String sql_string = "Select Count(*) From EAC_ROAD_CONFIG Where "
					+ "Road_Type in ('FO', 'UP') and " + "EAC_ID=" + eaId
					+ " and DIR=" + dir + " and START_KM<= " + dnPointKm
					+ " and END_KM>=" + dnPointKm;
			LOG.info("updateAtGradeRoadStatusForFOUP(): Query = " + sql_string);
			dbLive = DBConnect.getLiveConnection();
			rs = dbLive.executeQuery(sql_string);
			if(rs.next()){
				boolean canFindRelevantFOUP = rs.getInt(1)>0;
				if(canFindRelevantFOUP){
					isAtGradeRoad = true;
				}
			}
		} catch (Exception e) {
		} finally {
			try {
				if (dbLive != null) {
					dbLive.dbClose();
				}
			} catch (SQLException e) {
				LOG.error("Error when closing DB resource.", e);
			}
		}

		return isAtGradeRoad;
	}

	private String checkSpecialRefLoc(String refLoc, TEMEventDetail event) {
		// Yaoli added the event parameter for the Scotts ref for eac 54
		String newRefLoc = refLoc;

		// Mail from Ops 28/09/2010
		// Newton Road and Scotts Road are in a roundabout. The roundabout is
		// named "Newton Circus" which is also what
		// drivers are able to identify with.
		// Which was why the reference point was taken to be Newton Circus
		// instead of Newton Road or Scotts Road.

		// if (!event.getLocDetail().equals("eac_54")){
		//
		// if (newRefLoc.equalsIgnoreCase("Scotts Rd") ||
		// newRefLoc.equalsIgnoreCase("Newton Rd")) {
		//
		// newRefLoc = "Newton Circus";
		// }
		//
		// }

		return newRefLoc;

	}

	public final int getTunnelLocInfoCode(final float pointKm) {
		int locCode = -1;

		final int scale = 10000;
		final int ptKm = (int) (pointKm * scale);

		if (ptKm > (int) (kjTunnelMax * scale)) {
			locCode = 1;
		} else if ((ptKm <= (int) (kjTunnelMax * scale)) && (ptKm >= (int) (kjTunnelMin * scale))) {
			locCode = 2;
		} else if ((ptKm < (int) (kjTunnelMin * scale)) && (ptKm > (int) (csTunnelMax * scale))) {
			locCode = 3;
		} else if ((ptKm <= (int) (csTunnelMax * scale)) && (ptKm >= (int) (csTunnelMin * scale))) {
			locCode = 4;
		} else if (ptKm <= (int) (csTunnelMin * scale)) {
			locCode = 5;
		}

		return locCode;
	}

	public final void setExpandRedAmberLUSFlag(final int expandRedAmberLUSFlag) {
		this.expandRedAmberLUSFlag = expandRedAmberLUSFlag;
	}

	public final int getExpandRedAmberLUSFlag() {
		return this.expandRedAmberLUSFlag;
	}

	public final String[] getTunLocInfoArray(final int pointType, final float pointKm, final int dir) {
		String locInfo[] = { "", "" };
		int locInfoCode = getTunnelLocInfoCode(pointKm);

		if (dir == 1) {
			if (locInfoCode == 1) {
				locInfo[0] = "AFT";
				if (pointType == 1) {
					locInfo[1] = getExitB();
				} else {
					locInfo[1] = getExitD();
				}
			} else if (locInfoCode == 2) {
				locInfo[0] = "IN";
				locInfo[1] = TUNNEL_NAME_KJ.trim();
			} else if (locInfoCode == 3) {
				locInfo[0] = "AFT";
				locInfo[1] = TUNNEL_NAME_CS.trim();
			} else if (locInfoCode == 4) {
				locInfo[0] = "IN";
				locInfo[1] = TUNNEL_NAME_CS.trim();
			} else if (locInfoCode == 5)
				if (pointType == 1) {
					if (eventATorAFTInfoArray[1].equals("NULL")) {
						locInfo[0] = "";
						locInfo[1] = "CTE(SLE)";
					} else {
						locInfo = this.eventATorAFTInfoArray;
					}
				} else {
					locInfo[0] = "AFT";
					locInfo[1] = getExitD();
				}
		} else if (locInfoCode == 1) {
			if (pointType == 1) {
				locInfo = this.eventATorAFTInfoArray;
			} else {
				locInfo[0] = "AFT";
				locInfo[1] = getExitD();
			}
		} else if (locInfoCode == 2) {
			locInfo[0] = "IN";
			locInfo[1] = TUNNEL_NAME_KJ.trim();
		} else if (locInfoCode == 3) {
			locInfo[0] = "AFT";
			locInfo[1] = TUNNEL_NAME_KJ.trim();
		} else if (locInfoCode == 4) {
			locInfo[0] = "IN";
			locInfo[1] = TUNNEL_NAME_CS.trim();
		} else if (locInfoCode == 5) {
			locInfo[0] = "AFT";
			locInfo[1] = TUNNEL_NAME_CS.trim();
		}
		return locInfo;
	}

	public final float getExitARef() {
		return this.exitARef;
	}

	public final float getExitBRef() {
		return this.exitBRef;
	}

	public void setExitBRef(float exitBRef) {
		this.exitBRef = exitBRef;
	}

	public final float getExitDRef() {
		return this.exitDRef;
	}

	public void setExitDRef(float exitDRef) {
		this.exitDRef = exitDRef;
	}

	public final void setLUSRedZoneLength(final float _LUSRedZoneLength) {
		this.lusRedZoneLength = _LUSRedZoneLength;
	}

	public final void setLUSWarningZoneLength(final float _LUSWarningZoneLength) {
		this.lusWarningZoneLength = _LUSWarningZoneLength;
	}

	// added by YaoLi for WVT Tunnel
	public final void setLUSWsvRedZoneLength(final float _LUSWsvRedZoneLength) {
		this.lusWsvRedZoneLength = _LUSWsvRedZoneLength;
	}

	public final void setLUSWsvWarningZoneLength(final float _LUSWsvWarningZoneLength) {
		this.lusWsvWarningZoneLength = _LUSWsvWarningZoneLength;
	}

	// end of adding

	public final void setFirstLUSRefPoint(final float _FirstLUSRefPoint) {
		this.firstLUSRefPoint = _FirstLUSRefPoint;
	}

	public final void setFirstLUSRefPoint(final float firstLUSRefPoint, final int index) {
		this.firstLUSRefPointArray[index] = firstLUSRefPoint;
	}

	public final float getFirstLUSRefPoint(final int index) {
		return this.firstLUSRefPointArray[index];
	}

	public final void setNumOfLane(final int _NumOfLane) {
		this.numOfLane = _NumOfLane;
	}

	public final void setAffectedTSDRange(final float _AffectedTSDRange) {
		this.affectedTSDRange = _AffectedTSDRange;
	}

	public final void setLUSRangeWhenShoulder(final float _LUSRangeWhenShoulder) {
		this.lusRangeWhenShoulder = _LUSRangeWhenShoulder;
	}

	public final int getRedZoneLUSNum() {
		return this.redZoneLUSNum;
	}

	public final void addRedZoneLUSNum() {
		this.redZoneLUSNum += 1;
	}

	public final int getLUSRelation(final LUSSignDetail lus1, final LUSSignDetail lus2) {
		final String lus1_id = lus1.getEqtSiteID();
		final String lus2_id = lus2.getEqtSiteID();

		final String sub_lus1_id = lus1_id.substring(0, lus1_id.length() - 1);
		final String sub_lus2_id = lus2_id.substring(0, lus2_id.length() - 1);

		final int lus1_laneNo = lus1.getLaneNo();
		final int lus2_laneNo = lus2.getLaneNo();

		if ((Math.abs(lus1_laneNo - lus2_laneNo) == 1) && (sub_lus1_id.equals(sub_lus2_id))
				&& (dataConfig.isLUSorTEDOnMainEway(lus1_id)) && (dataConfig.isLUSorTEDOnMainEway(lus2_id))) {
			return 1;
		}

		return 0;
	}

	public final int getLUSRelation(final String lus1_id, final String lus2_id) {
		final String subID1 = lus1_id.substring(0, lus1_id.length() - 1);
		final String subID2 = lus2_id.substring(0, lus2_id.length() - 1);
		final int lus1_laneNo = Integer.parseInt(lus1_id.substring(lus1_id.length() - 1, lus1_id.length()));
		final int lus2_laneNo = Integer.parseInt(lus2_id.substring(lus2_id.length() - 1, lus2_id.length()));

		if ((subID1.equals(subID2)) && (Math.abs(lus1_laneNo - lus2_laneNo) == 1)
				&& (dataConfig.isLUSorTEDOnMainEway(lus1_id)) && (dataConfig.isLUSorTEDOnMainEway(lus2_id))) {
			return 1;
		}

		return 0;
	}

	public final int getTEDRelation(final TEDSignDetail ted1, final TEDSignDetail ted2) {
		final String id1 = ted1.getEqtSiteID();
		final String id2 = ted2.getEqtSiteID();

		final String sub_id1 = id1.substring(0, id1.length() - 1);
		final String sub_id2 = id2.substring(0, id2.length() - 1);

		final int laneNo1 = ted1.getLaneNo();
		final int laneNo2 = ted2.getLaneNo();

		if ((Math.abs(laneNo1 - laneNo2) == 1) && (sub_id1.equals(sub_id2)) && (dataConfig.isLUSorTEDOnMainEway(id1))
				&& (dataConfig.isLUSorTEDOnMainEway(id2))) {
			return 1;
		}

		return 0;
	}

	public final int isInTunnelRange(final TEMEvent event) {
		int output = 0;
		final float eventDnPointKm = event.getDnPointKm();
		final float qend = event.getEwayCongtEndPointKm();

		String[] tunnelRange = null;
		try {
			tunnelRange = dataConfig.getMinMaxKmList(ExpresswayName.TUN, Boolean.TRUE);
		} catch (final TEMException ex) {
			LOG.error("Exception caught on isInTunnelRange: " + ex.getMessage(), ex);
		}

		final float maxTunKm = new Float(tunnelRange[1]).floatValue();
		final float minTunKm = new Float(tunnelRange[0]).floatValue();

		if ((((eventDnPointKm <= maxTunKm) && (eventDnPointKm >= minTunKm)) || ((qend <= maxTunKm) && (qend >= minTunKm)))
				&& (ExpresswayName.CTE.equals(event.getRoadName()) || ExpresswayName.TUN.equals(event.getRoadName()))) {
			output = 1;
		}

		return output;

	}
	
	public final boolean hasExitAOnTheRight() {
		return TEMPpty.isEwayRightExits(this.getExitAObj());
	}

	public final boolean hasExitA2OnTheRight() {
		return TEMPpty.isEwayRightExits(this.getExitA2Obj());
	}

	public final boolean hasExitBOnTheRight() {
		return TEMPpty.isEwayRightExits(this.getExitBObj());
	}

	public final boolean hasExitB2OnTheRight() {
		return TEMPpty.isEwayRightExits(this.getExitB2Obj());
	}

	public final boolean hasExitDOnTheRight() {
		return TEMPpty.isEwayRightExits(this.getExitDObj());
	}

	public final boolean hasExitD2OnTheRight() {
		return TEMPpty.isEwayRightExits(this.getExitD2Obj());
	}

	public final boolean hasExitsADOnTheRight() {
		return this.hasExitAOnTheRight() || this.hasExitDOnTheRight();
	}

	public final boolean hasExitsADOnTheRight2() {
		return this.hasExitA2OnTheRight() || this.hasExitD2OnTheRight();
	}

	public final boolean hasExitOnTheRight() {
		return this.hasExitAOnTheRight() || this.hasExitBOnTheRight();
	}

	public final boolean hasExitOnTheRight2() {
		return this.hasExitA2OnTheRight() || this.hasExitB2OnTheRight();
	}

	public static final boolean isTunnelIR(final TEMEventDetail event) {
		boolean output = false;
		final float eventDnPointKm = event.getDnPointKm();
		final float qend = event.getEwayCongtEndPointKm();
		String[] tunnelRange = null;

		try {
			tunnelRange = dataConfig.getMinMaxKmList(ExpresswayName.CTE, Boolean.TRUE);
		} catch (final TEMException ex) {
			LOG.error("Exception caught on isTunnelIR: " + ex.getMessage(), ex);
		}

		final float maxTunKm = new Float(tunnelRange[1]).floatValue();
		final float minTunKm = new Float(tunnelRange[0]).floatValue();
		if ((((eventDnPointKm <= maxTunKm) && (eventDnPointKm >= minTunKm)) || ((qend <= maxTunKm) && (qend >= minTunKm)))
				&& (ExpresswayName.CTE.equals(event.getRoadName()) || ExpresswayName.TUN.equals(event.getRoadName()))) {
			output = true;
		}

		return output;
	}

	public final int getTunnelEventLocation(final TEMEvent event) {
		int TunnelLocCode = 999;

		if ((ExpresswayName.TUN.equals(event.getRoadName())) || (ExpresswayName.CTE.equals(event.getRoadName()))) {
			if (event.getDnPointKm() > kjTunnelMax) {
				TunnelLocCode = 1;
			} else if ((event.getDnPointKm() <= kjTunnelMax) && (event.getDnPointKm() >= kjTunnelMin)) {
				TunnelLocCode = 2;
			} else if ((event.getDnPointKm() < kjTunnelMin) && (event.getDnPointKm() > csTunnelMax)) {
				TunnelLocCode = 3;
			} else if ((event.getDnPointKm() <= csTunnelMax) && (event.getDnPointKm() >= csTunnelMin)) {
				TunnelLocCode = 4;
			} else if (event.getDnPointKm() <= csTunnelMin) {
				TunnelLocCode = 5;
			}
		}

		return TunnelLocCode;
	}

	public static final int isSameTIPGroup(final String lastTIPId, final String curTIPId) {
		return isSameTMDOrTIPGroup(lastTIPId, curTIPId, true);
	}

	public static final int isSameTMDGroup(final String lastTMDId, final String curTMDId) {
		return isSameTMDOrTIPGroup(lastTMDId, curTMDId, false);
	}

	/**
	 * To check whether the VMS is consider as TMD/TIP group
	 * 
	 * @return true if part of TIP/TMD group
	 */
	public static final int isSameTMDOrTIPGroup(final String lastTMDId, final String curTMDId, final boolean isTIPGroup) {
		int output = 0;
		boolean toExamine = false;
		boolean stop = false;
		final String allTMDGroup = (isTIPGroup) ? TIP_GROUP : TMD_GROUP;

		final StringTokenizer oneGroup = new StringTokenizer(allTMDGroup, "|");
		final Vector v = new Vector();
		while ((oneGroup.hasMoreTokens()) && (!(stop))) {
			final String oneGroupString = oneGroup.nextToken();
			final StringTokenizer tmd = new StringTokenizer(oneGroupString, ",");
			while (tmd.hasMoreTokens()) {
				final String tmdString = tmd.nextToken();
				if (tmdString.equals(lastTMDId)) {
					toExamine = true;
				}
				v.add(tmdString);
			}

			if (toExamine) {
				for (int i = 0; i < v.size(); ++i) {
					if (((String) v.elementAt(i)).equals(curTMDId)) {
						output = 1;
					}
				}
				stop = true;
				break;
			}
			v.removeAllElements();
		}
		return output;
	}

	public final int isTMD(final String id) {
		int output = 0;
		for (int i = 0; i < getTMDList().size(); ++i) {
			final String tempId = (String) getTMDList().elementAt(i);

			if (id.equals(tempId)) {
				output = 1;
				break;
			}
		}
		return output;
	}

	public final Hashtable getLockStatusTable() {
		return this.lockStatusTable;
	}

	public final void setLockStatusTable(final Hashtable lockStatusTable) {
		this.lockStatusTable = lockStatusTable;
	}

	public final int getLockStatus(final int siteID) {
		if (this.lockStatusTable.get(new Integer(siteID)) == null) {
			LOG.trace(String.valueOf(new StringBuffer("Site ID:").append(siteID).append(
					" NOT found in Hashtable lockStatusTable")));

			return 0;
		}

		LOG.trace(new StringBuffer("Site ID:").append(siteID).append(" found in Hashtable lockStatusTable_").toString());

		return ((Integer) this.lockStatusTable.get(new Integer(siteID))).intValue();
	}

	public final void setLockStatus(final int siteID, final int lockStatus) {
		this.lockStatusTable.put(new Integer(siteID), new Integer(lockStatus));
	}

	public final float getDeltaCycleLength() {
		return this.deltaCycleLength;
	}

	public final void setDeltaCycleLength(final float deltaCycleLength) {
		this.deltaCycleLength = deltaCycleLength;
	}

	public final int getDeltaSPValue() {
		return this.deltaSPValue;
	}

	public final void setDeltaSPValue(final int deltaSPValue) {
		this.deltaSPValue = deltaSPValue;
	}

	public final int getDeltaSPValueNonCI() {
		return this.deltaSPValueNonCI;
	}

	public final void setDeltaSPValueNonCI(final int deltaSPValueNonCI) {
		this.deltaSPValueNonCI = deltaSPValueNonCI;
	}

	public final int getMinSPforStretchPhase() {
		return this.minSPforStretchPhase;
	}

	public final int getMinSPforOtherPhases() {
		return this.minSPforOtherPhases;
	}

	public final void setMinSPforStretchPhase(final int minSPforStretchPhase) {
		this.minSPforStretchPhase = minSPforStretchPhase;
	}

	public final void setMinSPforOtherPhases(final int minSPforOtherPhases) {
		this.minSPforOtherPhases = minSPforOtherPhases;
	}

	public final int getClLimMax() {
		return this.clLimMax;
	}

	public final int getClLimMin() {
		return this.clLimMin;
	}

	public final int getSpLimMax() {
		return this.spLimMax;
	}

	public final void setClLimMax(final int cLLimMax) {
		this.clLimMax = cLLimMax;
	}

	public final void setClLimMin(final int cLLimMin) {
		this.clLimMin = cLLimMin;
	}

	public final void setSpLimMax(final int sPLimMax) {
		this.spLimMax = sPLimMax;
	}

	public final void setSP0Status(final int siteID, final int status) {
	}

	public final void setSP0DecreaseStatus(final int siteID, final int status) {
	}

	public final int getAdjustSPValueAftChange(final int currentValue, final int changeValue, final int boundValue) {
		int outValue = currentValue;
		if (changeValue > 0) {
			if (currentValue + changeValue > boundValue) {
				outValue = boundValue;
			} else {
				outValue = currentValue + changeValue;
			}
		} else if (changeValue < 0) {
			if (currentValue + changeValue < boundValue) {
				outValue = boundValue;
			} else {
				outValue = currentValue + changeValue;
			}
		}
		return outValue;
	}

	public final int getAdjustChangedSPValue(final int currentValue, final int changeValue, final int boundValue) {
		int adjustChangedValue = changeValue;
		if (changeValue > 0) {
			if (currentValue + changeValue > boundValue) {
				adjustChangedValue = boundValue - currentValue;
			}
		} else if ((changeValue < 0) && (currentValue + changeValue < boundValue)) {
			adjustChangedValue = currentValue - boundValue;
		}

		return adjustChangedValue;
	}

	public final int getAdjustCLValue(final int currentValue, final float changeValue, final int boundValue) {
		int outValue = currentValue;
		if (changeValue > 0.0F) {
			if (currentValue * (1.0F + changeValue) > boundValue) {
				outValue = boundValue;
			} else {
				outValue = (int) (currentValue * (1.0F + changeValue));
			}
		} else if (changeValue < 0.0F) {
			if (currentValue * (1.0F + changeValue) < boundValue) {
				outValue = boundValue;
			} else {
				outValue = (int) (currentValue * (1.0F + changeValue));
			}
		}
		return outValue;
	}

	public final TEMEvent getMainEwayTEMEvent() {
		return this.mainEwayTEMEvent;
	}

	public final void setMainEwayTEMEvent(final TEMEvent mainEwayTEMEvent) throws TEMException {
		if (mainEwayTEMEvent.getCongtStatus() == 0) {
			mainEwayTEMEvent.setEwayCongtEndPointKm(mainEwayTEMEvent.getDnPointKm());
			setQueueOnMainEway(0.0F);
		} else {
			setQueueOnMainEway(Math.abs(mainEwayTEMEvent.getDnPointKm() - mainEwayTEMEvent.getEwayCongtEndPointKm()));
		}

		this.mainEwayTEMEvent = mainEwayTEMEvent;
	}

	public final float getQueueOnMainEway() {
		return this.queueOnMainEway;
	}

	public final void setQueueOnMainEway(final float queueOnMainEway) {
		this.queueOnMainEway = queueOnMainEway;
	}

	public final String replaceAll(final String msg, final String oldSegment, final String newSegment) {
		String result = StringUtil.replace(msg, oldSegment, newSegment);

		// String result = msg;
		// final int lenthOldSegment = oldSegment.length();
		// for (int i = 0; i < msg.length(); ++i) {
		// if ((i + lenthOldSegment > msg.length()) || (!(msg.substring(i, i + lenthOldSegment).equals(oldSegment)))) {
		// continue;
		// }
		// result = String.valueOf(new StringBuffer(msg.substring(0, i)).append(newSegment).append(
		// msg.substring(i + lenthOldSegment)));
		//
		// break;
		// }

		return result;
	}

	public final void setEventATorAFTInfoArray(final String locRelationship, final String exitName) {
		this.eventATorAFTInfoArray[0] = locRelationship;
		this.eventATorAFTInfoArray[1] = exitName;
	}

	public final void setEventATorAFTInfo(final String locRelationship) {
		this.eventATorAFTInfoArray[0] = locRelationship;
	}

	public final void setEventATorAFTExitInfo(final String exitName) {
		this.eventATorAFTInfoArray[1] = exitName;
	}

	public final String[] getEventATorAFTInfoArray() {
		return this.eventATorAFTInfoArray;
	}

	public final void setEventUpToInfoArray(final String locRelationship, final String exitName) {
		this.eventUpToInfoArray[0] = locRelationship;
		this.eventUpToInfoArray[1] = exitName;
	}

	public final void setEventUpToExit(final String exitName) {
		this.eventUpToInfoArray[1] = exitName;
	}

	public final String[] getEventUpToInfoArray() {
		return this.eventUpToInfoArray;
	}

	public final String getReferedAtAftExit() {
		return this.eventATorAFTInfoArray[1];
	}

	public final String getReferedUpToExit() {
		return this.eventUpToInfoArray[1];
	}

	public final int isTunnelGISRange(final TEMEventDetail event) {
		int out = 0;
		try {
			final String[] tunnelRange = dataConfig.getMinMaxKmList(ExpresswayName.CTE, Boolean.TRUE);
			final float maxTunKm = new Float(tunnelRange[1]).floatValue();
			final float minTunKm = new Float(tunnelRange[0]).floatValue();
			final float ref = event.getDnPointKm();

			if ((ref < Math.max(maxTunKm, minTunKm))
					&& (ref > Math.min(maxTunKm, minTunKm))
					&& (((ExpresswayName.TUN.equals(event.getRoadName())) || (ExpresswayName.CTE.equals(event
							.getRoadName()))))) {
				out = 1;
			}
		} catch (final Exception e) {
			LOG.error("Exception caught on isTunnelGISRange-event:", e);
		}

		return out;
	}

	public final int isTunnelGISRange(final float refpoint) {
		int out = 0;
		try {
			final String[] tunnelRange = dataConfig.getMinMaxKmList(ExpresswayName.CTE, Boolean.TRUE);
			final float maxTunKm = new Float(tunnelRange[1]).floatValue();
			final float minTunKm = new Float(tunnelRange[0]).floatValue();

			if ((refpoint < Math.max(maxTunKm, minTunKm)) && (refpoint > Math.min(maxTunKm, minTunKm))) {
				out = 1;
			}
		} catch (final Exception e) {
			LOG.error("Exception caught on isTunnelGISRange:", e);
		}
		return out;
	}

	public int isSame(final String a, final String b) {
		int out = 0;
		if (a.equals(b)) {
			out = 1;
		}
		return out;
	}

	public final int isSameEwayEventCutTwoIR(final TEMEventDetail event1, final TEMEventDetail event2) {
		int out = 0;

		if (this.isTunnelGISRange(event1) + this.isTunnelGISRange(event2) == 1) {
			out = 1;
		}

		if ((!(event1.getRoadName().equals(event2.getRoadName()))) && (event2.getType() == EventType.HEAVY_TRAFFIC)) {
			out = 1;
		}

		return out;
	}

	public final void setupForSingleEwayTunnel(final TEMEventDetail event) {
		ewayInitialize();
		setExitAtAftUptoInfo(event, TEMPpty.atExitDnRange, TEMPpty.atExitUpRange);

		setMassiveJamLength(TEMPpty.massJamLength);
		setAlertZoneLength(TEMPpty.alertZoneLengthMainCarriage);
		setAlertZoneLengthExit(TEMPpty.alertZoneLengthExit);
		this.setEndPointOfAlertZone(event);
		setAffectedTSDRange(TEMPpty.affectedTsdRange);
		setLUSRedZoneLength(TEMPpty.lusRedZoneLength);
		setLUSWarningZoneLength(TEMPpty.lusWarnZoneLength);
		setLUSRangeWhenShoulder(TEMPpty.lusRangeForShoulderEvt);

		if (Math.abs(event.getQLength()) <= TEMPpty.massJamLength) {
			setCount(TEMPpty.tidCntNormalRule, TEMPpty.exitCntNormalRule, TEMPpty.adjTidCntNormalRule,
					TEMPpty.adjExitCntNormalRule);
		} else if (event.getType() == EventType.HEAVY_TRAFFIC) {
			setCount(TEMPpty.tidCntNormalRule, TEMPpty.exitCntNormalRule, TEMPpty.adjTidCntNormalRule,
					TEMPpty.adjExitCntNormalRule);
		} else {
			setCount(TEMPpty.tidCntMassJamRule, TEMPpty.exitCntMassJamRule, TEMPpty.adjTidCntNormalRule,
					TEMPpty.adjExitCntNormalRule);
		}

		if ((isTotalClosure(event) == 1) && (event.getLocCode() == LocationCode.EWAY_MAIN_CARRIAGEWAY)) {
			setCount(TEMPpty.tidCntTotClosureRule, TEMPpty.exitCntTotClosureRule, TEMPpty.adjTidCntNormalRule,
					TEMPpty.adjExitCntNormalRule);
		}
	}

	public final void setupForSingleEaIR(final TEMEventDetail event) {
		LOG.trace("Entering setupForSingleEaIR");

		ewayInitialize();
		setEac(event);
		setMassiveJamLength(TEMPpty.massJamLength);
		setEaMassiveJamLength(TEMPpty.eaMassJamLength);
		setEaExitABD(event, 1);
	}

	public final void setupForEaIREwayDirectExit(final TEMEventDetail event1, final TEMEventDetail event2) {
		LOG.trace("Entering setupForEaIREwayDirectExit");

		ewayInitialize();
		setEac(event1);
		setMassiveJamLength(TEMPpty.massJamLength);
		setEaMassiveJamLength(TEMPpty.eaMassJamLength);
		setEaExitABD(event1, 1);

		// secondary event
		if (event1.getLocType() == LocationType.EMAS_ARTERIAL && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR
				&& event1.getCongtStatus() == 1 && event2.getLocCode() == LocationCode.EWAY_EXIT
				&& event2.getType() == EventType.HEAVY_TRAFFIC) {

			Config config = new Config();
			config.setTIDCntForEwayIR(event2);
			config.setEndPointOfAlertZone(event2);
			config.setAffectedTSDRange(TEMPpty.affectedTsdRange);

			config.setCount(this.getAdjTIDCount(), TEMPpty.eaAdjEwayExitCount, this.getAdjTIDCount(),
					TEMPpty.eaAdjEwayExitCount);

			config.setExitAtAftUptoInfo(event2, TEMPpty.atExitDnRange, TEMPpty.atExitUpRange);

			this.setExitA2(config.getExitA());
			this.setExitB2(config.getExitB());
			this.setExitD2(config.getExitD());
			this.setExitARef2(config.getExitARef());
			this.setExitBRef2(config.getExitBRef());
			this.setExitDRef2(config.getExitDRef());
			this.setCount2(config.getTIDCount(), config.getExitCount(), config.getAdjTIDCount(),
					config.getAdjExitCount());
			this.exitA2Obj = config.getExitAObj();
			this.exitB2Obj = config.getExitBObj();
			this.exitD2Obj = config.getExitDObj();
		}
	}

	public final void assertConfigForEaIREwayExitThruCN(final TEMEventDetail event1, final TEMEventDetail event2) {
		LOG.trace("Entering assertConfigForEaIREwayExitThruCN");

		ewayInitialize();
		setEac(event1);
		setMassiveJamLength(TEMPpty.massJamLength);
		setEaMassiveJamLength(TEMPpty.eaMassJamLength);
		setEaExitABD(event1, 1);

		// secondary event
		if (event1.getLocType() == LocationType.EMAS_ARTERIAL && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR
				&& event1.getCongtStatus() == 1 && event2.getLocCode() == LocationCode.EWAY_EXIT
				&& event2.getType() == EventType.HEAVY_TRAFFIC) {

			Config config = new Config();
			config.setupForSingleEwayTunnel(event2);

			this.setExitA2(config.getExitA());
			this.setExitB2(config.getExitB());
			this.setExitD2(config.getExitD());
			this.setExitARef2(config.getExitARef());
			this.setExitBRef2(config.getExitBRef());
			this.setExitDRef2(config.getExitDRef());
			this.setCount2(config.getTIDCount(), config.getExitCount(), config.getAdjTIDCount(),
					config.getAdjExitCount());
			this.exitA2Obj = config.getExitAObj();
			this.exitB2Obj = config.getExitBObj();
			this.exitD2Obj = config.getExitDObj();
		}
	}

	public void assertConfigEaIRonCNSpreadToEwayExit(final TEMEventDetail event1, final TEMEventDetail event2) {
		LOG.trace("Entering assertConfigEaIRonCNSpreadToEwayExit event2=" + event2.getIrId() + ", dir="
				+ event2.getDir());

		ewayInitialize();
		setEac(event1);
		setMassiveJamLength(TEMPpty.massJamLength);
		setEaMassiveJamLength(TEMPpty.eaMassJamLength);
		// setEaExitABD(event1, 1);

		// secondary event
		if (event1.getLocType() == LocationType.EMAS_ARTERIAL && event1.getLocCode() == LocationCode.EA_CONNECTING_ROAD
				&& event1.getCongtStatus() == 1 && event2.getLocCode() == LocationCode.EWAY_EXIT
				&& event2.getType() == EventType.HEAVY_TRAFFIC) {

			Config config = new Config();
			config.setupForSingleEwayTunnel(event2);

			this.setExitA2(config.getExitA());
			this.setExitB2(config.getExitB());
			this.setExitD2(config.getExitD());
			this.setExitARef2(config.getExitARef());
			this.setExitBRef2(config.getExitBRef());
			this.setExitDRef2(config.getExitDRef());
			this.setCount2(config.getTIDCount(), config.getExitCount(), config.getAdjTIDCount(),
					config.getAdjExitCount());
			this.exitA2Obj = config.getExitAObj();
			this.exitB2Obj = config.getExitBObj();
			this.exitD2Obj = config.getExitDObj();
		}
	}

	public final void setupForTwoIRDiffTypeOnSameEway(final TEMEventDetail mainEvent, TEMEventDetail secondaryEvent) {
		this.setupForSingleEway(mainEvent);

		Config config = new Config();
		config.setupForSingleEway(secondaryEvent);

		this.setExitA2(config.getExitA());
		this.setExitB2(config.getExitB());
		this.setExitD2(config.getExitD());
		this.setExitARef2(config.getExitARef());
		this.setExitBRef2(config.getExitBRef());
		this.setExitDRef2(config.getExitDRef());
		this.setCount2(config.getTIDCount(), config.getExitCount(), config.getAdjTIDCount(), config.getAdjExitCount());
		this.endPointOfAlertZone2 = config.getEndPointOfAlertZone();
		this.affectedTSDRange2 = config.getAffectedTSDRange();
		this.exitA2Obj = config.getExitAObj();
		this.exitB2Obj = config.getExitBObj();
		this.exitD2Obj = config.getExitDObj();

		this.setTIPInBetween(mainEvent, secondaryEvent);
	}

	public final void setupForSingleEway(final TEMEventDetail event) {
		ewayInitialize();
		setExitAtAftUptoInfo(event, TEMPpty.atExitDnRange, TEMPpty.atExitUpRange);

		setMassiveJamLength(TEMPpty.massJamLength);
		setAlertZoneLength(TEMPpty.alertZoneLengthMainCarriage);
		setAlertZoneLengthExit(TEMPpty.alertZoneLengthExit);
		this.setEndPointOfAlertZone(event);
		setAffectedTSDRange(TEMPpty.affectedTsdRange);

		if (Math.abs(event.getQLength()) <= TEMPpty.massJamLength) {
			setCount(TEMPpty.tidCntNormalRule, TEMPpty.exitCntNormalRule, TEMPpty.adjTidCntNormalRule,
					TEMPpty.adjExitCntNormalRule);
		} else if (event.getType() == EventType.HEAVY_TRAFFIC) {
			setCount(TEMPpty.tidCntNormalRule, TEMPpty.exitCntNormalRule, TEMPpty.adjTidCntNormalRule,
					TEMPpty.adjExitCntNormalRule);
		} else {
			setCount(TEMPpty.tidCntMassJamRule, TEMPpty.exitCntMassJamRule, TEMPpty.adjTidCntNormalRule,
					TEMPpty.adjExitCntNormalRule);
		}

		if ((isTotalClosure(event) == 1) && (event.getLocCode() == LocationCode.EWAY_MAIN_CARRIAGEWAY)) {
			setCount(TEMPpty.tidCntTotClosureRule, TEMPpty.exitCntTotClosureRule, TEMPpty.adjTidCntNormalRule,
					TEMPpty.adjExitCntNormalRule);
		}
	}

	public final void setupForSingleTunnel(final TEMEventDetail event) {
		ewayInitialize();

		setLUSRedZoneLength(TEMPpty.lusRedZoneLength);
		setLUSWarningZoneLength(TEMPpty.lusWarnZoneLength);
		setLUSRangeWhenShoulder(TEMPpty.lusRangeForShoulderEvt);
	}

	public final void setupForSingleArterialRoad() {
		ewayInitialize();
		setClLimMax(TEMPpty.clLimMax);
		setClLimMin(TEMPpty.clLimMin);
		setSpLimMax(TEMPpty.spLimMax);
		setDeltaCycleLength(TEMPpty.deltaCycleTime);
		setDeltaSPValue(TEMPpty.deltaSplitValue);
		setDeltaSPValueNonCI(TEMPpty.deltaSplitValueNonCI);
		setMinSPforOtherPhases(TEMPpty.minSpvForOtherPhase);
		setMinSPforStretchPhase(TEMPpty.minSpvForStretchPhase);
	}

	public final void setupForTwoEaIRs(final TEMEventDetail event1, final TEMEventDetail event2) throws SQLException {
		ewayInitialize();
		int eventLocType1 = event1.getLocType();
		int eventLocType2 = event2.getLocType();
		
		// Added by Su @20170202 IT/16/10000556 to get correct getMergePicCode
		this.setEvent1LaneBlockage(event1.getLaneBlockage());
		this.setEvent2LaneBlockage(event2.getLaneBlockage());

		// -----------------------------------------------------------------------------
		// YL added for EA full graphic design multiple IRs
		float eventKm1 = event1.getDnPointKm();
		float eventKm2 = event2.getDnPointKm();
		float event1QLength = event1.getQLength();
		float event2QLength = event2.getQLength();

		LOG.trace("event1QLength= " + event1QLength);
		LOG.trace("event2QLength= " + event2QLength);

		// YL modified on 2012-10-30
		if (event1.getLocCode() == LocationCode.EA_FLY_OVER || event1.getLocCode() == LocationCode.EA_UNDERPASS) {
			// YL(2012-11-05)for Flyover/Underpass need to change the surface road IR as main IR
			event1.setMultiEventType(2);
			event2.setMultiEventType(1);
		} else {
			event1.setMultiEventType(1);
			event2.setMultiEventType(2);
		}

		LOG.trace("setupForTwoEaIRs_2_event1= " + event1);
		LOG.trace("setupForTwoEaIRs_2_event2= " + event2);

		setEac(event1);
		setEac(event2);

		// LOG.trace("event1.getCumCongtEndPointKm()= " + event1.getCumCongtEndPointKm());
		// LOG.trace("event2.getCumCongtEndPointKm()= " + event2.getCumCongtEndPointKm());

		// one IR on Flyover/Underpass, the other one on at-Grade road
		if ((event1.getLocCode() == LocationCode.EA_FLY_OVER || event1.getLocCode() == LocationCode.EA_UNDERPASS)
				&& event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {

			this.setIsMultiFoUpAtGrade(1);
			this.setMultiFoUpAtGrade(event1.getShortRoadName());
			this.setMultiFoUpAtGradeQLength(Math.abs(event1.getDnPointKm() - event1.getEwayCongtEndPointKm()));

		} else if ((event2.getLocCode() == LocationCode.EA_FLY_OVER || event2.getLocCode() == LocationCode.EA_UNDERPASS)
				&& event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {

			this.setIsMultiFoUpAtGrade(1);
			this.setMultiFoUpAtGrade(event2.getShortRoadName());
		}

		// ------- later check whether we need to re-check all the values

		DBConnect dbLive = DBConnect.getLiveConnection();
		OracleResultSet rs1 = null;
		OracleResultSet rs2 = null;
		OracleResultSet rs3 = null;

		// Step 1 - get the multiple events direction on the EAC
		// Step 2 - calculate the relative km of the 2 events
		// Step 3 - calculate the displayed reference road direction
		// Step 4 - get the reference road names displayed on the AVMS

		if ((event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR)
				&& (event1.getDir() == event2.getDir())) {

			if (event1.getDir() == 1) {

				// later move to TEMEngine no linking scenarios
				// if ((event1.getDnPointKm()>= 5.62 && event2.getDnPointKm()<5.62)
				// || (event1.getDnPointKm()<=5.62 &&
				// event2.getDnPointKm()>5.62)){
				// this.setIsOrrSpecialLoc(1);
				// }

				if (eventKm1 >= eventKm2) {
					String sql_string1 = "SELECT PRIORITY_DIR FROM EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
							+ event2.getEaId()
							+ "' AND REF_POINT = (SELECT MAX(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
							+ event2.getEaId() + "' AND OBJ_TYPE = 'REFPT' AND DIR =1 AND REF_POINT <= " + eventKm2
							+ ") ORDER BY PRIORITY_DIR";

					// LOG.trace("yl0000000_refRoadDir_sql_string1= " +
					// sql_string1);

					int getDirValue = -1;

					rs1 = dbLive.executeQuery(sql_string1);
					if (rs1.next()) {
						getDirValue = rs1.getInt(1);
						LOG.trace("yl2222_getDirValue= " + getDirValue);
					}

					try {
						if (rs1 != null) {
							rs1.close();
						}
					} catch (SQLException e) {
						LOG.error("Error in closing ResultSet rs1", e);
						e.printStackTrace();
					}

					if (getDirValue == 0 || getDirValue == 1) {
						// left hand side reference roads
						this.setRefRoadDirMultipleIr("LEFT");

						// LOG.trace("exitLUEvent1= " + exitLUEvent1);
						// LOG.trace("exitLUEvent2= " + exitLUEvent2);

						String sql_string2 = "SELECT OBJ_SHORT_NAME FROM EAC_OBJECT_LAYOUT " + "WHERE REF_POINT >= "
								+ eventKm1 + " AND OBJ_LOCATION_ID = '" + event1.getEaId()
								+ "' AND OBJ_TYPE = 'REFPT' AND" + " PRIORITY_DIR = 1 AND DIR = 1 ORDER BY REF_POINT ";
						// LOG.trace("yl2222_getMultiExit1= " + sql_string2);

						String getMultiExit1 = "";
						rs2 = dbLive.executeQuery(sql_string2);
						if (rs2.next()) {
							getMultiExit1 = rs2.getString(1);
						}

						try {
							if (rs2 != null) {
								rs2.close();
							}
						} catch (SQLException e) {
							LOG.error("Error in closing ResultSet rs2", e);
							e.printStackTrace();
						}

						String sql_string3 = "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT "
								+ "WHERE REF_POINT <= " + eventKm2 + " AND OBJ_LOCATION_ID = '" + event2.getEaId()
								+ "' AND OBJ_TYPE = 'REFPT' "
								+ "AND PRIORITY_DIR = 1 AND DIR = 1 ORDER BY REF_POINT DESC";

						// LOG.trace("yl2222_getMultiExit2= " + sql_string3);

						String getMultiExit2 = "";
						float getMultiExit2km = 0;

						rs3 = dbLive.executeQuery(sql_string3);
						if (rs3.next()) {
							getMultiExit2 = rs3.getString(1);
							getMultiExit2km = rs3.getFloat(2);
						}

						try {
							if (rs3 != null) {
								rs3.close();
							}
						} catch (SQLException e) {
							LOG.error("Error in closing ResultSet rs3");
							e.printStackTrace();
						}

						this.setMultiExit1(getMultiExit1); // LD1
						this.setMultiExit2(getMultiExit2); // LU2
						this.setMultiExit2km(getMultiExit2km); // LU2

					} else if (getDirValue == 2) { // right hand side reference
						// roads
						this.setRefRoadDirMultipleIr("RIGHT");

						String sql_string2 = "SELECT OBJ_SHORT_NAME FROM EAC_OBJECT_LAYOUT " + "WHERE REF_POINT >= "
								+ eventKm1 + " AND OBJ_LOCATION_ID = '" + event1.getEaId()
								+ "' AND OBJ_TYPE = 'REFPT' AND" + " PRIORITY_DIR = 2 AND DIR = 1 ORDER BY REF_POINT ";

						// LOG.trace("yl2222_getMultiExit1= " + sql_string2);

						String getMultiExit1 = "";
						rs2 = dbLive.executeQuery(sql_string2);
						if (rs2.next()) {
							getMultiExit1 = rs2.getString(1);
						}

						try {
							if (rs2 != null) {
								rs2.close();
							}
						} catch (SQLException e) {
							LOG.error("Error in closing ResultSet rs2");
							e.printStackTrace();
						}

						String sql_string3 = "SELECT OBJ_SHORT_NAME, REF_POINT FROM EAC_OBJECT_LAYOUT "
								+ "WHERE REF_POINT <= " + eventKm2 + " AND OBJ_LOCATION_ID = '" + event2.getEaId()
								+ "' AND OBJ_TYPE = 'REFPT' "
								+ "AND PRIORITY_DIR = 2 AND DIR = 1 ORDER BY REF_POINT DESC";

						// LOG.trace("yl2222_getMultiExit2= " + sql_string3);

						String getMultiExit2 = "";
						float getMultiExit2km = 0;
						rs3 = dbLive.executeQuery(sql_string3);
						if (rs3.next()) {
							getMultiExit2 = rs3.getString(1);
							getMultiExit2km = rs3.getFloat(2);
						}

						try {
							if (rs3 != null) {
								rs3.close();
							}
						} catch (SQLException e) {
							LOG.error("Error in closing ResultSet rs3", e);
							e.printStackTrace();
						}

						this.setMultiExit1(getMultiExit1); // LD1
						this.setMultiExit2(getMultiExit2); // LU2
						this.setMultiExit2km(getMultiExit2km); // LU2

					}
				} else { // eventKm1 < eventKm2

					String sql_string1 = "SELECT PRIORITY_DIR FROM EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
							+ event1.getEaId() + "' AND REF_POINT = (SELECT MAX(REF_POINT) FROM "
							+ "DBO.EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '" + event1.getEaId()
							+ "' AND OBJ_TYPE = 'REFPT' AND DIR = 1 AND REF_POINT <= " + eventKm1
							+ ") AND OBJ_TYPE = 'REFPT' AND DIR = 1 ORDER BY PRIORITY_DIR";

					// LOG.trace("yl0000000_refRoadDir_sql_string1= " + sql_string1);

					int getDirValue = -1;

					rs1 = dbLive.executeQuery(sql_string1);
					if (rs1.next()) {
						getDirValue = rs1.getInt(1);
					}

					try {
						if (rs1 != null) {
							rs1.close();
						}
					} catch (SQLException e) {
						LOG.error("Error in closing ResultSet rs1", e);
						e.printStackTrace();
					}

					if (getDirValue == 0 || getDirValue == 1) { // left hand side reference roads

						this.setRefRoadDirMultipleIr("LEFT");

						String sql_string2 = "SELECT OBJ_SHORT_NAME FROM EAC_OBJECT_LAYOUT " + "WHERE REF_POINT >= "
								+ eventKm2 + " AND OBJ_LOCATION_ID = '" + event1.getEaId()
								+ "' AND OBJ_TYPE = 'REFPT' AND" + " PRIORITY_DIR = 1 AND DIR = 1 ORDER BY REF_POINT ";

						// LOG.trace("yl2222_getMultiExit1= " + sql_string2);

						String getMultiExit1 = "";
						rs2 = dbLive.executeQuery(sql_string2);
						if (rs2.next()) {
							getMultiExit1 = rs2.getString(1);
						}

						try {
							if (rs2 != null) {
								rs2.close();
							}
						} catch (SQLException e) {
							LOG.error("Error in closing ResultSet rs2", e);
							e.printStackTrace();
						}

						String sql_string3 = "SELECT OBJ_SHORT_NAME, REF_POINT FROM EAC_OBJECT_LAYOUT "
								+ "WHERE REF_POINT <= " + eventKm1 + " AND OBJ_LOCATION_ID = '" + event1.getEaId()
								+ "' AND OBJ_TYPE = 'REFPT' "
								+ "AND PRIORITY_DIR = 1 AND DIR = 1 ORDER BY REF_POINT DESC";

						// LOG.trace("yl2222_getMultiExit2= " + sql_string3);

						String getMultiExit2 = "";
						float getMultiExit2km = 0;
						rs3 = dbLive.executeQuery(sql_string3);
						if (rs3.next()) {
							getMultiExit2 = rs3.getString(1);
							getMultiExit2km = rs3.getFloat(2);
						}

						try {
							if (rs3 != null) {
								rs3.close();
							}
						} catch (SQLException e) {
							LOG.error("Error in closing ResultSet rs3", e);
							e.printStackTrace();
						}

						this.setMultiExit1(getMultiExit1); // LD1
						this.setMultiExit2(getMultiExit2); // LU2
						this.setMultiExit2km(getMultiExit2km); // LU2

					} else if (getDirValue == 2) { // right hand side reference
						// roads
						this.setRefRoadDirMultipleIr("RIGHT");

						String sql_string2 = "SELECT OBJ_SHORT_NAME FROM EAC_OBJECT_LAYOUT " + "WHERE REF_POINT >= "
								+ eventKm2 + " AND OBJ_LOCATION_ID = '" + event1.getEaId()
								+ "' AND OBJ_TYPE = 'REFPT' AND" + " PRIORITY_DIR = 2 AND DIR = 1 ORDER BY REF_POINT ";

						// LOG.trace("yl2222_getMultiExit1= " + sql_string2);

						String getMultiExit1 = "";
						rs2 = dbLive.executeQuery(sql_string2);
						if (rs2.next()) {
							getMultiExit1 = rs2.getString(1);
						}

						try {
							if (rs2 != null) {
								rs2.close();
							}
						} catch (SQLException e) {
							LOG.error("Error in closing ResultSet rs2", e);
							e.printStackTrace();
						}

						String sql_string3 = "SELECT OBJ_SHORT_NAME, REF_POINT FROM EAC_OBJECT_LAYOUT "
								+ "WHERE REF_POINT <= " + eventKm1 + " AND OBJ_LOCATION_ID = '" + event2.getEaId()
								+ "' AND OBJ_TYPE = 'REFPT' "
								+ "AND PRIORITY_DIR = 2 AND DIR = 1 ORDER BY REF_POINT DESC";

						// LOG.trace("yl2222_getMultiExit2= " + sql_string3);

						String getMultiExit2 = "";
						float getMultiExit2km = 0;
						rs3 = dbLive.executeQuery(sql_string3);
						if (rs3.next()) {
							getMultiExit2 = rs3.getString(1);
							getMultiExit2km = rs3.getFloat(2);
						}

						try {
							if (rs3 != null) {
								rs3.close();
							}
						} catch (SQLException e) {
							LOG.error("Error in closing ResultSet rs3", e);
							e.printStackTrace();
						}

						this.setMultiExit1(getMultiExit1); // LD1
						this.setMultiExit2(getMultiExit2); // LU2
						this.setMultiExit2km(getMultiExit2km); // LU2

					}
				}
			} else { // event dir ==2
				if (eventKm1 >= eventKm2) {

					String sql_string1 = "SELECT PRIORITY_DIR FROM EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
							+ event1.getEaId() + "' AND REF_POINT >= " + eventKm1
							+ " AND DIR = 2 AND OBJ_TYPE = 'REFPT' ORDER BY REF_POINT, PRIORITY_DIR DESC";

					// LOG.trace("yl0000000_dir2_refRoadDir_sql_string= " + sql_string1);

					int getDirValue = -1;

					rs1 = dbLive.executeQuery(sql_string1);
					if (rs1.next()) {
						getDirValue = rs1.getInt(1);
					}

					try {
						if (rs1 != null) {
							rs1.close();
						}
					} catch (SQLException e) {
						LOG.error("Error in closing ResultSet rs1", e);
						e.printStackTrace();
					}

					if (getDirValue == 0 || getDirValue == 2) { // use left hand side road as ref road
						this.setRefRoadDirMultipleIr("LEFT");

						String sql_string2 = "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
								+ event1.getEaId()
								+ "' AND REF_POINT >= "
								+ eventKm1
								+ " AND OBJ_TYPE = 'REFPT' AND PRIORITY_DIR = 2 AND DIR = 2 ORDER BY REF_POINT";

						// LOG.trace("yl0000000_dir2_leftRefRoad_sql_string2= " + sql_string2);

						String getMultiExit1 = "";
						float getMultiExit1km = 0;

						rs2 = dbLive.executeQuery(sql_string2);
						if (rs2.next()) {
							getMultiExit1 = rs2.getString(1);
							getMultiExit1km = rs2.getFloat(2);
						}

						try {
							if (rs2 != null) {
								rs2.close();
							}
						} catch (SQLException e) {
							LOG.error("Error in closing ResultSet rs2");
							e.printStackTrace();
						}

						String sql_string3 = "SELECT OBJ_SHORT_NAME FROM EAC_OBJECT_LAYOUT " + "WHERE REF_POINT <= "
								+ eventKm2 + " AND OBJ_LOCATION_ID = '" + event1.getEaId()
								+ "' AND OBJ_TYPE = 'REFPT' "
								+ "AND PRIORITY_DIR = 2 AND DIR = 2 ORDER BY REF_POINT DESC";

						// LOG.trace("yl2222_getMultiExit2= " + sql_string3);

						String getMultiExit2 = "";

						rs3 = dbLive.executeQuery(sql_string3);
						if (rs3.next()) {
							getMultiExit2 = rs3.getString(1);
						}

						try {
							if (rs3 != null) {
								rs3.close();
							}
						} catch (SQLException e) {
							LOG.error("Error in closing ResultSet rs3", e);
							e.printStackTrace();
						}

						this.setMultiExit1(getMultiExit2); // LD2
						this.setMultiExit2(getMultiExit1); // LU1
						this.setMultiExit2km(getMultiExit1km); // LU1

					} else { // getDirValue == 1, right hand side reference
						// event dir ==2 && eventKm1 >= eventKm2
						this.setRefRoadDirMultipleIr("RIGHT");

						String sql_string2 = "SELECT OBJ_SHORT_NAME FROM EAC_OBJECT_LAYOUT " + "WHERE REF_POINT <= "
								+ eventKm2 + " AND OBJ_LOCATION_ID = '" + event2.getEaId()
								+ "' AND OBJ_TYPE = 'REFPT' AND" + " PRIORITY_DIR = 1 AND DIR = 2 ORDER BY REF_POINT DESC";

						// LOG.trace("yl2222_getMultiExit1= " + sql_string2);

						String getMultiExit1 = "";

						rs2 = dbLive.executeQuery(sql_string2);
						if (rs2.next()) {
							getMultiExit1 = rs2.getString(1);
						}

						try {
							if (rs2 != null) {
								rs2.close();
							}
						} catch (SQLException e) {
							LOG.error("Error in closing ResultSet rs2", e);
							e.printStackTrace();
						}

						String sql_string3 = "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT "
								+ "WHERE REF_POINT >= " + eventKm1 + " AND OBJ_LOCATION_ID = '" + event1.getEaId()
								+ "' AND OBJ_TYPE = 'REFPT' "
								+ "AND PRIORITY_DIR = 1 AND DIR = 2 ORDER BY REF_POINT ";

						// LOG.trace("yl2222_getMultiExit2= " + sql_string3);

						String getMultiExit2 = "";
						float getMultiExit2km = 0;

						rs3 = dbLive.executeQuery(sql_string3);
						if (rs3.next()) {
							getMultiExit2 = rs3.getString(1);
							getMultiExit2km = rs3.getFloat(2);
						}

						try {
							if (rs3 != null) {
								rs3.close();
							}
						} catch (SQLException e) {
							LOG.error("Error in closing ResultSet rs3", e);
							e.printStackTrace();
						}

						this.setMultiExit1(getMultiExit1);
						this.setMultiExit2(getMultiExit2);
						this.setMultiExit2km(getMultiExit2km);

					}
				} else { // eventKm1 < eventKm2 && dir==2

					String sql_string1 = "SELECT PRIORITY_DIR FROM EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
							+ event2.getEaId() + "' AND REF_POINT >= " + eventKm2
							+ " AND DIR = 2 AND OBJ_TYPE = 'REFPT' ORDER BY REF_POINT, PRIORITY_DIR DESC";

					LOG.trace("yl0000000_refRoadDir_sql_string1= " + sql_string1);

					int getDirValue = -1;

					rs1 = dbLive.executeQuery(sql_string1);
					if (rs1.next()) {
						getDirValue = rs1.getInt(1);
					}

					try {
						if (rs1 != null) {
							rs1.close();
						}
					} catch (SQLException e) {
						LOG.error("Error in closing ResultSet rs1", e);
						e.printStackTrace();
					}

					if (getDirValue == 0 || getDirValue == 2) { // left hand side reference roads

						this.setRefRoadDirMultipleIr("LEFT");
						// LOG.trace("multipleIR_LEFT");

						String sql_string2 = "SELECT OBJ_SHORT_NAME, REF_POINT FROM EAC_OBJECT_LAYOUT " + "WHERE REF_POINT >= "
								+ eventKm2 + " AND OBJ_LOCATION_ID = '" + event2.getEaId()
								+ "' AND OBJ_TYPE = 'REFPT' AND" + " PRIORITY_DIR = 2 AND DIR = 2 ORDER BY REF_POINT ";

						LOG.trace("yl2222_getMultiExit1= " + sql_string2);

						String getMultiExit1 = "";
						float getMultiExit1km = 0;
						rs2 = dbLive.executeQuery(sql_string2);
						if (rs2.next()) {
							getMultiExit1 = rs2.getString(1);
							getMultiExit1km = rs2.getFloat(2);
						}

						try {
							if (rs2 != null) {
								rs2.close();
							}
						} catch (SQLException e) {
							LOG.error("Error in closing ResultSet rs2", e);
							e.printStackTrace();
						}

						String sql_string3 = "SELECT OBJ_SHORT_NAME FROM EAC_OBJECT_LAYOUT " + "WHERE REF_POINT <= "
								+ eventKm1 + " AND OBJ_LOCATION_ID = '" + event1.getEaId()
								+ "' AND OBJ_TYPE = 'REFPT' "
								+ "AND PRIORITY_DIR = 2 AND DIR = 2 ORDER BY REF_POINT DESC";

						// LOG.trace("yl2222_getMultiExit2= " + sql_string3);

						String getMultiExit2 = "";

						rs3 = dbLive.executeQuery(sql_string3);
						if (rs3.next()) {
							getMultiExit2 = rs3.getString(1);
						}

						try {
							if (rs3 != null) {
								rs3.close();
							}
						} catch (SQLException e) {
							LOG.error("Error in closing ResultSet rs3", e);
							e.printStackTrace();
						}

						this.setMultiExit1(getMultiExit2); // LD1
						this.setMultiExit2(getMultiExit1); // LU2
						this.setMultiExit2km(getMultiExit1km); // LU2

					} else if (getDirValue == 1) { // right hand side reference dir==2 && event1km < event2km
						// getMultiExit1 is for paragraph1
						this.setRefRoadDirMultipleIr("RIGHT");

						String sql_string2 = "SELECT OBJ_SHORT_NAME FROM EAC_OBJECT_LAYOUT " + "WHERE REF_POINT <= "
								+ eventKm1 + " AND OBJ_LOCATION_ID = '" + event1.getEaId()
								+ "' AND OBJ_TYPE = 'REFPT' AND" + " PRIORITY_DIR = 1 AND DIR = 2 ORDER BY REF_POINT desc";

						// LOG.trace("yl2222_getMultiExit1= " + sql_string2);

						String getMultiExit1 = "";
						rs2 = dbLive.executeQuery(sql_string2);
						if (rs2.next()) {
							getMultiExit1 = rs2.getString(1);
						}

						try {
							if (rs2 != null) {
								rs2.close();
							}
						} catch (SQLException e) {
							LOG.error("Error in closing ResultSet rs2", e);
							e.printStackTrace();
						}
						//getMultiExit2 is for paragrah2
						String sql_string3 = "SELECT OBJ_SHORT_NAME,REF_POINT FROM EAC_OBJECT_LAYOUT "
								+ "WHERE REF_POINT >= " + eventKm2 + " AND OBJ_LOCATION_ID = '" + event2.getEaId()
								+ "' AND OBJ_TYPE = 'REFPT' "
								+ "AND PRIORITY_DIR = 1 AND DIR = 2 ORDER BY REF_POINT";

						// LOG.trace("yl2222_getMultiExit2= " + sql_string3);

						String getMultiExit2 = "";
						float getMultiExit2km = 0;

						rs3 = dbLive.executeQuery(sql_string3);
						if (rs3.next()) {
							getMultiExit2 = rs3.getString(1);
							getMultiExit2km = rs3.getFloat(2);
						}

						try {
							if (rs3 != null) {
								rs3.close();
							}
						} catch (SQLException e) {
							LOG.error("Error in closing ResultSet rs3", e);
							e.printStackTrace();
						}

						this.setMultiExit1(getMultiExit1); // LD1
						this.setMultiExit2(getMultiExit2); // LU2
						this.setMultiExit2km(getMultiExit2km); // LU2
					}
				}
				try {
					if (rs1 != null) {
						rs1.close();
					}
					if (rs2 != null) {
						rs2.close();
					}
					if (rs3 != null) {
						rs3.close();
					}
					dbLive.dbClose();
				} catch (SQLException e) {
					LOG.error("Error in initEventMsgCodesFromDatabase(). " + e.getMessage(), e);
				}
			}
		}

		// LOG.trace("getMultiExit1= " + this.getMultiExit1());
		// LOG.trace("getMultiExit2= " + this.getMultiExit2());

		// end of YL adding

		setEaMassiveJamLength(TEMPpty.eaMassJamLength);
		setMassiveJamLength(TEMPpty.massJamLength);
		// event 1 is event no 1
		// event 2 is event no 2

		// LOG.trace("config_event1.getMultiEventType()= " + event1.getMultiEventType());
		// LOG.trace("config_event2.getMultiEventType()= " + event2.getMultiEventType());

		if (event1.getMultiEventType() == 1) { // eventNo == 1
			if (eventLocType1 == 3) {
				setEaExitABD(event1, 1);
			} else {
				setExitAtAftUptoInfo(event1, TEMPpty.atExitDnRange, TEMPpty.atExitUpRange);
			}
			if (eventLocType2 == 3) {
				setEaExitABD(event2, 2);
			} else {
				setExitAtAftUptoInfo2(event2, TEMPpty.atExitDnRange, TEMPpty.atExitUpRange);
			}
		} else { // eventNo == 2
			// event 1 is event no 2
			// event 2 is event no 1
			if (eventLocType2 == 3) {
				setEaExitABD(event2, 1);
			} else {
				setExitAtAftUptoInfo(event2, TEMPpty.atExitDnRange, TEMPpty.atExitUpRange);
			}
			if (eventLocType1 == 3) {
				setEaExitABD(event1, 2);
			} else {
				setExitAtAftUptoInfo2(event1, TEMPpty.atExitDnRange, TEMPpty.atExitUpRange);
			}
		}
	}

	public void setTIDCntForEwayIR(final TEMEventDetail event) {
		if (Math.abs(event.getQLength()) <= TEMPpty.massJamLength) {
			setCount(TEMPpty.tidCntNormalRule, TEMPpty.exitCntNormalRule, TEMPpty.adjTidCntNormalRule,
					TEMPpty.adjExitCntNormalRule);
		} else if (event.getType() == EventType.HEAVY_TRAFFIC) {
			setCount(TEMPpty.tidCntNormalRule, TEMPpty.exitCntNormalRule, TEMPpty.adjTidCntNormalRule,
					TEMPpty.adjExitCntNormalRule);
		} else {
			setCount(TEMPpty.tidCntMassJamRule, TEMPpty.exitCntMassJamRule, TEMPpty.adjTidCntNormalRule,
					TEMPpty.adjExitCntNormalRule);
		}

		if ((isTotalClosure(event) == 1) && (event.getLocCode() == LocationCode.EWAY_MAIN_CARRIAGEWAY)) {
			setCount(TEMPpty.tidCntTotClosureRule, TEMPpty.exitCntTotClosureRule, TEMPpty.adjTidCntNormalRule,
					TEMPpty.adjExitCntNormalRule);
		}
	}

	public final void setupForTwoIROnSameEway(final TEMEventDetail event1, final TEMEventDetail event2) {

		ewayInitialize();
		setExitABCD(event1, event2, TEMPpty.atExitDnRange, TEMPpty.atExitUpRange);
		setMassiveJamLength(TEMPpty.massJamLength);
		setAlertZoneLength(TEMPpty.alertZoneLengthMainCarriage);
		setAlertZoneLengthExit(TEMPpty.alertZoneLengthExit);
		this.setEndPointOfAlertZone(event1, event2);
		setAffectedTSDRange(TEMPpty.affectedTsdRange);
		setLUSRedZoneLength(TEMPpty.lusRedZoneLength);
		setLUSWarningZoneLength(TEMPpty.lusWarnZoneLength);
		setLUSRangeWhenShoulder(TEMPpty.lusRangeForShoulderEvt);

		if (Math.abs(Math.max(event1.getQLength(), event2.getQLength())) <= TEMPpty.massJamLength) {
			setCount(TEMPpty.tidCntNormalRule, TEMPpty.exitCntNormalRule, TEMPpty.adjTidCntNormalRule,
					TEMPpty.adjExitCntNormalRule);
		} else {
			setCount(TEMPpty.tidCntMassJamRule, TEMPpty.exitCntMassJamRule, TEMPpty.adjTidCntNormalRule,
					TEMPpty.adjExitCntNormalRule);
		}

		if ((Math.abs(event1.getDnPointKm() - event2.getDnPointKm()) > TEMPpty.distTwoIrTotClosure)
				|| (isTotalClosureOnMainCarrageway(getMergedIRLaneBlockageInfo(event1, event2)) != 1)) {
			return;
		}

		setCount(TEMPpty.tidCntTotClosureRule, TEMPpty.exitCntTotClosureRule, TEMPpty.adjTidCntNormalRule,
				TEMPpty.adjExitCntNormalRule);
	}

	public final void setDnStreamIR(final TEMEventDetail dnStreamIR) {
		this.dnStreamIR = dnStreamIR;
	}

	public final TEMEventDetail getDnStreamIR() {
		return this.dnStreamIR;
	}

	public final void addCountForTMDPairing() {
		// Used in P5_SpecialHandling_1001_2000.R1450_pairTMD.R1450_TMD30_25
		// Used in P5_SpecialHandling_1001_2000.R1450_pairTMD.R1450_TMD15_10
		// Used in P5_SpecialHandling_1001_2000.R1450_pairTMD.R1450_TMD30_25_adjTMD
		// Used in P5_SpecialHandling_1001_2000.R1450_pairTMD.R1450_TMD55_50
		this.countForTMDPairing = this.countForTMDPairing + 1;
	}

	public int getCountForTMDPairing() {
		return this.countForTMDPairing;
	}

	public final float getFlagOfIRnearExitToAdjEway() {
		// Used in P3_Expressway_24001_30000.ExitMessages.R29840_PreliminaryCheck
		// Used in P3_Expressway_24001_30000.R24450_setTIDMsg_1A_Other_50m_Range
		// Used in P3_Expressway_24001_30000.R24450_setTIDMsg_1A_onlySH_50m_Range

		return this.flagOfIRnearExitToAdjEway;
	}

	public final void setFlagOfIRnearExitToAdjEway(final float flatOfIR) {
		// Used in
		// P3_Expressway_24001_30000.ExitMessages.R29840_PreliminaryCheck
		// Used in
		// P3_Expressway_24001_30000.R24450_setTIDMsg_1A_Other_50m_Range
		// Used in
		// P3_Expressway_24001_30000.R24450_setTIDMsg_1A_onlySH_50m_Range
		this.flagOfIRnearExitToAdjEway = flatOfIR;

	}

	public final int getFlagOfFirstTIDBefA() {
		return this.flagOfFirstTIDBefA;
	}

	public final void setFlagOfFirstTIDBefA(final int flag) {
		this.flagOfFirstTIDBefA = flag;
	}

	public final void setExitARef(final float exitAR) {
		// used in
		// P3_Expressway_24001_30000.ExitMessages.ECP.R29835_setBefUpToExit_ECP_AYE__CF__F3_
		this.exitARef = exitAR;
	}

	public void setExitA2(String exitA2) {
		this.exitA2 = exitA2;
	}

	public final void setExitA2_Capitalize() {
		this.exitA2 = capitalizeEEExitName(this.exitA2);
	}

	public String getExitA2() {
		return exitA2;
	}

	public void setExitB2(String exitB2) {
		this.exitB2 = exitB2;
	}

	public final void setExitB2_Capitalize() {
		this.exitB2 = capitalizeEEExitName(this.exitB2);
	}

	public String getExitB2() {
		return exitB2;
	}

	public final String getExitBObj() {
		return this.exitBObj;
	}

	public final String getExitB2Obj() {
		return this.exitB2Obj;
	}

	public void setExitD2(String exitD2) {
		this.exitD2 = exitD2;
	}

	public final void setExitD2_Capitalize() {
		this.exitD2 = capitalizeEEExitName(this.exitD2);
	}

	public String getExitD2() {
		return exitD2;
	}

	public void setExitARef2(float exitARef2) {
		this.exitARef2 = exitARef2;
	}

	public float getExitARef2() {
		return exitARef2;
	}

	public void setExitBRef2(float exitBRef2) {
		this.exitBRef2 = exitBRef2;
	}

	public float getExitBRef2() {
		return exitBRef2;
	}

	public void setExitDRef2(float exitDRef2) {
		this.exitDRef2 = exitDRef2;
	}

	public float getExitDRef2() {
		return exitDRef2;
	}

	public String getMaxExitD() {
		// Use ExitA as the reference point to get the furthest ExitD
		if (Math.abs(this.getExitDRef() - this.getExitARef()) >= Math.abs(this.getExitDRef2() - this.getExitARef())) {
			return this.getExitD();
		} else {
			return this.getExitD2();
		}
	}

	public void setLastExitReferenceKm(final float lastExitReferenceKm) {
		this.lastExitReferenceKm = lastExitReferenceKm;
	}

	public float getLastExitReferenceKm() {
		return this.lastExitReferenceKm;
	}

	public float getKPEAERDistance() {
		return TEMPpty.kpeAerDistance;
	}

	/**
	 * WangDa added for MCE version
	 * 
	 * @author Wangda
	 * @return
	 */
	public float getMCEAERDistance() {
		return TEMPpty.mceAerDistance;
	}

	public void setEvent1ATorAFTInfoArray(String newEvt1ATorAFTInfoArray[]) {
		this.event1ATorAFTInfoArray = newEvt1ATorAFTInfoArray;
	}

	public String[] getEvent1ATorAFTInfoArray() {
		return this.event1ATorAFTInfoArray;
	}

	public void setEvent2ATorAFTInfoArray(String newEvt2ATorAFTInfoArray[]) {
		this.event2ATorAFTInfoArray = newEvt2ATorAFTInfoArray;
	}

	public String[] getEvent2ATorAFTInfoArray() {
		return this.event2ATorAFTInfoArray;
	}

	public void setFlagOfAffectingKPE(int affected) {
		this.flagOfAffectingKPE = affected;
	}

	public int getFlagOfAffectingKPE() {
		return this.flagOfAffectingKPE;
	}

	private void setEac(TEMEventDetail event) {
		LOG.debug("Entering setEac.");
		LOG.debug("IR[" + event.getIrId() + "], LocType[" + event.getLocType() + "], LocDetail[" + event.getLocDetail()
				+ "], RoadName[" + event.getRoadName() + "], LocCode[" + event.getLocCode() + "], DnPointKm["
				+ event.getDnPointKm() + "], multiEventType[" + event.getMultiEventType() + "]");

		int dir = 0;

		try {
			// only set eac on EAC IR
			if (event.getLocType() == LocationType.EMAS_ARTERIAL) {
				if (!this.dbSource.isConnected()) {
					this.dbSource.connect();
				}

				// YL123
				// LOG.trace("yl3333_event.getLocDetail()= " + event.getLocDetail());
				// LOG.trace("yl3333_event.getRoadName()= " + event.getRoadName());
				
				// Added by Zhe Rui. Fix Clementi Road Bug
				if ("eaexi_btwclementi".equals(event.getLocDetail())) {
					event.setEaId("50");
				}

				if ("cn_balestier (52)".equals(event.getLocDetail())
						&& "LAVENDER STREET".equalsIgnoreCase(event.getRoadName())) {
					event.setRoadName("BALESTIER ROAD");
					// LOG.trace("yl2222_getrOADNAME= " + event.getRoadName());
				}

				if ("cn_boundary (52)".equals(event.getLocDetail())
						&& "UPPER PAYA LEBAR ROAD".equalsIgnoreCase(event.getRoadName())) {
					event.setRoadName("BOUNDARY ROAD");
					// LOG.trace("yl2222_getrOADNAME= " + event.getRoadName());
				}

				// if event on main carriageway or slip road (slip road info == main carriageway info)
				if (event.getLocCode() == LocationCode.EA_MAIN_CORRIDOR
						|| event.getLocCode() == LocationCode.EA_SLIP_RD_ENT_TO_EAC
						|| event.getLocCode() == LocationCode.EA_SLIP_RD_EXIT_FR_EAC) {
					dir = event.getDir();

					// YL
					// LOG.trace("yl2222_getDir= " + dir);

					if ("eaent_sustampinesrd".equals(event.getLocDetail())) {
						event.setRoadName("UPPER SERANGOON ROAD");
						// LOG.trace("yl2222_getrOADNAME= " +event.getRoadName());
					}

					if ("eaent_tutyckrd".equals(event.getLocDetail())) {
						event.setRoadName("UPPER THOMSON ROAD");
						// LOG.trace("yl2222_getrOADNAME= " + event.getRoadName());
					}

				}

				if (event.getLocCode() == LocationCode.EA_CONNECTING_ROAD
						|| event.getLocCode() == LocationCode.EA_LEADING_ROAD) {
					dir = 1;
				}

				// LOG.trace("yl2222_event.getRoadName()= " + event.getRoadName());
				// LOG.trace("yl2222_event.getLocCode()= " + event.getLocCode());
				// LOG.trace("yl2222_dir= " + dir);

				LOG.debug("setEac::EaRoadConfig.getRoadConfig() dir=" + dir);
				EaRoadConfig eaRdConf = EaRoadConfig.getRoadConfig(this.dbSource, new EaRoadConfigSelection(), true,
						dir, event);
				// YL added event.getDnPointKm() for Bukit Timah Road/ Dunearn Road F/O multiple results

				// LOG.trace("yl2222_eaRdConf= " + eaRdConf);
				/**
				 * WangDa modified to fix Lornie Road bug
				 */
				if ("Lornie Road".equalsIgnoreCase(event.getRoadName())) {
					if ("eac_53".equalsIgnoreCase(event.getLocDetail())) {
						event.setEaId("53");
					} else {
						event.setEaId("51");
					}
				} else {
					// fix 1241125 WO issue. 
					if(eaRdConf != null)
						event.setEaId(eaRdConf.getEacId());
				}

				// LOG.trace("yl2222_eaRdConf.getEacId()= " + eaRdConf.getEacId());
				
				// // fix 1241125 WO issue. 
				if(eaRdConf != null)
					event.setShortRoadName(eaRdConf.getRoadShortName());
				// LOG.trace("yl2222_getRoadShortName()= " + eaRdConf.getRoadShortName());
			}

		} catch (SQLException exc) {
			LOG.error("SQLException caught on setEac=" + exc);
		}

	}

	// this method returns the priority direction of the given road name (long form)
	// the priority direction gives the direction of main carriageway for which the road given in parameter is on its
	// left hand side
	public int getPriorityDirection(String roadName) {
		int priorityDir = 0;
		try {
			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}

			priorityDir = EaObject.getPriorityDirection(this.dbSource, new EaObjectSelection(), true, roadName);
		} catch (SQLException e) {
			LOG.error("Unabled to get the priority direction of  " + roadName);
		}

		return priorityDir;
	}

	/**
	 * @param eqtType
	 * @param event
	 * @param incidentMsg
	 * @param jamMsg
	 * @param actionMsg
	 * @param advisoryMsg
	 * @return
	 */
	public String[] messageParagraphing(String eqtType, String incidentMsg, String jamMsg, String actionMsg,
			String advisoryMsg) {

		int totalLineMax = 0;
		int charMaxWithPic = 0;
		int charMax = 0;
		int lineMaxWithPic = 0;

		/**
		 * WangDa added to remove direction for EAC single approach
		 */
		incidentMsg = removeNullDirection(incidentMsg);

		// set up the maximum number of lines available for each type of msg
		// according to the type of eqt
		if (eqtType.equals("CVMS")) {
			// total line max on the eqt
			totalLineMax = TEMPpty.eaCvmsLineMax;
			charMax = TEMPpty.eaCvmsCharMax;
			charMaxWithPic = TEMPpty.eaCvmsCharMaxWithPic;
			lineMaxWithPic = TEMPpty.eaCvmsLineMaxWithPic;

		} else if (eqtType.equals("RVMS")) {
			// total line max on the eqt
			totalLineMax = TEMPpty.eaRvmsLineMax;
			charMax = TEMPpty.eaRvmsCharMax;
			charMaxWithPic = TEMPpty.eaRvmsCharMaxWithPic;
			lineMaxWithPic = TEMPpty.eaRvmsLineMaxWithPic;

		} else {
			LOG.warn(eqtType + ": Unknown equipment type for message paragraphing");
		}

		String blankColorLine = getColorString("", "0");

		// =================================== //
		// ==== Paragraphing the messages ==== //
		// =================================== //

		String incMsgAr[] = null;
		String jamMsgAr[] = null;
		String actionMsgAr[] = null;
		String advMsgA[] = null;

		if (incidentMsg.length() > 0) {
			incMsgAr = formatMessage(incidentMsg, totalLineMax, lineMaxWithPic, charMax, charMaxWithPic);
		}

		if (jamMsg.length() > 0) {
			jamMsgAr = formatMessage(jamMsg, totalLineMax, 0, charMax, charMax);

		}

		if (actionMsg.length() > 0) {
			actionMsgAr = formatMessage(actionMsg, totalLineMax, 0, charMax, charMax);
		}

		if (advisoryMsg.length() > 0) {
			advMsgA = formatMessage(advisoryMsg, totalLineMax, 0, charMax, charMax);
		}

		// ================================================================== //
		// ==== Format the display of the message according to priority ===== //
		// ==== convert the message into a cmd line (String) ================ //
		// ================================================================== //

		int incSize = 0;
		int jamSize = 0;
		int actSize = 0;
		int advSize = 0;

		if (incMsgAr != null) {
			incSize = getArrayLength(incMsgAr);
		}

		if (jamMsgAr != null) {
			jamSize = getArrayLength(jamMsgAr);
		}

		if (actionMsgAr != null) {
			actSize = getArrayLength(actionMsgAr);
		}

		if (advMsgA != null) {
			advSize = getArrayLength(advMsgA);
		}

		String formattedIncMsg = "";
		String formattedJamMsg = "";
		String formattedActionMsg = "";
		String formattedAdviMsg = "";

		int incMsgLines = incMsgAr.length;
		for (int i = 0; i < incMsgLines; i++) {
			if (incMsgAr[i] != null && incMsgAr[i].length() > 0) {
				formattedIncMsg = formattedIncMsg + EA_LINE_DELIMITER + incMsgAr[i];
			}
		}

		if (formattedIncMsg.length() > 0) {
			formattedIncMsg = formattedIncMsg.substring(1);
		}

		if (jamSize > 0) {
			int jamMsgLines = jamMsgAr.length;

			// YL
			// LOG.trace("jamMsgLines= " + jamMsgLines);

			for (int i = 0; i < jamMsgLines; i++) {
				if (jamMsgAr[i] != null && jamMsgAr[i].length() > 0) {
					formattedJamMsg = formattedJamMsg + EA_LINE_DELIMITER + jamMsgAr[i];

					// YL
					// LOG.trace("formattedJamMsg= " + formattedJamMsg);
				}
			}
		}

		if (formattedJamMsg.length() > 0) {
			formattedJamMsg = formattedJamMsg.substring(1);
		}

		if (actSize > 0) {
			int actMsgLines = actionMsgAr.length;
			for (int i = 0; i < actMsgLines; i++) {
				if (actionMsgAr[i] != null && actionMsgAr[i].length() > 0) {
					formattedActionMsg = formattedActionMsg + EA_LINE_DELIMITER + actionMsgAr[i];
				}
			}
		}

		if (formattedActionMsg.length() > 0) {
			formattedActionMsg = formattedActionMsg.substring(1);
		}

		if (advSize > 0) {
			int advMsgLines = advMsgA.length;
			for (int i = 0; i < advMsgLines; i++) {
				if (advMsgA[i] != null && advMsgA[i].length() > 0) {
					formattedAdviMsg = formattedAdviMsg + EA_LINE_DELIMITER + advMsgA[i];
				}
			}
		}

		if (formattedAdviMsg.length() > 0) {
			formattedAdviMsg = formattedAdviMsg.substring(1);
		}

		String msg = formattedIncMsg;

		colorString = getColorString(msg, TEMPpty.eaIncMsgColor);

		if (formattedJamMsg.length() > 0) {
			msg = msg + EA_LINE_DELIMITER + formattedJamMsg;
			colorString = colorString + EA_LINE_DELIMITER + getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor);
		}

		int spareLine = totalLineMax - incSize - jamSize;

		// displaying message according to priority
		if (spareLine < 0) {
			// incident + jam message exceed total number of lines available
			// ==> only display jam message
			spareLine = totalLineMax - jamSize;
			formattedIncMsg = "";
			// msg = completeMsg(formattedJamMsg, "", totalLineMax - jamSize);

			if (TEMPpty.eaDisplayPriority2.equals("ACTION")) {
				// if not enough space available for action msg, display inc+jam
				// msg
				if (actSize > 0) {
					if (actSize == spareLine) {
						msg = formattedJamMsg + EA_LINE_DELIMITER + formattedActionMsg;
						colorString = getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor) + EA_LINE_DELIMITER
								+ getColorString(formattedActionMsg, TEMPpty.eaActionAdvMsgColor);
					} else {
						msg = formattedJamMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + formattedActionMsg;
						colorString = getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor) + EA_LINE_DELIMITER
								+ blankColorLine + EA_LINE_DELIMITER
								+ getColorString(formattedActionMsg, TEMPpty.eaActionAdvMsgColor);
					}

				} else {
					// check priority 3
					if (TEMPpty.eaDisplayPriority3.equals("ADVISORY")) {
						if (advSize > 0) {
							if (advSize == spareLine) {
								msg = formattedJamMsg + EA_LINE_DELIMITER + formattedAdviMsg;
								colorString = getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor)
										+ EA_LINE_DELIMITER
										+ getColorString(formattedAdviMsg, TEMPpty.eaActionAdvMsgColor);
							} else {
								msg = formattedJamMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + formattedAdviMsg;
								colorString = getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor)
										+ EA_LINE_DELIMITER + blankColorLine + EA_LINE_DELIMITER
										+ getColorString(formattedAdviMsg, TEMPpty.eaActionAdvMsgColor);
							}

						} else {
							msg = completeMsg(formattedJamMsg, "", totalLineMax - jamSize, charMax);

						}
					} else {
						// PRIORITY 3 is BLANK LINE
						// do nothing: no incident message

						// and PRIORITY 4 is ADVISORY
						if (advSize > 0) {
							if (advSize == spareLine) {
								msg = formattedJamMsg + EA_LINE_DELIMITER + formattedAdviMsg;
								colorString = getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor)
										+ EA_LINE_DELIMITER
										+ getColorString(formattedAdviMsg, TEMPpty.eaActionAdvMsgColor);
							} else {
								msg = formattedJamMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + formattedAdviMsg;
								colorString = getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor)
										+ EA_LINE_DELIMITER + blankColorLine + EA_LINE_DELIMITER
										+ getColorString(formattedAdviMsg, TEMPpty.eaActionAdvMsgColor);
							}

						} else {
							msg = completeMsg(formattedJamMsg, "", totalLineMax - jamSize, charMax);
							colorString = getColorString(msg, TEMPpty.eaJamMsgColor);

						}

					}// end check priority 3

				}
			} // End of Priority 2 = ACTION

			else if (TEMPpty.eaDisplayPriority2.equals("ADVISORY")) {
				// if not enough space available for action msg, display inc+jam
				// msg
				if (advSize > 0) {
					if (advSize == spareLine) {
						msg = formattedJamMsg + EA_LINE_DELIMITER + formattedAdviMsg;
						colorString = getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor) + EA_LINE_DELIMITER
								+ getColorString(formattedAdviMsg, TEMPpty.eaActionAdvMsgColor);

					} else {
						msg = formattedJamMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + formattedAdviMsg;
						colorString = getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor) + EA_LINE_DELIMITER
								+ blankColorLine + EA_LINE_DELIMITER
								+ getColorString(formattedAdviMsg, TEMPpty.eaActionAdvMsgColor);

					}
				} else {
					// check priority 3
					if (TEMPpty.eaDisplayPriority3.equals("ACTION")) {
						if (actSize > 0) {
							if (actSize == spareLine) {
								msg = formattedJamMsg + EA_LINE_DELIMITER + formattedActionMsg;
								colorString = getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor)
										+ EA_LINE_DELIMITER
										+ getColorString(formattedActionMsg, TEMPpty.eaActionAdvMsgColor);

							} else {
								msg = formattedJamMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + formattedActionMsg;
								colorString = getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor)
										+ EA_LINE_DELIMITER + blankColorLine + EA_LINE_DELIMITER
										+ getColorString(formattedActionMsg, TEMPpty.eaActionAdvMsgColor);

							}

						} else {
							msg = completeMsg(formattedJamMsg, "", totalLineMax - jamSize, charMax);
							colorString = getColorString(msg, TEMPpty.eaJamMsgColor);

						}

					} else {
						// PRIORITY 3 is BLANK LINE
						// do nothing: no incident message

						// and PRIORITY 4 is ACTION

						if (actSize > 0) {
							if (actSize == spareLine) {
								msg = formattedJamMsg + EA_LINE_DELIMITER + formattedActionMsg;
								colorString = getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor)
										+ EA_LINE_DELIMITER
										+ getColorString(formattedActionMsg, TEMPpty.eaActionAdvMsgColor);
							} else {
								msg = formattedJamMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + formattedActionMsg;
								colorString = getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor)
										+ EA_LINE_DELIMITER + blankColorLine + EA_LINE_DELIMITER
										+ getColorString(formattedActionMsg, TEMPpty.eaActionAdvMsgColor);
							}

						} else {
							// no advisory message, so just complete the msg
							msg = completeMsg(formattedJamMsg, "", totalLineMax - jamSize, charMax);
							colorString = getColorString(msg, TEMPpty.eaJamMsgColor);
						}

					}// end check priority 3

				}
			} // end priority 2 = ADVISORY

			else if (TEMPpty.eaDisplayPriority2.equals("BLANK_LINE")) {

				// check priority 3
				if (TEMPpty.eaDisplayPriority3.equals("ACTION")) {

					if (actSize > 0) {
						if (actSize == spareLine) {
							msg = formattedJamMsg + EA_LINE_DELIMITER + formattedActionMsg;
							colorString = getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor) + EA_LINE_DELIMITER
									+ getColorString(formattedActionMsg, TEMPpty.eaActionAdvMsgColor);

						} else {
							msg = formattedJamMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + formattedActionMsg;
							colorString = getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor) + EA_LINE_DELIMITER
									+ blankColorLine + EA_LINE_DELIMITER
									+ getColorString(formattedActionMsg, TEMPpty.eaActionAdvMsgColor);

						}
					} else {
						// priority 4 is ADVISORY
						if (advSize > 0) {
							if (advSize == spareLine) {
								msg = formattedJamMsg + EA_LINE_DELIMITER + formattedAdviMsg;
								colorString = getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor)
										+ EA_LINE_DELIMITER
										+ getColorString(formattedAdviMsg, TEMPpty.eaActionAdvMsgColor);

							} else {
								msg = formattedJamMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + formattedAdviMsg;
								colorString = getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor)
										+ EA_LINE_DELIMITER + blankColorLine + EA_LINE_DELIMITER
										+ getColorString(formattedAdviMsg, TEMPpty.eaActionAdvMsgColor);

							}
						} else {
							// no advisory message, so just complete the msg
							msg = completeMsg(formattedJamMsg, "", totalLineMax - jamSize, charMax);
							colorString = getColorString(msg, TEMPpty.eaJamMsgColor);
						}
					}

				} else {
					// PRIORITY 3 is ADVISORY
					if (advSize > 0) {
						if (advSize == spareLine) {
							msg = formattedJamMsg + EA_LINE_DELIMITER + formattedAdviMsg;
							colorString = getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor) + EA_LINE_DELIMITER
									+ getColorString(formattedAdviMsg, TEMPpty.eaActionAdvMsgColor);

						} else {
							msg = formattedJamMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + formattedAdviMsg;
							colorString = getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor) + EA_LINE_DELIMITER
									+ blankColorLine + EA_LINE_DELIMITER
									+ getColorString(formattedAdviMsg, TEMPpty.eaActionAdvMsgColor);

						}
					} else {

						// and PRIORITY 4 is ACTION

						if (actSize > 0) {
							if (actSize == spareLine) {
								msg = formattedJamMsg + EA_LINE_DELIMITER + formattedActionMsg;
								colorString = getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor)
										+ EA_LINE_DELIMITER
										+ getColorString(formattedActionMsg, TEMPpty.eaActionAdvMsgColor);

							} else {
								msg = formattedJamMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + formattedActionMsg;
								colorString = getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor)
										+ EA_LINE_DELIMITER + blankColorLine + EA_LINE_DELIMITER
										+ getColorString(formattedActionMsg, TEMPpty.eaActionAdvMsgColor);

							}

						} else {
							// no advisory message, so just complete the msg
							msg = completeMsg(formattedJamMsg, "", totalLineMax - jamSize, charMax);
							colorString = getColorString(msg, TEMPpty.eaJamMsgColor);

						}
					}

				}// end check priority 3
			}

		} else if (spareLine > 0) {
			// Check Priority 2
			if (TEMPpty.eaDisplayPriority2.equals("ACTION")) {
				// if not enough space available for action msg, display inc+jam
				// msg
				if (actSize > 0) {
					msg = setFinalMsg(actSize, spareLine, formattedIncMsg, formattedJamMsg, formattedActionMsg, charMax);
				} else {
					// check priority 3
					if (TEMPpty.eaDisplayPriority3.equals("ADVISORY")) {
						if (advSize > 0) {
							msg = setFinalMsg(advSize, spareLine, formattedIncMsg, formattedJamMsg, formattedAdviMsg,
									charMax);

						} else {
							// priority 4 is BLANK LINE
							if (jamSize == 0) {
								msg = formattedIncMsg + addSpareLine("", spareLine);
								colorString = getColorString(msg, TEMPpty.eaIncMsgColor);
							} else {
								msg = formattedIncMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + formattedJamMsg
										+ addSpareLine("", spareLine - 1);
								colorString = getColorString(formattedIncMsg, TEMPpty.eaIncMsgColor)
										+ EA_LINE_DELIMITER + blankColorLine + EA_LINE_DELIMITER
										+ getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor)
										+ getColorString(addSpareLine("", spareLine - 1), TEMPpty.eaJamMsgColor);
							}

						}

					} else {
						// PRIORITY 3 is BLANK LINE
						int spareTemp = spareLine;
						if (jamSize > 0) {
							msg = formattedIncMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + formattedJamMsg;
							colorString = getColorString(formattedIncMsg, TEMPpty.eaIncMsgColor) + EA_LINE_DELIMITER
									+ blankColorLine + EA_LINE_DELIMITER
									+ getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor);

							spareTemp--;
						}

						// and PRIORITY 4 is ADVISORY
						if (spareTemp > 0 && spareTemp >= advSize) {
							if (advSize > 0) {
								msg = setFinalMsg(advSize, spareLine, formattedIncMsg, formattedJamMsg,
										formattedAdviMsg, charMax);

							} else {
								// no advisory message, so just complete the msg
								msg = completeMsg(formattedIncMsg, formattedJamMsg, spareLine, charMax);
							}
						} else {
							msg = completeMsg(formattedIncMsg, formattedJamMsg, spareLine, charMax);
						}

					}// end check priority 3

				}
			} // End of Priority 2 = ACTION

			else if (TEMPpty.eaDisplayPriority2.equals("ADVISORY")) {
				// if not enough space available for action msg, display inc+jam
				// msg
				if (advSize > 0) {
					msg = setFinalMsg(advSize, spareLine, formattedIncMsg, formattedJamMsg, formattedAdviMsg, charMax);
				} else {
					// check priority 3
					if (TEMPpty.eaDisplayPriority3.equals("ACTION")) {
						if (actSize > 0) {
							msg = setFinalMsg(actSize, spareLine, formattedIncMsg, formattedJamMsg, formattedActionMsg,
									charMax);

						} else {
							// priority 4 is BLANK LINE
							if (jamSize == 0) {
								msg = formattedIncMsg + addSpareLine("", spareLine);
								colorString = getColorString(formattedIncMsg, TEMPpty.eaIncMsgColor)
										+ getColorString(addSpareLine("", spareLine), TEMPpty.eaJamMsgColor);
							} else {
								msg = formattedIncMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + formattedJamMsg
										+ addSpareLine("", spareLine - 1);
								colorString = getColorString(formattedIncMsg, TEMPpty.eaIncMsgColor)
										+ EA_LINE_DELIMITER + blankColorLine + EA_LINE_DELIMITER
										+ getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor)
										+ getColorString(addSpareLine("", spareLine - 1), TEMPpty.eaJamMsgColor);
							}

						}

					} else {
						// PRIORITY 3 is BLANK LINE
						int spareTemp = spareLine;
						if (jamSize > 0) {
							msg = formattedIncMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + formattedJamMsg;
							colorString = getColorString(formattedIncMsg, TEMPpty.eaIncMsgColor) + EA_LINE_DELIMITER
									+ blankColorLine + EA_LINE_DELIMITER
									+ getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor);
							spareTemp--;
						}

						// and PRIORITY 4 is ACTION
						if (spareTemp > 0 && spareTemp >= actSize) {
							if (actSize > 0) {
								msg = setFinalMsg(actSize, spareLine, formattedIncMsg, formattedJamMsg,
										formattedActionMsg, charMax);

							} else {
								// no advisory message, so just complete the msg
								msg = completeMsg(formattedIncMsg, formattedJamMsg, spareLine, charMax);
							}
						} else {
							msg = completeMsg(formattedIncMsg, formattedJamMsg, spareLine, charMax);
						}

					}// end check priority 3

				}
			} // end priority 2 = ADVISORY

			else if (TEMPpty.eaDisplayPriority2.equals("BLANK_LINE")) {

				// CHECK !!!!!!!!!
				if (jamSize > 0) {
					msg = formattedIncMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + formattedJamMsg;
					colorString = getColorString(formattedIncMsg, TEMPpty.eaIncMsgColor) + EA_LINE_DELIMITER
							+ blankColorLine + EA_LINE_DELIMITER
							+ getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor);
					spareLine--;
				}

				// if spare line remaining, check priority 3 and 4
				if (spareLine > 0) {

					// check priority 3
					if (TEMPpty.eaDisplayPriority3.equals("ACTION")) {

						if (actSize > 0) {
							if (actSize > spareLine) {
								// can't fit the msg in the remaining space
								if (jamSize > 0) {
									msg = incidentMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + jamMsg
											+ addSpareLine("", spareLine);
									colorString = getColorString(formattedIncMsg, TEMPpty.eaIncMsgColor)
											+ EA_LINE_DELIMITER + blankColorLine + EA_LINE_DELIMITER
											+ getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor)
											+ getColorString(addSpareLine("", spareLine), TEMPpty.eaJamMsgColor);
								} else {
									msg = completeMsg(msg, "", spareLine, charMax);
								}

							} else if (actSize == spareLine) {
								msg = msg + EA_LINE_DELIMITER + formattedActionMsg;
								colorString = colorString + EA_LINE_DELIMITER
										+ getColorString(formattedActionMsg, TEMPpty.eaActionAdvMsgColor);
								spareLine = 0;
							} else {
								// advSize < spareLine
								msg = msg + EA_LINE_DELIMITER + addSpareLine(formattedActionMsg, spareLine - actSize);
								colorString = colorString
										+ EA_LINE_DELIMITER
										+ getColorString(addSpareLine(formattedActionMsg, spareLine - actSize),
												TEMPpty.eaActionAdvMsgColor);

								spareLine = 0;

							}
						} else {
							// priority 4 is ADVISORY
							if (advSize > 0) {
								if (advSize > spareLine) {
									// can't fit the msg in the remaining space
									if (jamSize > 0) {
										msg = incidentMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + jamMsg
												+ addSpareLine("", spareLine);
										colorString = getColorString(formattedIncMsg, TEMPpty.eaIncMsgColor)
												+ EA_LINE_DELIMITER + blankColorLine + EA_LINE_DELIMITER
												+ getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor)
												+ getColorString(addSpareLine("", spareLine), TEMPpty.eaJamMsgColor);

									} else {
										msg = completeMsg(msg, "", spareLine, charMax);
									}

								} else if (advSize == spareLine) {
									msg = msg + EA_LINE_DELIMITER + formattedAdviMsg;
									colorString = colorString + EA_LINE_DELIMITER
											+ getColorString(formattedAdviMsg, TEMPpty.eaActionAdvMsgColor);

									spareLine = 0;
								} else {
									// advSize < spareLine
									msg = msg + EA_LINE_DELIMITER + addSpareLine(formattedAdviMsg, spareLine - advSize);
									colorString = colorString
											+ EA_LINE_DELIMITER
											+ getColorString(addSpareLine(formattedAdviMsg, spareLine - advSize),
													TEMPpty.eaActionAdvMsgColor);

									spareLine = 0;

								}
							} else {
								// no advisory message, so just complete the msg
								msg = completeMsg(msg, "", spareLine, charMax);
							}
						}

					} else {
						// PRIORITY 3 is ADVISORY
						if (advSize > 0) {
							if (advSize > spareLine) {
								// can't fit the msg in the remaining space
								if (jamSize > 0) {
									msg = incidentMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + jamMsg
											+ addSpareLine("", spareLine);
									colorString = getColorString(formattedIncMsg, TEMPpty.eaIncMsgColor)
											+ EA_LINE_DELIMITER + blankColorLine + EA_LINE_DELIMITER
											+ getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor)
											+ getColorString(addSpareLine("", spareLine), TEMPpty.eaJamMsgColor);

								} else {
									msg = completeMsg(msg, "", spareLine, charMax);
								}

							} else if (advSize == spareLine) {
								msg = msg + EA_LINE_DELIMITER + formattedAdviMsg;
								colorString = colorString + EA_LINE_DELIMITER
										+ getColorString(formattedAdviMsg, TEMPpty.eaActionAdvMsgColor);

								spareLine = 0;
							} else {
								// advSize < spareLine
								msg = msg + EA_LINE_DELIMITER + addSpareLine(formattedAdviMsg, spareLine - advSize);
								colorString = colorString
										+ EA_LINE_DELIMITER
										+ getColorString(addSpareLine(formattedAdviMsg, spareLine - advSize),
												TEMPpty.eaActionAdvMsgColor);

								spareLine = 0;

							}
						} else {

							// and PRIORITY 4 is ACTION

							if (actSize > 0) {
								if (actSize > spareLine) {
									// can't fit the msg in the remaining space
									if (jamSize > 0) {
										msg = incidentMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + jamMsg
												+ addSpareLine("", spareLine);
										colorString = getColorString(formattedIncMsg, TEMPpty.eaIncMsgColor)
												+ EA_LINE_DELIMITER + blankColorLine + EA_LINE_DELIMITER
												+ getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor)
												+ getColorString(addSpareLine("", spareLine), TEMPpty.eaJamMsgColor);

									} else {
										msg = completeMsg(msg, "", spareLine, charMax);
									}

								} else if (actSize == spareLine) {
									msg = msg + EA_LINE_DELIMITER + formattedActionMsg;
									colorString = colorString + EA_LINE_DELIMITER
											+ getColorString(formattedActionMsg, TEMPpty.eaActionAdvMsgColor);

									spareLine = 0;
								} else {
									// advSize < spareLine
									msg = msg + EA_LINE_DELIMITER
											+ addSpareLine(formattedActionMsg, spareLine - actSize);
									colorString = colorString
											+ EA_LINE_DELIMITER
											+ getColorString(addSpareLine(formattedActionMsg, spareLine - actSize),
													TEMPpty.eaActionAdvMsgColor);

									spareLine = 0;

								}

							} else {
								// no advisory message, so just complete the msg
								msg = completeMsg(msg, "", spareLine, charMax);
							}
						}

					}// end check priority 3
				}

			}

		}

		String[] values = { msg, colorString };
		return values;
	}

	// YL added for EA full graphic new template
	public String[] messageParagraphingFullGraphic(String eqtType, String incidentMsg, String jamMsg, String actionMsg,
			String advisoryMsg) {
		int totalLineMax = 0;
		int charMaxWithPic = 0;
		int charMax = 0;
		int lineMaxWithPic = 0;

		/**
		 * WangDa added to remove direction for EAC single approach
		 */
		incidentMsg = removeNullDirection(incidentMsg);

		// set up the maximum number of lines available for each type of msg
		// according to the type of eqt
		if ("CVMS".equalsIgnoreCase(eqtType)) {
			// total line max on the eqt
			totalLineMax = TEMPpty.eaCvmsLineMax;
			charMax = TEMPpty.eaCvmsCharMax;
			charMaxWithPic = TEMPpty.eaCvmsCharMax_FG;
			lineMaxWithPic = TEMPpty.eaCvmsLineMaxWithPic;
		} else if ("RVMS".equalsIgnoreCase(eqtType)) {
			// total line max on the eqt
			totalLineMax = TEMPpty.eaRvmsLineMax;
			charMax = TEMPpty.eaRvmsCharMax;
			charMaxWithPic = TEMPpty.eaRvmsCharMaxFgRef;
			lineMaxWithPic = TEMPpty.eaRvmsLineMax;
		} else {
			LOG.warn(eqtType + ": Unknown equipment type for message paragraphing");
		}

		String blankColorLine = getColorString("", "0");

		String incMsgAr[] = null;
		String jamMsgAr[] = null;
		// String actionMsgAr[] = null;
		// String advMsgA[] = null;
		LOG.info("incident message =" + incidentMsg);
		if (incidentMsg.length() > 0) {
			incMsgAr = formatMessage(incidentMsg, totalLineMax, lineMaxWithPic, charMaxWithPic, charMaxWithPic);
		}

		if (jamMsg.length() > 0) {
			jamMsgAr = formatMessage(jamMsg, totalLineMax, 0, charMax, charMax);
		}

		int incSize = 0;
		int jamSize = 0;
		int actSize = 0;
		int advSize = 0;

		if (incMsgAr != null) {
			incSize = getArrayLength(incMsgAr);
		}

		if (jamMsgAr != null) {
			jamSize = getArrayLength(jamMsgAr);
		}

		// TODO: dead code
		/*
		 * if (actionMsgAr != null) { actSize = getArrayLength(actionMsgAr); }
		 * 
		 * if (advMsgA != null) { advSize = getArrayLength(advMsgA); }
		 */

		String formattedIncMsg = "";
		String formattedJamMsg = "";
		// String formattedActionMsg = "";
		// String formattedAdviMsg = "";
		int incMsgLines = 0;
		if(incMsgAr != null)
			incMsgLines = incMsgAr.length;
		for (int i = 0; i < incMsgLines; i++) {
			if (incMsgAr[i] != null && incMsgAr[i].length() > 0) {
				formattedIncMsg = formattedIncMsg + EA_LINE_DELIMITER + incMsgAr[i];
			}
		}

		if (formattedIncMsg.length() > 0) {
			formattedIncMsg = formattedIncMsg.substring(1);
		}

		if (jamSize > 0) {
			int jamMsgLines = jamMsgAr.length;

			for (int i = 0; i < jamMsgLines; i++) {
				if (jamMsgAr[i] != null && jamMsgAr[i].length() > 0) {
					// formattedJamMsg = formattedJamMsg + EA_LINE_DELIMITER + jamMsgAr[i];
					formattedJamMsg = formattedJamMsg + " " + jamMsgAr[i];
				}
			}
		}
		if (formattedJamMsg.length() > 0) {
			formattedJamMsg = formattedJamMsg.substring(1);
		}

		String msg = formattedIncMsg;

		colorString = getColorString(msg, TEMPpty.eaIncMsgColor);

		if (formattedJamMsg.length() > 0) {
			msg = msg + EA_LINE_DELIMITER + formattedJamMsg;
			colorString = colorString + EA_LINE_DELIMITER + getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor);
		}

		String[] values = { msg, colorString };
		return values;
	}

	public String[] messageParagraphingFullGraphicAG(String eqtType, String incidentMsg, String jamMsg,
			String actionMsg, String advisoryMsg) {

		int totalLineMax = 0;
		int charMaxWithPic = 0;
		int charMax = 0;
		int lineMaxWithPic = 0;

		/**
		 * WangDa added to remove direction for EAC single approach
		 */
		incidentMsg = removeNullDirection(incidentMsg);

		// set up the maximum number of lines available for each type of msg
		// according to the type of eqt
		if ("CVMS".equals(eqtType)) {
			// total line max on the eqt
			totalLineMax = TEMPpty.eaCvmsLineMax;
			charMax = TEMPpty.eaCvmsCharMax;
			charMaxWithPic = TEMPpty.eaCvmsCharMax;
			lineMaxWithPic = TEMPpty.eaCvmsLineMaxWithPic;

		} else if ("RVMS".equals(eqtType)) {
			// total line max on the eqt
			totalLineMax = TEMPpty.eaRvmsLineMax;
			charMax = TEMPpty.eaRvmsCharMax;
			charMaxWithPic = TEMPpty.eaRvmsCharMaxFgRef;
			lineMaxWithPic = TEMPpty.eaRvmsLineMax;
		} else {
			LOG.warn(eqtType + ": Unknown equipment type for message paragraphing");
		}

		String blankColorLine = getColorString("", "0");

		String incMsgAr[] = null;
		String jamMsgAr[] = null;
		String actionMsgAr[] = null;
		String advMsgA[] = null;

		LOG.trace("incidentMsg= " + incidentMsg);
		LOG.trace("incidentMsg.length()= " + incidentMsg.length());

		if (incidentMsg.length() > 0) {
			if (incidentMsg.endsWith("`") && incidentMsg.length() == charMaxWithPic + 1) {
				// WangDa added to fix bug for Wayang Satu F/O
				charMaxWithPic++;
			}

			incMsgAr = formatMessage(incidentMsg, totalLineMax, lineMaxWithPic, charMaxWithPic, charMaxWithPic);
			LOG.trace("incidentMsg= " + incidentMsg);
		}

		if (jamMsg.length() > 0) {
			jamMsgAr = formatMessage(jamMsg, totalLineMax, 0, charMax, charMax);
		}

		int incSize = 0;
		int jamSize = 0;
		int actSize = 0;
		int advSize = 0;

		if (incMsgAr != null) {
			incSize = getArrayLength(incMsgAr);
			LOG.trace("incSize= " + incSize);
		}

		if (jamMsgAr != null) {
			jamSize = getArrayLength(jamMsgAr);
		}

		if (actionMsgAr != null) {
			actSize = getArrayLength(actionMsgAr);
		}

		if (advMsgA != null) {
			advSize = getArrayLength(advMsgA);
		}

		String formattedIncMsg = "";
		String formattedJamMsg = "";
		String formattedActionMsg = "";
		String formattedAdviMsg = "";
		
		// Tian He:
		// 		Bug: incMsgAr can be null and it cause a bug when the incMsg is null...
		// 		Solution: if incMsgAr is null, set it to zero...
		int incMsgLines = incMsgAr==null? 0: incMsgAr.length;
			for (int i = 0; i < incMsgLines; i++) {
				if (incMsgAr[i] != null && incMsgAr[i].length() > 0) {
				formattedIncMsg = formattedIncMsg + EA_LINE_DELIMITER
						+ incMsgAr[i];
				}
			}
		if (formattedIncMsg.length() > 0) {
			formattedIncMsg = formattedIncMsg.substring(1);
		}

		if (jamSize > 0) {
			int jamMsgLines = jamMsgAr.length;

			for (int i = 0; i < jamMsgLines; i++) {
				if (jamMsgAr[i] != null && jamMsgAr[i].length() > 0) {
					// formattedJamMsg = formattedJamMsg + EA_LINE_DELIMITER +
					// jamMsgAr[i];
					formattedJamMsg = formattedJamMsg + " " + jamMsgAr[i];
				}
			}
		}
		if (formattedJamMsg.length() > 0) {
			formattedJamMsg = formattedJamMsg.substring(1);
		}

		String msg = formattedIncMsg;

		colorString = getColorString(msg, TEMPpty.eaIncMsgColor);

		if (formattedJamMsg.length() > 0) {
			msg = msg + EA_LINE_DELIMITER + formattedJamMsg;
			colorString = colorString + EA_LINE_DELIMITER + getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor);
		}

		String[] values = { msg, colorString };
		return values;
	}

	public String[] messageParagraphingFullGraphicAGLeftPad(String eqtType, String incidentMsg, String jamMsg,
			String actionMsg, String advisoryMsg, int lineFullLength) {

		int totalLineMax = 0;
		int charMaxWithPic = 0;
		int charMax = 0;
		int lineMaxWithPic = 0;

		// set up the maximum number of lines available for each type of msg
		// according to the type of eqt
		/**
		 * WangDa added to remove direction for EAC single approach
		 */
		incidentMsg = removeNullDirection(incidentMsg);

		if ("CVMS".equals(eqtType)) {
			// total line max on the eqt
			totalLineMax = TEMPpty.eaCvmsLineMax;
			charMax = TEMPpty.eaCvmsCharMax;
			charMaxWithPic = TEMPpty.eaCvmsCharMax;
			lineMaxWithPic = TEMPpty.eaCvmsLineMaxWithPic;

		} else if ("RVMS".equals(eqtType)) {
			// total line max on the eqt
			totalLineMax = TEMPpty.eaRvmsLineMax;
			charMax = TEMPpty.eaRvmsCharMax;
			charMaxWithPic = TEMPpty.eaRvmsCharMaxFgRef;
			lineMaxWithPic = TEMPpty.eaRvmsLineMax;

		} else {
			LOG.warn(eqtType + ": Unknown equipment type for message paragraphing");
		}

		String blankColorLine = getColorString("", "0");

		String incMsgAr[] = null;
		String jamMsgAr[] = null;
		String actionMsgAr[] = null;
		String advMsgA[] = null;

		if (incidentMsg.length() > 0) {
			incMsgAr = formatMessage(incidentMsg, totalLineMax, lineMaxWithPic, charMaxWithPic, charMaxWithPic);
		}

		if (jamMsg.length() > 0) {
			jamMsgAr = formatMessage(jamMsg, totalLineMax, 0, charMax, charMax);
		}

		int incSize = 0;
		int jamSize = 0;
		int actSize = 0;
		int advSize = 0;

		if (incMsgAr != null) {
			incSize = getArrayLength(incMsgAr);
		}

		if (jamMsgAr != null) {
			jamSize = getArrayLength(jamMsgAr);
		}

		if (actionMsgAr != null) {
			actSize = getArrayLength(actionMsgAr);
		}

		if (advMsgA != null) {
			advSize = getArrayLength(advMsgA);
		}

		String formattedIncMsg = "";
		String formattedJamMsg = "";
		// String formattedActionMsg = "";
		// String formattedAdviMsg = "";

		int incMsgLines = incMsgAr.length;
		for (int i = 0; i < incMsgLines; i++) {
			if (incMsgAr[i] != null && incMsgAr[i].length() > 0) {
				// formattedIncMsg = formattedIncMsg + EA_LINE_DELIMITER +
				// incMsgAr[i];
				// YL modified 2012-11-16 for adding space for right alignment
				// display
				formattedIncMsg = formattedIncMsg + EA_LINE_DELIMITER
						+ StringUtils.leftPad(incMsgAr[i], lineFullLength, " ");
			}
		}

		if (formattedIncMsg.length() > 0) {
			formattedIncMsg = formattedIncMsg.substring(1);
		}

		if (jamSize > 0) {
			int jamMsgLines = jamMsgAr.length;

			for (int i = 0; i < jamMsgLines; i++) {
				if (jamMsgAr[i] != null && jamMsgAr[i].length() > 0) {
					LOG.trace("yl222_jamMsgAr[i]= " + jamMsgAr[i]);
					// formattedJamMsg = formattedJamMsg + " " + jamMsgAr[i];
					formattedJamMsg = formattedJamMsg + " " + StringUtils.leftPad(jamMsgAr[i], lineFullLength, " ");
					LOG.trace("formattedJamMsg= " + formattedJamMsg);
				}
			}
		}
		if (formattedJamMsg.length() > 0) {
			formattedJamMsg = formattedJamMsg.substring(1);
		}

		String msg = formattedIncMsg;

		colorString = getColorString(msg, TEMPpty.eaIncMsgColor);

		if (formattedJamMsg.length() > 0) {
			msg = msg + EA_LINE_DELIMITER + formattedJamMsg;
			colorString = colorString + EA_LINE_DELIMITER + getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor);
		}
		String[] values = { msg, colorString };
		return values;
	}

	public String[] messageParagraphingFullGraphicAGRightPad(String eqtType, String incidentMsg, String jamMsg,
			String actionMsg, String advisoryMsg, int lineFullLength) {

		int totalLineMax = 0;
		int charMaxWithPic = 0;
		int charMax = 0;
		int lineMaxWithPic = 0;

		// set up the maximum number of lines available for each type of msg
		// according to the type of eqt
		/**
		 * WangDa added to remove direction for EAC single approach
		 */
		incidentMsg = removeNullDirection(incidentMsg);

		if ("CVMS".equals(eqtType)) {
			// total line max on the eqt
			totalLineMax = TEMPpty.eaCvmsLineMax;
			charMax = TEMPpty.eaCvmsCharMax;
			charMaxWithPic = TEMPpty.eaCvmsCharMax;
			lineMaxWithPic = TEMPpty.eaCvmsLineMaxWithPic;

		} else if ("RVMS".equals(eqtType)) {
			// total line max on the eqt
			totalLineMax = TEMPpty.eaRvmsLineMax;
			charMax = TEMPpty.eaRvmsCharMax;
			charMaxWithPic = TEMPpty.eaRvmsCharMaxFgRef;
			lineMaxWithPic = TEMPpty.eaRvmsLineMax;

		} else {
			LOG.warn(eqtType + ": Unknown equipment type for message paragraphing");
		}

		String blankColorLine = getColorString("", "0");

		String incMsgAr[] = null;
		String jamMsgAr[] = null;
		String actionMsgAr[] = null;
		String advMsgA[] = null;

		if (incidentMsg.length() > 0) {
			incMsgAr = formatMessage(incidentMsg, totalLineMax, lineMaxWithPic, charMaxWithPic, charMaxWithPic);
		}

		if (jamMsg.length() > 0) {
			jamMsgAr = formatMessage(jamMsg, totalLineMax, 0, charMax, charMax);
		}

		int incSize = 0;
		int jamSize = 0;
		int actSize = 0;
		int advSize = 0;

		if (incMsgAr != null) {
			incSize = getArrayLength(incMsgAr);
		}

		if (jamMsgAr != null) {
			jamSize = getArrayLength(jamMsgAr);
		}

		if (actionMsgAr != null) {
			actSize = getArrayLength(actionMsgAr);
		}

		if (advMsgA != null) {
			advSize = getArrayLength(advMsgA);
		}

		String formattedIncMsg = "";
		String formattedJamMsg = "";
		// String formattedActionMsg = "";
		// String formattedAdviMsg = "";

		int incMsgLines = incMsgAr.length;
		for (int i = 0; i < incMsgLines; i++) {
			if (incMsgAr[i] != null && incMsgAr[i].length() > 0) {
				// formattedIncMsg = formattedIncMsg + EA_LINE_DELIMITER +
				// incMsgAr[i];
				// YL modified 2012-11-16 for adding space for right alignment
				// display
				formattedIncMsg = formattedIncMsg + EA_LINE_DELIMITER
						+ StringUtils.rightPad(incMsgAr[i], lineFullLength, " ");
			}
		}

		if (formattedIncMsg.length() > 0) {
			formattedIncMsg = formattedIncMsg.substring(1);
		}

		if (jamSize > 0) {
			int jamMsgLines = jamMsgAr.length;

			for (int i = 0; i < jamMsgLines; i++) {
				if (jamMsgAr[i] != null && jamMsgAr[i].length() > 0) {
					LOG.trace("yl222_jamMsgAr[i]= " + jamMsgAr[i]);
					// formattedJamMsg = formattedJamMsg + " " + jamMsgAr[i];
					formattedJamMsg = formattedJamMsg + " " + StringUtils.rightPad(jamMsgAr[i], lineFullLength, " ");
					LOG.trace("formattedJamMsg= " + formattedJamMsg);
				}
			}
		}
		if (formattedJamMsg.length() > 0) {
			formattedJamMsg = formattedJamMsg.substring(1);
		}

		String msg = formattedIncMsg;

		colorString = getColorString(msg, TEMPpty.eaIncMsgColor);

		if (formattedJamMsg.length() > 0) {
			msg = msg + EA_LINE_DELIMITER + formattedJamMsg;
			colorString = colorString + EA_LINE_DELIMITER + getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor);
		}
		String[] values = { msg, colorString };
		return values;
	}


	public String[] messageParagraphingFullGraphicJGLeftPad(String eqtType, String incidentMsg, String jamMsg,
			String actionMsg, String advisoryMsg, int lineFullLength) {

		int totalLineMax = 0;
		int charMaxWithPic = 0;
		int charMax = 0;
		int lineMaxWithPic = 0;

		/**
		 * WangDa added to remove direction for EAC single approach
		 */
		incidentMsg = removeNullDirection(incidentMsg);

		// set up the maximum number of lines available for each type of msg
		// according to the type of eqt
		if ("CVMS".equals(eqtType)) {
			// total line max on the eqt
			totalLineMax = TEMPpty.eaCvmsLineMax;
			charMax = TEMPpty.eaCvmsCharMax;
			charMaxWithPic = TEMPpty.eaCvmsCharMax;
			lineMaxWithPic = TEMPpty.eaCvmsLineMaxWithPic;

		} else if ("RVMS".equals(eqtType)) {
			// total line max on the eqt
			totalLineMax = TEMPpty.eaRvmsLineMax;
			charMax = TEMPpty.eaRvmsCharMax;
			charMaxWithPic = TEMPpty.eaRvmsCharMaxFgRef;
			lineMaxWithPic = TEMPpty.eaRvmsLineMax;

		} else {
			LOG.warn(eqtType + ": Unknown equipment type for message paragraphing");
		}

		String blankColorLine = getColorString("", "0");

		String incMsgAr[] = null;
		String jamMsgAr[] = null;
		String actionMsgAr[] = null;
		String advMsgA[] = null;

		if (incidentMsg.length() > 0) {
			incMsgAr = formatMessage(incidentMsg, totalLineMax, lineMaxWithPic, charMaxWithPic, charMaxWithPic);
		}

		if (jamMsg.length() > 0) {
			jamMsgAr = formatMessage(jamMsg, totalLineMax, 0, charMax, charMax);
		}

		int incSize = 0;
		int jamSize = 0;
		int actSize = 0;
		int advSize = 0;

		if (incMsgAr != null) {
			incSize = getArrayLength(incMsgAr);
		}

		if (jamMsgAr != null) {
			jamSize = getArrayLength(jamMsgAr);
		}

		if (actionMsgAr != null) {
			actSize = getArrayLength(actionMsgAr);
		}

		if (advMsgA != null) {
			advSize = getArrayLength(advMsgA);
		}

		String formattedIncMsg = "";
		String formattedJamMsg = "";
		// String formattedActionMsg = "";
		// String formattedAdviMsg = "";

		
		// Tian He:
		// 		Bug: incMsgAr can be null and it cause a bug when the incMsg is null...
		// 		Solution: if incMsgAr is null, set it to zero...
		int incMsgLines = incMsgAr==null? 0: incMsgAr.length;
			for (int i = 0; i < incMsgLines; i++) {
				if (incMsgAr[i] != null && incMsgAr[i].length() > 0) {
				// formattedIncMsg = formattedIncMsg + EA_LINE_DELIMITER +
				// incMsgAr[i];
					formattedIncMsg = formattedIncMsg + EA_LINE_DELIMITER
							+ StringUtils.leftPad(incMsgAr[i], lineFullLength, " ");
				}
			}

		if (formattedIncMsg.length() > 0) {
			formattedIncMsg = formattedIncMsg.substring(1);
		}

		if (jamSize > 0) {
			int jamMsgLines = jamMsgAr.length;
			for (int i = 0; i < jamMsgLines; i++) {
				if (jamMsgAr[i] != null && jamMsgAr[i].length() > 0) {
					formattedJamMsg = formattedJamMsg + EA_LINE_DELIMITER + jamMsgAr[i];
					// formattedJamMsg = formattedJamMsg + " " +
					// StringUtils.leftPad(jamMsgAr[i], lineFullLength, " ");
					// LOG.trace("formattedJamMsg= " + formattedJamMsg);
				}
			}
		}
		if (formattedJamMsg.length() > 0) {
			formattedJamMsg = formattedJamMsg.substring(1);
		}

		String msg = formattedIncMsg;

		colorString = getColorString(msg, TEMPpty.eaIncMsgColor);

		if (formattedJamMsg.length() > 0) {
			msg = msg + EA_LINE_DELIMITER + formattedJamMsg;
			colorString = colorString + EA_LINE_DELIMITER + getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor);
		}

		String[] values = { msg, colorString };
		return values;
	}

	public String[] messageParagraphingFullGraphicJGLeftPadCvms(String eqtType, String incidentMsg, String jamMsg,
			String actionMsg, String advisoryMsg, int roadNameFullLength, int lineFullLength) {
		// for CVMS template ID 514, both road name and text align right
		int totalLineMax = 0;
		int charMaxWithPic = 0;
		int charMax = 0;
		int lineMaxWithPic = 0;

		/**
		 * WangDa added to remove direction for EAC single approach
		 */
		incidentMsg = removeNullDirection(incidentMsg);

		// set up the maximum number of lines available for each type of msg
		// according to the type of eqt
		if ("CVMS".equals(eqtType)) {
			// total line max on the eqt
			totalLineMax = TEMPpty.eaCvmsLineMax;
			charMax = TEMPpty.eaCvmsCharMax;
			charMaxWithPic = TEMPpty.eaCvmsCharMax;
			lineMaxWithPic = TEMPpty.eaCvmsLineMaxWithPic;

		} else if ("RVMS".equals(eqtType)) {
			// total line max on the eqt
			totalLineMax = TEMPpty.eaRvmsLineMax;
			charMax = TEMPpty.eaRvmsCharMax;
			charMaxWithPic = TEMPpty.eaRvmsCharMaxFgRef;
			lineMaxWithPic = TEMPpty.eaRvmsLineMax;
		} else {
			LOG.warn(eqtType + ": Unknown equipment type for message paragraphing");
		}

		String blankColorLine = getColorString("", "0");

		String incMsgAr[] = null;
		String jamMsgAr[] = null;
		String actionMsgAr[] = null;
		String advMsgA[] = null;

		if (incidentMsg.length() > 0) {
			incMsgAr = formatMessage(incidentMsg, totalLineMax, lineMaxWithPic, charMaxWithPic, charMaxWithPic);
		}

		if (jamMsg.length() > 0) {
			jamMsgAr = formatMessage(jamMsg, totalLineMax, 0, charMax, charMax);
		}

		int incSize = 0;
		int jamSize = 0;
		int actSize = 0;
		int advSize = 0;

		if (incMsgAr != null) {
			incSize = getArrayLength(incMsgAr);
		}

		if (jamMsgAr != null) {
			jamSize = getArrayLength(jamMsgAr);
		}

		if (actionMsgAr != null) {
			actSize = getArrayLength(actionMsgAr);
		}

		if (advMsgA != null) {
			advSize = getArrayLength(advMsgA);
		}

		String formattedIncMsg = "";
		String formattedJamMsg = "";
		// String formattedActionMsg = "";
		// String formattedAdviMsg = "";

		int incMsgLines = incMsgAr.length;
		for (int i = 0; i < incMsgLines; i++) {
			if (incMsgAr[i] != null && incMsgAr[i].length() > 0) {
				// formattedIncMsg = formattedIncMsg + EA_LINE_DELIMITER +
				// incMsgAr[i];
				formattedIncMsg = formattedIncMsg + EA_LINE_DELIMITER
						+ StringUtils.leftPad(incMsgAr[i], roadNameFullLength, " ");
			}
		}
		if (formattedIncMsg.length() > 0) {
			formattedIncMsg = formattedIncMsg.substring(1);
		}

		if (jamSize > 0) {
			int jamMsgLines = jamMsgAr.length;
			for (int i = 0; i < jamMsgLines; i++) {
				if (jamMsgAr[i] != null && jamMsgAr[i].length() > 0) {
					//ticket: 32853, KB did not proposed reference road on the 3rd line for cvms
					formattedJamMsg = formattedJamMsg + EA_LINE_DELIMITER + StringUtils.leftPad(jamMsgAr[i], lineFullLength, " ");
				}
			}
		}
		if (formattedJamMsg.length() > 0) {
			formattedJamMsg = formattedJamMsg.substring(1);
		}

		String msg = formattedIncMsg;

		colorString = getColorString(msg, TEMPpty.eaIncMsgColor);

		if (formattedJamMsg.length() > 0) {
			msg = msg + EA_LINE_DELIMITER + formattedJamMsg;
			colorString = colorString + EA_LINE_DELIMITER + getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor);
		}

		String[] values = { msg, colorString };
		return values;
	}    
	// end of YL adding
	
	/**
	 * Su added to use for either Left or Right padding for incidentMsg 20170301
	 * leftOrRight (L = Left, R = Right) for incidentMsg
	 */
	public String[] messageParagraphingFullGraphicJGPad(String eqtType,
			String incidentMsg, String jamMsg, String actionMsg,
			String advisoryMsg, int lineFullLength, String leftOrRight) {

		int totalLineMax = 0;
		int charMaxWithPic = 0;
		int charMax = 0;
		int lineMaxWithPic = 0;

		
		incidentMsg = removeNullDirection(incidentMsg);

		// set up the maximum number of lines available for each type of msg
		// according to the type of eqt
		if ("CVMS".equals(eqtType)) {
			// total line max on the eqt
			totalLineMax = TEMPpty.eaCvmsLineMax;
			charMax = TEMPpty.eaCvmsCharMax;
			charMaxWithPic = TEMPpty.eaCvmsCharMax;
			lineMaxWithPic = TEMPpty.eaCvmsLineMaxWithPic;

		} else if ("RVMS".equals(eqtType)) {
			// total line max on the eqt
			totalLineMax = TEMPpty.eaRvmsLineMax;
			charMax = TEMPpty.eaRvmsCharMax;
			charMaxWithPic = TEMPpty.eaRvmsCharMaxFgRef;
			lineMaxWithPic = TEMPpty.eaRvmsLineMax;

		} else {
			LOG.warn(eqtType
					+ ": Unknown equipment type for message paragraphing");
		}

		String blankColorLine = getColorString("", "0");

		String incMsgAr[] = null;
		String jamMsgAr[] = null;
		String actionMsgAr[] = null;
		String advMsgA[] = null;

		if (incidentMsg.length() > 0) {
			incMsgAr = formatMessage(incidentMsg, totalLineMax, lineMaxWithPic,
					charMaxWithPic, charMaxWithPic);
		}

		if (jamMsg.length() > 0) {
			jamMsgAr = formatMessage(jamMsg, totalLineMax, 0, charMax, charMax);
		}

		int incSize = 0;
		int jamSize = 0;
		int actSize = 0;
		int advSize = 0;

		if (incMsgAr != null) {
			incSize = getArrayLength(incMsgAr);
		}

		if (jamMsgAr != null) {
			jamSize = getArrayLength(jamMsgAr);
		}

		if (actionMsgAr != null) {
			actSize = getArrayLength(actionMsgAr);
		}

		if (advMsgA != null) {
			advSize = getArrayLength(advMsgA);
		}

		String formattedIncMsg = "";
		String formattedJamMsg = "";
		

		// Tian He:
		// Bug: incMsgAr can be null and it cause a bug when the incMsg is
		// null...
		// Solution: if incMsgAr is null, set it to zero...
		int incMsgLines = incMsgAr == null ? 0 : incMsgAr.length;
		for (int i = 0; i < incMsgLines; i++) {
			if (incMsgAr[i] != null && incMsgAr[i].length() > 0) {
				
				if("L".equalsIgnoreCase(leftOrRight))
				{
					formattedIncMsg = formattedIncMsg + EA_LINE_DELIMITER
						+ StringUtils.leftPad(incMsgAr[i], lineFullLength, " ");
				}
				else
				{
					formattedIncMsg = formattedIncMsg + EA_LINE_DELIMITER
						+ StringUtils.rightPad(incMsgAr[i], lineFullLength, " ");
				}
				
			}
		}

		if (formattedIncMsg.length() > 0) {
			formattedIncMsg = formattedIncMsg.substring(1);
		}

		if (jamSize > 0) {
			int jamMsgLines = jamMsgAr.length;
			for (int i = 0; i < jamMsgLines; i++) {
				if (jamMsgAr[i] != null && jamMsgAr[i].length() > 0) {
					formattedJamMsg = formattedJamMsg + EA_LINE_DELIMITER
							+ jamMsgAr[i];
					
				}
			}
		}
		if (formattedJamMsg.length() > 0) {
			formattedJamMsg = formattedJamMsg.substring(1);
		}

		String msg = formattedIncMsg;

		colorString = getColorString(msg, TEMPpty.eaIncMsgColor);

		if (formattedJamMsg.length() > 0) {
			msg = msg + EA_LINE_DELIMITER + formattedJamMsg;
			colorString = colorString + EA_LINE_DELIMITER
					+ getColorString(formattedJamMsg, TEMPpty.eaJamMsgColor);
		}

		String[] values = { msg, colorString };
		return values;
	}

	/**
	 * Format a message for EMAS Enhancement full graphic
	 * 
	 * @param templateId
	 *            - the template id
	 * @param eqptType
	 *            - the equipment type
	 * @param msg
	 *            - the message
	 * @param autoWrap
	 *            - the message to be wrapped
	 * @return array of string [formmated message and color string]
	 * @throws TEMException
	 */
	public String[] messageParagraphingFullGraphicEMASEnchancement(final String templateId, final String eqptType,
			final String msg, final boolean autoWrap) throws TEMException {

		int lineMax = 0;

		final EMASTemplate emasTemplate = (EMASTemplate) vmsTemplateConfig.getEMASTemplatesObj().get(
				templateId + "_" + eqptType.toUpperCase());
		if (emasTemplate == null) {
			LOG.error("Template ID[" + templateId + "] is not a valid template");
			throw new TEMException("Template ID[" + templateId + "] is not a valid template");
		}

		lineMax = emasTemplate.getNoOfTextLine();

		final String output = formatFullGraphicMessage(msg, lineMax, autoWrap, emasTemplate);

		final StringBuffer colorString = new StringBuffer();
		final StringBuffer formattedMsg = new StringBuffer();

		final String[] pageList = output.split(TEMPpty.msgPageDelimiter, -1);
		for (int j = 0; j < pageList.length; j++) {
			if (j > 0) {
				formattedMsg.append(TEMPpty.msgPageDelimiter);
				colorString.append(TEMPpty.msgPageDelimiter);
			}

			final String[] lines = pageList[j].split(TEMPpty.msgLineDelimiter, -1);
			for (int i = 0; i < lines.length; i++) {
				if (i > 0) {
					formattedMsg.append(TEMPpty.msgLineDelimiter);
					colorString.append(TEMPpty.msgLineDelimiter);
				}

				String line = lines[i];

				boolean hashTag = line.startsWith("#");
				final String textMsg = ((line.startsWith("#")) ? line.substring(1) : line);
				formattedMsg.append(textMsg);

				// format the color
				final String colors = (hashTag ? textMsg.replaceAll("[^ ]",
						String.valueOf(TEMPpty.eeClosedMsgColor)) : textMsg.replaceAll("[^ ]",
						String.valueOf(TEMPpty.eeNormalMsgColor)));
				colorString.append(colors.replaceAll(" ", "0"));
			}
		}

		// LOG.debug("formattedMsg=" + formattedMsg);
		// LOG.debug("colorString=" + colorString);
		final String[] values = { formattedMsg.toString(), colorString.toString() };
		return values;
	}

	private String formatFullGraphicMessage(String msg, final int lineMax, final boolean autoWrap,
			final EMASTemplate emasTemplate) {
		/*
				// make a space so it can be tokenizer
				msg = StringUtils.replace(msg, TEMPpty.msgLineDelimiter, TEMPpty.msgLineDelimiter + " ");

				final StringTokenizer lineStr = new StringTokenizer(msg, TEMPpty.msgLineDelimiter);
				final int totalLines = lineStr.countTokens();
				final String[] msgArray = new String[lineMax];
				String textPadding = emasTemplate.getLinesPadding();

				if (textPadding == null || textPadding.length() <= 0) {
					textPadding = StringUtils.leftPad("", lineMax, 'L');
				} else {
					textPadding = StringUtils.rightPad(textPadding, (lineMax - textPadding.length()), 'L');
				}

				try {
					for (int i = 0; i < totalLines; i++) {
						msgArray[i] = lineStr.nextToken().trim();
					}
				} catch (Exception exc) {
					LOG.error("The number of lines required by the msg (" + totalLines
							+ ") exceeds the number of lines available (" + lineMax + "): " + msg);
				}

				String shiftedStr = "";
				String shiftedStrTogg = "";
				int pageCount = 0;

				for (int j = 0; j < lineMax; j++) {
					int lineLength = emasTemplate.getLineByIndex(j);
					// System.out.println("\nLine" + (j + 1) + "= " + lineLength);

					String msgLine = !StringUtils.isEmpty(msgArray[j]) ? msgArray[j] : "";

					boolean hashTag = false;
					// Check if any message with different color
					if (msgLine.startsWith("#")) {
						hashTag = true;
						msgLine = msgLine.substring(1);
					}

					if (!StringUtils.isEmpty(shiftedStr) && StringUtils.isEmpty(msgLine)) {
						msgLine = " ";
						if (pageCount > 1) {
							msgLine = msgLine + TEMPpty.msgPageDelimiter + " ";
						}
					}

					pageCount = 0;
					final StringTokenizer pageTokens = new StringTokenizer(msgLine, TEMPpty.msgPageDelimiter);
					while (pageTokens.hasMoreTokens()) {
						String pageMsg = pageTokens.nextToken();
						pageMsg = (pageCount <= 0) ? shiftedStr + pageMsg.trim() : shiftedStrTogg + pageMsg.trim();

						String[] returnStr = wrap(pageMsg, lineLength);
						// System.out.println("existingLine = " + returnStr[0] + ", newLine = " + returnStr[1] + "");

						String textMsg = returnStr[0].trim();
						if (textPadding.charAt(j) == 'R' || textPadding.charAt(j) == 'r') {
							textMsg = StringUtils.leftPad(textMsg, lineLength, " ");
						} else if (textPadding.charAt(j) == 'L' || textPadding.charAt(j) == 'l') {
							// textMsg = StringUtils.rightPad(textMsg, lineLength, " ");
						} else if (textPadding.charAt(j) == 'C' || textPadding.charAt(j) == 'c') {
							textMsg = StringUtils.center(textMsg, lineLength, " ");
						}

						if (pageCount <= 0) {
							if (j < lineMax) {
								msgArray[j] = textMsg;

								if (hashTag) {
									msgArray[j] = "#" + msgArray[j];
								}
							}

							shiftedStr = "";
							// assign the shifted string if it's not empty
							if (!StringUtils.isEmpty(returnStr[1]) && autoWrap) {
								shiftedStr = returnStr[1] + " ";
								if (hashTag) {
									shiftedStr = "#" + shiftedStr;
								}
							}
						} else {
							if (j < lineMax) {
								msgArray[j] = msgArray[j] + TEMPpty.msgPageDelimiter + textMsg;
							}

							shiftedStrTogg = "";
							// assign the shifted toggled string if it's not empty
							if (!StringUtils.isEmpty(returnStr[1]) && autoWrap) {
								shiftedStrTogg = returnStr[1] + " ";
							}
						}

						pageCount++;
					}
				}

				return msgArray;*/

		final StringBuffer output = new StringBuffer();

		// make a space so it can be tokenizer
		msg = StringUtils.replace(msg, TEMPpty.msgPageDelimiter, TEMPpty.msgPageDelimiter + " ");

		int pageCount = 0;
		final StringTokenizer pageTokens = new StringTokenizer(msg, TEMPpty.msgPageDelimiter);
		while (pageTokens.hasMoreTokens()) {
			if (pageCount > 0) {
				output.append(TEMPpty.msgPageDelimiter);
			}

			final String pageMsg = StringUtils.replace(pageTokens.nextToken(), TEMPpty.msgLineDelimiter,
					TEMPpty.msgLineDelimiter + " ");
			final StringTokenizer lineStr = new StringTokenizer(pageMsg, TEMPpty.msgLineDelimiter);
			final int totalLines = lineStr.countTokens();
			final String[] msgArray = new String[lineMax];
			String textPadding = emasTemplate.getLinesPadding();

			if (textPadding == null || textPadding.length() <= 0) {
				textPadding = StringUtils.leftPad("", lineMax, 'L');
			} else {
				textPadding = StringUtils.rightPad(textPadding, (lineMax - textPadding.length()), 'L');
			}

			try {
				for (int i = 0; i < totalLines; i++) {
					msgArray[i] = lineStr.nextToken().trim();
				}
			} catch (Exception exc) {
				LOG.error("The number of lines required by the msg (" + totalLines
						+ ") exceeds the number of lines available (" + lineMax + "): " + msg);
			}

			String shiftedStr = "";
			String shiftedStrTogg = "";

			for (int j = 0; j < lineMax; j++) {
				int lineLength = emasTemplate.getLineByIndex(j);
				// System.out.println("\nLine" + (j + 1) + "= " + lineLength);

				String msgLine = !StringUtils.isEmpty(msgArray[j]) ? msgArray[j] : "";

				boolean hashTag = false;
				// Check if any message with different color
				if (msgLine.startsWith("#")) {
					hashTag = true;
					msgLine = msgLine.substring(1);
				}

				if (!StringUtils.isEmpty(shiftedStr) && StringUtils.isEmpty(msgLine)) {
					msgLine = " ";
				}

				msgLine = shiftedStr + msgLine.trim();

				String[] returnStr = wrap(msgLine, lineLength);
				// System.out.println("existingLine = " + returnStr[0] + ", newLine = " + returnStr[1] + "");

				String textMsg = returnStr[0].trim();
				if (textPadding.charAt(j) == 'R' || textPadding.charAt(j) == 'r') {
					textMsg = StringUtils.leftPad(textMsg, lineLength, " ");
				} else if (textPadding.charAt(j) == 'L' || textPadding.charAt(j) == 'l') {
					// textMsg = StringUtils.rightPad(textMsg, lineLength, " ");
				} else if (textPadding.charAt(j) == 'C' || textPadding.charAt(j) == 'c') {
					textMsg = StringUtils.center(textMsg, lineLength, " ");
				}

				if (j < lineMax) {
					msgArray[j] = textMsg;

					if (hashTag) {
						msgArray[j] = "#" + msgArray[j];
					}
				}

				shiftedStr = "";
				// assign the shifted string if it's not empty
				if (!StringUtils.isEmpty(returnStr[1]) && autoWrap) {
					shiftedStr = returnStr[1] + " ";
					if (hashTag) {
						shiftedStr = "#" + shiftedStr;
					}
				}

				output.append(msgArray[j]);
				if (j + 1 < lineMax) {
					output.append(TEMPpty.msgLineDelimiter);
				}
			}

			pageCount++;
		}

		return output.toString();

	}

	private static String[] wrap(String str, int wrapLength) {
		return wrap(str, wrapLength, null, false);
	}

	private static String[] wrap(String str, int wrapLength, String newLineStr, boolean wrapLongWords) {
		if (str == null) {
			return null;
		}

		if (newLineStr == null) {
			newLineStr = "";
		}

		if (wrapLength < 1) {
			wrapLength = 1;
		}

		int inputLineLength = str.length();
		int offset = 0;
		StringBuffer wrappedLine = new StringBuffer(inputLineLength + 32);

		while ((inputLineLength - offset) > wrapLength) {
			if (str.charAt(offset) == ' ') {
				offset++;
				continue;
			}

			int spaceToWrapAt = str.lastIndexOf(' ', wrapLength + offset);

			if (spaceToWrapAt >= offset) {
				// normal case
				wrappedLine.append(str.substring(offset, spaceToWrapAt));
				wrappedLine.append(newLineStr);
				offset = spaceToWrapAt + 1;
			} else {
				// really long word or URL
				if (wrapLongWords) {
					// wrap really long word one line at a time
					wrappedLine.append(str.substring(offset, wrapLength + offset));
					wrappedLine.append(newLineStr);
					offset += wrapLength;
				} else {
					// do not wrap really long word, just extend beyond limit
					spaceToWrapAt = str.indexOf(' ', wrapLength + offset);
					if (spaceToWrapAt >= 0) {
						wrappedLine.append(str.substring(offset, spaceToWrapAt));
						wrappedLine.append(newLineStr);
						offset = spaceToWrapAt + 1;
					} else {
						wrappedLine.append(str.substring(offset));
						offset = inputLineLength;
					}
				}
			}

			// we need to break after one line is found
			break;
		}

		String[] returnStr = new String[] { null, null };
		returnStr[0] = !StringUtils.isEmpty(wrappedLine.toString()) ? wrappedLine.toString() : str.substring(offset);
		returnStr[1] = !StringUtils.isEmpty(wrappedLine.toString()) ? str.substring(offset) : null;

		return returnStr;
	}

	private final String[] splitMessage(String formattedMsg, final int maxCharLimit) {
		final String[] result = new String[2];

		String shiftToken = "";
		while (formattedMsg.length() > maxCharLimit) {
			// WangDa modified to fix bug
			int indexOfChar = formattedMsg.indexOf("(");

			if (indexOfChar == -1) {
				indexOfChar = formattedMsg.lastIndexOf(" ");

				shiftToken = StringUtils.trim(formattedMsg.substring(indexOfChar + 1, formattedMsg.length()) + " "
						+ shiftToken);

				if (indexOfChar > -1) {
					formattedMsg = formattedMsg.substring(0, indexOfChar);
				}
			} else {
				shiftToken = StringUtils.trim(formattedMsg.substring(indexOfChar, formattedMsg.length()) + " "
						+ shiftToken);

				if (indexOfChar > -1) {
					formattedMsg = formattedMsg.substring(0, indexOfChar - 1);
				}
			}
		}

		result[0] = formattedMsg;
		result[1] = shiftToken;

		return result;
	}

	private String[] formatMessage(String msg, int nbLineMax, int nbLineMaxWithPic, int charMax, int charMaxWithPic) {

		StringTokenizer incMsgTok = new StringTokenizer(msg, Action.LINE_DELIMETER);
		int incMsgCntTok = incMsgTok.countTokens();
		String[] msgArray = new String[nbLineMax];

		try {
			for (int i = 0; i < incMsgCntTok; i++) {
				msgArray[i] = incMsgTok.nextToken();
			}
		} catch (Exception exc) {
			LOG.error("The number of lines required by the msg (" + incMsgCntTok
					+ ") exceeds the number of lines available (" + nbLineMax + "): " + msg);
		}

		int maxCharLimit = 0;
		String shiftToken = "";
		String formattedMsg = "";

		int index = -1;
		for (int j = 0; j < nbLineMax; j++) {
			if (j < nbLineMaxWithPic) {
				maxCharLimit = charMaxWithPic;
			} else {
				maxCharLimit = charMax;
			}

			// format the current line message to fit in maxCharLimit

			// formattedMsg = (shiftToken + (msgArray[j] == null ? "" : " " +
			// msgArray[j].trim()));

			formattedMsg = (shiftToken + (shiftToken.length() == 0 ? "" : " ") + (msgArray[j] == null ? ""
					: msgArray[j].trim()));

			shiftToken = "";
			
			/* Added by Tian He, to work arround the bug introduced by WangDa 23/03/2015
			  Situation: EA Full graphic go in this function as well, and the next line deliminator is "`" 
			 				but this function only break down based on EA Text deliminator ","
			 Solution: Since the a lot of reference to this function, I want to minimize the impact here...
			 			Therefore, check whether we are in infinite loop and resolve it from there...
			 		*** Assume we will not loop for more than 25 times for message formating...
			 		*** Assume the junction message is already correct, do not need to further correction...
			*/
			int count = 0;
			int infinitePoint = 25;
			while (formattedMsg.length() > maxCharLimit) {
				// WangDa modified to fix bug
				if (formattedMsg.indexOf("(") == -1) {
					shiftToken = StringUtils.trim(formattedMsg.substring(formattedMsg.lastIndexOf(" ") + 1,
							formattedMsg.length()) + " " + shiftToken);
					index = formattedMsg.lastIndexOf(" ");
					if (index > -1) {
						formattedMsg = formattedMsg.substring(0, index);
					}
					
					if (count >= infinitePoint) {
						// This line simply assume the character number is well handled already.. critical assumption here...
						//return msgArray;
						
						// This function will do checking for Full Graphic Line Character checking.. But bigger impact compare to another one...
						return formatFullGraphicMultipleLineMessage(msg, nbLineMax, nbLineMaxWithPic, charMax, charMaxWithPic);
					}

					count++;
				} else {
					shiftToken = StringUtils.trim(formattedMsg.substring(formattedMsg.indexOf("("),
							formattedMsg.length())
							+ " " + shiftToken);
					// LOG.trace(shiftToken);
					index = formattedMsg.lastIndexOf("(");
					if (index > -1) {
						formattedMsg = formattedMsg.substring(0, index);
						// LOG.trace(formattedMsg);
					}
				}

			}

			// update the message on line j with the formatted msg
			msgArray[j] = formattedMsg.trim();
		}

		if (!StringUtils.isEmpty(shiftToken)) {
			LOG.warn("Message truncated. '" + shiftToken + "' dropped");
		}

		return msgArray;
	}

	private String[] formatFullGraphicMultipleLineMessage(String msg,
			int nbLineMax, int nbLineMaxWithPic, int charMax, int charMaxWithPic) {
		StringTokenizer incMsgTok = new StringTokenizer(msg, EA_LINE_DELIMITER);
		int incMsgCntTok = incMsgTok.countTokens();
		String[] msgArray = new String[nbLineMax];
		String result = "";

		// Safety Precaution:: If only one line, simply return this line to
		// minimize impact
		if (incMsgCntTok == 1) {
			msgArray[0] = msg;
			return msgArray;
		}

		if (incMsgCntTok > nbLineMax) {
			LOG.error("The number of lines required by the msg ("
					+ incMsgCntTok
					+ ") exceeds the number of lines available (" + nbLineMax
					+ "): " + msg);
		}

		String excessMsg = "";
		for (int i = 0; i < nbLineMax && incMsgTok.hasMoreTokens(); i++) {
			String currLine = excessMsg + incMsgTok.nextToken();
			int maxCharLimit = i < nbLineMaxWithPic ? charMaxWithPic : charMax;
			boolean cannotFit = currLine.length() > maxCharLimit;
			if (cannotFit) {
				msgArray[i] = currLine.substring(0, maxCharLimit)
						;
				excessMsg = currLine.substring(maxCharLimit);
			} else {
				msgArray[i] = currLine;
				excessMsg = "";
			}
		}
		return msgArray;
	}

	private String addSpareLine(String msg, int nbSpareLine) {
		String tmpMsg = msg;
		int ind = 0;
		while (ind < nbSpareLine) {
			tmpMsg = EA_LINE_DELIMITER + tmpMsg;
			ind++;
		}

		return tmpMsg;
	}

	private int getArrayLength(String[] theArray) {
		int length = 0;

		for (int i = 0; i < theArray.length; i++) {
			if (theArray[i] != null && theArray[i].length() > 0) {
				length++;
			}
		}

		return length;
	}

	private String setFinalMsg(int actAdvSize, int lineAvailable, String incidentMsg, String jamMsg,
			String actionAdvMsg, int maxChar) {
		String msg = "";
		String blankColorLine = getColorString("", "0");
		String emptyLines = "";
		int jamSize = jamMsg.length();

		if (actAdvSize > lineAvailable) {
			// can't fit the action msg in the remaining space
			// do not display?
			LOG.warn("ACTION/ADVISORY message not dislayed: not enough lines remaining");
			if (jamSize == 0) {
				msg = incidentMsg + addSpareLine("", lineAvailable);
				colorString = getColorString(msg, TEMPpty.eaIncMsgColor);
			} else {
				emptyLines = addSpareLine("", lineAvailable - 1);
				msg = incidentMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + jamMsg + emptyLines;

				colorString = getColorString(incidentMsg, TEMPpty.eaIncMsgColor) + EA_LINE_DELIMITER + blankColorLine
						+ EA_LINE_DELIMITER + getColorString(jamMsg, TEMPpty.eaJamMsgColor)
						+ getColorString(emptyLines, TEMPpty.eaJamMsgColor);
			}

		} else if (actAdvSize == lineAvailable) {
			if (jamSize == 0) {
				msg = incidentMsg + EA_LINE_DELIMITER + actionAdvMsg;

				colorString = getColorString(incidentMsg, TEMPpty.eaIncMsgColor) + EA_LINE_DELIMITER
						+ getColorString(actionAdvMsg, TEMPpty.eaActionAdvMsgColor);
			} else {
				msg = incidentMsg + EA_LINE_DELIMITER + jamMsg + EA_LINE_DELIMITER + actionAdvMsg;

				colorString = getColorString(incidentMsg, TEMPpty.eaIncMsgColor) + EA_LINE_DELIMITER
						+ getColorString(jamMsg, TEMPpty.eaJamMsgColor) + EA_LINE_DELIMITER
						+ getColorString(actionAdvMsg, TEMPpty.eaActionAdvMsgColor);
			}

		} else {
			// actSize < spareLine
			// check if enough space to add a blank line between incident and
			// jam msg
			if (jamSize == 0) {
				emptyLines = addSpareLine(actionAdvMsg, lineAvailable - actAdvSize);
				msg = incidentMsg + EA_LINE_DELIMITER + emptyLines;
				colorString = getColorString(incidentMsg, TEMPpty.eaIncMsgColor) + EA_LINE_DELIMITER
						+ getColorString(emptyLines, TEMPpty.eaActionAdvMsgColor);

			} else {
				if (lineAvailable - actAdvSize - 1 == 0) {
					msg = incidentMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + jamMsg + EA_LINE_DELIMITER
							+ actionAdvMsg;

					colorString = getColorString(incidentMsg, TEMPpty.eaIncMsgColor) + EA_LINE_DELIMITER
							+ blankColorLine + EA_LINE_DELIMITER + getColorString(jamMsg, TEMPpty.eaJamMsgColor)
							+ EA_LINE_DELIMITER + getColorString(actionAdvMsg, TEMPpty.eaActionAdvMsgColor);
				} else {
					emptyLines = addSpareLine(actionAdvMsg, lineAvailable - actAdvSize - 1);
					msg = incidentMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + jamMsg + EA_LINE_DELIMITER + emptyLines;

					colorString = getColorString(incidentMsg, TEMPpty.eaIncMsgColor) + EA_LINE_DELIMITER
							+ blankColorLine + EA_LINE_DELIMITER + getColorString(jamMsg, TEMPpty.eaJamMsgColor)
							+ EA_LINE_DELIMITER + getColorString(emptyLines, TEMPpty.eaActionAdvMsgColor);
				}
			}
		}

		return msg;
	}

	private String completeMsg(String incidentMsg, String jamMsg, int spareLine, int maxChar) {
		String msg = "";
		String blankColorLine = getColorString("", "0");

		if (jamMsg.length() == 0) {
			msg = incidentMsg + addSpareLine("", spareLine);

			colorString = getColorString(msg, TEMPpty.eaIncMsgColor);
		} else {
			msg = incidentMsg + EA_LINE_DELIMITER + EA_LINE_DELIMITER + jamMsg + addSpareLine("", spareLine - 1);

			colorString = getColorString(incidentMsg, TEMPpty.eaIncMsgColor) + EA_LINE_DELIMITER + blankColorLine
					+ EA_LINE_DELIMITER + getColorString(jamMsg, TEMPpty.eaJamMsgColor)
					+ getColorString(addSpareLine("", spareLine), TEMPpty.eaIncMsgColor);
		}
		return msg;
	}

	public boolean hasAlternativeExit(TEMEventDetail event, String eqtId, int eqtType) {
		// the event passed in parameter is the subIr
		// eqtId = id of the vms/avms
		// eqt type. 0=TID; 1=EA VMS

		String cnRoadName = "";
		ResultSet result = null;
		ResultSet result2 = null;
		String query = "";

		try {
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}

			// Cases where hasAlternativeExits is needed:
			// 1-multiple IR with one EAC IR and one CN IR
			// 2-multiple IR with one EAC IR and one EWAY IR. In this case, the
			// Eway IR can be either on the EXIT (as
			// defined in the kbrs) or on the main carriageway
			// 3-multiple IR with one Eway IR and one EAC IR
			// 4-multiple IR with one Eway IR and one CN IR

			// Second event on CN,
			if (event.getLocType() == LocationType.EMAS_ARTERIAL
					&& event.getLocCode() == LocationCode.EA_CONNECTING_ROAD) {
				cnRoadName = event.getRoadName();
			} else if (event.getLocType() == LocationType.EXPRESSWAY && event.getLocCode() == LocationCode.EWAY_EXIT) {
				// Second event on Eway exit, get the associated cn road
				String exitName = event.getLocDetail();

				query = "SELECT * FROM DBO.EAC_OBJECT_LAYOUT WHERE assoc_ref_point LIKE '%" + exitName + "%'";
				result = this.dbSource.executeSelectQuery(query);

				if (result.next()) {
					cnRoadName = result.getString("OBJ_NAME");
				}
			} else if (event.getLocType() == LocationType.EXPRESSWAY
					&& event.getLocCode() == LocationCode.EWAY_MAIN_CARRIAGEWAY) {
				// Second event on Eway main carriageway, check if there is an
				// exit to EAC betwwen the eqt and the event

				return hasAlternativeExit(event, eqtId, eqtType, DataConfig.LOC_TYPE_OPEN_EWAY);
			} else if (event.getLocType() == LocationType.EMAS_ARTERIAL
					&& event.getLocCode() == LocationCode.EA_MAIN_CORRIDOR && eqtType == 1) {
				// second event on EAC

				cnRoadName = "";
			} else if (event.getLocType() == LocationType.EMAS_ARTERIAL
					&& (event.getLocCode() == LocationCode.EA_MAIN_CORRIDOR || event.getLocCode() == LocationCode.EA_JUNCTION)
					&& eqtType == 0) {
				// this case is used for junction IR
				// the event on EAC but need to check if there is an alternative
				// exit between the associated cn and the
				// eqt on eway
				query = "SELECT * FROM DBO.EAC_OBJECT_LAYOUT WHERE ref_point =" + event.getDnPointKm()
						+ " AND obj_location_id = '" + event.getEaId() + "' AND obj_type='CN'";
				result = this.dbSource.executeSelectQuery(query);

				if (result.next()) {
					cnRoadName = result.getString("OBJ_NAME");
				}
			}

			String eacId = event.getEaId();
			if (cnRoadName.length() > 0) {
				return hasAlternativeExit(eacId, cnRoadName, eqtId, eqtType);
			} else {
				return hasAlternativeExit(event, eqtId, eqtType, DataConfig.LOC_TYPE_EA);
			}
		} catch (SQLException e) {
			LOG.debug("SQLException encountered while executing : " + query, e);
		} finally {
			try {
				if (result != null) {
					result.close();
				}

				if (result2 != null) {
					result2.close();
				}

				if (this.dbSource != null) {
					this.dbSource.disconnect();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection", e);
			}
		}
		return false;
	}

	private boolean hasAlternativeExit(TEMEventDetail event, String eqtId, int eqtType, int location) {
		// check if there is an exit between the event and the eqt

		String lowerBound = "", upperBound = "";
		String query = "";
		ResultSet result = null;
		ResultSet result2 = null;
		if (event.getDir() == 1) {
			lowerBound = "<";
			upperBound = ">";
		} else {
			lowerBound = ">";
			upperBound = "<";
		}
		try {
			if (location == DataConfig.LOC_TYPE_EA) {
				query = "SELECT count(*) cnt FROM DBO.EAC_OBJECT_LAYOUT WHERE ref_point " + lowerBound
						+ event.getDnPointKm() + " AND ref_point " + upperBound
						+ "(SELECT REF_POINT FROM DBO.EAC_OBJECT_LAYOUT WHERE OBJ_ID = '" + eqtId + "')"
						+ " AND DIR = " + event.getDir() + " AND OBJ_TYPE = 'CN' AND OBJ_LOCATION_ID = '"
						+ event.getEaId() + "'";

				result = this.dbSource.executeSelectQuery(query);

				if (result.next()) {
					if (result.getInt(1) > 0) {
						return true;
					}
				}
			} else {
				query = "SELECT OBJ_ID FROM DBO.EWAY_LAYOUT WHERE OBJ_TYPE='EXI' and REF_POINT " + lowerBound
						+ event.getDnPointKm() + " AND REF_POINT " + upperBound
						+ "(SELECT REF_POINT FROM DBO.EWAY_LAYOUT WHERE OBJ_ID = '" + eqtId + "')" + " AND DIR = "
						+ event.getDir() + " AND ROAD_NAME='" + event.getRoadName() + "'";

				result = this.dbSource.executeSelectQuery(query);

				while (result.next()) {
					query = "SELECT count(*) cnt FROM DBO.EAC_OBJECT_LAYOUT WHERE ASSOC_REF_POINT like '%"
							+ result.getString(1) + "%'";
					result2 = this.dbSource.executeSelectQuery(query);
					if (result2.next()) {
						if (result2.getInt(1) > 0) {
							return true;
						}
					}
				}
			}

		} catch (SQLException e) {
			LOG.debug("Unable to close resultset and/or close connection", e);
		} finally {
			try {
				if (result != null) {
					result.close();
				}

				if (result2 != null) {
					result2.close();
				}

			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection", e);
			}
		}
		return false;
	}

	/**
	 * Check for alternative exit on expressway/tunnel after the incident location
	 * 
	 * @param event
	 *            - the TEM event
	 * @param eqtId
	 *            - the equipment id
	 * @return true if there is an alternative exit
	 */
	public boolean hasAlternativeExitEway(final TEMEventDetail event, final String eqtId) {
		ResultSet result = null;

		try {
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}

			result = hasAlternateExitEwayTunQuery(event, eqtId, this.dbSource, false);

			if (result.next()) {
				return true;
			}
		} catch (SQLException e) {
			LOG.info("SQLException: Unable to close resultset and/or close connection", e);
		} finally {
			try {
				if (result != null) {
					result.close();
				}

				if (this.dbSource != null) {
					this.dbSource.disconnect();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection", e);
			}
		}

		return false;
	}

	/**
	 * Check for alternative exit on expressway/tunnel after the congestion end
	 * 
	 * @param event
	 *            - the TEM event
	 * @param eqtId
	 *            - the equipment id
	 * @return true if there is an alternative exit
	 */
	public boolean hasAlternativeExitEwayAftCongt(final TEMEventDetail event, final String eqtId) {
		ResultSet result = null;

		try {
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}

			result = hasAlternateExitEwayTunQuery(event, eqtId, this.dbSource, true);

			if (result.next()) {
				return true;
			}
		} catch (SQLException e) {
			LOG.info("SQLException: Unable to close resultset and/or close connection", e);
		} finally {
			try {
				if (result != null) {
					result.close();
				}

				if (this.dbSource != null) {
					this.dbSource.disconnect();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection", e);
			}
		}

		return false;
	}

	/**
	 * Check for alternative exit on expressway/tunnel while the event is on the EAC
	 * 
	 * @param event
	 *            - the TEM event
	 * @param EACRefKmMark
	 *            - reference Km mark of corresponding CN road
	 * @return true if there is an alternative exit
	 */
	public boolean hasAlternativeExitEAC(final TEMEventDetail event, final float EACRefKmMark) {
		ResultSet result = null;

		try {
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}

			result = hasAlternateExitEACQuery(event, EACRefKmMark, this.dbSource);

			if (result.next()) {
				return true;
			}
		} catch (SQLException e) {
			LOG.info("SQLException: Unable to close resultset and/or close connection", e);
		} finally {
			try {
				if (result != null) {
					result.close();
				}

				if (this.dbSource != null) {
					this.dbSource.disconnect();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection", e);
			}
		}

		return false;
	}

	/**
	 * Check if the exit on expressway/tunnel after the incident location is the only exit
	 * 
	 * @param event
	 *            - the TEM event
	 * @param eqtId
	 *            - the equipment id
	 * @return true if is the only exit
	 */
	public boolean exitOnEwayTunIsTheOnlyExit(final TEMEventDetail event, final String eqtId) {
		ResultSet result = null;

		try {
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}

			result = hasAlternateExitEwayTunQuery(event, eqtId, this.dbSource, false);

			int counter = 0;
			while (result.next()) {
				// Skip for Clemenceau Ave exit in CTE Tunnel since it has the same kmMark with Merchant exit
				// otherwise it will counting as two exits
				if (event.getDir() == 1 && "ccexi_tunnclemen".equalsIgnoreCase(result.getString(1))) {
					continue;
				}

				counter++;

				if (counter > 1) {
					break;
				}
			}

			if (counter == 1) {
				return true;
			}
		} catch (SQLException e) {
			LOG.info("SQLException: Unable to close resultset and/or close connection", e);
		} finally {
			try {
				if (result != null) {
					result.close();
				}

				if (this.dbSource != null) {
					this.dbSource.disconnect();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection", e);
			}
		}

		return false;
	}

	/**
	 * Sub method to check if the EWAY/Tunnel having an alternate exit
	 * 
	 */
	private ResultSet hasAlternateExitEwayTunQuery(final TEMEventDetail event, final String eqtId,
			final IlrDbDataSource dbSrc, final boolean qEnd) throws SQLException {
		String lowerBound = "";
		String upperBound = "";
		String ewayERPstr = "";
		String roadName = "";
		float dnPoint = 0.0f;

		StringBuffer query = new StringBuffer();
		ResultSet result = null;

		if (event.getDir() == 1) {
			lowerBound = "<";
			upperBound = ">";
		} else {
			lowerBound = ">";
			upperBound = "<";
		}

		if (qEnd) {
			dnPoint = event.getEwayCongtEndPointKm();
		} else {
			dnPoint = event.getDnPointKm();
		}

		// SHN: 22/04/2013
		// Same object id may have planted in different eway, hence we need to check the eway name
		// ie: SELECT DISTINCT REF_POINT FROM DBO.EWAY_LAYOUT WHERE OBJ_ID = 'aattd_v4338' AND DIR = 2

		query.append("SELECT OBJ_TYPE, ROAD_NAME, ASSO_ENT FROM DBO.EWAY_LAYOUT WHERE OBJ_ID = '" + eqtId
				+ "' AND DIR = " + event.getDir());
		// LOG.debug("hasAlternateExitEwayTunQuery:first query = " + query);
		result = dbSrc.executeSelectQuery(query.toString());

		String objType = "";
		String objRoadName = "";
		String objEntName = "";
		if (result.next()) {
			objType = result.getString(1);
			objRoadName = result.getString(2);
			objEntName = result.getString(3);
		}

		roadName = event.getRoadName();
		if (!StringUtils.isEmpty(roadName) && !roadName.equals(objRoadName)
				&& !StringUtils.isEmpty(event.getEwayRoadName())
				&& event.getEwayRoadName().equalsIgnoreCase(objRoadName)) {
			roadName = event.getEwayRoadName();
			ewayERPstr = new Float(event.getEwayERP()).toString().trim();

			boolean negativeSign = ewayERPstr.charAt(0) == '-';
			if (!negativeSign) {
				ewayERPstr = "+" + ewayERPstr;
			}

			LOG.debug("Override road name from " + event.getRoadName() + " to " + roadName + ", negativeSign="
					+ negativeSign);
		}

		// Added direction on ref point and inhibition
		// inhibition like 'kbexi_' should be excluded

		query = new StringBuffer();
		if (EquipmentType.TED.equalsIgnoreCase(objType) || EquipmentType.TEP.equalsIgnoreCase(objType)) {
			if (StringUtils.isEmpty(objEntName) || "null".equalsIgnoreCase(objEntName)) {
				LOG.warn("Associated entrance for " + objType + " is empty. EqtId - [" + eqtId + "], RoadName - ["
						+ objRoadName + "]");
				objEntName = eqtId;
			}
		} else {
			objEntName = eqtId;
		}

		query.append("SELECT A.OBJ_ID FROM DBO.EWAY_LAYOUT A INNER JOIN DBO.EWAY_LAYOUT B ON A.REF_POINT " + ewayERPstr
				+ lowerBound + " " + dnPoint + " AND A.REF_POINT " + ewayERPstr + upperBound
				+ " B.REF_POINT" + ewayERPstr + " WHERE A.OBJ_TYPE='EXI' AND A.INHIBITION = 0 AND B.OBJ_ID = '"
				+ objEntName + "' AND A.DIR = B.DIR" + " AND A.DIR = " + event.getDir());

		// only if object type is TTD / TTP then
		if (EquipmentType.TTD.equalsIgnoreCase(objType) || EquipmentType.TTP.equalsIgnoreCase(objType)) {
			if (ExpresswayName.CTE.equalsIgnoreCase(roadName) || ExpresswayName.TUN.equalsIgnoreCase(roadName)) {
				query.append(" AND B.ASSO_EWAY in ('CTE','TUN') ");
			} else {
				query.append(" AND B.ASSO_EWAY LIKE '%" + roadName + "%'");
			}
		}

		if (ExpresswayName.CTE.equalsIgnoreCase(roadName) || ExpresswayName.TUN.equalsIgnoreCase(roadName)) {
			query.append(" AND A.ROAD_NAME in ('CTE','TUN')");
		} else {
			query.append(" AND A.ROAD_NAME='" + roadName + "'");
		}

		// LOG.debug("hasAlternateExitEwayTunQuery::second query = " + query);
		result = this.dbSource.executeSelectQuery(query.toString());

		return result;
	}

	/**
	 * Sub method to check if the EWAY/Tunnel having an alternate exit while the event is at EAC
	 * 
	 */
	private ResultSet hasAlternateExitEACQuery(final TEMEventDetail event, final float EACRefKmMark,
			final IlrDbDataSource dbSrc) throws SQLException {
		String lowerBound = "";
		String upperBound = "";

		StringBuffer query = new StringBuffer();
		ResultSet result = null;

		if (event.getDir() == 1) {
			lowerBound = "<";
			upperBound = ">";
		} else {
			lowerBound = ">";
			upperBound = "<";
		}

		// Added direction on ref point
		query = new StringBuffer();
		query.append("SELECT B.OBJ_ID FROM DBO.EAC_ROAD_CONFIG A INNER JOIN DBO.EAC_OBJECT_LAYOUT B"
				+ " ON A.EAC_ID = B.OBJ_LOCATION_ID AND A.DIR = B.DIR"
				+ " WHERE B.OBJ_TYPE IN ('REFPT') AND B.REF_POINT " + lowerBound + " " + event.getDnPointKm()
				+ " AND B.REF_POINT " + upperBound + " " + EACRefKmMark + " AND UPPER(A.ROAD_NAME) = '"
				+ event.getRoadName().toUpperCase() + "' AND (A.DIR = " + event.getDir() + " OR A.DIR = 0)");

		// LOG.debug("hasAlternateExitEACQuery::Query = " + query);
		result = this.dbSource.executeSelectQuery(query.toString());

		return result;
	}

	/**
	 * Check for alternative exit on tunnel
	 * 
	 * @param event
	 *            - the event
	 * @param eqtId
	 *            - the equipment id
	 * @return true if there is an alternative exit
	 */
	public boolean hasAlternativeExitTunnel(TEMEventDetail event, String tunnelNames, String eqtId) {
		// check if there is an exit between the event and the eqt

		String lowerBound = "", upperBound = "";
		StringBuffer query = new StringBuffer();
		ResultSet result = null;

		if (event.getDir() == 1) {
			lowerBound = "<";
			upperBound = ">";
		} else {
			lowerBound = ">";
			upperBound = "<";
		}
		try {
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}

			StringBuffer roadNames = new StringBuffer();
			StringTokenizer st = new StringTokenizer(tunnelNames, ",");
			while (st.hasMoreTokens()) {
				roadNames.append("'" + st.nextToken() + "'");
			}

			query = new StringBuffer();
			query.append("SELECT OBJ_ID FROM DBO.EWAY_LAYOUT WHERE OBJ_TYPE='EXI' and REF_POINT " + lowerBound
					+ event.getDnPointKm() + " AND REF_POINT " + upperBound
					+ "(SELECT DISTINCT REF_POINT FROM DBO.EWAY_LAYOUT WHERE OBJ_ID = '" + eqtId + "' AND DIR = "
					+ event.getDir());

			query.append(")" + " AND DIR = " + event.getDir() + " AND ROAD_NAME IN (" + roadNames.toString() + ")");

			LOG.debug("second query = " + query);
			result = this.dbSource.executeSelectQuery(query.toString());

			if (result.next()) {
				return true;
			}
		} catch (SQLException e) {
			LOG.debug("Unable to close resultset and/or close connection", e);
		} finally {
			try {
				if (result != null) {
					result.close();
				}

				if (this.dbSource != null) {
					this.dbSource.disconnect();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection", e);
			}
		}

		return false;
	}

	/**
	 * Return the first TIP before an exit
	 */
	public String getFirstTIPBeforeAnExit(TEMEventDetail event, String eqtId) {
		String lowerBound = "";
		String order = "";
		StringBuffer query = new StringBuffer();
		ResultSet result = null;
		String output = "";

		if (event.getDir() == 1) {
			lowerBound = "<";
			order = "DESC"; // get the 1st TIP at the upstream of an exit, thus the order is opposite of the Eway direction
		} else {
			lowerBound = ">";
			order = "ASC";
		}

		try {
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}

			String roadName = event.getRoadName();

			query = new StringBuffer();
			query.append("SELECT OBJ_ID FROM (");
			query.append("SELECT OBJ_ID FROM DBO.EWAY_LAYOUT WHERE OBJ_TYPE='TIP' and REF_POINT " + lowerBound
					+ "(SELECT DISTINCT REF_POINT FROM DBO.EWAY_LAYOUT WHERE OBJ_ID = '" + eqtId + "' AND DIR = "
					+ event.getDir());

			query.append(")" + " AND DIR = " + event.getDir());

			if (ExpresswayName.CTE.equalsIgnoreCase(roadName) || ExpresswayName.TUN.equalsIgnoreCase(roadName)) {
				query.append(" AND ROAD_NAME in ('CTE','TUN') ");
			} else {
				query.append(" AND ROAD_NAME LIKE '%" + roadName + "%'");
			}

			query.append(" ORDER BY REF_POINT " + order);
			query.append(") WHERE ROWNUM <= 1");

			result = this.dbSource.executeSelectQuery(query.toString());

			if (result.next()) {
				output = result.getString(1);
			}
		} catch (SQLException e) {
			LOG.debug("Unable to close resultset and/or close connection", e);
		} finally {
			try {
				if (result != null) {
					result.close();
				}

				if (this.dbSource != null) {
					this.dbSource.disconnect();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection", e);
			}
		}

		return (output != null) ? output : "";
	}

	// check if there is an exit between the cn road and the eqt
	private boolean hasAlternativeExit(String eacId, String cnRoadName, String eqtId, int eqtType) {
		ResultSet result = null;
		ResultSet result2 = null;
		ResultSet result3 = null;
		String query = "";
		String roadName = "";

		String lowerBound = "";
		String upperBound = "";

		boolean mustReturn = false;

		// get the connecting road info
		EaRoadConfig eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfigWithEacId().get(
				StringUtils.upperCase(cnRoadName) + "|1|CN|" + eacId);

		if (eaRdConf == null) {
			return mustReturn;
		}

		// get the eac_object_layout info of the CN
		EaObject eaObj = null;

		try {
			eaObj = EaObject.loadObject(this.dbSource, new EaObjectSelection(), false, eaRdConf.getRoadId(),
					eaRdConf.getEacId());

			// it's a Eway equipment, check alternative exit on Eway
			if (eqtType == 0) {
				// WangDa added to fix NullPointerException for CN from EAC to EAC
				if (eaObj.getAssociatedRefPoint() == null) {
					return false;
				}

				// extract the exits associated to this cn
				String assoRefPoint = eaObj.getAssociatedRefPoint();
				final StringTokenizer listEntExi = new StringTokenizer(assoRefPoint, Action.DELIMETER);
				final int numTokens = listEntExi.countTokens();
				// String[] listExi = new String[2];
				int listExiIndex = 0;
				ArrayList listExits = new ArrayList();

				for (int i = 0; i < numTokens; i++) {
					String theTokenValue = listEntExi.nextToken();

					if (theTokenValue.indexOf("ccexi") > -1) {
						listExits.add(theTokenValue);
						listExiIndex++;
					}
				}

				// get the direction and eway name of the TID
				query = "SELECT * FROM DBO.EWAY_LAYOUT WHERE obj_id ='" + eqtId + "'";
				result = this.dbSource.executeSelectQuery(query);

				int dir = 0;
				float tidRefPoint = 0;
				roadName = "";

				if (result.next()) {
					dir = result.getInt("DIR");
					tidRefPoint = result.getFloat("REF_POINT");
					roadName = result.getString("ROAD_NAME");
				}
				result.close();

				if (dir == 1) {
					lowerBound = ">";
					upperBound = "<";
				} else {
					lowerBound = "<";
					upperBound = ">";
				}

				float exitRefPoint = 0f;

				// for each eway exit, check if there is a cn between the exit
				// and the TID
				for (int i = 0; i < listExits.size(); i++) {
					query = "SELECT * FROM DBO.EWAY_LAYOUT WHERE obj_id = '" + listExits.get(i) + "' AND DIR = " + dir;

					result = this.dbSource.executeSelectQuery(query);

					if (result.next()) {
						exitRefPoint = result.getFloat("REF_POINT");

						// modified for junction IR
						// approach on EAC main carriageway, check if there is
						// an alternative exit between the TID and
						// the cn
						// if TID is downstream of the connecting road, always
						// return TRUE
						if (dir == 1) {
							if (exitRefPoint < tidRefPoint) {
								mustReturn = true;
								break;
							}
						} else {
							if (exitRefPoint > tidRefPoint) {
								mustReturn = true;
								break;
							}
						}

						query = "SELECT * FROM DBO.EWAY_LAYOUT WHERE ref_point " + lowerBound + tidRefPoint
								+ " AND ref_point " + upperBound + exitRefPoint + " AND DIR = " + dir
								+ " AND OBJ_TYPE = 'EXI'" + " AND ROAD_NAME = '" + roadName + "'";

						result2 = this.dbSource.executeSelectQuery(query);
						while (result2.next()) {

							query = "SELECT count(1) FROM DBO.EAC_OBJECT_LAYOUT WHERE obj_location_id = '" + eacId
									+ "' AND assoc_ref_point LIKE '%" + result2.getString("OBJ_ID") + "%'";

							result3 = this.dbSource.executeSelectQuery(query);
							if (result3.next()) {
								if (result3.getInt(1) > 0) {
									mustReturn = true;
									break;
								}
							}
						}

						if (mustReturn) {
							break;
						}
					}

				}
			} else {
				query = "SELECT * FROM DBO.EAC_OBJECT_LAYOUT WHERE obj_id ='" + eqtId + "'";

				result = this.dbSource.executeSelectQuery(query);

				int dir = 0;
				float avmsRefPoint = 0;
				if (result.next()) {
					dir = result.getInt("DIR");
					avmsRefPoint = result.getFloat("REF_POINT");
				}
				if (result != null) {
					result.close();
				}

				if (dir == 1) {
					lowerBound = ">";
					upperBound = "<";
				} else {
					lowerBound = "<";
					upperBound = ">";
				}

				// it's a EAC equipment, check alternative exit on EAC
				query = "SELECT count(1) FROM DBO.EAC_OBJECT_LAYOUT WHERE obj_location_id = '" + eacId
						+ "' AND ref_point " + lowerBound + avmsRefPoint + " AND ref_point " + upperBound
						+ eaObj.getRefPoint() + " AND DIR in  (" + dir
						+ ", 0) AND OBJ_TYPE = 'CN' AND OBJ_LOCATION_ID = '" + eacId + "'";

				result = this.dbSource.executeSelectQuery(query);
				if (result.next()) {
					if (result.getInt(1) > 0) {
						mustReturn = true;
					}
				}
			}
		} catch (SQLException e) {
			LOG.debug("SQLException encountered while executing : " + query, e);
		} finally {
			try {
				if (result != null) {
					result.close();
				}

				if (result2 != null) {
					result2.close();
				}

				if (result3 != null) {
					result3.close();
				}

				if (this.dbSource != null) {
					this.dbSource.disconnect();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection", e);
			}
		}

		return mustReturn;
	}

	private String getColorString(String msg, String colorCode) {

		String colString = "";
		String blank = "0";

		String[] myArr = msg.split(EA_LINE_DELIMITER, -1);

		String line = "";
		for (int i = 0; i < myArr.length; i++) {
			line = myArr[i];
			colString = colString + EA_LINE_DELIMITER;
			for (int index = 0; index < line.length(); index++) {
				try {
					if (line.charAt(index) != ' ') {
						colString = colString + colorCode;
					} else {
						colString = colString + blank;
					}
				} catch (IndexOutOfBoundsException exc) {
					colString = colString + blank;
				}
			}
		}

		return colString.substring(1);
	}

	/**
	 * Retrieves entrance kmMark from an object
	 * 
	 * @param event
	 *            - the event
	 * @param eqtId
	 *            - equipment id
	 * @return the kmMark
	 */
	public final float getEntranceKmMark(TEMEventDetail event, String eqtId) {
		StringBuffer query = new StringBuffer();
		ResultSet result = null;
		float entKmMark = 0.0f;

		try {
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}

			String roadName = event.getRoadName();

			query = new StringBuffer();
			query.append("SELECT ASSO_ENT FROM DBO.EWAY_LAYOUT WHERE OBJ_ID = '" + eqtId + "' AND DIR = "
					+ event.getDir());

			if (ExpresswayName.CTE.equalsIgnoreCase(roadName) || ExpresswayName.TUN.equalsIgnoreCase(roadName)) {
				query.append(" AND ROAD_NAME in ('CTE','TUN') ");
			} else {
				query.append(" AND ROAD_NAME LIKE '%" + roadName + "%'");
			}

			result = this.dbSource.executeSelectQuery(query.toString());

			if (result.next()) {
				String asso_ent = result.getString(1);
				if (!StringUtils.isEmpty(asso_ent)) {

					query = new StringBuffer();
					query.append("SELECT REF_POINT FROM EWAY_LAYOUT WHERE OBJ_ID='" + asso_ent + "' AND DIR = "
							+ event.getDir());

					if (ExpresswayName.CTE.equalsIgnoreCase(roadName) || ExpresswayName.TUN.equalsIgnoreCase(roadName)) {
						query.append(" AND ROAD_NAME in ('CTE','TUN') ");
					} else {
						query.append(" AND ROAD_NAME LIKE '%" + roadName + "%'");
					}

					result = this.dbSource.executeSelectQuery(query.toString());

					if (result.next()) {
						entKmMark = result.getFloat(1);
					}
				}
			}
		} catch (SQLException e) {
			LOG.error("Exception on getEntranceKmMark() - Unable to close resultset and/or close connection", e);
		} finally {
			try {
				if (result != null) {
					result.close();
				}

				if (this.dbSource != null) {
					this.dbSource.disconnect();
				}
			} catch (SQLException e) {
				LOG.error("Exception on getEntranceKmMark() -  Unable to close resultset and/or close connection", e);
			}
		}

		return entKmMark;
	}

	public boolean isEaDirectEntExi(String entExiName) {
		ResultSet result = null;
		String query = "";

		boolean isDirectEntExi = true;

		try {
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}
			query = "SELECT count(*) cnt FROM DBO.EAC_OBJECT_LAYOUT WHERE assoc_ref_point LIKE '%" + entExiName + "%'";
			result = this.dbSource.executeSelectQuery(query);
			if (result.next()) {
				if (result.getInt("cnt") > 0) {
					isDirectEntExi = false;
				}
			}
		} catch (SQLException e) {
			LOG.debug("Error in isEaDirectEntExi for entrance/exit name " + entExiName, e);
		} finally {
			try {
				if (result != null) {
					result.close();
				}

				if (this.dbSource != null) {
					this.dbSource.disconnect();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection", e);
			}
		}
		return isDirectEntExi;
	}

	/**
	 * Remove null direction from incident message
	 * 
	 * @author WangDa
	 * @param incidentMsg
	 * @return
	 */
	public String removeNullDirection(String incidentMsg) {
		if (incidentMsg.contains("(null)")) {
			if (incidentMsg.contains(" (null),")) {
				return incidentMsg.replace(" (null),", "");
			} else {
				return incidentMsg.replace("(null)", "");
			}
		} else {
			return incidentMsg;
		}
	}
	
	//fix for Full Graphic EA linked IRs- multiEaEventsProcessForFullGraphic(...) merge full graphic msg
	//but do not merge text msg. track this so that rule can merge text msg instead.
	public final int getLinkingScenarioNo() { 
		return this.linkingScenarioNo;
	}

	public final void setLinkingScenarioNo(final int linkingScenarioNo) {
		this.linkingScenarioNo = linkingScenarioNo;
	}
	

	/**
	 * Check whether the expressway name for the new VMS still not activated
	 * 
	 * @param ewayName
	 *            - the expressway name
	 * @return true if the expressway name for new vms is disabled
	 */
	public static boolean isEwayForNewVMSDisabled(String ewayName) {
		final String disabledEwayNameList = TEMPpty.disabledEwayNameForEEVMS;

		if (!StringUtils.isEmpty(disabledEwayNameList) && !StringUtils.isEmpty(ewayName)) {
			StringTokenizer st = new StringTokenizer(disabledEwayNameList, ",");
			while (st.hasMoreTokens()) {
				final String disabledEwayName = st.nextToken();

				if (ewayName.trim().equalsIgnoreCase(disabledEwayName.trim())) {
					LOG.trace("EWAY[" + ewayName + "] is disabled.");
					return true;
				}
			}
		}

		return false;
	}
	
	
	/**
	 * Split a given road name into 2 lines.
	 * Split with best effoct (split where the space located), unless it cannot be done.
	 * 
	 * @author tphang
	 * 
	 * @param roadName
	 *            - the spliting road name
	 * @param maxChar
	 *            - the max. char for each of the line
	 * @return a vector contain 2 splitted roadname lines.
	 */
	private Vector splitEACRoadName2Lines( String roadName, final int maxChar){
		int numOfChar = 0;
		Vector processString = new Vector();
		StringBuffer line1 = new StringBuffer();
		StringBuffer line2 = new StringBuffer();
		
		// separate the name by space
		String[] token = roadName.split("\\ ");
		
		// Check if any of the token is longer than max char allowed, if yes, normal spliting.
		int numOfToken = token.length;
		for(int i=0; i<numOfToken; i++){
			String currString = token[i];
			currString = currString.trim();
			numOfChar = numOfChar + currString.length();
			if(currString.length()>=maxChar){
				processString = normalRoadNameSpliting2Lines(roadName, maxChar);
				return processString;
			}
		}
		
		// if the number of characters of road name itself is already too long for 2 lines, normal spliting.
		boolean isLongRoadName = (( numOfToken - 2 ) + numOfChar) > (2*maxChar);	// new line can further remove 1 space.
		if(isLongRoadName){
			processString = normalRoadNameSpliting2Lines(roadName, maxChar);
			return processString;
		}
		
		// Try to fill in the lines, fill the 1st line first. 
		// Once the 1st line cannot be filled, fill the 2nd line.
		boolean line1IsFull = false;
		for(int i=0; i<numOfToken; i++){
			String currString = token[i];
			currString = currString.trim();
			
			if(!line1IsFull){
				boolean line1CanFit = ( line1.length() + currString.length() + 1 )<=maxChar;
				if(line1CanFit){
					line1.append(currString+" ");
				}else{
					line1IsFull=true;
					line2.append(currString+" ");
				}
			}else{
				line2.append(currString+" ");
			}
		}
		
		// Double check before return.
		boolean resultTooLong = ( line2.toString().trim().length() > maxChar ) || ( line1.toString().trim().length() > maxChar );
		if( resultTooLong ){
			processString = normalRoadNameSpliting2Lines(roadName, maxChar);
			return processString;
		}
		
		// Else, road name can be divided into 2 lines nicely.
		processString.add(line1.toString().trim());
		processString.add(line2.toString().trim());
		
		
		return processString;
	}
	
	
	/**
	 * Split a given road name into 2 lines.
	 * Without caring the readability of the resulting roadname, 
	 * 	simply fill in the first line and then the second.
	 * 
	 * @author tphang
	 * @param roadName
	 *            - the spliting road name
	 * @param maxChar
	 *            - the max. char for each of the line
	 * @return a vector contain 2 splitted roadname lines.
	 */
	private Vector normalRoadNameSpliting2Lines(final String roadName, final int maxChar){
		Vector processString = new Vector();
		String line1 = "";
		String line2 = "";
		line1 = roadName.substring(0, maxChar);
		line2 = roadName.substring(maxChar);
		processString.add(line1);
		processString.add(line2);
		return processString;
	}
	
	/**
	 * Function to get suitable roadname for equipment, when the HEAVY TRAFFIC/CONGESTION is on EAC. Different location of the equipment should propose location correspondingly.
	 * 
	 * @param eacID
	 * 			- Event EAC ID
	 * @param eventLoc
	 * 			- Event Location (RoadName)
	 * @param dir
	 * 			- The direction of the event
	 * @param congtStartPt
	 * 			- The km marking of the congestion start point.
	 * @param congtEndPt
	 * 			- The km marking of the congestion end point
	 * @param eqtID
	 * 			- The checking equipment ID.
	 * @return 2 strings in array. 1.) the suitable roadname based on the location of the equipment in the congestion queue. 2.) the corresponding short name
	 */
	public String[] getEACCongtRefRoadNameForEqt( final String eacID, final String eventLoc, final int dir, final float congtStartPt, final float congtEndPt, final String eqtID ){
		String[] result = new String[]{"",""};
		String roadTypeEAC = "EAC";
		String roadTypeNonEAC = null;
		
		if(!isEACID(eacID)){
			String referLocationString = eventLoc;
			String referShortNameString = getShortRoadNameByRoadName(eventLoc,congtStartPt, roadTypeNonEAC);
			result[0] = referLocationString;
			result[1] = referShortNameString;
			return result;
		}
		
		String eqtLoc = getEqtLoc(eqtID, dir);
		float eqtRefPoint = getEqtRefPoint(eqtID, dir);
		boolean isEqtOnEAC = isEACID(eqtLoc);
		boolean isOnSameEAC = eacID.equals(eqtLoc);
		boolean isInTheCongt = (dir==1)? (congtStartPt<=eqtRefPoint && eqtRefPoint<=congtEndPt) : (congtStartPt>=eqtRefPoint && eqtRefPoint>=congtEndPt);
		
		String[] specialCaseEqtRoadName = getSpecialCaseEqtLoc(eacID, eqtID, dir, congtStartPt, congtEndPt);
		if(!(specialCaseEqtRoadName[0]==null||specialCaseEqtRoadName[0].isEmpty())){
			return specialCaseEqtRoadName;
		}
		
		boolean isValidEqt = !eqtLoc.isEmpty() && eqtRefPoint!=-1;
		if(!isValidEqt){
			String referLocationString = eventLoc;
			String referShortNameString = getShortRoadNameByRoadName(eventLoc,congtStartPt, roadTypeNonEAC);
			result[0] = referLocationString;
			result[1] = referShortNameString;
			return result;
		}
		
		// if the equipment is on EAC, depend on whether it is on the queue (also need to make sure we are refering to the same EAC)
		if(isEqtOnEAC){
			if(isOnSameEAC){
				if(isInTheCongt){
					// if the equipment is in the congestion, propose "TO" event Location...
					String referLocationString = eventLoc;
					String referShortNameString = getShortRoadNameByRoadName(eventLoc,congtStartPt, roadTypeEAC);
					boolean shortNameNotFound = referShortNameString==null || referShortNameString.isEmpty();
					if(shortNameNotFound){
						// if cannot find, try to find it with less stringent condition.
						referShortNameString = getShortRoadNameByRoadName(eventLoc,congtStartPt, roadTypeNonEAC);
					}
					result[0] = referLocationString;
					result[1] = referShortNameString;
					return result;
				}else{
					// According to KB, outside congestion should be full graphic junction referring...
					// In the case this function get called, propose "AT" the end of congestion location...
					String referLocationString = getEACRoadNameFromKm(eacID, congtEndPt, dir);
					String referShortNameString = getShortRoadNameByRoadName(referLocationString, congtEndPt, roadTypeEAC);
					boolean shortNameNotFound = referShortNameString==null || referShortNameString.isEmpty();
					if(shortNameNotFound){
						// if cannot find, try to find it with less stringent condition.
						referShortNameString = getShortRoadNameByRoadName(eventLoc,congtStartPt, roadTypeNonEAC);
					}
					result[0] = referLocationString;
					result[1] = referShortNameString;
					return result;
				}
			}else{
				// if the equipment is on another EAC, get the corresponding connecting road name
				return getEACAffectingEACCongtReferredRoadName(eqtID, eacID, eqtLoc, dir, congtStartPt, congtEndPt);
			}
		}else{
			// if Equipment is not on the EAC, it should be on CN/LR.
			// we then need to find the which road CN/LR is connecting to..
			String CNLRConnectingRoadName = getEqtLoc(eqtLoc, dir);
			float CNLRConnectingRefPoint = getEqtRefPoint(eqtLoc, dir);
			
			if(!CNLRConnectingRoadName.equals(eacID)){
				// if it is still not the targeted EAC road, propose "TO" event Location...
				String referLocationString = eventLoc;
				String referShortNameString = getShortRoadNameByRoadName(eventLoc,congtStartPt, roadTypeEAC);
				boolean shortNameNotFound = referShortNameString==null || referShortNameString.isEmpty();
				if(shortNameNotFound){
					// if cannot find, try to find it with less stringent condition.
					referShortNameString = getShortRoadNameByRoadName(eventLoc,congtStartPt, roadTypeNonEAC);
				}
				result[0] = referLocationString;
				result[1] = referShortNameString;
				return result;
			}else{
				boolean isCNLRInTheCongt = (dir==1)? (congtStartPt>=CNLRConnectingRefPoint && CNLRConnectingRefPoint>=congtEndPt) : (congtStartPt<=CNLRConnectingRefPoint && CNLRConnectingRefPoint<=congtEndPt) ;
				if(isCNLRInTheCongt){
					// if the CN/LR is heading to the queue, propose "AT" the entering EAC road name.
					String referLocationString = getEACRoadNameFromKm(eacID, CNLRConnectingRefPoint, dir);
					String referShortNameString = getShortRoadNameByRoadName(referLocationString,CNLRConnectingRefPoint, roadTypeEAC);
					boolean shortNameNotFound = referShortNameString==null || referShortNameString.isEmpty();
					if(shortNameNotFound){
						// if cannot find, try to find it with less stringent condition.
						referShortNameString = getShortRoadNameByRoadName(eventLoc,congtStartPt, roadTypeNonEAC);
					}
					result[0] = referLocationString;
					result[1] = referShortNameString;
					return result;
				}else{
					// if the CN/LR is heading outside the queue, propose "AT" the end of congestion location...
					String referLocationString = getEACRoadNameFromKm(eacID, congtEndPt, dir);
					String referShortNameString = getShortRoadNameByRoadName(referLocationString,congtEndPt, roadTypeEAC);
					boolean shortNameNotFound = referShortNameString==null || referShortNameString.isEmpty();
					if(shortNameNotFound){
						// if cannot find, try to find it with less stringent condition.
						referShortNameString = getShortRoadNameByRoadName(eventLoc,congtStartPt, roadTypeNonEAC);
					}
					result[0] = referLocationString;
					result[1] = referShortNameString;
					return result;
				}
			}
		}
	}
	
	/**
	 * Test a given string  whether it is a EAC_ID
	 * 
	 * @author tphang
	 * @param eacID	
	 * 			- testing string
	 * @return true if eacID is a correct EAC_ID
	 */
	private boolean isEACID( final String eacID ){
		if(		eacID.equals("50") || 
				eacID.equals("51") || 
				eacID.equals("52") || 
				eacID.equals("53") || 
				eacID.equals("54") || 
				eacID.equals("55") || 
				eacID.equals("56") ||
				eacID.equals("57") ||
				eacID.equals("58") ||
				eacID.equals("59") )
			return true;
		return false;
	}
	
	/**
	 * Get the EAC roadname based on the EAC id and km marking.
	 * 
	 * @author tphang
	 * @param eacID 
	 * 			- The retrieving EAC ID.
	 * @param kmMarking	
	 * 			- The km marking to be retrieved.
	 * @return
	 */
	private String getEACRoadNameFromKm( final String eacID, final float kmMarking , final int dir){
		String roadName = "";
		ResultSet result = null;
		String query = "";
		String startCompare = (dir==1)? ("<=") : ("<=") ;
		String endCompare = (dir==1)? (">=") : (">=") ;
		
		// If it is not a EAC, return null string.
		if(!isEACID(eacID)){
			return roadName;
		}
		
		try {
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}
			
			query = "SELECT road_name FROM DBO.EAC_ROAD_CONFIG WHERE eac_id = '" + eacID + "' AND road_type = 'EAC' AND start_km " + startCompare + " " + kmMarking + " AND end_km " + endCompare + " " + kmMarking + " AND dir = " + dir;
			result = this.dbSource.executeSelectQuery(query);
			if (result.next()) {
				// If multiple hit, just retrieve the 1st one by default.
				roadName = result.getString("road_name");
			}
		} catch (SQLException e) {
			LOG.debug("Error in getEACRoadNameFromKm for eac " + eacID + " and kmMarking " + kmMarking, e);
		} finally {
			try {
				if (result != null) {
					result.close();
				}

				if (this.dbSource != null) {
					this.dbSource.disconnect();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection", e);
			}
		}
		if(roadName==null){
			roadName = "";
		}
		LOG.trace("The road name of EAC_"+eacID+" @ "+kmMarking+"km (dir="+dir+") is " + roadName);
		if(roadName.isEmpty()){
			LOG.trace("Warning: roadName cannot be retrieved, the query is: "+query);
		}
		return roadName;
	}
	
	private String[] getSpecialCaseEqtLoc(final String eacID, final String eqtID, final int dir, final float congtStart, final float congtEnd){
		String[] result = new String[]{"",""};
		
		// Marymount Road (lr) special case, it will propose for EAC 51 and 53
		if(eqtID.equals("RVMS_511507")){
			if(eacID.equals("51")){
				// Checked on Database
				result[0] = "Braddell Road";
				result[1] = "Braddell Rd";
				return result;
			}
			if(eacID.equals("53")){
				if(dir==1){
					// Checked on Database
					result[0] = "Upper Thomson Road";
					result[1] = "Upp Thomson Rd";
					return result;
				}else{
					if(congtStart>3.11){
						result[0] = "Upper Thomson Road";
						result[1] = "Upp Thomson Rd";
						return result;
					}else{
						result[0] = "Thomson Road";
						result[1] = "Thomson Rd";
						return result;
					}
				}
			}
		}
		
		return result;
	}
	
	private AdjoiningEACRecord getEACAffectingEACRecords(final String eqtID, final String eventEAC_ID, final String eqtlocEAC_ID, final int dir){
		AdjoiningEACRecord result =  null;
		DBConnect dbConnection = null;
		try {
			dbConnection = establishLiveConnection();
			String query = "SELECT "
					+ "ORIGIN_EAC, ORIGIN_DIR, ORIGIN_KM, CLOSURE_TYPE, ADJ_EAC, ADJ_DIR, ADJ_KM, AFFECTED_EQT "
					+ "FROM DBO.EAC_AFFECT_EAC_EQT "
					+ "WHERE "
					+ "AFFECTED_EQT=? AND ORIGIN_EAC=? AND ADJ_EAC=? ";
			
			PreparedStatement prepStatement = dbConnection.prepareStatement(query);
			prepStatement.setString(1, eqtID);
			prepStatement.setString(2, eventEAC_ID);
			prepStatement.setString(3, eqtlocEAC_ID);
			
			ResultSet rs = dbConnection.executeQueryPStmt(prepStatement);
			if(rs.next()){
				String ORIGIN_EAC = rs.getString("ORIGIN_EAC");
				int ORIGIN_DIR = rs.getInt("ORIGIN_DIR");
				float ORIGIN_KM = rs.getFloat("ORIGIN_KM");
				String CLOSURE_TYPE = rs.getString("CLOSURE_TYPE");
				boolean isTotalClosure = CLOSURE_TYPE.equals("TOTAL");
				String ADJ_EAC = rs.getString("ADJ_EAC");
				int ADJ_DIR = rs.getInt("ADJ_DIR");
				float ADJ_KM = rs.getFloat("ADJ_KM");
				String AFFECTED_EQT = rs.getString("AFFECTED_EQT");
				
				result = new AdjoiningEACRecord(ORIGIN_EAC, ORIGIN_DIR, ORIGIN_KM, isTotalClosure, 
						ADJ_EAC, ADJ_DIR, ADJ_KM, AFFECTED_EQT);
				LOG.info(
						"EAC Affecting EAC Found - " + result.toString());
			}
		} catch (SQLException e) {
			LOG.error("DBConnection cannot be secured... ", e);
		} finally {
			try {
				endLiveConnection(dbConnection);
			} catch (SQLException e) {
				LOG.error("DBConnection cannot be released ... ", e);
			}
		}
		return result;
	}
	
	private DBConnect establishLiveConnection() throws SQLException {
		DBConnect dbconnectLive = null;
		try {
			LOG.debug("Establishing Live Connection");
			dbconnectLive = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLLive, TEMPpty.dbUserLive,
					TEMPpty.dbPasswordLive);
		} catch (final SQLException e) {
			LOG.error("Exception in ObjectList.establishLiveConnection(): " + e.getMessage(), e);
			throw e;
		}
		return dbconnectLive;
	}

	private void endLiveConnection(final DBConnect dbconnectLive) throws SQLException {
		try {
			LOG.debug("Ending Live Connection");
			if (dbconnectLive == null) {
				return;
			}
			dbconnectLive.dbClose();
		} catch (final SQLException e) {
			LOG.error("Exception in ObjectList.endLiveConnection(): " + e.getMessage(), e);
			throw e;
		}
	}
	
	/**
	 * get Road name for the case of EAC affecting EAC for Heavy Traffic case.
	 * 
	 * @param eqtID
	 * 			equipment ID
	 * @param eventEAC_ID
	 * 			Event EAC ID
	 * @param eqtlocEAC_ID
	 * 			Equipment EAC_ID
	 * @param dir
	 * 			direction of the event
	 * @param congtStartKM
	 * 			congestion starting KM
	 * @param congtEndKM
	 * 			congestion ending KM
	 * @author tphang
	 * @return the connecting road name and corresponding short name
	 */
	private String[] getEACAffectingEACCongtReferredRoadName(final String eqtID, final String eventEAC_ID, final String eqtlocEAC_ID, final int dir, final float congtStartKM, final float congtEndKM){
		String[] result = new String[]{"",""};
		String roadTypeEAC = "EAC";
		String roadTypeNonEAC = null;

		AdjoiningEACRecord affectedEACDetails = getEACAffectingEACRecords(eqtID, eventEAC_ID, eqtlocEAC_ID, dir);
		boolean notFound = affectedEACDetails == null;
		if(notFound){
			return result;
		}
		
		float connectingKM = affectedEACDetails.get_originKM();

		LOG.trace("EAC " + eventEAC_ID + " affecting EAC " + eqtlocEAC_ID
				+ " detected. Eqt: " + eqtID);
		boolean isInCongt;
		if (dir == 1) {
			isInCongt = congtEndKM < connectingKM
					&& connectingKM < congtStartKM;
		} else {
			isInCongt = congtStartKM < connectingKM
					&& connectingKM < congtEndKM;
		}

		if (isInCongt) {
			// if the connecting portion of these 2 EAC is in the congestion, we
			// take the road name of connecting portion...

			String referLocationString = getEACRoadNameFromKm(eventEAC_ID, connectingKM, dir);
			String referShortNameString = getShortRoadNameByRoadName(referLocationString, connectingKM, roadTypeEAC);
			boolean shortNameNotFound = referShortNameString==null || referShortNameString.isEmpty();
			if(shortNameNotFound){
				// if cannot find, try to find it with less stringent condition.
				referShortNameString = getShortRoadNameByRoadName(referLocationString, connectingKM, roadTypeNonEAC);
			}
			result[0] = referLocationString;
			result[1] = referShortNameString;
		} else {
			// if the connecting portion of these 2 EAC is NOT in the
			// congestion, , we take the road name of the end of congestion...
			String referLocationString = getEACRoadNameFromKm(eventEAC_ID, congtEndKM, dir);
			String referShortNameString = getShortRoadNameByRoadName(referLocationString, congtEndKM, roadTypeEAC);
			boolean shortNameNotFound = referShortNameString==null || referShortNameString.isEmpty();
			if(shortNameNotFound){
				// if cannot find, try to find it with less stringent condition.
				referShortNameString = getShortRoadNameByRoadName(referLocationString, connectingKM, roadTypeNonEAC);
			}
			result[0] = referLocationString;
			result[1] = referShortNameString;
		}
		return result;
	}
	
	/**
	 * Retrieve the location ID for a given equipment.
	 * @author tphang
	 * @param eqtID
	 * 			- The asking equipment ID. 
	 * @return	"", if the equipment cannot be found; otherwise, the obj_location_id will be returned.
	 */
	private String getEqtLoc(final String eqtID, final int dir){
		ResultSet result = null;
		String query = "";
		String eqtLoc = "";
		
		try {
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}
			query = "SELECT OBJ_LOCATION_ID FROM DBO.EAC_OBJECT_LAYOUT WHERE OBJ_ID = '" + eqtID + "'";
			result = this.dbSource.executeSelectQuery(query);
			if (result.next()) {
				eqtLoc = result.getString("OBJ_LOCATION_ID");
			}
		} catch (SQLException e) {
			LOG.debug("Error in getEqtLoc for eqt " + eqtID, e);
		} finally {
			try {
				if (result != null) {
					result.close();
				}

				if (this.dbSource != null) {
					this.dbSource.disconnect();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection", e);
			}
		}
		return eqtLoc;
	}
	
	/**
	 * Retrieve the ref point for a given equipment.
	 * @author tphang
	 * @param eqtID
	 * 			- The asking equipment ID. 
	 * @return	-1, if the equipment cannot be found; otherwise, the refpoint will be returned.
	 */
	private float getEqtRefPoint(final String eqtID, final int dir){
		ResultSet result = null;
		String query = "";
		float refPoint = (float)-1;
		
		try {
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}
			query = "SELECT ref_point FROM DBO.EAC_OBJECT_LAYOUT WHERE obj_id = '" + eqtID + "'";
			result = this.dbSource.executeSelectQuery(query);
			if (result.next()) {
				refPoint = result.getFloat("ref_point");
			}
		} catch (SQLException e) {
			LOG.debug("Error in getEqtRefPoint for eqt " + eqtID, e);
		} finally {
			try {
				if (result != null) {
					result.close();
				}

				if (this.dbSource != null) {
					this.dbSource.disconnect();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection", e);
			}
		}
		return refPoint;
	}
	
	/**
	 * Get the short road name by the original roadName
	 * @param roadName
	 * 			- Requesting road name
	 * @return	the short road name if it is found; otherwise, "".
	 */
	public String getShortRoadNameByRoadName(String roadName, double kmMarking, String roadType){
		ResultSet result = null;
		String query = "";
		String shortName = "";
		DecimalFormat df2 = new DecimalFormat(".##");
		
		try {
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}
			query = "SELECT short_name FROM DBO.EAC_ROAD_CONFIG WHERE road_name = '" + roadName + "' and start_km <= " + df2.format(kmMarking) + " and end_km >= " + df2.format(kmMarking);
			
			boolean specifiedRoadType = roadType != null && !roadType.isEmpty();
			if (specifiedRoadType) {
				query += " and road_type='" + roadType + "'";
			}
			
			result = this.dbSource.executeSelectQuery(query);
			if (result.next()) {
				// all the short name should be the same if the road name is the same.
				shortName = result.getString("short_name");
			}
		} catch (SQLException e) {
			LOG.debug("Error in getShortRoadNameByRoadName for eqt " + roadName, e);
		} finally {
			try {
				if (result != null) {
					result.close();
				}

				if (this.dbSource != null) {
					this.dbSource.disconnect();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection", e);
			}
		}
		LOG.debug("The short name for " + roadName+" is " + shortName);
		return shortName;
	}
	
	/**
	 * Check if a given road id is an connecting road and both ends are EACs.
	 * 
	 * @param connectingRoadID
	 * @return true, only if it connectingRoadID is a connecting road and both ends are EACs.
	 */
	public boolean isConnectingEACtoEAC(String connectingRoadID){
		ResultSet result = null;
		String query = "";
		String DIR_NAME = "";
		String ORIGIN_NAME = "";
		boolean isEACtoEAC = false;
		try {
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}
			query = "SELECT DIR_NAME, ORIGIN_NAME FROM DBO.EAC_ROAD_CONFIG WHERE ROAD_ID = '" + connectingRoadID + "' AND ROAD_TYPE = 'CN'";
			result = this.dbSource.executeSelectQuery(query);
			if (result.next()) {
				// all the short name should be the same if the road name is the same.
				DIR_NAME 	= result.getString("DIR_NAME");
				ORIGIN_NAME = result.getString("ORIGIN_NAME");
				
				boolean fromEACtoEAC = isEACID(DIR_NAME) && isEACID(ORIGIN_NAME);
				if(fromEACtoEAC){
					isEACtoEAC = true;
				}
			}
		} catch (SQLException e) {
			LOG.debug("Error in isConnectingEACtoEAC for road_id " + connectingRoadID, e);
		} finally {
			try {
				if (result != null) {
					result.close();
				}

				if (this.dbSource != null) {
					this.dbSource.disconnect();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection", e);
			}
		}
		return isEACtoEAC;
	}
	
	public String getConnectingRoadHeadingRoadName(String connectingRoadID, int dir){
		ResultSet result = null;
		String query = "";
		String headingRoadName = null;
		String DIR_NAME = null;
		String ORIGIN_NAME = null;
		int AdjoiningDIR = dir;
		boolean foundRoadConfiguration = false;
		
		try {
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}
			query = "SELECT DIR_NAME, ORIGIN_NAME, DIR FROM DBO.EAC_ROAD_CONFIG WHERE ROAD_ID = '" + connectingRoadID + "' AND ROAD_TYPE = 'CN' AND DIR IN ( 0, " + dir + ")";
			result = this.dbSource.executeSelectQuery(query);
			if (result.next()) {
				foundRoadConfiguration = true;
			} else {
				// If it cannot be found with the dir information, try to find the road config without the dir condition
				query = "SELECT DIR_NAME, ORIGIN_NAME, DIR FROM DBO.EAC_ROAD_CONFIG WHERE ROAD_ID = '" + connectingRoadID + "' AND ROAD_TYPE = 'CN'";
				result = this.dbSource.executeSelectQuery(query);
				if (result.next()) {
					foundRoadConfiguration = true;
				}
			}

			if(foundRoadConfiguration){
				// all the short name should be the same if the road name is the same.
				DIR_NAME 	= result.getString("DIR_NAME");
				ORIGIN_NAME = result.getString("ORIGIN_NAME");
				AdjoiningDIR = result.getInt("DIR");
				
				// Getting the road name that is infront the incident, not behind.
				headingRoadName = dir == 1 ? DIR_NAME : ORIGIN_NAME;
				
				boolean isHeadingRoadOnEAC = isEACID(headingRoadName);
				if(isHeadingRoadOnEAC){
					// EAC road name need to be further dig out...
					float connectingRoadKmMarking = getEacObjectKmMarking(connectingRoadID, headingRoadName);
					// Added by Zhe Rui: Should search the EAC Road Name using Event reference point instead of EAC road reference point
					if(connectingRoadID.equals("cn_bedoksthave1")) {
						connectingRoadKmMarking = 0.11f;
					}
					String headingFullRoadName = getEACRoadNameFromKm( headingRoadName, connectingRoadKmMarking, AdjoiningDIR);
					String roadTypeEAC = "EAC";
					String roadTypeNonEAC = null;
					headingRoadName = getShortRoadNameByRoadName(headingFullRoadName, connectingRoadKmMarking, roadTypeEAC).trim();
					boolean shortNameNotFound = headingRoadName==null || headingRoadName.isEmpty();
					if(shortNameNotFound){
						// if cannot find, try to find it with less stringent condition.
						headingRoadName = getShortRoadNameByRoadName(headingFullRoadName, connectingRoadKmMarking, roadTypeNonEAC);
					}
				}
			}
		} catch (SQLException e) {
			LOG.debug("Error in isConnectingEACtoEAC for road_id " + connectingRoadID, e);
		} finally {
			try {
				if (result != null) {
					result.close();
				}

				if (this.dbSource != null) {
					this.dbSource.disconnect();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection", e);
			}
		}
		
		return headingRoadName;
	}
	
	private float getEacObjectKmMarking(String objectID, String EacID){
		ResultSet result = null;
		String query = "";
		float kmMarking = (float)-1.0;
		
		try {
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}
			
			query = "SELECT REF_POINT FROM DBO.EAC_OBJECT_LAYOUT WHERE OBJ_ID='"+objectID+"' AND OBJ_LOCATION_ID = '"+EacID+"'";
			result = this.dbSource.executeSelectQuery(query);
			if (result.next()) {
				kmMarking = result.getFloat("REF_POINT");
			}
			
		} catch (SQLException e) {
			LOG.debug("Error in getEacObjectKmMarking for objectID " + objectID, e);
		} finally {
			try {
				if (result != null) {
					result.close();
				}

				if (this.dbSource != null) {
					this.dbSource.disconnect();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection", e);
			}
		}
		
		return kmMarking;
	}
	
	public boolean isKPEExit(String locDetail){
		return TEMPpty.isKPEEntranceExit(locDetail);
	}
	
	public boolean isMCEExit(String locDetail){
		return TEMPpty.isMCEEntranceExit(locDetail);
	}
	
	public String getRefRdFOUP(String eac, int dir, double kmMarking){
		try{
			// 20161212 - Tian He 
			// LTA want only show "Aft" for At-grade Road referencing point.
			// No "Bef" will be shown.
			return getAftOnlyRefRdInfoFOUP(eac, dir, kmMarking, "OBJ_SHORT_NAME");
			//return getNearestRefRdInfoFOUP(eac, dir, kmMarking, "OBJ_SHORT_NAME");
		} catch (Exception e){
			LOG.error("Error in getRefRdFOUP().", e);
			return null;
		}
	}
	
	public String getAtAftRefRdFOUP(String eac, int dir, double kmMarking){
		try{
			// 20161212 - Tian He 
			// LTA want only show "Aft" for At-grade Road referencing point.
			// No "Bef" will be shown.
			return getAftOnlyRefRdInfoFOUP(eac, dir, kmMarking, "RELATIONSHIP");
			
//			String strRefKMMarking = getNearestRefRdInfoFOUP(eac, dir, kmMarking, "REF_POINT");
//			double refKMMarking = Double.valueOf(strRefKMMarking).doubleValue();
//			if(dir==1){
//				boolean isAfter = kmMarking>refKMMarking;
//				if(isAfter){
//					return afterMsg;
//				} else {
//					return befMsg;
//				}
//			} else {
//				boolean isAfter = kmMarking<refKMMarking;
//				if(isAfter){
//					return afterMsg;
//				} else {
//					return befMsg;
//				}
//			}
		} catch (Exception e){
			LOG.error("Error in getRefRdFOUP().", e);
			return "";
		}
		
	}
	
	private String getAftOnlyRefRdInfoFOUP(String eacID, int dir, double kmMarking, String DBFieldKey) {
		String result = null;
		ResultSet rs = null;
		
		try{
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}

			double nearestFOUPStartKM = getNearestFOUPStartPoint(eacID, dir, kmMarking);
			double nearestFOUPEndKM = getNearestFOUPEndPoint(eacID, dir, kmMarking);
			
			String KMComparator = dir==2?">":"<";
			String KMOppositeComparator = dir==2?"<":">";
			String query = "";
			query += "select ";
			query += "	OBJ_SHORT_NAME, ";
			query += "	REF_POINT, ";
			query += "	DISTANCE, ";
			query += "	RELATIONSHIP ";
			query += "from ";
			query += "(";
			query += "	(";
			// Getting 'After' Adjacent Road name Session
			query += "		select ";
			query += "			OBJ_SHORT_NAME, ";
			query += "			REF_POINT, ";
			query += "			ABS(REF_POINT-" + kmMarking + ") as DISTANCE, ";
			query += "			'Aft' as RELATIONSHIP ";
			query += "		from eac_object_layout ";
			query += "		where ";
			query += "			REF_POINT >=" + nearestFOUPStartKM + " and ";
			query += "			REF_POINT <=" + nearestFOUPEndKM + " and";
			query += "			OBJ_LOCATION_ID='" + eacID + "' and";
			query += "			DIR =" + dir + " and";
			query += "			OBJ_TYPE = 'REFPT' and";
			query += "			REF_POINT " + KMComparator + " " + kmMarking;
			query += "	)";
			query += "	UNION";
			query += "	(";
			// Getting 'Bef' Adjacent Road name Session
			query += "		select ";
			query += "			OBJ_SHORT_NAME, ";
			query += "			REF_POINT, ";
			query += "			ABS(REF_POINT-" + kmMarking + ")+100.0 as DISTANCE, ";
			query += "			'' as RELATIONSHIP ";
			query += "		from eac_object_layout ";
			query += "		where ";
			query += "			OBJ_LOCATION_ID='" + eacID + "' and";
			query += "			DIR =" + dir + " and";
			query += "			OBJ_TYPE = 'REFPT' and";
			query += "			REF_POINT " + KMOppositeComparator + " " + kmMarking;
			query += "	)";
			query += ") order by DISTANCE";
			LOG.info("getAftOnlyRefRdInfoFOUP() --> Query = " + query);
			rs = this.dbSource.executeSelectQuery(query);
			if (rs.next()) {
				result = rs.getString(DBFieldKey);
			}
		}catch(Exception e){
			LOG.error("Error in getAftOnlyRefRdInfoFOUP() for "+eacID+"["+eacID+"]["+kmMarking+"]["+DBFieldKey+"]", e);
		}finally{
			try {
				if (rs != null) {
					rs.close();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close DB ResultSet", e);
			}
		}
		
		return result;
	}
	
	private String getNearestRefRdInfoFOUP(String eacID, int dir, double kmMarking, String DBFieldKey) {
		ResultSet rs = null;
		String query = "";
		String result = null;
		
		try {
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}
			
			query = " select OBJ_ID, OBJ_SHORT_NAME, REF_POINT, DISTANCE from ("
					+ " select OBJ_ID, OBJ_SHORT_NAME, REF_POINT, (REF_POINT-"
					+ kmMarking
					+ ") as DISTANCE from eac_object_layout where obj_type in ('REFPT') and OBJ_LOCATION_ID='"
					+ eacID
					+ "' and dir="
					+ dir
					+ " and ref_point>"
					+ kmMarking
					+ " UNION "
					+ " select OBJ_ID, OBJ_SHORT_NAME, REF_POINT, ("
					+ kmMarking
					+ "-REF_POINT) as DISTANCE from eac_object_layout where obj_type in ('REFPT') and OBJ_LOCATION_ID='"
					+ eacID
					+ "' and dir="
					+ dir
					+ " and ref_point<"
					+ kmMarking
					+ " ) " + " order by DISTANCE asc";
			
			rs = this.dbSource.executeSelectQuery(query);
			if (rs.next()) {
				result = rs.getString(DBFieldKey);
			}
		} catch (SQLException e) {
			LOG.error("Error in getRefRdInfoFOUP() for "+eacID+"["+eacID+"]["+kmMarking+"]["+DBFieldKey+"]", e);
		} finally {
			try {
				if (rs != null) {
					rs.close();
				}

				if (this.dbSource != null) {
					this.dbSource.disconnect();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection", e);
			}
		}
		return result;
	}
	
	private double getNearestFOUPStartPoint(String eacID, int dir,
			double kmMarking) {
		double startPoint = 0.0;
		ResultSet rs = null;
		try {
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}
			
			String query = "  select START_KM, END_KM from eac_road_config where EAC_ID='"
					+ eacID + "' and Road_Type in ('FO','UP') and dir=" + dir
					+ " and start_km<=" + kmMarking + " order by start_km asc";
			
			rs = this.dbSource.executeSelectQuery(query);
			double lastEndPoint = -1.0;
			while (rs.next()) {
				double currStart = rs.getDouble("START_KM");
				double currEnd = rs.getDouble("END_KM");
				double compareToLastEnd = lastEndPoint-currStart;
				compareToLastEnd = compareToLastEnd>0?compareToLastEnd:0-compareToLastEnd;
				
				boolean lastEndSameWithCurrentStart = compareToLastEnd<0.001;
				if(!lastEndSameWithCurrentStart){
					startPoint = currStart;
				}
				lastEndPoint = currEnd;
			}
		} catch (Exception e) {
			LOG.error("Error in getNearestFOUPStartPoint() for " + eacID + "["
					+ eacID + "][" + kmMarking + "]", e);
		} finally {
			try {
				if (rs != null) {
					rs.close();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection",
						e);
			}
		}
		LOG.info("getNearestFOUPStartPoint() = " + startPoint + " for " + eacID + "["
				+ eacID + "][" + kmMarking + "]");
		return startPoint;
	}
	
	private double getNearestFOUPEndPoint(String eacID, int dir,
			double kmMarking) {
		double endPoint = 0.0;
		ResultSet rs = null;
		try {
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}
			
			String query = "  select START_KM, END_KM from eac_road_config where EAC_ID='"
					+ eacID + "' and Road_Type in ('FO','UP') and dir=" + dir
					+ " and END_KM >=" + kmMarking + " order by end_km desc";
			
			rs = this.dbSource.executeSelectQuery(query);
			double lastStartPoint = 10000.0;
			while (rs.next()) {
				double currStart = rs.getDouble("START_KM");
				double currEnd = rs.getDouble("END_KM");
				double compareToLastStart = lastStartPoint-currEnd;
				compareToLastStart = compareToLastStart>0?compareToLastStart:0-compareToLastStart;
				
				boolean lastStartSameWithCurrentEnd = compareToLastStart<0.001;
				if(!lastStartSameWithCurrentEnd){
					endPoint = currEnd;
				}
				lastStartPoint = currStart;
			}
		} catch (Exception e) {
			LOG.error("Error in getNearestFOUPEndPoint() for " + eacID + "["
					+ eacID + "][" + kmMarking + "]", e);
		} finally {
			try {
				if (rs != null) {
					rs.close();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection",
						e);
			}
		}
		LOG.info("getNearestFOUPEndPoint() = " + endPoint + " for " + eacID + "["
					+ eacID + "][" + kmMarking + "]");
		return endPoint;
	}
	
	// Shoulder is listed with number 11
	public final int isLaneClosed(final TEMEvent event, int laneNumber) {
		int isClosed = 1;
		int notClosed = 0;
		int result = notClosed;
		
		char[] laneBlock = event.getLaneBlockage().toCharArray();
		int totalLanes = laneBlock.length;
		
		boolean validLaneNumber = laneNumber>=1 && laneNumber <= 11;
		
		// if not valid lane number, return directly
		if(!validLaneNumber){
			return result;
		}
		
		int lanePosition = totalLanes-laneNumber;
		
		result = laneBlock[lanePosition]=='1'||laneBlock[lanePosition]=='9'? notClosed : isClosed;
		
		return result;
	}
	
	public final int isAnyNoneShoulderLaneClosed(final TEMEvent event) {
		int anyLanesClosed = 1;
		int noneClosed = 0;
		int result = noneClosed;
		
		int totalLanes = event.getLaneBlockage().toCharArray().length;
		
		// i==totalLanes case is purposely removed because last lane is shoulder
		for( int i=1; i<(totalLanes) && result!=anyLanesClosed; i++)
		{
			if(isLaneClosed(event, i) == 1)
			{
				result = anyLanesClosed;
			}
		}
		
		return result;
	}
	/**
	 * split the Event type detail based on maxChar
	 * if the eventypeDetail is 2 words (eg. "Flash Flood" then line2 is "Flash" and line3 is "Flood").
	 * if the eventypeDetail is one word more than 10 chars then it will be divided into line1 is "abcdefghij" and line2 is "_kl" + agr1.
	 * @param eventType =  event type detail
	 * @param maxChar = max char of line 2 (line2 of template 14 is 10)
	 * @param arg1 = for line 3 or line 4 (eg. "at")
	 * @param arg2 = for line 4 or line5 (eg. Junction)
	 * @return	String[] values. line2, line3, line4, line5
	 */
	public String[] formatJamMessage(String eventType, int maxChar, String arg1, String arg2) {

		String line2 = "";
		String line3 = "";
		String line4 = "";
		String line5 = "";
		if (eventType != null) {

			// System.out.println(eventType.length());
			if (eventType.length() > maxChar) {
				String[] b = eventType.trim().split(" ");
				if (b != null && b.length > 1) {
					line2 = b[0];
					line3 = b[1];
					line4 = arg1;
					line5 = arg2;
				} else {
					line2 = b[0].substring(0, maxChar);
					line3 = "_" + b[0].substring(maxChar) + " " + arg1;
					line4 = arg2;
				}

			} else {
				line2 = eventType;
				line3 = arg1;
				line4 = arg2;
			}
		}

		String[] values = { line2, line3, line4, line5 };
		return values;

	}
	
	/**
	 * Added by Su to get left reference road name.
	 * This method is used in Special Cases.
	 *  parameter eacId is Eac ID eg. 51 
	 * qEnd is variable refpoint (UpPoint/DnPoint/QendPoint) 
	 * dir is direction (1 or 2)
	 */
	public String getExitRefRoadName(final String eacId, final float qEnd, final int dir) {
		String lowerBound = "";
		String order = "";
		StringBuffer query = new StringBuffer();
		ResultSet result = null;
		String output = "";

		if (dir == 1) {
			lowerBound = "<= ";
			order = "DESC";
		} else {
			lowerBound = ">= ";
			order = "ASC";
		}

		try {
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}

			query = new StringBuffer();

			query.append("SELECT OBJ_SHORT_NAME FROM EAC_OBJECT_LAYOUT");
			query.append(" WHERE OBJ_LOCATION_ID = '" + eacId + "' AND REF_POINT " + lowerBound + qEnd);
			query.append(" AND DIR = " + dir + " AND PRIORITY_DIR = 2");
			query.append(" AND OBJ_TYPE = 'REFPT' ORDER BY REF_POINT " + order);

			result = this.dbSource.executeSelectQuery(query.toString());

			if (result.next()) {
				output = result.getString(1);
			}
		} catch (SQLException e) {
			LOG.debug("Unable to close resultset and/or close connection", e);
		} finally {
			try {
				if (result != null) {
					result.close();
				}

				if (this.dbSource != null) {
					this.dbSource.disconnect();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection", e);
			}
		}

		return (output != null) ? output : "";
	}
	
	/**
	 * Added by Su to get left reference road KM
	 *  This method is used in Special
	 * Case parameter eacId is Eac ID eg. 51 
	 * qEnd is variable refpoint (UpPoint/DnPoint/QendPoint) 
	 * dir is direction (1 or 2)
	 */
	public float getExitRefRoadKm(final String eacId, final float qEnd, final int dir, final String locdetail) {
		String lowerBound = "";
		String order = "";
		StringBuffer query = new StringBuffer();
		ResultSet result = null;
		float output = 0.0f;

		if (dir == 1) {
			lowerBound = "<= ";
			order = "DESC";
		} else {
			lowerBound = ">= ";
			order = "ASC";
		}

		try {
			if (this.dbSource == null) {
				this.dbSource = (new DbSource()).getDbSource();
			}

			if (!this.dbSource.isConnected()) {
				this.dbSource.connect();
			}

			query = new StringBuffer();

			query.append("SELECT REF_POINT FROM EAC_OBJECT_LAYOUT");
			query.append(" WHERE OBJ_LOCATION_ID = '" + eacId + "' AND REF_POINT " + lowerBound + qEnd);
			query.append(" AND DIR = " + dir + " AND PRIORITY_DIR = 2");
			query.append(" AND OBJ_TYPE = 'REFPT' ORDER BY REF_POINT " + order);

			result = this.dbSource.executeSelectQuery(query.toString());

			if (result.next()) {
				output = result.getFloat(1);
			}
		} catch (SQLException e) {
			LOG.debug("Unable to close resultset and/or close connection", e);
		} finally {
			try {
				if (result != null) {
					result.close();
				}

				if (this.dbSource != null) {
					this.dbSource.disconnect();
				}
			} catch (SQLException e) {
				LOG.debug("Unable to close resultset and/or close connection", e);
			}
		}

		return output;
	}
}
