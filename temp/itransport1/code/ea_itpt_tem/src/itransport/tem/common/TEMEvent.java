package itransport.tem.common;

import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.ime.TEMException;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;

public class TEMEvent extends TEMBase {

	private static final Log LOG = LogFactory.getLog(TEMEvent.class);
	private int irId;
	private int upSiteID;
	private int dnSiteID;
	private int verifyState;
	private int congtStatus;
	private int linkIRId;

	private long startTime;
	private long endTime;
	private long congtStartTime;
	private long congtEndTime;
	private long wreckageRemovalTime;

	private String userId = "";
	private String cumCongtEndPointKm = "";

	private int kpeMultiEventType;

	private int multiEventLocType;

	private static DataConfig dataConfig = DataConfig.getDataConfig();
	private static final int VERIFY_STATE_MAX = dataConfig.getCodeMax(12);
	private static final int VERIFY_STATE_MIN = dataConfig.getCodeMin(12);

	// ST: added for RP147 - EA
	private int displayLinkIrId = -1;
	private int nbOfVehicle = 1;
	private int importantFlag = 0;

	private float exitEntKmMark;

	public TEMEvent() {
		cumCongtEndPointKm = "";
		kpeMultiEventType = -1;
		multiEventLocType = -1;
	}

	public TEMEvent(final TEMEvent temevent) throws TEMException {
		cumCongtEndPointKm = "";
		kpeMultiEventType = -1;
		multiEventLocType = -1;
		try {
			setIRID(temevent.getIrId());
			setType(temevent.getType());
			setStartTime(temevent.getStartTime());
			setEndTime(temevent.getEndTime());
			setDir(temevent.getDir());
			setRoadName(temevent.getRoadName());
			setUpPointKm(temevent.getUpPointKm());
			setDnPointKm(temevent.getDnPointKm());
			setUpNodeID(temevent.getUpNodeID());
			setDnNodeID(temevent.getDnNodeID());
			setUpSiteID(temevent.getUpSiteID());
			setDnSiteID(temevent.getDnSiteID());
			setLocType(temevent.getLocType());
			setLocCode(temevent.getLocCode());
			setDangerType(temevent.getDangerType());

			// Suharman 11Nov2013
			// Fixed to trim the locDetail
			final String locDetail = temevent.getLocDetail();
			setLocDetail((locDetail != null) ? locDetail.trim() : locDetail);

			setVerifyState(temevent.getVerifyState());
			setLaneBlockage(temevent.getLaneBlockage());
			setCongtStatus(temevent.getCongtStatus());
			setCongtStartTime(temevent.getCongtStartTime());
			setCongtEndTime(temevent.getCongtEndTime());
			setEwayCongtEndPointKm(temevent.getEwayCongtEndPointKm());
			setWreckageRemovalTime(temevent.getWreckageRemovalTime());
			setLinkIRID(temevent.getLinkIRID());
			setTypeDetail(temevent.getTypeDetail());
			setUserID(temevent.getUserID());
			setDisplayLinkIrId(temevent.getDisplayLinkIrId());
			setNbOfVehicle(temevent.getNbOfVehicle());
			setDangerType(temevent.getDangerType());
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate TEMEvent: " + teme.getMessage());
			throw teme;
		}
	}

	public TEMEvent(final int newIRID, final int newType, final long newStartTime, final long newEndTime,
			final int newDir, final String newRoadName, final float newUpPointKm, final float newDnPointKm,
			final int newUpNodeID, final int newDnNodeID, final int newUpSiteID, final int newDnSiteID,
			final int newLocType, final int newLocCode, final String newLocDetail, final int newVerifyState,
			final String newLaneBlockage, final int newCongtStatus, final long newCongtStartTime,
			final long newCongtEndTime, final float newEwayCongtEndPointKm, final long newWreckageRemovalTime,
			final int newLinkIRID, final int newTypeDetail, final int newDisplayIrId, final int nbOfVeh)
			throws TEMException {

		cumCongtEndPointKm = "";
		kpeMultiEventType = -1;
		multiEventLocType = -1;

		try {
			setIRID(newIRID);
			setType(newType);
			setStartTime(newStartTime);
			setEndTime(newEndTime);
			setDir(newDir);
			setRoadName(newRoadName);
			setUpPointKm(newUpPointKm);
			setDnPointKm(newDnPointKm);
			setUpNodeID(newUpNodeID);
			setDnNodeID(newDnNodeID);
			setUpSiteID(newUpSiteID);
			setDnSiteID(newDnSiteID);
			setLocType(newLocType);
			setLocCode(newLocCode);
			setLocDetail(newLocDetail);
			setVerifyState(newVerifyState);
			setLaneBlockage(newLaneBlockage);
			setCongtStatus(newCongtStatus);
			setCongtStartTime(newCongtStartTime);
			setCongtEndTime(newCongtEndTime);
			setEwayCongtEndPointKm(newEwayCongtEndPointKm);
			setWreckageRemovalTime(newWreckageRemovalTime);
			setLinkIRID(newLinkIRID);
			setTypeDetail(newTypeDetail);
			setDisplayLinkIrId(newDisplayIrId);
			setNbOfVehicle(nbOfVeh);
		} catch (final TEMException temE) {
			LOG.error("Unable to Instantiate TEMEvent: " + temE.getMessage());
			throw temE;
		}
	}

	public long getStartTime() {
		return this.startTime;
	}

	public long getEndTime() {
		return this.endTime;
	}

	public int getUpSiteID() {
		return this.upSiteID;
	}

	public int getDnSiteID() {
		return this.dnSiteID;
	}

	public int getVerifyState() {
		return this.verifyState;
	}

	public int getCongtStatus() {
		return this.congtStatus;
	}

	public long getCongtStartTime() {
		return this.congtStartTime;
	}

	public long getCongtEndTime() {
		return this.congtEndTime;
	}

	public long getWreckageRemovalTime() {
		return this.wreckageRemovalTime;
	}

	public int getLinkIRID() {
		return this.linkIRId;
	}

	public String getUserID() {
		return this.userId;
	}

	public String getCumCongtEndPoint(final int index) {
		final StringTokenizer tok = new StringTokenizer(getCumCongtEndPointKm(), ",");
		String returnStr = "";
		int ctr = tok.countTokens();

		if (index > ctr) {
			LOG.error("Index is too large, congt end pt has been truncated");
			return returnStr;
		}

		ctr = 1;
		while (tok.hasMoreTokens()) {
			returnStr = tok.nextToken();
			if (ctr == index) {
				return returnStr;
			}
			++ctr;
		}
		return returnStr;
	}

	public final void setIRID(final int newIRID) throws TEMException {
		if ((newIRID >= TEMPpty.notAppIrId) && (newIRID <= TEMPpty.irIdMax)) {
			this.irId = newIRID;
		} else {
			throw new TEMException(
					"Attempted to set IRID out of bound: ".concat(String.valueOf(String.valueOf(newIRID))));
		}
	}

	public final void setStartTime(final long newStartTime) {
		this.startTime = newStartTime;
	}

	public final void setEndTime(final long newEndTime) {
		this.endTime = newEndTime;
	}

	public final void setUpSiteID(final int newUpSiteID) throws TEMException {
		if ((newUpSiteID >= TEMPpty.notAppSiteId) && (newUpSiteID <= TEMPpty.siteIdMax)) {
			this.upSiteID = newUpSiteID;
		} else {
			throw new TEMException("Attempted to set UpSiteID out of bound: ".concat(String.valueOf(String
					.valueOf(newUpSiteID))));
		}
	}

	public final void setDnSiteID(final int newDnSiteID) throws TEMException {
		if ((newDnSiteID >= TEMPpty.notAppSiteId) && (newDnSiteID <= TEMPpty.siteIdMax)) {
			this.dnSiteID = newDnSiteID;
		} else {
			throw new TEMException("Attempted to set DnSiteID out of bound: ".concat(String.valueOf(String
					.valueOf(newDnSiteID))));
		}
	}

	public final void setVerifyState(final int newVerifyState) throws TEMException {
		if ((newVerifyState >= VERIFY_STATE_MIN) && (newVerifyState <= VERIFY_STATE_MAX)) {
			this.verifyState = newVerifyState;
		} else {
			throw new TEMException("Attempted to set VerifyState out of bound: ".concat(String.valueOf(String
					.valueOf(newVerifyState))));
		}
	}

	public final void setCongtStatus(final int newCongtStatus) throws TEMException {
		if ((newCongtStatus >= TEMPpty.congtStatusMin) && (newCongtStatus <= TEMPpty.congtStatusMax)) {
			this.congtStatus = newCongtStatus;
		} else {
			throw new TEMException("Attempted to set CongtStatus out of bound: ".concat(String.valueOf(String
					.valueOf(newCongtStatus))));
		}
	}

	public final void setCongtStartTime(final long newCongtStartTime) {
		this.congtStartTime = newCongtStartTime;
	}

	public final void setCongtEndTime(final long newCongtEndTime) {
		this.congtEndTime = newCongtEndTime;
	}

	public final void setWreckageRemovalTime(final long newWreckageRemovalTime) {
		this.wreckageRemovalTime = newWreckageRemovalTime;
	}

	public final void setLinkIRID(final int newlinkIRID) throws TEMException {
		if ((newlinkIRID >= TEMPpty.notAppIrId) && (newlinkIRID <= TEMPpty.irIdMax)) {
			this.linkIRId = newlinkIRID;
		} else {
			throw new TEMException("Attempted to set Link IRID out of bound: ".concat(String.valueOf(String
					.valueOf(newlinkIRID))));
		}
	}

	public final void setUserID(final String newUserID) {
		this.userId = newUserID;
	}

	public final void setCumCongtEndPt(final String cumCongEndPt) {
		if (getCumCongtEndPointKm() == null) {
			this.cumCongtEndPointKm = "";
		}

		LOG.trace("cumCongEndPt= " + cumCongEndPt);

		if (cumCongEndPt.length() < 200) {
			this.cumCongtEndPointKm = cumCongEndPt;
		} else {
			final StringTokenizer tok = new StringTokenizer(cumCongEndPt, ",");
			final String firstKmMark = tok.nextToken();

			final int startIndex = firstKmMark.length() + 1;
			this.cumCongtEndPointKm = cumCongEndPt.substring(startIndex, cumCongEndPt.length());
			LOG.warn("cumCongtEndPointKm exceeded 200 char, dropping the first congt end pt");
		}
		LOG.trace("setCumCongtEndPt(): cumCongtEndPointKm=" + getCumCongtEndPointKm());
	}

	public void addCumCongtEndPt(final String congEndPt) {		
		try {
			if (getCumCongtEndPointKm() == null) {
				setCumCongtEndPointKm("");
			}

			if (getCumCongtEndPointKm().length() > 0) {
				final TEMEvent tmp24_23 = this;
				tmp24_23.setCumCongtEndPointKm(tmp24_23.cumCongtEndPointKm + "," + congEndPt);
				
				LOG.debug("addCumCongtEndPt=> getCumCongtEndPointKm():" + getCumCongtEndPointKm());
				while (getCumCongtEndPointKm().length() > 200) 
				{
					LOG.warn("cumCongtEndPointKm exceeded 200 char, dropping the first congt end pt");
					final StringTokenizer tok = new StringTokenizer(getCumCongtEndPointKm(), ",");
					final String firstKmMark = tok.nextToken();
					final int startIndex = firstKmMark.length() + 1;
					setCumCongtEndPointKm(getCumCongtEndPointKm().substring(startIndex,
							getCumCongtEndPointKm().length()));					
					LOG.warn("After substring => getCumCongtEndPointKm():" + getCumCongtEndPointKm().length());					
				}	
				
			} else {
				setCumCongtEndPt(congEndPt);
			}
			LOG.trace("addCumCongtEndPt(): cumCongtEndPointKm=" + getCumCongtEndPointKm());
		} catch (final Exception e) {
			LOG.error("addCumCongtEndPt(): " + e.getMessage());
		}
	}

	public int getMultiEventLocType() {
		return multiEventLocType;
	}

	public int getKpeMultiEventType() {
		return this.kpeMultiEventType;
	}

	public void setKPEMultiEventType(int kpeMultiEvtType) {
		this.kpeMultiEventType = kpeMultiEvtType;
	}

	public boolean isOnShoulder() {
		char charArr[] = new char[11];
		charArr = getLaneBlockage().toCharArray();
		return charArr[0] != '1' && charArr[0] != '9';
	}

	public String getUserId() {
		return this.userId;
	}

	public final void setUserId(final String userId) {
		this.userId = userId;
	}

	public String getCumCongtEndPointKm() {
		return this.cumCongtEndPointKm;
	}

	public final void setCumCongtEndPointKm(final String cumCongtEndPointKm) {
		this.cumCongtEndPointKm = cumCongtEndPointKm;
	}

	public int getIrId() {
		return this.irId;
	}

	public void setMultiEventLocType(int multiEventLocType) {
		this.multiEventLocType = multiEventLocType;
	}

	public int getNbOfVehicle() {
		return nbOfVehicle;
	}

	public void setNbOfVehicle(int nbOfVehicule) {
		this.nbOfVehicle = nbOfVehicule;
	}

	public void setDisplayLinkIrId(int displayLinkIrId) {
		this.displayLinkIrId = displayLinkIrId;
	}

	public int getDisplayLinkIrId() {
		return displayLinkIrId;
	}

	public void setImportantFlag(int importantFlag) {
		this.importantFlag = importantFlag;
	}

	public int getImportantFlag() {
		return importantFlag;
	}

	public void setExitEntKmMark(float exitEntKmMark) {
		this.exitEntKmMark = exitEntKmMark;
	}

	public float getExitEntKmMark() {
		return this.exitEntKmMark;
	}
	
	public String toString() {
		StringBuilder strBuf = new StringBuilder();
		strBuf.append("IR_ID=").append(this.getIrId()).append("; ");
		strBuf.append("TYPE=").append(this.getType()).append("; ");
		strBuf.append("START_TIME=").append(this.getStartTime()).append("; ");
		strBuf.append("END_TIME=").append(this.getEndTime()).append("; ");
		strBuf.append("DIR=").append(this.getDir()).append("; ");
		strBuf.append("ROAD_NAME=").append(this.getRoadName()).append("; ");
		strBuf.append("UP_PT_KM=").append(this.getUpPointKm()).append("; ");
		strBuf.append("DN_PT_KM=").append(this.getDnPointKm()).append("; ");
		strBuf.append("UP_NODE_ID=").append(this.getUpNodeID()).append("; ");
		strBuf.append("UP_SITE_ID=").append(this.getUpSiteID()).append("; ");
		strBuf.append("DN_NODE_ID=").append(this.getDnNodeID()).append("; ");
		strBuf.append("DN_SITE_ID=").append(this.getDnSiteID()).append("; ");
		strBuf.append("LOC_TYPE=").append(this.getLocType()).append("; ");
		strBuf.append("LOC_CODE=").append(this.getLocCode()).append("; ");
		strBuf.append("LOC_DETAIL=").append(this.getLocDetail()).append("; ");
		strBuf.append("VERI_STATE=").append(this.getVerifyState()).append("; ");
		strBuf.append("LANE_BLOCKAGE=").append(this.getLaneBlockage()).append("; ");
		strBuf.append("CONGT_STATUS=").append(this.getCongtStatus()).append("; ");
		strBuf.append("Q_END_PT=").append(this.getEwayCongtEndPointKm()).append("; ");
		strBuf.append("CONGT_START_TIME=").append(this.getCongtStartTime()).append("; ");
		strBuf.append("CONGT_END_TIME=").append(this.getCongtEndTime()).append("; ");
		strBuf.append("LINK_IR_ID=").append(this.getLinkIRID()).append("; ");
		strBuf.append("TYPE_DETAIL=").append(this.getTypeDetail()).append("; ");
		strBuf.append("DISPLAY_LINK_IR_ID=").append(this.getDisplayLinkIrId()).append("; ");
		strBuf.append("NB_OF_VEH=").append(this.getNbOfVehicle()).append("; ");
		strBuf.append("IMPORTANT=").append(this.getImportantFlag());
		return strBuf.toString();
	}
}