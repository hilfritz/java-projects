package itransport.tem.test;

import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.Action;
import itransport.tem.common.TEMPlan;
import itransport.tem.ime.TEMSender;

/**
 * Send TEM Incident Plan thru CORBA.
 */
public class TestSender implements TEMSender {
	private static final Log LOG = LogFactory.getLog(TestSender.class);
	private static int environment = 1;

	public void sendPlan(TEMPlan temPlan, Vector actions) {
		// TODO Auto-generated method stub
		stringOutput(actions);
	}

	public void sendPlanWithGlideIP(TEMPlan temPlan, Vector actions) {
		// TODO Auto-generated method stub
		stringOutput(actions);
	}

	private void stringOutput(final Vector vtrSortedActions) {

		for (int i = 0; i < vtrSortedActions.size(); i++) {

			Action action = (Action) vtrSortedActions.elementAt(i);

			// ST 09/07/2010: for EA

			LOG.debug("TemplateId = " + action.getTemplateId() + "; Cmd Id =" + action.getCmdID() + "; sys_id = "
					+ action.getSysID() + "; eqt_ctrl_type = " + action.getEqtCtrlType() + "; eqt_site_id = "
					+ action.getEqtSiteID() + "; cmd_parameter_list = " + action.getCommandListNoDelay()
					+ "; cmd_status = " + action.getCmdStatus() + "; eqt_ope_status = ");

		}
	}

	public void sendPlanToSIM(TEMPlan temPlan, Vector actions) {
		// TODO Auto-generated method stub

	}

	public void sendPlanWithGlideIPToSIM(TEMPlan temPlan, Vector actions) {
		// TODO Auto-generated method stub

	}

}
