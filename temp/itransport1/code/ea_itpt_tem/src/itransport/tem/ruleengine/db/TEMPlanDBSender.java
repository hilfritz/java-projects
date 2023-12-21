package itransport.tem.ruleengine.db;

import java.sql.SQLException;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.TEMPlan;
import itransport.tem.ime.TEMSender;
import itransport.tem.ruleengine.PlanChecker;

public class TEMPlanDBSender implements TEMSender {

	private static final Log LOG = LogFactory.getLog(TEMPlanDBSender.class);
	private static int environment = 2;

	public void sendPlan(TEMPlan temPlan, Vector actions) {
		LOG.debug("sendPlan ipid=" + temPlan.getIPID());

		if (environment != 2 || temPlan.getIPID() < 1) {
			return;
		}

		try {

			Plan.insertIntoTEMTable(temPlan, actions, 0);
			LOG.debug("%%%%%%%%%%%%%Plan generated and sent to DB for IR " + temPlan.getIRID() + "%%%%%%%%%%%");
			LOG.debug(temPlan);
			LOG.debug("%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%");
		} catch (SQLException sqle) {
			LOG.debug("Error while inserting the plan into TEM_plan " + sqle.getMessage(), sqle);
		}
	}

	public void sendPlanWithGlideIP(TEMPlan temPlan, Vector actions) {
		if (environment != 2 || temPlan.getIPID() < 1) {
			return;
		}
		int paramGlideIPCmdStatus = PlanChecker.getGlideRelatedPlanStatus(temPlan);
		try {

			Plan.insertIntoTEMTable(temPlan, actions, paramGlideIPCmdStatus);
			LOG.debug("Plan generated and sent to DB");
		} catch (SQLException sqle) {
			LOG.debug("Error while inserting the plan into TEM_plan " + sqle.getMessage(), sqle);
		}

	}

	public void sendPlanToSIM(TEMPlan temPlan, Vector actions) {
		// TODO Auto-generated method stub

	}

	public void sendPlanWithGlideIPToSIM(TEMPlan temPlan, Vector actions) {
		// TODO Auto-generated method stub

	}

}
