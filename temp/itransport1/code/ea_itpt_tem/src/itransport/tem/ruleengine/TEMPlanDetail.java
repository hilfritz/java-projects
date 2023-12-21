package itransport.tem.ruleengine;

import itransport.tem.common.TEMPlan;
import itransport.tem.common.emas.KPESign;
import itransport.tem.common.emas.LUSSign;
import itransport.tem.common.emas.TMDSign;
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
import itransport.tem.ime.TEMException;
import itransport.tem.ruleengine.emasarterial.AVMSSign;

public class TEMPlanDetail extends TEMPlan {
	public TEMPlanDetail() throws TEMException {
	}

	public TEMPlanDetail(final TEMPlan plan) throws TEMException {
		super(plan);
	}

	public void setPlan(final TEMPlan plan) {
		int i;

		if (plan.getLUSSigns().size() > 0) {
			for (i = 0; i < plan.getLUSSigns().size(); ++i) {
				addLUSSign((LUSSign) plan.getLUSSigns().elementAt(i));
			}
		}

		// Full Graphic
		if (plan.getTIDSigns().size() > 0) {
			for (i = 0; i < plan.getTIDSigns().size(); ++i) {
				addTIDSign((IVMSSign) plan.getTIDSigns().elementAt(i));
			}
		}

		// ST: EMas arterial
		if (plan.getAVMSSigns().size() > 0) {
			for (i = 0; i < plan.getAVMSSigns().size(); ++i) {
				addAVMSSign((AVMSSign) plan.getAVMSSigns().elementAt(i));
			}
		}

		// YL 24/11/2011: for EAC affects WVT
		if (plan.getFMSSigns().size() > 0) {
			for (i = 0; i < plan.getFMSSigns().size(); ++i) {
				addFMSSign((FMSSign) plan.getFMSSigns().elementAt(i));
			}
		}

		// Full Graphic
		if (plan.getTTDSigns().size() > 0) {
			for (i = 0; i < plan.getTTDSigns().size(); ++i) {
				addTTDSign((IVMSSign) plan.getTTDSigns().elementAt(i));
			}
		}

		if (plan.getTMDSigns().size() > 0) {
			for (i = 0; i < plan.getTMDSigns().size(); ++i) {
				addTMDSign((TMDSign) plan.getTMDSigns().elementAt(i));
			}
		}

		// Full Graphic
		if (plan.getTEDSigns().size() > 0) {
			for (i = 0; i < plan.getTEDSigns().size(); ++i) {
				addTEDSign((IVMSSign) plan.getTEDSigns().elementAt(i));
			}
		}

		// Full Graphic
		if (plan.getTSDSigns().size() > 0) {
			for (i = 0; i < plan.getTSDSigns().size(); ++i) {
				addTSDSign((IVMSSign) plan.getTSDSigns().elementAt(i));
			}
		}

		if (plan.getCLLocks().size() > 0) {
			for (i = 0; i < plan.getCLLocks().size(); ++i) {
				addCLLock((CLLock) plan.getCLLocks().elementAt(i));
			}
		}

		if (plan.getSPLocks().size() > 0) {
			for (i = 0; i < plan.getSPLocks().size(); ++i) {
				addSPLock((SPLock) plan.getSPLocks().elementAt(i));
			}
		}

		if (plan.getActiveSPLocks().size() > 0) {
			for (i = 0; i < plan.getActiveSPLocks().size(); ++i) {
				addActiveSPLock((ActiveSPLock) plan.getActiveSPLocks().elementAt(i));
			}
		}

		if (plan.getLPLocks().size() > 0) {
			for (i = 0; i < plan.getLPLocks().size(); ++i) {
				addLPLock((LPLock) plan.getLPLocks().elementAt(i));
			}
		}

		if (plan.getFaxCmd().size() > 0) {
			for (i = 0; i < plan.getFaxCmd().size(); ++i) {
				addFaxCmd((FaxCmd) plan.getFaxCmd().elementAt(i));
			}
		}

		if (plan.getPageCmd().size() > 0) {
			for (i = 0; i < plan.getPageCmd().size(); ++i) {
				addPageCmd((PageCmd) plan.getPageCmd().elementAt(i));
			}
		}

		if (plan.getPhoneCmd().size() > 0) {
			for (i = 0; i < plan.getPhoneCmd().size(); ++i) {
				addPhoneCmd((PhoneCmd) plan.getPhoneCmd().elementAt(i));
			}
		}

		if (plan.getKPESignList().size() > 0) {
			for (i = 0; i < plan.getKPESignList().size(); ++i) {
				addKPESign((KPESign) plan.getKPESignList().elementAt(i));
			}
		}

		if (plan.getFmsSignList().size() > 0) {
			for (i = 0; i < plan.getFmsSignList().size(); ++i) {
				addFMSSign((FMSSign) plan.getFmsSignList().elementAt(i));
			}
		}

		if (plan.getFisSignList().size() > 0) {
			for (i = 0; i < plan.getFisSignList().size(); ++i) {
				addFISSign((FISSign) plan.getFmsSignList().elementAt(i));
			}
		}
	}
}