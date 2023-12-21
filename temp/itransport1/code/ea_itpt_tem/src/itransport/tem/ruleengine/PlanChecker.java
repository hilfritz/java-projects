package itransport.tem.ruleengine;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.TEMPlan;
import itransport.tem.common.emas.KPESign;
import itransport.tem.common.emas.LUSSign;
import itransport.tem.common.emas.TEDSign;
import itransport.tem.common.emas.TEPSign;
import itransport.tem.common.emas.TIDSign;
import itransport.tem.common.emas.TIPSign;
import itransport.tem.common.emas.TMDSign;
import itransport.tem.common.emas.TSDSign;
import itransport.tem.common.emas.TSPSign;
import itransport.tem.common.emas.TTDSign;
import itransport.tem.common.emas.TTPSign;
import itransport.tem.common.emas.intf.IVMSSign;
import itransport.tem.common.glide.ActiveSPLock;
import itransport.tem.common.glide.CLLock;
import itransport.tem.common.glide.LPLock;
import itransport.tem.common.glide.SPLock;
import itransport.tem.common.it.FaxCmd;
import itransport.tem.common.it.PageCmd;
import itransport.tem.common.it.PhoneCmd;
import itransport.tem.common.tunnel.FISSign;
import itransport.tem.common.tunnel.FMSSign;
import itransport.tem.ime.TEMEngine;
import itransport.tem.ruleengine.emas.TIDSignDetail;
import itransport.tem.ruleengine.emasarterial.AVMSSign;

public class PlanChecker {
	private static final Log LOG = LogFactory.getLog(PlanChecker.class);

	public PlanChecker() {
	}

	public static int getPlanStatus(TEMPlanDetail plan) {
		int output = 0;
		// ST 08/07/2010: update for EA

		if (plan.getTIDSigns().size() == 0 && plan.getTTDSigns().size() == 0 && plan.getTSDSigns().size() == 0
				&& plan.getTEDSigns().size() == 0 && plan.getTMDSigns().size() == 0 && plan.getLUSSigns().size() == 0
				&& plan.getCLLocks().size() == 0 && plan.getSPLocks().size() == 0
				&& plan.getActiveSPLocks().size() == 0 && plan.getLPLocks().size() == 0
				&& plan.getKPESignList().size() == 0 && plan.getFmsSignList().size() == 0
				&& plan.getFMSSigns().size() == 0 // YL added for WVT FMS
				&& plan.getAVMSSigns().size() == 0) {
			output = TEMEngine.getStatusNoPlan();
		}

		return output;
	}

	public static int getGlideRelatedPlanStatus(TEMPlan plan) {
		int output = 3;

		if (plan.getCLLocks().size() == 0 && plan.getSPLocks().size() == 0 && plan.getActiveSPLocks().size() == 0
				&& plan.getLPLocks().size() == 0) {
			output = 1;
		}

		return output;
	}

	public static void displayResult(TEMPlanDetail plan) {

		for (int i = 0; i < plan.getTIDSigns().size(); i++) {
			final IVMSSign vmsSign = (IVMSSign) plan.getTIDSigns().elementAt(i);

			String commandList = "";
			String id = "";
			if (vmsSign instanceof TIPSign) {
				commandList = ((TIPSign) vmsSign).getCommandList().toUpperCase();
				id = ((TIPSign) vmsSign).getEqtSiteID();
			} else {
				commandList = ((TIDSign) vmsSign).getCommandList().toUpperCase();
				id = ((TIDSign) vmsSign).getEqtSiteID();
			}
			LOG.debug(new StringBuffer(id).append("  ").append(commandList));
		}

		// ST: for EA
		for (int i = 0; i < plan.getAVMSSigns().size(); i++) {
			String commandList = ((AVMSSign) plan.getAVMSSigns().elementAt(i)).getCommandList().toUpperCase();
			String id = ((AVMSSign) plan.getAVMSSigns().elementAt(i)).getEqtSiteID();

			LOG.debug("plan.getAVMSSigns().elementAt(i)= " + plan.getAVMSSigns().elementAt(i));

			LOG.debug(new StringBuffer(id).append("  ").append(commandList));
			LOG.debug("commandList.substring(4, 6)= " + commandList.substring(4, 6));
			LOG.debug("commandList= " + commandList);

		}

		// YL 20111207: for EAC affects WVT
		for (int i = 0; i < plan.getFMSSigns().size(); i++) {
			String commandList = ((FMSSign) plan.getFMSSigns().elementAt(i)).getCommandList().toUpperCase();
			String id = ((FMSSign) plan.getFMSSigns().elementAt(i)).getEqtSiteID();
			LOG.debug(new StringBuffer(id).append("  ").append(commandList));
		}

		// Full Graphic
		for (int i = 0; i < plan.getTTDSigns().size(); i++) {
			final IVMSSign vmsSign = (IVMSSign) plan.getTTDSigns().elementAt(i);

			String commandList = "";
			String id = "";
			if (vmsSign instanceof TTPSign) {
				commandList = ((TTPSign) vmsSign).getCommandList().toUpperCase();
				id = ((TTPSign) vmsSign).getEqtSiteID();
			} else {
				commandList = ((TTDSign) vmsSign).getCommandList().toUpperCase();
				id = ((TTDSign) vmsSign).getEqtSiteID();
			}
			LOG.debug(new StringBuffer(id).append("  ").append(commandList));
		}

		// Full Graphic
		for (int i = 0; i < plan.getTSDSigns().size(); i++) {
			final IVMSSign vmsSign = (IVMSSign) plan.getTSDSigns().elementAt(i);

			String commandList = "";
			String id = "";
			if (vmsSign instanceof TSPSign) {
				commandList = ((TSPSign) vmsSign).getCommandList().toUpperCase();
				id = ((TSPSign) vmsSign).getEqtSiteID();
			} else {
				commandList = ((TSDSign) vmsSign).getCommandList().toUpperCase();
				id = ((TSDSign) vmsSign).getEqtSiteID();
			}
			LOG.debug(new StringBuffer(id).append("  ").append(commandList));
		}

		for (int i = plan.getLUSSigns().size() - 1; i >= 0; i--) {
			String id = ((LUSSign) plan.getLUSSigns().elementAt(i)).getEqtSiteID();
			String commandList = ((LUSSign) plan.getLUSSigns().elementAt(i)).getCommandList().toUpperCase();
			LOG.debug(new StringBuffer(id).append("   LUS   ").append(commandList));
		}

		// Full Graphic
		for (int i = plan.getTEDSigns().size() - 1; i >= 0; i--) {
			final IVMSSign vmsSign = (IVMSSign) plan.getTEDSigns().elementAt(i);

			String commandList = "";
			String id = "";
			if (vmsSign instanceof TEPSign) {
				id = ((TEPSign) vmsSign).getEqtSiteID();
				commandList = ((TEPSign) vmsSign).getCommandList().toUpperCase();
			} else {
				id = ((TEDSign) vmsSign).getEqtSiteID();
				commandList = ((TEDSign) vmsSign).getCommandList().toUpperCase();
			}

			LOG.debug(new StringBuffer(id).append("   TED   ").append(commandList));
		}

		for (int i = 0; i < plan.getLPLocks().size(); i++) {
			String commandList = ((LPLock) plan.getLPLocks().elementAt(i)).getCommandList().toUpperCase();
			String id = ((LPLock) plan.getLPLocks().elementAt(i)).getEqtSiteID();
			LOG.debug(new StringBuffer("LPLock:  Site_ID:").append(id).append("  ").append(commandList));
		}

		for (int i = 0; i < plan.getCLLocks().size(); i++) {
			String commandList = ((CLLock) plan.getCLLocks().elementAt(i)).getCommandList().toUpperCase();
			String id = ((CLLock) plan.getCLLocks().elementAt(i)).getEqtSiteID();
			LOG.debug(new StringBuffer("CLLock:  Site_ID:").append(id).append("  ").append(commandList));
		}

		for (int i = 0; i < plan.getSPLocks().size(); i++) {
			String commandList = ((SPLock) plan.getSPLocks().elementAt(i)).getCommandList().toUpperCase();
			String id = ((SPLock) plan.getSPLocks().elementAt(i)).getEqtSiteID();
			LOG.debug(new StringBuffer("SPLock:  Site_ID:").append(id).append("  ").append(commandList));
		}

		for (int i = 0; i < plan.getActiveSPLocks().size(); i++) {
			String commandList = ((ActiveSPLock) plan.getActiveSPLocks().elementAt(i)).getCommandList().toUpperCase();
			String id = ((ActiveSPLock) plan.getActiveSPLocks().elementAt(i)).getEqtSiteID();
			LOG.debug(new StringBuffer("ActiveSPLock:  Site_ID:").append(id).append("  ").append(commandList));
		}

		for (int i = 0; i < plan.getKPESignList().size(); i++) {
			String commandList = ((KPESign) plan.getKPESignList().elementAt(i)).getCommandList().toUpperCase();
			LOG.debug("KPEMsg: ".concat(commandList));
		}

		for (int i = 0; i < plan.getFmsSignList().size(); i++) {
			String commandList = ((FMSSign) plan.getFmsSignList().elementAt(i)).getCommandList().toUpperCase();
			String id = ((FMSSign) plan.getFmsSignList().elementAt(i)).getEqtSiteID();
			LOG.debug(new StringBuffer(id).append("  ").append(commandList));
		}

		for (int i = 0; i < plan.getFisSignList().size(); i++) {
			String commandList = ((FISSign) plan.getFisSignList().elementAt(i)).getCommandList().toUpperCase();
			String id = ((FISSign) plan.getFisSignList().elementAt(i)).getEqtSiteID();
			LOG.debug(new StringBuffer(id).append("  ").append(commandList));
		}
	}

	public static String replaceAll(String msg, String oldSegment, String newSegment) {
		String msgTmp = msg;
		if (oldSegment.equals(newSegment)) {
			return msgTmp; // To avoid infinite loop
		}

		int lenthOldSegment = oldSegment.length();
		int i = 0;

		do {
			if (i >= msgTmp.length()) {
				break;
			}

			if (i + lenthOldSegment <= msgTmp.length() && msgTmp.substring(i, i + lenthOldSegment).equals(oldSegment)) {
				msgTmp = String.valueOf(new StringBuffer(msgTmp.substring(0, i)).append(newSegment).append(
						msgTmp.substring(i + lenthOldSegment)));
				i = 0;
			}

			i++;
		} while (true);

		return msgTmp;
	}

	public static TEMPlanDetail getSimpleMergedPlans(TEMPlanDetail plan1, TEMPlanDetail plan2) {
		if (plan2.getLUSSigns().size() > 0) {
			for (int i = 0; i < plan2.getLUSSigns().size(); i++) {
				plan1.addLUSSign((LUSSign) plan2.getLUSSigns().elementAt(i));
			}

		}

		// Full Graphic
		if (plan2.getTIDSigns().size() > 0) {
			for (int i = 0; i < plan2.getTIDSigns().size(); i++) {
				plan1.addTIDSign((IVMSSign) plan2.getTIDSigns().elementAt(i));
			}

		}

		// Full Graphic
		if (plan2.getTTDSigns().size() > 0) {
			for (int i = 0; i < plan2.getTTDSigns().size(); i++) {
				plan1.addTTDSign((IVMSSign) plan2.getTTDSigns().elementAt(i));
			}

		}
		if (plan2.getTMDSigns().size() > 0) {
			for (int i = 0; i < plan2.getTMDSigns().size(); i++) {
				plan1.addTMDSign((TMDSign) plan2.getTMDSigns().elementAt(i));
			}

		}

		// Full Graphic
		if (plan2.getTEDSigns().size() > 0) {
			for (int i = 0; i < plan2.getTEDSigns().size(); i++) {
				plan1.addTEDSign((IVMSSign) plan2.getTEDSigns().elementAt(i));
			}

		}

		// Full Graphic
		if (plan2.getTSDSigns().size() > 0) {
			for (int i = 0; i < plan2.getTSDSigns().size(); i++) {
				plan1.addTSDSign((TSDSign) plan2.getTSDSigns().elementAt(i));
			}

		}

		if (plan2.getKPESignList().size() > 0) {
			for (int i = 0; i < plan2.getKPESignList().size(); i++) {
				plan1.addKPESign((KPESign) plan2.getKPESignList().elementAt(i));
			}

		}

		if (plan2.getCLLocks().size() > 0) {
			for (int i = 0; i < plan2.getCLLocks().size(); i++) {
				plan1.addCLLock((CLLock) plan2.getCLLocks().elementAt(i));
			}

		}

		if (plan2.getSPLocks().size() > 0) {
			for (int i = 0; i < plan2.getSPLocks().size(); i++) {
				plan1.addSPLock((SPLock) plan2.getSPLocks().elementAt(i));
			}

		}

		if (plan2.getActiveSPLocks().size() > 0) {
			for (int i = 0; i < plan2.getActiveSPLocks().size(); i++) {
				plan1.addActiveSPLock((ActiveSPLock) plan2.getActiveSPLocks().elementAt(i));
			}

		}

		if (plan2.getLPLocks().size() > 0) {
			for (int i = 0; i < plan2.getLPLocks().size(); i++) {
				plan1.addLPLock((LPLock) plan2.getLPLocks().elementAt(i));
			}

		}

		if (plan2.getFaxCmd().size() > 0) {
			for (int i = 0; i < plan2.getFaxCmd().size(); i++) {
				plan1.addFaxCmd((FaxCmd) plan2.getFaxCmd().elementAt(i));
			}

		}

		if (plan2.getPageCmd().size() > 0) {
			for (int i = 0; i < plan2.getPageCmd().size(); i++) {
				plan1.addPageCmd((PageCmd) plan2.getPageCmd().elementAt(i));
			}

		}

		if (plan2.getPhoneCmd().size() > 0) {
			for (int i = 0; i < plan2.getPhoneCmd().size(); i++) {
				plan1.addPhoneCmd((PhoneCmd) plan2.getPhoneCmd().elementAt(i));
			}

		}

		// ST 08/07/2010: for EA
		if (plan2.getAVMSSigns().size() > 0) {
			for (int i = 0; i < plan2.getAVMSSigns().size(); i++) {
				plan1.addAVMSSign((AVMSSign) plan2.getAVMSSigns().elementAt(i));
			}
		}

		// YL 24/11/2011: for EAC affects WVT
		// if (plan2.getFMSSigns().size() > 0) {
		// for (int i = 0; i < plan2.getFMSSigns().size(); i++) {
		// plan1.addFMSSign((FMSSign) plan2.getFMSSigns().elementAt(i));
		// }
		//
		// }

		return plan1;
	}

	public static TEMPlanDetail getMergedOverwitePlans(TEMPlanDetail planME, TEMPlanDetail planAE) {
		LOG.debug("Merge Plans (plan1, plan2)");

		for (int i = 0; i < planME.getTIDSigns().size(); i++) {
			final IVMSSign vmsSign1 = (IVMSSign) planME.getTIDSigns().elementAt(i);

			String tidIDME = vmsSign1.getEqtSiteID();
			// TODO: Suharman 06Jan13 - The line below will cause class cast exception
			int zoneTypeCode = ((TIDSignDetail) planME.getTIDSigns().elementAt(i)).getZoneTypeCode();
			boolean addToPlan = true;

			if (zoneTypeCode == 4) {
				for (int j = 0; j < planAE.getTIDSigns().size(); j++) {
					final IVMSSign vmsSign2 = (IVMSSign) planME.getTIDSigns().elementAt(j);
					String tidIDAE = vmsSign2.getEqtSiteID();

					if (tidIDME.equals(tidIDAE)) {
						addToPlan = false;
					}
				}
			}

			if (addToPlan) {
				planAE.addTIDSign((IVMSSign) planME.getTIDSigns().elementAt(i));
			}
		}

		planAE.getTTDSigns().addAll(planME.getTTDSigns());
		planAE.getTMDSigns().addAll(planME.getTMDSigns());
		planAE.getTMDSigns().addAll(planME.getTMDSigns());
		planAE.getLUSSigns().addAll(planME.getLUSSigns());
		planAE.getTEDSigns().addAll(planME.getTEDSigns());
		planAE.getTSDSigns().addAll(planME.getTSDSigns());

		// ST 08/07/2010: for EA
		planAE.getAVMSSigns().addAll(planME.getAVMSSigns());

		// YL 20111207: for EAC affects WVT
		// planAE.getFMSSigns().addAll(planME.getFMSSigns());

		KPESign kpesign1 = null;
		KPESign kpesign2 = null;
		if (planME.getKPESignList().size() == 1) {
			kpesign1 = (KPESign) planME.getKPESignList().elementAt(0);
		}

		if (planAE.getKPESignList().size() == 1) {
			kpesign2 = (KPESign) planAE.getKPESignList().elementAt(0);
		}

		if (kpesign1 != null && kpesign2 != null) {
			if (kpesign1.getMsgPriority() > kpesign2.getMsgPriority()) {
				planAE.getKPESignList().removeAllElements();
				planAE.addKPESign(kpesign1);
			}
		} else if (kpesign1 != null) {
			planAE.addKPESign(kpesign1);
		}

		return planAE;
	}

}
