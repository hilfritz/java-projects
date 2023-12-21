package itransport.tem;

import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.structIPCmd;
import itransport.tem.common.Action;
import itransport.tem.common.TEMPlan;
import itransport.tem.ime.TEMSender;
import itransport.tem.ruleengine.PlanChecker;
import itransport.tem.temintf.TEMIntf;
import itransport.tem.utils.TEMPpty;

/**
 * Send TEM Incident Plan thru CORBA.
 */
public class TEMCorbaSender implements TEMSender {
	private static final Log LOG = LogFactory.getLog(TEMCorbaSender.class);
	private static int environment = 1;

	public final void sendPlan(final TEMPlan temPlan, final Vector vtrSortedActions) {
		structIPCmd[] planArray = getPlanArray(vtrSortedActions);

		if (environment != 1) {
			return;
		}

		try {
			LOG.debug("TEMEngine sending plan to DEM (via TEMIntf).");
			TEMIntf.intfTemDem.ID_IP(temPlan.getIRID(), temPlan.getIPID(), temPlan.getIpTime(), planArray, 0);

		} catch (Exception e) {
			LOG.error("Error in sending plan to DEM via CORBA:" + e.getMessage(), e);
			LOG.error("Error in sending plan to DEM via CORBA. DEM may be down, retrying " + TEMPpty.corbaRetryTimes
					+ " times");
			int ctrTries = 1;
			do {
				if (ctrTries > TEMPpty.corbaRetryTimes) {
					break;
				}
				try {
					TEMIntf.intfTemDem = null;
					TEMIntf.intfTemDem = TEMIntf.getDEMCorbaServer();
					TEMIntf.intfTemDem.ID_IP(temPlan.getIRID(), temPlan.getIPID(), temPlan.getIpTime(), planArray, 0);

					break;
				} catch (Exception ex) {

					ctrTries++;
					LOG.debug("Retrying to get DEM Corba Server Object, Num of tries=" + ctrTries, ex);
					try {
						Thread.sleep(TEMPpty.corbaRetryCycle);
					} catch (Exception timeout) {
						LOG.debug("Timeout " + timeout.getMessage(), timeout);
					}
				}
			} while (true);
		}
	}

	public final void sendPlanWithGlideIP(final TEMPlan temPlan, final Vector vtrSortedActions) {
		structIPCmd[] planArray = getPlanArray(vtrSortedActions);

		if (environment != 1) {
			return;
		}

		try {
			LOG.debug("TEMEngine sending plan(glide-related) to DEM (via TEMIntf).");
			int paramGlideIPCmdStatus = PlanChecker.getGlideRelatedPlanStatus(temPlan);
			TEMIntf.intfTemDem.ID_IP(temPlan.getIRID(), temPlan.getIPID(), temPlan.getIpTime(), planArray,
					paramGlideIPCmdStatus);
			LOG.trace("glideRelatedIPFlag=".concat(String.valueOf(paramGlideIPCmdStatus)));
		} catch (Exception e) {
			LOG.error("Error in sending plan to DEM via CORBA. ", e);
			LOG.error("Error in sending plan to DEM via CORBA. DEM may be down, retrying " + TEMPpty.corbaRetryTimes
					+ " times");
			int ctrTries = 1;
			do {
				if (ctrTries > TEMPpty.corbaRetryTimes) {
					break;
				}
				try {
					TEMIntf.intfTemDem = null;
					TEMIntf.intfTemDem = TEMIntf.getDEMCorbaServer();
					TEMIntf.intfTemDem.ID_IP(temPlan.getIRID(), temPlan.getIPID(), temPlan.getIpTime(), planArray, 1);
					LOG.trace("glideRlatedIPFlag=1");
					break;
				} catch (Exception ex) {

					ctrTries++;
					LOG.debug("Retrying to get DEM Corba Server Object, Num of tries=" + ctrTries);
					try {
						Thread.sleep(TEMPpty.corbaRetryCycle);
					} catch (Exception timeout) {
						LOG.error("Unexpected Exception : " + timeout.getMessage(), timeout);
					}
				}
			} while (true);
		}
	}

	private structIPCmd[] getPlanArray(final Vector vtrSortedActions) {
		int nbActions = vtrSortedActions.size();
		structIPCmd[] planArray = new structIPCmd[nbActions];

		for (int i = 0; i < vtrSortedActions.size(); i++) {
			structIPCmd planCommand = new structIPCmd();
			Action action = (Action) vtrSortedActions.elementAt(i);

			// ST 09/07/2010: for EA

			planCommand.cmd_id = Integer.parseInt(action.getCmdID());
			planCommand.sys_id = action.getSysID();
			planCommand.eqt_ctrl_type = action.getEqtCtrlType();
			planCommand.eqt_site_id = action.getEqtSiteID();
			planCommand.cmd_parameter_list = action.getCommandListNoDelay();
			planCommand.cmd_status = action.getCmdStatus();
			planCommand.eqt_ope_status = " ";
			planCommand.eqt_tagging_status = " ";
			planCommand.ack = -1;
			planArray[i] = planCommand;

			StringBuffer strBuf = new StringBuffer("StructCmd: cmdId=").append(planCommand.cmd_id);
			strBuf.append(", sys_id=").append(planCommand.sys_id);
			strBuf.append(", eqt_ctrl_type=").append(planCommand.eqt_ctrl_type);
			strBuf.append(", eqt_site_id=").append(planCommand.eqt_site_id);
			strBuf.append(", cmd_parameter_list=").append(planCommand.cmd_parameter_list);
			strBuf.append(", cmd_status=").append(planCommand.cmd_status);
			strBuf.append(", revert_status=").append(action.isRevertStatus());
			// ST: for EA
			strBuf.append(", templateID=").append(action.getTemplateId());

			LOG.debug(strBuf);

		}
		return planArray;
	}

	public void sendPlanToSIM(TEMPlan temPlan, Vector actions) {
		structIPCmd[] planArray = getPlanArray(actions);
		LOG.debug("TEMEngine sending plan to SIM GUI");
		TEMIntf.intfTemSim.IS_IP(temPlan.getIRID(), temPlan.getIPID(), temPlan.getIpTime(), planArray, 0);

	}

	public final void sendPlanWithGlideIPToSIM(final TEMPlan temPlan, final Vector vtrSortedActions) {
		structIPCmd[] planArray = getPlanArray(vtrSortedActions);
		LOG.debug("TEMEngine sending plan(glide-related) to SIM GUI");
		int paramGlideIPCmdStatus = PlanChecker.getGlideRelatedPlanStatus(temPlan);
		TEMIntf.intfTemSim.IS_IP(temPlan.getIRID(), temPlan.getIPID(), temPlan.getIpTime(), planArray,
				paramGlideIPCmdStatus);
		LOG.trace("glideRelatedIPFlag=".concat(String.valueOf(paramGlideIPCmdStatus)));

	}
}
