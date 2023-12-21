package itransport.tem.common;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import itransport.tem.common.emas.KPESign;
import itransport.tem.common.emas.LUSSign;
import itransport.tem.common.emas.TEDSign;
import itransport.tem.common.emas.TIDSign;
import itransport.tem.common.emas.TMDSign;
import itransport.tem.common.emas.TSDSign;
import itransport.tem.common.emas.TTDSign;
import itransport.tem.common.glide.ActiveSPLock;
import itransport.tem.common.glide.CLLock;
import itransport.tem.common.glide.DiversionPlan;
import itransport.tem.common.glide.GActionList;
import itransport.tem.common.glide.GreenWindowRequest;
import itransport.tem.common.glide.LPLock;
import itransport.tem.common.glide.OPLock;
import itransport.tem.common.glide.SPLock;
import itransport.tem.common.it.FaxCmd;
import itransport.tem.common.it.PageCmd;
import itransport.tem.common.it.PhoneCmd;
import itransport.tem.common.tunnel.FISSign;
import itransport.tem.common.tunnel.FMSSign;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

public class TEMPlanTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(TEMPlanTest.class);

	protected void setUp() throws Exception {
		super.setUp();

		TEMPpty.DB_ACTIVATED = false;

		TEMPpty.ipIdMin = -99;
		TEMPpty.ipIdMax = 99;

		TEMPpty.notAppIrId = -1;
		TEMPpty.irIdMax = 999999999;
	}

	public void testTEMPlan() {

		try {
			TEMPlan plan = new TEMPlan();
			assertEquals(-1, plan.getIRID());
			assertEquals(-1, plan.getIPID());
			assertEquals(0L, plan.getIpTime());

			plan = new TEMPlan(1234);
			assertEquals(1234, plan.getIRID());

			plan.addFaxCmd(new FaxCmd());
			plan.addPhoneCmd(new PhoneCmd());
			plan.addPageCmd(new PageCmd());
			plan.addTIDSign(new TIDSign("ann01"));
			plan.addTSDSign(new TSDSign("ann01"));
			plan.addTTDSign(new TTDSign("ann01"));
			plan.addTEDSign(new TEDSign("ann01"));
			plan.addTMDSign(new TMDSign("ann01"));
			plan.addLUSSign(new LUSSign("ann01"));
			plan.addCLLock(new CLLock("an01"));
			plan.addSPLock(new SPLock("an01"));
			plan.addActiveSPLock(new ActiveSPLock("an01"));
			plan.addOPLock(new OPLock("an01"));
			plan.addDiversionPlan(new DiversionPlan());
			plan.addGreenWindowRequest(new GreenWindowRequest());
			plan.addGActionList(new GActionList());

			plan.addActionObj(new FaxCmd());
			plan.addActionObj(new PhoneCmd());
			plan.addActionObj(new PageCmd());
			plan.addActionObj(new TIDSign("ann01"));
			plan.addActionObj(new TSDSign("ann01"));
			plan.addActionObj(new TTDSign("ann01"));
			plan.addActionObj(new TEDSign("ann01"));
			plan.addActionObj(new TMDSign("ann01"));
			plan.addActionObj(new LUSSign("ann01"));
			plan.addActionObj(new CLLock("an01"));
			plan.addActionObj(new SPLock("an01"));
			plan.addActionObj(new LPLock("an01"));
			plan.addActionObj(new ActiveSPLock("an01"));
			plan.addActionObj(new OPLock("an01"));
			plan.addActionObj(new DiversionPlan());
			plan.addActionObj(new GreenWindowRequest());
			plan.addActionObj(new GActionList());
			plan.addActionObj(new KPESign());
			plan.addActionObj(new FMSSign("eqt01", "AVMS"));
			plan.addActionObj(new FMSSign("eqt01", "TMD"));
			plan.addActionObj(new FMSSign("eqt01", "ST"));
			plan.addActionObj(new FISSign("eqt01", "NES"));
			plan.addActionObj(new FISSign("eqt01", "NLTS"));

			plan.clearActionVectors();

			final TEMPlan plan2 = new TEMPlan(plan);
			plan2.addActionsToTEMPlan(plan);

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(),e);
			fail("Exception caught: " + e.getMessage());
		}
	}

	public void testAddActionVtr() {

		final Vector tidSignVtr = new Vector();
		final Vector tsdSignVtr = new Vector();
		final Vector ttdSignVtr = new Vector();
		final Vector tedSignVtr = new Vector();
		final Vector tmdSignVtr = new Vector();
		final Vector lusSignVtr = new Vector();
		final Vector clLockVtr = new Vector();
		final Vector spLockVtr = new Vector();
		final Vector lpLockVtr = new Vector();
		final Vector activeSPLockVtr = new Vector();
		final Vector opLockVtr = new Vector();
		final Vector diversionPlanVtr = new Vector();
		final Vector greenWindowRequestVtr = new Vector();
		final Vector gActionListVtr = new Vector();
		final Vector faxCmdVtr = new Vector();
		final Vector phoneCmdVtr = new Vector();
		final Vector pageCmdVtr = new Vector();
		final Vector kpeVtr = new Vector();
		final Vector fmsVtr = new Vector();
		final Vector fisVtr = new Vector();

		try {
			final TEMPlan plan = new TEMPlan();

			faxCmdVtr.addElement(new FaxCmd());
			phoneCmdVtr.addElement(new PhoneCmd());
			pageCmdVtr.addElement(new PageCmd());
			tidSignVtr.addElement(new TIDSign("ann01"));
			tsdSignVtr.addElement(new TSDSign("ann01"));
			ttdSignVtr.addElement(new TTDSign("ann01"));
			tedSignVtr.addElement(new TEDSign("ann01"));
			tmdSignVtr.addElement(new TMDSign("ann01"));
			lusSignVtr.addElement(new LUSSign("ann01"));
			clLockVtr.addElement(new CLLock("an01"));
			lpLockVtr.addElement(new LPLock("an01"));
			spLockVtr.addElement(new SPLock("an01"));
			activeSPLockVtr.addElement(new ActiveSPLock("an01"));
			opLockVtr.addElement(new OPLock("an01"));
			diversionPlanVtr.addElement(new DiversionPlan());
			greenWindowRequestVtr.addElement(new GreenWindowRequest());
			gActionListVtr.addElement(new GActionList());
			kpeVtr.add(new KPESign());
			kpeVtr.add(new KPESign());
			fmsVtr.add(new FMSSign("FMS_01", "AVMS"));
			fmsVtr.add(new FMSSign("FMS_02", "TMD"));
			fisVtr.add(new FMSSign("FIS_01", "ST"));
			fisVtr.add(new FMSSign("FIS_02", "NL"));

			plan.addFaxCmdVtr(faxCmdVtr);
			plan.addPhoneCmdVtr(phoneCmdVtr);
			plan.addPageCmdVtr(pageCmdVtr);
			plan.addTEDSignVtr(tedSignVtr);
			plan.addLUSSignVtr(lusSignVtr);
			plan.setKPESignList(kpeVtr);
			plan.setFmsSignList(fmsVtr);
			plan.setFisSignList(fisVtr);

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(),e);
			fail("Exception caught: " + e.getMessage());
		}
	}

	public void testAddTmdTsdTidTtdCmds() {

		try {
			TEMPlan plan = new TEMPlan();
			final TEMPlan newPlan = new TEMPlan();

			newPlan.getTIDSigns().addElement(new TIDSign("TID01"));
			newPlan.getTSDSigns().addElement(new TSDSign("TSD01"));
			newPlan.getTTDSigns().addElement(new TTDSign("TTD01"));
			newPlan.getTMDSigns().addElement(new TMDSign("TMD01"));

			plan.addTmdTsdTidTtdCmds(newPlan);

			assertEquals(newPlan.getTIDSigns(), plan.getTIDSigns());
			assertEquals(newPlan.getTSDSigns(), plan.getTSDSigns());
			assertEquals(newPlan.getTTDSigns(), plan.getTTDSigns());
			assertEquals(newPlan.getTMDSigns(), plan.getTMDSigns());

			newPlan.getFaxCmd().addElement(new FaxCmd());
			newPlan.getPhoneCmd().addElement(new PhoneCmd());
			newPlan.getPageCmd().addElement(new PageCmd());

		} catch (TEMException e) {
			LOG.error("Exception caught in testaddTmdTsdTidTtdCmds: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

	}

	public void testAddCmdToTbl() {
		try {
			TEMPlan plan = new TEMPlan();

			// Prepare the Action object (in parameter of the addCmdToTbl method)
			TTDSign act = new TTDSign("TTD_01"); // ==> this will build a eqtIDCtrType to "TTD_01|TTD"
			String eqtIDCtrType = "TTD_01|TTD";

			// ======== OA ==============
			act.setCmdStatus("OA");

			plan.addCmdToTbl(act);

			// check if the Action object is in the eqtAcceptedTbl table
			Hashtable htbl = plan.getAllAcceptedEqtFromIP();
			Enumeration keyEn = htbl.keys();
			String theKey = (String) keyEn.nextElement();
			assertEquals(eqtIDCtrType, theKey);
			assertEquals(act, htbl.get(theKey));

			// now check if the Action object is in the eqtOATbl table
			htbl = plan.getEqtOATbl();
			keyEn = htbl.keys();
			theKey = (String) keyEn.nextElement();
			assertEquals(eqtIDCtrType, theKey);
			assertEquals(act, htbl.get(theKey));

			// ======== End OA ==============

			// ======== OR ==============
			act.setCmdStatus("OR");

			plan.addCmdToTbl(act);

			// now check if the Action object is in the eqtORTbl table
			htbl = plan.getEqtORTbl();
			keyEn = htbl.keys();
			theKey = (String) keyEn.nextElement();
			assertEquals(eqtIDCtrType, theKey);
			assertEquals(act, htbl.get(theKey));

			// ======== End OR ==============

			// ======== OD ==============
			act.setCmdStatus("OD");

			plan.addCmdToTbl(act);

			// check if the Action object is in the eqtAcceptedTbl table
			htbl = plan.getAllAcceptedEqtFromIP();
			keyEn = htbl.keys();
			theKey = (String) keyEn.nextElement();
			assertEquals(eqtIDCtrType, theKey);
			assertEquals(act, htbl.get(theKey));

			// now check if the Action object is in the eqtODTbl table
			htbl = plan.getEqtODTbl();
			keyEn = htbl.keys();
			theKey = (String) keyEn.nextElement();
			assertEquals(eqtIDCtrType, theKey);
			assertEquals(act, htbl.get(theKey));

			// ======== End OD ==============

			// ======== NA ==============
			act.setCmdStatus("NA");

			plan.addCmdToTbl(act);

			// check if the Action object is in the eqtAcceptedTbl table
			htbl = plan.getAllAcceptedEqtFromIP();
			keyEn = htbl.keys();
			theKey = (String) keyEn.nextElement();
			assertEquals(eqtIDCtrType, theKey);
			assertEquals(act, htbl.get(theKey));

			// now check if the Action object is in the eqtNATbl table
			htbl = plan.getEqtNATbl();
			keyEn = htbl.keys();
			theKey = (String) keyEn.nextElement();
			assertEquals(eqtIDCtrType, theKey);
			assertEquals(act, htbl.get(theKey));

			// ======== End NA ==============

			// ======== MA ==============
			act.setCmdStatus("MA");

			plan.addCmdToTbl(act);

			// check if the Action object is in the eqtAcceptedTbl table
			htbl = plan.getAllAcceptedEqtFromIP();
			keyEn = htbl.keys();
			theKey = (String) keyEn.nextElement();
			assertEquals(eqtIDCtrType, theKey);
			assertEquals(act, htbl.get(theKey));

			// now check if the Action object is in the eqtMATbl table
			htbl = plan.getEqtMATbl();
			keyEn = htbl.keys();
			theKey = (String) keyEn.nextElement();
			assertEquals(eqtIDCtrType, theKey);
			assertEquals(act, htbl.get(theKey));

			// ======== End MA ==============

			// Test updateAcceptedCmdsToTbl
			TEMPlan newPlan;
			try {

				newPlan = new TEMPlan();

				newPlan.updateAcceptedCmdsToTbl(plan);

				Hashtable htble2 = newPlan.getAllAcceptedEqtFromIP();
				assertEquals(act, htble2.get(theKey));

			} catch (TEMException e) {
				LOG.error("Exception caught in testGetSetIpTime: " + e.getMessage(), e);
				fail("Exception caught: " + e.getMessage());
			}

		} catch (TEMException e) {
			LOG.error("Exception caught in testaddCmdToTbl: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

	}

	public void testHasGlideAction() {
		TEMPlan plan;
		try {
			plan = new TEMPlan();

			// No Glide scenario
			assertFalse(plan.hasGlideActions());

			// CLLock
			plan.addCLLock(new CLLock("CL_01"));
			assertTrue(plan.hasGlideActions());
			plan.clearActionVectors();

			// SPLock
			plan.addSPLock(new SPLock("SP_01"));
			assertTrue(plan.hasGlideActions());
			plan.clearActionVectors();

			// Active SPLock
			plan.addActiveSPLock(new ActiveSPLock("ASP_01"));
			assertTrue(plan.hasGlideActions());
			plan.clearActionVectors();

			// LPLock
			plan.addLPLock(new LPLock("LP_Lock"));
			assertTrue(plan.hasGlideActions());
			plan.clearActionVectors();

			// OPLock
			plan.addOPLock(new OPLock("OP_Lock"));
			assertTrue(plan.hasGlideActions());
			plan.clearActionVectors();

			// DiversionPlan
			plan.addDiversionPlan(new DiversionPlan("DivPlan", 0, 0, 0, 0));
			assertTrue(plan.hasGlideActions());
			plan.clearActionVectors();

			// Green window request
			plan.addGreenWindowRequest(new GreenWindowRequest());
			assertTrue(plan.hasGlideActions());
			plan.clearActionVectors();

			// gActionList
			plan.addGActionList(new GActionList());
			assertTrue(plan.hasGlideActions());
			plan.clearActionVectors();

		} catch (TEMException e) {
			LOG.error("Exception caught in testHasGlideAction: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

	}

	public void testGetAllEqtFromIP() {

		TEMPlan plan;
		try {
			plan = new TEMPlan();

			// TIDs
			plan.addTIDSign(new TIDSign("TID_01"));
			plan.addTIDSign(new TIDSign("TID_02"));

			// TTDs
			plan.addTTDSign(new TTDSign("TTD_01"));
			plan.addTTDSign(new TTDSign("TTD_02"));

			// TEDs
			plan.addTEDSign(new TEDSign("TED_01"));
			plan.addTEDSign(new TEDSign("TED_02"));

			// TMDs
			plan.addTMDSign(new TMDSign("TMD_01"));
			plan.addTMDSign(new TMDSign("TMD_02"));

			// TSDs
			plan.addTSDSign(new TSDSign("TSD_01"));
			plan.addTSDSign(new TSDSign("TSD_02"));

			// LUS
			plan.addLUSSign(new LUSSign("LUS_01"));
			plan.addLUSSign(new LUSSign("LUS_02"));

			// SP LOCKS
			plan.addSPLock(new SPLock("SP_01"));
			plan.addSPLock(new SPLock("SP_02"));

			// CL LOCKS
			plan.addCLLock(new CLLock("CL_01"));
			plan.addCLLock(new CLLock("CL_02"));

			// LP LOCKS
			plan.addLPLock(new LPLock("LP_01"));
			plan.addLPLock(new LPLock("LP_02"));

			// OP LOCKS
			plan.addOPLock(new OPLock("OP_01"));
			plan.addOPLock(new OPLock("OP_02"));

			// Active SP LOCKS
			plan.addActiveSPLock(new ActiveSPLock("ASP_01"));
			plan.addActiveSPLock(new ActiveSPLock("ASP_02"));

			// GAction
			plan.addGActionList(new GActionList());
			GActionList anG = new GActionList();
			anG.setEqtSiteID("GAL_02");
			plan.addGActionList(anG);

			// Green Window Request
			GreenWindowRequest gwr = new GreenWindowRequest();
			gwr.setEqtSiteID("GWR_01");
			gwr.setEqtCtrlType("GWR");
			GreenWindowRequest gwr3 = new GreenWindowRequest();
			gwr3.setEqtSiteID("GWR_02");
			gwr3.setEqtCtrlType("GWR");
			plan.addGreenWindowRequest(gwr);
			plan.addGreenWindowRequest(gwr3);

			// Diversion Plan
			plan.addDiversionPlan(new DiversionPlan());
			DiversionPlan divPlan = new DiversionPlan();
			divPlan.setEqtSiteID("DIV");
			plan.addDiversionPlan(divPlan);

			// KPE
			plan.addKPESign(new KPESign());

			// FMS Sign
			plan.addFMSSign(new FMSSign("FMS_01", "myFMSType"));

			// FIS Sign
			plan.addFISSign(new FISSign("FIS_01", "myFISType"));

			// FAX cmd
			plan.addFaxCmd(new FaxCmd());

			// Phone cmd
			plan.addPhoneCmd(new PhoneCmd());

			// Page cmd
			plan.addPageCmd(new PageCmd());

			Hashtable htbl = plan.getAllEqtFromIP();

			assertTrue(htbl.containsKey("TID_01|TID"));
			assertTrue(htbl.containsKey("TID_02|TID"));

			assertTrue(htbl.containsKey("TTD_01|TTD"));
			assertTrue(htbl.containsKey("TTD_02|TTD"));

			assertTrue(htbl.containsKey("TED_01|TED"));
			assertTrue(htbl.containsKey("TED_02|TED"));

			assertTrue(htbl.containsKey("TSD_01|TSD"));
			assertTrue(htbl.containsKey("TSD_02|TSD"));

			assertTrue(htbl.containsKey("TMD_01|TMD"));
			assertTrue(htbl.containsKey("TMD_02|TMD"));

			assertTrue(htbl.containsKey("LUS_01|LUS"));
			assertTrue(htbl.containsKey("LUS_02|LUS"));

			assertTrue(htbl.containsKey("SP_01|SP"));
			assertTrue(htbl.containsKey("SP_02|SP"));

			assertTrue(htbl.containsKey("LP_01|LP"));
			assertTrue(htbl.containsKey("LP_02|LP"));

			assertTrue(htbl.containsKey("CL_01|CL"));
			assertTrue(htbl.containsKey("CL_02|CL"));

			assertTrue(htbl.containsKey("OP_01|OP"));
			assertTrue(htbl.containsKey("OP_02|OP"));

			assertTrue(htbl.containsKey("ASP_01|APS"));
			assertTrue(htbl.containsKey("ASP_02|APS"));

			assertTrue(htbl.containsKey(" |AL"));

			assertTrue(htbl.containsKey("GWR_01|GWR"));

			// Diversion Plan
			assertTrue(htbl.containsKey("|DIVERSIONPLAN"));

			// KPE
			assertTrue(htbl.containsKey("KPE1|KPE"));

			// FMS Sign
			assertTrue(htbl.containsKey("FMS_01|myFMSType"));

			// FIS Sign
			assertTrue(htbl.containsKey("FIS_01|myFISType"));

			// Test getVtrRevertedEqtID
			TIDSign tidSign = (TIDSign) htbl.get("TID_01|TID");
			tidSign.isRevert = true;

			TTDSign ttdSign = (TTDSign) htbl.get("TTD_02|TTD");
			ttdSign.isRevert = true;

			TMDSign tmdSign = (TMDSign) htbl.get("TMD_02|TMD");
			tmdSign.isRevert = true;

			TSDSign tsdSign = (TSDSign) htbl.get("TSD_02|TSD");
			tsdSign.isRevert = true;

			TEDSign tedSign = (TEDSign) htbl.get("TED_02|TED");
			tedSign.isRevert = true;

			LUSSign lusSign = (LUSSign) htbl.get("LUS_02|LUS");
			lusSign.isRevert = true;

			SPLock spLock = (SPLock) htbl.get("SP_01|SP");
			spLock.isRevert = true;

			LPLock lpLock = (LPLock) htbl.get("LP_01|LP");
			lpLock.isRevert = true;

			CLLock clLock = (CLLock) htbl.get("CL_01|CL");
			clLock.isRevert = true;

			OPLock opLock = (OPLock) htbl.get("OP_01|OP");
			opLock.isRevert = true;

			ActiveSPLock acLock = (ActiveSPLock) htbl.get("ASP_01|APS");
			acLock.isRevert = true;

			GActionList gList = (GActionList) htbl.get(" |AL");
			gList.isRevert = true;

			GreenWindowRequest grList = (GreenWindowRequest) htbl.get("GWR_01|GWR");
			grList.isRevert = true;

			DiversionPlan dvPlan = (DiversionPlan) htbl.get("|DIVERSIONPLAN");
			dvPlan.isRevert = true;

			plan.getVtrRevertedEqtID();

			// test toString()
			LOG.trace("TEMPlan.toString() = " + plan.toString());

		} catch (TEMException e) {
			LOG.error("Exception caught : " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

	}

	public void testAddFisFmsKpeSign() {
		try {
			TEMPlan plan = new TEMPlan();

			// test FIS sign
			FISSign fis = new FISSign("FIS_01", "FIS");
			plan.addFISSign(fis);

			assertEquals(fis, plan.getFisSignList().get(0));

			// test FMS sign
			FMSSign fms = new FMSSign("FMS_01", "FMS");
			plan.addFMSSign(fms);

			assertEquals(fms, plan.getFmsSignList().get(0));

			// test KPE sign
			KPESign kpe = new KPESign();
			plan.addKPESign(kpe);

			assertEquals(kpe, plan.getKPESignList().get(0));

			// test KPE sign vtr

			plan.clearActionVectors();
			Vector vtr = new Vector();
			KPESign kpe1 = new KPESign();
			KPESign kpe2 = new KPESign("cmdList");
			vtr.add(kpe1);
			vtr.add(kpe2);
			plan.addKPEVtr(vtr);

			assertEquals(vtr.get(0), plan.getKPESignList().get(0));
			assertEquals(vtr.get(1), plan.getKPESignList().get(1));

		} catch (TEMException e) {
			LOG.error("Exception caught in testAddFisFmssign: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

	}

	public void testGetSetCI() {
		float confidenceIdx = 15;

		TEMPlan plan;
		try {
			plan = new TEMPlan();
			plan.setCI(confidenceIdx);
			assertEquals(confidenceIdx, plan.getComputedCI(), 0);

		} catch (TEMException e) {
			LOG.error("Exception caught in testGetSetCI: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

	}

	public void testGetSetIpTime() {
		long ipTime = 15000;

		TEMPlan plan;
		try {
			plan = new TEMPlan();
			plan.setIpTime(ipTime);
			assertEquals(ipTime, plan.getIpTime());

		} catch (TEMException e) {
			LOG.error("Exception caught in testGetSetIpTime: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}

	}

	public void testGetDuplicateCmdStatus() {

		TEMPlan plan;
		try {
			plan = new TEMPlan();
			assertEquals("OD", plan.getDuplicateCmdStatus());

		} catch (TEMException e) {
			LOG.error("Exception caught in testGetSetCI: " + e.getMessage(), e);
			fail("Exception caught: " + e.getMessage());
		}
	}

}
