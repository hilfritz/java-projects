package itransport.tem.ruleengine;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import itransport.tem.common.TEMPlan;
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
import itransport.tem.common.glide.OPLock;
import itransport.tem.common.glide.SPLock;
import itransport.tem.common.it.FaxCmd;
import itransport.tem.common.it.PageCmd;
import itransport.tem.common.it.PhoneCmd;
import itransport.tem.utils.TEMPpty;

public class TEMPlanDetailTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(TEMPlanDetailTest.class);

	protected void setUp() throws Exception {
		super.setUp();

		TEMPpty.ipIdMin = -99;
		TEMPpty.ipIdMax = 99;

		TEMPpty.notAppIrId = -1;
		TEMPpty.irIdMax = 999999999;
	}

	public void testTEMPlanDetail() {
		TEMPlanDetail planDetail = null;

		try {
			final TEMPlan plan = new TEMPlan(1234);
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

			planDetail = new TEMPlanDetail(plan);
		} catch (final Exception e) {
			fail("Exception caught: " + e.getMessage());
		}
	}

	public void testsetPlan() {
		TEMPlanDetail planDetail = null;

		try {
			final TEMPlan plan = new TEMPlan(1234);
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

			planDetail = new TEMPlanDetail();
			planDetail.setPlan(plan);
		} catch (final Exception e) {
			fail("Exception caught: " + e.getMessage());
		}
	}

}
