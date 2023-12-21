package itransport.tem.ruleengine;

import java.sql.SQLException;
import java.util.Hashtable;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import ilog.rules.dbms.IlrDbDataSource;
import ilog.rules.engine.IlrContext;
import ilog.rules.engine.IlrParameterMap;
import itransport.tem.common.TEMEvent;
import itransport.tem.common.emas.LUSSign;
import itransport.tem.common.emas.TEDSign;
import itransport.tem.common.it.FaxCmd;
import itransport.tem.common.it.PageCmd;
import itransport.tem.common.it.PhoneCmd;
import itransport.tem.ime.TEMException;
import itransport.tem.ruleengine.db.CurrentSitePlanStatus;
import itransport.tem.ruleengine.db.CurrentSitePlanStatusSelection;
import itransport.tem.ruleengine.db.DbSource;
import itransport.tem.ruleengine.db.EwayObject;
import itransport.tem.ruleengine.db.ObjectList;
import itransport.tem.ruleengine.db.SimulatingLockPlan;
import itransport.tem.ruleengine.emas.LUSSignDetail;
import itransport.tem.ruleengine.emas.TEDSignDetail;
import itransport.tem.utils.TEMPpty;

/**
 * TEMRuleContext
 */
public class TEMRuleContext extends IlrContext {
	private static final long serialVersionUID = 6636354616294845315L;

	private static final Log LOG = LogFactory.getLog(TEMRuleContext.class);

	private Hashtable curSitePlanStatusTbl;
	private TEMPlanDetail plan;
	private TEMEventDetail theEvent;
	private TEMEventDetail event1;
	private TEMEventDetail event2;
	private boolean singleEvent;
	private Config config;
	private ObjectList objectList;
	private Hashtable planLockStatusTbl;
	private int cnt;
	private boolean affectedARSite;
	private boolean sendPlanPeriodically;

	public TEMRuleContext() {
		// super(TEMRuleset.temRuleset);
		super(TEMPpty.temRuleset);

		this.singleEvent = true;
		this.planLockStatusTbl = new Hashtable();
		this.affectedARSite = false;
		this.sendPlanPeriodically = false;
		executeInitialRule();
		LOG.debug(System.currentTimeMillis() + " Finished new TEMRuleContext()");
	}

	public TEMRuleContext(final TEMEventDetail event) {
		// super(TEMRuleset.temRuleset);
		super(TEMPpty.temRuleset);

		this.singleEvent = true;
		this.planLockStatusTbl = new Hashtable();
		this.affectedARSite = false;
		this.sendPlanPeriodically = false;
		this.theEvent = event;
		final IlrParameterMap param = new IlrParameterMap();
		param.setParameter("ilogMaintain", false);

		setParameters(param);
		executeInitialRule();
		LOG.debug(System.currentTimeMillis() + " Finished new TEMRuleContext(TEMEventDetail event)");
	}

	public TEMRuleContext(final TEMEventDetail event, final int count, final Hashtable planLockStatusTable) {
		// super(TEMRuleset.temRuleset);
		super(TEMPpty.temRuleset);

		this.singleEvent = true;
		this.planLockStatusTbl = new Hashtable();
		this.affectedARSite = false;
		this.sendPlanPeriodically = false;
		setCurSitePlanStatusTable();
		this.theEvent = event;
		this.cnt = count;
		this.planLockStatusTbl = planLockStatusTable;
		final IlrParameterMap param = new IlrParameterMap();
		param.setParameter("ilogMaintain", false);
		param.setParameter("siteLockStatusTable", this.planLockStatusTbl);
		setParameters(param);
		executeInitialRule();
		LOG.debug(System.currentTimeMillis()
				+ " Finished new TEMRuleContext(final TEMEventDetail event, final int count, final Hashtable planLockStatusTable)");
	}

	public TEMRuleContext(final TEMEventDetail e1, final TEMEventDetail e2, final int count,
			final Hashtable planLockStatusTable) {
		// super(TEMRuleset.temRuleset);
		super(TEMPpty.temRuleset);

		this.singleEvent = true;
		this.planLockStatusTbl = new Hashtable();
		this.affectedARSite = false;
		this.sendPlanPeriodically = false;
		setCurSitePlanStatusTable();
		this.cnt = count;
		this.event1 = e1;
		this.event2 = e2;

		this.event1.setMultiEventType(2);
		this.event2.setMultiEventType(1);

		this.planLockStatusTbl = planLockStatusTable;
		final IlrParameterMap param = new IlrParameterMap();
		param.setParameter("ilogMaintain", false);
		param.setParameter("siteLockStatusTable", this.planLockStatusTbl);
		setParameters(param);
		executeInitialRule();
		LOG.debug(System.currentTimeMillis()
				+ " Finished new TEMRuleContext(final TEMEventDetail e1, final TEMEventDetail e2, final int count, final Hashtable planLockStatusTable)");

	}

	public TEMRuleContext(final Vector eventVec) {
		// super(TEMRuleset.temRuleset);
		super(TEMPpty.temRuleset);
		this.singleEvent = true;
		this.planLockStatusTbl = new Hashtable();
		this.affectedARSite = false;
		this.sendPlanPeriodically = false;

		try {
			if (eventVec.size() > 1) {
				this.event1 = new TEMEventDetail((TEMEvent) eventVec.elementAt(0));
				this.event2 = new TEMEventDetail((TEMEvent) eventVec.elementAt(1));

				this.event1.setMultiEventType(2);
				this.event2.setMultiEventType(1);

				this.singleEvent = false;
			} else {
				this.theEvent = new TEMEventDetail((TEMEvent) eventVec.firstElement());
			}
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		final IlrParameterMap param = new IlrParameterMap();
		param.setParameter("ilogMaintain", false);
		setParameters(param);
		executeInitialRule();
		LOG.debug(System.currentTimeMillis() + " Finished new TEMRuleContext(final Vector eventVec)");

	}

	public TEMRuleContext(final TEMEventDetail e1, final TEMEventDetail e2, boolean isEaMultiple) {
		// super(TEMRuleset.temRuleset);
		super(TEMPpty.temRuleset);

		this.singleEvent = true;
		this.planLockStatusTbl = new Hashtable();
		this.affectedARSite = false;
		this.sendPlanPeriodically = false;
		this.event1 = e1;
		this.event2 = e2;

		if (!isEaMultiple) {
			this.event1.setMultiEventType(2);
			this.event2.setMultiEventType(1);
		}

		this.singleEvent = false;

		final IlrParameterMap param = new IlrParameterMap();
		param.setParameter("ilogMaintain", false);
		setParameters(param);

		executeInitialRule();
		LOG.debug(System.currentTimeMillis()
				+ " Finished new TEMRuleContext(final TEMEventDetail e1, final TEMEventDetail e2)");
	}

	public TEMRuleContext(final TEMEventDetail e1, final TEMEventDetail e2, final int caseIndex) {
		// super(TEMRuleset.temRuleset);
		super(TEMPpty.temRuleset);

		try {
			this.singleEvent = true;
			this.planLockStatusTbl = new Hashtable();
			this.affectedARSite = false;
			this.sendPlanPeriodically = false;
			this.event1 = e1;
			this.event2 = e2;

			this.event1.setMultiEventType(2);
			this.event1.setEventTypeVMSMsg();
			this.event2.setMultiEventType(1);
			this.event2.setEventTypeVMSMsg();

			if (caseIndex == 0) {
				this.event1.setMultiEventType(-1);
			}
			if (caseIndex == 1) {
				this.event2.setMultiEventType(-1);
			}
			this.singleEvent = false;
			final IlrParameterMap param = new IlrParameterMap();
			param.setParameter("ilogMaintain", false);
			setParameters(param);
			executeInitialRule();
			LOG.debug(System.currentTimeMillis() + " Finished new TEMRuleContext(..)");
		} catch (Exception exc) {
			LOG.error("Exception caught: " + exc.getMessage(), exc);
		}
	}

	public TEMRuleContext(final TEMEventDetail e1, final TEMEventDetail e2, final int caseIndex, final int count,
			final Hashtable planLockStatusTable) {
		// super(TEMRuleset.temRuleset);
		super(TEMPpty.temRuleset);

		this.singleEvent = true;
		this.planLockStatusTbl = new Hashtable();
		this.affectedARSite = false;
		this.sendPlanPeriodically = false;
		setCurSitePlanStatusTable();
		this.cnt = count;
		LOG.debug(System.currentTimeMillis() + " finished super(ruleset)");
		this.event1 = e1;
		this.event2 = e2;

		this.event1.setMultiEventType(2);
		this.event2.setMultiEventType(1);

		if (caseIndex == 0) {
			this.event1.setMultiEventType(-1);
		}
		if (caseIndex == 1) {
			this.event2.setMultiEventType(-1);
		}
		this.singleEvent = false;
		this.planLockStatusTbl = planLockStatusTable;
		final IlrParameterMap param = new IlrParameterMap();
		param.setParameter("ilogMaintain", false);
		param.setParameter("siteLockStatusTable", this.planLockStatusTbl);
		setParameters(param);
		executeInitialRule();
		LOG.debug(System.currentTimeMillis()
				+ " Finished new TEMRuleContext(final TEMEventDetail e1, final TEMEventDetail e2, final int caseIndex, final int count, final Hashtable planLockStatusTable)");
	}

	private void assertIlr(final Object obj) {

		insert(obj); // insert is similar to assert
	}

	public final void assertMainForSingleIR() {
		try {
			this.plan = new TEMPlanDetail();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}

		assertIlr(this.theEvent);
		assertIlr(this.plan);

		LOG.debug("Finished assertMainForSingleIR()");
	}

	public final void assertMainForSingleEaIR() {
		LOG.debug("assertMainForSingleEaIR");
		try {
			this.plan = new TEMPlanDetail();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}

		assertIlr(this.theEvent);
		assertIlr(this.plan);
		LOG.debug("Finished assertMainForSingleEaIR()");
	}

	public final void assertMainForTwoIROnSameEway() {
		try {
			this.plan = new TEMPlanDetail();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertIlr(this.event1);
		assertIlr(this.event2);
		assertIlr(this.plan);
		LOG.debug("Finished assertMainForTwoIROnSameEway()");
	}

	public final void assertMainForTwoEaIRs() {
		try {
			this.plan = new TEMPlanDetail();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}

		LOG.debug("assertMainForTwoEaIRs_this.event1= " + this.event1);
		LOG.debug("assertMainForTwoEaIRs_this.event2= " + this.event2);

		// to consider the last updated IR as the main IR
		// assertIlr(this.event1);
		// assertIlr(this.event2);

		assertIlr(this.event2);
		assertIlr(this.event1);

		assertIlr(this.plan);

		LOG.debug("Finished assertMainForTwoEaIRs()");
	}

	public final void assertMainForEaIREwayDirectExit() {
		try {
			this.plan = new TEMPlanDetail();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}

		assertIlr(this.event1);
		assertIlr(this.event2);

		assertIlr(this.plan);

		LOG.debug("Finished assertMainForEaIREwayDirectExit()");
	}

	public final void assertMainForEaIREwayExitThruCN() {
		try {
			this.plan = new TEMPlanDetail();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}

		assertIlr(this.event1);
		assertIlr(this.event2);

		assertIlr(this.plan);

		LOG.debug("Finished assertMainForEaIREwayExitThruCN()");
	}

	public final void assertMainForEaIRonCNSpreadToEwayExit() {
		try {
			this.plan = new TEMPlanDetail();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}

		assertIlr(this.event1);
		assertIlr(this.event2);

		assertIlr(this.plan);

		LOG.debug("Finished assertMainForEaIRonCNSpreadToEwayExit()");
	}

	public final void assertMainForTwoIROnArterialRoad() {
		try {
			this.plan = new TEMPlanDetail();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertIlr(this.event1);
		assertIlr(this.plan);
		LOG.debug("Finished assertMainForTwoIROnArterialRoad()");
	}

	public final void assertConfigForSingleEwayIR() {
		this.config = new Config();
		this.config.setupForSingleEway(this.theEvent);
		assertIlr(this.config);
		LOG.debug("Finished assertConfigForSingleEwayIR()");
	}

	public final void assertConfigForSingleTunnelIR() {
		this.config = new Config();
		this.config.setupForSingleTunnel(this.theEvent);
		assertIlr(this.config);
		LOG.debug("Finished assertConfigForSingleTunnelIR()");
	}

	public final void assertConfigForSingleEwayTunnelIR() {
		this.config = new Config();
		this.config.setupForSingleEwayTunnel(this.theEvent);
		assertIlr(this.config);
		LOG.debug("Finished assertConfigForSingleEwayTunnelIR()");
	}

	public final void assertConfigForSingleEaIR() {
		LOG.debug("assertConfigForSingleEaIR"); // YL

		this.config = new Config();
		this.config.setupForSingleEaIR(this.theEvent);

		assertIlr(this.config);
		LOG.debug("Finished assertConfigForSingleEaIR()");
	}

	public final void assertConfigForSingleArterialRoadIR() {
		this.config = new Config();
		this.config.setupForSingleArterialRoad();
		this.config.setLockStatusTable(this.planLockStatusTbl);
		assertIlr(this.config);
		LOG.debug("Finished assertConfigForSingleArterialRoadIR()");
	}

	public final void assertConfigForARRelatedEwayIR() {
		this.config = new Config();
		this.config.setupForSingleEwayTunnel(this.theEvent);
		this.config.setupForSingleArterialRoad();
		this.config.setLockStatusTable(this.planLockStatusTbl);
		assertIlr(this.config);
		LOG.debug("Finished assertConfigForARRelatedEwayIR()");
	}

	public final void assertConfigForTwoIROnSameEway() {
		this.config = new Config();
		this.config.setupForTwoIROnSameEway(this.event1, this.event2);
		this.config.setupForSingleArterialRoad();
		this.config.setLockStatusTable(this.planLockStatusTbl);
		assertIlr(this.config);
		LOG.debug("Finished assertConfigForTwoIROnSameEway()");
	}

	public final void assertConfigForTwoIRDiffTypeOnSameEway() {
		this.config = new Config();
		this.config.setupForTwoIRDiffTypeOnSameEway(this.event1, this.event2);
		assertIlr(this.config);
		LOG.debug("Finished assertConfigForTwoIRDiffTypeOnSameEway()");
	}

	public final void assertConfigForEaIREwayDirectExit() {
		LOG.debug("assertConfigForEaIREwayDirectExit");

		this.config = new Config();
		this.config.setupForEaIREwayDirectExit(this.event1, this.event2);

		assertIlr(this.config);
		LOG.debug("Finished assertConfigForEaIREwayDirectExit");
	}

	public final void assertConfigForEaIREwayExitThruCN() {
		LOG.debug("assertConfigForEaIREwayExitThruCN");

		this.config = new Config();
		this.config.assertConfigForEaIREwayExitThruCN(this.event1, this.event2);

		assertIlr(this.config);
		LOG.debug("Finished assertConfigForEaIREwayExitThruCN");
	}

	public final void assertConfigEaIRonCNSpreadToEwayExit() {
		LOG.debug("assertConfigEaIRonCNSpreadToEwayExit");

		this.config = new Config();
		this.config.assertConfigEaIRonCNSpreadToEwayExit(this.event1, this.event2);

		assertIlr(this.config);
		LOG.debug("Finished assertConfigEaIRonCNSpreadToEwayExit");
	}

	public final void assertConfigForTwoEaIRs() throws SQLException {
		this.config = new Config();

		// YL
		this.config.setupForTwoEaIRs(this.event1, this.event2);

		assertIlr(this.config);
		LOG.debug("Finished assertConfigForTwoEaIR()");
	}
	
	public final void assertConfigForTwoEaIRs(final int linkingScenarioNo) throws SQLException {
		this.config = new Config();
		this.config.setupForTwoEaIRs(this.event1, this.event2);
		this.config.setLinkingScenarioNo(linkingScenarioNo);
		
		assertIlr(this.config);
		LOG.debug("Finished assertConfigForTwoEaIR()");
	}


	public final void assertConfigForTwoIROnArterialRoad() {
		this.config = new Config();
		this.config.setupForSingleArterialRoad();
		this.config.setLockStatusTable(this.planLockStatusTbl);
		assertIlr(this.config);
		LOG.debug("Finished assertConfigForTwoIROnArterialRoad()");
	}

	public final void assertObjectListForSingleOpenEwayIR() {
		this.objectList = new ObjectList();
		assertIlr(this.objectList);
		LOG.debug("Finished assertObjectListForSingleOpenEwayIR()");
	}

	public final void assertObjectListForSingleTunnelIR() {
		this.objectList = new ObjectList();
		assertIlr(this.objectList);
		LOG.debug("Finished assertObjectListForSingleTunnelIR()");
	}

	public final void assertObjectListForSingleEwayTunnelIR() {
		this.objectList = new ObjectList();
		assertIlr(this.objectList);

		// YL
		// LOG.debug("yl123_this.objectList= " + this.objectList);

		LOG.debug("Finished assertObjectListForSingleEwayTunnelIR()");
	}

	public final void assertObjectListForSingleEaIR() {

		LOG.debug("assertObjectListForSingleEaIR");

		this.objectList = new ObjectList();
		assertIlr(this.objectList);

		// LOG.debug("yl123_objectlist_avms= " + this.objectList.getAffectedAVMS().size());
		// LOG.debug("yl123_objectlist_fms= " + this.objectList.getAffectedFMSList().size());

		LOG.debug("Finished assertObjectListForSingleEaIR()");
	}

	public final void assertObjectListForSingleArterialRoadIR() {
		this.objectList = new ObjectList();
		if (TEMPpty.glideSimuOn) {
			final int ds = DSSimulator.getDSSimulatedValue(this.cnt, TEMPpty.highDsTimes, TEMPpty.dsSimulType);
			this.objectList.setSimulatedDS(ds);
		}

		if (theEvent.getRoadName().equals("PENANG ROAD")) {
			Vector FCTObjects = objectList.getAllAffectedEqt(1, "FCT");
			for (int i = 0; i < FCTObjects.size(); i++) {
				EwayObject eo = (EwayObject) FCTObjects.elementAt(i);
				if (eo.getObjType().equals("LUS")) {
					float kmMark = eo.getRefPoint();
					LUSSignDetail lus = new LUSSignDetail(eo.getObjID());
					lus.setKmMark(kmMark);
					lus.setEventNo(-2);
					lus.setSysID("ST");
					insert(lus);
				}
			}
		}

		this.objectList.setAffectedSiteList(this.theEvent);
		if (this.objectList.getAffectedSiteInfoList().size() > 0) {
			this.objectList.setSiteDetailedInfo();
			this.affectedARSite = true;
			this.sendPlanPeriodically = true;
		}
		assertIlr(this.objectList);
		final Vector affectedSiteList = this.objectList.getAffectedSiteInfoList();
		for (int k = 0; k < affectedSiteList.size(); k++) {
			final SiteInfo si = (SiteInfo) affectedSiteList.elementAt(k);
			final String siteID = String.valueOf(si.getSiteID());
			final int siteIDInt = Integer.parseInt(siteID);
			final int dss = si.getDS();
			final char targetPhase = si.getPhaseID();
			assertIlr(si);
			if (this.cnt == 0) {
				LOG.debug("DS: " + dss + "  " + "Site ID: " + siteID + "        TargetPhase: " + targetPhase);
				planLockStatusTbl.put(new Integer(siteIDInt), new Integer(0));
			}
		}

		LOG.debug("Finished assertObjectListForSingleArterialRoadIR()");
	}

	public final void assertObjectListForARRelatedEwayIR() {
		LOG.debug("Starting assertObjectListForARRelatedEwayIR()");
		this.objectList = new ObjectList();
		if (theEvent.getRoadName().equals("KPE"))
			objectList.setAffectedEqtMainEwayKPE(this.theEvent, this.config.getKPEAERDistance());
		else
			this.objectList
					.setAffectedEqtMainEway(this.theEvent, this.config.getTIDCount(), this.config.getExitCount(),
							this.config.getEndPointOfAlertZone(), this.config.getAffectedTSDRange());

		// Adj Exit count is lesser by one because the connecting point of 2 Eway will also have 1 exit.
		objectList.setAffectedEqtAdjITEway(this.theEvent, this.config.getTIDCount(), this.config.getExitCount(),
				this.config.getAdjTIDCount(), this.config.getAdjExitCount() - 1, this.config.getExitDRef());

		if (TEMPpty.glideSimuOn) {
			final int ds = DSSimulator.getDSSimulatedValue(this.cnt, TEMPpty.highDsTimes, TEMPpty.dsSimulType);
			this.objectList.setSimulatedDS(ds);
		}
		this.objectList.setAffectedSiteList(this.theEvent);
		if (this.objectList.getAffectedSiteInfoList().size() > 0) {
			this.objectList.setSiteDetailedInfo();
			this.affectedARSite = true;
			this.sendPlanPeriodically = true;
		}
		assertIlr(this.objectList);
		final Vector affectedSiteList = this.objectList.getAffectedSiteInfoList();
		for (int k = 0; k < affectedSiteList.size(); k++) {
			final SiteInfo si = (SiteInfo) affectedSiteList.elementAt(k);
			final String siteID = String.valueOf(si.getSiteID());
			final int siteIDInt = Integer.parseInt(siteID);
			final int dss = si.getDS();
			final char targerPhase = si.getPhaseID();
			assertIlr(si);
			if (this.cnt == 0) {
				LOG.debug("DS: " + dss + "  " + "Site ID: " + siteID + "        TargetPhase: " + targerPhase);
				planLockStatusTbl.put(new Integer(siteIDInt), new Integer(0));
			}
		}

		LOG.debug("Finished assertObjectListForARRelatedEwayIR()");
	}

	public final void assertObjectListForTwoIROnSameEway() {
		this.objectList = new ObjectList();
		assertIlr(this.objectList);
		LOG.debug("Finished assertObjectListForTwoIROnSameEway()");
	}

	public final void assertObjectListForTwoEaIRs() {
		this.objectList = new ObjectList();
		assertIlr(this.objectList);
		LOG.debug("Finished assertObjectListForTwoEaIRs()");
	}

	public final void assertObjectListForTwoIROnSameEwayARRelated() {
		TEMEventDetail dnStreanEvent = null;
		if (this.event1.getDir() == 1) {
			if (this.event1.getDnPointKm() > this.event2.getDnPointKm()) {
				dnStreanEvent = this.event1;
			} else {
				dnStreanEvent = this.event2;
			}
		} else if (this.event1.getDnPointKm() < this.event2.getDnPointKm()) {
			dnStreanEvent = this.event1;
		} else {
			dnStreanEvent = this.event2;
		}
		this.theEvent = dnStreanEvent;
		assertObjectListForARRelatedEwayIR();
		LOG.debug("Finished assertObjectListForTwoIROnSameEwayARRelated()");
	}

	public final void assertObjectListForTwoIROnArterialRoad() {
		this.objectList = new ObjectList();
		if (TEMPpty.glideSimuOn) {
			final int ds = DSSimulator.getDSSimulatedValue(this.cnt, TEMPpty.highDsTimes, TEMPpty.dsSimulType);
			this.objectList.setSimulatedDS(ds);
		}
		this.objectList.setAffectedSiteList(this.event1, this.event2);
		if (this.objectList.getAffectedSiteInfoList().size() > 0) {
			this.objectList.setSiteDetailedInfo();
			this.affectedARSite = true;
			this.sendPlanPeriodically = true;
		}
		assertIlr(this.objectList);
		final Vector affectedSiteList = this.objectList.getAffectedSiteInfoList();
		for (int k = 0; k < affectedSiteList.size(); k++) {
			final SiteInfo si = (SiteInfo) affectedSiteList.elementAt(k);
			final String siteID = String.valueOf(si.getSiteID());
			final int siteIDInt = Integer.parseInt(siteID);
			final int dss = si.getDS();
			final char targetPhase = si.getPhaseID();
			assertIlr(si);
			if (this.cnt != 0) {
				continue;
			}
			LOG.debug("DS: " + dss + "  " + "Site ID: " + siteID + "        TargetPhase: " + targetPhase);
			if (isLocked(Integer.parseInt(siteID))) {
				this.planLockStatusTbl.put(new Integer(siteIDInt), new Integer(-1));
			} else {
				this.planLockStatusTbl.put(new Integer(siteIDInt), new Integer(0));
			}
		}
		LOG.debug("Finished assertObjectListForTwoIROnArterialRoad()");
	}

	public final TEMPlanDetail getPlanForSingleEwayIR() {
		LOG.debug("Starting getPlanForSingleEwayIR()");
		assertMainForSingleIR();
		assertConfigForSingleEwayIR();
		assertObjectListForSingleOpenEwayIR();
		final int nrule = fireAllRules();
		LOG.debug("Nb rules fired for SingleEwayIR Plan: " + nrule);
		this.plan.getTEDSigns().removeAllElements();
		clearBuffer();
		return this.plan;
	}

	public final TEMPlanDetail getPlanForSingleTunnelIR() {
		LOG.debug("Starting getPlanForSingleTunnelIR()");
		assertMainForSingleIR();
		assertConfigForSingleTunnelIR();
		assertObjectListForSingleTunnelIR();
		final int nrule = fireAllRules();
		LOG.debug("Nb rules fired for SingleTunnelIR Plan: " + nrule);
		clearBuffer();
		return this.plan;
	}

	// Single Eway or Tunnel IR
	public final TEMPlanDetail getPlanForSingleEwayTunnelIR() {
		LOG.debug("Starting getPlanForSingleEwayTunnelIR()");
		assertMainForSingleIR();
		assertConfigForSingleEwayTunnelIR();
		assertObjectListForSingleEwayTunnelIR();
		final int nrule = fireAllRules();
		LOG.debug("Nb rules fired for SingleEwayTunnelIR Plan: " + nrule);
		clearBuffer();
		return this.plan;
	}

	// Single EMAS Arterial IR
	public final TEMPlanDetail getPlanForSingleEaIR() {
		LOG.debug("getPlanForSingleEaIR IR " + this.theEvent.getIrId());
		assertMainForSingleEaIR();
		assertConfigForSingleEaIR();
		assertObjectListForSingleEaIR();
		final int nrule = fireAllRules();
		LOG.debug("Nb rules fired for SingleEaIR Plan: " + nrule);
		clearBuffer();
		return this.plan;
	}

	public final TEMPlanDetail getPlanForSingleArterialRoadIR() {
		LOG.debug("Starting getPlanForSingleArterialRoadIR()");
		assertMainForSingleIR();
		assertConfigForSingleArterialRoadIR();
		assertObjectListForSingleArterialRoadIR();
		final int nrule = fireAllRules();
		LOG.debug("Nb rules fired for SingleArterialRoadIR Plan: " + nrule);
		this.planLockStatusTbl = (Hashtable) execute().getObjectValue("siteLockStatusTable");
		clearBuffer();
		return this.plan;
	}

	public final TEMPlanDetail getPlanForARRelatedEwayIR() {
		LOG.debug("Starting getPlanForARRelatedEwayIR()");
		assertMainForSingleIR();
		assertConfigForARRelatedEwayIR();
		assertObjectListForARRelatedEwayIR();
		final int nrule = fireAllRules();
		LOG.debug("Nb rules fired for ARRelatedEwayIR Plan: " + nrule);
		this.planLockStatusTbl = (Hashtable) execute().getObjectValue("siteLockStatusTable");
		clearBuffer();
		return this.plan;
	}

	public final TEMPlanDetail getPlanForTwoIRonSameEway() {
		LOG.debug("Starting getPlanForTwoIRonSameEway()");
		assertMainForTwoIROnSameEway();
		assertConfigForTwoIROnSameEway();
		assertObjectListForTwoIROnSameEway();
		final int nrule = fireAllRules();
		LOG.debug("Nb rules fired for TwoIRonSameEway Plan: " + nrule);
		clearBuffer();
		return this.plan;
	}

	public final TEMPlanDetail getPlanForTwoIRDiffTypeonSameEway() {
		LOG.debug("Starting getPlanForTwoIRonSameEway()");
		assertMainForTwoIROnSameEway();
		assertConfigForTwoIRDiffTypeOnSameEway();
		assertObjectListForTwoIROnSameEway();
		final int nrule = fireAllRules();
		LOG.debug("Nb rules fired for TwoIRonSameEway Plan: " + nrule);
		clearBuffer();
		return this.plan;
	}

	public final TEMPlanDetail getPlanForTwoEaIRs() throws SQLException {
		LOG.debug("Starting getPlanForTwoEaIRs()");
		assertMainForTwoEaIRs();
		assertConfigForTwoEaIRs();
		assertObjectListForTwoEaIRs();
		final int nrule = fireAllRules();
		LOG.debug("Nb rules fired for TwoEaIRs Plan: " + nrule);
		clearBuffer();
		return this.plan;
	}
	
	public final TEMPlanDetail getPlanForTwoEaIRs(final int linkingScenarioNo) throws SQLException {
		LOG.debug("Starting getPlanForTwoEaIRs()");
		assertMainForTwoEaIRs();
		assertConfigForTwoEaIRs(linkingScenarioNo);
		//assertConfigForTwoEaIRs();
		assertObjectListForTwoEaIRs();
		final int nrule = fireAllRules();
		LOG.debug("Nb rules fired for TwoEaIRs Plan: " + nrule);
		clearBuffer();
		return this.plan;
	}

	/**
	 * EAC with congestion spreading to EWAY direct exit
	 * 
	 * @return the plan
	 * @throws SQLException
	 */
	public final TEMPlanDetail getPlanForEaIREwayDirectExit() throws SQLException {
		LOG.debug("Starting getPlanForSingleEaIRsEwayDirectExit()");
		assertMainForEaIREwayDirectExit();
		assertConfigForEaIREwayDirectExit();
		assertObjectListForSingleEaIR();
		final int nrule = fireAllRules();
		LOG.debug("Nb rules fired for Different EaIRsEwayDirectExit Plan: " + nrule);
		clearBuffer();
		return this.plan;
	}

	/**
	 * EAC with congestion spreading to EWAY exit through connecting road
	 * 
	 * @return the plan
	 * @throws SQLException
	 */
	public final TEMPlanDetail getPlanForEaIREwayExitThruCN() throws SQLException {
		LOG.debug("Starting getPlanForEaIREwayExitThruCN()");
		assertMainForEaIREwayExitThruCN();
		assertConfigForEaIREwayExitThruCN();
		assertObjectListForSingleEaIR();
		final int nrule = fireAllRules();
		LOG.debug("Nb rules fired for Different EaIREwayExitThruCN Plan: " + nrule);
		clearBuffer();
		return this.plan;
	}

	/**
	 * EAC on connecting road with congestion spreading to EWAY exit
	 * 
	 * @return the plan
	 * @throws SQLException
	 */
	public final TEMPlanDetail getPlanForEaIRonCNSpreadToEwayExit() throws SQLException {
		LOG.debug("Starting getPlanForEaIRonCNSpreadToEwayExit()");
		assertMainForEaIRonCNSpreadToEwayExit();
		assertConfigEaIRonCNSpreadToEwayExit();
		assertObjectListForSingleEaIR();
		final int nrule = fireAllRules();
		LOG.debug("Nb rules fired for Different EaIRonCNSpreadToEwayExit Plan: " + nrule);
		clearBuffer();
		return this.plan;
	}

	public final TEMPlanDetail getPlanForTwoIRonSameEwayARRelated() {
		LOG.debug("Starting getPlanForTwoIRonSameEwayARRelated()");
		assertMainForTwoIROnSameEway();
		assertConfigForTwoIROnSameEway();
		assertObjectListForTwoIROnSameEwayARRelated();
		final int nrule = fireAllRules();
		LOG.debug("Nb rules fired for TwoIRonSameEwayARRelated Plan: " + nrule);
		clearBuffer();
		return this.plan;
	}

	public final TEMPlanDetail getPlanForTwoIRonSameEway(final TEMPlanDetail uncompletedPlan) {
		LOG.debug("Starting getPlanForTwoIRonSameEway()");
		assertMainForTwoIROnSameEway();
		assertConfigForTwoIROnSameEway();
		assertObjectListForTwoIROnSameEway();
		if (uncompletedPlan.getLUSSigns().size() > 0) {
			for (int kk = 0; kk < uncompletedPlan.getLUSSigns().size(); kk++) {
				final LUSSignDetail lus = new LUSSignDetail((LUSSign) uncompletedPlan.getLUSSigns().elementAt(kk));
				if (lus.getPicCode() == 0) {
					lus.setS1ZoneTypeCode(3);
				} else {
					lus.setS1ZoneTypeCode(lus.getPicCode());
				}
				assertIlr(lus);
			}
		}

		if (uncompletedPlan.getTEDSigns().size() > 0) {
			for (int mm = 0; mm < uncompletedPlan.getTEDSigns().size(); mm++) {
				assertIlr(new TEDSignDetail((TEDSign) uncompletedPlan.getTEDSigns().elementAt(mm)));
			}
		}

		final int nrule = fireAllRules();
		LOG.debug("Nb rules fired for TwoIRonSameEway Plan: " + nrule);
		clearBuffer();
		return this.plan;
	}

	public final TEMPlanDetail getPlanForTwoIRonSameEwayARRelated(final TEMPlanDetail uncompletedPlan) {
		LOG.debug("Starting getPlanForTwoIRonSameEwayARRelated()");
		assertMainForTwoIROnSameEway();
		assertConfigForTwoIROnSameEway();
		assertObjectListForTwoIROnSameEwayARRelated();
		if (uncompletedPlan.getLUSSigns().size() > 0) {
			for (int kk = 0; kk < uncompletedPlan.getLUSSigns().size(); kk++) {
				final LUSSignDetail lus = new LUSSignDetail((LUSSign) uncompletedPlan.getLUSSigns().elementAt(kk));
				if (lus.getPicCode() == 0) {
					lus.setS1ZoneTypeCode(3);
				} else {
					lus.setS1ZoneTypeCode(lus.getPicCode());
				}
				assertIlr(lus);
			}
		}

		if (uncompletedPlan.getTEDSigns().size() > 0) {
			for (int mm = 0; mm < uncompletedPlan.getTEDSigns().size(); mm++) {
				assertIlr(new TEDSignDetail((TEDSign) uncompletedPlan.getTEDSigns().elementAt(mm)));
			}
		}

		final int nrule = fireAllRules();
		LOG.debug("Nb rules fired for TwoIRonSameEwayARRelated Plan: " + nrule);
		clearBuffer();
		return this.plan;
	}

	public final TEMPlanDetail getPlanForTwoIRonArterialRoad() {
		LOG.debug("Starting getPlanForTwoIRonArterialRoad()");
		assertMainForTwoIROnArterialRoad();
		assertConfigForTwoIROnArterialRoad();
		assertObjectListForTwoIROnArterialRoad();
		final int nrule = fireAllRules();
		LOG.debug("Nb rules fired for TwoIRonArterialRoad Plan: " + nrule);
		this.planLockStatusTbl = (Hashtable) execute().getObjectValue("siteLockStatusTable");
		clearBuffer();
		return this.plan;
	}

	public final TEMPlanDetail getPlanOfTIDTTDTMDTSD() {
		LOG.debug("Starting getPlanOfTIDTTDTMDTSD()");
		if (this.singleEvent) {
			assertMainForSingleIR();
			assertConfigForSingleEwayIR();
			assertObjectListForSingleOpenEwayIR();
			final int nrule = fireAllRules();
			LOG.debug("Nb rules fired for PlanOfTIDTTDTMDTSD(singleEvent) Plan: " + nrule);
		} else {
			assertMainForTwoIROnSameEway();
			assertConfigForTwoIROnSameEway();
			assertObjectListForTwoIROnSameEway();
			final int nrule = fireAllRules();
			LOG.debug("Nb rules fired for PlanOfTIDTTDTMDTSD(mutlipleEvent) Plan: " + nrule);
		}
		this.plan.getTEDSigns().removeAllElements();
		clearBuffer();
		return this.plan;
	}

	public final TEMPlanDetail getPlanOfAll() {
		LOG.debug("Starting getPlanOfAll()");
		if (this.singleEvent) {
			assertMainForSingleIR();
			assertConfigForSingleEwayTunnelIR();
			assertObjectListForSingleEwayTunnelIR();
			final int nrule = fireAllRules();
			LOG.debug("Nb rules fired for All(singleEvent) Plan: " + nrule);
		} else {
			assertMainForTwoIROnSameEway();
			assertConfigForTwoIROnSameEway();
			assertObjectListForTwoIROnSameEway();
			final int nrule = fireAllRules();
			LOG.debug("Nb rules fired for All(mutlipleEvent) Plan: " + nrule);
		}
		clearBuffer();
		return this.plan;
	}

	public final TEMPlanDetail getFaxPagePhonePlan(final TEMEvent event) {
		LOG.debug("Starting getFaxPagePhonePlan()");
		try {
			this.plan = new TEMPlanDetail();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		final FaxCmd faxCmd = new FaxCmd();
		final PageCmd pageCmd = new PageCmd();
		final PhoneCmd phoneCmd = new PhoneCmd();
		assertIlr(faxCmd);
		assertIlr(pageCmd);
		assertIlr(phoneCmd);
		try {
			assertIlr(new TEMEventDetail(event));
		} catch (final TEMException e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		assertIlr(this.plan);
		final int nrule = fireAllRules();
		LOG.debug("Nb rules fired for FaxPagePhone Plan: " + nrule);
		clearBuffer();
		return this.plan;
	}

	public final Hashtable getPlanLockStatusTable() {
		LOG.debug("TEMRuleContext planLockStatusTable_ Size:" + this.planLockStatusTbl.size());
		return this.planLockStatusTbl;
	}

	public final boolean isAffectingSite() {
		return this.affectedARSite;
	}

	public final boolean toSendPlanPeriodically() {
		return this.sendPlanPeriodically;
	}

	public final void simulateLockPlan(final TEMPlanDetail plan) {
		if (TEMPpty.glideSimuOn) {
			final SimulatingLockPlan simulatingLockPlan = new SimulatingLockPlan(plan);
			simulatingLockPlan.lockPlan();
		}
	}

	public final void setCurSitePlanStatusTable() {
		final IlrDbDataSource dataSource = (new DbSource()).getDbSource();
		Vector curSitePlanStatusVector = new Vector();
		// ST: test memory leak
		if (this.curSitePlanStatusTbl == null) {
			this.curSitePlanStatusTbl = new Hashtable();
		}

		try {
			curSitePlanStatusVector = CurrentSitePlanStatus.loadObjects(dataSource,
					new CurrentSitePlanStatusSelection(), true);
		} catch (final Exception e) {
			LOG.error("Exception caught in setCurSitePlanStatusTable(): " + e.getMessage(), e);
		} finally {
			try {
				dataSource.disconnect();
			} catch (final Exception e) {
				LOG.error("Exception caught in setCurSitePlanStatusTable(): " + e.getMessage(), e);
			}
		}
		if (curSitePlanStatusVector != null) {
			for (int i = 0; i < curSitePlanStatusVector.size(); i++) {
				final int id = ((CurrentSitePlanStatus) curSitePlanStatusVector.elementAt(i)).getSiteID();
				this.curSitePlanStatusTbl.put(new Integer(id), curSitePlanStatusVector.elementAt(i));
			}
		}

		curSitePlanStatusVector = null;
	}

	public final boolean isLocked(final int siteID) {
		boolean out = false;
		if (this.curSitePlanStatusTbl.get(new Integer(siteID)) == null) {
			LOG.debug("Not found site " + siteID + " in table SITE_PLAN_STATUS");
		} else {
			final CurrentSitePlanStatus curSitePlanStatus = (CurrentSitePlanStatus) this.curSitePlanStatusTbl
					.get(new Integer(siteID));
			if ((curSitePlanStatus.getSpLocked() == 1) || (curSitePlanStatus.getSsLocks() == 1)
					|| (curSitePlanStatus.getOpLocked() == 1)) {
				out = true;
			}
		}
		return out;
	}

	public final void clearBuffer() {
		if (this.curSitePlanStatusTbl != null) {
			this.curSitePlanStatusTbl.clear();
		}
		this.curSitePlanStatusTbl = null;
		this.theEvent = null;
		this.event1 = null;
		this.event2 = null;
		this.config = null;
		this.objectList = null;
	}
}
