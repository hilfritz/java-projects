package itransport.tem.common;

import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

public class TEMCase extends TEMBase {
	private static final Log LOG = LogFactory.getLog(TEMCase.class);

	private int caseID;
	private int linkCaseID;
	private TEMPlan templan;
	private int priority;
	private Date dateAdded;

	public TEMCase() {
		try {
			this.templan = new TEMPlan();
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
	}

	public TEMCase(final TEMEvent evnt) throws TEMException {
		try {
			setCaseID(evnt.getIrId());
			setType(evnt.getType());
			setDir(evnt.getDir());
			setRoadName(evnt.getRoadName());
			setUpPointKm(evnt.getUpPointKm());
			setDnPointKm(evnt.getDnPointKm());
			setUpNodeID(evnt.getUpNodeID());
			setDnNodeID(evnt.getDnNodeID());
			setLocType(evnt.getLocType());
			setLocCode(evnt.getLocCode());
			setLocDetail(evnt.getLocDetail());
			setLaneBlockage(evnt.getLaneBlockage());
			setEwayCongtEndPointKm(evnt.getEwayCongtEndPointKm());
			setTypeDetail(evnt.getTypeDetail());
			setLinkCaseID(evnt.getLinkIRID());
			setTemplan(new TEMPlan(evnt.getIrId()));

			setDateAdded(new Date());
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate TEMCase: " + teme.getMessage());
			throw teme;
		}
	}

	public TEMCase(final int newCaseID, final int newType, final int newDir, final String newRoadName,
			final float newUpPointKm, final float newDnPointKm, final int newUpNodeID, final int newDnNodeID,
			final int newLocType, final int newLocCode, final String newLocDetail, final String newLaneBlockage,
			final float newEwayCongtEndPointKm, final int newTypeDetail, final int newLinkCaseID, final int newPriority)
			throws TEMException {
		try {
			setCaseID(newCaseID);
			setType(newType);
			setDir(newDir);
			setRoadName(newRoadName);
			setUpPointKm(newUpPointKm);
			setDnPointKm(newDnPointKm);
			setUpNodeID(newUpNodeID);
			setDnNodeID(newDnNodeID);
			setLocType(newLocType);
			setLocCode(newLocCode);
			setLocDetail(newLocDetail);
			setLaneBlockage(newLaneBlockage);
			setEwayCongtEndPointKm(newEwayCongtEndPointKm);
			setTypeDetail(newTypeDetail);
			setLinkCaseID(newLinkCaseID);
			setPriority(newPriority);
			setDateAdded(new Date());
			this.templan = new TEMPlan(newCaseID);
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate TEMCase: " + teme.getMessage());
			throw teme;
		}
	}

	public TEMCase(final int newCaseID, final int newType, final int newDir, final String newRoadName,
			final float newUpPointKm, final float newDnPointKm, final int newUpNodeID, final int newDnNodeID,
			final int newLocType, final int newLocCode, final String newLocDetail, final String newLaneBlockage,
			final float newEwayCongtEndPointKm, final int newTypeDetail, final int newLinkCaseID,
			final int newPriority, final TEMPlan newTemplan) throws TEMException {
		try {
			setCaseID(newCaseID);
			setType(newType);
			setDir(newDir);
			setRoadName(newRoadName);
			setUpPointKm(newUpPointKm);
			setDnPointKm(newDnPointKm);
			setUpNodeID(newUpNodeID);
			setDnNodeID(newDnNodeID);
			setLocType(newLocType);
			setLocCode(newLocCode);
			setLocDetail(newLocDetail);
			setLaneBlockage(newLaneBlockage);
			setEwayCongtEndPointKm(newEwayCongtEndPointKm);
			setTypeDetail(newTypeDetail);
			setLinkCaseID(newLinkCaseID);
			setPriority(newPriority);
			setTemplan(new TEMPlan(newTemplan));
			setDateAdded(new Date());
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate TEMCase: " + teme.getMessage());
			throw teme;
		}
	}

	public TEMCase(final TEMCase newTemcase) throws TEMException {
		try {
			setCaseID(newTemcase.getCaseID());
			setType(newTemcase.getType());
			setDir(newTemcase.getDir());
			setRoadName(newTemcase.getRoadName());
			setUpPointKm(newTemcase.getUpPointKm());
			setDnPointKm(newTemcase.getDnPointKm());
			setUpNodeID(newTemcase.getUpNodeID());
			setDnNodeID(newTemcase.getDnNodeID());
			setLocType(newTemcase.getLocType());
			setLocCode(newTemcase.getLocCode());
			setLocDetail(newTemcase.getLocDetail());
			setLaneBlockage(newTemcase.getLaneBlockage());
			setEwayCongtEndPointKm(newTemcase.getEwayCongtEndPointKm());
			setTypeDetail(newTemcase.getTypeDetail());
			setLinkCaseID(newTemcase.getLinkCaseID());
			setTemplan(new TEMPlan(newTemcase.getTemplan()));
			setPriority(newTemcase.getPriority());
			setDateAdded(newTemcase.getDateAdded());
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate TEMCase: " + teme.getMessage());
			throw teme;
		}
	}

	public int getCaseID() {
		return this.caseID;
	}

	public int getLinkCaseID() {
		return this.linkCaseID;
	}

	public TEMPlan getTemplan() {
		return this.templan;
	}

	public int getPriority() {
		return this.priority;
	}

	public Date getDateAdded() {
		return this.dateAdded;
	}

	public final void setCaseID(final int newCaseID) throws TEMException {
		if ((newCaseID >= TEMPpty.notAppCaseId) && (newCaseID <= TEMPpty.caseIdMax)) {
			this.caseID = newCaseID;
		} else {
			throw new TEMException("Attempted to set CASE_ID out of range: " + newCaseID);
		}
	}

	public final void setLinkCaseID(final int newLinkCaseID) throws TEMException {
		if ((newLinkCaseID >= TEMPpty.notAppCaseId) && (newLinkCaseID <= TEMPpty.caseIdMax)) {
			this.linkCaseID = newLinkCaseID;
		} else {
			System.out.println("ERROR");
			throw new TEMException("Attempted to set LINKED_CASE_ID out of range: " + newLinkCaseID);
		}
	}

	public final void setTemplan(final TEMPlan newTemplan) throws TEMException {
		this.templan = new TEMPlan(newTemplan);
	}

	public final void setPriority(final int newPriority) throws TEMException {
		if ((newPriority >= TEMPpty.priorityMin) && (newPriority <= TEMPpty.priorityMax)) {
			this.priority = newPriority;
		} else {
			throw new TEMException("Attempted to set PRIORITY out of range: " + newPriority);
		}
	}

	public final void setDateAdded(final Date newDateAdded) {
		this.dateAdded = newDateAdded;
	}
}