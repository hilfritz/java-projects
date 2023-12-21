package itransport.tem.ruleengine;

import java.sql.SQLException;
import java.util.Collections;
import java.util.Comparator;
import java.util.Hashtable;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import ilog.rules.dbms.IlrDbDataSource;
import itransport.tem.ruleengine.db.CurrentSitePlanStatus;
import itransport.tem.ruleengine.db.CurrentSitePlanStatusSelection;
import itransport.tem.ruleengine.db.DbSource;
import itransport.tem.ruleengine.db.SimulatingLockPlan;
import itransport.tem.ruleengine.db.SiteSplitPlan;
import itransport.tem.ruleengine.db.SiteSplitPlanSelection;
import itransport.tem.ruleengine.db.SubsystemCyclePlan;
import itransport.tem.ruleengine.db.SubsystemCyclePlanSelection;
import itransport.tem.utils.TEMPpty;

public class SitePlanGenerator {

	private static final Log LOG = LogFactory.getLog(SitePlanGenerator.class);

	boolean debug;
	public IlrDbDataSource dataSource;
	public Vector splitPlanAllList = new Vector();
	public Vector splitPlanList = new Vector();
	public Vector cyclePlanList = new Vector();
	public int splitPlanValue[][];
	private CurrentSitePlanStatus curPlanStatus;
	public char stretchPhase;
	private char phaseToBeControlled;
	private String compensationPhase;
	private int splitChange;
	private int siteId;
	private Vector activeSPVector = new Vector();
	public char stretchPhaseList[];

	public SitePlanGenerator(final int newSiteId, final char phase) {
		debug = true;
		stretchPhase = 'Z';
		phaseToBeControlled = 'Z';
		stretchPhaseList = new char[20];
		dataSource = (new DbSource()).getDbSource();
		phaseToBeControlled = phase;
		siteId = newSiteId;
		Vector curSPStatusList = new Vector();

		try {
			splitPlanAllList = SiteSplitPlan.loadObjects(dataSource, new SiteSplitPlanSelection(), true, newSiteId);
			curSPStatusList = CurrentSitePlanStatus.loadObjects(dataSource, new CurrentSitePlanStatusSelection(), true,
					newSiteId);

			if (curSPStatusList != null && !curSPStatusList.isEmpty()) {
				curPlanStatus = (CurrentSitePlanStatus) curSPStatusList.firstElement();
			}

			processSplitPlanAllList();
			splitPlanValue = new int[getTotalNumOfSplitPlans()][getTotalNumOfPhases()];
			processStretchPhase();
		} catch (Exception e) {
			LOG.error("Error while instantiating SitePlanGenerator " + e.getMessage(), e);
		} finally {
			try {
				dataSource.disconnect();

			} catch (Exception e) {
				LOG.error("Error while disconnecting from the db in SitePlanGenerator " + e.getMessage(), e);
			}
		}
		final String strPhase = (new Character(phase)).toString();
		for (int i = 0; i < splitPlanAllList.size(); i++) {
			if (((SiteSplitPlan) splitPlanAllList.elementAt(i)).getPhaseId().equals(strPhase)) {
				splitPlanList.add(splitPlanAllList.elementAt(i));
			}
		}

		sortSplitPlanList(splitPlanList);
	}

	public int getSiteID() {
		return siteId;
	}

	
	// YL
	final public void processSplitPlanAllList() throws SQLException {
//		final Vector temp = new Vector();
//		final String lastPhaseString = ((SiteSplitPlan) splitPlanAllList.lastElement()).getPhaseId();
//		final int numberOfPhases = getPhaseID(lastPhaseString) + 1;
//		for (int i = 0; i < numberOfPhases; i++) {
//			final SiteSplitPlan spltPlan0 = (SiteSplitPlan) splitPlanAllList.elementAt(i);
//			final SiteSplitPlan spltPlan01 = new SiteSplitPlan(dataSource, spltPlan0);
//			int curSPPlan = -1;
//			if (curPlanStatus != null) {
//				curSPPlan = curPlanStatus.getSplitPlanNo();
//			}
//			if (curSPPlan == 0) {
//				int activeSPValueOfPhase = -99;
//				if (i == 0) {
//					activeSPValueOfPhase = curPlanStatus.getPtA();
//				} else if (i == 1) {
//					activeSPValueOfPhase = curPlanStatus.getPtB();
//				} else if (i == 2) {
//					activeSPValueOfPhase = curPlanStatus.getPtC();
//				} else if (i == 3) {
//					activeSPValueOfPhase = curPlanStatus.getPtD();
//				} else if (i == 4) {
//					activeSPValueOfPhase = curPlanStatus.getPtE();
//				} else if (i == 5) {
//					activeSPValueOfPhase = curPlanStatus.getPtF();
//				} else if (i == 6) {
//					activeSPValueOfPhase = curPlanStatus.getPtG();
//				}
//				spltPlan01.setSplitVal(activeSPValueOfPhase);
//				temp.add(spltPlan01);
//			} else {
//				temp.add(spltPlan01);
//			}
//		}
//
//		for (int i = 0; i < splitPlanAllList.size(); i++) {
//			temp.add(splitPlanAllList.elementAt(i));
//		}
//
//		splitPlanAllList = temp;
	}

	public SitePlanGenerator(final String region, final int subsystemId) {
		debug = true;
		stretchPhase = 'Z';
		phaseToBeControlled = 'Z';
		stretchPhaseList = new char[20];
		dataSource = (new DbSource()).getDbSource();
		cyclePlanList = new Vector();
		try {
			cyclePlanList = SubsystemCyclePlan.loadObjects(dataSource, new SubsystemCyclePlanSelection(), true, region,
					subsystemId);
			if (cyclePlanList.isEmpty()) {
				LOG.debug("Not found record for region " + region + " and subsystemId " + subsystemId
						+ " in SS_CYCLE_PLAN");
			}
		} catch (Exception e) {
			LOG.error("Error while instantiating SitePlanGenerator " + e.getMessage(), e);
		} finally {
			try {
				dataSource.disconnect();

			} catch (Exception e) {
				LOG.error("Error while disconnecting the db in SitePlanGenerator " + e.getMessage(), e);
			}
		}
	}

	public int getFixedMaxSplitPlanValue() {
		return ((SiteSplitPlan) splitPlanList.lastElement()).getSplitVal();
	}

	public int getHigestSPPlanNo() {
		// YL
		// return ((SiteSplitPlan) splitPlanList.lastElement()).getSplitPlanNo();
		return 0;
	}

	public int getFixedMinSplitPlanValue() {
		
		
		// remarked by YL
		
//		int minSPValue = ((SiteSplitPlan) splitPlanList.elementAt(1)).getSplitVal();
//		for (int i = 1; i < splitPlanList.size(); i++) {
//			final int tempValue = ((SiteSplitPlan) splitPlanList.elementAt(i)).getSplitVal();
//			if (tempValue < minSPValue) {
//				minSPValue = tempValue;
//			}
//		}
//
		// return minSPValue;
		
		return 0;
		
		
	}

	public int getNextSpNo(final int curSpNo) {
		int finalNextSpNo = 0;
		Vector allCandidateSPVector = new Vector();
		// Vector candidateSPVector = new Vector();
		final Vector nextSpNoVector = getNextSpNoVector(curSpNo);
		// Vector tempVector = new Vector();
		if (nextSpNoVector.isEmpty()) {
			return 0;
		}

		if (nextSpNoVector.size() == 1) {
			return ((Integer) nextSpNoVector.firstElement()).intValue();
		}

		for (int k = 0; k < nextSpNoVector.size(); k++) {
			final int nextSpNo = ((Integer) nextSpNoVector.elementAt(k)).intValue();
			for (int i = 0; i < splitPlanAllList.size(); i++) {
				final int tempSpNo = ((SiteSplitPlan) splitPlanAllList.elementAt(i)).getSplitPlanNo();
				final String tempPhase = ((SiteSplitPlan) splitPlanAllList.elementAt(i)).getPhaseId();
				if (tempSpNo == nextSpNo && !tempPhase.equals(String.valueOf(phaseToBeControlled))) {
					allCandidateSPVector.add(splitPlanAllList.elementAt(i));
				}
			}

		}

		do {
			if (finalNextSpNo != 0) {
				break;
			}

			Vector maxSP = new Vector();
			maxSP = getSPWithMaxPhaseAndSPValue(allCandidateSPVector);
			final Vector reducedCandidateSPNo = new Vector();
			for (int i = 0; i < maxSP.size(); i++) {
				final int spNosToBeExamined = ((SiteSplitPlan) maxSP.elementAt(i)).getSplitPlanNo();
				reducedCandidateSPNo.add(new Integer(spNosToBeExamined));
			}

			if (maxSP.size() == 1) {
				finalNextSpNo = ((SiteSplitPlan) maxSP.firstElement()).getSplitPlanNo();
			} else if (maxSP.size() > 1) {
				final String phaseExamined = ((SiteSplitPlan) maxSP.firstElement()).getPhaseId();
				allCandidateSPVector = getSPVectorAftRemoved(allCandidateSPVector, reducedCandidateSPNo, phaseExamined);
			}
		} while (true);
		return finalNextSpNo;
	}

	public Vector getSPWithMaxPhaseAndSPValue(final Vector allCandidateSPVector) {
		final Vector temp = new Vector();
		sortAnySPVector(allCandidateSPVector);
		final int maxSpValue = ((SiteSplitPlan) allCandidateSPVector.lastElement()).getSplitVal();
		for (int i = 0; i < allCandidateSPVector.size(); i++) {
			final int tempSpValue = ((SiteSplitPlan) allCandidateSPVector.elementAt(i)).getSplitVal();
			if (tempSpValue == maxSpValue) {
				temp.add((SiteSplitPlan) allCandidateSPVector.elementAt(i));
			}
		}

		return temp;
	}

	public Vector getSPVectorAftRemoved(final Vector allCandidateSPVector, final Vector reducedCandidateSPNo,
			final String tempPhase) {
		final Vector output = new Vector();
		for (int i = 0; i < allCandidateSPVector.size(); i++) {
			final String phase = ((SiteSplitPlan) allCandidateSPVector.elementAt(i)).getPhaseId();
			final int spNo = ((SiteSplitPlan) allCandidateSPVector.elementAt(i)).getSplitPlanNo();
			for (int k = 0; k < reducedCandidateSPNo.size(); k++) {
				final int spNoToExamined = ((Integer) reducedCandidateSPNo.elementAt(k)).intValue();
				if (spNoToExamined == spNo && !tempPhase.equals(phase)) {
					output.add((SiteSplitPlan) allCandidateSPVector.elementAt(i));
				}
			}

		}

		if (output.isEmpty()) {
			output.add(allCandidateSPVector.lastElement());
		}

		return output;
	}

	public Vector getNextSpNoVector(final int curSpNo) {
		final Vector nextSpNoVector = new Vector();
		int curSpValue = 999;
		int nextSpNo = 999;
		int nextSpValue = 999;
		int i = 0;
		boolean startSearch = false;
		if (curSpNo == 0) {
			nextSpNo = 0;
		} else {
			do {
				final int tempSpNo = ((SiteSplitPlan) splitPlanList.elementAt(i)).getSplitPlanNo();
				if (tempSpNo == curSpNo) {
					curSpValue = ((SiteSplitPlan) splitPlanList.elementAt(i)).getSplitVal();
					startSearch = true;
				}
				if (startSearch) {
					if (i == splitPlanList.size() - 1) {
						nextSpNo = 0;
					} else {
						nextSpNo = ((SiteSplitPlan) splitPlanList.elementAt(i + 1)).getSplitPlanNo();
						nextSpValue = ((SiteSplitPlan) splitPlanList.elementAt(i + 1)).getSplitVal();
					}
				}
				i++;
			} while (nextSpValue == curSpValue && i < splitPlanList.size());

			for (int j = 0; j < splitPlanList.size(); j++) {
				final int temSpValue = ((SiteSplitPlan) splitPlanList.elementAt(j)).getSplitVal();
				if (temSpValue == nextSpValue) {
					final int temSpNo = ((SiteSplitPlan) splitPlanList.elementAt(j)).getSplitPlanNo();
					nextSpNoVector.add(new Integer(temSpNo));
				}
			}

		}
		return nextSpNoVector;
	}

	public int getNextSpValue(final int curSpNo) {
		int curSpValue = 999;
		int nextSpNo = 999;
		int nextSpValue = 999;
		int i = 0;
		boolean startSearch = false;
		if (curSpNo == 0) {
			nextSpValue = 0;
		} else {
			do {
				final int tempSpNo = ((SiteSplitPlan) splitPlanList.elementAt(i)).getSplitPlanNo();
				if (tempSpNo == curSpNo) {
					curSpValue = ((SiteSplitPlan) splitPlanList.elementAt(i)).getSplitVal();
					startSearch = true;
				}
				if (startSearch) {
					if (i == splitPlanList.size() - 1) {
						nextSpValue = 0;
						return nextSpValue;
					}
					nextSpNo = ((SiteSplitPlan) splitPlanList.elementAt(i + 1)).getSplitPlanNo();
					nextSpValue = ((SiteSplitPlan) splitPlanList.elementAt(i + 1)).getSplitVal();
				}
				i++;
			} while (nextSpValue == curSpValue);
		}

		return nextSpValue;
	}

	public int getSplitPlanValue(final int splitPlanNo) {
		int spNo = 999;
		int spValue = 999;
		int i = 0;
		do {
			if (i >= splitPlanList.size()) {
				break;
			}
			spNo = ((SiteSplitPlan) splitPlanList.elementAt(i)).getSplitPlanNo();
			if (spNo == splitPlanNo) {
				spValue = ((SiteSplitPlan) splitPlanList.elementAt(i)).getSplitVal();
				break;
			}
			i++;
		} while (true);
		return spValue;
	}

	public int getHCL() {
		int hcl = 999;
		if (cyclePlanList.size() > 0) {
			hcl = ((SubsystemCyclePlan) cyclePlanList.lastElement()).getCycleLength();
		} else {
			LOG.debug("HCL not found in getHCL()");
		}
		return hcl;
	}

	final public int getTotalNumOfPhases() {
		int totalNumOfPhases = 0;
		for (int i = 0; i < splitPlanAllList.size(); i++) {
			if (((SiteSplitPlan) splitPlanAllList.elementAt(i)).getSplitPlanNo() == 1) {
				totalNumOfPhases++;
			}
		}

		return totalNumOfPhases;
	}

	final public int getTotalNumOfSplitPlans() {
		int totalNumOfSplitPlans = 0;
		for (int i = 0; i < splitPlanAllList.size(); i++) {
			if (((SiteSplitPlan) splitPlanAllList.elementAt(i)).getPhaseId().equals("A")) {
				totalNumOfSplitPlans++;
			}
		}

		return totalNumOfSplitPlans;
	}

	final public void processStretchPhase() {
		
		// remarked by YL
		
//		// boolean stretchPhaseIsZero = false;
//		final int index[][] = new int[getTotalNumOfSplitPlans() + 1][getTotalNumOfPhases()];
//		for (int i = 0; i < splitPlanAllList.size(); i++) {
//			final int planNo = ((SiteSplitPlan) splitPlanAllList.elementAt(i)).getSplitPlanNo();
//			final int planValue = ((SiteSplitPlan) splitPlanAllList.elementAt(i)).getSplitVal();
//			final String phase = ((SiteSplitPlan) splitPlanAllList.elementAt(i)).getPhaseId();
//			final int phaseID = getPhaseID(phase);
//			splitPlanValue[planNo][phaseID] = planValue;
//			index[planNo][phaseID] = i;
//		}
//
//		for (int i = 0; i < getTotalNumOfSplitPlans(); i++) {
//			int subTotal = 999;
//			int tempValue = 0;
//			int tempIndex = 999;
//			for (int j = 0; j < getTotalNumOfPhases(); j++) {
//				tempValue = splitPlanValue[i][j] + tempValue;
//				if (splitPlanValue[i][j] == 0) {
//					tempIndex = j;
//					stretchPhase = getPhase(j);
//					stretchPhaseList[i] = getPhase(j);
//				}
//			}
//
//			if (tempValue == 0) {
//				subTotal = 100;
//			} else {
//				subTotal = tempValue;
//			}
//
//			if (subTotal >= 100) {
//				continue;
//			}
//
//			splitPlanValue[i][tempIndex] = 100 - subTotal;
//			try {
//				((SiteSplitPlan) splitPlanAllList.elementAt(index[i][tempIndex]))
//						.setSplitVal(splitPlanValue[i][tempIndex]);
//				continue;
//			} catch (Exception e) {
//				LOG.error("Error while processing Stretch Phase in SitePlanGenerator " + e.getMessage(), e);
//
//			}
//
//		}

		
		
	}

	public char getStretchPhase() {
		return stretchPhase;
	}

	public char getPhase(final int phaseID) {
		char phase = 'Z';
		switch (phaseID) {
		case 0: // '\0'
			phase = 'A';
			break;

		case 1: // '\001'
			phase = 'B';
			break;

		case 2: // '\002'
			phase = 'C';
			break;

		case 3: // '\003'
			phase = 'D';
			break;

		case 4: // '\004'
			phase = 'E';
			break;

		case 5: // '\005'
			phase = 'F';
			break;

		case 6: // '\006'
			phase = 'G';
			break;
		default:
			phase = 'Z';
			break;
		}
		return phase;
	}

	public int getPhaseID(final String phase) {
		int phaseID = 999;
		if (("A").equals(phase)) {
			phaseID = 0;
		} else if (("B").equals(phase)) {
			phaseID = 1;
		} else if (("C").equals(phase)) {
			phaseID = 2;
		} else if (("D").equals(phase)) {
			phaseID = 3;
		} else if (("E").equals(phase)) {
			phaseID = 4;
		} else if (("F").equals(phase)) {
			phaseID = 5;
		} else if (("G").equals(phase)) {
			phaseID = 6;
		}

		return phaseID;
	}

	public char[] getPhaseArray() {
		final int totalNumberOfPhase = getTotalNumOfPhases();
		final char phaseArray[] = new char[totalNumberOfPhase];
		for (int i = 0; i < totalNumberOfPhase; i++) {
			phaseArray[i] = getPhase(i);
		}

		return phaseArray;
	}

	public Vector getActivateSplitPlanEqualDistribution(final int currentSplitPlan, final char phaseToBeControlled,
			final int splitChange, final int splitPlanMAxBoundValue, final int fixedMinSplitPlanValue) {

		final Vector tempVector = new Vector();
		for (int i = 0; i < splitPlanAllList.size(); i++) {
			if (((SiteSplitPlan) splitPlanAllList.elementAt(i)).getSplitPlanNo() == currentSplitPlan) {
				tempVector.add(splitPlanAllList.elementAt(i));
			}
		}

		try {
			for (int i = 0; i < tempVector.size(); i++) {
				final String phaseTemp = ((SiteSplitPlan) tempVector.elementAt(i)).getPhaseId();
				final int splitValueTemp = ((SiteSplitPlan) tempVector.elementAt(i)).getSplitVal();
				if (phaseToBeControlled != stretchPhase) {
					((SiteSplitPlan) tempVector.elementAt(i)).setSplitVal(0);
				}

				final int change = (int) (((float) splitChange * 1.0F) / (float) (getTotalNumOfPhases() - 1));
				if (phaseTemp.equals(String.valueOf(phaseToBeControlled))) {
					int SPValueAftChange = splitValueTemp + change * (getTotalNumOfPhases() - 1);
					if (splitChange > 0) {
						if (SPValueAftChange > splitPlanMAxBoundValue) {
							SPValueAftChange = splitPlanMAxBoundValue;
						}
					} else if (splitChange < 0 && SPValueAftChange < fixedMinSplitPlanValue) {
						SPValueAftChange = fixedMinSplitPlanValue;
					}
					((SiteSplitPlan) tempVector.elementAt(i)).setSplitVal(SPValueAftChange);
					((SiteSplitPlan) tempVector.elementAt(i)).setFeatures(SPValueAftChange - splitValueTemp);
				} else {
					((SiteSplitPlan) tempVector.elementAt(i)).setFeatures(-1 * change);
					((SiteSplitPlan) tempVector.elementAt(i)).setSplitVal(splitValueTemp - change);
				}
			}

		} catch (Exception e) {
			LOG.error("Error in SitePlanGenerator " + e.getMessage(), e);

		}
		return tempVector;
	}

	public String getStretchPhaseOfHighestSPNo() {
		return String.valueOf(stretchPhaseList[getHigestSPPlanNo()]);
	}

	
	// YL
	public void setActivateSplitPlan(final int currentSplitPlan, final char phaseToBeControlled,
			final int newSplitChange, final int splitPlanMAxBoundValue, final int fixedMinSplitPlanValue,
			final int minSPforStretchPhase, final int minSPforOtherPhases) {
//		Vector outputVector = new Vector();
//		Vector finalOutput = new Vector();
//		Vector tempVector = new Vector();
//		Vector tempVectorForMaxSP = new Vector();
//		String command = "";
//		int adjustedSplitChange = 9999;
//		String newCompensationPhase = "";
//		Hashtable tempSPTable = new Hashtable();
//		String targetPhase = String.valueOf(phaseToBeControlled);
//		String stretchPhaseString = getStretchPhaseOfHighestSPNo();
//		int siteID = ((SiteSplitPlan) splitPlanAllList.firstElement()).getSiteId();
//		SimulatingLockPlan sim = new SimulatingLockPlan();
//		for (int i = 0; i < splitPlanAllList.size(); i++) {
//			if (((SiteSplitPlan) splitPlanAllList.elementAt(i)).getSplitPlanNo() == currentSplitPlan) {
//				String phase = ((SiteSplitPlan) splitPlanAllList.elementAt(i)).getPhaseId();
//				tempSPTable.put(new String(phase), splitPlanAllList.elementAt(i));
//				tempVectorForMaxSP.add(splitPlanAllList.elementAt(i));
//				tempVector.add(splitPlanAllList.elementAt(i));
//			}
//		}
//
//		try {
//			int i = 0;
//			do {
//				if (i >= tempVectorForMaxSP.size())
//					break;
//				if (((SiteSplitPlan) tempVectorForMaxSP.elementAt(i)).getPhaseId().equals(targetPhase)) {
//					tempVectorForMaxSP.remove(i);
//					break;
//				}
//				i++;
//			} while (true);
//			sortAnySPVector(tempVectorForMaxSP);
//			if (!targetPhase.equals(stretchPhaseString)) {
//				newCompensationPhase = stretchPhaseString;
//			} else if (newSplitChange >= 0) {
//				i = tempVectorForMaxSP.size() - 1;
//				do {
//					if (i < 0) {
//						break;
//					}
//					if (((SiteSplitPlan) tempVectorForMaxSP.elementAt(i)).getSplitVal() < 32768) {
//						newCompensationPhase = ((SiteSplitPlan) tempVectorForMaxSP.elementAt(i)).getPhaseId();
//						break;
//					}
//					i--;
//				} while (true);
//			} else {
//				i = 0;
//				do {
//					if (i >= tempVectorForMaxSP.size())
//						break;
//					if (((SiteSplitPlan) tempVectorForMaxSP.elementAt(i)).getSplitVal() > 1) {
//						newCompensationPhase = ((SiteSplitPlan) tempVectorForMaxSP.elementAt(i)).getPhaseId();
//						break;
//					}
//					i++;
//				} while (true);
//			}
//			final int splitValueOfTargetPhase = ((SiteSplitPlan) tempSPTable.get(targetPhase)).getSplitVal();
//			// split value of compensation phase
//			final int splitValueOfCompPhase = ((SiteSplitPlan) tempSPTable.get(newCompensationPhase)).getSplitVal();
//			adjustedSplitChange = getAdjustedSplitChange(targetPhase, stretchPhaseString, newCompensationPhase,
//					newSplitChange, splitValueOfTargetPhase, splitValueOfCompPhase, splitPlanMAxBoundValue,
//					fixedMinSplitPlanValue, minSPforStretchPhase, minSPforOtherPhases);
//			int SPValueAftChange = 0;
//			for (int cpt = 0; cpt < tempVector.size(); cpt++) {
//				String phaseTemp = ((SiteSplitPlan) tempVector.elementAt(cpt)).getPhaseId();
//				if (phaseTemp.equals(targetPhase)) {
//					SPValueAftChange = splitValueOfTargetPhase + adjustedSplitChange;
//					LOG.debug(new StringBuffer(siteID).append(":Phase ").append(phaseTemp).append(" ").append(
//							splitValueOfTargetPhase).append(" -> ").append(SPValueAftChange));
//					((SiteSplitPlan) tempSPTable.get(new String(targetPhase))).setSplitVal(SPValueAftChange);
//					outputVector.add(tempSPTable.get(new String(targetPhase)));
//					continue;
//				}
//				if (phaseTemp.equals(newCompensationPhase)) {
//					SPValueAftChange = splitValueOfCompPhase - adjustedSplitChange;
//					LOG.debug(new StringBuffer(siteID).append(":Phase ").append(phaseTemp).append(" ").append(
//							splitValueOfCompPhase).append(" -> ").append(SPValueAftChange));
//					((SiteSplitPlan) tempSPTable.get(new String(newCompensationPhase))).setSplitVal(SPValueAftChange);
//					outputVector.add(tempSPTable.get(new String(newCompensationPhase)));
//				} else {
//					int splitValueTemp = ((SiteSplitPlan) tempSPTable.get(new String(phaseTemp))).getSplitVal();
//					LOG.debug(new StringBuffer(siteID).append(":Phase ").append(phaseTemp).append(" ").append(
//							splitValueTemp).append(" -> ").append(splitValueTemp));
//					((SiteSplitPlan) tempSPTable.get(new String(phaseTemp))).setSplitVal(splitValueTemp);
//					outputVector.add(tempSPTable.get(new String(phaseTemp)));
//				}
//			}
//
//			for (int j = 0; j < tempVector.size(); j++) {
//				String phaseTemp = ((SiteSplitPlan) tempVector.elementAt(j)).getPhaseId();
//				int value = 0;
//				if (!phaseTemp.equals(stretchPhaseString))
//					value = ((SiteSplitPlan) tempVector.elementAt(j)).getSplitVal();
//				if (TEMPpty.glideSimuOn) {
//					sim.setSPValue(siteID, phaseTemp, value);
//					sim.setCurSPis0(siteID);
//				}
//				if (!phaseTemp.equals(stretchPhaseString))
//					if (phaseTemp.equals(targetPhase)) {
//						command = String.valueOf(new StringBuffer(phaseTemp).append("|").append(adjustedSplitChange));
//						finalOutput.add(new String(command));
//					} else if (phaseTemp.equals(newCompensationPhase)) {
//						// adjusted split change for compensation phase
//						int adjSplitChgForCompPhase = 0 - adjustedSplitChange;
//						command = String.valueOf(new StringBuffer(phaseTemp).append("|")
//								.append(adjSplitChgForCompPhase));
//						finalOutput.add(new String(command));
//					}
//			}
//
//		} catch (Exception e) {
//			LOG.error("Error in SitePlanGenerator " + e.getMessage(), e);
//		}
//		splitChange = adjustedSplitChange;
//		compensationPhase = newCompensationPhase;
//		activeSPVector = finalOutput;
	}

	public Vector getASPPlanVector() {
		return activeSPVector;
	}

	public char getFinalPhase(final String cmd) {
		return cmd.charAt(0);
	}

	public int getFinalSPChanged(final String cmd) {
		return Integer.parseInt(cmd.substring(2));
	}

	public int getCyclePlanNo(final int cycleLength) {
		int cyclePlanNo = 99;
		int i = 0;
		do {
			if (i >= cyclePlanList.size()) {
				break;
			}
			int cycleLengthTemp = ((SubsystemCyclePlan) cyclePlanList.elementAt(i)).getCycleLength();
			int cyclePlanNoTemp = ((SubsystemCyclePlan) cyclePlanList.elementAt(i)).getCyclePlanNo();
			if (cycleLength == cycleLengthTemp) {
				cyclePlanNo = cyclePlanNoTemp;
				break;
			}
			i++;
		} while (true);
		return cyclePlanNo;
	}

	public int getCurSP0Value(final String phase) {
		final int stretchPhaseId = getPhaseID(String.valueOf(stretchPhase));
		final int examineOhaseId = getPhaseID(phase);
		int temp = 0;
		int curSP0Value = 0;
		int actualSPValueOfStretchPhase = 0;
		for (int i = 0; i < getTotalNumOfPhases(); i++) {
			temp = splitPlanValue[0][i] + temp;
		}

		actualSPValueOfStretchPhase = 100 - temp;
		if (temp == 0) {
			curSP0Value = 0;
		} else if (examineOhaseId == stretchPhaseId) {
			curSP0Value = actualSPValueOfStretchPhase;
		} else {
			curSP0Value = splitPlanValue[0][examineOhaseId];
		}

		return curSP0Value;
	}

	public int getMinSPValue(final Vector SPlanList) {
		int minValue = 0x1869f;
		for (int k = 0; k < SPlanList.size(); k++) {
			final int tempValue = ((SiteSplitPlan) SPlanList.elementAt(k)).getSplitVal();
			if (tempValue < minValue) {
				minValue = tempValue;
			}
		}

		return minValue;
	}

	// YL
	
	public static void sortSplitPlanList(final Vector v) {
//		final Vector temp = new Vector();
//		temp.add(v.firstElement());
//		v.removeElementAt(0);
//		Collections.sort(v, new Comparator() {
//
//			public int compare(final Object o1, final Object o2) {
//				final int spV1 = ((SiteSplitPlan) o1).getSplitVal();
//				final int spV2 = ((SiteSplitPlan) o2).getSplitVal();
//				if (spV1 < spV2) {
//					value = -1;
//				} else if (spV1 > spV2) {
//					value = 1;
//				} else if (spV1 == spV2) {
//					value = 0;
//				}
//				return value;
//			}
//
//			int value;
//
//			{
//				value = 0;
//			}
//		});
//		v.add(0, temp.firstElement());
	}

	public static void sortAnySPVector(final Vector v) {
		Collections.sort(v, new Comparator() {

			public int compare(final Object o1, final Object o2) {
				final int spV1 = ((SiteSplitPlan) o1).getSplitVal();
				final int spV2 = ((SiteSplitPlan) o2).getSplitVal();
				if (spV1 < spV2) {
					value = -1;
				} else if (spV1 > spV2) {
					value = 1;
				} else if (spV1 == spV2) {
					value = 0;
				}

				return value;
			}

			int value;

			{
				value = 0;
			}
		});
	}

	public String getCompensationPhase() {
		return compensationPhase;
	}

	public int isSendCommand(final String candidatePhase, final String stretchPhase, final String targetPhase,
			final String compensationPhase) {
		return candidatePhase.equals(stretchPhase) || !candidatePhase.equals(targetPhase)
				&& !candidatePhase.equals(compensationPhase) ? 0 : 1;
	}

	public int isSendCommand(final int previousValue, final int currentValue) {
		return previousValue == currentValue ? 0 : 1;
	}

	public int getAdjustedSplitChange(final String targetPhase, final String stretchPhase,
			final String compensationPhase, final int splitChange, final int oldTargetPhaseSPValue,
			final int oldCompensationPhaseSPValue, final int splitPlanMAxBoundValue, final int fixedMinSplitPlanValue,
			final int minSPforStretchPhase, final int minSPforOtherPhases) {
		int SPValueAftChange = oldTargetPhaseSPValue + splitChange;
		if (splitChange > 0) {
			if (SPValueAftChange > splitPlanMAxBoundValue) {
				SPValueAftChange = splitPlanMAxBoundValue;
			}
		} else if (splitChange < 0 && SPValueAftChange < fixedMinSplitPlanValue) {
			SPValueAftChange = fixedMinSplitPlanValue;
		}

		final int adjustedSplitChange = SPValueAftChange - oldTargetPhaseSPValue;
		int SPValueAftChangeForCompensationPhase = oldCompensationPhaseSPValue - adjustedSplitChange;

		if (adjustedSplitChange < 0) {
			if (SPValueAftChangeForCompensationPhase > splitPlanMAxBoundValue) {
				SPValueAftChangeForCompensationPhase = splitPlanMAxBoundValue;
			}
		} else if (adjustedSplitChange > 0) {
			int mixSP = 0;
			if (targetPhase.equals(stretchPhase)) {
				mixSP = minSPforOtherPhases;
			} else {
				mixSP = minSPforStretchPhase;
			}

			if (SPValueAftChangeForCompensationPhase < mixSP) {
				SPValueAftChangeForCompensationPhase = mixSP;
			}
		}
		return oldCompensationPhaseSPValue - SPValueAftChangeForCompensationPhase;
	}

	public int getFinalSplitChange() {
		return splitChange;
	}

	public int getStaticMaxSPNo() {
		return ((SiteSplitPlan) splitPlanList.lastElement()).getSplitPlanNo();
	}

	public String getStaticCompensationPhase() {
		String compensationPhase = "";
		final Vector tempVectorForMaxSP = new Vector();
		final String stretchPhaseString = String.valueOf(stretchPhase);
		for (int i = 0; i < splitPlanAllList.size(); i++) {
			if (((SiteSplitPlan) splitPlanAllList.elementAt(i)).getSplitPlanNo() == getStaticMaxSPNo()) {
				tempVectorForMaxSP.add(splitPlanAllList.elementAt(i));
			}
		}

		if (phaseToBeControlled == stretchPhase) {
			int i = 0;
			do {
				if (i >= tempVectorForMaxSP.size()) {
					break;
				}

				if (((SiteSplitPlan) tempVectorForMaxSP.elementAt(i)).getPhaseId().equals(stretchPhaseString)) {
					tempVectorForMaxSP.remove(i);
					break;
				}
				i++;
			} while (true);
			sortAnySPVector(tempVectorForMaxSP);
			compensationPhase = ((SiteSplitPlan) tempVectorForMaxSP.lastElement()).getPhaseId();
		} else {
			compensationPhase = stretchPhaseString;
		}
		return compensationPhase;
	}

}