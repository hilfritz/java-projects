package itransport.tem.businessobject;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

import itransport.tem.common.Action;
import itransport.tem.exception.DAORuntimeException;
import itransport.tem.exception.ObjectNotFoundException;
import itransport.tem.ime.TEMException;
import itransport.tem.ruleengine.TEMPlanDetail;

public class HistActivatedIPCmd extends TEMPlanDetail {

	private Collection tidList = new ArrayList();
	private Collection ttdList = new ArrayList();
	private Collection tedList = new ArrayList();
	private Collection tmdList = new ArrayList();
	private Collection tsdList = new ArrayList();
	private Collection lusList = new ArrayList();
	private Collection spLocksList = new ArrayList();
	private Collection clLocksList = new ArrayList();
	private Collection lpLocksList = new ArrayList();
	private Collection faxCmdeList = new ArrayList();
	private Collection pageCmdeList = new ArrayList();
	private Collection phoneCmdeList = new ArrayList();
	private Collection kpeList = new ArrayList();
	private Collection fisList = new ArrayList();
	private Collection fmsList = new ArrayList();

	public HistActivatedIPCmd() throws TEMException {
		super();
		// TODO Auto-generated constructor stub
	}

	public Collection getTIDList() {
		return this.tidList;
	}

	public void setTIDList(final Collection tIDList) {
		this.tidList = tIDList;
	}

	public Collection getTTDList() {
		return this.ttdList;
	}

	public void setTTDList(final Collection tTDList) {
		this.ttdList = tTDList;
	}

	public Collection getTEDList() {
		return this.tedList;
	}

	public void setTEDList(final Collection tEDList) {
		this.tedList = tEDList;
	}

	public Collection getTMDList() {
		return this.tmdList;
	}

	public void setTMDList(final Collection tMDList) {
		this.tmdList = tMDList;
	}

	public Collection getTSDList() {
		return this.tsdList;
	}

	public void setTSDList(final Collection tSDList) {
		this.tsdList = tSDList;
	}

	public Collection getLUSList() {
		return this.lusList;
	}

	public void setLUSList(final Collection lUSList) {
		this.lusList = lUSList;
	}

	public Collection getSPLocksList() {
		return this.spLocksList;
	}

	public void setSPLocksList(final Collection sPLocksList) {
		this.spLocksList = sPLocksList;
	}

	public Collection getCLLocksList() {
		return this.clLocksList;
	}

	public void setCLLocksList(final Collection cLLocksList) {
		this.clLocksList = cLLocksList;
	}

	public Collection getLPLocksList() {
		return this.lpLocksList;
	}

	public void setLPLocksList(final Collection lPLocksList) {
		this.lpLocksList = lPLocksList;
	}

	public Collection getFaxCmdList() {
		return this.faxCmdeList;
	}

	public Collection getPageCmdList() {
		return this.pageCmdeList;
	}

	public Collection getPhoneCmdList() {
		return this.phoneCmdeList;
	}

	public void setFaxCmdList(final Collection faxCmdList) {
		this.faxCmdeList = faxCmdList;
	}

	public void setPageCmdList(final Collection pageCmdList) {
		this.pageCmdeList = pageCmdList;
	}

	public void setPhoneCmdList(final Collection phoneCmdList) {
		this.phoneCmdeList = phoneCmdList;
	}

	public String toString() {

		final StringBuffer myStringBuffer = new StringBuffer();
		String cmdList = "";

		int i = 0;
		// TID
		Iterator iter = this.tidList.iterator();
		HistTIDSign tid = null;
		while (iter.hasNext()) {
			tid = (HistTIDSign) iter.next();
			cmdList = tid.getRawCmdList();
			if (cmdList == null) {
				cmdList = tid.getCommandList();
			}
			myStringBuffer.append("\ntid.").append(i).append("=");
			myStringBuffer.append(tid.getEqtSiteID()).append(":");
			myStringBuffer.append(cmdList);
			++i;
		}

		// TTD
		iter = this.ttdList.iterator();
		HistTTDSign ttd = null;

		i = 0;
		while (iter.hasNext()) {
			ttd = (HistTTDSign) iter.next();
			cmdList = ttd.getRawCmdList();
			if (cmdList == null) {
				cmdList = ttd.getCommandList();
			}
			myStringBuffer.append("\nttd.").append(i).append("=");
			myStringBuffer.append(ttd.getEqtSiteID()).append(":");
			myStringBuffer.append(cmdList);
			++i;
		}

		// TED
		iter = this.tedList.iterator();
		HistTEDSign ted = null;
		i = 0;
		while (iter.hasNext()) {
			ted = (HistTEDSign) iter.next();
			cmdList = ted.getRawCmdList();
			if (cmdList == null) {
				cmdList = ted.getCommandList();
			}
			myStringBuffer.append("\nted.").append(i).append("=");
			myStringBuffer.append(ted.getEqtSiteID()).append(":");
			myStringBuffer.append(cmdList);
			++i;
		}

		// TMD
		iter = this.tmdList.iterator();
		HistTMDSign tmd = null;
		i = 0;
		while (iter.hasNext()) {
			tmd = (HistTMDSign) iter.next();
			cmdList = tmd.getRawCmdList();
			if (cmdList == null) {
				cmdList = tmd.getCommandList();
			}
			myStringBuffer.append("\ntmd.").append(i).append("=");
			myStringBuffer.append(tmd.getEqtSiteID()).append(":");
			myStringBuffer.append(cmdList);
			++i;
		}

		// TSD
		iter = this.tsdList.iterator();
		HistTSDSign tsd = null;
		i = 0;
		while (iter.hasNext()) {
			tsd = (HistTSDSign) iter.next();
			cmdList = tsd.getRawCmdList();
			if (cmdList == null) {
				cmdList = tsd.getCommandList();
			}
			myStringBuffer.append("\ntsd.").append(i).append("=");
			myStringBuffer.append(tsd.getEqtSiteID()).append(":");
			myStringBuffer.append(cmdList);
			++i;
		}

		// LP Locks
		iter = this.lpLocksList.iterator();
		HistLPLock lpLock = null;
		i = 0;
		while (iter.hasNext()) {
			lpLock = (HistLPLock) iter.next();
			cmdList = lpLock.getRawCmdList();
			if (cmdList == null) {
				cmdList = lpLock.getCommandList();
			}
			myStringBuffer.append("\nLPLock.").append(i).append("=");
			myStringBuffer.append(lpLock.getEqtSiteID()).append(":");
			myStringBuffer.append(cmdList);
			++i;
		}

		// SP Locks
		iter = this.spLocksList.iterator();
		HistSPLock spLock = null;
		i = 0;
		while (iter.hasNext()) {
			spLock = (HistSPLock) iter.next();
			cmdList = spLock.getRawCmdList();
			if (cmdList == null) {
				cmdList = spLock.getCommandList();
			}
			myStringBuffer.append("\nSPLock.").append(i).append("=");
			myStringBuffer.append(spLock.getEqtSiteID()).append(":");
			myStringBuffer.append(cmdList);
			++i;
		}

		// CL Locks
		iter = this.clLocksList.iterator();
		HistCLLock myCLLock = null;
		i = 0;
		while (iter.hasNext()) {
			myCLLock = (HistCLLock) iter.next();
			cmdList = myCLLock.getRawCmdList();
			if (cmdList == null) {
				cmdList = myCLLock.getCommandList();
			}
			myStringBuffer.append("\nCLLock.").append(i).append("=");
			myStringBuffer.append(myCLLock.getEqtSiteID()).append(":");
			myStringBuffer.append(cmdList);
			++i;
		}

		// LUS Signs
		iter = this.lusList.iterator();
		HistLUSSign myLUS = null;
		i = 0;
		while (iter.hasNext()) {
			myLUS = (HistLUSSign) iter.next();
			cmdList = myLUS.getRawCmdList();
			if (cmdList == null) {
				cmdList = myLUS.getCommandList();
			}
			myStringBuffer.append("\nLUS.").append(i).append("=");
			myStringBuffer.append(myLUS.getEqtSiteID()).append(":");
			myStringBuffer.append(cmdList);
			++i;
		}

		// Fax cmd
		iter = this.faxCmdeList.iterator();
		HistFaxCmd myFaxCmd = null;
		i = 0;
		while (iter.hasNext()) {

			myFaxCmd = (HistFaxCmd) iter.next();
			cmdList = myFaxCmd.getRawCmdList();
			if (cmdList == null) {
				cmdList = myFaxCmd.getCommandList();
			}
			myStringBuffer.append("\nfaxcmd.").append(i).append("=");
			myStringBuffer.append(myFaxCmd.getEqtSiteID()).append(":");
			myStringBuffer.append(cmdList);
			++i;
		}

		// Page cmd
		iter = this.pageCmdeList.iterator();
		HistPageCmd myPageCmd = null;
		i = 0;
		while (iter.hasNext()) {

			myPageCmd = (HistPageCmd) iter.next();
			cmdList = myPageCmd.getRawCmdList();
			if (cmdList == null) {
				cmdList = myPageCmd.getCommandList();
			}
			myStringBuffer.append("\npagecmd.").append(i).append("=");
			myStringBuffer.append(myPageCmd.getEqtSiteID()).append(":");
			myStringBuffer.append(cmdList);
			++i;
		}

		// Phone cmd
		iter = this.pageCmdeList.iterator();
		HistPhoneCmd myPhoneCmd = null;
		i = 0;
		while (iter.hasNext()) {
			myPhoneCmd = (HistPhoneCmd) iter.next();
			cmdList = myPhoneCmd.getRawCmdList();
			if (cmdList == null) {
				cmdList = myPhoneCmd.getCommandList();
			}
			myStringBuffer.append("\nphonecmd.").append(i).append("=");
			myStringBuffer.append(myPhoneCmd.getEqtSiteID()).append(":");
			myStringBuffer.append(cmdList);
			++i;
		}

		// kpe
		iter = this.kpeList.iterator();
		HistKPESign kpe = null;
		i = 0;
		while (iter.hasNext()) {
			kpe = (HistKPESign) iter.next();
			cmdList = kpe.getRawCmdList();
			if (cmdList == null) {
				cmdList = kpe.getCommandList();
			}
			myStringBuffer.append("\nkpe.").append(i).append("=");
			myStringBuffer.append("").append(":");
			myStringBuffer.append(cmdList);
			++i;
		}

		// FIS (only for FCT)
		iter = this.fisList.iterator();
		HistFisSign fis = null;
		i = 0;
		while (iter.hasNext()) {
			fis = (HistFisSign) iter.next();
			cmdList = fis.getRawCmdList();
			if (cmdList == null) {
				cmdList = fis.getCommandList();
			}
			myStringBuffer.append("\nfis.").append(i).append("=");
			myStringBuffer.append("").append(":");
			myStringBuffer.append(cmdList);
			++i;
		}
		// FMS (only for FCT)
		iter = this.fmsList.iterator();
		HistFmsSign fms = null;
		i = 0;
		while (iter.hasNext()) {
			fms = (HistFmsSign) iter.next();
			cmdList = fms.getRawCmdList();
			if (cmdList == null) {
				cmdList = fms.getCommandList();
			}
			myStringBuffer.append("\nfms.").append(i).append("=");
			myStringBuffer.append("").append(":");
			myStringBuffer.append(cmdList);
			++i;
		}
		return myStringBuffer.toString();
	}

	/**
	 * This method compares the current plan (from hist_activated_ip_cmd) with a given plan generated with ILOG Rules
	 * 
	 * 
	 * @param generatedPlan
	 * @throws ObjectNotFoundException
	 * @throws DAORuntimeException
	 * @throws TEMException
	 */
	public boolean isSameTEMPlan(final TEMPlanDetail generatedPlan) throws TEMException, DAORuntimeException {

		boolean isSame = true;
		ArrayList givenEqtList = null;
		ArrayList histEqtList = null;

		// Let's compare the TIDs
		givenEqtList = new ArrayList(generatedPlan.getTIDSigns());
		histEqtList = new ArrayList(getTIDList());
		isSame = compareEquipment(givenEqtList, histEqtList);

		// If the TIDs are the same, let's compare the TEDs
		if (isSame) {
			givenEqtList = new ArrayList(generatedPlan.getTEDSigns());
			histEqtList = new ArrayList(getTEDList());

			isSame = compareEquipment(givenEqtList, histEqtList);
		}

		// If the TEDs are the same, let's compare the TTDs
		if (isSame) {
			givenEqtList = new ArrayList(generatedPlan.getTTDSigns());
			histEqtList = new ArrayList(getTTDList());

			isSame = compareEquipment(givenEqtList, histEqtList);
		}

		// If the TTDs are the same, let's compare the TSDs
		if (isSame) {
			givenEqtList = new ArrayList(generatedPlan.getTSDSigns());
			histEqtList = new ArrayList(getTSDList());

			isSame = compareEquipment(givenEqtList, histEqtList);
		}

		// If the TSDs are the same, let's compare the TMDs
		if (isSame) {
			givenEqtList = new ArrayList(generatedPlan.getTMDSigns());
			histEqtList = new ArrayList(getTMDList());

			isSame = compareEquipment(givenEqtList, histEqtList);
		}

		// If the TMDs are the same, let's compare the LUS
		if (isSame) {
			givenEqtList = new ArrayList(generatedPlan.getLUSSigns());
			histEqtList = new ArrayList(getLUSList());

			isSame = compareEquipment(givenEqtList, histEqtList);
		}

		// If the LUS are the same, let's compare the SPLocks
		if (isSame) {
			givenEqtList = new ArrayList(generatedPlan.getSPLocks());
			histEqtList = new ArrayList(getSPLocksList());

			isSame = compareEquipment(givenEqtList, histEqtList);
		}

		// If the SPLocks are the same, let's compare the LPLocks
		if (isSame) {
			givenEqtList = new ArrayList(generatedPlan.getLPLocks());
			histEqtList = new ArrayList(getLPLocksList());

			isSame = compareEquipment(givenEqtList, histEqtList);
		}

		// If the LPLocks are the same, let's compare the CLLocks
		if (isSame) {
			givenEqtList = new ArrayList(generatedPlan.getCLLocks());
			histEqtList = new ArrayList(getCLLocksList());

			isSame = compareEquipment(givenEqtList, histEqtList);
		}

		// If the CLLocks are the same, let's compare the PhoneCmd
		if (isSame) {
			givenEqtList = new ArrayList(generatedPlan.getPhoneCmd());
			histEqtList = new ArrayList(getPhoneCmdList());

			isSame = compareEquipment(givenEqtList, histEqtList);
		}

		// If the PhoneCmd are the same, let's compare the PageCmd
		if (isSame) {
			givenEqtList = new ArrayList(generatedPlan.getPageCmd());
			histEqtList = new ArrayList(getPageCmdList());

			isSame = compareEquipment(givenEqtList, histEqtList);
		}

		// If the PageCmd are the same, let's compare the FaxCmd
		if (isSame) {
			givenEqtList = new ArrayList(generatedPlan.getFaxCmd());
			histEqtList = new ArrayList(getFaxCmdList());

			isSame = compareEquipment(givenEqtList, histEqtList);
		}

		// if isSame = true, the generated plan and the historical plan are
		// identical
		return isSame;
	}

	private boolean compareEquipment(final ArrayList actualArray, final ArrayList histArray) {

		boolean isSame = true;
		Action actualEqt = null;
		Action histEqt = null;

		if (actualArray.size() == histArray.size()) {
			if (!actualArray.isEmpty()) {
				final Iterator actualIter = actualArray.iterator();

				while (actualIter.hasNext() && isSame) {
					actualEqt = (Action) actualIter.next();

					// set to false
					isSame = false;
					final Iterator histIter = histArray.iterator();
					// for a given eqt, we check if we can find it in the hist
					// eql list
					while (histIter.hasNext() && !isSame) {
						histEqt = (Action) histIter.next();
						if (actualEqt.getEqtSiteID().equalsIgnoreCase(histEqt.getEqtSiteID())
								&& actualEqt.getRawCmdList().equalsIgnoreCase(histEqt.getRawCmdList())) {
							isSame = true;

						} else {
							isSame = false;
						}
					}
				}
			}

		} else {
			isSame = false;
		}

		return isSame;
	}

	public void setKpeList(final Collection kpeList) {
		this.kpeList = kpeList;
	}

	public Collection getKpeList() {
		return this.kpeList;
	}

	public void setFisList(Collection fisList) {
		this.fisList = fisList;
	}

	public Collection getFisList() {
		return fisList;
	}

	public void setFmsList(Collection fmsList) {
		this.fmsList = fmsList;
	}

	public Collection getFmsList() {
		return fmsList;
	}

}
