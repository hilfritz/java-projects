package itransport.tem.ruleengine.db;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;
import java.util.Vector;

import oracle.jdbc.OracleResultSet;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import ilog.rules.dbms.IlrDbDataSource;
import itransport.tem.common.Action;
import itransport.tem.common.AdjoiningEACRecord;
import itransport.tem.common.TEMEvent;
import itransport.tem.common.glide.ActiveSPLock;
import itransport.tem.common.tunnel.FISSign;
import itransport.tem.common.tunnel.FMSSign;
import itransport.tem.constants.EquipmentType;
import itransport.tem.constants.EventType;
import itransport.tem.constants.ExpresswayName;
import itransport.tem.constants.LocationCode;
import itransport.tem.constants.LocationType;
import itransport.tem.db.DBConnect;
import itransport.tem.ime.TEMEngine;
import itransport.tem.ime.TEMException;
import itransport.tem.ruleengine.Config;
import itransport.tem.ruleengine.Site;
import itransport.tem.ruleengine.SiteInfo;
import itransport.tem.ruleengine.SitePlanGenerator;
import itransport.tem.ruleengine.TEMEventDetail;
import itransport.tem.ruleengine.emas.Eway;
import itransport.tem.ruleengine.emas.LUSSignDetail;
import itransport.tem.ruleengine.emas.TEDSignDetail;
import itransport.tem.ruleengine.emas.TEPSignDetail;
import itransport.tem.ruleengine.emas.TIDSignDetail;
import itransport.tem.ruleengine.emas.TIPSignDetail;
import itransport.tem.ruleengine.emas.TMDSignDetail;
import itransport.tem.ruleengine.emas.TSDSignDetail;
import itransport.tem.ruleengine.emas.TSPSignDetail;
import itransport.tem.ruleengine.emas.TTDSignDetail;
import itransport.tem.ruleengine.emas.TTPSignDetail;
import itransport.tem.ruleengine.emas.intf.ITEPSignInfo;
import itransport.tem.ruleengine.emas.intf.ITIPSignInfo;
import itransport.tem.ruleengine.emas.intf.ITSPSignInfo;
import itransport.tem.ruleengine.emas.intf.ITTPSignInfo;
import itransport.tem.ruleengine.emasarterial.AVMSSign;
import itransport.tem.ruleengine.emasarterial.CVMSDetail;
import itransport.tem.ruleengine.emasarterial.RVMSDetail;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;
import itransport.utils.StringUtil;

public class ObjectList {
	private static final int LUS_PICCODE_RED_ZONE = 1;
	private static final int LUS_PICCODE_AMBER_ZONE = 5;

	private static final Log LOG = LogFactory.getLog(ObjectList.class);

	private static DataConfig dataConfig = DataConfig.getDataConfig();
	private IlrDbDataSource dataSource = null;

	// private static final int maxNumOfRoutes = 50;
	public Vector allObjects;
	private final Vector affectedTID;
	private final Vector affectedTMD;
	private final Vector affectedTTD;
	private final Vector affectedTSD;
	private final Vector affectedTED;
	private Vector affectedFMS;
	private final Vector affectedAPSLock;

	private Vector divertExit;
	private final Vector firstExitList_;
	private EwayObject problemEwayEntrance;
	private Vector affectedSiteInfoList;
	public int degreeOfSat;
	private final float[] aer = { 0.0F, 0.0F };
	private int evtCloseToJointPt;
	private boolean findEnoughAffectedTIDs;
	public Hashtable ewayConfigTable;
	private int flagOfAffectingKPE;
	/**
	 * WangDa added for MCE version
	 */
	private int flagOfAffectingMCE;
	private Vector affectedFIS;
	private Vector affectedLUS;

	// STAN: EA
	private Vector affectedAVMS = new Vector();
	private int eaEndOfAZScaled = -1;
	private int eaEndOfJZScaled = -1;
	private int eaEndOfGZScaled = -1;
	private int scaleFactor = 10000;
	private float floatScaleFactor = scaleFactor;

	private static float AzEnd = 0.0F;
	private static float AzEndEvent2 = 0.0F;

	private static float JzEnd = 0.0F;
	private static float JzEndEvent2 = 0.0F;

	private static double GzEnd = 0.0;
	private static double GzEndEvent2 = 0.0;

	private final static String ADJ_GUIDE_ZONE = "ADJ_GUIDE_ZONE";
	private final static String DIRECT_CN_LR = "Direct/Leading Cn Lr";
	private final static String ALERT_ZONE = "ALERT_ZONE";
	private final static String JAM_ZONE = "JAM_ZONE";
	private final static String GUIDE_ZONE = "GUIDE_ZONE";
	
	private final static String DUPLICATE_KEY_LIST = "ea_westcoasthwfoew,ea_westcoasthwfoew2,ea_westcoasthwfowe,ea_westcoasthwfowe2";
	private final static String DELIMITOR_SAME_INFO_LIST = ",";
	private final static String EXCEPTION_DIRECT_CNLR = "lr_lor6toapayoh";
	
	// Added by Tian He (2014/10/09),
	// 		to indicate it is Eway affecting CN case when setAffectedEqtEACnLr is called. Because equipment on CN/LR in this case should be in adj-guide zone
	private boolean isEwayAffectingCN = false;

	public float getAzEnd() {
		return AzEnd;
	}

	public void setAzEnd(float AzEnd) {
		this.AzEnd = AzEnd;
	}

	public float getAzEndEvent2() {
		return this.AzEndEvent2;
	}

	public void setAzEndEvent2(float AzEndEvent2) {
		this.AzEndEvent2 = AzEndEvent2;
	}

	public float getJzEnd() {
		return JzEnd;
	}

	public void setJzEnd(float JzEnd) {
		this.JzEnd = JzEnd;
	}

	public float getJzEndEvent2() {
		return this.JzEndEvent2;
	}

	public void setJzEndEvent2(float JzEndEvent2) {
		this.JzEndEvent2 = JzEndEvent2;
	}

	public double getGzEnd() {
		return GzEnd;

	}

	public void setGzEnd(double GzEnd) {
		this.GzEnd = GzEnd;
	}

	public double getGzEndEvent2() {
		return this.GzEndEvent2;
	}

	public void setGzEndEvent2(double GzEndEvent2) {
		this.GzEndEvent2 = GzEndEvent2;
	}

	public ObjectList() {
		this.firstExitList_ = new Vector();
		this.evtCloseToJointPt = 0;
		this.findEnoughAffectedTIDs = true;
		this.flagOfAffectingKPE = -99;
		this.allObjects = new Vector();
		this.affectedTID = new Vector();
		this.affectedTMD = new Vector();
		this.affectedTTD = new Vector();
		this.affectedTSD = new Vector();
		this.affectedTED = new Vector();
		this.affectedFMS = new Vector();
		this.affectedFIS = new Vector();
		this.affectedLUS = new Vector();
		this.affectedSiteInfoList = new Vector();
		this.affectedAVMS = new Vector();
		this.affectedAPSLock = new Vector();
	}

	public final Vector getAffectedAPSLockList() {
		for (int i = 0; i < affectedAPSLock.size(); i++) {
			for (int j = i + 1; j < affectedAPSLock.size(); j++) {
				if (((ActiveSPLock) affectedAPSLock.get(i)).getEqtSiteID().equals(
						((ActiveSPLock) affectedAPSLock.get(j)).getEqtSiteID())) {
					affectedAPSLock.remove(j);
				}
			}
		}

		return this.affectedAPSLock;
	}

	public final Vector getAffectedTIDList() {
		Vector filteredTIDList = new Vector();
		for (int i = 0; i < this.affectedTID.size(); i++) {
			Object obj = this.affectedTID.get(i);
			if (obj instanceof TIDSignDetail || obj instanceof TMDSignDetail) {
				if (!filteredTIDList.contains(obj)) {
					filteredTIDList.add(obj);
				}
			}
		}
		return filteredTIDList;
	}

	public final Vector getAffectedTIPList() {
		Vector filteredTIPList = new Vector();
		for (int i = 0; i < this.affectedTID.size(); i++) {
			Object obj = this.affectedTID.get(i);
			if (obj instanceof TIPSignDetail) {
				if (!filteredTIPList.contains(obj)) {
					filteredTIPList.add(obj);
				}
			}
		}

		return filteredTIPList;
	}

	public Vector getAffectedAVMS() {
		// YL added for ordering the EA equipment list according to different
		// zone types - 20120119

		Collections.sort(affectedAVMS, new Comparator() {
			int value = 0;

			public int compare(final Object o1, final Object o2) {
				final int ztV1 = ((AVMSSign) o1).getZoneTypeCode();
				final int ztV2 = ((AVMSSign) o2).getZoneTypeCode();

				if (ztV1 < ztV2) {
					this.value = -1;
				} else if (ztV1 > ztV2) {
					this.value = 1;
				} else if (ztV1 == ztV2) {
					this.value = 0;
				}
				return this.value;
			}
		});

		return affectedAVMS;
	}

	public static void sortVectorByZoneType(final Vector v) {
	}

	public void setAffectedAVMS(Vector affectedAVMS) {
		this.affectedAVMS = affectedAVMS;
	}

	public final Vector getAffectedTMDList() {
		Vector filteredTMDList = new Vector();
		for (int i = 0; i < this.affectedTMD.size(); i++) {
			Object obj = this.affectedTMD.get(i);
			if (obj instanceof TMDSignDetail) {
				if (!filteredTMDList.contains(obj)) {
					filteredTMDList.add(obj);
				}
			}
		}

		return filteredTMDList;
	}

	public final Vector getAffectedTTDList() {
		Vector filteredTTDList = new Vector();
		for (int i = 0; i < this.affectedTTD.size(); i++) {
			Object obj = this.affectedTTD.get(i);
			if (obj instanceof TTDSignDetail) {
				if (!filteredTTDList.contains(obj)) {
					filteredTTDList.add(obj);
				}
			}
		}

		return filteredTTDList;
	}

	public final Vector getAffectedTTPList() {
		Vector filteredTTPList = new Vector();
		for (int i = 0; i < this.affectedTTD.size(); i++) {
			Object obj = this.affectedTTD.get(i);
			if (obj instanceof TTPSignDetail) {
				if (!filteredTTPList.contains(obj)) {
					filteredTTPList.add(obj);
				}
			}
		}

		return filteredTTPList;
	}

	public final Vector getAffectedTSDList() {
		Vector filteredTSDList = new Vector();
		for (int i = 0; i < this.affectedTSD.size(); i++) {
			Object obj = this.affectedTSD.get(i);
			if (obj instanceof TSDSignDetail) {
				if (!filteredTSDList.contains(obj)) {
					filteredTSDList.add(obj);
				}
			}
		}

		return filteredTSDList;
	}

	public final Vector getAffectedTSPList() {
		Vector filteredTSPList = new Vector();
		for (int i = 0; i < this.affectedTSD.size(); i++) {
			Object obj = this.affectedTSD.get(i);
			if (obj instanceof TSPSignDetail) {
				if (!filteredTSPList.contains(obj)) {
					filteredTSPList.add(obj);
				}
			}
		}

		return filteredTSPList;
	}

	public final Vector getAffectedTEDList() {
		Vector filteredTEDList = new Vector();
		for (int i = 0; i < this.affectedTED.size(); i++) {
			Object obj = this.affectedTED.get(i);
			if (obj instanceof TEDSignDetail) {
				if (!filteredTEDList.contains(obj)) {
					filteredTEDList.add(obj);
				}
			}
		}

		return filteredTEDList;
	}

	public final Vector getAffectedTEPList() {
		Vector filteredTEPList = new Vector();
		for (int i = 0; i < this.affectedTED.size(); i++) {
			Object obj = this.affectedTED.get(i);
			if (obj instanceof TEPSignDetail) {
				if (!filteredTEPList.contains(obj)) {
					filteredTEPList.add(obj);
				}
			}
		}

		return filteredTEPList;
	}

	public final Vector getDivertExitList() {
		return this.divertExit;
	}

	public final Vector getAffectedSiteInfoList() {
		return this.affectedSiteInfoList;
	}

	public final float[] getAER() {
		return this.aer;
	}

	public final Vector getAllAffectedEqt(final int dir, final String roadName) {
		LOG.debug("Entering getAllAffectedEqt.");
		LOG.debug("dir[" + dir + "], roadName[" + roadName + "]");

		Vector allAffectedEqt = new Vector();

		if (this.dataSource == null) {
			this.dataSource = (new DbSource()).getDbSource();
		}

		try {
			if (!this.dataSource.isConnected()) {
				this.dataSource.connect();
			}

			allAffectedEqt = EwayObject.getAllObjectsOnEway(this.dataSource, new EwayObjectSelection(), true, dir,
					roadName);

			final Vector ewayConfigVec = EwayConfig.loadObjects(this.dataSource, new EwayConfigSelection(), true);
			this.ewayConfigTable = new Hashtable();

			for (int i = 0; i < ewayConfigVec.size(); i++) {
				this.ewayConfigTable.put(new String(((EwayConfig) ewayConfigVec.elementAt(i)).getEwayName()),
						ewayConfigVec.elementAt(i));
			}

			Vector tempObjects = new Vector();

			// Suharman 08/11/2013
			// TODO: For MCE this portion need to be take out since some part of ECP expressway will be downgraded that
			// linked to AYE expressway
			/*if ((dir == 2) && ExpresswayName.ECP.equals(roadName)) {
				tempObjects = EwayObject.getAllObjectsOnEway(this.dataSource, new EwayObjectSelection(), true, 2,
						ExpresswayName.AYE);

				for (int i = 0; i < tempObjects.size(); i++) {
					final float tempRefKm = ((EwayObject) tempObjects.elementAt(i)).getRefPoint();

					((EwayObject) tempObjects.elementAt(i)).setRefPoint(tempRefKm
							+ ((EwayConfig) this.ewayConfigTable.get(ExpresswayName.ECP)).getEwayErp());
					((EwayObject) tempObjects.elementAt(i)).setEwayLabName(ExpresswayName.ECP);

					allAffectedEqt.addElement(tempObjects.elementAt(i));
				}

			} else if ((dir == 1) && ExpresswayName.AYE.equals(roadName)) {
				tempObjects = EwayObject.getAllObjectsOnEway(this.dataSource, new EwayObjectSelection(), true, 1,
						ExpresswayName.ECP);

				for (int i = 0; i < tempObjects.size(); i++) {
					final float tempRefKm = ((EwayObject) tempObjects.elementAt(i)).getRefPoint();

					((EwayObject) tempObjects.elementAt(i)).setRefPoint(tempRefKm
							- ((EwayConfig) this.ewayConfigTable.get(ExpresswayName.ECP)).getEwayErp());
					((EwayObject) tempObjects.elementAt(i)).setEwayLabName(ExpresswayName.ECP);

					allAffectedEqt.addElement(tempObjects.elementAt(i));
				}
			}*/

			// MCE incident seamless to AYE expressway
			if ((dir == 1) && ExpresswayName.MCE.equals(roadName)) {
				tempObjects = EwayObject.getAllObjectsOnEway(this.dataSource, new EwayObjectSelection(), true, 2,
						ExpresswayName.AYE);
				for (int i = 0; i < tempObjects.size(); i++) {
					final float tempRefKm = ((EwayObject) tempObjects.elementAt(i)).getRefPoint();

					final int sign = dir * 2 - 3;
					// Will return negative value
					((EwayObject) tempObjects.elementAt(i)).setRefPoint(sign
							* (tempRefKm + ((EwayConfig) this.ewayConfigTable.get(ExpresswayName.MCE)).getEwayErp()));

					// LOG.debug("EWAY obj="+((EwayObject) tempObjects
					// .elementAt(i)).getObjID() + " - "+ ((EwayObject) tempObjects.elementAt(i))
					// .getRefPoint());
					allAffectedEqt.addElement(tempObjects.elementAt(i));
				}
			}
		} catch (final Exception e) {
			LOG.error("Exception caught on getAllAffectedEqt() : " + e.getMessage(), e);
		} finally {
			try {
				if (this.dataSource.isConnected()) {
					this.dataSource.disconnect();
				}
			} catch (final Exception e) {
				LOG.error("Exception caught on getAllAffectedEqt(): " + e.getMessage(), e);
			}
		}

		return allAffectedEqt;
	}

	public final void setAffectedEqtTwoEAIR(final TEMEventDetail event1, final TEMEventDetail event2)
			throws TEMException {
		LOG.debug("Entering setAffectedEqtTwoEAIR::Event1[IR_ID - " + event1.getIrId() + ", MultiEventType - " + event1.getMultiEventType()
				+ "]; Event2[IR_ID - " + event2.getIrId() + ", MultiEventType - " + event2.getMultiEventType() + "]");

		ObjectList objListEvent2 = new ObjectList();
		Config config = new Config();

		int event1Code = event1.getLocCode();
		int event2Code = event2.getLocCode();

		if (event1.getLocType() == LocationType.EMAS_ARTERIAL) {
			LOG.debug("Event1 is on EAC.");

			// event on EA
			if (event1Code == LocationCode.EA_MAIN_CORRIDOR || event1Code == LocationCode.EA_JUNCTION
					|| event1Code == LocationCode.EA_FLY_OVER || event1Code == LocationCode.EA_UNDERPASS) {
				setAffectedEqtMainEA(event1);
			} else if (event1Code == LocationCode.EA_CONNECTING_ROAD) {
				setAffectedEqtEACnLr(event1);
			} else if (event1Code == LocationCode.EA_LEADING_ROAD) {
				setAffectedEqtEACnLr(event1);
			} else if (event1Code == LocationCode.EA_SLIP_RD_ENT_TO_EAC) {
				setAffectedEqtEASlipRoad(event1);
			} else if (event1Code == LocationCode.EA_SLIP_RD_EXIT_FR_EAC) {
				setAffectedEqtEASlipRoad(event1);
			}

			// if EA IR on main carriageway is heavy traffic, remove all TID
			// from affected eqt
			if (event1.getType() == EventType.HEAVY_TRAFFIC && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {
				this.affectedTID.clear();
			}
		} else {
			LOG.debug("Event1 is on EWAY.");

			// event on Eway
			Vector vect = new Vector();
			vect.add(event1);
			TEMEventDetail evnt = null;

			// Entao: 07 May 2014
			// 1. TEM event object has gone through once the initialization of EvenProcessor when event object is received by RuleEngine.
			// Thus the objects event1 & event2 should be used directly to calculate the affected equipment range.
			// 2.ep.getEvent() will always get the same event object, as EventProcessor.initialise(){setEvent(new TEMEventDetail((TEMEvent) evtVector.elementAt(0)));}
			//
			////EventProcessor ep = new EventProcessor(vect, event1.getIrId());
			////evnt = ep.getEvent();
			evnt = event1;
			config.setupForSingleEway(evnt);
			config.setTIDCntForEwayIR(evnt);
			config.setEndPointOfAlertZone(evnt);
			config.setAffectedTSDRange(TEMPpty.affectedTsdRange);

			setAffectedEqtMainEway(evnt, config.getTIDCount(), config.getExitCount(),
					config.getEndPointOfAlertZone(), config.getAffectedTSDRange());

			if (evnt.getType() < 6
					&& (evnt.getLocType() == LocationCode.EA_MAIN_CORRIDOR || evnt.getLocType() == LocationCode.EA_CONNECTING_ROAD)) {

				setAffectedEqtAdjITEway(evnt, config.getTIDCount(), config.getExitCount(), config.getAdjTIDCount(),
						config.getAdjExitCount() - 1, config.getExitDRef());
			}

			// if Eway IR on main carriageway is heavy traffic, remove all AVMS
			// from affected eqt
			if (event1.getType() == EventType.HEAVY_TRAFFIC && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {
				affectedAVMS.clear();
				affectedFMS.clear(); // YL added for EAC affects WVT
			}
		}

		if (event2.getLocType() == LocationType.EMAS_ARTERIAL) {
			LOG.debug("Event2 is on EAC.");

			// event 2 on EA
			if (event2Code == LocationCode.EA_MAIN_CORRIDOR || event2Code == LocationCode.EA_JUNCTION
					|| event2Code == LocationCode.EA_FLY_OVER || event2Code == LocationCode.EA_UNDERPASS) {
				objListEvent2.setAffectedEqtMainEA(event2);
			} else if (event2Code == LocationCode.EA_CONNECTING_ROAD) {
				objListEvent2.setAffectedEqtEACnLr(event2);
			} else if (event2Code == LocationCode.EA_LEADING_ROAD) {
				objListEvent2.setAffectedEqtEACnLr(event2);
			} else if (event2Code == LocationCode.EA_JUNCTION) {
				event2.setLocCode(0);
				objListEvent2.setAffectedEqtMainEA(event2);
				event2.setLocCode(3);
			} else if (event2Code == LocationCode.EA_SLIP_RD_ENT_TO_EAC) {
				objListEvent2.setAffectedEqtEASlipRoad(event2);
			} else if (event2Code == LocationCode.EA_SLIP_RD_EXIT_FR_EAC) {
				objListEvent2.setAffectedEqtEASlipRoad(event2);
			}

			// if EA IR on main carriageway is heavy traffic, remove all TIDs from affected eqt
			// TODO: suharman is event1.getLocCode() correct?
			if (event2.getType() == EventType.HEAVY_TRAFFIC && event2.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {
				objListEvent2.affectedTID.clear();
			}
		} else {
			LOG.debug("Event2 is on EWAY.");

			// event 2 on EWAY
			Vector vect = new Vector();
			vect.add(event2);

			TEMEventDetail evnt = null;

			// Entao: 07 May 2014
			// 1. TEM event object has gone through once the initialization of EvenProcessor when event object is received by RuleEngine.
			// Thus the objects event1 & event2 should be used directly to calculate the affected equipment range.
			// 2.ep.getEvent() will always get the same event object, as EventProcessor.initialise(){setEvent(new TEMEventDetail((TEMEvent) evtVector.elementAt(0)));}
			//
			////final EventProcessor ep = new EventProcessor(vect, event2.getIrId());
			////evnt = ep.getEvent();
			evnt = event2;

			// Fixed the locDetail having space
			evnt.setLocDetail(evnt.getLocDetail().trim());

			config.setTIDCntForEwayIR(evnt);
			config.setEndPointOfAlertZone(evnt);
			config.setAffectedTSDRange(TEMPpty.affectedTsdRange);

			objListEvent2.setAffectedEqtMainEway(evnt, config.getTIDCount(), config.getExitCount(),
					config.getEndPointOfAlertZone(), config.getAffectedTSDRange());

			if (evnt.getLocType() == LocationType.EXPRESSWAY || evnt.getLocType() == LocationType.TUNNEL) {
				objListEvent2.setAffectedEqtAdjITEway(evnt, config.getTIDCount(), config.getExitCount(),
						config.getAdjTIDCount(), config.getAdjExitCount() - 1, config.getExitDRef());
			}

			// if event2 is at exit and is EWAY direct exit
			if (isDirectEwayExit(event1, event2)) {
				LOG.debug("EAC Eway Direct Exit Scenario");

				final Vector ewayEqt = getEwayDirectExitTIDforEA(event2, event2.getLocDetail());
				if (ewayEqt != null && ewayEqt.size() > 0) {
					// indicate the direct exit the TID/TIPs

					final Vector tipList = objListEvent2.affectedTID;
					for (int i = 0; i < ewayEqt.size(); i++) {
						Object obj = ewayEqt.get(i);
						if (obj instanceof TIPSignDetail) {
							final TIPSignDetail source = (TIPSignDetail) obj;
							if (tipList.contains(source)) {
								int index = tipList.indexOf(source);
								TIPSignDetail target = (TIPSignDetail) tipList.get(index);
								target.setDirectExit(source.isDirectExit());
								LOG.debug("ewayDirectExit::Merged TIPSignDetial:EqtId=" + target.getEqtSiteID());
							}
						}
					}
				}
			}

			// we need to consider the ttp / ttd
			this.affectedTTD.addAll(objListEvent2.getAffectedTTDList());
			this.affectedTTD.addAll(objListEvent2.getAffectedTTPList());

			// we need to consider tep / ted
			this.affectedTED.addAll(objListEvent2.getAffectedTEDList());
			this.affectedTED.addAll(objListEvent2.getAffectedTEPList());

			// if Eway IR on main carriageway is heavy traffic, remove all AVMS
			// from affected eqt
			if (event2.getType() == EventType.HEAVY_TRAFFIC && event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR) {
				objListEvent2.affectedAVMS.clear();
				objListEvent2.affectedFMS.clear(); // YL
			}
		}

		setSharedEquipments(event1, event2, objListEvent2);
	}

	/**
	 * Test whether the scenario is EAC event with congestion spread to EWAY direct exit
	 * 
	 * @param event1
	 *            - the event 1
	 * @param event2
	 *            - the event 2
	 * @return true if direct exit
	 */
	private boolean isDirectEwayExit(TEMEventDetail event1, TEMEventDetail event2) {

		boolean isEwayDirectExit = dataConfig.getEaEntExiDesc().containsKey(event2.getLocDetail().trim());
		LOG.debug("isEwayDirectExit=" + isEwayDirectExit);

		if (event1.getLocType() == LocationType.EMAS_ARTERIAL
				&& event1.getLocCode() == LocationCode.EA_MAIN_CORRIDOR
				&& event1.getCongtStatus() == 1
				&& ((event2.getLocType() == LocationType.EXPRESSWAY || event2.getLocType() == LocationType.TUNNEL) && event2
						.getLocCode() == LocationCode.EWAY_EXIT) && isEwayDirectExit) {
			return true;
		}
		return false;
	}

	private void setSharedEquipments(TEMEventDetail event1, TEMEventDetail event2, ObjectList objListEvent2) {
		LOG.debug("Entering setSharedEquipments.");

		Vector avmsList = this.affectedAVMS;
		Vector avmsListShared = objListEvent2.affectedAVMS;
		int avms1Size = avmsList.size();

		String eqtId1 = "";
		String eqtId2 = "";
		AVMSSign avms1 = null;
		AVMSSign avms2 = null;

		// set the eqt event number
		if (avms1Size == 0) {
			for (int j = 0; j < avmsListShared.size(); j++) {
				avms2 = (AVMSSign) avmsListShared.get(j);
				avms2.setEventNo(event2.getMultiEventType());
			}
		}

		// identify the shared AVMS equipments
		for (int i = 0; i < avms1Size; i++) {
			avms1 = (AVMSSign) avmsList.get(i);
			avms1.setEventNo(event1.getMultiEventType());

			eqtId1 = avms1.getEqtSiteID();

			// LOG.debug("eqtId1= " + eqtId1);
			// LOG.debug("element1= " +
			// objListEvent2.getAffectedAVMS().elementAt(1));

			for (int j = 0; j < avmsListShared.size(); j++) {
				avms2 = (AVMSSign) avmsListShared.get(j);
				eqtId2 = avms2.getEqtSiteID();

				avms2.setEventNo(event2.getMultiEventType());

				if (eqtId1.equals(eqtId2)) {
					avms1.setShared(true);
					avms1.setZoneTypeCodeShared(avms2.getZoneTypeCode());
					// WangDa added for EAC full graphic multiple events
					avmsListShared.remove(j);
				}
			}
		}

		avmsList.addAll(avmsListShared);

		// identify the shared TIDs
		Vector tidList = this.affectedTID;
		Vector tidListShared = objListEvent2.affectedTID;
		int tid1Size = tidList.size();
		ITIPSignInfo tid1 = null;
		ITIPSignInfo tid2 = null;

		if (tid1Size == 0) {
			for (int j = 0; j < tidListShared.size(); j++) {
				tid2 = (ITIPSignInfo) tidListShared.get(j);
				tid2.setEventNo(event2.getMultiEventType());
			}
		}

		for (int i = 0; i < tid1Size; i++) {
			tid1 = (ITIPSignInfo) tidList.get(i);
			tid1.setEventNo(event1.getMultiEventType());
			eqtId1 = tid1.getEqtSiteID();

			for (int j = 0; j < tidListShared.size(); j++) {
				tid2 = (ITIPSignInfo) tidListShared.get(j);
				eqtId2 = tid2.getEqtSiteID();
				tid2.setEventNo(event2.getMultiEventType());

				if (eqtId1.equals(eqtId2)) {
					LOG.debug("TID/TIP Equipment[" + eqtId1 + "] is shared.");
					tid1.setShared(true);
					tidListShared.remove(j);
					break;
				}
			}
		}

		tidList.addAll(tidListShared);
	}

	/**
	 * Set the AER for incident happening on connecting road or leading road
	 * 
	 * @param event
	 *            - the event
	 */
	public final void setAffectedEqtEACnLr(final TEMEventDetail event) {
		LOG.debug("Entering setAffectedEqtEACnLr.");

		Vector eqtOnCn = new Vector();
		Vector upstreamAvms = new Vector();
		Vector directCnLrAvms = new Vector();

		if (this.dataSource == null) {
			this.dataSource = (new DbSource()).getDbSource();
		}

		try {
			if (!this.dataSource.isConnected()) {
				this.dataSource.connect();
			}

			float refPoint = event.getDnPointKm();
			int dir = event.getDir();
			String roadName = event.getRoadName();
			String affectedAdjRoad = "";

			// --------------------------------------
			// get the affected eqt on the CN itself
			// --------------------------------------

			// Modified by Tian He, 17/12/2014
			// 		Because road name of connecting road is not unique, therefore, 
			// 		if we simply use the road name to find the equipment, it might 
			// 		fetch equipment on others roads with the same name.
			boolean isCNLREvent = event.getLocType()==3 && ( event.getLocCode()==1 || event.getLocCode()==2); 
			boolean isValidLocDetail = !StringUtil.isNullOrEmpty(event.getLocDetail());
			boolean CNLRNameisUnique = true;
			if(isValidLocDetail){
				CNLRNameisUnique = EaObject.isUniqueCNLRRoadName(this.dataSource, roadName);
			}
			
			if(isCNLREvent && isValidLocDetail && !CNLRNameisUnique) {
				eqtOnCn = EaObject.getAffectedEqtOnCnLrbyRoadID(this.dataSource, new EaObjectSelection(), true, refPoint, dir,
						roadName, event.getLocDetail());
			}
			else {
				eqtOnCn = EaObject.getAffectedEqtOnCnLr(this.dataSource, new EaObjectSelection(), true, refPoint, dir,
						roadName);
			}

			// Added by Tian He (2014/10/09),
			// 		to indicate it is Eway affecting CN case when setAffectedEqtEACnLr is called. Because equipment on CN/LR in this case should be in adj-guide zone
			if(isEwayAffectingCN){
				setAffectedAvmsList(event, eqtOnCn, ADJ_GUIDE_ZONE, getEaZoneTypeCode(ADJ_GUIDE_ZONE));
			}else{
				setAffectedAvmsList(event, eqtOnCn);
			}
			// --------------------------------------

			// --------------------------------------

			// get the detail of the CN/LR to determine the affected road
			String roadType = "";

			if (event.getLocType() == LocationType.EMAS_ARTERIAL) {
				if (event.getLocCode() == LocationCode.EA_CONNECTING_ROAD) {
					roadType = "CN";
				} else if (event.getLocCode() == LocationCode.EA_LEADING_ROAD) {
					roadType = "LR";
				}
			}

			EaRoadConfig eaRdConf = null;

			if (roadName.equals("Newton Circus")) {
				eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfig().get(
						StringUtils.upperCase(roadName) + "|" + event.getDir() + "|" + roadType);
			} else if(roadName.equalsIgnoreCase("Braddell Road")){
				eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfig().get(
						StringUtils.upperCase(roadName) + "|" + event.getDir() + "|" + roadType);
			} else if(roadName.equalsIgnoreCase("SCOTTS ROAD")){
				eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfig().get(
						StringUtils.upperCase(roadName) + "|" + event.getDir() + "|" + roadType);
			} else if(DataConfig.specialCaseRoadName.contains(roadName.toUpperCase()) || DataConfig.specialCaseRoadNameEachDir.contains(roadName.toUpperCase())){
				// Added by Tian He @ 2015/07/06 because some of the road have Duplicate "RoadName|direction|RoadType|Original"
				//eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfig().get(DataConfig.getSpecialCaseKey(event.getLocDetail(), roadType, String.valueOf(dir)));
				//Added by Su @20170116 IR804879 cos some of the road have Duplicate  "RoadId|roadType|direction"
				eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfig().get(DataConfig.getSpecialCaseKey(event.getLocDetail(), roadType, String.valueOf(dir), StringUtils.upperCase(roadName)));
			} else {
				eaRdConf = getEaRoadConfig(roadName, roadType, event.getEaId());
			}

			
//			// To follow the same principal with getAffectedAdjRoad()
//			int dirCn = eaRdConf.getOriginName().equals(event.getEaId()) ? 2 : 1;
//			affectedAdjRoad = dirCn == 1 ? eaRdConf.getOriginName() : eaRdConf.getDirName();
			
			

			// get the eac_object_layout info of the CN
			
			// Modified by Tian He on 26/10/2015
			// When both end are EAC, we cannot merely based on EAC ID of
			// Road_Config to get the EAC_OBJECT_LAYOUT object, because some
			// time it should be another object...
			
			// fix 1241125 WO issue. 
			EaObject eaObj = null;
			if(eaRdConf != null) {
				affectedAdjRoad = dir == 1 ? eaRdConf.getOriginName() : eaRdConf.getDirName();
				
				boolean bothOriginDestAreEAC = roadNameIsEAC(eaRdConf
						.getOriginName()) && roadNameIsEAC(eaRdConf.getDirName());
				if (bothOriginDestAreEAC) {
					eaObj = EaObject.loadObject(this.dataSource,
							new EaObjectSelection(), false, eaRdConf.getRoadId(),
							affectedAdjRoad);
				} else {
					eaObj = EaObject.loadObject(this.dataSource,
							new EaObjectSelection(), false, eaRdConf.getRoadId(),
							eaRdConf.getEacId());
				}
			}
			

			// --------------------------------------
			// get the affected equipment on EAC/eway
			// --------------------------------------
			// if affectedAdjRoad is null, no EAC nor Eway affected
			if (affectedAdjRoad != null && affectedAdjRoad.length() > 0) {
				if (dataConfig.getTable(19).containsValue(affectedAdjRoad)) {

					// affected equipment are on eway
					setAffectedTIDListForEA(event, eaObj);

					// checked for road merging to eac
					// ie: cn_amkave1 and cn_amkave3 are having same ref point (6.96) and towards to Upp. Thomson
					setAffectedTIPListForRoadMerging(event);
				} else {
					// affected equipment are on EAC
					int numberOfAvms = 0;
					numberOfAvms = event.isTotalClosure() ? TEMPpty.eaAvmsCountTotalClosure
							: TEMPpty.eaAvmsCountNonTotalClosure;

					float cnRefPoint = eaObj.getRefPoint();

					if (eaRdConf.getOriginName().equals(eaRdConf.getDirName())
							&& affectedAdjRoad.equals(event.getEaId())) {

						// for Connecting road connecting 2 EACs, no need to get
						// associated ref point
						if (!event.getLocDetail().equals("cn_sungei")
								|| event.getShortRoadName().equals("Pandan Circus")) {
							cnRefPoint = Float.valueOf(eaObj.getAssociatedRefPoint()).floatValue();
						}
					}

					if (eaObj.getDir() == 0) {
						upstreamAvms = getUpstreamEqtEA(affectedAdjRoad, 1, cnRefPoint, numberOfAvms);
						upstreamAvms.addAll(getUpstreamEqtEA(affectedAdjRoad, 2, cnRefPoint, numberOfAvms));
					} else {
						// By Tian He,
						// When Marymount Road special case3: cn_braddell2 actually affecting EAC_53 dir 1 & 2 and EAC_51 dir 2
						// Special case to handle it as well.
						if(eaObj.getObjectId().equals("cn_braddell2")){
						upstreamAvms
							.addAll(getUpstreamEqtEA("53", 1, (float)3.72, numberOfAvms));
							upstreamAvms
							.addAll(getUpstreamEqtEA("53", 2, (float)3.81, numberOfAvms));
							upstreamAvms
							.addAll(getUpstreamEqtEA("51", 2, (float)12.77, numberOfAvms));
						}
						else{
							upstreamAvms
								.addAll(getUpstreamEqtEA(affectedAdjRoad, eaObj.getDir(), cnRefPoint, numberOfAvms));
					}
					}

					setAffectedAvmsList(event, upstreamAvms, ADJ_GUIDE_ZONE, getEaZoneTypeCode(ADJ_GUIDE_ZONE));

					// find if there is any direct leading road/connecting road
					EaObject eaLr = EaObject.getDirectCnLr(this.dataSource, new EaObjectSelection(), false,
							eaObj.getObjectId(), cnRefPoint);
					//natChangesDev
					LOG.debug("natChangesDev::eaLR is not null: "+eaObj.getObjectId());

					if (eaLr != null) {
						// found a direct leading road/connecting road
						directCnLrAvms.addAll(getAvmsOnLr(event, eaLr));
						

						// Added by Tian He 2015/02/26
						//    Added this exception list. If the object ID is in the
						//    list, propose them with ADJ_GUIDE_ZONE (Resulting in Text
						//    Msg) instead of Full Graphic in KBRS. Special Case
						//    Handling.
						if (EXCEPTION_DIRECT_CNLR.contains(eaLr.getObjectId())) {
							setAffectedAvmsList(event, directCnLrAvms,
									ADJ_GUIDE_ZONE,
									getEaZoneTypeCode(ADJ_GUIDE_ZONE));
						} else {
							setAffectedAvmsList(event, directCnLrAvms,
									DIRECT_CN_LR, getEaZoneTypeCode(DIRECT_CN_LR));
						}
					}
					
					this.getLrMarymountSpecialCaseEqt( event, directCnLrAvms, event.getLocDetail(), dir, event.getDnPointKm(), this.getEaEndOfAZ(), this.getEaEndOfJZ(), this.getEaEndOfGZ(), true );
				}
			}
		} catch (SQLException e) {
			LOG.error("SQLException while getting AER for IR on CN/LR: " + e.getMessage(), e);
		} catch (TEMException e) {
			LOG.error("Exception while getting AER for IR on CN/LR: " + e.getMessage(), e);
		} finally {
			try {
				if (this.dataSource.isConnected()) {
					this.dataSource.disconnect();
				}

				// clear the vectors
				eqtOnCn.clear();
				upstreamAvms.clear();
				directCnLrAvms.clear();
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
	}

	private boolean roadNameIsEAC(String originName) {
		try{
			// EAC road name is stored as number, e.g. 50/51/52/53/54/55/56/57/58/59
			Integer.parseInt(originName);
			return true;
		}catch(Exception e){
			return false;
		}
	}

	/**
	 * Set the AER for incident happening on EA Slip road
	 * 
	 * @param event
	 */
	public final void setAffectedEqtEASlipRoad(final TEMEventDetail event) {
		// get the slip road definition from the table
		EaEntExitDesc srDef;
		Vector vSlipRoad = null;
		int locCode = -1;
		if (this.dataSource == null) {
			this.dataSource = (new DbSource()).getDbSource();
		}

		try {
			if (!this.dataSource.isConnected()) {
				this.dataSource.connect();
			}

			vSlipRoad = EaEntExitDesc.loadObject(this.dataSource, new EaEntExitSelection(), true, event.getLocDetail());

			// YL
			// LOG.debug("yl2222_vSlipRoad.size()= " + vSlipRoad.size());

			if (event.getLocDetail().equals("eaexi_tutyckrd")) {
				AVMSSign vid1 = new AVMSSign("RVMS_531003", 0, 9, "EAC", 1);
				vid1.setEqtCtrlType(EquipmentType.RVMS);
				this.affectedAVMS.addElement(vid1);

			}

			for (int i = 0; i < vSlipRoad.size(); i++) {
				srDef = (EaEntExitDesc) vSlipRoad.get(i);

				event.setSlipDesc(srDef.getSlipDesc());

				// if ENT then AER is 1 AVMS (if exists) on the LR or CN
				if (srDef.getType().equalsIgnoreCase("ENT")) {
					// get the LR/CN definition from eac_road_config

					// YL
					// if
					// (event.getLocDetail().equals("eaent_sspupppayalebar1")){
					// LOG.debug("yl2222_ENT ");
					// }

					EaRoadConfig theCnLr = (EaRoadConfig) dataConfig.getEaRoadConfig().get(
							StringUtils.upperCase(srDef.getSlipDesc()) + "|1|CN");

					locCode = DataConfig.LOC_CODE_EA_CN;

					if (theCnLr == null) {
						theCnLr = (EaRoadConfig) dataConfig.getEaRoadConfig().get(
								StringUtils.upperCase(srDef.getSlipDesc()) + "|1|LR");
						locCode = DataConfig.LOC_CODE_EA_LR;
					}

					// it may be still null
					if (theCnLr != null) {
						int affectedCnLrDir = srDef.getSlipDescDir();
						float kmMark = affectedCnLrDir == 1 ? theCnLr.getEndKm() : 0f;
						TEMEventDetail eventCn = new TEMEventDetail(event);
						eventCn.setLocCode(locCode);
						eventCn.setRoadName(theCnLr.getRoadName());
						eventCn.setDir(affectedCnLrDir);
						eventCn.setDnPointKm(kmMark);
						eventCn.setUpPointKm(kmMark);

						setAffectedEqtEACnLr(eventCn);

						// TIDs are not affected for IR on slip road
						// clear the TID buffer
						this.affectedTID.clear();
					}
				} else {
					// if EXI then AER is same as for EAC main carriageway
					setAffectedEqtMainEA(event);

				}
			}
		} catch (SQLException exc) {
			LOG.error("Exception caught in ObjectList.setAffectedEqtEASlipRoad():  " + event.getLocDetail(), exc);
		} catch (TEMException e) {
			LOG.error("Exception caught in ObjectList.setAffectedEqtEASlipRoad():  " + event.getLocDetail(), e);
		}

		try {
			if (this.dataSource.isConnected()) {
				this.dataSource.disconnect();
			}
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}

	public final void setAffectedEqtEAJunction(final TEMEventDetail event) {
		LOG.debug("Entering setAffectedEqtEAJunction.");

		// get the LR/CN definition from eac_road_config
		String roadName = event.getRoadName();

		EaRoadConfig eaRdConf = null;

		// check if the road is a CN or LR
		String roadType = "";

		if (event.getLocType() == LocationType.EMAS_ARTERIAL) {
			if (event.getLocCode() == LocationCode.EA_CONNECTING_ROAD) {
				roadType = "CN";
			} else if (event.getLocCode() == LocationCode.EA_LEADING_ROAD) {
				roadType = "LR";
			}
		}

		eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfig().get(StringUtils.upperCase(roadName) + "|1|" + roadType);

		// check if the road is on main EAC
		if (eaRdConf == null) {
			eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfig().get(
					StringUtils.upperCase(roadName) + "|" + event.getDir() + "|EAC");
		}

		if (eaRdConf == null) {
			LOG.error("Junction IR - Couldn't find approach " + roadName);
		} else {

			if ("CN".equals(eaRdConf.getRoadType()) || "LR".equals(eaRdConf.getRoadType())) {
				int affectedCnLrDir = -1;
				float kmMark = affectedCnLrDir == 1 ? eaRdConf.getEndKm() : 0f;
				TEMEventDetail eventCn = null;

				try {
					eventCn = new TEMEventDetail(event);

					eventCn.setRoadName(eaRdConf.getRoadName());
					eventCn.setDir(affectedCnLrDir);
					eventCn.setDnPointKm(kmMark);
					eventCn.setUpPointKm(kmMark);
					setAffectedEqtEACnLr(eventCn);
				} catch (TEMException e) {
					LOG.error(
							"Exception caught in setAffectedEAJunction: couldn't create TEMEventDetail object for IR "
									+ event.getIrId(), e);
				}

			} else if (eaRdConf.getRoadType().equals("EAC")) {
				// because the AER must not take into the CN/LR approach, the
				// dnPt of the event is shifted to
				// +0.01/-0.01 according to the direction
				try {
					if (event.getDir() == 1) {
						event.setDnPointKm(event.getDnPointKm() - 0.01f);
					} else {
						event.setDnPointKm(event.getDnPointKm() + 0.01f);

					}
				} catch (TEMException e) {
					LOG.error(
							"Exception caught in setAffectedEAJunction: couldn't create TEMEventDetail object for IR "
									+ event.getIrId(), e);
				}
				setAffectedEqtMainEA(event);
			}
		}
	}

	public final void setAffectedEqtEwayGlide(final TEMEvent event, final int totalExitCount) {
		setAffectedEqtEwayGlide(event.getDir(), event.getRoadName(), event.getUpPointKm(), totalExitCount);
	}


	public final void setAffectedEqtEwayGlide(final int dir, final String roadName, final float upPoint, final int totalExitCount) {
		Vector vectGlide = new Vector();

		vectGlide = getAffectedEqtEwayGlide(dir, roadName, upPoint);

		Vector apsVector = new Vector();
		String prevExitName = "";
		int eqtCounter = 0;
		//LOG.debug("Number of Exits to select: " + totalExitCount);
		for (int i = 0; i < vectGlide.size(); i++) {
			EwayExtGlideJct glideObj = ((EwayExtGlideJct) vectGlide.elementAt(i));
			if (!glideObj.getExitName().equals(prevExitName)) {
				prevExitName = glideObj.getExitName();
				eqtCounter++;
			}
			if (eqtCounter > totalExitCount) {
				break;
			}

			ActiveSPLock apsPlan = addNewEwayGlideEqt(glideObj);
			if (apsPlan != null) {
				apsVector.add(apsPlan);
			}
		}
		this.getAffectedAPSLockList().addAll(apsVector);
	}


	public final void setAffectedEqtAdjEwayGlide(final String eventRoadName, final int dir, final String adjRoadName, final float upPoint, final int totalExitCount) {
		Vector vectGlide = new Vector();
		vectGlide = getAffectedEqtEwayGlide(dir, adjRoadName, upPoint);

		Vector apsVector = new Vector();
		String prevExitName = "";
		int eqtCounter = 0;
		//LOG.debug("Number of Exits to select: " + totalExitCount);
		for (int i = 0; i < vectGlide.size(); i++) {
			EwayExtGlideJct glideObj = ((EwayExtGlideJct) vectGlide.elementAt(i));
			if (glideObj.getExitName().equals(eventRoadName) && glideObj.getEway().equals(adjRoadName)) {
				continue;
			}

			if (!glideObj.getExitName().equals(prevExitName)) {
				prevExitName = glideObj.getExitName();
				eqtCounter++;
			}
			if (eqtCounter > totalExitCount) {
				break;
			}

			ActiveSPLock apsPlan = addNewEwayGlideEqt(glideObj);
			if (apsPlan != null) {
				apsVector.add(apsPlan);
			}
		}
		this.getAffectedAPSLockList().addAll(apsVector);
	}

	private final ActiveSPLock addNewEwayGlideEqt(final EwayExtGlideJct glideObj) {
		if (glideObj != null) {
			LOG.debug("glideObj: " + glideObj.toString());
			try {
				if (glideObj.isSiteIdNull()) { 
					LOG.debug("No site at eway exit: " + glideObj.getExitName());
//				} else if (glideObj.getIsStretchPhase()) {
//					LOG.debug("Affected phase is stretch phase. Skipping.");
				} else {
					ActiveSPLock temp = new ActiveSPLock(String.valueOf(glideObj.getSiteId()), glideObj.getPhase().charAt(0), 
							TEMPpty.ewayGlideSplitChange, TEMPpty.ewayGlideChangeType, TEMPpty.ewayGlideLockTime, TEMPpty.ewayGlideDelay);
					return temp;
				}
			} catch (Exception e) {
				LOG.error(
						"Exception caught in ObjectList: Object not found "
								+ glideObj.getExitName(), e);
			}
		}
		
		return null;
	}

	private final Vector getAffectedEqtEwayGlide(final int dir, final String roadName, final float upPoint) {

		LOG.trace("setAffectedEqtEwayGlide");

		Vector vectGlide = new Vector();
		
		if (this.dataSource == null) {
			this.dataSource = (new DbSource()).getDbSource();
		}
		try {
			if (!this.dataSource.isConnected()) {
				this.dataSource.connect();
			}

			//DB search criteria for affected eqt - retrieve list of affected eqt by road name, dir, and within km mark
			//int dir = event.getDir();
			EwayExtGlideJctSelection criteria = new EwayExtGlideJctSelection();
			//criteria.setEway(event.getRoadName());
			criteria.setEway(roadName);
			criteria.setDir(dir);
			String operation = "<=";
			boolean orderByDesc = true;
			if (dir == 2) {
				operation = ">=";
				orderByDesc = false;
			}
			//criteria.setKmMark(operation, event.getUpPointKm());
			criteria.setKmMark(operation, upPoint);

			vectGlide = EwayExtGlideJct.loadObjects(this.dataSource, criteria, orderByDesc, true);
			LOG.debug("Result size: " + vectGlide.size());

		} catch (Exception e) {
			LOG.error(
					"Exception caught in ObjectList: Object not found "
							+ roadName, e);
		}
		return vectGlide;
	}

	public final void setAffectedEqtTwoEwayIR(final TEMEventDetail mainEvent, final TEMEventDetail secondaryEvent,
			final Config config) throws TEMException {
		LOG.debug("Entering setAffectedEqtTwoEwayIR::Main Event[IR_ID - " + mainEvent.getIrId() + ", MultiEventType - " + mainEvent.getMultiEventType()
				+ "]; Sub Event[IR_ID - " + secondaryEvent.getIrId() + ", MultiEventType - " + secondaryEvent.getMultiEventType() + "]");

		int totalTIDCount = config.getTIDCount();
		int totalExitCount = config.getExitCount();
		float endOfAlertZone = config.getEndPointOfAlertZone();
		float definedAffectedTSDRange = config.getAffectedTSDRange();
		int adjTIDCount = config.getAdjTIDCount();
		int adjExitCount = config.getAdjExitCount() - 1;
		float exitDKm = config.getExitDRef();

		this.setAffectedEqtMainEway(mainEvent, totalTIDCount, totalExitCount, endOfAlertZone, definedAffectedTSDRange);
		this.setAffectedEqtAdjITEway(mainEvent, totalTIDCount, totalExitCount, adjTIDCount, adjExitCount, exitDKm);

		int totalTIDCount2 = config.getTIDCount2();
		int totalExitCount2 = config.getExitCount2();
		float endOfAlertZone2 = config.getEndPointOfAlertZone2();
		float definedAffectedTSDRange2 = config.getAffectedTSDRange2();
		int adjTIDCount2 = config.getAdjTIDCount2();
		int adjExitCount2 = config.getAdjExitCount2() - 1;
		float exitDKm2 = config.getExitDRef2();

		ObjectList objListEvent2 = new ObjectList();
		objListEvent2.setAffectedEqtMainEway(secondaryEvent, totalTIDCount2, totalExitCount2, endOfAlertZone2,
				definedAffectedTSDRange2);
		objListEvent2.setAffectedEqtAdjITEway(secondaryEvent, totalTIDCount2, totalExitCount2, adjTIDCount2,
				adjExitCount2, exitDKm2);

		setSharedEquipmentsEway(mainEvent, secondaryEvent, objListEvent2);
	}

	private void setSharedEquipmentsEway(TEMEventDetail mainEvent, TEMEventDetail secondaryEvent,
			ObjectList objListEvent2) {
		Vector tipList = this.affectedTID;
		Vector ttpList = this.affectedTTD;
		LOG.debug("setSharedEquipmentsEway::MainEvent=" + mainEvent.getIrId() + " TIPCount=" + tipList.size()
				+ " TTPCount=" + ttpList.size());

		Vector tidListShared = objListEvent2.affectedTID;
		Vector ttdListShared = objListEvent2.affectedTTD;
		LOG.debug("setSharedEquipmentsEway::SecondaryEvent=" + secondaryEvent.getIrId() + " TIPCount="
				+ tidListShared.size() + " TTPCount=" + ttdListShared.size());

		for (int i = 0; i < tipList.size(); i++) {
			if (tipList.get(i) instanceof TIPSignDetail) {
				TIPSignDetail item = (TIPSignDetail) tipList.get(i);
				item.setIrId(mainEvent.getIrId());
			}
		}

		for (int i = 0; i < ttpList.size(); i++) {
			if (ttpList.get(i) instanceof TTPSignDetail) {
				TTPSignDetail item = (TTPSignDetail) ttpList.get(i);
				item.setIrId(mainEvent.getIrId());
			}
		}

		for (int i = 0; i < tidListShared.size(); i++) {
			Object obj = tidListShared.get(i);
			if (obj instanceof TIPSignDetail) {
				TIPSignDetail source = (TIPSignDetail) obj;
				if (tipList.contains(source)) {
					int index = tipList.indexOf(source);
					TIPSignDetail target = (TIPSignDetail) tipList.get(index);
					target.setShared(true);
					target.setSharedIrId(secondaryEvent.getIrId());
					target.setIndexShared(source.getIndex());
					target.setKmMarkShared(source.getKmMark());
					target.setZoneTypeShared(source.getZoneType());
					target.setZoneTypeCodeShared(source.getZoneTypeCode());
					LOG.debug("setSharedEquipmentsEway::Merged TIPSignDetial:EqtId=" + target.getEqtSiteID()
							+ " MainIrId=" + target.getIrId() + " ZoneTypeCode=" + target.getZoneTypeCode()
							+ " SharedIrId=" + target.getSharedIrId() + " ZoneTypeCodeShared="
							+ target.getZoneTypeCodeShared());
				} else {
					source.setIrId(secondaryEvent.getIrId());
					tipList.add(source);
					LOG.debug("setSharedEquipmentsEway::Added TIPSignDetial:EqtId=" + source.getEqtSiteID() + " IrId="
							+ source.getIrId() + " ZoneTypeCode=" + source.getZoneTypeCode());
				}
			} else {
				LOG.trace("setSharedEquipmentsEway::Instance class type:" + obj.getClass().toString()
						+ ", expected TIPSignDetail.");
			}
		}

		for (int i = 0; i < ttdListShared.size(); i++) {
			Object obj = ttdListShared.get(i);
			if (obj instanceof TTPSignDetail) {
				TTPSignDetail source = (TTPSignDetail) obj;
				if (ttpList.contains(source)) {
					int index = ttpList.indexOf(source);
					TTPSignDetail target = (TTPSignDetail) ttpList.get(index);
					target.setShared(true);
					target.setSharedIrId(secondaryEvent.getIrId());
					target.setKmMarkShared(source.getKmMark());
					target.setZoneTypeShared(source.getZoneType());
					target.setZoneTypeCodeShared(source.getZoneTypeCode());
					LOG.debug("setSharedEquipmentsEway::Merged TTPSignDetial:EqtId=" + target.getEqtSiteID()
							+ " MainIrId=" + target.getIrId() + " ZoneTypeCode=" + target.getZoneTypeCode()
							+ " SharedIrId=" + target.getSharedIrId() + " ZoneTypeCodeShared="
							+ target.getZoneTypeCodeShared());
				} else {
					source.setIrId(secondaryEvent.getIrId());
					ttpList.add(source);
					LOG.debug("setSharedEquipmentsEway::Added TTPSignDetial:EqtId=" + source.getEqtSiteID() + " IrId="
							+ source.getIrId() + " ZoneTypeCode=" + source.getZoneTypeCode());
				}
			} else {
				LOG.trace("setSharedEquipmentsEway::Instance class type:" + obj.getClass().toString()
						+ ", expected TTPSignDetail.");
			}
		}
	}

	/**
	 * Set the AER for incident happening on Eway main carriageway
	 * 
	 * @param event
	 *            - the event
	 * @param totalTIDCount
	 *            - total TID count activated
	 * @param totalExitCount
	 *            - total Exit count activated
	 * @param endOfAlertZone
	 *            - length of alert zone
	 * @param definedAffectedTSDRange
	 */
	public final void setAffectedEqtMainEway(final TEMEventDetail event, final int totalTIDCount,
			final int totalExitCount, final float endOfAlertZone, final float definedAffectedTSDRange) {
		LOG.debug("Entering setAffectedEqtMainEway.");
		LOG.debug("EventIrId[" + event.getIrId() + "], dnPointKm[" + event.getDnPointKm() + "], totalTIDCount[" + totalTIDCount + "], totalExitCount["
				+ totalExitCount + "], endOfAlertZone[" + endOfAlertZone + "], definedAffectedTSDRange[" + definedAffectedTSDRange + "]");

		final String logMessage = "Exception when getting affected equipments for Main Eway IR";

		this.allObjects = getAllAffectedEqt(event.getDir(), event.getRoadName());
		Vector vect1 = getEventAffectedEqt(event, totalTIDCount, totalExitCount);

		// LOG.debug("yl_before set affected vms");
		setAffectedVMSDetailInfo(vect1, event, endOfAlertZone, definedAffectedTSDRange);
		// LOG.debug("yl_after set affected vms");

		if (event.getLocCode() != 2) {
			if (event.getDnPointKmOfDnEvent() > (float) 0) {
				this.aer[0] = event.getDnPointKmOfDnEvent();
			} else {
				this.aer[0] = event.getDnPointKm();
			}

			if (vect1.size() > 0) {
				LOG.debug("set aer[1] = " + ((EwayObject) vect1.lastElement()).getRefPoint());
				this.aer[1] = ((EwayObject) vect1.lastElement()).getRefPoint();
			}

			if (event.getDir() == 1
					&& (ExpresswayName.CTE.equals(event.getRoadName()) || ExpresswayName.TUN
							.equals(event.getRoadName()))
					&& ((new Config()).isInTunnelRange(event) == 1 && event.getQLength() >= 2.0F || (new Config())
							.isInTunnelRange(event) == 0 && !this.findEnoughAffectedTIDs)) {
				this.aer[1] = 0.0F;
			}

			if (!this.findEnoughAffectedTIDs) {
				String roadName = event.getRoadName();
				if (ExpresswayName.TUN.equals(roadName)) {
					roadName = ExpresswayName.CTE;
				}

				final EwayConfig ewayConfig = (EwayConfig) this.ewayConfigTable.get(new String(roadName));
				if (event.getDir() == 1) {
					this.aer[1] = ewayConfig.getEwaySrp();
				} else {
					this.aer[1] = ewayConfig.getEwayErp();
				}

				// LOG.debug("aer[0]= " + aer[0]);
				// LOG.debug("aer[1]= " + aer[1]);
			}
		}

		//set affected glide equipments affected by eway IR
		boolean noEwayEntrance = event.getLocCode()!=2; 
		if( noEwayEntrance ){
			setAffectedEqtEwayGlide(event, totalExitCount);
		}else{
			LOG.trace("GLIDE is not supporting EWAY entrance. Skip fetching equipments for GLIDE.");
		}

		// ST: set affected EA equipments

		try {
			float congtEndPoint = 0f;

			if (event.getCongtStatus() == 1) {
				// if congestion, take whole aer (kbrs v7)
				// congtEndPoint = event.getEwayCongtEndPointKm();
				
				// Added by Tian He on 11/10/2015
				// When Heavy Traffic Exit event, it should not use the whole AER... Ticket 20792
				boolean isNotHeavyTrafficExitEvent = !(event.getType()==8 && event.getLocCode()==1 );
				if ((event.getLocCode() != 2) && isNotHeavyTrafficExitEvent ) {
					if (this.aer[1] == 0) {
						congtEndPoint = 0.01f;
					} else {
						congtEndPoint = this.aer[1];
					}
				} else {
					congtEndPoint = event.getEwayCongtEndPointKm();
				}
			} else {

				// if no congestion and event happens on exit, EAC not affected
				// in this case the congestion end point=dnPt, the query to
				// retrieve nb of entrances affected will
				// return an empty list
				if (event.getLocCode() == 1) {
					congtEndPoint = event.getEwayCongtEndPointKm();
				}
			}

			LOG.debug("Get all affected enterances dir[" + event.getDir() + "], roadName[" + event.getRoadName()
					+ "], dnPointKm[" + event.getDnPointKm() + "]");
			// 1- get all affected entrances
			Vector affectedEnt = EwayObject.getAffectedEntrances(this.dataSource, new EwayObjectSelection(), true,
					event.getDir(), event.getRoadName(), event.getDnPointKm(), congtEndPoint);

			// 2- for each entrance, check if there is a connecting road
			// associated to it
			EwayObject ewObj = null;
			EaEntExitDesc srDef = null;
			ObjectList tempObjList = new ObjectList(); // object list for avms

			EaObjectInfo tempEaObj = null;
			int dir = 0;
			float kmMark = 0f;
			Vector vEaEntExitDesc = null;
			String entExitDesc = "";

			for (int index = 0; index < affectedEnt.size(); index++) {
				// 3- for each connecting road found, get the info
				ewObj = (EwayObject) affectedEnt.get(index);

				// 4- create a dummy connecting road event to get the AER on Cn
				// and associated EAC
				TEMEventDetail tempEvent = null;

				// check if it's a direct entrance to Eway
				if (event.getLocCode() == LocationCode.EWAY_ENTRANCE || event.getLocCode() == LocationCode.EWAY_EXIT) {
					entExitDesc = event.getLocDetail();
				} else {
					entExitDesc = ewObj.getObjID();
				}

				// Check whether is from EAC
				vEaEntExitDesc = EaEntExitDesc.loadObject(this.dataSource, new EaEntExitSelection(), true, entExitDesc);
				if (vEaEntExitDesc != null && vEaEntExitDesc.size() > 0) {
					for (int i = 0; i < vEaEntExitDesc.size(); i++) {
						srDef = (EaEntExitDesc) vEaEntExitDesc.get(i);

						tempEvent = new TEMEventDetail(event);
						tempEvent.setRoadName(EaRoadConfig.getRoadOnEAC(this.dataSource, new EaRoadConfigSelection(),
								true, srDef.getDir(), srDef.getEacId(), srDef.getRefPoint()));
						tempEvent.setEaId(srDef.getEacId());
						tempEvent.setDir(srDef.getDir());
						tempEvent.setDnPointKm(srDef.getRefPoint());
						tempEvent.setUpPointKm(srDef.getRefPoint());

						// YL
						// LOG.debug("yl2222_srDef= " + srDef.toString());
						// LOG.debug("yl2222_setEaId= " + srDef.getEacId());
						// LOG.debug("yl2222_setDir= " + srDef.getDir());
						// LOG.debug("yl2222_setDnPointKm= " +
						// srDef.getRefPoint());
						LOG.debug("yl2222_setUpPointKm= " + srDef.getRefPoint());
						LOG.debug("yl2222_srDef.getSlipDesc()= " + srDef.getSlipDesc());

						if (dataConfig.getTable(19).containsValue(srDef.getSlipDesc())) {
							// direct entrance from EAC to Eway
							tempEvent.setLocType(DataConfig.LOC_TYPE_EA);
							tempEvent.setLocCode(DataConfig.LOC_CODE_EA_MAIN_CARRIAGEWAY);
							tempObjList.setAffectedEqtMainEA(tempEvent);

							// 5- copy only 2 affected AVMS into the current
							// object list
							int j = 0;
							int limit = 0;

							if (event.isTotalClosure()) {
								limit = TEMPpty.eaAvmsCountTotalClosure;
							} else {
								limit = TEMPpty.eaAvmsCountNonTotalClosure;
							}

							for (int ind = 0; ind < tempObjList.affectedAVMS.size(); ind++) {
								if (j == limit)
									break;
								AVMSSign avmsSign = (AVMSSign) tempObjList.affectedAVMS.get(ind);

								if (avmsSign.getLocCode() == DataConfig.LOC_CODE_EA_MAIN_CARRIAGEWAY) {
									this.affectedAVMS.add(avmsSign);
									LOG.debug("add affected AVMS");

									j = j + 1;
								}
							}

							tempObjList = new ObjectList();

						} else {
							if (srDef.getType().equals("EXI")) {
								tempEvent.setLocCode(DataConfig.LOC_CODE_EA_EXI);
							} else {
								tempEvent.setLocCode(DataConfig.LOC_CODE_EA_ENT);
							}
							tempObjList.setAffectedEqtEASlipRoad(tempEvent);
							this.affectedAVMS.addAll(tempObjList.affectedAVMS);

							// YL
							// this.affectedFMS.addAll(tempObjList2.getAffectedFMSList());

						}

					}
				}
				else if(event.getLocCode() == LocationCode.EWAY_ENTRANCE) {
					// by Tian He
					// If it is EWAY entrance and it is not an EAC entrance,
					// 	we should not processing other entrances.
				}
				// } end if event.loccode =2
				else {
					tempEaObj = EaObjectInfo.getObjectByAssocRefPoint(dataSource, ewObj.getObjID());

					if (tempEaObj != null) {
						dir = tempEaObj.getOriginName().equals(event.getRoadName()) ? 2 : 1;
						kmMark = dir == 1 ? tempEaObj.getEndKm() : 0;
						tempObjList.isEwayAffectingCN = true;
						tempEvent = new TEMEventDetail(event);
						tempEvent.setLocType(DataConfig.LOC_TYPE_EA);
						tempEvent.setLocCode(1);
						tempEvent.setRoadName(tempEaObj.getObjectName());
						tempEvent.setDir(dir);
						tempEvent.setDnPointKm(kmMark);
						tempEvent.setUpPointKm(kmMark);
						tempEvent.setLocDetail(tempEaObj.getObjectId());
						tempObjList.setAffectedEqtEACnLr(tempEvent);
						// 5- copy all affected AVMS into the current object
						// list
						this.affectedAVMS.addAll(tempObjList.affectedAVMS);
						tempObjList.isEwayAffectingCN = false;

						// YL
						// this.affectedFMS.addAll(tempObjList.getAffectedFMSList());
					}
				}

				tempObjList.affectedAVMS.clear();

				// YL
				// tempObjList.affectedFMS.clear();
			}
		} catch (TEMException temExc) {
			LOG.error(logMessage, temExc);
		} catch (SQLException sqlExc) {
			LOG.error(logMessage, sqlExc);
		} catch (Exception exc) {
			LOG.error(logMessage, exc);
		}
	}

	private Vector getEventAffectedEqt(final TEMEventDetail event, final int totalTIDCount, final int totalExitCount) {
		Vector vect1;
		Vector vect2;
		Vector vect3;

		// Event at entrance
		if (event.getLocCode() == LocationCode.EWAY_ENTRANCE) {
			vect1 = getRelevantTTDOnEntrance(event);
			vect1.addAll(getRelevantTEPOnEntrance(event));

			for (int i = 0; i < this.allObjects.size(); i++) {
				if (((EwayObject) this.allObjects.elementAt(i)).getObjID().equals(event.getLocDetail())) {
					this.problemEwayEntrance = (EwayObject) this.allObjects.elementAt(i);
				}
			}
		} else {
			float startKm = 0.0F;
			// Event at exit
			if (event.getLocCode() == LocationCode.EWAY_EXIT) {
				String exitKmMark = "NA";

				if (event.getLocType() == DataConfig.LOC_TYPE_TUNNEL) {
					try {
						exitKmMark = dataConfig.getEntExiKmMark(event.getRoadName(), event.getLocType(),
								event.getLocCode(), event.getLocDetail(), event.getDir(), Boolean.TRUE);
					} catch (Exception exc) {
						LOG.error("Exception caught in ObjectList: Object not found " + event.getLocDetail(), exc);
					}
				} else {
					try {
						exitKmMark = dataConfig.getEntExiKmMark(event.getRoadName(), event.getLocType(),
								event.getLocCode(), event.getLocDetail(), event.getDir(), Boolean.FALSE);
					} catch (Exception exc) {
						LOG.error("Exception caught in ObjectList: Object not found " + event.getLocDetail(), exc);
					}
				}

				if (!exitKmMark.equals("")) {
					startKm = Float.parseFloat(exitKmMark);
				}
			} else {
				startKm = event.getDnPointKm();
			}

			float QEnd = event.getEwayCongtEndPointKm();
			if (event.getCongtStatus() == 0) {
				QEnd = startKm;
			}
			LOG.debug("QEnd = " + QEnd);

			// STAN: changed test on locType from locType != 2 to locType = 0 or
			// 1
			// if ((event.getLocType() == 0 || event.getLocType() == 1)
			// && ((event.getLocCode() == 1 || event.getLocCode() == 0)) // YL
			// added event.getLocCode() == 0
			// && event.getQLength() < 0.0001F && (new
			// Config()).getClosureStatus(event) == 0) {

			if ((event.getLocType() == LocationType.EXPRESSWAY || event.getLocType() == LocationType.TUNNEL)
					&& event.getLocCode() == LocationCode.EWAY_EXIT && event.getQLength() < 0.0001F
					&& (new Config()).getClosureStatus(event) == 0) {
				// bug fix for WO 1030640
				if(event.getRoadName().equalsIgnoreCase("TPE") && (10 <= startKm && startKm <= 11) && event.getDir() == 2)
					vect1 = getObjWithinTwoPoints(this.allObjects, event.getDir(), startKm,
						startKm + (float) (event.getDir() * 2 - 3) * TEMPpty.alertZoneLengthExit +1);
				else
					vect1 = getObjWithinTwoPoints(this.allObjects, event.getDir(), startKm,
							startKm + (float) (event.getDir() * 2 - 3) * TEMPpty.alertZoneLengthExit);

				float endKM = startKm + (float) (event.getDir() * 2 - 3) * TEMPpty.alertZoneLengthExit;
				LOG.trace("endKm= " + endKM);

			} else {
				vect1 = getObjWithinTwoPoints(this.allObjects, event.getDir(), startKm, QEnd);

				for (int i = 0; i < vect1.size(); i++) {
					if (((EwayObject) vect1.elementAt(i)).getObjType().equals("EXI")) {
						this.firstExitList_.addElement(vect1.elementAt(i));

						LOG.debug(new StringBuffer("Exits:").append(((EwayObject) vect1.elementAt(i)).getObjID())
								.append(",  AR number:").append(((EwayObject) vect1.elementAt(i)).getRouteID()));
					}
				}

				vect2 = getObjectAfterQ(this.allObjects, event.getRoadName(), event.getDir(), QEnd, totalTIDCount,
						totalExitCount);

				int tempCount = 1;
				if (event.getDir() == 1) {
					Config.setExitD1Ref(0.0F);
				} else {
					Config.setExitD1Ref(9999F);
				}

				for (int i = 0; i < vect2.size(); i++) {
					if (!((EwayObject) vect2.elementAt(i)).getObjType().equals("EXI")
							|| ((EwayObject) vect2.elementAt(i)).getInhibition() != 0) {
						continue;
					}

					if (tempCount == 1) {
						this.firstExitList_.addElement(vect2.elementAt(i));

						LOG.debug(new StringBuffer("Exits:").append(((EwayObject) vect2.elementAt(i)).getObjID())
								.append(",  AR number:").append(((EwayObject) vect2.elementAt(i)).getRouteID()));
						tempCount++;
						continue;
					}

					if (tempCount != 2) {
						continue;
					}

					Config.setExitD1(((EwayObject) vect2.elementAt(i)).getSlipDesc());
					Config.setExitD1Ref(((EwayObject) vect2.elementAt(i)).getRefPoint());
					break;
				}

				vect3 = getObjXmAhead(this.allObjects, event.getDir(), event.getDnPointKm(), TEMPpty.xKmAhead);
				vect1.addAll(vect3);
				vect1.addAll(vect2);

			}
		}
		return vect1;
	}

	public final void setAffectedEqtAdjEway(final TEMEventDetail event, final int adjTIDCount, final int adjExitCount,
			final float exitDKm) {
		LOG.debug("setAffectedEqtAdjEway::adjTIDCount[" + adjTIDCount + "], adjExitCount[" + adjExitCount + "]");

		final String incidentEway = event.getRoadName();
		final int incidentEwayDir = event.getDir();
		Vector temVec = new Vector();
		Vector tempAllEqtOnAdjEway = new Vector();
		int isAdjTIDDisplayAftExitD = -1;

		for (int i = 0; i < this.allObjects.size(); i++) {
			EwayObject ewayObject = (EwayObject) this.allObjects.elementAt(i);

			final String type = ewayObject.getObjType();
			final float ref = ewayObject.getRefPoint();
			final int dir = ewayObject.getDir();
			final String roadName = ewayObject.getRoadName();
			final String adjEwayString = ewayObject.getAssoEway();

			if (!type.equals("ENT") || !isSameEwayIgnoreCteTun(roadName, incidentEway) || (dir != incidentEwayDir)
					|| !isWithinAER(ref) || (adjEwayString == null) || adjEwayString.equals("0")) {
				continue;
			}

			final Vector tmp = getAdjEway(adjEwayString);
			if (dir == 1) {
				if (ref < exitDKm) {
					isAdjTIDDisplayAftExitD = 1;
				} else {
					isAdjTIDDisplayAftExitD = 0;
				}
			} else if (ref > exitDKm) {
				isAdjTIDDisplayAftExitD = 1;
			} else {
				isAdjTIDDisplayAftExitD = 0;
			}

			if (Math.abs(event.getDnPointKm() - ref) <= TEMPpty.distToAdjPoint) {
				this.evtCloseToJointPt = 1;
			}

			for (int k = 0; k < tmp.size(); k++) {
				final String singleAdjEway = (String) tmp.elementAt(k);
				final Eway adjEway = new Eway(singleAdjEway);

				tempAllEqtOnAdjEway = getAllAffectedEqt(adjEway.getDir(), adjEway.getName());

				temVec = getObjectAfterQ(tempAllEqtOnAdjEway, adjEway.getName(), adjEway.getDir(),
						adjEway.getStartPoint(), adjTIDCount, adjExitCount);

				setAdjEwayVMDInfo(temVec, adjEway, event.getMultiEventType(), isAdjTIDDisplayAftExitD);
			}
		}
	}

	public final Vector getAdjEway(final String adjEwayString) {
		final Vector output = new Vector();
		final StringTokenizer stok = new StringTokenizer(adjEwayString, ",");
		while (stok.hasMoreTokens()) {
			output.add(stok.nextElement());
		}

		LOG.debug("getAdjEway size= " + output.size());
		return output;
	}

	public void initialiseObjectList() {
	}

	public final void setAffectedVMSDetailInfo(final Vector allAffectedVMS, final TEMEventDetail event,
			final float endOfAlertZone, final float definedAffTSDRangeFloat) {
		LOG.debug("Entering setAffectedVMSDetailInfo.");
		LOG.debug("EventIrId[" + event.getIrId() + "], AffectedVMSCount[" + allAffectedVMS.size()
				+ "], EndOfAlertZone[" + endOfAlertZone + "], DefinedAffTSDRange[" + definedAffTSDRangeFloat + "]");

		final float dnPointKm = event.getDnPointKm();
		final float qLengthFloat = event.getQLength();
		final int eventNo = event.getMultiEventType();
		final float alertZoneLengthFloat = Math.abs(dnPointKm - endOfAlertZone);
		final int scale = 10000;
		final int alertZoneLength = (int) (alertZoneLengthFloat * scale);
		final int definedAffectedTSDRange = (int) (definedAffTSDRangeFloat * scale);
		final int qLength = (int) (qLengthFloat * scale);
		int indexOfTID = 0;
		int indexOfTTD = 0;
		int indexOfTIP = 0;
		int indexOfTTP = 0;
		int indexOfTEP = 0;
		final Config config = new Config();

		LOG.debug("111event.getRoadName()= " + event.getRoadName());

		// YL added for WVT
		if (event.getRoadName().equals(ExpresswayName.WVT)) {

			// LOG.debug("YL_event.getRoadName()= " + event.getRoadName());

			// for WVT EVMS/AVMS, need to distinguish MCN/MCS/MAC
			// set the activated equipment when an incident happens on WVT MCN

			if (event.getLocDetail().equals("wsvtn_MCN")) {

				FMSSign vid1 = new FMSSign("EVMS_01_00002", EquipmentType.EVMS);
				FMSSign vid2 = new FMSSign("AVMS_01_00002", EquipmentType.AVMS);

				affectedFMS.addElement(vid1);
				affectedFMS.addElement(vid2);

				LOG.debug("affectedFMS_mcn= " + affectedFMS);

				if (event.getType() != 8) { // heavy traffic no LUS activated

					char[] LaneChar = event.getLaneBlockage().toCharArray();
					if (event.getDnPointKm() <= 0.232) {

						if (LaneChar[10] != '1') {
							LUSSignDetail vid_lus1 = new LUSSignDetail("LUS_01_00021", EquipmentType.LUS);
							vid_lus1.setSysID("ST");
							affectedLUS.addElement(vid_lus1);
						}
						if (LaneChar[9] != '1') {
							LUSSignDetail vid_lus2 = new LUSSignDetail("LUS_01_00022", EquipmentType.LUS);
							vid_lus2.setSysID("ST");
							affectedLUS.addElement(vid_lus2);
						}
						if (LaneChar[0] != '1') {
							LUSSignDetail vid_lus3 = new LUSSignDetail("LUS_01_00022", EquipmentType.LUS);
							vid_lus3.setSysID("ST");
							affectedLUS.addElement(vid_lus3);
						}
					}

					if (event.getDnPointKm() > 0.232 && event.getDnPointKm() <= 0.33) {
						if (LaneChar[10] != '1') {
							LUSSignDetail vid_lus1 = new LUSSignDetail("LUS_01_00021", EquipmentType.LUS);
							LUSSignDetail vid_lus2 = new LUSSignDetail("LUS_01_00041", EquipmentType.LUS);
							vid_lus1.setSysID("ST");
							vid_lus2.setSysID("ST");

							affectedLUS.addElement(vid_lus1);
							affectedLUS.addElement(vid_lus2);
						}
						if (LaneChar[9] != '1') {
							LUSSignDetail vid_lus3 = new LUSSignDetail("LUS_01_00022", EquipmentType.LUS);
							LUSSignDetail vid_lus4 = new LUSSignDetail("LUS_01_00042", EquipmentType.LUS);
							vid_lus3.setSysID("ST");
							vid_lus4.setSysID("ST");

							affectedLUS.addElement(vid_lus3);
							affectedLUS.addElement(vid_lus4);
						}
						if (LaneChar[0] != '1') {
							LUSSignDetail vid_lus5 = new LUSSignDetail("LUS_01_00022", EquipmentType.LUS);
							LUSSignDetail vid_lus6 = new LUSSignDetail("LUS_01_00042", EquipmentType.LUS);
							vid_lus5.setSysID("ST");
							vid_lus6.setSysID("ST");

							affectedLUS.addElement(vid_lus5);
							affectedLUS.addElement(vid_lus6);
						}
					}

					if (event.getDnPointKm() > 0.33 && event.getDnPointKm() <= 0.37) {
						if (LaneChar[10] != '1') {
							LUSSignDetail vid_lus1 = new LUSSignDetail("LUS_01_00021", EquipmentType.LUS);
							LUSSignDetail vid_lus2 = new LUSSignDetail("LUS_01_00041", EquipmentType.LUS);
							LUSSignDetail vid_lus3 = new LUSSignDetail("LUS_01_00061", EquipmentType.LUS);
							vid_lus1.setSysID("ST");
							vid_lus2.setSysID("ST");
							vid_lus3.setSysID("ST");

							affectedLUS.addElement(vid_lus1);
							affectedLUS.addElement(vid_lus2);
							affectedLUS.addElement(vid_lus3);
						}
						if (LaneChar[9] != '1') {
							LUSSignDetail vid_lus4 = new LUSSignDetail("LUS_01_00022", EquipmentType.LUS);
							LUSSignDetail vid_lus5 = new LUSSignDetail("LUS_01_00042", EquipmentType.LUS);
							LUSSignDetail vid_lus6 = new LUSSignDetail("LUS_01_00062", EquipmentType.LUS);
							vid_lus4.setSysID("ST");
							vid_lus5.setSysID("ST");
							vid_lus6.setSysID("ST");

							affectedLUS.addElement(vid_lus4);
							affectedLUS.addElement(vid_lus5);
							affectedLUS.addElement(vid_lus6);
						}

						if (LaneChar[0] != '1') {
							LUSSignDetail vid_lus7 = new LUSSignDetail("LUS_01_00042", EquipmentType.LUS);
							LUSSignDetail vid_lus8 = new LUSSignDetail("LUS_01_00062", EquipmentType.LUS);
							vid_lus7.setSysID("ST");
							vid_lus8.setSysID("ST");

							affectedLUS.addElement(vid_lus7);
							affectedLUS.addElement(vid_lus8);
						}
					}

					if (event.getDnPointKm() > 0.37 && event.getDnPointKm() <= 0.42) {
						if (LaneChar[10] != '1') {
							LUSSignDetail vid_lus1 = new LUSSignDetail("LUS_01_00021", EquipmentType.LUS);
							LUSSignDetail vid_lus2 = new LUSSignDetail("LUS_01_00041", EquipmentType.LUS);
							LUSSignDetail vid_lus3 = new LUSSignDetail("LUS_01_00061", EquipmentType.LUS);
							LUSSignDetail vid_lus4 = new LUSSignDetail("LUS_01_00081", EquipmentType.LUS);

							vid_lus1.setSysID("ST");
							vid_lus2.setSysID("ST");
							vid_lus3.setSysID("ST");
							vid_lus4.setSysID("ST");

							affectedLUS.addElement(vid_lus1);
							affectedLUS.addElement(vid_lus2);
							affectedLUS.addElement(vid_lus3);
							affectedLUS.addElement(vid_lus4);

						}
						if (LaneChar[9] != '1') {
							LUSSignDetail vid_lus5 = new LUSSignDetail("LUS_01_00022", EquipmentType.LUS);
							LUSSignDetail vid_lus6 = new LUSSignDetail("LUS_01_00042", EquipmentType.LUS);
							LUSSignDetail vid_lus7 = new LUSSignDetail("LUS_01_00062", EquipmentType.LUS);
							LUSSignDetail vid_lus8 = new LUSSignDetail("LUS_01_00082", EquipmentType.LUS);

							vid_lus5.setSysID("ST");
							vid_lus6.setSysID("ST");
							vid_lus7.setSysID("ST");
							vid_lus8.setSysID("ST");

							affectedLUS.addElement(vid_lus5);
							affectedLUS.addElement(vid_lus6);
							affectedLUS.addElement(vid_lus7);
							affectedLUS.addElement(vid_lus8);
						}

						if (LaneChar[0] != '1') {
							LUSSignDetail vid_lus9 = new LUSSignDetail("LUS_01_00062", EquipmentType.LUS);
							LUSSignDetail vid_lus10 = new LUSSignDetail("LUS_01_00082", EquipmentType.LUS);

							vid_lus9.setSysID("ST");
							vid_lus10.setSysID("ST");

							affectedLUS.addElement(vid_lus9);
							affectedLUS.addElement(vid_lus10);
						}
					}

					if (event.getDnPointKm() > 0.42 && event.getDnPointKm() <= 0.49) {
						if (LaneChar[10] != '1') {
							LUSSignDetail vid_lus1 = new LUSSignDetail("LUS_01_00021", EquipmentType.LUS);
							LUSSignDetail vid_lus2 = new LUSSignDetail("LUS_01_00041", EquipmentType.LUS);
							LUSSignDetail vid_lus3 = new LUSSignDetail("LUS_01_00061", EquipmentType.LUS);
							LUSSignDetail vid_lus4 = new LUSSignDetail("LUS_01_00081", EquipmentType.LUS);
							LUSSignDetail vid_lus5 = new LUSSignDetail("LUS_01_00101", EquipmentType.LUS);
							vid_lus1.setSysID("ST");
							vid_lus2.setSysID("ST");
							vid_lus3.setSysID("ST");
							vid_lus4.setSysID("ST");
							vid_lus5.setSysID("ST");

							affectedLUS.addElement(vid_lus1);
							affectedLUS.addElement(vid_lus2);
							affectedLUS.addElement(vid_lus3);
							affectedLUS.addElement(vid_lus4);
							affectedLUS.addElement(vid_lus5);
						}
						if (LaneChar[9] != '1') {
							LUSSignDetail vid_lus6 = new LUSSignDetail("LUS_01_00022", EquipmentType.LUS);
							LUSSignDetail vid_lus7 = new LUSSignDetail("LUS_01_00042", EquipmentType.LUS);
							LUSSignDetail vid_lus8 = new LUSSignDetail("LUS_01_00062", EquipmentType.LUS);
							LUSSignDetail vid_lus9 = new LUSSignDetail("LUS_01_00082", EquipmentType.LUS);
							LUSSignDetail vid_lus10 = new LUSSignDetail("LUS_01_00102", EquipmentType.LUS);
							vid_lus6.setSysID("ST");
							vid_lus7.setSysID("ST");
							vid_lus8.setSysID("ST");
							vid_lus9.setSysID("ST");
							vid_lus10.setSysID("ST");

							affectedLUS.addElement(vid_lus6);
							affectedLUS.addElement(vid_lus7);
							affectedLUS.addElement(vid_lus8);
							affectedLUS.addElement(vid_lus9);
							affectedLUS.addElement(vid_lus10);
						}

						if (LaneChar[0] != '1') {
							LUSSignDetail vid_lus11 = new LUSSignDetail("LUS_01_00082", EquipmentType.LUS);
							LUSSignDetail vid_lus12 = new LUSSignDetail("LUS_01_00102", EquipmentType.LUS);
							vid_lus11.setSysID("ST");
							vid_lus12.setSysID("ST");

							affectedLUS.addElement(vid_lus11);
							affectedLUS.addElement(vid_lus12);
						}
					}

					if (event.getDnPointKm() > 0.49 && event.getDnPointKm() <= 0.71) {
						if (LaneChar[10] != '1') {
							LUSSignDetail vid_lus1 = new LUSSignDetail("LUS_01_00021", EquipmentType.LUS);
							LUSSignDetail vid_lus2 = new LUSSignDetail("LUS_01_00041", EquipmentType.LUS);
							LUSSignDetail vid_lus3 = new LUSSignDetail("LUS_01_00061", EquipmentType.LUS);
							LUSSignDetail vid_lus4 = new LUSSignDetail("LUS_01_00081", EquipmentType.LUS);
							LUSSignDetail vid_lus5 = new LUSSignDetail("LUS_01_00101", EquipmentType.LUS);
							LUSSignDetail vid_lus6 = new LUSSignDetail("LUS_01_00121", EquipmentType.LUS);
							vid_lus1.setSysID("ST");
							vid_lus2.setSysID("ST");
							vid_lus3.setSysID("ST");
							vid_lus4.setSysID("ST");
							vid_lus5.setSysID("ST");
							vid_lus6.setSysID("ST");

							affectedLUS.addElement(vid_lus1);
							affectedLUS.addElement(vid_lus2);
							affectedLUS.addElement(vid_lus3);
							affectedLUS.addElement(vid_lus4);
							affectedLUS.addElement(vid_lus5);
							affectedLUS.addElement(vid_lus6);
						}
						if (LaneChar[9] != '1') {
							LUSSignDetail vid_lus7 = new LUSSignDetail("LUS_01_00022", EquipmentType.LUS);
							LUSSignDetail vid_lus8 = new LUSSignDetail("LUS_01_00042", EquipmentType.LUS);
							LUSSignDetail vid_lus9 = new LUSSignDetail("LUS_01_00062", EquipmentType.LUS);
							LUSSignDetail vid_lus10 = new LUSSignDetail("LUS_01_00082", EquipmentType.LUS);
							LUSSignDetail vid_lus11 = new LUSSignDetail("LUS_01_00102", EquipmentType.LUS);
							LUSSignDetail vid_lus12 = new LUSSignDetail("LUS_01_00122", EquipmentType.LUS);
							vid_lus7.setSysID("ST");
							vid_lus8.setSysID("ST");
							vid_lus9.setSysID("ST");
							vid_lus10.setSysID("ST");
							vid_lus11.setSysID("ST");
							vid_lus12.setSysID("ST");

							affectedLUS.addElement(vid_lus7);
							affectedLUS.addElement(vid_lus8);
							affectedLUS.addElement(vid_lus9);
							affectedLUS.addElement(vid_lus10);
							affectedLUS.addElement(vid_lus11);
							affectedLUS.addElement(vid_lus12);
						}

						if (LaneChar[0] != '1') {
							LUSSignDetail vid_lus13 = new LUSSignDetail("LUS_01_00102", EquipmentType.LUS);
							LUSSignDetail vid_lus14 = new LUSSignDetail("LUS_01_00122", EquipmentType.LUS);
							vid_lus13.setSysID("ST");
							vid_lus14.setSysID("ST");

							affectedLUS.addElement(vid_lus13);
							affectedLUS.addElement(vid_lus14);
						}
					}
				}
				return;
			}

			// set the activated equipment when an incident happens on WVT MAC
			if (event.getLocDetail().equals("wsvtn_MAC")) {

				FMSSign vid1 = new FMSSign("EVMS_01_00501", EquipmentType.EVMS);
				FMSSign vid2 = new FMSSign("AVMS_01_00501", EquipmentType.AVMS);

				affectedFMS.addElement(vid1);
				affectedFMS.addElement(vid2);

				// LOG.debug("affectedFMS_mac" + affectedFMS);
				if (event.getType() != 8) {

					char[] LaneChar = event.getLaneBlockage().toCharArray();
					if (event.getDnPointKm() < 0.013) {

						if (LaneChar[10] != '1') {
							LUSSignDetail vid_lus1 = new LUSSignDetail("LUS_01_00511", EquipmentType.LUS);
							LUSSignDetail vid_lus2 = new LUSSignDetail("LUS_01_00531", EquipmentType.LUS);
							LUSSignDetail vid_lus3 = new LUSSignDetail("LUS_01_00551", EquipmentType.LUS);
							LUSSignDetail vid_lus4 = new LUSSignDetail("LUS_01_00571", EquipmentType.LUS);
							LUSSignDetail vid_lus5 = new LUSSignDetail("LUS_01_00591", EquipmentType.LUS);
							vid_lus1.setSysID("ST");
							vid_lus2.setSysID("ST");
							vid_lus3.setSysID("ST");
							vid_lus4.setSysID("ST");
							vid_lus5.setSysID("ST");

							affectedLUS.addElement(vid_lus1);
							affectedLUS.addElement(vid_lus2);
							affectedLUS.addElement(vid_lus3);
							affectedLUS.addElement(vid_lus4);
							affectedLUS.addElement(vid_lus5);
						}

						if (LaneChar[0] != '1') {
							LUSSignDetail vid_lus6 = new LUSSignDetail("LUS_01_00511", EquipmentType.LUS);
							LUSSignDetail vid_lus7 = new LUSSignDetail("LUS_01_00531", EquipmentType.LUS);
							vid_lus6.setSysID("ST");
							vid_lus7.setSysID("ST");

							affectedLUS.addElement(vid_lus6);
							affectedLUS.addElement(vid_lus7);
						}
					}

					if (event.getDnPointKm() > 0.013 && event.getDnPointKm() <= 0.0485) {
						if (LaneChar[10] != '1') {
							LUSSignDetail vid_lus1 = new LUSSignDetail("LUS_01_00531", EquipmentType.LUS);
							LUSSignDetail vid_lus2 = new LUSSignDetail("LUS_01_00551", EquipmentType.LUS);
							LUSSignDetail vid_lus3 = new LUSSignDetail("LUS_01_00571", EquipmentType.LUS);
							LUSSignDetail vid_lus4 = new LUSSignDetail("LUS_01_00591", EquipmentType.LUS);
							vid_lus1.setSysID("ST");
							vid_lus2.setSysID("ST");
							vid_lus3.setSysID("ST");
							vid_lus4.setSysID("ST");

							affectedLUS.addElement(vid_lus1);
							affectedLUS.addElement(vid_lus2);
							affectedLUS.addElement(vid_lus3);
							affectedLUS.addElement(vid_lus4);
						}

						if (LaneChar[0] != '1') {
							LUSSignDetail vid_lus5 = new LUSSignDetail("LUS_01_00531", EquipmentType.LUS);
							LUSSignDetail vid_lus6 = new LUSSignDetail("LUS_01_00551", EquipmentType.LUS);
							vid_lus5.setSysID("ST");
							vid_lus6.setSysID("ST");

							affectedLUS.addElement(vid_lus5);
							affectedLUS.addElement(vid_lus6);
						}
					}

					if (event.getDnPointKm() > 0.0485 && event.getDnPointKm() <= 0.083) {

						if (LaneChar[10] != '1') {
							LUSSignDetail vid_lus1 = new LUSSignDetail("LUS_01_00551", EquipmentType.LUS);
							LUSSignDetail vid_lus2 = new LUSSignDetail("LUS_01_00571", EquipmentType.LUS);
							LUSSignDetail vid_lus3 = new LUSSignDetail("LUS_01_00591", EquipmentType.LUS);
							vid_lus1.setSysID("ST");
							vid_lus2.setSysID("ST");
							vid_lus3.setSysID("ST");

							affectedLUS.addElement(vid_lus1);
							affectedLUS.addElement(vid_lus2);
							affectedLUS.addElement(vid_lus3);
						}

						if (LaneChar[0] != '1') {
							LUSSignDetail vid_lus4 = new LUSSignDetail("LUS_01_00551", EquipmentType.LUS);
							LUSSignDetail vid_lus5 = new LUSSignDetail("LUS_01_00571", EquipmentType.LUS);
							vid_lus4.setSysID("ST");
							vid_lus5.setSysID("ST");

							affectedLUS.addElement(vid_lus4);
							affectedLUS.addElement(vid_lus5);
						}
					}

					if (event.getDnPointKm() > 0.083 && event.getDnPointKm() <= 0.102) {
						LUSSignDetail vid_lus1 = new LUSSignDetail("LUS_01_00571", EquipmentType.LUS);
						LUSSignDetail vid_lus2 = new LUSSignDetail("LUS_01_00591", EquipmentType.LUS);
						vid_lus1.setSysID("ST");
						vid_lus2.setSysID("ST");

						affectedLUS.addElement(vid_lus1);
						affectedLUS.addElement(vid_lus2);
					}

					if (event.getDnPointKm() > 0.102 && event.getDnPointKm() <= 0.154) {
						LUSSignDetail vid_lus1 = new LUSSignDetail("LUS_01_00591", EquipmentType.LUS);
						vid_lus1.setSysID("ST");

						affectedLUS.addElement(vid_lus1);
					}
				}
				return;
			}

			// set the activated equipment when an incident happens on WVT MCS
			if (event.getLocDetail().equals("wsvtn_MCS") && (event.getDnPointKm() <= 0.287)) {

				FMSSign vid1 = new FMSSign("EVMS_01_00501", EquipmentType.EVMS);
				FMSSign vid2 = new FMSSign("EVMS_01_00001", EquipmentType.EVMS);
				FMSSign vid3 = new FMSSign("AVMS_01_00001", EquipmentType.AVMS);
				FMSSign vid4 = new FMSSign("AVMS_01_00003", EquipmentType.AVMS);
				FMSSign vid5 = new FMSSign("AVMS_01_00501", EquipmentType.AVMS);

				affectedFMS.addElement(vid1);
				affectedFMS.addElement(vid2);
				affectedFMS.addElement(vid3);
				affectedFMS.addElement(vid4);
				affectedFMS.addElement(vid5);

				if (event.getType() != 8) {
					char[] LaneChar = event.getLaneBlockage().toCharArray();
					if (event.getDnPointKm() >= 0.13 && event.getDnPointKm() < 0.247) {

						if (LaneChar[10] != '1') {

							LUSSignDetail vid_lus1 = new LUSSignDetail("LUS_01_00011", EquipmentType.LUS);
							LUSSignDetail vid_lus2 = new LUSSignDetail("LUS_01_00031", EquipmentType.LUS);
							LUSSignDetail vid_lus3 = new LUSSignDetail("LUS_01_00051", EquipmentType.LUS);
							LUSSignDetail vid_lus4 = new LUSSignDetail("LUS_01_00071", EquipmentType.LUS);
							LUSSignDetail vid_lus5 = new LUSSignDetail("LUS_01_00091", EquipmentType.LUS);
							vid_lus1.setSysID("ST");
							vid_lus2.setSysID("ST");
							vid_lus3.setSysID("ST");
							vid_lus4.setSysID("ST");
							vid_lus5.setSysID("ST");

							affectedLUS.addElement(vid_lus1);
							affectedLUS.addElement(vid_lus2);
							affectedLUS.addElement(vid_lus3);
							affectedLUS.addElement(vid_lus4);
							affectedLUS.addElement(vid_lus5);
						}
						if (LaneChar[9] != '1') {
							LUSSignDetail vid_lus6 = new LUSSignDetail("LUS_01_00012", EquipmentType.LUS);
							LUSSignDetail vid_lus7 = new LUSSignDetail("LUS_01_00032", EquipmentType.LUS);
							LUSSignDetail vid_lus8 = new LUSSignDetail("LUS_01_00052", EquipmentType.LUS);
							LUSSignDetail vid_lus9 = new LUSSignDetail("LUS_01_00072", EquipmentType.LUS);
							LUSSignDetail vid_lus10 = new LUSSignDetail("LUS_01_00092", EquipmentType.LUS);

							vid_lus6.setSysID("ST");
							vid_lus7.setSysID("ST");
							vid_lus8.setSysID("ST");
							vid_lus9.setSysID("ST");
							vid_lus10.setSysID("ST");

							affectedLUS.addElement(vid_lus6);
							affectedLUS.addElement(vid_lus7);
							affectedLUS.addElement(vid_lus8);
							affectedLUS.addElement(vid_lus9);
							affectedLUS.addElement(vid_lus10);
						}

						if (LaneChar[8] != '1') {
							LUSSignDetail vid_lus11 = new LUSSignDetail("LUS_01_00013", EquipmentType.LUS);
							LUSSignDetail vid_lus12 = new LUSSignDetail("LUS_01_00511", EquipmentType.LUS);
							LUSSignDetail vid_lus13 = new LUSSignDetail("LUS_01_00531", EquipmentType.LUS);
							LUSSignDetail vid_lus14 = new LUSSignDetail("LUS_01_00551", EquipmentType.LUS);
							LUSSignDetail vid_lus15 = new LUSSignDetail("LUS_01_00571", EquipmentType.LUS);
							LUSSignDetail vid_lus16 = new LUSSignDetail("LUS_01_00591", EquipmentType.LUS);
							vid_lus11.setSysID("ST");
							vid_lus12.setSysID("ST");
							vid_lus13.setSysID("ST");
							vid_lus14.setSysID("ST");
							vid_lus15.setSysID("ST");
							vid_lus16.setSysID("ST");

							affectedLUS.addElement(vid_lus11);
							affectedLUS.addElement(vid_lus12);
							affectedLUS.addElement(vid_lus13);
							affectedLUS.addElement(vid_lus14);
							affectedLUS.addElement(vid_lus15);
							affectedLUS.addElement(vid_lus16);

						}

						if (LaneChar[0] != '1') {
							LUSSignDetail vid_lus17 = new LUSSignDetail("LUS_01_00032", EquipmentType.LUS);
							LUSSignDetail vid_lus18 = new LUSSignDetail("LUS_01_00052", EquipmentType.LUS);
							vid_lus17.setSysID("ST");
							vid_lus18.setSysID("ST");

							affectedLUS.addElement(vid_lus17);
							affectedLUS.addElement(vid_lus18);
						}
						// continue;
					}

					if (event.getDnPointKm() > 0.247 && event.getDnPointKm() <= 0.287) {
						if (LaneChar[10] != '1') {
							LUSSignDetail vid_lus1 = new LUSSignDetail("LUS_01_00031", EquipmentType.LUS);
							LUSSignDetail vid_lus2 = new LUSSignDetail("LUS_01_00051", EquipmentType.LUS);
							LUSSignDetail vid_lus3 = new LUSSignDetail("LUS_01_00071", EquipmentType.LUS);
							LUSSignDetail vid_lus4 = new LUSSignDetail("LUS_01_00091", EquipmentType.LUS);
							vid_lus1.setSysID("ST");
							vid_lus2.setSysID("ST");
							vid_lus3.setSysID("ST");
							vid_lus4.setSysID("ST");

							affectedLUS.addElement(vid_lus1);
							affectedLUS.addElement(vid_lus2);
							affectedLUS.addElement(vid_lus3);
							affectedLUS.addElement(vid_lus4);

						}
						if (LaneChar[9] != '1') {
							LUSSignDetail vid_lus5 = new LUSSignDetail("LUS_01_00032", EquipmentType.LUS);
							LUSSignDetail vid_lus6 = new LUSSignDetail("LUS_01_00052", EquipmentType.LUS);
							LUSSignDetail vid_lus7 = new LUSSignDetail("LUS_01_00072", EquipmentType.LUS);
							LUSSignDetail vid_lus8 = new LUSSignDetail("LUS_01_00092", EquipmentType.LUS);
							vid_lus5.setSysID("ST");
							vid_lus6.setSysID("ST");
							vid_lus7.setSysID("ST");
							vid_lus8.setSysID("ST");

							affectedLUS.addElement(vid_lus5);
							affectedLUS.addElement(vid_lus6);
							affectedLUS.addElement(vid_lus7);
							affectedLUS.addElement(vid_lus8);

						}

						if (LaneChar[8] != '1') {
							LUSSignDetail vid_lus11 = new LUSSignDetail("LUS_01_00511", EquipmentType.LUS);
							LUSSignDetail vid_lus12 = new LUSSignDetail("LUS_01_00531", EquipmentType.LUS);
							LUSSignDetail vid_lus13 = new LUSSignDetail("LUS_01_00551", EquipmentType.LUS);
							LUSSignDetail vid_lus14 = new LUSSignDetail("LUS_01_00571", EquipmentType.LUS);
							LUSSignDetail vid_lus15 = new LUSSignDetail("LUS_01_00591", EquipmentType.LUS);
							vid_lus11.setSysID("ST");
							vid_lus12.setSysID("ST");
							vid_lus13.setSysID("ST");
							vid_lus14.setSysID("ST");
							vid_lus15.setSysID("ST");

							affectedLUS.addElement(vid_lus11);
							affectedLUS.addElement(vid_lus12);
							affectedLUS.addElement(vid_lus13);
							affectedLUS.addElement(vid_lus14);
							affectedLUS.addElement(vid_lus15);

						}

						if (LaneChar[0] != '1') {
							LUSSignDetail vid_lus16 = new LUSSignDetail("LUS_01_00052", EquipmentType.LUS);
							LUSSignDetail vid_lus17 = new LUSSignDetail("LUS_01_00072", EquipmentType.LUS);
							vid_lus16.setSysID("ST");
							vid_lus17.setSysID("ST");

							affectedLUS.addElement(vid_lus16);
							affectedLUS.addElement(vid_lus17);
						}
						// continue;
					}
				}
				// the incidents activated equipments on both MCS and MAC
				// if (event.getDnPointKm()<0.287){
			}
			if (event.getLocDetail().equals("wsvtn_MCS") && (event.getDnPointKm() > 0.287)) {

				FMSSign vid1 = new FMSSign("EVMS_01_00001", EquipmentType.EVMS);
				FMSSign vid2 = new FMSSign("AVMS_01_00001", EquipmentType.AVMS);
				FMSSign vid3 = new FMSSign("AVMS_01_00003", EquipmentType.AVMS);

				affectedFMS.addElement(vid1);
				affectedFMS.addElement(vid2);
				affectedFMS.addElement(vid3);

				if (event.getType() != 8) {
					char[] LaneChar = event.getLaneBlockage().toCharArray();

					if (event.getDnPointKm() > 0.287 && event.getDnPointKm() <= 0.329) {
						if (LaneChar[10] != '1') {
							LUSSignDetail vid_lus1 = new LUSSignDetail("LUS_01_00031", EquipmentType.LUS);
							LUSSignDetail vid_lus2 = new LUSSignDetail("LUS_01_00051", EquipmentType.LUS);
							LUSSignDetail vid_lus3 = new LUSSignDetail("LUS_01_00071", EquipmentType.LUS);
							LUSSignDetail vid_lus4 = new LUSSignDetail("LUS_01_00091", EquipmentType.LUS);

							vid_lus1.setSysID("ST");
							vid_lus2.setSysID("ST");
							vid_lus3.setSysID("ST");
							vid_lus4.setSysID("ST");

							affectedLUS.addElement(vid_lus1);
							affectedLUS.addElement(vid_lus2);
							affectedLUS.addElement(vid_lus3);
							affectedLUS.addElement(vid_lus4);

						}
						if (LaneChar[9] != '1') {
							LUSSignDetail vid_lus5 = new LUSSignDetail("LUS_01_00032", EquipmentType.LUS);
							LUSSignDetail vid_lus6 = new LUSSignDetail("LUS_01_00052", EquipmentType.LUS);
							LUSSignDetail vid_lus7 = new LUSSignDetail("LUS_01_00072", EquipmentType.LUS);
							LUSSignDetail vid_lus8 = new LUSSignDetail("LUS_01_00092", EquipmentType.LUS);
							vid_lus5.setSysID("ST");
							vid_lus6.setSysID("ST");
							vid_lus7.setSysID("ST");
							vid_lus8.setSysID("ST");

							affectedLUS.addElement(vid_lus5);
							affectedLUS.addElement(vid_lus6);
							affectedLUS.addElement(vid_lus7);
							affectedLUS.addElement(vid_lus8);

						}

						if (LaneChar[0] != '1') {
							LUSSignDetail vid_lus9 = new LUSSignDetail("LUS_01_00032", EquipmentType.LUS);
							LUSSignDetail vid_lus10 = new LUSSignDetail("LUS_01_00052", EquipmentType.LUS);
							vid_lus9.setSysID("ST");
							vid_lus10.setSysID("ST");

							affectedLUS.addElement(vid_lus9);
							affectedLUS.addElement(vid_lus10);
						}
						// continue;
					}
					if (event.getDnPointKm() > 0.329 && event.getDnPointKm() <= 0.41) {
						if (LaneChar[10] != '1') {
							LUSSignDetail vid_lus1 = new LUSSignDetail("LUS_01_00051", EquipmentType.LUS);
							LUSSignDetail vid_lus2 = new LUSSignDetail("LUS_01_00071", EquipmentType.LUS);
							LUSSignDetail vid_lus3 = new LUSSignDetail("LUS_01_00091", EquipmentType.LUS);
							vid_lus1.setSysID("ST");
							vid_lus2.setSysID("ST");
							vid_lus3.setSysID("ST");

							affectedLUS.addElement(vid_lus1);
							affectedLUS.addElement(vid_lus2);
							affectedLUS.addElement(vid_lus3);
						}
						if (LaneChar[9] != '1') {
							LUSSignDetail vid_lus4 = new LUSSignDetail("LUS_01_00052", EquipmentType.LUS);
							LUSSignDetail vid_lus5 = new LUSSignDetail("LUS_01_00072", EquipmentType.LUS);
							LUSSignDetail vid_lus6 = new LUSSignDetail("LUS_01_00092", EquipmentType.LUS);
							vid_lus4.setSysID("ST");
							vid_lus5.setSysID("ST");
							vid_lus6.setSysID("ST");

							affectedLUS.addElement(vid_lus4);
							affectedLUS.addElement(vid_lus5);
							affectedLUS.addElement(vid_lus6);
						}

						if (LaneChar[0] != '1') {
							LUSSignDetail vid_lus7 = new LUSSignDetail("LUS_01_00052", EquipmentType.LUS);
							LUSSignDetail vid_lus8 = new LUSSignDetail("LUS_01_00072", EquipmentType.LUS);
							vid_lus7.setSysID("ST");
							vid_lus8.setSysID("ST");

							affectedLUS.addElement(vid_lus7);
							affectedLUS.addElement(vid_lus8);
						}
						// continue;
					}

					if (event.getDnPointKm() > 0.41 && event.getDnPointKm() <= 0.49) {
						if (LaneChar[10] != '1') {
							LUSSignDetail vid_lus1 = new LUSSignDetail("LUS_01_00071", EquipmentType.LUS);
							LUSSignDetail vid_lus2 = new LUSSignDetail("LUS_01_00091", EquipmentType.LUS);
							vid_lus1.setSysID("ST");
							vid_lus2.setSysID("ST");

							affectedLUS.addElement(vid_lus1);
							affectedLUS.addElement(vid_lus2);
						}
						if (LaneChar[9] != '1') {
							LUSSignDetail vid_lus3 = new LUSSignDetail("LUS_01_00072", EquipmentType.LUS);
							LUSSignDetail vid_lus4 = new LUSSignDetail("LUS_01_00092", EquipmentType.LUS);
							vid_lus3.setSysID("ST");
							vid_lus4.setSysID("ST");

							affectedLUS.addElement(vid_lus3);
							affectedLUS.addElement(vid_lus4);
						}

						if (LaneChar[0] != '1') {
							LUSSignDetail vid_lus5 = new LUSSignDetail("LUS_01_00072", EquipmentType.LUS);
							LUSSignDetail vid_lus6 = new LUSSignDetail("LUS_01_00092", EquipmentType.LUS);
							vid_lus5.setSysID("ST");
							vid_lus6.setSysID("ST");

							affectedLUS.addElement(vid_lus5);
							affectedLUS.addElement(vid_lus6);
						}
						// continue;
					}

					if (event.getDnPointKm() > 0.49 && event.getDnPointKm() <= 0.77) {
						if (LaneChar[10] != '1') {
							LUSSignDetail vid_lus1 = new LUSSignDetail("LUS_01_00091", EquipmentType.LUS);
							vid_lus1.setSysID("ST");

							affectedLUS.addElement(vid_lus1);
						}
						if (LaneChar[9] != '1') {
							LUSSignDetail vid_lus2 = new LUSSignDetail("LUS_01_00092", EquipmentType.LUS);
							vid_lus2.setSysID("ST");

							affectedLUS.addElement(vid_lus2);
						}

						if (LaneChar[0] != '1') {
							LUSSignDetail vid_lus3 = new LUSSignDetail("LUS_01_00092", EquipmentType.LUS);
							vid_lus3.setSysID("ST");

							affectedLUS.addElement(vid_lus3);
						}
					}
				}
			}
			return;
		} // end of WVT

		// 25/07/2014 by Tian He
		// Adding for SGT
		boolean isSGTEvent = event.getRoadName().equals(ExpresswayName.SGT);
		if (isSGTEvent) {

			// 1.) Get affected AVMS and EVMS for SGT
			setSGTAffectedVMS();
			boolean isHeavyTraffic = event.getType() == EventType.HEAVY_TRAFFIC;

			// 2.) Get affected LUS for SGT
			// Heavy Traffic incident will not affect LUS
			if (!isHeavyTraffic) {
				boolean onSGW = event.getLocDetail().equalsIgnoreCase("sgttn_sgw");
				boolean onSGL = event.getLocDetail().equalsIgnoreCase("sgttn_sgl");
				boolean onSGK = event.getLocDetail().equalsIgnoreCase("sgttn_sgk");
				String laneBrokage = event.getLaneBlockage();
				boolean isLane1Block = laneBrokage
						.charAt(laneBrokage.length() - 1) != '1';
				boolean isLane2Block = laneBrokage
						.charAt(laneBrokage.length() - 2) != '1';

				ArrayList fecthedLUS = null;

				if (onSGW) {
					// SGW has 2 lanes
					boolean movedToShoulder = event.getWreckageRemovalTime()>0;
					boolean isSGWClosed = event.isTotalClosure() && !movedToShoulder;
					boolean onSGWShoulder = event.isOnShoulder() || movedToShoulder;
					boolean onSGWLane = !(isSGWClosed || onSGWShoulder);
					float dnPoint = event.getDnPointKm();
					float upPoint = event.getUpPointKm();

					// This number of LUS is based on KBRS
					int SGWLane1RedZoneStartIndex = 0;
					int SGWLane1RedZoneNumberOfLUS = 0;
					int SGWLane1AmberZoneStartIndex = 0;
					int SGWLane1AmberZoneNumberOfLUS = 0;

					int SGWLane2RedZoneStartIndex = 0;
					int SGWLane2RedZoneNumberOfLUS = 0;
					int SGWLane2AmberZoneStartIndex = 0;
					int SGWLane2AmberZoneNumberOfLUS = 0;

					if (isSGWClosed) {
						if (dnPoint < 0.176) {
							SGWLane1RedZoneStartIndex = 0;
							SGWLane1RedZoneNumberOfLUS = 1;
							SGWLane2RedZoneStartIndex = 0;
							SGWLane2RedZoneNumberOfLUS = 1;
						} else if (dnPoint < 0.196) {
							SGWLane1RedZoneStartIndex = 0;
							SGWLane1RedZoneNumberOfLUS = 2;
							SGWLane2RedZoneStartIndex = 0;
							SGWLane2RedZoneNumberOfLUS = 2;
						} else if (dnPoint < 0.217) {
							SGWLane1RedZoneStartIndex = 0;
							SGWLane1RedZoneNumberOfLUS = 3;
							SGWLane2RedZoneStartIndex = 0;
							SGWLane2RedZoneNumberOfLUS = 3;
						} else if (dnPoint < 0.254) {
							SGWLane1RedZoneStartIndex = 0;
							SGWLane1RedZoneNumberOfLUS = 4;
							SGWLane2RedZoneStartIndex = 0;
							SGWLane2RedZoneNumberOfLUS = 4;
						} else if (dnPoint < 0.280) {
							SGWLane1RedZoneStartIndex = 0;
							SGWLane1RedZoneNumberOfLUS = 5;
							SGWLane2RedZoneStartIndex = 0;
							SGWLane2RedZoneNumberOfLUS = 5;
						} else if (dnPoint < 0.309) {
							SGWLane1RedZoneStartIndex = 0;
							SGWLane1RedZoneNumberOfLUS = 6;
							SGWLane2RedZoneStartIndex = 0;
							SGWLane2RedZoneNumberOfLUS = 6;
						} else if (dnPoint < 0.345) {
							SGWLane1RedZoneStartIndex = 0;
							SGWLane1RedZoneNumberOfLUS = 7;
							SGWLane2RedZoneStartIndex = 0;
							SGWLane2RedZoneNumberOfLUS = 7;
						} else if (dnPoint < 0.362) {
							SGWLane1RedZoneStartIndex = 0;
							SGWLane1RedZoneNumberOfLUS = 8;
							SGWLane2RedZoneStartIndex = 0;
							SGWLane2RedZoneNumberOfLUS = 8;
						} else if (dnPoint < 0.405) {
							SGWLane1RedZoneStartIndex = 0;
							SGWLane1RedZoneNumberOfLUS = 9;
							SGWLane2RedZoneStartIndex = 0;
							SGWLane2RedZoneNumberOfLUS = 9;
						} else if (dnPoint < 0.435) {
							SGWLane1RedZoneStartIndex = 0;
							SGWLane1RedZoneNumberOfLUS = 10;
							SGWLane2RedZoneStartIndex = 0;
							SGWLane2RedZoneNumberOfLUS = 10;
						} else if (dnPoint < 0.484) {
							SGWLane1RedZoneStartIndex = 0;
							SGWLane1RedZoneNumberOfLUS = 11;
							SGWLane2RedZoneStartIndex = 0;
							SGWLane2RedZoneNumberOfLUS = 11;
						} else {
							SGWLane1RedZoneStartIndex = 0;
							SGWLane1RedZoneNumberOfLUS = 12;
							SGWLane2RedZoneStartIndex = 0;
							SGWLane2RedZoneNumberOfLUS = 12;
						}

					} else if (onSGWLane) {

						if (dnPoint < 0.147) {
							SGWLane1RedZoneStartIndex = 0;
							SGWLane1RedZoneNumberOfLUS = 0;
							SGWLane2RedZoneStartIndex = 0;
							SGWLane2RedZoneNumberOfLUS = 0;

							SGWLane1AmberZoneStartIndex = 0;
							SGWLane1AmberZoneNumberOfLUS = 0;
							SGWLane2AmberZoneStartIndex = 0;
							SGWLane2AmberZoneNumberOfLUS = 0;
						} else if (dnPoint < 0.176) {
							SGWLane1RedZoneStartIndex = 0;
							SGWLane1RedZoneNumberOfLUS = 1;
							SGWLane2RedZoneStartIndex = 0;
							SGWLane2RedZoneNumberOfLUS = 1;

							SGWLane1AmberZoneStartIndex = 0;
							SGWLane1AmberZoneNumberOfLUS = 0;
							SGWLane2AmberZoneStartIndex = 0;
							SGWLane2AmberZoneNumberOfLUS = 0;
						} else if (dnPoint < 0.196) {
							SGWLane1RedZoneStartIndex = 0;
							SGWLane1RedZoneNumberOfLUS = 2;
							SGWLane2RedZoneStartIndex = 0;
							SGWLane2RedZoneNumberOfLUS = 2;

							SGWLane1AmberZoneStartIndex = 0;
							SGWLane1AmberZoneNumberOfLUS = 0;
							SGWLane2AmberZoneStartIndex = 0;
							SGWLane2AmberZoneNumberOfLUS = 0;
						} else if (dnPoint < 0.217) {
							SGWLane1RedZoneStartIndex = 0;
							SGWLane1RedZoneNumberOfLUS = 3;
							SGWLane2RedZoneStartIndex = 0;
							SGWLane2RedZoneNumberOfLUS = 3;

							SGWLane1AmberZoneStartIndex = 0;
							SGWLane1AmberZoneNumberOfLUS = 0;
							SGWLane2AmberZoneStartIndex = 0;
							SGWLane2AmberZoneNumberOfLUS = 0;
						} else if (dnPoint < 0.254) {
							SGWLane1RedZoneStartIndex = 0;
							SGWLane1RedZoneNumberOfLUS = 4;
							SGWLane2RedZoneStartIndex = 0;
							SGWLane2RedZoneNumberOfLUS = 4;

							SGWLane1AmberZoneStartIndex = 0;
							SGWLane1AmberZoneNumberOfLUS = 0;
							SGWLane2AmberZoneStartIndex = 0;
							SGWLane2AmberZoneNumberOfLUS = 0;
						} else if (dnPoint < 0.280) {
							SGWLane1RedZoneStartIndex = 1;
							SGWLane1RedZoneNumberOfLUS = 4;
							SGWLane2RedZoneStartIndex = 1;
							SGWLane2RedZoneNumberOfLUS = 4;

							SGWLane1AmberZoneStartIndex = 0;
							SGWLane1AmberZoneNumberOfLUS = 1;
							SGWLane2AmberZoneStartIndex = 0;
							SGWLane2AmberZoneNumberOfLUS = 1;
						} else if (dnPoint < 0.309) {
							SGWLane1RedZoneStartIndex = 3;
							SGWLane1RedZoneNumberOfLUS = 3;
							SGWLane2RedZoneStartIndex = 3;
							SGWLane2RedZoneNumberOfLUS = 3;

							SGWLane1AmberZoneStartIndex = 0;
							SGWLane1AmberZoneNumberOfLUS = 3;
							SGWLane2AmberZoneStartIndex = 0;
							SGWLane2AmberZoneNumberOfLUS = 3;
						} else if (dnPoint < 0.345) {
							SGWLane1RedZoneStartIndex = 3;
							SGWLane1RedZoneNumberOfLUS = 4;
							SGWLane2RedZoneStartIndex = 3;
							SGWLane2RedZoneNumberOfLUS = 4;

							SGWLane1AmberZoneStartIndex = 0;
							SGWLane1AmberZoneNumberOfLUS = 3;
							SGWLane2AmberZoneStartIndex = 0;
							SGWLane2AmberZoneNumberOfLUS = 3;
						} else if (dnPoint < 0.362) {
							SGWLane1RedZoneStartIndex = 5;
							SGWLane1RedZoneNumberOfLUS = 3;
							SGWLane2RedZoneStartIndex = 5;
							SGWLane2RedZoneNumberOfLUS = 3;

							SGWLane1AmberZoneStartIndex = 3;
							SGWLane1AmberZoneNumberOfLUS = 2;
							SGWLane2AmberZoneStartIndex = 3;
							SGWLane2AmberZoneNumberOfLUS = 2;
						} else if (dnPoint < 0.405) {
							SGWLane1RedZoneStartIndex = 5;
							SGWLane1RedZoneNumberOfLUS = 4;
							SGWLane2RedZoneStartIndex = 5;
							SGWLane2RedZoneNumberOfLUS = 4;

							SGWLane1AmberZoneStartIndex = 3;
							SGWLane1AmberZoneNumberOfLUS = 2;
							SGWLane2AmberZoneStartIndex = 3;
							SGWLane2AmberZoneNumberOfLUS = 2;
						} else if (dnPoint < 0.435) {
							SGWLane1RedZoneStartIndex = 6;
							SGWLane1RedZoneNumberOfLUS = 4;
							SGWLane2RedZoneStartIndex = 6;
							SGWLane2RedZoneNumberOfLUS = 4;

							SGWLane1AmberZoneStartIndex = 3;
							SGWLane1AmberZoneNumberOfLUS = 3;
							SGWLane2AmberZoneStartIndex = 3;
							SGWLane2AmberZoneNumberOfLUS = 3;
						} else if (dnPoint < 0.484) {
							SGWLane1RedZoneStartIndex = 8;
							SGWLane1RedZoneNumberOfLUS = 3;
							SGWLane2RedZoneStartIndex = 8;
							SGWLane2RedZoneNumberOfLUS = 3;

							SGWLane1AmberZoneStartIndex = 5;
							SGWLane1AmberZoneNumberOfLUS = 3;
							SGWLane2AmberZoneStartIndex = 5;
							SGWLane2AmberZoneNumberOfLUS = 3;
						} else {
							SGWLane1RedZoneStartIndex = 9;
							SGWLane1RedZoneNumberOfLUS = 3;
							SGWLane2RedZoneStartIndex = 9;
							SGWLane2RedZoneNumberOfLUS = 3;

							SGWLane1AmberZoneStartIndex = 6;
							SGWLane1AmberZoneNumberOfLUS = 3;
							SGWLane2AmberZoneStartIndex = 6;
							SGWLane2AmberZoneNumberOfLUS = 3;
						}

						// If the problem lane is not lane 1 or 2. Should not
						// propose.
						if (!isLane1Block) {
							SGWLane1AmberZoneNumberOfLUS = 0;
							SGWLane1AmberZoneStartIndex = 0;
							SGWLane1RedZoneNumberOfLUS = 0;
							SGWLane1RedZoneStartIndex = 0;
						}
						if (!isLane2Block) {
							SGWLane2AmberZoneNumberOfLUS = 0;
							SGWLane2AmberZoneStartIndex = 0;
							SGWLane2RedZoneNumberOfLUS = 0;
							SGWLane2RedZoneStartIndex = 0;
						}

					} else if (onSGWShoulder) {
						if (dnPoint < 0.147) {
							SGWLane2AmberZoneStartIndex = 0;
							SGWLane2AmberZoneNumberOfLUS = 0;
						} else if (dnPoint < 0.176) {
							SGWLane2AmberZoneStartIndex = 0;
							SGWLane2AmberZoneNumberOfLUS = 1;
						} else if (dnPoint < 0.196) {
							SGWLane2AmberZoneStartIndex = 0;
							SGWLane2AmberZoneNumberOfLUS = 2;
						} else if (dnPoint < 0.217) {
							SGWLane2AmberZoneStartIndex = 0;
							SGWLane2AmberZoneNumberOfLUS = 3;
						} else if (dnPoint < 0.254) {
							SGWLane2AmberZoneStartIndex = 0;
							SGWLane2AmberZoneNumberOfLUS = 4;
						} else if (dnPoint < 0.280) {
							SGWLane2AmberZoneStartIndex = 1;
							SGWLane2AmberZoneNumberOfLUS = 4;
						} else if (dnPoint < 0.309) {
							SGWLane2AmberZoneStartIndex = 3;
							SGWLane2AmberZoneNumberOfLUS = 3;
						} else if (dnPoint < 0.345) {
							SGWLane2AmberZoneStartIndex = 3;
							SGWLane2AmberZoneNumberOfLUS = 4;
						} else if (dnPoint < 0.362) {
							SGWLane2AmberZoneStartIndex = 5;
							SGWLane2AmberZoneNumberOfLUS = 3;
						} else if (dnPoint < 0.405) {
							SGWLane2AmberZoneStartIndex = 5;
							SGWLane2AmberZoneNumberOfLUS = 4;
						} else if (dnPoint < 0.435) {
							SGWLane2AmberZoneStartIndex = 6;
							SGWLane2AmberZoneNumberOfLUS = 4;
						} else if (dnPoint < 0.484) {
							SGWLane2AmberZoneStartIndex = 8;
							SGWLane2AmberZoneNumberOfLUS = 3;
						} else {
							SGWLane2AmberZoneStartIndex = 9;
							SGWLane2AmberZoneNumberOfLUS = 3;
						}
					} else {
						// Unknown Case, incident not on shoulder or lane 1/2 or
						// total closure...
					}

					fecthedLUS = getSGTLUSbyLane(event.getLocDetail(), 1,
							SGWLane1RedZoneStartIndex,
							SGWLane1RedZoneNumberOfLUS);
					addRedZoneLUStoAffectedList(fecthedLUS);

					fecthedLUS = getSGTLUSbyLane(event.getLocDetail(), 2,
							SGWLane2RedZoneStartIndex,
							SGWLane2RedZoneNumberOfLUS);
					addRedZoneLUStoAffectedList(fecthedLUS);

					fecthedLUS = getSGTLUSbyLane(event.getLocDetail(), 1,
							SGWLane1AmberZoneStartIndex,
							SGWLane1AmberZoneNumberOfLUS);
					addAmberZoneLUStoAffectedList(fecthedLUS);

					fecthedLUS = getSGTLUSbyLane(event.getLocDetail(), 2,
							SGWLane2AmberZoneStartIndex,
							SGWLane2AmberZoneNumberOfLUS);
					addAmberZoneLUStoAffectedList(fecthedLUS);
				}

				if (onSGL) {
					// SGL has 1 lane
					int SGWLane2RedZoneStartIndex = 0;
					int SGWLane2RedZoneNumberOfLUS = 0;
					int SGWLane2AmberZoneStartIndex = 0;
					int SGWLane2AmberZoneNumberOfLUS = 0;
					int SGLAmberZoneStartIndex = 0;
					int SGLAmberNumberOfLUS = 0;
					int SGLRedZoneStartIndex = 0;
					int SGLRedNumberOfLUS = 0;
					
					boolean movedToShoulder = event.getWreckageRemovalTime()>0;
					// SGL only have 1 lane, if the only lane is closed, it is
					// an total closure event...
					if (event.isTotalClosure() && !movedToShoulder) {
						SGWLane2AmberZoneStartIndex = 6;
						SGWLane2AmberZoneNumberOfLUS = 3;
						SGWLane2RedZoneStartIndex = 9;
						SGWLane2RedZoneNumberOfLUS = 3;
						if (dnPointKm < 0.025) {
							SGLRedZoneStartIndex = 0;
							SGLRedNumberOfLUS = 0;
						} else if (dnPointKm < 0.065) {
							SGLRedZoneStartIndex = 0;
							SGLRedNumberOfLUS = 1;
						} else if (dnPointKm < 0.077) {
							SGLRedZoneStartIndex = 0;
							SGLRedNumberOfLUS = 2;
						} else if (dnPointKm < 0.116) {
							SGLRedZoneStartIndex = 0;
							SGLRedNumberOfLUS = 3;
						} else if (dnPointKm < 0.137) {
							SGLRedZoneStartIndex = 0;
							SGLRedNumberOfLUS = 4;
						} else if (dnPointKm < 0.234) {
							SGLRedZoneStartIndex = 0;
							SGLRedNumberOfLUS = 5;
						} else if (dnPointKm < 0.258) {
							SGLRedZoneStartIndex = 0;
							SGLRedNumberOfLUS = 6;
						} else if (dnPointKm < 0.288) {
							SGLRedZoneStartIndex = 0;
							SGLRedNumberOfLUS = 7;
						} else if (dnPointKm < 0.313) {
							SGLRedZoneStartIndex = 0;
							SGLRedNumberOfLUS = 8;
						} else if (dnPointKm < 0.360) {
							SGLRedZoneStartIndex = 0;
							SGLRedNumberOfLUS = 9;
						} else if (dnPointKm < 0.417) {
							SGLRedZoneStartIndex = 0;
							SGLRedNumberOfLUS = 10;
						} else if (dnPointKm < 0.477) {
							SGLRedZoneStartIndex = 0;
							SGLRedNumberOfLUS = 11;
						} else {
							SGLRedZoneStartIndex = 0;
							SGLRedNumberOfLUS = 12;
						}
					}
					if (event.isOnShoulder() || movedToShoulder) {
						if (dnPointKm < 0.025) {
							SGWLane2AmberZoneStartIndex = 9;
							SGWLane2AmberZoneNumberOfLUS = 3;
							SGLAmberZoneStartIndex = 0;
							SGLAmberNumberOfLUS = 0;
						} else if (dnPointKm < 0.065) {
							SGWLane2AmberZoneStartIndex = 9;
							SGWLane2AmberZoneNumberOfLUS = 3;
							SGLAmberZoneStartIndex = 0;
							SGLAmberNumberOfLUS = 1;
						} else if (dnPointKm < 0.077) {
							SGWLane2AmberZoneStartIndex = 11;
							SGWLane2AmberZoneNumberOfLUS = 1;
							SGLAmberZoneStartIndex = 0;
							SGLAmberNumberOfLUS = 2;
						} else if (dnPointKm < 0.116) {
							SGWLane2AmberZoneStartIndex = 11;
							SGWLane2AmberZoneNumberOfLUS = 1;
							SGLAmberZoneStartIndex = 0;
							SGLAmberNumberOfLUS = 3;
						} else if (dnPointKm < 0.137) {
							SGWLane2AmberZoneStartIndex = 11;
							SGWLane2AmberZoneNumberOfLUS = 1;
							SGLAmberZoneStartIndex = 0;
							SGLAmberNumberOfLUS = 4;
						} else if (dnPointKm < 0.234) {
							SGWLane2AmberZoneStartIndex = 11;
							SGWLane2AmberZoneNumberOfLUS = 1;
							SGLAmberZoneStartIndex = 0;
							SGLAmberNumberOfLUS = 5;
						} else if (dnPointKm < 0.258) {
							SGWLane2AmberZoneStartIndex = 11;
							SGWLane2AmberZoneNumberOfLUS = 1;
							SGLAmberZoneStartIndex = 0;
							SGLAmberNumberOfLUS = 6;
						} else if (dnPointKm < 0.288) {
							SGWLane2AmberZoneStartIndex = 11;
							SGWLane2AmberZoneNumberOfLUS = 1;
							SGLAmberZoneStartIndex = 0;
							SGLAmberNumberOfLUS = 7;
						} else if (dnPointKm < 0.313) {
							SGWLane2AmberZoneStartIndex = 11;
							SGWLane2AmberZoneNumberOfLUS = 1;
							SGLAmberZoneStartIndex = 0;
							SGLAmberNumberOfLUS = 8;
						} else if (dnPointKm < 0.360) {
							SGWLane2AmberZoneStartIndex = 11;
							SGWLane2AmberZoneNumberOfLUS = 1;
							SGLAmberZoneStartIndex = 0;
							SGLAmberNumberOfLUS = 9;
						} else if (dnPointKm < 0.417) {
							SGWLane2AmberZoneStartIndex = 11;
							SGWLane2AmberZoneNumberOfLUS = 1;
							SGLAmberZoneStartIndex = 0;
							SGLAmberNumberOfLUS = 10;
						} else if (dnPointKm < 0.477) {
							SGWLane2AmberZoneStartIndex = 11;
							SGWLane2AmberZoneNumberOfLUS = 1;
							SGLAmberZoneStartIndex = 0;
							SGLAmberNumberOfLUS = 11;
						} else {
							SGWLane2AmberZoneStartIndex = 11;
							SGWLane2AmberZoneNumberOfLUS = 1;
							SGLAmberZoneStartIndex = 0;
							SGLAmberNumberOfLUS = 12;
						}
					}

					fecthedLUS = getSGTLUSbyLane("sgttn_sgw", 2,
							SGWLane2RedZoneStartIndex,
							SGWLane2RedZoneNumberOfLUS);
					addRedZoneLUStoAffectedList(fecthedLUS);

					fecthedLUS = getSGTLUSbyLane("sgttn_sgw", 2,
							SGWLane2AmberZoneStartIndex,
							SGWLane2AmberZoneNumberOfLUS);
					addAmberZoneLUStoAffectedList(fecthedLUS);

					fecthedLUS = getSGTLUSbyLane("sgttn_sgl", 1,
							SGLAmberZoneStartIndex, SGLAmberNumberOfLUS);
					addAmberZoneLUStoAffectedList(fecthedLUS);

					fecthedLUS = getSGTLUSbyLane("sgttn_sgl", 1,
							SGLRedZoneStartIndex,
							SGLRedNumberOfLUS);
					addRedZoneLUStoAffectedList(fecthedLUS);
				}

				if (onSGK) {
					// SGK has 1 lane
					int SGWLane1RedZoneStartIndex = 0;
					int SGWLane1RedZoneNumberOfLUS = 0;
					int SGWLane1AmberZoneStartIndex = 0;
					int SGWLane1AmberZoneNumberOfLUS = 0;
					int SGKRedZoneStartIndex = 0;
					int SGKRedZoneNumberOfLUS = 0;
					int SGKAmberZoneStartIndex = 0;
					int SGKAmberZoneNumberOfLUS = 0;

					boolean movedToShoulder = event.getWreckageRemovalTime()>0;
					if (event.isTotalClosure() && !movedToShoulder) {

						SGWLane1RedZoneStartIndex = 9;
						SGWLane1RedZoneNumberOfLUS = 3;
						SGWLane1AmberZoneStartIndex = 6;
						SGWLane1AmberZoneNumberOfLUS = 3;

						if (dnPointKm < 0.064) {
							SGKRedZoneStartIndex = 0;
							SGKRedZoneNumberOfLUS = 0;
						} else if (dnPointKm < 0.150) {
							SGKRedZoneStartIndex = 0;
							SGKRedZoneNumberOfLUS = 1;
						} else if (dnPointKm < 0.235) {
							SGKRedZoneStartIndex = 0;
							SGKRedZoneNumberOfLUS = 2;
						} else {
							SGKRedZoneStartIndex = 0;
							SGKRedZoneNumberOfLUS = 3;
						}
					}
					if (event.isOnShoulder() || movedToShoulder) {
						if (dnPointKm < 0.064) {
							SGWLane1AmberZoneStartIndex = 9;
							SGWLane1AmberZoneNumberOfLUS = 3;
							SGKAmberZoneStartIndex = 0;
							SGKAmberZoneNumberOfLUS = 0;
						} else if (dnPointKm < 0.150) {
							SGWLane1AmberZoneStartIndex = 11;
							SGWLane1AmberZoneNumberOfLUS = 1;
							SGKAmberZoneStartIndex = 0;
							SGKAmberZoneNumberOfLUS = 1;
						} else if (dnPointKm < 0.235) {
							SGWLane1AmberZoneStartIndex = 11;
							SGWLane1AmberZoneNumberOfLUS = 1;
							SGKAmberZoneStartIndex = 0;
							SGKAmberZoneNumberOfLUS = 2;
						} else {
							SGWLane1AmberZoneStartIndex = 11;
							SGWLane1AmberZoneNumberOfLUS = 1;
							SGKAmberZoneStartIndex = 0;
							SGKAmberZoneNumberOfLUS = 3;
						}
					}

					fecthedLUS = getSGTLUSbyLane("sgttn_sgw", 1,
							SGWLane1RedZoneStartIndex,
							SGWLane1RedZoneNumberOfLUS);
					addRedZoneLUStoAffectedList(fecthedLUS);

					fecthedLUS = getSGTLUSbyLane("sgttn_sgw", 1,
							SGWLane1AmberZoneStartIndex,
							SGWLane1AmberZoneNumberOfLUS);
					addAmberZoneLUStoAffectedList(fecthedLUS);

					fecthedLUS = getSGTLUSbyLane("sgttn_sgk", 1,
							SGKAmberZoneStartIndex, SGKAmberZoneNumberOfLUS);
					addAmberZoneLUStoAffectedList(fecthedLUS);

					fecthedLUS = getSGTLUSbyLane("sgttn_sgk", 1,
							SGKRedZoneStartIndex,
							SGKRedZoneNumberOfLUS);
					addRedZoneLUStoAffectedList(fecthedLUS);
				}
			}
			return;
		} // end of SGT
		
		for (int i = 0; i < allAffectedVMS.size(); i++) {
			final String id = ((EwayObject) allAffectedVMS.elementAt(i)).getObjID();
			final String type = ((EwayObject) allAffectedVMS.elementAt(i)).getObjType();
			final float kmMark = ((EwayObject) allAffectedVMS.elementAt(i)).getRefPoint();
			final float deltaLengthFloat = Math.abs(kmMark - dnPointKm);
			final int deltaLength = (int) (deltaLengthFloat * scale);
			final int dir = ((EwayObject) allAffectedVMS.elementAt(i)).getDir();
			final String ewayLabName = ((EwayObject) allAffectedVMS.elementAt(i)).getEwayLabName();

			if (!StringUtils.isEmpty(ewayLabName)) {
				float multiplier = 1.0f;
				if (kmMark < 0.0) {
					multiplier *= -1.0f;
				}

				event.setEwayRoadName(ewayLabName);
				event.setEwayERP(multiplier
						* ((EwayConfig) this.ewayConfigTable.get(ewayLabName.toUpperCase())).getEwayErp());
			}

			LOG.debug("ObjectList.setAffectedVMSDetailInfo id[" + id + "] type[" + type + "] kmMark[" + kmMark
					+ "] dnPointKm[" + dnPointKm + "] deltaLengthFloat[" + deltaLengthFloat + "] dir[" + dir
					+ "] qLengthFloat[" + qLengthFloat + "] alertZoneLengthFloat[" + alertZoneLengthFloat
					+ "] DnPointKmOfDnEvent[" + event.getDnPointKmOfDnEvent() + "] DnPointKmOfUpEvent["
					+ event.getDnPointKmOfUpEvent() + "] ewayLabName[" + ewayLabName + "] ");

			if (event.getRoadName().equals(ExpresswayName.FCT)) {
				if (EquipmentType.NES.equalsIgnoreCase(type) || EquipmentType.NLTS.equalsIgnoreCase(type)) {
					FISSign vid = new FISSign(id, type);
					affectedFIS.addElement(vid);
					continue;
				}

				if (EquipmentType.LUS.equals(type)) {
					LUSSignDetail vid = new LUSSignDetail(id, "ST");
					vid.setKmMark(kmMark);
					vid.setEventNo(-2);
					affectedLUS.addElement(vid);

					continue;
				}

				if (EquipmentType.TMD.equalsIgnoreCase(type) || EquipmentType.AVMS.equalsIgnoreCase(type)) {
					String slipDesc = ((EwayObject) allAffectedVMS.elementAt(i)).getSlipDesc();
					FMSSign vid = new FMSSign(id, type, slipDesc);
					affectedFMS.addElement(vid);
				}
				continue;
			}

			if ((EquipmentType.TID.equalsIgnoreCase(type) || EquipmentType.TMD.equalsIgnoreCase(type))
					&& (((dir == 1) && (kmMark > dnPointKm)) || ((dir == 2) && (kmMark < dnPointKm)))) {

				if (!TEMPpty.disabledExistingVMS) {
					final ITIPSignInfo tid = new TIDSignDetail(id);
					tid.setZoneType("X_Km_Ahead_Zone");
					tid.setZoneTypeCode(5);
					tid.setWithinQ(0);
					tid.setIndex(0);
					tid.setKmMark(kmMark);
					tid.setEventNo(eventNo);
					this.affectedTID.addElement(tid);
				}

				continue;
			}

			if (EquipmentType.TIP.equalsIgnoreCase(type)
					&& (((dir == 1) && (kmMark > dnPointKm)) || ((dir == 2) && (kmMark < dnPointKm)))) {

				if (!Config.isEwayForNewVMSDisabled(event.getRoadName())) {
					// Full Graphic
					final ITIPSignInfo tip = new TIPSignDetail(id);
					tip.setZoneType("X_Km_Ahead_Zone");
					tip.setZoneTypeCode(5);
					tip.setWithinQ(0);
					tip.setIndex(0);
					tip.setKmMark(kmMark);
					tip.setEventNo(eventNo);
					this.affectedTID.addElement(tip);
				}

				continue;
			}

			if (event.getDnPointKmOfDnEvent() > 0.0F) {
				final float maxKm = Math.max(event.getDnPointKmOfDnEvent(), event.getDnPointKmOfUpEvent());
				final float minKm = Math.min(event.getDnPointKmOfDnEvent(), event.getDnPointKmOfUpEvent());

				LOG.debug("kmMark[" + kmMark + "] minKm[" + minKm + "] maxKm[" + maxKm + "]");

				if ((kmMark <= maxKm) && (kmMark > minKm)) {
					if (EquipmentType.TTD.equalsIgnoreCase(type)) {
						if (!TEMPpty.disabledExistingVMS) {
							final ITTPSignInfo ttd = new TTDSignDetail(id);
							ttd.setZoneType("Btwn2IR");
							ttd.setZoneTypeCode(6);
							ttd.setKmMark(kmMark);
							ttd.setEventNo(event.getMultiEventType());
							this.affectedTTD.add(ttd);
						}
					} else if (EquipmentType.TTP.equalsIgnoreCase(type)) {
						if (!Config.isEwayForNewVMSDisabled(event.getRoadName())) {
							// Full Graphic
							final ITTPSignInfo ttp = new TTPSignDetail(id);
							ttp.setZoneType("Btwn2IR");
							ttp.setZoneTypeCode(6);
							ttp.setKmMark(kmMark);
							ttp.setEventNo(event.getMultiEventType());
							this.affectedTTD.add(ttp);
						}
					} else if (EquipmentType.TID.equalsIgnoreCase(type) || EquipmentType.TMD.equalsIgnoreCase(type)) {
						if (!TEMPpty.disabledExistingVMS) {
							final ITIPSignInfo tid = new TIDSignDetail(id);
							tid.setZoneType("Btwn2IR");
							tid.setZoneTypeCode(6);
							tid.setKmMark(kmMark);
							tid.setEventNo(event.getMultiEventType());
							tid.setWithinQ(0);
							this.affectedTID.add(tid);
						}
					} else if (EquipmentType.TIP.equalsIgnoreCase(type)) {
						if (!Config.isEwayForNewVMSDisabled(event.getRoadName())) {
							// Full Graphic
							final ITIPSignInfo tip = new TIPSignDetail(id);
							tip.setZoneType("Btwn2IR");
							tip.setZoneTypeCode(6);
							tip.setKmMark(kmMark);
							tip.setEventNo(event.getMultiEventType());
							tip.setWithinQ(0);
							this.affectedTID.add(tip);
						}
					}

					// To activate TEP on CTE Tunnel
					if ((ExpresswayName.CTE.equalsIgnoreCase(event.getRoadName()) || ExpresswayName.TUN
							.equalsIgnoreCase(event.getRoadName())) && (EquipmentType.TEP.equalsIgnoreCase(type))) {
						LOG.debug("TEP is activated - Btwn2IR");

						if (!Config.isEwayForNewVMSDisabled(event.getRoadName())) {
							// Full Graphic
							final ITEPSignInfo tep = new TEPSignDetail(id);
							tep.setZoneType("Btwn2IR");
							tep.setZoneTypeCode(6);
							tep.setEventNo(event.getMultiEventType());
							tep.setKmMark(kmMark);
							this.affectedTED.addElement(tep);
						}
					}
				}
			}

			if (EquipmentType.TSD.equalsIgnoreCase(type)) {
				if ((deltaLength <= definedAffectedTSDRange)
						&& (event.getLocCode() == LocationCode.EWAY_MAIN_CARRIAGEWAY)) {
					if (!TEMPpty.disabledExistingVMS) {
						final ITSPSignInfo tsd = new TSDSignDetail(id);
						tsd.setEventNo(eventNo);
						tsd.setKmMark(kmMark);
						this.affectedTSD.addElement(tsd);
					}
				}
				continue;
			} else if (EquipmentType.TSP.equalsIgnoreCase(type)) {
				if ((deltaLength <= definedAffectedTSDRange)
						&& (event.getLocCode() == LocationCode.EWAY_MAIN_CARRIAGEWAY)) {

					if (!Config.isEwayForNewVMSDisabled(event.getRoadName())) {
						// Full Graphic
						final ITSPSignInfo tsp = new TSPSignDetail(id);
						tsp.setEventNo(eventNo);
						tsp.setKmMark(kmMark);
						this.affectedTSD.addElement(tsp);
					}
				}
				continue;
			}

			if (qLength > alertZoneLength) {
				if (EquipmentType.TID.equalsIgnoreCase(type) || EquipmentType.TMD.equalsIgnoreCase(type)) {
					if (deltaLength <= alertZoneLength) {
						if (!TEMPpty.disabledExistingVMS) {
							final ITIPSignInfo tid = new TIDSignDetail(id);
							tid.setZoneType(ALERT_ZONE);
							tid.setZoneTypeCode(1);
							tid.setWithinQ(1);
							tid.setIndex(++indexOfTID);
							tid.setKmMark(kmMark);
							tid.setEventNo(eventNo);
							this.affectedTID.addElement(tid);
						}
						continue;
					}

					if (deltaLength > qLength) {
						if (!TEMPpty.disabledExistingVMS) {
							final ITIPSignInfo tid = new TIDSignDetail(id);
							tid.setZoneType(GUIDE_ZONE);
							tid.setZoneTypeCode(3);
							tid.setWithinQ(0);
							tid.setIndex(++indexOfTID);
							tid.setKmMark(kmMark);
							tid.setEventNo(eventNo);
							this.affectedTID.addElement(tid);
						}
					} else {
						if (!TEMPpty.disabledExistingVMS) {
							final ITIPSignInfo tid = new TIDSignDetail(id);
							tid.setZoneType("JAM_ZONE");
							tid.setZoneTypeCode(2);
							tid.setWithinQ(1);
							tid.setIndex(++indexOfTID);
							tid.setKmMark(kmMark);
							tid.setEventNo(eventNo);
							this.affectedTID.addElement(tid);
						}
					}
					continue;
				} else if (EquipmentType.TIP.equalsIgnoreCase(type)) {
					if (deltaLength <= alertZoneLength) {
						if (!Config.isEwayForNewVMSDisabled(event.getRoadName())
								&& EquipmentType.TIP.equalsIgnoreCase(type)) {
							// Full Graphic
							final ITIPSignInfo tip = new TIPSignDetail(id);
							tip.setZoneType(ALERT_ZONE);
							tip.setZoneTypeCode(1);
							tip.setWithinQ(1);
							tip.setIndex(++indexOfTIP);
							tip.setKmMark(kmMark);
							tip.setEventNo(eventNo);
							this.affectedTID.addElement(tip);
						}

						continue;
					}

					if (deltaLength > qLength) {
						if (!Config.isEwayForNewVMSDisabled(event.getRoadName())) {
							// Full Graphic
							final ITIPSignInfo tip = new TIPSignDetail(id);
							tip.setZoneType(GUIDE_ZONE);
							tip.setZoneTypeCode(3);
							tip.setWithinQ(0);
							tip.setIndex(++indexOfTIP);
							tip.setKmMark(kmMark);
							tip.setEventNo(eventNo);
							this.affectedTID.addElement(tip);
						}
					} else {
						if (!Config.isEwayForNewVMSDisabled(event.getRoadName())) {
							// Full Graphic
							final ITIPSignInfo tip = new TIPSignDetail(id);
							tip.setZoneType("JAM_ZONE");
							tip.setZoneTypeCode(2);
							tip.setWithinQ(1);
							tip.setIndex(++indexOfTIP);
							tip.setKmMark(kmMark);
							tip.setEventNo(eventNo);
							this.affectedTID.addElement(tip);
						}
					}
					continue;
				}

				// To activate TEP on CTE Tunnel
				if ((ExpresswayName.CTE.equalsIgnoreCase(event.getRoadName()) || ExpresswayName.TUN
						.equalsIgnoreCase(event.getRoadName())) && EquipmentType.TEP.equalsIgnoreCase(type)) {
					LOG.debug("TEP is activated - jam");

					if (!Config.isEwayForNewVMSDisabled(event.getRoadName())) {
						float entKmMark = config.getEntranceKmMark(event, id);
						LOG.debug("entKmMark=" + entKmMark);

						int newDeltaLength = (event.getLocCode() < LocationCode.TUN_ENTRANCE) ? (int) (Math
								.abs(((entKmMark > 0) ? entKmMark : kmMark) - dnPointKm) * scale) : deltaLength;

						// Full Graphic
						final ITEPSignInfo tep = new TEPSignDetail(id);
						if (newDeltaLength <= alertZoneLength) {
							tep.setZoneType("ALERT_ZONE");
							tep.setZoneTypeCode(1);
						} else if (newDeltaLength > qLength) {
							tep.setZoneType("GUIDE_ZONE");
							tep.setZoneTypeCode(3);
						} else {
							tep.setZoneType("JAM_ZONE");
							tep.setZoneTypeCode(2);
						}

						tep.setEventNo(eventNo);
						tep.setKmMark((event.getLocCode() < LocationCode.TUN_ENTRANCE && entKmMark > 0) ? entKmMark
								: kmMark);
						tep.setIndex(++indexOfTEP);
						this.affectedTED.addElement(tep);
					}

					continue;
				}

				if (EquipmentType.TTD.equalsIgnoreCase(type)) {
					if ((float) deltaLength <= 1E-005F) {
						if (!TEMPpty.disabledExistingVMS) {
							final ITTPSignInfo ttd = new TTDSignDetail(id);
							ttd.setZoneType("ReleTTDs");
							ttd.setZoneTypeCode(0);
							ttd.setIndex(++indexOfTTD);
							ttd.setKmMark(kmMark);
							ttd.setEventNo(eventNo);
							this.affectedTTD.addElement(ttd);
						}

						continue;
					}

					if (deltaLength <= alertZoneLength) {
						if (!TEMPpty.disabledExistingVMS) {
							final ITTPSignInfo ttd = new TTDSignDetail(id);
							ttd.setZoneType(ALERT_ZONE);
							ttd.setZoneTypeCode(1);
							ttd.setIndex(++indexOfTTD);
							ttd.setKmMark(kmMark);
							ttd.setWithinQ(1);
							ttd.setEventNo(eventNo);
							this.affectedTTD.addElement(ttd);
						}

						continue;
					}

					if (deltaLength > qLength) {
						if (!TEMPpty.disabledExistingVMS) {
							final ITTPSignInfo ttd = new TTDSignDetail(id);
							ttd.setZoneType(GUIDE_ZONE);
							ttd.setZoneTypeCode(3);
							ttd.setIndex(++indexOfTTD);
							ttd.setKmMark(kmMark);
							ttd.setWithinQ(0);
							ttd.setEventNo(eventNo);
							this.affectedTTD.addElement(ttd);
						}
					} else {
						if (!TEMPpty.disabledExistingVMS) {
							final ITTPSignInfo ttd = new TTDSignDetail(id);
							ttd.setZoneType("JAM_ZONE");
							ttd.setZoneTypeCode(2);
							ttd.setIndex(++indexOfTTD);
							ttd.setKmMark(kmMark);
							ttd.setWithinQ(1);
							ttd.setEventNo(eventNo);
							this.affectedTTD.addElement(ttd);
						}
					}

					continue;
				} else if (EquipmentType.TTP.equalsIgnoreCase(type)) {
					if ((float) deltaLength <= 1E-005F) {
						if (!Config.isEwayForNewVMSDisabled(event.getRoadName())) {
							// Full Graphic
							final ITTPSignInfo ttp = new TTPSignDetail(id);
							ttp.setZoneType("ReleTTDs");
							ttp.setZoneTypeCode(0);
							ttp.setIndex(++indexOfTTP);
							ttp.setKmMark(kmMark);
							ttp.setEventNo(eventNo);
							this.affectedTTD.addElement(ttp);
						}

						continue;
					}

					if (deltaLength <= alertZoneLength) {
						if (!Config.isEwayForNewVMSDisabled(event.getRoadName())) {
							// Full Graphic
							final ITTPSignInfo ttp = new TTPSignDetail(id);
							ttp.setZoneType(ALERT_ZONE);
							ttp.setZoneTypeCode(1);
							ttp.setIndex(++indexOfTTP);
							ttp.setKmMark(kmMark);
							ttp.setWithinQ(1);
							ttp.setEventNo(eventNo);
							this.affectedTTD.addElement(ttp);
						}

						continue;
					}

					if (deltaLength > qLength) {
						if (!Config.isEwayForNewVMSDisabled(event.getRoadName())) {
							// Full Graphic
							final ITTPSignInfo ttp = new TTPSignDetail(id);
							ttp.setZoneType(GUIDE_ZONE);
							ttp.setZoneTypeCode(3);
							ttp.setIndex(++indexOfTTP);
							ttp.setKmMark(kmMark);
							ttp.setWithinQ(0);
							ttp.setEventNo(eventNo);
							this.affectedTTD.addElement(ttp);
						}
					} else {
						if (!Config.isEwayForNewVMSDisabled(event.getRoadName())) {
							// Full Graphic
							final ITTPSignInfo ttp = new TTPSignDetail(id);
							ttp.setZoneType("JAM_ZONE");
							ttp.setZoneTypeCode(2);
							ttp.setIndex(++indexOfTTP);
							ttp.setKmMark(kmMark);
							ttp.setWithinQ(1);
							ttp.setEventNo(eventNo);
							this.affectedTTD.addElement(ttp);
						}
					}
					continue;
				}

				if (EquipmentType.TSD.equalsIgnoreCase(type) && (deltaLength <= definedAffectedTSDRange)
						&& (event.getLocCode() == LocationCode.EWAY_MAIN_CARRIAGEWAY)) {
					if (!TEMPpty.disabledExistingVMS) {
						final ITSPSignInfo tsd = new TSDSignDetail(id);
						tsd.setEventNo(eventNo);
						this.affectedTSD.addElement(tsd);
					}

				} else if (EquipmentType.TSP.equalsIgnoreCase(type) && (deltaLength <= definedAffectedTSDRange)
						&& (event.getLocCode() == LocationCode.EWAY_MAIN_CARRIAGEWAY)) {

					if (!Config.isEwayForNewVMSDisabled(event.getRoadName())) {
						// Full Graphic
						final ITSPSignInfo tsp = new TSPSignDetail(id);
						tsp.setEventNo(eventNo);
						this.affectedTSD.addElement(tsp);
					}
				}

				continue;
			}

			if (EquipmentType.TID.equalsIgnoreCase(type) || EquipmentType.TMD.equalsIgnoreCase(type)) {
				if (deltaLength <= alertZoneLength) {
					if (!TEMPpty.disabledExistingVMS) {
						final ITIPSignInfo tid = new TIDSignDetail(id);
						tid.setZoneType(ALERT_ZONE);
						tid.setZoneTypeCode(1);
						if (deltaLength <= qLength) {
							tid.setWithinQ(1);
						} else {
							tid.setWithinQ(0);
						}
						tid.setIndex(++indexOfTID);
						tid.setKmMark(kmMark);
						tid.setEventNo(eventNo);
						this.affectedTID.addElement(tid);
					}
				} else {
					if (!TEMPpty.disabledExistingVMS) {
						final ITIPSignInfo tid = new TIDSignDetail(id);
						tid.setZoneType(GUIDE_ZONE);
						tid.setZoneTypeCode(3);
						tid.setWithinQ(0);
						tid.setIndex(++indexOfTID);
						tid.setKmMark(kmMark);
						tid.setEventNo(eventNo);
						this.affectedTID.addElement(tid);
					}
				}
				continue;
			} else if (EquipmentType.TIP.equalsIgnoreCase(type)) {
				if (deltaLength <= alertZoneLength) {
					if (!Config.isEwayForNewVMSDisabled(event.getRoadName())) {
						// Full Graphic
						final ITIPSignInfo tip = new TIPSignDetail(id);
						tip.setZoneType(ALERT_ZONE);
						tip.setZoneTypeCode(1);
						if (deltaLength <= qLength) {
							tip.setWithinQ(1);
						} else {
							tip.setWithinQ(0);
						}
						tip.setIndex(++indexOfTIP);
						tip.setKmMark(kmMark);
						tip.setEventNo(eventNo);
						this.affectedTID.addElement(tip);
					}
				} else {
					if (!Config.isEwayForNewVMSDisabled(event.getRoadName())) {
						// Full Graphic
						final ITIPSignInfo tip = new TIPSignDetail(id);
						tip.setZoneType(GUIDE_ZONE);
						tip.setZoneTypeCode(3);
						tip.setWithinQ(0);
						tip.setIndex(++indexOfTIP);
						tip.setKmMark(kmMark);
						tip.setEventNo(eventNo);
						this.affectedTID.addElement(tip);
					}
				}
				continue;
			}

			// To activate TEP on CTE Tunnel
			if ((ExpresswayName.CTE.equalsIgnoreCase(event.getRoadName()) || ExpresswayName.TUN.equalsIgnoreCase(event
					.getRoadName())) && (EquipmentType.TEP.equalsIgnoreCase(type))) {
				LOG.debug("TEP is activated - no jam");

				if (!Config.isEwayForNewVMSDisabled(event.getRoadName())) {
					float entKmMark = config.getEntranceKmMark(event, id);
					LOG.debug("entKmMark=" + entKmMark);

					int newDeltaLength = (event.getLocCode() < LocationCode.TUN_ENTRANCE) ? (int) (Math
							.abs(((entKmMark > 0) ? entKmMark : kmMark) - dnPointKm) * scale) : deltaLength;

					// Full Graphic
					final ITEPSignInfo tep = new TEPSignDetail(id);
					if (newDeltaLength <= alertZoneLength) {
						tep.setZoneType("ALERT_ZONE");
						tep.setZoneTypeCode(1);
					} else {
						tep.setZoneType("GUIDE_ZONE");
						tep.setZoneTypeCode(3);
					}

					tep.setEventNo(eventNo);
					tep.setKmMark((event.getLocCode() < LocationCode.TUN_ENTRANCE && entKmMark > 0) ? entKmMark
							: kmMark);
					tep.setIndex(++indexOfTEP);
					this.affectedTED.addElement(tep);
				}

				continue;
			}

			if (!EquipmentType.TTD.equalsIgnoreCase(type) && !EquipmentType.TTP.equalsIgnoreCase(type)) {
				continue;
			}

			if (deltaLength <= qLength) {
				if (EquipmentType.TTD.equalsIgnoreCase(type)) {
					if (!TEMPpty.disabledExistingVMS) {
						final ITTPSignInfo ttd = new TTDSignDetail(id);
						ttd.setZoneType(ALERT_ZONE);
						ttd.setZoneTypeCode(1);
						ttd.setIndex(++indexOfTTD);
						ttd.setKmMark(kmMark);
						ttd.setWithinQ(1);
						ttd.setEventNo(eventNo);
						this.affectedTTD.addElement(ttd);
					}
				} else if (EquipmentType.TTP.equalsIgnoreCase(type)) {
					if (!Config.isEwayForNewVMSDisabled(event.getRoadName())) {
						// Full Graphic
						final ITTPSignInfo ttp = new TTPSignDetail(id);
						ttp.setZoneType(ALERT_ZONE);
						ttp.setZoneTypeCode(1);
						ttp.setIndex(++indexOfTTP);
						ttp.setKmMark(kmMark);
						ttp.setWithinQ(1);
						ttp.setEventNo(eventNo);
						this.affectedTTD.addElement(ttp);
					}
				}

				continue;
			}

			if ((deltaLength > qLength) && (deltaLength <= alertZoneLength)) {
				if (EquipmentType.TTD.equalsIgnoreCase(type)) {
					if (!TEMPpty.disabledExistingVMS) {
						final ITTPSignInfo ttd = new TTDSignDetail(id);
						ttd.setZoneType(ALERT_ZONE);
						ttd.setZoneTypeCode(1);
						ttd.setIndex(++indexOfTTD);
						ttd.setKmMark(kmMark);
						ttd.setWithinQ(0);
						ttd.setEventNo(eventNo);
						this.affectedTTD.addElement(ttd);
					}
				} else if (EquipmentType.TTP.equalsIgnoreCase(type)) {
					if (!Config.isEwayForNewVMSDisabled(event.getRoadName())) {
						// Full Graphic
						final ITTPSignInfo ttp = new TTPSignDetail(id);
						ttp.setZoneType(ALERT_ZONE);
						ttp.setZoneTypeCode(1);
						ttp.setIndex(++indexOfTTP);
						ttp.setKmMark(kmMark);
						ttp.setWithinQ(0);
						ttp.setEventNo(eventNo);
						this.affectedTTD.addElement(ttp);
					}
				}

			} else {
				if (EquipmentType.TTD.equalsIgnoreCase(type)) {
					if (!TEMPpty.disabledExistingVMS) {
						final ITTPSignInfo ttd = new TTDSignDetail(id);
						ttd.setZoneType("GUIDE_ZONE");
						ttd.setZoneTypeCode(3);
						ttd.setIndex(++indexOfTTD);
						ttd.setKmMark(kmMark);
						ttd.setWithinQ(0);
						ttd.setEventNo(eventNo);
						this.affectedTTD.addElement(ttd);
					}
				} else if (EquipmentType.TTP.equalsIgnoreCase(type)) {
					if (!Config.isEwayForNewVMSDisabled(event.getRoadName())) {
						// Full Graphic
						final ITTPSignInfo ttp = new TTPSignDetail(id);
						ttp.setZoneType("GUIDE_ZONE");
						ttp.setZoneTypeCode(3);
						ttp.setIndex(++indexOfTTP);
						ttp.setKmMark(kmMark);
						ttp.setWithinQ(0);
						ttp.setEventNo(eventNo);
						this.affectedTTD.addElement(ttp);
					}
				}
			}
		}
	}

	/**
	 * Add all the LUS in the Arraylist into the affectedLUS list and set them
	 * to RED ZONE
	 * 
	 * @param fecthedLUS
	 */
	private void addRedZoneLUStoAffectedList(ArrayList fecthedLUS) {
		for (int i = 0; i < fecthedLUS.size(); i++) {
			LUSSignDetail currLus = (LUSSignDetail) fecthedLUS.get(i);
			try {
				currLus.setPicCode(LUS_PICCODE_RED_ZONE);
			} catch (TEMException e) {
				LOG.trace("Error while setting SGT LUS piccode with value ="
						+ LUS_PICCODE_RED_ZONE);
			}
			affectedLUS.addElement(currLus);
		}
	}

	/**
	 * Add all the LUS in the Arraylist into the affectedLUS list and set them
	 * to AMBER ZONE
	 * 
	 * @param fecthedLUS
	 */
	private void addAmberZoneLUStoAffectedList(ArrayList fecthedLUS) {
		for (int i = 0; i < fecthedLUS.size(); i++) {
			LUSSignDetail currLus = (LUSSignDetail) fecthedLUS.get(i);
			try {
				currLus.setPicCode(LUS_PICCODE_AMBER_ZONE);
			} catch (TEMException e) {
				LOG.trace("Error while setting SGT LUS piccode with value ="
						+ LUS_PICCODE_AMBER_ZONE);
			}
			affectedLUS.addElement(currLus);
		}
	}

	private void setSGTAffectedVMS() {
		// Regardless of detail location, the AVMS and EVMS of SGT will be
		// triggered.
		FMSSign vid1 = new FMSSign("EVMS_02_00001", EquipmentType.EVMS);
		FMSSign vid2 = new FMSSign("AVMS_02_00001", EquipmentType.AVMS);
		affectedFMS.addElement(vid1);
		affectedFMS.addElement(vid2);
	}

	private ArrayList getSGTLUSbyLane(final String roadName,
			final int laneNumber, final int startIndex, final int numberOfLUS) {
		ArrayList result = new ArrayList();
		Hashtable allLUS = null;

		boolean isSGWLane1 = roadName.equalsIgnoreCase("sgttn_sgw")
				&& laneNumber == 1;
		boolean isSGWLane2 = roadName.equalsIgnoreCase("sgttn_sgw")
				&& laneNumber == 2;
		boolean isSGL = roadName.equalsIgnoreCase("sgttn_sgl");
		boolean isSGK = roadName.equalsIgnoreCase("sgttn_sgk");

		if (isSGWLane1) {
			allLUS = getSGWLane1LUSHashtable();
		}
		if (isSGWLane2) {
			allLUS = getSGWLane2LUSHashtable();
		}
		if (isSGL) {
			allLUS = getSGLLUSHashtable();
		}
		if (isSGK) {
			allLUS = getSGKLUSHashtable();
		}

		int i = 0;
		for (i = 0; i < numberOfLUS; i++) {
			LUSSignDetail currLUSSignDetail = (LUSSignDetail) allLUS.get(String
					.valueOf(i + startIndex));
			if (currLUSSignDetail != null) {
				result.add(currLUSSignDetail);
			}
		}

		return result;
	}

	/**
	 * A function to retrieve all LUS eqt on SGW lane 1
	 * 
	 * @return A hashtable which contains all the LUS on SGW lane 1.
	 */
	private Hashtable getSGWLane1LUSHashtable() {
		Hashtable allLane1LUS = new Hashtable();

		// add all LUS to the Hashtable and retrieve later...
		// use String instead of int directly because hashtable
		// take Object as key.
		LUSSignDetail lus1 = new LUSSignDetail("LUS_02_00021",
				EquipmentType.LUS);
		LUSSignDetail lus2 = new LUSSignDetail("LUS_02_00031",
				EquipmentType.LUS);
		LUSSignDetail lus3 = new LUSSignDetail("LUS_02_00041",
				EquipmentType.LUS);
		LUSSignDetail lus4 = new LUSSignDetail("LUS_02_00051",
				EquipmentType.LUS);
		LUSSignDetail lus5 = new LUSSignDetail("LUS_02_00061",
				EquipmentType.LUS);
		LUSSignDetail lus6 = new LUSSignDetail("LUS_02_00071",
				EquipmentType.LUS);
		LUSSignDetail lus7 = new LUSSignDetail("LUS_02_00081",
				EquipmentType.LUS);
		LUSSignDetail lus8 = new LUSSignDetail("LUS_02_00091",
				EquipmentType.LUS);
		LUSSignDetail lus9 = new LUSSignDetail("LUS_02_00101",
				EquipmentType.LUS);
		LUSSignDetail lus10 = new LUSSignDetail("LUS_02_00111",
				EquipmentType.LUS);
		LUSSignDetail lus11 = new LUSSignDetail("LUS_02_00121",
				EquipmentType.LUS);
		LUSSignDetail lus12 = new LUSSignDetail("LUS_02_00131",
				EquipmentType.LUS);

		lus1.setSysID("ST");
		lus2.setSysID("ST");
		lus3.setSysID("ST");
		lus4.setSysID("ST");
		lus5.setSysID("ST");
		lus6.setSysID("ST");
		lus7.setSysID("ST");
		lus8.setSysID("ST");
		lus9.setSysID("ST");
		lus10.setSysID("ST");
		lus11.setSysID("ST");
		lus12.setSysID("ST");

		allLane1LUS.put(String.valueOf(0), lus1);
		allLane1LUS.put(String.valueOf(1), lus2);
		allLane1LUS.put(String.valueOf(2), lus3);
		allLane1LUS.put(String.valueOf(3), lus4);
		allLane1LUS.put(String.valueOf(4), lus5);
		allLane1LUS.put(String.valueOf(5), lus6);
		allLane1LUS.put(String.valueOf(6), lus7);
		allLane1LUS.put(String.valueOf(7), lus8);
		allLane1LUS.put(String.valueOf(8), lus9);
		allLane1LUS.put(String.valueOf(9), lus10);
		allLane1LUS.put(String.valueOf(10), lus11);
		allLane1LUS.put(String.valueOf(11), lus12);
		return allLane1LUS;
	}

	/**
	 * A function to retrieve all LUS eqt on SGW lane 2
	 * 
	 * @return A hashtable which contains all the LUS on SGW lane 2.
	 */
	private Hashtable getSGWLane2LUSHashtable() {
		Hashtable allLane2LUS = new Hashtable();

		// add all LUS to the Hashtable and retrieve later...
		// use String instead of int directly because hashtable
		// take Object as key.
		LUSSignDetail lus1 = new LUSSignDetail("LUS_02_00022",
				EquipmentType.LUS);
		LUSSignDetail lus2 = new LUSSignDetail("LUS_02_00032",
				EquipmentType.LUS);
		LUSSignDetail lus3 = new LUSSignDetail("LUS_02_00042",
				EquipmentType.LUS);
		LUSSignDetail lus4 = new LUSSignDetail("LUS_02_00052",
				EquipmentType.LUS);
		LUSSignDetail lus5 = new LUSSignDetail("LUS_02_00062",
				EquipmentType.LUS);
		LUSSignDetail lus6 = new LUSSignDetail("LUS_02_00072",
				EquipmentType.LUS);
		LUSSignDetail lus7 = new LUSSignDetail("LUS_02_00082",
				EquipmentType.LUS);
		LUSSignDetail lus8 = new LUSSignDetail("LUS_02_00092",
				EquipmentType.LUS);
		LUSSignDetail lus9 = new LUSSignDetail("LUS_02_00102",
				EquipmentType.LUS);
		LUSSignDetail lus10 = new LUSSignDetail("LUS_02_00112",
				EquipmentType.LUS);
		LUSSignDetail lus11 = new LUSSignDetail("LUS_02_00122",
				EquipmentType.LUS);
		LUSSignDetail lus12 = new LUSSignDetail("LUS_02_00132",
				EquipmentType.LUS);

		lus1.setSysID("ST");
		lus2.setSysID("ST");
		lus3.setSysID("ST");
		lus4.setSysID("ST");
		lus5.setSysID("ST");
		lus6.setSysID("ST");
		lus7.setSysID("ST");
		lus8.setSysID("ST");
		lus9.setSysID("ST");
		lus10.setSysID("ST");
		lus11.setSysID("ST");
		lus12.setSysID("ST");

		allLane2LUS.put(String.valueOf(0), lus1);
		allLane2LUS.put(String.valueOf(1), lus2);
		allLane2LUS.put(String.valueOf(2), lus3);
		allLane2LUS.put(String.valueOf(3), lus4);
		allLane2LUS.put(String.valueOf(4), lus5);
		allLane2LUS.put(String.valueOf(5), lus6);
		allLane2LUS.put(String.valueOf(6), lus7);
		allLane2LUS.put(String.valueOf(7), lus8);
		allLane2LUS.put(String.valueOf(8), lus9);
		allLane2LUS.put(String.valueOf(9), lus10);
		allLane2LUS.put(String.valueOf(10), lus11);
		allLane2LUS.put(String.valueOf(11), lus12);
		return allLane2LUS;
	}

	/**
	 * A function to retrieve all LUS eqt on SGL
	 * 
	 * @return A hashtable which contains all the LUS on SGL.
	 */
	private Hashtable getSGLLUSHashtable() {
		Hashtable allSGLLUS = new Hashtable();

		// add all LUS to the Hashtable and retrieve later...
		// use String instead of int directly because hashtable
		// take Object as key.
		LUSSignDetail lus1 = new LUSSignDetail("LUS_02_00142",
				EquipmentType.LUS);
		LUSSignDetail lus2 = new LUSSignDetail("LUS_02_00152",
				EquipmentType.LUS);
		LUSSignDetail lus3 = new LUSSignDetail("LUS_02_00162",
				EquipmentType.LUS);
		LUSSignDetail lus4 = new LUSSignDetail("LUS_02_00172",
				EquipmentType.LUS);
		LUSSignDetail lus5 = new LUSSignDetail("LUS_02_00182",
				EquipmentType.LUS);
		LUSSignDetail lus6 = new LUSSignDetail("LUS_02_00192",
				EquipmentType.LUS);
		LUSSignDetail lus7 = new LUSSignDetail("LUS_02_00202",
				EquipmentType.LUS);
		LUSSignDetail lus8 = new LUSSignDetail("LUS_02_00212",
				EquipmentType.LUS);
		LUSSignDetail lus9 = new LUSSignDetail("LUS_02_00222",
				EquipmentType.LUS);
		LUSSignDetail lus10 = new LUSSignDetail("LUS_02_00232",
				EquipmentType.LUS);
		LUSSignDetail lus11 = new LUSSignDetail("LUS_02_00242",
				EquipmentType.LUS);
		LUSSignDetail lus12 = new LUSSignDetail("LUS_02_00252",
				EquipmentType.LUS);

		lus1.setSysID("ST");
		lus2.setSysID("ST");
		lus3.setSysID("ST");
		lus4.setSysID("ST");
		lus5.setSysID("ST");
		lus6.setSysID("ST");
		lus7.setSysID("ST");
		lus8.setSysID("ST");
		lus9.setSysID("ST");
		lus10.setSysID("ST");
		lus11.setSysID("ST");
		lus12.setSysID("ST");

		allSGLLUS.put(String.valueOf(0), lus1);
		allSGLLUS.put(String.valueOf(1), lus2);
		allSGLLUS.put(String.valueOf(2), lus3);
		allSGLLUS.put(String.valueOf(3), lus4);
		allSGLLUS.put(String.valueOf(4), lus5);
		allSGLLUS.put(String.valueOf(5), lus6);
		allSGLLUS.put(String.valueOf(6), lus7);
		allSGLLUS.put(String.valueOf(7), lus8);
		allSGLLUS.put(String.valueOf(8), lus9);
		allSGLLUS.put(String.valueOf(9), lus10);
		allSGLLUS.put(String.valueOf(10), lus11);
		allSGLLUS.put(String.valueOf(11), lus12);
		return allSGLLUS;
	}

	/**
	 * A function to retrieve all LUS eqt on SGK
	 * 
	 * @return A hashtable which contains all the LUS on SGK.
	 */
	private Hashtable getSGKLUSHashtable() {
		Hashtable allSGKLUS = new Hashtable();

		// add all LUS to the Hashtable and retrieve later...
		// use String instead of int directly because hashtable
		// take Object as key.
		LUSSignDetail lus1 = new LUSSignDetail("LUS_02_00261",
				EquipmentType.LUS);
		LUSSignDetail lus2 = new LUSSignDetail("LUS_02_00271",
				EquipmentType.LUS);
		LUSSignDetail lus3 = new LUSSignDetail("LUS_02_00281",
				EquipmentType.LUS);

		lus1.setSysID("ST");
		lus2.setSysID("ST");
		lus3.setSysID("ST");

		allSGKLUS.put(String.valueOf(0), lus1);
		allSGKLUS.put(String.valueOf(1), lus2);
		allSGKLUS.put(String.valueOf(2), lus3);
		return allSGKLUS;
	}

	/**
	 * {@inheritDoc setAdjEwayVMDInfo(final Vector allAffectedVMS, final Eway
	 * adjEway, final int multiEventType, final int isAdjTIDDisplayAftExitD,
	 * final String entranceObjId, final int accidentToEntKmMarkLength, final
	 * int alertZoneLength, final int qLength) }
	 */
	public final void setAdjEwayVMDInfo(final Vector allAffectedVMS, final Eway adjEway, final int multiEventType,
			final int isAdjTIDDisplayAftExitD) {
		setAdjEwayVMDInfo(allAffectedVMS, adjEway, multiEventType, isAdjTIDDisplayAftExitD, null, 0, 0, 0);
	}

	/**
	 * Set adjacent VMS equipments
	 * 
	 * @param allAffectedVMS
	 *            - the affected VMS
	 * @param adjEway
	 *            - adjacent EWAY object
	 * @param multiEventType
	 *            - multi event type
	 * @param isAdjTIDDisplayAftExitD
	 *            - whether to display adjacent TID
	 * @param entranceObjId
	 *            - originating entrance object ID (the object id as entrance from adjacent expressway) - (optional)
	 * @param accidentToEntKmMarkLength
	 *            - the total length in KM from accident kmMark to the entrance (optional)
	 * @param alertZoneLength
	 * @param qLength
	 *            - the queue length
	 */
	public final void setAdjEwayVMDInfo(final Vector allAffectedVMS, final Eway adjEway, final int multiEventType,
			final int isAdjTIDDisplayAftExitD, final String entranceObjId, final int accidentToEntKmMarkLength,
			final int alertZoneLength, final float qLength) {
		LOG.debug("Entering setAdjEwayVMDInfo.");
		LOG.debug("accidentToEntKmMarkLength=" + accidentToEntKmMarkLength);

		float startPoint = adjEway.getStartPoint();

		for (int i = 0; i < allAffectedVMS.size(); i++) {
			final String objId = ((EwayObject) allAffectedVMS.elementAt(i)).getObjID();
			final String type = ((EwayObject) allAffectedVMS.elementAt(i)).getObjType();
			final float kmMark = ((EwayObject) allAffectedVMS.elementAt(i)).getRefPoint();

			int indexOfTTD = 0;
			int indexOfTTP = 0;
			int indexOfTED = 0;
			int indexOfTEP = 0;

			// CTE Tunnel the start kmMark > 0.0
			if (i == 0 && "EXI".equalsIgnoreCase(type) && kmMark > 0.0) {
				startPoint = kmMark;
			}

			final int scale = 10000;
			final float exitToVMSKmMarkLength = (float) Math.abs(startPoint - kmMark) * scale;

			// Parameter is only for EMAS Adjoining TIP/Adjoining TEP. Equipment should use entrance as the reference Km mark.
			////final float vmsKmMarkLength = accidentToEntKmMarkLength + exitToVMSKmMarkLength;
			final float vmsKmMarkLength = accidentToEntKmMarkLength;

			LOG.debug("setAdjEwayVMDInfo::objId[" + objId + "] exitToVMSKmMarkLength[" + exitToVMSKmMarkLength
					+ "] vmsKmMarkLength[" + vmsKmMarkLength + "] kmMark[" + kmMark + "] startPoint[" + startPoint
					+ "] alertZoneLength[" + alertZoneLength + "]");

			if (EquipmentType.TID.equalsIgnoreCase(type) || EquipmentType.TMD.equalsIgnoreCase(type)) {
				if (!TEMPpty.disabledExistingVMS) {
					final ITIPSignInfo tid = new TIDSignDetail(objId);
					tid.setZoneType("ADJ_GUIDE_ZONE");
					tid.setZoneTypeCode(4);
					tid.setAdjTIDType(isAdjTIDDisplayAftExitD);
					tid.setEvtCloseToJointPointFlag(this.evtCloseToJointPt);
					tid.setIndex(++indexOfTTD);
					tid.setKmMark(kmMark);
					tid.setEventNo(multiEventType);
					this.affectedTID.addElement(tid);
				}
			} else if (EquipmentType.TIP.equalsIgnoreCase(type)) {
				if (!Config.isEwayForNewVMSDisabled(adjEway.getName())) {
					// Full Graphic
					final ITIPSignInfo tip = new TIPSignDetail(objId);
					tip.setZoneType("ADJ_GUIDE_ZONE");
					tip.setZoneTypeCode(4);

					if (vmsKmMarkLength > 0) {
						if (vmsKmMarkLength <= alertZoneLength) {
							tip.setZoneType("ALERT_ZONE");
							tip.setZoneTypeCode(1);
						} else if (vmsKmMarkLength > qLength) {
							tip.setZoneType("GUIDE_ZONE");
							tip.setZoneTypeCode(3);
						} else if (qLength > alertZoneLength) {
							if (vmsKmMarkLength <= qLength) {
								tip.setZoneType("JAM_ZONE");
								tip.setZoneTypeCode(2);
							}
						}
					}

					tip.setWithinQ(0);
					if (qLength > alertZoneLength) {
						tip.setWithinQ(1);
					}

					tip.setAdjTIDType(isAdjTIDDisplayAftExitD);
					tip.setEvtCloseToJointPointFlag(this.evtCloseToJointPt);
					tip.setIndex(++indexOfTTP);
					tip.setKmMark(kmMark);
					tip.setEventNo(multiEventType);
					tip.setEntranceObjId(entranceObjId);
					this.affectedTID.addElement(tip);
				}
			}

			LOG.debug("setAdjEwayVMDInfo::objId[" + objId + "] exitToVMSKmMarkLength=" + exitToVMSKmMarkLength
					+ ",vmsKmMarkLength= " + vmsKmMarkLength + " kmMark=" + kmMark + " startPoint=" + startPoint);
			if (EquipmentType.TED.equalsIgnoreCase(type)) {
				if (!TEMPpty.disabledExistingVMS) {
					final ITEPSignInfo ted = new TEDSignDetail(objId);
					ted.setZoneType("ADJ_GUIDE_ZONE");
					ted.setZoneTypeCode(4);
					ted.setEventNo(multiEventType);
					ted.setKmMark(kmMark);
					ted.setIndex(++indexOfTED);
					this.affectedTED.addElement(ted);
				}
			}
			// Added for EMAS Enhancement
			else if (EquipmentType.TEP.equalsIgnoreCase(type)) {
				if (!Config.isEwayForNewVMSDisabled(adjEway.getName())) {
					// Full Graphic
					final ITEPSignInfo tep = new TEPSignDetail(objId);
					tep.setZoneType("ADJ_GUIDE_ZONE");
					tep.setZoneTypeCode(4);

					if (vmsKmMarkLength > 0) {
						if (vmsKmMarkLength <= alertZoneLength) {
							tep.setZoneType("ALERT_ZONE");
							tep.setZoneTypeCode(1);
						} else if (vmsKmMarkLength > qLength) {
							tep.setZoneType("GUIDE_ZONE");
							tep.setZoneTypeCode(3);
						} else if (qLength > alertZoneLength) {
							if (vmsKmMarkLength <= qLength) {
								tep.setZoneType("JAM_ZONE");
								tep.setZoneTypeCode(2);
							}
						}
					}

					tep.setEventNo(multiEventType);
					tep.setKmMark(kmMark);
					tep.setIndex(++indexOfTEP);
					tep.setEntranceObjId(entranceObjId);
					this.affectedTED.addElement(tep);
				}
			}
		}
		LOG.debug("Ending setAdjEwayVMDInfo");
	}

	public final Vector getCurSitePlanStatus(final int site_id) {
		Vector v = new Vector();
		if (this.dataSource == null) {
			this.dataSource = (new DbSource()).getDbSource();
		}

		try {
			if (!this.dataSource.isConnected()) {
				this.dataSource.connect();
			}

			v = CurrentSitePlanStatus.loadObjects(this.dataSource, new CurrentSitePlanStatusSelection(), true, site_id);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				if (this.dataSource.isConnected()) {
					this.dataSource.disconnect();
				}
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
		return v;
	}

	public final Vector getTunnelAffectedEqt(final TEMEventDetail event, final float length) {
		Vector v = new Vector();
		final Vector output = new Vector();

		if (this.dataSource == null) {
			this.dataSource = (new DbSource()).getDbSource();
		}

		final Config config = new Config();
		try {
			if (!this.dataSource.isConnected()) {
				this.dataSource.connect();
			}

			if (config.isInTunnelRange(event) == 1) {
				v = EwayObject.getAllUpstreamObj(this.dataSource, new EwayObjectSelection(), true,
						event.getRealDnPointKm(), event.getDir(), event.getRoadName(), event.getLaneBlockage(),
						"LUS&TED", false);
			}
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				if (this.dataSource.isConnected()) {
					this.dataSource.disconnect();
				}
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}

		final int dir = event.getDir();
		float ref_1stLUS = -99F;
		int i = 0;

		do {
			if (i >= v.size()) {
				break;
			}

			final float KmMark = ((EwayObject) v.elementAt(i)).getRefPoint();
			final String objType = ((EwayObject) v.elementAt(i)).getObjType();

			if (objType.equals(EquipmentType.LUS) || objType.equals(EquipmentType.LUS)) {
				ref_1stLUS = KmMark;
			}

			if (ref_1stLUS > 0.0F) {
				break;
			}
			i++;
		} while (true);

		if (v.size() > 0) {
			for (i = 0; i < v.size(); i++) {
				final float ref_point = ((EwayObject) v.elementAt(i)).getRefPoint();
				if (dir == 1) {
					if (ref_point >= ref_1stLUS - length) {
						output.addElement(v.elementAt(i));
					}
					continue;
				}
				if (ref_point <= ref_1stLUS + length) {
					output.addElement(v.elementAt(i));
				}
			}

			float TEDKmMark = -99F;
			if (!((EwayObject) output.lastElement()).getObjType().equals(EquipmentType.TED)) {
				for (int j = output.size(); j < v.size(); j++) {
					final String objType = ((EwayObject) v.elementAt(j)).getObjType();
					final float kmMark = ((EwayObject) v.elementAt(j)).getRefPoint();

					if (!objType.equals(EquipmentType.TED)) {
						continue;
					}

					if ((TEDKmMark > 0.0F) && (Math.abs(kmMark - TEDKmMark) > 0.5F)) {
						break;
					}
					output.addElement(v.elementAt(j));
					TEDKmMark = kmMark;
				}
			}
		}
		return output;
	}

	public final Vector getRouteList(final int startNodeID, final int endNodeID) {
		Vector v = new Vector();

		if (this.dataSource == null) {
			this.dataSource = (new DbSource()).getDbSource();
		}

		try {
			if (!this.dataSource.isConnected()) {
				this.dataSource.connect();
			}
			v = ArtLayout.loadObjects(this.dataSource, new ArtLayoutSelection(), true, startNodeID, endNodeID);
		} catch (final Exception e) {
			LOG.debug("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				if (this.dataSource.isConnected()) {
					this.dataSource.disconnect();
				}
			} catch (final Exception e) {
				LOG.debug("Exception caught: " + e.getMessage(), e);
			}
		}
		return v;
	}

	public final ArtLayout getArtLayoutObject(final int startNodeID, final int endNodeID) {
		if (this.dataSource == null) {
			this.dataSource = (new DbSource()).getDbSource();
		}

		Vector v = new Vector();

		try {
			if (!this.dataSource.isConnected()) {
				this.dataSource.connect();
			}

			v = ArtLayout.loadObjects(this.dataSource, new ArtLayoutSelection(), true, startNodeID, endNodeID);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				if (this.dataSource.isConnected()) {
					this.dataSource.disconnect();
				}
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
		if (v.size() > 0) {
			return (ArtLayout) v.firstElement();
		} else {
			return null;
		}
	}

	public final Vector getArtLayoutObjectList(final int startNodeID, final int endNodeID) {
		if (this.dataSource == null) {
			this.dataSource = (new DbSource()).getDbSource();
		}

		Vector v = new Vector();

		try {
			if (!this.dataSource.isConnected()) {
				this.dataSource.connect();
			}
			v = ArtLayout.loadObjects(this.dataSource, new ArtLayoutSelection(), true, startNodeID, endNodeID);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				if (this.dataSource.isConnected()) {
					this.dataSource.disconnect();
				}
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
		return v;
	}

	public final int[] getRouteSegmentList(final String routeList) {
		final StringTokenizer s = new StringTokenizer(routeList, ",");
		int i = 0;
		final int arrayLength = s.countTokens();
		final int[] routeIDList = new int[arrayLength];
		while (s.hasMoreTokens()) {
			final int routeID = Integer.parseInt(s.nextToken());
			routeIDList[i] = routeID;
			i++;
		}
		return routeIDList;
	}

	public final boolean isInMIS(final int incidentID) {
		boolean out = false;
		int i = 0;
		do {
			if (i >= Config.MUL_EVENT_SET.length) {
				break;
			}
			if ((incidentID >= Config.MUL_EVENT_SET[i][0]) && (incidentID <= Config.MUL_EVENT_SET[i][1])) {
				out = true;
				break;
			}
			i++;
		} while (true);
		return out;
	}

	public final int[] getRouteArray(final int startNodeID, final int endNodeID) {
		final int[] routeArray = new int[50];
		return routeArray;
	}

	public final void setAffectedSiteList(final int startNodeID, final int endNodeID, final int linkStatus) {

		int[] routeArray = new int[50];
		Vector v = new Vector();
		final Hashtable DSTable = new Hashtable();
		v = getRouteList(startNodeID, endNodeID);
		if ((linkStatus == 0) || (linkStatus == -1)) {
			for (int i = 0; i < v.size(); i++) {
				final int incidentID = ((ArtLayout) v.elementAt(i)).getIncidentLocID();
				if ((incidentID > 79) || (incidentID < 29)) {
					routeArray = getRouteSegmentList(((ArtLayout) v.elementAt(i)).getRouteList());
				}
			}
		}
		setAffectedSiteList(routeArray, DSTable);
	}

	private void setAffectedSiteList(final int[] routeArray, final Hashtable dsTable) {
		Vector tmpSiteList = new Vector();

		try {
			for (int i = 0; i < routeArray.length; i++) {
				try {
					tmpSiteList = Route.loadRouteFromDatabase(routeArray[i]).getSiteList();
				} catch (final Exception e) {
					LOG.error("Exception caught on setAffectedSiteList(): " + e.getMessage(), e);
				}

				for (int j = 0; j < tmpSiteList.size(); j++) {
					Site s = new Site();
					s = (Site) tmpSiteList.elementAt(j);
					final Site site = new Site(s.getSeqID(), s.getRegionName(), s.getSSID(), s.getSiteID(),
							s.getCIflag(), s.getSAID(), s.getPhaseID());
					final SiteInfo siteInfo = new SiteInfo(site, i);

					if (TEMPpty.glideSimuOn) {
						final int DSValue = getSimulatedDS();
						siteInfo.setDS(DSValue);
					} else {
						int DSValue = -99;
						if ((s.getCIflag() == 1) || (s.getSAID() > 0)) {
							DSValue = TEMEngine.getDSOfGlideSMDFromTable(s.getRegionName(), s.getSAID());
							siteInfo.setDS(DSValue);
						}
					}
					this.affectedSiteInfoList.add(siteInfo);
				}
			}

			checkSiteList();

			if (!TEMPpty.glideSimuOn) {
				for (int k = 0; k < this.affectedSiteInfoList.size(); k++) {
					final int ciFlag = ((SiteInfo) this.affectedSiteInfoList.elementAt(k)).getCIflag();
					final String regionID = ((SiteInfo) this.affectedSiteInfoList.elementAt(k)).getRegionName();
					final int ssID = ((SiteInfo) this.affectedSiteInfoList.elementAt(k)).getSSID();
					final int DSValue = ((SiteInfo) this.affectedSiteInfoList.elementAt(k)).getDS();

					if ((ciFlag == 0) || (DSValue < 0)) {
						if (dsTable.get(String.valueOf(new StringBuffer(regionID).append("|").append(ssID))) != null) {
							final int DSValueOfCI = ((Integer) dsTable.get(String.valueOf(new StringBuffer(regionID)
									.append("|").append(ssID)))).intValue();
							((SiteInfo) this.affectedSiteInfoList.elementAt(k)).setDS(DSValueOfCI);
						} else {
							((SiteInfo) this.affectedSiteInfoList.elementAt(k)).setDS(0);
						}
					}
				}
			}
		} catch (final Exception e) {
			LOG.debug("Exception caught: " + e.toString(), e);
		}
	}

	public final void setAffectedSiteList(final int[] routeArray) {
		final Hashtable DSTable = new Hashtable();

		setAffectedSiteList(routeArray, DSTable);
	}

	public final void setAffectedSiteList(final int routeID) {
		final Hashtable DSTable = new Hashtable();
		final Vector tempSiteList = Route.loadRouteFromDatabase(routeID).getSiteList();

		for (int j = 0; j < tempSiteList.size(); j++) {
			Site s = new Site();
			s = (Site) tempSiteList.elementAt(j);

			final Site site = new Site(s.getSeqID(), s.getRegionName(), s.getSSID(), s.getSiteID(), s.getCIflag(),
					s.getSAID(), s.getPhaseID());
			final SiteInfo siteInfo = new SiteInfo(site, routeID);

			if (TEMPpty.glideSimuOn) {
				final int DSValue = getSimulatedDS();
				siteInfo.setDS(DSValue);
			} else {
				int DSValue = -99;
				if ((s.getCIflag() == 1) || (s.getSAID() > 0)) {
					DSValue = TEMEngine.getDSOfGlideSMDFromTable(s.getRegionName(), s.getSAID());
					DSTable.put(String.valueOf(new StringBuffer(s.getRegionName()).append("|").append(s.getSSID())),
							new Integer(DSValue));
					siteInfo.setDS(DSValue);
				}
			}
			this.affectedSiteInfoList.add(siteInfo);
		}

		checkSiteList();
		if (!TEMPpty.glideSimuOn) {
			for (int k = 0; k < this.affectedSiteInfoList.size(); k++) {
				final int ciFlag = ((SiteInfo) this.affectedSiteInfoList.elementAt(k)).getCIflag();
				final String regionID = ((SiteInfo) this.affectedSiteInfoList.elementAt(k)).getRegionName();
				final int ssID = ((SiteInfo) this.affectedSiteInfoList.elementAt(k)).getSSID();
				final int DSValue = ((SiteInfo) this.affectedSiteInfoList.elementAt(k)).getDS();

				if ((ciFlag != 0) && (DSValue >= 0)) {
					continue;
				}

				if (DSTable.get(String.valueOf(new StringBuffer(regionID).append("|").append(ssID))) != null) {
					final int DSValueOfCI = ((Integer) DSTable.get(String.valueOf(new StringBuffer(regionID)
							.append("|").append(ssID)))).intValue();
					((SiteInfo) this.affectedSiteInfoList.elementAt(k)).setDS(DSValueOfCI);
				} else {
					((SiteInfo) this.affectedSiteInfoList.elementAt(k)).setDS(0);
				}
			}

		}
	}

	public final void setAffectedSiteList(final TEMEventDetail event) {
		int[] routeArray = new int[50];
		final int startNodeID = event.getUpNodeID();
		final int endNodeID = event.getDnNodeID();

		if ((startNodeID > 0) && (endNodeID > 0)) {
			if (getArtLayoutObject(startNodeID, endNodeID) != null) {
				final ArtLayout obj = getArtLayoutObject(startNodeID, endNodeID);
				if (!isInMIS(obj.getIncidentLocID())) {
					routeArray = getRouteSegmentList(obj.getRouteList());
					setAffectedSiteList(routeArray);
				}
			}
		} else {
			try {
				if (this.dataSource == null) {
					this.dataSource = (new DbSource()).getDbSource();
				}

				if (!this.dataSource.isConnected()) {
					this.dataSource.connect();
				}
				// STAN: changed the test on locType from locType != 2 to
				// locType = 0 or 1
				if ((event.getLocType() == LocationType.EXPRESSWAY || event.getLocType() == LocationType.TUNNEL)
						&& (event.getLocCode() == 2)) {
					// String routeID = new String();
					// final Vector arVector =
					// getRouteID(this.problemEwayEntrance.getRouteID());
					// for (int i = 0; i < arVector.size(); i++) {
					// routeID = (String) arVector.elementAt(i);
					// setAffectedSiteList(Integer.parseInt(routeID));
					// }

					// STAN: changed the test on locType from locType != 2 to
					// locType = 0 or 1
				}

				else if ((event.getLocType() == LocationType.EXPRESSWAY || event.getLocType() == LocationType.TUNNEL)
						&& ((event.getLocCode() == 0) || (event.getLocCode() == 1))
						&& ((event.isTotalClosure() && (event.getLocCode() == 0)) || (event.getQLength() > TEMPpty.massJamLength))) {
					if (event.getLocCode() == 1) {
						this.firstExitList_.removeElementAt(0);
					}

					for (int i = 0; i < this.firstExitList_.size(); i++) {
						String routeID = new String();
						final Vector arVector = getRouteID(((EwayObject) this.firstExitList_.elementAt(i)).getRouteID());
						for (int k = 0; k < arVector.size(); k++) {
							routeID = (String) arVector.elementAt(k);
							setAffectedSiteList(Integer.parseInt(routeID));
						}
					}
				}
			} catch (final Exception e) {
				LOG.debug("Exception caught: " + e.getMessage(), e);
			} finally {
				try {
					if (this.dataSource.isConnected()) {
						this.dataSource.disconnect();
					}

				} catch (final Exception e) {
					LOG.error("Exception caught: " + e.getMessage(), e);
				}
			}
		}
	}

	public final Vector getRouteID(final String routeID) {
		final Vector output = new Vector();
		if (routeID != null) {
			final StringTokenizer st = new StringTokenizer(routeID, ",");
			while (st.hasMoreTokens()) {
				output.add(st.nextElement());
			}
		}
		return output;
	}

	public final void setAffectedSiteList(final TEMEventDetail e1, final TEMEventDetail e2) {
		int[] routeArray = new int[50];
		final int startNodeID1 = e1.getUpNodeID();
		final int endNodeID1 = e1.getDnNodeID();
		final int startNodeID2 = e2.getUpNodeID();
		final int endNodeID2 = e2.getDnNodeID();
		final Vector v1 = getArtLayoutObjectList(startNodeID1, endNodeID1);
		final Vector v2 = getArtLayoutObjectList(startNodeID2, endNodeID2);
		label0: for (int mm = 0; mm < v1.size(); mm++) {
			int nn = 0;
			do {
				if (nn >= v2.size()) {
					continue label0;
				}
				final ArtLayout o1 = (ArtLayout) v1.elementAt(mm);
				final ArtLayout o2 = (ArtLayout) v2.elementAt(nn);
				if (o1.getRouteList().equals(o2.getRouteList())) {
					if (!isInMIS(o1.getIncidentLocID()) && !isInMIS(o2.getIncidentLocID())) {
						routeArray = getRouteSegmentList(o1.getRouteList());
						setAffectedSiteList(routeArray);
						continue label0;
					}
					if (isInMIS(o1.getIncidentLocID()) && isInMIS(o2.getIncidentLocID())
							&& (o1.getIncidentLocID() == o2.getIncidentLocID())
							&& !o1.getRoadName().equals(o2.getRoadName())) {
						routeArray = getRouteSegmentList(o1.getRouteList());
						setAffectedSiteList(routeArray);
					}
					continue label0;
				}
				nn++;
			} while (true);
		}
	}

	public final void checkSiteList() {
		final int[] siteIDArray = new int[this.affectedSiteInfoList.size()];

		label0: for (int i = 0; i < this.affectedSiteInfoList.size(); i++) {
			final int id = ((Site) this.affectedSiteInfoList.elementAt(i)).getSiteID();
			siteIDArray[i] = id;
			((SiteInfo) this.affectedSiteInfoList.elementAt(i)).setIsRepeated(0);
			int k = 0;
			do {
				if (k >= i) {
					continue label0;
				}
				if (id == siteIDArray[k]) {
					((SiteInfo) this.affectedSiteInfoList.elementAt(i)).setIsRepeated(1);
					continue label0;
				}
				k++;
			} while (true);
		}
	}

	public final Vector getCurrSplitPlan() {
		Vector temp = new Vector();
		if (this.dataSource == null) {
			this.dataSource = (new DbSource()).getDbSource();
		}
		try {
			if (!this.dataSource.isConnected()) {
				this.dataSource.connect();
			}

			temp = CurrentSitePlanStatus.loadObjects(this.dataSource, new CurrentSitePlanStatusSelection(), true);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				if (this.dataSource.isConnected()) {
					this.dataSource.disconnect();
				}
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
		return temp;
	}

	public final void setSiteDetailedInfo() {
		this.dataSource = (new DbSource()).getDbSource();
		Hashtable curSitePlanStatusTable = null;
		try {
			curSitePlanStatusTable = CurrentSitePlanStatus.loadObjectTable(dataSource,
					new CurrentSitePlanStatusSelection(), true);
			LOG.debug("Current Site Plan Status Table size=" + curSitePlanStatusTable.size());
		} catch (final Exception e) {
			LOG.error("Error in setSiteDetailedInfo: " + e.getMessage(), e);
		} finally {
			try {
				if (this.dataSource.isConnected()) {
					dataSource.disconnect();
				}
			} catch (final Exception e) {
				LOG.error("Error in setSiteDetailedInfo: " + e.getMessage(), e);
			}
		}

		LinkPlanGenerator proposeLinkPlan = new LinkPlanGenerator();
		proposeLinkPlan.setNewLinkPlan(affectedSiteInfoList);
		if (TEMPpty.planForLockedSite) {
			removeLockedSite(curSitePlanStatusTable);
		}

		for (int i = 0; i < affectedSiteInfoList.size(); i++) {
			final int id = ((SiteInfo) affectedSiteInfoList.elementAt(i)).getSiteID();
			final char phasesNeeded = ((SiteInfo) affectedSiteInfoList.elementAt(i)).getPhaseID();
			if (curSitePlanStatusTable.get(new Integer(id)) == null) {
				LOG.debug("Site " + id + " not found in table SITE_PLAN_STATUS");
				continue;
			}
			final CurrentSitePlanStatus curSitePlanStatus = (CurrentSitePlanStatus) curSitePlanStatusTable
					.get(new Integer(id));
			final int curSpPlanNo = curSitePlanStatus.getSplitPlanNo();
			((SiteInfo) this.affectedSiteInfoList.elementAt(i)).setCurSplitPlanNo(curSpPlanNo);
			SitePlanGenerator splitPlanSearcher = new SitePlanGenerator(id, phasesNeeded);
			final int curSplitPlanValue = splitPlanSearcher.getSplitPlanValue(curSpPlanNo);
			((SiteInfo) this.affectedSiteInfoList.elementAt(i)).setCurSplitPlanValue(curSplitPlanValue);
			if (splitPlanSearcher.getTotalNumOfSplitPlans() > 1) {
				final int nextSplitPlanNo = splitPlanSearcher.getNextSpNo(curSpPlanNo);
				((SiteInfo) this.affectedSiteInfoList.elementAt(i)).setNextSplitPlanNo(nextSplitPlanNo);
			}
			final int fixedMaxSplitPlanValue = splitPlanSearcher.getFixedMaxSplitPlanValue();
			((SiteInfo) this.affectedSiteInfoList.elementAt(i)).setMaxSplitPlanValue(fixedMaxSplitPlanValue);
			final int fixedMinSplitPlanValue = splitPlanSearcher.getFixedMinSplitPlanValue();
			((SiteInfo) this.affectedSiteInfoList.elementAt(i)).setMinSplitPlanValue(fixedMinSplitPlanValue);
			final char stretchPhase = splitPlanSearcher.getStretchPhase();
			((SiteInfo) this.affectedSiteInfoList.elementAt(i)).setStretchPhase(stretchPhase);
			final char phaseArray[] = splitPlanSearcher.getPhaseArray();
			((SiteInfo) this.affectedSiteInfoList.elementAt(i)).setPhaseArray(phaseArray);

			final int CurSP0ValueOfCtrlPhase = splitPlanSearcher.getCurSP0Value(String.valueOf(phasesNeeded));
			((SiteInfo) this.affectedSiteInfoList.elementAt(i)).setCurSP0Value(CurSP0ValueOfCtrlPhase);
			final int curCycleValue = curSitePlanStatus.getCycleTime();
			((SiteInfo) this.affectedSiteInfoList.elementAt(i)).setCurCycleValue(curCycleValue);
			final int subsystemID = ((SiteInfo) this.affectedSiteInfoList.elementAt(i)).getSSID();
			final String region = ((SiteInfo) this.affectedSiteInfoList.elementAt(i)).getRegionName();
			SitePlanGenerator cyclePlanSearcher = new SitePlanGenerator(region, subsystemID);
			final int HCL = cyclePlanSearcher.getHCL();
			((SiteInfo) this.affectedSiteInfoList.elementAt(i)).setHCL(HCL);
			final int curLinkPlan = curSitePlanStatus.getLinkPlanNo();
			final int proposeLinkPlanNo = ((SiteInfo) this.affectedSiteInfoList.elementAt(i)).getNewLinkPlan();
			if (proposeLinkPlanNo != curLinkPlan && proposeLinkPlanNo != -1 && proposeLinkPlanNo != 0) {
				((SiteInfo) this.affectedSiteInfoList.elementAt(i)).setNewLinkPlan(proposeLinkPlanNo);
			} else {
				((SiteInfo) affectedSiteInfoList.elementAt(i)).setNewLinkPlan(-1);
			}

			splitPlanSearcher = null;
			cyclePlanSearcher = null;
		}

		if (curSitePlanStatusTable != null) {
			curSitePlanStatusTable.clear();
		}

		curSitePlanStatusTable = null;
		proposeLinkPlan = null;
	}

	public final boolean isWithinAER(final float anyPoint) {
		boolean temp = false;
		final int scale = 10000;
		final int anyPointTemp = (int) (anyPoint * scale);
		final int max = (int) (Math.max(this.aer[0], this.aer[1]) * scale);
		final int min = (int) (Math.min(this.aer[0], this.aer[1]) * scale);

		if ((anyPointTemp <= max) && (anyPointTemp >= min)) {
			temp = true;
		}
		return temp;
	}

	private final boolean isWithinQueue(final TEMEventDetail event, final float refPt) {
		boolean temp = false;
		final int scale = 10000;
		final int refPtScale = (int) (refPt * scale);
		final int queueEnd = (int) (event.getEwayCongtEndPointKm() * scale);

		if (event.getDir() == 1 && refPtScale >= queueEnd || event.getDir() == 2 && refPtScale <= queueEnd) {
			temp = true;
		}
		return temp;
	}

	public final Vector getObjectAfterQ(final Vector tempV, final String roadName, final int dir,
			final float ewayCongtEndPointKm, final int TIDCount, final int EXITCount) {

		final Vector newVector = new Vector();
		int vmsCount = 0;
		int exiCount = 0;
		String lastObjType = "";
		String lastObjID = "";
		int numberOfTIDFound = 0;
		int numberReferencedExitFound = 0;

		for (int i = 0; (i < tempV.size() - 1)
				&& ((vmsCount < TIDCount) || (exiCount < EXITCount) || lastObjType.equals("EXI")); i++) {
			final String objType = ((EwayObject) tempV.elementAt(i)).getObjType();
			final String objID = ((EwayObject) tempV.elementAt(i)).getObjID();
			final float refPoint = ((EwayObject) tempV.elementAt(i)).getRefPoint();
			final String slipDesc = ((EwayObject) tempV.elementAt(i)).getSlipDesc();
			int inhibition = ((EwayObject) tempV.elementAt(i)).getInhibition();

			LOG.debug("getObjectAfterQ::objType[" + objType + "], objId[" + objID + "], refPoint[" + refPoint
					+ "], slipDesc[" + slipDesc + "], inhibition[" + inhibition + "], ewayCongtEndPointKm["
					+ ewayCongtEndPointKm + "] vmsCount[" + vmsCount + "] exiCount[" + exiCount + "] lastObjType["
					+ lastObjType + "]");

			if (slipDesc.equals(Config.TUNNEL_NAME_CS) || slipDesc.equals(Config.TUNNEL_NAME_KJ)) {
				inhibition = 1;
			}

			final int sign = dir * 2 - 3;
			if (sign * refPoint <= sign * ewayCongtEndPointKm) {
				continue;
			}

			// Capture the full graphic also
			if ((!TEMPpty.disabledExistingVMS && EquipmentType.TID.equalsIgnoreCase(objType)
					|| !TEMPpty.disabledExistingVMS && EquipmentType.TTD.equalsIgnoreCase(objType)
					|| !TEMPpty.disabledExistingVMS && EquipmentType.TMD.equalsIgnoreCase(objType)
					|| !TEMPpty.disabledExistingVMS && EquipmentType.TSD.equalsIgnoreCase(objType)
					|| EquipmentType.EXI.equalsIgnoreCase(objType) || EquipmentType.TIP.equalsIgnoreCase(objType)
					|| EquipmentType.TTP.equalsIgnoreCase(objType) || EquipmentType.TSP.equalsIgnoreCase(objType)
					|| (EquipmentType.AVMS.equalsIgnoreCase(objType) && roadName.equalsIgnoreCase(ExpresswayName.FCT))
					|| EquipmentType.NLTS.equalsIgnoreCase(objType) || EquipmentType.NES.equalsIgnoreCase(objType)
					|| (EquipmentType.LUS.equalsIgnoreCase(objType) && roadName.equalsIgnoreCase(ExpresswayName.FCT))
					// Added for full graphic
					|| EquipmentType.TED.equalsIgnoreCase(objType) || EquipmentType.TEP.equalsIgnoreCase(objType))) {

				newVector.addElement(tempV.elementAt(i));
			}

			// YL FOR WVT
			if ((EquipmentType.EVMS.equalsIgnoreCase(objType) || EquipmentType.AVMS.equalsIgnoreCase(objType) || EquipmentType.LUS
					.equalsIgnoreCase(objType)) && (roadName.equalsIgnoreCase(ExpresswayName.WVT))) {
				newVector.addElement(tempV.elementAt(i));
			}
			// END OF WVT

			if (("EXI").equals(objType) && (inhibition == 0)) {
				exiCount++;
				lastObjType = "EXI";
				LOG.debug("Exit " + exiCount + ": " + objID);
				continue;
			}

			if (!EquipmentType.TID.equalsIgnoreCase(objType) && !EquipmentType.TMD.equalsIgnoreCase(objType)
					&& !EquipmentType.TIP.equalsIgnoreCase(objType)) {

				// SHN 10/04/2013 : Fixed for Closure of Expressway Exit (No Jam) by resetting the last object type
				// Currently the TIDs retrieved are 4 instead of 3 (Normal TID count)
				if (("EXI").equals(lastObjType) && ((vmsCount > TIDCount) || (exiCount > EXITCount))) {
					LOG.debug("VMS count for closure of exit is more than TID count/Exit count.");
					numberReferencedExitFound = exiCount;
					lastObjType = "";
				}
				continue;
			}

			if (ExpresswayName.CTE.equals(roadName) || ExpresswayName.TUN.equals(roadName)) {
				if ((!TEMPpty.disabledExistingVMS && (EquipmentType.TID.equalsIgnoreCase(objType) || EquipmentType.TMD
						.equalsIgnoreCase(objType))) && Config.isSameTMDGroup(lastObjID, objID) != 1) {
					vmsCount++;
					LOG.debug("TIP/TID " + vmsCount + ": " + objID);
				}

				if (!Config.isEwayForNewVMSDisabled(roadName) && EquipmentType.TIP.equalsIgnoreCase(objType)
						&& Config.isSameTIPGroup(lastObjID, objID) != 1) {
					vmsCount++;
					LOG.debug("TIP/TID " + vmsCount + ": " + objID);
				}
			} else {
				vmsCount++;
				LOG.debug("TIP/TID " + vmsCount + ": " + objID);
			}

			numberOfTIDFound = vmsCount;
			numberReferencedExitFound = exiCount;
			lastObjID = objID;

			if (!TEMPpty.disabledExistingVMS && EquipmentType.TID.equalsIgnoreCase(objType)) {
				lastObjType = EquipmentType.TID;
			} else if (!Config.isEwayForNewVMSDisabled(roadName) && EquipmentType.TIP.equalsIgnoreCase(objType)) {
				lastObjType = EquipmentType.TIP;
			} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TMD.equalsIgnoreCase(objType)) {
				lastObjType = EquipmentType.TMD;
			}
		}

		LOG.debug("lastObjType[" + lastObjType + "] numberReferencedExitFound[" + numberReferencedExitFound
				+ "] numberOfTIDFound[" + numberOfTIDFound + "]");

		if ((!StringUtils.isEmpty(lastObjType) && !EquipmentType.TID.equalsIgnoreCase(lastObjType)
				&& !EquipmentType.TMD.equalsIgnoreCase(lastObjType) && !EquipmentType.TIP.equalsIgnoreCase(lastObjType))
				|| (numberReferencedExitFound < EXITCount) || (numberOfTIDFound < TIDCount)) {

			if (!ExpresswayName.WVT.equalsIgnoreCase(roadName) && !tempV.isEmpty()) {
				final String lastElementObjType = ((EwayObject) tempV.lastElement()).getObjType();
				LOG.debug("lastElementObjType[" + lastElementObjType + "]");

				if (!TEMPpty.disabledExistingVMS
						&& EquipmentType.TID.equalsIgnoreCase(lastElementObjType)
						|| !TEMPpty.disabledExistingVMS
						&& EquipmentType.TTD.equalsIgnoreCase(lastElementObjType)
						|| !TEMPpty.disabledExistingVMS
						&& EquipmentType.TMD.equalsIgnoreCase(lastElementObjType)
						|| !TEMPpty.disabledExistingVMS
						&& EquipmentType.TSD.equalsIgnoreCase(lastElementObjType)
						|| EquipmentType.EXI.equalsIgnoreCase(lastElementObjType)
						|| EquipmentType.AVMS.equalsIgnoreCase(lastElementObjType)
						|| EquipmentType.NLTS.equalsIgnoreCase(lastElementObjType)
						|| EquipmentType.NES.equalsIgnoreCase(lastElementObjType)
						|| !Config.isEwayForNewVMSDisabled(roadName)
						&& EquipmentType.TIP.equalsIgnoreCase(lastElementObjType)
						|| !Config.isEwayForNewVMSDisabled(roadName)
						&& EquipmentType.TTP.equalsIgnoreCase(lastElementObjType)
						|| !Config.isEwayForNewVMSDisabled(roadName)
						&& EquipmentType.TSP.equalsIgnoreCase(lastElementObjType)
						|| ((EquipmentType.LUS.equalsIgnoreCase(lastElementObjType) || EquipmentType.EVMS
								.equalsIgnoreCase(lastElementObjType) && ExpresswayName.FCT.equalsIgnoreCase(roadName)))) {
					newVector.addElement(tempV.lastElement());
				}

				numberOfTIDFound++;
			}

			if ((lastObjType.length() > 0 && !EquipmentType.TID.equalsIgnoreCase(lastObjType)
					&& !EquipmentType.TMD.equalsIgnoreCase(lastObjType) && !EquipmentType.TIP
						.equalsIgnoreCase(lastObjType))
					|| (numberReferencedExitFound < EXITCount)
					|| (numberOfTIDFound < TIDCount)) {

				LOG.debug("findEnoughAffectedTIDs = false");
				this.findEnoughAffectedTIDs = false;
			}
		}

		return newVector;
	}

	public final Vector getRelevantTTDOnEntrance(final TEMEvent event) {
		if (this.dataSource == null) {
			this.dataSource = (new DbSource()).getDbSource();
		}
		Vector temp = new Vector();

		try {
			if (!this.dataSource.isConnected()) {
				this.dataSource.connect();
			}

			temp = EwayObject.getRelevantTTDList(this.dataSource, new EwayObjectSelection(), true, event);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				if (this.dataSource.isConnected()) {
					this.dataSource.disconnect();
				}

			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
		return temp;
	}

	public final Vector getRelevantTEPOnEntrance(final TEMEvent event) {
		if (this.dataSource == null) {
			this.dataSource = (new DbSource()).getDbSource();
		}
		Vector temp = new Vector();

		try {
			if (!this.dataSource.isConnected()) {
				this.dataSource.connect();
			}

			temp = EwayObject.getRelevantTEPList(this.dataSource, new EwayObjectSelection(), true, event);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				if (this.dataSource.isConnected()) {
					this.dataSource.disconnect();
				}

			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
		return temp;
	}

	public final Vector getObjWithinTwoPoints(final Vector tempV, final int dir, final float refPoint1,
			final float refPoint2) {
		// LOG.debug("getObjWithinTwoPoints::refPoint1[" + refPoint1 + "], refPoint2[" + refPoint2 + "]");

		final Vector newVector = new Vector();
		final float maxValue = Math.max(refPoint1, refPoint2);
		final float minValue = Math.min(refPoint1, refPoint2);

		for (int i = 0; i < tempV.size(); i++) {
			final float refPoint = ((EwayObject) tempV.elementAt(i)).getRefPoint();

			if ((refPoint >= minValue) && (refPoint <= maxValue)) {
				// LOG.debug("getObjWithinTwoPoints: objId[" + ((EwayObject) tempV.elementAt(i)).getObjID()
				// + "], refPoint[" + refPoint + "] minValue[" + minValue + "] maxValue[" + maxValue + "]");
				newVector.addElement(tempV.elementAt(i));
			}
		}

		return newVector;
	}

	public final Vector getObjXmAhead(final Vector tempV, final int dir, final float dnPointKm, final float XKm) {
		LOG.debug("getObjXmAhead::dir[" + dir + "], dnPointKm[" + dnPointKm + "], Xkm[" + XKm + "]");

		final Vector newVector = new Vector();
		for (int i = 0; i < tempV.size(); i++) {
			final float refPoint = ((EwayObject) tempV.elementAt(i)).getRefPoint();

			if (dir == 1) {
				if ((refPoint > dnPointKm) && (refPoint <= dnPointKm + XKm)) {
					newVector.addElement(tempV.elementAt(i));
				}
				continue;
			}

			if ((refPoint < dnPointKm) && (refPoint >= dnPointKm - XKm)) {
				LOG.debug("getObjXmAhead:refPoint[" + refPoint + "]");

				newVector.addElement(tempV.elementAt(i));
			}
		}

		return newVector;
	}

	public final int getSimulatedDS() {
		return this.degreeOfSat;
	}

	public final void setSimulatedDS(final int DS) {
		this.degreeOfSat = DS;
	}

	public final boolean isSameEwayIgnoreCteTun(final String roadName1, final String roadName2) {
		boolean result = false;

		if (roadName1.equals(roadName2)) {
			result = true;
		} else {
			result = (ExpresswayName.CTE.equals(roadName1) && ExpresswayName.TUN.equals(roadName2))
					|| (ExpresswayName.TUN.equals(roadName1) && ExpresswayName.CTE.equals(roadName2));
		}

		return result;
	}

	public void setAffectedEqtMainEwayKPE(final TEMEventDetail event, final float totalDistance) {
		// Vector vect1 = new Vector();
		allObjects = getAllAffectedEqt(event.getDir(), event.getRoadName());

		if (event.getLocCode() == 2) {
			// vect1 = getRelevantTTDOnEntrance(event);
			for (int i = 0; i < allObjects.size(); i++) {
				if (((EwayObject) allObjects.elementAt(i)).getObjID().equals(event.getLocDetail())) {
					problemEwayEntrance = (EwayObject) allObjects.elementAt(i);
				}
			}

		} else {
			float startKm = 0.0F;
			if (event.getLocCode() == 1) {
				String exitKmMark = "NA";
				try {
					exitKmMark = dataConfig.getEntExiKmMark(event.getRoadName(), event.getLocType(),
							event.getLocCode(), event.getLocDetail(), event.getDir(), Boolean.FALSE);
				} catch (TEMException e) {
					LOG.debug("Not found " + event.getLocDetail());
				}

				try {
					startKm = Float.parseFloat(exitKmMark);
				} catch (Exception e) {
					LOG.error("Exit km mark invalid");
				}
			} else {
				startKm = event.getDnPointKm();
			}

			float QEnd = event.getEwayCongtEndPointKm();
			if (event.getCongtStatus() == 0) {
				QEnd = startKm;
			}

			float distance = 0.0F;
			float ref = 0.0F;
			int dir = event.getDir();
			int tempCount = 0;
			int cnt = 0;
			int mceExitCnt = 0;
			float qLength = event.getQLength();
			String objId = null;
			String objType = null;
			int inhibition = 0;
			int isTotalClosure = 0;
			aer[0] = startKm;
			aer[1] = QEnd;

			for (int i = 0; i < allObjects.size(); i++) {
				EwayObject ewayObj = (EwayObject) allObjects.elementAt(i);
				objId = ewayObj.getObjID();
				ref = ewayObj.getRefPoint();
				objType = ewayObj.getObjType();
				inhibition = ewayObj.getInhibition();

				if ((float) (3 - 2 * dir) * ref > (float) (3 - 2 * dir) * QEnd) {
					continue;
				}

				distance = (float) (3 - dir * 2) * (QEnd - ref);

				if (objType.equals("EXI") && inhibition == 0) {
					// Find the total exit on MCE expressway
					if (objId.toUpperCase().indexOf(ExpresswayName.MCE) != -1) {
						mceExitCnt++;
					}
					cnt++;
				}

				if (event.getLocCode() == 0) {
					char c[] = event.getLaneBlockage().toCharArray();
					if (c[5] != '1' && c[6] != '1' && c[7] != '1' && c[8] != '1' && c[9] != '1' && c[10] != '1') {
						isTotalClosure = 1;
					}
				}

				if (isTotalClosure != 1 ? distance > totalDistance && qLength <= (float) 3 && cnt >= 3
						|| qLength > (float) 3 && cnt >= 5 : cnt >= 7) {
					break;
				}

				String type = ewayObj.getObjType();
				aer[1] = ref;
				if ((float) (-1 * dir) * ref <= (float) (-1 * dir) * QEnd) {
					if (type.equals("EXI")) {
						firstExitList_.addElement(ewayObj);
					}
					continue;
				}

				if (tempCount == 0 && type.equals("EXI")) {
					tempCount++;
					firstExitList_.addElement(ewayObj);
				} else {
					Config.setExitD1(ewayObj.getSlipDesc());
					Config.setExitD1Ref(ewayObj.getRefPoint());
				}
			}

			// Need to find object based on MCE Exit count after the MCE expressway (towards ECP), in this case is AYE
			if ((dir == 1) && ExpresswayName.MCE.equals(event.getRoadName())) {
				LOG.debug("MCE exit count =" + mceExitCnt);

				Config config = new Config();
				config.setupForSingleEwayTunnel(event);

				EwayObject ewayObjNotMCE = null;
				Vector allAffectedEqt = new Vector();
				for (int i = 0; i < this.allObjects.size(); i++) {
					final String roadName = ((EwayObject) this.allObjects.elementAt(i)).getRoadName();
					final float refPoint = ((EwayObject) this.allObjects.elementAt(i)).getRefPoint();
					final int sign = event.getDir() * 2 - 3;

					// Because MCE and AYE are the opposite direction hence AYE kmMark need to add up with MCE up point
					try {
						((EwayObject) this.allObjects.elementAt(i)).setRefPoint((sign * refPoint)
								+ event.getUpPointKm());
					} catch (SQLException sqle) {
						LOG.error("Error upon set reference point.", sqle);
					}

					if (!"MCE".equals(roadName)) {
						ewayObjNotMCE = ((EwayObject) this.allObjects.elementAt(i));
						allAffectedEqt.addElement(this.allObjects.elementAt(i));
					}
				}

				Vector objAfterQVect = getObjectAfterQ(allAffectedEqt, ewayObjNotMCE.getRoadName(),
						ewayObjNotMCE.getDir(), event.getEwayCongtEndPointKm(), config.getTIDCount() - mceExitCnt,
						config.getExitCount() - mceExitCnt);

				setAffectedVMSDetailInfo(objAfterQVect, event, config.getEndPointOfAlertZone(),
						config.getAffectedTSDRange());
			}
		}
	}

	public void setAffectedEqtAdjITEway(final TEMEventDetail event, final int totalTIDCount, final int totalExitCount,
			final int adjTIDCount, final int adjExitCount, final float exitDKm) {
		LOG.debug("setAffectedEqtAdjITEway enter");

		final String incidentEway = event.getRoadName();
		final int incidentEwayDir = event.getDir();
		Vector temVec = new Vector();
		Vector tempAllEqtOnAdjEway = new Vector();
		int isAdjTIDDisplayAftExitD = -1;
		final float endKM = event.getDnPointKm() + (float) (2 * event.getDir() - 3) * event.getQLength();
		final float kpeMaxDistance = TEMPpty.kpeMaxDistance;
		final float mceMaxDistance = TEMPpty.mceMaxDistance;
		event.setFlagOfAffectingKPE(-1);
		event.setFlagOfAffectingMCE(-1);
		final String kpe = ExpresswayName.KPE;

		// ST 26/02/2010: set the down pt to the location of the incident (not the end of the Q)
		final float oldAer0 = aer[0];
		aer[0] = event.getDnPointKm();

		for (int i = 0; i < allObjects.size(); i++) {
			final String type = ((EwayObject) allObjects.elementAt(i)).getObjType();
			final float ref = ((EwayObject) allObjects.elementAt(i)).getRefPoint();
			final int dir = ((EwayObject) allObjects.elementAt(i)).getDir();
			final String roadName = ((EwayObject) allObjects.elementAt(i)).getRoadName();
			final String adjEwayString = ((EwayObject) allObjects.elementAt(i)).getAssoEway();
			final String objID = ((EwayObject) allObjects.elementAt(i)).getObjID();

			if (!type.equals("ENT") || !isSameEwayIgnoreCteTun(roadName, incidentEway) || dir != incidentEwayDir
					|| !isWithinAER(ref) || adjEwayString == null || "0".equals(adjEwayString)) {
				continue;
			}

			LOG.debug("setAffectedEqtAdjITEway:roadName[" + roadName + "] endKM[" + endKM + "] adjEwayString["
					+ adjEwayString + "] ref[" + ref + "] exitDKm[" + exitDKm + "] aer[0][" + aer[0] + "]");

			if (totalTIDCount == 3 && totalExitCount == 3) {
				float distTwoIRs = Math.abs(event.getDnPointKmOfDnEvent() - event.getDnPointKmOfUpEvent());

				if ((event.getDir() == 1
						&& (Math.abs(aer[0] - ref) <= kpeMaxDistance || Math.abs(endKM - ref) <= kpeMaxDistance || Math
								.abs(aer[0] - distTwoIRs - ref) <= kpeMaxDistance) || event.getDir() == 2
						&& (Math.abs(aer[0] - ref) <= kpeMaxDistance || Math.abs(endKM - ref) <= kpeMaxDistance || Math
								.abs((aer[0] + distTwoIRs) - ref) <= kpeMaxDistance))
						&& adjEwayString.indexOf("KPE/") >= 0) {
					setFlagOfAffectingKPE(1);
				}
			} else if (adjEwayString.indexOf("KPE/") >= 0) {
				setFlagOfAffectingKPE(1);
			}

			/**
			 * WangDa added for MCE version
			 */
			if (totalTIDCount == 3 && totalExitCount == 3) {
				float distTwoIRs = Math.abs(event.getDnPointKmOfDnEvent() - event.getDnPointKmOfUpEvent());

				if ((event.getDir() == 1
						&& (Math.abs(aer[0] - ref) <= mceMaxDistance || Math.abs(endKM - ref) <= mceMaxDistance || Math
								.abs(aer[0] - distTwoIRs - ref) <= mceMaxDistance) || event.getDir() == 2
						&& (Math.abs(aer[0] - ref) <= mceMaxDistance || Math.abs(endKM - ref) <= mceMaxDistance || Math
								.abs((aer[0] + distTwoIRs) - ref) <= mceMaxDistance))
						&& adjEwayString.indexOf("MCE/") >= 0) {
					setFlagOfAffectingMCE(1);
				}
			} else if (adjEwayString.indexOf("MCE/") >= 0) {
				setFlagOfAffectingMCE(1);
			}
			LOG.debug("flagOfAffectingMCE = " + getFlagOfAffectingMCE());

			final Vector tmp = getAdjEway(adjEwayString);

			isAdjTIDDisplayAftExitD = 0;
			if (dir == 1) {
				if (ref < exitDKm) {
					isAdjTIDDisplayAftExitD = 1;
				}
			} else if (ref > exitDKm) {
				isAdjTIDDisplayAftExitD = 1;
			}

			// KBRS v3.0 table 2.6
			if (Math.abs(event.getDnPointKm() - ref) <= TEMPpty.distToAdjPoint
					|| Math.abs(event.getUpPointKm() - ref) <= TEMPpty.distToAdjPoint) {
				evtCloseToJointPt = 1;
			} else {
				evtCloseToJointPt = 0;
			}

			for (int k = 0; k < tmp.size(); k++) {
				final String singleAdjEway = (String) tmp.elementAt(k);
				final Eway adjEway = new Eway(singleAdjEway);

				// Suharman - to fixed if incident happened on MCE, the adjacent VMS on ECP always triggered
				// Yijia - to fix issue where TIDs on asso_eway of slip ent will be activated as a result of previous
				// fix
				if (ExpresswayName.MCE.equals(event.getRoadName()) && ExpresswayName.ECP.equals(adjEway.getName())
						&& !"ccent_mcewfortrd".equals(event.getLocDetail())) {
					evtCloseToJointPt = 1;
				}
				LOG.debug("evtCloseToJointPt=" + evtCloseToJointPt);

				// WangDa modified for MCE version
				if (!adjEway.getName().equals(kpe) && !ExpresswayName.MCE.equals(adjEway.getName())) {
					LOG.debug("singleAdjEway=" + singleAdjEway + ", adjEway.dir[" + adjEway.getDir()
							+ "], adjEway.name[" + adjEway.getName() + "], adjEway.StartPoint["
							+ adjEway.getStartPoint() + "] isAdjTIDDisplayAftExitD[" + isAdjTIDDisplayAftExitD + "] ");

					// EMAS Enhancement - Check for alternate exit
					final int scale = 10000;
					int accidentToEntKmMarkLength = 0;
					int alertZoneLength = 0;
					float qLength = 0;
					String entranceObjId = null;

					if (/* isAdjTIDDisplayAftExitD == 1 && */type.equals("ENT")) {
						float deltaLengthFloat = Math.abs(event.getDnPointKm() - ref);
						accidentToEntKmMarkLength = (int) (deltaLengthFloat * scale);
						alertZoneLength = (int) (TEMPpty.alertZoneLengthMainWay * scale);
						qLength = (float) (event.getQLength() * scale);

						LOG.debug("entranceObjId[" + objID + "] accidentToEntKmMarkLength[" + accidentToEntKmMarkLength
								+ "] alertZoneLength[" + alertZoneLength + "] qLength[" + qLength + "] ");
						entranceObjId = objID;
					}

					tempAllEqtOnAdjEway = getAllAffectedEqt(adjEway.getDir(), adjEway.getName());

					temVec = getObjectAfterQ(tempAllEqtOnAdjEway, adjEway.getName(), adjEway.getDir(),
							adjEway.getStartPoint(), adjTIDCount, adjExitCount);

					setAdjEwayVMDInfo(temVec, adjEway, event.getMultiEventType(), isAdjTIDDisplayAftExitD,
							entranceObjId, accidentToEntKmMarkLength, alertZoneLength, qLength);
					//set affected glide equipments affected by eway IR
					boolean noEwayEntrance = event.getLocCode()!=2; 
					if( noEwayEntrance ){
						setAffectedEqtAdjEwayGlide(event.getRoadName(), adjEway.getDir(), adjEway.getName(),adjEway.getStartPoint(), adjExitCount);
					}else{
						LOG.trace("GLIDE is not supporting EWAY entrance. Skip fetching equipments for GLIDE.");
				}
			}
		}
		}

		if (event.getLocCode() == 2 && !event.getRoadName().equals(kpe) && TEMEngine.isKPEExitOrEntrance(event)
				|| event.getLocCode() == 1 && event.getRoadName().equals(kpe)) {
			setFlagOfAffectingKPE(1);
		}

		if (event.getLocCode() == 1 && !event.getRoadName().equals(kpe) && TEMEngine.isKPEExitOrEntrance(event)) {
			setFlagOfAffectingKPE(0);
		}

		/**
		 * WangDa added for MCE version
		 */
		if (event.getLocCode() == 2 && !event.getRoadName().equals(ExpresswayName.MCE)
				&& EquipmentStatus.isMCEExitOrEntrance(event) || event.getLocCode() == 1
				&& event.getRoadName().equals(ExpresswayName.MCE)) {
			setFlagOfAffectingMCE(1);
		}
		if (event.getLocCode() == 1 && !event.getRoadName().equals(ExpresswayName.MCE)
				&& EquipmentStatus.isMCEExitOrEntrance(event)) {
			setFlagOfAffectingMCE(0);
		}

		// ST 26/02/2010: set back the AER range
		aer[0] = oldAer0;
	}

	public void removeLockedSite(final Hashtable curSitePlanStatusTable) {
		final Vector tempVector = new Vector();
		for (int i = 0; i < affectedSiteInfoList.size(); i++) {
			final int id = ((SiteInfo) affectedSiteInfoList.elementAt(i)).getSiteID();
			if (!isLocked(curSitePlanStatusTable, id)) {
				tempVector.add(affectedSiteInfoList.elementAt(i));
			}
		}
		affectedSiteInfoList = tempVector;
	}

	public boolean isLocked(final Hashtable curSitePlanStatusTable, final int siteID) {
		boolean out = false;
		if (curSitePlanStatusTable.get(new Integer(siteID)) == null) {
			LOG.debug("Site not found: siteId= " + siteID + " in table SITE_PLAN_STATUS");
		} else {
			final CurrentSitePlanStatus curSitePlanStatus = (CurrentSitePlanStatus) curSitePlanStatusTable
					.get(new Integer(siteID));
			if (curSitePlanStatus.getSpLocked() == 1 || curSitePlanStatus.getSsLocks() == 1
					|| curSitePlanStatus.getOpLocked() == 1) {
				out = true;
			}
		}
		return out;
	}

	public Vector getAffectedFISList() {
		return affectedFIS;
	}

	public Vector getAffectedFMSList() {
		return affectedFMS;
	}

	public Vector getAffectedLUSList() {
		return affectedLUS;
	}

	public void setFlagOfAffectingKPE(final int flagOfAffectingKPE) {
		this.flagOfAffectingKPE = flagOfAffectingKPE;
	}

	public int getFlagOfAffectingKPE() {
		return flagOfAffectingKPE;
	}

	/**
	 * WangDa added for MCE version
	 * 
	 * @author WangDa
	 * @param flagOfAffectingMCE
	 */
	public void setFlagOfAffectingMCE(int flagOfAffectingMCE) {
		this.flagOfAffectingMCE = flagOfAffectingMCE;
	}

	/**
	 * WangDa added for MCE version
	 * 
	 * @author WangDa
	 * @return
	 */
	public int getFlagOfAffectingMCE() {
		return flagOfAffectingMCE;
	}

	/**
	 * Set the AER for incident happening on EA main carriageway
	 * 
	 * @param event
	 */
	public void setAffectedEqtMainEA(final TEMEventDetail event) {
		LOG.debug("Entering setAffectedEqtMainEA.");
		LOG.debug("event.multiEventType=" + event.getMultiEventType());

		if (this.dataSource == null) {
			this.dataSource = (new DbSource()).getDbSource();
		}

		try {
			if (!this.dataSource.isConnected()) {
				this.dataSource.connect();
			}

			this.allObjects = getAllUpstreamEqtEA(event);

			// if heavy traffic and dn km pt != up km pt,copy the up km pt into Q
			if (event.getType() == EventType.HEAVY_TRAFFIC && event.getUpPointKm() != event.getDnPointKm()) {
				event.setEwayCongtEndPointKm(event.getUpPointKm());
				event.setCongtStatus(1);
			}

			Vector allAffectedEqt = this.allObjects;
			int dir = event.getDir();

			boolean enoughCnForTID = false;
			int lastCnScalRefPt = -1;
			String lastCnObjId = "";
			for (int i = 0; i < allAffectedEqt.size(); i++) {
				EaObject eaObj = (EaObject) allAffectedEqt.get(i);
				String objId = eaObj.getObjectId();
				String objType = eaObj.getObjectType();
				int scaleRefPt = (int) (eaObj.getRefPoint() * scaleFactor);
				// set AER zones and affected AVMS

				LOG.debug("eaObj.objid = " + objId);
				// YL 20111216: for error in ENT to EAC

				if (event.getLocCode() == LocationCode.EA_SLIP_RD_ENT_TO_EAC) {
					// set the affected avms for the Slip road entrance to EAC
				}
				if ((dir == 1 && (this.eaEndOfGZScaled == -1 || scaleRefPt >= this.eaEndOfGZScaled))
						|| (dir == 2 && (this.eaEndOfGZScaled == -1 || scaleRefPt <= this.eaEndOfGZScaled))) {

					// LOG.debug("yl112233_objType= " + objType);

					if (objType.equalsIgnoreCase(EquipmentType.RVMS) || objType.equalsIgnoreCase(EquipmentType.CVMS)) {
						if (this.eaEndOfGZScaled == -1) {
							setEaAerZones(event, eaObj);
						}

						addToAffectedAvmsList(event, eaObj);
					}

					// YL added for EAC affects WVT 01/12/2011

					// if
					// (objType.equalsIgnoreCase(EquipmentType.EVMS)||objType.equalsIgnoreCase(EquipmentType.AVMS))
					// {
					//
					// if (this.eaEndOfGZScaled == -1) {
					// setEaAerZones(event, eaObj);
					// }
					// addToAffectedFmsList(event, eaObj); // YL
					// }
					// set CN AVMS and adjoining road VMS
					if (objType.equalsIgnoreCase("CN") || objType.equalsIgnoreCase("LR")) {

						// junction IR: do not consider the immediate connecting
						// road and leading road
						// junction IR: loc code =3 and event ref point = cn ref
						// point
						// other approach: loc code = 0 and event ref point = cn
						// ref point and display link ir id > 0

						LOG.debug("setAffectedEqtMainEA::event.getDnPointKm() = " + event.getDnPointKm()
								+ ", eaObj.getRefPoint() = " + eaObj.getRefPoint() + ", eaObj.getObjName()="
								+ eaObj.getObjectName() + ", eaObj.Dir()=" + eaObj.getDir()
								+ " event.getMultipleEventType()=" + event.getMultiEventType());

						if ((event.getLocCode() != LocationCode.EA_JUNCTION || event.getDnPointKm() != eaObj
								.getRefPoint())
								&& (event.getLocCode() != 0 || event.getDnPointKm() != eaObj.getRefPoint() || event
										.getDisplayLinkIrId() < 0)
								|| (event.getLocCode() == LocationCode.EA_JUNCTION
										&& event.getDnPointKm() == eaObj.getRefPoint() && event.getDisplayLinkIrId() >= 0))

						{
							setAffectedCNAvmsList(eaObj, event);

							// affected eqp on adjoining road
							String affectedAdjRoad = this.getAffectedAdjRoad(eaObj, event);

							// get the eac_object_layout info of the CN

							// --------------------------------------
							// get the affected equipment on EAC/eway
							// --------------------------------------
							// if affectedAdjRoad is null, no EAC nor Eway affected

							// LOG.debug(eaObj.getObjectId() + " CN first upstream after incident ");
							// setAffectedTIDListForEA(event, eaObj);

							LOG.debug("affectedAdjRoad = " + affectedAdjRoad);

							// the affected adj road should not be empty
							if (!StringUtils.isEmpty(affectedAdjRoad)) {
								if (dataConfig.getTable(19).containsValue(affectedAdjRoad)) {

									// affected equipment are on eway
									if (!enoughCnForTID
											|| (lastCnScalRefPt == scaleRefPt && !lastCnObjId.equals(objId))) {
										lastCnScalRefPt = scaleRefPt;
										lastCnObjId = objId;
										setAffectedTIDListForEA(event, eaObj);

										if (event.getCongtStatus() == 1) {
											if (isWithinQueue(event, eaObj.getRefPoint())) {
												LOG.debug(objId + " CN within queue ");
												// setAffectedFMSListForEA(event);
												// // YL
											} else {
												// one more
												LOG.debug(objId + " CN first upstream after queue ");
												// setAffectedFMSListForEA(event);
												// // YL
												enoughCnForTID = true;
											}
										} else {

											// if no congestion, get the first
											// upstream CN

											LOG.debug(objId + " CN first upstream after incident ");

											// setAffectedFMSListForEA(event);
											// // YL

											enoughCnForTID = true; // might cause problem for junction IR since
																	// the 1st cn road (approach) shouldn't be taken
																	// into account
										}
									}
								} else {
									// affected equipment are on EAC
								}
							}
						}
					}
				} else {
					break;
				}
			}

			this.updateTIDBeyondLastCN(event, allAffectedEqt, lastCnScalRefPt, lastCnObjId);
			
			// Special Case handling
			this.getLrMarymountSpecialCaseEqt( event, allAffectedEqt, event.getEaId(), dir, event.getDnPointKm(), this.getEaEndOfAZ(), this.getEaEndOfJZ(), this.getEaEndOfGZ(), true );

			// LOG.debug("yl_this.affectedAVMS.toString()= " + this.affectedAVMS.toString());
			// LOG.debug("yl_this.affectedFMS.toString()= " + this.affectedFMS.toString());
		} catch (SQLException e) {
			LOG.error("Exception while getting AER on EA: " + e.getMessage(), e);
		} catch (TEMException e) {
			LOG.error("Unable to set affected eqt list for main EAC: " + e.getMessage(), e);
		} finally {
			try {
				if (this.dataSource.isConnected()) {
					this.dataSource.disconnect();
				}
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
	}

	// Added by Tian He.
	// to handle the Marymount Road special case.
	private void getLrMarymountSpecialCaseEqt(final TEMEventDetail event, final Vector objList, final String eacId, final int dir, final float dnPoint, final float endOfAZ, final float endOfJZ, final float endOfGz, final boolean withContextNotif) throws SQLException{
		
		// Cannot be processed if event's dnPoint or end of Guide Zode is wrong value.
		if( dnPoint<0 ){
			return;
		}

		// 1.) Prepare the equipment object.
		Vector specialCaseEqt = EaObject.getSpecialCaseEAObjects(this.dataSource, new EaObjectSelection(), true, "lr_marymountrd", 2);

		boolean onEAC51 = eacId.equals("51");
		boolean onEAC53 = eacId.equals("53");
		boolean onCN_braddell2 = eacId.equals("cn_braddell2");
		
		// 2.) Insert the RVMS_511507 if it is in the AER
		if(onEAC51){
			if(dir==2){
				float CNExit = (float)11.12;
				boolean exitInAER = (endOfGz>=CNExit) && (CNExit>=dnPoint);
				if(exitInAER){
					// If the exit is within AER, we insert RVMS_511507 into there manually.
					LOG.trace("Marymount Road special case triggered. Exit @ " + eacId + " " + Float.toString(CNExit));
					for( int i=0; i<specialCaseEqt.size() ; i++ ){
						EaObject currObject = (EaObject) specialCaseEqt.get(i);
						addSpecialCaseCNLREqt( currObject, CNExit, event, false);
					}
					// quit after insertion.
					return;
				}
			}
		}
		if(onEAC53){
			if(dir==1){
				float LRExitKM 		= (float)4.39;
				boolean exitInAER	= (endOfGz<=LRExitKM) && (LRExitKM<=dnPoint); // exit in the AER
				if(exitInAER){
					// If the exit is within AER, we insert RVMS_511507 into there manually.
					LOG.trace("Marymount Road special case triggered. Exit @ " + eacId + " " + Float.toString(LRExitKM));
					for( int i=0; i<specialCaseEqt.size() ; i++ ){
						EaObject currObject = (EaObject) specialCaseEqt.get(i);
						addSpecialCaseCNLREqt( currObject, LRExitKM, event, false);
					}
					// quit after insertion.
					return;
				}
			}
			else if(dir==2){
				float LRExit1Km 	= (float)3.11;
				float LRExit2Km		= (float)4.32;
				boolean exit1InAER 	= (endOfGz>=LRExit1Km) && (LRExit1Km>=dnPoint); // exit 1 in the AER
				boolean exit2InAER 	= (endOfGz>=LRExit2Km) && (LRExit2Km>=dnPoint); // exit 2 in the AER
				
				// This portion is commented off because full graphic for RVMS_511507 required a much bigger changes.
				// It is because the EAC_53 have already lr_marymountrd in the database,
				// If we want to force it to be full graphic, 
				// we will need to remove the loaded object and modified it to EAC_main corridor object.
				
				//if(exit1InAER){
					// If the exit is within AER, we insert RVMS_511507 into there manually.
					// LTA want it to propose full graphic message for incident at this region.
					// Therefore, we modify this equipment to let the TEM to treat it as it is on EAC_53
					//Eqt_RVMS_511507.setLocCode(0);
					//Eqt_RVMS_511507.setLocType(3);
					//LOG.trace("Marymount Road special case triggered. Exit @ " + eacId + " " + Float.toString(LRExit1Km));
					//addSpecialCaseFullGraphicCNLREqt( Eqt_RVMS_511507, LRExit1Km, event);
					// quit after insertion.
					//return;
				//}
				if(exit2InAER){
					// If the exit is within AER, we insert RVMS_511507 into there manually.
					LOG.trace("Marymount Road special case triggered. Exit @ " + eacId + " " + Float.toString(LRExit2Km));
					for( int i=0; i<specialCaseEqt.size() ; i++ ){
						EaObject currObject = (EaObject) specialCaseEqt.get(i);
						addSpecialCaseCNLREqt( currObject, LRExit2Km, event, false);
					}
					// quit after insertion.
					return;
				}
			}
			else{
				// According to GIS, it should not be value other than 1 or 2. Quit in this situation.
				return;
			}
		}
		if(onCN_braddell2){
			if(dir==2){
				float LRExitKm	= (float)0.51;
				boolean exitInAER = (LRExitKm>=dnPoint);
				if(exitInAER){
					LOG.trace("Marymount Road special case triggered. Exit @ " + eacId + " " + Float.toString(LRExitKm));
					for( int i=0; i<specialCaseEqt.size() ; i++ ){
						EaObject currObject = (EaObject) specialCaseEqt.get(i);
						addSpecialCaseCNLREqt( currObject, LRExitKm, event, true);
					}
				}
			}
		}
	}

	private void addSpecialCaseCNLREqt(EaObject eqt, final float exitKM, TEMEventDetail event, final boolean isConnectingRoadEvent){

		int scaleRefPt = (int) (exitKM * scaleFactor);
		String zoneType = getEaZoneType(scaleRefPt, event);
		int zoneTypeCode = getEaZoneTypeCode(zoneType) + 410;
		zoneType = zoneType + " - CN";
		
		if(isConnectingRoadEvent){
			zoneTypeCode = 8; // direct CN/LR event type
		}
		
		addToAffectedAvmsList(event, eqt, zoneType, zoneTypeCode, eqt.getDir());
		return;
	}
	
	private void updateTIDBeyondLastCN(final TEMEventDetail event, final Vector objList, final int lastCnScaleRefPt,
			final String lastCnObjId) {
		// In case where there are TID equipments also been affected by the CN/LR beyond the guide zone;
		// set the TID to Guide zone, and use the Km reference of the CN/LR after guide zone.

		LOG.debug("updateTIDBeyondLastCN::EventIrId=" + event.getIrId() + " LastCnObjId=" + lastCnObjId
				+ " LastCnRefPt=" + lastCnScaleRefPt);
		if (objList == null || lastCnScaleRefPt < 0) {
			return;
		}

		Vector listBeyond = new Vector();
		EaObject refCnRoad = null;
		int nextCnScaleRefPt = -1;
		for (int i = 0; i < objList.size(); i++) {
			EaObject eaObj = (EaObject) objList.get(i);
			String objId = eaObj.getObjectId();
			String objType = eaObj.getObjectType();
			int scaleRefPt = (int) (eaObj.getRefPoint() * scaleFactor);

			// filter out the equipment upstream downstream of last CN/LR road
			if (event.getDir() == 1) {
				if (scaleRefPt >= lastCnScaleRefPt) {
					continue;
				}
			} else {
				if (scaleRefPt <= lastCnScaleRefPt) {
					continue;
				}
			}

			// filter out the non-CN/LR road
			if (!objType.equalsIgnoreCase("CN") && !objType.equalsIgnoreCase("LR")) {
				continue;
			}

			// filter out the same object as the last CN/LR road
			if (objId.equals(lastCnObjId)) {
				continue;
			}

			// stop the loop if the nextCnScaleRefPt has been assigned, and program moved to next reference point
			if (nextCnScaleRefPt > 0 && scaleRefPt > nextCnScaleRefPt) {
				break;
			}

			String affectedAdjRoad = this.getAffectedAdjRoad(eaObj, event);

			if (affectedAdjRoad != null && dataConfig.getTable(19).containsValue(affectedAdjRoad)) {
				Vector tidListForEA = retrieveAffectedTIDListForEA(event, eaObj);
				if (tidListForEA != null) {
					listBeyond.addAll(tidListForEA);
				}
				refCnRoad = eaObj;
				nextCnScaleRefPt = scaleRefPt;
			}
		}

		if (listBeyond == null || listBeyond.size() <= 0) {
			return;
		}

		int scaleRefPt = (int) (refCnRoad.getRefPoint() * scaleFactor);
		String zoneType = getEaZoneTypeExtended(scaleRefPt, event);
		int zoneTypeCode = getEaZoneTypeCode(zoneType);
		for (int i = 0; i < listBeyond.size(); i++) {
			ITIPSignInfo ref = (ITIPSignInfo) (listBeyond.get(i));
			Iterator iterator = this.affectedTID.iterator();
			while (iterator.hasNext()) {
				ITIPSignInfo eqt = (ITIPSignInfo) iterator.next();
				if (ref.equals(eqt) && ref.getDistFromCnRoad() < eqt.getDistFromCnRoad()) {
					// only update if the new CN/LR road is getting closer to the equipment
					LOG.debug("updateTIDBeyondLastCN::Updated Eqt [EqtType=" + eqt.getEqtCtrlType() + " EqtId="
							+ eqt.getEqtSiteID() + "], OrigZoneTypeCode=" + eqt.getZoneTypeCode() + " NewZoneTypeCode="
							+ zoneTypeCode);
					eqt.setEACRefKmMark(refCnRoad.getRefPoint());
					eqt.setZoneType(zoneType);
					eqt.setZoneTypeCode(zoneTypeCode);
				}
			}
		}
	}

	/**
	 * Retrieve an EA Road Config
	 * To search also with EAC ID (Location ID), in example for "Ang Mo Kio Avenue 1" it exists in both eac 52 and 53
	 * 
	 * @return EA Road Config
	 */
	private final EaRoadConfig getEaRoadConfig(String roadname, String objectType, String eacId) {
		final String eaRdConfStr = StringUtils.upperCase(roadname) + "|1|" + objectType;
		final String eaRdConfStr_2 = StringUtils.upperCase(roadname) + "|2|" + objectType;

		// Search with location id
		final String eaRdConfStrLoc = eaRdConfStr + "|" + eacId;
		final String eaRdConfStrLoc_2 = eaRdConfStr_2 + "|" + eacId;

		// If not found, search for normal
		EaRoadConfig eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfig().get(eaRdConfStrLoc);

		if (eaRdConf == null) {
			eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfig().get(eaRdConfStr);
		}
		
		if (eaRdConf == null) {
			eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfig().get(eaRdConfStrLoc_2);
		}
		
		if (eaRdConf == null) {
			eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfig().get(eaRdConfStr_2);
		}

		return eaRdConf;
	}

	/**
	 * Get Affected Adjacent Road Name
	 * 
	 * @return the affected adjacent road name
	 */
	private String getAffectedAdjRoad(EaObject eaObj, TEMEventDetail event) {

		final EaRoadConfig eaRdConf = getEaRoadConfig(eaObj.getObjectName(), eaObj.getObjectType(),
				eaObj.getLocationId());

		int dirCn = eaRdConf.getOriginName().equals(event.getEaId()) ? 2 : 1;
		String affectedAdjRoad = dirCn == 1 ? eaRdConf.getOriginName() : eaRdConf.getDirName();

		return affectedAdjRoad;
	}

	private void setAffectedCNAvmsList(EaObject eaObj, TEMEventDetail event) throws TEMException {
		LOG.debug("Entering setAffectedCNAvmsList.");

		Vector eqtOnCn = new Vector();
		Vector upstreamAvms = new Vector();
		Vector directCnLrAvms = new Vector();

		EaRoadConfig eaRdConf = getRoadConfig(eaObj);

		TEMEventDetail tempEvent = null;

		// LOG.debug("1111_eaRdConf= " + eaRdConf);
		int dirCn = eaRdConf.getOriginName().equals(event.getEaId()) ? 2 : 1;

		// if connecting to the same EAC, dir is the direction of EAC
		if (eaRdConf.getOriginName().equals(eaRdConf.getDirName()) && eaRdConf.getOriginName().equals(event.getEaId())) {
			dirCn = event.getDir();
		}

		float kmMark = dirCn == 1 ? eaRdConf.getEndKm() : 0;

		tempEvent = new TEMEventDetail(event);

		tempEvent.setRoadName(eaObj.getObjectName());
		tempEvent.setEaId(event.getEaId());
		tempEvent.setDir(dirCn);
		tempEvent.setDnPointKm(kmMark);
		tempEvent.setUpPointKm(kmMark);
		tempEvent.setLocDetail(eaObj.getObjectId());

		int scaleRefPt = (int) (eaObj.getRefPoint() * scaleFactor);
		String zoneType = getEaZoneType(scaleRefPt, event);
		int zoneTypeCode = getEaZoneTypeCode(zoneType) + 410;
		zoneType = zoneType + " - CN";
		
		// --------------------------------------
		// get the affected eqt on the CN itself
		// --------------------------------------
		// Modified by Tian He, 17/12/2014
		// 		Because road name of connecting road is not unique, therefore, 
		// 		if we simply use the road name to find the equipment, it might 
		// 		fetch equipment on others roads with the same name.
		String roadName = eaObj.getObjectName();
		float refPoint = kmMark;
		boolean CNLRNameisUnique = EaObject.isUniqueCNLRRoadName(this.dataSource, roadName);
		
		if(!CNLRNameisUnique) {
			eqtOnCn = EaObject.getAffectedEqtOnCnLrbyRoadID(this.dataSource, new EaObjectSelection(), true, refPoint, dirCn,
					roadName, eaRdConf.getRoadId());
		}
		else {
			eqtOnCn = EaObject.getAffectedEqtOnCnLr(this.dataSource, new EaObjectSelection(), true, refPoint, dirCn,
					roadName);
		}

		EaObject eaObjCnLr = null;
		for (int i = 0; i < eqtOnCn.size(); i++) {
			eaObjCnLr = (EaObject) eqtOnCn.get(i);

			addToAffectedAvmsList(tempEvent, eaObjCnLr, zoneType, zoneTypeCode, eaObjCnLr.getDir());
		}

		// clear the vectors
		eqtOnCn.clear();
		upstreamAvms.clear();
		directCnLrAvms.clear();

	}

	private EaRoadConfig getRoadConfig(EaObject eaObj) {
		EaRoadConfig eaRdConf = null;
		// Modified by Tian He, 17/12/2014
		// Because road name of connecting road is not unique, therefore,
		// if we simply use the road name to find the equipment, it might
		// fetch equipment on others roads with the same name.
		
		boolean isValidLocDetail = !StringUtil.isNullOrEmpty(eaObj
				.getObjectId());
		if (isValidLocDetail) {
			//Added by Su @20170116 IR804879, pass parameter eaObj.getObjectName()
			//cos some of the road have Duplicate  "RoadId|roadType|direction"
			String accessKeyDir0 = DataConfig.getEACRoadConfigRoadIDKey(
					eaObj.getObjectId(), eaObj.getObjectType(), "0",eaObj.getObjectName().toUpperCase());
			
			String accessKeyDir1 = DataConfig.getEACRoadConfigRoadIDKey(
					eaObj.getObjectId(), eaObj.getObjectType(), "1",eaObj.getObjectName().toUpperCase());
			
			String accessKeyDir2 = DataConfig.getEACRoadConfigRoadIDKey(
					eaObj.getObjectId(), eaObj.getObjectType(), "2",eaObj.getObjectName().toUpperCase());
			
			eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfig().get(
					accessKeyDir0);
			if (eaRdConf == null) {
				eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfig().get(
						accessKeyDir1);
			}
			if (eaRdConf == null) {
				eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfig().get(
						accessKeyDir2);
			}

		}

		if (eaRdConf == null) {
			// create a dummy connecting road event to get the AER on Cn and
			// associated EAC
			eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfig().get(
					StringUtils.upperCase(eaObj.getObjectName()) + "|1|"
							+ eaObj.getObjectType());
		}

		/**
		 * WangDa added to fix bug for single direction EAC(Shenton Way)
		 */
		if (eaRdConf == null) {
			eaRdConf = (EaRoadConfig) dataConfig.getEaRoadConfig().get(
					StringUtils.upperCase(eaObj.getObjectName()) + "|2|"
							+ eaObj.getObjectType());
		}
		return eaRdConf;
	}

	private void setAffectedTIDListForEA(TEMEventDetail event, EaObject eaObj) {
		LOG.debug("Entering setAffectedTIDListForEA. irid=" + event.getIrId() + " EaObjId=" + eaObj.getObjectId() + " EaObjName=" + eaObj.getObjectName());
		Vector ewayEqt = new Vector();

		// get the affected equipment in eway except for Heavy traffic event
		// without congestion
// TianHe Test Remove, because LTA want us to propose regardless Heavy Traffic without congestion also.
//		if (event.getType() != EventType.HEAVY_TRAFFIC || event.getCongtStatus() != 0) {
			ewayEqt = getTIDforEA(event, eaObj);
			this.affectedTID.addAll(ewayEqt);
//		}
		}

	/**
	 * To retrieve the affected TIP caused by the road merging segment
	 * 
	 * @param event
	 */
	private void setAffectedTIPListForRoadMerging(TEMEventDetail event) {
		LOG.debug("Entering setAffectedTIPListForRoadMerging. irid=" + event.getIrId());
		Vector ewayEqt = new Vector();

		// get the affected equipment in eway except for Heavy traffic event without congestion
// TianHe Test Remove, because LTA want us to propose regardless Heavy Traffic without congestion also.
//		if (event.getType() != EventType.HEAVY_TRAFFIC || event.getCongtStatus() != 0) {

			DBConnect dbconnLive = null;
			OracleResultSet resultSet = null;

			try {
				dbconnLive = establishLiveConnection();

				final StringBuffer sqlStr = new StringBuffer(
						"SELECT A.OBJ_ID, A.OBJ_TYPE, A.OBJ_NAME, A.OBJ_SHORT_NAME, A.OBJ_LOCATION_ID, A.REF_POINT, A.LOC_CODE, A.LOC_TYPE, A.DIR, A.INHIBITION, A.ASSOC_REF_POINT, A.ASSOC_REF_ROAD, A.PRIORITY_DIR ");
				sqlStr.append("FROM EAC_OBJECT_LAYOUT A, EAC_OBJECT_LAYOUT B, EAC_ROAD_CONFIG C ");
				sqlStr.append("WHERE A.DIR=B.DIR AND A.LOC_TYPE=B.LOC_TYPE AND A.LOC_CODE=B.LOC_CODE AND A.OBJ_LOCATION_ID=B.OBJ_LOCATION_ID AND A.REF_POINT=B.REF_POINT ");
				sqlStr.append(" AND C.ROAD_ID = B.OBJ_ID AND " + (event.getDir()==2?"C.DIR_NAME = B.OBJ_LOCATION_ID ":"C.ORIGIN_NAME = B.OBJ_LOCATION_ID"));
				sqlStr.append("AND A.OBJ_ID != B.OBJ_ID AND B.OBJ_ID='" + event.getLocDetail()
						+ "' AND B.LOC_TYPE='" + event.getLocType()
						+ "' AND B.LOC_CODE= '" + event.getLocCode() + "' AND B.OBJ_LOCATION_ID = '" + event.getEaId()
						+ "' ");
				LOG.debug("setAffectedTIPListForRoadMerging query=" + sqlStr);

				resultSet = dbconnLive.executeQuery(sqlStr.toString());
				while (resultSet.next()) {
					final String eaObjId = resultSet.getString(1);
					final String eaObjLocationId = resultSet.getString(5);

					// get the eac_object_layout info of the CN
					EaObject eaObj = EaObject.loadObject(this.dataSource, new EaObjectSelection(), false, eaObjId,
							eaObjLocationId);

					if (eaObj != null) {

						// Added by Tian He @ 2015/07/07 
						// Due to the fact that not all the direct connected CN/LR should be checked 
						// (Direction is total opposite and not possible to affect the other side.)
						// I created a DB table "EAC_DIRECT_CNLR_EXCEPTION" to record down the exceptional case..
						// Here, we check whether the current object should be excluded with the DB Table.
						boolean isExceptedDirectCNLR = checkIsExceptedDirectCNLR(event, eaObj);
						if(isExceptedDirectCNLR){
							// Should be excluded... Don'tfurther process...
							continue;
						}
						
						ewayEqt = getTIDforEA(event, eaObj);

						for (int i = 0; i < ewayEqt.size(); i++) {
							Object obj = (Object) ewayEqt.get(i);
							if (obj instanceof TIPSignDetail) {
								TIPSignDetail target = (TIPSignDetail) obj;

								boolean found = false;
								for (int j = 0; j < this.affectedTID.size(); j++) {
									Object obj1 = (Object) this.affectedTID.get(j);

									// Check if the vms affected by the road merging is not in the list
									if (obj1 instanceof TIPSignDetail) {
										TIPSignDetail source = (TIPSignDetail) obj1;
										if (source.getEqtSiteID().equalsIgnoreCase(target.getEqtSiteID())) {
											found = true;
										}
									}
								}

								if (!found) {
									LOG.debug("Add TIP# " + target.getEqtSiteID());
									this.affectedTID.add(target);
								}
							}
						}
					}
				}

			} catch (final SQLException sqle) {
				LOG.error("SQLException in setAffectedTIPListForRoadMerging: " + sqle.getMessage());
			} finally {
				try {

					if (resultSet != null) {
						resultSet.close();
					}

					endLiveConnection(dbconnLive);
				} catch (final SQLException sqle) {
					LOG.error("SQLException in setAffectedTIPListForRoadMerging: " + sqle.getMessage());
				}
			}
//		}
		}

	private boolean checkIsExceptedDirectCNLR(TEMEventDetail CNLR_Event,
			EaObject CNLR_Object) {
		// Safety Check
		boolean invalidInput = CNLR_Event == null || CNLR_Object == null;
		if (invalidInput) {
			return false;
		}

		boolean notCNLREvent = !(CNLR_Event.getLocType() == DataConfig.LOC_TYPE_EA && (CNLR_Event
				.getLocCode() == 1 || CNLR_Event.getLocCode() == 2));
		boolean notCNLRObject = !(CNLR_Object.getObjectId().startsWith("cn") || CNLR_Object
				.getObjectId().startsWith("lr"));
		if (notCNLREvent || notCNLRObject) {
			return false;
		}

		boolean result = false;
		DBConnect dbconnLive = null;
		OracleResultSet resultSet = null;

		try {
			dbconnLive = establishLiveConnection();
			
			StringBuilder sqlStr = new StringBuilder();
			sqlStr.append("SELECT COUNT(*) AS EXCEPTION_RECORDS FROM DBO.EAC_DIRECT_CNLR_EXCEPTION WHERE ");
			sqlStr.append("ORIGINAL_CNLR_ID = '" + CNLR_Event.getLocDetail() + "'");
			sqlStr.append(" AND ");
			sqlStr.append("ORIGINAL_CNLR_DIR = " + CNLR_Event.getDir());
			sqlStr.append(" AND ");
			sqlStr.append("EXCEPTING_CNLR_ID = '" + CNLR_Object.getObjectId() + "'");
			sqlStr.append(" AND ");
			sqlStr.append("EXCEPTING_CNLR_DIR in (0,  " + CNLR_Object.getDir() + ")");
			
			LOG.info("checkIsExceptedDirectCNLR:: SQL=" + sqlStr.toString());
			
			resultSet = dbconnLive.executeQuery(sqlStr.toString());
			
			if(resultSet.next()){
				result = resultSet.getInt("EXCEPTION_RECORDS")!=0;
			}
			
			LOG.info("checkIsExceptedDirectCNLR:: Result is " + result);

		} catch (final SQLException sqle) {
			LOG.error("SQLException in setAffectedTIPListForRoadMerging: "
					+ sqle.getMessage());
		} finally {
			try {

				if (resultSet != null) {
					resultSet.close();
				}

				endLiveConnection(dbconnLive);
			} catch (final SQLException sqle) {
				LOG.error("SQLException in setAffectedTIPListForRoadMerging: "
						+ sqle.getMessage());
			}
		}

		return result;
	}

	private Vector retrieveAffectedTIDListForEA(TEMEventDetail event, EaObject eaObj) {
		LOG.debug("Entering retrieveAffectedTIDListForEA.");

		// get the affected equipment in eway except for Heavy traffic event
		// without congestion
		if (event.getType() != EventType.HEAVY_TRAFFIC || event.getCongtStatus() != 0) {
			Vector ewayEqt = new Vector();
			ewayEqt = getTIDforEA(event, eaObj);
			return ewayEqt;
		}

		return null;
	}

	private String getEaZoneTypeExtended(int scaleRefPt, TEMEvent event) {
		String zoneType = this.getEaZoneType(scaleRefPt, event);

		if ("".equals(zoneType)) {
			return GUIDE_ZONE;
		} else {
			return zoneType;
		}
	}

	private String getEaZoneType(int scaleRefPt, TEMEvent event) {
		String zoneType = "";
		if (event.getDir() == 1) {
			if (scaleRefPt >= this.eaEndOfAZScaled) {
				zoneType = ALERT_ZONE;
			} else if ((this.eaEndOfJZScaled != -1 && scaleRefPt < this.eaEndOfAZScaled && scaleRefPt >= eaEndOfJZScaled)
					|| (this.eaEndOfJZScaled == -1 && this.eaEndOfGZScaled == -1 && this.eaEndOfAZScaled != -1
							&& event.getCongtStatus() == 1
							&& event.getEwayCongtEndPointKm() * scaleFactor < this.eaEndOfAZScaled && scaleRefPt < this.eaEndOfAZScaled)) {
				zoneType = JAM_ZONE;
			} else if ((this.eaEndOfGZScaled != -1 && this.eaEndOfJZScaled != -1 && scaleRefPt < this.eaEndOfJZScaled && scaleRefPt >= eaEndOfGZScaled)
					|| (this.eaEndOfGZScaled != -1 && this.eaEndOfJZScaled == -1 && scaleRefPt >= eaEndOfGZScaled)
					|| (this.eaEndOfGZScaled == -1 && this.eaEndOfAZScaled != -1 && scaleRefPt < this.eaEndOfAZScaled)) {
				zoneType = GUIDE_ZONE;
			}
		} else {
			if (this.eaEndOfAZScaled == -1 || scaleRefPt <= this.eaEndOfAZScaled) {
				zoneType = ALERT_ZONE;
			} else if ((this.eaEndOfJZScaled != -1 && scaleRefPt > this.eaEndOfAZScaled && scaleRefPt <= this.eaEndOfJZScaled)
					|| (this.eaEndOfJZScaled == -1 && this.eaEndOfGZScaled == -1 && this.eaEndOfAZScaled != -1
							&& event.getCongtStatus() == 1
							&& event.getEwayCongtEndPointKm() * scaleFactor > this.eaEndOfAZScaled && scaleRefPt > this.eaEndOfAZScaled)) {
				zoneType = JAM_ZONE;
			} else if ((this.eaEndOfGZScaled != -1 && scaleRefPt > this.eaEndOfJZScaled && scaleRefPt <= this.eaEndOfGZScaled)
					|| (this.eaEndOfGZScaled != -1 && this.eaEndOfJZScaled == -1 && scaleRefPt <= eaEndOfGZScaled)
					|| (this.eaEndOfGZScaled == -1 && this.eaEndOfAZScaled != -1 && scaleRefPt > this.eaEndOfAZScaled)) {
				zoneType = GUIDE_ZONE;
			}
		}

		return zoneType;
	}

	private int getEaZoneTypeCode(String zoneTypeDesc) {
		int zoneCode = -99;
		if (zoneTypeDesc.equalsIgnoreCase(ALERT_ZONE)) {
			zoneCode = 1;
		} else if (zoneTypeDesc.equalsIgnoreCase(JAM_ZONE)) {
			zoneCode = 2;
		} else if (zoneTypeDesc.equalsIgnoreCase(GUIDE_ZONE)) {
			zoneCode = 3;
		} else if (zoneTypeDesc.equalsIgnoreCase(ADJ_GUIDE_ZONE)) {
			zoneCode = 4;
		} else if (zoneTypeDesc.equalsIgnoreCase(DIRECT_CN_LR)) {
			zoneCode = 8;
		}

		return zoneCode;
	}

	private void addToAffectedAvmsList(TEMEventDetail event, EaObject eaObj) {

		// LOG.debug("addToAffectedAvmsList");

		int scaleRefPt = (int) (eaObj.getRefPoint() * scaleFactor);
		String zoneType = getEaZoneType(scaleRefPt, event);
		int zoneTypeCode = getEaZoneTypeCode(zoneType);

		addToAffectedAvmsList(event, eaObj, zoneType, zoneTypeCode, eaObj.getDir());

	}

	// YL new added
	private void addToAffectedFmsList(TEMEventDetail event, EaObject eaObj) throws SQLException {

		LOG.debug("addToAffectedFmsList");

		int scaleRefPt = (int) (eaObj.getRefPoint() * scaleFactor);
		String zoneType = getEaZoneType(scaleRefPt, event);
		int zoneTypeCode = getEaZoneTypeCode(zoneType);

		if (this.eaEndOfGZScaled == -1) {
			setEaAerZones(event, eaObj);
		}

		LOG.debug("123this.eaEndOfGZScaled= " + this.eaEndOfGZScaled);

		LOG.debug("event.getDir()= " + event.getDir());
		LOG.debug("event.getRoadName()= " + event.getRoadName());

	}

	private void addToAffectedAvmsList(TEMEventDetail event, EaObject eaObj, String zoneType, int zoneTypeCode, int dir) {

		//natChangesDev
		 LOG.debug("natChangesDev:: addToAffectedAvmsListMethod");

		String objType = eaObj.getObjectType();

		if (objType.equalsIgnoreCase(EquipmentType.RVMS)) {
			RVMSDetail rvms = new RVMSDetail(eaObj.getObjectId(), eaObj.getLocCode(), eaObj.getRefPoint(), zoneType,
					zoneTypeCode, dir);

			if (this.affectedAVMS == null) {
				this.affectedAVMS = new Vector();
			}

			this.affectedAVMS.addElement(rvms);

			// LOG.debug("yl2222_event.getLocDetail= " + event.getLocDetail());
			// LOG.debug("yl2222_event.eaObj.getObjectId= " +
			// eaObj.getObjectId());

			if (event.getLocDetail().equals("eaent_sspupppayalebar1") && (!eaObj.getObjectId().equals("RVMS_511508"))) {
				this.affectedAVMS.removeElement(rvms);
			}

			if (event.getLocDetail().equals("lr_upppayalebar1")
					&& ((!eaObj.getObjectId().equals("RVMS_511007") || (!eaObj.getObjectId().equals("RVMS_511008"))))) {
				this.affectedAVMS.removeElement(rvms);
			}

			if (event.getLocDetail().equals("cn_whitley (53)") && (!eaObj.getObjectId().equals("RVMS_531005"))) {
				this.affectedAVMS.removeElement(rvms);
			}

			if (event.getLocDetail().equals("eaexi_tutyckrd")) {
				// LOG.debug("yl1111_eaObj= " + eaObj);
			}

			if (event.getLocDetail().equals("eaent_sustampinesrd")) {
				this.affectedAVMS.removeElement(rvms);
			}

			if (event.getLocDetail().equals("eac_56") && event.getDir() == 2
					&& event.getLocCode() == LocationCode.EA_FLY_OVER && event.getDnPointKm() >= 2.03
					&& event.getDnPointKm() <= 7.21 && eaObj.getObjectId().equals("RVMS_561007")) {
				this.affectedAVMS.removeElement(rvms);
			}

			if (event.getLocDetail().equals("eac_56") && event.getDir() == 1
					&& event.getLocCode() == LocationCode.EA_FLY_OVER && event.getDnPointKm() >= 2.03
					&& event.getDnPointKm() <= 7.21 && eaObj.getObjectId().equals("RVMS_561004")) {
				this.affectedAVMS.removeElement(rvms);
			}

		} else if (objType.equalsIgnoreCase(EquipmentType.CVMS)) {
			CVMSDetail cvms = new CVMSDetail(eaObj.getObjectId(), eaObj.getLocCode(), eaObj.getRefPoint(), zoneType,
					zoneTypeCode, dir);

			if (this.affectedAVMS == null) {
				this.affectedAVMS = new Vector();
			}
			this.affectedAVMS.addElement(cvms);
		}
	}

	private void setAffectedAvmsList(TEMEventDetail event, Vector eaObj) {

		LOG.debug("setAffectedAvmsList");

		if (event.getLocDetail().equals("eaexi_tutyckrd")) {
			AVMSSign vid1 = new AVMSSign("RVMS_531003", 0, 9, "EAC", 4);
			vid1.setEqtCtrlType(EquipmentType.RVMS);
			this.affectedAVMS.addElement(vid1);
			LOG.debug("this.affectedAVMS= " + this.affectedAVMS);
		}

		// ---> Updated by Tian He on 2015/01/28
		// Updated with direction constraints because it doest not make sense to
		// propose on Direction 2 of this road. These eqts are too far from
		// direction 2.
		if (event.getLocDetail().equals("lr_upppayalebar1")
				&& event.getDir() == 1) {
			AVMSSign vid1 = new AVMSSign("RVMS_511007", 0, 9, "EAC", 1);
			AVMSSign vid2 = new AVMSSign("RVMS_511008", 0, 9, "EAC", 1);

			vid1.setEqtCtrlType(EquipmentType.RVMS);
			vid2.setEqtCtrlType(EquipmentType.RVMS);

			this.affectedAVMS.addElement(vid1);
			this.affectedAVMS.addElement(vid2);
		}

		// if (event.getLocDetail().equals("eaent_tutyckrd")){
		// // set the affected avms for the Slip road entrance to EAC
		// AVMSSign vid1 = new AVMSSign ("RVMS_531001", 0, 9, "EAC", 1);
		// vid1.setEqtCtrlType(EquipmentType.RVMS);
		// this.affectedAVMS.addElement(vid1);
		// }

		if (event.getLocDetail().equals("cn_whitley (53)")) {
			AVMSSign vid1 = new AVMSSign("RVMS_531005", 0, 5, "EAC", 4);
			vid1.setEqtCtrlType(EquipmentType.RVMS);
			this.affectedAVMS.addElement(vid1);
		}

		if (event.getLocDetail().equals("lr_paterson")) {
			// set the affected avms for the Slip road entrance to EAC
			AVMSSign vid1 = new AVMSSign("RVMS_541505", 0, 3, "EAC", 1);
			vid1.setEqtCtrlType(EquipmentType.RVMS);
			this.affectedAVMS.addElement(vid1);
		}

		if (event.getLocDetail().equals("cn_centralblvd (55)") || event.getLocDetail().equals("cn_marinablvd (55)")) {
			AVMSSign vid1 = new AVMSSign("RVMS_551001", 0, 1, "EAC", 1);
			vid1.setEqtCtrlType(EquipmentType.RVMS);
			this.affectedAVMS.addElement(vid1);
		}

		/**
		 * WangDa added for Pandan Circus for EA Phase 2
		 */
		LOG.info("eventShortRoadName is " + event.getShortRoadName());
		// Eqt update for Phase 2 Corr 56- Remove 561060, 561505, 561055
		if (event.getShortRoadName().equals("Pandan Circus")) {
			if (event.isTotalClosure()) {
				AVMSSign vid1 = new AVMSSign("RVMS_561063", 0, (float) 10.98, "EAC", 1);
				AVMSSign vid2 = new AVMSSign("RVMS_561062", 0, (float) 13.16, "EAC", 1);
				AVMSSign vid3 = new AVMSSign("RVMS_561066", 0, (float) 4.49, "EAC", 3);
				AVMSSign vid4 = new AVMSSign("RVMS_561065", 0, (float) 6.17, "EAC", 3);
				AVMSSign vid5 = new AVMSSign("RVMS_562002", 0, (float) 8.52, "EAC", 3);
				// AVMSSign vid6 = new AVMSSign("RVMS_561060", 0, (float) 17.56, "EAC", 3);
				AVMSSign vid7 = new AVMSSign("RVMS_561057", 0, (float) 18.99, "EAC", 3);
				// AVMSSign vid8 = new AVMSSign("RVMS_561055", 0, (float) 19.96, "EAC", 3);
				vid1.setEqtCtrlType(EquipmentType.RVMS);
				vid2.setEqtCtrlType(EquipmentType.RVMS);
				vid3.setEqtCtrlType(EquipmentType.RVMS);
				vid4.setEqtCtrlType(EquipmentType.RVMS);
				vid5.setEqtCtrlType(EquipmentType.RVMS);
				// vid6.setEqtCtrlType(EquipmentType.RVMS);
				vid7.setEqtCtrlType(EquipmentType.RVMS);
				// vid8.setEqtCtrlType(EquipmentType.RVMS);
				this.affectedAVMS.addElement(vid1);
				this.affectedAVMS.addElement(vid2);
				this.affectedAVMS.addElement(vid3);
				this.affectedAVMS.addElement(vid4);
				this.affectedAVMS.addElement(vid5);
				// this.affectedAVMS.addElement(vid6);
				this.affectedAVMS.addElement(vid7);
				// this.affectedAVMS.addElement(vid8);
			} else {
				AVMSSign vid1 = new AVMSSign("RVMS_561062", 0, (float) 13.16, "EAC", 1);
				AVMSSign vid2 = new AVMSSign("RVMS_561063", 0, (float) 10.98, "EAC", 1);
				AVMSSign vid3 = new AVMSSign("RVMS_562002", 0, (float) 8.52, "EAC", 3);
				// AVMSSign vid4 = new AVMSSign("RVMS_561060", 0, (float) 17.56, "EAC", 3);
				vid1.setEqtCtrlType(EquipmentType.RVMS);
				vid2.setEqtCtrlType(EquipmentType.RVMS);
				vid3.setEqtCtrlType(EquipmentType.RVMS);
				// vid4.setEqtCtrlType(EquipmentType.RVMS);
				this.affectedAVMS.addElement(vid1);
				this.affectedAVMS.addElement(vid2);
				this.affectedAVMS.addElement(vid3);
				// this.affectedAVMS.addElement(vid4);
			}
		}

		for (int i = 0; i < eaObj.size(); i++) {
			addToAffectedAvmsList(event, (EaObject) eaObj.get(i));
		}
	}

	private void setAffectedAvmsList(TEMEventDetail event, Vector eaObj, String zoneType, int zoneCode) {

		LOG.debug("setAffectedAvmsList");

		for (int i = 0; i < eaObj.size(); i++) {
			addToAffectedAvmsList(event, (EaObject) eaObj.get(i), zoneType, zoneCode,
					((EaObject) eaObj.get(i)).getDir());
		}
	}

	public final Vector getAllUpstreamEqtEA(final TEMEventDetail event) throws TEMException {

		// LOG.debug("getAllUpstreamEqtEA");

		Vector eacUpstreamEqt = new Vector();

		float refPoint = 0.0f;
		int dir = event.getDir();
		String eacId = event.getEaId();

		try {
			if (event.getLocCode() == LocationCode.EA_SLIP_RD_EXIT_FR_EAC) {
				refPoint = ((Float) dataConfig.getEaEntExiDesc().get(event.getLocDetail())).floatValue();
			} else if (event.getLocCode() == LocationCode.EA_FLY_OVER
					|| event.getLocCode() == LocationCode.EA_UNDERPASS) {
				refPoint = event.getDnPointKm();
				String rdType = event.getLocCode() == 6 ? "FO" : "UP";
				
				EaRoadConfig eaRdCf = getEACRoadConfigForFOUD(event, rdType);
				// Added by Tian He, 19/12/2014
				// We discovered that RoadName+Direction+FO is no longer the unique key.
				// Case: 2 Flyover on West Coast Highway are having the exact same information except km marking...
				// Therefore, smallest impact solution will be handling here manually to correct same RoadName+Direction+FO
				ArrayList duplicateRoadInfoList = new ArrayList(Arrays.asList(DUPLICATE_KEY_LIST.split(DELIMITOR_SAME_INFO_LIST)));
				boolean isFOKeyNotUnique = duplicateRoadInfoList.contains(eaRdCf.getRoadId());
				if(isFOKeyNotUnique)
				{
					String firstFo_RoadID ="";
					String secondFo_RoadID="";
					if(dir==1){
						 firstFo_RoadID = "ea_westcoasthwfoew";
						 secondFo_RoadID = "ea_westcoasthwfoew2";
					}else
					{
						 firstFo_RoadID = "ea_westcoasthwfowe";
						 secondFo_RoadID = "ea_westcoasthwfowe2";
					}
					//Since LocCode is either FO/UP already, asumming this is the IR for FO/UP (Original IR is created here.)
					
					float startPoint_firstFO = (float)2.03;
					float endPoint_firstFO = (float)7.73;
					float startPoint_secondFO = (float)9.55;
					float endPoint_secondFO = (float)10.12;
					
					// Case determination codes
					boolean isWestCoastHighway = eaRdCf.getRoadId().equalsIgnoreCase(firstFo_RoadID) || eaRdCf.getRoadId().equalsIgnoreCase(secondFo_RoadID);
					
					// Case processing codes
					if(isWestCoastHighway)
					{
						boolean isFirstFO = startPoint_firstFO <= event.getDnPointKm() && event.getDnPointKm() <= endPoint_firstFO;
						boolean isSecondFO = startPoint_secondFO <= event.getDnPointKm() && event.getDnPointKm() <= endPoint_secondFO;
						if (isFirstFO) {
							eaRdCf = new EaRoadConfig(
									eaRdCf.getEacId(),
									firstFo_RoadID, 
									eaRdCf.getRoadName(),
									eaRdCf.getRoadShortName(),
									startPoint_firstFO,
									endPoint_firstFO, 
									eaRdCf.getDir(),
									eaRdCf.getDirName(),
									eaRdCf.getOriginName(),
									eaRdCf.getRoadType());
						} else if (isSecondFO) {
							eaRdCf = new EaRoadConfig(
									eaRdCf.getEacId(),
									secondFo_RoadID, 
									eaRdCf.getRoadName(),
									eaRdCf.getRoadShortName(),
									startPoint_secondFO,
									endPoint_secondFO, 
									eaRdCf.getDir(),
									eaRdCf.getDirName(),
									eaRdCf.getOriginName(),
									eaRdCf.getRoadType());
						}
					}
				}
				
				if (eaRdCf != null) {
					if (event.getDir() == 1) {
						refPoint = eaRdCf.getStartKm();
					} else {
						refPoint = eaRdCf.getEndKm();
					}
				}
			} else {
				refPoint = event.getDnPointKm();
			}

			eacUpstreamEqt = EaObject.getAllUpstreamObj(this.dataSource, new EaObjectSelection(), true, refPoint, dir,
					eacId);
		} catch (SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}

		return eacUpstreamEqt;
	}
	
	private EaRoadConfig getEACRoadConfigForFOUD(final TEMEventDetail event, String rdType) {
		boolean hasDuplicatedName = DataConfig.specialCaseRoadName.contains(event.getRoadName().toUpperCase());
		EaRoadConfig eaRdCf = null;
		if(hasDuplicatedName) {
			String eacRoadConfigObjectID = getEacRoadConfigIDforFOUDbyKM(event.getRoadName(), event.getEaId(), event.getDir(), event.getDnPointKm(), rdType);
			String nonDuplicateKey = DataConfig.getSpecialCaseKey(eacRoadConfigObjectID, rdType, String.valueOf(event.getDir()), event.getRoadName().toUpperCase());
			eaRdCf = (EaRoadConfig) dataConfig.getEaRoadConfig().get(nonDuplicateKey);
		} else {
			
			eaRdCf = (EaRoadConfig) dataConfig.getEaRoadConfig().get(
					event.getRoadName().toUpperCase() + "|" + event.getDir() + "|" + rdType);
		}
		return eaRdCf;
	}
	
	public String getEacRoadConfigIDforFOUDbyKM(String roadName, String eacId, int dir, float kmMark, String roadType) {
		DBConnect dbconnLive = null;
		ResultSet resultSet = null;
		String eacRoadConfigID = null;
		try {
			dbconnLive = establishLiveConnection();

			String sqlStr = "select ROAD_ID from eac_road_config where upper(road_name)='"+roadName.toUpperCase()+"' and road_type='"+roadType+"' and EAC_ID='"+eacId+"' and start_km<"+kmMark+" and end_km>"+kmMark;
			resultSet = dbconnLive.executeQuery(sqlStr);
			if(resultSet.next()) {
				eacRoadConfigID = resultSet.getString("ROAD_ID");
			}
		} catch (Exception e) {
			LOG.error("Error encountered when quering EAC_ROAD_CONFIG", e);
		} finally {
			try {
			if (resultSet != null) {
				resultSet.close();
			}
			endLiveConnection(dbconnLive);
		} catch (final SQLException sqle) {
			LOG.error("SQLException in ObjectList: " + sqle.getMessage());
		}

		}
		return eacRoadConfigID;
	}

	public final Vector getUpstreamEqtEA(final String eacId, final int dir, final float refPoint, final int countAvms)
			throws TEMException {
		LOG.debug("getUpstreamEqtEA eacId[" + eacId + "], dir[" + dir + "], refPoint[" + refPoint + "], countAvms["
				+ countAvms + "]");

		Vector allEacUpstreamEqt = new Vector();
		Vector upstreamEqtEa = new Vector();

		try {
			allEacUpstreamEqt = EaObject.getAllUpstreamAvms(this.dataSource, new EaObjectSelection(), true, refPoint,
					dir, eacId);
		} catch (SQLException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}

		for (int i = 0; !allEacUpstreamEqt.isEmpty() && i < allEacUpstreamEqt.size() && i < countAvms; i++) {
			upstreamEqtEa.add(allEacUpstreamEqt.get(i));
		}
		return upstreamEqtEa;
	}

	private Hashtable getEqtList(Vector eqtList) {

		// LOG.debug("getEqtList");

		Hashtable htEqtDir = new Hashtable();

		if (eqtList == null) {
			return htEqtDir;
		}

		Vector listDir1 = new Vector();
		Vector listDir2 = new Vector();
		EwayObject objTemp = null;
		int dir = -1;

		for (int i = 0; i < eqtList.size(); i++) {
			objTemp = (EwayObject) eqtList.get(i);
			dir = objTemp.getDir();

			if (dir == 1) {
				listDir1.add(objTemp);
			} else {
				listDir2.add(objTemp);
			}
		}

		Object[] ewayObjArray = listDir1.toArray();
		List list1 = Arrays.asList(ewayObjArray);
		Collections.sort(list1, Collections.reverseOrder());

		ewayObjArray = listDir2.toArray();
		List list2 = Arrays.asList(ewayObjArray);
		Collections.sort(list2);

		if (!listDir1.isEmpty()) {
			htEqtDir.put("1", list1);
		}

		if (!listDir2.isEmpty()) {
			htEqtDir.put("2", list2);
		}

		return htEqtDir;
	}

	/**
	 * Retrieve the affected TID/TIPs based on the EA connecting road
	 * 
	 * @param event
	 *            - the event
	 * @param theCnRoad
	 *            - the EA connecting road object
	 * @return affected TIDs
	 */
	private final Vector getTIDforEA(final TEMEventDetail event, EaObject theCnRoad) {
		// LOG.debug("getTIDforEA");

		Vector eqtList = new Vector();
		Vector tidList = new Vector();

		try {
			int scaleRefPt = (int) (theCnRoad.getRefPoint() * scaleFactor);
			String zoneType = getEaZoneType(scaleRefPt, event);
			int zoneTypeCode = getEaZoneTypeCode(zoneType);

			ArrayList arrListExi = new ArrayList();

			// extract the exits
			String assoRefPoint = theCnRoad.getAssociatedRefPoint();
			if (assoRefPoint != null) {
				final StringTokenizer listEntExi = new StringTokenizer(assoRefPoint, Action.DELIMETER);
				final int numTokens = listEntExi.countTokens();

				for (int i = 0; i < numTokens; i++) {
					String theTokenValue = listEntExi.nextToken();

					if (theTokenValue.indexOf("ccexi") > -1) {
						arrListExi.add(theTokenValue);
					}
				}
			}

			// YL
			//LOG.trace("yl3333_arrListExi.size()= " + arrListExi.size());

			Hashtable hEqtsPerDirection = null;
			Vector exitKmMarkObj = new Vector();
			float exitKmMark = 0f;
			for (int i = 0; i < arrListExi.size(); i++) {
				eqtList = EwayObject.getAffectedTIDforEa(this.dataSource, new EaObjectSelection(), true,
						(String) arrListExi.get(i), exitKmMarkObj);
				LOG.debug("get exits for affected eway: " + (String) arrListExi.get(i));
				// check if the exit is accessible by the 2 directions on Eway
				// (i.e. ccexi_piestevens)

				if (exitKmMarkObj != null && exitKmMarkObj.size()!=0) {
					Object obj = exitKmMarkObj.get(0);
					Float container = (Float) obj;
					exitKmMark = container.floatValue();
				}

				hEqtsPerDirection = getEqtList(eqtList);

				if (!hEqtsPerDirection.isEmpty()) {
					List list;
					Enumeration keys = hEqtsPerDirection.keys();

					while (keys.hasMoreElements()) {
						boolean hasExit = false;
						int tidCount = 0;
						int exitCount = 0;

						list = (List) hEqtsPerDirection.get(keys.nextElement());

						for (int j = 0; j < list.size(); j++) {
							EwayObject obj = (EwayObject) list.get(j);

							if ("EXI".equalsIgnoreCase(obj.getObjType())) {
								exitCount++;
								LOG.debug("EA IR affects Eway - Dir " + obj.getDir() + " - Affected exit #" + exitCount
										+ ": " + obj.getObjID());

								if (exitCount == TEMPpty.eaAdjEwayExitCount) {
									hasExit = true;
								}

								setAffectedEqtEwayGlide(obj.getDir(), obj.getRoadName(), obj.getRefPoint(), TEMPpty.eaAdjEwayExitCount);
							}

							final String type = obj.getObjType();
							int isWithinQ = 0;

							if (EquipmentType.TID.equals(type)) {
								if (event.getCongtStatus() == 1 && isWithinQueue(event, theCnRoad.getRefPoint())) {
									isWithinQ = 1;
								}

								if (!TEMPpty.disabledExistingVMS) {
									tidCount++;

									final ITIPSignInfo tid = new TIDSignDetail(obj.getObjID());
									tid.setKmMark(obj.getRefPoint());
									tid.setEACRefKmMark(theCnRoad.getRefPoint());
									tid.setEwayCnRoadKmMark(exitKmMark);
									tid.setZoneType(zoneType);
									tid.setZoneTypeCode(zoneTypeCode);
									tidList.add(tid);
								}

								LOG.debug("EA IR affects Eway - Dir " + obj.getDir() + " - Affected TID/TIP = "
										+ obj.getObjID());
							} else if (EquipmentType.TIP.equals(type)) {
								if (event.getCongtStatus() == 1 && isWithinQueue(event, theCnRoad.getRefPoint())) {
									isWithinQ = 1;
								}

								if (!Config.isEwayForNewVMSDisabled(event.getRoadName())) {
									tidCount++;

									// Full Graphic
									final ITIPSignInfo tip = new TIPSignDetail(obj.getObjID());
									tip.setKmMark(obj.getRefPoint());
									tip.setEACRefKmMark(theCnRoad.getRefPoint());
									tip.setEwayCnRoadKmMark(exitKmMark);
									tip.setZoneType(zoneType);
									tip.setZoneTypeCode(zoneTypeCode);
									tip.setWithinQ(isWithinQ);
									tidList.add(tip);
								}

								LOG.debug("EA IR affects Eway - Dir " + obj.getDir() + " - Affected TID/TIP = "
										+ obj.getObjID());
							}

							if (hasExit && tidCount > (TEMPpty.eaAdjEwayTidCount - 1)) {
								break;
							}
						}
					}
				}
			} // end loop on exits
		} catch (Exception exc) {
			LOG.error("Exception caught when getting TID for EA IR: " + exc.getMessage(), exc);
		}
		return tidList;
	}

	/**
	 * Retrieve the affected TID/TIPs based on EWAY direct exit
	 * 
	 * @param event
	 *            - the event detail
	 * @param exitName
	 *            - the eway direct exit name
	 * @return affected TID/TIPs
	 */
	private final Vector getEwayDirectExitTIDforEA(final TEMEventDetail event, String directExitName) {
		LOG.debug("Entering getEwayDirectExitTIDforEA.");

		Vector eqtList = new Vector();
		Vector tidList = new Vector();

		if (this.dataSource == null) {
			this.dataSource = (new DbSource()).getDbSource();
		}

		try {
			if (!this.dataSource.isConnected()) {
				this.dataSource.connect();
			}

			Hashtable hEqtsPerDirection = null;
			eqtList = EwayObject.getAffectedTIDforEa(this.dataSource, new EaObjectSelection(), true, directExitName);

			// check if the exit is accessible by the 2 directions on Eway
			// (i.e. ccexi_piestevens)

			hEqtsPerDirection = getEqtList(eqtList);
			if (!hEqtsPerDirection.isEmpty()) {
				List list = null;
				Enumeration keys = hEqtsPerDirection.keys();

				while (keys.hasMoreElements()) {
					boolean hasExit = false;
					int tidCount = 0;
					int exitCount = 0;

					list = (List) hEqtsPerDirection.get(keys.nextElement());

					for (int j = 0; j < list.size(); j++) {
						EwayObject obj = (EwayObject) list.get(j);

						if ("EXI".equalsIgnoreCase(obj.getObjType())) {
							exitCount++;
							LOG.debug("EA IR affects Eway Direct Exit - Dir " + obj.getDir() + " - Affected exit #"
									+ exitCount + ": " + obj.getObjID());

							if (exitCount == TEMPpty.eaAdjEwayExitCount) {
								hasExit = true;
							}
						}

						if (EquipmentType.TID.equals(obj.getObjType())) {
							if (!TEMPpty.disabledExistingVMS) {
								tidCount++;
								LOG.debug("EA IR affects Eway - Dir " + obj.getDir() + " - Affected TID/TIP direct exit = "
										+ obj.getObjID() + ", TID/TIP count = " + tidCount + ", EaAdjEwayTID/TIPCount = " + TEMPpty.eaAdjEwayTidCount);

								final ITIPSignInfo tid = new TIDSignDetail(obj.getObjID());
								tid.setKmMark(obj.getRefPoint());
								tidList.add(tid);
							}
						} else if (EquipmentType.TIP.equals(obj.getObjType())) {
							if (!Config.isEwayForNewVMSDisabled(event.getRoadName())) {
								tidCount++;
								LOG.debug("EA IR affects Eway - Dir " + obj.getDir() + " - Affected TID/TIP direct exit = "
										+ obj.getObjID() + ", TID/TIP count = " + tidCount);

								// Full Graphic
								final ITIPSignInfo tip = new TIPSignDetail(obj.getObjID());
								tip.setKmMark(obj.getRefPoint());
								((TIPSignDetail) tip).setDirectExit(true);
								tidList.add(tip);
							}
						}

						if (hasExit && tidCount > (TEMPpty.eaAdjEwayTidCount - 1)) {
							break;
						}
					}
				}
			}

		} catch (Exception exc) {
			LOG.error("Exception caught on getEwayDirectExitTIDforEA : " + exc.getMessage(), exc);
		} finally {
			try {
				if (this.dataSource != null) {
					this.dataSource.disconnect();
				}
			} catch (final SQLException e) {
				LOG.error("SQLException caught: " + e.getMessage(), e);
			}
		}

		return tidList;
	}

	/**
	 * Retrieve the affected AVMS on leading road
	 * 
	 * @param event
	 *            - the event
	 * @param eaObj
	 *            - the EA object
	 * 
	 * @return affected AVMS
	 */
	private final Vector getAvmsOnLr(final TEMEventDetail event, EaObject eaObj) throws TEMException, SQLException {
		LOG.debug("Entering getAvmsOnLr");

		Vector lrEqt = new Vector();

		try {
			/*EaRoadConfig eaRdConf2 = (EaRoadConfig) dataConfig.getEaRoadConfig().get(
					StringUtils.upperCase(eaObj.getObjectName()) + "|1|" + eaObj.getObjectType());
			// Added by Tian He to prevent null pointer exceptions.
			if (eaRdConf2 == null) {
				eaRdConf2 = (EaRoadConfig) dataConfig.getEaRoadConfig().get(
						StringUtils.upperCase(eaObj.getObjectName()) + "|2|" + eaObj.getObjectType());
			}*/
			
			//Added by Su @20170615 
			//cos some of the road have Duplicate  "RoadId|roadType|direction|RoadName"
			String accessKeyDir0 = DataConfig.getEACRoadConfigRoadIDKey(
					eaObj.getObjectId(), eaObj.getObjectType(), "0",eaObj.getObjectName().toUpperCase());
			
			String accessKeyDir1 = DataConfig.getEACRoadConfigRoadIDKey(
					eaObj.getObjectId(), eaObj.getObjectType(), "1",eaObj.getObjectName().toUpperCase());
			
			String accessKeyDir2 = DataConfig.getEACRoadConfigRoadIDKey(
					eaObj.getObjectId(), eaObj.getObjectType(), "2",eaObj.getObjectName().toUpperCase());
			
			EaRoadConfig eaRdConf2 = (EaRoadConfig) dataConfig.getEaRoadConfig().get(
					accessKeyDir0);
			if (eaRdConf2 == null) {
				eaRdConf2 = (EaRoadConfig) dataConfig.getEaRoadConfig().get(
						accessKeyDir1);
			}
			if (eaRdConf2 == null) {
				eaRdConf2 = (EaRoadConfig) dataConfig.getEaRoadConfig().get(
						accessKeyDir2);
			}

			String origin = eaRdConf2.getOriginName();
			String dirName = eaRdConf2.getDirName();
			int dirAvmsLr = 0;

			if (origin != null && origin.equalsIgnoreCase(eaObj.getLocationId())) {
				dirAvmsLr = 2;
			}			

			if (dirName != null && dirName.equalsIgnoreCase(eaObj.getLocationId())) {
				dirAvmsLr = 1;
			}

			lrEqt = EaObject.getAllObjOnLr(this.dataSource, new EaObjectSelection(), true, eaObj.getObjectId(),
					dirAvmsLr);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		return lrEqt;
	}

	private void setEaAerZones(TEMEventDetail event, EaObject eaObj) throws SQLException {
		int zoneTypeCode_AdjoiningEAC_AlertZone = 411;
		int zoneTypeCode_AdjoiningEAC_JamZone = 412;
		int zoneTypeCode_AdjoiningEAC_GuideZone = 413;
		String zoneType_AdjoiningEAC = "EAC";
		boolean isEACMainCarriagewayEvent = (event.getLocCode() == 0 || event.getLocCode() == 3) && event.getLocType() == 3;

		int queue = (int) (event.getEwayCongtEndPointKm() * scaleFactor);

		int dir = event.getDir();
		int startOfAZ = (int) (event.getDnPointKm() * scaleFactor);

		if (event.getCongtStatus() == 0) {

			if (dir == 1) {
				// scenario 1 step 1: set the AZ first (2km upstream the event
				// location, configurable in the properties file)
				LOG.debug("1_1A_startOfAZ= " + startOfAZ);

				this.eaEndOfAZScaled = startOfAZ - TEMPpty.eaAlertZoneLength * scaleFactor;
				LOG.debug("1_1A_eaEndOfAZScaled= " + eaEndOfAZScaled);
				
				int zoneTypeCode = zoneTypeCode_AdjoiningEAC_AlertZone;
	
				if(isEACMainCarriagewayEvent){
					addEACAdjoiningEACEqt(event.getEaId(), dir, convertScaledKMBackToFloat(startOfAZ) , convertScaledKMBackToFloat(this.eaEndOfAZScaled), event.isTotalClosure(), zoneTypeCode, zoneType_AdjoiningEAC);
				}
				
			} else { // Dir is 2

				LOG.debug("1_2A_startOfAZ= " + startOfAZ);

				this.eaEndOfAZScaled = startOfAZ + TEMPpty.eaAlertZoneLength * scaleFactor;
				LOG.debug("1_2A_eaEndOfAZScaled= " + eaEndOfAZScaled);
				
				int zoneTypeCode = zoneTypeCode_AdjoiningEAC_AlertZone;

	
				if(isEACMainCarriagewayEvent){
					addEACAdjoiningEACEqt(event.getEaId(), dir, convertScaledKMBackToFloat(startOfAZ) , convertScaledKMBackToFloat(this.eaEndOfAZScaled), event.isTotalClosure(), zoneTypeCode, zoneType_AdjoiningEAC);
				}
			}

			// step 2: set the GZ
			gzVmsCount++;

			String getEndOfGZ = "";
			double getEndOfGZDouble = 0;

			if (dir == 1) {
				float endOfAZ = (event.getDnPointKm() - TEMPpty.eaAlertZoneLength);
				OracleResultSet resultSet0 = null;
				OracleResultSet resultSet = null;

				if (event.getMultiEventType() != 2) {
					this.setAzEnd(endOfAZ);
					this.setJzEnd(endOfAZ);

					LOG.debug("this.getAzEnd= " + this.getAzEnd());
					LOG.debug("this.getJzEnd= " + this.getJzEnd());

				} else {
					this.setAzEndEvent2(endOfAZ);
					this.setJzEndEvent2(endOfAZ);

					LOG.debug("this.getAzEndEvent2= " + this.getAzEndEvent2());
					LOG.debug("this.getJzEndEvent2= " + this.getJzEndEvent2());

				}

				DBConnect dbconnLive = null;
				try {
					dbconnLive = establishLiveConnection();

					String sqlStr0 = "SELECT COUNT(*) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 1 "
							+ "AND OBJ_LOCATION_ID = '" + event.getEaId() + "' AND OBJ_TYPE IN ('RVMS', 'CVMS') "
							+ "AND REF_POINT <" + endOfAZ;
					resultSet0 = dbconnLive.executeQuery(sqlStr0);

					if (resultSet0.next()) {
						if (resultSet0.getInt(1) == 0) {
							// no more avms after the AZ
							this.eaEndOfGZScaled = this.eaEndOfAZScaled;
							LOG.debug("1_1G_eaEndOfGZScaled0= " + this.eaEndOfGZScaled);
							getEndOfGZDouble = endOfAZ;
						} else {

							String sqlStr = "SELECT MAX(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 1 "
									+ "AND OBJ_LOCATION_ID = '" + event.getEaId()
									+ "' AND OBJ_TYPE IN ('RVMS', 'CVMS') " + "AND REF_POINT <" + endOfAZ;
							resultSet = dbconnLive.executeQuery(sqlStr);
							LOG.debug("1_1G_sqlstr= " + sqlStr);

							if (resultSet.next()) {
								getEndOfGZ = resultSet.getNUMBER(1).stringValue();
								getEndOfGZDouble = Double.parseDouble(getEndOfGZ);

								if (event.isTotalClosure()) {
									if (dir == 1) {
										this.eaEndOfGZScaled = (int) ((getEndOfGZDouble - TEMPpty.eaGuideZoneTotalClosure) * scaleFactor);
										LOG.debug("1_1G_eaEndOfGZScaled_totalClosure= " + this.eaEndOfGZScaled);
									} else { // dir = 2
										this.eaEndOfGZScaled = (int) ((getEndOfGZDouble + TEMPpty.eaGuideZoneTotalClosure) * scaleFactor);
										LOG.debug("1_1G_eaEndOfGZScaled_totalClosure= " + this.eaEndOfGZScaled);
									}
								} else {
									this.eaEndOfGZScaled = (int) ((getEndOfGZDouble - 0.01) * scaleFactor);
									LOG.debug("1_1G_eaEndOfGZScaled= " + this.eaEndOfGZScaled);
								}
							}
						}

					}

					if (event.isTotalClosure()) {
						if (event.getMultiEventType() != 2) {
							// LOG.debug("this.eaEndOfGZScaled= " + this.eaEndOfGZScaled);
							this.setGzEnd(getEndOfGZDouble - 0.01 - TEMPpty.eaGuideZoneTotalClosure);

							LOG.debug("this.getGzEnd= " + this.getGzEnd());
						} else {
							this.setGzEndEvent2(getEndOfGZDouble - 0.01 - TEMPpty.eaGuideZoneTotalClosure);
							LOG.debug("this.getGzEndEvent2= " + this.getGzEndEvent2());

						}
					} else {
						if (event.getMultiEventType() != 2) {
							// LOG.debug("this.eaEndOfGZScaled= " + this.eaEndOfGZScaled);
							this.setGzEnd(getEndOfGZDouble - 0.01);
							LOG.debug("this.getGzEnd= " + this.getGzEnd());

						} else {
							this.setGzEndEvent2(getEndOfGZDouble - 0.01);
							LOG.debug("this.getGzEndEvent2= " + this.getGzEndEvent2());
						}
					}

				} catch (final SQLException sqle) {
					LOG.error("SQLException in ObjectList: " + sqle.getMessage());
				} finally {
					try {
						if (resultSet != null) {
							resultSet.close();
						}
						if (resultSet0 != null) {
							resultSet0.close();
						}
						endLiveConnection(dbconnLive);
					} catch (final SQLException sqle) {
						LOG.error("SQLException in ObjectList: " + sqle.getMessage());
					}

				}

				int zoneTypeCode = zoneTypeCode_AdjoiningEAC_GuideZone;
	
				if(isEACMainCarriagewayEvent){
					addEACAdjoiningEACEqt(event.getEaId(), dir, convertScaledKMBackToFloat(eaEndOfAZScaled) , convertScaledKMBackToFloat(this.eaEndOfGZScaled) , event.isTotalClosure(), zoneTypeCode, zoneType_AdjoiningEAC);
				}

				// YL added for EAC affects WVT
				if (event.getRoadName().equalsIgnoreCase("Upper Serangoon Road")) {

					if (this.eaEndOfGZScaled < TEMPpty.WsvOnCor52Dir1UpKm * scaleFactor) {
						LOG.debug("TEMPpty.WsvOnCor52Dir1UpKm= " + TEMPpty.WsvOnCor52Dir1UpKm * scaleFactor);
						LOG.debug("----EAC activate WVT equipment----");

						// FMSSign vid1 = new FMSSign("EVMS_01_00002", EquipmentType.EVMS);
						FMSSign vid2 = new FMSSign("AVMS_01_00002", EquipmentType.AVMS);

						// this.affectedFMS.addElement(vid1);
						this.affectedFMS.addElement(vid2);

						// LOG.debug("affectedFMS_vid1= " +
						// vid1.getEqtSiteID());
						LOG.debug("affectedFMS_vid2= " + vid2.getEqtSiteID());
					}
					return;
				}

			}

			else { // DIR = 2

				float endOfAZ = (event.getDnPointKm() + TEMPpty.eaAlertZoneLength);

				if (event.getMultiEventType() != 2) {
					this.setAzEnd(endOfAZ);
					this.setJzEnd(endOfAZ);
					LOG.debug("this.getAzEnd= " + this.getAzEnd());
					LOG.debug("this.getJzEnd= " + this.getJzEnd());

				} else {
					this.setAzEndEvent2(endOfAZ);
					this.setJzEndEvent2(endOfAZ);

					LOG.debug("this.getAzEndEvent2= " + this.getAzEndEvent2());
					LOG.debug("this.getJzEndEvent2= " + this.getJzEndEvent2());

				}

				LOG.debug("2222_startOfAZ= " + startOfAZ);
				OracleResultSet resultSet0 = null;
				OracleResultSet resultSet = null;

				DBConnect dbconnLive = null;
				try {
					dbconnLive = establishLiveConnection();

					String sqlStr0 = "SELECT COUNT(*) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 2 "
							+ "AND OBJ_LOCATION_ID = '" + event.getEaId() + "' AND OBJ_TYPE IN ('RVMS', 'CVMS') "
							+ "AND REF_POINT >" + endOfAZ;
					resultSet0 = dbconnLive.executeQuery(sqlStr0);
					//LOG.debug("yl3333_sqlStr0= " + sqlStr0);

					if (resultSet0.next()) {
						if (resultSet0.getInt(1) == 0) {
							// no more avms after the AZ
							this.eaEndOfGZScaled = this.eaEndOfAZScaled;
							LOG.debug("1_2G_eaEndOfGZScaled0= " + this.eaEndOfGZScaled);
							getEndOfGZDouble = endOfAZ;

						} else {
							String sqlStr = "SELECT MIN(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 2 "
									+ "AND OBJ_LOCATION_ID = '" + event.getEaId()
									+ "' AND OBJ_TYPE IN ('RVMS', 'CVMS') " + "AND REF_POINT >" + endOfAZ;

							resultSet = dbconnLive.executeQuery(sqlStr);
							if (resultSet.next()) {
								getEndOfGZ = resultSet.getNUMBER(1).stringValue();
								getEndOfGZDouble = Double.parseDouble(getEndOfGZ) + 0.01;
								LOG.debug("getEndOfGZDouble= " + getEndOfGZDouble);
							}

							double eaEndOfGZScaledDouble = 0;

							if (event.isTotalClosure()) {
								if (dir == 1) {
									eaEndOfGZScaledDouble = (getEndOfGZDouble - TEMPpty.eaGuideZoneTotalClosure)
											* scaleFactor;
								} else { // dir = 2
									eaEndOfGZScaledDouble = (getEndOfGZDouble + TEMPpty.eaGuideZoneTotalClosure)
											* scaleFactor;
								}
							} else {
								eaEndOfGZScaledDouble = getEndOfGZDouble * scaleFactor;
							}

							LOG.debug("eaEndOfGZScaledDouble= " + eaEndOfGZScaledDouble);

							this.eaEndOfGZScaled = (int) eaEndOfGZScaledDouble;
							LOG.debug("1_2G_eaEndOfGZScaled= " + this.eaEndOfGZScaled);
						}
					}

					if (event.isTotalClosure()) {
						if (event.getMultiEventType() != 2) {
							LOG.debug("this.eaEndOfGZScaled= " + this.eaEndOfGZScaled);
							this.setGzEnd(getEndOfGZDouble + 0.01 + TEMPpty.eaGuideZoneTotalClosure);
							LOG.debug("this.getGzEnd= " + this.getGzEnd());
						} else {
							this.setGzEndEvent2(getEndOfGZDouble + 0.01 + TEMPpty.eaGuideZoneTotalClosure);
							LOG.debug("this.getGzEndEvent2= " + this.getGzEndEvent2());
						}
					} else {
						if (event.getMultiEventType() != 2) {
							LOG.debug("this.eaEndOfGZScaled= " + this.eaEndOfGZScaled);
							this.setGzEnd(getEndOfGZDouble + 0.01);
							LOG.debug("this.getGzEnd= " + this.getGzEnd());
						} else {
							this.setGzEndEvent2(getEndOfGZDouble + 0.01);
							LOG.debug("this.getGzEndEvent2= " + this.getGzEndEvent2());
						}
					}

				} catch (final SQLException sqle) {
					LOG.error("SQLException in ObjectList: " + sqle.getMessage());
				} finally {
					try {
						if (resultSet != null) {
							resultSet.close();
						}
						if (resultSet0 != null) {
							resultSet0.close();
						}
						endLiveConnection(dbconnLive);
					} catch (final SQLException sqle) {
						LOG.error("SQLException in ObjectList: " + sqle.getMessage());
					}
				}
				
				int zoneTypeCode = zoneTypeCode_AdjoiningEAC_GuideZone;
	
				if(isEACMainCarriagewayEvent){
					addEACAdjoiningEACEqt(event.getEaId(), dir, convertScaledKMBackToFloat(eaEndOfAZScaled) , convertScaledKMBackToFloat(this.eaEndOfGZScaled) , event.isTotalClosure(), zoneTypeCode, zoneType_AdjoiningEAC);
				}

				// EAC affects WVT
				if (event.getRoadName().equalsIgnoreCase("Bendemeer Road")
						|| event.getRoadName().equalsIgnoreCase("Jalan Besar")) {
					// && this.eaEndOfGZScaled > TEMPpty.WsvOnCor52Dir2UpKm *
					// scaleFactor ) {

					LOG.debug("TEMPpty.WsvOnCor52Dir2UpKm= " + TEMPpty.WsvOnCor52Dir2UpKm * scaleFactor);
					LOG.debug("----EAC activate WVT equipment----");

					// FMSSign vid1 = new FMSSign("EVMS_01_00501", EquipmentType.EVMS);
					// FMSSign vid2 = new FMSSign("EVMS_01_00001", EquipmentType.EVMS);
					FMSSign vid3 = new FMSSign("AVMS_01_00001", EquipmentType.AVMS);
					FMSSign vid4 = new FMSSign("AVMS_01_00003", EquipmentType.AVMS);
					FMSSign vid5 = new FMSSign("AVMS_01_00501", EquipmentType.AVMS);

					// this.affectedFMS.addElement(vid1);
					// this.affectedFMS.addElement(vid2);
					this.affectedFMS.addElement(vid3);
					this.affectedFMS.addElement(vid4);
					this.affectedFMS.addElement(vid5);

					// return;
				}

			}

		}

		else if (Math.abs((event.getDnPointKm() * scaleFactor) - queue) < (TEMPpty.eaMassJamLength * scaleFactor)) {

			LOG.debug("Scenario 1.5------- has queue, but queue length less than massive jam");

			// Scenario 1.5
			// Q length < EA massive jam length (2km, configurable in the
			// properties file)

			// step 1: set the AZ first (2km upstream the event location,
			// configurable in the properties file)
			// if (this.eaEndOfAZScaled == -1) {

			String getEndOfGZ = "";
			double getEndOfGZDouble = 0;

			if (dir == 1) {
				this.eaEndOfAZScaled = startOfAZ - TEMPpty.eaAlertZoneLength * scaleFactor;
				LOG.debug("2_1A_eaEndOfAZScaled= " + this.eaEndOfAZScaled);
				
				int zoneTypeCode = zoneTypeCode_AdjoiningEAC_AlertZone;
	
				if(isEACMainCarriagewayEvent){
					addEACAdjoiningEACEqt(event.getEaId(), dir, convertScaledKMBackToFloat(startOfAZ) , convertScaledKMBackToFloat(this.eaEndOfAZScaled), event.isTotalClosure(), zoneTypeCode, zoneType_AdjoiningEAC);
				}
			} else { // Dir is 2
				this.eaEndOfAZScaled = startOfAZ + TEMPpty.eaAlertZoneLength * scaleFactor;
				LOG.debug("2_2A_eaEndOfAZScaled= " + this.eaEndOfAZScaled);
				
				int zoneTypeCode = zoneTypeCode_AdjoiningEAC_AlertZone;
	
				if(isEACMainCarriagewayEvent){
					addEACAdjoiningEACEqt(event.getEaId(), dir, convertScaledKMBackToFloat(startOfAZ) , convertScaledKMBackToFloat(this.eaEndOfAZScaled), event.isTotalClosure(), zoneTypeCode, zoneType_AdjoiningEAC);
				}
			}

			// scenario 1.5 step 2: set the JZ

			int startOfJZ = this.eaEndOfAZScaled;

			if (dir == 1) {

				float endOfAZ = (event.getDnPointKm() - TEMPpty.eaAlertZoneLength);
				// LOG.debug("111_endOfAZ_float= " + endOfAZ);
				// LOG.debug("111_startOfJZ= " + startOfJZ);
				// LOG.debug("event.getEwayCongtEndPointKm()= " + event.getEwayCongtEndPointKm());

				if (event.getMultiEventType() != 2) {
					this.setAzEnd(endOfAZ);
					LOG.debug("this.getAzEnd= " + this.getAzEnd());

				} else {
					this.setAzEndEvent2(endOfAZ);
					LOG.debug("this.getAzEndEvent2= " + this.getAzEndEvent2());
				}

				DBConnect dbconnLive = null;
				OracleResultSet resultSet0 = null;
				OracleResultSet resultSet1 = null;
				OracleResultSet resultSet2 = null;

				try {
					dbconnLive = establishLiveConnection();

					String sqlStr0 = "SELECT COUNT(*) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 1 "
							+ "AND OBJ_LOCATION_ID = '" + event.getEaId() + "' AND OBJ_TYPE IN ('RVMS', 'CVMS') "
							+ "AND REF_POINT <" + endOfAZ;
					// LOG.debug("1.5_sqlStr0== " + sqlStr0);

					int count = 0;

					resultSet0 = dbconnLive.executeQuery(sqlStr0);
					if (resultSet0.next()) {
						count = resultSet0.getInt(1);
					}

					// LOG.debug("1.5_resultSet0.getInt(1)= " + resultSet0.getInt(1));
					if (count == 0) {
						// no more avms after the AZ
						this.eaEndOfJZScaled = this.eaEndOfAZScaled;
						LOG.debug("1.5_1J_eaEndOfJZScaled0= " + this.eaEndOfGZScaled);
					} else {

						String sqlStr2 = "SELECT MAX(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
								+ event.getEaId() + "' AND OBJ_TYPE = 'REFPT' AND REF_POINT <" + endOfAZ
								+ " AND DIR = 1 AND PRIORITY_DIR = 1 ";

						// LOG.debug("2222_event.getEwayCongtEndPointKm())= " + event.getEwayCongtEndPointKm());

						resultSet2 = dbconnLive.executeQuery(sqlStr2);
						// LOG.debug("1.5_1J_Scenario2_jz_GetAftRefKm= " + sqlStr2);

						String aftRefKmAftAZ = "";
						if (resultSet2.next()) {
							aftRefKmAftAZ = resultSet2.getString(1);
						}
						double aftRefKmAftAZDouble = Double.parseDouble(aftRefKmAftAZ);

						// LOG.debug("2_1J_Scenario2_jz_aftRefKm= " + aftRefKm);
						// LOG.debug("2_1J_Scenario2_jz_aftRefKmDouble= " + aftRefKmDouble);

						String sqlStr1 = "SELECT MAX(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 1 "
								+ "AND OBJ_LOCATION_ID = '" + event.getEaId() + "' AND OBJ_TYPE IN ('RVMS', 'CVMS') "
								+ "AND REF_POINT <" + endOfAZ;

						// LOG.debug("1.5_1J_Scenario2_jz_sql= " + sqlStr1);

						String firstVmsAftAZKm = "";
						resultSet1 = dbconnLive.executeQuery(sqlStr1);
						if (resultSet1.next()) {
							firstVmsAftAZKm = resultSet1.getString(1);
						}

						// LOG.debug("3333_resultSet1.getString(1)= " + firstVmsAftQKm);

						double firstVmsAftAZKmDouble = Double.parseDouble(firstVmsAftAZKm);
						// LOG.debug("3333_resultSet1.getString(1)= " + firstVmsAftAZKmDouble);
						// LOG.debug("3333_resultSet1.getString(1)= " + aftRefKmAftAZDouble);

						if (firstVmsAftAZKmDouble < aftRefKmAftAZDouble) {
							this.eaEndOfJZScaled = this.eaEndOfAZScaled;
							LOG.debug("111_this.eaEndOfJZScaled= " + this.eaEndOfJZScaled);
						} else {
							// LOG.debug("2_1J_getEndOfJZ= " + getEndOfJZ);

							double getEndOfJZDouble = Double.parseDouble(firstVmsAftAZKm);
							// LOG.debug("2_1J_getEndOfJZDouble= " + getEndOfJZDouble);

							this.eaEndOfJZScaled = (int) ((getEndOfJZDouble - 0.01) * scaleFactor);
							LOG.debug("1.5_1J_eaEndOfJZScaled= " + this.eaEndOfJZScaled);
						}
					}

				} catch (final SQLException sqle) {
					LOG.error("SQLException in ObjectList: " + sqle.getMessage());
				} finally {
					try {

						if (resultSet0 != null) {
							resultSet0.close();
						}
						if (resultSet1 != null) {
							resultSet1.close();
						}
						if (resultSet2 != null) {
							resultSet2.close();
						}

						endLiveConnection(dbconnLive);
					} catch (final SQLException sqle) {
						LOG.error("SQLException in ObjectList: " + sqle.getMessage());
					}
				}
				
				int zoneTypeCode = zoneTypeCode_AdjoiningEAC_JamZone;
	
				if(isEACMainCarriagewayEvent){
					addEACAdjoiningEACEqt(event.getEaId(), dir, convertScaledKMBackToFloat(this.eaEndOfAZScaled) , convertScaledKMBackToFloat(this.eaEndOfJZScaled), event.isTotalClosure(), zoneTypeCode, zoneType_AdjoiningEAC);
				}
			}
			else { // DIR = 2
				float endOfAZ = (event.getDnPointKm() + TEMPpty.eaAlertZoneLength);

				if (event.getMultiEventType() != 2) {
					this.setAzEnd(endOfAZ);
					LOG.debug("this.getAzEnd= " + this.getAzEnd());
				} else {
					this.setAzEndEvent2(endOfAZ);
					LOG.debug("this.getAzEndEvent2= " + this.getAzEndEvent2());
				}

				LOG.debug("endOfAZ= " + endOfAZ);

				LOG.debug("startOfJZ= " + startOfJZ);
				LOG.debug("event.getEwayCongtEndPointKm() * scaleFactor)= " + event.getEwayCongtEndPointKm()
						* scaleFactor);

				// if (startOfJZ >= (int) (event.getEwayCongtEndPointKm() *
				// scaleFactor)){
				// LOG.debug("1.5-----JZ");
				// this.eaEndOfJZScaled = this.eaEndOfAZScaled;
				// } else{

				OracleResultSet resultSet0 = null;
				OracleResultSet resultSet1 = null;
				OracleResultSet resultSet2 = null;

				DBConnect dbconnLive = null;
				try {
					dbconnLive = establishLiveConnection();

					String sqlStr0 = "SELECT COUNT(*) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 2 "
							+ "AND OBJ_LOCATION_ID = '" + event.getEaId() + "' AND OBJ_TYPE IN ('RVMS', 'CVMS') "
							+ "AND REF_POINT >" + endOfAZ;

					resultSet0 = dbconnLive.executeQuery(sqlStr0);
					LOG.debug("1.5_dir2_sqlStr0= " + sqlStr0);

					if (resultSet0.next()) {
						if (resultSet0.getInt(1) == 0) {
							this.eaEndOfJZScaled = (int) event.getEwayCongtEndPointKm() * scaleFactor;
							LOG.debug("2_1J_eaEndOfJZScaled0= " + this.eaEndOfJZScaled);

						} else {

							String sqlStr2 = "SELECT MIN(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 2 "
									+ "AND OBJ_LOCATION_ID = '" + event.getEaId() + "' AND OBJ_TYPE = 'REFPT' "
									+ "AND REF_POINT >" + endOfAZ;

							LOG.debug("2_1J_Scenario2_jz_GetAftRefKm= " + sqlStr2);

							resultSet2 = dbconnLive.executeQuery(sqlStr2);

							// SHN: Fixed Null Pointer
							double aftAZRefKmDouble = 0;
							if (resultSet2.next()) {
								String aftAZRefKm = resultSet2.getString(1);
								if (aftAZRefKm != null) {
									aftAZRefKmDouble = Double.parseDouble(aftAZRefKm);
								}
							}

							LOG.debug("1.5_1J_Scenario2_jz_aftAZRefKmDouble= " + aftAZRefKmDouble);

							// if (event.getType() == 8){
							// this.eaEndOfJZScaled = (int)
							// (event.getEwayCongtEndPointKm() * scaleFactor);
							// } else {

							String sqlStr1 = "SELECT MIN(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 2 "
									+ "AND OBJ_LOCATION_ID = '" + event.getEaId()
									+ "' AND OBJ_TYPE IN ('RVMS', 'CVMS') " + "AND REF_POINT >" + endOfAZ;

							resultSet1 = dbconnLive.executeQuery(sqlStr1);

							LOG.debug("1.5_1J_Scenario2_jz_sql= " + sqlStr1);

							// SHN: Fixed Null Pointer
							double firstVmsAftAZKmDouble = 0;
							if (resultSet1.next()) {
								String firstVmsAftAZKm = resultSet1.getString(1);
								if (firstVmsAftAZKm != null) {
									firstVmsAftAZKmDouble = Double.parseDouble(firstVmsAftAZKm);
								}
							}

							LOG.debug("2_1J_Scenario2_jz_firstVmsAftQKmDouble= " + firstVmsAftAZKmDouble);
							LOG.debug("firstVmsAftAZKmDouble= " + firstVmsAftAZKmDouble);
							LOG.debug("aftAZRefKmDouble= " + aftAZRefKmDouble);

							if (firstVmsAftAZKmDouble > aftAZRefKmDouble) {
								// endOfJz=endOfAz, means no jam zone
								this.eaEndOfJZScaled = (int) (endOfAZ * scaleFactor);
								LOG.debug("111_this.eaEndOfJZScaled= " + this.eaEndOfJZScaled);

							} else {
								this.eaEndOfJZScaled = (int) ((firstVmsAftAZKmDouble + 0.01) * scaleFactor);

								LOG.debug("2_1J_eaEndOfJZScaled= " + this.eaEndOfJZScaled);

							}
						}
					}
					// }
				} catch (final SQLException sqle) {
					LOG.error("SQLException in ObjectList: " + sqle.getMessage());
				} finally {
					try {

						if (resultSet0 != null) {
							resultSet0.close();
						}
						if (resultSet1 != null) {
							resultSet1.close();
						}
						if (resultSet2 != null) {
							resultSet2.close();
						}
						endLiveConnection(dbconnLive);
					} catch (final SQLException sqle) {
						LOG.error("SQLException in ObjectList: " + sqle.getMessage());
					}
				}
				// }
			}

			int zoneTypeCode = zoneTypeCode_AdjoiningEAC_JamZone;
			if(isEACMainCarriagewayEvent){
				addEACAdjoiningEACEqt(event.getEaId(), dir, convertScaledKMBackToFloat(this.eaEndOfAZScaled) , convertScaledKMBackToFloat(this.eaEndOfJZScaled), event.isTotalClosure(), zoneTypeCode, zoneType_AdjoiningEAC);
			}

			// scenario 1.5 step 3: set the GZ

			LOG.debug("this.eaEndOfJZScaled= " + this.eaEndOfJZScaled);
			LOG.debug("this.eaEndOfAZScaled= " + this.eaEndOfAZScaled);
			float eaEndOfJZScaledDouble = this.eaEndOfJZScaled;
			float eaEndOfAZScaledDouble = this.eaEndOfAZScaled;
			float startOfGZDouble = (dir==1)?
					(eaEndOfAZScaledDouble<eaEndOfJZScaledDouble?(eaEndOfAZScaledDouble):(eaEndOfJZScaledDouble)):
					(eaEndOfAZScaledDouble>eaEndOfJZScaledDouble?(eaEndOfAZScaledDouble):(eaEndOfJZScaledDouble));

			if (event.getMultiEventType() != 2) {
				this.setJzEnd(startOfGZDouble / scaleFactor);
				LOG.debug("this.getJzEnd= " + this.getJzEnd());
			} else {
				this.setJzEndEvent2(startOfGZDouble / scaleFactor);
				LOG.debug("this.getJzEndEvent2= " + this.getJzEndEvent2());
			}

			// LOG.debug("this.eaEndOfJZScaledDouble= " + startOfGZDouble);

			if (dir == 1) {
				OracleResultSet resultSet0 = null;
				OracleResultSet resultSet = null;

				DBConnect dbconnLive = null;
				try {
					dbconnLive = establishLiveConnection();

					String sqlStr0 = "SELECT COUNT(*) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 1 "
							+ "AND OBJ_LOCATION_ID = '" + event.getEaId() + "' AND OBJ_TYPE IN ('RVMS', 'CVMS') "
							+ "AND REF_POINT <" + startOfGZDouble / scaleFactor;

					// LOG.debug("test_sqlStr0= " + sqlStr0);

					resultSet0 = dbconnLive.executeQuery(sqlStr0);

					if (resultSet0.next()) {
						if (resultSet0.getInt(1) == 0) {
							// no more avms after the JZ
							this.eaEndOfGZScaled = this.eaEndOfJZScaled;
							// LOG.debug("2_1G_EndOfJZScaled0= " + this.eaEndOfGZScaled);
							getEndOfGZDouble = startOfGZDouble / scaleFactor;
						} else {
							String sqlStr = "SELECT MAX(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 1 "
									+ "AND OBJ_LOCATION_ID = '" + event.getEaId()
									+ "' AND OBJ_TYPE IN ('RVMS', 'CVMS') " + "AND REF_POINT <" + startOfGZDouble
									/ scaleFactor;

							LOG.debug("7777_1G_sqlStr= " + sqlStr);

							resultSet = dbconnLive.executeQuery(sqlStr);
							if (resultSet.next()) {
								getEndOfGZ = resultSet.getNUMBER(1).stringValue();
								getEndOfGZDouble = Double.parseDouble(getEndOfGZ);
							}

							if (event.isTotalClosure()) {
								this.eaEndOfGZScaled = (int) ((getEndOfGZDouble - 0.01) * scaleFactor)
										- (TEMPpty.eaGuideZoneTotalClosure * scaleFactor);
							} else {
								this.eaEndOfGZScaled = (int) ((getEndOfGZDouble - 0.01) * scaleFactor)
										- (TEMPpty.eaEndOfGzKm * scaleFactor);
							}
							LOG.debug("2_2G_eaEndOfGZScaled= " + this.eaEndOfGZScaled);
						}
					}

					if (event.isTotalClosure()) {
						if (event.getMultiEventType() != 2) {
							LOG.debug("this.eaEndOfGZScaled= " + this.eaEndOfGZScaled);

							this.setGzEnd(getEndOfGZDouble - 0.01 - TEMPpty.eaGuideZoneTotalClosure);

							LOG.debug("this.getGzEnd= " + this.getGzEnd());
						} else {
							this.setGzEndEvent2(getEndOfGZDouble - 0.01 - TEMPpty.eaGuideZoneTotalClosure);
							LOG.debug("this.getGzEndEvent2= " + this.getGzEndEvent2());

						}
					} else {
						if (event.getMultiEventType() != 2) {
							LOG.debug("this.eaEndOfGZScaled= " + this.eaEndOfGZScaled);
							this.setGzEnd(getEndOfGZDouble - 0.01);
							LOG.debug("this.getGzEnd= " + this.getGzEnd());
						} else {
							this.setGzEndEvent2(getEndOfGZDouble - 0.01);
							LOG.debug("this.getGzEndEvent2= " + this.getGzEndEvent2());
						}
					}

				} catch (final SQLException sqle) {
					LOG.error("SQLException in ObjectList: " + sqle.getMessage());
				} finally {
					try {
						if (resultSet != null) {
							resultSet.close();
						}
						if (resultSet0 != null) {
							resultSet0.close();
						}
						endLiveConnection(dbconnLive);
					} catch (final SQLException sqle) {
						LOG.error("SQLException in ObjectList: " + sqle.getMessage());
					}
				}
				LOG.debug("2_1G_eaEndOfGZScaled= " + this.eaEndOfGZScaled);
				
				zoneTypeCode = zoneTypeCode_AdjoiningEAC_GuideZone;
				if(isEACMainCarriagewayEvent){
					addEACAdjoiningEACEqt(event.getEaId(), dir, convertScaledKMBackToFloat(this.eaEndOfJZScaled) , convertScaledKMBackToFloat(this.eaEndOfGZScaled), event.isTotalClosure(), zoneTypeCode, zoneType_AdjoiningEAC);
				}
				
				if (event.getRoadName().equalsIgnoreCase("Upper Serangoon Road")) {

					if (this.eaEndOfGZScaled < TEMPpty.WsvOnCor52Dir1UpKm * scaleFactor) {
						LOG.debug("TEMPpty.WsvOnCor52Dir1UpKm= " + TEMPpty.WsvOnCor52Dir1UpKm * scaleFactor);

						LOG.debug("----EAC activate WVT equipment----");
						FMSSign vid1 = new FMSSign("EVMS_01_00002", EquipmentType.EVMS);
						FMSSign vid2 = new FMSSign("AVMS_01_00002", EquipmentType.AVMS);

						this.affectedFMS.addElement(vid1);
						this.affectedFMS.addElement(vid2);

						LOG.debug("affectedFMS_vid1= " + vid1.getEqtSiteID());
						LOG.debug("affectedFMS_vid2= " + vid2.getEqtSiteID());
					}
					return;
				}
			} else { // DIR = 2
				OracleResultSet resultSet0 = null;
				OracleResultSet resultSet = null;

				DBConnect dbconnLive = null;
				try {
					dbconnLive = establishLiveConnection();

					String sqlStr0 = "SELECT COUNT(*) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 2 "
							+ "AND OBJ_LOCATION_ID = '" + event.getEaId() + "' AND OBJ_TYPE IN ('RVMS', 'CVMS') "
							+ "AND REF_POINT >" + startOfGZDouble / scaleFactor;
					resultSet0 = dbconnLive.executeQuery(sqlStr0);

					LOG.debug("yl5555_sqlStr0= " + sqlStr0);

					if (resultSet0.next()) {
						if (resultSet0.getInt(1) == 0) {
							// no more avms after the AZ
							this.eaEndOfGZScaled = (int) startOfGZDouble;
							LOG.debug("2_2G_eaEndOfGZScaled0= " + this.eaEndOfGZScaled);
							getEndOfGZDouble = startOfGZDouble / scaleFactor;
						} else {
							String sqlStr = "SELECT MIN(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 2 "
									+ "AND OBJ_LOCATION_ID = '" + event.getEaId()
									+ "' AND OBJ_TYPE IN ('RVMS', 'CVMS') " + "AND REF_POINT >" + startOfGZDouble
									/ scaleFactor;
							resultSet = dbconnLive.executeQuery(sqlStr);

							LOG.debug("yl1111_GZ_sqlStr= " + sqlStr);

							if (resultSet.next()) {
								getEndOfGZ = resultSet.getNUMBER(1).stringValue();
								getEndOfGZDouble = Double.parseDouble(getEndOfGZ);
							}

							LOG.debug("getEndOfGZ= " + getEndOfGZ);
							LOG.debug("getEndOfGZDouble= " + getEndOfGZDouble);

							if (event.isTotalClosure()) {
								this.eaEndOfGZScaled = (int) (getEndOfGZDouble * scaleFactor)
										+ (TEMPpty.eaGuideZoneTotalClosure * scaleFactor);
							} else {
								this.eaEndOfGZScaled = (int) (getEndOfGZDouble * scaleFactor)
										+ (TEMPpty.eaEndOfGzKm * scaleFactor);
							}
							LOG.debug("2_2G_eaEndOfGZScaled= " + this.eaEndOfGZScaled);
						}
					}

					if (event.isTotalClosure()) {
						if (event.getMultiEventType() != 2) {
							LOG.debug("this.eaEndOfGZScaled= " + this.eaEndOfGZScaled);
							this.setGzEnd(getEndOfGZDouble + 0.01 + TEMPpty.eaGuideZoneTotalClosure);
							LOG.debug("this.getGzEnd= " + this.getGzEnd());
						} else {
							this.setGzEndEvent2(getEndOfGZDouble + 0.01 + TEMPpty.eaGuideZoneTotalClosure);
							LOG.debug("this.getGzEndEvent2= " + this.getGzEndEvent2());

						}
					} else {
						if (event.getMultiEventType() != 2) {
							LOG.debug("this.eaEndOfGZScaled= " + this.eaEndOfGZScaled);
							this.setGzEnd(getEndOfGZDouble + 0.01);
							LOG.debug("this.getGzEnd= " + this.getGzEnd());
						} else {
							this.setGzEndEvent2(getEndOfGZDouble + 0.01);
							LOG.debug("this.getGzEndEvent2= " + this.getGzEndEvent2());
						}
					}
				} catch (final SQLException sqle) {
					LOG.error("SQLException in ObjectList: " + sqle.getMessage());
				} finally {
					try {
						if (resultSet != null) {
							resultSet.close();
						}
						if (resultSet0 != null) {
							resultSet0.close();
						}
						endLiveConnection(dbconnLive);
					} catch (final SQLException sqle) {
						LOG.error("SQLException in ObjectList: " + sqle.getMessage());
					}
				}
				LOG.debug("2_2G_eaEndOfGZScaled= " + this.eaEndOfGZScaled);
				
				zoneTypeCode = zoneTypeCode_AdjoiningEAC_GuideZone;
				if(isEACMainCarriagewayEvent){
					addEACAdjoiningEACEqt(event.getEaId(), dir, convertScaledKMBackToFloat(this.eaEndOfJZScaled) , convertScaledKMBackToFloat(this.eaEndOfGZScaled), event.isTotalClosure(), zoneTypeCode, zoneType_AdjoiningEAC);
				}

				if (event.getRoadName().equalsIgnoreCase("Bendemeer Road")
						|| event.getRoadName().equalsIgnoreCase("Jalan Besar")) {
					// && this.eaEndOfGZScaled > TEMPpty.WsvOnCor52Dir2UpKm * scaleFactor ) {

					LOG.debug("TEMPpty.WsvOnCor52Dir2UpKm= " + TEMPpty.WsvOnCor52Dir2UpKm * scaleFactor);
					LOG.debug("----EAC activate WVT equipment----");

					// FMSSign vid1 = new FMSSign("EVMS_01_00501", EquipmentType.EVMS);
					// FMSSign vid2 = new FMSSign("EVMS_01_00001", EquipmentType.EVMS);
					FMSSign vid3 = new FMSSign("AVMS_01_00001", EquipmentType.AVMS);
					FMSSign vid4 = new FMSSign("AVMS_01_00003", EquipmentType.AVMS);
					FMSSign vid5 = new FMSSign("AVMS_01_00501", EquipmentType.AVMS);

					// this.affectedFMS.addElement(vid1);
					// this.affectedFMS.addElement(vid2);
					this.affectedFMS.addElement(vid3);
					this.affectedFMS.addElement(vid4);
					this.affectedFMS.addElement(vid5);

					// return;
				}
			} // end of dir 2

		} else { // Scenario 3: has queue, and queue length is longer than
					// massive jam threshold

			// Q length > EA massive jam length (2km, configurable in the
			// properties file)

			// step 1: set the AZ first (2km upstream the event location,
			// configurable in the properties file)
			// if (this.eaEndOfAZScaled == -1) {

			String getEndOfGZ = "";
			double getEndOfGZDouble = 0;

			if (dir == 1) {
				this.eaEndOfAZScaled = startOfAZ - TEMPpty.eaAlertZoneLength * scaleFactor;
				LOG.debug("2_1A_eaEndOfAZScaled= " + this.eaEndOfAZScaled);
				
				int zoneTypeCode = zoneTypeCode_AdjoiningEAC_AlertZone;
				if(isEACMainCarriagewayEvent){
					addEACAdjoiningEACEqt(event.getEaId(), dir, convertScaledKMBackToFloat(startOfAZ) , convertScaledKMBackToFloat(this.eaEndOfAZScaled), event.isTotalClosure(), zoneTypeCode, zoneType_AdjoiningEAC);
				}
			} else { // Dir is 2
				this.eaEndOfAZScaled = startOfAZ + TEMPpty.eaAlertZoneLength * scaleFactor;
				LOG.debug("2_2A_eaEndOfAZScaled= " + this.eaEndOfAZScaled);
				
				int zoneTypeCode = zoneTypeCode_AdjoiningEAC_AlertZone;
				if(isEACMainCarriagewayEvent){
					addEACAdjoiningEACEqt(event.getEaId(), dir, convertScaledKMBackToFloat(startOfAZ) , convertScaledKMBackToFloat(this.eaEndOfAZScaled), event.isTotalClosure(), zoneTypeCode, zoneType_AdjoiningEAC);
				}
			}

			// step 2: set the JZ

			int startOfJZ = this.eaEndOfAZScaled;

			int eventNo = event.getMultiEventType();

			if (dir == 1) {

				float endOfAZ = (event.getDnPointKm() - TEMPpty.eaAlertZoneLength);

				if (event.getMultiEventType() != 2) {
					this.setAzEnd(endOfAZ);
					LOG.debug("this.getAzEnd= " + this.getAzEnd());
				} else {
					this.setAzEndEvent2(endOfAZ);
					LOG.debug("this.getAzEndEvent2= " + this.getAzEndEvent2());
				}

				// LOG.debug("111_endOfAZ_float= " + endOfAZ);
				// LOG.debug("111_startOfJZ= " + startOfJZ);
				LOG.debug("event.getEwayCongtEndPointKm()= " + event.getEwayCongtEndPointKm());
				LOG.debug("event= " + event);
				LOG.debug("eventNo= " + eventNo);

				if (startOfJZ <= (int) (event.getEwayCongtEndPointKm() * scaleFactor)) {
					this.eaEndOfJZScaled = this.eaEndOfAZScaled;
				} else {

					DBConnect dbconnLive = null;
					OracleResultSet resultSet0 = null;
					OracleResultSet resultSet1 = null;
					OracleResultSet resultSet2 = null;
					OracleResultSet resultSet1A = null;

					String aftRefKm = "";
					String firstVmsAftQKm = "";
					double aftRefKmDouble = 0.0F;
					double firstVmsAftQKmDouble = 0.0F;
					try {
						dbconnLive = establishLiveConnection();

						String sqlStr0 = "SELECT COUNT(*) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 1 "
								+ "AND OBJ_LOCATION_ID = '" + event.getEaId() + "' AND OBJ_TYPE IN ('RVMS', 'CVMS') "
								+ "AND REF_POINT <" + endOfAZ;

						LOG.debug("sqlStr0== " + sqlStr0);

						int count = 0;
						resultSet0 = dbconnLive.executeQuery(sqlStr0);
						if (resultSet0.next()) {
							count = resultSet0.getInt(1);
						}
						LOG.debug("count= " + count);

						if (count == 0) {
							// no more avms after the AZ
							this.eaEndOfJZScaled = this.eaEndOfAZScaled;
							LOG.debug("2_1J_eaEndOfJZScaled0= " + this.eaEndOfGZScaled);
						} else {
							// check whether has vms after Q

							String sqlStr1A = "SELECT COUNT(*) FROM DBO.EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
									+ event.getEaId() + "' AND OBJ_TYPE = 'REFPT' AND REF_POINT <="
									+ event.getEwayCongtEndPointKm() + " AND DIR = 1 ";
							LOG.debug("2_1J_Scenario2_jz_1A= " + sqlStr1A);

							int count1 = 0;
							resultSet1A = dbconnLive.executeQuery(sqlStr1A);
							if (resultSet1A.next()) {
								count1 = resultSet1A.getInt(1);
							}

							if (count1 == 0) {
								this.eaEndOfJZScaled = (int) (event.getEwayCongtEndPointKm() * scaleFactor);
							} else {

								String sqlStr2 = "SELECT MAX(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '"
										+ event.getEaId()
										+ "' AND OBJ_TYPE = 'REFPT' AND REF_POINT <"
										+ event.getEwayCongtEndPointKm() + " AND DIR = 1 ";

								LOG.debug("2_1J_Scenario2_jz_GetAftRefKm= " + sqlStr2);

								resultSet2 = dbconnLive.executeQuery(sqlStr2);
								if (resultSet2.next()) {
									aftRefKm = resultSet2.getString(1);
								}

								LOG.debug("aftRefKm= " + aftRefKm);

								// Suharman: Fixed NullPointer
								if (aftRefKm != null) {
									aftRefKmDouble = Double.parseDouble(aftRefKm);
								}

								// LOG.debug("2_1J_Scenario2_jz_aftRefKm= " +
								// aftRefKm);
								LOG.debug("2_1J_Scenario2_jz_aftRefKmDouble= " + aftRefKmDouble);

								String sqlStr1 = "SELECT MAX(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 1 "
										+ "AND OBJ_LOCATION_ID = '" + event.getEaId()
										+ "' AND OBJ_TYPE IN ('RVMS', 'CVMS') " + "AND REF_POINT <"
										+ event.getEwayCongtEndPointKm();

								LOG.debug("2_1J_Scenario2_jz_sql= " + sqlStr1);

								resultSet1 = dbconnLive.executeQuery(sqlStr1);
								if (resultSet1.next()) {
									firstVmsAftQKm = resultSet1.getString(1);
								}

								// LOG.debug("3333_resultSet1.getString(1)= " + firstVmsAftQKm);

								if (firstVmsAftQKm == null) { // WangDa fix null pointer exception
									firstVmsAftQKmDouble = 0;
								} else {
									firstVmsAftQKmDouble = Double.parseDouble(firstVmsAftQKm);
								}

								LOG.debug("3333_firstVmsAftQKmDouble= " + firstVmsAftQKmDouble);

								if (firstVmsAftQKmDouble < aftRefKmDouble) {
									this.eaEndOfJZScaled = (int) (event.getEwayCongtEndPointKm() * scaleFactor);

									LOG.debug("111_this.eaEndOfJZScaled= " + this.eaEndOfJZScaled);
								} else {

									String getEndOfJZ = resultSet1.getString(1);

									// LOG.debug("2_1J_getEndOfJZ= " + getEndOfJZ);

									// Suharman: Fixed NullPointer
									double getEndOfJZDouble = (getEndOfJZ != null) ? Double.parseDouble(getEndOfJZ)
											: 0.0d;
									// LOG.debug("2_1J_getEndOfJZDouble= " + getEndOfJZDouble);

									this.eaEndOfJZScaled = (int) ((getEndOfJZDouble - 0.01) * scaleFactor);
									LOG.debug("2_1J_eaEndOfJZScaled= " + this.eaEndOfJZScaled);
								}
							}
						}

						// }
						// }
					} catch (final SQLException sqle) {
						LOG.error("SQLException in ObjectList: " + sqle.getMessage());
					} finally {
						try {

							if (resultSet0 != null) {
								resultSet0.close();
							}
							if (resultSet1 != null) {
								resultSet1.close();
							}
							if (resultSet2 != null) {
								resultSet2.close();
							}
							if (resultSet1A != null) {
								resultSet1A.close();
							}

							endLiveConnection(dbconnLive);
						} catch (final SQLException sqle) {
							LOG.error("SQLException in ObjectList: " + sqle.getMessage());
						}
					}

				}
				
				int zoneTypeCode = zoneTypeCode_AdjoiningEAC_JamZone;
				if(isEACMainCarriagewayEvent){
					addEACAdjoiningEACEqt(event.getEaId(), dir, convertScaledKMBackToFloat(this.eaEndOfAZScaled) , convertScaledKMBackToFloat(this.eaEndOfJZScaled), event.isTotalClosure(), zoneTypeCode, zoneType_AdjoiningEAC);
				}
			}
			else { // DIR = 2
				float endOfAZ = (event.getDnPointKm() + TEMPpty.eaAlertZoneLength);

				if (event.getMultiEventType() != 2) {
					this.setAzEnd(endOfAZ);
					LOG.debug("this.getAzEnd= " + this.getAzEnd());
				} else {
					this.setAzEndEvent2(endOfAZ);
					LOG.debug("this.getAzEndEvent2= " + this.getAzEndEvent2());
				}

				LOG.debug("endOfAZ= " + endOfAZ);

				OracleResultSet resultSet0 = null;
				OracleResultSet resultSet1 = null;
				OracleResultSet resultSet2 = null;
				OracleResultSet resultSet2A = null;

				DBConnect dbconnLive = null;
				try {
					dbconnLive = establishLiveConnection();

					String sqlStr0 = "SELECT COUNT(*) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 2 "
							+ "AND OBJ_LOCATION_ID = '" + event.getEaId() + "' AND OBJ_TYPE IN ('RVMS', 'CVMS') "
							+ "AND REF_POINT >" + endOfAZ;

					resultSet0 = dbconnLive.executeQuery(sqlStr0);

					if (resultSet0.next()) {
						if (resultSet0.getInt(1) == 0) {
							this.eaEndOfJZScaled = (int) (event.getEwayCongtEndPointKm() * scaleFactor);
							LOG.debug("2_1J_eaEndOfJZScaled0= " + this.eaEndOfJZScaled);

						} else {

							String sqlStr2A = "SELECT COUNT(*) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 2 "
									+ "AND OBJ_LOCATION_ID = '" + event.getEaId()
									+ "' AND OBJ_TYPE IN ('RVMS', 'CVMS') " + "AND REF_POINT >"
									+ event.getEwayCongtEndPointKm();

							LOG.debug("2_1J_Scenario2_jz_sql= " + sqlStr2A);

							int count = 0;
							resultSet2A = dbconnLive.executeQuery(sqlStr2A);
							if (resultSet2A.next()) {
								count = resultSet2A.getInt(1);
							}

							if (count == 0) {
								this.eaEndOfJZScaled = (int) event.getEwayCongtEndPointKm() * scaleFactor;

							} else {
								String sqlStr1 = "SELECT MIN(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 2 "
										+ "AND OBJ_LOCATION_ID = '" + event.getEaId()
										+ "' AND OBJ_TYPE IN ('RVMS', 'CVMS') " + "AND REF_POINT >"
										+ event.getEwayCongtEndPointKm();

								LOG.debug("2_1J_Scenario2_jz_sql= " + sqlStr1);

								String firstVmsAftQKm = "";
								double firstVmsAftQKmDouble = 0;

								resultSet1 = dbconnLive.executeQuery(sqlStr1);
								if (resultSet1.next()) {
									firstVmsAftQKm = resultSet1.getString(1);
									firstVmsAftQKmDouble = Double.parseDouble(firstVmsAftQKm);
								}

								LOG.debug("2_1J_Scenario2_jz_firstVmsAftQKmDouble= " + firstVmsAftQKmDouble);

								String sqlStr2 = "SELECT MIN(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 2 "
										+ "AND OBJ_LOCATION_ID = '" + event.getEaId() + "' AND OBJ_TYPE = 'REFPT' "
										+ "AND REF_POINT >" + event.getEwayCongtEndPointKm();

								LOG.debug("2_1J_Scenario2_jz_GetAftRefKm= " + sqlStr2);

								String aftRefKm = "";
								double aftRefKmDouble = 0;

								resultSet2 = dbconnLive.executeQuery(sqlStr2);
								if (resultSet2.next()) {
									aftRefKm = resultSet2.getString(1);
									aftRefKmDouble = Double.parseDouble(aftRefKm);
								}

								LOG.debug("2_1J_Scenario2_jz_aftRefKmDouble= " + aftRefKmDouble);

								if (firstVmsAftQKmDouble > aftRefKmDouble) {
									this.eaEndOfJZScaled = (int) (event.getEwayCongtEndPointKm() * scaleFactor);
									LOG.debug("111_this.eaEndOfJZScaled= " + this.eaEndOfJZScaled);

								} else {
									this.eaEndOfJZScaled = (int) ((firstVmsAftQKmDouble + 0.01) * scaleFactor);

									LOG.debug("2_1J_eaEndOfJZScaled= " + this.eaEndOfJZScaled);
								}
							}
						}
					}
				} catch (final SQLException sqle) {
					LOG.error("SQLException in ObjectList: " + sqle.getMessage());
				} finally {
					try {

						if (resultSet0 != null) {
							resultSet0.close();
						}
						if (resultSet1 != null) {
							resultSet1.close();
						}
						if (resultSet2 != null) {
							resultSet2.close();
						}
						if (resultSet2A != null) {
							resultSet2A.close();
						}
						endLiveConnection(dbconnLive);
					} catch (final SQLException sqle) {
						LOG.error("SQLException in ObjectList: " + sqle.getMessage());
					}
				}

			}

			int zoneTypeCode = zoneTypeCode_AdjoiningEAC_JamZone;
			if(isEACMainCarriagewayEvent){
				addEACAdjoiningEACEqt(event.getEaId(), dir, convertScaledKMBackToFloat(this.eaEndOfAZScaled) , convertScaledKMBackToFloat(this.eaEndOfJZScaled), event.isTotalClosure(), zoneTypeCode, zoneType_AdjoiningEAC);
			}

			// step 3: set the GZ

			LOG.debug("this.eaEndOfJZScaled= " + this.eaEndOfJZScaled);
			float eaEndOfJZScaledDouble = this.eaEndOfJZScaled;
			float startOfGZDouble = eaEndOfJZScaledDouble;
			LOG.debug("startOfGZDouble= " + startOfGZDouble);

			if (event.getMultiEventType() != 2) {
				this.setJzEnd(startOfGZDouble / scaleFactor);
				LOG.debug("this.getJzEnd= " + this.getJzEnd());
			} else {
				this.setJzEndEvent2(startOfGZDouble / scaleFactor);
				LOG.debug("this.getJzEndEvent2= " + this.getJzEndEvent2());
			}

			if (dir == 1) {
				OracleResultSet resultSet0 = null;
				OracleResultSet resultSet = null;

				DBConnect dbconnLive = null;
				try {
					dbconnLive = establishLiveConnection();

					String sqlStr0 = "SELECT COUNT(*) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 1 "
							+ "AND OBJ_LOCATION_ID = '" + event.getEaId() + "' AND OBJ_TYPE IN ('RVMS', 'CVMS') "
							+ "AND REF_POINT <" + startOfGZDouble / scaleFactor;

					LOG.debug("test_sqlStr0= " + sqlStr0);

					resultSet0 = dbconnLive.executeQuery(sqlStr0);

					if (resultSet0.next()) {

						LOG.debug("resultSet0.getInt(1)= " + resultSet0.getInt(1));

						if (resultSet0.getInt(1) == 0) {
							// no more avms after the JZ
							this.eaEndOfGZScaled = this.eaEndOfJZScaled;
							LOG.debug("2_1G_EndOfJZScaled0= " + this.eaEndOfGZScaled);
							getEndOfGZDouble = startOfGZDouble / scaleFactor;
						} else {
							String sqlStr = "SELECT MAX(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 1 "
									+ "AND OBJ_LOCATION_ID = '" + event.getEaId()
									+ "' AND OBJ_TYPE IN ('RVMS', 'CVMS') " + "AND REF_POINT <" + startOfGZDouble
									/ scaleFactor;

							LOG.debug("7777_1G_sqlStr= " + sqlStr);

							resultSet = dbconnLive.executeQuery(sqlStr);
							if (resultSet.next()) {
								getEndOfGZ = resultSet.getNUMBER(1).stringValue();
								getEndOfGZDouble = Double.parseDouble(getEndOfGZ);
							}

							if (event.isTotalClosure()) {
								this.eaEndOfGZScaled = (int) ((getEndOfGZDouble - 0.01) * scaleFactor)
										- (TEMPpty.eaGuideZoneTotalClosure * scaleFactor);
							} else {
								this.eaEndOfGZScaled = (int) ((getEndOfGZDouble - 0.01) * scaleFactor)
										- (TEMPpty.eaEndOfGzKm * scaleFactor);
							}

							LOG.debug("2_2G_eaEndOfGZScaled= " + this.eaEndOfGZScaled);

						}
					}

					if (event.isTotalClosure()) {
						if (event.getMultiEventType() != 2) {
							LOG.debug("this.eaEndOfGZScaled= " + this.eaEndOfGZScaled);

							this.setGzEnd(getEndOfGZDouble - 0.01 - TEMPpty.eaGuideZoneTotalClosure);

							LOG.debug("this.getGzEnd= " + this.getGzEnd());
						} else {
							this.setGzEndEvent2(getEndOfGZDouble - 0.01 - TEMPpty.eaGuideZoneTotalClosure);
							LOG.debug("this.getGzEndEvent2= " + this.getGzEndEvent2());

						}
					} else {
						if (event.getMultiEventType() != 2) {
							LOG.debug("this.eaEndOfGZScaled= " + this.eaEndOfGZScaled);
							this.setGzEnd(getEndOfGZDouble - 0.01);
							LOG.debug("this.getGzEnd= " + this.getGzEnd());
						} else {
							this.setGzEndEvent2(getEndOfGZDouble - 0.01);
							LOG.debug("this.getGzEndEvent2= " + this.getGzEndEvent2());
						}
					}

				} catch (final SQLException sqle) {
					LOG.error("SQLException in ObjectList: " + sqle.getMessage());
				} finally {
					try {
						if (resultSet != null) {
							resultSet.close();
						}
						if (resultSet0 != null) {
							resultSet0.close();
						}
						endLiveConnection(dbconnLive);
					} catch (final SQLException sqle) {
						LOG.error("SQLException in ObjectList: " + sqle.getMessage());
					}
				}
				LOG.debug("2_1G_eaEndOfGZScaled= " + this.eaEndOfGZScaled);
				
				zoneTypeCode = zoneTypeCode_AdjoiningEAC_GuideZone;
				if(isEACMainCarriagewayEvent){
					addEACAdjoiningEACEqt(event.getEaId(), dir, convertScaledKMBackToFloat(this.eaEndOfJZScaled) , convertScaledKMBackToFloat(this.eaEndOfGZScaled), event.isTotalClosure(), zoneTypeCode, zoneType_AdjoiningEAC);
				}

				if (event.getRoadName().equalsIgnoreCase("Upper Serangoon Road")) {

					if (this.eaEndOfGZScaled < TEMPpty.WsvOnCor52Dir1UpKm * scaleFactor) {
						LOG.debug("TEMPpty.WsvOnCor52Dir1UpKm= " + TEMPpty.WsvOnCor52Dir1UpKm * scaleFactor);

						LOG.debug("----EAC activate WVT equipment----");
						FMSSign vid1 = new FMSSign("EVMS_01_00002", EquipmentType.EVMS);
						FMSSign vid2 = new FMSSign("AVMS_01_00002", EquipmentType.AVMS);

						this.affectedFMS.addElement(vid1);
						this.affectedFMS.addElement(vid2);

						LOG.debug("affectedFMS_vid1= " + vid1.getEqtSiteID());
						LOG.debug("affectedFMS_vid2= " + vid2.getEqtSiteID());
					}
					return;
				}
			} else { // DIR = 2
				OracleResultSet resultSet0 = null;
				OracleResultSet resultSet = null;
				DBConnect dbconnLive = null;
				try {
					dbconnLive = establishLiveConnection();

					String sqlStr0 = "SELECT COUNT(*) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 2 "
							+ "AND OBJ_LOCATION_ID = '" + event.getEaId() + "' AND OBJ_TYPE IN ('RVMS', 'CVMS') "
							+ "AND REF_POINT >" + startOfGZDouble / scaleFactor;
					resultSet0 = dbconnLive.executeQuery(sqlStr0);

					LOG.debug("yl5555_sqlStr0= " + sqlStr0);

					if (resultSet0.next()) {
						if (resultSet0.getInt(1) == 0) {
							// no more avms after the JZ
							double EACEndKM = getEndKMOfEAC(event, dbconnLive);
							if(EACEndKM < 0){
								// Invalid End KM
								this.eaEndOfGZScaled = this.eaEndOfJZScaled;;
							}
							else{
								// valid End KM
								this.eaEndOfGZScaled = (int)(EACEndKM * scaleFactor);
							}
							LOG.debug("2_2G_eaEndOfGZScaled0= " + this.eaEndOfGZScaled);
							getEndOfGZDouble = startOfGZDouble / scaleFactor;
						} else {
							String sqlStr = "SELECT MIN(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE DIR = 2 "
									+ "AND OBJ_LOCATION_ID = '" + event.getEaId()
									+ "' AND OBJ_TYPE IN ('RVMS', 'CVMS') " + "AND REF_POINT >" + startOfGZDouble
									/ scaleFactor;
							resultSet = dbconnLive.executeQuery(sqlStr);

							LOG.debug("yl1111_GZ_sqlStr= " + sqlStr);

							if (resultSet.next()) {
								getEndOfGZ = resultSet.getNUMBER(1).stringValue();
								getEndOfGZDouble = Double.parseDouble(getEndOfGZ);
							}

							LOG.debug("getEndOfGZ= " + getEndOfGZ);
							LOG.debug("getEndOfGZDouble= " + getEndOfGZDouble);

							if (event.isTotalClosure()) {
								this.eaEndOfGZScaled = (int) (getEndOfGZDouble * scaleFactor)
										+ (TEMPpty.eaGuideZoneTotalClosure * scaleFactor);
							} else {
								this.eaEndOfGZScaled = (int) (getEndOfGZDouble * scaleFactor)
										+ (TEMPpty.eaEndOfGzKm * scaleFactor);
							}
							LOG.debug("2_2G_eaEndOfGZScaled= " + this.eaEndOfGZScaled);
						}

					}
					if (event.isTotalClosure()) {
						if (event.getMultiEventType() != 2) {
							LOG.debug("this.eaEndOfGZScaled= " + this.eaEndOfGZScaled);
							this.setGzEnd(getEndOfGZDouble + 0.01 + TEMPpty.eaGuideZoneTotalClosure);
							LOG.debug("this.getGzEnd= " + this.getGzEnd());
						} else {
							this.setGzEndEvent2(getEndOfGZDouble + 0.01 + TEMPpty.eaGuideZoneTotalClosure);
							LOG.debug("this.getGzEndEvent2= " + this.getGzEndEvent2());

						}
					} else {
						if (event.getMultiEventType() != 2) {
							LOG.debug("this.eaEndOfGZScaled= " + this.eaEndOfGZScaled);
							this.setGzEnd(getEndOfGZDouble + 0.01);
							LOG.debug("this.getGzEnd= " + this.getGzEnd());
						} else {
							this.setGzEndEvent2(getEndOfGZDouble + 0.01);
							LOG.debug("this.getGzEndEvent2= " + this.getGzEndEvent2());
						}
					}
				} catch (final SQLException sqle) {
					LOG.error("SQLException in ObjectList: " + sqle.getMessage());
				} finally {
					try {
						if (resultSet != null) {
							resultSet.close();
						}
						if (resultSet0 != null) {
							resultSet0.close();
						}
						endLiveConnection(dbconnLive);
					} catch (final SQLException sqle) {
						LOG.error("SQLException in ObjectList: " + sqle.getMessage());
					}
				}
				LOG.debug("2_2G_eaEndOfGZScaled= " + this.eaEndOfGZScaled);
				
				zoneTypeCode = zoneTypeCode_AdjoiningEAC_GuideZone;
				if(isEACMainCarriagewayEvent){
					addEACAdjoiningEACEqt(event.getEaId(), dir, convertScaledKMBackToFloat(this.eaEndOfJZScaled) , convertScaledKMBackToFloat(this.eaEndOfGZScaled), event.isTotalClosure(), zoneTypeCode, zoneType_AdjoiningEAC);
				}

				if (event.getRoadName().equalsIgnoreCase("Bendemeer Road")
						|| event.getRoadName().equalsIgnoreCase("Jalan Besar")) {
					// && this.eaEndOfGZScaled > TEMPpty.WsvOnCor52Dir2UpKm * scaleFactor ) {

					LOG.debug("TEMPpty.WsvOnCor52Dir2UpKm= " + TEMPpty.WsvOnCor52Dir2UpKm * scaleFactor);
					LOG.debug("----EAC activate WVT equipment----");

					// FMSSign vid1 = new FMSSign("EVMS_01_00501", EquipmentType.EVMS);
					// FMSSign vid2 = new FMSSign("EVMS_01_00001", EquipmentType.EVMS);
					FMSSign vid3 = new FMSSign("AVMS_01_00001", EquipmentType.AVMS);
					FMSSign vid4 = new FMSSign("AVMS_01_00003", EquipmentType.AVMS);
					FMSSign vid5 = new FMSSign("AVMS_01_00501", EquipmentType.AVMS);

					// this.affectedFMS.addElement(vid1);
					// this.affectedFMS.addElement(vid2);
					this.affectedFMS.addElement(vid3);
					this.affectedFMS.addElement(vid4);
					this.affectedFMS.addElement(vid5);

					// return;
				}
			} // end of dir 2
		} // end of scenario 2
	}

	private float convertScaledKMBackToFloat(int kmMarking) {
		int ignoringDecimalScale = scaleFactor/100;
		int roundedKm = kmMarking + (ignoringDecimalScale/2);
		roundedKm = roundedKm - (roundedKm % ignoringDecimalScale);
		return (float)roundedKm/scaleFactor;
	}

	private void addEACAdjoiningEACEqt(String eaID, int dir, float startKM,
			float endKM, boolean isTotalClosure, int zoneTypeCode,
			String zoneType) {

		List allAfectedEqtIDs = getAffectedAdjEACEqtFromDB(eaID, dir, startKM, endKM, isTotalClosure);
		
		int mainEACLocCode = 0;
		for(int i=0; i<allAfectedEqtIDs.size(); i++){
			AdjoiningEACRecord affectRecord = (AdjoiningEACRecord) allAfectedEqtIDs.get(i);
			this.recordEqt(affectRecord.get_affectedEqtID(), mainEACLocCode, affectRecord.get_originKM(), zoneType, zoneTypeCode);
		}
	}

	private double getEndKMOfEAC(TEMEventDetail event, DBConnect dbconnLive) {
		boolean invalidLocDetail = event.getLocDetail()==null || event.getLocDetail().isEmpty();
		if(invalidLocDetail){
			return -1;
		}
		String[] tokens = event.getLocDetail().split("_");
		boolean notEACEventGiven = !(tokens.length==2 && tokens[0].equalsIgnoreCase("EAC") && tokens[1].matches("[0-9]{1,2}"));
		if(notEACEventGiven){
			return -1;
		}
		
		if(event.getDir()==1){
			// For direction 1, dont need to find from DB, because it is always 0.
			return 0.0;
		}
		
		double endKM = -1;
		ResultSet rs = null;
		try{
			int EAC_ID = Integer.parseInt(tokens[1]);
			String query = "SELECT MAX(END_KM) FROM EAC_ROAD_CONFIG WHERE ROAD_TYPE='EAC' AND DIR = 2 AND EAC_ID="+EAC_ID;
			rs = dbconnLive.executeQuery(query);
			if(rs.next()){
				endKM = rs.getDouble(1);
			}
		}catch(Exception e){
			LOG.error("Error in finding End KM Marking for EAC", e);
		}finally{
			if(rs!=null){
				try {
					rs.close();
				} catch (SQLException e) {
					LOG.error("Unable to close ResultSet", e);
				}
			}
		}
		
		return endKM;
	}
	
	private List getAffectedAdjEACEqtFromDB(String eaID, int dir, float startKM, float endKM, boolean isTotalClosure) {
		List result = new ArrayList();

		DBConnect dbConnection = null;
		try {
			dbConnection = establishLiveConnection();
			String query = "SELECT "
					+ "ORIGIN_KM, ADJ_EAC, ADJ_DIR, ADJ_KM, AFFECTED_EQT "
					+ "FROM DBO.EAC_AFFECT_EAC_EQT "
					+ "WHERE "
					+ "ORIGIN_EAC=? AND ORIGIN_DIR=? AND ORIGIN_KM>? AND ORIGIN_KM<? AND CLOSURE_TYPE=?";

			float smallerKM = startKM>endKM?endKM:startKM;
			float largerKM = startKM>endKM?startKM:endKM;
			String totalClosureType = "TOTAL";
			String nonTotalClosureType = "NON_TOTAL";
			
			PreparedStatement prepStatement = dbConnection.prepareStatement(query);
			prepStatement.setString(1, eaID);
			prepStatement.setInt(2, dir);
			prepStatement.setFloat(3, smallerKM);
			prepStatement.setFloat(4, largerKM);
			prepStatement.setString(5, isTotalClosure?totalClosureType:nonTotalClosureType);
			
			ResultSet rs = dbConnection.executeQueryPStmt(prepStatement);
			while(rs.next()){
				float originEACKM = rs.getFloat("ORIGIN_KM");
				String affectedEACID = rs.getString("ADJ_EAC");
				int affectedDir = rs.getInt("ADJ_DIR");
				float affectedEACKM = rs.getFloat("ADJ_KM");
				String affectedEqtID = rs.getString("AFFECTED_EQT");
				
				LOG.info(
						"EAC AFFECTED ADJ-EAC ::: EAC["+eaID+"] "
						+ "DIR["+dir+"] "
						+ "["+startKM+"km ~ "+endKM+"km] "
						+ (isTotalClosure?"TotalClosure":"NonTotalClosure")
						+ " affected "
						+ "EAC["+affectedEACID+"] "
						+ "DIR["+affectedDir+"] "
						+ "@["+affectedEACKM+"km] "
						+ "Equipemnt["+affectedEqtID+"]");
				
				result.add(new AdjoiningEACRecord(eaID, dir, originEACKM, isTotalClosure, 
						affectedEACID, affectedDir, affectedEACKM, affectedEqtID));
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

	private String getEqtTypeFromID(String eqtID) {
		if (eqtID.startsWith("RVMS")) {
			return EquipmentType.RVMS;
		}
		if (eqtID.startsWith("CVMS")) {
			return EquipmentType.CVMS;
		}
		return null;
	}
	
	private void recordEqt(String EqtID, int locCode, float kmMarking,
			String zoneType, int zoneTypeCode) {
		AVMSSign eqt = new AVMSSign(EqtID, locCode, kmMarking, zoneType,
				zoneTypeCode);
		String eqtType = this.getEqtTypeFromID(EqtID);
		eqt.setEqtCtrlType(eqtType);
		if (eqtType.equals(EquipmentType.RVMS)
				|| eqtType.equals(EquipmentType.CVMS)) {
			this.affectedAVMS.addElement(eqt);
		}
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

	private int azVmsCount = 0;
	private int jzVmsCount = 0;
	private int gzVmsCount = 0;

	public int getEaEndOfAZScaled() {
		return eaEndOfAZScaled;
	}

	public float getEaEndOfAZ() {
		return ((float)eaEndOfAZScaled) / scaleFactor;
	}

	public int getEaEndOfJZScaled() {
		return eaEndOfJZScaled;
	}

	public float getEaEndOfJZ() {
		return ((float)eaEndOfJZScaled) / scaleFactor;
	}

	public int getEaEndOfGZScaled() {
		return eaEndOfGZScaled;
	}

	public float getEaEndOfGZ() {
		return ((float)eaEndOfGZScaled) / scaleFactor;
	}

	public void setEaEndOfAZScaled(int eaEndOfAZScaled) {
		this.eaEndOfAZScaled = eaEndOfAZScaled;
	}

	public void setEaEndOfJZScaled(int eaEndOfJZScaled) {
		this.eaEndOfJZScaled = eaEndOfJZScaled;
	}

	public void setEaEndOfGZScaled(int eaEndOfGZScaled) {
		this.eaEndOfGZScaled = eaEndOfGZScaled;
	}
}
