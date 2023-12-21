package itransport.tem.common;

import java.sql.PreparedStatement;
import java.text.DecimalFormat;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Set;
import java.util.Vector;

import oracle.jdbc.OracleResultSet;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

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
import itransport.tem.constants.EquipmentType;
import itransport.tem.db.DBConnect;
import itransport.tem.ime.TEMException;
import itransport.tem.ruleengine.db.EquipmentStatus;
import itransport.tem.ruleengine.emas.Eway;
import itransport.tem.ruleengine.emas.TEPSignDetail;
import itransport.tem.ruleengine.emas.TIPSignDetail;
import itransport.tem.ruleengine.emas.TSPSignDetail;
import itransport.tem.ruleengine.emas.TTPSignDetail;
import itransport.tem.ruleengine.emasarterial.AVMSSign;
import itransport.tem.utils.TEMPpty;

public class TEMPlan {
	private static final Log LOG = LogFactory.getLog(TEMPlan.class);

	private static final Character CHAR_M = new Character('M');
	private static final Character CHAR_O = new Character('O');
	private static final Character CHAR_N = new Character('N');

	private static final Character CHAR_A = new Character('A');
	private static final Character CHAR_R = new Character('R');

	private static final Character CHAR_D = new Character('D');
	private int ipId;
	private int irId;
	private long ipTime;
	private float confidenceIndex;
	private final Vector tidSignVtr = new Vector();

	// ST: for EA Emas Arterial
	private final Vector avmsSignVtr = new Vector();
	private final Vector tsdSignVtr = new Vector();
	private final Vector ttdSignVtr = new Vector();
	private final Vector tedSignVtr = new Vector();

	private final Vector tmdSignVtr = new Vector();
	private final Vector lusSignVtr = new Vector();
	private final Vector clLockVtr = new Vector();
	private final Vector spLockVtr = new Vector();
	private final Vector activeSPLockVtr = new Vector();
	private final Vector lpLockVtr = new Vector();
	private final Vector opLockVtr = new Vector();
	private final Vector diversionPlanVtr = new Vector();
	private final Vector greenWindowRequestVtr = new Vector();
	private final Vector gActionListVtr = new Vector();
	private final Vector faxCmdVtr = new Vector();
	private final Vector phoneCmdVtr = new Vector();
	private final Vector pageCmdVtr = new Vector();

	private final Vector vtrMatchedCases = new Vector();

	private final Hashtable eqtOATbl = new Hashtable();
	private final Hashtable eqtORTbl = new Hashtable();
	private final Hashtable eqtODTbl = new Hashtable();
	private final Hashtable eqtNATbl = new Hashtable();
	private final Hashtable eqtMATbl = new Hashtable();
	private final Hashtable eqtAcceptedTbl = new Hashtable();

	// YL 24/11/2011: for EAC affects WVT
	private final Vector fmsSignVtr = new Vector();

	private Vector fmsSignList = new Vector();
	private Vector fisSignList = new Vector();
	private Vector kpeSignList = new Vector();

	public TEMPlan() throws TEMException {
		try {
			setIPID(-1);
			setIRID(-1);
			this.ipTime = 0L;
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate TEMPlan: " + teme.getMessage());
			throw teme;
		}
	}

	public TEMPlan(final TEMPlan plan) throws TEMException {
		try {
			setIPID(plan.getIPID());
			setIRID(plan.getIRID());
			setIpTime(plan.ipTime);
			this.faxCmdVtr.addAll(plan.faxCmdVtr);
			this.phoneCmdVtr.addAll(plan.phoneCmdVtr);
			this.pageCmdVtr.addAll(plan.pageCmdVtr);
			this.tidSignVtr.addAll(plan.tidSignVtr);
			this.tsdSignVtr.addAll(plan.tsdSignVtr);
			this.ttdSignVtr.addAll(plan.ttdSignVtr);
			this.tedSignVtr.addAll(plan.tedSignVtr);
			this.tmdSignVtr.addAll(plan.tmdSignVtr);
			this.lusSignVtr.addAll(plan.lusSignVtr);
			this.clLockVtr.addAll(plan.clLockVtr);
			this.spLockVtr.addAll(plan.spLockVtr);
			this.activeSPLockVtr.addAll(plan.activeSPLockVtr);
			this.lpLockVtr.addAll(plan.lpLockVtr);
			this.opLockVtr.addAll(plan.opLockVtr);
			this.diversionPlanVtr.addAll(plan.diversionPlanVtr);
			this.greenWindowRequestVtr.addAll(plan.greenWindowRequestVtr);
			this.gActionListVtr.addAll(plan.gActionListVtr);
			this.kpeSignList.addAll(plan.kpeSignList);
			this.fmsSignList.addAll(plan.fmsSignList);
			this.fisSignList.addAll(plan.fisSignList);

			// ST 08/07/2010: added for EA
			this.avmsSignVtr.addAll(plan.avmsSignVtr);

			// YL 24/11/2011: for EAC affects WVT
			// this.fmsSignVtr.addAll(plan.fmsSignVtr);

		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate TEMPlan: " + teme.getMessage());
			throw teme;
		}
	}

	public TEMPlan(final int newIRID) throws TEMException {
		try {
			setIPID(-1);
			setIRID(newIRID);
			this.ipTime = 0L;
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate TEMPlan: " + teme.getMessage());
			throw teme;
		}
	}

	public void clearActionVectors() {
		this.faxCmdVtr.clear();
		this.phoneCmdVtr.clear();
		this.pageCmdVtr.clear();
		this.tidSignVtr.clear();
		this.tsdSignVtr.clear();
		this.ttdSignVtr.clear();
		this.tedSignVtr.clear();
		this.tmdSignVtr.clear();
		this.lusSignVtr.clear();
		this.clLockVtr.clear();
		this.spLockVtr.clear();
		this.opLockVtr.clear();
		this.activeSPLockVtr.clear();
		this.lpLockVtr.clear();
		this.diversionPlanVtr.clear();
		this.greenWindowRequestVtr.clear();
		this.gActionListVtr.clear();
		this.vtrMatchedCases.clear();
		this.kpeSignList.clear();
		this.fmsSignList.clear();
		this.fisSignList.clear();

		// ST 08/07/2010: added for EA
		this.avmsSignVtr.clear();

		// YL 24/11/2011: for EAC affects WVT
		this.fmsSignVtr.clear();
	}

	public void addTmdTsdTidTtdCmds(final TEMPlan newplan) {
		if (newplan != null) {
			LOG.debug("addTmdTsdTidTtdCmds() from RuleEngine, not overriding current IP");
			final Hashtable oldEqtTable = new Hashtable();

			// TID and TIP Sign
			for (int i = 0; i < this.tidSignVtr.size(); ++i) {
				final IVMSSign vmsSign = (IVMSSign) this.tidSignVtr.elementAt(i);
				oldEqtTable.put(vmsSign.getEqtSiteID(), vmsSign);
			}

			for (int i = 0; i < newplan.tidSignVtr.size(); ++i) {
				final IVMSSign vmsSign = (IVMSSign) newplan.tidSignVtr.elementAt(i);
				if (!(oldEqtTable.containsKey(vmsSign.getEqtSiteID()))) {
					this.tidSignVtr.addElement(vmsSign);
				}
			}
			oldEqtTable.clear();

			// TSD and TSP Sign
			for (int i = 0; i < this.tsdSignVtr.size(); ++i) {
				final IVMSSign vmsSign = (IVMSSign) this.tsdSignVtr.elementAt(i);
				oldEqtTable.put(vmsSign.getEqtSiteID(), vmsSign);
			}

			for (int i = 0; i < newplan.tsdSignVtr.size(); ++i) {
				final IVMSSign vmsSign = (IVMSSign) newplan.tsdSignVtr.elementAt(i);
				if (!(oldEqtTable.containsKey(vmsSign.getEqtSiteID()))) {
					this.tsdSignVtr.addElement(vmsSign);
				}
			}
			oldEqtTable.clear();

			// TTD and TTP Sign
			for (int i = 0; i < this.ttdSignVtr.size(); ++i) {
				final IVMSSign vmsSign = (IVMSSign) this.ttdSignVtr.elementAt(i);
				oldEqtTable.put(vmsSign.getEqtSiteID(), vmsSign);
			}

			for (int i = 0; i < newplan.ttdSignVtr.size(); ++i) {
				final IVMSSign vmsSign = (IVMSSign) newplan.ttdSignVtr.elementAt(i);
				if (!(oldEqtTable.containsKey(vmsSign.getEqtSiteID()))) {
					this.ttdSignVtr.addElement(vmsSign);
				}
			}
			oldEqtTable.clear();

			// TMD Sign
			if (!TEMPpty.disabledExistingVMS) {
				for (int i = 0; i < this.tmdSignVtr.size(); ++i) {
					final TMDSign oldObj = (TMDSign) this.tmdSignVtr.elementAt(i);
					oldEqtTable.put(oldObj.eqtSiteID, oldObj);
				}

				for (int i = 0; i < newplan.tmdSignVtr.size(); ++i) {
					final TMDSign newObj = (TMDSign) newplan.tmdSignVtr.elementAt(i);
					if (!(oldEqtTable.containsKey(newObj.eqtSiteID))) {
						this.tmdSignVtr.addElement(newObj);
					}
				}
				oldEqtTable.clear();
			}
		}
	}

	public void addActionsToTEMPlan(final TEMPlan newplan) {
		if (newplan != null) {
			this.faxCmdVtr.addAll(newplan.faxCmdVtr);
			this.phoneCmdVtr.addAll(newplan.phoneCmdVtr);
			this.pageCmdVtr.addAll(newplan.pageCmdVtr);
			this.tedSignVtr.addAll(newplan.tedSignVtr);
			this.lusSignVtr.addAll(newplan.lusSignVtr);
			this.tidSignVtr.addAll(newplan.tidSignVtr);
			this.ttdSignVtr.addAll(newplan.ttdSignVtr);
			this.tmdSignVtr.addAll(newplan.tmdSignVtr);
			this.tsdSignVtr.addAll(newplan.tsdSignVtr);
			this.clLockVtr.addAll(newplan.clLockVtr);
			this.spLockVtr.addAll(newplan.spLockVtr);
			this.activeSPLockVtr.addAll(newplan.activeSPLockVtr);
			this.lpLockVtr.addAll(newplan.lpLockVtr);
			this.opLockVtr.addAll(newplan.opLockVtr);
			this.diversionPlanVtr.addAll(newplan.diversionPlanVtr);
			this.greenWindowRequestVtr.addAll(newplan.greenWindowRequestVtr);
			this.gActionListVtr.addAll(newplan.gActionListVtr);
			this.kpeSignList.addAll(newplan.kpeSignList);
			this.fmsSignList.addAll(newplan.fmsSignList);
			this.fisSignList.addAll(newplan.fisSignList);

			// ST 08/07/2010: added for EA
			this.avmsSignVtr.addAll(newplan.avmsSignVtr);

			// YL 24/11/2011: for EAC affects WVT
			// this.fmsSignVtr.addAll(newplan.fmsSignVtr);
		}
	}

	public boolean removeActionInList(final Vector list, final Action action) {
		Iterator it = list.iterator();
	    while (it.hasNext()){
	    	Object obj = it.next();
	    	if (obj instanceof Action) {
	    		Action item = (Action)obj;
	    		if (item.getEqtSiteID().equalsIgnoreCase(action.getEqtSiteID())) {
	    			it.remove();
	    			return true;
	    		}
	    	}
	    }
	    
	    return false;
	}

	public void appendEEFromTEMPlan(final TEMPlan eePlan) {
		LOG.debug("appendEEFromTEMPlan::Start. Plan:\r\n" + eePlan.toString());
		Vector eeActionList = new Vector();

		// Replace TIPSignDetail object
		Iterator it = eePlan.getTIDSigns().iterator();
	    while (it.hasNext()){
	    	Object obj = it.next();
	    	if (obj instanceof TIPSignDetail) {
	    		TIPSignDetail item = (TIPSignDetail)obj;
	    		removeActionInList(this.getTIDSigns(), item);
	    		eeActionList.add(item);
	    	}
	    }

		// Replace TEPSignDetail object
		it = eePlan.getTEDSigns().iterator();
	    while (it.hasNext()){
	    	Object obj = it.next();
	    	if (obj instanceof TEPSignDetail) {
	    		TEPSignDetail item = (TEPSignDetail)obj;
	    		removeActionInList(this.getTEDSigns(), item);
	    		eeActionList.add(item);
	    	}
	    }

		// Replace TTPSignDetail object
		it = eePlan.getTTDSigns().iterator();
	    while (it.hasNext()){
	    	Object obj = it.next();
	    	if (obj instanceof TTPSignDetail) {
	    		TTPSignDetail item = (TTPSignDetail)obj;
	    		removeActionInList(this.getTTDSigns(), item);
	    		eeActionList.add(item);
	    	}
	    }

		// Replace TSPSignDetail object
		it = eePlan.getTSDSigns().iterator();
	    while (it.hasNext()){
	    	Object obj = it.next();
	    	if (obj instanceof TSPSignDetail) {
	    		TSPSignDetail item = (TSPSignDetail)obj;
	    		removeActionInList(this.getTSDSigns(), item);
	    		eeActionList.add(item);
	    	}
	    }

		// Add the EE actions to the plan
	    StringBuilder sb = new StringBuilder("Replaced Actions:\r\n");
		it = eeActionList.iterator();
	    while (it.hasNext()){
	    	Object obj = it.next();
	    	if (obj instanceof Action) {
	    		Action item = (Action)obj;
	    		sb.append(item.toString());
	    		this.addActionObj(item);
	    	}
	    }

	    LOG.debug("appendEEFromTEMPlan::End. " + sb.toString());
	}

	public void filterEEFromTEMPlan() {
		LOG.debug("filterEEFromTEMPlan::start.");
		// Remove TIPSignDetail object
		Iterator it = tidSignVtr.iterator();
	    while (it.hasNext()){
	    	Object item = it.next();
	    	if (item instanceof TIPSignDetail) {
	    		it.remove();
	    	}
	    }

		// Remove TEPSignDetail object
	    it = tedSignVtr.iterator();
	    while (it.hasNext()){
	    	Object item = it.next();
	    	if (item instanceof TEPSignDetail) {
	    		it.remove();
	    	}
	    }

		// Remove TTPSignDetail object
	    it = ttdSignVtr.iterator();
	    while (it.hasNext()){
	    	Object item = it.next();
	    	if (item instanceof TTPSignDetail) {
	    		it.remove();
	    	}
	    }

		// Remove TSPSignDetail object
	    it = tsdSignVtr.iterator();
		tsdSignVtr.clear();
	    while (it.hasNext()){
	    	Object item = it.next();
	    	if (item instanceof TSPSignDetail) {
	    		it.remove();
	    	}
	    }
	}

	public void filterExistEEFromTEMPlan(TEMPlan checkingPlan) {
		LOG.debug("filterExistEEFromTEMPlan::start.");

		Set existingID = getEwayEqtIDSet(checkingPlan);

		// Remove TIPSignDetail object
		Iterator it = tidSignVtr.iterator();
		while (it.hasNext()) {
			IVMSSign item = (IVMSSign) it.next();
			if (item instanceof TIPSignDetail && existingID.contains(item.getEqtSiteID())) {
				it.remove();
			}
		}

		// Remove TEPSignDetail object
		it = tedSignVtr.iterator();
		while (it.hasNext()) {
			IVMSSign item = (IVMSSign) it.next();
			if (item instanceof TEPSignDetail && existingID.contains(item.getEqtSiteID())) {
				it.remove();
			}
		}

		// Remove TTPSignDetail object
		it = ttdSignVtr.iterator();
		while (it.hasNext()) {
			IVMSSign item = (IVMSSign) it.next();
			if (item instanceof TTPSignDetail && existingID.contains(item.getEqtSiteID())) {
				it.remove();
			}
		}

		// Remove TSPSignDetail object
		it = tsdSignVtr.iterator();
		tsdSignVtr.clear();
		while (it.hasNext()) {
			IVMSSign item = (IVMSSign) it.next();
			if (item instanceof TSPSignDetail && existingID.contains(item.getEqtSiteID())) {
				it.remove();
			}
		}
	}

	private Set getEwayEqtIDSet(TEMPlan checkingPlan) {
		Set existingID = new HashSet();
		Iterator existingIter = checkingPlan.tidSignVtr.iterator();
		while (existingIter.hasNext()) {
			IVMSSign existingEqt = (IVMSSign) existingIter.next();
			existingID.add(existingEqt.getEqtSiteID());
		}
		existingIter = checkingPlan.tedSignVtr.iterator();
		while (existingIter.hasNext()) {
			IVMSSign existingEqt = (IVMSSign) existingIter.next();
			existingID.add(existingEqt.getEqtSiteID());
		}
		existingIter = checkingPlan.ttdSignVtr.iterator();
		while (existingIter.hasNext()) {
			IVMSSign existingEqt = (IVMSSign) existingIter.next();
			existingID.add(existingEqt.getEqtSiteID());
		}
		existingIter = checkingPlan.tsdSignVtr.iterator();
		while (existingIter.hasNext()) {
			IVMSSign existingEqt = (IVMSSign) existingIter.next();
			existingID.add(existingEqt.getEqtSiteID());
		}
		return existingID;
	}

	public void setCI(final float newCI) {
		this.confidenceIndex = newCI;
	}

	public final void setIpTime(final long newIpTime) {
		this.ipTime = newIpTime;
	}

	public final void setIPID(final int newIPID) throws TEMException {
		if ((newIPID >= TEMPpty.ipIdMin) && (newIPID <= TEMPpty.ipIdMax)) {
			this.ipId = newIPID;
		} else {
			throw new TEMException("Attempted to set IP ID out of bound: " + newIPID);
		}
	}

	public final void setIRID(final int newIRID) throws TEMException {
		if ((newIRID >= TEMPpty.notAppIrId) && (newIRID <= TEMPpty.irIdMax)) {
			this.irId = newIRID;
		} else {
			throw new TEMException("Attempted to set IR ID out of bound: " + newIRID);
		}
	}

	public void addFaxCmd(final FaxCmd obj) {
		this.faxCmdVtr.add(obj);
	}

	public void addKPESign(KPESign obj) {
		this.kpeSignList.add(obj);
	}

	public void addKPEVtr(Vector vKPE) {
		kpeSignList.addAll(vKPE);
	}

	public void addPhoneCmd(final PhoneCmd obj) {
		this.phoneCmdVtr.add(obj);
	}

	public void addPageCmd(final PageCmd obj) {
		this.pageCmdVtr.add(obj);
	}

	public void addTIDSign(final IVMSSign obj) {
		this.tidSignVtr.add(obj);
	}

	public void addTIPSign(final IVMSSign obj) {
		addTIDSign(obj);
	}

	private void removeTIPSign(final IVMSSign obj) {
		this.tidSignVtr.remove(obj);
	}

	// ST: for EA Emas Arterial
	public void addAVMSSign(final AVMSSign obj) {
		this.avmsSignVtr.add(obj);
	}

	public void addFMSSign(final FMSSign obj) {
		this.fmsSignVtr.add(obj);
	}

	public void addTSDSign(final IVMSSign obj) {
		this.tsdSignVtr.add(obj);
	}

	public void addTSPSign(final IVMSSign obj) {
		addTSDSign(obj);
	}

	public void addTTDSign(final IVMSSign obj) {
		this.ttdSignVtr.add(obj);
	}

	public void addTTPSign(final IVMSSign obj) {
		addTTDSign(obj);
	}

	public void addTEDSign(final IVMSSign obj) {
		this.tedSignVtr.add(obj);
	}

	public void addTEPSign(final IVMSSign obj) {
		addTEDSign(obj);
	}

	public void addTMDSign(final TMDSign obj) {
		this.tmdSignVtr.add(obj);
	}

	public void addLUSSign(final LUSSign obj) {
		this.lusSignVtr.add(obj);
	}

	public void addCLLock(final CLLock obj) {
		this.clLockVtr.add(obj);
	}

	public void addSPLock(final SPLock obj) {
		this.spLockVtr.add(obj);
	}

	public void addActiveSPLock(final ActiveSPLock obj) {
		this.activeSPLockVtr.add(obj);
	}

	public void addLPLock(final LPLock obj) {
		this.lpLockVtr.add(obj);
	}

	public void addOPLock(final OPLock obj) {
		this.opLockVtr.add(obj);
	}

	public void addDiversionPlan(final DiversionPlan obj) {
		this.diversionPlanVtr.add(obj);
	}

	public void addGreenWindowRequest(final GreenWindowRequest obj) {
		this.greenWindowRequestVtr.add(obj);
	}

	public void addGActionList(final GActionList obj) {
		this.gActionListVtr.add(obj);
	}

	public void addFaxCmdVtr(final Vector vFax) {
		this.faxCmdVtr.addAll(vFax);
	}

	public void addPhoneCmdVtr(final Vector vPhone) {
		this.phoneCmdVtr.addAll(vPhone);
	}

	public void addPageCmdVtr(final Vector vPage) {
		this.pageCmdVtr.addAll(vPage);
	}

	public void addLUSSignVtr(final Vector vLUS) {
		this.lusSignVtr.addAll(vLUS);
	}

	public void addTEDSignVtr(final Vector vTED) {
		this.tedSignVtr.addAll(vTED);
	}

	public void addActionObj(final Action aobj) {
		String ctrtype = aobj.getEqtCtrlType();

		if (!TEMPpty.disabledExistingVMS && EquipmentType.TID.equals(ctrtype)) {
			final IVMSSign obj = (TIDSign) aobj;
			addTIDSign(obj);
		} else if (EquipmentType.TIP.equals(ctrtype)) {
			final IVMSSign obj = (TIPSign) aobj;
			addTIPSign(obj);
		} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TED.equals(ctrtype)) {
			final IVMSSign obj = (TEDSign) aobj;
			addTEDSign(obj);
		} else if (EquipmentType.TEP.equals(ctrtype)) {
			final IVMSSign obj = (TEPSign) aobj;
			addTEPSign(obj);
		} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TMD.equals(ctrtype)
				&& ((aobj.getSysID().equals("EMAS")) || aobj.getSysID().equals("EM"))) {
			final TMDSign obj = (TMDSign) aobj;
			addTMDSign(obj);
		} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TTD.equals(ctrtype)) {
			final IVMSSign obj = (TTDSign) aobj;
			addTTDSign(obj);
		} else if (EquipmentType.TTP.equals(ctrtype)) {
			final IVMSSign obj = (TTPSign) aobj;
			addTTPSign(obj);
		} else if (!TEMPpty.disabledExistingVMS && EquipmentType.TSD.equals(ctrtype)) {
			final IVMSSign obj = (TSDSign) aobj;
			addTSDSign(obj);
		} else if (EquipmentType.TSP.equals(ctrtype)) {
			final IVMSSign obj = (TSPSign) aobj;
			addTSPSign(obj);
		} else if (EquipmentType.LUS.equals(ctrtype)) {
			final LUSSign obj = (LUSSign) aobj;
			addLUSSign(obj);
		} else if (ctrtype.equals("SP")) {
			final SPLock obj = (SPLock) aobj;
			addSPLock(obj);
		} else if (ctrtype.equals("CL")) {
			final CLLock obj = (CLLock) aobj;
			addCLLock(obj);
		} else if (ctrtype.equals("LP")) {
			final LPLock obj = (LPLock) aobj;
			addLPLock(obj);
		} else if (ctrtype.equals("OP")) {
			final OPLock obj = (OPLock) aobj;
			addOPLock(obj);
		} else if (ctrtype.equals("APS")) {
			final ActiveSPLock obj = (ActiveSPLock) aobj;
			addActiveSPLock(obj);
		} else if (ctrtype.equals("AL")) {
			final GActionList obj = (GActionList) aobj;
			addGActionList(obj);
		} else if (ctrtype.equals("GWR")) {
			final GreenWindowRequest obj = (GreenWindowRequest) aobj;
			addGreenWindowRequest(obj);
		} else if (ctrtype.equals("DIVERSIONPLAN")) {
			final DiversionPlan obj = (DiversionPlan) aobj;
			addDiversionPlan(obj);
		} else if (ctrtype.equals("FAX")) {
			final FaxCmd obj = (FaxCmd) aobj;
			addFaxCmd(obj);
		} else if (ctrtype.equals("PAGE")) {
			final PageCmd obj = (PageCmd) aobj;
			addPageCmd(obj);
		} else if (ctrtype.equals("PHONE")) {
			final PhoneCmd obj = (PhoneCmd) aobj;
			addPhoneCmd(obj);
		} else if (ctrtype.equals("KPE")) {
			final KPESign obj = (KPESign) aobj;
			addKPESign(obj);
		}

		// YL
		// else if ((ctrtype.equals("TMD") || ctrtype.equals("AVMS")) && aobj.getSysID().equals("ST")) {

		else if ((ctrtype.equals("TMD") || ctrtype.equals("AVMS") || ctrtype.equals("EVMS"))
				&& aobj.getSysID().equals("ST")) {

			final FMSSign obj = (FMSSign) aobj;
			addFMSSign(obj);
		} else if ((ctrtype.equals("NES") || ctrtype.equals("NLTS")) && aobj.getSysID().equals("ST")) {
			final FISSign obj = (FISSign) aobj;
			addFISSign(obj);
		}
		// ST 08/07/2010: added for EA
		else if (ctrtype.equals("RVMS") || ctrtype.equals("CVMS")) {
			final AVMSSign obj = (AVMSSign) aobj;
			addAVMSSign(obj);
		}

		// YL added for EAC affects WVT (EVMS/AVMS)
		// else if (ctrtype.equals("EVMS") || ctrtype.equals("AVMS")) {
		// final FMSSign obj = (FMSSign) aobj;
		// LOG.trace("add FMSSign");
		// addFMSSign(obj);
		// }

		else {
			LOG.error("Add Action Object : Unknown type=" + aobj.getEqtCtrlType());
		}
	}

	public void removeActionObj(final Action aobj) {
		String ctrtype = aobj.getEqtCtrlType();

		if (EquipmentType.TIP.equals(ctrtype)) {
			final IVMSSign obj = (TIPSign) aobj;
			removeTIPSign(obj);
		} else {
			LOG.error("Remove Action Object : Unknown type=" + aobj.getEqtCtrlType());
		}
	}

	public void addCmdToTbl(final Action aobj) {
		final String cmdStatus = aobj.getCmdStatus();
		final String eqtIDCtrType = String.valueOf(new StringBuffer(aobj.getEqtSiteID()).append("|").append(
				aobj.getEqtCtrlType()));

		final String strOA = String.valueOf(CHAR_O).concat(String.valueOf(CHAR_A));
		final String strOR = String.valueOf(CHAR_O).concat(String.valueOf(CHAR_R));
		final String strOD = String.valueOf(CHAR_O).concat(String.valueOf(CHAR_D));
		final String strNA = String.valueOf(CHAR_N).concat(String.valueOf(CHAR_A));
		final String strMA = String.valueOf(CHAR_M).concat(String.valueOf(CHAR_A));

		if (cmdStatus.equals(strOA)) {
			this.eqtOATbl.put(eqtIDCtrType, aobj);
			this.eqtAcceptedTbl.put(eqtIDCtrType, aobj);
		} else if (cmdStatus.equals(strOR)) {
			this.eqtORTbl.put(eqtIDCtrType, aobj);
		} else if (cmdStatus.equals(strOD)) {
			this.eqtODTbl.put(eqtIDCtrType, aobj);
			this.eqtAcceptedTbl.put(eqtIDCtrType, aobj);
		} else if (cmdStatus.equals(strNA)) {
			this.eqtNATbl.put(eqtIDCtrType, aobj);
			this.eqtAcceptedTbl.put(eqtIDCtrType, aobj);
		} else if (cmdStatus.equals(strMA)) {
			this.eqtMATbl.put(eqtIDCtrType, aobj);
			this.eqtAcceptedTbl.put(eqtIDCtrType, aobj);
		}
	}

	public void updateAcceptedCmdsToTbl(final TEMPlan curIP) {
		final int prevNum = this.eqtAcceptedTbl.size();

		final Enumeration enOA = curIP.eqtOATbl.elements();
		while (enOA.hasMoreElements()) {
			final Action aobj = (Action) enOA.nextElement();
			final String key = String.valueOf(new StringBuffer(aobj.getEqtSiteID()).append("|").append(
					aobj.getEqtCtrlType()));
			this.eqtAcceptedTbl.put(key, aobj);
		}
		final Enumeration enOD = curIP.eqtODTbl.elements();
		while (enOD.hasMoreElements()) {
			final Action aobj = (Action) enOD.nextElement();
			final String key = String.valueOf(new StringBuffer(aobj.getEqtSiteID()).append("|").append(
					aobj.getEqtCtrlType()));
			this.eqtAcceptedTbl.put(key, aobj);
		}
		final Enumeration enNA = curIP.eqtNATbl.elements();
		while (enNA.hasMoreElements()) {
			final Action aobj = (Action) enNA.nextElement();
			final String key = String.valueOf(new StringBuffer(aobj.getEqtSiteID()).append("|").append(
					aobj.getEqtCtrlType()));
			this.eqtAcceptedTbl.put(key, aobj);
		}
		final Enumeration enMA = curIP.eqtMATbl.elements();
		while (enMA.hasMoreElements()) {
			final Action aobj = (Action) enMA.nextElement();
			final String key = String.valueOf(new StringBuffer(aobj.getEqtSiteID()).append("|").append(
					aobj.getEqtCtrlType()));
			this.eqtAcceptedTbl.put(key, aobj);
		}

		LOG.debug(new StringBuffer(" updateAcceptedCmdsToTbl(): PrevNum=").append(prevNum)
				.append(", CurNum of Accepted Cmds=").append(this.eqtAcceptedTbl.size()));
	}

	public boolean hasGlideActions() {
		boolean hasGlide = false;
		if ((this.clLockVtr.size() > 0) || (this.spLockVtr.size() > 0) || (this.activeSPLockVtr.size() > 0)
				|| (this.lpLockVtr.size() > 0) || (this.opLockVtr.size() > 0) || (this.diversionPlanVtr.size() > 0)
				|| (this.greenWindowRequestVtr.size() > 0) || (this.gActionListVtr.size() > 0)) {
			hasGlide = true;
		}
		return hasGlide;
	}

	public long getIpTime() {
		return this.ipTime;
	}

	public int getIPID() {
		return this.ipId;
	}

	public int getIRID() {
		return this.irId;
	}

	public Vector getFaxCmd() {
		return this.faxCmdVtr;
	}

	public Vector getPhoneCmd() {
		return this.phoneCmdVtr;
	}

	public Vector getPageCmd() {
		return this.pageCmdVtr;
	}

	public Vector getTIDSigns() {
		return this.tidSignVtr;
	}

	// ST: for EA Emas Arterial
	public Vector getAVMSSigns() {
		return this.avmsSignVtr;
	}

	// YL 24/11/2011: for EAC affects WVT
	public Vector getFMSSigns() {
		return this.fmsSignVtr;
	}

	public Vector getTSDSigns() {
		return this.tsdSignVtr;
	}

	public Vector getTTDSigns() {
		return this.ttdSignVtr;
	}

	public Vector getTEDSigns() {
		return this.tedSignVtr;
	}

	public Vector getTMDSigns() {
		return this.tmdSignVtr;
	}

	public Vector getLUSSigns() {
		return this.lusSignVtr;
	}

	public Vector getCLLocks() {
		return this.clLockVtr;
	}

	public Vector getSPLocks() {
		return this.spLockVtr;
	}

	public Vector getActiveSPLocks() {
		return this.activeSPLockVtr;
	}

	public Vector getLPLocks() {
		return this.lpLockVtr;
	}

	public Vector getOPLocks() {
		return this.opLockVtr;
	}

	public Vector getDiversionPlans() {
		return this.diversionPlanVtr;
	}

	public Vector getGreenWindowRequests() {
		return this.greenWindowRequestVtr;
	}

	public Vector getGActionLists() {
		return this.gActionListVtr;
	}

	public float getComputedCI() {
		return this.confidenceIndex;
	}

	public Hashtable getAllAcceptedEqtFromIP() {
		return this.eqtAcceptedTbl;
	}

	public Hashtable getAllEqtFromIP() {
		Hashtable eqttable = new Hashtable();
		Vector vtr_plan = new Vector();
		Iterator vtr_plan_itr = null;
		String key = "";

		// For Full Graphic
		vtr_plan = getTIDSigns();
		if (vtr_plan != null) {
			for (vtr_plan_itr = vtr_plan.iterator(); vtr_plan_itr.hasNext();) {
				final IVMSSign vmsSign = (IVMSSign) vtr_plan_itr.next();
				key = String.valueOf(new StringBuffer(vmsSign.getEqtSiteID()).append("|").append(
						vmsSign.getEqtCtrlType()));

				eqttable.put(key, vmsSign);
			}
		}

		// For Full Graphic
		vtr_plan = getTEDSigns();
		if (vtr_plan != null) {
			for (vtr_plan_itr = vtr_plan.iterator(); vtr_plan_itr.hasNext();) {
				final IVMSSign vmsSign = (IVMSSign) vtr_plan_itr.next();
				key = String.valueOf(new StringBuffer(vmsSign.getEqtSiteID()).append("|").append(
						vmsSign.getEqtCtrlType()));

				eqttable.put(key, vmsSign);
			}
		}

		vtr_plan = getTMDSigns();
		if (vtr_plan != null) {
			TMDSign obj;
			for (vtr_plan_itr = vtr_plan.iterator(); vtr_plan_itr.hasNext(); eqttable.put(key, obj)) {
				obj = (TMDSign) vtr_plan_itr.next();
				key = String.valueOf(new StringBuffer(obj.getEqtSiteID()).append("|").append(obj.getEqtCtrlType()));
			}
		}

		// For Full Graphic
		vtr_plan = getTTDSigns();
		if (vtr_plan != null) {
			for (vtr_plan_itr = vtr_plan.iterator(); vtr_plan_itr.hasNext();) {
				final IVMSSign vmsSign = (IVMSSign) vtr_plan_itr.next();
				key = String.valueOf(new StringBuffer(vmsSign.getEqtSiteID()).append("|").append(
						vmsSign.getEqtCtrlType()));

				eqttable.put(key, vmsSign);
			}
		}

		// For Full Graphic
		vtr_plan = getTSDSigns();
		if (vtr_plan != null) {
			for (vtr_plan_itr = vtr_plan.iterator(); vtr_plan_itr.hasNext();) {
				final IVMSSign vmsSign = (IVMSSign) vtr_plan_itr.next();
				key = String.valueOf(new StringBuffer(vmsSign.getEqtSiteID()).append("|").append(
						vmsSign.getEqtCtrlType()));

				eqttable.put(key, vmsSign);
			}
		}

		vtr_plan = getLUSSigns();
		if (vtr_plan != null) {
			LUSSign obj;
			for (vtr_plan_itr = vtr_plan.iterator(); vtr_plan_itr.hasNext(); eqttable.put(key, obj)) {
				obj = (LUSSign) vtr_plan_itr.next();
				key = String.valueOf(new StringBuffer(obj.getEqtSiteID()).append("|").append(obj.getEqtCtrlType()));
			}
		}

		vtr_plan = getSPLocks();
		if (vtr_plan != null) {
			SPLock obj;
			for (vtr_plan_itr = vtr_plan.iterator(); vtr_plan_itr.hasNext(); eqttable.put(key, obj)) {
				obj = (SPLock) vtr_plan_itr.next();
				key = String.valueOf(new StringBuffer(obj.getEqtSiteID()).append("|").append(obj.getEqtCtrlType()));
			}
		}

		vtr_plan = getCLLocks();
		if (vtr_plan != null) {
			CLLock obj;
			for (vtr_plan_itr = vtr_plan.iterator(); vtr_plan_itr.hasNext(); eqttable.put(key, obj)) {
				obj = (CLLock) vtr_plan_itr.next();
				key = String.valueOf(new StringBuffer(obj.getEqtSiteID()).append("|").append(obj.getEqtCtrlType()));
			}
		}

		vtr_plan = getLPLocks();
		if (vtr_plan != null) {
			LPLock obj;
			for (vtr_plan_itr = vtr_plan.iterator(); vtr_plan_itr.hasNext(); eqttable.put(key, obj)) {
				obj = (LPLock) vtr_plan_itr.next();
				key = String.valueOf(new StringBuffer(obj.getEqtSiteID()).append("|").append(obj.getEqtCtrlType()));
			}
		}

		vtr_plan = getOPLocks();
		if (vtr_plan != null) {
			OPLock obj;
			for (vtr_plan_itr = vtr_plan.iterator(); vtr_plan_itr.hasNext(); eqttable.put(key, obj)) {
				obj = (OPLock) vtr_plan_itr.next();
				key = String.valueOf(new StringBuffer(obj.getEqtSiteID()).append("|").append(obj.getEqtCtrlType()));
			}
		}

		vtr_plan = getActiveSPLocks();
		if (vtr_plan != null) {
			ActiveSPLock obj;
			for (vtr_plan_itr = vtr_plan.iterator(); vtr_plan_itr.hasNext(); eqttable.put(key, obj)) {
				obj = (ActiveSPLock) vtr_plan_itr.next();
				key = String.valueOf(new StringBuffer(obj.getEqtSiteID()).append("|").append(obj.getEqtCtrlType()));
			}
		}

		vtr_plan = getGActionLists();
		if (vtr_plan != null) {
			GActionList obj;
			for (vtr_plan_itr = vtr_plan.iterator(); vtr_plan_itr.hasNext(); eqttable.put(key, obj)) {
				obj = (GActionList) vtr_plan_itr.next();
				key = String.valueOf(new StringBuffer(obj.getEqtSiteID()).append("|").append(obj.getEqtCtrlType()));
			}
		}

		vtr_plan = getGreenWindowRequests();
		if (vtr_plan != null) {
			GreenWindowRequest obj;
			for (vtr_plan_itr = vtr_plan.iterator(); vtr_plan_itr.hasNext(); eqttable.put(key, obj)) {
				obj = (GreenWindowRequest) vtr_plan_itr.next();
				key = String.valueOf(new StringBuffer(obj.getEqtSiteID()).append("|").append(obj.getEqtCtrlType()));
			}
		}

		vtr_plan = getDiversionPlans();
		if (vtr_plan != null) {
			DiversionPlan obj;
			for (vtr_plan_itr = vtr_plan.iterator(); vtr_plan_itr.hasNext(); eqttable.put(key, obj)) {
				obj = (DiversionPlan) vtr_plan_itr.next();
				key = String.valueOf(new StringBuffer(obj.getEqtSiteID()).append("|").append(obj.getEqtCtrlType()));
			}
		}

		vtr_plan = getKPESignList();
		if (vtr_plan != null) {
			vtr_plan_itr = vtr_plan.iterator();

			KPESign obj;
			for (int i = 0; vtr_plan_itr.hasNext(); eqttable.put(key, obj)) {
				i++;
				obj = (KPESign) vtr_plan_itr.next();
				key = String.valueOf(new StringBuffer(obj.getEqtSiteID()).append(i).append("|")
						.append(obj.getEqtCtrlType()));
			}
		}

		vtr_plan = getFmsSignList();
		if (vtr_plan != null) {
			FMSSign obj;
			for (vtr_plan_itr = vtr_plan.iterator(); vtr_plan_itr.hasNext(); eqttable.put(key, obj)) {
				obj = (FMSSign) vtr_plan_itr.next();
				key = String.valueOf(new StringBuffer(obj.getEqtSiteID()).append("|").append(obj.getEqtCtrlType()));
			}
		}

		vtr_plan = getFisSignList();
		if (vtr_plan != null) {
			FISSign obj;
			for (vtr_plan_itr = vtr_plan.iterator(); vtr_plan_itr.hasNext(); eqttable.put(key, obj)) {
				obj = (FISSign) vtr_plan_itr.next();
				key = String.valueOf(new StringBuffer(obj.getEqtSiteID()).append("|").append(obj.getEqtCtrlType()));
			}
		}

		// ST 08/07/2010 : added for EA
		vtr_plan = getAVMSSigns();
		if (vtr_plan != null) {
			AVMSSign obj;
			for (vtr_plan_itr = vtr_plan.iterator(); vtr_plan_itr.hasNext(); eqttable.put(key, obj)) {
				obj = (AVMSSign) vtr_plan_itr.next();
				key = String.valueOf(new StringBuffer(obj.getEqtSiteID()).append("|").append(obj.getEqtCtrlType()));
			}
		}

		// YL 20111207 : added for EAC affects WVT
		 vtr_plan = getFMSSigns();
		 if (vtr_plan != null) {
			 FMSSign obj;
			 for (vtr_plan_itr = vtr_plan.iterator(); vtr_plan_itr.hasNext(); ) {
				 // added by Tian He, Because there is another vector, fmsSignList, is using, 
				 // Check the existency before we added them into the resulting vector to prevent duplication error.
				 obj = (FMSSign) vtr_plan_itr.next();
				 key = String.valueOf(new StringBuffer(obj.getEqtSiteID()).append("|").append(obj.getEqtCtrlType()));
				 boolean isNew = !eqttable.containsKey(key);
				 if(isNew) {
					 eqttable.put(key, obj);
				 }
			 }
		 }

		vtr_plan = null;
		vtr_plan_itr = null;

		return eqttable;
	}

	public Vector getVtrRevertedEqtID() {
		final Vector vtr_revertEqtID = new Vector();
		Vector vtr_plan = new Vector();
		Iterator vtr_plan_itr = null;

		// Full Graphic
		vtr_plan = getTIDSigns();
		if (vtr_plan != null) {
			vtr_plan_itr = vtr_plan.iterator();
			while (vtr_plan_itr.hasNext()) {
				final IVMSSign vmsSign = (IVMSSign) vtr_plan_itr.next();
				if (!vmsSign.isRevertStatus()) {
					continue;
				}
				vtr_revertEqtID.addElement(vmsSign.getEqtSiteID());
			}
		}

		// Full Graphic
		vtr_plan = getTEDSigns();
		if (vtr_plan != null) {
			vtr_plan_itr = vtr_plan.iterator();
			while (vtr_plan_itr.hasNext()) {
				final IVMSSign vmsSign = (IVMSSign) vtr_plan_itr.next();
				if (!vmsSign.isRevertStatus()) {
					continue;
				}
				vtr_revertEqtID.addElement(vmsSign.getEqtSiteID());
			}
		}

		if (!TEMPpty.disabledExistingVMS) {
			vtr_plan = getTMDSigns();
			if (vtr_plan != null) {
				vtr_plan_itr = vtr_plan.iterator();
				while (vtr_plan_itr.hasNext()) {
					final TMDSign obj = (TMDSign) vtr_plan_itr.next();
					if (obj.isRevert != true) {
						continue;
					}
					vtr_revertEqtID.addElement(obj.getEqtSiteID());
				}
			}
		}

		// Full Graphic
		vtr_plan = getTTDSigns();
		if (vtr_plan != null) {
			vtr_plan_itr = vtr_plan.iterator();
			while (vtr_plan_itr.hasNext()) {
				final IVMSSign vmsSign = (IVMSSign) vtr_plan_itr.next();
				if (!vmsSign.isRevertStatus()) {
					continue;
				}
				vtr_revertEqtID.addElement(vmsSign.getEqtSiteID());
			}
		}

		// Full Graphic
		vtr_plan = getTSDSigns();
		if (vtr_plan != null) {
			vtr_plan_itr = vtr_plan.iterator();
			while (vtr_plan_itr.hasNext()) {
				final IVMSSign vmsSign = (IVMSSign) vtr_plan_itr.next();
				if (!vmsSign.isRevertStatus()) {
					continue;
				}
				vtr_revertEqtID.addElement(vmsSign.getEqtSiteID());
			}
		}

		vtr_plan = getLUSSigns();
		if (vtr_plan != null) {
			vtr_plan_itr = vtr_plan.iterator();
			while (vtr_plan_itr.hasNext()) {
				final LUSSign obj = (LUSSign) vtr_plan_itr.next();
				if (obj.isRevert != true) {
					continue;
				}
				vtr_revertEqtID.addElement(obj.getEqtSiteID());
			}
		}

		vtr_plan = getSPLocks();
		if (vtr_plan != null) {
			vtr_plan_itr = vtr_plan.iterator();
			while (vtr_plan_itr.hasNext()) {
				final SPLock obj = (SPLock) vtr_plan_itr.next();
				if (obj.isRevert != true) {
					continue;
				}
				vtr_revertEqtID.addElement(obj.getEqtSiteID());
			}
		}
		vtr_plan = getCLLocks();
		if (vtr_plan != null) {
			vtr_plan_itr = vtr_plan.iterator();
			while (vtr_plan_itr.hasNext()) {
				final CLLock obj = (CLLock) vtr_plan_itr.next();
				if (obj.isRevert != true) {
					continue;
				}
				vtr_revertEqtID.addElement(obj.getEqtSiteID());
			}
		}

		vtr_plan = getLPLocks();
		if (vtr_plan != null) {
			vtr_plan_itr = vtr_plan.iterator();
			while (vtr_plan_itr.hasNext()) {
				final LPLock obj = (LPLock) vtr_plan_itr.next();
				if (obj.isRevert != true) {
					continue;
				}
				vtr_revertEqtID.addElement(obj.getEqtSiteID());
			}
		}

		vtr_plan = getOPLocks();
		if (vtr_plan != null) {
			vtr_plan_itr = vtr_plan.iterator();
			while (vtr_plan_itr.hasNext()) {
				final OPLock obj = (OPLock) vtr_plan_itr.next();
				if (obj.isRevert != true) {
					continue;
				}
				vtr_revertEqtID.addElement(obj.getEqtSiteID());
			}
		}

		vtr_plan = getActiveSPLocks();
		if (vtr_plan != null) {
			vtr_plan_itr = vtr_plan.iterator();
			while (vtr_plan_itr.hasNext()) {
				final ActiveSPLock obj = (ActiveSPLock) vtr_plan_itr.next();
				if (obj.isRevert != true) {
					continue;
				}
				vtr_revertEqtID.addElement(obj.getEqtSiteID());
			}
		}

		vtr_plan = getGActionLists();
		if (vtr_plan != null) {
			vtr_plan_itr = vtr_plan.iterator();
			while (vtr_plan_itr.hasNext()) {
				final GActionList obj = (GActionList) vtr_plan_itr.next();
				if (obj.isRevert != true) {
					continue;
				}
				vtr_revertEqtID.addElement(obj.getEqtSiteID());
			}
		}

		vtr_plan = getGreenWindowRequests();
		if (vtr_plan != null) {
			vtr_plan_itr = vtr_plan.iterator();
			while (vtr_plan_itr.hasNext()) {
				final GreenWindowRequest obj = (GreenWindowRequest) vtr_plan_itr.next();
				if (obj.isRevert != true) {
					continue;
				}
				vtr_revertEqtID.addElement(obj.getEqtSiteID());
			}
		}

		vtr_plan = getDiversionPlans();
		if (vtr_plan != null) {
			vtr_plan_itr = vtr_plan.iterator();
			while (vtr_plan_itr.hasNext()) {
				final DiversionPlan obj = (DiversionPlan) vtr_plan_itr.next();
				if (obj.isRevert != true) {
					continue;
				}
				vtr_revertEqtID.addElement(obj.getEqtSiteID());
			}
		}

		// ST 08/07/2010: added for EA
		vtr_plan = getAVMSSigns();
		if (vtr_plan != null) {
			vtr_plan_itr = vtr_plan.iterator();
			while (vtr_plan_itr.hasNext()) {
				final AVMSSign obj = (AVMSSign) vtr_plan_itr.next();
				if (obj.isRevert != true) {
					continue;
				}
				vtr_revertEqtID.addElement(obj.getEqtSiteID());
			}
		}

		return vtr_revertEqtID;
	}

	public static String getDuplicateCmdStatus() {
		final String odString = String.valueOf(CHAR_O) + String.valueOf(CHAR_D);
		return odString;
	}

	public void computeCIAndUpdateToDB(final DBConnect dbconnHist, final DBConnect dbconnLive) throws Exception {
		float confIdx = 0.0F;
		int totalNum = 0;
		int no_OA = 0;
		int no_OR = 0;
		int no_MA = 0;
		int no_NA = 0;
		final DecimalFormat decf_ = new DecimalFormat("##.##");
		int numDef = 0;

		no_OA = this.eqtOATbl.size() + this.eqtODTbl.size();
		no_OR = this.eqtORTbl.size();
		no_MA = this.eqtMATbl.size();
		no_NA = this.eqtNATbl.size();

		numDef = excludeDefaultMessages(dbconnHist, dbconnLive, this.eqtORTbl);
		no_OR -= numDef;
		no_OA += numDef;

		numDef = excludeDefaultMessages(dbconnHist, dbconnLive, this.eqtMATbl);
		no_MA -= numDef;
		no_OA += numDef;

		totalNum = no_OA + no_OR + no_MA + no_NA;
		LOG.debug(new StringBuffer("no_OA=").append(no_OA).append(" no_MA=").append(no_MA).append(" no_OR=")
				.append(no_OR).append(" totalNum=").append(totalNum));

		if (((no_OA == 0) && (no_MA == 0) && (no_OR == 0)) || (totalNum <= 0)) {
			confIdx = 0.0F;
			LOG.debug("CI=0 - None of the proposed cmd being accepted/rejected. ");
		} else if ((no_OA == 0) && (no_MA == 0)) {
			confIdx = -no_OR / totalNum;
			LOG.debug(new StringBuffer("CI=").append(confIdx).append(" - All proposed cmd being rejected"));
		} else {
			confIdx = TEMPpty.ipOaW * no_OA / totalNum + TEMPpty.ipMaW * (1 - (no_MA / totalNum)) + TEMPpty.ipOrW
					* (1 - (no_OR / totalNum));
		}

		try {
			final String sqlString = "UPDATE DBO.HIST_TEM_PLAN SET CONFIDENCE_INDEX=? WHERE IR_ID=? AND IP_ID=?";
			PreparedStatement pstmt = null;

			pstmt = dbconnHist.prepareStatement(sqlString);
			pstmt.setFloat(1, new Float(decf_.format(confIdx)).floatValue());
			pstmt.setInt(2, getIRID());
			pstmt.setInt(3, getIPID());
			pstmt.executeUpdate();
			pstmt.close();
			LOG.debug(new StringBuffer("Computed CI: IRID=").append(getIRID()).append(", IPID=").append(getIPID())
					.append(", CI =").append(new Float(decf_.format(confIdx)).floatValue()).append(". Updated to ")
					.append("DBO.HIST_TEM_PLAN"));
		} catch (final Exception e) {
			throw new Exception("computeCIAndUpdateToDB(): " + e.getMessage());
		}
	}

	private int excludeDefaultMessages(final DBConnect dbconnectHist, final DBConnect dbconnectLive,
			final Hashtable tblEqt) {
		String sqlQuery = "";
		String ipCmdListNoDelay = null;
		OracleResultSet resultSet = null;
		int numDef = 0;

		final Enumeration enumn = tblEqt.elements();
		while (enumn.hasMoreElements()) {
			final Action act = (Action) enumn.nextElement();
			final String eqtID = act.getEqtSiteID();
			final String eqtType = act.getEqtCtrlType();

			if (!(act.getSysID().equals("EMAS"))) {
				continue;
			}
			try {
				sqlQuery = "SELECT CMD_LIST FROM table(SELECT TEM_PLAN FROM DBO.HIST_TEM_PLAN WHERE IR_ID=" + this.irId;
				sqlQuery = sqlQuery.concat(String
						.valueOf(new StringBuffer(" AND IP_ID=").append(this.ipId).append(")")));
				sqlQuery = sqlQuery.concat(String.valueOf(new StringBuffer(" WHERE EQT_SITE_ID='").append(eqtID)
						.append("'")));
				resultSet = dbconnectHist.executeQuery(sqlQuery);
				while (resultSet.next()) {
					ipCmdListNoDelay = resultSet.getCHAR("CMD_LIST").stringValue();
				}

				if (resultSet != null) {
					resultSet.close();
				}

				if (ipCmdListNoDelay != null) {
					final String defMsg = EquipmentStatus.getEMASDefaultEqtStatusFromDB(dbconnectLive, eqtID, eqtType);

					if (defMsg.equals(ipCmdListNoDelay)) {
						++numDef;
						LOG.debug("excludeDefaultMessages(): Found eqt=" + eqtID + " Proposed=" + ipCmdListNoDelay
								+ " same as Default=" + defMsg + ". numDef=" + numDef);
					} else {
						LOG.debug("excludeDefaultMessages(): Found eqt=" + eqtID + " Proposed=" + ipCmdListNoDelay
								+ " diff from Default=" + defMsg + ". numDef=" + numDef);
					}
				}
			} catch (final Exception e) {
				LOG.error("Exception in excludeDefaultMessages(): " + e.getMessage(), e);
			}
			ipCmdListNoDelay = null;
		}

		return numDef;
	}

	public String toString() {
		final StringBuffer myStringBuffer = new StringBuffer();
		String cmdList = "";
		String eqtSiteID = "";
		String cmdStatus = "";
		String eqptType = "";

		int cpt = 0;

		// TIP
		Vector myVector = getTIDSigns();
		for (cpt = 0; cpt < myVector.size(); cpt++) {
			final IVMSSign vmsSign = (IVMSSign) myVector.get(cpt);
			if (vmsSign instanceof TIPSign) {
				eqptType = "tip";
				final TIPSign tipSign = (TIPSign) vmsSign;
				cmdList = tipSign.getCommandList();
				eqtSiteID = tipSign.getEqtSiteID();
				cmdStatus = tipSign.getCmdStatus();

				if (cpt > 0) {
					myStringBuffer.append("\n");
				}
				myStringBuffer.append(eqptType + ".").append(cpt).append("=");
				myStringBuffer.append(eqtSiteID).append(":");
				myStringBuffer.append(cmdList);
				myStringBuffer.append(". Status = ");
				myStringBuffer.append(cmdStatus);
			}
		}

		// TID
		myVector = getTIDSigns();
		for (cpt = 0; cpt < myVector.size(); cpt++) {
			final IVMSSign vmsSign = (IVMSSign) myVector.get(cpt);
			if (vmsSign instanceof TIDSign) {
				eqptType = "tid";
				final TIDSign tidSign = (TIDSign) vmsSign;
				cmdList = tidSign.getCommandList();
				eqtSiteID = tidSign.getEqtSiteID();
				cmdStatus = tidSign.getCmdStatus();

				myStringBuffer.append("\n" + eqptType + ".").append(cpt).append("=");
				myStringBuffer.append(eqtSiteID).append(":");
				myStringBuffer.append(cmdList);
				myStringBuffer.append(". Status = ");
				myStringBuffer.append(cmdStatus);
			}
		}

		// TEP
		myVector = getTEDSigns();
		for (cpt = 0; cpt < myVector.size(); cpt++) {
			final IVMSSign vmsSign = (IVMSSign) myVector.get(cpt);
			if (vmsSign instanceof TEPSign) {
				eqptType = "tep";
				final TEPSign tepSign = (TEPSign) vmsSign;
				cmdList = tepSign.getCommandList();
				eqtSiteID = tepSign.getEqtSiteID();

				myStringBuffer.append("\n" + eqptType + ".").append(cpt).append("=");
				myStringBuffer.append(eqtSiteID).append(":");
				myStringBuffer.append(cmdList);
			}
		}

		// TED
		myVector = getTEDSigns();
		for (cpt = 0; cpt < myVector.size(); cpt++) {
			final IVMSSign vmsSign = (IVMSSign) myVector.get(cpt);
			if (vmsSign instanceof TEDSign) {
				eqptType = "ted";
				final TEDSign tedSign = (TEDSign) vmsSign;
				cmdList = tedSign.getCommandList();
				eqtSiteID = tedSign.getEqtSiteID();

				myStringBuffer.append("\n" + eqptType + ".").append(cpt).append("=");
				myStringBuffer.append(eqtSiteID).append(":");
				myStringBuffer.append(cmdList);
			}
		}

		// TTP
		myVector = getTTDSigns();
		for (cpt = 0; cpt < myVector.size(); cpt++) {
			final IVMSSign vmsSign = (IVMSSign) myVector.get(cpt);
			if (vmsSign instanceof TTPSign) {
				eqptType = "ttp";
				final TTPSign ttpSign = (TTPSign) vmsSign;
				cmdList = ttpSign.getCommandList();
				eqtSiteID = ttpSign.getEqtSiteID();

				myStringBuffer.append("\n" + eqptType + ".").append(cpt).append("=");
				myStringBuffer.append(eqtSiteID).append(":");
				myStringBuffer.append(cmdList);
			}
		}

		// TTD
		myVector = getTTDSigns();
		for (cpt = 0; cpt < myVector.size(); cpt++) {
			final IVMSSign vmsSign = (IVMSSign) myVector.get(cpt);
			if (vmsSign instanceof TTDSign) {
				eqptType = "ttd";
				final TTDSign ttdSign = (TTDSign) vmsSign;
				cmdList = ttdSign.getCommandList();
				eqtSiteID = ttdSign.getEqtSiteID();

				myStringBuffer.append("\n" + eqptType + ".").append(cpt).append("=");
				myStringBuffer.append(eqtSiteID).append(":");
				myStringBuffer.append(cmdList);
			}
		}

		// TMD
		myVector = getTMDSigns();
		TMDSign tmd = null;
		for (cpt = 0; cpt < myVector.size(); cpt++) {
			tmd = (TMDSign) myVector.get(cpt);
			cmdList = tmd.getCommandList();
			myStringBuffer.append("\ntmd.").append(cpt).append("=");
			myStringBuffer.append(tmd.getEqtSiteID()).append(":");
			myStringBuffer.append(cmdList);
		}

		// TSP
		myVector = getTSDSigns();
		for (cpt = 0; cpt < myVector.size(); cpt++) {
			final IVMSSign vmsSign = (IVMSSign) myVector.get(cpt);
			if (vmsSign instanceof TSPSign) {
				eqptType = "tsp";
				final TSPSign tspSign = (TSPSign) vmsSign;
				cmdList = tspSign.getCommandList();
				eqtSiteID = tspSign.getEqtSiteID();

				myStringBuffer.append("\n" + eqptType + ".").append(cpt).append("=");
				myStringBuffer.append(eqtSiteID).append(":");
				myStringBuffer.append(cmdList);
			}
		}

		// TSD
		myVector = getTSDSigns();
		for (cpt = 0; cpt < myVector.size(); cpt++) {
			final IVMSSign vmsSign = (IVMSSign) myVector.get(cpt);
			if (vmsSign instanceof TSDSign) {
				eqptType = "tsd";
				final TSDSign tsdSign = (TSDSign) vmsSign;
				cmdList = tsdSign.getCommandList();
				eqtSiteID = tsdSign.getEqtSiteID();

				myStringBuffer.append("\n" + eqptType + ".").append(cpt).append("=");
				myStringBuffer.append(eqtSiteID).append(":");
				myStringBuffer.append(cmdList);
			}
		}

		// LP Locks
		myVector = getLPLocks();
		LPLock myLPLock = null;

		for (cpt = 0; cpt < myVector.size(); cpt++) {
			myLPLock = (LPLock) myVector.get(cpt);
			cmdList = myLPLock.getCommandList();
			myStringBuffer.append("\nLPLock.").append(cpt).append("=");
			myStringBuffer.append(myLPLock.getEqtSiteID()).append(":");
			myStringBuffer.append(cmdList);
		}

		// SP Locks
		myVector = getSPLocks();
		SPLock mySPLock = null;

		for (cpt = 0; cpt < myVector.size(); cpt++) {
			mySPLock = (SPLock) myVector.get(cpt);
			cmdList = mySPLock.getCommandList();
			myStringBuffer.append("\nSPLock.").append(cpt).append("=");
			myStringBuffer.append(mySPLock.getEqtSiteID()).append(":");
			myStringBuffer.append(cmdList);
		}

		// CL Locks
		myVector = getCLLocks();
		CLLock myCLLock = null;

		for (cpt = 0; cpt < myVector.size(); cpt++) {
			myCLLock = (CLLock) myVector.get(cpt);
			cmdList = myCLLock.getCommandList();
			myStringBuffer.append("\nCLLock.").append(cpt).append("=");
			myStringBuffer.append(myCLLock.getEqtSiteID());
			myStringBuffer.append(cmdList);
		}

		// ActiveSP Locks
		myVector = getActiveSPLocks();
		ActiveSPLock activeSPLock = null;

		for (cpt = 0; cpt < myVector.size(); cpt++) {
			activeSPLock = (ActiveSPLock) myVector.get(cpt);
			cmdList = activeSPLock.getCommandList();
			myStringBuffer.append("\nActiveSPLock.").append(cpt).append("=");
			myStringBuffer.append(activeSPLock.getEqtSiteID());
			myStringBuffer.append(":");
			myStringBuffer.append(cmdList);
		}

		// LUS Signs
		myVector = getLUSSigns();
		LUSSign myLUS = null;

		for (cpt = 0; cpt < myVector.size(); cpt++) {
			myLUS = (LUSSign) myVector.get(cpt);
			cmdList = myLUS.getCommandList();
			myStringBuffer.append("\nLUS.").append(cpt).append("=");
			myStringBuffer.append(myLUS.getEqtSiteID()).append(":");
			myStringBuffer.append(cmdList);
		}

		// Fax cmd
		myVector = getFaxCmd();
		FaxCmd myFaxCmd = null;

		for (cpt = 0; cpt < myVector.size(); cpt++) {

			myFaxCmd = (FaxCmd) myVector.get(cpt);
			cmdList = myFaxCmd.getCommandList();
			myStringBuffer.append("\nfaxcmd.").append(cpt).append("=");
			myStringBuffer.append(myFaxCmd.getEqtSiteID());
			myStringBuffer.append(cmdList);
		}

		// Page cmd
		myVector = getPageCmd();
		PageCmd myPageCmd = null;

		for (cpt = 0; cpt < myVector.size(); cpt++) {

			myPageCmd = (PageCmd) myVector.get(cpt);
			cmdList = myPageCmd.getCommandList();
			myStringBuffer.append("\npagecmd.").append(cpt).append("=");
			myStringBuffer.append(myPageCmd.getEqtSiteID());
			myStringBuffer.append(cmdList);
		}

		// Phone cmd
		myVector = getPhoneCmd();
		PhoneCmd myPhoneCmd = null;

		for (cpt = 0; cpt < myVector.size(); cpt++) {
			myPhoneCmd = (PhoneCmd) myVector.get(cpt);
			cmdList = myPhoneCmd.getCommandList();
			myStringBuffer.append("\nphonecmd.").append(cpt).append("=");
			myStringBuffer.append(myPhoneCmd.getEqtSiteID());
			myStringBuffer.append(cmdList);
		}

		// KPE
		myVector = getKPESignList();
		KPESign myKPE = null;

		for (cpt = 0; cpt < myVector.size(); cpt++) {
			myKPE = (KPESign) myVector.get(cpt);
			cmdList = myKPE.getCommandList();
			myStringBuffer.append("\nkpe.").append(cpt).append("=");
			myStringBuffer.append(myKPE.getEqtSiteID());
			myStringBuffer.append(cmdList);

			myStringBuffer.append(". Status = ");
			myStringBuffer.append(myKPE.getCmdStatus());
		}

		// fms
		myVector = getFmsSignList();
		FMSSign myFms = null;

		for (cpt = 0; cpt < myVector.size(); cpt++) {
			myFms = (FMSSign) myVector.get(cpt);
			cmdList = myFms.getCommandList();
			myStringBuffer.append("\nSTSign.").append(cpt).append("=");
			myStringBuffer.append(myFms.getEqtSiteID());
			myStringBuffer.append(cmdList);
		}

		// fis
		myVector = getFisSignList();
		FISSign myFis = null;

		for (cpt = 0; cpt < myVector.size(); cpt++) {
			myFis = (FISSign) myVector.get(cpt);
			cmdList = myFis.getCommandList();
			myStringBuffer.append("\nSTSign.").append(cpt).append("=");
			myStringBuffer.append(myFis.getEqtSiteID());
			myStringBuffer.append(cmdList);
		}

		// ST 08/07/2010: added for EA
		// AVMS
		myVector = getAVMSSigns();
		AVMSSign avmsSg = null;

		for (cpt = 0; cpt < myVector.size(); cpt++) {
			avmsSg = (AVMSSign) myVector.get(cpt);
			cmdList = avmsSg.getCommandList();
			myStringBuffer.append("\nAVMS.").append(cpt).append("=");
			myStringBuffer.append(avmsSg.getEqtSiteID()).append(":");
			myStringBuffer.append(cmdList);
		}

		// YL 20111207: added for EAC affects WVT
		// FMS
		myVector = getFMSSigns();
		FMSSign fmsSg = null;

		for (cpt = 0; cpt < myVector.size(); cpt++) {
			fmsSg = (FMSSign) myVector.get(cpt);
			cmdList = fmsSg.getCommandList();
			myStringBuffer.append("\nST.").append(cpt).append("=");
			myStringBuffer.append(fmsSg.getEqtSiteID()).append(":");
			myStringBuffer.append(cmdList);
		}

		return myStringBuffer.toString();

	}

	public void addFISSign(FISSign obj) {
		fisSignList.add(obj);
	}

	public Vector getFmsSignList() {
		return fmsSignList;
	}

	public Vector getFisSignList() {
		return fisSignList;
	}

	public void setFmsSignList(Vector fmsSignList) {
		this.fmsSignList = fmsSignList;
	}

	public void setFisSignList(Vector fisSignList) {
		this.fisSignList = fisSignList;
	}

	public void setKPESignList(Vector kPESignList) {
		kpeSignList = kPESignList;
	}

	public Vector getKPESignList() {
		return kpeSignList;
	}

	public Hashtable getEqtOATbl() {
		return eqtOATbl;
	}

	public Hashtable getEqtORTbl() {
		return eqtORTbl;
	}

	public Hashtable getEqtODTbl() {
		return eqtODTbl;
	}

	public Hashtable getEqtNATbl() {
		return eqtNATbl;
	}

	public Hashtable getEqtMATbl() {
		return eqtMATbl;
	}
}