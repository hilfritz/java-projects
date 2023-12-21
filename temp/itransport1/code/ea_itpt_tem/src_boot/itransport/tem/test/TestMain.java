package itransport.tem.test;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import ilog.rules.dbms.IlrDbDataSource;
import ilog.rules.engine.IlrRuleInstance;
import itransport.tem.common.TEMEvent;
import itransport.tem.db.DBConnect;
import itransport.tem.exception.DAORuntimeException;
import itransport.tem.ime.TEMEngine;
import itransport.tem.ime.TEMException;
import itransport.tem.ruleengine.EventProcessor;
import itransport.tem.ruleengine.RuleEngine;
import itransport.tem.ruleengine.TEMEventDetail;
import itransport.tem.ruleengine.TEMPlanDetail;
import itransport.tem.ruleengine.TestTEMEvent;
import itransport.tem.ruleengine.TestTEMEventSelection;
import itransport.tem.ruleengine.db.DbSource;
import itransport.tem.ruleengine.db.SimulatingLockPlan;
import itransport.tem.utils.TEMPpty;

public class TestMain {
	// test tag
	private static TEMPpty ppty;
	private static final Log LOG = LogFactory.getLog(TestMain.class);

	// to get from tem.propertie file, variable FILE_NAME_TEMRULES=./data/Rule/TEMRules.irl
	static String ruleFileName = "";
	// private static IlrRuleset myRuleset;

	private static IlrDbDataSource myDbSource = null;

	/**
	 * 1st argument: 'single' for single events handling, 'multiple' for multiple events handling 2nd argument: IR_ID 1
	 * 3rd argument: IR_ID 2 For single events, the 2 ir_id provided represents the range of IR_ID for which the user
	 * wants to generate a plan For multiple events, the 2 ir_id are the two related incidents
	 * 
	 * @param args
	 * @throws TEMException
	 * @throws SQLException
	 * @throws DAORuntimeException
	 */

	// temp added by YL
	private static DBConnect establishTestConnection() throws SQLException {
		DBConnect dbconnectTest = null;
		try {
			LOG.trace("establishTestConnection");
			dbconnectTest = DBConnect.getTestConnection();
		} catch (SQLException exc) {
			LOG.error("Exception in establishing connection to test database", exc);
			throw exc;
		}
		return dbconnectTest;
	}

	// end YL

	public static void main(final String[] args) throws SQLException, TEMException, DAORuntimeException {

		// load the properties
		String[] args2 = null;

		TEMPpty temPpty = new TEMPpty(args[0]);
		LOG.trace("Properties loaded. " + temPpty.toString());

		args2 = new String[args.length - 1];
		for (int i = 1; i < args.length; i++) {
			args2[i - 1] = args[i];
		}

		// load the IR from the DB
		Hashtable htEvents = getEventsFromDB(args2);

		Hashtable htPlans = new Hashtable();
		TEMEvent event = null;
		TEMEvent event2 = null;
		TEMPlanDetail thePlan = null;

		Vector events = new Vector();
		Enumeration enumeration = htEvents.keys();
		LOG.trace("Event count:" + htEvents.size());

		while (enumeration.hasMoreElements()) {
			event = (TEMEvent) htEvents.get(enumeration.nextElement());

			LOG.debug("Processing event = " + event);

			// for each IR, check if single IR or multiple IR
			if (event != null) {
				if (event.getLinkIRID() == -1 || event.getLinkIRID() == 0) {
					thePlan = getPlanForSingleIR(event);
				} else {
					// (YL) temporary get the linked IR information from DB
					String sql = " SELECT IR_ID,TYPE,END_DATE,DIR," + "ROAD_NAME,UP_POINT,DN_POINT,UP_NODE_ID,"
							+ "DN_NODE_ID,LOC_TYPE,LOC_CODE,LOC_DETAIL," + "VERI_STATE,LANE_BLOCKAGE,CONGT_STATUS,"
							+ "CONGT_END_TIME,CONGT_END_POINT,TIME_OF_REMOVAL,LINK_IR_ID,"
							+ "TYPE_DETAIL from DBO.TEM_EVENT_TEST " + "WHERE IR_ID= " + event.getLinkIRID();

					LOG.trace("sql= " + sql);
					DBConnect conn = null;
					PreparedStatement pstmt = null;
					ResultSet rs = null;

					try {
						conn = establishTestConnection();
						pstmt = conn.prepareStatement(sql);
						rs = pstmt.executeQuery();

						while (rs.next()) {
							int IRID = rs.getInt(1);
							int type = rs.getInt(2);
							long EndTime = rs.getLong(3);
							int dir = rs.getInt(4);
							String RoadName = rs.getString(5);
							float UpPointKm = rs.getFloat(6);
							float DnPointKm = rs.getFloat(7);
							int UpNodeID = rs.getInt(8);
							int DnNodeID = rs.getInt(9);
							int LocType = rs.getInt(10);
							int LocCode = rs.getInt(11);
							String LocDetail = rs.getString(12);

							int VerifyState = rs.getInt(13);
							String LaneBlockage = rs.getString(14);
							int CongtStatus = rs.getInt(15);
							long CongtEndTime = rs.getLong(16);
							float EwayCongtEndPointKm = rs.getFloat(17);
							String CumCongtEndPointKm = rs.getString(17);
							long RemovalTime = rs.getLong(18);
							int LinkIRID = rs.getInt(19);
							int TypeDetail = rs.getInt(20);

							event2 = new TEMEvent();

							if (LocDetail != null) {
							} else {
								LocDetail = "null";
							}

							event2.setIRID(IRID);
							event2.setType(type);
							event2.setEndTime(EndTime);
							event2.setDir(dir);
							event2.setRoadName(RoadName);
							event2.setUpPointKm(UpPointKm);
							event2.setDnPointKm(DnPointKm);
							event2.setUpNodeID(UpNodeID);
							event2.setDnNodeID(DnNodeID);
							event2.setLocType(LocType);
							event2.setLocCode(LocCode);
							event2.setLocDetail(LocDetail.trim());
							event2.setVerifyState(VerifyState);
							event2.setLaneBlockage(LaneBlockage);
							event2.setCongtStatus(CongtStatus);
							event2.setCongtEndTime(CongtEndTime);
							event2.setEwayCongtEndPointKm(EwayCongtEndPointKm);
							event2.setCumCongtEndPointKm(CumCongtEndPointKm);
							event2.setWreckageRemovalTime(RemovalTime);
							event2.setLinkIRID(LinkIRID);
							event2.setTypeDetail(TypeDetail);
						}

						conn.closeStatement();
						pstmt.close();
						rs.close();

					} catch (SQLException e) {
						System.exit(0);
					}

					events.add(event2);
					events.add(event);
					if (!TEMEngine.checkAllLinkedIRCriteria(event, event2)) {
						LOG.error("Wrong request");
						return;
					}
					thePlan = multipleEventsProcess(events, new Hashtable(), new SimulatingLockPlan());
				}

				htPlans.put(event, thePlan);
			}
		}

		TEMEngine.setTEMSender(new TestSender());
		LOG.trace("Number of event processed:" + htEvents.size());
	}

	public static void loadPropertyFiles(final String propertyFileName, final String passwordFileName) {
		/*
		 * property_filename = new String[args.length]; property_filename = args; ppty = new TEMPpty(property_filename);
		 */
		setPpty(new TEMPpty(propertyFileName));

	}

	public static Hashtable getEventsFromDB(final String[] args) throws TEMException, SQLException {
		final TestTEMEventSelection eventSelect = new TestTEMEventSelection();
		setDBSource();

		// batch testing
		// if (args.length == 1) {
		// eventSelect.setAdditionalSQLSelection("IR_ID = " + args[0]);
		// } else if (args.length >= 2) {
		//
		// if (Integer.parseInt(args[0]) > Integer.parseInt(args[1])) {
		// eventSelect.setAdditionalSQLSelection("IR_ID >= " + args[1] + " and IR_ID <= " + args[0]
		// + " ORDER BY IR_ID ASC");
		// } else {
		// eventSelect.setAdditionalSQLSelection("IR_ID >= " + args[0] + " and IR_ID <= " + args[1]
		// + " ORDER BY IR_ID ASC");
		// }
		// }

		// one by one testing by entering one IR (single IR) or two IR (multiple)
		StringBuffer listIR = new StringBuffer();
		if (args.length > 0) {

			for (int i = 0; i < args.length; i++) {
				listIR.append(args[i]);
				if (i != args.length - 1)
					listIR.append(", ");
			}
			eventSelect
					.setAdditionalSQLSelection(" IR_ID in (" + String.valueOf(listIR) + ") ORDER by LINK_IR_ID DESC");
		}
		// -- Get ALL IR_ID from the DB
		Vector listTestCases = TestTEMEvent.loadObjects(myDbSource, eventSelect, true);

		disconnectDBSource();

		Hashtable hashtbl = new Hashtable();
		for (int i = 0; i < listTestCases.size(); i++) {
			final TestTEMEvent theCase = (TestTEMEvent) listTestCases.get(i);
			String roadName = theCase.getRoadName();
			TEMEvent theEvent = theCase.getTEMEvent();
			hashtbl.put(new Integer(theEvent.getIrId()), theEvent);
		}

		return hashtbl;

	}

	private static TEMPlanDetail getPlanForSingleIR(final TEMEvent theEvent) throws SQLException, TEMException {

		// TestILOGCtx context = null;
		Enumeration rulesInstances;

		// for each event, pass to event processor
		final Vector entVec = new Vector();
		entVec.add(theEvent);

		// Pass the TEMEventDetail object directly to singleEventProcess(...) method, because wrapping into EventProcessor modifies object attribute (roadName).
		// final EventProcessor entPro = new EventProcessor(entVec, theEvent.getIrId());
		// TEMEventDetail theProcessedEvent = entPro.getEvent();
		// LOG.debug("getPlanForSingleIR. RoadName=" + theProcessedEvent.getRoadName() + ", DnPoint=" + theProcessedEvent.getDnPointKm());

		final TEMPlanDetail plan = singleEventProcess(theEvent, new Hashtable(), new SimulatingLockPlan());

		// int irId = theProcessedEvent.getIrId();
		int irId = theEvent.getIrId();

		// because the irId of the plan = -1, set the irId to the current one
		if (plan != null)
			plan.setIRID(irId);
		// context.retractAll();
		// context.end();

		return plan;

	}

	private static TEMPlanDetail getPlanForMultipleIR(final TEMEventDetail theEvent1, final TEMEventDetail theEvent2)
			throws SQLException, TEMException {

		Vector listOfEvents = new Vector();
		listOfEvents.add(theEvent1);
		listOfEvents.add(theEvent2);

		TEMPlanDetail plan = null;

		// YL
		// LOG.trace("YL_theEvent1= " + theEvent1);
		// LOG.trace("theEvent2= " + theEvent2);

		if (theEvent1.getRoadName().equalsIgnoreCase(theEvent2.getRoadName())
				&& Math.abs(theEvent1.getDnPointKm() - theEvent2.getDnPointKm()) <= TEMPpty.alertZoneLengthMainWay
				&& theEvent1.getType() == theEvent2.getType()) {
			plan = getPlanFiringRulesOnceForTwoEvents(theEvent1, theEvent2);

			LOG.debug("\n=== FIRING RULES ONCE FOR 2 EVENTS === \n " + plan);

		} else {

			RuleEngine reng = new RuleEngine(listOfEvents, theEvent2.getIrId());
			TestILOGCtx agent1 = new TestILOGCtx(theEvent1);
			TEMPlanDetail plan1 = agent1.getPlanForSingleEwayTunnelIR();

			TestILOGCtx agent2 = new TestILOGCtx(theEvent2);
			TEMPlanDetail plan2 = agent2.getPlanForSingleEwayTunnelIR();

			plan = reng.getMergedPlansOnSameEway(plan1, plan2, theEvent1.getLocType(), theEvent2.getLocType());

			if (plan.getKPESignList().size() > 0) {
				TEMPlanDetail planTest = getPlanFiringRulesOnceForTwoEvents(theEvent1, theEvent2);
				plan.setKPESignList(planTest.getKPESignList());
			}

			LOG.debug("\n=== FIRING RULES FOR 2 EVENTS + MERGING === \n " + plan.getIRID() + "\n" + plan);

			// Empty working memory and agenda
			agent1.retractAll();
			agent1.end();
			agent2.retractAll();
			agent2.end();
		}

		int irId = theEvent1.getIrId();

		// because the irId of the plan = -1, set the irId to the current one
		plan.setIRID(irId);

		return plan;

	}

	private static void setDBSource() {
		if (myDbSource == null) {
			myDbSource = new DbSource().getDbSourceTest();
		}

	}

	private static void disconnectDBSource() throws SQLException {
		if (myDbSource != null) {
			myDbSource.disconnect();
		}
	}

	private static Vector prepareMultiEvents(TEMEventDetail theEvent1, TEMEventDetail theEvent2) throws SQLException,
			TEMException {

		// for each event, pass to event processor
		final EventProcessor entPro = new EventProcessor(theEvent1, theEvent2, theEvent2.getIrId());
		TEMEventDetail event = entPro.getEvent();

		TEMEventDetail event1 = entPro.getEvent1();
		TEMEventDetail event2 = entPro.getEvent2();

		boolean singleEventHandled = entPro.isSingleEventHandled();

		if (event != null)
			event.setKPEMultiEventType(-1);
		if (event1 != null)
			event1.setKPEMultiEventType(-1);
		if (event2 != null)
			event2.setKPEMultiEventType(-1);

		/**
		 * WangDa modified for MCE version
		 */
		if (event != null)
			event.setMceMultiEventType(-1);
		if (event1 != null)
			event1.setMceMultiEventType(-1);
		if (event2 != null)
			event2.setMceMultiEventType(-1);

		if (!singleEventHandled)
			if (TEMEngine.checkIntKPEPlan(event2, event1)) {
				event1.setKPEMultiEventType(1);
				event2.setKPEMultiEventType(1);
				LOG.trace("setKPEMultiEvent(true)");
			} else if (TEMEngine.checkIntMCEPlan(event2, event1)) {
				event1.setMceMultiEventType(1);
				event2.setMceMultiEventType(1);
			} else {
				event1.setKPEMultiEventType(0);
				event2.setKPEMultiEventType(0);
				event1.setMceMultiEventType(0);
				event2.setMceMultiEventType(0);
			}

		Vector listEvents = new Vector();

		listEvents.add(entPro.getEvent1());
		listEvents.add(entPro.getEvent2());

		return listEvents;

	}

	// This method fires ONCE the rules for the two events and generate one plan for both
	private static TEMPlanDetail getPlanFiringRulesOnceForTwoEvents(final TEMEventDetail event1,
			final TEMEventDetail event2) {

		TestILOGCtx context = null;
		Enumeration rulesInstances;
		TEMPlanDetail plan = null;
		Vector listOfEvents = new Vector();
		try {
			listOfEvents = prepareMultiEvents(event1, event2);

			int irId = 0;

			// create the files

			final TEMEventDetail eventDetail1 = (TEMEventDetail) listOfEvents.get(0);
			final TEMEventDetail eventDetail2 = (TEMEventDetail) listOfEvents.get(1);

			context = new TestILOGCtx(eventDetail1, eventDetail2, eventDetail2.getIrId());

			// List the rules in the agenda
			rulesInstances = context.enumerateInstances();
			while (rulesInstances.hasMoreElements()) {
				final IlrRuleInstance ri = (IlrRuleInstance) rulesInstances.nextElement();

				LOG.trace("Rules in the agenda = " + ri.getRuleName());
			}
			// Fire the rules in the agenda

			plan = context.getPlanForTwoIRonSameEway();
			irId = eventDetail1.getIrId();

			// because the irId of the plan = -1, set the irId to the current one
			plan.setIRID(irId);

			// Empty working memory and agenda
			context.retractAll();
			context.end();

		} catch (final Exception e) {

			LOG.trace("Exception in getPlanForMultipleEvents = " + e.getMessage(), e);
		}

		return plan;
	}

	public static void setPpty(TEMPpty pptyFile) {
		TestMain.ppty = pptyFile;
	}

	public static TEMPpty getPpty() {
		return ppty;
	}

	/**
	 * For multiple events always come in pair (event1 as the main event and event2 as secondary event)
	 * 
	 * @param events
	 *            - the TEM events
	 * @param planLockStatusTable
	 *            - the plan table
	 * @param planStatus
	 *            - the plan status
	 * 
	 * @return TEM plan
	 */
	private static TEMPlanDetail multipleEventsProcess(Vector events, Hashtable planLockStatusTable,
			SimulatingLockPlan planStatus) throws TEMException {
		TEMPlanDetail plan = new TEMPlanDetail();

		TEMEvent event1 = (TEMEvent) events.get(0);
		LOG.trace("TestMain_event1= " + event1);

		// Suharman 11Nov2013
		// To set EwayCongestionEndPoint
		if (event1.getCumCongtEndPointKm() != null && event1.getCumCongtEndPointKm().trim().length() > 0) {
			event1.setEwayCongtEndPointKm(Float.parseFloat(event1.getCumCongtEndPointKm()));
		}

		TEMEvent event2 = (TEMEvent) events.get(1);
		LOG.trace("TestMian_event2= " + event2);

		int irId = 0;

		if (event1.getLinkIRID() > 0) {
			irId = event1.getIrId();
			event2.setCumCongtEndPointKm(event1.getCumCongtEndPointKm());
		} else {
			irId = event2.getIrId();
		}

		RuleEngine ruleEngine = new RuleEngine(events, irId);
		ruleEngine.generatePlan();

		return plan;
	}

	private static TEMPlanDetail singleEventProcess(TEMEvent event, Hashtable planLockStatusTable,
			SimulatingLockPlan planStatus) throws TEMException {
		int count = 0;
		TEMPlanDetail plan = new TEMPlanDetail();
		Vector vtrTEMEvent1 = new Vector();
		vtrTEMEvent1.add(event);

		RuleEngine ruleEngine = new RuleEngine(vtrTEMEvent1, event.getIrId());
		ruleEngine.generatePlan();

		// TEMRuleContext agent = null;
		//
		// if (event.getLocType() == 0 || event.getLocType() == 1) {
		// if (event.getLocCode() != 2) {
		// if ((event.getLocCode() == 0 || event.getLocCode() == 1)
		// && (event.isTotalClosure() && event.getLocCode() == 0 || event.getQLength() > TEMPpty.massJamLength)
		// && event.getType() != 8) {
		// try {
		// LOG.debug(String.valueOf(System.currentTimeMillis() + " Start new TEMRuleContext(...)"));
		// agent = new TEMRuleContext(event, count, planLockStatusTable);
		// plan = agent.getPlanForARRelatedEwayIR();
		//
		// agent = null;
		// } catch (Exception ie) {
		// LOG.trace("Error in arterial road rules ", ie);
		// }
		// } else {
		// agent = new TEMRuleContext(event);
		// plan = agent.getPlanForSingleEwayTunnelIR();
		// // ST 18/03/2010 added for Memory Leak error
		// agent.retractAll();
		// agent.end();
		// agent = null;
		// }
		// } else {
		// try {
		// agent = new TEMRuleContext(event, count, planLockStatusTable);
		// TEMPlanDetail planTemp = null;
		//
		// planTemp = agent.getPlanForARRelatedEwayIR();
		// if (agent.isAffectingSite() && event.getType() != 8) {
		//
		// if (plan.getLUSSigns().size() > 0)
		// planTemp.addLUSSignVtr(plan.getLUSSigns());
		// if (plan.getTEDSigns().size() > 0)
		// planTemp.addTEDSignVtr(plan.getTEDSigns());
		// plan = planTemp;
		// if (TEMPpty.glideSimuOn) {
		// SimulatingLockPlan simulatingLockPlan = new SimulatingLockPlan(plan);
		// simulatingLockPlan.lockPlan();
		// }
		//
		// planLockStatusTable = agent.getPlanLockStatusTable();
		//
		// } else {
		// if (plan.getLUSSigns().size() > 0)
		// planTemp.addLUSSignVtr(plan.getLUSSigns());
		// if (plan.getTEDSigns().size() > 0)
		// planTemp.addTEDSignVtr(plan.getTEDSigns());
		// plan = planTemp;
		//
		// }
		//
		// } catch (Exception ie) {
		// LOG.trace("Error in single event(on eway and tunnel at entrance) rules ", ie);
		// }
		// }
		// } else if (event.getLocType() == 2) {
		//
		// try {
		// agent = new TEMRuleContext(event, count, planLockStatusTable);
		//
		// plan = agent.getPlanForSingleArterialRoadIR();
		// if (TEMPpty.glideSimuOn) {
		// SimulatingLockPlan simulatingLockPlan = new SimulatingLockPlan(plan);
		// simulatingLockPlan.lockPlan();
		// }
		//
		// planLockStatusTable = agent.getPlanLockStatusTable();
		// if (PlanChecker.getPlanStatus(plan) != TEMEngine.getStatusNoPlan()) {
		// LOG.debug("RuleEngine sleep for 15 mins");
		// }
		// agent.retractAll();
		// agent.end();
		// agent = null;
		//
		// } catch (Exception ie) {
		//
		// LOG.trace("Error in arterial road rules", ie);
		// }
		// }
		//
		// if (agent != null) {
		// agent.retractAll();
		// agent.end();
		// }

		return plan;
	}

}
