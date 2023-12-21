package itransport.tem.ime;

import java.util.Vector;

import itransport.tem.common.TEMPlan;

/**
 * Interface for Incident Plan Sender.
 */
public interface TEMSender {

	void sendPlan(TEMPlan temPlan, Vector actions);

	void sendPlanToSIM(TEMPlan temPlan, Vector actions);

	void sendPlanWithGlideIP(TEMPlan temPlan, Vector actions);

	void sendPlanWithGlideIPToSIM(TEMPlan temPlan, Vector actions);

}
